import type { RummyCard } from '../src/engine/localBotRummy';
import {
  CardShiftState,
  checkAndResetCardPanBounds,
  flattenGroupsToHand,
  getCardsShiftValue,
  getHandDeckWidth,
  getIsGroupOfOneCardConditionSatisfiedAndNewCardsObj,
  getMyCardsObjWithPickedCardObj,
  getNewMyCardObjOnDragEnd,
  HAND_CARD_H,
  HAND_CARD_VISIBLE_W,
  HAND_CARD_W,
  HAND_GROUP_GAP,
  isPanCardInTableDeckRange,
  isPanInCardBoundaries,
  removeCardIdFromCards,
  type HandCardLayout,
} from '../src/engine/reaCardEngine';

function mkCard(id: string, suit: RummyCard['suit'], rank: string, groupIndex: number): RummyCard {
  return { id, suit, rank, groupIndex };
}

function buildLayouts(groups: RummyCard[][]): {
  list: HandCardLayout[];
  byId: Record<string, HandCardLayout>;
} {
  const list: HandCardLayout[] = [];
  const byId: Record<string, HandCardLayout> = {};
  let x = 20;
  let zIndex = 2;
  groups.forEach((grp, gIdx) => {
    grp.forEach((card, cIdx) => {
      const layout: HandCardLayout = {
        id: card.id,
        card,
        x,
        zIndex,
        groupIdx: gIdx,
        isVeryFirstCard: gIdx === 0 && cIdx === 0,
        isFirstCard: cIdx === 0,
        isLastCard: cIdx === grp.length - 1,
        isVeryLastCard: gIdx === groups.length - 1 && cIdx === grp.length - 1,
      };
      list.push(layout);
      byId[card.id] = layout;
      x += HAND_CARD_VISIBLE_W;
      zIndex += 2;
    });
    x += HAND_CARD_W - HAND_CARD_VISIBLE_W + HAND_GROUP_GAP;
  });
  return { list, byId };
}

describe('reaCardEngine (1:1 port of REA module_1039.js)', () => {
  test('getHandDeckWidth matches REA group and overlap formula', () => {
    const g0 = [mkCard('c1', 'spades', 'A', 0), mkCard('c2', 'spades', '2', 0)];
    const g1 = [mkCard('c3', 'hearts', 'K', 1)];
    // 2 groups: 1 gap (8) + 2*56 + 1*24 = 144
    expect(getHandDeckWidth([g0, g1])).toBe(HAND_GROUP_GAP + 2 * HAND_CARD_W + HAND_CARD_VISIBLE_W);
  });

  test('getNewMyCardObjOnDragEnd joins target group when dropped near grouped card', () => {
    const groups = [
      [mkCard('a1', 'spades', 'A', 0), mkCard('a2', 'spades', '2', 0)],
      [mkCard('b1', 'hearts', 'K', 1), mkCard('b2', 'clubs', 'K', 1)],
    ];
    const { byId } = buildLayouts(groups);
    const shift = new CardShiftState();

    // Drag a1 to the right of b1 (inside group 1)
    const dx = byId.b1.x + 8 - byId.a1.x;
    const nextGroups = getNewMyCardObjOnDragEnd(byId.a1, dx, groups, byId, shift);
    expect(nextGroups).toHaveLength(2);
    expect(nextGroups[0].map(c => c.id)).toEqual(['a2']);
    expect(nextGroups[1].map(c => c.id)).toEqual(['b1', 'a1', 'b2']);

    // Drag a1 to the left edge of b1 within group-gap tolerance
    const dxLeftGap = byId.b1.x - HAND_GROUP_GAP - 4 - byId.a1.x;
    const [side, inBounds] = isPanInCardBoundaries(byId.a1.x + dxLeftGap, byId.b1, 0, true);
    expect(side).toBe('left');
    expect(inBounds).toBe(true);
  });

  test('getIsGroupOfOneCardConditionSatisfiedAndNewCardsObj creates single-card group at right end', () => {
    const groups = [
      [
        mkCard('a1', 'spades', 'A', 0),
        mkCard('a2', 'spades', '2', 0),
        mkCard('a3', 'spades', '3', 0),
      ],
    ];
    const { byId } = buildLayouts(groups);
    const shift = new CardShiftState();
    const dx = byId.a3.x + HAND_CARD_W + 0.35 * HAND_CARD_W - byId.a1.x;
    const [ok, nextGroups] = getIsGroupOfOneCardConditionSatisfiedAndNewCardsObj(
      byId,
      dx,
      10,
      groups,
      'a1',
      shift,
    );
    expect(ok).toBe(true);
    expect(nextGroups).not.toBeNull();
    expect(nextGroups!.map(g => g.map(c => c.id))).toEqual([['a2', 'a3'], ['a1']]);
  });

  test('getCardsShiftValue and checkAndResetCardPanBounds clamp and shift cleanly', () => {
    const [shouldShift, nextShift] = getCardsShiftValue(120, 0, 80, 50);
    expect(shouldShift).toBe(true);
    expect(nextShift).toBe(-HAND_CARD_VISIBLE_W);

    const bounds = checkAndResetCardPanBounds(-999, -999, 40, 640, 220);
    expect(bounds.dy).toBe(-220);
    expect(bounds.dx).toBeCloseTo(-(40 + HAND_CARD_W / 2.5));
  });

  test('isPanCardInTableDeckRange detects deck overlap accurately', () => {
    const openRect = { x: 300, y: 100, w: 46, h: 64 };
    expect(isPanCardInTableDeckRange(305, 105, openRect, 0.3)).toBe(true);
    expect(isPanCardInTableDeckRange(305, 105 + HAND_CARD_H + 50, openRect, 0.3)).toBe(false);
  });

  test('getMyCardsObjWithPickedCardObj appends to last group and removeCardIdFromCards cleans empty groups', () => {
    const groups = [[mkCard('a1', 'spades', 'A', 0)]];
    const picked = mkCard('p1', 'hearts', '9', 0);
    const afterPick = getMyCardsObjWithPickedCardObj(groups, picked);
    expect(flattenGroupsToHand(afterPick).map(c => c.id)).toEqual(['a1', 'p1']);
    const afterRemove = removeCardIdFromCards('a1', afterPick);
    expect(afterRemove).toHaveLength(1);
    expect(afterRemove[0].map(c => c.id)).toEqual(['p1']);
  });
});
