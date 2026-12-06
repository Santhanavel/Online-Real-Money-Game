import React from 'react';
import { Image, type ImageSourcePropType, StyleSheet, Text, View } from 'react-native';
import Svg, { Circle } from 'react-native-svg';
import { COLORS, FONTS } from '../theme/tokens';

interface TurnTimerRingProps {
  secondsRemaining: number;
  totalSeconds: number;
  isExtraTime?: boolean;
  active?: boolean;
  avatarSource?: ImageSourcePropType;
  namePill: string;
}

export function TurnTimerRing({
  secondsRemaining,
  totalSeconds,
  isExtraTime = false,
  active = false,
  avatarSource,
  namePill,
}: TurnTimerRingProps) {
  const size = 48;
  const strokeWidth = 4;
  const radius = (size - strokeWidth) / 2;
  const circumference = 2 * Math.PI * radius;
  const progress = active
    ? Math.max(0, Math.min(1, secondsRemaining / Math.max(1, totalSeconds)))
    : 1;
  const strokeDashoffset = circumference * (1 - progress);
  const ringColor = !active
    ? 'rgba(255,255,255,0.22)'
    : isExtraTime || secondsRemaining <= 5
      ? COLORS.dangerRed
      : secondsRemaining <= 12
        ? '#F5B800'
        : '#22C55E';

  const fillBg = !active
    ? 'rgba(14,17,22,0.9)'
    : isExtraTime || secondsRemaining <= 5
      ? '#450A0A'
      : secondsRemaining <= 12
        ? '#3B2F0B'
        : '#0B3B1E';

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
          ) : avatarSource ? (
            <Image source={avatarSource} style={styles.avatar} />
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
    width: 48,
    height: 48,
    alignItems: 'center',
    justifyContent: 'center',
  },
  center: {
    position: 'absolute',
    alignItems: 'center',
    justifyContent: 'center',
  },
  avatar: {
    width: 38,
    height: 38,
    borderRadius: 19,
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
