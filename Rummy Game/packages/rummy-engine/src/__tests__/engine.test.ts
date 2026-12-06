import {
  autoGroupHand,
  calculateDropPenalty,
  calculatePointsWinnings,
  classifyMeld,
  createDeck,
  dealHands,
  evaluateHand,
  getVariantDefaults,
  isImpureSequence,
  isPureSequence,
  isValidSet,
  MeldType,
  shuffleDeck,
  VariantType,
} from '../index';
import { Card } from '../types';

const c = (suit: Card['suit'], rank: Card['rank'], id?: string): Card => ({
  id: id ?? `${suit}-${rank}`,
  suit,
  rank,
  deckIndex: 0,
});

describe('@cardculture/rummy-engine', () => {
  test('creates and deals 2 decks with 2 printed jokers', () => {
    const deck = shuffleDeck(createDeck(2, 1));
    expect(deck.length).toBe(106);
    const { hands, openTop, closePile } = dealHands(deck, 6, 13);
    expect(hands.length).toBe(6);
    hands.forEach((h) => expect(h.length).toBe(13));
    expect(openTop).toBeDefined();
    expect(closePile.length).toBe(106 - 6 * 13 - 1);
  });

  test('validates pure sequences including Ace-low and Ace-high', () => {
    expect(isPureSequence([c('spades', 1), c('spades', 2), c('spades', 3)])).toBe(true);
    expect(isPureSequence([c('hearts', 12), c('hearts', 13), c('hearts', 1)])).toBe(true);
    expect(isPureSequence([c('hearts', 13), c('hearts', 1), c('hearts', 2)])).toBe(false);
    expect(isPureSequence([c('hearts', 4), c('hearts', 5), c('joker', 0)])).toBe(false);
  });

  test('validates impure sequences with wild and printed jokers', () => {
    expect(isImpureSequence([c('clubs', 4), c('clubs', 6), c('joker', 0)], 9)).toBe(true);
    expect(isImpureSequence([c('diamonds', 10), c('hearts', 9), c('diamonds', 12)], 9)).toBe(true);
    // Natural wild joker in its own sequence is still a pure sequence
    expect(classifyMeld([c('hearts', 8), c('hearts', 9), c('hearts', 10)], 9)).toBe(MeldType.PURE_SEQUENCE);
  });

  test('validates sets and rejects duplicate suits', () => {
    expect(isValidSet([c('spades', 7), c('hearts', 7), c('clubs', 7)], 2)).toBe(true);
    expect(isValidSet([c('spades', 7), c('hearts', 7), c('spades', 2)], 2)).toBe(true);
    expect(isValidSet([c('spades', 7), c('spades', 7, 'dup'), c('clubs', 7)], 2)).toBe(false);
  });

  test('evaluates valid 13-card declaration and invalid declaration penalty', () => {
    const validGroups = [
      { id: '1', cards: [c('spades', 1), c('spades', 2), c('spades', 3), c('spades', 4)] },
      { id: '2', cards: [c('hearts', 5), c('hearts', 6), c('joker', 0)] },
      { id: '3', cards: [c('clubs', 10), c('diamonds', 10), c('hearts', 10)] },
      { id: '4', cards: [c('spades', 13), c('hearts', 13), c('clubs', 13)] },
    ];
    const ok = evaluateHand(validGroups, 9, 13, 80);
    expect(ok.isValidDeclaration).toBe(true);
    expect(ok.totalPoints).toBe(0);

    // Invalid: no pure sequence
    const noPure = [
      { id: '1', cards: [c('spades', 1), c('spades', 2), c('joker', 0), c('spades', 4)] },
      { id: '2', cards: [c('hearts', 5), c('hearts', 6), c('hearts', 7)] }, // wait this is pure! Let's break it:
      { id: '3', cards: [c('clubs', 10), c('diamonds', 10), c('hearts', 10)] },
      { id: '4', cards: [c('spades', 13), c('hearts', 13), c('clubs', 13)] },
    ];
    noPure[1].cards = [c('hearts', 5), c('hearts', 8), c('hearts', 9)];
    const bad = evaluateHand(noPure, 9, 13, 80);
    expect(bad.isValidDeclaration).toBe(false);
    expect(bad.totalPoints).toBe(80);
  });

  test('drop penalties and points winnings match Indian Rummy rules', () => {
    const p101 = getVariantDefaults(VariantType.POOL_101);
    expect(calculateDropPenalty(0, p101)).toBe(20);
    expect(calculateDropPenalty(2, p101)).toBe(40);
    expect(calculatePointsWinnings([20, 40, 80], 1)).toBe(140);
  });

  test('autoGroupHand preserves all cards', () => {
    const hand = dealHands(createDeck(1, 1), 1, 13).hands[0];
    const groups = autoGroupHand(hand, 5);
    const total = groups.reduce((s, g) => s + g.cards.length, 0);
    expect(total).toBe(13);
  });
});
