import {
  autoGroupHand,
  Card,
  evaluateHand,
  ServerTableState,
  sortHandBySuit,
  TurnPhase,
} from '@cardculture/rummy-engine';
import React, { useEffect, useMemo, useState } from 'react';
import {
  Alert,
  Modal,
  StyleSheet,
  Text,
  TouchableOpacity,
  View,
} from 'react-native';
import LinearGradient from 'react-native-linear-gradient';
import Orientation from 'react-native-orientation-locker';
import { useDispatch, useSelector } from 'react-redux';
import { GameHeader } from '../components/GameHeader';
import { GameResultModal, TableWaitingScreen } from '../components/GameModals';
import { GameToolbar } from '../components/GameToolbar';
import { PlayerHand } from '../components/PlayerHand';
import { PlayerSeat } from '../components/PlayerSeat';
import { DiscardPile, DrawPile, FinishSlot } from '../components/TablePiles';
import { TurnIndicator } from '../components/TurnTimer';
import { realtime } from '../services/socket';
import {
  RootState,
  setAlertMessage,
  setCardTheme,
  setTableState,
  toggleHints,
  toggleSound,
  toggleVibration,
} from '../store/store';
import { COLORS, FONTS, getLandscapeMetrics, PLAYER_COORDINATES } from '../theme/tokens';

export const GameplayScreen: React.FC<{ navigation: any }> = ({ navigation }) => {
  const dispatch = useDispatch();
  const table = useSelector((s: RootState) => s.table.table);
  const alertMessage = useSelector((s: RootState) => s.table.alertMessage);
  const { cardTheme, soundEnabled, vibrationEnabled, hintsEnabled } = useSelector((s: RootState) => s.auth);

  const [groups, setGroups] = useState<{ id: string; cards: Card[] }[]>([]);
  const [selectedIds, setSelectedIds] = useState<string[]>([]);
  const [showSettings, setShowSettings] = useState(false);
  const [showRules, setShowRules] = useState(false);
  const [showHistory, setShowHistory] = useState(false);

  const metrics = useMemo(() => getLandscapeMetrics(), []);

  useEffect(() => {
    Orientation.lockToLandscape();
  }, []);

  useEffect(() => {
    if (!alertMessage) return;
    Alert.alert('Table Notice', alertMessage);
    dispatch(setAlertMessage(null));
  }, [alertMessage, dispatch]);

  const mySeat = table?.seats.find((s) => s.seatIndex === table.mySeatIndex);

  useEffect(() => {
    if (!mySeat?.hand) return;
    const serverIds = new Set(mySeat.hand.map((c) => c.id));
    setGroups((prev) => {
      const existingIds = new Set(prev.flatMap((g) => g.cards.map((c) => c.id)));
      const cleaned = prev
        .map((g) => ({ ...g, cards: g.cards.filter((c) => serverIds.has(c.id)) }))
        .filter((g) => g.cards.length > 0);
      const added = mySeat.hand!.filter((c) => !existingIds.has(c.id));
      if (cleaned.length === 0) {
        return autoGroupHand(mySeat.hand!, (table?.wildJokerRank as any) ?? null);
      }
      if (added.length > 0) {
        cleaned[cleaned.length - 1] = {
          ...cleaned[cleaned.length - 1],
          cards: [...cleaned[cleaned.length - 1].cards, ...added],
        };
      }
      return cleaned;
    });
  }, [mySeat?.hand, table?.wildJokerRank]);

  if (!table) {
    return (
      <View style={styles.roomBg}>
        <Text style={styles.loadingText}>Connecting to table...</Text>
      </View>
    );
  }

  const isMyTurn = table.status === ServerTableState.RUNNING && table.currentTurnSeat === table.mySeatIndex;
  const canPick = isMyTurn && table.turnPhase === TurnPhase.PICK;
  const canDiscard = isMyTurn && table.turnPhase === TurnPhase.DISCARD && selectedIds.length === 1;
  const canFinish = isMyTurn && table.turnPhase === TurnPhase.DISCARD && selectedIds.length === 1;

  const opponents = table.seats.filter((s) => s.seatIndex !== table.mySeatIndex);
  const oppCoords = PLAYER_COORDINATES[Math.max(1, Math.min(5, opponents.length))] ?? PLAYER_COORDINATES[1];

  const expectedCount = mySeat?.hand && mySeat.hand.length <= 11 ? 10 : 13;
  const evalResult = evaluateHand(groups, (table.wildJokerRank as any) ?? null, expectedCount, 80);

  const handleToggleCard = (cardId: string) => {
    setSelectedIds((prev) =>
      prev.includes(cardId) ? prev.filter((id) => id !== cardId) : [...prev, cardId]
    );
  };

  const handleSort = () => {
    const allCards = groups.flatMap((g) => g.cards);
    setGroups(autoGroupHand(sortHandBySuit(allCards), (table.wildJokerRank as any) ?? null));
    setSelectedIds([]);
  };

  const handleGroupSelected = () => {
    if (selectedIds.length < 2) return;
    const selectedSet = new Set(selectedIds);
    const picked: Card[] = [];
    const remaining = groups
      .map((g) => {
        const keep: Card[] = [];
        for (const c of g.cards) {
          if (selectedSet.has(c.id)) picked.push(c);
          else keep.push(c);
        }
        return { ...g, cards: keep };
      })
      .filter((g) => g.cards.length > 0);
    setGroups([...remaining, { id: `grp-${Date.now()}`, cards: picked }]);
    setSelectedIds([]);
  };

  const handlePick = async (source: 'open' | 'close') => {
    try {
      await realtime.emitAck('pick_card', { tableId: table.tableId, source });
    } catch (e: any) {
      Alert.alert('Pick Failed', e.message);
    }
  };

  const handleDiscard = async () => {
    if (selectedIds.length !== 1) return;
    try {
      await realtime.emitAck('discard_card', { tableId: table.tableId, cardId: selectedIds[0] });
      setSelectedIds([]);
    } catch (e: any) {
      Alert.alert('Discard Failed', e.message);
    }
  };

  const handleFinish = async () => {
    if (selectedIds.length !== 1) return;
    const finishId = selectedIds[0];
    const remainingGroups = groups
      .map((g) => ({ ...g, cards: g.cards.filter((c) => c.id !== finishId) }))
      .filter((g) => g.cards.length > 0);
    try {
      const res = await realtime.emitAck<{ valid: boolean; reason?: string }>('finish_hand', {
        tableId: table.tableId,
        cardId: finishId,
        groups: remainingGroups,
      });
      setSelectedIds([]);
      if (!res.valid) {
        Alert.alert('Invalid Declaration', res.reason ?? '80-point penalty applied.');
      }
    } catch (e: any) {
      Alert.alert('Finish Failed', e.message);
    }
  };

  const handleDrop = () => {
    Alert.alert('Confirm Drop', 'Are you sure you want to drop this round?', [
      { text: 'Cancel', style: 'cancel' },
      {
        text: 'Drop',
        style: 'destructive',
        onPress: () => realtime.emitAck('drop_turn', { tableId: table.tableId }),
      },
    ]);
  };

  const handleExit = async () => {
    await realtime.emitAck('leave_table', { tableId: table.tableId }).catch(() => {});
    dispatch(setTableState(null));
    navigation.navigate('Lobby');
  };

  const handlePlayAgain = async () => {
    const variantId = table.variantId;
    dispatch(setTableState(null));
    await realtime.emitAck('join_game', { variantId });
  };

  return (
    <LinearGradient colors={[COLORS.MAROON_G1, COLORS.APP_THEME, COLORS.DARK_RED]} style={styles.roomBg}>
      <GameHeader
        variantName={table.variantName}
        roundNumber={table.currentRound}
        potAmount={table.potAmount}
        onExit={handleExit}
        onHistory={() => setShowHistory(true)}
        onInfo={() => setShowRules(true)}
        onSettings={() => setShowSettings(true)}
      />

      {table.status < ServerTableState.RUNNING ? (
        <TableWaitingScreen
          table={table}
          onLeave={handleExit}
          onAddBot={() => realtime.emitAck('add_bot', { tableId: table.tableId }).catch(() => {})}
        />
      ) : (
        <View style={styles.playArea}>
          {/* Opponent Seats */}
          <View style={styles.opponentsLayer}>
            {opponents.map((opp, idx) => {
              const coord = oppCoords[idx] ?? { x: 50, y: 0 };
              return (
                <View
                  key={opp.userId}
                  style={{ position: 'absolute', left: `${coord.x}%`, transform: [{ translateX: -44 }] }}
                >
                  <PlayerSeat
                    seat={opp}
                    isCurrentTurn={table.currentTurnSeat === opp.seatIndex}
                    isDealer={table.dealerSeat === opp.seatIndex}
                    turnExpiresAt={table.turnExpiresAt}
                  />
                </View>
              );
            })}
          </View>

          {/* Mahogany-Rimmed Green Felt Table with Draw, Open & Finish Slots */}
          <LinearGradient colors={['#076E43', '#044228', '#032B1A']} style={styles.tableFelt}>
            <TurnIndicator
              isMyTurn={isMyTurn}
              phaseLabel={table.turnPhase === TurnPhase.PICK ? 'PICK A CARD' : 'DISCARD OR FINISH'}
            />
            <View style={styles.pilesRow}>
              <DrawPile
                closeDeckCount={table.closeDeckCount}
                wildJokerCard={table.wildJokerCard}
                cardWidth={metrics.tableCardWidth}
                theme={cardTheme}
                canPick={canPick}
                onPickClose={() => handlePick('close')}
              />
              <DiscardPile
                topCard={table.openTopCard}
                count={table.openDeckCount}
                wildJokerRank={table.wildJokerRank}
                cardWidth={metrics.tableCardWidth}
                theme={cardTheme}
                canPick={canPick}
                onPickOpen={() => handlePick('open')}
              />
              <FinishSlot
                finishCard={table.finishCard}
                cardWidth={metrics.tableCardWidth}
                wildJokerRank={table.wildJokerRank}
                canFinish={canFinish}
                onFinish={handleFinish}
              />
            </View>
          </LinearGradient>

          {/* Player Hand */}
          <View style={styles.handSection}>
            <PlayerHand
              groups={groups}
              selectedIds={selectedIds}
              wildJokerRank={table.wildJokerRank}
              cardWidth={metrics.handCardWidth}
              visibleCardWidth={metrics.handCardVisibleWidth}
              cardTheme={cardTheme}
              expectedCardCount={expectedCount}
              onToggleCard={handleToggleCard}
            />
          </View>

          <GameToolbar
            canDiscard={canDiscard}
            canGroup={selectedIds.length >= 2}
            canDrop={table.status === ServerTableState.RUNNING && !mySeat?.isDropped}
            canFinish={canFinish}
            totalPoints={evalResult.totalPoints}
            onSort={handleSort}
            onGroup={handleGroupSelected}
            onDiscard={handleDiscard}
            onDrop={handleDrop}
            onFinish={handleFinish}
          />
        </View>
      )}

      {table.status >= ServerTableState.SETTLEMENT && (
        <GameResultModal visible table={table} onPlayAgain={handlePlayAgain} onLeave={handleExit} />
      )}

      {/* In-Game Settings Modal */}
      <Modal visible={showSettings} transparent animationType="fade">
        <View style={styles.modalBackdrop}>
          <View style={styles.modalCard}>
            <Text style={styles.modalTitle}>Table Settings</Text>
            <TouchableOpacity style={styles.settingRow} onPress={() => dispatch(toggleSound())}>
              <Text style={styles.settingText}>Sound Effects</Text>
              <Text style={styles.settingVal}>{soundEnabled ? 'ON' : 'OFF'}</Text>
            </TouchableOpacity>
            <TouchableOpacity style={styles.settingRow} onPress={() => dispatch(toggleVibration())}>
              <Text style={styles.settingText}>Vibration</Text>
              <Text style={styles.settingVal}>{vibrationEnabled ? 'ON' : 'OFF'}</Text>
            </TouchableOpacity>
            <TouchableOpacity style={styles.settingRow} onPress={() => dispatch(toggleHints())}>
              <Text style={styles.settingText}>Meld Hints</Text>
              <Text style={styles.settingVal}>{hintsEnabled ? 'ON' : 'OFF'}</Text>
            </TouchableOpacity>
            <Text style={styles.settingSub}>Card Theme</Text>
            <View style={styles.themeRow}>
              {(['Classic', 'Majestic', 'Regal', 'Grand'] as const).map((t) => (
                <TouchableOpacity
                  key={t}
                  style={[styles.themeChip, cardTheme === t && styles.themeChipActive]}
                  onPress={() => dispatch(setCardTheme(t))}
                >
                  <Text style={styles.themeChipText}>{t}</Text>
                </TouchableOpacity>
              ))}
            </View>
            <TouchableOpacity style={styles.closeModalBtn} onPress={() => setShowSettings(false)}>
              <Text style={styles.closeModalText}>Done</Text>
            </TouchableOpacity>
          </View>
        </View>
      </Modal>

      {/* Rules Modal */}
      <Modal visible={showRules} transparent animationType="fade">
        <View style={styles.modalBackdrop}>
          <View style={styles.modalCard}>
            <Text style={styles.modalTitle}>13-Card Rummy Rules</Text>
            <Text style={styles.ruleLine}>• At least 2 Sequences required; 1 must be a Pure Sequence (no jokers).</Text>
            <Text style={styles.ruleLine}>• Remaining cards must form valid Sequences or Sets (same rank, distinct suits).</Text>
            <Text style={styles.ruleLine}>• First Drop: 20 pts • Middle Drop: 40 pts • Wrong Declare: 80 pts.</Text>
            <TouchableOpacity style={styles.closeModalBtn} onPress={() => setShowRules(false)}>
              <Text style={styles.closeModalText}>Got It</Text>
            </TouchableOpacity>
          </View>
        </View>
      </Modal>

      {/* Round / Scoreboard Info Modal */}
      <Modal visible={showHistory} transparent animationType="fade">
        <View style={styles.modalBackdrop}>
          <View style={styles.modalCard}>
            <Text style={styles.modalTitle}>Table Standings (Round {table.currentRound})</Text>
            {table.seats.map((s) => (
              <View key={s.userId} style={styles.settingRow}>
                <Text style={styles.settingText}>{s.displayName}</Text>
                <Text style={styles.settingVal}>Total: {s.totalScore} pts</Text>
              </View>
            ))}
            <TouchableOpacity style={styles.closeModalBtn} onPress={() => setShowHistory(false)}>
              <Text style={styles.closeModalText}>Close</Text>
            </TouchableOpacity>
          </View>
        </View>
      </Modal>
    </LinearGradient>
  );
};

const styles = StyleSheet.create({
  roomBg: { flex: 1, backgroundColor: COLORS.APP_THEME, justifyContent: 'space-between' },
  loadingText: { color: COLORS.TEXT_PRIMARY_SOLID, textAlign: 'center', marginTop: 40 },
  playArea: { flex: 1, justifyContent: 'space-between' },
  opponentsLayer: { height: 76, position: 'relative', marginTop: 4 },
  tableFelt: {
    alignSelf: 'center',
    width: '72%',
    paddingVertical: 10,
    paddingHorizontal: 18,
    borderRadius: 96,
    borderWidth: 5,
    borderColor: COLORS.BOURBON,
    alignItems: 'center',
    gap: 6,
    elevation: 6,
  },
  pilesRow: { flexDirection: 'row', gap: 24, alignItems: 'center', justifyContent: 'center' },
  handSection: { justifyContent: 'flex-end', paddingBottom: 2 },
  modalBackdrop: {
    flex: 1,
    backgroundColor: 'rgba(0,0,0,0.75)',
    justifyContent: 'center',
    alignItems: 'center',
  },
  modalCard: {
    width: 360,
    backgroundColor: COLORS.BOTTOM_SHEET,
    borderRadius: 14,
    padding: 18,
    borderWidth: 1,
    borderColor: COLORS.MODAL_BORDER,
  },
  modalTitle: { color: COLORS.SUNGLOW, fontFamily: FONTS.HEADING, fontSize: 17, fontWeight: 'bold', marginBottom: 12 },
  settingRow: { flexDirection: 'row', justifyContent: 'space-between', paddingVertical: 8, borderBottomWidth: 1, borderBottomColor: COLORS.WHITE_08 },
  settingText: { color: COLORS.TEXT_PRIMARY, fontSize: 14 },
  settingVal: { color: COLORS.SUNGLOW, fontWeight: 'bold' },
  settingSub: { color: COLORS.TEXT_SECONDARY, fontSize: 12, marginTop: 10, marginBottom: 6 },
  themeRow: { flexDirection: 'row', gap: 8, flexWrap: 'wrap' },
  themeChip: { paddingHorizontal: 10, paddingVertical: 5, borderRadius: 8, backgroundColor: COLORS.WHITE_08 },
  themeChipActive: { backgroundColor: COLORS.TAHITI_GOLD },
  themeChipText: { color: COLORS.TEXT_PRIMARY_SOLID, fontSize: 12 },
  ruleLine: { color: COLORS.TEXT_PRIMARY, fontSize: 13, marginBottom: 6 },
  closeModalBtn: { marginTop: 14, backgroundColor: COLORS.SUNGLOW, paddingVertical: 8, borderRadius: 8, alignItems: 'center' },
  closeModalText: { color: COLORS.TEXT_BLACK, fontWeight: 'bold' },
});
