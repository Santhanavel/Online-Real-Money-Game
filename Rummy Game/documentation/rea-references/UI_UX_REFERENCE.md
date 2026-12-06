# UI/UX Reference Specification — RummyCulture

**Date:** 2026-11-26  
**Sources:** Verified frames from V2 (`eYgxXFCDdhE`), V3 (`Wrq85IJzorc`), V4 (`7Buzv6NHP08`), V5 (`HGR2ErSkpSI`).

---

## 1. Orientation & Layout Modes
- **Splash & Login/OTP:** **Portrait** (`Wrq85IJzorc`, `00:07–00:30`).
- **Home Lobby, Table Selection, Account/Wallet Drawers:** **Landscape** (`eYgxXFCDdhE`, `Wrq85IJzorc 00:31+`, `7Buzv6NHP08`, `HGR2ErSkpSI`).

---

## 2. Color Palette (Observed)
- **Primary Brand Background (Lobby/Splash):** Deep Maroon / Crimson (`#4A0A0E` to `#7B1117` gradient).
- **Auth Background:** Dark Charcoal (`#12161D`).
- **Primary Action / CTA (Lobby):** Vibrant Green (`#1CA848`) for `SELECT TABLE` / `ADD CASH` / `PLAY`.
- **Secondary / Wallet & Auth CTA:** Warm Gold / Amber (`#D4A024` / `#E5A91A`) for `Continue`, `Add Cash`, `Confirm`, `Submit`, `New Request`, `Cancel`.
- **Game Mode Card Accents:**
  - `POINTS`: Purple (`#4B1C8C`)
  - `101 POOL`: Forest Green (`#0D7A3E`)
  - `DEALS`: Royal Blue (`#14489E`)
  - `61 POOL`: Teal (`#0C6E7C`)
  - `201 POOL`: Crimson Red (`#9E1B24`)
- **System / Error Modal:** Dark Green (`#0B3B1E`) with red alert icon (`Location Error - Not Available`) or green toast banner (`Withdrawal request submitted successfully.`).

---

## 3. Home Lobby Component Architecture
1. **Top Header Bar:**
   - Left: User avatar + truncated display name, `EARN MONEY`, `VIP`/`CLUB`, `IRL`.
   - Center: Promotional banner (`WIN UP TO 10 CRORE` / `SATURDAY BUMPER CASH`).
   - Right: `OFFERS`, `BONUS` (`₹0` / `₹75`), `ADD CASH` pill (`₹0.63` / `₹504.83`).
2. **Left Navigation Rail:**
   - `CASH GAME` (active highlight)
   - `TOURNAMENT`
   - `PRACTICE` / `PRACTICE & LEARN`
   - Bottom anchor: `MY GAMES` circular badge.
3. **Center Horizontal Card Carousel:**
   - Cards for `POINTS`, `101 POOL`, `DEALS`, `61 POOL`, `201 POOL` (with `PRACTICE` ribbon when applicable).
   - Each card displays: Title, illustrative icon/cards, `2/6 Players`, stake/entry range, `SELECT TABLE` button, and live `X Playing Now` count.
4. **Bottom Utility Bar:**
   - `HAPPY HOURS` countdown timer, `TELEGRAM`, `HELP` / `HOW TO PLAY` / `TUTORIAL`, `KA ALERT` / `TICKET`.
5. **Slide-Over Account & Wallet Drawer:**
   - Left-anchored wide dark-maroon overlay (`Personal Details`, `Balance`, `Account Statement`, `Withdrawals`, `TDS`, `KYC Documents`, `Feedback`, `Security`, `Contact Us`).
