import React, { useEffect, useState } from 'react';
import { StyleSheet, Text, View } from 'react-native';
import { getPoolConfig, type LocalMatchState } from '../engine/localBotRummy';
import { getTableSeatLayout, type TableSeatInfo } from '../engine/playerSeatLayout';
import { getRemainingSecondsFromExpiry } from '../engine/tableTimerManager';
import { isTableEnded } from '../store/useAppStore';
import { FONTS } from '../theme/tokens';

interface MiniTableBubbleProps {
  tableId: string;
  match: LocalMatchState;
  isSelected?: boolean;
  variant?: 'mini' | 'lobby';
}

function SeatDot({ seat }: { seat: TableSeatInfo }) {
  const isOut = seat.dropped || seat.eliminated;
  return (
    <View
      style={[
        styles.seatDot,
        seat.isActiveTurn
          ? styles.seatDotActiveTurn
          : isOut
            ? styles.seatDotDropped
            : styles.seatDotPlaying,
      ]}
    />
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
    getRemainingSecondsFromExpiry(match.turnExpiryAt, Date.now(), 25),
  );

  useEffect(() => {
    if (ended || !match.turnExpiryAt) return undefined;
    setSecondsLeft(getRemainingSecondsFromExpiry(match.turnExpiryAt, Date.now(), 25));
    const id = setInterval(() => {
      setSecondsLeft(getRemainingSecondsFromExpiry(match.turnExpiryAt, Date.now(), 25));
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
        : `Deal ${match.dealNumber}`;

  if (variant === 'lobby') {
    const playerCount = (match.maxPlayers ?? 2) === 6 ? '6P' : '2P';
    return (
      <View style={styles.lobbyRow}>
        <View style={[styles.miniOval, isSelected && styles.miniOvalActive]}>
          <View style={styles.topSeatsRow}>
            {rest.map(seat => (
              <SeatDot key={seat.id} seat={seat} />
            ))}
          </View>
          <View style={styles.bottomSeatRow}>
            <SeatDot seat={me} />
          </View>
        </View>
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

  return (
    <View style={styles.miniWrap}>
      <View style={[styles.miniOval, isSelected && styles.miniOvalActive]}>
        <View style={styles.topSeatsRow}>
          {rest.map(seat => (
            <SeatDot key={seat.id} seat={seat} />
          ))}
        </View>
        <View style={styles.bottomSeatRow}>
          <SeatDot seat={me} />
        </View>
      </View>
      <Text style={styles.miniSubLabel} numberOfLines={1}>
        {cfg.label}, ₹{match.entryFeePaise / 100}
      </Text>
    </View>
  );
}

const styles = StyleSheet.create({
  miniWrap: { alignItems: 'center' },
  miniOval: {
    width: 64,
    height: 30,
    borderRadius: 15,
    backgroundColor: '#1F2520',
    borderWidth: 1.5,
    borderColor: 'rgba(255,255,255,0.28)',
    alignItems: 'center',
    justifyContent: 'space-between',
    paddingVertical: 4,
    paddingHorizontal: 6,
  },
  miniOvalActive: {
    borderColor: '#C08C4C',
    backgroundColor: '#164A23',
  },
  topSeatsRow: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'space-evenly',
    width: '100%',
    gap: 3,
  },
  bottomSeatRow: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'center',
  },
  seatDot: {
    width: 6,
    height: 6,
    borderRadius: 3,
  },
  seatDotActiveTurn: {
    backgroundColor: '#3ADAE0',
    borderWidth: 1,
    borderColor: '#FFFFFF',
    opacity: 1,
  },
  seatDotPlaying: {
    backgroundColor: '#FFFFFF',
    opacity: 0.45,
  },
  seatDotDropped: {
    backgroundColor: 'transparent',
    borderWidth: 1,
    borderColor: '#94A3B8',
    opacity: 0.45,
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
