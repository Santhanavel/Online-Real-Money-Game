# CardCulture — Application Architecture & Deployment Guide

## 1. Monorepo Structure
- `packages/rummy-engine` (`@cardculture/rummy-engine`): Pure TypeScript, zero-dependency, deterministic & independently testable 13-card (and 10-card) Indian Rummy engine. Shared by both backend (authoritative validation & scoring) and mobile client (live meld preview & local UI helpers).
- `apps/backend` (`@cardculture/backend`): Node.js + TypeScript + Express + Socket.IO + Prisma ORM.
  - REST APIs: Auth (Phone/OTP & Guest), Profile, Lobby & Variants, Wallet/Chips, Game History, Account Statement, Notifications, Support Tickets, Admin.
  - Real-time Socket.IO (`/socket.io`): Matchmaking, Table State Machine, Turn & Grace Timers, Authoritative Pick/Discard/Drop/Finish/Declare, Reconnection & State Recovery, Pool Rejoin & Prize Split.
- `apps/mobile` (`@cardculture/mobile`): React Native + TypeScript + Redux Toolkit + React Navigation (`Switch` / `Drawer` / `Stack`) + Socket.IO Client + Reanimated + Gesture Handler.

## 2. Authoritative Server Flow
1. Client requests table join (`join_game`) with `variantId` (Points, Pool 101/201/61, Deals).
2. Matchmaker finds an open waiting table with matching `variantId` & `maxPlayers` (2 or 6), or creates one.
3. When `players.length === maxPlayers` (or waiting countdown expires with >= 2 players), table transitions `NEW -> TIMER -> TOSS -> RUNNING`.
4. Server shuffles 2 decks (+2 printed jokers for 6P, 1-2 decks for 2P), selects Wild Joker, deals 13 cards per player (10 for 10-Card Points), sets Open Discard top card, and broadcasts sanitized per-player state (opponents' hands are hidden).
5. On `FINISH` + `DECLARE`, server validates melds using `@cardculture/rummy-engine`. Invalid declarations incur full 80-point penalty.
6. Settlement runs inside a database transaction (`prisma.$transaction`) updating chip balances, game history, and user stats.

## 3. Running Locally
```bash
npm install
npm run build:engine
cd apps/backend && npx prisma db push && npx prisma db seed
npm run dev:backend
# In another terminal:
npm --workspace=@cardculture/mobile run android
```
