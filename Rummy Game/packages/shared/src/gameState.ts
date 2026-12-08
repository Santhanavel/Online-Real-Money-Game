import type { Card } from './card';
import type { DeckState } from './deck';
import type { JokerConfig } from './jokerHandling';
import type { Player } from './player';
import type { PoolMode } from './scoring';
import type { TurnState } from './turnManagement';

export type GameMode = PoolMode;

export interface TableConfig {
  tableId: string;
  mode: GameMode;
  maxPlayers: 2 | 6;
  entryFee: number;
  platformFeeBps: number;
  isPrivate: boolean;
  inviteCode?: string;
  waitingTimeoutSeconds: number;
  /** Private table created through Play with Friends: host may invite. */
  isFriendTable?: boolean;
  hostUserId?: string;
}

export interface TossResult {
  winnerPlayerId: string;
  drawnCards: Record<string, Card>;
  /** Player ids in seat order before re-seating by toss (join order). */
  seatOrderBefore?: string[];
}

export interface GameState {
  config: TableConfig;
  dealNumber: number;
  phase:
    | 'waiting_room'
    | 'toss'
    | 'dealing'
    | 'in_progress'
    | 'declaring'
    | 'scoreboard'
    | 'completed'
    | 'cancelled';
  players: Player[];
  deck: DeckState;
  jokerConfig: JokerConfig;
  turn: TurnState;
  toss?: TossResult;
  /** Set while the other players arrange and submit after a valid declaration. */
  declaration?: { declarerId: string; deadlineAt: number; submittedIds: string[] };
  prizePool: number;
  winnerId?: string;
}
