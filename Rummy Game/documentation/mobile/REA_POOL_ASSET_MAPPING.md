# REA Pool Asset Mapping

Maps original REA assets in `rea/extracted-assets/designs/` (`cards`, `drawables/drawable-mdpi`, `icons-svg`, `fonts`, `audio`) to `apps/mobile/src/assets/`.

| Asset Category | Original REA Path | RoyalDeck Path | Usage Status |
| :--- | :--- | :--- | :--- |
| Card Faces & Backs (4 themes) | `rea/extracted-assets/designs/cards/{default,grand,majestic,regal}` | `apps/mobile/src/assets/cards/{classic,grand,majestic,regal}` | **Used (216 PNGs)** via `cardAssets.ts` |
| Fonts (22 `.ttf`) | `rea/extracted-assets/designs/fonts/*.ttf` | `android/app/src/main/assets/fonts/` + `tokens.ts` | **Used** (`Barlow`, `DMSans`, `OpenSans`, `FiraMono`, `Indian-Rupee`) |
| Audio (32 `.mp3`) | `rea/extracted-assets/designs/audio/*.mp3` | `android/app/src/main/res/raw/` + `soundManager.ts` | **Used** |
| Table Felt & Card Frame | `drawable-mdpi/src_assets_sdk_images_gameplay_{gametable,cardborder}.png` | `apps/mobile/src/assets/ui/{gametable,cardborder}.png` | **Used** in `GameTableScreen`, `WaitingRoomScreen` |
| Avatars | `drawable-mdpi/src_assets_sdk_images_{gameplay_pretossavatar,profile_profileavatar}.png` | `apps/mobile/src/assets/ui/{avatar_player,avatar_bot,profile_avatar}.png` | **Used** |
| Table Icons & Controls | `discarded_card_button.png`, `gamehistory.png`, `showicon.png`, `discardicon.png`, `groupicon.png` | `apps/mobile/src/assets/ui/*.png` | **Used** in `GameTableScreen` |
| Joker, Won, Trophy, Rank | `jokerhat.png`, `won.png`, `winnertrophy.png`, `rank_one_self.png` | `apps/mobile/src/assets/ui/*.png` | **Used** (restored in M1 & M3) |
| Lobby Mode & Rail Art | `mode_{61,101,201}*.png`, `rail_*.png`, `addcash_btn.png` | `apps/mobile/src/assets/ui/*.png` | **Used** (restored in M2) |
| SVG Icons (107 files) | `rea/extracted-assets/designs/icons-svg/*.svg` | `apps/mobile/src/assets/icons/*.svg` + `ReaIcon.tsx` | **Partially Used** (`settings`, `help`, `trophy` via `ReaIcon`; expand for table/header icons) |
