export type Suit = 'spades' | 'hearts' | 'diamonds' | 'clubs' | 'joker';

export type StandardSuit = Exclude<Suit, 'joker'>;

export type Rank =
  | 'A'
  | '2'
  | '3'
  | '4'
  | '5'
  | '6'
  | '7'
  | '8'
  | '9'
  | '10'
  | 'J'
  | 'Q'
  | 'K'
  | 'PJ';

export type StandardRank = Exclude<Rank, 'PJ'>;

export const STANDARD_SUITS: readonly StandardSuit[] = [
  'spades',
  'hearts',
  'diamonds',
  'clubs',
];

export const STANDARD_RANKS: readonly StandardRank[] = [
  'A',
  '2',
  '3',
  '4',
  '5',
  '6',
  '7',
  '8',
  '9',
  '10',
  'J',
  'Q',
  'K',
];

export const RANK_LOW_ACE_VALUE: Record<StandardRank, number> = {
  A: 1,
  '2': 2,
  '3': 3,
  '4': 4,
  '5': 5,
  '6': 6,
  '7': 7,
  '8': 8,
  '9': 9,
  '10': 10,
  J: 11,
  Q: 12,
  K: 13,
};

export const RANK_HIGH_ACE_VALUE: Record<Rank, number> = {
  '2': 2,
  '3': 3,
  '4': 4,
  '5': 5,
  '6': 6,
  '7': 7,
  '8': 8,
  '9': 9,
  '10': 10,
  J: 11,
  Q: 12,
  K: 13,
  A: 14,
  PJ: 15,
};

const SUIT_TIE_BREAKER: Record<Suit, number> = {
  clubs: 1,
  diamonds: 2,
  hearts: 3,
  spades: 4,
  joker: 5,
};

/**
 * Compare two cards for toss priority (PJ > A > K > ... > 2, with suit tie-breaker).
 * Returns > 0 if `a` beats `b`, < 0 if `b` beats `a`.
 */
export function compareTossCards(a: Card, b: Card): number {
  const rankDiff = RANK_HIGH_ACE_VALUE[a.rank] - RANK_HIGH_ACE_VALUE[b.rank];
  if (rankDiff !== 0) {
    return rankDiff;
  }
  return SUIT_TIE_BREAKER[a.suit] - SUIT_TIE_BREAKER[b.suit];
}

export const RANK_POINTS: Record<Rank, number> = {
  A: 10,
  '2': 2,
  '3': 3,
  '4': 4,
  '5': 5,
  '6': 6,
  '7': 7,
  '8': 8,
  '9': 9,
  '10': 10,
  J: 10,
  Q: 10,
  K: 10,
  PJ: 0,
};

export interface Card {
  id: string;
  suit: Suit;
  rank: Rank;
  deckIndex: 0 | 1;
  isPrintedJoker: boolean;
}

export function createDoubleDeck(): Card[] {
  const cards: Card[] = [];
  for (const deckIndex of [0, 1] as const) {
    for (const suit of STANDARD_SUITS) {
      for (const rank of STANDARD_RANKS) {
        cards.push({
          id: `${deckIndex}-${suit}-${rank}`,
          suit,
          rank,
          deckIndex,
          isPrintedJoker: false,
        });
      }
    }
    cards.push({
      id: `${deckIndex}-joker-PJ`,
      suit: 'joker',
      rank: 'PJ',
      deckIndex,
      isPrintedJoker: true,
    });
  }
  return cards;
}

export function shuffleCards(
  cards: readonly Card[],
  randomInt: (maxExclusive: number) => number = max => Math.floor(Math.random() * max),
): Card[] {
  const copy = [...cards];
  for (let i = copy.length - 1; i > 0; i--) {
    const j = randomInt(i + 1);
    const tmp = copy[i];
    copy[i] = copy[j];
    copy[j] = tmp;
  }
  return copy;
}
