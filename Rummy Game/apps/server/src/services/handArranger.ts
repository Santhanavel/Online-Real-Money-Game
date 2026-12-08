import {
  RANK_LOW_ACE_VALUE,
  validateHandDeclaration,
  type Card,
  type JokerConfig,
  type StandardRank,
} from '@royaldeck/shared';

/**
 * Finds a strong arrangement of a rummy hand the way a sensible player would:
 * pure sequences, sequences completed with jokers and sets, leaving the
 * fewest points ungrouped. Scoring always goes through the shared
 * validateHandDeclaration, so it matches what the server will count.
 */

export interface Arrangement {
  groups: { id: string; cards: Card[] }[];
  valid: boolean;
  deadwood: number;
}

interface Candidate {
  kind: 'pure' | 'impure' | 'set';
  /** Real cards needed, as [suit, value] slots (value 14 = high ace). */
  slots: { suit: string; value: number }[];
  jokers: number;
}

const SUITS = ['spades', 'hearts', 'diamonds', 'clubs'] as const;

export function isJokerCard(card: Card, jc: JokerConfig): boolean {
  return (
    card.isPrintedJoker ||
    card.rank === 'PJ' ||
    card.suit === 'joker' ||
    (jc.wildJokerRank !== null && card.rank === jc.wildJokerRank)
  );
}

const valueOf = (c: Card) => RANK_LOW_ACE_VALUE[c.rank as StandardRank];

function buildCandidates(real: Card[], jokers: number): Candidate[] {
  const has = new Set<string>();
  for (const c of real) {
    const v = valueOf(c);
    has.add(`${c.suit}:${v}`);
    if (v === 1) has.add(`${c.suit}:14`);
  }
  const out: Candidate[] = [];
  // Runs (A low and A high), up to 2 jokers filling gaps.
  for (const suit of SUITS) {
    for (let start = 1; start <= 12; start++) {
      for (let len = 3; len <= 9 && start + len - 1 <= 14; len++) {
        const slots: { suit: string; value: number }[] = [];
        let missing = 0;
        for (let v = start; v < start + len; v++) {
          if (has.has(`${suit}:${v}`)) slots.push({ suit, value: v });
          else missing++;
        }
        if (slots.length < 2 || missing > Math.min(2, jokers)) continue;
        // A run must start and end on real cards or it is a weaker duplicate.
        if (!has.has(`${suit}:${start}`) || !has.has(`${suit}:${start + len - 1}`)) continue;
        out.push({ kind: missing === 0 ? 'pure' : 'impure', slots, jokers: missing });
      }
    }
  }
  // Sets: one card per suit of a rank, 3-4 total with jokers.
  for (let v = 1; v <= 13; v++) {
    const suits = SUITS.filter(s => has.has(`${s}:${v}`));
    const subsets: string[][] = [];
    const n = suits.length;
    for (let mask = 1; mask < 1 << n; mask++) {
      const pick = suits.filter((_, i) => mask & (1 << i));
      if (pick.length >= 2) subsets.push(pick);
    }
    for (const pick of subsets) {
      for (let j = 0; j <= Math.min(2, jokers); j++) {
        const size = pick.length + j;
        if (size < 3 || size > 4) continue;
        out.push({ kind: 'set', slots: pick.map(s => ({ suit: s, value: v })), jokers: j });
      }
    }
  }
  const rank = (c: Candidate) =>
    (c.kind === 'pure' ? 0 : c.kind === 'impure' ? 2 : 1) * 100 - c.slots.length;
  return out.sort((a, b) => rank(a) - rank(b));
}

/** Best arrangement of a 13-card (or any size) hand. */
export function arrangeHand(hand: readonly Card[], jc: JokerConfig, budget = 6000): Arrangement {
  const jokerCards = hand.filter(c => isJokerCard(c, jc));
  const real = hand.filter(c => !isJokerCard(c, jc));
  const cands = buildCandidates(real, jokerCards.length);

  let best: Arrangement | null = null;
  let nodes = 0;
  const better = (a: Arrangement, b: Arrangement | null) =>
    !b || (a.valid && !b.valid) || (a.valid === b.valid && a.deadwood < b.deadwood);

  const take = (slot: { suit: string; value: number }, used: Set<string>) => {
    const v = slot.value === 14 ? 1 : slot.value;
    return real.find(c => !used.has(c.id) && c.suit === slot.suit && valueOf(c) === v);
  };

  const score = (groups: { id: string; cards: Card[] }[]): Arrangement => {
    const res = validateHandDeclaration(groups, jc);
    return {
      groups,
      valid: res.isValidDeclaration,
      deadwood: res.isValidDeclaration ? 0 : res.deadwoodPoints,
    };
  };

  const evaluate = (melds: Card[][], used: Set<string>, jokersUsed: number) => {
    const rest = real.filter(c => !used.has(c.id));
    const spareJokers = jokerCards.slice(jokersUsed);
    // Fresh arrays: melds are shared with the search and must not be mutated.
    const base = melds.map((cards, i) => ({ id: `m${i}`, cards: [...cards] }));
    const options: { id: string; cards: Card[] }[][] = [];
    // Spare jokers left in the leftover group.
    options.push(
      rest.length + spareJokers.length > 0
        ? [...base, { id: 'rest', cards: [...rest, ...spareJokers] }]
        : base,
    );
    // Or tucked into a meld (jokers fit any sequence/set), so nothing is left over.
    if (spareJokers.length > 0) {
      base.forEach((_, i) => {
        const groups = base.map((g, j) =>
          j === i ? { id: g.id, cards: [...g.cards, ...spareJokers] } : { id: g.id, cards: [...g.cards] },
        );
        if (rest.length > 0) groups.push({ id: 'rest', cards: [...rest] });
        options.push(groups);
      });
    }
    for (const groups of options) {
      const arr = score(groups);
      if (better(arr, best)) best = arr;
    }
  };

  const dfs = (from: number, melds: Card[][], used: Set<string>, jokersUsed: number) => {
    if (++nodes > budget) return;
    evaluate(melds, used, jokersUsed);
    if (best?.valid && best.deadwood === 0 && real.every(c => used.has(c.id))) return;
    for (let i = from; i < cands.length; i++) {
      const cand = cands[i];
      if (jokersUsed + cand.jokers > jokerCards.length) continue;
      const picked: Card[] = [];
      const added = new Set(used);
      let ok = true;
      for (const slot of cand.slots) {
        const card = take(slot, added);
        if (!card) {
          ok = false;
          break;
        }
        added.add(card.id);
        picked.push(card);
      }
      if (!ok) continue;
      const jokers = jokerCards.slice(jokersUsed, jokersUsed + cand.jokers);
      dfs(i + 1, [...melds, [...picked, ...jokers]], added, jokersUsed + cand.jokers);
      if (nodes > budget) return;
    }
  };

  dfs(0, [], new Set(), 0);
  return best ?? { groups: [{ id: 'rest', cards: [...hand] }], valid: false, deadwood: 80 };
}

/** Which card to let go of from 14, and whether that leaves a valid show. */
export function chooseDiscard(
  hand14: readonly Card[],
  jc: JokerConfig,
): { discard: Card; after: Arrangement } {
  let pick: { discard: Card; after: Arrangement } | null = null;
  const seen = new Set<string>();
  for (const card of hand14) {
    // Never throw a joker; identical duplicates only need one look.
    if (isJokerCard(card, jc)) continue;
    const key = `${card.suit}:${card.rank}`;
    if (seen.has(key)) continue;
    seen.add(key);
    const rest = hand14.filter(c => c.id !== card.id);
    const after = arrangeHand(rest, jc, 2500);
    if (
      !pick ||
      (after.valid && !pick.after.valid) ||
      (after.valid === pick.after.valid &&
        (after.deadwood < pick.after.deadwood ||
          // Tie: keep the lower card, throw the higher one.
          (after.deadwood === pick.after.deadwood && valueOf(card) > valueOf(pick.discard))))
    ) {
      pick = { discard: card, after };
    }
  }
  if (!pick) {
    const card = hand14[hand14.length - 1];
    pick = { discard: card, after: arrangeHand(hand14.filter(c => c.id !== card.id), jc) };
  }
  return pick;
}
