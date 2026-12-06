import { Router } from 'express';
import { z } from 'zod';
import type { FeatureFlags } from '../config/env';
import { evaluateCashGameEligibility, getJurisdictionRule } from '../config/jurisdiction';
import type { DatabaseHandle } from '../db/client';
import { requireAuth, type AuthenticatedRequest } from '../middleware/auth';
import { HttpError } from '../middleware/errorHandler';
import type { ComplianceService } from '../services/complianceService';

const kycSchema = z.object({
  documentType: z.enum(['aadhaar', 'pan', 'passport']),
  documentNumber: z.string().min(6).max(32),
});

const rgSchema = z.object({
  selfExcludeDays: z.number().int().min(1).max(365).optional(),
  coolingOffHours: z.number().int().min(1).max(168).optional(),
  dailyDepositLimitPaise: z.number().int().min(1000).optional(),
  dailySpendLimitPaise: z.number().int().min(1000).optional(),
  sessionLimitMinutes: z.number().int().min(15).max(720).optional(),
  closeAccount: z.boolean().optional(),
});

export function createComplianceRouter(
  db: DatabaseHandle,
  compliance: ComplianceService,
  features: FeatureFlags,
): Router {
  const router = Router();

  router.post('/kyc/submit', requireAuth, async (req: AuthenticatedRequest, res, next) => {
    try {
      const body = kycSchema.parse(req.body);
      const result = await compliance.submitKyc({
        userId: req.auth!.userId,
        ...body,
      });
      res.status(201).json(result);
    } catch (err) {
      next(err);
    }
  });

  router.post(
    '/responsible-gaming',
    requireAuth,
    async (req: AuthenticatedRequest, res, next) => {
      try {
        const body = rgSchema.parse(req.body);
        await compliance.updateResponsibleGaming({
          userId: req.auth!.userId,
          ...body,
        });
        res.status(200).json({ updated: true });
      } catch (err) {
        next(err);
      }
    },
  );

  router.get(
    '/jurisdiction/check',
    requireAuth,
    async (req: AuthenticatedRequest, res, next) => {
      try {
        const userRes = await db.query<{
          country_code: string;
          state_code: string;
          date_of_birth: string | null;
          account_status: string;
          kyc_status: string;
          self_excluded_until: string | null;
          cooling_off_until: string | null;
        }>(
          `SELECT country_code, state_code, date_of_birth, account_status, kyc_status,
                  self_excluded_until, cooling_off_until
           FROM users WHERE id = $1`,
          [req.auth!.userId],
        );
        if (userRes.rows.length === 0) {
          throw new HttpError(404, 'User not found');
        }
        const u = userRes.rows[0];
        const rule = getJurisdictionRule(u.country_code, u.state_code);
        const eligibility = evaluateCashGameEligibility(
          {
            countryCode: u.country_code,
            stateCode: u.state_code,
            dateOfBirth: u.date_of_birth,
            accountStatus: u.account_status,
            kycStatus: u.kyc_status,
            selfExcludedUntil: u.self_excluded_until ? new Date(u.self_excluded_until) : null,
            coolingOffUntil: u.cooling_off_until ? new Date(u.cooling_off_until) : null,
          },
          features,
        );
        res.status(200).json({ rule, eligibility, features });
      } catch (err) {
        next(err);
      }
    },
  );

  return router;
}
