import crypto from 'node:crypto';
import { Router } from 'express';
import { z } from 'zod';
import type { DatabaseHandle } from '../db/client';
import { requireAuth, signAuthToken, type AuthenticatedRequest } from '../middleware/auth';
import { HttpError } from '../middleware/errorHandler';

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

export function createAuthRouter(db: DatabaseHandle, sandboxMode: boolean): Router {
  const router = Router();
  const pendingOtps = new Map<string, string>();

  router.post('/auth/request-otp', async (req, res, next) => {
    try {
      const body = requestOtpSchema.parse(req.body);
      const otp = sandboxMode
        ? '1234'
        : String(crypto.randomInt(1000, 10000));
      pendingOtps.set(body.phone, otp);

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
        sandboxHint: sandboxMode ? 'Use 1234 in sandbox mode' : undefined,
      });
    } catch (err) {
      next(err);
    }
  });

  router.post('/auth/verify-otp', async (req, res, next) => {
    try {
      const body = verifyOtpSchema.parse(req.body);
      const expected = pendingOtps.get(body.phone);
      if (!expected || expected !== body.otp) {
        throw new HttpError(401, 'Invalid OTP');
      }
      pendingOtps.delete(body.phone);

      const userRes = await db.query<{
        id: string;
        role: 'player' | 'admin' | 'compliance';
        display_name: string;
        account_status: string;
        kyc_status: string;
      }>(
        `SELECT id, role, display_name, account_status, kyc_status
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

      const token = signAuthToken({ userId: user.id, role: user.role });
      res.status(200).json({ token, user });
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

  return router;
}
