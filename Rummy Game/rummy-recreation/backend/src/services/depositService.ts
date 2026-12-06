import crypto from 'node:crypto';
import type { FeatureFlags } from '../config/env';
import { getJurisdictionRule } from '../config/jurisdiction';
import type { DatabaseHandle } from '../db/client';
import { HttpError } from '../middleware/errorHandler';
import type { ComplianceService } from './complianceService';
import type { PaymentProviderAdapter } from './paymentProvider';
import type { WalletService } from './walletService';

export interface DepositWebhookPayload {
  orderId: string;
  providerPaymentId: string;
  status: 'succeeded' | 'failed';
  amountPaise: number;
}

export class DepositService {
  constructor(
    private readonly db: DatabaseHandle,
    private readonly walletService: WalletService,
    private readonly provider: PaymentProviderAdapter,
    private readonly compliance: ComplianceService,
    private readonly features: FeatureFlags,
  ) {}

  async initiateDeposit(params: {
    userId: string;
    amountPaise: number;
    idempotencyKey: string;
  }) {
    if (!this.features.DEPOSITS_ENABLED) {
      throw new HttpError(403, 'Deposits are currently disabled');
    }
    if (!Number.isInteger(params.amountPaise) || params.amountPaise < 1000) {
      throw new HttpError(400, 'Minimum deposit is 1000 paise (INR 10)');
    }

    const userRes = await this.db.query<{
      country_code: string;
      state_code: string;
      account_status: string;
      daily_deposit_limit_paise: number;
    }>(
      `SELECT country_code, state_code, account_status, daily_deposit_limit_paise
       FROM users WHERE id = $1`,
      [params.userId],
    );
    if (userRes.rows.length === 0) {
      throw new HttpError(404, 'User not found');
    }
    const user = userRes.rows[0];
    if (user.account_status !== 'active') {
      throw new HttpError(403, `Account is ${user.account_status}`);
    }

    if (this.features.JURISDICTION_RESTRICTIONS_ENABLED) {
      const rule = getJurisdictionRule(user.country_code, user.state_code);
      if (!rule.depositsPermitted) {
        throw new HttpError(403, rule.restrictionReason ?? 'Deposits restricted');
      }
    }

    if (params.amountPaise > Number(user.daily_deposit_limit_paise)) {
      throw new HttpError(400, 'Amount exceeds responsible gaming daily deposit limit');
    }

    const existing = await this.db.query<{
      id: string;
      provider: string;
      provider_order_id: string;
      status: string;
      amount_paise: number;
    }>(
      `SELECT id, provider, provider_order_id, status, amount_paise
       FROM payment_orders WHERE idempotency_key = $1`,
      [params.idempotencyKey],
    );
    if (existing.rows.length > 0) {
      return { order: existing.rows[0], deduplicated: true };
    }

    const orderId = `ord_${crypto.randomUUID()}`;
    const providerOrder = await this.provider.createOrder({
      orderId,
      userId: params.userId,
      amountPaise: params.amountPaise,
      currency: 'INR',
    });

    await this.db.withTransaction(async client => {
      await client.query(
        `INSERT INTO payment_orders (
          id, user_id, provider, provider_order_id, amount_paise, currency, status, idempotency_key
        ) VALUES ($1,$2,$3,$4,$5,'INR','initiated',$6)`,
        [
          orderId,
          params.userId,
          providerOrder.provider,
          providerOrder.providerOrderId,
          params.amountPaise,
          params.idempotencyKey,
        ],
      );

      await this.walletService.applyMutationInTx(client, {
        userId: params.userId,
        txType: 'deposit_pending',
        amountPaise: params.amountPaise,
        referenceId: orderId,
        idempotencyKey: `dep_init:${params.idempotencyKey}`,
        deltaPendingDepositPaise: params.amountPaise,
        status: 'pending',
        metadata: { providerOrderId: providerOrder.providerOrderId },
      });
    });

    await this.compliance.checkDepositVelocity(params.userId, params.amountPaise);

    return {
      order: {
        id: orderId,
        provider: providerOrder.provider,
        provider_order_id: providerOrder.providerOrderId,
        checkoutSessionToken: providerOrder.checkoutSessionToken,
        status: 'initiated',
        amount_paise: params.amountPaise,
      },
      deduplicated: false,
    };
  }

  async handleWebhook(rawPayload: string, signature: string) {
    if (!this.provider.verifyWebhookSignature(rawPayload, signature)) {
      throw new HttpError(401, 'Invalid payment webhook signature');
    }

    const payload = JSON.parse(rawPayload) as DepositWebhookPayload;
    const webhookIdempotencyKey = `webhook:${payload.orderId}:${payload.providerPaymentId}:${payload.status}`;

    return this.db.withTransaction(async client => {
      const orderRes = await client.query<{
        id: string;
        user_id: string;
        amount_paise: number;
        status: string;
      }>(
        `SELECT id, user_id, amount_paise, status
         FROM payment_orders WHERE id = $1`,
        [payload.orderId],
      );
      if (orderRes.rows.length === 0) {
        throw new HttpError(404, 'Payment order not found');
      }

      const order = orderRes.rows[0];
      if (order.status === 'succeeded' || order.status === 'failed') {
        return { deduplicated: true, status: order.status };
      }

      if (Number(order.amount_paise) !== payload.amountPaise) {
        throw new HttpError(400, 'Webhook amount mismatch');
      }

      if (payload.status === 'succeeded') {
        await client.query(
          `UPDATE payment_orders
           SET status = 'succeeded', provider_payment_id = $2, updated_at = NOW()
           WHERE id = $1`,
          [order.id, payload.providerPaymentId],
        );

        const mutation = await this.walletService.applyMutationInTx(client, {
          userId: order.user_id,
          txType: 'deposit_credit',
          amountPaise: payload.amountPaise,
          referenceId: order.id,
          idempotencyKey: webhookIdempotencyKey,
          deltaAvailablePaise: payload.amountPaise,
          deltaPendingDepositPaise: -payload.amountPaise,
          status: 'completed',
          metadata: { providerPaymentId: payload.providerPaymentId },
        });
        return { deduplicated: mutation.deduplicated, status: 'succeeded', wallet: mutation.wallet };
      }

      await client.query(
        `UPDATE payment_orders
         SET status = 'failed', provider_payment_id = $2, updated_at = NOW()
         WHERE id = $1`,
        [order.id, payload.providerPaymentId],
      );

      const mutation = await this.walletService.applyMutationInTx(client, {
        userId: order.user_id,
        txType: 'deposit_failed',
        amountPaise: payload.amountPaise,
        referenceId: order.id,
        idempotencyKey: webhookIdempotencyKey,
        deltaPendingDepositPaise: -payload.amountPaise,
        status: 'failed',
        metadata: { providerPaymentId: payload.providerPaymentId },
      });

      return { deduplicated: mutation.deduplicated, status: 'failed', wallet: mutation.wallet };
    });
  }
}
