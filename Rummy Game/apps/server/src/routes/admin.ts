import { Router } from 'express';
import { z } from 'zod';
import type { DatabaseHandle } from '../db/client';
import { requireAuth, requireRole, type AuthenticatedRequest } from '../middleware/auth';
import type { ComplianceService } from '../services/complianceService';
import type { WithdrawalService } from '../services/withdrawalService';

const reviewWithdrawalSchema = z.object({
  approve: z.boolean(),
  reason: z.string().optional(),
});

const reviewKycSchema = z.object({
  status: z.enum(['verified', 'rejected', 'reverification_required']),
  rejectionReason: z.string().optional(),
});

const restrictUserSchema = z.object({
  accountStatus: z.enum(['active', 'suspended', 'self_excluded', 'closed']),
  reason: z.string().min(3),
});

export function createAdminRouter(
  db: DatabaseHandle,
  withdrawalService: WithdrawalService,
  compliance: ComplianceService,
): Router {
  const router = Router();
  const guard = [requireAuth, requireRole(['admin', 'compliance'] as const)];

  router.get('/admin/players', ...guard, async (req, res, next) => {
    try {
      const q = String(req.query.q ?? '').trim();
      const rows = q
        ? (
            await db.query(
              `SELECT id, phone, display_name, account_status, kyc_status, state_code, created_at
               FROM users WHERE phone LIKE $1 OR display_name LIKE $1 LIMIT 50`,
              [`%${q}%`],
            )
          ).rows
        : (
            await db.query(
              `SELECT id, phone, display_name, account_status, kyc_status, state_code, created_at
               FROM users ORDER BY created_at DESC LIMIT 50`,
            )
          ).rows;
      res.status(200).json({ players: rows });
    } catch (err) {
      next(err);
    }
  });

  router.get('/admin/financials', ...guard, async (_req, res, next) => {
    try {
      const liabilities = await db.query(
        `SELECT COALESCE(SUM(available_balance_paise + locked_balance_paise), 0) AS total_liabilities_paise
         FROM wallets`,
      );
      const pendingWithdrawals = await db.query(
        `SELECT id, user_id, amount_paise, status, created_at
         FROM withdrawals WHERE status = 'pending_approval' ORDER BY created_at ASC`,
      );
      const settlements = await db.query(
        `SELECT id, match_id, total_pool_paise, platform_fee_paise, payout_paise, winner_id, created_at
         FROM match_settlements ORDER BY created_at DESC LIMIT 50`,
      );
      const ledger = await db.query(
        `SELECT id, user_id, tx_type, amount_paise, reference_id, status, created_at
         FROM ledger_transactions ORDER BY created_at DESC LIMIT 100`,
      );
      res.status(200).json({
        liabilities: liabilities.rows[0],
        pendingWithdrawals: pendingWithdrawals.rows,
        settlements: settlements.rows,
        ledger: ledger.rows,
      });
    } catch (err) {
      next(err);
    }
  });

  router.post(
    '/admin/withdrawals/:id/review',
    ...guard,
    async (req: AuthenticatedRequest, res, next) => {
      try {
        const body = reviewWithdrawalSchema.parse(req.body);
        const result = await withdrawalService.reviewWithdrawal({
          withdrawalId: String(req.params.id),
          adminId: req.auth!.userId,
          approve: body.approve,
          reason: body.reason,
        });
        await compliance.recordAuditLog({
          actorId: req.auth!.userId,
          actorRole: req.auth!.role,
          action: body.approve ? 'withdrawal.approved' : 'withdrawal.rejected',
          targetType: 'withdrawal',
          targetId: String(req.params.id),
          details: { reason: body.reason },
        });
        res.status(200).json(result);
      } catch (err) {
        next(err);
      }
    },
  );

  router.post(
    '/admin/kyc/:id/review',
    ...guard,
    async (req: AuthenticatedRequest, res, next) => {
      try {
        const body = reviewKycSchema.parse(req.body);
        const result = await compliance.reviewKyc({
          submissionId: String(req.params.id),
          adminId: req.auth!.userId,
          status: body.status,
          rejectionReason: body.rejectionReason,
        });
        res.status(200).json(result);
      } catch (err) {
        next(err);
      }
    },
  );

  router.post(
    '/admin/users/:id/restrict',
    ...guard,
    async (req: AuthenticatedRequest, res, next) => {
      try {
        const body = restrictUserSchema.parse(req.body);
        await db.query(`UPDATE users SET account_status = $2 WHERE id = $1`, [
          String(req.params.id),
          body.accountStatus,
        ]);
        await compliance.recordAuditLog({
          actorId: req.auth!.userId,
          actorRole: req.auth!.role,
          action: 'user.account_status_changed',
          targetType: 'user',
          targetId: String(req.params.id),
          details: body,
        });
        res.status(200).json({ updated: true });
      } catch (err) {
        next(err);
      }
    },
  );

  router.get('/admin/matches', ...guard, async (_req, res, next) => {
    try {
      const rows = (
        await db.query(
          `SELECT id, mode, max_players, entry_fee_paise, prize_pool_paise, status, settlement_status, is_private, created_at
           FROM matches ORDER BY created_at DESC LIMIT 50`,
        )
      ).rows;
      res.status(200).json({ matches: rows });
    } catch (err) {
      next(err);
    }
  });

  router.get('/admin/aml-alerts', ...guard, async (_req, res, next) => {
    try {
      const rows = (
        await db.query(
          `SELECT id, user_id, alert_type, severity, details_json, status, created_at
           FROM aml_alerts ORDER BY created_at DESC LIMIT 50`,
        )
      ).rows;
      res.status(200).json({ alerts: rows });
    } catch (err) {
      next(err);
    }
  });

  router.get('/admin/audit-logs', ...guard, async (_req, res, next) => {
    try {
      const rows = (
        await db.query(
          `SELECT id, actor_id, actor_role, action, target_type, target_id, details_json, created_at
           FROM audit_logs ORDER BY created_at DESC LIMIT 100`,
        )
      ).rows;
      res.status(200).json({ auditLogs: rows });
    } catch (err) {
      next(err);
    }
  });

  return router;
}
