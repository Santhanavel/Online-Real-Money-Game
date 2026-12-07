import type { LocalMatchState } from './localBotRummy';

export interface SeatCoord {
  x: number; // percentage (0..100) along table width
  y: number;
}

/**
 * Exact REA top-rim opponent coordinates from module_1614.js (PLAYER_COORDINATES),
 * keyed by the number of seated non-self opponents (1..5).
 */
export const PLAYER_COORDINATES: Record<number, SeatCoord[]> = {
  1: [{ x: 50, y: 0 }],
  2: [
    { x: 25, y: 0 },
    { x: 75, y: 0 },
  ],
  3: [
    { x: 20, y: 0 },
    { x: 50, y: 0 },
    { x: 80, y: 0 },
  ],
  4: [
    { x: 15, y: 26 },
    { x: 35, y: 0 },
    { x: 65, y: 0 },
    { x: 85, y: 26 },
  ],
  5: [
    { x: 15, y: 26 },
    { x: 30, y: 0 },
    { x: 50, y: 0 },
    { x: 70, y: 0 },
    { x: 85, y: 26 },
  ],
};

export interface TableSeatInfo {
  id: string;
  name: string;
  isSelf: boolean;
  seatPosition: number;
  gameScore: number;
  dropped: boolean;
  eliminated: boolean;
  isActiveTurn: boolean;
  xPercent: number;
  yPercent: number;
}

/**
 * Ports REA's separateMeAndRestPlayers (module_1660.js):
 * Anchors `myId` at bottom-center (seat 0) and orders remaining seats
 * anti-clockwise starting from the player immediately after `myId`.
 */
export function separateMeAndRestPlayers<T extends { id: string; seatPosition?: number }>(
  playerList: T[],
  myId: string,
): [T | undefined, T[]] {
  const ordered = [...playerList].sort(
    (a, b) => (a.seatPosition ?? 0) - (b.seatPosition ?? 0),
  );
  const beforeMe: T[] = [];
  const afterMe: T[] = [];
  let me: T | undefined;
  let foundMe = false;

  for (const seat of ordered) {
    if (seat.id === myId) {
      me = seat;
      foundMe = true;
    } else if (foundMe) {
      afterMe.push(seat);
    } else {
      beforeMe.push(seat);
    }
  }

  // Clockwise from bottom-center: players immediately following `me` sit left-to-right
  const rest = [...afterMe, ...beforeMe];
  if (!me && rest.length > 0) {
    me = rest.shift();
  }
  return [me, rest];
}

export function getRestPlayersWithCoordinates<T extends { id: string }>(
  restPlayers: T[],
): Array<T & { xPercent: number; yPercent: number }> {
  const count = Math.max(1, Math.min(5, restPlayers.length));
  const coords = PLAYER_COORDINATES[count] ?? PLAYER_COORDINATES[1];
  return restPlayers.map((p, idx) => {
    // Anti-clockwise from bottom-center: first opponent sits on the right (85%) -> top -> left (15%)
    const coord = coords[count - 1 - idx] ?? coords[0] ?? { x: 50, y: 0 };
    return {
      ...p,
      xPercent: coord.x,
      yPercent: coord.y,
    };
  });
}

export function getTableSeatLayout(
  match: LocalMatchState,
  options: { includeEliminated?: boolean; playerLimit?: number } = {},
): {
  me: TableSeatInfo;
  rest: TableSeatInfo[];
} {
  const { includeEliminated = false, playerLimit } = options;
  const opps =
    match.opponents && match.opponents.length > 0
      ? match.opponents
      : [
          {
            id: 'bot',
            name: 'RummyBot',
            hand: match.botHand,
            gameScore: match.botGameScore,
            dropped: false,
            eliminated: playerLimit != null ? match.botGameScore >= playerLimit : false,
          },
        ];

  const playerEliminated =
    playerLimit != null ? match.playerGameScore >= playerLimit : false;
  const playerDropped =
    match.phase === 'ended' && match.lastDealResult?.reason === 'drop';

  const allSeats: Omit<TableSeatInfo, 'xPercent' | 'yPercent'>[] = [
    {
      id: 'player',
      name: 'You',
      isSelf: true,
      seatPosition: 1,
      gameScore: match.playerGameScore,
      dropped: playerDropped,
      eliminated: playerEliminated,
      isActiveTurn: match.turn === 'player' && match.phase !== 'ended',
    },
    ...opps
      .filter(o => includeEliminated || !o.eliminated)
      .map((o, idx) => ({
        id: o.id,
        name: o.name,
        isSelf: false,
        seatPosition: idx + 2,
        gameScore: o.gameScore,
        dropped: o.dropped,
        eliminated: o.eliminated,
        isActiveTurn: match.turn === o.id && match.phase !== 'ended',
      })),
  ];

  const [meRaw, restRaw] = separateMeAndRestPlayers(allSeats, 'player');
  const restWithCoords = getRestPlayersWithCoordinates(restRaw);

  const me: TableSeatInfo = meRaw
    ? { ...meRaw, xPercent: 50, yPercent: 100 }
    : {
        id: 'player',
        name: 'You',
        isSelf: true,
        seatPosition: 1,
        gameScore: match.playerGameScore,
        dropped: playerDropped,
        eliminated: playerEliminated,
        isActiveTurn: false,
        xPercent: 50,
        yPercent: 100,
      };

  return {
    me,
    rest: restWithCoords,
  };
}
