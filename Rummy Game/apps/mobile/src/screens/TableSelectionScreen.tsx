import { showDialog } from '../components/ui/AppDialog';
import React, { useState } from 'react';
import { Pressable, StyleSheet, Text, View } from 'react-native';
import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import Svg, { Defs, LinearGradient, Rect, Stop } from 'react-native-svg';
import { GameIcon } from '../components/art/GameIcon';
import { BalancePill, Screen, ScreenHeader, UI } from '../components/ui/Premium';
import { getPoolConfig } from '../engine/localBotRummy';
import { CoinStack } from './DepositScreen';
import { POOL_MODES } from './RulesScreen';
import type { MainStackParamList, PoolMode } from '../navigation/types';
import {
  mapServerStateToLocalMatchState,
  onlineMultiplayerClient,
} from '../services/onlineMultiplayerClient';
import { soundManager } from '../services/soundManager';
import { refreshWallet } from '../services/walletSync';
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
  const [maxPlayers, setMaxPlayers] = useState<2 | 6 | 8>(2);
  const [joining, setJoining] = useState(false);
  const wallet = useAppStore(s => s.wallet);
  const tables = useAppStore(s => s.tables);
  const token = useAppStore(s => s.token);
  const userId = useAppStore(s => s.userId);
  const onlineModeEnabled = useAppStore(s => s.onlineModeEnabled);
  const syncOnlineTableState = useAppStore(s => s.syncOnlineTableState);
  const availableInr = (wallet.availableBalancePaise / 100).toFixed(2);

  const handleJoin = async (entryInr: number) => {
    if (joining) return;
    if (Object.keys(tables).length >= 3) {
      showDialog('Table Limit Reached', 'You can play on up to 3 tables at a time.');
      return;
    }

    const useOnline = onlineModeEnabled && !isPractice;
    if (useOnline) {
      if (!token || !userId) {
        showDialog('Sign In Required', 'Please log in with OTP to play online.');
        return;
      }
      if (wallet.availableBalancePaise < entryInr * 100) {
        showDialog(
          'Insufficient Balance',
          `This table needs ₹${entryInr}. You have ₹${availableInr}.`,
          [
            { text: 'Cancel', style: 'cancel' },
            { text: 'Add Cash', onPress: () => navigation.navigate('Deposit') },
          ],
          { icon: 'coins' },
        );
        return;
      }
      try {
        setJoining(true);
        soundManager.playWithHaptic('lobby_game_type_tab_sound', 15);
        const res = await onlineMultiplayerClient.joinPublicTable(token, {
          mode,
          maxPlayers,
          entryFeePaise: entryInr * 100,
        });
        refreshWallet();
        const mapped = mapServerStateToLocalMatchState(res.state, userId);
        syncOnlineTableState(res.state.config.tableId, mapped, {
          serverVersion: res.state.version,
          serverPhase: res.state.phase,
          inviteCode: res.state.config.inviteCode,
          winnerId: res.state.winnerId,
        });
        navigation.navigate('GameTable', {
          pregame: true,
          tableId: res.state.config.tableId,
          mode,
          maxPlayers,
          entryFeePaise: res.state.config.entryFee,
          inviteCode: res.state.config.inviteCode,
          isOnline: true,
        });
      } catch (err) {
        showDialog(
          'Unable to Join Online Table',
          err instanceof Error ? err.message : 'Check server connection',
        );
      } finally {
        setJoining(false);
      }
      return;
    }

    soundManager.playWithHaptic('lobby_game_type_tab_sound', 15);
    navigation.navigate('GameTable', {
          pregame: true,
      tableId: `tbl_bot_${Date.now()}`,
      mode,
      maxPlayers,
      entryFeePaise: 0,
      isOnline: false,
    });
  };

  const meta = POOL_MODES.find(m => m.id === mode) ?? POOL_MODES[1];
  const cfg = getPoolConfig(mode);
  const isCash = onlineModeEnabled && !isPractice;

  return (
    <Screen testID="route-TableSelection">
      <ScreenHeader
        title={MODE_LABELS[mode]}
        subtitle={isCash ? `Online cash tables · out at ${cfg.limit} pts` : `Free practice vs bots · out at ${cfg.limit} pts`}
        onBack={() => navigation.goBack()}
        right={
          <View style={styles.headRight}>
            <Pressable style={styles.rulesBtn} onPress={() => navigation.navigate('Pool101')}>
              <GameIcon name="help" size={14} color={UI.muted} />
              <Text style={styles.rulesText}>Rules</Text>
            </Pressable>
            {isCash ? (
              <Pressable onPress={() => navigation.navigate('Deposit')}>
                <BalancePill amountInr={availableInr} />
              </Pressable>
            ) : null}
          </View>
        }
      />

      {/* Player count, centred under the header */}
      <View style={styles.toggleWrap}>
      <View style={styles.toggleRow}>
        {(isCash ? ([2, 6] as const) : ([2, 6, 8] as const)).map(count => {
          const on = maxPlayers === count;
          return (
            <Pressable
              key={count}
              style={[styles.toggleBtn, on && { backgroundColor: meta.accent }]}
              onPress={() => setMaxPlayers(count)}>
              <GameIcon name="user" size={14} color={on ? '#0B1530' : UI.muted} />
              <Text style={[styles.toggleText, on && styles.toggleTextActive]}>{count} Players</Text>
            </Pressable>
          );
        })}
      </View>
      </View>

      <View style={styles.grid}>
        {STAKES.map(stake => {
          const short = isCash && wallet.availableBalancePaise < stake.inr * 100;
          const pool = stake.inr * maxPlayers;
          return (
            <Pressable
              key={stake.inr}
              disabled={joining}
              style={({ pressed }) => [
                styles.stakeCard,
                { borderColor: short ? UI.border : meta.accent },
                pressed && styles.pressed,
                short && styles.short,
              ]}
              onPress={() => handleJoin(stake.inr)}>
              <View style={StyleSheet.absoluteFill}>
                <Svg width="100%" height="100%">
                  <Defs>
                    <LinearGradient id={`stk-${stake.inr}`} x1="0" y1="0" x2="0" y2="1">
                      <Stop offset="0" stopColor={meta.bg} />
                      <Stop offset="1" stopColor="#070E22" />
                    </LinearGradient>
                  </Defs>
                  <Rect x="0" y="0" width="100%" height="100%" fill={`url(#stk-${stake.inr})`} />
                </Svg>
              </View>
              <View style={styles.stakeTop}>
                <CoinStack amount={stake.inr / 2} size={28} />
                <View>
                  <Text style={styles.entryLabel}>ENTRY</Text>
                  <Text style={styles.stakeLabel}>{isCash ? stake.label : 'FREE'}</Text>
                </View>
              </View>
              <View style={styles.prizeRow}>
                <GameIcon name="trophy" size={13} color={UI.gold} />
                <Text style={styles.prizeText}>{isCash ? `Pool ₹${pool.toLocaleString('en-IN')}` : `Practice · ${stake.label} table`}</Text>
              </View>
              <View style={[styles.playBar, { backgroundColor: short ? 'rgba(255,255,255,0.12)' : meta.accent }]}>
                <Text style={[styles.playText, short && { color: UI.muted }]}>{short ? 'ADD CASH' : 'PLAY'}</Text>
              </View>
            </Pressable>
          );
        })}
      </View>
    </Screen>
  );
}

const styles = StyleSheet.create({
  headRight: { flexDirection: 'row', alignItems: 'center', gap: 10 },
  rulesBtn: { flexDirection: 'row', alignItems: 'center', gap: 4, paddingHorizontal: 6 },
  rulesText: { color: UI.muted, fontFamily: FONTS.semiBold, fontSize: 12 },
  toggleRow: {
    flexDirection: 'row',
    backgroundColor: 'rgba(15,26,56,0.92)',
    borderRadius: 18,
    padding: 3,
    borderWidth: 1,
    borderColor: UI.border,
  },
  toggleBtn: { flexDirection: 'row', alignItems: 'center', gap: 4, paddingHorizontal: 12, paddingVertical: 5, borderRadius: 15 },
  toggleText: { color: UI.muted, fontFamily: FONTS.bold, fontSize: 12 },
  toggleTextActive: { color: '#0B1530' },
  toggleWrap: { alignItems: 'center', marginTop: 2, marginBottom: 6 },
  grid: { flex: 1, flexDirection: 'row', flexWrap: 'wrap', gap: 14, alignContent: 'center', justifyContent: 'center', paddingHorizontal: 40 },
  // Square table buttons.
  stakeCard: {
    width: 122,
    aspectRatio: 1,
    borderRadius: 16,
    borderWidth: 1.5,
    overflow: 'hidden',
    justifyContent: 'space-between',
  },
  short: { opacity: 0.6 },
  pressed: { transform: [{ scale: 0.97 }] },
  stakeTop: { flexDirection: 'row', alignItems: 'center', gap: 6, paddingHorizontal: 10, paddingTop: 10 },
  entryLabel: { color: UI.muted, fontFamily: FONTS.semiBold, fontSize: 9, letterSpacing: 1.2 },
  stakeLabel: { color: UI.text, fontFamily: FONTS.bold, fontSize: 18 },
  prizeRow: { flexDirection: 'row', alignItems: 'center', gap: 4, paddingHorizontal: 10 },
  prizeText: { color: '#FDE68A', fontFamily: FONTS.semiBold, fontSize: 10, flexShrink: 1 },
  playBar: { alignItems: 'center', paddingVertical: 6 },
  playText: { color: '#0B1530', fontFamily: FONTS.bold, fontSize: 12, letterSpacing: 1.5 },
});
