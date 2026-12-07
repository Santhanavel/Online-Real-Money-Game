import crypto from 'node:crypto';
import { Router, type Request } from 'express';
import { env } from '../config/env';
import { z } from 'zod';
import { requireAuth, type AuthenticatedRequest } from '../middleware/auth';
import type { DepositService } from '../services/depositService';
import type { WalletService } from '../services/walletService';
import type { WithdrawalService } from '../services/withdrawalService';

const depositSchema = z.object({
  amountPaise: z.number().int().positive(),
  idempotencyKey: z.string().min(4).max(128),
});

const withdrawSchema = z.object({
  amountPaise: z.number().int().positive(),
  payoutDestination: z.string().min(4).max(128),
  idempotencyKey: z.string().min(4).max(128),
});

const WELCOME_TEST_CREDIT_PAISE = 1000_00;

/** Sandbox only: credits a wallet through the real deposit + signed webhook flow. */
async function sandboxCredit(depositService: DepositService, userId: string, amountPaise: number) {
  const deposit = await depositService.initiateDeposit({
    userId,
    amountPaise,
    idempotencyKey: `test_credit_${crypto.randomUUID()}`,
  });
  const payload = JSON.stringify({
    orderId: deposit.order.id,
    providerPaymentId: `sbx_pay_${crypto.randomUUID().slice(0, 12)}`,
    status: 'succeeded',
    amountPaise,
  });
  const signature = crypto.createHmac('sha256', env.paymentWebhookSecret).update(payload).digest('hex');
  await depositService.handleWebhook(payload, signature);
}

export function createWalletRouter(
  walletService: WalletService,
  depositService: DepositService,
  withdrawalService: WithdrawalService,
): Router {
  const router = Router();

  router.get('/wallet', requireAuth, async (req: AuthenticatedRequest, res, next) => {
    try {
      const userId = req.auth!.userId;
      // Sandbox: every new player starts with a one-time ₹1,000 test balance.
      if (env.sandboxMode && (await walletService.getLedgerHistory(userId, 1)).length === 0) {
        await sandboxCredit(depositService, userId, WELCOME_TEST_CREDIT_PAISE);
      }
      const wallet = await walletService.getWallet(userId);
      const reconciliation = await walletService.reconcileWallet(req.auth!.userId);
      res.status(200).json({ wallet, reconciliation });
    } catch (err) {
      next(err);
    }
  });

  router.get(
    '/wallet/transactions',
    requireAuth,
    async (req: AuthenticatedRequest, res, next) => {
      try {
        const transactions = await walletService.getLedgerHistory(req.auth!.userId);
        res.status(200).json({ transactions });
      } catch (err) {
        next(err);
      }
    },
  );

  router.post(
    '/wallet/deposit',
    requireAuth,
    async (req: AuthenticatedRequest, res, next) => {
      try {
        const body = depositSchema.parse(req.body);
        const result = await depositService.initiateDeposit({
          userId: req.auth!.userId,
          amountPaise: body.amountPaise,
          idempotencyKey: body.idempotencyKey,
        });
        res.status(result.deduplicated ? 200 : 201).json(result);
      } catch (err) {
        next(err);
      }
    },
  );

  router.post(
    '/wallet/withdraw',
    requireAuth,
    async (req: AuthenticatedRequest, res, next) => {
      try {
        const body = withdrawSchema.parse(req.body);
        const result = await withdrawalService.requestWithdrawal({
          userId: req.auth!.userId,
          amountPaise: body.amountPaise,
          payoutDestination: body.payoutDestination,
          idempotencyKey: body.idempotencyKey,
        });
        res.status(result.deduplicated ? 200 : 201).json(result);
      } catch (err) {
        next(err);
      }
    },
  );

  /**
   * SANDBOX ONLY: instantly credits test money through the real deposit + webhook ledger path.
   * Disabled automatically when SANDBOX_MODE=false.
   */
  router.post(
    '/wallet/test-credit',
    requireAuth,
    async (req: AuthenticatedRequest, res, next) => {
      try {
        if (!env.sandboxMode) {
          res.status(403).json({ error: 'Test credit is only available in sandbox mode' });
          return;
        }
        const { amountPaise } = z
          .object({ amountPaise: z.number().int().min(1000).max(10_000_00) })
          .parse(req.body);
        await sandboxCredit(depositService, req.auth!.userId, amountPaise);
        const wallet = await walletService.getWallet(req.auth!.userId);
        res.status(200).json({ wallet });
      } catch (err) {
        next(err);
      }
    },
  );

  router.post('/webhooks/payment', async (req: Request & { rawBody?: string }, res, next) => {
    try {
      const signature = String(req.headers['x-webhook-signature'] ?? '');
      const rawPayload = req.rawBody ?? JSON.stringify(req.body);
      const result = await depositService.handleWebhook(rawPayload, signature);
      res.status(200).json(result);
    } catch (err) {
      next(err);
    }
  });

  return router;
}
