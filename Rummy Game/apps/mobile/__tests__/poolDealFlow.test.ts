import {
  countActivePlayers,
  getNextActiveTurn,
  isPoolMatchOver,
  scoreBotHand,
  startNewDeal,
  type RummyCard,
} from '../src/engine/localBotRummy';
import { applyPlayerLeavesDeal, reconcileTableAt } from '../src/engine/tableTimerManager';
import { getTableSeatLayout } from '../src/engine/playerSeatLayout';

const card = (rank: string, suit: RummyCard['suit'], n = 0): RummyCard => ({
  id: `${n}_${suit}_${rank}`,
  rank,
  suit,
  groupIndex: 0,
});

describe('Pool deal flow (multi-player)', () => {
  test('8-player deal: every seat is dealt and shown', () => {
    const d = startNewDeal('pool_201', 5000, 1, 0, 0, [], 'player', 8);
    expect(d.opponents).toHaveLength(7);
    d.opponents!.forEach(o => expect(o.hand).toHaveLength(13));
    expect(getTableSeatLayout(d, { playerLimit: 201 }).rest).toHaveLength(7);
  });

  test('Drop with 2+ others left: deal continues without you, seats stay', () => {
    const d = { ...startNewDeal('pool_61', 5000, 1, 0, 0, [], 'player', 6), tossCards: undefined };
    const after = applyPlayerLeavesDeal(d, 15, 'drop');
    expect(after.phase).toBe('draw');
    expect(after.playerDropped).toBe(true);
    expect(after.playerGameScore).toBe(15);
    expect(after.turn).toBe('bot_0');
    // Nobody else scored or got eliminated by your drop.
    after.opponents!.forEach(o => {
      expect(o.gameScore).toBe(0);
      expect(o.eliminated).toBe(false);
    });
    expect(countActivePlayers(after)).toBe(5);
    // Turn order skips you from now on.
    expect(getNextActiveTurn('bot_4', after.opponents, true)).toBe('bot_0');
    expect(getTableSeatLayout(after, { playerLimit: 61 }).rest).toHaveLength(5);
  });

  test('Drop in 2-player: deal ends, bot wins with 0', () => {
    const d = startNewDeal('pool_101', 5000, 1, 0, 0, [], 'player', 2);
    const after = applyPlayerLeavesDeal(d, 20, 'drop');
    expect(after.phase).toBe('ended');
    expect(after.lastDealResult?.reason).toBe('drop');
    expect(after.opponents?.[0]?.gameScore ?? after.botGameScore).toBe(0);
  });

  test('Auto-drop on time-out no longer gives every bot 80 points', () => {
    const d = startNewDeal('pool_61', 5000, 1, 0, 0, [], 'player', 8);
    const now = Date.now();
    const expired = { ...d, missedMoves: 1, turnExpiryAt: now - 1 };
    const after = reconcileTableAt('t1', expired, now, 3);
    expect(after.playerDropped).toBe(true);
    after.opponents!.forEach(o => expect(o.eliminated).toBe(false));
    expect(after.phase).not.toBe('ended');
  });

  test('Bot hand is scored by its best grouping, not a flat 80', () => {
    const hand = [
      card('3', 'hearts'), card('4', 'hearts'), card('5', 'hearts'),
      card('9', 'spades'), card('10', 'spades'), card('J', 'spades'),
      card('K', 'clubs'), card('K', 'diamonds'), card('K', 'hearts'),
      card('2', 'clubs'), card('7', 'diamonds'), card('8', 'clubs'), card('Q', 'diamonds'),
    ];
    expect(scoreBotHand(hand, 'A')).toBe(2 + 7 + 8 + 10);
  });

  test('Match over only when you or all opponents are out', () => {
    const d = startNewDeal('pool_61', 5000, 1, 0, 0, [], 'player', 6);
    expect(isPoolMatchOver(d)).toBe(false);
    expect(isPoolMatchOver({ ...d, playerGameScore: 61 })).toBe(true);
    const allOut = { ...d, opponents: d.opponents!.map(o => ({ ...o, eliminated: true })) };
    expect(isPoolMatchOver(allOut)).toBe(true);
  });

  test('Re-seat order from toss is kept by the deal (names follow seats)', () => {
    const seated = ['Meera', 'Arjun', 'Priya'].map(name => ({
      id: '', name, hand: [], gameScore: 0, dropped: false, eliminated: false,
    }));
    const d = startNewDeal('pool_101', 5000, 1, 0, 0, [], 'bot_2', 6, [...seated, ...seated.slice(0, 2)]);
    expect(d.opponents!.slice(0, 3).map(o => o.name)).toEqual(['Meera', 'Arjun', 'Priya']);
    expect(d.turn).toBe('bot_2');
  });
});
