import { RANK_LOW_ACE_VALUE, type Card, type StandardRank } from './card';
import { isJokerCard, type JokerConfig } from './jokerHandling';

export interface SequenceValidationResult {
  isValid: boolean;
  isPure: boolean;
}

function canFormConsecutive(
  values: number[],
  jokerCount: number,
  minValue = 1,
  maxValue = 14,
): boolean {
  if (values.length === 0) {
    return jokerCount >= 3;
  }
  const sorted = [...values].sort((a, b) => a - b);
  for (let i = 1; i < sorted.length; i++) {
    if (sorted[i] === sorted[i - 1]) {
      return false;
    }
  }
  let neededGaps = 0;
  for (let i = 1; i < sorted.length; i++) {
    neededGaps += sorted[i] - sorted[i - 1] - 1;
  }
  if (neededGaps > jokerCount) {
    return false;
  }
  const remainingJokers = jokerCount - neededGaps;
  const span = sorted[sorted.length - 1] - sorted[0] + 1 + remainingJokers;
  if (span < 3) {
    return false;
  }
  const roomBelow = sorted[0] - minValue;
  const roomAbove = maxValue - sorted[sorted.length - 1];
  return remainingJokers <= roomBelow + roomAbove;
}

export function isPureSequence(cards: readonly Card[]): boolean {
  if (cards.length < 3) {
    return false;
  }
  if (cards.some(c => c.isPrintedJoker || c.suit === 'joker')) {
    return false;
  }
  const firstSuit = cards[0].suit;
  if (!cards.every(c => c.suit === firstSuit)) {
    return false;
  }

  const lowValues = cards.map(c => RANK_LOW_ACE_VALUE[c.rank as StandardRank]);
  if (canFormConsecutive(lowValues, 0, 1, 13)) {
    return true;
  }

  // Support Q-K-A wrap
  const highAceValues = cards.map(c =>
    c.rank === 'A' ? 14 : RANK_LOW_ACE_VALUE[c.rank as StandardRank],
  );
  return canFormConsecutive(highAceValues, 0, 2, 14);
}

export function validateSequence(
  cards: readonly Card[],
  jokerConfig: JokerConfig,
): SequenceValidationResult {
  if (cards.length < 3) {
    return { isValid: false, isPure: false };
  }

  // A wild joker used in its natural suit/rank position can still form a pure sequence
  if (isPureSequence(cards)) {
    return { isValid: true, isPure: true };
  }

  const nonJokers: Card[] = [];
  let jokerCount = 0;
  for (const card of cards) {
    if (isJokerCard(card, jokerConfig)) {
      jokerCount++;
    } else {
      nonJokers.push(card);
    }
  }

  if (nonJokers.length === 0) {
    return { isValid: true, isPure: false };
  }

  const suit = nonJokers[0].suit;
  if (!nonJokers.every(c => c.suit === suit)) {
    return { isValid: false, isPure: false };
  }

  const lowValues = nonJokers.map(c => RANK_LOW_ACE_VALUE[c.rank as StandardRank]);
  if (canFormConsecutive(lowValues, jokerCount, 1, 13)) {
    return { isValid: true, isPure: false };
  }

  const highAceValues = nonJokers.map(c =>
    c.rank === 'A' ? 14 : RANK_LOW_ACE_VALUE[c.rank as StandardRank],
  );
  if (canFormConsecutive(highAceValues, jokerCount, 2, 14)) {
    return { isValid: true, isPure: false };
  }

  return { isValid: false, isPure: false };
}

export function validateSequencePlaceholder(
  cards: Card[],
  jokerConfig: JokerConfig = { wildJokerRank: null },
): SequenceValidationResult {
  return validateSequence(cards, jokerConfig);
}
