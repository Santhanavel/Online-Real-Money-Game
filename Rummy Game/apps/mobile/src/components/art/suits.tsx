/**
 * RummyLife original suit glyphs.
 * Every path is authored on a 20x20 grid so it can be scaled with a <G transform>.
 */
import React from 'react';
import { Circle, G, Path } from 'react-native-svg';

export type SuitName = 'spades' | 'hearts' | 'diamonds' | 'clubs';

export const SUIT_RED = '#D7263D';
export const SUIT_BLACK = '#14161F';

export function suitColor(suit: SuitName | 'joker'): string {
  return suit === 'hearts' || suit === 'diamonds' ? SUIT_RED : SUIT_BLACK;
}

const HEART =
  'M10 18.2C10 18.2 1.2 12.4 1.2 6.6C1.2 3.6 3.5 1.6 6.1 1.6C8 1.6 9.3 2.7 10 4C10.7 2.7 12 1.6 13.9 1.6C16.5 1.6 18.8 3.6 18.8 6.6C18.8 12.4 10 18.2 10 18.2Z';
const DIAMOND = 'M10 0.8L17.6 10L10 19.2L2.4 10Z';
const SPADE =
  'M10 0.8C10 0.8 1.2 7.6 1.2 12.1C1.2 14.8 3.3 16.5 5.6 16.5C7.3 16.5 8.5 15.7 9.2 14.6L8 19.2H12L10.8 14.6C11.5 15.7 12.7 16.5 14.4 16.5C16.7 16.5 18.8 14.8 18.8 12.1C18.8 7.6 10 0.8 10 0.8Z';
const CLUB_STEM = 'M9.1 11L7.6 19.2H12.4L10.9 11Z';

/** Draws a suit glyph centred on (cx, cy) with the given size (px in parent coords). */
export function SuitGlyph({
  suit,
  cx,
  cy,
  size,
  color,
  rotate = 0,
}: {
  suit: SuitName;
  cx: number;
  cy: number;
  size: number;
  color?: string;
  rotate?: number;
}) {
  const s = size / 20;
  const fill = color ?? suitColor(suit);
  const transform = `translate(${cx} ${cy}) rotate(${rotate}) scale(${s}) translate(-10 -10)`;
  return (
    <G transform={transform}>
      {suit === 'hearts' && <Path d={HEART} fill={fill} />}
      {suit === 'diamonds' && <Path d={DIAMOND} fill={fill} />}
      {suit === 'spades' && <Path d={SPADE} fill={fill} />}
      {suit === 'clubs' && (
        <>
          <Circle cx={10} cy={5.4} r={4.3} fill={fill} />
          <Circle cx={5.1} cy={11.2} r={4.3} fill={fill} />
          <Circle cx={14.9} cy={11.2} r={4.3} fill={fill} />
          <Path d={CLUB_STEM} fill={fill} />
        </>
      )}
    </G>
  );
}

/** Five-point star centred on (cx, cy). */
export function starPath(cx: number, cy: number, outer: number, inner: number, points = 5): string {
  let d = '';
  for (let i = 0; i < points * 2; i++) {
    const r = i % 2 === 0 ? outer : inner;
    const a = (Math.PI / points) * i - Math.PI / 2;
    const x = cx + r * Math.cos(a);
    const y = cy + r * Math.sin(a);
    d += `${i === 0 ? 'M' : 'L'}${x.toFixed(2)} ${y.toFixed(2)}`;
  }
  return `${d}Z`;
}

/** Simple three-point crown centred on (cx, cy), width w. */
export function crownPath(cx: number, cy: number, w: number): string {
  const h = w * 0.62;
  const l = cx - w / 2;
  const t = cy - h / 2;
  return [
    `M${l} ${t + h}`,
    `L${l + w * 0.06} ${t + h * 0.18}`,
    `L${l + w * 0.3} ${t + h * 0.55}`,
    `L${cx} ${t}`,
    `L${l + w * 0.7} ${t + h * 0.55}`,
    `L${l + w * 0.94} ${t + h * 0.18}`,
    `L${l + w} ${t + h}`,
    'Z',
  ].join(' ');
}
