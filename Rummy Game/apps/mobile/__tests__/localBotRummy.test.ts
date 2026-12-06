import {
  classifyGroup,
  evaluateHandMelds,
  hasValidDeclarationStructure,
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

describe('localBotRummy rules & scoring engine', () => {
  test('classifyGroup recognizes pure sequences (low Ace, high Ace, and natural wilds)', () => {
    const lowAcePure = [card('spades', 'A'), card('spades', '2'), card('spades', '3')];
    expect(classifyGroup(lowAcePure, '9')).toMatchObject({
      label: 'Pure Seq',
      valid: true,
      tone: 'pure',
      points: 0,
    });

    const highAcePure = [card('hearts', 'Q'), card('hearts', 'K'), card('hearts', 'A')];
    expect(classifyGroup(highAcePure, '9')).toMatchObject({
      label: 'Pure Seq',
      valid: true,
      tone: 'pure',
      points: 0,
    });

    // Wild rank 5♠ used naturally in 4♠-5♠-6♠ still forms a Pure Seq
    const naturalWildPure = [card('spades', '4'), card('spades', '5'), card('spades', '6')];
    expect(classifyGroup(naturalWildPure, '5')).toMatchObject({
      label: 'Pure Seq',
      valid: true,
      tone: 'pure',
      points: 0,
    });
  });

  test('classifyGroup recognizes impure sequences with printed joker or wild rank', () => {
    const withPrintedJoker = [
      card('clubs', '7'),
      card('joker', 'PJ'),
      card('clubs', '9'),
    ];
    expect(classifyGroup(withPrintedJoker, '2')).toMatchObject({
      label: 'Sequence',
      valid: true,
      tone: 'impure',
      points: 0,
    });

    const withWildRank = [
      card('diamonds', '10'),
      card('spades', '2'),
      card('diamonds', 'Q'),
    ];
    expect(classifyGroup(withWildRank, '2')).toMatchObject({
      label: 'Sequence',
      valid: true,
      tone: 'impure',
      points: 0,
    });
  });

  test('classifyGroup validates sets and rejects duplicate suits', () => {
    const validSet = [
      card('spades', 'K'),
      card('hearts', 'K'),
      card('clubs', 'K'),
      card('joker', 'PJ'),
    ];
    expect(classifyGroup(validSet, '3')).toMatchObject({
      label: 'Set',
      valid: true,
      tone: 'set',
      points: 0,
    });

    const duplicateSuitSet = [
      card('spades', '8', 0, '0'),
      card('spades', '8', 0, '1'),
      card('hearts', '8', 0, '0'),
    ];
    expect(classifyGroup(duplicateSuitSet, '3')).toMatchObject({
      valid: false,
      tone: 'invalid',
      points: 24,
    });
  });

  test('evaluateHandMelds requires 1 Pure Seq + 1 2nd Seq before Sets count as 0 pts', () => {
    // 1 Pure Seq + 1 Set (no 2nd sequence) => Set points count!
    const onePureOneSet = [
      card('spades', 'A', 0),
      card('spades', '2', 0),
      card('spades', '3', 0),
      card('hearts', 'K', 1),
      card('clubs', 'K', 1),
      card('diamonds', 'K', 1),
    ];
    const evalMissingSecondSeq = evaluateHandMelds(onePureOneSet, '9');
    expect(evalMissingSecondSeq.pureSeqCount).toBe(1);
    expect(evalMissingSecondSeq.seqCount).toBe(0);
    expect(evalMissingSecondSeq.points).toBe(30);
    expect(evalMissingSecondSeq.melds[0].valid).toBe(true);
    expect(evalMissingSecondSeq.melds[1].valid).toBe(false);

    // 0 Pure Seqs => even valid sequences count toward points, capped at 80
    const noPureSeq = [
      card('spades', '7', 0),
      card('joker', 'PJ', 0),
      card('spades', '9', 0),
      card('hearts', 'J', 1),
      card('clubs', 'J', 1),
      card('diamonds', 'J', 1),
      card('spades', 'Q', 2),
      card('hearts', 'K', 2),
      card('clubs', 'A', 2),
      card('diamonds', '10', 2),
    ];
    const evalNoPure = evaluateHandMelds(noPureSeq, '2');
    expect(evalNoPure.points).toBe(80);
  });

  test('hasValidDeclarationStructure returns true for a valid 13-card hand and false otherwise', () => {
    const validHand13 = [
      // Pure Seq (4)
      card('spades', '2', 0),
      card('spades', '3', 0),
      card('spades', '4', 0),
      card('spades', '5', 0),
      // Impure Seq (3)
      card('hearts', '8', 1),
      card('joker', 'PJ', 1),
      card('hearts', '10', 1),
      // Set (3)
      card('spades', 'J', 2),
      card('hearts', 'J', 2),
      card('clubs', 'J', 2),
      // Set (3)
      card('spades', 'K', 3),
      card('diamonds', 'K', 3),
      card('clubs', 'K', 3),
    ];
    expect(hasValidDeclarationStructure(validHand13, '6')).toBe(true);

    const invalidHand13 = [
      ...validHand13.slice(0, 12),
      card('diamonds', '9', 3),
    ];
    expect(hasValidDeclarationStructure(invalidHand13, '6')).toBe(false);
  });

  test('performBotTurn maintains 13 cards in botHand and advances turn to player', () => {
    const match = startNewDeal('pool_101', 10000);
    const botTurnMatch = {
      ...match,
      turn: 'bot' as const,
      phase: 'draw' as const,
    };
    const res = performBotTurn(botTurnMatch);
    expect(res.nextState.botHand).toHaveLength(13);
    if (!res.botDeclared) {
      expect(res.nextState.turn).toBe('player');
      expect(res.nextState.phase).toBe('draw');
    }
  });

  test('6-player mode deals 13 cards to player and all 5 bots and cycles turns cleanly', () => {
    const match6p = startNewDeal('pool_101', 10000, 1, 0, 0, [], 'bot', 6);
    expect(match6p.playerHand).toHaveLength(13);
    expect(match6p.opponents).toHaveLength(5);
    match6p.opponents?.forEach(opp => {
      expect(opp.hand).toHaveLength(13);
    });
    expect(match6p.turn).toBe('bot_0');

    let cur = match6p;
    for (let i = 0; i < 5; i++) {
      const res = performBotTurn(cur);
      cur = res.nextState;
      if (res.botDeclared) break;
    }
    if (cur.phase !== 'bot_declared') {
      expect(cur.turn).toBe('player');
    }
  });
});
