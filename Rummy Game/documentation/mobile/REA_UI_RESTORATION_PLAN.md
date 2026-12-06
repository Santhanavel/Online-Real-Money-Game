# REA UI/UX Restoration Plan & Screenshot Validation Workflow

**Status:** Proposal (Read-Only Audit — awaiting approval before modifying any UI code or assets).

---

## 1. Functional Preservation Guarantees

All UI restoration steps will **only** touch presentation layers (`styles`, `components`, `assets`) and will **not** alter:
- Pool 61 / 101 / 201 / 241 rules, `localBotRummy.ts`, `reaCardEngine.ts`, or `packages/shared`.
- Offline bot gameplay (`WaitingRoomScreen`, `GameTableScreen`, `ScoreboardScreen` offline paths).
- Online multiplayer WebSocket/REST integration (`onlineMultiplayerClient.ts`, `useAppStore.ts`).
- Android/iOS native configuration.

---

## 2. Phased UI Restoration Steps

1. **Step 1 — Wire Extracted SVG Icons & Unused UI PNGs (`LobbyScreen`, `GameTableScreen`, `ScoreboardScreen`, `PlayingCard`):**
   - Replace emoji/Unicode icons (`⚙`, `≡`, `✕`, `✓`, `✋`, `🕒`, `🏆`) with the 107 extracted SVGs in `apps/mobile/src/assets/icons/` (`wifionline`, `wifioffline`, `settings`, `leave`, `history`, `winnercupgametableheader`, `coingametableheader`, etc.).
   - Restore `jokerhat.png` on `PlayingCard.tsx` Wild Joker badge, `ScoreboardScreen`, and `DealHistoryModal`.
   - Restore `won.png`, `winnertrophy.png`, and `rank_one_self.png` in `ScoreboardScreen` and `ResultsScreen`.
2. **Step 2 — Restore `LobbyScreen` Left Navigation Rail & Mode Artwork:**
   - Replace `#0B0D11` flat backdrop with REA maroon gradient (`#4A0A0E` → `#7B1117`).
   - Add the left vertical navigation rail using `rail_cash_*.png`, `rail_trn_*.png`, `rail_practice_*.png`, `rail_my_games.png`.
   - Use extracted `mode_*.png` card artwork and `addcash_btn.png`.
3. **Step 3 — Restore `GameTableScreen` & `TableSelectionScreen` Parity:**
   - Align offline primary timer constant in `tableTimerManager.ts` from `25_000` ms to REA's `24_000` ms (to match server & REA spec).
   - Render `handLayouts.melds` group validity pills (`Pure Seq`, `Impure Seq`, `Set`, `Invalid`) beneath grouped cards in `GameTableScreen.tsx`.
   - Align `PlayingCard` selection lift (`-14` vs `-12`) and bottom action bar colors (`Sort` / `Group` / `Discard` orange, `Show` green `#1CA848`, `Drop` centered).
   - Align `TableSelectionScreen` maroon gradient & `#1CA848` `Play` CTAs.

---

## 3. Screenshot Comparison Workflow (Blocked Until Device/Emulator + Reference Frames)

Once an Android Emulator or physical device is connected and reference APK screenshots are placed in `rea/screenshots/`:
1. **Capture Current Screens:** Run the app on `1080×2400` (portrait) / `2400×1080` (landscape) and capture via `adb exec-out screencap -p` (or `scripts/capture-baseline.ps1` / Maestro `tests/maestro/`) into `tests/baselines/current/`.
2. **Match States:** Capture comparable states for Login, OTP, Lobby, Table Selection, Waiting Room, Game Table (2P & 6P, draw & discard phases), and Scoreboard.
3. **Generate Comparisons:** Produce side-by-side composites, 50%-opacity overlays, and pixel-diff heatmaps into `tests/baselines/diffs/` and log severity per screen.
