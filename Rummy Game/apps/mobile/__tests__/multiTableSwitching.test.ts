import { startNewDeal } from '../src/engine/localBotRummy';
import { getTableSeatLayout } from '../src/engine/playerSeatLayout';
import {
  createTurnTimerPatch,
  getRemainingSecondsFromExpiry,
  reconcileTableAt,
} from '../src/engine/tableTimerManager';
import {
  mapServerStateToLocalMatchState,
  onlineMultiplayerClient,
} from '../src/services/onlineMultiplayerClient';
import { useAppStore } from '../src/store/useAppStore';

describe('Multi-table switching reliability & state synchronization (Part H)', () => {
  beforeEach(() => {
    useAppStore.setState({
      tables: {},
      onlineMeta: {},
      selectedCardIdsByTable: {},
      activeTableId: null,
      dropAfterMoves: 3,
    });
    onlineMultiplayerClient.disconnect();
  });

  test('Test 1: Card persistence, order, grouping & selection survive A -> B -> A switching', () => {
    const dealA = startNewDeal('pool_101', 5000, 1, 0, 0, [], 'player', 2);
    const dealB = startNewDeal('pool_201', 10000, 1, 0, 0, [], 'player', 6);
    const expectedIdsA = dealA.playerHand.map(c => c.id);
    const expectedGroupsA = dealA.playerHand.map(c => c.groupIndex);
    const selectedA = [dealA.playerHand[2].id];

    useAppStore.getState().addOrSelectTable('tbl_A', { ...dealA, lastDealtDealNumber: 1 });
    useAppStore.getState().setTableSelectedIds('tbl_A', selectedA);
    useAppStore.getState().addOrSelectTable('tbl_B', { ...dealB, lastDealtDealNumber: 1 });

    expect(useAppStore.getState().activeTableId).toBe('tbl_B');
    useAppStore.getState().setActiveTableId('tbl_A');

    const restoredA = useAppStore.getState().tables.tbl_A;
    expect(restoredA.playerHand.map(c => c.id)).toEqual(expectedIdsA);
    expect(restoredA.playerHand.map(c => c.groupIndex)).toEqual(expectedGroupsA);
    expect(restoredA.lastDealtDealNumber).toBe(1);
    expect(useAppStore.getState().selectedCardIdsByTable.tbl_A).toEqual(selectedA);
  });

  test('Test 2: Countdown persistence across table switches (no reset to 25s/10s)', () => {
    const t0 = 1_700_000_000_000;
    const dealA = {
      ...startNewDeal('pool_101', 5000, 1, 0, 0, [], 'player', 2),
      phase: 'ended' as const,
      nextDealDeadlineAt: t0 + 3_000, // 3 seconds remaining
    };
    const dealB = startNewDeal('pool_61', 2500, 1, 0, 0, [], 'player', 2);

    useAppStore.getState().addOrSelectTable('tbl_A', dealA);
    expect(getRemainingSecondsFromExpiry(dealA.nextDealDeadlineAt, t0, 10)).toBe(3);

    // Switch to B and wait 2 seconds
    useAppStore.getState().addOrSelectTable('tbl_B', dealB);
    const t2 = t0 + 2_000;
    useAppStore.getState().setActiveTableId('tbl_A');

    const restoredDeadline = useAppStore.getState().tables.tbl_A.nextDealDeadlineAt;
    expect(getRemainingSecondsFromExpiry(restoredDeadline, t2, 10)).toBe(1);
  });

  test('Test 3: Three active tables maintain independent turn deadlines', () => {
    const now = 1_700_000_000_000;
    const mA = {
      ...startNewDeal('pool_61', 2500, 1, 0, 0, [], 'player', 2),
      ...createTurnTimerPatch('player', 1, now, { durationMs: 24_000 }),
    };
    const mB = {
      ...startNewDeal('pool_101', 5000, 1, 0, 0, [], 'player', 6),
      ...createTurnTimerPatch('player', 1, now - 10_000, { durationMs: 24_000 }),
    };
    const mC = {
      ...startNewDeal('pool_201', 10000, 1, 0, 0, [], 'player', 2),
      ...createTurnTimerPatch('player', 1, now - 20_000, { durationMs: 24_000 }),
    };

    useAppStore.getState().addOrSelectTable('tbl_A', mA);
    useAppStore.getState().addOrSelectTable('tbl_B', mB);
    useAppStore.getState().addOrSelectTable('tbl_C', mC);

    expect(getRemainingSecondsFromExpiry(useAppStore.getState().tables.tbl_A.turnExpiryAt, now, 24)).toBe(24);
    expect(getRemainingSecondsFromExpiry(useAppStore.getState().tables.tbl_B.turnExpiryAt, now, 24)).toBe(14);
    expect(getRemainingSecondsFromExpiry(useAppStore.getState().tables.tbl_C.turnExpiryAt, now, 24)).toBe(4);
  });

  test('Test 4: Animation idempotency prevents re-dealing and re-processing', () => {
    const mA = {
      ...startNewDeal('pool_101', 5000, 2, 10, 15, [], 'player', 2),
      lastDealtDealNumber: 2,
      lastProcessedDiscardId: 'evt_discard_99',
    };
    useAppStore.getState().addOrSelectTable('tbl_A', mA);
    useAppStore.getState().addOrSelectTable('tbl_B', startNewDeal('pool_101', 5000, 1, 0, 0, [], 'player', 2));
    useAppStore.getState().setActiveTableId('tbl_A');

    const afterReturn = useAppStore.getState().tables.tbl_A;
    expect(afterReturn.lastDealtDealNumber).toBe(2);
    expect(afterReturn.lastProcessedDiscardId).toBe('evt_discard_99');
  });

  test('Test 5: Rapid switching & stale serverVersion rejection prevent cross-table corruption', () => {
    const baseA = startNewDeal('pool_101', 5000, 1, 0, 0, [], 'player', 2);
    const baseB = startNewDeal('pool_201', 10000, 1, 0, 0, [], 'player', 2);
    const baseC = startNewDeal('pool_241', 20000, 1, 0, 0, [], 'player', 2);

    useAppStore.getState().syncOnlineTableState('tbl_A', baseA, {
      serverVersion: 5,
      serverPhase: 'in_progress',
    });
    useAppStore.getState().syncOnlineTableState('tbl_B', baseB, {
      serverVersion: 3,
      serverPhase: 'in_progress',
    });
    useAppStore.getState().syncOnlineTableState('tbl_C', baseC, {
      serverVersion: 2,
      serverPhase: 'in_progress',
    });

    // Rapid switch A -> B -> C -> A
    useAppStore.getState().setActiveTableId('tbl_A');
    useAppStore.getState().setActiveTableId('tbl_B');
    useAppStore.getState().setActiveTableId('tbl_C');
    useAppStore.getState().setActiveTableId('tbl_A');

    // Stale version 4 arrives for tbl_A (current is 5) -> must be ignored
    const staleA = { ...baseA, dealNumber: 99 };
    useAppStore.getState().syncOnlineTableState('tbl_A', staleA, {
      serverVersion: 4,
      serverPhase: 'in_progress',
    });
    expect(useAppStore.getState().tables.tbl_A.dealNumber).toBe(1);
    expect(useAppStore.getState().onlineMeta.tbl_A.serverVersion).toBe(5);
  });

  test('Test 6: Home preview seat layout reflects live turn & seat state changes', () => {
    const m6 = startNewDeal('pool_101', 5000, 1, 0, 0, [], 'bot_2', 6);
    useAppStore.getState().addOrSelectTable('tbl_preview', m6);

    const layout1 = getTableSeatLayout(useAppStore.getState().tables.tbl_preview, {
      includeEliminated: true,
      playerLimit: 101,
    });
    expect(layout1.rest.find(r => r.id === 'bot_2')?.isActiveTurn).toBe(true);
    expect(layout1.me.isActiveTurn).toBe(false);

    // Update turn to player
    useAppStore.getState().updateTable('tbl_preview', { ...m6, turn: 'player' });
    const layout2 = getTableSeatLayout(useAppStore.getState().tables.tbl_preview, {
      includeEliminated: true,
      playerLimit: 101,
    });
    expect(layout2.me.isActiveTurn).toBe(true);
    expect(layout2.rest.find(r => r.id === 'bot_2')?.isActiveTurn).toBe(false);
  });

  test('Test 7: Multi-table WS subscription set retains all active tables across switches', () => {
    onlineMultiplayerClient.subscribe('tbl_A');
    onlineMultiplayerClient.subscribe('tbl_B');
    onlineMultiplayerClient.subscribe('tbl_C');

    expect(onlineMultiplayerClient.getSubscribedTableIds()).toEqual([
      'tbl_A',
      'tbl_B',
      'tbl_C',
    ]);

    onlineMultiplayerClient.unsubscribe('tbl_B');
    expect(onlineMultiplayerClient.getSubscribedTableIds()).toEqual(['tbl_A', 'tbl_C']);
  });

  test('Test 8: Mid-animation / deadline expiry reconciliation preserves card count & phase', () => {
    const now = 1_700_000_000_000;
    const mA = {
      ...startNewDeal('pool_101', 5000, 1, 0, 0, [], 'player', 2),
      ...createTurnTimerPatch('player', 1, now - 30_000, { durationMs: 24_000 }),
    };
    const reconciled = reconcileTableAt('tbl_A', mA, now, 3);
    expect(reconciled.playerHand.length).toBe(13);
    expect(reconciled.isExtraTime || reconciled.missedMoves! >= 1).toBe(true);

    // Verify mapServerStateToLocalMatchState preserves prev metadata
    const fakeServer: any = {
      id: 'tbl_A',
      version: 6,
      phase: 'in_progress',
      dealNumber: 1,
      config: { mode: 'pool_101', maxPlayers: 2, entryFee: 5000 },
      jokerConfig: { wildJokerRank: '7' },
      deck: { openPile: [], closedPileCount: 50 },
      turn: { activePlayerId: 'u1', phase: 'draw', turnStartedAt: now, primaryTimerSeconds: 24 },
      players: [
        { id: 'u1', displayName: 'You', hand: [], totalScore: 0, dealScore: 0, status: 'active', turnsTaken: 1 },
      ],
    };
    const mapped = mapServerStateToLocalMatchState(fakeServer, 'u1', {
      ...mA,
      lastDealtDealNumber: 1,
      nextDealDeadlineAt: now + 5000,
    });
    expect(mapped.lastDealtDealNumber).toBe(1);
    expect(mapped.nextDealDeadlineAt).toBe(now + 5000);
  });
});
