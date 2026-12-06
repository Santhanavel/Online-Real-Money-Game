# Multiplayer & Mobile Integration Audit Report — RoyalDeck Rummy

**Date:** 2026-11-26  
**Scope:** `gameRoomManager.ts`, `ws/socketServer.ts`, `routes/tables.ts`, `mobile/src/screens/*`, `mobile/src/services/apiClient.ts`

---

## Finding MP-01 — In-Memory Room State, No Turn/Waiting Timers & No Crash Recovery
- **Severity:** **High**
- **File & Function:** `backend/src/services/gameRoomManager.ts` → `GameRoomManager` (lines 30–31, 94, 265–271)
- **Exact Technical Issue:** Active match state (`rooms = new Map<string, RoomRecord>()`) lives purely in process memory. A server restart wipes all active hands and turn state while `matches` rows remain `'in_progress'` in PostgreSQL. Furthermore, `waitingTimeoutSeconds` (`30s`) and turn timers (`24s` primary + `45s` extra) are never scheduled on the server to cancel stalled waiting rooms or auto-drop/auto-discard disconnected players.
- **Reproduction Scenario:** Start a 2-player cash match; restart the backend process or let a player disconnect indefinitely. Neither waiting-room refund nor turn timeout fires.
- **Potential Impact:** Locked player funds in abandoned matches and non-responsive tables.
- **Recommended Remediation:** Persist serialized match snapshots to PostgreSQL/Redis on state transitions, add a waiting-room timeout sweeper calling `cancelAndRefundMatch`, and enforce server-side turn timers with auto-discard / auto-drop after 3 consecutive timeouts.
- **Required Automated Test:** Timer-driven integration test verifying waiting-room expiration triggers `cancelAndRefundMatch` and restores player `available_balance_paise`.

---

## Finding MP-02 — WebSocket Server Lacks Real-Time Broadcast Push on Room Events
- **Severity:** **High**
- **File & Function:** `backend/src/ws/socketServer.ts` → `attachWebSocketServer` (lines 36–55)
- **Exact Technical Issue:** `socketServer.ts` sends `room:state` once on `room:subscribe`, but `GameRoomManager` does not broadcast sanitized per-player `room:state` updates when another player joins, draws, discards, drops, declares, or disconnects.
- **Reproduction Scenario:** Two clients subscribe via `/ws` to `tbl_123`. Player 1 discards a card via `POST /tables/tbl_123/action`; Player 2 never receives a WebSocket push.
- **Potential Impact:** Clients must poll `/tables/:id/state` instead of receiving real-time multiplayer updates.
- **Recommended Remediation:** Add an event emitter / room-subscription registry in `socketServer.ts` so every mutation in `GameRoomManager` pushes `getSanitizedStateForPlayer(tableId, socket.userId)` to each connected socket in that room.
- **Required Automated Test:** Two-client `ws` integration test verifying Player 2 receives `room:state` immediately when Player 1 discards, with Player 1's hand still masked (`[]`).

---

## Finding MP-03 — Mobile Gameplay, Waiting Room, Scoreboard & Results Use Local Mock State
- **Severity:** **High**
- **File & Function:** `mobile/src/screens/GameTableScreen.tsx` (lines 20–76), `WaitingRoomScreen.tsx` (lines 14–22), `ScoreboardScreen.tsx`, `ResultsScreen.tsx`
- **Exact Technical Issue:** `GameTableScreen` initializes `hand` from a hardcoded `INITIAL_HAND` array and mutates local React state instead of fetching `/tables/:id/state`, connecting to `/ws`, or calling `/tables/:id/action`. `WaitingRoomScreen` runs a local 3-second countdown regardless of server seat count.
- **Reproduction Scenario:** Launch mobile app, join a table, and tap Closed Deck or Discard: no network request is sent to the backend.
- **Potential Impact:** Mobile app cannot play actual multiplayer games with another device yet.
- **Recommended Remediation:** Wire `WaitingRoomScreen`, `GameTableScreen`, `ScoreboardScreen`, and `ResultsScreen` to `/tables/:id/state`, `/tables/:id/action`, and authenticated WebSocket `/ws?token=...` updates.
- **Required Automated Test:** Mobile integration test mocking `fetch`/`WebSocket` verifying `GameTableScreen` dispatches `draw_closed` and `discard` actions to `/tables/:id/action`.

---

## Finding MP-04 — Mobile Wallet/Transactions Not Fetched on Focus & Hardcoded Emulator URL
- **Severity:** **Medium**
- **File & Function:** `mobile/src/screens/WalletScreen.tsx`, `TransactionHistoryScreen.tsx`, `mobile/src/services/apiClient.ts` (lines 3–4)
- **Exact Technical Issue:** `WalletScreen` and `TransactionHistoryScreen` only read initial Zustand state without calling `GET /wallet` or `GET /wallet/transactions`, and `apiClient.ts` hardcodes `http://10.0.2.2:4100` (Android emulator loopback, unreachable on physical devices without `adb reverse` or configurable base URL).
- **Recommended Remediation:** Fetch `/wallet` and `/wallet/transactions` on screen focus and make `API_BASE_URL` configurable via env/dev settings.
- **Required Automated Test:** RNTL test verifying `WalletScreen` fetches `/wallet` on mount and renders server balances.
