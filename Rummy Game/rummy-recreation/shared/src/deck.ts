import type { Card } from './card';

export interface DeckState {
  closedPile: Card[];
  openPile: Card[];
  wildJokerCard: Card | null;
}

export function createEmptyDeckState(): DeckState {
  return {
    closedPile: [],
    openPile: [],
    wildJokerCard: null,
  };
}
