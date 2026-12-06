import crypto from 'node:crypto';
import {
  canPlayerRejoin,
  computeRejoinScore,
  createDoubleDeck,
  createInitialTurnState,
  isPlayerEliminated,
  POOL_DROP_PENALTIES,
  resolveWildJokerRank,
  shuffleCards,
  validateHandDeclaration,
  type Card,
  type GameState,
  type Player,
  type PoolMode,
  type TableConfig,
} from '@royaldeck/shared';
import type { DatabaseHandle } from '../db/client';
import { HttpError } from '../middleware/errorHandler';
import type { SettlementService } from './settlementService';
import type { WalletService } from './walletService';

export interface RoomRecord {
  state: GameState;
  lockedPerUserPaise: Record<string, number>;
  splitVotes: Record<string, boolean>;
  createdAt: number;
}

export class GameRoomManager {
  private readonly rooms = new Map<string, RoomRecord>();

  constructor(
    private readonly db: DatabaseHandle,
    private readonly walletService: WalletService,
    private readonly settlementService: SettlementService,
  ) {}

  listPublicTables(): TableConfig[] {
    const list: TableConfig[] = [];
    for (const room of this.rooms.values()) {
      if (!room.state.config.isPrivate && room.state.phase === 'waiting_room') {
        list.push(room.state.config);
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

  async createTable(params: {
    mode: PoolMode;
    maxPlayers: 2 | 6;
    entryFeePaise: number;
    platformFeeBps: number;
    isPrivate: boolean;
    waitingTimeoutSeconds?: number;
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
        },
        dealNumber: 0,
        phase: 'waiting_room',
        players: [],
        deck: { closedPile: [], openPile: [], wildJokerCard: null },
        jokerConfig: { wildJokerRank: null },
        turn: createInitialTurnState(),
        prizePool: 0,
      },
      lockedPerUserPaise: {},
      splitVotes: {},
      createdAt: Date.now(),
    };
    this.rooms.set(tableId, room);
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
  }): Promise<GameState> {
    const room = this.getRoom(params.tableId);
    if (room.state.phase !== 'waiting_room') {
      throw new HttpError(409, 'Match already started');
    }
    if (room.state.players.some(p => p.id === params.userId)) {
      return this.getSanitizedStateForPlayer(params.tableId, params.userId);
    }
    if (room.state.players.length >= room.state.config.maxPlayers) {
      throw new HttpError(409, 'Table is full');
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

    if (room.state.players.length === room.state.config.maxPlayers) {
      await this.startMatch(params.tableId);
    }

    return this.getSanitizedStateForPlayer(params.tableId, params.userId);
  }

  async startMatch(tableId: string): Promise<void> {
    const room = this.getRoom(tableId);
    if (room.state.players.length < 2) {
      throw new HttpError(400, 'At least 2 players required to start');
    }

    // Toss using CSPRNG
    const deck = shuffleCards(createDoubleDeck(), max => crypto.randomInt(0, max));
    const drawnCards: Record<string, Card> = {};
    let winner = room.state.players[0];
    let bestScore = -1;

    room.state.players.forEach((p, idx) => {
      const card = deck[idx];
      drawnCards[p.id] = card;
      p.isMaskedBeforeToss = false;
      p.status = 'active';
      const val = card.isPrintedJoker ? 15 : idx + 1;
      if (val > bestScore) {
        bestScore = val;
        winner = p;
      }
    });

    room.state.toss = { winnerPlayerId: winner.id, drawnCards };
    await this.db.query(`UPDATE matches SET status = 'in_progress' WHERE id = $1`, [
      tableId,
    ]);
    this.startNextDeal(tableId);
  }

  startNextDeal(tableId: string): void {
    const room = this.getRoom(tableId);
    room.state.dealNumber += 1;
    room.state.phase = 'in_progress';

    const activePlayers = room.state.players.filter(p => p.status !== 'eliminated');
    const shuffled = shuffleCards(createDoubleDeck(), max => crypto.randomInt(0, max));

    let cursor = 0;
    for (const player of activePlayers) {
      player.status = 'active';
      player.turnsTaken = 0;
      player.dealScore = 0;
      player.hand = shuffled.slice(cursor, cursor + 13);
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

    const firstActor = activePlayers[0];
    room.state.turn = {
      activePlayerId: firstActor.id,
      phase: 'draw',
      primaryTimerSeconds: 24,
      extraTimerSeconds: 45,
      turnStartedAt: Date.now(),
    };
  }

  drawCard(tableId: string, userId: string, source: 'closed' | 'open'): Card {
    const room = this.getRoom(tableId);
    this.assertTurn(room, userId, 'draw');
    const player = this.findPlayer(room, userId);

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
    this.assertTurn(room, userId, 'discard');
    const player = this.findPlayer(room, userId);

    const idx = player.hand.findIndex(c => c.id === cardId);
    if (idx === -1) {
      throw new HttpError(400, 'Card not in player hand');
    }
    const [discarded] = player.hand.splice(idx, 1);
    room.state.deck.openPile.push(discarded);
    player.turnsTaken += 1;

    this.advanceTurn(room);
  }

  async dropPlayer(tableId: string, userId: string): Promise<void> {
    const room = this.getRoom(tableId);
    this.assertTurn(room, userId, 'draw');
    const player = this.findPlayer(room, userId);

    const penalties = POOL_DROP_PENALTIES[room.state.config.mode];
    const penalty =
      player.turnsTaken === 0 ? penalties.firstDrop : penalties.middleDrop;

    player.status = 'dropped';
    player.dealScore = penalty;
    player.totalScore += penalty;
    if (isPlayerEliminated(player.totalScore, room.state.config.mode)) {
      player.status = 'eliminated';
    }

    const remaining = room.state.players.filter(p => p.status === 'active');
    if (remaining.length === 1) {
      await this.concludeDeal(room, remaining[0].id);
      return;
    }

    this.advanceTurn(room);
  }

  async declareHand(
    tableId: string,
    userId: string,
    groups: { id: string; cards: Card[] }[],
    closingDiscardId?: string,
  ): Promise<{ valid: boolean; deadwoodPoints: number }> {
    const room = this.getRoom(tableId);
    const player = this.findPlayer(room, userId);
    if (room.state.turn.activePlayerId !== userId) {
      throw new HttpError(409, 'Not your turn');
    }

    if (closingDiscardId && player.hand.length === 14) {
      const idx = player.hand.findIndex(c => c.id === closingDiscardId);
      if (idx !== -1) {
        const [discarded] = player.hand.splice(idx, 1);
        room.state.deck.openPile.push(discarded);
      }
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
      const remaining = room.state.players.filter(p => p.status === 'active');
      if (remaining.length === 1) {
        await this.concludeDeal(room, remaining[0].id);
      } else {
        this.advanceTurn(room);
      }
      return { valid: false, deadwoodPoints: fullCount };
    }

    player.status = 'declared';
    await this.concludeDeal(room, player.id);
    return { valid: true, deadwoodPoints: 0 };
  }

  async rejoinPlayer(tableId: string, userId: string): Promise<void> {
    const room = this.getRoom(tableId);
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
        tableId,
        entryFee,
        `rejoin:${tableId}:${room.state.dealNumber}:${userId}`,
      );
      room.lockedPerUserPaise[userId] =
        (room.lockedPerUserPaise[userId] ?? 0) + entryFee;
      room.state.prizePool += entryFee;
    }

    player.totalScore = computeRejoinScore(highestActive);
    player.status = 'active';
    player.rejoinCount += 1;
  }

  async votePrizeSplit(tableId: string, userId: string, accept: boolean): Promise<boolean> {
    const room = this.getRoom(tableId);
    const active = room.state.players.filter(p => p.status !== 'eliminated');
    if (active.length < 2 || active.length > 3) {
      throw new HttpError(409, 'Split only available when 2-3 players remain');
    }
    room.splitVotes[userId] = accept;

    const allAccepted = active.every(p => room.splitVotes[p.id] === true);
    if (!allAccepted) {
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

    room.state.phase = 'completed';
    await this.settlementService.settleMatch({
      matchId: tableId,
      participantUserIds: Object.keys(room.lockedPerUserPaise),
      totalPoolPaise: totalPool,
      platformFeeBps: room.state.config.platformFeeBps,
      payouts,
      lockedPerUserPaise: room.lockedPerUserPaise,
      idempotencyKey: `settle:${tableId}:split`,
    });
    return true;
  }

  setConnectionState(tableId: string, userId: string, connected: boolean): void {
    const room = this.rooms.get(tableId);
    if (!room) {
      return;
    }
    const player = room.state.players.find(p => p.id === userId);
    if (player) {
      player.connected = connected;
    }
  }

  getSanitizedStateForPlayer(tableId: string, viewerId: string): GameState {
    const room = this.getRoom(tableId);
    return {
      ...room.state,
      deck: {
        ...room.state.deck,
        closedPile: [], // Never leak closed pile order to clients
      },
      players: room.state.players.map(p => ({
        ...p,
        displayName:
          p.isMaskedBeforeToss && p.id !== viewerId ? 'Player' : p.displayName,
        hand: p.id === viewerId ? p.hand : [],
      })),
    };
  }

  private async concludeDeal(room: RoomRecord, winnerId: string): Promise<void> {
    for (const p of room.state.players) {
      if (p.id === winnerId) {
        p.dealScore = 0;
        continue;
      }
      if (p.status === 'active') {
        const pts = validateHandDeclaration(
          [{ id: 'raw', cards: p.hand }],
          room.state.jokerConfig,
        ).deadwoodPoints;
        p.dealScore = pts;
        p.totalScore += pts;
        if (isPlayerEliminated(p.totalScore, room.state.config.mode)) {
          p.status = 'eliminated';
        }
      }
    }

    const survivors = room.state.players.filter(p => p.status !== 'eliminated');
    if (survivors.length <= 1) {
      const champion = survivors[0]?.id ?? winnerId;
      room.state.phase = 'completed';
      room.state.winnerId = champion;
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
      return;
    }

    room.state.phase = 'scoreboard';
  }

  private advanceTurn(room: RoomRecord): void {
    const active = room.state.players.filter(p => p.status === 'active');
    if (active.length === 0) {
      return;
    }
    const idx = active.findIndex(p => p.id === room.state.turn.activePlayerId);
    const next = active[(idx + 1) % active.length];
    room.state.turn = {
      activePlayerId: next.id,
      phase: 'draw',
      primaryTimerSeconds: 24,
      extraTimerSeconds: 45,
      turnStartedAt: Date.now(),
    };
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
