import crypto from 'node:crypto';
import type { DatabaseHandle } from '../db/client';
import { HttpError } from '../middleware/errorHandler';

export class ComplianceService {
  constructor(private readonly db: DatabaseHandle) {}

  async recordAuditLog(params: {
    actorId: string;
    actorRole: string;
    action: string;
    targetType: string;
    targetId: string;
    details?: Record<string, unknown>;
  }): Promise<void> {
    await this.db.query(
      `INSERT INTO audit_logs (id, actor_id, actor_role, action, target_type, target_id, details_json)
       VALUES ($1,$2,$3,$4,$5,$6,$7)`,
      [
        `aud_${crypto.randomUUID()}`,
        params.actorId,
        params.actorRole,
        params.action,
        params.targetType,
        params.targetId,
        JSON.stringify(params.details ?? {}),
      ],
    );
  }

  async submitKyc(params: {
    userId: string;
    documentType: 'aadhaar' | 'pan' | 'passport';
    documentNumber: string;
  }) {
    if (params.documentNumber.trim().length < 6) {
      throw new HttpError(400, 'Invalid document identifier');
    }
    const last4 = params.documentNumber.slice(-4);
    const docHash = crypto
      .createHash('sha256')
      .update(`${params.documentType}:${params.documentNumber}`)
      .digest('hex');

    const submissionId = `kyc_${crypto.randomUUID()}`;
    await this.db.withTransaction(async client => {
      await client.query(
        `INSERT INTO kyc_submissions (id, user_id, document_type, document_last4, document_hash, status)
         VALUES ($1,$2,$3,$4,$5,'pending')`,
        [submissionId, params.userId, params.documentType, last4, docHash],
      );
      await client.query(`UPDATE users SET kyc_status = 'pending' WHERE id = $1`, [
        params.userId,
      ]);
    });

    await this.recordAuditLog({
      actorId: params.userId,
      actorRole: 'player',
      action: 'kyc.submitted',
      targetType: 'kyc_submission',
      targetId: submissionId,
      details: { documentType: params.documentType, last4 },
    });

    return { id: submissionId, status: 'pending', documentLast4: last4 };
  }

  async reviewKyc(params: {
    submissionId: string;
    adminId: string;
    status: 'verified' | 'rejected' | 'reverification_required';
    rejectionReason?: string;
  }) {
    const res = await this.db.query<{ id: string; user_id: string }>(
      `SELECT id, user_id FROM kyc_submissions WHERE id = $1`,
      [params.submissionId],
    );
    if (res.rows.length === 0) {
      throw new HttpError(404, 'KYC submission not found');
    }
    const sub = res.rows[0];

    await this.db.withTransaction(async client => {
      await client.query(
        `UPDATE kyc_submissions
         SET status = $2, rejection_reason = $3, reviewed_by = $4, updated_at = NOW()
         WHERE id = $1`,
        [sub.id, params.status, params.rejectionReason ?? null, params.adminId],
      );
      await client.query(
        `UPDATE users
         SET kyc_status = $2, kyc_rejection_reason = $3
         WHERE id = $1`,
        [sub.user_id, params.status, params.rejectionReason ?? null],
      );
    });

    await this.recordAuditLog({
      actorId: params.adminId,
      actorRole: 'compliance',
      action: 'kyc.reviewed',
      targetType: 'user',
      targetId: sub.user_id,
      details: { submissionId: sub.id, status: params.status },
    });

    return { submissionId: sub.id, userId: sub.user_id, status: params.status };
  }

  async createAmlAlert(params: {
    userId: string;
    alertType: string;
    severity: 'low' | 'medium' | 'high';
    details: Record<string, unknown>;
  }) {
    const id = `aml_${crypto.randomUUID()}`;
    await this.db.query(
      `INSERT INTO aml_alerts (id, user_id, alert_type, severity, details_json, status)
       VALUES ($1,$2,$3,$4,$5,'open')`,
      [id, params.userId, params.alertType, params.severity, JSON.stringify(params.details)],
    );
    return id;
  }

  async checkDepositVelocity(userId: string, amountPaise: number): Promise<void> {
    if (amountPaise >= 2500000) {
      await this.createAmlAlert({
        userId,
        alertType: 'high_value_deposit',
        severity: 'medium',
        details: { amountPaise },
      });
    }
  }

  async checkWithdrawalAnomaly(userId: string, amountPaise: number): Promise<void> {
    if (amountPaise >= 2000000) {
      await this.createAmlAlert({
        userId,
        alertType: 'unusual_withdrawal_amount',
        severity: 'high',
        details: { amountPaise },
      });
    }
  }

  async updateResponsibleGaming(params: {
    userId: string;
    selfExcludeDays?: number;
    coolingOffHours?: number;
    dailyDepositLimitPaise?: number;
    dailySpendLimitPaise?: number;
    sessionLimitMinutes?: number;
    closeAccount?: boolean;
  }) {
    const now = Date.now();
    const selfExcludedUntil = params.selfExcludeDays
      ? new Date(now + params.selfExcludeDays * 86400_000).toISOString()
      : null;
    const coolingOffUntil = params.coolingOffHours
      ? new Date(now + params.coolingOffHours * 3600_000).toISOString()
      : null;

    if (params.closeAccount) {
      await this.db.query(`UPDATE users SET account_status = 'closed' WHERE id = $1`, [
        params.userId,
      ]);
    }
    if (selfExcludedUntil) {
      await this.db.query(
        `UPDATE users SET self_excluded_until = $2, account_status = 'self_excluded' WHERE id = $1`,
        [params.userId, selfExcludedUntil],
      );
    }
    if (coolingOffUntil) {
      await this.db.query(`UPDATE users SET cooling_off_until = $2 WHERE id = $1`, [
        params.userId,
        coolingOffUntil,
      ]);
    }
    if (params.dailyDepositLimitPaise !== undefined) {
      await this.db.query(
        `UPDATE users SET daily_deposit_limit_paise = $2 WHERE id = $1`,
        [params.userId, params.dailyDepositLimitPaise],
      );
    }
    if (params.dailySpendLimitPaise !== undefined) {
      await this.db.query(
        `UPDATE users SET daily_spend_limit_paise = $2 WHERE id = $1`,
        [params.userId, params.dailySpendLimitPaise],
      );
    }
    if (params.sessionLimitMinutes !== undefined) {
      await this.db.query(
        `UPDATE users SET session_limit_minutes = $2 WHERE id = $1`,
        [params.userId, params.sessionLimitMinutes],
      );
    }

    await this.recordAuditLog({
      actorId: params.userId,
      actorRole: 'player',
      action: 'responsible_gaming.updated',
      targetType: 'user',
      targetId: params.userId,
      details: { ...params },
    });
  }
}
