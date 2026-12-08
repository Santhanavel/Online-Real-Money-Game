import crypto from 'node:crypto';
import {
  canPlayerRejoin,
  compareTossCards,
  computeRejoinScore,
  createDoubleDeck,
  createInitialTurnState,
  isPlayerEliminated,
  POOL_DROP_PENALTIES,
  resolveWildJokerRank,
  shuffleCards,
  validateHandDeclaration,
  verifyDeclaredCardsMatchHand,
  type Card,
  type GameState,
  type Player,
  type PoolMode,
  type TableConfig,
} from '@royaldeck/shared';
import type { ActionAck, ClientAction } from '@royaldeck/validation';
import { logger } from '../config/logger';
import type { DatabaseHandle } from '../db/client';
import { HttpError } from '../middleware/errorHandler';
import { decideBotDiscardOrDeclare, decideBotDrawSource } from './botRunner';
import { MemoryCoordStore, type CoordRoomEvent, type CoordStore } from './coordStore';
import type { SettlementService } from './settlementService';
import type { WalletService } from './walletService';

export interface RoomRecord {
  state: GameState;
  version: number;
  fencingToken: number;
  lockedPerUserPaise: Record<string, number>;
  splitVotes: Record<string, boolean>;
  readyPlayerIds: string[];
  botIds: string[];
  missedMoves: Record<string, number>;
  isExtraTime: boolean;
  firstActorIndex: number;
  createdAt: number;
  /** Deal points of players who submitted groups during the declare window. */
  submittedScores?: Record<string, number>;
}

export interface RoomTimerConfig {
  enableTimers?: boolean;
  primaryTurnMs?: number;
  extraTurnMs?: number;
  scoreboardDelayMs?: number;
  botTurnDelayMs?: number;
  leaseTtlMs?: number;
  /** Delay before the first turn's clock (client waiting/toss/re-seat intro). */
  matchIntroMs?: number;
  /** Time the other players get to group and submit after a valid declaration. */
  declareWindowMs?: number;
}

const DEFAULT_LEASE_TTL_MS = 30_000;

/** Waiting countdown + toss + re-seat shown by clients before the first turn. */
const MATCH_INTRO_MS = 7000;

export class GameRoomManager {
  private readonly rooms = new Map<string, RoomRecord>();
  private readonly roomLocks = new Map<string, Promise<unknown>>();
  private readonly activeTimers = new Map<string, NodeJS.Timeout>();
  private readonly coordStore: CoordStore;
  private readonly workerId: string;
  private readonly timerConfig: Required<RoomTimerConfig>;
  private isShuttingDown = false;

  constructor(
    private readonly db: DatabaseHandle,
    private readonly walletService: WalletService,
    private readonly settlementService: SettlementService,
    options?: {
      coordStore?: CoordStore;
      workerId?: string;
      timerConfig?: RoomTimerConfig;
    },
  ) {
    this.coordStore = options?.coordStore ?? new MemoryCoordStore();
    this.workerId = options?.workerId ?? `worker-${crypto.randomUUID().slice(0, 8)}`;
    this.timerConfig = {
      enableTimers: options?.timerConfig?.enableTimers ?? false,
      primaryTurnMs: options?.timerConfig?.primaryTurnMs ?? 24_000,
      extraTurnMs: options?.timerConfig?.extraTurnMs ?? 45_000,
      scoreboardDelayMs: options?.timerConfig?.scoreboardDelayMs ?? 10_000,
      botTurnDelayMs: options?.timerConfig?.botTurnDelayMs ?? 1_500,
      leaseTtlMs: options?.timerConfig?.leaseTtlMs ?? DEFAULT_LEASE_TTL_MS,
      // Real-length turns get the intro; short test clocks do not.
      declareWindowMs: options?.timerConfig?.declareWindowMs ?? 30_000,
      matchIntroMs:
        options?.timerConfig?.matchIntroMs ??
        ((options?.timerConfig?.primaryTurnMs ?? 24_000) >= 10_000 ? MATCH_INTRO_MS : 0),
    };
  }

  getCoordStore(): CoordStore {
    return this.coordStore;
  }

  getWorkerId(): string {
    return this.workerId;
  }

  private async withRoomLock<T>(tableId: string, fn: () => Promise<T>): Promise<T> {
    const prev = this.roomLocks.get(tableId) ?? Promise.resolve();
    const next = prev.catch(() => undefined).then(fn);
    this.roomLocks.set(tableId, next);
    try {
      return await next;
    } finally {
      if (this.roomLocks.get(tableId) === next) {
        this.roomLocks.delete(tableId);
      }
    }
  }

  private clearRoomTimer(tableId: string): void {
    const existing = this.activeTimers.get(tableId);
    if (existing) {
      clearTimeout(existing);
      this.activeTimers.delete(tableId);
    }
  }

  private clearBotTimer(tableId: string): void {
    const key = `bot:${tableId}`;
    const existing = this.activeTimers.get(key);
    if (existing) {
      clearTimeout(existing);
      this.activeTimers.delete(key);
    }
  }

  shutdown(): void {
    this.isShuttingDown = true;
    for (const timer of this.activeTimers.values()) {
      clearTimeout(timer);
    }
    this.activeTimers.clear();
  }

  listPublicTables(): (TableConfig & { playerCount: number; phase: GameState['phase'] })[] {
    const list: (TableConfig & { playerCount: number; phase: GameState['phase'] })[] = [];
    for (const room of this.rooms.values()) {
      if (!room.state.config.isPrivate && room.state.phase === 'waiting_room') {
        list.push({
          ...room.state.config,
          playerCount: room.state.players.length,
          phase: room.state.phase,
        });
      }
    }
    return list;
  }

  getRoom(tableId: string): RoomRecord {
    const room = this.rooms.get(tableId);
    if (!room) {
      throw new HttpError(404, 'Table not found');
    }
    return room;
  }

  getRoomVersion(tableId: string): number {
    return this.getRoom(tableId).version;
  }

  isUserInRoom(tableId: string, userId: string): boolean {
    const room = this.rooms.get(tableId);
    if (!room) {
      return false;
    }
    return room.state.players.some(p => p.id === userId);
  }

  async createTable(params: {
    mode: PoolMode;
    maxPlayers: 2 | 6;
    entryFeePaise: number;
    platformFeeBps: number;
    isPrivate: boolean;
    waitingTimeoutSeconds?: number;
    isFriendTable?: boolean;
    hostUserId?: string;
  }): Promise<RoomRecord> {
    const tableId = `tbl_${crypto.randomUUID().slice(0, 8)}`;
    const inviteCode = params.isPrivate
      ? crypto.randomBytes(3).toString('hex').toUpperCase()
      : undefined;

    await this.db.query(
      `INSERT INTO matches (id, mode, max_players, entry_fee_paise, platform_fee_bps, prize_pool_paise, status, is_private, invite_code)
       VALUES ($1,$2,$3,$4,$5,0,'waiting',$6,$7)`,
      [
        tableId,
        params.mode,
        params.maxPlayers,
        params.entryFeePaise,
        params.platformFeeBps,
        params.isPrivate,
        inviteCode ?? null,
      ],
    );

    const lease = await this.coordStore.acquireRoomLease(
      tableId,
      this.workerId,
      this.timerConfig.leaseTtlMs,
    );

    const room: RoomRecord = {
      state: {
        config: {
          tableId,
          mode: params.mode,
          maxPlayers: params.maxPlayers,
          entryFee: params.entryFeePaise,
          platformFeeBps: params.platformFeeBps,
          isPrivate: params.isPrivate,
          inviteCode,
          waitingTimeoutSeconds: params.waitingTimeoutSeconds ?? 30,
          ...(params.isFriendTable ? { isFriendTable: true } : {}),
          ...(params.hostUserId ? { hostUserId: params.hostUserId } : {}),
        },
        dealNumber: 0,
        phase: 'waiting_room',
        players: [],
        deck: { closedPile: [], openPile: [], wildJokerCard: null },
        jokerConfig: { wildJokerRank: null },
        turn: createInitialTurnState(),
        prizePool: 0,
      },
      version: 1,
      fencingToken: lease.fencingToken,
      lockedPerUserPaise: {},
      splitVotes: {},
      readyPlayerIds: [],
      botIds: [],
      missedMoves: {},
      isExtraTime: false,
      firstActorIndex: 0,
      createdAt: Date.now(),
    };
    this.rooms.set(tableId, room);
    await this.persistSnapshotAndEvent(room, 'room_state', null, undefined, {
      phase: room.state.phase,
    });
    this.scheduleWaitingTimer(room);
    return room;
  }

  async findOrCreatePublicTable(params: {
    mode: PoolMode;
    maxPlayers: 2 | 6;
    entryFeePaise: number;
    platformFeeBps: number;
  }): Promise<RoomRecord> {
    for (const room of this.rooms.values()) {
      const cfg = room.state.config;
      if (
        !cfg.isPrivate &&
        room.state.phase === 'waiting_room' &&
        cfg.mode === params.mode &&
        cfg.maxPlayers === params.maxPlayers &&
        cfg.entryFee === params.entryFeePaise &&
        room.state.players.length < cfg.maxPlayers
      ) {
        return room;
      }
    }
    return this.createTable({
      ...params,
      isPrivate: false,
    });
  }

  /** Rooms that count as an active match for this player (rule: one at a time). */
  findActiveRoomForUser(userId: string, exceptTableId?: string): RoomRecord | null {
    for (const room of this.rooms.values()) {
      if (room.state.config.tableId === exceptTableId) continue;
      const phase = room.state.phase;
      if (phase === 'completed' || phase === 'cancelled') continue;
      const me = room.state.players.find(p => p.id === userId);
      if (!me) continue;
      if (me.status === 'eliminated') continue;
      return room;
    }
    return null;
  }

  findRoom(tableId: string): RoomRecord | null {
    return this.rooms.get(tableId) ?? null;
  }

  /** Cancel a waiting table (e.g. a matchmaking group that could not be seated). */
  async cancelWaitingTable(tableId: string, reason: string): Promise<void> {
    return this.withRoomLock(tableId, async () => {
      const room = this.rooms.get(tableId);
      if (!room || room.state.phase !== 'waiting_room') return;
      await this.cancelWaitingTableInternal(room, reason);
    });
  }

  findByInviteCode(inviteCode: string): RoomRecord {
    const normalized = inviteCode.trim().toUpperCase();
    for (const room of this.rooms.values()) {
      if (room.state.config.inviteCode === normalized) {
        return room;
      }
    }
    throw new HttpError(404, 'Private table invite code not found');
  }

  async joinTable(params: {
    tableId: string;
    userId: string;
    displayName: string;
    /** Refuse when the player already has another active match. */
    exclusive?: boolean;
    /** Runs inside the room lock after capacity checks, before the seat is taken. */
    beforeSeat?: (room: RoomRecord) => Promise<void> | void;
  }): Promise<GameState> {
    return this.withRoomLock(params.tableId, async () => {
      const room = this.getRoom(params.tableId);
      if (room.state.players.some(p => p.id === params.userId)) {
        return this.getSanitizedStateForPlayer(params.tableId, params.userId);
      }
      if (room.state.phase === 'cancelled' || room.state.phase === 'completed') {
        throw new HttpError(410, 'Table is closed');
      }
      if (params.exclusive && this.findActiveRoomForUser(params.userId, params.tableId)) {
        throw new HttpError(409, 'You are already playing another match');
      }
      if (room.state.phase !== 'waiting_room') {
        throw new HttpError(409, 'Match already started');
      }
      if (room.state.players.length >= room.state.config.maxPlayers) {
        throw new HttpError(409, 'Table is full');
      }
      if (params.beforeSeat) {
        await params.beforeSeat(room);
      }

      const entryFee = room.state.config.entryFee;
      if (entryFee > 0) {
        await this.walletService.reserveMatchEntry(
          params.userId,
          params.tableId,
          entryFee,
          `entry:${params.tableId}:${params.userId}`,
        );
        room.lockedPerUserPaise[params.userId] =
          (room.lockedPerUserPaise[params.userId] ?? 0) + entryFee;
      }

      const player: Player = {
        id: params.userId,
        displayName: params.displayName,
        seatIndex: room.state.players.length,
        status: 'waiting',
        hand: [],
        turnsTaken: 0,
        dealScore: 0,
        totalScore: 0,
        isMaskedBeforeToss: true,
        connected: true,
        rejoinCount: 0,
      };
      room.state.players.push(player);
      room.state.prizePool += entryFee;

      await this.db.query(
        `UPDATE matches SET prize_pool_paise = $2 WHERE id = $1`,
        [params.tableId, room.state.prizePool],
      );
      await this.upsertMatchPlayer(params.tableId, player, false);

      await this.persistSnapshotAndEvent(room, 'player_joined', params.userId, undefined, {
        userId: params.userId,
        seatIndex: player.seatIndex,
        playerCount: room.state.players.length,
      });

      if (room.state.players.length === room.state.config.maxPlayers) {
        await this.startMatchInternal(room);
      }

      return this.getSanitizedStateForPlayer(params.tableId, params.userId);
    });
  }

  async addBotsToTable(tableId: string, count?: number): Promise<GameState> {
    return this.withRoomLock(tableId, async () => {
      const room = this.getRoom(tableId);
      if (room.state.phase !== 'waiting_room') {
        throw new HttpError(409, 'Cannot add bots after match has started');
      }
      if (room.state.config.entryFee > 0) {
        throw new HttpError(403, 'Bots are only allowed on free/practice tables');
      }
      const slotsAvailable = room.state.config.maxPlayers - room.state.players.length;
      const toAdd = Math.min(slotsAvailable, count ?? slotsAvailable);
      for (let i = 0; i < toAdd; i++) {
        const botIndex = room.botIds.length + 1;
        const botId = `bot_${tableId}_${botIndex}`;
        room.botIds.push(botId);
        const botPlayer: Player = {
          id: botId,
          displayName: `Bot ${botIndex}`,
          seatIndex: room.state.players.length,
          status: 'waiting',
          hand: [],
          turnsTaken: 0,
          dealScore: 0,
          totalScore: 0,
          isMaskedBeforeToss: true,
          connected: true,
          rejoinCount: 0,
        };
        room.state.players.push(botPlayer);
        room.readyPlayerIds.push(botId);
      }

      await this.persistSnapshotAndEvent(room, 'player_joined', null, undefined, {
        botsAdded: toAdd,
        playerCount: room.state.players.length,
      });

      if (room.state.players.length === room.state.config.maxPlayers) {
        await this.startMatchInternal(room);
      }
      return this.getSanitizedStateForPlayer(tableId, room.state.players[0]?.id ?? '');
    });
  }

  async setPlayerReady(tableId: string, userId: string, ready = true): Promise<void> {
    return this.withRoomLock(tableId, async () => {
      const room = this.getRoom(tableId);
      if (room.state.phase !== 'waiting_room') {
        return;
      }
      this.findPlayer(room, userId);
      if (ready && !room.readyPlayerIds.includes(userId)) {
        room.readyPlayerIds.push(userId);
      } else if (!ready) {
        room.readyPlayerIds = room.readyPlayerIds.filter(id => id !== userId);
      }

      await this.persistSnapshotAndEvent(room, 'room_state', userId, undefined, {
        readyPlayerIds: room.readyPlayerIds,
      });

      if (
        room.state.players.length >= 2 &&
        room.state.players.every(p => room.readyPlayerIds.includes(p.id))
      ) {
        await this.startMatchInternal(room);
      }
    });
  }

  async leaveTable(tableId: string, userId: string): Promise<void> {
    return this.withRoomLock(tableId, async () => {
      const room = this.getRoom(tableId);
      const player = this.findPlayer(room, userId);

      if (room.state.phase === 'waiting_room') {
        room.state.players = room.state.players.filter(p => p.id !== userId);
        room.readyPlayerIds = room.readyPlayerIds.filter(id => id !== userId);
        room.state.players.forEach((p, idx) => {
          p.seatIndex = idx;
        });

        const locked = room.lockedPerUserPaise[userId] ?? 0;
        if (locked > 0) {
          await this.settlementService.cancelAndRefundMatch({
            matchId: tableId,
            lockedPerUserPaise: { [userId]: locked },
            reason: 'player_left_waiting_room',
          });
          delete room.lockedPerUserPaise[userId];
          room.state.prizePool = Math.max(0, room.state.prizePool - locked);
        }

        await this.persistSnapshotAndEvent(room, 'player_left', userId, undefined, {
          userId,
          playerCount: room.state.players.length,
        });

        const remainingHumans = room.state.players.filter(p => !room.botIds.includes(p.id));
        if (remainingHumans.length === 0) {
          await this.cancelWaitingTableInternal(room, 'all_humans_left');
        }
        return;
      }

      if (room.state.phase === 'in_progress' && player.status === 'active') {
        await this.dropPlayerInternal(room, userId, true);
      }
    });
  }

  async startMatch(tableId: string): Promise<void> {
    return this.withRoomLock(tableId, async () => {
      const room = this.getRoom(tableId);
      await this.startMatchInternal(room);
    });
  }

  private async startMatchInternal(room: RoomRecord): Promise<void> {
    if (room.state.players.length < 2) {
      throw new HttpError(400, 'At least 2 players required to start');
    }
    this.clearRoomTimer(room.state.config.tableId);

    const deck = shuffleCards(createDoubleDeck(), max => crypto.randomInt(0, max));
    const drawnCards: Record<string, Card> = {};
    let winner = room.state.players[0];
    let bestCard = deck[0];

    room.state.players.forEach((p, idx) => {
      const card = deck[idx];
      drawnCards[p.id] = card;
      p.isMaskedBeforeToss = false;
      p.status = 'active';
      if (idx === 0 || compareTossCards(card, bestCard) > 0) {
        bestCard = card;
        winner = p;
      }
    });

    const seatOrderBefore = room.state.players.map(p => p.id);
    room.state.toss = { winnerPlayerId: winner.id, drawnCards, seatOrderBefore };
    // Re-seat by toss (as offline): highest card first, then descending,
    // clockwise. Turn order follows the seats, so the winner plays first.
    room.state.players.sort((a, b) => compareTossCards(drawnCards[b.id], drawnCards[a.id]));
    room.state.players.forEach((p, idx) => {
      p.seatIndex = idx;
    });
    room.firstActorIndex = 0;

    await this.db.query(`UPDATE matches SET status = 'in_progress' WHERE id = $1`, [
      room.state.config.tableId,
    ]);
    await this.persistSnapshotAndEvent(room, 'toss_result', null, undefined, {
      winnerPlayerId: winner.id,
      drawnCards,
    });

    await this.startNextDealInternal(room);
    // Clients play the waiting countdown, toss and re-seat (~7s) first: the
    // opening turn's clock starts after that, not during it.
    room.state.turn.turnStartedAt = Date.now() + (this.timerConfig.matchIntroMs ?? 0);
    this.scheduleTurnTimer(room);
  }

  startNextDeal(tableId: string): void {
    const room = this.getRoom(tableId);
    this.startNextDealSync(room);
  }

  private startNextDealSync(room: RoomRecord): void {
    this.clearRoomTimer(room.state.config.tableId);
    this.clearBotTimer(room.state.config.tableId);

    room.state.dealNumber += 1;
    room.state.phase = 'in_progress';
    room.splitVotes = {};
    room.isExtraTime = false;
    room.submittedScores = {};
    room.state.declaration = undefined;

    const activePlayers = room.state.players.filter(p => p.status !== 'eliminated');
    const shuffled = shuffleCards(createDoubleDeck(), max => crypto.randomInt(0, max));

    let cursor = 0;
    for (const player of activePlayers) {
      player.status = 'active';
      player.turnsTaken = 0;
      player.dealScore = 0;
      player.groups = undefined;
      player.hand = shuffled.slice(cursor, cursor + 13);
      room.missedMoves[player.id] = 0;
      cursor += 13;
    }

    const wildCard = shuffled[cursor++];
    const openFirst = shuffled[cursor++];
    const closedPile = shuffled.slice(cursor);

    room.state.deck = {
      closedPile,
      openPile: [openFirst],
      wildJokerCard: wildCard,
    };
    room.state.jokerConfig = {
      wildJokerRank: resolveWildJokerRank(wildCard),
    };

    // Rotate starting actor clockwise on subsequent deals
    const actorIdx =
      room.state.dealNumber === 1
        ? room.firstActorIndex % activePlayers.length
        : (room.firstActorIndex + room.state.dealNumber - 1) % activePlayers.length;
    const firstActor = activePlayers[actorIdx] ?? activePlayers[0];

    room.state.turn = {
      activePlayerId: firstActor.id,
      phase: 'draw',
      primaryTimerSeconds: Math.round(this.timerConfig.primaryTurnMs / 1000),
      extraTimerSeconds: Math.round(this.timerConfig.extraTurnMs / 1000),
      turnStartedAt: Date.now(),
    };
  }

  private async startNextDealInternal(room: RoomRecord): Promise<void> {
    const eventType = room.state.dealNumber === 0 ? 'cards_dealt' : 'next_deal_started';
    this.startNextDealSync(room);

    await this.persistSnapshotAndEvent(room, eventType, null, undefined, {
      dealNumber: room.state.dealNumber,
      wildJokerRank: room.state.jokerConfig.wildJokerRank,
      activePlayerId: room.state.turn.activePlayerId,
    });
    await this.persistSnapshotAndEvent(room, 'turn_started', null, undefined, {
      activePlayerId: room.state.turn.activePlayerId,
      phase: room.state.turn.phase,
      isExtraTime: false,
    });

    this.scheduleTurnTimer(room);
    this.scheduleBotTurnIfNeeded(room);
  }

  drawCard(tableId: string, userId: string, source: 'closed' | 'open'): Card {
    const room = this.getRoom(tableId);
    return this.drawCardInternal(room, userId, source);
  }

  private drawCardInternal(
    room: RoomRecord,
    userId: string,
    source: 'closed' | 'open',
  ): Card {
    this.assertTurn(room, userId, 'draw');
    const player = this.findPlayer(room, userId);

    if (source === 'closed' && room.state.deck.closedPile.length === 0) {
      if (room.state.deck.openPile.length > 1) {
        const topOpen = room.state.deck.openPile.pop()!;
        const recycled = shuffleCards(
          room.state.deck.openPile,
          max => crypto.randomInt(0, max),
        );
        room.state.deck.closedPile = recycled;
        room.state.deck.openPile = [topOpen];
      }
    }

    const card =
      source === 'closed'
        ? room.state.deck.closedPile.pop()
        : room.state.deck.openPile.pop();
    if (!card) {
      throw new HttpError(409, `No cards remaining in ${source} pile`);
    }

    player.hand.push(card);
    room.state.turn.phase = 'discard';
    return card;
  }

  discardCard(tableId: string, userId: string, cardId: string): void {
    const room = this.getRoom(tableId);
    this.discardCardInternal(room, userId, cardId);
  }

  private discardCardInternal(room: RoomRecord, userId: string, cardId: string): Card {
    this.assertTurn(room, userId, 'discard');
    const player = this.findPlayer(room, userId);

    const idx = player.hand.findIndex(c => c.id === cardId);
    if (idx === -1) {
      throw new HttpError(400, 'Card not in player hand');
    }
    const [discarded] = player.hand.splice(idx, 1);
    room.state.deck.openPile.push(discarded);
    player.turnsTaken += 1;
    room.missedMoves[userId] = 0;

    this.advanceTurn(room);
    return discarded;
  }

  async dropPlayer(tableId: string, userId: string): Promise<void> {
    return this.withRoomLock(tableId, async () => {
      const room = this.getRoom(tableId);
      await this.dropPlayerInternal(room, userId, false);
    });
  }

  private async dropPlayerInternal(
    room: RoomRecord,
    userId: string,
    allowOutOfTurn: boolean,
  ): Promise<void> {
    if (!allowOutOfTurn) {
      this.assertTurn(room, userId, 'draw');
    } else if (room.state.phase !== 'in_progress') {
      throw new HttpError(409, 'Match is not in progress');
    }

    const player = this.findPlayer(room, userId);
    const penalties = POOL_DROP_PENALTIES[room.state.config.mode];
    const penalty =
      player.turnsTaken === 0 ? penalties.firstDrop : penalties.middleDrop;

    // If player had drawn a 14th card before timing out/dropping, return it to openPile
    if (player.hand.length === 14) {
      const returned = player.hand.pop()!;
      room.state.deck.openPile.push(returned);
    }

    player.status = 'dropped';
    player.dealScore = penalty;
    player.totalScore += penalty;
    if (isPlayerEliminated(player.totalScore, room.state.config.mode)) {
      player.status = 'eliminated';
    }

    await this.persistSnapshotAndEvent(room, 'player_dropped', userId, undefined, {
      userId,
      penalty,
      totalScore: player.totalScore,
      status: player.status,
    });

    const remaining = room.state.players.filter(p => p.status === 'active');
    if (remaining.length === 1) {
      await this.concludeDeal(room, remaining[0].id);
      return;
    }

    if (room.state.turn.activePlayerId === userId) {
      this.advanceTurn(room);
      await this.persistSnapshotAndEvent(room, 'turn_started', null, undefined, {
        activePlayerId: room.state.turn.activePlayerId,
        phase: room.state.turn.phase,
        isExtraTime: false,
      });
      this.scheduleTurnTimer(room);
      this.scheduleBotTurnIfNeeded(room);
    }
  }

  async declareHand(
    tableId: string,
    userId: string,
    groups: { id: string; cards: Card[] }[],
    closingDiscardId?: string,
  ): Promise<{ valid: boolean; deadwoodPoints: number }> {
    return this.withRoomLock(tableId, async () => {
      const room = this.getRoom(tableId);
      return this.declareHandInternal(room, userId, groups, closingDiscardId);
    });
  }

  private async declareHandInternal(
    room: RoomRecord,
    userId: string,
    groups: { id: string; cards: Card[] }[],
    closingDiscardId?: string,
  ): Promise<{ valid: boolean; deadwoodPoints: number }> {
    if (room.state.phase !== 'in_progress') {
      throw new HttpError(409, 'Match is not in progress');
    }
    const player = this.findPlayer(room, userId);
    if (room.state.turn.activePlayerId !== userId) {
      throw new HttpError(409, 'Not your turn');
    }

    if (closingDiscardId && player.hand.length === 14) {
      const idx = player.hand.findIndex(c => c.id === closingDiscardId);
      if (idx === -1) {
        throw new HttpError(400, 'Closing discard card not in player hand');
      }
      const [discarded] = player.hand.splice(idx, 1);
      room.state.deck.openPile.push(discarded);
    }

    if (player.hand.length !== 13) {
      throw new HttpError(400, 'Hand must contain exactly 13 cards to declare');
    }

    if (!verifyDeclaredCardsMatchHand(groups, player.hand)) {
      throw new HttpError(400, 'Declared cards do not match player hand');
    }

    const validation = validateHandDeclaration(groups, room.state.jokerConfig);
    if (!validation.isValidDeclaration) {
      const fullCount = POOL_DROP_PENALTIES[room.state.config.mode].fullCount;
      player.status = 'dropped';
      player.dealScore = fullCount;
      player.totalScore += fullCount;
      if (isPlayerEliminated(player.totalScore, room.state.config.mode)) {
        player.status = 'eliminated';
      }

      await this.persistSnapshotAndEvent(room, 'declaration_result', userId, undefined, {
        userId,
        valid: false,
        penalty: fullCount,
      });

      const remaining = room.state.players.filter(p => p.status === 'active');
      if (remaining.length === 1) {
        await this.concludeDeal(room, remaining[0].id);
      } else {
        this.advanceTurn(room);
        await this.persistSnapshotAndEvent(room, 'turn_started', null, undefined, {
          activePlayerId: room.state.turn.activePlayerId,
          phase: room.state.turn.phase,
          isExtraTime: false,
        });
        this.scheduleTurnTimer(room);
        this.scheduleBotTurnIfNeeded(room);
      }
      return { valid: false, deadwoodPoints: fullCount };
    }

    player.status = 'declared';
    player.groups = validation.groups;
    room.submittedScores = {};
    const others = room.state.players.filter(p => p.status === 'active' && p.id !== userId);
    const humans = others.filter(p => !room.botIds.includes(p.id));
    if (humans.length === 0 || !this.timerConfig.enableTimers) {
      await this.persistSnapshotAndEvent(room, 'declaration_result', userId, undefined, {
        userId,
        valid: true,
        deadwoodPoints: 0,
      });
      await this.concludeDeal(room, player.id);
      return { valid: true, deadwoodPoints: 0 };
    }
    // Valid show: everyone else gets a window to arrange and submit their
    // cards; they are scored on what they submit (only ungrouped cards count).
    this.clearRoomTimer(room.state.config.tableId);
    this.clearBotTimer(room.state.config.tableId);
    room.state.phase = 'declaring';
    room.state.declaration = {
      declarerId: userId,
      deadlineAt: Date.now() + (this.timerConfig.declareWindowMs ?? 30_000),
      submittedIds: [],
    };
    await this.persistSnapshotAndEvent(room, 'declaration_result', userId, undefined, {
      userId,
      valid: true,
      deadwoodPoints: 0,
      deadlineAt: room.state.declaration.deadlineAt,
    });
    this.scheduleDeclareTimer(room);
    return { valid: true, deadwoodPoints: 0 };
  }

  private async submitGroupsInternal(
    room: RoomRecord,
    userId: string,
    groups: { id: string; cards: Card[] }[],
  ): Promise<void> {
    const decl = room.state.declaration;
    if (room.state.phase !== 'declaring' || !decl) {
      throw new HttpError(409, 'Nothing to submit: no declaration in progress');
    }
    const player = this.findPlayer(room, userId);
    if (player.status !== 'active' || userId === decl.declarerId) {
      throw new HttpError(409, 'You do not need to submit cards');
    }
    if (decl.submittedIds.includes(userId)) {
      throw new HttpError(409, 'Cards already submitted');
    }
    if (!verifyDeclaredCardsMatchHand(groups, player.hand)) {
      throw new HttpError(400, 'Submitted cards do not match your hand');
    }
    const result = validateHandDeclaration(groups, room.state.jokerConfig);
    player.groups = result.groups;
    room.submittedScores = room.submittedScores ?? {};
    room.submittedScores[userId] = result.isValidDeclaration ? 0 : result.deadwoodPoints;
    decl.submittedIds.push(userId);
    await this.persistSnapshotAndEvent(room, 'room_state', userId, undefined, {
      submittedGroups: userId,
    });
    const pending = room.state.players.filter(
      p =>
        p.status === 'active' &&
        p.id !== decl.declarerId &&
        !room.botIds.includes(p.id) &&
        !decl.submittedIds.includes(p.id),
    );
    if (pending.length === 0) {
      await this.finishDeclaration(room);
    }
  }

  private async finishDeclaration(room: RoomRecord): Promise<void> {
    const decl = room.state.declaration;
    if (room.state.phase !== 'declaring' || !decl) return;
    this.clearRoomTimer(room.state.config.tableId);
    room.state.phase = 'in_progress';
    room.state.declaration = undefined;
    await this.concludeDeal(room, decl.declarerId);
  }

  private scheduleDeclareTimer(room: RoomRecord): void {
    const tableId = room.state.config.tableId;
    this.clearRoomTimer(tableId);
    const decl = room.state.declaration;
    if (!decl) return;
    const timer = setTimeout(() => {
      void this.withRoomLock(tableId, async () => {
        const current = this.rooms.get(tableId);
        if (!current || current.state.phase !== 'declaring') return;
        await this.finishDeclaration(current);
      }).catch(err => logger.error({ err, tableId }, 'Declare window timer error'));
    }, Math.max(0, decl.deadlineAt - Date.now()) + 300);
    timer.unref();
    this.activeTimers.set(tableId, timer);
  }

  async rejoinPlayer(tableId: string, userId: string): Promise<void> {
    return this.withRoomLock(tableId, async () => {
      const room = this.getRoom(tableId);
      await this.rejoinPlayerInternal(room, userId);
    });
  }

  private async rejoinPlayerInternal(room: RoomRecord, userId: string): Promise<void> {
    if (room.state.phase !== 'scoreboard') {
      throw new HttpError(409, 'Rejoin only allowed during scoreboard');
    }
    const player = this.findPlayer(room, userId);
    if (player.status !== 'eliminated') {
      throw new HttpError(409, 'Player is not eliminated');
    }

    const activeScores = room.state.players
      .filter(p => p.status !== 'eliminated')
      .map(p => p.totalScore);
    const highestActive = Math.max(...activeScores, 0);

    if (!canPlayerRejoin(highestActive, room.state.config.mode)) {
      throw new HttpError(409, 'Rejoin not permitted at current table score');
    }

    const entryFee = room.state.config.entryFee;
    if (entryFee > 0) {
      await this.walletService.reserveMatchEntry(
        userId,
        room.state.config.tableId,
        entryFee,
        `rejoin:${room.state.config.tableId}:${room.state.dealNumber}:${userId}`,
      );
      room.lockedPerUserPaise[userId] =
        (room.lockedPerUserPaise[userId] ?? 0) + entryFee;
      room.state.prizePool += entryFee;
    }

    player.totalScore = computeRejoinScore(highestActive);
    player.status = 'active';
    player.rejoinCount += 1;

    await this.upsertMatchPlayer(room.state.config.tableId, player, room.botIds.includes(userId));
    await this.persistSnapshotAndEvent(room, 'scoreboard_updated', userId, undefined, {
      rejoinedUserId: userId,
      totalScore: player.totalScore,
      prizePool: room.state.prizePool,
    });
  }

  async votePrizeSplit(tableId: string, userId: string, accept: boolean): Promise<boolean> {
    return this.withRoomLock(tableId, async () => {
      const room = this.getRoom(tableId);
      return this.votePrizeSplitInternal(room, userId, accept);
    });
  }

  private async votePrizeSplitInternal(
    room: RoomRecord,
    userId: string,
    accept: boolean,
  ): Promise<boolean> {
    if (room.state.phase !== 'scoreboard') {
      throw new HttpError(409, 'Prize split only available during scoreboard');
    }
    const active = room.state.players.filter(p => p.status !== 'eliminated');
    if (active.length < 2 || active.length > 3) {
      throw new HttpError(409, 'Split only available when 2-3 players remain');
    }
    room.splitVotes[userId] = accept;

    const allAccepted = active.every(p => room.splitVotes[p.id] === true);
    if (!allAccepted) {
      await this.persistSnapshotAndEvent(room, 'scoreboard_updated', userId, undefined, {
        splitVotes: room.splitVotes,
      });
      return false;
    }

    const totalPool = room.state.prizePool;
    const fee = Math.floor((totalPool * room.state.config.platformFeeBps) / 10_000);
    const netPool = totalPool - fee;
    const perPlayer = Math.floor(netPool / active.length);
    const payouts = active.map((p, i) => ({
      userId: p.id,
      amountPaise: i === 0 ? netPool - perPlayer * (active.length - 1) : perPlayer,
    }));

    await this.settlementService.settleMatch({
      matchId: room.state.config.tableId,
      participantUserIds: Object.keys(room.lockedPerUserPaise),
      totalPoolPaise: totalPool,
      platformFeeBps: room.state.config.platformFeeBps,
      payouts,
      lockedPerUserPaise: room.lockedPerUserPaise,
      idempotencyKey: `settle:${room.state.config.tableId}:split`,
    });

    this.clearRoomTimer(room.state.config.tableId);
    this.clearBotTimer(room.state.config.tableId);
    room.state.phase = 'completed';

    await this.persistSnapshotAndEvent(room, 'match_completed', null, undefined, {
      split: true,
      payouts,
    });
    return true;
  }

  /**
   * Single authoritative pathway for WebSocket/REST client actions with
   * actionId idempotency, expectedVersion optimistic concurrency, and fencing.
   */
  async processClientAction(
    tableId: string,
    userId: string,
    envelope: { actionId: string; expectedVersion: number; action: ClientAction },
  ): Promise<{ ack: ActionAck; state: GameState }> {
    const cachedAck = await this.coordStore.getProcessedAction(tableId, envelope.actionId);
    if (cachedAck) {
      const ack = JSON.parse(cachedAck) as ActionAck;
      return {
        ack: { ...ack, duplicate: true },
        state: this.getSanitizedStateForPlayer(tableId, userId),
      };
    }

    return this.withRoomLock(tableId, async () => {
      const cachedInLock = await this.coordStore.getProcessedAction(tableId, envelope.actionId);
      if (cachedInLock) {
        const ack = JSON.parse(cachedInLock) as ActionAck;
        return {
          ack: { ...ack, duplicate: true },
          state: this.getSanitizedStateForPlayer(tableId, userId),
        };
      }

      const room = this.getRoom(tableId);
      // Group submissions race each other by design: no version check.
      if (envelope.action.type !== 'submit_groups' && envelope.expectedVersion !== room.version) {
        throw new HttpError(
          409,
          `State version conflict: expected ${envelope.expectedVersion}, actual ${room.version}`,
        );
      }

      const act = envelope.action;
      if (act.type === 'draw') {
        const card = this.drawCardInternal(room, userId, act.source);
        await this.persistSnapshotAndEvent(room, 'card_drawn', userId, envelope.actionId, {
          userId,
          source: act.source,
          closedPileCount: room.state.deck.closedPile.length,
          openPileTop: room.state.deck.openPile[room.state.deck.openPile.length - 1] ?? null,
        });
        void card;
      } else if (act.type === 'discard') {
        const discarded = this.discardCardInternal(room, userId, act.cardId);
        await this.persistSnapshotAndEvent(room, 'card_discarded', userId, envelope.actionId, {
          userId,
          card: discarded,
        });
        await this.persistSnapshotAndEvent(room, 'turn_started', null, undefined, {
          activePlayerId: room.state.turn.activePlayerId,
          phase: room.state.turn.phase,
          isExtraTime: false,
        });
        this.scheduleTurnTimer(room);
        this.scheduleBotTurnIfNeeded(room);
      } else if (act.type === 'drop') {
        await this.dropPlayerInternal(room, userId, false);
      } else if (act.type === 'declare') {
        await this.declareHandInternal(room, userId, act.groups, act.closingDiscardId);
      } else if (act.type === 'submit_groups') {
        await this.submitGroupsInternal(room, userId, act.groups as { id: string; cards: Card[] }[]);
      } else if (act.type === 'rejoin') {
        await this.rejoinPlayerInternal(room, userId);
      } else if (act.type === 'split_vote') {
        await this.votePrizeSplitInternal(room, userId, act.accept);
      } else if (act.type === 'ready') {
        if (room.state.phase === 'waiting_room') {
          if (act.ready && !room.readyPlayerIds.includes(userId)) {
            room.readyPlayerIds.push(userId);
          } else if (!act.ready) {
            room.readyPlayerIds = room.readyPlayerIds.filter(id => id !== userId);
          }
          await this.persistSnapshotAndEvent(room, 'room_state', userId, envelope.actionId, {
            readyPlayerIds: room.readyPlayerIds,
          });
          if (
            room.state.players.length >= 2 &&
            room.state.players.every(p => room.readyPlayerIds.includes(p.id))
          ) {
            await this.startMatchInternal(room);
          }
        }
      } else if (act.type === 'leave') {
        if (room.state.phase === 'waiting_room') {
          room.state.players = room.state.players.filter(p => p.id !== userId);
          room.readyPlayerIds = room.readyPlayerIds.filter(id => id !== userId);
          await this.persistSnapshotAndEvent(room, 'player_left', userId, envelope.actionId, {
            userId,
          });
        } else if (room.state.phase === 'in_progress') {
          await this.dropPlayerInternal(room, userId, true);
        }
      }

      const ack: ActionAck = {
        type: 'game:action_ack',
        tableId,
        actionId: envelope.actionId,
        ok: true,
        version: room.version,
      };
      await this.coordStore.recordProcessedAction(
        tableId,
        envelope.actionId,
        JSON.stringify(ack),
        5 * 60_000,
      );

      return {
        ack,
        state: this.getSanitizedStateForPlayer(tableId, userId),
      };
    });
  }

  setConnectionState(tableId: string, userId: string, connected: boolean): void {
    const room = this.rooms.get(tableId);
    if (!room) {
      return;
    }
    const player = room.state.players.find(p => p.id === userId);
    if (player) {
      player.connected = connected;
      if (connected) {
        void this.persistSnapshotAndEvent(room, 'player_reconnected', userId, undefined, {
          userId,
        });
      }
    }
  }

  getSanitizedStateForPlayer(
    tableId: string,
    viewerId: string,
  ): GameState & { version: number; readyPlayerIds: string[] } {
    const room = this.getRoom(tableId);
    const revealHands =
      room.state.phase === 'scoreboard' || room.state.phase === 'completed';

    return {
      ...room.state,
      version: room.version,
      readyPlayerIds: [...room.readyPlayerIds],
      deck: {
        ...room.state.deck,
        closedPile: [], // Never leak closed pile order to clients
      },
      players: room.state.players.map(p => ({
        ...p,
        displayName:
          p.isMaskedBeforeToss && p.id !== viewerId ? 'Player' : p.displayName,
        hand: p.id === viewerId || revealHands ? p.hand : [],
        groups: p.id === viewerId || revealHands ? p.groups : undefined,
      })),
    };
  }

  /**
   * Recover active rooms from CoordStore after worker failure/restart.
   */
  async recoverRoomsFromStore(): Promise<string[]> {
    const roomIds = await this.coordStore.listRoomIds();
    const recovered: string[] = [];
    for (const tableId of roomIds) {
      const raw = await this.coordStore.loadRoomSnapshot(tableId);
      if (!raw) {
        continue;
      }
      const lease = await this.coordStore.acquireRoomLease(
        tableId,
        this.workerId,
        this.timerConfig.leaseTtlMs,
      );
      if (!lease.acquired) {
        continue;
      }
      const parsed = JSON.parse(raw) as RoomRecord;
      parsed.fencingToken = lease.fencingToken;
      this.rooms.set(tableId, parsed);
      recovered.push(tableId);

      if (parsed.state.phase === 'in_progress') {
        this.scheduleTurnTimer(parsed);
        this.scheduleBotTurnIfNeeded(parsed);
      } else if (parsed.state.phase === 'scoreboard') {
        this.scheduleScoreboardTimer(parsed);
      }
    }
    return recovered;
  }

  private async concludeDeal(room: RoomRecord, winnerId: string): Promise<void> {
    this.clearRoomTimer(room.state.config.tableId);
    this.clearBotTimer(room.state.config.tableId);

    const dealScores: Record<string, number> = {};
    for (const p of room.state.players) {
      if (p.id === winnerId) {
        p.dealScore = 0;
        dealScores[p.id] = 0;
        continue;
      }
      if (p.status === 'active') {
        const submitted = room.submittedScores?.[p.id];
        const pts =
          submitted !== undefined
            ? submitted
            : validateHandDeclaration([{ id: 'raw', cards: p.hand }], room.state.jokerConfig)
                .deadwoodPoints;
        p.dealScore = pts;
        p.totalScore += pts;
        if (isPlayerEliminated(p.totalScore, room.state.config.mode)) {
          p.status = 'eliminated';
        }
      }
      dealScores[p.id] = p.dealScore;
      await this.upsertMatchPlayer(
        room.state.config.tableId,
        p,
        room.botIds.includes(p.id),
      );
    }

    await this.recordMatchDeal(room, winnerId, dealScores);

    await this.persistSnapshotAndEvent(room, 'deal_completed', winnerId, undefined, {
      dealNumber: room.state.dealNumber,
      winnerId,
      dealScores,
    });

    const survivors = room.state.players.filter(p => p.status !== 'eliminated');
    if (survivors.length <= 1) {
      const champion = survivors[0]?.id ?? winnerId;
      const totalPool = room.state.prizePool;
      const fee = Math.floor((totalPool * room.state.config.platformFeeBps) / 10_000);
      await this.settlementService.settleMatch({
        matchId: room.state.config.tableId,
        participantUserIds: Object.keys(room.lockedPerUserPaise),
        totalPoolPaise: totalPool,
        platformFeeBps: room.state.config.platformFeeBps,
        payouts: [{ userId: champion, amountPaise: totalPool - fee }],
        lockedPerUserPaise: room.lockedPerUserPaise,
        idempotencyKey: `settle:${room.state.config.tableId}:winner`,
      });
      room.state.phase = 'completed';
      room.state.winnerId = champion;
      await this.persistSnapshotAndEvent(room, 'match_completed', champion, undefined, {
        winnerId: champion,
        prizePool: totalPool,
      });
      return;
    }

    room.state.phase = 'scoreboard';
    await this.persistSnapshotAndEvent(room, 'scoreboard_updated', null, undefined, {
      dealNumber: room.state.dealNumber,
      players: room.state.players.map(p => ({
        id: p.id,
        dealScore: p.dealScore,
        totalScore: p.totalScore,
        status: p.status,
      })),
    });

    this.scheduleScoreboardTimer(room);
  }

  private async cancelWaitingTableInternal(room: RoomRecord, reason: string): Promise<void> {
    this.clearRoomTimer(room.state.config.tableId);
    if (Object.keys(room.lockedPerUserPaise).length > 0) {
      await this.settlementService.cancelAndRefundMatch({
        matchId: room.state.config.tableId,
        lockedPerUserPaise: room.lockedPerUserPaise,
        reason,
      });
    } else {
      await this.db.query(
        `UPDATE matches SET status = 'cancelled', ended_at = NOW() WHERE id = $1`,
        [room.state.config.tableId],
      );
    }
    room.state.phase = 'cancelled';
    await this.persistSnapshotAndEvent(room, 'room_state', null, undefined, {
      phase: 'cancelled',
      reason,
    });
  }

  private advanceTurn(room: RoomRecord): void {
    const active = room.state.players.filter(p => p.status === 'active');
    if (active.length === 0) {
      return;
    }
    const idx = active.findIndex(p => p.id === room.state.turn.activePlayerId);
    const next = active[(idx + 1) % active.length];
    room.isExtraTime = false;
    room.state.turn = {
      activePlayerId: next.id,
      phase: 'draw',
      primaryTimerSeconds: Math.round(this.timerConfig.primaryTurnMs / 1000),
      extraTimerSeconds: Math.round(this.timerConfig.extraTurnMs / 1000),
      turnStartedAt: Date.now(),
    };
  }

  private scheduleWaitingTimer(room: RoomRecord): void {
    if (!this.timerConfig.enableTimers || this.isShuttingDown) {
      return;
    }
    const tableId = room.state.config.tableId;
    this.clearRoomTimer(tableId);
    const delayMs = room.state.config.waitingTimeoutSeconds * 1000;
    const timer = setTimeout(() => {
      void this.withRoomLock(tableId, async () => {
        const current = this.rooms.get(tableId);
        if (!current || current.state.phase !== 'waiting_room') {
          return;
        }
        if (current.state.players.length >= 2) {
          await this.startMatchInternal(current);
        } else {
          await this.cancelWaitingTableInternal(current, 'waiting_timeout');
        }
      }).catch(err => logger.error({ err, tableId }, 'Waiting timer error'));
    }, delayMs);
    timer.unref();
    this.activeTimers.set(tableId, timer);
  }

  private scheduleTurnTimer(room: RoomRecord): void {
    if (!this.timerConfig.enableTimers || this.isShuttingDown) {
      return;
    }
    const tableId = room.state.config.tableId;
    this.clearRoomTimer(tableId);
    if (room.state.phase !== 'in_progress' || !room.state.turn.activePlayerId) {
      return;
    }
    const activeId = room.state.turn.activePlayerId;
    const delayMs =
      (room.isExtraTime ? this.timerConfig.extraTurnMs : this.timerConfig.primaryTurnMs) +
      Math.max(0, room.state.turn.turnStartedAt - Date.now());

    const timer = setTimeout(() => {
      void this.withRoomLock(tableId, async () => {
        const current = this.rooms.get(tableId);
        if (
          !current ||
          current.state.phase !== 'in_progress' ||
          current.state.turn.activePlayerId !== activeId
        ) {
          return;
        }

        const missed = current.missedMoves[activeId] ?? 0;
        if (!current.isExtraTime && missed === 0) {
          current.isExtraTime = true;
          current.state.turn.turnStartedAt = Date.now();
          await this.persistSnapshotAndEvent(current, 'turn_started', null, undefined, {
            activePlayerId: activeId,
            phase: current.state.turn.phase,
            isExtraTime: true,
          });
          this.scheduleTurnTimer(current);
          return;
        }

        // Timeout: auto-drop
        current.missedMoves[activeId] = missed + 1;
        await this.dropPlayerInternal(current, activeId, true);
      }).catch(err => logger.error({ err, tableId }, 'Turn timer error'));
    }, delayMs);
    timer.unref();
    this.activeTimers.set(tableId, timer);
  }

  private scheduleScoreboardTimer(room: RoomRecord): void {
    if (!this.timerConfig.enableTimers || this.isShuttingDown) {
      return;
    }
    const tableId = room.state.config.tableId;
    this.clearRoomTimer(tableId);
    const timer = setTimeout(() => {
      void this.withRoomLock(tableId, async () => {
        const current = this.rooms.get(tableId);
        if (!current || current.state.phase !== 'scoreboard') {
          return;
        }
        await this.startNextDealInternal(current);
      }).catch(err => logger.error({ err, tableId }, 'Scoreboard timer error'));
    }, this.timerConfig.scoreboardDelayMs);
    timer.unref();
    this.activeTimers.set(tableId, timer);
  }

  private scheduleBotTurnIfNeeded(room: RoomRecord): void {
    if (!this.timerConfig.enableTimers || this.isShuttingDown) {
      return;
    }
    const tableId = room.state.config.tableId;
    this.clearBotTimer(tableId);
    const activeId = room.state.turn.activePlayerId;
    if (!activeId || room.state.phase !== 'in_progress' || !room.botIds.includes(activeId)) {
      return;
    }

    const timer = setTimeout(() => {
      void this.withRoomLock(tableId, async () => {
        const current = this.rooms.get(tableId);
        if (
          !current ||
          current.state.phase !== 'in_progress' ||
          current.state.turn.activePlayerId !== activeId
        ) {
          return;
        }
        const bot = this.findPlayer(current, activeId);
        const openTop =
          current.state.deck.openPile[current.state.deck.openPile.length - 1] ?? null;
        const source = decideBotDrawSource({
          hand: bot.hand,
          openPileTop: openTop,
          jokerConfig: current.state.jokerConfig,
        });
        this.drawCardInternal(current, activeId, source);
        await this.persistSnapshotAndEvent(current, 'card_drawn', activeId, undefined, {
          userId: activeId,
          source,
          isBot: true,
        });

        const decision = decideBotDiscardOrDeclare(bot.hand, current.state.jokerConfig);
        if (decision.canDeclare && decision.declareGroups) {
          await this.declareHandInternal(
            current,
            activeId,
            decision.declareGroups,
            decision.discardCardId,
          );
        } else {
          const discarded = this.discardCardInternal(
            current,
            activeId,
            decision.discardCardId,
          );
          await this.persistSnapshotAndEvent(current, 'card_discarded', activeId, undefined, {
            userId: activeId,
            card: discarded,
            isBot: true,
          });
          await this.persistSnapshotAndEvent(current, 'turn_started', null, undefined, {
            activePlayerId: current.state.turn.activePlayerId,
            phase: current.state.turn.phase,
            isExtraTime: false,
          });
          this.scheduleTurnTimer(current);
          this.scheduleBotTurnIfNeeded(current);
        }
      }).catch(err => logger.error({ err, tableId }, 'Bot turn error'));
    }, this.timerConfig.botTurnDelayMs);
    timer.unref();
    this.activeTimers.set(`bot:${tableId}`, timer);
  }

  private async persistSnapshotAndEvent(
    room: RoomRecord,
    eventType: CoordRoomEvent['type'],
    actorUserId: string | null,
    actionId: string | undefined,
    payload: Record<string, unknown>,
  ): Promise<void> {
    room.version += 1;
    await this.coordStore.renewRoomLease(
      room.state.config.tableId,
      this.workerId,
      room.fencingToken,
      this.timerConfig.leaseTtlMs,
    );
    const saved = await this.coordStore.saveRoomSnapshot(
      room.state.config.tableId,
      JSON.stringify(room),
      room.fencingToken,
    );
    if (!saved) {
      throw new HttpError(409, 'Room ownership lease lost (fencing token mismatch)');
    }

    const event: CoordRoomEvent = {
      tableId: room.state.config.tableId,
      version: room.version,
      type: eventType,
      timestamp: Date.now(),
      payload,
    };

    try {
      await this.db.query(
        `INSERT INTO match_events (match_id, version, event_type, actor_user_id, action_id, payload_json)
         VALUES ($1,$2,$3,$4,$5,$6)`,
        [
          room.state.config.tableId,
          room.version,
          eventType,
          actorUserId,
          actionId ?? null,
          JSON.stringify(payload),
        ],
      );
      if (eventType === 'deal_completed' || eventType === 'match_completed') {
        await this.db.query(
          `INSERT INTO outbox_events (aggregate_type, aggregate_id, event_type, payload_json)
           VALUES ('match', $1, $2, $3)`,
          [room.state.config.tableId, eventType, JSON.stringify(payload)],
        );
      }
    } catch {
      // Non-fatal in case actorUserId is a synthetic bot or schema 002 wasn't applied
    }

    await this.coordStore.publishRoomEvent(event);
  }

  private async upsertMatchPlayer(
    tableId: string,
    player: Player,
    isBot: boolean,
  ): Promise<void> {
    if (isBot) {
      return;
    }
    try {
      await this.db.query(
        `INSERT INTO match_players (match_id, user_id, seat_index, is_bot, status, total_score, rejoin_count)
         VALUES ($1,$2,$3,$4,$5,$6,$7)
         ON CONFLICT (match_id, user_id)
         DO UPDATE SET status = EXCLUDED.status, total_score = EXCLUDED.total_score, rejoin_count = EXCLUDED.rejoin_count`,
        [
          tableId,
          player.id,
          player.seatIndex,
          isBot,
          player.status,
          player.totalScore,
          player.rejoinCount,
        ],
      );
    } catch {
      // Tolerate missing table in isolated unit tests
    }
  }

  private async recordMatchDeal(
    room: RoomRecord,
    winnerId: string,
    dealScores: Record<string, number>,
  ): Promise<void> {
    try {
      await this.db.query(
        `INSERT INTO match_deals (id, match_id, deal_number, wild_joker_rank, winner_user_id, scores_json)
         VALUES ($1,$2,$3,$4,$5,$6)
         ON CONFLICT (match_id, deal_number) DO NOTHING`,
        [
          `deal_${room.state.config.tableId}_${room.state.dealNumber}`,
          room.state.config.tableId,
          room.state.dealNumber,
          room.state.jokerConfig.wildJokerRank,
          winnerId,
          JSON.stringify(dealScores),
        ],
      );
    } catch {
      // Tolerate missing table in isolated unit tests
    }
  }

  private assertTurn(room: RoomRecord, userId: string, expectedPhase: 'draw' | 'discard'): void {
    if (room.state.phase !== 'in_progress') {
      throw new HttpError(409, 'Match is not in progress');
    }
    if (room.state.turn.activePlayerId !== userId) {
      throw new HttpError(409, 'Not your turn');
    }
    if (room.state.turn.phase !== expectedPhase) {
      throw new HttpError(409, `Expected turn phase ${expectedPhase}`);
    }
  }

  private findPlayer(room: RoomRecord, userId: string): Player {
    const player = room.state.players.find(p => p.id === userId);
    if (!player) {
      throw new HttpError(404, 'Player not seated at this table');
    }
    return player;
  }
}
