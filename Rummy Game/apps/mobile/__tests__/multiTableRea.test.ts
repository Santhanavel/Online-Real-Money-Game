import {
  getNextActiveTurn,
  startNewDeal,
  type DealResult,
} from '../src/engine/localBotRummy';
import {
  getTableSeatLayout,
  PLAYER_COORDINATES,
  separateMeAndRestPlayers,
} from '../src/engine/playerSeatLayout';
import {
  createTurnTimerPatch,
  getRemainingSecondsFromExpiry,
  reconcileTableAt,
} from '../src/engine/tableTimerManager';
import { isTableEnded, useAppStore } from '../src/store/useAppStore';

describe('REA multi-table, seating, timer, elimination & history regression suite', () => {
  beforeEach(() => {
    useAppStore.setState({
      tables: {},
      activeTableId: null,
      dropAfterMoves: 3,
    });
  });

  test('PLAYER_COORDINATES & separateMeAndRestPlayers match REA 2P..6P seating', () => {
    expect(PLAYER_COORDINATES[1].map(c => c.x)).toEqual([50]);
    expect(PLAYER_COORDINATES[2].map(c => c.x)).toEqual([25, 75]);
    expect(PLAYER_COORDINATES[3].map(c => c.x)).toEqual([20, 50, 80]);
    expect(PLAYER_COORDINATES[4].map(c => c.x)).toEqual([15, 35, 65, 85]);
    expect(PLAYER_COORDINATES[5].map(c => c.x)).toEqual([15, 30, 50, 70, 85]);

    const deal6p = startNewDeal('pool_101', 5000, 1, 0, 0, [], 'player', 6);
    const layout6p = getTableSeatLayout(deal6p, { includeEliminated: false });
    expect(layout6p.me.id).toBe('player');
    expect(layout6p.rest.map(r => r.id)).toEqual([
      'bot_0',
      'bot_1',
      'bot_2',
      'bot_3',
      'bot_4',
    ]);
    expect(layout6p.rest.map(r => r.xPercent)).toEqual([85, 70, 50, 30, 15]);
    expect(getNextActiveTurn('player', deal6p.opponents)).toBe('bot_0');
    expect(getNextActiveTurn('bot_0', deal6p.opponents)).toBe('bot_1');

    const [meOnly, ordered] = separateMeAndRestPlayers(
      [
        { id: 'bot_1', seatPosition: 3 },
        { id: 'player', seatPosition: 1 },
        { id: 'bot_0', seatPosition: 2 },
      ],
      'player',
    );
    expect(meOnly?.id).toBe('player');
    expect(ordered.map(o => o.id)).toEqual(['bot_0', 'bot_1']);
  });

  test('Elimination reseating removes eliminated bots and repositions remaining active seats', () => {
    const deal6p = startNewDeal('pool_101', 5000, 2, 20, 0, [], 'player', 6);
    const withSingleElim = {
      ...deal6p,
      opponents: deal6p.opponents!.map(o =>
        o.id === 'bot_1' ? { ...o, eliminated: true, gameScore: 105 } : o,
      ),
    };
    const layout5 = getTableSeatLayout(withSingleElim, { includeEliminated: false });
    expect(layout5.rest.map(r => r.id)).toEqual(['bot_0', 'bot_2', 'bot_3', 'bot_4']);
    expect(layout5.rest.map(r => r.xPercent)).toEqual([85, 65, 35, 15]);
    expect(getNextActiveTurn('bot_0', withSingleElim.opponents)).toBe('bot_2');

    // Simultaneous elimination of two bots (bot_0 and bot_3)
    const withMultiElim = {
      ...deal6p,
      opponents: deal6p.opponents!.map(o =>
        o.id === 'bot_0' || o.id === 'bot_3'
          ? { ...o, eliminated: true, gameScore: 110 }
          : o,
      ),
    };
    const layout4 = getTableSeatLayout(withMultiElim, { includeEliminated: false });
    expect(layout4.rest.map(r => r.id)).toEqual(['bot_1', 'bot_2', 'bot_4']);
    expect(layout4.rest.map(r => r.xPercent)).toEqual([80, 50, 20]);
  });

  test('Dropped player stays seated for current deal vs eliminated player removed', () => {
    const deal6p = startNewDeal('pool_101', 5000, 1, 0, 0, [], 'player', 6);
    const withDrop = {
      ...deal6p,
      opponents: deal6p.opponents!.map(o =>
        o.id === 'bot_0' ? { ...o, dropped: true } : o,
      ),
    };
    const layout = getTableSeatLayout(withDrop, { includeEliminated: false });
    expect(layout.rest).toHaveLength(5);
    expect(layout.rest[0].dropped).toBe(true);
    expect(getNextActiveTurn('player', withDrop.opponents)).toBe('bot_1');
  });

  test('Timer reconciliation preserves remaining time on switch & handles 24s -> 45s grace -> auto-skip (with drawn card return) -> auto-drop', () => {
    const t0 = 1_000_000;
    const deal = startNewDeal('pool_101', 5000, 1, 0, 0, [], 'player', 2);
    const base = {
      ...deal,
      ...createTurnTimerPatch('player', 1, t0),
      missedMoves: 0,
      drawnCardId: null,
    };

    // Wait 10s -> 14s remaining (never resets to 24s)
    expect(getRemainingSecondsFromExpiry(base.turnExpiryAt, t0 + 10_000)).toBe(14);

    // At 24s: transitions to 45s grace/extra time
    const at24 = reconcileTableAt('tbl_1', base, t0 + 24_000, 3);
    expect(at24.isExtraTime).toBe(true);
    expect(at24.turnDurationMs).toBe(45_000);
    expect(getRemainingSecondsFromExpiry(at24.turnExpiryAt, t0 + 39_000)).toBe(30);

    // Idempotent check: reconciling again at same timestamp does not double-process
    const at25Again = reconcileTableAt('tbl_1', at24, t0 + 39_000, 3);
    expect(at25Again).toBe(at24);
    const at25 = at24;

    // Drawn card returned to openDeck when grace expires in discard phase
    const drawnCard = at25.playerHand[0];
    const inDiscard = {
      ...at25,
      phase: 'discard' as const,
      playerHand: [...at25.playerHand, { ...drawnCard, id: 'drawn_extra_card' }],
      drawnCardId: 'drawn_extra_card',
    };
    const at70 = reconcileTableAt('tbl_1', inDiscard, t0 + 70_000, 3);
    expect(at70.playerHand).toHaveLength(13);
    expect(at70.openDeck[at70.openDeck.length - 1].id).toBe('drawn_extra_card');
    expect(at70.missedMoves).toBe(1);
    expect(at70.turn).toBe('bot');

    // Subsequent player timeout with missedMoves >= 1 triggers auto-drop
    const secondTimeout = reconcileTableAt(
      'tbl_1',
      {
        ...at70,
        turn: 'player',
        phase: 'draw',
        ...createTurnTimerPatch('player', 3, t0 + 80_000),
      },
      t0 + 105_000,
      3,
    );
    expect(secondTimeout.phase).toBe('ended');
    expect(secondTimeout.lastDealResult?.reason).toBe('drop');
  });

  test('Lobby active vs ended filtering & multi-table independence (up to 3 tables)', () => {
    const deal1 = startNewDeal('pool_101', 5000, 1, 0, 0, [], 'player', 2);
    const deal2 = startNewDeal('pool_201', 10000, 1, 0, 0, [], 'bot_0', 6);
    const deal3Ended = {
      ...startNewDeal('pool_61', 2500, 2, 65, 10, [], 'player', 2),
      phase: 'ended' as const,
    };

    const store = useAppStore.getState();
    store.addOrSelectTable('tbl_1', deal1);
    store.addOrSelectTable('tbl_2', deal2);
    store.addOrSelectTable('tbl_3', deal3Ended);

    const tables = useAppStore.getState().tables;
    expect(Object.keys(tables)).toHaveLength(3);
    expect(isTableEnded(tables.tbl_1)).toBe(false);
    expect(isTableEnded(tables.tbl_2)).toBe(false);
    expect(isTableEnded(tables.tbl_3)).toBe(true);
    expect(useAppStore.getState().activeTableId).toBe('tbl_3');

    // Switching back to tbl_1 preserves tbl_2 6P config & state
    store.setActiveTableId('tbl_1');
    expect(useAppStore.getState().tables.tbl_2.maxPlayers).toBe(6);
    expect(useAppStore.getState().tables.tbl_2.opponents).toHaveLength(5);
  });

  test('Immutable DealResult history snapshots are unaffected by later deals', () => {
    const deal1Snapshot: DealResult = {
      dealId: 'deal_1',
      dealNumber: 1,
      mode: 'pool_101',
      wildRank: '5',
      winner: 'player',
      winnerName: 'You',
      reason: 'declare',
      playerDealScore: 0,
      botDealScore: 32,
      playerGameScore: 0,
      botGameScore: 32,
      playerCards: [],
      botCards: [],
      playerRows: [
        {
          id: 'player',
          name: 'You',
          isSelf: true,
          rank: 1,
          isWinner: true,
          isDropped: false,
          isEliminated: false,
          declareStatus: 'valid',
          cards: [],
          dealScore: 0,
          gameScore: 0,
        },
        {
          id: 'bot',
          name: 'RummyBot',
          isSelf: false,
          rank: 2,
          isWinner: false,
          isDropped: false,
          isEliminated: false,
          declareStatus: 'none',
          cards: [],
          dealScore: 32,
          gameScore: 32,
        },
      ],
    };

    const deal2 = startNewDeal('pool_101', 5000, 2, 0, 32, [deal1Snapshot], 'player', 2);
    expect(deal2.dealHistory).toHaveLength(1);
    expect(deal2.dealHistory[0].wildRank).toBe('5');
    expect(deal2.dealHistory[0].playerRows?.[1].dealScore).toBe(32);
  });
});
