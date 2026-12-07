# REA Toss & Reseating Forensic Analysis & RoyalDeck Comparison

**Date:** 2026-12-06  
**Authoritative Reference:** `rea/extracted-assets/scripts/js-modules/` (`module_1036.js`, `module_1039.js`, `module_1087.js`, `module_1122.js`, `module_1614.js`, `module_1660.js`, `module_1670.js`, `module_1676.js`, `module_1679.js`, `module_1680.js`)

---

## 1. REA Toss Implementation Analysis
- **When toss starts (`module_1036.js`, `module_1087.js`):** Triggered once at match start (`GAME_TABLE_STATES.toss`, before Deal 1 `running`). On subsequent deals (`dealCount >= 1` in Pool), toss is **not** repeated.
- **Participants & data (`module_1077.js`, `module_1670.js`):** `toss: { currentTimer: { baseTime, timerType }, currentTimerExpiry, tossCards: [{ userId, tossCard, position }], tossWinnerId }`. Observers/empty seats receive `{ tossCard: '', userId, position }`.
- **Winner & ties:** Server determines `tossWinnerId` and broadcasts `tossCards` + `tossWinnerId` in `start_game_response` / `toss` state (`module_1087.js`, `module_1090.js`).
- **Toss UI & animation (`module_1670.js`, `module_1679.js`):**
  - `module_1670.js` counts down `G = baseTime / 1000` (1s interval).
  - Each seated player's `tossCard` is positioned at `getRestPlayerTossCardsWithCoordinates` (under/beside their seat) and `me` at bottom-center.
  - When `G === 0` (countdown completes), `setTossWinnerAnnounced(tableId)` is dispatched, the **`TOSS WON`** badge (`tossWonOverlay` / `toss_won.png` in `module_1122.js`) renders on `tossWinnerId === userId`, and `module_1679.js` plays `GAMEPLAY_SOUND_KEYS.TossWin`.
- **Disconnect / inactive during toss (`module_1087.js`):** `scheduleResponseHealer(this.refreshTable, l.baseTime)` refreshes table state if the toss timer expires while backgrounded or disconnected.

## 2. REA Seating & Reseating Implementation Analysis
- **Seat separation & anti-clockwise order (`module_1660.js`):**
  - `separateMeAndRestPlayers(playerList, myId, key, tableId)` sorts players by `position`, locates `myId` (`o[0]`), prepends players before `myId` into `s` (`s.unshift(t)`), prepends players after `myId` into `u` (`u.unshift(t)`), and returns `[me, [...s, ...u]]`.
  - Mapped left-to-right onto `PLAYER_COORDINATES[rest.length]` (`module_1614.js`: `1:[50]`, `2:[25,75]`, `3:[20,50,80]`, `4:[15,35,65,85]`, `5:[15,30,50,70,85]`), this places the player immediately after `me` on the **right** (`85%`) and proceeds **anti-clockwise** around the top rim to `15%`.
- **Table & seat rendering (`module_1676.js`):**
  - Renders `R.map(t => <Animated.View key={t.id} style={playerViewContainer}>...)` keyed by stable player ID `t.id` whenever `playerList` or `observers` changes.
  - Note: `module_1676.js` does **not** re-sort by toss winner; `tossWinnerId` only determines who acts first (`firstActorIndex`), not physical seat order.

## 3. REA Elimination Integration Analysis
- In Pool Rummy (`module_1032.js`, `module_1676.js`), eliminated players are removed from the active seat list on the next deal, and `getRestPlayersWithCoordinates(s)` recalculates `PLAYER_COORDINATES[remainingCount]` (`5 → 4 → 3 → 2 → 1`), compacting seats symmetrically around the top rim.
- Dropped players stay seated for the current deal with `Dropped` status (`module_1679.js`: `USER_STATUS.Dropped` plays `playerDrop` sound and dims/overlays the seat).

## 4. REA Animation Lifecycle Analysis
- **Toss:** Triggered only in `GAME_TABLE_STATES.toss`, timed by `toss.currentTimer.baseTime`, announces `TOSS WON` + `TossWin` sound at `G === 0`.
- **Seat transitions:** Keyed by stable `t.id` in `Animated.View` (`module_1676.js`).
- **Sound & turn transitions (`module_1679.js`):** Plays `MyPlayerTurn` / `OtherPlayerTurn` / `graceTimer` on turn/timer-type changes while `running <= state < settlement`.

## 5. Current RoyalDeck Implementation Audit & 6. Exact Behaviour Differences

| Behaviour | Original REA | Current RoyalDeck | Required Change |
|---|---|---|---|
| Initial toss | `GAME_TABLE_STATES.toss` shows each player's toss card, `TOSS WON` badge + `TossWin` sound (`module_1670.js`) | Backend `GameRoomManager` computes `toss`, but mobile `GameTableScreen` & `localBotRummy` do not store `tossCards` or render the Toss stage | Store `tossCards`, `tossWinnerId`, `tossDeadlineAt`, `lastTossDealShown` in `LocalMatchState`; map `server.toss.drawnCards` in `onlineMultiplayerClient.ts`; render synchronized Toss cards + `TOSS WON` badge in `GameTableScreen.tsx` |
| Toss winner | Determines first actor (`firstActorIndex`), unmasks names, does not reorder seats | Backend sets `firstActorIndex` & unmasks names; mobile only had `tossWinner: 'player' \| 'bot'` | Preserve `tossWinnerId` for all 2P/6P players (not collapsed to `'player' \| 'bot'`) |
| Initial & anti-clockwise seating | `separateMeAndRestPlayers` + `PLAYER_COORDINATES` places next player at `85%` right, proceeding anti-clockwise | `playerSeatLayout.ts` + `onlineMultiplayerClient.ts` already updated to anti-clockwise (`[85, 70, 50, 30, 15]`) | Keep anti-clockwise order; add animated seat position transitions |
| Elimination & reseating | Eliminated players removed; remaining seats compacted via `PLAYER_COORDINATES[count]` | `getTableSeatLayout({ includeEliminated: false })` compacts seats, but `GameTableScreen` snaps `left`/`top` without smooth `Animated` seat interpolation | Create `AnimatedSeatSlot` keyed by stable `seat.id` interpolating `left` & `top` smoothly when reseating occurs |
| Multi-table & reconnect | Synchronized via server state & timers without replaying completed animations | Multi-table deadlines & `lastDealtDealNumber` exist; toss needs the same `tossDeadlineAt` & `lastTossShown` idempotency guard | Use `tossDeadlineAt` so switching tables or reconnecting mid/post-toss reconciles cleanly without replaying |

## 7. Files Proposed for Modification
1. `apps/mobile/src/engine/localBotRummy.ts` — Add `tossCards`, `tossWinnerId`, `tossDeadlineAt`, `tossShown` to `LocalMatchState` and populate them on Deal 1 in `startNewDeal`.
2. `apps/mobile/src/services/onlineMultiplayerClient.ts` — Map `server.toss.drawnCards`, `server.toss.winnerPlayerId`, and deterministic `tossDeadlineAt` in `mapServerStateToLocalMatchState`.
3. `apps/mobile/src/screens/GameTableScreen.tsx` — Add `AnimatedSeatSlot` (smooth reseating interpolation keyed by `seat.id`) and synchronized Toss overlay (`tossCards` + `TOSS WON` badge + `TossWin` sound, idempotent across table switches).
4. `apps/mobile/__tests__/tossAndReseating.test.ts` — Comprehensive automated tests for toss, tie-break, reseating, elimination, multi-table isolation, and online synchronization.
