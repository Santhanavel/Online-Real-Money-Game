# Game Engine Audit Report — Pool 101 & Pool 201

**Date:** 2026-11-26  
**Scope:** `shared/src/*` and `backend/src/services/gameRoomManager.ts`

---

## Finding ENG-01 — Pure-Joker Groups Accepted as Valid Sequences and Sets
- **Severity:** **Critical**
- **File & Function:** `shared/src/sequenceValidation.ts` → `canFormConsecutive` (lines 15–17), `validateSequence` (lines 88–90); `shared/src/meldValidation.ts` → `isValidSet` (lines 31–33)
- **Exact Technical Issue:** When `nonJokers.length === 0` (e.g., 3 jokers such as `[PJ, PJ, WildJoker]`), both `validateSequence` and `isValidSet` return `true` (`impure_sequence` / `set`). Additionally, `validateHandDeclaration` does not reject duplicate `card.id`s across groups.
- **Reproduction Scenario:** Call `isValidSet([PJ0, PJ1, Wild7], { wildJokerRank: '7' })` -> returns `true`. Or pass the same `card.id` in two groups to `validateHandDeclaration`.
- **Potential Impact:** Invalid melds could be accepted, or duplicated card IDs could pass validation if called without inventory check.
- **Recommended Remediation:** Require `nonJokers.length >= 1` for sequences and sets (or enforce standard Rummy rulebook minimum non-joker count), and reject any `rawGroups` containing duplicate `card.id` values inside `validateHandDeclaration`.
- **Required Automated Test:** Unit tests verifying duplicate `card.id`s fail `validateHandDeclaration` and all-joker groups are rejected per rulebook.

---

## Finding ENG-02 — Toss Winner Computed From Seat Index Instead of Card Rank
- **Severity:** **High**
- **File & Function:** `backend/src/services/gameRoomManager.ts` → `startMatch` (lines 215–225) & `startNextDeal` (line 264)
- **Exact Technical Issue:** Line 220 calculates `const val = card.isPrintedJoker ? 15 : idx + 1;`, using seat index `idx + 1` instead of the drawn card's rank! Furthermore, `startNextDeal` sets `firstActor = activePlayers[0]` instead of the toss winner.
- **Reproduction Scenario:** Player 0 draws `K♠` and Player 1 draws `2♣`. Because `idx=1` gives `val=2 > 1`, Player 1 wins the toss, and Player 0 still acts first.
- **Potential Impact:** Unfair toss and turn-order violation in cash games.
- **Recommended Remediation:** Score toss cards using Ace-high rank (`A=14, K=13, ..., 2=2, PJ=15`), re-draw on ties, and set `firstActor` in Deal 1 to the toss winner (rotating dealer/first-actor on subsequent deals).
- **Required Automated Test:** Deterministic toss unit test verifying higher-ranked card wins regardless of seat index and acts first in Deal 1.

---

## Finding ENG-03 — Closed Pile Exhaustion Throws 409 Instead of Reshuffling Open Pile
- **Severity:** **High**
- **File & Function:** `backend/src/services/gameRoomManager.ts` → `drawCard` (lines 279–285)
- **Exact Technical Issue:** When `room.state.deck.closedPile.pop()` returns `undefined`, `drawCard` throws `HttpError(409, 'No cards remaining in closed pile')` instead of keeping the top card of `openPile` and reshuffling the rest of `openPile` into `closedPile`.
- **Reproduction Scenario:** In a long 6-player deal where the closed pile runs out, the next player cannot draw from the closed deck and the match deadlocks.
- **Potential Impact:** Deadlocked cash matches requiring manual cancellation.
- **Recommended Remediation:** When `closedPile.length === 0` and `openPile.length > 1`, pop the top card of `openPile`, shuffle the remaining `openPile` cards using `crypto.randomInt` into `closedPile`, and restore the top card to `openPile`.
- **Required Automated Test:** Unit test exhausting `closedPile` and verifying automatic reshuffle from `openPile` preserves total card count (106).

---

## Finding ENG-04 — Declaration Allowed in Wrong Phase & Split Voting Allowed Mid-Deal
- **Severity:** **High**
- **File & Function:** `backend/src/services/gameRoomManager.ts` → `declareHand` (lines 333–351) & `votePrizeSplit` (lines 413–418)
- **Exact Technical Issue:** `declareHand` does not check `room.state.phase === 'in_progress'` or `room.state.turn.phase === 'discard'` (or `player.hand.length === 13` after optional closing discard). `votePrizeSplit` does not check `room.state.phase === 'scoreboard'`.
- **Reproduction Scenario:** A player calls `declare` before drawing (`13` cards, `draw` phase) or calls `split` while a deal is mid-play.
- **Potential Impact:** State machine corruption and premature match termination.
- **Recommended Remediation:** Enforce `phase === 'in_progress'` and `turn.phase === 'discard'` (or `hand.length === 14` with `closingDiscardId`) in `declareHand`, and `phase === 'scoreboard'` in `votePrizeSplit`.
- **Required Automated Test:** Negative tests confirming `declare` in `draw` phase and `split` during `in_progress` return `409`.

---

## Finding ENG-05 — Missing `startNextDeal` API Trigger & Rejoin Limit Guard
- **Severity:** **Medium**
- **File & Function:** `backend/src/services/gameRoomManager.ts` → `rejoinPlayer` (lines 376–411) & `backend/src/routes/tables.ts` (lines 166–182)
- **Exact Technical Issue:** After a deal ends in `scoreboard` phase, no route or automatic countdown timer invokes `startNextDeal(tableId)`, so Deal 2 cannot start via API.
- **Recommended Remediation:** Add a scoreboard countdown timer (e.g., 15–30s) and/or `ready_next_deal` action that invokes `startNextDeal(tableId)` once rejoin/split window closes.
- **Required Automated Test:** Multi-deal Pool 101 integration test advancing from Deal 1 → Scoreboard → Rejoin → Deal 2 → Match Completion.
