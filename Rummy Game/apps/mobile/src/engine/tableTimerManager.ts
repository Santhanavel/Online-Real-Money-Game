import {
  calculateHandPoints,
  getNextActiveTurn,
  getPoolConfig,
  performBotTurn,
  type DealPlayerRow,
  type DealResult,
  type LocalMatchState,
} from './localBotRummy';

export const NORMAL_TURN_MS = 24_000;
export const EXTRA_TURN_MS = 45_000;
export const BOT_TURN_MIN_MS = 5_000;
export const BOT_TURN_MAX_MS = 10_000;

export function getBotTurnDurationMs(): number {
  return BOT_TURN_MIN_MS + Math.floor(Math.random() * (BOT_TURN_MAX_MS - BOT_TURN_MIN_MS + 1));
}

export function createTurnTimerPatch(
  turn: string,
  turnId: number,
  now: number,
  options: { isExtraTime?: boolean; durationMs?: number } = {},
): Pick<
  LocalMatchState,
  'turnId' | 'turnStartedAt' | 'turnExpiryAt' | 'turnDurationMs' | 'isExtraTime'
> {
  const isExtraTime = Boolean(options.isExtraTime);
  const durationMs =
    options.durationMs ??
    (isExtraTime
      ? EXTRA_TURN_MS
      : turn === 'player'
        ? NORMAL_TURN_MS
        : getBotTurnDurationMs());
  return {
    turnId,
    turnStartedAt: now,
    turnExpiryAt: now + durationMs,
    turnDurationMs: durationMs,
    isExtraTime,
  };
}

export function getRemainingSecondsFromExpiry(
  turnExpiryAt: number | undefined,
  now = Date.now(),
  fallbackSeconds = 25,
): number {
  if (!turnExpiryAt || !Number.isFinite(turnExpiryAt)) return fallbackSeconds;
  return Math.max(0, Math.ceil((turnExpiryAt - now) / 1000));
}

function buildAutoDropDealResult(state: LocalMatchState): LocalMatchState {
  const cfg = getPoolConfig(state.mode);
  const isFirstMove = !state.hasPlayerDrawnThisDeal && state.turnCount === 0;
  const dropPenalty = isFirstMove ? cfg.firstDrop : cfg.middleDrop;

  let playerHand = [...state.playerHand];
  let openDeck = [...state.openDeck];
  if (playerHand.length > 13) {
    const idx = state.drawnCardId
      ? playerHand.findIndex(c => c.id === state.drawnCardId)
      : playerHand.length - 1;
    const retIdx = idx >= 0 ? idx : playerHand.length - 1;
    const [returned] = playerHand.splice(retIdx, 1);
    if (returned) openDeck = [...openDeck, returned];
  }

  const newPlayerGameScore = state.playerGameScore + dropPenalty;
  const opps = state.opponents ?? [
    {
      id: 'bot',
      name: 'RummyBot',
      hand: state.botHand,
      gameScore: state.botGameScore,
      dropped: false,
      eliminated: false,
    },
  ];
  const activeOpps = opps.filter(o => !o.dropped && !o.eliminated);
  const winnerOpp = activeOpps[0] ?? opps[0];
  const playerRows: DealPlayerRow[] = [
    {
      id: 'player',
      name: 'You',
      isSelf: true,
      rank: 2,
      isWinner: false,
      isDropped: true,
      isEliminated: newPlayerGameScore >= cfg.limit,
      declareStatus: 'none',
      cards: playerHand,
      dealScore: dropPenalty,
      gameScore: newPlayerGameScore,
    },
    ...opps.map((o, idx) => {
      const isWinner = o.id === winnerOpp?.id;
      const dealPts = isWinner ? 0 : calculateHandPoints(o.hand, state.wildRank);
      const nextScore = o.gameScore + dealPts;
      return {
        id: o.id,
        name: o.name,
        isSelf: false,
        rank: isWinner ? 1 : idx + 2,
        isWinner,
        isDropped: o.dropped,
        isEliminated: o.eliminated || nextScore >= cfg.limit,
        declareStatus: (isWinner ? 'valid' : 'none') as 'valid' | 'none',
        cards: o.hand,
        dealScore: dealPts,
        gameScore: nextScore,
      };
    }),
  ];

  const updatedOpps = opps.map(o => {
    const row = playerRows.find(r => r.id === o.id);
    const nextScore = row?.gameScore ?? o.gameScore;
    return {
      ...o,
      gameScore: nextScore,
      eliminated: o.eliminated || nextScore >= cfg.limit,
    };
  });

  const dealResult: DealResult = {
    dealId: `deal_${state.dealNumber}`,
    dealNumber: state.dealNumber,
    mode: state.mode,
    wildRank: state.wildRank,
    winner: 'bot',
    winnerName: winnerOpp?.name ?? 'RummyBot',
    reason: 'drop',
    playerDealScore: dropPenalty,
    botDealScore: 0,
    playerGameScore: newPlayerGameScore,
    botGameScore: updatedOpps[0]?.gameScore ?? state.botGameScore,
    playerCards: playerHand,
    botCards: winnerOpp?.hand ?? state.botHand,
    playerRows,
  };

  return {
    ...state,
    phase: 'ended',
    playerHand,
    openDeck,
    drawnCardId: null,
    playerGameScore: newPlayerGameScore,
    botGameScore: updatedOpps[0]?.gameScore ?? state.botGameScore,
    opponents: updatedOpps,
    lastActionText: `Auto-dropped (+${dropPenalty} pts).`,
    lastDealResult: dealResult,
    dealHistory: [...state.dealHistory, dealResult],
  };
}

/**
 * Deterministic, idempotent timer reconciliation for both active and background tables.
 * Processes elapsed expiries keyed by `(tableId, dealNumber, turnId, isExtraTime)`.
 */
export function reconcileTableAt(
  tableId: string,
  state: LocalMatchState,
  now: number,
  dropAfterMoves: number,
  maxSteps = 12,
): LocalMatchState {
  if (state.phase === 'ended' || state.phase === 'bot_declared') {
    return state;
  }

  let cur: LocalMatchState = state;
  if (!cur.turnExpiryAt || !Number.isFinite(cur.turnExpiryAt)) {
    const timerPatch = createTurnTimerPatch(cur.turn, cur.turnId ?? 1, now);
    return {
      ...cur,
      ...timerPatch,
      missedMoves: cur.missedMoves ?? 0,
      drawnCardId: cur.drawnCardId ?? null,
    };
  }

  let steps = 0;
  while (
    steps < maxSteps &&
    (cur.phase === 'draw' || cur.phase === 'discard') &&
    now >= (cur.turnExpiryAt ?? now + 1)
  ) {
    steps += 1;
    const turnId = cur.turnId ?? 1;
    const turnKey = `${tableId}:${cur.dealNumber}:${turnId}:${cur.isExtraTime ? 'grace' : 'normal'}`;
    if (cur.lastProcessedTurnKey === turnKey) {
      break;
    }

    const expiryAt = cur.turnExpiryAt ?? now;

    if (cur.turn === 'player') {
      const missed = cur.missedMoves ?? 0;
      if (!cur.isExtraTime) {
        if (missed >= 1) {
          cur = {
            ...buildAutoDropDealResult(cur),
            lastProcessedTurnKey: turnKey,
          };
          break;
        }
        cur = {
          ...cur,
          ...createTurnTimerPatch('player', turnId, expiryAt, {
            isExtraTime: true,
            durationMs: EXTRA_TURN_MS,
          }),
          lastProcessedTurnKey: turnKey,
          lastActionText: 'Extra time (45s)! Complete your move.',
        };
        continue;
      }

      // Grace time expired -> increment missedMoves
      const nextMissed = missed + 1;
      if (nextMissed >= dropAfterMoves) {
        cur = {
          ...buildAutoDropDealResult({ ...cur, missedMoves: nextMissed }),
          lastProcessedTurnKey: turnKey,
        };
        break;
      }

      // Auto-skip turn, returning drawn card to openDeck if player already drew
      let playerHand = [...cur.playerHand];
      let openDeck = [...cur.openDeck];
      if (cur.phase === 'discard' || playerHand.length > 13) {
        const idx = cur.drawnCardId
          ? playerHand.findIndex(c => c.id === cur.drawnCardId)
          : playerHand.length - 1;
        const retIdx = idx >= 0 ? idx : playerHand.length - 1;
        const [returned] = playerHand.splice(retIdx, 1);
        if (returned) openDeck = [...openDeck, returned];
      }

      const nextTurn = getNextActiveTurn('player', cur.opponents);
      const nextTurnId = turnId + 1;
      cur = {
        ...cur,
        playerHand,
        openDeck,
        drawnCardId: null,
        turn: nextTurn,
        phase: 'draw',
        missedMoves: nextMissed,
        turnCount: cur.turnCount + 1,
        lastProcessedTurnKey: turnKey,
        lastActionText: `Turn timed out (${nextMissed}/${dropAfterMoves} missed).`,
        ...createTurnTimerPatch(nextTurn, nextTurnId, expiryAt),
      };
      continue;
    }

    // Bot turn expired while backgrounded / away
    const { nextState, botDeclared } = performBotTurn(cur);
    if (botDeclared) {
      cur = {
        ...nextState,
        turnId: turnId + 1,
        lastProcessedTurnKey: turnKey,
      };
      break;
    }

    const nextTurnId = turnId + 1;
    cur = {
      ...nextState,
      lastProcessedTurnKey: turnKey,
      ...createTurnTimerPatch(nextState.turn, nextTurnId, expiryAt),
    };
  }

  return cur;
}
