import {
  compareTossCards,
  createDoubleDeck,
  shuffleCards,
  type Card,
  type StandardRank,
  type StandardSuit,
} from '../card';
import { resolveWildJokerRank } from '../jokerHandling';
import {
  isValidSet,
  validateHandDeclaration,
  verifyDeclaredCardsMatchHand,
} from '../meldValidation';
import { isPureSequence, validateSequence } from '../sequenceValidation';
import {
  canPlayerRejoin,
  computeRejoinScore,
  isPlayerEliminated,
  POOL_DROP_PENALTIES,
} from '../scoring';

function makeCard(suit: StandardSuit, rank: StandardRank, deckIndex: 0 | 1 = 0): Card {
  return {
    id: `${deckIndex}-${suit}-${rank}`,
    suit,
    rank,
    deckIndex,
    isPrintedJoker: false,
  };
}

function makePJ(deckIndex: 0 | 1 = 0): Card {
  return {
    id: `${deckIndex}-joker-PJ`,
    suit: 'joker',
    rank: 'PJ',
    deckIndex,
    isPrintedJoker: true,
  };
}

describe('@royaldeck/shared Pool 101/201 Engine', () => {
  test('creates a 106-card double deck and shuffles deterministically', () => {
    const deck = createDoubleDeck();
    expect(deck).toHaveLength(106);
    expect(deck.filter(c => c.isPrintedJoker)).toHaveLength(2);

    const shuffled = shuffleCards(deck, max => max - 1);
    expect(shuffled).toHaveLength(106);
  });

  test('resolves wild joker rank including Printed Joker -> Ace fallback', () => {
    expect(resolveWildJokerRank(makeCard('hearts', '7'))).toBe('7');
    expect(resolveWildJokerRank(makePJ(0))).toBe('A');
  });

  test('validates pure sequences (A-2-3 and Q-K-A) and impure sequences', () => {
    expect(
      isPureSequence([
        makeCard('spades', 'A'),
        makeCard('spades', '2'),
        makeCard('spades', '3'),
      ]),
    ).toBe(true);

    expect(
      isPureSequence([
        makeCard('hearts', 'Q'),
        makeCard('hearts', 'K'),
        makeCard('hearts', 'A'),
      ]),
    ).toBe(true);

    const impure = validateSequence(
      [makeCard('clubs', '5'), makePJ(0), makeCard('clubs', '7')],
      { wildJokerRank: '9' },
    );
    expect(impure).toEqual({ isValid: true, isPure: false });
  });

  test('validates a complete 13-card declaration and rejects missing pure sequence', () => {
    const jokerConfig = { wildJokerRank: '9' as StandardRank };
    const validGroups = [
      {
        id: 'g1',
        cards: [
          makeCard('spades', '4'),
          makeCard('spades', '5'),
          makeCard('spades', '6'),
        ],
      },
      {
        id: 'g2',
        cards: [
          makeCard('hearts', '10'),
          makeCard('hearts', 'J'),
          makeCard('spades', '9'), // wild joker substituting for Q♥ (impure)
        ],
      },
      {
        id: 'g3',
        cards: [
          makeCard('clubs', 'K'),
          makeCard('diamonds', 'K'),
          makeCard('spades', 'K'),
        ],
      },
      {
        id: 'g4',
        cards: [
          makeCard('clubs', '2'),
          makeCard('diamonds', '2'),
          makeCard('hearts', '2'),
          makePJ(0),
        ],
      },
    ];

    const validRes = validateHandDeclaration(validGroups, jokerConfig);
    expect(validRes.isValidDeclaration).toBe(true);
    expect(validRes.deadwoodPoints).toBe(0);

    // Replace pure sequence with impure sequence -> invalid declaration, full deadwood
    const noPureGroups = [
      {
        id: 'g1',
        cards: [
          makeCard('spades', '4'),
          makePJ(1),
          makeCard('spades', '6'),
        ],
      },
      ...validGroups.slice(1),
    ];
    const invalidRes = validateHandDeclaration(noPureGroups, jokerConfig);
    expect(invalidRes.isValidDeclaration).toBe(false);
    expect(invalidRes.hasPureSequence).toBe(false);
    expect(invalidRes.deadwoodPoints).toBe(66);
  });

  test('enforces Pool 101 and Pool 201 elimination and rejoin rules', () => {
    expect(POOL_DROP_PENALTIES.pool_101.firstDrop).toBe(20);
    expect(POOL_DROP_PENALTIES.pool_101.middleDrop).toBe(40);
    expect(POOL_DROP_PENALTIES.pool_201.firstDrop).toBe(25);
    expect(POOL_DROP_PENALTIES.pool_201.middleDrop).toBe(50);

    expect(isPlayerEliminated(101, 'pool_101')).toBe(true);
    expect(isPlayerEliminated(100, 'pool_101')).toBe(false);
    expect(isPlayerEliminated(201, 'pool_201')).toBe(true);

    expect(canPlayerRejoin(79, 'pool_101')).toBe(true);
    expect(canPlayerRejoin(80, 'pool_101')).toBe(false);
    expect(canPlayerRejoin(174, 'pool_201')).toBe(true);
    expect(canPlayerRejoin(175, 'pool_201')).toBe(false);
    expect(computeRejoinScore(72)).toBe(73);
  });

  test('enforces Pool 61 and Pool 241 rules and toss card ranking', () => {
    expect(POOL_DROP_PENALTIES.pool_61.firstDrop).toBe(15);
    expect(POOL_DROP_PENALTIES.pool_61.middleDrop).toBe(30);
    expect(isPlayerEliminated(61, 'pool_61')).toBe(true);
    expect(canPlayerRejoin(44, 'pool_61')).toBe(true);
    expect(canPlayerRejoin(45, 'pool_61')).toBe(false);

    expect(POOL_DROP_PENALTIES.pool_241.firstDrop).toBe(25);
    expect(isPlayerEliminated(241, 'pool_241')).toBe(true);
    expect(canPlayerRejoin(214, 'pool_241')).toBe(true);

    expect(compareTossCards(makePJ(0), makeCard('spades', 'A'))).toBeGreaterThan(0);
    expect(compareTossCards(makeCard('hearts', 'A'), makeCard('spades', 'K'))).toBeGreaterThan(0);
    expect(compareTossCards(makeCard('spades', '7'), makeCard('clubs', '7'))).toBeGreaterThan(0);
  });

  test('rejects all-joker melds, duplicate card IDs, and forged hand ownership', () => {
    const jokerConfig = { wildJokerRank: '9' as StandardRank };
    expect(
      validateSequence([makePJ(0), makePJ(1), makeCard('spades', '9')], jokerConfig).isValid,
    ).toBe(false);
    expect(
      isValidSet([makePJ(0), makePJ(1), makeCard('hearts', '9')], jokerConfig),
    ).toBe(false);

    const dupCard = makeCard('spades', '4', 0);
    const dupGroups = [
      { id: 'g1', cards: [dupCard, makeCard('spades', '5'), makeCard('spades', '6')] },
      { id: 'g2', cards: [dupCard, makeCard('hearts', '5'), makeCard('hearts', '6')] },
      { id: 'g3', cards: [makeCard('clubs', 'K'), makeCard('diamonds', 'K'), makeCard('spades', 'K')] },
      { id: 'g4', cards: [makeCard('clubs', '2'), makeCard('diamonds', '2'), makeCard('hearts', '2'), makePJ(0)] },
    ];
    expect(validateHandDeclaration(dupGroups, jokerConfig).isValidDeclaration).toBe(false);

    const actualHand = [
      makeCard('clubs', '7'), makeCard('clubs', '8'), makeCard('clubs', '9'),
      makeCard('hearts', '2'), makeCard('hearts', '3'), makeCard('hearts', '4'),
      makeCard('diamonds', 'K'), makeCard('clubs', 'K'), makeCard('spades', 'K'),
      makeCard('clubs', '2'), makeCard('diamonds', '2'), makeCard('spades', '2'), makePJ(0),
    ];
    expect(verifyDeclaredCardsMatchHand(dupGroups, actualHand)).toBe(false);
  });
});
