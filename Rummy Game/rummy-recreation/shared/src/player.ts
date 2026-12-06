import type { Card } from './card';
import type { MeldGroup } from './meldValidation';

export type PlayerStatus =
  | 'waiting'
  | 'active'
  | 'dropped'
  | 'declared'
  | 'eliminated';

export interface Player {
  id: string;
  displayName: string;
  seatIndex: number;
  status: PlayerStatus;
  hand: Card[];
  groups?: MeldGroup[];
  turnsTaken: number;
  dealScore: number;
  totalScore: number;
  isMaskedBeforeToss: boolean;
  connected: boolean;
  rejoinCount: number;
}
