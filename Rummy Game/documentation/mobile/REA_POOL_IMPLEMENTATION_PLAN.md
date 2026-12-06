# REA Pool Implementation Plan

1. **Phase 2 (Lobby & Pool Navigation):**
   - Update `LobbyScreen.tsx` background to `#380000` (`BACKGROUND_PRIMARY_RED`) and active rail highlight to `#FDC830`.
   - Update `TableSelectionScreen.tsx` background to `#380000` and stake card `Play` CTA to `#219921` (`ButtonColors.success`).
2. **Phase 3 & 4 (Game Table, Curved 6P Seats, Cards & Controls):**
   - Update `playerSeatLayout.ts` to include curved `yPercent` offsets for 4P/5P/6P outer seats matching `module_2438.js`.
   - Update `TurnTimerRing.tsx` colors to `#79FE0C`, `#FFCE44`, `#D33132`.
   - Update `PlayingCard.tsx` `jokerBadge` background to `#9B0088` (`module_1717.js`).
   - Update `GameTableScreen.tsx`: outer `#380000` background, `#055843` / `#740009` meld label pills (`MELD_THEME_COLORS`), `#F5515F` drop button, `#FFE84C` group/discard, `#219921` show/add-game, and `ReaIcon` SVGs for header `leave` / `settings` instead of `[←` / `≡` / `✋`.
3. **Phase 5 (Scoreboard & Results):**
   - Update `ScoreboardScreen.tsx` modal card to `#191D1F` with `#34373B` border (`module_1919.js`).
   - Update `ResultsScreen.tsx` background to `#0E1317` and table card to `#101317` (`module_2439.js` / `module_2651.js`).
4. **Phase 6 (Verification):**
   - Run all TypeScript checks, `shared`, `validation`, `backend`, `mobile` tests, and Android `assembleDebug`.
   - Report exact verification results and state honestly that on-device screenshot comparison requires a connected Android device/emulator and original REA reference screenshots.
