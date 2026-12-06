import { VariantRulesConfig, VariantType } from './types';

export function getVariantDefaults(variantType: VariantType, cardsPerPlayer = 13): VariantRulesConfig {
  switch (variantType) {
    case VariantType.POOL_61:
      return {
        variantType,
        cardsPerPlayer,
        maxScore: 61,
        firstDropScore: 15,
        middleDropScore: 30,
        poolTarget: 61,
        pointValue: 1,
      };
    case VariantType.POOL_101:
      return {
        variantType,
        cardsPerPlayer,
        maxScore: 80,
        firstDropScore: 20,
        middleDropScore: 40,
        poolTarget: 101,
        pointValue: 1,
      };
    case VariantType.POOL_201:
      return {
        variantType,
        cardsPerPlayer,
        maxScore: 80,
        firstDropScore: 25,
        middleDropScore: 50,
        poolTarget: 201,
        pointValue: 1,
      };
    case VariantType.DEALS:
      return {
        variantType,
        cardsPerPlayer,
        maxScore: 80,
        firstDropScore: 20,
        middleDropScore: 40,
        dealCount: 2,
        pointValue: 1,
      };
    case VariantType.POINTS:
    default:
      return {
        variantType: VariantType.POINTS,
        cardsPerPlayer,
        maxScore: cardsPerPlayer === 10 ? 60 : 80,
        firstDropScore: 20,
        middleDropScore: 40,
        pointValue: 1,
      };
  }
}

export function calculateDropPenalty(turnCount: number, config: VariantRulesConfig): number {
  return turnCount === 0 ? config.firstDropScore : config.middleDropScore;
}

export function calculatePointsWinnings(loserScores: number[], pointValue: number): number {
  const totalLoserPoints = loserScores.reduce((sum, s) => sum + s, 0);
  return Math.round(totalLoserPoints * pointValue);
}
