/**
 * RummyLife original playing-card artwork, drawn entirely in SVG.
 * Card coordinate space is 100 x 140.
 */
import React, { memo } from 'react';
import Svg, {
  Defs,
  G,
  LinearGradient,
    Path,
  Pattern,
  Rect,
  Stop,
  Image as SvgImage,
  Text as SvgText,
} from 'react-native-svg';
import { CARD_THEMES, type CardThemeId } from '../../theme/tokens';
import { Image } from 'react-native';
import { CARD_BACK_IMAGE, COURT_IMAGES, DECK_BACK_IMAGE, DECK_IMAGES, DECK_JOKER_IMAGES, JOKER_IMAGES, PIP_IMAGES } from '../../assets/art';
import { crownPath, starPath, SuitGlyph, suitColor, type SuitName } from './suits';

const W = 100;
const H = 140;
const FONT = 'Barlow-Bold';

/** Rank + suit index in a corner; a white plate keeps it readable over illustrated art. */
function CornerIndex({ rank, suit, plate }: { rank: string; suit: SuitName; plate: boolean }) {
  const color = suitColor(suit);
  const ten = rank === '10';
  return (
    <G>
      {plate ? <Rect x={2} y={2} width={24} height={46} rx={5} fill="#FFFFFF" opacity={0.92} /> : null}
      <SvgText x={14} y={25} fontSize={ten ? 20 : 25} fontFamily={FONT} fontWeight="bold" fill={color} textAnchor="middle" letterSpacing={ten ? -1.5 : 0}>
        {rank}
      </SvgText>
      <SuitGlyph suit={suit} cx={14} cy={38} size={14} />
    </G>
  );
}

/** Illustrated court card (J/Q/K): full art, gold frame, index in both corners. */
function CourtFace({ rank, suit }: { rank: string; suit: SuitName }) {
  return (
    <G>
      <SvgImage x={0} y={0} width={W} height={H} href={COURT_IMAGES[`${rank}_${suit}`]} preserveAspectRatio="xMidYMid slice" />
      <Rect x={1.5} y={1.5} width={W - 3} height={H - 3} rx={7} fill="none" stroke="#C98E22" strokeWidth={2} />
      <CornerIndex rank={rank} suit={suit} plate />
      <G transform={`rotate(180 ${W / 2} ${H / 2})`}>
        <CornerIndex rank={rank} suit={suit} plate />
      </G>
    </G>
  );
}

/** Number card (A-10): big index, a large suit, and the suit's scenery art in the lower part. */
function NumberFace({ rank, suit }: { rank: string; suit: SuitName }) {
  return (
    <G>
      <SvgImage x={4} y={70} width={W - 8} height={66} href={PIP_IMAGES[suit]} preserveAspectRatio="xMidYMid slice" opacity={0.9} />
      <CornerIndex rank={rank} suit={suit} plate={false} />
      <SuitGlyph suit={suit} cx={62} cy={42} size={rank === 'A' ? 48 : 38} />
    </G>
  );
}

function JokerFace({ variant }: { variant: number }) {
  const letters = 'JOKER'.split('');
  return (
    <G>
      <SvgImage x={0} y={0} width={W} height={H} href={JOKER_IMAGES[variant % JOKER_IMAGES.length]} preserveAspectRatio="xMidYMid slice" />
      <Rect x={1.5} y={1.5} width={W - 3} height={H - 3} rx={7} fill="none" stroke="#C98E22" strokeWidth={2} />
      <Rect x={2} y={2} width={20} height={70} rx={5} fill="#FFFFFF" opacity={0.9} />
      {letters.map((ch, i) => (
        <SvgText key={i} x={12} y={16 + i * 13} fontSize={12} fontFamily={FONT} fontWeight="bold" fill={SUIT_RED_OR(i)} textAnchor="middle">
          {ch}
        </SvgText>
      ))}
    </G>
  );
}

function SUIT_RED_OR(i: number): string {
  return i % 2 === 0 ? '#D7263D' : '#14161F';
}

export const CardFaceArt = memo(function CardFaceArt({
  suit,
  rank,
  width,
  height,
  jokerVariant = 0,
}: {
  suit: SuitName | 'joker';
  rank: string;
  themeId?: CardThemeId;
  width: number;
  height: number;
  /** 0 = dragon joker, 1 = phoenix joker. */
  jokerVariant?: number;
}) {
  const isJoker = suit === 'joker' || rank === 'JOKER' || rank === 'JK' || rank === 'PJ';
  const source = isJoker
    ? DECK_JOKER_IMAGES[jokerVariant % DECK_JOKER_IMAGES.length]
    : DECK_IMAGES[`${rank}_${suit}`];
  return <Image source={source} style={{ width, height }} resizeMode="stretch" />;
});

export const CardBackArt = memo(function CardBackArt({
  width,
  height,
}: {
  themeId?: CardThemeId;
  width: number;
  height: number;
}) {
  return <Image source={DECK_BACK_IMAGE} style={{ width, height }} resizeMode="stretch" />;
});

/** Small badge marking a wild joker (replaces the old extracted hat image). */
export function WildJokerBadgeArt({ size = 16 }: { size?: number }) {
  return (
    <Svg width={size} height={size} viewBox="0 0 20 20">
      <Rect x={0.5} y={0.5} width={19} height={19} rx={9.5} fill="#5B2A86" stroke="#F4C04E" strokeWidth={1.2} />
      <Path d={starPath(10, 10.6, 6.6, 2.8)} fill="#F4C04E" />
    </Svg>
  );
}
