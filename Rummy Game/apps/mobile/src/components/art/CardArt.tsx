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
  Text as SvgText,
} from 'react-native-svg';
import { CARD_THEMES, type CardThemeId } from '../../theme/tokens';
import { crownPath, starPath, SuitGlyph, suitColor, type SuitName } from './suits';

const W = 100;
const H = 140;
const FONT = 'Barlow-Bold';

/**
 * Classic rummy face: one big index in the top-left (readable when the hand is
 * fanned), a small suit under it, and a large suit bottom-right. Court cards get
 * a gold emblem so they stand out at a glance.
 */
function ClassicFace({ rank, suit }: { rank: string; suit: SuitName }) {
  const color = suitColor(suit);
  const ten = rank === '10';
  const court = rank === 'J' || rank === 'Q' || rank === 'K';
  return (
    <G>
      <SvgText
        x={ten ? 24 : 21}
        y={40}
        fontSize={ten ? 34 : 40}
        fontFamily={FONT}
        fontWeight="bold"
        fill={color}
        textAnchor="middle"
        letterSpacing={ten ? -2 : 0}>
        {rank}
      </SvgText>
      <SuitGlyph suit={suit} cx={21} cy={58} size={22} />
      {court ? (
        <G>
          <Path d={crownPath(68, 30, 34)} fill="#E5A91A" stroke={color} strokeWidth={1.4} />
          {rank === 'Q' && <Path d={starPath(68, 30, 5, 2.2)} fill="#FFFFFF" />}
          {rank === 'J' && <Path d={starPath(68, 31, 6, 2.6)} fill={color} />}
        </G>
      ) : null}
      <SuitGlyph suit={suit} cx={64} cy={100} size={rank === 'A' ? 62 : 52} />
    </G>
  );
}

function JokerFace() {
  const theme = CARD_THEMES.classic;
  const letters = 'JOKER'.split('');
  return (
    <G>
      <Rect x={8} y={8} width={84} height={124} rx={7} fill="none" stroke={theme.backAccent} strokeWidth={2} />
      {letters.map((ch, i) => (
        <SvgText key={i} x={16} y={24 + i * 13} fontSize={12} fontFamily={FONT} fontWeight="bold" fill={SUIT_RED_OR(i)} textAnchor="middle">
          {ch}
        </SvgText>
      ))}
      <Path d={starPath(55, 64, 26, 11)} fill={theme.backBg} />
      <Path d={starPath(55, 64, 15, 6.5)} fill={theme.backAccent} />
      <Path d={starPath(55, 64, 6, 2.6)} fill="#FFFFFF" />
      <Path d={starPath(36, 104, 7, 3)} fill={SUIT_RED_OR(0)} />
      <Path d={starPath(74, 108, 5, 2.2)} fill={SUIT_RED_OR(1)} />
      <SvgText x={55} y={124} fontSize={11} fontFamily={FONT} fontWeight="bold" fill={theme.backBg} textAnchor="middle" letterSpacing={2}>
        RUMMYLIFE
      </SvgText>
    </G>
  );
}

function SUIT_RED_OR(i: number): string {
  return i % 2 === 0 ? '#D7263D' : '#14161F';
}

export const CardFaceArt = memo(function CardFaceArt({
  suit,
  rank,
  themeId = 'classic',
  width,
  height,
}: {
  suit: SuitName | 'joker';
  rank: string;
  themeId?: CardThemeId;
  width: number;
  height: number;
}) {
  const theme = CARD_THEMES.classic;
  const isJoker = suit === 'joker' || rank === 'JOKER' || rank === 'JK';
  return (
    <Svg width={width} height={height} viewBox={`0 0 ${W} ${H}`} preserveAspectRatio="none">
      <Rect x={0} y={0} width={W} height={H} rx={8} fill={theme.faceBg} />
      {isJoker ? (
        <JokerFace />
      ) : (
        <ClassicFace rank={rank} suit={suit as SuitName} />
      )}
    </Svg>
  );
});

export const CardBackArt = memo(function CardBackArt({
  themeId = 'classic',
  width,
  height,
}: {
  themeId?: CardThemeId;
  width: number;
  height: number;
}) {
  const theme = CARD_THEMES.classic;
  const pid = 'lattice-classic';
  return (
    <Svg width={width} height={height} viewBox={`0 0 ${W} ${H}`} preserveAspectRatio="none">
      <Defs>
        <Pattern id={pid} x={0} y={0} width={12} height={12} patternUnits="userSpaceOnUse">
          <Path d="M6 0L12 6L6 12L0 6Z" fill="none" stroke={theme.backAccent} strokeOpacity={0.45} strokeWidth={0.9} />
          <Path d="M6 4.5L7.5 6L6 7.5L4.5 6Z" fill={theme.backAccent} fillOpacity={0.5} />
        </Pattern>
      </Defs>
      <Rect x={0} y={0} width={W} height={H} rx={8} fill="#FFFFFF" />
      <Rect x={5} y={5} width={90} height={130} rx={6} fill={theme.backBg} />
      <Rect x={5} y={5} width={90} height={130} rx={6} fill={`url(#${pid})`} />
      <Rect x={9} y={9} width={82} height={122} rx={5} fill="none" stroke={theme.backAccent} strokeWidth={1.4} />
      <G>
        <Rect x={26} y={50} width={48} height={40} rx={20} fill={theme.backBg} stroke={theme.backAccent} strokeWidth={1.6} />
        <Path d={crownPath(50, 63, 18)} fill={theme.backAccent} />
        <SvgText x={50} y={84} fontSize={13} fontFamily={FONT} fontWeight="bold" fill={theme.backAccent} textAnchor="middle" letterSpacing={1}>
          RL
        </SvgText>
      </G>
    </Svg>
  );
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
