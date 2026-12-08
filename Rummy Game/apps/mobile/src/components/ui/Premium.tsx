/**
 * RummyLife premium UI kit: backdrop, header, panels, icon badges and buttons.
 */
import React from 'react';
import {
  Pressable,
  StyleSheet,
  Text,
  View,
  type StyleProp,
  type ViewStyle,
} from 'react-native';
import { useSafeAreaInsets } from 'react-native-safe-area-context';
import Svg, { Defs, LinearGradient, RadialGradient, Rect, Stop, Circle } from 'react-native-svg';
import { GameIcon, type GameIconName } from '../art/GameIcon';
import { FONTS } from '../../theme/tokens';

export const UI = {
  bg: '#070E22',
  panel: '#0F1A38',
  panelHi: '#16244A',
  border: 'rgba(255,255,255,0.10)',
  gold: '#E8B84A',
  goldDeep: '#D9982B',
  text: '#FFFFFF',
  muted: '#9FB3D1',
  teal: '#2DD4BF',
  coral: '#FF7A59',
  green: '#2EC27E',
};

/** Full-screen navy backdrop with soft gold & teal glows. */
export function Backdrop() {
  return (
    <View style={StyleSheet.absoluteFill} pointerEvents="none">
      {/* Fixed 100x100 user space so the radial glows render as soft circles on Android. */}
      <Svg width="100%" height="100%" viewBox="0 0 100 100" preserveAspectRatio="none">
        <Defs>
          <LinearGradient id="bgGrad" x1="0" y1="0" x2="0" y2="1">
            <Stop offset="0" stopColor="#0B1530" />
            <Stop offset="1" stopColor="#050A1A" />
          </LinearGradient>
          <RadialGradient id="glowGold" gradientUnits="userSpaceOnUse" cx="88" cy="0" r="60" fx="88" fy="0">
            <Stop offset="0" stopColor="#E8B84A" stopOpacity={0.18} />
            <Stop offset="1" stopColor="#E8B84A" stopOpacity={0} />
          </RadialGradient>
          <RadialGradient id="glowTeal" gradientUnits="userSpaceOnUse" cx="5" cy="100" r="60" fx="5" fy="100">
            <Stop offset="0" stopColor="#2DD4BF" stopOpacity={0.14} />
            <Stop offset="1" stopColor="#2DD4BF" stopOpacity={0} />
          </RadialGradient>
        </Defs>
        <Rect x="0" y="0" width="100" height="100" fill="url(#bgGrad)" />
        <Rect x="0" y="0" width="100" height="100" fill="url(#glowGold)" />
        <Rect x="0" y="0" width="100" height="100" fill="url(#glowTeal)" />
      </Svg>
    </View>
  );
}

export function Screen({
  children,
  testID,
  style,
}: {
  children: React.ReactNode;
  testID?: string;
  style?: StyleProp<ViewStyle>;
}) {
  const insets = useSafeAreaInsets();
  return (
    <View style={styles.root} testID={testID}>
      <Backdrop />
      <View
        style={[
          styles.safe,
          {
            paddingTop: insets.top + 8,
            paddingBottom: insets.bottom + 8,
            paddingLeft: insets.left + 18,
            paddingRight: insets.right + 18,
          },
          style,
        ]}>
        {children}
      </View>
    </View>
  );
}

export function ScreenHeader({
  title,
  subtitle,
  onBack,
  right,
}: {
  title: string;
  subtitle?: string;
  onBack?: () => void;
  right?: React.ReactNode;
}) {
  return (
    <View style={styles.header}>
      {onBack ? (
        <Pressable style={styles.backBtn} onPress={onBack} hitSlop={10}>
          <GameIcon name="back" size={18} />
        </Pressable>
      ) : null}
      <View style={styles.headerText}>
        <Text style={styles.title}>{title}</Text>
        {subtitle ? <Text style={styles.subtitle}>{subtitle}</Text> : null}
      </View>
      {right}
    </View>
  );
}

export function Panel({
  children,
  style,
  glow,
}: {
  children: React.ReactNode;
  style?: StyleProp<ViewStyle>;
  glow?: string;
}) {
  return <View style={[styles.panel, glow ? { borderColor: glow } : null, style]}>{children}</View>;
}

/** Round gradient badge holding an icon. */
export function IconBadge({
  name,
  size = 44,
  from = '#1C2B57',
  to = '#0B1530',
  color = UI.gold,
  ring = UI.gold,
}: {
  name: GameIconName;
  size?: number;
  from?: string;
  to?: string;
  color?: string;
  ring?: string;
}) {
  const id = `ib-${from.slice(1)}-${to.slice(1)}`;
  return (
    <View style={{ width: size, height: size, alignItems: 'center', justifyContent: 'center' }}>
      <Svg width={size} height={size} style={StyleSheet.absoluteFill}>
        <Defs>
          <LinearGradient id={id} x1="0" y1="0" x2="1" y2="1">
            <Stop offset="0" stopColor={from} />
            <Stop offset="1" stopColor={to} />
          </LinearGradient>
        </Defs>
        <Circle cx={size / 2} cy={size / 2} r={size / 2 - 1.5} fill={`url(#${id})`} stroke={ring} strokeOpacity={0.6} strokeWidth={1.5} />
      </Svg>
      <GameIcon name={name} size={size * 0.5} color={color} />
    </View>
  );
}

export function GoldButton({
  label,
  onPress,
  icon,
  style,
  disabled,
}: {
  label: string;
  onPress: () => void;
  icon?: GameIconName;
  style?: StyleProp<ViewStyle>;
  disabled?: boolean;
}) {
  return (
    <Pressable
      onPress={onPress}
      disabled={disabled}
      style={({ pressed }) => [styles.goldBtn, pressed && styles.pressed, disabled && styles.disabled, style]}>
      {icon ? <GameIcon name={icon} size={16} color="#0B1530" /> : null}
      <Text style={styles.goldBtnText}>{label}</Text>
    </Pressable>
  );
}

export function GhostButton({
  label,
  onPress,
  icon,
  style,
}: {
  label: string;
  onPress: () => void;
  icon?: GameIconName;
  style?: StyleProp<ViewStyle>;
}) {
  return (
    <Pressable onPress={onPress} style={({ pressed }) => [styles.ghostBtn, pressed && styles.pressed, style]}>
      {icon ? <GameIcon name={icon} size={16} /> : null}
      <Text style={styles.ghostBtnText}>{label}</Text>
    </Pressable>
  );
}

export function BalancePill({ amountInr }: { amountInr: string }) {
  return (
    <View style={styles.balancePill}>
      <GameIcon name="coins" size={16} color={UI.gold} />
      <Text style={styles.balanceText}>₹{amountInr}</Text>
    </View>
  );
}

const styles = StyleSheet.create({
  root: { flex: 1, backgroundColor: UI.bg },
  safe: { flex: 1, paddingHorizontal: 18, paddingTop: 8, paddingBottom: 8 },
  header: { flexDirection: 'row', alignItems: 'center', gap: 12, marginBottom: 10 },
  backBtn: {
    width: 36,
    height: 36,
    borderRadius: 18,
    backgroundColor: 'rgba(255,255,255,0.08)',
    borderWidth: 1,
    borderColor: UI.border,
    alignItems: 'center',
    justifyContent: 'center',
  },
  headerText: { flex: 1 },
  title: { color: UI.text, fontFamily: FONTS.bold, fontSize: 20, letterSpacing: 0.3 },
  subtitle: { color: UI.muted, fontFamily: FONTS.medium, fontSize: 11, marginTop: 1 },
  panel: {
    backgroundColor: 'rgba(15,26,56,0.92)',
    borderRadius: 18,
    borderWidth: 1,
    borderColor: UI.border,
    padding: 14,
  },
  goldBtn: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'center',
    gap: 6,
    backgroundColor: UI.gold,
    borderRadius: 14,
    paddingHorizontal: 18,
    paddingVertical: 11,
  },
  goldBtnText: { color: '#0B1530', fontFamily: FONTS.bold, fontSize: 14, letterSpacing: 0.4 },
  ghostBtn: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'center',
    gap: 6,
    backgroundColor: 'rgba(255,255,255,0.07)',
    borderWidth: 1,
    borderColor: UI.border,
    borderRadius: 14,
    paddingHorizontal: 16,
    paddingVertical: 10,
  },
  ghostBtnText: { color: UI.text, fontFamily: FONTS.bold, fontSize: 13 },
  pressed: { transform: [{ scale: 0.97 }], opacity: 0.9 },
  disabled: { opacity: 0.5 },
  balancePill: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: 6,
    borderWidth: 1,
    borderColor: UI.gold,
    borderRadius: 20,
    paddingHorizontal: 12,
    paddingVertical: 6,
    backgroundColor: 'rgba(232,184,74,0.08)',
  },
  balanceText: { color: UI.gold, fontFamily: FONTS.bold, fontSize: 14 },
});
