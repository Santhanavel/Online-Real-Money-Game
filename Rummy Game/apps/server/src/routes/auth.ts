import crypto from 'node:crypto';
import { Router } from 'express';
import { z } from 'zod';
import type { DatabaseHandle } from '../db/client';
import { requireAuth, signAuthToken, type AuthenticatedRequest } from '../middleware/auth';
import { HttpError } from '../middleware/errorHandler';
import type { CoordStore } from '../services/coordStore';

const OTP_TTL_SECONDS = 300;
const MAX_OTP_ATTEMPTS = 5;

const requestOtpSchema = z.object({
  phone: z.string().regex(/^\+?[1-9]\d{9,14}$/, 'Valid phone number required'),
  countryCode: z.string().length(2).optional(),
  stateCode: z.string().min(2).max(4).optional(),
  dateOfBirth: z.string().optional(),
});

const verifyOtpSchema = z.object({
  phone: z.string().min(10),
  otp: z.string().length(4),
});

export function createAuthRouter(
  db: DatabaseHandle,
  sandboxMode: boolean,
  coordStore: CoordStore,
): Router {
  const router = Router();

  router.post('/auth/request-otp', async (req, res, next) => {
    try {
      const body = requestOtpSchema.parse(req.body);
      const otp = sandboxMode
        ? '1234'
        : String(crypto.randomInt(1000, 10000));
      await coordStore.setOtp(body.phone, otp, OTP_TTL_SECONDS);

      const existing = await db.query<{ id: string }>(
        `SELECT id FROM users WHERE phone = $1`,
        [body.phone],
      );
      if (existing.rows.length === 0) {
        const userId = `usr_${crypto.randomUUID().slice(0, 8)}`;
        await db.withTransaction(async client => {
          await client.query(
            `INSERT INTO users (id, phone, display_name, country_code, state_code, date_of_birth)
             VALUES ($1,$2,$3,$4,$5,$6)`,
            [
              userId,
              body.phone,
              `Player_${body.phone.slice(-4)}`,
              (body.countryCode ?? 'IN').toUpperCase(),
              (body.stateCode ?? 'KA').toUpperCase(),
              body.dateOfBirth ?? '1995-01-01',
            ],
          );
          await client.query(
            `INSERT INTO wallets (user_id, currency) VALUES ($1, 'INR')`,
            [userId],
          );
        });
      }

      res.status(200).json({
        sent: true,
        expiresInSeconds: OTP_TTL_SECONDS,
        sandboxHint: sandboxMode ? 'Use 1234 in sandbox mode' : undefined,
      });
    } catch (err) {
      next(err);
    }
  });

  router.post('/auth/verify-otp', async (req, res, next) => {
    try {
      const body = verifyOtpSchema.parse(req.body);
      const otpCheck = await coordStore.verifyAndConsumeOtp(
        body.phone,
        body.otp,
        MAX_OTP_ATTEMPTS,
      );
      if (!otpCheck.ok) {
        if (otpCheck.reason === 'locked') {
          throw new HttpError(429, 'Too many invalid OTP attempts. Request a new OTP.');
        }
        throw new HttpError(401, otpCheck.reason === 'expired' ? 'OTP expired' : 'Invalid OTP');
      }

      const userRes = await db.query<{
        id: string;
        role: 'player' | 'admin' | 'compliance';
        display_name: string;
        account_status: string;
        kyc_status: string;
        self_excluded_until: string | null;
      }>(
        `SELECT id, role, display_name, account_status, kyc_status, self_excluded_until
         FROM users WHERE phone = $1`,
        [body.phone],
      );
      if (userRes.rows.length === 0) {
        throw new HttpError(404, 'User not found');
      }
      const user = userRes.rows[0];
      if (user.account_status === 'closed') {
        throw new HttpError(403, 'Account is closed');
      }
      if (user.account_status === 'suspended') {
        throw new HttpError(403, 'Account is suspended');
      }
      if (
        user.account_status === 'self_excluded' ||
        (user.self_excluded_until && new Date(user.self_excluded_until).getTime() > Date.now())
      ) {
        throw new HttpError(403, 'Account is currently self-excluded');
      }

      const token = signAuthToken({ userId: user.id, role: user.role });
      res.status(200).json({
        token,
        user: {
          id: user.id,
          role: user.role,
          display_name: user.display_name,
          account_status: user.account_status,
          kyc_status: user.kyc_status,
        },
      });
    } catch (err) {
      next(err);
    }
  });

  router.get('/auth/me', requireAuth, async (req: AuthenticatedRequest, res, next) => {
    try {
      const userRes = await db.query(
        `SELECT id, phone, display_name, role, account_status, kyc_status, kyc_rejection_reason,
                country_code, state_code, daily_deposit_limit_paise, daily_spend_limit_paise,
                session_limit_minutes, self_excluded_until, cooling_off_until
         FROM users WHERE id = $1`,
        [req.auth!.userId],
      );
      if (userRes.rows.length === 0) {
        throw new HttpError(404, 'User not found');
      }
      res.status(200).json({ user: userRes.rows[0] });
    } catch (err) {
      next(err);
    }
  });

  router.post('/auth/profile', requireAuth, async (req: AuthenticatedRequest, res, next) => {
    try {
      const body = z
        .object({
          displayName: z.string().trim().min(3).max(20).regex(/^[\p{L}\p{N} _.]+$/u, 'Letters, numbers, space, _ and . only'),
          stateCode: z.string().min(2).max(4).optional(),
        })
        .parse(req.body);
      const upd = await db.query(
        `UPDATE users SET display_name = $2, state_code = COALESCE($3, state_code) WHERE id = $1`,
        [req.auth!.userId, body.displayName, body.stateCode?.toUpperCase() ?? null],
      );
      if ((upd as { rowCount?: number }).rowCount === 0) throw new HttpError(404, 'User not found');
      res.status(200).json({ displayName: body.displayName });
    } catch (err) {
      next(err);
    }
  });

  return router;
}
