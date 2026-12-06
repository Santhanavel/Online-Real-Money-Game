import { RANK_POINTS, type Card, type StandardSuit } from './card';
import { isJokerCard, type JokerConfig } from './jokerHandling';
import { validateSequence } from './sequenceValidation';

export type MeldType = 'pure_sequence' | 'impure_sequence' | 'set' | 'invalid';

export interface MeldGroup {
  id: string;
  type: MeldType;
  cards: Card[];
  isValid: boolean;
}

export interface MeldValidationResult {
  isValidDeclaration: boolean;
  hasPureSequence: boolean;
  sequenceCount: number;
  groups: MeldGroup[];
  deadwoodPoints: number;
}

export function isValidSet(
  cards: readonly Card[],
  jokerConfig: JokerConfig,
): boolean {
  if (cards.length < 3 || cards.length > 4) {
    return false;
  }

  const nonJokers = cards.filter(c => !isJokerCard(c, jokerConfig));
  if (nonJokers.length === 0) {
    return true;
  }

  const targetRank = nonJokers[0].rank;
  const seenSuits = new Set<StandardSuit>();
  for (const card of nonJokers) {
    if (card.rank !== targetRank) {
      return false;
    }
    if (card.suit === 'joker' || seenSuits.has(card.suit)) {
      return false;
    }
    seenSuits.add(card.suit);
  }
  return true;
}

export function classifyMeldGroup(
  cards: readonly Card[],
  jokerConfig: JokerConfig,
): { type: MeldType; isValid: boolean } {
  const seq = validateSequence(cards, jokerConfig);
  if (seq.isValid) {
    return {
      type: seq.isPure ? 'pure_sequence' : 'impure_sequence',
      isValid: true,
    };
  }
  if (isValidSet(cards, jokerConfig)) {
    return { type: 'set', isValid: true };
  }
  return { type: 'invalid', isValid: false };
}

function sumGroupPoints(cards: readonly Card[], jokerConfig: JokerConfig): number {
  return cards.reduce((acc, card) => {
    if (isJokerCard(card, jokerConfig)) {
      return acc;
    }
    return acc + RANK_POINTS[card.rank];
  }, 0);
}

export function validateHandDeclaration(
  rawGroups: readonly { id: string; cards: Card[] }[],
  jokerConfig: JokerConfig,
): MeldValidationResult {
  const totalCards = rawGroups.reduce((sum, g) => sum + g.cards.length, 0);
  const classified: MeldGroup[] = rawGroups.map(g => {
    const res = classifyMeldGroup(g.cards, jokerConfig);
    return {
      id: g.id,
      type: res.type,
      cards: g.cards,
      isValid: res.isValid,
    };
  });

  const pureSequences = classified.filter(g => g.type === 'pure_sequence');
  const impureSequences = classified.filter(g => g.type === 'impure_sequence');
  const sequenceCount = pureSequences.length + impureSequences.length;
  const hasPureSequence = pureSequences.length >= 1;
  const allGroupsValid = classified.every(g => g.isValid);

  const isValidDeclaration =
    totalCards === 13 &&
    hasPureSequence &&
    sequenceCount >= 2 &&
    allGroupsValid;

  if (isValidDeclaration) {
    return {
      isValidDeclaration: true,
      hasPureSequence,
      sequenceCount,
      groups: classified,
      deadwoodPoints: 0,
    };
  }

  let deadwood = 0;
  for (const group of classified) {
    if (group.type === 'pure_sequence') {
      continue;
    }
    if (hasPureSequence && group.type === 'impure_sequence') {
      continue;
    }
    if (hasPureSequence && sequenceCount >= 2 && group.type === 'set') {
      continue;
    }
    deadwood += sumGroupPoints(group.cards, jokerConfig);
  }

  return {
    isValidDeclaration: false,
    hasPureSequence,
    sequenceCount,
    groups: classified,
    deadwoodPoints: Math.min(80, deadwood),
  };
}

export function validateHandMeldsPlaceholder(groups: MeldGroup[]): MeldValidationResult {
  return validateHandDeclaration(groups, { wildJokerRank: null });
}
