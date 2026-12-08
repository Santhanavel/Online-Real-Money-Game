/**
 * RummyLife original table, avatar and logo artwork (SVG).
 */
import React, { memo } from 'react';
import { Image, StyleSheet, View, type StyleProp, type ViewStyle } from 'react-native';
import { AVATAR_IMAGES, FELT_BLUE_IMAGE, ROOM_PALACE_IMAGE } from '../../assets/art';
import { useAppStore } from '../../store/useAppStore';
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

/** Room behind the table: the blurred evening scene, darkened so the table stands out. */
export const TableRoom = memo(function TableRoom() {
  return (
    <View style={StyleSheet.absoluteFill} pointerEvents="none">
      <Image source={ROOM_PALACE_IMAGE} style={StyleSheet.absoluteFill} resizeMode="cover" />
      <View style={[StyleSheet.absoluteFill, { backgroundColor: 'rgba(5,10,26,0.45)' }]} />
    </View>
  );
});

/**
 * Rectangular card table: slim navy rail with gold stitching, blue felt texture,
 * a soft centre light and the RummyLife crest printed on the cloth.
 */
export const TableArt = memo(function TableArt({
  style,
  showLogo = true,
}: {
  style?: StyleProp<ViewStyle>;
  showLogo?: boolean;
}) {
  return (
    <View style={[StyleSheet.absoluteFill, style]} pointerEvents="none">
      <View style={tableStyles.rail}>
        <View style={tableStyles.felt}>
          <Image source={FELT_BLUE_IMAGE} style={StyleSheet.absoluteFill} resizeMode="cover" />
          <Svg width="100%" height="100%" viewBox="0 0 600 300" preserveAspectRatio="none" style={StyleSheet.absoluteFill}>
            <Defs>
              <RadialGradient id="feltLight" gradientUnits="userSpaceOnUse" cx="270" cy="115" r="380" fx="270" fy="115">
                <Stop offset="0" stopColor="#78A0FF" stopOpacity={0.16} />
                <Stop offset="1" stopColor="#030818" stopOpacity={0.45} />
              </RadialGradient>
            </Defs>
            <Rect x="0" y="0" width="600" height="300" fill="url(#feltLight)" />
            <G fill="none" stroke="#D9BC72" strokeLinecap="round">
              <Rect x="10" y="10" width="580" height="280" rx="14" strokeWidth={1} strokeDasharray="3 4" opacity={0.55} />
              <Path d="M22 46 V22 H46 M28 40 V28 H40 M578 46 V22 H554 M572 40 V28 H560 M22 254 V278 H46 M28 260 V272 H40 M578 254 V278 H554 M572 260 V272 H560" strokeWidth={1.6} opacity={0.8} />
              <Ellipse cx="300" cy="150" rx="120" ry="62" strokeWidth={1} opacity={0.22} />
              <Ellipse cx="300" cy="150" rx="104" ry="52" strokeWidth={0.6} opacity={0.18} />
              <Path d="M240 150 C250 120 290 112 300 130 C310 112 350 120 360 150 C350 180 310 188 300 170 C290 188 250 180 240 150 Z" strokeWidth={1} opacity={0.16} />
            </G>
          </Svg>
          {showLogo ? null : null}
        </View>
      </View>
    </View>
  );
});

const tableStyles = StyleSheet.create({
  rail: {
    flex: 1,
    borderRadius: 22,
    backgroundColor: '#0A1430',
    borderWidth: 1,
    borderColor: '#2B3F78',
    padding: 7,
    elevation: 10,
  },
  stitch: {
    position: 'absolute',
    left: 3,
    right: 3,
    top: 3,
    bottom: 3,
    borderRadius: 23,
    borderWidth: 1,
    borderStyle: 'dashed',
    borderColor: 'rgba(232,184,74,0.55)',
  },
  felt: {
    flex: 1,
    borderRadius: 16,
    borderWidth: 2,
    borderColor: '#B8923A',
    overflow: 'hidden',
    backgroundColor: '#12306F',
  },
  crest: {
    position: 'absolute',
    left: 0,
    right: 0,
    top: '38%',
    alignItems: 'center',
    opacity: 0.18,
  },
});

function hash(s: string): number {
  let h = 0;
  for (let i = 0; i < s.length; i++) {
    h = (h * 31 + s.charCodeAt(i)) | 0;
  }
  return Math.abs(h);
}

/**
 * Circular illustrated avatar. Your own avatar is the one you picked in Edit Profile;
 * everyone else gets a stable portrait chosen from their name.
 */
export const AvatarArt = memo(function AvatarArt({
  name,
  size = 44,
  isSelf = false,
  avatarIndex,
}: {
  name: string;
  size?: number;
  isBot?: boolean;
  isSelf?: boolean;
  avatarIndex?: number;
}) {
  const chosen = useAppStore(s => s.avatarIndex);
  const idx = avatarIndex ?? (isSelf ? chosen : hash(name || '?')) % AVATAR_IMAGES.length;
  const ring = Math.max(2, Math.round(size * 0.06));
  return (
    <View
      style={{
        width: size,
        height: size,
        borderRadius: size / 2,
        borderWidth: ring,
        borderColor: isSelf ? '#E8B84A' : '#FFFFFF',
        overflow: 'hidden',
        backgroundColor: '#16244A',
      }}>
      <Image source={AVATAR_IMAGES[idx]} style={{ width: '100%', height: '100%' }} resizeMode="cover" />
    </View>
  );
});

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
