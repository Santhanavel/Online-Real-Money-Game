import {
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

/**
 * The player leaves the current deal (drop, auto-drop or wrong show).
 * REA pool rules: with two or more players still in, the deal goes on
 * without the player; otherwise the last one in wins the deal with 0.
 */
export function applyPlayerLeavesDeal(
  state: LocalMatchState,
  penalty: number,
  reason: 'drop' | 'wrong_declare',
  now = Date.now(),
): LocalMatchState {
  const cfg = getPoolConfig(state.mode);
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
  const newPlayerGameScore = state.playerGameScore + penalty;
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
  const label = reason === 'drop' ? 'You dropped' : 'Wrong show';

  if (activeOpps.length >= 2) {
    const nextTurn =
      state.turn === 'player' ? getNextActiveTurn('player', opps, true) : state.turn;
    const nextTurnId = (state.turnId ?? 1) + (state.turn === 'player' ? 1 : 0);
    return {
      ...state,
      playerHand,
      openDeck,
      drawnCardId: null,
      phase: 'draw',
      playerDropped: true,
      playerDropPoints: penalty,
      playerGameScore: newPlayerGameScore,
      lastActionText: `${label} (+${penalty} pts). Others continue this deal.`,
      ...(state.turn === 'player'
        ? createTurnTimerPatch(nextTurn, nextTurnId, now)
        : {}),
      turn: nextTurn,
    };
  }

  const winnerOpp = activeOpps[0] ?? opps[0];
  const playerRows: DealPlayerRow[] = [
    {
      id: 'player',
      name: 'You',
      isSelf: true,
      rank: 2,
      isWinner: false,
      isDropped: reason === 'drop',
      isEliminated: newPlayerGameScore >= cfg.limit,
      declareStatus: reason === 'wrong_declare' ? 'invalid' : 'none',
      cards: playerHand,
      dealScore: penalty,
      gameScore: newPlayerGameScore,
    } as DealPlayerRow,
    ...opps.map((o, idx) => ({
      id: o.id,
      name: o.name,
      isSelf: false,
      rank: o.id === winnerOpp?.id ? 1 : idx + 2,
      isWinner: o.id === winnerOpp?.id,
      isDropped: o.dropped,
      isEliminated: o.eliminated,
      declareStatus: (o.id === winnerOpp?.id ? 'valid' : 'none') as 'valid' | 'none',
      cards: o.hand,
      dealScore: 0,
      gameScore: o.gameScore,
    })),
  ];
  const dealResult: DealResult = {
    dealId: `deal_${state.dealNumber}`,
    dealNumber: state.dealNumber,
    mode: state.mode,
    wildRank: state.wildRank,
    winner: 'bot',
    winnerName: winnerOpp?.name ?? 'RummyBot',
    reason,
    playerDealScore: penalty,
    botDealScore: 0,
    playerGameScore: newPlayerGameScore,
    botGameScore: opps[0]?.gameScore ?? state.botGameScore,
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
    playerDropped: true,
    playerDropPoints: penalty,
    playerGameScore: newPlayerGameScore,
    lastActionText: `${label} (+${penalty} pts).`,
    lastDealResult: dealResult,
    dealHistory: [...state.dealHistory, dealResult],
  };
}

function buildAutoDropDealResult(state: LocalMatchState): LocalMatchState {
  const cfg = getPoolConfig(state.mode);
  const isFirstMove = !state.hasPlayerDrawnThisDeal && state.turnCount === 0;
  return applyPlayerLeavesDeal(state, isFirstMove ? cfg.firstDrop : cfg.middleDrop, 'drop');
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
        if (cur.phase === 'ended') break;
        continue;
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

      const nextTurn = getNextActiveTurn('player', cur.opponents, cur.playerDropped);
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
