# REA UI/UX Design Parity Audit

**Phase:** M (Read-Only Audit)  
**Scope:** Comparison of `apps/mobile/src/` against preserved REA references in `documentation/rea-references/` and `rea/extracted-assets/`.  
**Screenshot Status:** `rea/screenshots/` is empty (0 files) and no Android emulator or physical device is attached (`adb devices` empty), so **screen comparison images and pixel-diff reports could not be generated** in this phase. All findings below are code-and-asset-verified; visual-only differences without numeric REA specs are marked as **Suspected / Unmeasured**.

---

## Summary of Confirmed Mismatches

| # | Screen / Component | Severity | Source File | Extracted REA Asset / Ref | Confirmed Difference |
| :--- | :--- | :--- | :--- | :--- | :--- |
| 1 | **LobbyScreen** (Layout & Rail) | **High** | `apps/mobile/src/screens/LobbyScreen.tsx` (L128–301, L305–502) | `UI_UX_REFERENCE.md` (L29–35); `src/assets/ui/rail_*.png`, `mode_*.png`, `addcash_btn.png` | Uses `#0B0D11` dark background, horizontal 4-tile grid (`#123E78`, `#0E5E2D`, `#6E1418`, `#4B1C8C`), and a bottom floating nav pill (`Home`, `Tournaments`, `Offers`, `Refer & Earn`) instead of REA's deep maroon gradient (`#4A0A0E`→`#7B1117`), **left vertical navigation rail** (`CASH GAME`, `TOURNAMENT`, `PRACTICE`, `MY GAMES`), and extracted `mode_*.png` / `rail_*.png` / `addcash_btn.png` artwork. |
| 2 | **LobbyScreen & Global Icons** | **High** | `LobbyScreen.tsx`, `GameTableScreen.tsx`, `ScoreboardScreen.tsx` | `rea/extracted-assets/designs/icons-svg/` (107 SVGs) & `apps/mobile/src/assets/icons/` (107 SVGs) | **0 of 107** extracted SVG icons are used; screens use Unicode/emoji (`⚙`, `≡`, `✕`, `✓`, `✋`, `🕒`, `👤`, `🏆`) instead. |
| 3 | **GameTableScreen** (Turn Timer & Action Colors) | **High** | `apps/mobile/src/engine/tableTimerManager.ts` (L11), `GameTableScreen.tsx` (L2372–2453), `TurnTimerRing.tsx` | `GAMEPLAY_REFERENCE.md` (L22, L32); `RECREATION_BLUEPRINT.md` (L44–45, L58) | Offline primary timer uses `25s` instead of REA's `24s`. `Group` pill is `#F59E0B` and `Drop` is dark translucent, whereas REA uses `Sort` (orange), `Group` (orange), `Show` (green `#1CA848`), `Discard` (orange), and `Drop` at bottom-center. |
| 4 | **GameTableScreen** (Meld Labels & Declare Checks) | **Medium** | `apps/mobile/src/screens/GameTableScreen.tsx` (L273, L641–683, L1361–1381, L1584–1604) | `GAMEPLAY_REFERENCE.md` (L27–32) | `handLayouts.melds` is computed (Pure Seq / Impure Seq / Set / Invalid badges) but **never rendered** under card groups in `handArea`; `showDeclareChecks` modal exists but `setShowDeclareChecks` is never called. |
| 5 | **PlayingCard** (Wild Joker Badge & Card Lift) | **Medium** | `apps/mobile/src/components/PlayingCard.tsx` (L55–59, L69–71, L85–103) | `RECREATION_BLUEPRINT.md` (L55); `src/assets/ui/jokerhat.png` | Selected card lift is `translateY: -12` (REA spec: `-14dp`, `120ms` spring). Wild joker badge is a programmatic `15×15` gold `★` circle instead of REA's `jokerhat.png` / joker hat badge. |
| 6 | **ScoreboardScreen & ResultsScreen** (Badges & Background) | **Medium** | `apps/mobile/src/screens/ScoreboardScreen.tsx` (L462–490, L661, L718), `ResultsScreen.tsx` (L143–145, L215) | `GAMEPLAY_REFERENCE.md` (L39–40); `src/assets/ui/jokerhat.png`, `won.png`, `winnertrophy.png`, `rank_one_self.png` | Uses `#080A0D` background and programmatic `🏆` / `#FCBD31` `WON` badges and text `Joker` pill instead of extracted `jokerhat.png`, `won.png`, `winnertrophy.png`, and `rank_one_self.png`. |
| 7 | **LoginScreen & OtpScreen** (Auth Theme Consistency) | **Low** | `apps/mobile/src/screens/LoginScreen.tsx` (L104–235), `OtpScreen.tsx` (L87–142) | `UI_UX_REFERENCE.md` (L14–21) | `LoginScreen` uses `#240507` top + `#F5B800` CTA; `OtpScreen` uses `#12161D` + `#D4A024` CTA. Both are close to REA's `#12161D` / `#D4A024` auth palette, with minor gold shade drift (`#F5B800` vs `#D4A024`). |
| 8 | **TableSelectionScreen** (Backdrop & Stake Cards) | **Medium** | `apps/mobile/src/screens/TableSelectionScreen.tsx` (L190–274) | `UI_UX_REFERENCE.md` (L14–21) | Uses `#220507` dark maroon + white-bordered `#3B080C` stake cards with `#F59E0B` toggle; REA uses `#4A0A0E`→`#7B1117` maroon gradient and `#1CA848` green `SELECT TABLE` / `PLAY` CTAs. |

---

## Suspected / Unmeasured Differences (No Numeric REA Measurements Available)

- **Exact Button Padding, Radii, Shadows & Icon Sizes:** Not numerically documented in `documentation/rea-references/*.md`; requires side-by-side frame capture from the original REA APK/videos to measure.
- **Exact 6-Seat Oval Coordinates:** `playerSeatLayout.ts` uses `[15, 30, 50, 70, 85]` along `y: 0` (`topSeatsRow6` at `height: 66`). Visual overlap/alignment with the oval rim on `gametable.png` across aspect ratios must be verified on an Android device/emulator.
- **Toss & Dealing Flight Curves:** `WaitingRoomScreen` uses linear/cubic `Animated` interpolation; exact REA curve/bezier trajectories are unmeasured without frame capture.
