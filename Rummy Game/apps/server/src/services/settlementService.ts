import crypto from 'node:crypto';
import type { FeatureFlags } from '../config/env';
import type { DatabaseHandle } from '../db/client';
import { HttpError } from '../middleware/errorHandler';
import type { WalletService } from './walletService';

export interface PayoutSplit {
  userId: string;
  amountPaise: number;
}

export class SettlementService {
  constructor(
    private readonly db: DatabaseHandle,
    private readonly walletService: WalletService,
    private readonly features: FeatureFlags,
  ) {}

  async settleMatch(params: {
    matchId: string;
    participantUserIds: string[];
    totalPoolPaise: number;
    platformFeeBps: number;
    payouts: PayoutSplit[];
    lockedPerUserPaise: Record<string, number>;
    idempotencyKey: string;
  }) {
    if (params.totalPoolPaise > 0 && !this.features.PRIZE_SETTLEMENT_ENABLED) {
      throw new HttpError(403, 'Prize settlement is currently disabled');
    }

    const totalPayout = params.payouts.reduce((s, p) => s + p.amountPaise, 0);
    const platformFeePaise = Math.floor(
      (params.totalPoolPaise * params.platformFeeBps) / 10_000,
    );
    if (totalPayout + platformFeePaise > params.totalPoolPaise) {
      throw new HttpError(400, 'Payouts + platform fee exceed total prize pool');
    }

    return this.db.withTransaction(async client => {
      const existing = await client.query<{ id: string; payout_paise: number }>(
        `SELECT id, payout_paise FROM match_settlements
         WHERE match_id = $1 OR idempotency_key = $2`,
        [params.matchId, params.idempotencyKey],
      );
      if (existing.rows.length > 0) {
        return { settlement: existing.rows[0], deduplicated: true };
      }

      // Release locked funds from all participants
      for (const userId of params.participantUserIds) {
        const locked = params.lockedPerUserPaise[userId] ?? 0;
        if (locked > 0) {
          await this.walletService.applyMutationInTx(client, {
            userId,
            txType: 'match_settlement_debit',
            amountPaise: locked,
            referenceId: params.matchId,
            idempotencyKey: `settle_unlock:${params.matchId}:${userId}`,
            deltaLockedPaise: -locked,
            status: 'completed',
            metadata: { matchId: params.matchId, reason: 'match_settlement' },
          });
        }
      }

      // Credit winner(s)
      for (const split of params.payouts) {
        if (split.amountPaise > 0) {
          await this.walletService.applyMutationInTx(client, {
            userId: split.userId,
            txType: 'prize_credit',
            amountPaise: split.amountPaise,
            referenceId: params.matchId,
            idempotencyKey: `settle_prize:${params.matchId}:${split.userId}`,
            deltaAvailablePaise: split.amountPaise,
            status: 'completed',
            metadata: { matchId: params.matchId, totalPoolPaise: params.totalPoolPaise },
          });
        }
      }

      const settlementId = `stl_${crypto.randomUUID()}`;
      const primaryWinnerId = params.payouts[0]?.userId ?? null;
      await client.query(
        `INSERT INTO match_settlements (
          id, match_id, total_pool_paise, platform_fee_paise, payout_paise, winner_id, idempotency_key
        ) VALUES ($1,$2,$3,$4,$5,$6,$7)`,
        [
          settlementId,
          params.matchId,
          params.totalPoolPaise,
          platformFeePaise,
          totalPayout,
          primaryWinnerId,
          params.idempotencyKey,
        ],
      );

      await client.query(
        `UPDATE matches
         SET status = 'completed', settlement_status = 'settled', winner_id = $2, ended_at = NOW()
         WHERE id = $1`,
        [params.matchId, primaryWinnerId],
      );

      return {
        settlement: {
          id: settlementId,
          match_id: params.matchId,
          total_pool_paise: params.totalPoolPaise,
          platform_fee_paise: platformFeePaise,
          payout_paise: totalPayout,
          winner_id: primaryWinnerId,
        },
        deduplicated: false,
      };
    });
  }

  async cancelAndRefundMatch(params: {
    matchId: string;
    lockedPerUserPaise: Record<string, number>;
    reason: string;
  }) {
    return this.db.withTransaction(async client => {
      const matchRes = await client.query<{ status: string; settlement_status: string }>(
        `SELECT status, settlement_status FROM matches WHERE id = $1`,
        [params.matchId],
      );
      if (matchRes.rows.length > 0 && matchRes.rows[0].settlement_status === 'refunded') {
        return { refunded: true, deduplicated: true };
      }

      for (const [userId, locked] of Object.entries(params.lockedPerUserPaise)) {
        if (locked > 0) {
          await this.walletService.applyMutationInTx(client, {
            userId,
            txType: 'match_entry_refund',
            amountPaise: locked,
            referenceId: params.matchId,
            idempotencyKey: `cancel_refund:${params.matchId}:${userId}`,
            deltaAvailablePaise: locked,
            deltaLockedPaise: -locked,
            status: 'reversed',
            metadata: { matchId: params.matchId, reason: params.reason },
          });
        }
      }

      await client.query(
        `UPDATE matches
         SET status = 'cancelled', settlement_status = 'refunded', ended_at = NOW()
         WHERE id = $1`,
        [params.matchId],
      );

      return { refunded: true, deduplicated: false };
    });
  }
}
