import { RANK_POINTS, type Card } from './card';
import { isJokerCard, type JokerConfig } from './jokerHandling';
import { validateHandDeclaration } from './meldValidation';

export type PoolMode = 'pool_101' | 'pool_201';

export const POOL_SCORE_LIMITS: Record<PoolMode, number> = {
  pool_101: 101,
  pool_201: 201,
};

export const POOL_DROP_PENALTIES: Record<
  PoolMode,
  { firstDrop: number; middleDrop: number; fullCount: number; maxRejoinScore: number }
> = {
  pool_101: {
    firstDrop: 20,
    middleDrop: 40,
    fullCount: 80,
    maxRejoinScore: 79,
  },
  pool_201: {
    firstDrop: 25,
    middleDrop: 50,
    fullCount: 80,
    maxRejoinScore: 174,
  },
};

export interface ScoreCalculationResult {
  points: number;
}

export function calculateHandPoints(
  groups: readonly { id: string; cards: Card[] }[],
  jokerConfig: JokerConfig,
): ScoreCalculationResult {
  const result = validateHandDeclaration(groups, jokerConfig);
  return { points: result.deadwoodPoints };
}

export function calculateDeadwoodRaw(
  cards: readonly Card[],
  jokerConfig: JokerConfig,
): number {
  const sum = cards.reduce(
    (acc, card) => (isJokerCard(card, jokerConfig) ? acc : acc + RANK_POINTS[card.rank]),
    0,
  );
  return Math.min(80, sum);
}

export function isPlayerEliminated(totalScore: number, mode: PoolMode): boolean {
  return totalScore >= POOL_SCORE_LIMITS[mode];
}

export function canPlayerRejoin(
  highestActiveScore: number,
  mode: PoolMode,
): boolean {
  return highestActiveScore <= POOL_DROP_PENALTIES[mode].maxRejoinScore;
}

export function computeRejoinScore(highestActiveScore: number): number {
  return highestActiveScore + 1;
}

export function calculateScorePlaceholder(cards: Card[]): ScoreCalculationResult {
  return {
    points: calculateDeadwoodRaw(cards, { wildJokerRank: null }),
  };
}
