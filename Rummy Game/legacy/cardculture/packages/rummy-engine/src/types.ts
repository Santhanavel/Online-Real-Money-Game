export type Suit = 'spades' | 'hearts' | 'diamonds' | 'clubs' | 'joker';

export type Rank = 0 | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 | 9 | 10 | 11 | 12 | 13;

export interface Card {
  id: string;
  suit: Suit;
  rank: Rank;
  deckIndex: number;
}

export enum MeldType {
  PURE_SEQUENCE = 0,
  IMPURE_SEQUENCE = 1,
  SET = 2,
  INVALID = 3,
}

export enum VariantType {
  POINTS = 100,
  POOL_101 = 200,
  POOL_201 = 201,
  POOL_61 = 202,
  DEALS = 300,
}

export enum ServerTableState {
  NEW = 1,
  READY = 2,
  TIMER = 3,
  RUNNING = 4,
  DEAL = 5,
  PICK = 6,
  DISCARD = 7,
  FINISH = 8,
  DECLARE = 9,
  SETTLEMENT = 10,
  COMPLETED = 11,
}

export enum TurnPhase {
  PICK = 1,
  DISCARD = 2,
}

export enum PlayerStatus {
  PLAYING = 'playing',
  DROPPED = 'Dropped',
  WAITING = 'Waiting',
  WON = 'Won',
  LOST = 'Lost',
  ELIMINATED = 'eliminated',
  INVALID = 'Invalid',
  FINISH = 'FINISH',
}

export interface MeldGroup {
  id: string;
  cards: Card[];
  type: MeldType;
  points: number;
}

export interface EvaluatedHand {
  groups: MeldGroup[];
  isValidDeclaration: boolean;
  totalPoints: number;
  pureSequenceCount: number;
  sequenceCount: number;
  reason?: string;
}

export interface VariantRulesConfig {
  variantType: VariantType;
  cardsPerPlayer: number;
  maxScore: number;
  firstDropScore: number;
  middleDropScore: number;
  poolTarget?: number;
  dealCount?: number;
  pointValue: number;
}
