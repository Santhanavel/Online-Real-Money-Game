import type { RummyCard } from './localBotRummy';

export const HAND_CARD_W = 62;
export const HAND_CARD_H = 88;
export const HAND_CARD_VISIBLE_W = 26;
export const HAND_GROUP_GAP = 8;
export const HAND_MELD_W = Math.round(1.2 * HAND_CARD_W);
export const CONTROLS_HEIGHT = 64;

export interface HandCardLayout {
  id: string;
  card: RummyCard;
  x: number;
  zIndex: number;
  groupIdx: number;
  isVeryFirstCard: boolean;
  isFirstCard: boolean;
  isLastCard: boolean;
  isVeryLastCard: boolean;
}

export interface TableDeckRect {
  x: number;
  y: number;
  w: number;
  h: number;
}

/** Exact port of REA module_1039.js CardShiftState. */
export class CardShiftState {
  private shiftMap: Record<string, number> = {};
  private isPanInProgress = false;

  setShift(id: string, value: number): void {
    this.shiftMap[id] = value;
  }

  getShift(id: string): number {
    return this.shiftMap[id] ?? 0;
  }

  getAll(): Record<string, number> {
    return { ...this.shiftMap };
  }

  resetShift(): void {
    this.shiftMap = {};
  }

  setIsPanInProgress(inProgress: boolean): void {
    this.isPanInProgress = inProgress;
  }

  getIsPanInProgress(): boolean {
    return this.isPanInProgress;
  }
}

/** Exact port of REA module_1039.js getHandDeckWidth. */
export function getHandDeckWidth(groups: RummyCard[][]): number {
  const groupCount = groups.length;
  if (groupCount === 0) return 0;
  const cardCount = groups.reduce((sum, g) => sum + g.length, 0);
  return (
    Math.max(0, groupCount - 1) * HAND_GROUP_GAP +
    groupCount * HAND_CARD_W +
    (cardCount - groupCount) * HAND_CARD_VISIBLE_W
  );
}

/** Exact port of REA module_1039.js isPanInCardBoundaries. */
export function isPanInCardBoundaries(
  dragX: number,
  target: HandCardLayout,
  shift: number,
  isOnDragEnd: boolean,
): ['left' | 'right', boolean] {
  const a = target.x + shift;
  if (target.isVeryFirstCard && dragX < a) {
    return ['left', true];
  }
  const span = isOnDragEnd ? 2 * HAND_CARD_VISIBLE_W : HAND_CARD_VISIBLE_W;
  if (!target.isLastCard && dragX >= a && dragX < a + span) {
    return ['right', true];
  }
  if (target.isLastCard && !target.isVeryLastCard && dragX >= a && dragX < a + HAND_CARD_W) {
    return ['right', true];
  }
  if (target.isFirstCard && dragX >= a - (HAND_GROUP_GAP + HAND_CARD_VISIBLE_W) && dragX < a) {
    return ['left', true];
  }
  if (target.isVeryLastCard && dragX >= a) {
    return ['right', true];
  }
  return ['left', false];
}

/** Exact port of REA module_1039.js getCardsShiftValue. */
export function getCardsShiftValue(
  otherX: number,
  shiftValue: number,
  origX: number,
  dx: number,
): [boolean, number] {
  const dragX = origX + dx;
  if (
    ((otherX < origX && otherX + shiftValue <= dragX) ||
      (otherX > origX && otherX + shiftValue >= dragX)) &&
    shiftValue !== 0
  ) {
    return [true, 0];
  }
  if (otherX > origX && otherX + shiftValue <= dragX && shiftValue !== -HAND_CARD_VISIBLE_W) {
    return [true, -HAND_CARD_VISIBLE_W];
  }
  if (otherX < origX && otherX + shiftValue >= dragX && shiftValue !== HAND_CARD_VISIBLE_W) {
    return [true, HAND_CARD_VISIBLE_W];
  }
  return [false, 0];
}

/** Exact port of REA module_1039.js checkAndResetCardPanBounds. */
export function checkAndResetCardPanBounds(
  dx: number,
  dy: number,
  originX: number,
  areaWidth: number,
  areaHeight = 260,
): { dx: number; dy: number } {
  let nextDx = dx;
  let nextDy = dy;
  if (dy > CONTROLS_HEIGHT) {
    nextDy = CONTROLS_HEIGHT;
  } else if (dy < -areaHeight) {
    nextDy = -areaHeight;
  }
  const minDx = -(originX + HAND_CARD_W / 2.5);
  const maxDx = areaWidth - originX - HAND_CARD_W / 1.5;
  if (dx < minDx) {
    nextDx = minDx;
  } else if (dx > maxDx) {
    nextDx = maxDx;
  }
  return { dx: nextDx, dy: nextDy };
}

/** Exact port of REA module_1039.js getLastCardPropertiesExcludingDraggedCard. */
export function getLastCardPropertiesExcludingDraggedCard(
  byId: Record<string, HandCardLayout>,
  groupedHand: RummyCard[][],
  draggedId: string,
): HandCardLayout | null {
  if (groupedHand.length === 0) return null;
  const lastGroup = groupedHand[groupedHand.length - 1];
  if (lastGroup.length === 0) return null;
  const lastId = lastGroup[lastGroup.length - 1].id;
  if (lastId === draggedId) {
    if (lastGroup.length === 1) {
      const prevGroup = groupedHand[groupedHand.length - 2];
      if (!prevGroup || prevGroup.length === 0) return null;
      return byId[prevGroup[prevGroup.length - 1].id] ?? null;
    }
    return byId[lastGroup[lastGroup.length - 2].id] ?? null;
  }
  return byId[lastId] ?? null;
}

/** Exact port of REA module_1039.js getMyCardsObjWithSingleCardsAtEnd. */
export function getMyCardsObjWithSingleCardsAtEnd(groups: RummyCard[][]): RummyCard[][] {
  const multi: RummyCard[][] = [];
  const singles: RummyCard[] = [];
  for (const grp of groups) {
    if (grp.length === 1) {
      singles.push(grp[0]);
    } else if (grp.length > 1) {
      multi.push(grp);
    }
  }
  if (singles.length > 0) {
    multi.push(singles);
  }
  return multi;
}

/** Exact port of REA module_1039.js getNewMyCardObjAfterUserTryToFormSingleCardGroup. */
export function getNewMyCardObjAfterUserTryToFormSingleCardGroup(
  groups: RummyCard[][],
  draggedId: string,
): RummyCard[][] {
  const next: RummyCard[][] = [];
  const extracted: RummyCard[] = [];
  for (const grp of groups) {
    const copy = [...grp];
    const idx = copy.findIndex(c => c.id === draggedId);
    if (idx !== -1) {
      extracted.push(copy[idx]);
      copy.splice(idx, 1);
    }
    if (copy.length > 0) {
      next.push(copy);
    }
  }
  if (extracted.length > 0) {
    next.push(extracted);
  }
  return getMyCardsObjWithSingleCardsAtEnd(next);
}

/** Exact port of REA module_1039.js getIsGroupOfOneCardConditionSatisfiedAndNewCardsObj. */
export function getIsGroupOfOneCardConditionSatisfiedAndNewCardsObj(
  byId: Record<string, HandCardLayout>,
  dx: number,
  dy: number,
  groupedHand: RummyCard[][],
  draggedId: string,
  shiftState: CardShiftState,
): [boolean, RummyCard[][] | null] {
  const lastOther = getLastCardPropertiesExcludingDraggedCard(byId, groupedHand, draggedId);
  const draggedLayout = byId[draggedId];
  if (!lastOther || !draggedLayout) return [false, null];

  const dragX = draggedLayout.x + dx;
  const lastOtherX = lastOther.x + shiftState.getShift(lastOther.id);
  if (
    Math.abs(dy) <= CONTROLS_HEIGHT &&
    dragX - (lastOtherX + HAND_CARD_W) >= 0.3 * HAND_CARD_W
  ) {
    const next = getNewMyCardObjAfterUserTryToFormSingleCardGroup(groupedHand, draggedId);
    if (next.length <= 6) {
      return [true, next];
    }
  }
  return [false, null];
}

/** Exact port of REA module_1039.js getNewMyCardObjOnDragEnd. */
export function getNewMyCardObjOnDragEnd(
  draggedLayout: HandCardLayout,
  dx: number,
  groupedHand: RummyCard[][],
  byId: Record<string, HandCardLayout>,
  shiftState: CardShiftState,
): RummyCard[][] {
  const dragX = draggedLayout.x + dx;
  const nextGroups: RummyCard[][] = [];
  const matches: Array<{ groupIndex: number }> = [];

  groupedHand.forEach(grp => {
    const nextGrp: RummyCard[] = [];
    grp.forEach(card => {
      if (card.id === draggedLayout.id) return;
      const targetLayout = byId[card.id];
      if (!targetLayout) {
        nextGrp.push(card);
        return;
      }
      const shift = shiftState.getShift(card.id);
      const [side, inBounds] = isPanInCardBoundaries(dragX, targetLayout, shift, true);
      if (inBounds) {
        const targetGroupIdx = nextGroups.length;
        if (side === 'left') {
          nextGrp.push(draggedLayout.card, card);
        } else {
          nextGrp.push(card, draggedLayout.card);
        }
        matches.push({ groupIndex: targetGroupIdx });
      } else {
        nextGrp.push(card);
      }
    });
    if (nextGrp.length > 0) {
      nextGroups.push(nextGrp);
    }
  });

  if (matches.length === 0) {
    return groupedHand;
  }

  if (matches.length > 1) {
    for (let m = 0; m < matches.length - 1; m++) {
      const gIdx = matches[m].groupIndex;
      const idx = nextGroups[gIdx].findIndex(c => c.id === draggedLayout.id);
      if (idx !== -1) {
        nextGroups[gIdx].splice(idx, 1);
      }
    }
  }

  return nextGroups.filter(g => g.length > 0);
}

/** Exact port of REA module_1039.js removeCardIdFromCards. */
export function removeCardIdFromCards(cardId: string, groups: RummyCard[][]): RummyCard[][] {
  return groups
    .map(grp => grp.filter(c => c.id !== cardId))
    .filter(grp => grp.length > 0);
}

/** Exact port of REA module_1039.js getMyCardsObjWithPickedCardObj. */
export function getMyCardsObjWithPickedCardObj(
  groups: RummyCard[][],
  picked: RummyCard,
): RummyCard[][] {
  if (groups.length === 0) return [[{ ...picked, groupIndex: 0 }]];
  const lastIdx = groups.length - 1;
  return groups.map((grp, i) =>
    i === lastIdx ? [...grp, { ...picked, groupIndex: lastIdx }] : grp,
  );
}

/** Exact port of REA module_1039.js isPanCardInTableDeckRange. */
export function isPanCardInTableDeckRange(
  cardScreenX: number,
  cardScreenY: number,
  targetRect: TableDeckRect | null,
  overlapRatio = 0.3,
): boolean {
  if (!targetRect) return false;
  const { x: tx, y: ty, w: tw, h: th } = targetRect;
  return !(
    cardScreenX > tx + tw * (1 - overlapRatio) ||
    cardScreenX + HAND_CARD_W < tx + tw * overlapRatio ||
    cardScreenY > ty + th * (1 - overlapRatio) ||
    cardScreenY + HAND_CARD_H < ty + th * overlapRatio
  );
}

/** Exact port of REA module_1039.js hasCardGroupingDiverged. */
export function hasCardGroupingDiverged(a: RummyCard[], b: RummyCard[]): boolean {
  if (a.length !== b.length) return true;
  return a.some((c, i) => c.id !== b[i].id || c.groupIndex !== b[i].groupIndex);
}

/** Flattens grouped RummyCard[][] back into RummyCard[] with sequential groupIndex. */
export function flattenGroupsToHand(groups: RummyCard[][]): RummyCard[] {
  const flat: RummyCard[] = [];
  groups.forEach((grp, gIdx) => {
    grp.forEach(c => {
      flat.push({ ...c, groupIndex: gIdx });
    });
  });
  return flat;
}
