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
}

export interface TossResult {
  winnerPlayerId: string;
  drawnCards: Record<string, Card>;
}

export interface GameState {
  config: TableConfig;
  dealNumber: number;
  phase:
    | 'waiting_room'
    | 'toss'
    | 'dealing'
    | 'in_progress'
    | 'scoreboard'
    | 'completed'
    | 'cancelled';
  players: Player[];
  deck: DeckState;
  jokerConfig: JokerConfig;
  turn: TurnState;
  toss?: TossResult;
  prizePool: number;
  winnerId?: string;
}
