import React, { useEffect, useRef, useState } from 'react';
import { Animated, StyleSheet, Text, Vibration, View } from 'react-native';
import { AvatarArt, TableBackground } from './art/TableArt';
import { getPoolConfig, type LocalMatchState } from '../engine/localBotRummy';
import { getTableSeatLayout, type TableSeatInfo } from '../engine/playerSeatLayout';
import { getRemainingSecondsFromExpiry } from '../engine/tableTimerManager';
import { isTableEnded, useAppStore } from '../store/useAppStore';
import { FONTS } from '../theme/tokens';


interface MiniTableBubbleProps {
  tableId: string;
  match: LocalMatchState;
  isSelected?: boolean;
  variant?: 'mini' | 'lobby';
}

function SeatDot({ seat, compact }: { seat: TableSeatInfo; compact?: boolean }) {
  const isOut = seat.dropped || seat.eliminated;
  const avatarSize = compact ? 10 : 14;
  return (
    <View
      style={[
        styles.seatAvatarWrap,
        {
          width: avatarSize + 4,
          height: avatarSize + 4,
          borderRadius: (avatarSize + 4) / 2,
        },
        seat.isActiveTurn
          ? styles.seatAvatarActive
          : isOut
            ? styles.seatAvatarDropped
            : styles.seatAvatarIdle,
      ]}>
      <View style={{ opacity: isOut ? 0.35 : 1 }}>
        <AvatarArt name={seat.isSelf ? 'You' : String(seat.id)} isBot={!seat.isSelf} isSelf={seat.isSelf} size={avatarSize} />
      </View>
    </View>
  );
}

export function MiniTableBubble({
  tableId,
  match,
  isSelected = false,
  variant = 'mini',
}: MiniTableBubbleProps) {
  const ended = isTableEnded(match);
  const cfg = getPoolConfig(match.mode);
  const { me, rest } = getTableSeatLayout(match, {
    includeEliminated: true,
    playerLimit: cfg.limit,
  });

  const [secondsLeft, setSecondsLeft] = useState(() =>
    getRemainingSecondsFromExpiry(match.turnExpiryAt, Date.now(), 24),
  );

  useEffect(() => {
    if (ended || !match.turnExpiryAt) return undefined;
    setSecondsLeft(getRemainingSecondsFromExpiry(match.turnExpiryAt, Date.now(), 24));
    const id = setInterval(() => {
      setSecondsLeft(getRemainingSecondsFromExpiry(match.turnExpiryAt, Date.now(), 24));
    }, 1000);
    return () => clearInterval(id);
  }, [ended, match.turnExpiryAt]);

  const isPlayerTurn = !ended && match.turn === 'player';
  const statusLabel = ended
    ? 'Ended'
    : match.phase === 'bot_declared'
      ? 'Declare'
      : isPlayerTurn
        ? match.isExtraTime
          ? `Grace • ${secondsLeft}s`
          : `Your Turn ${secondsLeft}s`
        : `Deal ${match.dealNumber} • ${secondsLeft}s`;

  if (variant === 'lobby') {
    const playerCount = `${match.maxPlayers ?? 2}P`;
    return (
      <View style={styles.lobbyRow}>
        <TableBackground showLogo={false} style={[styles.lobbyOval, isSelected && styles.miniOvalActive]}>
          <View style={styles.topSeatsRow}>
            {[...rest]
              .sort((a, b) => a.xPercent - b.xPercent)
              .map(seat => (
                <View key={seat.id} style={{ marginTop: seat.yPercent > 0 ? 4 : 0 }}>
                  <SeatDot seat={seat} />
                </View>
              ))}
          </View>
          <View style={styles.bottomSeatRow}>
            <SeatDot seat={me} />
          </View>
        </TableBackground>
        <View style={styles.lobbyMeta}>
          <Text style={styles.lobbyTitle} numberOfLines={1}>
            {cfg.label} • ₹{match.entryFeePaise / 100} • {playerCount}
          </Text>
          <Text style={styles.lobbySub} numberOfLines={1}>
            #{tableId.slice(-6)} • {statusLabel}
          </Text>
        </View>
      </View>
    );
  }

  // Compact table switcher: a small blue table, no frame and no timer bar.
  // When it's your move on this table, a pulsing gold "YOUR TURN" badge appears.
  return (
    <MiniTable
      pool={cfg.limit}
      ended={ended}
      isSelected={isSelected}
      isPlayerTurn={isPlayerTurn}
      secondsLeft={secondsLeft}
      fee={match.entryFeePaise / 100}
      seats={[...rest].sort((a, b) => a.xPercent - b.xPercent)}
      me={me}
    />
  );
}

const MINI_TABLE_W = 50;
const MINI_TABLE_H = 28;
const MINI_PAD_X = 5;
const MINI_PAD_Y = 5;

function MiniTable({
  pool,
  ended,
  isSelected,
  isPlayerTurn,
  secondsLeft,
  fee,
  seats,
  me,
}: {
  pool: number;
  ended: boolean;
  isSelected: boolean;
  isPlayerTurn: boolean;
  secondsLeft: number;
  fee: number;
  seats: TableSeatInfo[];
  me: TableSeatInfo;
}) {
  const pulse = useRef(new Animated.Value(0)).current;
  useEffect(() => {
    if (!isPlayerTurn) {
      pulse.setValue(0);
      return undefined;
    }
    const loop = Animated.loop(
      Animated.sequence([
        Animated.timing(pulse, { toValue: 1, duration: 600, useNativeDriver: true }),
        Animated.timing(pulse, { toValue: 0, duration: 600, useNativeDriver: true }),
      ]),
    );
    loop.start();
    return () => loop.stop();
  }, [isPlayerTurn, pulse]);

  // Your turn arrived on this (background) table: buzz once if vibration is on.
  const vibrationEnabled = useAppStore(st => st.vibrationEnabled);
  const wasTurn = useRef(isPlayerTurn);
  useEffect(() => {
    if (isPlayerTurn && !wasTurn.current && !isSelected && vibrationEnabled) {
      Vibration.vibrate(250);
    }
    wasTurn.current = isPlayerTurn;
  }, [isPlayerTurn, isSelected, vibrationEnabled]);

  const all = [...seats, me];
  return (
    <View style={styles.miniRoot}>
      <View style={styles.miniTableWrap}>
        <View style={styles.miniTableBox}>
          <View style={[styles.miniRail, isSelected && styles.miniRailSel, ended && { opacity: 0.5 }]}>
            <View style={styles.miniFelt}>
              <Text style={styles.miniPool}>{pool}</Text>
            </View>
          </View>
        </View>
        {/* Seat dots on the same spots as the big table; you at bottom centre. */}
        {all.map(seat => {
          const x = seat.isSelf ? 50 : seat.xPercent;
          const y = seat.isSelf ? 100 : seat.yPercent;
          return (
            <View
              key={seat.id}
              style={[
                styles.dot,
                styles.dotAbs,
                seat.isSelf && styles.dotMe,
                seat.isActiveTurn && styles.dotTurn,
                (seat.dropped || seat.eliminated) && styles.dotOut,
                { left: MINI_PAD_X + (x / 100) * MINI_TABLE_W - 4, top: MINI_PAD_Y + (y / 100) * MINI_TABLE_H - 4 },
              ]}
            />
          );
        })}
      </View>
    </View>
  );
}

const styles = StyleSheet.create({
  miniRoot: { alignItems: 'center', width: 62 },
  badgeSlot: { height: 15, justifyContent: 'flex-end', marginBottom: 2 },
  turnBadge: { backgroundColor: '#E8B84A', borderRadius: 8, paddingHorizontal: 6, paddingVertical: 1 },
  turnBadgeText: { color: '#1A1205', fontFamily: FONTS.bold, fontSize: 8.5 },
  miniTableWrap: { width: 60, height: 38 },
  miniTableBox: { position: 'absolute', left: 5, top: 5, width: 50, height: 28 },
  miniGlow: {
    position: 'absolute', left: -3, right: -3, top: -3, bottom: -3,
    borderRadius: 13, borderWidth: 2.5, borderColor: '#FDE68A',
  },
  miniRail: { width: 50, height: 28, borderRadius: 7, backgroundColor: '#0A1430', padding: 2 },
  miniRailSel: { backgroundColor: '#2B4C9B' },
  miniFelt: {
    flex: 1, borderRadius: 7, backgroundColor: '#12306F', borderWidth: 1,
    borderColor: '#E8B84A', alignItems: 'center', justifyContent: 'center',
  },
  miniPool: { color: '#FFE08A', fontFamily: FONTS.bold, fontSize: 11 },
  miniDots: { flexDirection: 'row', gap: 3, marginTop: 3 },
  tab: {
    alignItems: 'center',
    backgroundColor: 'rgba(11,21,48,0.92)',
    borderRadius: 14,
    borderWidth: 1.5,
    paddingTop: 4,
    paddingBottom: 3,
    paddingHorizontal: 5,
    gap: 2,
  },
  tabSelected: { backgroundColor: 'rgba(22,36,74,0.98)' },
  tabPool: {
    position: 'absolute',
    left: 0,
    right: 0,
    top: 10,
    textAlign: 'center',
    color: '#FFE08A',
    fontFamily: FONTS.bold,
    fontSize: 15,
  },
  dotAbs: { position: 'absolute' },
  dot: { width: 7, height: 7, borderRadius: 4, backgroundColor: '#CBD5E1', borderWidth: 1.5, borderColor: '#0B1530' },
  dotMe: { backgroundColor: '#E8B84A' },
  dotTurn: { backgroundColor: '#5EEAD4', borderColor: '#FFFFFF', transform: [{ scale: 1.3 }] },
  dotOut: { backgroundColor: '#7F1D1D', opacity: 0.6 },
  timerTrack: { width: 74, height: 3, borderRadius: 2, backgroundColor: 'rgba(255,255,255,0.12)', overflow: 'hidden' },
  timerFill: { height: 3, borderRadius: 2 },
  tabLabel: { color: '#CBD5E1', fontFamily: FONTS.semiBold, fontSize: 9, maxWidth: 84 },
  miniWrap: { alignItems: 'center' },
  miniOval: {
    width: 68,
    height: 34,
    borderRadius: 17,
    backgroundColor: '#070E22',
    borderWidth: 1.5,
    borderColor: 'rgba(255,255,255,0.28)',
    alignItems: 'center',
    justifyContent: 'space-between',
    paddingVertical: 3,
    paddingHorizontal: 5,
    overflow: 'hidden',
  },
  miniOvalImg: {
    borderRadius: 15,
  },
  lobbyOval: {
    width: 96,
    height: 46,
    borderRadius: 23,
    backgroundColor: '#070E22',
    borderWidth: 1.5,
    borderColor: 'rgba(255,255,255,0.28)',
    alignItems: 'center',
    justifyContent: 'space-between',
    paddingVertical: 4,
    paddingHorizontal: 7,
    overflow: 'hidden',
  },
  lobbyOvalImg: {
    borderRadius: 21,
  },
  miniOvalActive: {
    borderColor: '#E8B84A',
  },
  topSeatsRow: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'space-evenly',
    width: '100%',
    gap: 2,
  },
  bottomSeatRow: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'center',
  },
  seatAvatarWrap: {
    alignItems: 'center',
    justifyContent: 'center',
    backgroundColor: '#11161C',
  },
  seatAvatarActive: {
    borderWidth: 1.5,
    borderColor: '#5EEAD4',
  },
  seatAvatarIdle: {
    borderWidth: 1,
    borderColor: 'rgba(255,255,255,0.45)',
  },
  seatAvatarDropped: {
    borderWidth: 1,
    borderColor: 'rgba(239,68,68,0.6)',
  },
  miniSubLabel: {
    color: '#CBD5E1',
    fontFamily: FONTS.semiBold,
    fontSize: 9,
    marginTop: 2,
  },
  lobbyRow: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: 8,
  },
  lobbyMeta: {
    justifyContent: 'center',
  },
  lobbyTitle: {
    color: '#FFFFFF',
    fontFamily: FONTS.bold,
    fontSize: 11,
  },
  lobbySub: {
    color: '#93C5FD',
    fontFamily: FONTS.semiBold,
    fontSize: 10,
    marginTop: 1,
  },
});
