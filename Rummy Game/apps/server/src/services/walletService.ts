import crypto from 'node:crypto';
import type { DatabaseHandle, Queryable } from '../db/client';
import { HttpError } from '../middleware/errorHandler';

export type LedgerTxType =
  | 'deposit_pending'
  | 'deposit_credit'
  | 'deposit_failed'
  | 'withdrawal_lock'
  | 'withdrawal_settled'
  | 'withdrawal_reversal'
  | 'match_entry_reserve'
  | 'match_entry_refund'
  | 'match_settlement_debit'
  | 'prize_credit'
  | 'platform_fee'
  | 'rejoin_fee';

export interface WalletRecord {
  user_id: string;
  currency: string;
  available_balance_paise: number;
  locked_balance_paise: number;
  pending_deposit_paise: number;
  pending_withdrawal_paise: number;
}

export interface LedgerTransactionRecord {
  id: string;
  user_id: string;
  tx_type: LedgerTxType;
  amount_paise: number;
  currency: string;
  reference_id: string;
  idempotency_key: string;
  prev_available_paise: number;
  new_available_paise: number;
  prev_locked_paise: number;
  new_locked_paise: number;
  status: 'pending' | 'completed' | 'failed' | 'reversed';
  metadata_json: string;
  created_at: string;
}

export interface LedgerMutationInput {
  userId: string;
  txType: LedgerTxType;
  amountPaise: number;
  referenceId: string;
  idempotencyKey: string;
  deltaAvailablePaise?: number;
  deltaLockedPaise?: number;
  deltaPendingDepositPaise?: number;
  deltaPendingWithdrawalPaise?: number;
  status: 'pending' | 'completed' | 'failed' | 'reversed';
  metadata?: Record<string, unknown>;
}

function toNum(v: unknown): number {
  return Number(v ?? 0);
}

export class WalletService {
  constructor(private readonly db: DatabaseHandle) {}

  async getWallet(userId: string): Promise<WalletRecord> {
    const res = await this.db.query<WalletRecord>(
      `SELECT user_id, currency, available_balance_paise, locked_balance_paise,
              pending_deposit_paise, pending_withdrawal_paise
       FROM wallets WHERE user_id = $1`,
      [userId],
    );
    if (res.rows.length === 0) {
      throw new HttpError(404, 'Wallet not found');
    }
    const row = res.rows[0];
    return {
      user_id: row.user_id,
      currency: row.currency,
      available_balance_paise: toNum(row.available_balance_paise),
      locked_balance_paise: toNum(row.locked_balance_paise),
      pending_deposit_paise: toNum(row.pending_deposit_paise),
      pending_withdrawal_paise: toNum(row.pending_withdrawal_paise),
    };
  }

  async getLedgerHistory(userId: string, limit = 50): Promise<LedgerTransactionRecord[]> {
    const res = await this.db.query<LedgerTransactionRecord>(
      `SELECT id, user_id, tx_type, amount_paise, currency, reference_id, idempotency_key,
              prev_available_paise, new_available_paise, prev_locked_paise, new_locked_paise,
              status, metadata_json, created_at
       FROM ledger_transactions
       WHERE user_id = $1
       ORDER BY created_at DESC
       LIMIT $2`,
      [userId, limit],
    );
    return res.rows.map(r => ({
      ...r,
      amount_paise: toNum(r.amount_paise),
      prev_available_paise: toNum(r.prev_available_paise),
      new_available_paise: toNum(r.new_available_paise),
      prev_locked_paise: toNum(r.prev_locked_paise),
      new_locked_paise: toNum(r.new_locked_paise),
    }));
  }

  async applyMutationInTx(
    client: Queryable,
    input: LedgerMutationInput,
  ): Promise<{ tx: LedgerTransactionRecord; wallet: WalletRecord; deduplicated: boolean }> {
    if (!Number.isInteger(input.amountPaise) || input.amountPaise < 0) {
      throw new HttpError(400, 'Invalid ledger amount');
    }

    const existingTx = await client.query<LedgerTransactionRecord>(
      `SELECT id, user_id, tx_type, amount_paise, currency, reference_id, idempotency_key,
              prev_available_paise, new_available_paise, prev_locked_paise, new_locked_paise,
              status, metadata_json, created_at
       FROM ledger_transactions
       WHERE idempotency_key = $1`,
      [input.idempotencyKey],
    );

    const lockClause = this.db.isInMemory ? '' : ' FOR UPDATE';
    const walletRes = await client.query<WalletRecord>(
      `SELECT user_id, currency, available_balance_paise, locked_balance_paise,
              pending_deposit_paise, pending_withdrawal_paise
       FROM wallets
       WHERE user_id = $1${lockClause}`,
      [input.userId],
    );
    if (walletRes.rows.length === 0) {
      throw new HttpError(404, 'Wallet not found');
    }

    const current = walletRes.rows[0];
    const currentWallet: WalletRecord = {
      user_id: current.user_id,
      currency: current.currency,
      available_balance_paise: toNum(current.available_balance_paise),
      locked_balance_paise: toNum(current.locked_balance_paise),
      pending_deposit_paise: toNum(current.pending_deposit_paise),
      pending_withdrawal_paise: toNum(current.pending_withdrawal_paise),
    };

    if (existingTx.rows.length > 0) {
      return {
        tx: existingTx.rows[0],
        wallet: currentWallet,
        deduplicated: true,
      };
    }

    const nextAvailable =
      currentWallet.available_balance_paise + (input.deltaAvailablePaise ?? 0);
    const nextLocked =
      currentWallet.locked_balance_paise + (input.deltaLockedPaise ?? 0);
    const nextPendingDeposit =
      currentWallet.pending_deposit_paise + (input.deltaPendingDepositPaise ?? 0);
    const nextPendingWithdrawal =
      currentWallet.pending_withdrawal_paise +
      (input.deltaPendingWithdrawalPaise ?? 0);

    if (
      nextAvailable < 0 ||
      nextLocked < 0 ||
      nextPendingDeposit < 0 ||
      nextPendingWithdrawal < 0
    ) {
      throw new HttpError(409, 'Insufficient wallet balance');
    }

    await client.query(
      `UPDATE wallets
       SET available_balance_paise = $2,
           locked_balance_paise = $3,
           pending_deposit_paise = $4,
           pending_withdrawal_paise = $5,
           updated_at = NOW()
       WHERE user_id = $1`,
      [
        input.userId,
        nextAvailable,
        nextLocked,
        nextPendingDeposit,
        nextPendingWithdrawal,
      ],
    );

    const txId = `tx_${crypto.randomUUID()}`;
    const metadataJson = JSON.stringify(input.metadata ?? {});
    await client.query(
      `INSERT INTO ledger_transactions (
        id, user_id, tx_type, amount_paise, currency, reference_id, idempotency_key,
        prev_available_paise, new_available_paise, prev_locked_paise, new_locked_paise,
        status, metadata_json
      ) VALUES ($1,$2,$3,$4,$5,$6,$7,$8,$9,$10,$11,$12,$13)`,
      [
        txId,
        input.userId,
        input.txType,
        input.amountPaise,
        currentWallet.currency,
        input.referenceId,
        input.idempotencyKey,
        currentWallet.available_balance_paise,
        nextAvailable,
        currentWallet.locked_balance_paise,
        nextLocked,
        input.status,
        metadataJson,
      ],
    );

    const inserted = await client.query<LedgerTransactionRecord>(
      `SELECT id, user_id, tx_type, amount_paise, currency, reference_id, idempotency_key,
              prev_available_paise, new_available_paise, prev_locked_paise, new_locked_paise,
              status, metadata_json, created_at
       FROM ledger_transactions WHERE id = $1`,
      [txId],
    );

    return {
      tx: inserted.rows[0],
      wallet: {
        ...currentWallet,
        available_balance_paise: nextAvailable,
        locked_balance_paise: nextLocked,
        pending_deposit_paise: nextPendingDeposit,
        pending_withdrawal_paise: nextPendingWithdrawal,
      },
      deduplicated: false,
    };
  }

  async reserveMatchEntry(
    userId: string,
    matchId: string,
    amountPaise: number,
    idempotencyKey: string,
  ) {
    return this.db.withTransaction(client =>
      this.applyMutationInTx(client, {
        userId,
        txType: 'match_entry_reserve',
        amountPaise,
        referenceId: matchId,
        idempotencyKey,
        deltaAvailablePaise: -amountPaise,
        deltaLockedPaise: amountPaise,
        status: 'completed',
        metadata: { matchId },
      }),
    );
  }

  async refundMatchEntry(
    userId: string,
    matchId: string,
    amountPaise: number,
    idempotencyKey: string,
  ) {
    return this.db.withTransaction(client =>
      this.applyMutationInTx(client, {
        userId,
        txType: 'match_entry_refund',
        amountPaise,
        referenceId: matchId,
        idempotencyKey,
        deltaAvailablePaise: amountPaise,
        deltaLockedPaise: -amountPaise,
        status: 'reversed',
        metadata: { matchId },
      }),
    );
  }

  async reconcileWallet(userId: string): Promise<{
    consistent: boolean;
    walletAvailablePaise: number;
    ledgerDeltaSumPaise: number;
  }> {
    const wallet = await this.getWallet(userId);
    const res = await this.db.query<{
      prev_available_paise: number;
      new_available_paise: number;
    }>(
      `SELECT prev_available_paise, new_available_paise
       FROM ledger_transactions WHERE user_id = $1`,
      [userId],
    );
    const deltaSum = res.rows.reduce(
      (sum, row) =>
        sum + (toNum(row.new_available_paise) - toNum(row.prev_available_paise)),
      0,
    );
    return {
      consistent: deltaSum === wallet.available_balance_paise,
      walletAvailablePaise: wallet.available_balance_paise,
      ledgerDeltaSumPaise: deltaSum,
    };
  }
}
