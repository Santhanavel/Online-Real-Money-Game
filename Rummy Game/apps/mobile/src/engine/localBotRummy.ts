import type { CardSuit } from '../components/PlayingCard';
import type { PoolMode } from '../navigation/types';

export interface RummyCard {
  id: string;
  suit: CardSuit;
  rank: string;
  groupIndex: number;
}

export interface BotPlayerState {
  id: string;
  name: string;
  hand: RummyCard[];
  gameScore: number;
  dropped: boolean;
  eliminated: boolean;
}

export interface DealPlayerRow {
  id: string;
  name: string;
  isSelf: boolean;
  rank?: number;
  isWinner: boolean;
  isDropped: boolean;
  isEliminated?: boolean;
  declareStatus?: 'valid' | 'invalid' | 'none';
  cards: RummyCard[];
  dealScore: number;
  gameScore: number;
}

export interface DealResult {
  dealId?: string;
  dealNumber: number;
  mode?: PoolMode;
  wildRank?: string;
  winner: 'player' | 'bot';
  winnerName?: string;
  reason: 'declare' | 'drop' | 'wrong_declare' | 'bot_declare';
  playerDealScore: number;
  botDealScore: number;
  playerGameScore: number;
  botGameScore: number;
  playerCards: RummyCard[];
  botCards: RummyCard[];
  playerRows?: DealPlayerRow[];
}

export interface LocalMatchState {
  mode: PoolMode;
  entryFeePaise: number;
  maxPlayers?: 2 | 6 | 8;
  dealNumber: number;
  tossWinner: 'player' | 'bot';
  turn: string;
  phase: 'draw' | 'discard' | 'bot_declared' | 'ended';
  wildRank: string;
  closedDeck: RummyCard[];
  openDeck: RummyCard[];
  playerHand: RummyCard[];
  botHand: RummyCard[];
  opponents?: BotPlayerState[];
  declaringBotId?: string;
  /** Online declare window: you must submit your groups (not the declarer, still in the deal). */
  onlineMustSubmit?: boolean;
  /** Online declare window: your groups were received by the server. */
  onlineSubmitted?: boolean;
  playerGameScore: number;
  botGameScore: number;
  hasPlayerDrawnThisDeal: boolean;
  turnCount: number;
  turnId?: number;
  turnStartedAt?: number;
  turnExpiryAt?: number;
  turnDurationMs?: number;
  isExtraTime?: boolean;
  missedMoves?: number;
  drawnCardId?: string | null;
  lastProcessedTurnKey?: string | null;
  lastDealtDealNumber?: number;
  lastProcessedDiscardId?: string | null;
  tossWinnerId?: string;
  /** Online: player ids in seat order before the toss re-seat ('player' = you). */
  tossSeatOrderBefore?: string[];
  tossCards?: Record<string, RummyCard>;
  tossDeadlineAt?: number;
  tossShown?: boolean;
  nextDealDeadlineAt?: number;
  declareWaitDeadlineAt?: number;
  /** Player dropped (or wrong show) this deal; others keep playing. */
  playerDropped?: boolean;
  /** Points the player took for that drop / wrong show. */
  playerDropPoints?: number;
  lastActionText: string;
  lastDealResult: DealResult | null;
  dealHistory: DealResult[];
  prizeCredited?: boolean;
  splitSettledInr?: number | null;
}

const BOT_NAMES_6P = ['Arjun', 'Priya', 'Kavin', 'Advika', 'Jeevan', 'Meera', 'Ravi'];

const SUITS: Exclude<CardSuit, 'joker'>[] = ['spades', 'hearts', 'clubs', 'diamonds'];
const RANKS = ['A', '2', '3', '4', '5', '6', '7', '8', '9', '10', 'J', 'Q', 'K'];

export function getPoolConfig(mode: PoolMode): {
  label: string;
  limit: number;
  firstDrop: number;
  middleDrop: number;
} {
  switch (mode) {
    case 'pool_61':
      return { label: '61 Pool', limit: 61, firstDrop: 15, middleDrop: 30 };
    case 'pool_201':
      return { label: '201 Pool', limit: 201, firstDrop: 25, middleDrop: 50 };
    case 'pool_241':
      return { label: '241 Pool', limit: 241, firstDrop: 25, middleDrop: 50 };
    case 'pool_101':
    default:
      return { label: '101 Pool', limit: 101, firstDrop: 20, middleDrop: 40 };
  }
}

export function createShuffledDoubleDeck(deckCount = 2): RummyCard[] {
  const deck: RummyCard[] = [];
  for (let d = 0; d < deckCount; d++) {
    for (const suit of SUITS) {
      for (const rank of RANKS) {
        deck.push({
          id: `${d}_${suit}_${rank}`,
          suit,
          rank,
          groupIndex: 0,
        });
      }
    }
    deck.push({
      id: `${d}_joker_PJ`,
      suit: 'joker',
      rank: 'PJ',
      groupIndex: 0,
    });
  }
  for (let i = deck.length - 1; i > 0; i--) {
    const j = Math.floor(Math.random() * (i + 1));
    [deck[i], deck[j]] = [deck[j], deck[i]];
  }
  return deck;
}

export function isWildCard(card: RummyCard, wildRank: string): boolean {
  return card.suit === 'joker' || card.rank === wildRank;
}

export function getCardPoints(card: RummyCard, wildRank: string): number {
  if (isWildCard(card, wildRank)) return 0;
  if (card.rank === 'A' || card.rank === 'J' || card.rank === 'Q' || card.rank === 'K') {
    return 10;
  }
  return Number.parseInt(card.rank, 10) || 0;
}

export function rankNumericValue(rank: string): number {
  if (rank === 'A') return 1;
  if (rank === 'J') return 11;
  if (rank === 'Q') return 12;
  if (rank === 'K') return 13;
  if (rank === 'PJ') return 99;
  return Number.parseInt(rank, 10) || 0;
}

/** Exact port of REA module_1039.js e.sortCards: groups by suit without splitting sequences. */
export function sortHandBySuit(hand: RummyCard[], _wildRank = ''): RummyCard[] {
  const byRank = (a: RummyCard, b: RummyCard) =>
    rankNumericValue(a.rank) - rankNumericValue(b.rank);

  const spades = hand.filter(c => c.suit === 'spades').sort(byRank);
  const hearts = hand.filter(c => c.suit === 'hearts').sort(byRank);
  const diamonds = hand.filter(c => c.suit === 'diamonds').sort(byRank);
  const clubs = hand.filter(c => c.suit === 'clubs').sort(byRank);
  const jokers = hand.filter(c => c.suit === 'joker');

  if (clubs.length > 0) clubs.push(...jokers);
  else if (diamonds.length > 0) diamonds.push(...jokers);
  else if (hearts.length > 0) hearts.push(...jokers);
  else spades.push(...jokers);

  const groups: RummyCard[][] = [];
  const singles: RummyCard[] = [];
  for (const suitGrp of [spades, hearts, diamonds, clubs]) {
    if (suitGrp.length === 1) {
      singles.push(suitGrp[0]);
    } else if (suitGrp.length > 1) {
      groups.push(suitGrp);
    }
  }
  if (singles.length > 0) {
    groups.push(singles);
  }

  const result: RummyCard[] = [];
  groups.forEach((grp, idx) => {
    for (const c of grp) {
      result.push({ ...c, groupIndex: idx });
    }
  });
  return result;
}

export function calculateHandPoints(hand: RummyCard[], wildRank: string): number {
  return evaluateHandMelds(hand, wildRank).points;
}

export interface GroupClassification {
  label: string;
  valid: boolean;
  tone: 'pure' | 'impure' | 'set' | 'invalid';
  points: number;
}

export interface EvaluatedHandMelds {
  points: number;
  pureSeqCount: number;
  seqCount: number;
  setCount: number;
  isPureSeq: boolean;
  isSequence: boolean;
  melds: GroupClassification[];
}

function canFormSeqWithWilds(nums: number[], wilds: number, minVal = 1, maxVal = 14): boolean {
  if (nums.length === 0) return false;
  if (nums.length === 1) {
    return nums[0] - minVal + (maxVal - nums[0]) >= wilds && 1 + wilds >= 3;
  }
  const sorted = [...nums].sort((a, b) => a - b);
  let prev = sorted[0];
  let rem = wilds;
  for (let i = 1; i < sorted.length; i++) {
    const gap = sorted[i] - prev - 1;
    if (gap < 0 || rem < gap) return false;
    rem -= gap;
    prev = sorted[i];
  }
  const roomBelow = sorted[0] - minVal;
  const roomAbove = maxVal - sorted[sorted.length - 1];
  return rem <= roomBelow + roomAbove;
}

export function classifyGroup(cards: RummyCard[], wildRank: string): GroupClassification {
  const pts = cards.reduce((s, c) => s + getCardPoints(c, wildRank), 0);
  if (cards.length < 3) {
    return { label: `Invalid (${pts})`, valid: false, tone: 'invalid', points: pts };
  }

  // Exact module_1090.js isPureSequence: same suit, no printed Joker, consecutive (A low or high)
  const hasPrintedJoker = cards.some(
    c => c.suit === 'joker' || c.rank === 'PJ' || c.rank === 'JOKER',
  );
  if (!hasPrintedJoker && cards.every(c => c.suit === cards[0].suit)) {
    let aceCount = 0;
    const nums: number[] = [];
    for (const c of cards) {
      if (c.rank === 'A') aceCount++;
      else nums.push(rankNumericValue(c.rank));
    }
    if (aceCount <= 1) {
      const ok =
        aceCount === 1
          ? canFormSeqWithWilds([...nums, 1], 0) || canFormSeqWithWilds([...nums, 14], 0)
          : canFormSeqWithWilds(nums, 0);
      if (ok) {
        return { label: 'Pure Seq', valid: true, tone: 'pure', points: 0 };
      }
    }
  }

  const naturals = cards.filter(c => !isWildCard(c, wildRank));
  const wildCount = cards.length - naturals.length;

  // Exact module_1090.js isSequence: same suit for naturals + wilds filling gaps (at least 1 natural card)
  if (naturals.length > 0 && naturals.every(c => c.suit === naturals[0].suit)) {
    let aceCount = 0;
    const nums: number[] = [];
    for (const c of naturals) {
      if (c.rank === 'A') aceCount++;
      else nums.push(rankNumericValue(c.rank));
    }
    if (aceCount <= 1) {
      const ok =
        aceCount === 1
          ? canFormSeqWithWilds([...nums, 1], wildCount) ||
            canFormSeqWithWilds([...nums, 14], wildCount)
          : canFormSeqWithWilds(nums, wildCount);
      if (ok) {
        return { label: 'Sequence', valid: true, tone: 'impure', points: 0 };
      }
    }
  }

  // Exact module_1090.js isSet: 3 or 4 cards, same rank, distinct suits
  if (cards.length <= 4 && naturals.length > 0) {
    const sameRank = naturals.every(c => c.rank === naturals[0].rank);
    const distinctSuits = new Set(naturals.map(c => c.suit)).size === naturals.length;
    if (sameRank && distinctSuits) {
      return { label: 'Set', valid: true, tone: 'set', points: 0 };
    }
  }

  return { label: `Invalid (${pts})`, valid: false, tone: 'invalid', points: pts };
}

/**
 * Exact port of module_1090.js getCardPoints(groups, joker, '1:0:2', 80):
 * - At least 1 Pure Seq and 2 total sequences (Pure + Sequence) required for Sequences/Sets to count as 0 pts.
 * - If 1 Pure Seq exists without a 2nd sequence, only the Pure Seq is valid (0 pts); all other groups count.
 * - If 0 Pure Seqs exist, all groups are invalid and count toward points (capped at 80).
 */
export function evaluateHandMelds(hand: RummyCard[], wildRank: string): EvaluatedHandMelds {
  const groups = getContiguousGroups(hand);
  const raw = groups.map(grp => ({
    grp,
    cls: classifyGroup(grp, wildRank),
    rawPts: grp.reduce((s, c) => s + getCardPoints(c, wildRank), 0),
  }));

  const pureSeqCount = raw.filter(r => r.cls.tone === 'pure').length;
  const seqCount = raw.filter(r => r.cls.tone === 'impure').length;
  const setCount = raw.filter(r => r.cls.tone === 'set').length;
  const hasMinPure = pureSeqCount >= 1;
  const hasMinSeqs = pureSeqCount + seqCount >= 2;

  let totalPts = 0;
  const melds: GroupClassification[] = raw.map(({ cls, rawPts }) => {
    const cappedPts = Math.min(80, rawPts);
    if (hasMinPure && hasMinSeqs) {
      if (cls.tone === 'invalid') {
        totalPts += rawPts;
        return { label: `Invalid (${cappedPts})`, valid: false, tone: 'invalid', points: cappedPts };
      }
      return { label: cls.label, valid: true, tone: cls.tone, points: 0 };
    }
    if (cls.tone === 'pure' && hasMinPure) {
      return { label: 'Pure Seq', valid: true, tone: 'pure', points: 0 };
    }
    totalPts += rawPts;
    const baseLabel = cls.tone === 'pure' ? 'Pure Seq' : cls.tone === 'impure' ? 'Sequence' : cls.tone === 'set' ? 'Set' : 'Invalid';
    return {
      label: `${baseLabel} (${cappedPts})`,
      valid: false,
      tone: cls.tone,
      points: cappedPts,
    };
  });

  return {
    points: Math.min(80, totalPts),
    pureSeqCount,
    seqCount,
    setCount,
    isPureSeq: hasMinPure,
    isSequence: hasMinSeqs,
    melds,
  };
}

export function getContiguousGroups(hand: RummyCard[]): RummyCard[][] {
  const groups: RummyCard[][] = [];
  for (const c of hand) {
    const last = groups[groups.length - 1];
    if (last && last.length > 0 && last[0].groupIndex === c.groupIndex) {
      last.push(c);
    } else {
      groups.push([c]);
    }
  }
  return groups;
}

/**
 * Full 13-card Rummy declaration validation based on the player's arranged visual groups:
 * - Must have 13 cards
 * - Every contiguous group must have 3+ cards and be a valid meld (Pure Seq, Impure Seq, or Set)
 * - Must have at least 2 sequences, of which at least 1 is a Pure Sequence
 */
export function hasValidDeclarationStructure(hand: RummyCard[], wildRank: string): boolean {
  if (hand.length !== 13) return false;
  const groups = getContiguousGroups(hand);
  let pureSeqs = 0;
  let totalSeqs = 0;
  for (const grp of groups) {
    const res = classifyGroup(grp, wildRank);
    if (!res.valid) return false;
    if (res.tone === 'pure') {
      pureSeqs++;
      totalSeqs++;
    } else if (res.tone === 'impure') {
      totalSeqs++;
    }
  }
  return pureSeqs >= 1 && totalSeqs >= 2;
}

export function getNextActiveTurn(
  currentTurn: string,
  opponents: BotPlayerState[] = [],
  playerOut = false,
): string {
  // Seat order is fixed (player, then opponents in seat order); dropped or
  // eliminated players are skipped but keep their place in the order.
  const fullOrder = ['player', ...opponents.map(o => o.id)];
  const isActive = (id: string) =>
    id === 'player' ? !playerOut : opponents.some(o => o.id === id && !o.dropped && !o.eliminated);
  const start = fullOrder.indexOf(currentTurn);
  for (let step = 1; step <= fullOrder.length; step++) {
    const id = fullOrder[((start < 0 ? 0 : start) + step) % fullOrder.length];
    if (isActive(id)) return id;
  }
  return playerOut ? opponents.find(o => !o.dropped && !o.eliminated)?.id ?? 'player' : 'player';
}

/** Players still playing this deal (not dropped, not eliminated). */
export function countActivePlayers(state: Pick<LocalMatchState, 'opponents' | 'playerDropped'>): number {
  const opps = (state.opponents ?? []).filter(o => !o.dropped && !o.eliminated).length;
  return opps + (state.playerDropped ? 0 : 1);
}

/**
 * Points for a bot's hand using its best grouping (bots do not arrange cards
 * by hand). Greedy: pure runs first, then sets, then runs/sets completed with
 * wild cards. Same counting rule as evaluateHandMelds; capped at 80.
 */
export function scoreBotHand(hand: RummyCard[], wildRank: string): number {
  const wilds = hand.filter(c => isWildCard(c, wildRank));
  let free = hand.filter(c => !isWildCard(c, wildRank));
  let wildLeft = wilds.length;
  let pure = 0;
  let seqs = 0;
  const pts = (cards: RummyCard[]) => cards.reduce((s, c) => s + getCardPoints(c, wildRank), 0);
  const allPts = pts(free);

  // 1) pure runs (A low or high), longest first
  const takeRun = (minLen: number): RummyCard[] | null => {
    let best: RummyCard[] | null = null;
    for (const suit of SUITS) {
      const bySlot = new Map<number, RummyCard>();
      for (const c of free) {
        if (c.suit !== suit) continue;
        const v = rankNumericValue(c.rank);
        if (!bySlot.has(v)) bySlot.set(v, c);
        if (v === 1 && !bySlot.has(14)) bySlot.set(14, c);
      }
      let run: RummyCard[] = [];
      for (let v = 1; v <= 14; v++) {
        const c = bySlot.get(v);
        if (c && !run.includes(c)) {
          run.push(c);
          if (run.length >= minLen && (!best || run.length > best.length)) best = [...run];
        } else {
          run = c ? [c] : [];
        }
      }
    }
    return best;
  };
  for (let r = takeRun(3); r; r = takeRun(3)) {
    const used = r;
    free = free.filter(c => !used.includes(c));
    pure++;
    seqs++;
  }
  const pureFree = free;

  // 2) natural sets (3-4 distinct suits of one rank)
  let setFree = [...free];
  for (const rank of RANKS) {
    const seen = new Set<string>();
    const grp = setFree.filter(c => c.rank === rank && !seen.has(c.suit) && seen.add(c.suit));
    if (grp.length >= 3) setFree = setFree.filter(c => !grp.includes(c));
  }

  // 3) near-melds completed with wilds, highest value first
  type Pair = { cards: RummyCard[]; isSeq: boolean; value: number };
  const pairs: Pair[] = [];
  for (let i = 0; i < setFree.length; i++) {
    for (let j = i + 1; j < setFree.length; j++) {
      const a = setFree[i];
      const b = setFree[j];
      if (a.rank === b.rank && a.suit !== b.suit) {
        pairs.push({ cards: [a, b], isSeq: false, value: pts([a, b]) });
      } else if (a.suit === b.suit) {
        const gap = Math.abs(rankNumericValue(a.rank) - rankNumericValue(b.rank));
        if (gap === 1 || gap === 2) pairs.push({ cards: [a, b], isSeq: true, value: pts([a, b]) });
      }
    }
  }
  pairs.sort((x, y) => Number(y.isSeq) - Number(x.isSeq) || y.value - x.value);
  for (const pr of pairs) {
    if (wildLeft <= 0) break;
    if (!pr.cards.every(c => setFree.includes(c))) continue;
    setFree = setFree.filter(c => !pr.cards.includes(c));
    wildLeft--;
    if (pr.isSeq) seqs++;
  }

  let total: number;
  if (pure >= 1 && seqs >= 2) total = pts(setFree);
  else if (pure >= 1) total = pts(pureFree);
  else total = allPts;
  return Math.min(80, total);
}

export function startNewDeal(
  mode: PoolMode,
  entryFeePaise: number,
  dealNumber = 1,
  playerGameScore = 0,
  botGameScore = 0,
  dealHistory: DealResult[] = [],
  forcedTossWinner?: string,
  maxPlayers: 2 | 6 | 8 = 2,
  prevOpponents?: BotPlayerState[],
): LocalMatchState {
  // 8-player tables play with three decks; others with two.
  const deck = createShuffledDoubleDeck(maxPlayers === 8 ? 3 : 2);
  const limit = getPoolConfig(mode).limit;
  let offset = 0;
  const playerHandRaw = deck.slice(offset, offset + 13);
  offset += 13;

  const opponents: BotPlayerState[] = [];
  if (maxPlayers > 2) {
    for (let i = 0; i < maxPlayers - 1; i++) {
      const prev = prevOpponents?.[i];
      const gScore = prev?.gameScore ?? 0;
      const eliminated = prev ? prev.eliminated || gScore >= limit : false;
      const hand = eliminated ? [] : deck.slice(offset, offset + 13);
      if (!eliminated) offset += 13;
      opponents.push({
        id: `bot_${i}`,
        name: prev?.name ?? BOT_NAMES_6P[i],
        hand,
        gameScore: gScore,
        dropped: false,
        eliminated,
      });
    }
  } else {
    const botHandRaw = deck.slice(offset, offset + 13);
    offset += 13;
    opponents.push({
      id: 'bot',
      name: 'RummyBot',
      hand: botHandRaw,
      gameScore: botGameScore,
      dropped: false,
      eliminated: botGameScore >= limit,
    });
  }

  const wildCandidate = deck[offset++];
  const wildRank = wildCandidate?.suit === 'joker' || !wildCandidate ? 'A' : wildCandidate.rank;
  const playerHand = sortHandBySuit(playerHandRaw, wildRank);
  const firstOpen = deck[offset++];
  const closedDeck = deck.slice(offset);

  // Deal 1 Toss (REA module_1036.js / module_1670.js: only on Deal 1, never repeated on Deal 2+)
  const TOSS_RANK_VAL: Record<string, number> = {
    A: 14, K: 13, Q: 12, J: 11, '10': 10, '9': 9, '8': 8,
    '7': 7, '6': 6, '5': 5, '4': 4, '3': 3, '2': 2,
  };
  const TOSS_SUIT_VAL: Record<string, number> = {
    spades: 4, hearts: 3, diamonds: 2, clubs: 1, joker: 5,
  };
  const scoreTossCard = (c: RummyCard) =>
    (TOSS_RANK_VAL[c.rank] ?? 15) * 10 + (TOSS_SUIT_VAL[c.suit] ?? 0);

  let tossCards: Record<string, RummyCard> | undefined;
  let tossWinnerId: string | undefined;
  let tossDeadlineAt: number | undefined;
  let tossWinner: 'player' | 'bot' =
    forcedTossWinner === 'player'
      ? 'player'
      : forcedTossWinner
        ? 'bot'
        : 'player';

  const now = Date.now();
  if (dealNumber === 1) {
    const tossPool = createShuffledDoubleDeck().filter(c => c.suit !== 'joker');
    const participants = ['player', ...opponents.filter(o => !o.eliminated).map(o => o.id)];
    const drawn: Record<string, RummyCard> = {};
    participants.forEach((pid, idx) => {
      drawn[pid] = tossPool[idx % tossPool.length];
    });
    if (forcedTossWinner) {
      tossWinnerId = forcedTossWinner;
    } else {
      let bestId = participants[0];
      let bestScore = -1;
      for (const pid of participants) {
        const sc = scoreTossCard(drawn[pid]);
        if (sc > bestScore) {
          bestScore = sc;
          bestId = pid;
        }
      }
      tossWinnerId = bestId;
    }
    tossWinner = tossWinnerId === 'player' ? 'player' : 'bot';
    tossCards = drawn;
    tossDeadlineAt = now + 2600;
  }

  const firstActiveBot =
    (tossWinnerId &&
      tossWinnerId !== 'player' &&
      opponents.find(o => o.id === tossWinnerId && !o.eliminated)) ||
    (forcedTossWinner &&
      forcedTossWinner !== 'player' &&
      opponents.find(o => o.id === forcedTossWinner && !o.eliminated)) ||
    opponents.find(o => !o.eliminated) ||
    opponents[0];
  const initialTurn = tossWinner === 'player' ? 'player' : firstActiveBot.id;

  const initialDurationMs = initialTurn === 'player' ? 24_000 : 7_000;

  return {
    mode,
    entryFeePaise,
    maxPlayers,
    dealNumber,
    tossWinner,
    tossWinnerId,
    tossCards,
    tossDeadlineAt,
    tossShown: dealNumber > 1,
    turn: initialTurn,
    phase: 'draw',
    wildRank,
    closedDeck,
    openDeck: [firstOpen],
    playerHand,
    botHand: firstActiveBot.hand,
    opponents,
    playerGameScore,
    botGameScore: firstActiveBot.gameScore,
    hasPlayerDrawnThisDeal: false,
    turnCount: 0,
    turnId: 1,
    turnStartedAt: now,
    turnExpiryAt: now + initialDurationMs,
    turnDurationMs: initialDurationMs,
    isExtraTime: false,
    missedMoves: 0,
    drawnCardId: null,
    lastProcessedTurnKey: null,
    lastActionText:
      tossWinner === 'player'
        ? 'You won the toss! Tap Closed or Open Deck to pick a card.'
        : `${firstActiveBot.name} won the toss and will play first.`,
    lastDealResult: null,
    dealHistory: dealHistory.map(d => ({ ...d })),
  };
}

export function performBotTurn(state: LocalMatchState): {
  nextState: LocalMatchState;
  drewFrom: 'closed' | 'open';
  discarded: RummyCard;
  botDeclared: boolean;
} {
  let closedDeck = [...state.closedDeck];
  let openDeck = [...state.openDeck];
  const opponents = state.opponents ?? [
    {
      id: 'bot',
      name: 'RummyBot',
      hand: state.botHand,
      gameScore: state.botGameScore,
      dropped: false,
      eliminated: false,
    },
  ];
  const activeBot =
    opponents.find(o => o.id === state.turn) ??
    opponents.find(o => !o.dropped && !o.eliminated) ??
    opponents[0];
  const botHand = [...activeBot.hand];

  if (closedDeck.length === 0 && openDeck.length > 1) {
    const top = openDeck[openDeck.length - 1];
    closedDeck = openDeck.slice(0, -1).reverse();
    openDeck = [top];
  }

  const topOpen = openDeck[openDeck.length - 1];
  const wantsOpen =
    topOpen &&
    (isWildCard(topOpen, state.wildRank) ||
      botHand.some(
        c =>
          c.suit === topOpen.suit &&
          Math.abs(rankNumericValue(c.rank) - rankNumericValue(topOpen.rank)) <= 1,
      ));

  let drewFrom: 'closed' | 'open' = 'closed';
  let picked: RummyCard | undefined;
  if (wantsOpen && openDeck.length > 0) {
    picked = openDeck.pop();
    drewFrom = 'open';
  } else if (closedDeck.length > 0) {
    picked = closedDeck.pop();
    drewFrom = 'closed';
  } else if (openDeck.length > 0) {
    picked = openDeck.pop();
    drewFrom = 'open';
  }

  if (!picked) {
    const nextTurn = getNextActiveTurn(activeBot.id, opponents, state.playerDropped);
    return {
      drewFrom: 'closed',
      discarded: topOpen ?? botHand[0],
      botDeclared: false,
      nextState: {
        ...state,
        closedDeck,
        openDeck,
        turnCount: state.turnCount + 1,
        turn: nextTurn,
        phase: 'draw',
        lastActionText: `${activeBot.name} passed (deck exhausted).`,
      },
    };
  }
  botHand.push(picked);

  const sortedAfterPick = sortHandBySuit(botHand, state.wildRank);
  const evalAfterPick = evaluateHandMelds(sortedAfterPick, state.wildRank);
  const groupsAfterPick = getContiguousGroups(sortedAfterPick);
  const invalidCardIds = new Set<string>();
  groupsAfterPick.forEach((grp, idx) => {
    if (!evalAfterPick.melds[idx]?.valid) {
      grp.forEach(c => {
        if (!isWildCard(c, state.wildRank)) invalidCardIds.add(c.id);
      });
    }
  });

  let discardIdx = 0;
  let maxPts = -1;
  for (let i = 0; i < sortedAfterPick.length; i++) {
    const c = sortedAfterPick[i];
    if (invalidCardIds.size > 0 && !invalidCardIds.has(c.id)) continue;
    const pts = getCardPoints(c, state.wildRank);
    if (pts >= maxPts) {
      maxPts = pts;
      discardIdx = i;
    }
  }
  const [discarded] = sortedAfterPick.splice(discardIdx, 1);
  openDeck.push(discarded);

  const nextTurnCount = state.turnCount + 1;
  const finalBotHand = sortHandBySuit(sortedAfterPick, state.wildRank);
  const botDeclared = hasValidDeclarationStructure(finalBotHand, state.wildRank);

  const nextOpponents = opponents.map(o =>
    o.id === activeBot.id ? { ...o, hand: finalBotHand } : o,
  );
  const nextTurn = getNextActiveTurn(activeBot.id, nextOpponents, state.playerDropped);

  return {
    drewFrom,
    discarded,
    botDeclared,
    nextState: {
      ...state,
      closedDeck,
      openDeck,
      botHand: activeBot.id === opponents[0]?.id ? finalBotHand : state.botHand,
      opponents: nextOpponents,
      declaringBotId: botDeclared ? activeBot.id : state.declaringBotId,
      turnCount: nextTurnCount,
      turn: botDeclared ? activeBot.id : nextTurn,
      phase: botDeclared ? 'bot_declared' : 'draw',
      lastActionText: botDeclared
        ? `${activeBot.name} declared! Group your cards and tap Declare Now.`
        : `${activeBot.name} picked from ${drewFrom === 'open' ? 'Open' : 'Closed'} Deck & discarded ${discarded.rank}`,
    },
  };
}

/** Seconds between the end of a deal and the next deal (scoreboard countdown). */
export const NEXT_DEAL_MS = 10_000;

/** Pool is decided: you are out, every opponent is out, or a split was taken. */
export function isPoolMatchOver(m: LocalMatchState): boolean {
  const limit = getPoolConfig(m.mode).limit;
  if (m.splitSettledInr != null) return true;
  if (m.playerGameScore >= limit) return true;
  const opps = m.opponents ?? [];
  if (opps.length > 0) return opps.every(o => o.eliminated || o.gameScore >= limit);
  return m.botGameScore >= limit;
}
