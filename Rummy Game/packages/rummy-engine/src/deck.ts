import { Card, Rank, Suit } from './types';

const SUITS: Exclude<Suit, 'joker'>[] = ['spades', 'hearts', 'diamonds', 'clubs'];
const RANKS: Exclude<Rank, 0>[] = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13];

export function createDeck(numDecks = 2, printedJokersPerDeck = 1): Card[] {
  const cards: Card[] = [];
  for (let d = 0; d < numDecks; d++) {
    for (const suit of SUITS) {
      for (const rank of RANKS) {
        cards.push({
          id: `${d}-${suit}-${rank}`,
          suit,
          rank,
          deckIndex: d,
        });
      }
    }
    for (let j = 0; j < printedJokersPerDeck; j++) {
      cards.push({
        id: `${d}-joker-${j}`,
        suit: 'joker',
        rank: 0,
        deckIndex: d,
      });
    }
  }
  return cards;
}

export function shuffleDeck(cards: Card[], rng: () => number = Math.random): Card[] {
  const copy = [...cards];
  for (let i = copy.length - 1; i > 0; i--) {
    const j = Math.floor(rng() * (i + 1));
    [copy[i], copy[j]] = [copy[j], copy[i]];
  }
  return copy;
}

export function isPrintedJoker(card: Card): boolean {
  return card.suit === 'joker' || card.rank === 0;
}

export function isWildJoker(card: Card, wildJokerRank: Rank | null): boolean {
  if (isPrintedJoker(card)) return true;
  if (wildJokerRank === null || wildJokerRank === 0) return false;
  return card.rank === wildJokerRank;
}

export function getCardPoints(card: Card, wildJokerRank: Rank | null): number {
  if (isWildJoker(card, wildJokerRank)) return 0;
  if (card.rank === 1 || card.rank >= 10) return 10;
  return card.rank;
}

export function selectWildJokerRank(deck: Card[]): { wildJokerCard: Card; wildJokerRank: Rank; remainingDeck: Card[] } {
  const remaining = [...deck];
  // Find first non-printed-joker card for wild joker indicator; if printed joker is drawn, Ace (1) becomes wild joker per Indian Rummy rules
  const card = remaining.pop()!;
  const wildJokerRank: Rank = isPrintedJoker(card) ? 1 : card.rank;
  return { wildJokerCard: card, wildJokerRank, remainingDeck: remaining };
}

export function dealHands(
  deck: Card[],
  playerCount: number,
  cardsPerPlayer = 13
): { hands: Card[][]; openTop: Card; closePile: Card[] } {
  const remaining = [...deck];
  const hands: Card[][] = Array.from({ length: playerCount }, () => []);
  for (let c = 0; c < cardsPerPlayer; c++) {
    for (let p = 0; p < playerCount; p++) {
      const next = remaining.pop();
      if (!next) throw new Error('Insufficient cards in deck to deal');
      hands[p].push(next);
    }
  }
  const openTop = remaining.pop();
  if (!openTop) throw new Error('Insufficient cards for open pile');
  return { hands, openTop, closePile: remaining };
}

export function formatCardLabel(card: Card): string {
  if (isPrintedJoker(card)) return 'PJ';
  const rankMap: Record<number, string> = { 1: 'A', 11: 'J', 12: 'Q', 13: 'K' };
  const r = rankMap[card.rank] ?? String(card.rank);
  const sMap: Record<string, string> = { spades: '♠', hearts: '♥', diamonds: '♦', clubs: '♣' };
  return `${r}${sMap[card.suit] ?? ''}`;
}
