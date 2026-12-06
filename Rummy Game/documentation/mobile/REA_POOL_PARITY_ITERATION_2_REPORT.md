# REA Pool Parity Review — Second Iteration Report

**Date:** 2026-12-06  
**Status:** **BLOCKED on visual screenshot capture** (no reference screenshots in `rea/screenshots/` and no Android device/emulator attached via `adb devices`).

---

## 1. Execution & Blocker Summary

Per the mandatory stop condition:

> *"Stop and report if the original reference cannot be inspected or the comparison screenshots cannot be captured. Do not claim 100% parity without visual evidence."*

The following mandatory steps could **not** be completed on this host:
1. **Capture original REA APK Pool screenshots (Steps 1–2):** `rea/screenshots/` is empty, and the historical Gameskraft RummyCulture backend was shut down in October 2025, preventing live 2P/6P Pool gameplay capture from the original APK.
2. **Capture RoyalDeck Android device screenshots (Step 3):** `C:\Users\santh\AppData\Local\Android\Sdk\platform-tools\adb.exe devices` returned `List of devices attached` (empty). No physical Android device or emulator is connected.
3. **Side-by-side visual screenshot verification:** Cannot be performed without both screenshot sets. **100% visual parity is NOT claimed.**

What **was** inspected directly:
- Decompiled REA APK JavaScript modules under `rea/extracted-assets/scripts/js-modules/` (`module_1614.js`, `module_1039.js`, `module_1639.js`, `module_1642.js`, `module_1643.js`, `module_1664.js`, `module_1665.js`, `module_1721.js`).
- Current RoyalDeck React Native source files under `apps/mobile/src/`.
- Extracted asset dimensions (`apps/mobile/src/assets/ui/gametable.png`: `1383 × 536`, aspect ratio `2.58`).

---

## 2. Code & Coordinate Audit (REA JS Modules vs RoyalDeck RN)

> Note: `REA reference screenshot`, `Current RoyalDeck screenshot`, and `Verification screenshot after correction` are marked **Blocked** for every item below due to the missing screenshot captures.

### 2.1 Game Table Oval (`gametable.png`)
- **REA reference screenshot:** Blocked (`rea/screenshots/` empty)
- **Current RoyalDeck screenshot:** Blocked (`adb devices` empty)
- **Element name:** `gametable.png` (`styles.tableOvalImg` in `GameTableScreen.tsx`)
- **Original dimensions and position:** `module_1614.js` defines `GAME_TABLE_ASPECT_RATIO = 3.27`, `TABLE_IMAGE_TOP_SHIFT_ON_SCALE_UP = 0.24 * screenHeight`, `TABLE_IMAGE_SCALE_UP_HEIGHT = 0.29 * screenHeight`, `TABLE_IMAGE_SCALED_UP = { width: 3.27 * height, height, marginTop: 0.24 * screenHeight }`.
- **Current dimensions and position:** `GameTableScreen.tsx` renders `GAMETABLE_IMG` (`1383 × 536`, `2.58:1`) inside a `#380000` `View` (`styles.felt`) with `top: 18`, `width: '74%'`, `maxWidth: 520`, `aspectRatio: 2.58`, `resizeMode="contain"`.
- **Difference:** Previously stretched full-screen (`flex: 1`, `resizeMode="stretch"`). Now proportional (`2.58:1` natural asset ratio), though REA scaled it to `3.27` width/height in `module_1614.js` (`0.29 * L.height` tall).
- **Exact correction:** Needs device screenshot comparison at target landscape resolution to tune exact `marginTop` (`0.24 * L.height`) and height (`0.29 * L.height` vs natural `2.58` aspect ratio).
- **Verification screenshot after correction:** Blocked

### 2.2 6-Player Seat Positions (`PLAYER_COORDINATES[5]`)
- **REA reference screenshot:** Blocked
- **Current RoyalDeck screenshot:** Blocked
- **Element name:** Top-rim opponent seats (`absTopSeat` in `GameTableScreen.tsx`, `PLAYER_COORDINATES` in `playerSeatLayout.ts`)
- **Original dimensions and position:** `module_1614.js` defines `PLAYER_COORDINATES[5] = [{x:15,y:0},{x:30,y:0},{x:50,y:0},{x:70,y:0},{x:85,y:0}]` inside `playersContainer` (`top: TABLE_IMAGE_SCALED_UP.marginTop - 0.8 * PLAYER_COMPONENT_SIZE`, `PLAYER_COMPONENT_SIZE = 48dp`).
- **Current dimensions and position:** `playerSeatLayout.ts` uses `[{x:15,y:12},{x:30,y:0},{x:50,y:0},{x:70,y:0},{x:85,y:12}]` with `width: 112`, `marginLeft: -56` inside `topSeatsRow6`.
- **Difference:** Outer seats 1 and 5 use `y: 12` instead of `y: 0`, and `topSeatsRow6` is positioned via flex flow rather than `TABLE_IMAGE_SCALED_UP.marginTop - 0.8 * 48`.
- **Exact correction:** Verify against device screenshot whether `y: 0` (flat `module_1614.js`) or `y: 12` aligns better with `gametable.png` (`2.58:1`).
- **Verification screenshot after correction:** Blocked

### 2.3 Central Deck & Finish Slot (`FINISH HERE`)
- **REA reference screenshot:** Blocked
- **Current RoyalDeck screenshot:** Blocked
- **Element name:** `tableDeckContainer` / `finishCardContainer` (`showTarget` in `GameTableScreen.tsx`)
- **Original dimensions and position:** `module_1614.js` defines `TABLE_DECK_CONTAINER = { width: 0.38 * L.width, height: 0.23 * L.height, top: 0.325 * L.height }`. `module_1642.js` renders: rotated `-90deg` Wild Joker (`jokerDeckContainer` with `#9B0088` `"Joker"` badge), Closed Deck, Open Deck, and `finishCardContainer` (`module_1664.js`, `module_1665.js`: `position: 'absolute', right: 0`, `borderWidth: 2`, `borderStyle: 'dashed'`, `borderColor: 'rgba(255, 255, 255, 0.7)'`, text `"FINISH HERE"` in uppercase `#ffffff80`).
- **Current dimensions and position:** `GameTableScreen.tsx` renders `centerDecks` with `closedWithWildWrap` (`wildTucked` rotated `-90deg`), `openDeckSlotWrap` (`marginLeft: 18`), and `showHereSlotWrap` (`marginLeft: 56`, `50 × 64`, `borderWidth: 2`, `borderStyle: 'dashed'`, `borderColor: 'rgba(255, 255, 255, 0.7)'`, text `'FINISH\nHERE'`).
- **Difference:** `centerDecks` uses fixed margins rather than `TABLE_DECK_CONTAINER` (`0.38 * L.width`) with `finishCardContainer` pinned to `right: 0`, and the Wild Joker uses `PlayingCard` rather than REA's `jokerImageOverLay` + `"Joker"` ribbon (`module_1643.js`).
- **Exact correction:** Align `centerDecks` width to `0.38 * screenWidth` and inspect on device.
- **Verification screenshot after correction:** Blocked

### 2.4 Player Hand & Meld Labels
- **REA reference screenshot:** Blocked
- **Current RoyalDeck screenshot:** Blocked
- **Element name:** `handArea`, `meldLabelBox`, `DraggableHandCard` (`GameTableScreen.tsx`, `PlayingCard.tsx`)
- **Original dimensions and position:** `module_1614.js` defines `HAND_DECK_HEIGHT = 0.28 * GAME_PLAY_DIMENSIONS.height`, `CARD_ASPECT_RATIO = 1.42857`, `HAND_DECK_CARD_OFFSET = 0.15 * HAND_DECK_HEIGHT`, `HAND_DECK_GAP_WIDTH = 0.12 * cardWidth`, `HAND_DECK_MELDS_WIDTH = 1.2 * cardWidth`. `module_1721.js` positions meld labels above the hand (`bottom: HAND_DECK_HEIGHT + 0.3 * CONTROLS_HEIGHT`) using `getHandDeckCardMeldsStyles` (`module_1039.js`).
- **Current dimensions and position:** `PlayingCard.tsx` uses `58 × 81` (`1.396` ratio), `-14dp` selected lift, `#9B0088` `jokerBadge` with `#FDC830` border. `GameTableScreen.tsx` positions `meldLabelBox` at `top: 0` above `absHandCard` (`top: 14`) with `#055843` / `#740009` pill backgrounds.
- **Difference:** Card height-to-width ratio (`1.396` vs `1.42857`), fixed `58 × 81` vs responsive `0.28 * playHeight`, and HTML preview `.hand-wrap` (which was expanded from `392px` to `400px` to prevent clipping the 13th card at `351 + 46 = 397px`).
- **Exact correction:** Inspect dynamic 13-card width/overlap on a real Android device at target DPI.
- **Verification screenshot after correction:** Blocked

### 2.5 Lobby, Table Selection, Scoreboard & Results
- **REA reference screenshot:** Blocked
- **Current RoyalDeck screenshot:** Blocked
- **Summary of code state:**
  - `LobbyScreen.tsx`: Uses `#380000` background, left vertical rail (`rail_*.png`), `mode_61.png`, `mode_101.png`, `mode_201.png` (reused for `241 Pool`, which is a RoyalDeck-specific mode not present in REA), and 2 bottom promo cards.
  - `TableSelectionScreen.tsx`: Uses `#380000` background, `#FDC830` 2P/6P toggle, and 8 stake cards with `#219921` `Play ›` footer.
  - `ScoreboardScreen.tsx`: Uses `#191D1F` card with `#34373B` border (`module_1919.js` tokens).
  - `ResultsScreen.tsx`: Uses `#0E1317` background and `#101317` card (`module_2439.js` / `module_2651.js` tokens).
- **Exact correction:** Side-by-side comparison against original REA screenshots is required before further layout changes.
- **Verification screenshot after correction:** Blocked

---

## 3. Required Next Action to Unblock

1. Connect a physical Android device (USB debugging enabled) or start an Android emulator so `adb devices` lists an active target.
2. Install and launch `apps/mobile/android/app/build/outputs/apk/debug/app-debug.apk` and capture screenshots of Lobby, Table Selection, 2P Table, 6P Table, Scoreboard, and Results.
3. Supply reference screenshots in `rea/screenshots/` for side-by-side visual diffing.
