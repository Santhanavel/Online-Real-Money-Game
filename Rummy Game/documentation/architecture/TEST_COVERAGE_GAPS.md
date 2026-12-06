# Test Coverage Gaps — RoyalDeck Rummy

**Date:** 2026-11-26  
**Current Passing Suite:** `shared` (5/5), `backend` (5/5), `mobile` (1/1)

---

## Identified Coverage Gaps

| Area | Severity | Missing Automated Test |
| :--- | :--- | :--- |
| **Forged `declare` Hand** | **Critical** | `POST /tables/:id/action` with `declare` containing cards not in `player.hand` must fail (`400`). |
| **All-Joker & Duplicate Card IDs** | **Critical** | `validateHandDeclaration` rejecting duplicate `card.id` across groups and all-joker melds. |
| **Toss Rank Ordering** | **High** | Verifying Ace-high card rank (not seat index) decides toss winner and first actor. |
| **Closed Pile Reshuffle** | **High** | Exhausting `closedPile` and verifying `openPile` reshuffle preserves 106 cards. |
| **Multi-Deal Pool 101 & 201** | **High** | Full Deal 1 → Scoreboard → Elimination (`>=101` / `>=201`) → Rejoin (`<=79` / `<=174`) → Split Vote → Settlement. |
| **WebSocket Auth & Masking** | **High** | Real `ws` connection tests: missing/invalid JWT rejected (`4001`), room broadcast masks opponent hands. |
| **Concurrent Withdrawal Review** | **High** | Parallel `reviewWithdrawal` calls on same `withdrawalId` ensuring only 1 succeeds and no double reversal. |
| **Cumulative 24h Deposit Limit** | **High** | Two deposits within 24h exceeding `daily_deposit_limit_paise` rejected on second request. |
| **Admin RBAC & Audit Logs** | **High** | `player` JWT rejected (`403`) on all `/admin/*` endpoints; `admin` actions emit `audit_logs` rows. |
| **Mobile Screens & Maestro E2E** | **Medium** | RNTL tests for `LoginScreen`, `OtpScreen`, `GameTableScreen`, `WalletScreen`, plus physical-device Maestro flows. |
