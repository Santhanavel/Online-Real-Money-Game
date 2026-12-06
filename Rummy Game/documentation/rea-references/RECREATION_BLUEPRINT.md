# Phase 5 — Complete Independent Recreation Blueprint

**Date:** 2026-11-26  
**Target Stack:** React Native (TypeScript, New Architecture / Fabric + Hermes), Node.js + TypeScript Backend, WebSockets (`ws` / `socket.io`), PostgreSQL.  
**Clean-Room Rule:** 100% original source code, original branding (placeholder: **RoyalDeck Rummy**), and newly authored/licensed vector cards, icons, fonts, and audio.

---

## 1. Screen & Navigation Architecture

```text
RootNavigator (Switch / Root Stack)
 ├── SplashScreen (Portrait)
 ├── AuthStack (Portrait)
 │    ├── LoginScreen (+91 / Phone + Referral + 18+ T&C)
 │    ├── OtpVerifyScreen (4-digit OTP + Resend countdown)
 │    └── LocationComplianceScreen (Geo-gate & permissions)
 └── MainLandscapeShell (Landscape Lock)
      ├── HomeLobbyScreen (Left Rail: Cash/Practice, Tournament, My Games + Mode Carousel)
      ├── TableSelectScreen (2P / 6P toggle + Stake Grid)
      ├── WaitingTableModal / SeatFillScreen
      ├── GameTableScreen (6-seat oval felt + multi-table "+ Game" switcher)
      │    ├── OpenDeckHistoryModal
      │    ├── DropConfirmModal
      │    ├── ShowConfirmModal
      │    ├── ScoreboardModal (Deal results, Rejoin status, Next deal countdown)
      │    └── SplitPrizeModal (2–3 player split vote)
      └── AccountDrawer (Slide-over)
           ├── PersonalDetailsScreen
           ├── WalletBalanceScreen (Deposit / Withdrawable / Total)
           ├── AddCashScreen (Amount chips + Bonus tiers + Payment methods)
           ├── WithdrawalsScreen (History + New Request form)
           └── GameHistoryScreen / SettingsScreen / HelpScreen
```

---

## 2. Design Tokens (Clean-Room Theme)

- **Colors:**
  - `bg.brandPrimary`: `#5B0B10` (deep crimson lobby gradient `#4A0A0E` -> `#7B1117`)
  - `bg.authDark`: `#12161D`
  - `bg.tableFelt`: `#0D5C2E` (radial gradient to `#073A1C`)
  - `cta.primaryGreen`: `#1CA848` (`SELECT TABLE`, `Show`, `+ Game`)
  - `cta.secondaryGold`: `#E5A91A` (`Continue`, `Add Cash`, `Sort`, `Group`, `Submit`)
  - `status.dangerRed`: `#D93025` (`Extra` timer, `DROPPED`, `Eliminated`)
- **Typography:** Clean-room Google Fonts (`Barlow` / `DM Sans` / `Open Sans` / `Fira Mono` for monospace timers & IDs).

---

## 3. Card Rendering & Animation System

- **Original Vector Card System (`react-native-svg`):** Programmatic 52-card + Printed Joker renderer supporting crisp scaling (`2x`–`5x` equivalent) and swappable clean-room themes (Classic, Royal, Emerald) with Wild Joker corner badge.
- **Animations (`react-native-reanimated` + `react-native-gesture-handler`):**
  - Tap-to-select vertical lift (`translateY: -14dp`, `120ms` spring).
  - Horizontal drag-to-reorder / move between groups.
  - Smooth `Layout` transitions on `Sort` and `Group`.
  - SVG circular `strokeDashoffset` turn-timer ring (`24s` green -> `45s` red `Extra`).

---

## 4. Authoritative Rummy Game Engine (Shared TypeScript Package)

- **Deck:** 2 standard 52-card decks + 2 Printed Jokers (106 cards) for 2–6 players.
- **Validation Rules:**
  - 13 cards must form valid melds with **at least 2 sequences**, **at least 1 Pure Sequence** (no jokers), and remaining sets/sequences.
  - Wild Joker rank determined randomly at deal start; Printed & Wild Jokers substitute in impure sequences/sets.
- **Scoring:**
  - **Points Rummy:** Deadwood points (face cards = 10, Ace = 10, numbered = face value, max 80 pts; First Drop = 20, Middle Drop = 40).
  - **101 / 201 Pool:** Cumulative points; elimination at ≥101 / ≥201; Rejoin allowed if highest active score <79 (101 Pool); Prize Split voting when 2–3 players remain.
  - **Deals Rummy:** Fixed deal count; highest chip total wins.

---

## 5. Backend, Real-Time Sync, Database & Security

- **Backend:** Node.js + TypeScript + WebSocket (`socket.io` or `ws`) with authoritative server-side deck shuffling (CSPRNG), turn timers, and meld validation (never trust client hand/score calculations).
- **Database (PostgreSQL):**
  - `users` (id, phone, display_name, kyc_status, state_code, created_at)
  - `wallets` (user_id, deposit_balance, withdrawable_balance, bonus_balance)
  - `transactions` (id, user_id, type, amount, status, reference_id, created_at)
  - `tables` (id, mode, stake, max_players, status, prize_pool)
  - `deals` (id, table_id, deal_number, wild_joker_rank, winner_id, started_at, ended_at)
  - `deal_players` (deal_id, user_id, seat_index, deal_score, game_score, status)
- **Security:** TLS/WSS, JWT auth, server-side RNG & hidden-card masking (clients only receive their own hand + public discards until Show/Declare), geo-compliance checks, idempotent wallet ledger transactions.

---

## 6. Recommended Recreation Directory Structure (Separate from Existing Projects)

```text
rummy-recreation/
 ├── docs/          (Specs, UI/UX & Gameplay Blueprint)
 ├── mobile/        (React Native TypeScript App)
 ├── backend/       (Node.js + TS Game Server & REST API)
 ├── shared/        (Pure TS Rummy Engine: Deck, Meld Validator, Scorer)
 ├── tests/         (Jest unit/engine tests + Maestro E2E flows)
 └── scripts/       (Screenshot baseline & visual diff scripts)
```
