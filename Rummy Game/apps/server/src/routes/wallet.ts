import { Router, type Request } from 'express';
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

export function createWalletRouter(
  walletService: WalletService,
  depositService: DepositService,
  withdrawalService: WithdrawalService,
): Router {
  const router = Router();

  router.get('/wallet', requireAuth, async (req: AuthenticatedRequest, res, next) => {
    try {
      const wallet = await walletService.getWallet(req.auth!.userId);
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
