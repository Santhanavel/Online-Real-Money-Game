# Gameplay Reference — RummyCulture

**Date:** 2026-11-26  
**Sources:** V1b (`P3SMGzw6G4I`), V2 (`eYgxXFCDdhE`), V4 (`7Buzv6NHP08`), V5 (`HGR2ErSkpSI`).

---

## 1. Lobby & Table Selection
- **Modes:** `POINTS` (2/6 players, `0.01–125`), `101 POOL` (2/6 players, `1–10,000`), `DEALS` (`1–10,000`), `61 POOL` (`1–10,000`), `201 POOL` (`1–10,000`), plus `TOURNAMENT` and `PRACTICE`.
- **Table Selection (V2 `00:06`, V1c `00:00–00:02`):** `2 Players` | `6 Players` toggle, `See Rules` link, stake grid (`₹1`–`₹40,000` in 101 Pool; `0.05`–`125` in Points) showing `Play for FREE >` / `Play >` / `Add Cash >` and live online player count per stake.
- **Waiting Room / Pre-Toss (V1c `00:03–00:05`):** 6-seat oval table with locked player badges, `Game starts in... 3 / 2 / 1` countdown (`Players are locked in. Game is about to begin.`), and `"For a secure experience, names are hidden till toss."` privacy notice.
- **In-Game Settings Drawer (V1c `05:53`):** `Sound on` / `Vibration on` toggles, `Card theme` picker (`Grand`, `Deluxe`, `Regal`, `Classic`), and `Drop me after` preference.

---

## 2. Active Table Layout & Controls (V1b `P3SMGzw6G4I`)
- **Table Felt:** Landscape oval green felt (`@rummyculture`, `RNG Certified` watermarks), dark `#0E1116` outer frame.
- **Top Bar:**
  - Left: Exit button, device battery `%`.
  - Center: Mode & stake & prize pool (`101 Pool • ₹2,000 • 🏆 ₹10,800`), Deal & Table ID (`Deal 1 • #397816834`).
  - Right: Wallet chip (`6,518.5 +`), Settings gear.
- **Seats (up to 6):** Circular avatar + cumulative score & name (`0 pts • Naveen`), `Dropped` badge when dropped, `Reconnecting...` / `Connected` status, 24s green circular turn timer (followed by 45s red `Extra` reserve timer).
- **Center Deck Area:**
  - **Wild Joker:** Tucked face-up under Closed Deck; tapping/tooltip shows `"X of all suits are Joker"`.
  - **Closed Deck:** Red `R` back card stack.
  - **Open Deck:** Face-up discard pile; tapping opens `"Open Deck Cards"` history modal.
  - **Show Here:** Dashed green drop target to initiate Show/Declaration.
- **Player Hand & Action Bar:**
  - 13 cards (14 during draw-to-discard) arranged in selectable, movable groups.
  - Bottom-left: Status pill (`Toss`, `Declare in 30`, `Results in 30`, `Next deal in X`), stake pill, green `+ Game` button (multi-tabling).
  - Bottom-center: `X pts • You` + `Drop` button (First Drop = `20 pts` in 101 Pool).
  - Bottom-right: Contextual `Sort` (orange), `Group` (orange when cards selected), `Show` (green) + `Discard` (orange) when 14 cards are held.

---

## 3. Round Lifecycle, Rejoin & Prize Split
1. **Toss & Re-seat** (`00:00–00:03`): High card wins toss; players re-seated.
2. **Deal & Wild Joker** (`00:04`): 13 cards dealt; 1 Wild Joker revealed.
3. **Turn Loop:** Pick from Closed/Open Deck -> Group/Arrange -> Discard or Show (`Are you sure you want to show?` -> `Declare now` 30s).
4. **Scoreboard Modal:** Shows `Rank`, `Player`, `Cards • Joker`, `Deal Score`, `Game Score`, `Deal Winner`, `DROPPED`, `Checking Rejoin` / `Rejoined` / `Eliminated`.
5. **Rejoin:** Eliminated players (>101 pts) can rejoin if eligible, increasing the prize pool (`₹10,800` -> `₹12,600`).
6. **Split Modal:** Remaining 2–3 players can vote `Split and win` vs `Don't Split`.
7. **Match Win:** Final winner modal (`Congrats! You won ₹12,600`) + optional wallet bonus/Superboost prompt.
