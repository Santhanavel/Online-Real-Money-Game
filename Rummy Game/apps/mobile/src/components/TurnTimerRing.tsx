import React from 'react';
import { StyleSheet, Text, View } from 'react-native';
import { AvatarArt } from './art/TableArt';
import Svg, { Circle } from 'react-native-svg';
import { COLORS, FONTS } from '../theme/tokens';

interface TurnTimerRingProps {
  secondsRemaining: number;
  totalSeconds: number;
  isExtraTime?: boolean;
  active?: boolean;
  dropped?: boolean;
  /** Name used to render the generated avatar. */
  avatarName?: string;
  isBot?: boolean;
  isSelf?: boolean;
  namePill: string;
}

export function TurnTimerRing({
  secondsRemaining,
  totalSeconds,
  isExtraTime = false,
  active = false,
  dropped = false,
  avatarName,
  isBot = false,
  isSelf = false,
  namePill,
}: TurnTimerRingProps) {
  const size = 54;
  const strokeWidth = 4;
  const radius = (size - strokeWidth) / 2;
  const circumference = 2 * Math.PI * radius;
  const progress = active
    ? Math.max(0, Math.min(1, secondsRemaining / Math.max(1, totalSeconds)))
    : 1;
  const strokeDashoffset = circumference * (1 - progress);
  const ringColor = !active
    ? 'rgba(255,255,255,0.45)'
    : isExtraTime || secondsRemaining <= 5
      ? '#D33132'
      : secondsRemaining <= 12
        ? '#FFCE44'
        : '#5EEAD4';

  const fillBg = active ? '#11161C' : 'rgba(14,17,22,0.9)';

  return (
    <View style={styles.wrapper}>
      <View style={styles.ringBox}>
        <Svg width={size} height={size}>
          <Circle
            cx={size / 2}
            cy={size / 2}
            r={radius}
            stroke="rgba(255,255,255,0.14)"
            strokeWidth={strokeWidth}
            fill={fillBg}
          />
          <Circle
            cx={size / 2}
            cy={size / 2}
            r={radius}
            stroke={ringColor}
            strokeWidth={strokeWidth}
            strokeDasharray={circumference}
            strokeDashoffset={strokeDashoffset}
            strokeLinecap="round"
            fill="none"
            rotation="-90"
            origin={`${size / 2}, ${size / 2}`}
          />
        </Svg>
        <View style={styles.center}>
          {active ? (
            <View style={styles.activeTimeWrap}>
              {isExtraTime ? <Text style={styles.extraTag}>EXTRA</Text> : null}
              <Text style={styles.bigSeconds}>{secondsRemaining}</Text>
            </View>
          ) : avatarName ? (
            <View style={[styles.avatar, dropped && styles.avatarDropped]}>
              <AvatarArt name={avatarName} isBot={isBot} isSelf={isSelf} size={42} />
            </View>
          ) : null}
          {dropped && !active ? (
            <View style={styles.droppedOverlayPill}>
              <Text style={styles.droppedOverlayText}>Dropped</Text>
            </View>
          ) : null}
        </View>
      </View>
      <View style={styles.namePill}>
        <Text style={styles.namePillText} numberOfLines={1}>
          {namePill}
        </Text>
      </View>
    </View>
  );
}

const styles = StyleSheet.create({
  wrapper: {
    alignItems: 'center',
  },
  ringBox: {
    width: 54,
    height: 54,
    alignItems: 'center',
    justifyContent: 'center',
  },
  center: {
    position: 'absolute',
    alignItems: 'center',
    justifyContent: 'center',
  },
  avatar: {
    width: 44,
    height: 44,
    borderRadius: 22,
    alignItems: 'center',
    justifyContent: 'center',
  },
  avatarDropped: {
    opacity: 0.45,
  },
  droppedOverlayPill: {
    position: 'absolute',
    backgroundColor: 'rgba(17,24,39,0.9)',
    borderRadius: 8,
    paddingHorizontal: 5,
    paddingVertical: 1,
    borderWidth: 0.75,
    borderColor: 'rgba(255,255,255,0.25)',
  },
  droppedOverlayText: {
    color: '#E2E8F0',
    fontFamily: FONTS.semiBold,
    fontSize: 7.5,
  },
  activeTimeWrap: {
    alignItems: 'center',
    justifyContent: 'center',
  },
  extraTag: {
    color: '#FCA5A5',
    fontFamily: FONTS.bold,
    fontSize: 7,
    lineHeight: 8,
    letterSpacing: 0.4,
  },
  bigSeconds: {
    color: '#FFFFFF',
    fontFamily: FONTS.bold,
    fontSize: 17,
    lineHeight: 19,
  },
  namePill: {
    marginTop: -7,
    backgroundColor: 'rgba(14,17,22,0.92)',
    paddingHorizontal: 8,
    paddingVertical: 2,
    borderRadius: 10,
    borderWidth: 1,
    borderColor: 'rgba(255,255,255,0.16)',
  },
  namePillText: {
    color: '#FFFFFF',
    fontFamily: FONTS.semiBold,
    fontSize: 9,
  },
});
