# Security Audit Report — RoyalDeck Rummy

**Date:** 2026-11-26  
**Scope:** Authentication, Authorization, API & WebSocket Security, Secrets, Compliance & Client Trust Boundaries

---

## Finding SEC-01 — Client-Supplied Hand Accepted Without Server Inventory Verification
- **Severity:** **Critical**
- **File & Function:** `backend/src/services/gameRoomManager.ts` → `GameRoomManager.declareHand` (lines 333–353); `backend/src/routes/tables.ts` (lines 175–176)
- **Exact Technical Issue:** `declareHand` passes client-supplied `groups` (`body.groups`) straight to `validateHandDeclaration(groups, room.state.jokerConfig)` without verifying that the multiset of `card.id` values across `groups` equals the exact 13 `card.id` values currently held in `player.hand` on the server.
- **Reproduction Scenario:** A player joins a cash table, receives 13 random cards, draws a card, and sends `POST /tables/:id/action` with `{"action":"declare","groups":[/* 13 fabricated valid cards */]}`. The server marks them winner and settles the prize pool.
- **Potential Impact:** Complete theft of match prize pools via trivial API payload spoofing.
- **Recommended Remediation:** Before calling `validateHandDeclaration`, verify `room.state.phase === 'in_progress'`, `player.hand.length === 13` (after closing discard), no duplicate `card.id`s in `groups`, and `Set(groupCardIds) === Set(player.hand.map(c => c.id))`, resolving cards from `player.hand` rather than trusting client card objects.
- **Required Automated Test:** `POST /tables/:id/action` with `declare` containing fabricated `card.id`s not in `player.hand` must return HTTP `400` and NOT declare a win.

---

## Finding SEC-02 — In-Memory OTP Store Without Expiration or Brute-Force Lockout
- **Severity:** **High**
- **File & Function:** `backend/src/routes/auth.ts` → `createAuthRouter` (`/auth/request-otp`, `/auth/verify-otp`, lines 22, 27–30, 67–75)
- **Exact Technical Issue:** `pendingOtps` is an in-memory `Map<string, string>` with no TTL expiration, no per-phone failed-attempt counter/lockout, and in `sandboxMode` always sets OTP `'1234'`.
- **Reproduction Scenario:** An attacker can brute-force all 9,000 4-digit OTPs against `/auth/verify-otp` (global rate limit is 300 req/min, allowing full exhaustion in ~30 minutes) or lose all pending OTPs on server restart.
- **Potential Impact:** Account takeover via OTP brute-force; broken login across horizontally scaled instances.
- **Recommended Remediation:** Persist hashed OTPs with a 5-minute TTL and `attempts <= 5` lockout in PostgreSQL/Redis; enforce strict per-phone + per-IP rate limiting on `/auth/verify-otp`; fail startup if `SANDBOX_MODE=true` when `NODE_ENV=production`.
- **Required Automated Test:** 5 consecutive invalid OTP attempts lock the OTP and return `429`/`401` even if the 6th attempt uses the originally valid OTP.

---

## Finding SEC-03 — Mobile Auth Fallback Bypasses Failed OTP Into Authenticated State
- **Severity:** **High**
- **File & Function:** `mobile/src/screens/OtpScreen.tsx` → `handleVerify` (lines 20–45)
- **Exact Technical Issue:** The `catch` block around `apiRequest('/auth/verify-otp')` calls `setAuthSession({ token: 'sandbox-preview-token', ... })` on any error (including `401 Invalid OTP` or network failure), transitioning the user into `MainNavigator`.
- **Reproduction Scenario:** User enters wrong OTP `9999`; backend returns `401 Invalid OTP`; mobile app catches error and logs user into the Lobby anyway.
- **Potential Impact:** Broken authentication UX and false-positive security state on client.
- **Recommended Remediation:** Remove the `catch` auth bypass; display the server error message on `401` and only allow an explicit dev-only `__DEV__` preview button if desired.
- **Required Automated Test:** Jest/RNTL test verifying `OtpScreen` stays on `Otp` and displays an error when `/auth/verify-otp` rejects with `401`.

---

## Finding SEC-04 — Non-Empty Fallback Secrets in Production Configuration
- **Severity:** **High**
- **File & Function:** `backend/src/config/env.ts` → `env` (lines 28–30)
- **Exact Technical Issue:** `jwtSecret` and `paymentWebhookSecret` default to hardcoded development strings (`'dev-only-change-in-production-jwt-secret'`, `'dev-only-sandbox-webhook-secret'`) without a startup guard in production.
- **Reproduction Scenario:** Deploying with `NODE_ENV=production` while forgetting `JWT_SECRET` or `PAYMENT_WEBHOOK_SECRET` leaves the app signing JWTs and verifying webhooks with publicly known strings.
- **Potential Impact:** Forged admin/player JWTs and forged payment webhooks.
- **Recommended Remediation:** Throw a fatal startup error if `NODE_ENV === 'production'` and `JWT_SECRET` or `PAYMENT_WEBHOOK_SECRET` is unset or matches dev defaults.
- **Required Automated Test:** Unit test asserting `loadConfig()` throws when `NODE_ENV=production` without explicit secrets.

---

## Finding SEC-05 — Responsible Gaming Limits Partially Unenforced
- **Severity:** **High**
- **File & Function:** `backend/src/services/depositService.ts` → `initiateDeposit` (lines 63–65); `backend/src/routes/tables.ts` → `assertEligibility` (lines 39–77)
- **Exact Technical Issue:** `daily_deposit_limit_paise` only checks `params.amountPaise > daily_deposit_limit_paise` per single request instead of summing all deposits in the last 24 hours; `daily_spend_limit_paise` and `session_limit_minutes` are stored in `users` but never checked on table join.
- **Reproduction Scenario:** A player sets a ₹1,000 daily deposit limit and executes five ₹1,000 deposits in 1 minute (₹5,000 total).
- **Potential Impact:** Regulatory non-compliance for responsible gaming enforcement.
- **Recommended Remediation:** Query 24h cumulative `ledger_transactions` (`tx_type IN ('deposit_pending','deposit_credit')`) inside `initiateDeposit` and 24h `match_entry_reserve` sum inside `assertEligibility`.
- **Required Automated Test:** Integration test verifying two ₹600 deposits within 24h fail on the second attempt when `daily_deposit_limit_paise = 100000`.
