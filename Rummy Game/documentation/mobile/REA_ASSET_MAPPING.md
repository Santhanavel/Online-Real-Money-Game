# REA Asset Mapping

Inventory of extracted REA assets in `rea/extracted-assets/designs/` vs. `apps/mobile/src/assets/`.

## 1. Card Artwork (`cards/`)

| Original REA Location | Current App Location | Component Using | Replacement Required? | Notes |
| :--- | :--- | :--- | :--- | :--- |
| `rea/extracted-assets/designs/cards/{clubs,diamonds,hearts,spades,joker,backface}/` | `apps/mobile/src/assets/cards/classic/` | `PlayingCard.tsx` via `cardAssets.ts` | No (Already used) | 54 PNGs (`129×181` px at 3x/5x) |
| `rea/extracted-assets/designs/cards/grand/` | `apps/mobile/src/assets/cards/grand/` | `PlayingCard.tsx` via `cardAssets.ts` | No (Already used) | 54 PNGs |
| `rea/extracted-assets/designs/cards/majestic/` | `apps/mobile/src/assets/cards/majestic/` | `PlayingCard.tsx` via `cardAssets.ts` | No (Already used) | 54 PNGs (mapped to `deluxe` theme ID) |
| `rea/extracted-assets/designs/cards/regal/` | `apps/mobile/src/assets/cards/regal/` | `PlayingCard.tsx` via `cardAssets.ts` | No (Already used) | 54 PNGs |

---

## 2. UI Artwork (`apps/mobile/src/assets/ui/` & `rea/extracted-assets/designs/drawables/`)

| Asset Name | Current App Location | Component Using | Status / Action |
| :--- | :--- | :--- | :--- |
| `gametable.png`, `avatar_bot.png`, `avatar_player.png` | `src/assets/ui/` | `GameTableScreen`, `WaitingRoomScreen` | **Used** |
| `cardborder.png`, `discarded_card_button.png`, `gamehistory.png`, `showicon.png`, `discardicon.png`, `groupicon.png` | `src/assets/ui/` | `GameTableScreen` | **Used** |
| `profile_avatar.png` | `src/assets/ui/` | `LobbyScreen`, `ProfileScreen` | **Used** |
| `mode_61.png`, `mode_61_practice.png`, `mode_101.png`, `mode_101_practice.png`, `mode_201.png`, `mode_201_practice.png`, `mode_deals.png`, `mode_deals_practice.png`, `mode_points.png`, `mode_points_practice.png` | `src/assets/ui/` | *(Unused)* | **Restore** in `LobbyScreen` mode cards instead of flat colored Views |
| `rail_cash_active.png`, `rail_cash_inactive.png`, `rail_my_games.png`, `rail_practice_active.png`, `rail_practice_inactive.png`, `rail_trn_active.png`, `rail_trn_inactive.png` | `src/assets/ui/` | *(Unused)* | **Restore** for left navigation rail in `LobbyScreen` |
| `addcash_btn.png` | `src/assets/ui/` | *(Unused)* | **Restore** in `LobbyScreen` / `TableSelectionScreen` header |
| `jokerhat.png` | `src/assets/ui/` | *(Unused)* | **Restore** in `PlayingCard` Wild Joker badge, `ScoreboardScreen`, and `DealHistoryModal` |
| `rank_one_self.png`, `winnertrophy.png`, `won.png` | `src/assets/ui/` | *(Unused)* | **Restore** in `ScoreboardScreen` and `ResultsScreen` |
| `rc_logo.png` | `src/assets/branding/` | *(Unused)* | Available for Splash / Header |
| `rea/extracted-assets/designs/drawables/` (855 files: `tablebuttonsgreen.png`, `tablebuttonsdarkred.png`, `balance_bg.png`, `plusbtn.png`, `chipicon.png`, etc.) | Not copied to `apps/mobile/src/assets/` | *(Unused)* | **Selectively restore** table action buttons & balance pill backgrounds |

---

## 3. SVG Icons (`icons-svg/`), Fonts (`fonts/`), & Audio (`audio/`)

- **SVG Icons (107 files):** Copied to `apps/mobile/src/assets/icons/` (`node_modules_odin_src_core_assets_icons_*.svg`), **0 imported**. Recommend wiring `react-native-svg` (`SvgXml` / transformer) for `wifionline`, `wifioffline`, `settings`, `leave`, `history`, `timer`, `coingametableheader`, `winnercupgametableheader`, `alert`, `verifiedicon`, etc.
- **Fonts (22 `.ttf` files):** Preserved in `rea/extracted-assets/designs/fonts/` and referenced in `tokens.ts` (`FONTS`).
- **Audio (32 `.mp3` files):** Preserved in `rea/extracted-assets/designs/audio/` and wired via `soundManager.ts`.
