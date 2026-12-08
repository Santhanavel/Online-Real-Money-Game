import type { Card as SharedCard, GameState as ServerGameState } from '@royaldeck/shared';
import { ENDPOINTS } from '../config/endpoints';
import type { BotPlayerState, DealResult, LocalMatchState, RummyCard } from '../engine/localBotRummy';
import type { PoolMode } from '../navigation/types';
import { apiRequest } from './apiClient';

export type OnlineGameAction =
  | { type: 'draw'; source: 'closed' | 'open' }
  | { type: 'discard'; cardId: string }
  | { type: 'drop' }
  | { type: 'declare'; groups: { id: string; cards: SharedCard[] }[]; closingDiscardId?: string }
  | { type: 'rejoin' }
  | { type: 'split_vote'; accept: boolean }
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

  const playerHand: RummyCard[] = (me?.hand ?? []).map((c, idx) => {
    const existingGroup = prevGroupById.get(c.id);
    return fromSharedCard(c, existingGroup ?? Math.min(3, Math.floor(idx / 4)));
  });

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

  const phase: LocalMatchState['phase'] =
    server.phase === 'completed' || server.phase === 'scoreboard'
      ? 'ended'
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
          cards: p.hand.map(c => fromSharedCard(c, 0)),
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
    tossCards,
    tossDeadlineAt,
    tossShown: prev?.tossShown ?? Math.max(1, server.dealNumber) > 1,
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
    declareWaitDeadlineAt: prev?.declareWaitDeadlineAt,
  };
}

class OnlineMultiplayerClient {
  private ws: WebSocket | null = null;
  private listeners = new Set<(msg: any) => void>();
  private subscribedTableIds = new Set<string>();

  connect(token: string): void {
    if (this.ws && (this.ws.readyState === WebSocket.OPEN || this.ws.readyState === WebSocket.CONNECTING)) {
      return;
    }
    const url = `${ENDPOINTS.wsUrl}?token=${encodeURIComponent(token)}`;
    const ws = new WebSocket(url);
    this.ws = ws;

    ws.onopen = () => {
      for (const tid of this.subscribedTableIds) {
        if (ws.readyState === WebSocket.OPEN) {
          ws.send(JSON.stringify({ type: 'room:subscribe', tableId: tid }));
        }
      }
    };

    ws.onmessage = event => {
      try {
        const parsed = JSON.parse(String(event.data));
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
      }
    };
  }

  disconnect(): void {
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
