import {
  getNextActiveTurn,
  getPoolConfig,
  performBotTurn,
  startNewDeal,
  type RummyCard,
} from '../src/engine/localBotRummy';

function card(
  suit: RummyCard['suit'],
  rank: string,
  groupIndex = 0,
  idSuffix = '0',
): RummyCard {
  return {
    id: `${idSuffix}_${suit}_${rank}_${groupIndex}`,
    suit,
    rank,
    groupIndex,
  };
}

describe('Pool Rummy lifecycle, variants, and regression tests', () => {
  test('Pool 61, 101, 201, 241 configs and 240-out elimination boundaries', () => {
    expect(getPoolConfig('pool_61')).toMatchObject({ limit: 61, firstDrop: 15, middleDrop: 30 });
    expect(getPoolConfig('pool_101')).toMatchObject({ limit: 101, firstDrop: 20, middleDrop: 40 });
    expect(getPoolConfig('pool_201')).toMatchObject({ limit: 201, firstDrop: 25, middleDrop: 50 });
    expect(getPoolConfig('pool_241')).toMatchObject({ limit: 241, firstDrop: 25, middleDrop: 50 });

    const limit241 = getPoolConfig('pool_241').limit;
    const score240 = 240;
    const score241 = 241;
    const score242 = 242;
    expect(score240 >= limit241).toBe(false);
    expect(score241 >= limit241).toBe(true);
    expect(score242 >= limit241).toBe(true);
  });

  test('105-card conservation (106 double-deck minus wild card) across 2P and 6P deals and multi-turn bot simulation', () => {
    const deal2p = startNewDeal('pool_101', 5000, 1, 0, 0, [], 'bot', 2);
    const ids2p = new Set([
      ...deal2p.playerHand.map(c => c.id),
      ...deal2p.botHand.map(c => c.id),
      ...deal2p.openDeck.map(c => c.id),
      ...deal2p.closedDeck.map(c => c.id),
    ]);
    expect(ids2p.size).toBe(105);

    const deal6p = startNewDeal('pool_241', 10000, 1, 0, 0, [], 'bot_0', 6);
    const oppCards6p = (deal6p.opponents ?? []).flatMap(o => o.hand);
    const ids6p = new Set([
      ...deal6p.playerHand.map(c => c.id),
      ...oppCards6p.map(c => c.id),
      ...deal6p.openDeck.map(c => c.id),
      ...deal6p.closedDeck.map(c => c.id),
    ]);
    expect(ids6p.size).toBe(105);

    // Run 6P bot turns and verify every hand remains 13 cards and total cards remain 105
    let cur = deal6p;
    for (let i = 0; i < 10; i++) {
      if (cur.turn === 'player') {
        cur = { ...cur, turn: 'bot_0', phase: 'draw' };
      }
      const res = performBotTurn(cur);
      cur = res.nextState;
      if (res.botDeclared) break;
      (cur.opponents ?? []).forEach(opp => {
        expect(opp.hand).toHaveLength(13);
      });
      const stepIds = new Set([
        ...cur.playerHand.map(c => c.id),
        ...(cur.opponents ?? []).flatMap(o => o.hand.map(c => c.id)),
        ...cur.openDeck.map(c => c.id),
        ...cur.closedDeck.map(c => c.id),
      ]);
      expect(stepIds.size).toBe(105);
    }
  });

  test('GAP-01: bot never declares an invalid hand even at high turnCount and low deadwood', () => {
    const deal = startNewDeal('pool_101', 5000, 1, 0, 0, [], 'bot', 2);
    // 1 Pure Seq + 9 cards with only 4 deadwood points (invalid declaration: missing 2nd seq)
    const invalidLowDeadwoodHand: RummyCard[] = [
      card('spades', '2', 0, 'a'),
      card('spades', '3', 0, 'b'),
      card('spades', '4', 0, 'c'),
      card('hearts', '2', 1, 'd'),
      card('hearts', '2', 1, 'e'), // duplicate suit -> not a valid set or seq
      card('clubs', 'A', 2, 'f'),
      card('diamonds', 'A', 2, 'g'),
      card('spades', 'A', 2, 'h'),
      card('hearts', 'K', 3, 'i'),
      card('clubs', 'K', 3, 'j'),
      card('diamonds', 'K', 3, 'k'),
      card('spades', 'K', 3, 'l'),
      card('clubs', '2', 4, 'm'),
    ];
    const state = {
      ...deal,
      turn: 'bot' as const,
      phase: 'draw' as const,
      turnCount: 20,
      wildRank: '9',
      botHand: invalidLowDeadwoodHand,
      closedDeck: [card('diamonds', '2', 0, 'cd1'), ...deal.closedDeck.slice(0, 5)],
      openDeck: [card('hearts', '3', 0, 'od1')],
    };
    const res = performBotTurn(state);
    expect(res.botDeclared).toBe(false);
    expect(res.nextState.botHand).toHaveLength(13);
  });

  test('GAP-02: getNextActiveTurn cycles clockwise and skips dropped/eliminated opponents', () => {
    const deal6p = startNewDeal('pool_101', 10000, 1, 0, 0, [], 'player', 6);
    const opps = deal6p.opponents!;
    expect(getNextActiveTurn('player', opps)).toBe('bot_0');
    expect(getNextActiveTurn('bot_0', opps)).toBe('bot_1');
    expect(getNextActiveTurn('bot_4', opps)).toBe('player');

    const withDroppedAndElim = opps.map((o, idx) => ({
      ...o,
      dropped: idx === 1,
      eliminated: idx === 2,
    }));
    expect(getNextActiveTurn('bot_0', withDroppedAndElim)).toBe('bot_3');
    expect(getNextActiveTurn('bot_4', withDroppedAndElim)).toBe('player');
  });

  test('GAP-03: empty closedDeck and empty openDeck preserves 13 cards and advances turn', () => {
    const deal = startNewDeal('pool_101', 5000, 1, 0, 0, [], 'bot', 2);
    const emptyDeckState = {
      ...deal,
      turn: 'bot' as const,
      phase: 'draw' as const,
      closedDeck: [],
      openDeck: [],
    };
    const res = performBotTurn(emptyDeckState);
    expect(res.botDeclared).toBe(false);
    expect(res.nextState.botHand).toHaveLength(13);
    expect(res.nextState.turn).toBe('player');
  });

  test('6P Rejoin preserves maxPlayers=6 and opponent gameScores across new deal', () => {
    const deal6p = startNewDeal('pool_201', 5000, 2, 205, 50, [], 'bot_0', 6);
    const updatedOpps = deal6p.opponents!.map((o, idx) => ({
      ...o,
      gameScore: idx === 0 ? 180 : 40 + idx * 10,
      eliminated: idx === 4,
    }));
    const rejoined = startNewDeal(
      'pool_201',
      5000,
      3,
      181,
      50,
      [],
      undefined,
      6,
      updatedOpps,
    );
    expect(rejoined.maxPlayers).toBe(6);
    expect(rejoined.playerGameScore).toBe(181);
    expect(rejoined.opponents).toHaveLength(5);
    expect(rejoined.opponents![0].gameScore).toBe(180);
    expect(rejoined.opponents![4].eliminated).toBe(true);
  });
});
