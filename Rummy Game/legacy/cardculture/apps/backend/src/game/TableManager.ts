import {
  calculateDropPenalty,
  calculatePointsWinnings,
  Card,
  createDeck,
  dealHands,
  evaluateHand,
  getVariantDefaults,
  PlayerStatus,
  Rank,
  selectWildJokerRank,
  ServerTableState,
  shuffleDeck,
  TurnPhase,
  VariantType,
} from '@cardculture/rummy-engine';
import { Server, Socket } from 'socket.io';
import { CONFIG } from '../config';
import { prisma } from '../prisma';

interface SeatMemory {
  userId: string;
  displayName: string;
  avatarId: number;
  chips: number;
  seatIndex: number;
  status: PlayerStatus;
  hand: Card[];
  melds: { id: string; cards: Card[] }[];
  roundScore: number;
  totalScore: number;
  turnCount: number;
  isDropped: boolean;
  isConnected: boolean;
  declared: boolean;
}

interface TableMemory {
  id: string;
  variantId: string;
  variantType: VariantType;
  variantName: string;
  maxPlayers: number;
  pointValue: number;
  entryFee: number;
  maxScore: number;
  dealCount: number;
  cardsPerPlayer: number;
  turnTimerSec: number;
  graceTimerSec: number;
  status: ServerTableState;
  currentRound: number;
  dealerSeat: number;
  wildJokerRank: Rank | null;
  wildJokerCard: Card | null;
  openDeck: Card[];
  closeDeck: Card[];
  finishCard: Card | null;
  winnerSeat: number | null;
  currentTurnSeat: number | null;
  turnPhase: TurnPhase;
  turnExpiresAt: number | null;
  seats: SeatMemory[];
  potAmount: number;
  waitTimer?: NodeJS.Timeout;
  turnTimer?: NodeJS.Timeout;
  declareTimer?: NodeJS.Timeout;
}

export class TableManager {
  private tables = new Map<string, TableMemory>();
  private userSockets = new Map<string, string>(); // userId -> socketId

  constructor(private io: Server) {}

  registerSocket(userId: string, socket: Socket): void {
    this.userSockets.set(userId, socket.id);
    // Re-join socket rooms for any active tables
    for (const table of this.tables.values()) {
      const seat = table.seats.find((s) => s.userId === userId);
      if (seat) {
        seat.isConnected = true;
        socket.join(table.id);
        this.emitTableState(table);
      }
    }
  }

  handleDisconnect(userId: string): void {
    this.userSockets.delete(userId);
    for (const table of this.tables.values()) {
      const seat = table.seats.find((s) => s.userId === userId);
      if (seat) {
        seat.isConnected = false;
        this.emitTableState(table);
      }
    }
  }

  async joinGame(socket: Socket, userId: string, variantId: string): Promise<TableMemory> {
    // 1. Check if user is already seated on an active table for this variant
    for (const t of this.tables.values()) {
      if (t.variantId === variantId && t.status < ServerTableState.COMPLETED) {
        const existing = t.seats.find((s) => s.userId === userId);
        if (existing) {
          existing.isConnected = true;
          socket.join(t.id);
          this.emitTableState(t);
          return t;
        }
      }
    }

    const variant = await prisma.gameVariant.findUnique({ where: { id: variantId } });
    if (!variant) throw new Error('Game variant not found');

    const user = await prisma.user.findUnique({ where: { id: userId } });
    if (!user) throw new Error('User not found');
    if (user.chips < variant.entryFee) {
      throw new Error(`Insufficient chips. Need ${variant.entryFee} chips.`);
    }

    // 2. Find an existing waiting table with open seat
    let targetTable: TableMemory | undefined;
    for (const t of this.tables.values()) {
      if (
        t.variantId === variantId &&
        (t.status === ServerTableState.NEW || t.status === ServerTableState.READY || t.status === ServerTableState.TIMER) &&
        t.seats.length < t.maxPlayers
      ) {
        targetTable = t;
        break;
      }
    }

    // 3. Or create a new table
    if (!targetTable) {
      const dbTable = await prisma.gameTable.create({
        data: { variantId: variant.id, status: ServerTableState.NEW },
      });
      targetTable = {
        id: dbTable.id,
        variantId: variant.id,
        variantType: variant.variantType as VariantType,
        variantName: variant.name,
        maxPlayers: variant.maxPlayers,
        pointValue: variant.pointValue,
        entryFee: variant.entryFee,
        maxScore: variant.maxScore,
        dealCount: variant.dealCount,
        cardsPerPlayer: variant.cardsPerPlayer,
        turnTimerSec: variant.turnTimerSec,
        graceTimerSec: variant.graceTimerSec,
        status: ServerTableState.NEW,
        currentRound: 1,
        dealerSeat: 0,
        wildJokerRank: null,
        wildJokerCard: null,
        openDeck: [],
        closeDeck: [],
        finishCard: null,
        winnerSeat: null,
        currentTurnSeat: null,
        turnPhase: TurnPhase.PICK,
        turnExpiresAt: null,
        seats: [],
        potAmount: 0,
      };
      this.tables.set(targetTable.id, targetTable);
    }

    // 4. Allocate lowest free seat & deduct entryFee transactionally
    const takenSeats = new Set(targetTable.seats.map((s) => s.seatIndex));
    let seatIndex = 0;
    while (takenSeats.has(seatIndex)) seatIndex++;

    await prisma.$transaction(async (tx) => {
      const freshUser = await tx.user.findUniqueOrThrow({ where: { id: userId } });
      if (freshUser.chips < variant.entryFee) throw new Error('Insufficient chips');
      const nextChips = freshUser.chips - variant.entryFee;
      await tx.user.update({ where: { id: userId }, data: { chips: nextChips } });
      await tx.walletTransaction.create({
        data: {
          userId,
          type: 'ENTRY_FEE',
          amount: -variant.entryFee,
          balanceAfter: nextChips,
          description: `Joined ${variant.name}`,
          referenceId: targetTable!.id,
        },
      });
      await tx.tableSeat.create({
        data: {
          tableId: targetTable!.id,
          userId,
          seatIndex,
          status: PlayerStatus.WAITING,
        },
      });
    });

    targetTable.seats.push({
      userId: user.id,
      displayName: user.displayName,
      avatarId: user.avatarId,
      chips: user.chips - variant.entryFee,
      seatIndex,
      status: PlayerStatus.WAITING,
      hand: [],
      melds: [],
      roundScore: 0,
      totalScore: 0,
      turnCount: 0,
      isDropped: false,
      isConnected: true,
      declared: false,
    });
    targetTable.potAmount += variant.entryFee;

    socket.join(targetTable.id);
    this.emitTableState(targetTable);

    // 5. Matchmaking start logic
    if (targetTable.seats.length === targetTable.maxPlayers) {
      if (targetTable.waitTimer) clearTimeout(targetTable.waitTimer);
      this.scheduleRoundStart(targetTable, CONFIG.START_COUNTDOWN_MS);
    } else if (targetTable.seats.length >= 2 && !targetTable.waitTimer) {
      targetTable.waitTimer = setTimeout(() => {
        if (targetTable && targetTable.seats.length >= 2 && targetTable.status < ServerTableState.RUNNING) {
          this.scheduleRoundStart(targetTable, CONFIG.START_COUNTDOWN_MS);
        }
      }, CONFIG.WAITING_DEADLINE_MS);
    }

    return targetTable;
  }

  async addPracticeBot(tableId: string): Promise<void> {
    const table = this.tables.get(tableId);
    if (!table || table.status >= ServerTableState.RUNNING) return;
    if (table.seats.length >= table.maxPlayers) return;

    const botUsername = `bot_${Date.now().toString(36)}`;
    const botUser = await prisma.user.create({
      data: {
        username: botUsername,
        displayName: `RummyBot ${table.seats.length + 1}`,
        isGuest: true,
        chips: 10000,
        avatarId: table.seats.length % 6,
      },
    });

    const takenSeats = new Set(table.seats.map((s) => s.seatIndex));
    let seatIndex = 0;
    while (takenSeats.has(seatIndex)) seatIndex++;

    await prisma.tableSeat.create({
      data: {
        tableId: table.id,
        userId: botUser.id,
        seatIndex,
        status: PlayerStatus.WAITING,
      },
    });

    table.seats.push({
      userId: botUser.id,
      displayName: botUser.displayName,
      avatarId: botUser.avatarId,
      chips: botUser.chips,
      seatIndex,
      status: PlayerStatus.WAITING,
      hand: [],
      melds: [],
      roundScore: 0,
      totalScore: 0,
      turnCount: 0,
      isDropped: false,
      isConnected: true,
      declared: false,
    });
    table.potAmount += table.entryFee;

    this.emitTableState(table);
    if (table.seats.length >= 2) {
      if (table.waitTimer) clearTimeout(table.waitTimer);
      this.scheduleRoundStart(table, 1200);
    }
  }

  async leaveTable(socket: Socket, userId: string, tableId: string): Promise<void> {
    const table = this.tables.get(tableId);
    if (!table) return;
    const seatIdx = table.seats.findIndex((s) => s.userId === userId);
    if (seatIdx === -1) return;

    socket.leave(tableId);

    if (table.status < ServerTableState.RUNNING) {
      // Refund entry fee if game hasn't started
      const seat = table.seats[seatIdx];
      table.seats.splice(seatIdx, 1);
      table.potAmount = Math.max(0, table.potAmount - table.entryFee);

      await prisma.$transaction(async (tx) => {
        const u = await tx.user.findUniqueOrThrow({ where: { id: userId } });
        const refunded = u.chips + table.entryFee;
        await tx.user.update({ where: { id: userId }, data: { chips: refunded } });
        await tx.walletTransaction.create({
          data: {
            userId,
            type: 'REFUND',
            amount: table.entryFee,
            balanceAfter: refunded,
            description: `Left waiting table ${table.variantName}`,
            referenceId: table.id,
          },
        });
        await tx.tableSeat.deleteMany({ where: { tableId: table.id, userId } });
      });

      if (table.seats.length < 2 && table.waitTimer) {
        clearTimeout(table.waitTimer);
        table.waitTimer = undefined;
      }
      if (table.seats.length === 0) {
        table.status = ServerTableState.COMPLETED;
        this.tables.delete(table.id);
      } else {
        this.emitTableState(table);
      }
    } else {
      // Leaving mid-game counts as drop
      await this.dropTurn(userId, tableId);
    }
  }

  private scheduleRoundStart(table: TableMemory, delayMs: number): void {
    table.status = ServerTableState.TIMER;
    table.turnExpiresAt = Date.now() + delayMs;
    this.emitTableState(table);
    setTimeout(() => {
      if (table.seats.length >= 2 && table.status === ServerTableState.TIMER) {
        this.startRound(table);
      }
    }, delayMs);
  }

  private startRound(table: TableMemory): void {
    const activeSeats = table.seats.filter((s) => s.status !== PlayerStatus.ELIMINATED);
    if (activeSeats.length < 2) return;

    const numDecks = activeSeats.length > 2 ? 2 : 1;
    const rawDeck = shuffleDeck(createDeck(numDecks, 1));
    const { wildJokerCard, wildJokerRank, remainingDeck } = selectWildJokerRank(rawDeck);
    const { hands, openTop, closePile } = dealHands(remainingDeck, activeSeats.length, table.cardsPerPlayer);

    table.wildJokerCard = wildJokerCard;
    table.wildJokerRank = wildJokerRank;
    table.openDeck = [openTop];
    table.closeDeck = closePile;
    table.finishCard = null;
    table.winnerSeat = null;
    table.status = ServerTableState.RUNNING;

    activeSeats.forEach((seat, idx) => {
      seat.hand = hands[idx];
      seat.melds = [{ id: 'default-0', cards: hands[idx] }];
      seat.status = PlayerStatus.PLAYING;
      seat.isDropped = false;
      seat.declared = false;
      seat.turnCount = 0;
      seat.roundScore = 0;
    });

    // Toss winner / first turn is seat after dealer
    const firstIdx = (table.dealerSeat + 1) % activeSeats.length;
    table.currentTurnSeat = activeSeats[firstIdx].seatIndex;
    table.turnPhase = TurnPhase.PICK;
    this.armTurnTimer(table);
    this.emitTableState(table);
  }

  private armTurnTimer(table: TableMemory): void {
    if (table.turnTimer) clearTimeout(table.turnTimer);
    const durationMs = table.turnTimerSec * 1000;
    table.turnExpiresAt = Date.now() + durationMs;

    table.turnTimer = setTimeout(() => {
      this.handleTurnTimeout(table);
    }, durationMs);

    // Auto-play for practice bots after 1.5s
    const currentSeat = table.seats.find((s) => s.seatIndex === table.currentTurnSeat);
    if (currentSeat && currentSeat.displayName.startsWith('RummyBot')) {
      setTimeout(async () => {
        try {
          if (table.status !== ServerTableState.RUNNING || table.currentTurnSeat !== currentSeat.seatIndex) return;
          await this.pickCard(currentSeat.userId, table.id, 'close');
          const last = currentSeat.hand[currentSeat.hand.length - 1];
          if (last) await this.discardCard(currentSeat.userId, table.id, last.id);
        } catch {
          // ignore if round already ended
        }
      }, 1500);
    }
  }

  private async handleTurnTimeout(table: TableMemory): Promise<void> {
    if (table.status !== ServerTableState.RUNNING || table.currentTurnSeat === null) return;
    const seat = table.seats.find((s) => s.seatIndex === table.currentTurnSeat);
    if (!seat) return;

    if (table.turnPhase === TurnPhase.DISCARD && seat.hand.length > table.cardsPerPlayer) {
      // Auto-discard last card
      const lastCard = seat.hand[seat.hand.length - 1];
      await this.discardCard(seat.userId, table.id, lastCard.id);
    } else {
      // Timeout in PICK phase -> auto-drop or advance turn
      await this.dropTurn(seat.userId, table.id);
    }
  }

  async pickCard(userId: string, tableId: string, source: 'open' | 'close'): Promise<void> {
    const table = this.tables.get(tableId);
    if (!table || table.status !== ServerTableState.RUNNING) throw new Error('Table not running');
    const seat = table.seats.find((s) => s.userId === userId);
    if (!seat || seat.seatIndex !== table.currentTurnSeat) throw new Error('Not your turn');
    if (table.turnPhase !== TurnPhase.PICK) throw new Error('Already picked a card');

    let card: Card | undefined;
    if (source === 'open') {
      card = table.openDeck.pop();
    } else {
      if (table.closeDeck.length === 0 && table.openDeck.length > 1) {
        const top = table.openDeck.pop()!;
        table.closeDeck = shuffleDeck(table.openDeck);
        table.openDeck = [top];
        this.io.to(table.id).emit('table_alert', { code: 1, message: 'Deck reshuffled' });
      }
      card = table.closeDeck.pop();
    }

    if (!card) throw new Error('No card available to pick');

    seat.hand.push(card);
    seat.turnCount += 1;
    table.turnPhase = TurnPhase.DISCARD;
    this.emitTableState(table);
  }

  async discardCard(userId: string, tableId: string, cardId: string): Promise<void> {
    const table = this.tables.get(tableId);
    if (!table || table.status !== ServerTableState.RUNNING) throw new Error('Table not running');
    const seat = table.seats.find((s) => s.userId === userId);
    if (!seat || seat.seatIndex !== table.currentTurnSeat) throw new Error('Not your turn');
    if (table.turnPhase !== TurnPhase.DISCARD) throw new Error('Pick a card first');

    const cardIdx = seat.hand.findIndex((c) => c.id === cardId);
    if (cardIdx === -1) throw new Error('Card not in hand');

    const [discarded] = seat.hand.splice(cardIdx, 1);
    table.openDeck.push(discarded);
    this.advanceTurn(table);
  }

  async dropTurn(userId: string, tableId: string): Promise<void> {
    const table = this.tables.get(tableId);
    if (!table || table.status !== ServerTableState.RUNNING) return;
    const seat = table.seats.find((s) => s.userId === userId);
    if (!seat || seat.isDropped) return;

    const rules = getVariantDefaults(table.variantType, table.cardsPerPlayer);
    const penalty = calculateDropPenalty(seat.turnCount, rules);
    seat.isDropped = true;
    seat.status = PlayerStatus.DROPPED;
    seat.roundScore = penalty;

    const remaining = table.seats.filter((s) => s.status === PlayerStatus.PLAYING);
    if (remaining.length <= 1) {
      await this.settleRound(table, remaining[0]?.seatIndex ?? null);
      return;
    }

    if (table.currentTurnSeat === seat.seatIndex) {
      this.advanceTurn(table);
    } else {
      this.emitTableState(table);
    }
  }

  async finishHand(
    userId: string,
    tableId: string,
    finishCardId: string,
    groups: { id: string; cards: Card[] }[]
  ): Promise<{ valid: boolean; reason?: string }> {
    const table = this.tables.get(tableId);
    if (!table || table.status !== ServerTableState.RUNNING) throw new Error('Table not running');
    const seat = table.seats.find((s) => s.userId === userId);
    if (!seat || seat.seatIndex !== table.currentTurnSeat) throw new Error('Not your turn');
    if (table.turnPhase !== TurnPhase.DISCARD) throw new Error('Pick a card before finishing');

    const finishIdx = seat.hand.findIndex((c) => c.id === finishCardId);
    if (finishIdx === -1) throw new Error('Finish card not in hand');
    const [finishCard] = seat.hand.splice(finishIdx, 1);
    table.finishCard = finishCard;

    const evaluation = evaluateHand(groups, table.wildJokerRank, table.cardsPerPlayer, table.maxScore);
    if (!evaluation.isValidDeclaration) {
      // Invalid declaration -> full penalty
      seat.status = PlayerStatus.INVALID;
      seat.isDropped = true;
      seat.roundScore = table.maxScore;
      seat.melds = evaluation.groups;
      table.openDeck.push(finishCard);
      table.finishCard = null;

      const remaining = table.seats.filter((s) => s.status === PlayerStatus.PLAYING);
      if (remaining.length <= 1) {
        await this.settleRound(table, remaining[0]?.seatIndex ?? null);
      } else {
        this.advanceTurn(table);
      }
      return { valid: false, reason: evaluation.reason };
    }

    // Valid finish! Transition to DECLARE phase so other players submit their melds
    if (table.turnTimer) clearTimeout(table.turnTimer);
    seat.status = PlayerStatus.WON;
    seat.declared = true;
    seat.roundScore = 0;
    seat.melds = evaluation.groups;
    table.winnerSeat = seat.seatIndex;
    table.status = ServerTableState.DECLARE;
    table.turnExpiresAt = Date.now() + CONFIG.DECLARE_TIMER_MS;

    this.emitTableState(table);

    table.declareTimer = setTimeout(() => {
      this.settleRound(table, seat.seatIndex);
    }, CONFIG.DECLARE_TIMER_MS);

    return { valid: true };
  }

  async declareHand(userId: string, tableId: string, groups: { id: string; cards: Card[] }[]): Promise<void> {
    const table = this.tables.get(tableId);
    if (!table || table.status !== ServerTableState.DECLARE) return;
    const seat = table.seats.find((s) => s.userId === userId);
    if (!seat || seat.declared || seat.status !== PlayerStatus.PLAYING) return;

    const evaluation = evaluateHand(groups, table.wildJokerRank, table.cardsPerPlayer, table.maxScore);
    seat.melds = evaluation.groups;
    seat.roundScore = evaluation.totalPoints;
    seat.declared = true;
    seat.status = PlayerStatus.LOST;

    const pending = table.seats.filter((s) => s.status === PlayerStatus.PLAYING && !s.declared);
    if (pending.length === 0) {
      if (table.declareTimer) clearTimeout(table.declareTimer);
      await this.settleRound(table, table.winnerSeat);
    } else {
      this.emitTableState(table);
    }
  }

  private advanceTurn(table: TableMemory): void {
    const active = table.seats
      .filter((s) => s.status === PlayerStatus.PLAYING)
      .sort((a, b) => a.seatIndex - b.seatIndex);
    if (active.length <= 1) {
      this.settleRound(table, active[0]?.seatIndex ?? null);
      return;
    }
    const currIdx = active.findIndex((s) => s.seatIndex === table.currentTurnSeat);
    const next = active[(currIdx + 1) % active.length];
    table.currentTurnSeat = next.seatIndex;
    table.turnPhase = TurnPhase.PICK;
    this.armTurnTimer(table);
    this.emitTableState(table);
  }

  private async settleRound(table: TableMemory, winnerSeatIndex: number | null): Promise<void> {
    if (table.turnTimer) clearTimeout(table.turnTimer);
    if (table.declareTimer) clearTimeout(table.declareTimer);

    table.status = ServerTableState.SETTLEMENT;
    table.winnerSeat = winnerSeatIndex;

    // Score any undeclared playing seats automatically
    for (const seat of table.seats) {
      if (seat.seatIndex === winnerSeatIndex) {
        seat.status = PlayerStatus.WON;
        seat.roundScore = 0;
      } else if (seat.status === PlayerStatus.PLAYING) {
        const evalRes = evaluateHand(
          seat.melds.length ? seat.melds : [{ id: 'hand', cards: seat.hand }],
          table.wildJokerRank,
          table.cardsPerPlayer,
          table.maxScore
        );
        seat.roundScore = evalRes.totalPoints;
        seat.status = PlayerStatus.LOST;
      }
      seat.totalScore += seat.roundScore;
    }

    const winnerSeat = table.seats.find((s) => s.seatIndex === winnerSeatIndex);
    let payout = table.potAmount;
    if (table.variantType === VariantType.POINTS) {
      const loserScores = table.seats.filter((s) => s.seatIndex !== winnerSeatIndex).map((s) => s.roundScore);
      payout = calculatePointsWinnings(loserScores, table.pointValue) + table.entryFee;
    }

    await prisma.$transaction(async (tx) => {
      if (winnerSeat) {
        const winUser = await tx.user.findUniqueOrThrow({ where: { id: winnerSeat.userId } });
        const nextChips = winUser.chips + payout;
        await tx.user.update({
          where: { id: winUser.id },
          data: {
            chips: nextChips,
            totalWins: winUser.totalWins + 1,
            totalGames: winUser.totalGames + 1,
          },
        });
        winnerSeat.chips = nextChips;
        await tx.walletTransaction.create({
          data: {
            userId: winUser.id,
            type: 'WINNINGS',
            amount: payout,
            balanceAfter: nextChips,
            description: `Won ${table.variantName} (Round ${table.currentRound})`,
            referenceId: table.id,
          },
        });
      }

      for (const s of table.seats) {
        if (s.seatIndex !== winnerSeatIndex) {
          await tx.user.update({
            where: { id: s.userId },
            data: { totalGames: { increment: 1 } },
          });
        }
      }

      await tx.gameHistory.create({
        data: {
          tableId: table.id,
          variantId: table.variantId,
          roundNumber: table.currentRound,
          winnerId: winnerSeat?.userId ?? null,
          potAmount: payout,
          summaryJson: JSON.stringify(
            table.seats.map((s) => ({
              userId: s.userId,
              displayName: s.displayName,
              seatIndex: s.seatIndex,
              status: s.status,
              roundScore: s.roundScore,
              totalScore: s.totalScore,
            }))
          ),
        },
      });

      await tx.gameTable.update({
        where: { id: table.id },
        data: { status: ServerTableState.COMPLETED },
      });
    });

    table.status = ServerTableState.COMPLETED;
    this.emitTableState(table);
  }

  private emitTableState(table: TableMemory): void {
    const revealHands = table.status >= ServerTableState.SETTLEMENT;
    for (const recipient of table.seats) {
      const socketId = this.userSockets.get(recipient.userId);
      if (!socketId) continue;
      this.io.to(socketId).emit('table_state', {
        tableId: table.id,
        variantId: table.variantId,
        variantType: table.variantType,
        variantName: table.variantName,
        maxPlayers: table.maxPlayers,
        pointValue: table.pointValue,
        entryFee: table.entryFee,
        status: table.status,
        currentRound: table.currentRound,
        dealerSeat: table.dealerSeat,
        wildJokerRank: table.wildJokerRank,
        wildJokerCard: table.wildJokerCard,
        openTopCard: table.openDeck[table.openDeck.length - 1] ?? null,
        openDeckCount: table.openDeck.length,
        closeDeckCount: table.closeDeck.length,
        finishCard: table.finishCard,
        winnerSeat: table.winnerSeat,
        currentTurnSeat: table.currentTurnSeat,
        turnPhase: table.turnPhase,
        turnExpiresAt: table.turnExpiresAt,
        potAmount: table.potAmount,
        mySeatIndex: recipient.seatIndex,
        seats: table.seats.map((s) => ({
          userId: s.userId,
          displayName: s.displayName,
          avatarId: s.avatarId,
          chips: s.chips,
          seatIndex: s.seatIndex,
          status: s.status,
          roundScore: s.roundScore,
          totalScore: s.totalScore,
          isDropped: s.isDropped,
          isConnected: s.isConnected,
          cardCount: s.hand.length,
          hand: s.userId === recipient.userId || revealHands ? s.hand : undefined,
          melds: s.userId === recipient.userId || revealHands ? s.melds : undefined,
        })),
      });
    }
  }
}
