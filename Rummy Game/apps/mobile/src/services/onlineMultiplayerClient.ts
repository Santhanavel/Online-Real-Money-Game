import type { Card as SharedCard, GameState as ServerGameState } from '@royaldeck/shared';
import { ENDPOINTS } from '../config/endpoints';
import type { BotPlayerState, DealResult, LocalMatchState, RummyCard } from '../engine/localBotRummy';
import { sortHandBySuit } from '../engine/localBotRummy';
import type { PoolMode } from '../navigation/types';
import { apiRequest } from './apiClient';

export type OnlineGameAction =
  | { type: 'draw'; source: 'closed' | 'open' }
  | { type: 'discard'; cardId: string }
  | { type: 'drop' }
  | { type: 'declare'; groups: { id: string; cards: SharedCard[] }[]; closingDiscardId?: string }
  | { type: 'rejoin' }
  | { type: 'split_vote'; accept: boolean }
  | { type: 'submit_groups'; groups: { id: string; cards: SharedCard[] }[] }
  | { type: 'ready'; ready: boolean }
  | { type: 'leave' };

export interface ServerTableResponse {
  state: ServerGameState & {
    version: number;
    readyPlayerIds?: string[];
  };
}

function makeUuid(): string {
  return 'xxxxxxxx-xxxx-4xxx-yxxx-xxxxxxxxxxxx'.replace(/[xy]/g, c => {
    const r = Math.floor(Math.random() * 16);
    const v = c === 'x' ? r : (r & 0x3) | 0x8;
    return v.toString(16);
  });
}

export function toSharedCard(card: RummyCard): SharedCard {
  const isPJ = card.suit === 'joker' || card.rank === 'PJ' || card.rank === 'JOKER';
  const deckPrefix = card.id.startsWith('1-') || card.id.startsWith('1_') ? 1 : 0;
  return {
    id: card.id,
    suit: isPJ ? 'joker' : card.suit,
    rank: isPJ ? 'PJ' : (card.rank as SharedCard['rank']),
    deckIndex: deckPrefix,
    isPrintedJoker: isPJ,
  };
}

export function fromSharedCard(card: SharedCard, groupIndex = 0): RummyCard {
  return {
    id: card.id,
    suit: card.isPrintedJoker || card.suit === 'joker' ? 'joker' : card.suit,
    rank: card.isPrintedJoker ? 'PJ' : card.rank,
    groupIndex,
  };
}

/** A hand laid out in its declared/submitted groups (else one group). */
function cardsInGroups(
  hand: SharedCard[],
  groups?: { cards: SharedCard[] }[],
): RummyCard[] {
  if (!groups || groups.length === 0) return hand.map(c => fromSharedCard(c, 0));
  const out: RummyCard[] = [];
  groups.forEach((g, gi) => g.cards.forEach(c => out.push(fromSharedCard(c, gi))));
  // Any card not in a group (e.g. closing discard bookkeeping) goes last.
  const seen = new Set(out.map(c => c.id));
  hand.filter(c => !seen.has(c.id)).forEach(c => out.push(fromSharedCard(c, groups.length)));
  return out;
}

export function mapServerStateToLocalMatchState(
  server: ServerGameState & { version: number },
  viewerId: string,
  prev?: LocalMatchState,
): LocalMatchState {
  const me = server.players.find(p => p.id === viewerId) ?? server.players[0];
  const prevGroupById = new Map<string, number>();
  if (prev) {
    for (const c of prev.playerHand) {
      prevGroupById.set(c.id, c.groupIndex);
    }
  }

  // Keep the player's own arrangement (sort/group/drag) across server states:
  // known cards stay in their previous order and group, a newly picked card
  // goes to the end of the last group. A fresh deal starts unsorted in one group.
  const prevOrder = new Map<string, number>();
  prev?.playerHand.forEach((c, i) => prevOrder.set(c.id, i));
  const sameDeal = Boolean(prev) && prev!.dealNumber === Math.max(1, server.dealNumber);
  const lastGroup = prev && prev.playerHand.length > 0
    ? prev.playerHand[prev.playerHand.length - 1].groupIndex
    : 0;
  const serverHand = me?.hand ?? [];
  const mappedHand: RummyCard[] = (sameDeal
    ? [...serverHand].sort((a, b) => {
        const ia = prevOrder.get(a.id) ?? Number.MAX_SAFE_INTEGER;
        const ib = prevOrder.get(b.id) ?? Number.MAX_SAFE_INTEGER;
        return ia - ib;
      })
    : serverHand
  ).map(c => {
    const existingGroup = sameDeal ? prevGroupById.get(c.id) : undefined;
    return fromSharedCard(c, existingGroup ?? (sameDeal ? lastGroup : 0));
  });
  // A newly dealt hand is sorted by suit into groups, exactly like offline play.
  const playerHand: RummyCard[] =
    sameDeal && prev!.playerHand.length > 0
      ? mappedHand
      : sortHandBySuit(mappedHand, server.jokerConfig.wildJokerRank ?? '');

  const meIdx = server.players.findIndex(p => p.id === (me?.id ?? viewerId));
  const opponentsRaw =
    meIdx >= 0
      ? [...server.players.slice(meIdx + 1), ...server.players.slice(0, meIdx)]
      : server.players.filter(p => p.id !== (me?.id ?? viewerId));
  const opponents: BotPlayerState[] = opponentsRaw.map(o => ({
    id: o.id,
    name: o.displayName,
    hand: o.hand.map(c => fromSharedCard(c, 0)),
    gameScore: o.totalScore,
    dropped: o.status === 'dropped',
    eliminated: o.status === 'eliminated',
  }));

  const activeOpp = opponents[0];
  const wildRank = server.jokerConfig.wildJokerRank ?? 'A';
  const openDeck = server.deck.openPile.map(c => fromSharedCard(c, 0));
  const firstOpen = openDeck[openDeck.length - 1] ?? {
    id: 'placeholder-open',
    suit: 'spades' as const,
    rank: 'A',
    groupIndex: 0,
  };

  const turnId = server.turn.activePlayerId;
  const turn: LocalMatchState['turn'] =
    turnId === (me?.id ?? viewerId) ? 'player' : (turnId ?? 'player');

  const decl = server.phase === 'declaring' ? server.declaration : undefined;
  const meId = me?.id ?? viewerId;
  const phase: LocalMatchState['phase'] =
    server.phase === 'completed' || server.phase === 'scoreboard'
      ? 'ended'
      : decl
        ? 'bot_declared'
        : server.turn.phase === 'discard'
        ? 'discard'
        : 'draw';

  const isEnded = server.phase === 'completed' || server.phase === 'scoreboard';
  const lastDealResult: DealResult | null = isEnded
    ? {
        dealNumber: Math.max(1, server.dealNumber),
        mode: server.config.mode as PoolMode,
        wildRank,
        winner: me?.status === 'declared' || server.winnerId === me?.id ? 'player' : 'bot',
        winnerName:
          server.players.find(p => p.status === 'declared' || p.id === server.winnerId)
            ?.displayName ?? 'Winner',
        reason: me?.status === 'dropped' ? 'drop' : 'declare',
        playerDealScore: me?.dealScore ?? 0,
        botDealScore: opponentsRaw[0]?.dealScore ?? 0,
        playerGameScore: me?.totalScore ?? 0,
        botGameScore: activeOpp?.gameScore ?? 0,
        playerCards: playerHand,
        botCards: activeOpp?.hand ?? [],
        playerRows: server.players.map(p => ({
          id: p.id,
          name: p.id === (me?.id ?? viewerId) ? 'You' : p.displayName,
          isSelf: p.id === (me?.id ?? viewerId),
          isWinner: p.status === 'declared' || p.id === server.winnerId,
          isDropped: p.status === 'dropped',
          isEliminated: p.status === 'eliminated',
          cards: cardsInGroups(p.hand, p.groups),
          dealScore: p.dealScore,
          gameScore: p.totalScore,
        })),
      }
    : prev?.lastDealResult ?? null;

  const tossCards: Record<string, RummyCard> | undefined = server.toss?.drawnCards
    ? Object.fromEntries(
        Object.entries(server.toss.drawnCards).map(([pid, card]) => [
          pid === (me?.id ?? viewerId) ? 'player' : pid,
          fromSharedCard(card, 0),
        ]),
      )
    : prev?.tossCards;
  const rawWinnerId = server.toss?.winnerPlayerId;
  const tossWinnerId = rawWinnerId
    ? rawWinnerId === (me?.id ?? viewerId)
      ? 'player'
      : rawWinnerId
    : prev?.tossWinnerId;
  const tossDeadlineAt =
    prev?.tossDeadlineAt ??
    (Math.max(1, server.dealNumber) === 1 && tossCards
      ? (server.turn.turnStartedAt || Date.now()) + 2600
      : undefined);

  return {
    mode: server.config.mode as PoolMode,
    entryFeePaise: server.config.entryFee,
    dealNumber: Math.max(1, server.dealNumber),
    maxPlayers: server.config.maxPlayers,
    tossWinner: rawWinnerId === (me?.id ?? viewerId) ? 'player' : 'bot',
    tossWinnerId,
    tossSeatOrderBefore: server.toss?.seatOrderBefore
      ? server.toss.seatOrderBefore.map(id => (id === (me?.id ?? viewerId) ? 'player' : id))
      : prev?.tossSeatOrderBefore,
    tossCards,
    tossDeadlineAt,
    // The shared waiting layer plays the toss + re-seat; no second toss overlay.
    tossShown: true,
    wildRank,
    closedDeck: [],
    openDeck: openDeck.length > 0 ? openDeck : [firstOpen],
    playerHand,
    botHand: activeOpp?.hand ?? [],
    opponents,
    turn,
    phase,
    hasPlayerDrawnThisDeal: (me?.turnsTaken ?? 0) > 0 || server.turn.phase === 'discard',
    turnCount: me?.turnsTaken ?? 0,
    drawnCardId: null,
    playerGameScore: me?.totalScore ?? 0,
    botGameScore: activeOpp?.gameScore ?? 0,
    missedMoves: 0,
    lastActionText:
      server.phase === 'waiting_room'
        ? `Waiting for players (${server.players.length}/${server.config.maxPlayers})`
        : `Deal #${Math.max(1, server.dealNumber)} • Online`,
    lastDealResult,
    dealHistory: prev?.dealHistory ?? [],
    turnStartedAt: server.turn.turnStartedAt || Date.now(),
    turnDurationMs: (server.turn.primaryTimerSeconds || 24) * 1000,
    turnExpiryAt:
      (server.turn.turnStartedAt || Date.now()) +
      (server.turn.primaryTimerSeconds || 24) * 1000,
    turnId: server.version,
    isExtraTime: false,
    prizeCredited: server.phase === 'completed',
    lastDealtDealNumber: prev?.lastDealtDealNumber,
    lastProcessedDiscardId: prev?.lastProcessedDiscardId,
    nextDealDeadlineAt: prev?.nextDealDeadlineAt,
    declareWaitDeadlineAt: decl ? decl.deadlineAt : prev?.declareWaitDeadlineAt,
    declaringBotId: decl ? (decl.declarerId === meId ? 'player' : decl.declarerId) : undefined,
    onlineMustSubmit: Boolean(decl && decl.declarerId !== meId && me?.status === 'active'),
    onlineSubmitted: Boolean(decl && decl.submittedIds.includes(meId)),
  };
}

class OnlineMultiplayerClient {
  private ws: WebSocket | null = null;
  private listeners = new Set<(msg: any) => void>();
  private statusListeners = new Set<(connected: boolean) => void>();
  private subscribedTableIds = new Set<string>();
  private token: string | null = null;
  private reconnectTimer: ReturnType<typeof setTimeout> | null = null;
  private reconnectAttempt = 0;
  /** Set when the server replaced this session; do not fight it with reconnects. */
  private replaced = false;

  isConnected(): boolean {
    return Boolean(this.ws && this.ws.readyState === WebSocket.OPEN);
  }

  onStatus(listener: (connected: boolean) => void): () => void {
    this.statusListeners.add(listener);
    return () => {
      this.statusListeners.delete(listener);
    };
  }

  private emitStatus(connected: boolean) {
    for (const fn of this.statusListeners) fn(connected);
  }

  private scheduleReconnect() {
    if (!this.token || this.replaced || this.reconnectTimer) return;
    // Back-off 1s, 2s, 4s ... capped at 15s; the seat is kept on the server.
    const delay = Math.min(15_000, 1000 * 2 ** Math.min(this.reconnectAttempt, 4));
    this.reconnectAttempt += 1;
    this.reconnectTimer = setTimeout(() => {
      this.reconnectTimer = null;
      if (this.token) this.connect(this.token);
    }, delay);
  }

  /** Allow reconnecting again after a replaced session (user chose to continue here). */
  resumeSession(token: string): void {
    this.replaced = false;
    this.reconnectAttempt = 0;
    this.connect(token);
  }

  connect(token: string): void {
    const tokenChanged = this.token !== null && this.token !== token;
    this.token = token;
    if (tokenChanged) {
      // New login (another account or a fresh session): never keep a socket
      // authenticated as the previous user.
      this.replaced = false;
      this.reconnectAttempt = 0;
      if (this.reconnectTimer) clearTimeout(this.reconnectTimer);
      this.reconnectTimer = null;
      if (this.ws) {
        const old = this.ws;
        this.ws = null;
        old.close();
      }
    }
    if (this.replaced) return;
    if (this.ws && (this.ws.readyState === WebSocket.OPEN || this.ws.readyState === WebSocket.CONNECTING)) {
      return;
    }
    const url = `${ENDPOINTS.wsUrl}?token=${encodeURIComponent(token)}`;
    const ws = new WebSocket(url);
    this.ws = ws;

    ws.onopen = () => {
      this.reconnectAttempt = 0;
      this.emitStatus(true);
      for (const tid of this.subscribedTableIds) {
        if (ws.readyState === WebSocket.OPEN) {
          ws.send(JSON.stringify({ type: 'room:subscribe', tableId: tid }));
        }
      }
    };

    ws.onmessage = event => {
      try {
        const parsed = JSON.parse(String(event.data));
        if (parsed?.type === 'session:replaced') this.replaced = true;
        for (const fn of this.listeners) {
          fn(parsed);
        }
      } catch {
        // Ignore malformed frame
      }
    };

    ws.onclose = () => {
      if (this.ws === ws) {
        this.ws = null;
        this.emitStatus(false);
        this.scheduleReconnect();
      }
    };
  }

  disconnect(): void {
    this.token = null;
    if (this.reconnectTimer) clearTimeout(this.reconnectTimer);
    this.reconnectTimer = null;
    this.subscribedTableIds.clear();
    if (this.ws) {
      this.ws.close();
      this.ws = null;
    }
  }

  subscribe(tableId: string): void {
    this.subscribedTableIds.add(tableId);
    if (this.ws && this.ws.readyState === WebSocket.OPEN) {
      this.ws.send(JSON.stringify({ type: 'room:subscribe', tableId }));
    }
  }

  unsubscribe(tableId: string): void {
    this.subscribedTableIds.delete(tableId);
    if (this.ws && this.ws.readyState === WebSocket.OPEN) {
      this.ws.send(JSON.stringify({ type: 'room:unsubscribe', tableId }));
    }
  }

  getSubscribedTableIds(): string[] {
    return Array.from(this.subscribedTableIds);
  }

  onMessage(listener: (msg: any) => void): () => void {
    this.listeners.add(listener);
    return () => {
      this.listeners.delete(listener);
    };
  }

  sendAction(tableId: string, expectedVersion: number, action: OnlineGameAction): string {
    const actionId = makeUuid();
    if (!this.ws || this.ws.readyState !== WebSocket.OPEN) {
      throw new Error('Not connected to game server');
    }
    this.ws.send(
      JSON.stringify({
        type: 'game:action',
        tableId,
        actionId,
        expectedVersion,
        action,
      }),
    );
    return actionId;
  }

  joinPublicTable(
    token: string,
    params: { mode: PoolMode; maxPlayers: 2 | 6 | 8; entryFeePaise: number },
  ): Promise<ServerTableResponse> {
    return apiRequest<ServerTableResponse>('/tables/join', {
      method: 'POST',
      token,
      body: params,
    });
  }

  createPrivateTable(
    token: string,
    params: { mode: PoolMode; maxPlayers: 2 | 6 | 8; entryFeePaise: number },
  ): Promise<ServerTableResponse> {
    return apiRequest<ServerTableResponse>('/tables/private', {
      method: 'POST',
      token,
      body: { action: 'create', ...params },
    });
  }

  joinPrivateTable(token: string, inviteCode: string): Promise<ServerTableResponse> {
    return apiRequest<ServerTableResponse>('/tables/private', {
      method: 'POST',
      token,
      body: { action: 'join', inviteCode },
    });
  }

  addBots(token: string, tableId: string, count?: number): Promise<ServerTableResponse> {
    return apiRequest<ServerTableResponse>(`/tables/${tableId}/bots`, {
      method: 'POST',
      token,
      body: count !== undefined ? { count } : {},
    });
  }

  fetchState(token: string, tableId: string): Promise<ServerTableResponse> {
    return apiRequest<ServerTableResponse>(`/tables/${tableId}/state`, {
      method: 'GET',
      token,
    });
  }

  leaveTable(token: string, tableId: string): Promise<{ left: boolean }> {
    return apiRequest<{ left: boolean }>(`/tables/${tableId}/leave`, {
      method: 'POST',
      token,
      body: {},
    });
  }
}

export const onlineMultiplayerClient = new OnlineMultiplayerClient();
