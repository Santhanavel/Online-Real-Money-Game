/**
 * RummyLife original table, avatar and logo artwork (SVG).
 */
import React, { memo } from 'react';
import { StyleSheet, View, type StyleProp, type ViewStyle } from 'react-native';
import Svg, {
  Circle,
  Defs,
  Ellipse,
  G,
  LinearGradient,
  Path,
  RadialGradient,
  Rect,
  Stop,
  Text as SvgText,
  TSpan,
} from 'react-native-svg';
import { crownPath, SuitGlyph } from './suits';

export const TABLE_ASPECT = 2.58;

/** Oval card table: wooden-navy rail, gold inlay, teal felt. Fills its container. */
export const TableArt = memo(function TableArt({
  style,
  showLogo = true,
}: {
  style?: StyleProp<ViewStyle>;
  showLogo?: boolean;
}) {
  const vw = 1000;
  const vh = 1000 / TABLE_ASPECT;
  const cx = vw / 2;
  const cy = vh / 2;
  return (
    <View style={[StyleSheet.absoluteFill, style]} pointerEvents="none">
      <Svg width="100%" height="100%" viewBox={`0 0 ${vw} ${vh}`} preserveAspectRatio="none">
        <Defs>
          <LinearGradient id="rail" x1="0" y1="0" x2="0" y2="1">
            <Stop offset="0" stopColor="#2A3352" />
            <Stop offset="0.5" stopColor="#151B30" />
            <Stop offset="1" stopColor="#0A0E1C" />
          </LinearGradient>
          <RadialGradient id="felt" cx="50%" cy="45%" rx="55%" ry="60%">
            <Stop offset="0" stopColor="#1C8C83" />
            <Stop offset="0.65" stopColor="#0F5F5C" />
            <Stop offset="1" stopColor="#083B3C" />
          </RadialGradient>
        </Defs>
        <Ellipse cx={cx} cy={cy + 6} rx={cx - 4} ry={cy - 4} fill="#000" opacity={0.35} />
        <Ellipse cx={cx} cy={cy} rx={cx - 8} ry={cy - 10} fill="url(#rail)" />
        <Ellipse cx={cx} cy={cy} rx={cx - 34} ry={cy - 34} fill="none" stroke="#E8B84A" strokeWidth={3} opacity={0.85} />
        <Ellipse cx={cx} cy={cy} rx={cx - 42} ry={cy - 42} fill="url(#felt)" />
        <Ellipse cx={cx} cy={cy} rx={cx - 120} ry={cy - 95} fill="none" stroke="#FFFFFF" strokeOpacity={0.07} strokeWidth={2} />
        {showLogo && (
          <G opacity={0.16}>
            <Path d={crownPath(cx, cy - 34, 70)} fill="#FFFFFF" />
            <SvgText x={cx} y={cy + 30} fontSize={44} fontFamily="Barlow-Bold" fontWeight="bold" fill="#FFFFFF" textAnchor="middle" letterSpacing={8}>
              RUMMYLIFE
            </SvgText>
          </G>
        )}
      </Svg>
    </View>
  );
});

const AVATAR_PALETTE = [
  ['#FF8A5B', '#C2410C'],
  ['#5BC0EB', '#1D4E89'],
  ['#9BC53D', '#3F6212'],
  ['#E55381', '#831843'],
  ['#F4C04E', '#92400E'],
  ['#A78BFA', '#4C1D95'],
];

function hash(s: string): number {
  let h = 0;
  for (let i = 0; i < s.length; i++) {
    h = (h * 31 + s.charCodeAt(i)) | 0;
  }
  return Math.abs(h);
}

/** Circular avatar with initials. Colour is stable per name. Bots get a visor glyph. */
export const AvatarArt = memo(function AvatarArt({
  name,
  size = 44,
  isBot = false,
  isSelf = false,
}: {
  name: string;
  size?: number;
  isBot?: boolean;
  isSelf?: boolean;
}) {
  const [light, dark] = AVATAR_PALETTE[hash(name || '?') % AVATAR_PALETTE.length];
  const initials = (name || '?')
    .split(/\s+/)
    .filter(Boolean)
    .slice(0, 2)
    .map(p => p[0]!.toUpperCase())
    .join('');
  const gid = `av-${light.slice(1)}`;
  return (
    <Svg width={size} height={size} viewBox="0 0 100 100">
      <Defs>
        <LinearGradient id={gid} x1="0" y1="0" x2="1" y2="1">
          <Stop offset="0" stopColor={light} />
          <Stop offset="1" stopColor={dark} />
        </LinearGradient>
      </Defs>
      <Circle cx={50} cy={50} r={48} fill={`url(#${gid})`} stroke={isSelf ? '#E8B84A' : '#FFFFFF'} strokeWidth={isSelf ? 5 : 3} />
      {isBot ? (
        <G>
          <Rect x={26} y={30} width={48} height={36} rx={12} fill="#0B1530" opacity={0.85} />
          <Circle cx={40} cy={48} r={6} fill="#5EEAD4" />
          <Circle cx={60} cy={48} r={6} fill="#5EEAD4" />
          <Rect x={47} y={18} width={6} height={12} rx={3} fill="#0B1530" opacity={0.85} />
          <Rect x={36} y={72} width={28} height={6} rx={3} fill="#0B1530" opacity={0.6} />
        </G>
      ) : (
        <SvgText x={50} y={63} fontSize={38} fontFamily="Barlow-Bold" fontWeight="bold" fill="#FFFFFF" textAnchor="middle">
          {initials || '?'}
        </SvgText>
      )}
    </Svg>
  );
});

/** RummyLife wordmark with crown + spade emblem. */
export const BrandLogo = memo(function BrandLogo({
  width = 220,
  compact = false,
}: {
  width?: number;
  compact?: boolean;
}) {
  if (compact) {
    return (
      <Svg width={width} height={width} viewBox="0 0 100 100">
        <Circle cx={50} cy={50} r={47} fill="#0B1530" stroke="#E8B84A" strokeWidth={4} />
        <Path d={crownPath(50, 34, 40)} fill="#E8B84A" />
        <SuitGlyph suit="spades" cx={50} cy={64} size={34} color="#FFFFFF" />
      </Svg>
    );
  }
  const h = width * 0.3;
  return (
    <Svg width={width} height={h} viewBox="0 0 300 90">
      <Defs>
        <LinearGradient id="logoGold" x1="0" y1="0" x2="0" y2="1">
          <Stop offset="0" stopColor="#FFE08A" />
          <Stop offset="1" stopColor="#D9982B" />
        </LinearGradient>
      </Defs>
      <Circle cx={45} cy={45} r={40} fill="#0B1530" stroke="url(#logoGold)" strokeWidth={4} />
      <Path d={crownPath(45, 31, 36)} fill="url(#logoGold)" />
      <SuitGlyph suit="spades" cx={45} cy={57} size={30} color="#FFFFFF" />
      <SvgText x={96} y={52} fontSize={38} fontFamily="Barlow-Bold" fontWeight="bold" fill="#FFFFFF" letterSpacing={1}>
        Rummy
        <TSpan fill="url(#logoGold)">Life</TSpan>
      </SvgText>
      <SvgText x={98} y={76} fontSize={13} fontFamily="Barlow-Medium" fill="#9FB3D1" letterSpacing={5}>
        POOL RUMMY
      </SvgText>
    </Svg>
  );
});

/** Drop-in replacement for an ImageBackground that used the old table image. */
export function TableBackground({
  style,
  children,
  testID,
  showLogo = true,
}: {
  style?: StyleProp<ViewStyle>;
  children?: React.ReactNode;
  testID?: string;
  showLogo?: boolean;
}) {
  return (
    <View style={style} testID={testID}>
      <TableArt showLogo={showLogo} />
      {children}
    </View>
  );
}
