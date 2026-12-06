import React, { useEffect, useState } from 'react';
import { StyleSheet, Text, View } from 'react-native';
import Svg, { Circle } from 'react-native-svg';
import { COLORS, FONTS, TIMER_PHASES } from '../theme/tokens';

interface TurnTimerProps {
  expiresAt: number | null;
  totalSec?: number;
  active: boolean;
  size?: number;
}

export const TurnTimerRing: React.FC<TurnTimerProps> = ({
  expiresAt,
  totalSec = 30,
  active,
  size = 46,
}) => {
  const [remaining, setRemaining] = useState(totalSec);

  useEffect(() => {
    if (!active || !expiresAt) {
      setRemaining(0);
      return;
    }
    const update = () => {
      setRemaining(Math.max(0, Math.ceil((expiresAt - Date.now()) / 1000)));
    };
    update();
    const id = setInterval(update, 250);
    return () => clearInterval(id);
  }, [expiresAt, active]);

  if (!active || !expiresAt) return null;

  const color =
    remaining > TIMER_PHASES.mid
      ? COLORS.TIMER_GREEN
      : remaining > TIMER_PHASES.low
      ? COLORS.TIMER_YELLOW
      : COLORS.TIMER_RED;

  const r = (size - 4) / 2;
  const circ = 2 * Math.PI * r;
  const progress = Math.max(0, Math.min(1, remaining / Math.max(1, totalSec)));
  const dashOffset = circ * (1 - progress);

  return (
    <View style={[styles.ringOverlay, { width: size, height: size }]}>
      <Svg width={size} height={size}>
        <Circle cx={size / 2} cy={size / 2} r={r} stroke="rgba(255,255,255,0.18)" strokeWidth={3} fill="none" />
        <Circle
          cx={size / 2}
          cy={size / 2}
          r={r}
          stroke={color}
          strokeWidth={3}
          fill="none"
          strokeDasharray={`${circ} ${circ}`}
          strokeDashoffset={dashOffset}
          strokeLinecap="round"
          transform={`rotate(-90 ${size / 2} ${size / 2})`}
        />
      </Svg>
      <View style={[styles.secPill, { borderColor: color }]}>
        <Text style={[styles.secText, { color }]}>{remaining}s</Text>
      </View>
    </View>
  );
};

export const TurnIndicator: React.FC<{ isMyTurn: boolean; phaseLabel: string }> = ({
  isMyTurn,
  phaseLabel,
}) => (
  <View style={[styles.indicator, isMyTurn ? styles.indicatorActive : styles.indicatorIdle]}>
    <Text style={styles.indicatorText}>
      {isMyTurn ? `YOUR TURN • ${phaseLabel}` : 'OPPONENT TURN'}
    </Text>
  </View>
);

const styles = StyleSheet.create({
  ringOverlay: {
    position: 'absolute',
    justifyContent: 'center',
    alignItems: 'center',
    pointerEvents: 'none',
  },
  secPill: {
    position: 'absolute',
    bottom: -8,
    backgroundColor: 'rgba(0,0,0,0.85)',
    borderRadius: 8,
    paddingHorizontal: 5,
    borderWidth: 1,
  },
  secText: {
    fontFamily: FONTS.MONO,
    fontSize: 9,
    fontWeight: 'bold',
  },
  indicator: {
    paddingHorizontal: 14,
    paddingVertical: 4,
    borderRadius: 12,
    alignSelf: 'center',
  },
  indicatorActive: {
    backgroundColor: 'rgba(121, 254, 12, 0.2)',
    borderWidth: 1,
    borderColor: COLORS.TIMER_GREEN,
  },
  indicatorIdle: {
    backgroundColor: 'rgba(0,0,0,0.45)',
  },
  indicatorText: {
    color: COLORS.TEXT_PRIMARY_SOLID,
    fontFamily: FONTS.BODY_BOLD,
    fontSize: 11,
    fontWeight: '700',
  },
});
