import React from 'react';
import { StyleSheet, Text, View } from 'react-native';
import { TableSeatDto } from '../store/store';
import { COLORS, FONTS } from '../theme/tokens';
import { PlayerAvatar } from './PlayerAvatar';
import { TurnTimerRing } from './TurnTimer';

interface PlayerSeatProps {
  seat: TableSeatDto;
  isCurrentTurn: boolean;
  isDealer: boolean;
  turnExpiresAt: number | null;
  turnTimerSec?: number;
}

export const PlayerSeat: React.FC<PlayerSeatProps> = ({
  seat,
  isCurrentTurn,
  isDealer,
  turnExpiresAt,
  turnTimerSec,
}) => {
  return (
    <View style={[styles.container, isCurrentTurn && styles.activeTurn]}>
      <View style={styles.avatarWrap}>
        <PlayerAvatar avatarId={seat.avatarId} size={38} />
        <TurnTimerRing expiresAt={turnExpiresAt} totalSec={turnTimerSec} active={isCurrentTurn} size={44} />
        {isDealer && (
          <View style={styles.dealerBadge}>
            <Text style={styles.dealerText}>D</Text>
          </View>
        )}
      </View>

      <Text numberOfLines={1} style={styles.name}>
        {seat.displayName}
      </Text>
      <Text style={styles.chips}>{seat.chips.toLocaleString()}</Text>

      {seat.isDropped && <Text style={styles.droppedTag}>DROPPED</Text>}
      {!seat.isConnected && <Text style={styles.offlineTag}>OFFLINE</Text>}
    </View>
  );
};

const styles = StyleSheet.create({
  container: {
    alignItems: 'center',
    backgroundColor: 'rgba(14, 19, 23, 0.86)',
    borderRadius: 10,
    paddingHorizontal: 8,
    paddingVertical: 5,
    borderWidth: 1,
    borderColor: COLORS.WHITE_12,
    minWidth: 88,
  },
  activeTurn: {
    borderColor: COLORS.SUNGLOW,
    borderWidth: 1.5,
  },
  avatarWrap: {
    position: 'relative',
    width: 44,
    height: 44,
    justifyContent: 'center',
    alignItems: 'center',
  },
  dealerBadge: {
    position: 'absolute',
    right: -2,
    top: -2,
    width: 15,
    height: 15,
    borderRadius: 8,
    backgroundColor: COLORS.SUNGLOW,
    justifyContent: 'center',
    alignItems: 'center',
    borderWidth: 1,
    borderColor: '#000',
  },
  dealerText: {
    fontSize: 8,
    fontWeight: 'bold',
    color: COLORS.TEXT_BLACK,
  },
  name: {
    color: COLORS.TEXT_PRIMARY_SOLID,
    fontFamily: FONTS.BODY_MEDIUM,
    fontSize: 10,
    marginTop: 4,
    maxWidth: 80,
  },
  chips: {
    color: COLORS.SUNGLOW,
    fontSize: 10,
    fontFamily: FONTS.HEADING,
    fontWeight: 'bold',
  },
  droppedTag: {
    color: COLORS.TIMER_RED,
    fontSize: 8,
    fontWeight: 'bold',
    marginTop: 1,
  },
  offlineTag: {
    color: COLORS.TIMER_YELLOW,
    fontSize: 8,
    fontWeight: 'bold',
    marginTop: 1,
  },
});
