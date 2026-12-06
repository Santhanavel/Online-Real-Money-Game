import { getCardPoints, isPrintedJoker, isWildJoker } from './deck';
import { Card, EvaluatedHand, MeldGroup, MeldType, Rank } from './types';

function checkConsecutiveNatural(ranks: number[]): boolean {
  if (ranks.length < 3) return false;
  const sorted = [...ranks].sort((a, b) => a - b);
  // Check duplicates
  for (let i = 1; i < sorted.length; i++) {
    if (sorted[i] === sorted[i - 1]) return false;
  }
  // Standard Ace-low (1,2,3...)
  let lowOk = true;
  for (let i = 1; i < sorted.length; i++) {
    if (sorted[i] !== sorted[i - 1] + 1) {
      lowOk = false;
      break;
    }
  }
  if (lowOk) return true;

  // Ace-high (Q=12, K=13, A=14)
  if (sorted.includes(1)) {
    const highSorted = sorted.map((r) => (r === 1 ? 14 : r)).sort((a, b) => a - b);
    for (let i = 1; i < highSorted.length; i++) {
      if (highSorted[i] !== highSorted[i - 1] + 1) return false;
    }
    return true;
  }
  return false;
}

export function isPureSequence(cards: Card[]): boolean {
  if (cards.length < 3) return false;
  if (cards.some(isPrintedJoker)) return false;
  const suit = cards[0].suit;
  if (!cards.every((c) => c.suit === suit)) return false;
  return checkConsecutiveNatural(cards.map((c) => c.rank));
}

export function isImpureSequence(cards: Card[], wildJokerRank: Rank | null): boolean {
  if (cards.length < 3) return false;
  const naturals = cards.filter((c) => !isWildJoker(c, wildJokerRank));
  const jokerCount = cards.length - naturals.length;
  if (jokerCount === 0) return false; // pure sequences are handled by isPureSequence
  if (naturals.length === 0) return false;

  const suit = naturals[0].suit;
  if (!naturals.every((c) => c.suit === suit)) return false;

  const tryFit = (ranks: number[]): boolean => {
    const sorted = [...ranks].sort((a, b) => a - b);
    for (let i = 1; i < sorted.length; i++) {
      if (sorted[i] === sorted[i - 1]) return false;
    }
    const spanNeeded = sorted[sorted.length - 1] - sorted[0] + 1 - sorted.length;
    return spanNeeded <= jokerCount;
  };

  if (tryFit(naturals.map((c) => c.rank))) return true;
  if (naturals.some((c) => c.rank === 1)) {
    return tryFit(naturals.map((c) => (c.rank === 1 ? 14 : c.rank)));
  }
  return false;
}

export function isValidSet(cards: Card[], wildJokerRank: Rank | null): boolean {
  if (cards.length < 3 || cards.length > 4) return false;
  const naturals = cards.filter((c) => !isWildJoker(c, wildJokerRank));
  if (naturals.length === 0) return false;
  const targetRank = naturals[0].rank;
  if (!naturals.every((c) => c.rank === targetRank)) return false;
  const suits = new Set(naturals.map((c) => c.suit));
  return suits.size === naturals.length;
}

export function classifyMeld(cards: Card[], wildJokerRank: Rank | null): MeldType {
  if (isPureSequence(cards)) return MeldType.PURE_SEQUENCE;
  if (isImpureSequence(cards, wildJokerRank)) return MeldType.IMPURE_SEQUENCE;
  if (isValidSet(cards, wildJokerRank)) return MeldType.SET;
  return MeldType.INVALID;
}

export function evaluateHand(
  rawGroups: { id: string; cards: Card[] }[],
  wildJokerRank: Rank | null,
  expectedCardCount = 13,
  maxScore = 80
): EvaluatedHand {
  const groups: MeldGroup[] = rawGroups
    .filter((g) => g.cards.length > 0)
    .map((g) => {
      const type = classifyMeld(g.cards, wildJokerRank);
      const rawPoints = g.cards.reduce((sum, c) => sum + getCardPoints(c, wildJokerRank), 0);
      return { id: g.id, cards: g.cards, type, points: rawPoints };
    });

  const totalCards = groups.reduce((s, g) => s + g.cards.length, 0);
  const pureSequenceCount = groups.filter((g) => g.type === MeldType.PURE_SEQUENCE).length;
  const impureSequenceCount = groups.filter((g) => g.type === MeldType.IMPURE_SEQUENCE).length;
  const sequenceCount = pureSequenceCount + impureSequenceCount;
  const invalidCount = groups.filter((g) => g.type === MeldType.INVALID).length;

  let totalPoints = 0;
  if (pureSequenceCount === 0) {
    // No pure sequence -> all groups count
    totalPoints = groups.reduce((s, g) => s + g.points, 0);
  } else if (sequenceCount < 2) {
    // Only 1 pure sequence, missing 2nd sequence -> pure sequences are 0, rest count
    totalPoints = groups
      .filter((g) => g.type !== MeldType.PURE_SEQUENCE)
      .reduce((s, g) => s + g.points, 0);
  } else {
    // >= 1 pure sequence and >= 2 sequences -> only INVALID groups count
    totalPoints = groups
      .filter((g) => g.type === MeldType.INVALID)
      .reduce((s, g) => s + g.points, 0);
  }

  totalPoints = Math.min(maxScore, totalPoints);

  let reason: string | undefined;
  if (totalCards !== expectedCardCount) {
    reason = `Expected ${expectedCardCount} cards, got ${totalCards}`;
  } else if (pureSequenceCount < 1) {
    reason = 'At least 1 Pure Sequence is required';
  } else if (sequenceCount < 2) {
    reason = 'At least 2 Sequences (including 1 Pure) are required';
  } else if (invalidCount > 0) {
    reason = 'All cards must be part of valid sequences or sets';
  }

  return {
    groups,
    isValidDeclaration: !reason,
    totalPoints,
    pureSequenceCount,
    sequenceCount,
    reason,
  };
}

export function sortHandBySuit(cards: Card[]): Card[] {
  const suitOrder: Record<string, number> = {
    spades: 0,
    hearts: 1,
    clubs: 2,
    diamonds: 3,
    joker: 4,
  };
  return [...cards].sort((a, b) => {
    if (suitOrder[a.suit] !== suitOrder[b.suit]) {
      return suitOrder[a.suit] - suitOrder[b.suit];
    }
    return a.rank - b.rank;
  });
}

export function autoGroupHand(cards: Card[], wildJokerRank: Rank | null): { id: string; cards: Card[] }[] {
  const sorted = sortHandBySuit(cards);
  const bySuit: Record<string, Card[]> = {};
  for (const c of sorted) {
    const key = isWildJoker(c, wildJokerRank) ? 'jokers' : c.suit;
    if (!bySuit[key]) bySuit[key] = [];
    bySuit[key].push(c);
  }
  const order = ['spades', 'hearts', 'clubs', 'diamonds', 'jokers'];
  return order
    .filter((k) => bySuit[k] && bySuit[k].length > 0)
    .map((k, idx) => ({ id: `group-${idx}-${k}`, cards: bySuit[k] }));
}
