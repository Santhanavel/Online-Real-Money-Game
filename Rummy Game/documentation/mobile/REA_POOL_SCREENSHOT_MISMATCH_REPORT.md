# REA Pool Visual Mismatch Report (Verified from 10 Supplied Screenshots)

**Date:** 2026-12-06  
**Sources:**
- 10 supplied RummyCulture reference screenshots (`media_1796550117614` through `media_1796550117736`)
- Extracted REA APK assets & JS modules (`rea/extracted-assets/scripts/js-modules/`)
- Current RoyalDeck source (`apps/mobile/src/`)

> **YouTube Video Note:** `https://www.youtube.com/watch?v=0jVHLdOh-nA` could not be inspected directly from this environment (`yt-dlp`/`ffmpeg` not installed). All findings below are strictly classified by actual evidence source.

---

## 1. Screen-by-Screen Mismatch Matrix

### A. Table Selection (`TableSelectionScreen.tsx`)
| Element | Current RoyalDeck | Supplied Screenshot (`media_...617_a467ffa8.jpg`) | Classification | Exact Correction |
|---|---|---|---|---|
| Stake card lower `Play ›` footer | `#219921` green bg, `#FFFFFF` text | Pure `#FFFFFF` bg, `#111827` black bold `Play ›` | **Verified from supplied screenshot** | Set `stakeFooter` `backgroundColor: '#FFFFFF'`, `playText` `color: '#111827'`. |
| Background & stake upper body | `#380000` bg, `#3B080C` card body, white 2px border | Deep maroon bg, `#3B080C` card body, white border | **Verified from supplied screenshot** | Keep `#380000` / `#3B080C` / `#FFFFFF` border. |
| 2P/6P toggle & balance capsule | `#FDC830` active pill, dark capsule + `+` | Warm yellow-orange active pill, dark capsule + white circular `+` | **Verified from supplied screenshot** | Keep `#FDC830` active toggle; refine `+` circle styling. |

### B. Game Table (`GameTableScreen.tsx`, `playerSeatLayout.ts`)
| Element | Current RoyalDeck | Supplied Screenshots (`...71fdcf1d`, `...af948164`, `...e977107c`) | Classification | Exact Correction |
|---|---|---|---|---|
| Outer backdrop behind table | `#380000` maroon | Near-black `#080A0D` | **Verified from supplied screenshot** | Restore `container` and `root` and `felt` backdrop to `#080A0D`. |
| Green-felt oval table size | Shrunk `maxWidth: 520` (`top: 18`) | Large oval table filling play area (`~94%` width, `~88%` height) with dark stitched leather rim | **Verified from supplied screenshot** | Size `GAMETABLE_IMG` to fill the play area proportionally so top seats sit on the top rim and hand sits inside the felt. |
| 6P outer seats (1 & 5) | `y: 12` | Seats 1 & 5 sit noticeably lower on the curved shoulders (`y ~ 26`) than seats 2, 3, 4 | **Verified from supplied screenshot** | Update `PLAYER_COORDINATES[4]` and `[5]` outer seats to `y: 26`. |
| Finish / Show slot | Dashed white border, `FINISH HERE` | Subtle dark-bordered green-tinted rounded rect, `SHOW HERE` in dark text | **Verified from supplied screenshot** | Restore `SHOW\nHERE` text and subtle dark border (`rgba(0,0,0,0.32)`, `borderWidth: 1`) on green-tinted slot. |
| `Drop` button | `#F5515F` red fill, `#9F041B` border | Dark translucent pill (`rgba(14,17,22,0.85)`) with crisp `#FFFFFF` border & white `Drop` text | **Verified from supplied screenshot** | Restore `dropPillBtn` to `rgba(14,17,22,0.85)` with `#FFFFFF` `1.5px` border. |
| Discarded Cards popup | `#4D0B0C` top-left panel, orange `OPEN` badge | `#4D0B0C` top-left panel, 4-col grid, orange `OPEN` badge | **Verified from supplied screenshot** | Matches (`GameTableScreen.tsx` `discardedPanel`). |
| Closed deck / Open deck / Wild Joker | `-90deg` tucked Wild Joker + `backFace.png` + Open card | `-90deg` tucked Wild Joker + red `R` card back + Open card | **Verified from supplied screenshot** | Matches; keep `backFace.png` / `PlayingCard.tsx`. |

### C. Lobby (`LobbyScreen.tsx`)
| Element | Current RoyalDeck | Supplied Screenshot (`...940ff15a.jpg`) | Classification | Exact Correction |
|---|---|---|---|---|
| Outer background | `#380000` maroon | Near-black `#0A0B0E` | **Verified from supplied screenshot** | Update `LobbyScreen.tsx` `container`/`root` `backgroundColor` to `#0A0B0E`. |
| Mode tiles & Pool 61/101/201/241 | Left rail + 4 Pool tiles + 2 promo cards | 6 horizontal tiles + 2 promo cards + bottom nav pill | **Verified from supplied screenshot** | Keep Pool 61/101/201/241 and working navigation; align backdrop to `#0A0B0E`. |

### D. Scoreboard & Results (`ScoreboardScreen.tsx`, `ResultsScreen.tsx`)
| Element | Current RoyalDeck | Supplied Screenshots (`...e481d1c1.jpg`, `...18a5f828.jpg`) | Classification | Exact Correction |
|---|---|---|---|---|
| Scoreboard backdrop & tableCard | `#080A0D` bg, `#191D1F` card, `#34373B` border | `#0A0B0E` bg, `#16191D`–`#191D1F` card, thin gold border on `You` row, green `Deal Winner` pill, red `DROPPED` | **Verified from supplied screenshot** | Already closely matched in `ScoreboardScreen.tsx`. |
| Results screen | `#0E1317` bg, `#101317` card | Not shown in the 10 screenshots | **Not yet verifiable without video or device capture** | Keep `ResultsScreen.tsx` as-is pending device/video capture. |
