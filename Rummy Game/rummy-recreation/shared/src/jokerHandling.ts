import type { Card, StandardRank } from './card';

export interface JokerConfig {
  wildJokerRank: StandardRank | null;
}

export function isJokerCard(card: Card, config: JokerConfig): boolean {
  if (card.isPrintedJoker) {
    return true;
  }
  return config.wildJokerRank !== null && card.rank === config.wildJokerRank;
}

/**
 * If the cut card is a Printed Joker, Aces of all suits act as Wild Jokers.
 */
export function resolveWildJokerRank(cutCard: Card): StandardRank {
  if (cutCard.isPrintedJoker || cutCard.rank === 'PJ') {
    return 'A';
  }
  return cutCard.rank;
}
