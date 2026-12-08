import { compareTossCards, type Card as SharedCard } from '@royaldeck/shared';
import { startNewDeal } from '../src/engine/localBotRummy';
import {
  getRestPlayersWithCoordinates,
  getTableSeatLayout,
  separateMeAndRestPlayers,
} from '../src/engine/playerSeatLayout';
import { mapServerStateToLocalMatchState } from '../src/services/onlineMultiplayerClient';
import { useAppStore } from '../src/store/useAppStore';

describe('REA Toss & Reseating Replication Suite (Phase 6)', () => {
  beforeEach(() => {
    useAppStore.setState({
      tables: {},
      onlineMeta: {},
      selectedCardIdsByTable: {},
      activeTableId: null,
    });
  });

  test('Deal 1 runs Toss (2P & 6P) with tossCards, tossWinnerId & tossDeadlineAt; Deal 2+ skips Toss', () => {
    const deal1_2p = startNewDeal('pool_101', 5000, 1, 0, 0, [], undefined, 2);
    expect(deal1_2p.tossCards).toBeDefined();
    expect(Object.keys(deal1_2p.tossCards!)).toEqual(['player', 'bot']);
    expect(deal1_2p.tossWinnerId).toBeDefined();
    expect(deal1_2p.tossDeadlineAt).toBeGreaterThan(Date.now() - 1000);
    expect(deal1_2p.tossShown).toBe(false);

    const deal1_6p = startNewDeal('pool_101', 5000, 1, 0, 0, [], undefined, 6);
    expect(Object.keys(deal1_6p.tossCards!)).toEqual([
      'player',
      'bot_0',
      'bot_1',
      'bot_2',
      'bot_3',
      'bot_4',
    ]);
    expect(deal1_6p.turn).toBe(deal1_6p.tossWinnerId);

    // Deal 2 must NOT repeat Toss
    const deal2_6p = startNewDeal(
      'pool_101',
      5000,
      2,
      10,
      0,
      [],
      undefined,
      6,
      deal1_6p.opponents,
    );
    expect(deal2_6p.tossCards).toBeUndefined();
    expect(deal2_6p.tossDeadlineAt).toBeUndefined();
    expect(deal2_6p.tossShown).toBe(true);
  });

  test('Online toss tie-breaking & synchronized winner across two connected clients', () => {
    const cardA: SharedCard = { id: '0-spades-K', suit: 'spades', rank: 'K', deckIndex: 0, isPrintedJoker: false };
    const cardB: SharedCard = { id: '0-hearts-K', suit: 'hearts', rank: 'K', deckIndex: 0, isPrintedJoker: false };
    expect(compareTossCards(cardA, cardB)).toBeGreaterThan(0);

    const serverSnapshot: any = {
      id: 'tbl_sync_1',
      version: 1,
      phase: 'in_progress',
      dealNumber: 1,
      config: { mode: 'pool_101', maxPlayers: 6, entryFee: 5000 },
      jokerConfig: { wildJokerRank: '7' },
      toss: {
        winnerPlayerId: 'u2',
        drawnCards: { u1: cardB, u2: cardA },
      },
      deck: { openPile: [], closedPileCount: 70 },
      turn: { activePlayerId: 'u2', phase: 'draw', turnStartedAt: 1_700_000_000_000, primaryTimerSeconds: 24 },
      players: [
        { id: 'u1', displayName: 'Alice', hand: [], totalScore: 0, dealScore: 0, status: 'active', turnsTaken: 0 },
        { id: 'u2', displayName: 'Bob', hand: [], totalScore: 0, dealScore: 0, status: 'active', turnsTaken: 0 },
        { id: 'u3', displayName: 'Cara', hand: [], totalScore: 0, dealScore: 0, status: 'active', turnsTaken: 0 },
      ],
    };

    const viewAlice = mapServerStateToLocalMatchState(serverSnapshot, 'u1');
    const viewBob = mapServerStateToLocalMatchState(serverSnapshot, 'u2');

    // Both clients identify Bob (u2) as winner and share exact tossDeadlineAt
    expect(viewAlice.tossWinnerId).toBe('u2');
    expect(viewBob.tossWinnerId).toBe('player');
    expect(viewAlice.tossDeadlineAt).toBe(viewBob.tossDeadlineAt);

    // Anti-clockwise seat order: Alice -> Bob (right, 75%) -> Cara (left, 25%)
    const layoutAlice = getTableSeatLayout(viewAlice, { includeEliminated: false, playerLimit: 101 });
    expect(layoutAlice.rest.map(r => ({ id: r.id, x: r.xPercent }))).toEqual([
      { id: 'u2', x: 70 },
      { id: 'u3', x: 30 },
    ]);
  });

  test('Elimination reseats remaining players anti-clockwise and preserves stable IDs & scores', () => {
    const deal6p = startNewDeal('pool_101', 5000, 3, 25, 0, [], 'player', 6);
    const afterElim = {
      ...deal6p,
      opponents: deal6p.opponents!.map(o =>
        o.id === 'bot_1' || o.id === 'bot_3'
          ? { ...o, eliminated: true, gameScore: 105 }
          : o,
      ),
    };
    const layout = getTableSeatLayout(afterElim, { includeEliminated: false, playerLimit: 101 });
    expect(layout.rest.map(r => ({ id: r.id, x: r.xPercent }))).toEqual([
      { id: 'bot_0', x: 75 },
      { id: 'bot_2', x: 50 },
      { id: 'bot_4', x: 25 },
    ]);
  });

  test('Multi-table independence: Table A in Toss, Table B in Elimination, Table C in Deal 2', () => {
    const tA = startNewDeal('pool_61', 2500, 1, 0, 0, [], 'player', 2);
    const tB = startNewDeal('pool_101', 5000, 2, 15, 0, [], 'bot_0', 6);
    const tC = startNewDeal('pool_201', 10000, 3, 40, 20, [], 'player', 2);

    useAppStore.getState().addOrSelectTable('tbl_A', tA);
    useAppStore.getState().addOrSelectTable('tbl_B', tB);
    useAppStore.getState().addOrSelectTable('tbl_C', tC);

    // Mark Table A toss as already shown before switching away
    useAppStore.getState().updateTable('tbl_A', { ...tA, tossShown: true });
    useAppStore.getState().setActiveTableId('tbl_B');
    useAppStore.getState().setActiveTableId('tbl_A');

    expect(useAppStore.getState().tables.tbl_A.tossShown).toBe(true);
    expect(useAppStore.getState().tables.tbl_B.dealNumber).toBe(2);
    expect(useAppStore.getState().tables.tbl_C.dealNumber).toBe(3);

    // Verify separateMeAndRestPlayers + getRestPlayersWithCoordinates stability
    const [, rest] = separateMeAndRestPlayers(
      [
        { id: 'p2', seatPosition: 2 },
        { id: 'me', seatPosition: 1 },
        { id: 'p3', seatPosition: 3 },
      ],
      'me',
    );
    expect(getRestPlayersWithCoordinates(rest).map(r => ({ id: r.id, x: r.xPercent }))).toEqual([
      { id: 'p2', x: 70 },
      { id: 'p3', x: 30 },
    ]);
  });
});
