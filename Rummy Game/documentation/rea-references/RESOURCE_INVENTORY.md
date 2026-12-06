# Resource Inventory — RummyCulture APK

**Date:** 2026-11-26  
**Source:** `apk-analysis/apktool-out/res/` and `apk-analysis/apktool-out/assets/`  

---

## 1. Resource Directory Summary (`res/`)

- **Total APK Entries:** 2,746
- **Layouts:** 144 (`layout/`), plus responsive variants (`layout-land/`: 14, `layout-sw600dp/`: 8, `layout-sw600dp-land/`: 6)
- **Drawables:** `drawable/` (171), `drawable-mdpi/` (623), `drawable-hdpi/` (56), `drawable-xhdpi/` (59), `drawable-xxhdpi/` (53), `drawable-xxxhdpi/` (27)
- **Animations:** `anim/` (59, including `rns_*` screen transitions and `catalyst_*`), `animator/` (21), `interpolator/` (11)
- **Raw Resources (`res/raw/`):** 142 files total:
  - **107 SVG icons** (`node_modules_odin_src_core_assets_icons_*.svg`) from internal `odin` design system (wallet, dealer, timer, wifi online/offline, settings, tips, winner cup, close, chevrons, payment icons, etc.)
  - **32 MP3 audio files** (gameplay & UI sound effects)
  - **3 XML keep files** (`keep.xml`, `juspay_keep.xml`, `juspay_da_keep.xml`)

---

## 2. Audio Assets (`res/raw/*.mp3`)

- **Gameplay:** `cardshuffle.mp3`, `shuffle.mp3`, `deal.mp3`, `toss_win_v1.mp3`, `pick_card.mp3`, `discard_card.mp3`, `player_turn.mp3`, `other_player_turn_sound.mp3`, `timer_tick.mp3`, `drop.mp3`, `declare.mp3`, `wrong_declare.mp3`, `winning_sound.mp3`, `hand_action.mp3`, `clapping.mp3`, `human_clapping_people.mp3`
- **Lobby & UI:** `enterlobby.mp3`, `lobby_game_type_tab_sound.mp3`, `dialog.mp3`, `tip_appearing.mp3`, `animation_sound.mp3`, `add_cash_successful.mp3`
- **Onboarding & Notifications:** `onboarding_arrow_pointing.mp3`, `onboarding_arrow_pointing_2.mp3`, `onboarding_dialog_appears.mp3`, `onboarding_hint_appears.mp3`, `onboarding_set_and_sequence.mp3`, `notification_sound_1..5.mp3`

---

## 3. Card Assets (`assets/images/cards/`)

Multiple card visual themes organized by suit (`clubs`, `diamonds`, `hearts`, `spades`, `joker`, `backface`) at `3x`, `5x`, and `minified3x` resolutions:
- **Default** (`assets/images/cards/{suit,joker,backface}/`)
- **Grand** (`assets/images/cards/grand/`)
- **Majestic** (`assets/images/cards/majestic/`)
- **Regal** (`assets/images/cards/regal/`)

*(Note: All proprietary card artwork and SVG icons are inventoried for structural reference only and will NOT be copied into the clean-room recreation.)*

---

## 4. Typography (`assets/fonts/`)

- **Barlow:** `Regular`, `Medium`, `SemiBold`, `Bold`, `Italic`, `MediumItalic`, `SemiBoldItalic`, `BoldItalic`, `BarlowCondensed-Regular`
- **DM Sans:** `Regular`, `Medium`, `Bold`, `Italic`, `MediumItalic`, `BoldItalic`
- **Open Sans:** `Regular`, `SemiBold`, `Bold`
- **Other:** `Lato-Regular.ttf`, `Roboto-Regular.ttf`, `FiraMono-Medium.ttf`, `Indian-Rupee.ttf`
