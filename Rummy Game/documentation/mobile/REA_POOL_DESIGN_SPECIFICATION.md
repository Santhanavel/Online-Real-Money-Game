# REA Pool Design Specification

Extracted directly from `rea/extracted-assets/scripts/js-modules/` (`module_1053.js`, `module_1628.js`, `module_1717.js`, `module_1919.js`, `module_2438.js`, `module_2439.js`, `module_2526.js`, `module_2651.js`).

## 1. Color Palette
- `BACKGROUND_PRIMARY_RED`: `#380000` (Lobby, TableSelection, GameTable outer frame)
- `primary1` / `primary2`: `#FDC830` / `#F37335` (Gold/Orange gradient)
- `accent1` / `ScoreWindow` inner: `#191D1F`, `MODAL_BORDER`: `#34373B`
- `upsellBg` / `resultWindowBg`: `#0E1317` / `#101317`
- `ButtonColors.success`: `#219921` / `#168516` (border `#0D790D`, text `#FFFFFF`)
- `DEFAULT_THEME.buttons`:
  - `sort`: `#B4EC51` → `#429321`
  - `group` / `discard`: `#FFE84C` → `#FFAA00`
  - `drop`: `#F5515F` → `#9F041B`
  - `declare` / `finish`: `#B4EC51` → `#429321`
- `MELD_THEME_COLORS`: `valid: ['#055843', '#23713F']`, `invalid: ['#740009', '#972424']`
- `jokerIconContainer`: `#9B0088`
- `TIMER_GREEN`: `#79FE0C`, `TIMER_YELLOW`: `#FFCE44`, `TIMER_RED`: `#D33132`

## 2. Table & Card Geometry (`module_2438.js`)
- `GAME_TABLE_ASPECT_RATIO`: `3.27`
- `TABLE_DECK_CONTAINER`: `width = 0.46 * L.width`, `height = 0.23 * L.height`, `top = 0.355 * L.height`
- `CARD_ASPECT_RATIO`: `1.3994169` (`height / width`)
- `HAND_DECK_HEIGHT`: `0.28 * GAME_PLAY_DIMENSIONS.height`
- `HAND_DECK_CARD_OFFSET` (lift): `0.15 * HAND_DECK_HEIGHT` (~`14dp`)
- `HAND_DECK_CARD_VISIBLE_WIDTH`: `Math.floor(0.4 * xl.width)`
- `HAND_DECK_GAP_WIDTH`: `0.12 * xl.width`
- `HAND_DECK_MELDS_WIDTH`: `1.2 * xl.width`

## 3. Player Seat Geometry (`module_2438.js`, `module_2526.js`)
- `PLAYER_COMPONENT_SIZE`: `48dp` (`avatar: 48×48, borderRadius: 24`)
- `PLAYER_ME_SCALE_FACTOR`: `1.2`
- `PLAYER_COORDINATES` (normalized `(x, y)` where `y` is height fraction from bottom):
  - 2P (1 opponent): `[{ x: 0.5, y: 0.7692 }]`
  - 6P (5 opponents): `[{ x: 0.1667 - (0.05 - q), y: 0.6692 }, { x: 0.3333 - (0.05 - q), y: 0.7692 }, { x: 0.5, y: 0.7692 }, { x: 0.6667 + (0.05 - q), y: 0.7692 }, { x: 0.8333 + (0.05 - q), y: 0.6692 }]`
  - Outer seats sit lower (`0.6692`) than inner seats (`0.7692`), curving along the oval table rim.
