# REA Pool Parity Gap Report

Comparison of current RoyalDeckRummy (`apps/mobile/src/`) against extracted REA JS modules (`module_2438.js`, `module_2439.js`, `module_1053.js`, `module_1919.js`, `module_2651.js`).

1. **Incorrect Colour — Outer Backgrounds (`LobbyScreen`, `TableSelectionScreen`, `GameTableScreen`):** Current screens use `#4A0A0E`, `#220507`, and `#080A0D` instead of REA's `#380000` (`BACKGROUND_PRIMARY_RED`).
2. **Incorrect Player Position — 6P Curved Rim (`playerSeatLayout.ts`):** All 5 opponents in 6P sit at flat `y = 0` (`top: 0`) instead of REA's curved oval arrangement where seats 1 and 5 sit lower (`y: 0.6692` vs `0.7692`).
3. **Incorrect Colour — `TurnTimerRing.tsx`:** Uses `#22C55E` / `#F5B800` / `#D93025` instead of REA's `#79FE0C` / `#FFCE44` / `#D33132`.
4. **Incorrect Colour — `GameTableScreen.tsx` Meld Pills & Joker Badge:** Meld labels have no `#055843` / `#740009` pill background (`MELD_THEME_COLORS`), and `PlayingCard` `jokerBadge` uses dark charcoal instead of `#9B0088` (`module_1717.js`).
5. **Incorrect Colour — Action Buttons (`GameTableScreen.tsx`, `TableSelectionScreen.tsx`):** `dropPillBtn` is dark translucent instead of `#F5515F` / `#9F041B`; `showPillBtn` is `#22C55E` instead of `#219921`; `TableSelectionScreen` stake card footer is white instead of `#219921` green `Play`.
6. **Incorrect Colour — `ScoreboardScreen` & `ResultsScreen`:** `ScoreboardScreen` uses `#111419` instead of `#191D1F` (`#34373B` border); `ResultsScreen` uses `#080A0D` / `#14171D` instead of `#0E1317` / `#101317`.
7. **Incorrect Asset / Unicode — `GameTableScreen.tsx`:** Header exit (`[←`), menu (`≡`), and drop (`✋`) still use text/Unicode instead of REA SVG/PNG assets (`leave`, `settings`).
