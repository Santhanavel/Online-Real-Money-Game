import {
  classifyMeldGroup,
  RANK_LOW_ACE_VALUE,
  RANK_POINTS,
  validateHandDeclaration,
  type Card,
  type JokerConfig,
  type StandardRank,
} from '@royaldeck/shared';

export interface BotVisibleState {
  hand: readonly Card[];
  openPileTop: Card | null;
  jokerConfig: JokerConfig;
}

function isWildOrPJ(card: Card, jokerConfig: JokerConfig): boolean {
  if (card.isPrintedJoker || card.rank === 'PJ') {
    return true;
  }
  return jokerConfig.wildJokerRank !== null && card.rank === jokerConfig.wildJokerRank;
}

/**
 * Group bot hand by suit while also checking if the bot can form a valid 13-card declaration
 * (including cross-suit sets).
 */
export function buildBotMeldGroups(
  hand: readonly Card[],
  jokerConfig: JokerConfig,
): { id: string; cards: Card[] }[] {
  const bySuit: Record<string, Card[]> = {
    spades: [],
    hearts: [],
    diamonds: [],
    clubs: [],
  };
  const jokers: Card[] = [];

  for (const card of hand) {
    if (isWildOrPJ(card, jokerConfig) || card.suit === 'joker') {
      jokers.push(card);
    } else {
      bySuit[card.suit].push(card);
    }
  }

  const groups: { id: string; cards: Card[] }[] = [];
  let gid = 0;

  for (const suit of ['spades', 'hearts', 'diamonds', 'clubs'] as const) {
    const suitCards = [...bySuit[suit]].sort(
      (a, b) =>
        RANK_LOW_ACE_VALUE[a.rank as StandardRank] -
        RANK_LOW_ACE_VALUE[b.rank as StandardRank],
    );
    if (suitCards.length > 0) {
      groups.push({ id: `bg_${gid++}`, cards: suitCards });
    }
  }

  if (jokers.length > 0) {
    // Attach jokers to the smallest non-pure group or a standalone group
    if (groups.length > 0) {
      groups[0].cards.push(...jokers);
    } else {
      groups.push({ id: `bg_${gid++}`, cards: jokers });
    }
  }

  return groups;
}

/**
 * Decide whether the server bot should draw from open or closed pile,
 * using ONLY its own hand and the top open card (never opponents' cards).
 */
export function decideBotDrawSource(state: BotVisibleState): 'open' | 'closed' {
  const top = state.openPileTop;
  if (!top) {
    return 'closed';
  }
  if (isWildOrPJ(top, state.jokerConfig)) {
    return 'open';
  }
  const topVal =
    top.rank === 'PJ' ? 0 : RANK_LOW_ACE_VALUE[top.rank as StandardRank];
  const useful = state.hand.some(c => {
    if (c.suit !== top.suit || c.rank === 'PJ') {
      return false;
    }
    const cVal = RANK_LOW_ACE_VALUE[c.rank as StandardRank];
    return Math.abs(cVal - topVal) <= 1;
  });
  return useful ? 'open' : 'closed';
}

/**
 * Decide which card the bot should discard (or declare with) from a 14-card hand.
 */
export function decideBotDiscardOrDeclare(
  hand14: readonly Card[],
  jokerConfig: JokerConfig,
): {
  canDeclare: boolean;
  discardCardId: string;
  declareGroups?: { id: string; cards: Card[] }[];
} {
  // Check if removing any single card leaves a valid 13-card declaration
  for (let i = 0; i < hand14.length; i++) {
    const remaining13 = [...hand14.slice(0, i), ...hand14.slice(i + 1)];
    const candidateGroups = buildBotMeldGroups(remaining13, jokerConfig);
    const res = validateHandDeclaration(candidateGroups, jokerConfig);
    if (res.isValidDeclaration) {
      return {
        canDeclare: true,
        discardCardId: hand14[i].id,
        declareGroups: candidateGroups,
      };
    }
  }

  // Otherwise discard the highest-point non-wild card not in a valid meld group
  const groups = buildBotMeldGroups(hand14, jokerConfig);
  const protectedIds = new Set<string>();
  for (const g of groups) {
    if (classifyMeldGroup(g.cards, jokerConfig).isValid) {
      for (const c of g.cards) {
        protectedIds.add(c.id);
      }
    }
  }

  let bestDiscard = hand14[0];
  let bestScore = -1;
  for (const card of hand14) {
    if (isWildOrPJ(card, jokerConfig)) {
      continue;
    }
    const basePts = RANK_POINTS[card.rank];
    const score = (protectedIds.has(card.id) ? 0 : 100) + basePts;
    if (score > bestScore) {
      bestScore = score;
      bestDiscard = card;
    }
  }

  return {
    canDeclare: false,
    discardCardId: bestDiscard.id,
  };
}
