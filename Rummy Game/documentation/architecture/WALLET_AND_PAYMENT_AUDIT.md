# Wallet, Ledger & Payment Audit Report — RoyalDeck Rummy

**Date:** 2026-11-26  
**Scope:** `walletService.ts`, `paymentProvider.ts`, `depositService.ts`, `withdrawalService.ts`, `settlementService.ts`, `001_initial_schema.sql`

---

## Finding FIN-01 — Missing `SELECT ... FOR UPDATE` on `payment_orders` and `withdrawals`
- **Severity:** **High**
- **File & Function:** `backend/src/services/depositService.ts` → `handleWebhook` (lines 141–158); `backend/src/services/withdrawalService.ts` → `reviewWithdrawal` (lines 120–134)
- **Exact Technical Issue:** `wallets` is locked `FOR UPDATE` inside `applyMutationInTx`, but `payment_orders` and `withdrawals` are read without `FOR UPDATE`. Under concurrent requests on real PostgreSQL, two transactions can both read `status = 'initiated'` or `'pending_approval'` before either updates.
- **Reproduction Scenario:** Two concurrent admin approvals on the same `withdrawalId` on PostgreSQL both pass `wd.status !== 'pending_approval'` and race until `ledger_transactions.idempotency_key` rejects one.
- **Potential Impact:** Unnecessary transaction rollbacks and `500`/unique-constraint errors instead of clean `409` or deduplicated responses.
- **Recommended Remediation:** Add `FOR UPDATE` (when `!this.db.isInMemory`) to `SELECT ... FROM payment_orders` and `SELECT ... FROM withdrawals`.
- **Required Automated Test:** Concurrent `Promise.all` calls to `reviewWithdrawal` on the same `withdrawalId` ensuring exactly 1 succeeds and the other returns `409`.

---

## Finding FIN-02 — Settlement Does Not Record Platform Fee Ledger Entry & `reconcileWallet` Omits Locked Balance
- **Severity:** **High**
- **File & Function:** `backend/src/services/settlementService.ts` → `settleMatch` (lines 51–81); `backend/src/services/walletService.ts` → `reconcileWallet` (lines 212–235)
- **Exact Technical Issue:** `settleMatch` unlocks `locked_balance_paise` from each participant (`txType: 'platform_fee'`, even for the full entry fee!) and credits `payoutPaise` to winners, without separating the entry-fee consumption from the house `platformFeePaise` credit. Additionally, `reconcileWallet` only verifies `available_balance_paise` and does not verify `SUM(new_locked - prev_locked) === wallet.locked_balance_paise`.
- **Reproduction Scenario:** A 2-player ₹100 match settles ₹180 to winner and ₹20 platform fee; querying `ledger_transactions` by `tx_type = 'platform_fee'` shows `₹200` (both entry fees) instead of `₹20`.
- **Potential Impact:** Inaccurate financial reporting and incomplete automated reconciliation.
- **Recommended Remediation:** Use `txType: 'match_entry_consume'` for unlocking participant entry stakes, record a dedicated house/platform ledger entry for `platformFeePaise`, and assert both `available` and `locked` delta sums in `reconcileWallet`.
- **Required Automated Test:** Reconciliation test verifying `available`, `locked`, and `totalPool === payouts + platformFee` across multi-player matches.

---

## Finding FIN-03 — Deposit Webhook Lacks `refunded` State Transition & Timestamp Freshness Check
- **Severity:** **Medium**
- **File & Function:** `backend/src/services/depositService.ts` → `handleWebhook` (lines 10–15, 132–206)
- **Exact Technical Issue:** `DepositWebhookPayload.status` only handles `'succeeded' | 'failed'`; provider-initiated refunds (`'refunded'`) and webhook timestamp replay windows are not handled.
- **Recommended Remediation:** Add `'refunded'` handling (atomically debiting/reconciling if eligible or flagging manual review if already wagered) and validate webhook `timestamp` tolerance.
- **Required Automated Test:** Webhook test for `'failed'` and `'refunded'` transitions ensuring `pending_deposit_paise` returns to `0`.

---

## Finding FIN-04 — PostgreSQL Schema Missing Operational Indexes & `provider_payment_id` Uniqueness
- **Severity:** **Medium**
- **File & Function:** `backend/src/db/migrations/001_initial_schema.sql` (lines 30–75, 127–136)
- **Exact Technical Issue:** No secondary indexes exist on `ledger_transactions(user_id, created_at DESC)`, `payment_orders(user_id)`, `withdrawals(user_id, status)`, `aml_alerts(status)`, or `audit_logs(created_at DESC)`, and `payment_orders.provider_payment_id` is not `UNIQUE`.
- **Recommended Remediation:** Add a `002_indexes.sql` migration with the above indexes and a partial unique index on `payment_orders(provider, provider_payment_id) WHERE provider_payment_id IS NOT NULL`.
- **Required Automated Test:** Migration test against PostgreSQL/`pg-mem` verifying index creation and duplicate `provider_payment_id` rejection.
