import crypto from 'node:crypto';
import type { FeatureFlags } from '../config/env';
import { getJurisdictionRule } from '../config/jurisdiction';
import type { DatabaseHandle } from '../db/client';
import { HttpError } from '../middleware/errorHandler';
import type { ComplianceService } from './complianceService';
import type { WalletService } from './walletService';

export class WithdrawalService {
  constructor(
    private readonly db: DatabaseHandle,
    private readonly walletService: WalletService,
    private readonly compliance: ComplianceService,
    private readonly features: FeatureFlags,
  ) {}

  async requestWithdrawal(params: {
    userId: string;
    amountPaise: number;
    payoutDestination: string;
    idempotencyKey: string;
  }) {
    if (!this.features.WITHDRAWALS_ENABLED) {
      throw new HttpError(403, 'Withdrawals are currently disabled');
    }
    if (!Number.isInteger(params.amountPaise) || params.amountPaise < 10000) {
      throw new HttpError(400, 'Minimum withdrawal is 10000 paise (INR 100)');
    }
    if (params.amountPaise > 10000000) {
      throw new HttpError(400, 'Amount exceeds single withdrawal limit');
    }

    const userRes = await this.db.query<{
      kyc_status: string;
      account_status: string;
      country_code: string;
      state_code: string;
    }>(
      `SELECT kyc_status, account_status, country_code, state_code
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
    if (this.features.KYC_REQUIRED && user.kyc_status !== 'verified') {
      throw new HttpError(403, 'KYC verification is required before withdrawal');
    }
    if (this.features.JURISDICTION_RESTRICTIONS_ENABLED) {
      const rule = getJurisdictionRule(user.country_code, user.state_code);
      if (!rule.withdrawalsPermitted) {
        throw new HttpError(403, rule.restrictionReason ?? 'Withdrawals restricted');
      }
    }

    const existing = await this.db.query<{ id: string; status: string; amount_paise: number }>(
      `SELECT id, status, amount_paise FROM withdrawals WHERE idempotency_key = $1`,
      [params.idempotencyKey],
    );
    if (existing.rows.length > 0) {
      return { withdrawal: existing.rows[0], deduplicated: true };
    }

    const withdrawalId = `wd_${crypto.randomUUID()}`;

    const result = await this.db.withTransaction(async client => {
      await client.query(
        `INSERT INTO withdrawals (
          id, user_id, amount_paise, currency, payout_destination, status, idempotency_key
        ) VALUES ($1,$2,$3,'INR',$4,'pending_approval',$5)`,
        [
          withdrawalId,
          params.userId,
          params.amountPaise,
          params.payoutDestination,
          params.idempotencyKey,
        ],
      );

      const mutation = await this.walletService.applyMutationInTx(client, {
        userId: params.userId,
        txType: 'withdrawal_lock',
        amountPaise: params.amountPaise,
        referenceId: withdrawalId,
        idempotencyKey: `wd_lock:${params.idempotencyKey}`,
        deltaAvailablePaise: -params.amountPaise,
        deltaLockedPaise: params.amountPaise,
        deltaPendingWithdrawalPaise: params.amountPaise,
        status: 'pending',
        metadata: { payoutDestination: params.payoutDestination },
      });

      return mutation;
    });

    await this.compliance.checkWithdrawalAnomaly(params.userId, params.amountPaise);

    return {
      withdrawal: {
        id: withdrawalId,
        status: 'pending_approval',
        amount_paise: params.amountPaise,
      },
      wallet: result.wallet,
      deduplicated: false,
    };
  }

  async reviewWithdrawal(params: {
    withdrawalId: string;
    adminId: string;
    approve: boolean;
    reason?: string;
  }) {
    return this.db.withTransaction(async client => {
      const res = await client.query<{
        id: string;
        user_id: string;
        amount_paise: number;
        status: string;
      }>(`SELECT id, user_id, amount_paise, status FROM withdrawals WHERE id = $1`, [
        params.withdrawalId,
      ]);
      if (res.rows.length === 0) {
        throw new HttpError(404, 'Withdrawal not found');
      }
      const wd = res.rows[0];
      if (wd.status !== 'pending_approval') {
        throw new HttpError(409, `Withdrawal already in status ${wd.status}`);
      }

      const amountPaise = Number(wd.amount_paise);
      if (params.approve) {
        const providerRef = `sbx_payout_${crypto.randomUUID().slice(0, 12)}`;
        await client.query(
          `UPDATE withdrawals
           SET status = 'succeeded', reviewed_by = $2, provider_ref = $3, updated_at = NOW()
           WHERE id = $1`,
          [wd.id, params.adminId, providerRef],
        );

        const mutation = await this.walletService.applyMutationInTx(client, {
          userId: wd.user_id,
          txType: 'withdrawal_settled',
          amountPaise,
          referenceId: wd.id,
          idempotencyKey: `wd_settle:${wd.id}`,
          deltaLockedPaise: -amountPaise,
          deltaPendingWithdrawalPaise: -amountPaise,
          status: 'completed',
          metadata: { providerRef, reviewedBy: params.adminId },
        });
        return { status: 'succeeded', providerRef, wallet: mutation.wallet };
      }

      await client.query(
        `UPDATE withdrawals
         SET status = 'reversed', reviewed_by = $2, rejection_reason = $3, updated_at = NOW()
         WHERE id = $1`,
        [wd.id, params.adminId, params.reason ?? 'Rejected by compliance review'],
      );

      const mutation = await this.walletService.applyMutationInTx(client, {
        userId: wd.user_id,
        txType: 'withdrawal_reversal',
        amountPaise,
        referenceId: wd.id,
        idempotencyKey: `wd_reverse:${wd.id}`,
        deltaAvailablePaise: amountPaise,
        deltaLockedPaise: -amountPaise,
        deltaPendingWithdrawalPaise: -amountPaise,
        status: 'reversed',
        metadata: { reason: params.reason ?? 'Rejected by compliance review' },
      });

      return { status: 'reversed', wallet: mutation.wallet };
    });
  }
}
