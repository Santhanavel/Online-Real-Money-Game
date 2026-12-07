import React, { useEffect, useState } from 'react';
import { StyleSheet, Text, View } from 'react-native';
import { AvatarArt, TableBackground } from './art/TableArt';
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
    const playerCount = (match.maxPlayers ?? 2) === 6 ? '6P' : '2P';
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

  return (
    <View style={styles.miniWrap}>
      <TableBackground showLogo={false} style={[styles.miniOval, isSelected && styles.miniOvalActive]}>
        <View style={styles.topSeatsRow}>
          {[...rest]
            .sort((a, b) => a.xPercent - b.xPercent)
            .map(seat => (
              <SeatDot key={seat.id} seat={seat} compact />
            ))}
        </View>
        <View style={styles.bottomSeatRow}>
          <SeatDot seat={me} compact />
        </View>
      </TableBackground>
      <Text style={styles.miniSubLabel} numberOfLines={1}>
        {cfg.label}, ₹{match.entryFeePaise / 100}
      </Text>
    </View>
  );
}

const styles = StyleSheet.create({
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
