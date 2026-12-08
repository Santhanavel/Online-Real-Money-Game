/**
 * RummyLife original badges: trophy, "WON" ribbon, rank-one medal.
 */
import React, { memo } from 'react';
import Svg, { Defs, G, LinearGradient, Path, Rect, Stop, Text as SvgText } from 'react-native-svg';
import { starPath } from './suits';

export const TrophyArt = memo(function TrophyArt({ size = 48 }: { size?: number }) {
  return (
    <Svg width={size} height={size} viewBox="0 0 48 48">
      <Defs>
        <LinearGradient id="trophyGold" x1="0" y1="0" x2="0" y2="1">
          <Stop offset="0" stopColor="#FFE08A" />
          <Stop offset="1" stopColor="#D9982B" />
        </LinearGradient>
      </Defs>
      <Path d="M12 9H5c0 7 3.5 10.5 9 11M36 9h7c0 7-3.5 10.5-9 11" fill="none" stroke="#D9982B" strokeWidth={3} strokeLinecap="round" />
      <Path d="M12 5h24v12c0 7-5.4 12-12 12S12 24 12 17z" fill="url(#trophyGold)" />
      <Path d={starPath(24, 16, 6, 2.6)} fill="#FFFFFF" opacity={0.85} />
      <Rect x={21} y={28} width={6} height={7} fill="#D9982B" />
      <Rect x={14} y={35} width={20} height={6} rx={2} fill="url(#trophyGold)" />
      <Rect x={11} y={41} width={26} height={4} rx={2} fill="#0B1530" />
    </Svg>
  );
});

/** Green ribbon reading WON (or custom label). */
export const WonBadgeArt = memo(function WonBadgeArt({
  width = 42,
  height = 22,
  label = 'WON',
  color = '#1FA463',
}: {
  width?: number;
  height?: number;
  label?: string;
  color?: string;
}) {
  return (
    <Svg width={width} height={height} viewBox="0 0 84 44">
      <Path d="M0 6h84l-8 16 8 16H0l8-16z" fill={color} />
      <Path d="M8 6h68v32H8z" fill="#FFFFFF" opacity={0.12} />
      <SvgText x={42} y={30} fontSize={20} fontFamily="Barlow-Bold" fontWeight="bold" fill="#FFFFFF" textAnchor="middle" letterSpacing={2}>
        {label}
      </SvgText>
    </Svg>
  );
});

/** Lobby tile emblem: fanned cards + pool target number. */
export const ModeEmblemArt = memo(function ModeEmblemArt({
  label,
  accent,
  practice = false,
  width = 64,
  height = 42,
}: {
  label: string;
  accent: string;
  practice?: boolean;
  width?: number;
  height?: number;
}) {
  return (
    <Svg width={width} height={height} viewBox="0 0 96 64">
      {[-18, 0, 18].map((deg, i) => (
        <Rect
          key={deg}
          x={36}
          y={6}
          width={24}
          height={34}
          rx={4}
          fill={i === 1 ? '#FFFFFF' : '#0B1530'}
          stroke={accent}
          strokeWidth={2}
          transform={`rotate(${deg} 48 44)`}
        />
      ))}
      <Path d={starPath(48, 22, 7, 3)} fill={accent} />
      <Rect x={22} y={40} width={52} height={20} rx={10} fill={practice ? '#334155' : accent} />
      <SvgText x={48} y={55} fontSize={15} fontFamily="Barlow-Bold" fontWeight="bold" fill="#FFFFFF" textAnchor="middle">
        {label}
      </SvgText>
    </Svg>
  );
});

/** Full lobby tile artwork: gradient, giant faded number, fanned cards with a star. */
export const ModeTileArt = memo(function ModeTileArt({
  limit,
  accent,
  bg,
  width,
  height,
}: {
  limit: number;
  accent: string;
  bg: string;
  width: number;
  height: number;
}) {
  const gid = `tile-${limit}`;
  return (
    <Svg width={width} height={height} viewBox="0 0 140 170" preserveAspectRatio="none">
      <Defs>
        <LinearGradient id={gid} x1="0" y1="0" x2="0.4" y2="1">
          <Stop offset="0" stopColor={accent} stopOpacity={0.55} />
          <Stop offset="0.45" stopColor={bg} />
          <Stop offset="1" stopColor="#070E22" />
        </LinearGradient>
      </Defs>
      <Rect x={0} y={0} width={140} height={170} rx={18} fill={`url(#${gid})`} />
      {/* Big fanned cards, centred; the pool number sits on the front card. */}
      {[-18, 18].map(deg => (
        <G key={deg} transform={`rotate(${deg} 70 128)`}>
          <Rect x={42} y={34} width={56} height={80} rx={7} fill="#0B1530" stroke={accent} strokeWidth={2} />
          <Rect x={47} y={39} width={46} height={70} rx={5} fill="none" stroke={accent} strokeOpacity={0.45} strokeWidth={1} />
          <Path d={starPath(70, 74, 9, 3.8)} fill={accent} fillOpacity={0.5} />
        </G>
      ))}
      <Rect x={40} y={30} width={60} height={86} rx={8} fill="#FFFFFF" stroke={accent} strokeWidth={2.5} />
      <Rect x={45} y={35} width={50} height={76} rx={5} fill="none" stroke={accent} strokeOpacity={0.35} strokeWidth={1} />
      <Path d={starPath(52, 44, 4.5, 1.9)} fill={accent} />
      <Path d={starPath(88, 102, 4.5, 1.9)} fill={accent} />
      <SvgText
        x={70}
        y={limit >= 100 ? 82 : 85}
        fontSize={limit >= 100 ? 26 : 32}
        fontFamily="Barlow-Bold"
        fontWeight="bold"
        fill={bg}
        textAnchor="middle">
        {limit}
      </SvgText>
      <Rect x={1} y={1} width={138} height={168} rx={17} fill="none" stroke={accent} strokeOpacity={0.7} strokeWidth={2} />
    </Svg>
  );
});
