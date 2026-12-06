# Final Remediation Roadmap — RoyalDeck Rummy

**Date:** 2026-11-26  
**Objective:** Ordered remediation plan before physical-device beta or any real-money activation.

---

## Phase 1 — Critical Security & Engine Correctness (Immediate Blockers)
1. **Fix `GameRoomManager.declareHand` (`SEC-01`):** Verify `phase === 'in_progress'`, `turn.phase === 'discard'` (or `hand.length === 14` with `closingDiscardId`), no duplicate `card.id`s, and exact 1:1 match against server `player.hand`.
2. **Fix `shared/` Sequence/Set Joker & Duplicate Card Checks (`ENG-01`):** Reject duplicate `card.id`s in `validateHandDeclaration` and require minimum non-joker cards in `validateSequence` / `isValidSet`.
3. **Fail-Fast Production Secrets (`SEC-04`):** Reject startup in `NODE_ENV=production` if `JWT_SECRET`, `PAYMENT_WEBHOOK_SECRET`, or `SANDBOX_MODE=true` is misconfigured.

## Phase 2 — Fairness, Financial Integrity & Compliance
4. **Fix Toss Rank & First-Turn Logic (`ENG-02`) & Closed-Pile Reshuffle (`ENG-03`).**
5. **Enforce `FOR UPDATE` on `payment_orders` / `withdrawals` (`FIN-01`) & Full Ledger Reconciliation (`FIN-02`).**
6. **Add `002_indexes.sql` (`FIN-04`) and `refunded` Webhook Handling (`FIN-03`).**
7. **Persist OTPs with TTL/Lockout (`SEC-02`) & Enforce 24h Cumulative Deposit/Spend Limits (`SEC-05`).**

## Phase 3 — Real-Time Multiplayer & Mobile Wiring
8. **Add WebSocket Room Broadcasts (`MP-02`), Server Turn/Waiting Timers, and Match State Persistence (`MP-01`).**
9. **Remove `OtpScreen` Auth Fallback (`SEC-03`) and Wire Mobile `WaitingRoom`, `GameTable`, `Scoreboard`, `Results`, `Wallet` (`MP-03`, `MP-04`) to Live Backend APIs & WebSockets.**

## Phase 4 — Verification & Physical Device Sign-Off
10. **Implement all missing tests in `TEST_COVERAGE_GAPS.md`.**
11. **Connect physical Android device, run `app-debug.apk` + Maestro E2E flows, and verify against live PostgreSQL.**
