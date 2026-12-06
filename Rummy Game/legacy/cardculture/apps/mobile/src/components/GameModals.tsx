import React from 'react';
import { Modal, ScrollView, StyleSheet, Text, TouchableOpacity, View } from 'react-native';
import LinearGradient from 'react-native-linear-gradient';
import { TableStateDto } from '../store/store';
import { COLORS, FONTS } from '../theme/tokens';
import { PlayingCard } from './PlayingCard';

export const TableWaitingScreen: React.FC<{
  table: TableStateDto;
  onLeave: () => void;
  onAddBot?: () => void;
}> = ({ table, onLeave, onAddBot }) => {
  return (
    <View style={styles.waitingWrap}>
      <LinearGradient colors={[...COLORS.POPUP_GRADIENT]} style={styles.waitingCard}>
        <Text style={styles.waitingTitle}>{table.variantName}</Text>
        <Text style={styles.waitingSub}>
          Players Seated: {table.seats.length} / {table.maxPlayers}
        </Text>
        <Text style={styles.waitingHint}>
          {table.seats.length < 2
            ? 'Waiting for other players to join...'
            : 'Game starting shortly...'}
        </Text>
        <View style={{ flexDirection: 'row', gap: 12, marginTop: 16 }}>
          {table.seats.length < 2 && onAddBot && (
            <TouchableOpacity onPress={onAddBot}>
              <LinearGradient colors={[...COLORS.GOLD_GRADIENT]} style={styles.primaryBtn}>
                <Text style={styles.primaryBtnText}>Play vs Bot</Text>
              </LinearGradient>
            </TouchableOpacity>
          )}
          <TouchableOpacity style={styles.leaveBtn} onPress={onLeave}>
            <Text style={styles.leaveBtnText}>Leave Table</Text>
          </TouchableOpacity>
        </View>
      </LinearGradient>
    </View>
  );
};

export const GameScoreboard: React.FC<{ table: TableStateDto }> = ({ table }) => (
  <View style={styles.scoreTable}>
    <View style={styles.scoreHeaderRow}>
      <Text style={[styles.scoreCell, styles.colName]}>Player</Text>
      <Text style={styles.scoreCell}>Status</Text>
      <Text style={styles.scoreCell}>Round</Text>
      <Text style={styles.scoreCell}>Total</Text>
    </View>
    {table.seats.map((s) => {
      const isWinner = s.seatIndex === table.winnerSeat;
      return (
        <View key={s.userId} style={[styles.scoreRow, isWinner && styles.winnerRow]}>
          <Text style={[styles.scoreCell, styles.colName, isWinner && styles.winnerText]}>
            {s.displayName} {isWinner ? '👑' : ''}
          </Text>
          <Text style={styles.scoreCell}>{s.status}</Text>
          <Text style={styles.scoreCell}>{s.roundScore}</Text>
          <Text style={styles.scoreCell}>{s.totalScore}</Text>
        </View>
      );
    })}
  </View>
);

export const GameResultModal: React.FC<{
  visible: boolean;
  table: TableStateDto;
  onPlayAgain: () => void;
  onLeave: () => void;
}> = ({ visible, table, onPlayAgain, onLeave }) => {
  return (
    <Modal visible={visible} transparent animationType="fade">
      <View style={styles.modalBackdrop}>
        <View style={styles.resultBox}>
          <Text style={styles.resultTitle}>Round {table.currentRound} Result</Text>
          <ScrollView style={{ maxHeight: 230 }}>
            <GameScoreboard table={table} />
            {table.seats.map((s) =>
              s.hand && s.hand.length > 0 ? (
                <View key={s.userId} style={styles.handPreview}>
                  <Text style={styles.handOwner}>{s.displayName}'s Cards:</Text>
                  <ScrollView horizontal showsHorizontalScrollIndicator={false}>
                    <View style={{ flexDirection: 'row', gap: 4 }}>
                      {s.hand.map((c) => (
                        <PlayingCard
                          key={c.id}
                          card={c}
                          width={34}
                          wildJokerRank={table.wildJokerRank}
                          disabled
                        />
                      ))}
                    </View>
                  </ScrollView>
                </View>
              ) : null
            )}
          </ScrollView>

          <View style={styles.resultActions}>
            <TouchableOpacity onPress={onLeave} style={styles.secondaryBtn}>
              <Text style={styles.secondaryBtnText}>Back to Lobby</Text>
            </TouchableOpacity>
            <TouchableOpacity onPress={onPlayAgain}>
              <LinearGradient colors={[...COLORS.GOLD_GRADIENT]} style={styles.primaryBtn}>
                <Text style={styles.primaryBtnText}>Play Again</Text>
              </LinearGradient>
            </TouchableOpacity>
          </View>
        </View>
      </View>
    </Modal>
  );
};

const styles = StyleSheet.create({
  waitingWrap: {
    flex: 1,
    justifyContent: 'center',
    alignItems: 'center',
  },
  waitingCard: {
    padding: 24,
    borderRadius: 16,
    borderWidth: 1.5,
    borderColor: COLORS.TAHITI_GOLD,
    alignItems: 'center',
    minWidth: 320,
  },
  waitingTitle: {
    color: COLORS.SUNGLOW,
    fontFamily: FONTS.HEADING,
    fontSize: 18,
    fontWeight: 'bold',
  },
  waitingSub: {
    color: COLORS.TEXT_PRIMARY_SOLID,
    fontSize: 14,
    marginTop: 8,
  },
  waitingHint: {
    color: COLORS.TEXT_SECONDARY,
    fontSize: 12,
    marginTop: 4,
  },
  leaveBtn: {
    marginTop: 16,
    paddingHorizontal: 18,
    paddingVertical: 8,
    borderRadius: 8,
    borderWidth: 1,
    borderColor: COLORS.TEXT_PRIMARY,
  },
  leaveBtnText: {
    color: COLORS.TEXT_PRIMARY_SOLID,
    fontWeight: '600',
  },
  modalBackdrop: {
    flex: 1,
    backgroundColor: 'rgba(0,0,0,0.78)',
    justifyContent: 'center',
    alignItems: 'center',
    padding: 16,
  },
  resultBox: {
    width: '86%',
    maxWidth: 640,
    backgroundColor: COLORS.RESULT_WINDOW_BG,
    borderRadius: 14,
    borderWidth: 1.5,
    borderColor: COLORS.MODAL_BORDER,
    padding: 16,
  },
  resultTitle: {
    color: COLORS.SUNGLOW,
    fontFamily: FONTS.HEADING,
    fontSize: 18,
    fontWeight: 'bold',
    textAlign: 'center',
    marginBottom: 10,
  },
  scoreTable: {
    borderWidth: 1,
    borderColor: COLORS.WHITE_12,
    borderRadius: 8,
    overflow: 'hidden',
    marginBottom: 10,
  },
  scoreHeaderRow: {
    flexDirection: 'row',
    backgroundColor: COLORS.MAROON_G3,
    paddingVertical: 6,
    paddingHorizontal: 10,
  },
  scoreRow: {
    flexDirection: 'row',
    paddingVertical: 7,
    paddingHorizontal: 10,
    borderTopWidth: 1,
    borderTopColor: COLORS.WHITE_08,
  },
  winnerRow: {
    backgroundColor: 'rgba(70, 191, 98, 0.18)',
  },
  scoreCell: {
    flex: 1,
    color: COLORS.TEXT_PRIMARY,
    fontSize: 12,
    textAlign: 'center',
  },
  colName: {
    flex: 2,
    textAlign: 'left',
  },
  winnerText: {
    color: COLORS.TIMER_GREEN,
    fontWeight: 'bold',
  },
  handPreview: {
    marginBottom: 8,
  },
  handOwner: {
    color: COLORS.TEXT_SECONDARY,
    fontSize: 11,
    marginBottom: 4,
  },
  resultActions: {
    flexDirection: 'row',
    justifyContent: 'flex-end',
    gap: 12,
    marginTop: 12,
  },
  secondaryBtn: {
    paddingHorizontal: 16,
    paddingVertical: 9,
    borderRadius: 8,
    borderWidth: 1,
    borderColor: COLORS.TEXT_SECONDARY,
  },
  secondaryBtnText: {
    color: COLORS.TEXT_PRIMARY_SOLID,
    fontWeight: '600',
  },
  primaryBtn: {
    paddingHorizontal: 18,
    paddingVertical: 10,
    borderRadius: 8,
  },
  primaryBtnText: {
    color: COLORS.TEXT_BLACK,
    fontWeight: 'bold',
  },
});
