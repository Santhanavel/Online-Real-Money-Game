import React, { useState } from 'react';
import { Alert, Pressable, ScrollView, StyleSheet, Text, View } from 'react-native';
import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import { SafeAreaView } from 'react-native-safe-area-context';
import type { MainStackParamList, PoolMode } from '../navigation/types';
import {
  mapServerStateToLocalMatchState,
  onlineMultiplayerClient,
} from '../services/onlineMultiplayerClient';
import { soundManager } from '../services/soundManager';
import { useAppStore } from '../store/useAppStore';
import { FONTS } from '../theme/tokens';

type Props = NativeStackScreenProps<MainStackParamList, 'TableSelection'>;

const STAKES = [
  { inr: 50, label: '₹50' },
  { inr: 100, label: '₹100' },
  { inr: 200, label: '₹200' },
  { inr: 500, label: '₹500' },
  { inr: 1000, label: '₹1,000' },
  { inr: 2000, label: '₹2,000' },
  { inr: 5000, label: '₹5,000' },
  { inr: 10000, label: '₹10,000' },
];

const MODE_LABELS: Record<PoolMode, string> = {
  pool_61: '61 Pool',
  pool_101: '101 Pool',
  pool_201: '201 Pool',
  pool_241: '241 Pool',
};

export function TableSelectionScreen({ navigation, route }: Props) {
  const { mode, isPractice } = route.params;
  const [maxPlayers, setMaxPlayers] = useState<2 | 6>(2);
  const [joining, setJoining] = useState(false);
  const wallet = useAppStore(s => s.wallet);
  const tables = useAppStore(s => s.tables);
  const token = useAppStore(s => s.token);
  const userId = useAppStore(s => s.userId);
  const onlineModeEnabled = useAppStore(s => s.onlineModeEnabled);
  const syncOnlineTableState = useAppStore(s => s.syncOnlineTableState);
  const debitWalletPaise = useAppStore(s => s.debitWalletPaise);
  const availableInr = (wallet.availableBalancePaise / 100).toFixed(2);

  const handleJoin = async (entryInr: number) => {
    if (joining) return;
    if (Object.keys(tables).length >= 3) {
      Alert.alert('Table Limit Reached', 'You can play on up to 3 tables at a time.');
      return;
    }

    const useOnline = onlineModeEnabled && !isPractice;
    if (useOnline) {
      if (!token || !userId) {
        Alert.alert('Sign In Required', 'Please log in with OTP to play online.');
        return;
      }
      try {
        setJoining(true);
        soundManager.playWithHaptic('lobby_game_type_tab_sound', 15);
        // Non-cash test tables (entryFeePaise: 0) until real-money approvals are enabled
        const res = await onlineMultiplayerClient.joinPublicTable(token, {
          mode,
          maxPlayers,
          entryFeePaise: 0,
        });
        const mapped = mapServerStateToLocalMatchState(res.state, userId);
        syncOnlineTableState(res.state.config.tableId, mapped, {
          serverVersion: res.state.version,
          serverPhase: res.state.phase,
          inviteCode: res.state.config.inviteCode,
          winnerId: res.state.winnerId,
        });
        navigation.navigate('WaitingRoom', {
          tableId: res.state.config.tableId,
          mode,
          maxPlayers,
          entryFeePaise: res.state.config.entryFee,
          inviteCode: res.state.config.inviteCode,
          isOnline: true,
        });
      } catch (err) {
        Alert.alert(
          'Unable to Join Online Table',
          err instanceof Error ? err.message : 'Check server connection',
        );
      } finally {
        setJoining(false);
      }
      return;
    }

    const feePaise = entryInr * 100;
    if (wallet.availableBalancePaise < feePaise) {
      Alert.alert(
        'Insufficient Balance',
        `You need ₹${entryInr} to join this table.`,
        [
          { text: 'Cancel', style: 'cancel' },
          { text: 'Add Cash', onPress: () => navigation.navigate('Deposit') },
        ],
      );
      return;
    }
    debitWalletPaise(feePaise);
    soundManager.playWithHaptic('lobby_game_type_tab_sound', 15);
    navigation.navigate('WaitingRoom', {
      tableId: `tbl_bot_${Date.now()}`,
      mode,
      maxPlayers,
      entryFeePaise: feePaise,
      isOnline: false,
    });
  };

  return (
    <SafeAreaView style={styles.container}>
      <View style={styles.root} testID="route-TableSelection">
        {/* Top Bar */}
        <View style={styles.topBar}>
          <View style={styles.topLeft}>
            <Pressable style={styles.closeBtn} onPress={() => navigation.goBack()}>
              <Text style={styles.closeText}>✕</Text>
            </Pressable>
            <View>
              <Text style={styles.title}>{MODE_LABELS[mode]}</Text>
              <Pressable
                onPress={() =>
                  navigation.navigate(mode === 'pool_201' || mode === 'pool_241' ? 'Pool201' : 'Pool101')
                }>
                <Text style={styles.seeRules}>See Rules</Text>
              </Pressable>
            </View>
          </View>

          <View style={styles.toggleRow}>
            {([2, 6] as const).map(count => (
              <Pressable
                key={count}
                style={[styles.toggleBtn, maxPlayers === count && styles.toggleActive]}
                onPress={() => {
                  setMaxPlayers(count);
                }}>
                <Text
                  style={[
                    styles.toggleText,
                    maxPlayers === count && styles.toggleTextActive,
                  ]}>
                  {count} 👤
                </Text>
              </Pressable>
            ))}
          </View>

          <Pressable
            style={styles.addCashPill}
            onPress={() => navigation.navigate('Deposit')}>
            <Text style={styles.addCashLabel}>Add Cash • {availableInr}</Text>
            <View style={styles.plusCircle}>
              <Text style={styles.plusText}>+</Text>
            </View>
          </Pressable>
        </View>

        {/* Stake Cards Grid: 50, 100, 200, 500, 1000, 2000, 5000, 10000 */}
        <ScrollView contentContainerStyle={styles.grid}>
          {STAKES.map(stake => (
            <Pressable
              key={stake.inr}
              style={styles.stakeCard}
              onPress={() => handleJoin(stake.inr)}>
              <View style={styles.stakeBody}>
                <Text style={styles.stakeLabel}>{stake.label}</Text>
                <Text style={styles.stakeSub}>{maxPlayers} Players</Text>
              </View>
              <View style={styles.stakeFooter}>
                <Text style={styles.playText}>Play &gt;</Text>
              </View>
            </Pressable>
          ))}
        </ScrollView>
      </View>
    </SafeAreaView>
  );
}

const styles = StyleSheet.create({
  container: { flex: 1, backgroundColor: '#380000' },
  root: { flex: 1, backgroundColor: '#380000', paddingHorizontal: 14, paddingVertical: 10 },
  topBar: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'space-between',
    marginBottom: 14,
  },
  topLeft: { flexDirection: 'row', alignItems: 'center', gap: 12 },
  closeBtn: { padding: 4 },
  closeText: { color: '#FFFFFF', fontSize: 18, fontWeight: '700' },
  title: { color: '#FFFFFF', fontFamily: FONTS.bold, fontSize: 18 },
  seeRules: {
    color: '#A8B3C5',
    fontFamily: FONTS.medium,
    fontSize: 11,
    textDecorationLine: 'underline',
  },
  toggleRow: {
    flexDirection: 'row',
    backgroundColor: '#160304',
    borderRadius: 18,
    padding: 3,
    borderWidth: 1,
    borderColor: 'rgba(255,255,255,0.14)',
  },
  toggleBtn: {
    paddingHorizontal: 18,
    paddingVertical: 5,
    borderRadius: 16,
  },
  toggleActive: { backgroundColor: '#FDC830' },
  toggleText: { color: '#FFFFFF', fontFamily: FONTS.bold, fontSize: 12 },
  toggleTextActive: { color: '#111827' },
  addCashPill: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: 8,
    backgroundColor: '#160304',
    borderWidth: 1,
    borderColor: 'rgba(255,255,255,0.2)',
    paddingLeft: 12,
    paddingRight: 4,
    paddingVertical: 3,
    borderRadius: 18,
  },
  addCashLabel: { color: '#FFFFFF', fontFamily: FONTS.semiBold, fontSize: 11 },
  plusCircle: {
    width: 24,
    height: 24,
    borderRadius: 12,
    backgroundColor: '#FFFFFF',
    alignItems: 'center',
    justifyContent: 'center',
  },
  plusText: { color: '#111827', fontFamily: FONTS.bold, fontSize: 15, lineHeight: 18 },
  grid: {
    flexDirection: 'row',
    flexWrap: 'wrap',
    gap: 12,
    justifyContent: 'center',
    paddingTop: 6,
    paddingBottom: 14,
  },
  stakeCard: {
    width: 132,
    borderRadius: 10,
    borderWidth: 2,
    borderColor: '#FFFFFF',
    overflow: 'hidden',
    backgroundColor: '#3B080C',
  },
  stakeBody: {
    paddingVertical: 14,
    alignItems: 'center',
    gap: 2,
  },
  stakeLabel: { color: '#FFFFFF', fontFamily: FONTS.bold, fontSize: 17 },
  stakeSub: { color: '#CBD5E1', fontFamily: FONTS.medium, fontSize: 10 },
  stakeFooter: {
    backgroundColor: '#219921',
    paddingVertical: 6,
    alignItems: 'center',
  },
  playText: { color: '#FFFFFF', fontFamily: FONTS.bold, fontSize: 12 },
});
