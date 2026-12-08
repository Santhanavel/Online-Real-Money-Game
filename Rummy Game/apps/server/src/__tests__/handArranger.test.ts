import { arrangeHand, chooseDiscard } from '../services/handArranger';

let n = 0;
const c = (suit: string, rank: string) =>
  ({ id: `t${n++}`, suit, rank, deckIndex: 0, isPrintedJoker: false }) as any;
const jc = { wildJokerRank: 'K' } as any;

describe('handArranger', () => {
  test('finds a valid show in a shuffled winning hand', () => {
    const hand = [
      c('diamonds', '5'), c('hearts', '3'), c('spades', '9'), c('spades', '6'),
      c('diamonds', '2'), c('hearts', '9'), c('hearts', '4'), c('spades', '5'),
      c('diamonds', '4'), c('diamonds', '9'), c('hearts', '2'), c('spades', '7'),
      c('diamonds', '3'),
    ];
    const res = arrangeHand(hand, jc);
    expect(res.valid).toBe(true);
    expect(res.deadwood).toBe(0);
  });

  test('scores only ungrouped cards once two sequences exist', () => {
    const hand = [
      c('clubs', '2'), c('clubs', '3'), c('clubs', '4'),
      c('hearts', '5'), c('hearts', '6'), c('hearts', '7'),
      c('spades', '9'), c('diamonds', 'J'), c('diamonds', 'Q'), c('clubs', '8'),
      c('spades', '2'), c('hearts', 'J'), c('clubs', 'Q'),
    ];
    const res = arrangeHand(hand, jc);
    expect(res.valid).toBe(false);
    expect(res.deadwood).toBeLessThanOrEqual(59);
  });

  test('uses a wild joker to complete a sequence and declares from 14', () => {
    const hand14 = [
      c('hearts', 'A'), c('hearts', '2'), c('hearts', '3'),
      c('spades', '4'), c('spades', '5'), c('spades', 'K'),
      c('clubs', '7'), c('diamonds', '7'), c('spades', '7'),
      c('diamonds', '9'), c('diamonds', '10'), c('diamonds', 'J'), c('diamonds', 'Q'),
      c('clubs', '2'),
    ];
    const pick = chooseDiscard(hand14, jc);
    expect(pick.after.valid).toBe(true);
    expect(pick.discard.id).toBe(hand14[13].id);
  });

  test('never repeats a card and places a spare joker so the show is valid', () => {
    const hand = [
      c('diamonds', '7'), c('diamonds', '8'), c('diamonds', '9'), c('diamonds', '10'),
      c('clubs', '8'), c('clubs', '9'), c('clubs', '10'),
      c('hearts', '2'), c('diamonds', '2'), c('spades', 'K'),
      c('diamonds', '5'), c('clubs', '5'), c('hearts', 'K'),
    ];
    const res = arrangeHand(hand, jc);
    const ids = res.groups.flatMap(g => g.cards.map((x: any) => x.id));
    expect(ids.length).toBe(13);
    expect(new Set(ids).size).toBe(13);
    expect(res.valid).toBe(true);
  });
});
