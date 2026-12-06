export type TurnPhase = 'draw' | 'discard' | 'declare_pending' | 'ended';

export interface TurnState {
  activePlayerId: string | null;
  phase: TurnPhase;
  primaryTimerSeconds: number;
  extraTimerSeconds: number;
  turnStartedAt: number;
}

export function createInitialTurnState(): TurnState {
  return {
    activePlayerId: null,
    phase: 'draw',
    primaryTimerSeconds: 24,
    extraTimerSeconds: 45,
    turnStartedAt: 0,
  };
}
