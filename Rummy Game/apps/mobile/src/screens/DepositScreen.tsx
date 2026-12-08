import React, { useState } from 'react';
import { Pressable, ScrollView, StyleSheet, Text, TextInput, View } from 'react-native';
import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import Svg, { Circle, Defs, Ellipse, LinearGradient, Path, Stop, Text as SvgText } from 'react-native-svg';
import { GameIcon } from '../components/art/GameIcon';
import { BalancePill, GoldButton, Panel, Screen, ScreenHeader, UI } from '../components/ui/Premium';
import type { MainStackParamList } from '../navigation/types';
import { apiRequest } from '../services/apiClient';
import { soundManager } from '../services/soundManager';
import { handleStaleSession } from '../services/walletSync';
import { useAppStore } from '../store/useAppStore';
import { FONTS } from '../theme/tokens';

type Props = NativeStackScreenProps<MainStackParamList, 'Deposit'>;

const PRESETS = [100, 250, 500, 1000, 2000, 5000];
const TEST_CREDITS = [500, 1000];
const OFFLINE_TOKEN = 'offline-bot-token';

interface ServerWallet {
  available_balance_paise: number;
  locked_balance_paise: number;
  pending_deposit_paise: number;
  pending_withdrawal_paise: number;
}

/** Stack of gold coins; taller stacks for bigger amounts. */
export function CoinStack({ amount, size = 46 }: { amount: number; size?: number }) {
  const coins = amount >= 2000 ? 5 : amount >= 1000 ? 4 : amount >= 500 ? 3 : amount >= 250 ? 2 : 1;
  return (
    <Svg width={size} height={size} viewBox="0 0 48 48">
      <Defs>
        <LinearGradient id="coin" x1="0" y1="0" x2="0" y2="1">
          <Stop offset="0" stopColor="#FFE08A" />
          <Stop offset="1" stopColor="#D9982B" />
        </LinearGradient>
      </Defs>
      {Array.from({ length: coins }).map((_, i) => (
        <Ellipse key={i} cx={24} cy={40 - i * 6} rx={15} ry={5.5} fill="url(#coin)" stroke="#9A6B20" strokeWidth={1} />
      ))}
    </Svg>
  );
}

/** Teal wallet with gold coins popping out. */
export function WalletHero({ width = 120 }: { width?: number }) {
  return (
    <Svg width={width} height={width * 0.8} viewBox="0 0 120 96">
      <Defs>
        <LinearGradient id="wal" x1="0" y1="0" x2="1" y2="1">
          <Stop offset="0" stopColor="#1C8C83" />
          <Stop offset="1" stopColor="#0B3B3C" />
        </LinearGradient>
        <LinearGradient id="gold2" x1="0" y1="0" x2="0" y2="1">
          <Stop offset="0" stopColor="#FFE08A" />
          <Stop offset="1" stopColor="#D9982B" />
        </LinearGradient>
      </Defs>
      <Ellipse cx={60} cy={90} rx={46} ry={5} fill="#000" opacity={0.35} />
      <Circle cx={82} cy={20} r={14} fill="url(#gold2)" stroke="#9A6B20" />
      <SvgText x={82} y={25} fontSize={14} fontFamily="Barlow-Bold" fontWeight="bold" fill="#7A4E10" textAnchor="middle">₹</SvgText>
      <Circle cx={56} cy={14} r={10} fill="url(#gold2)" stroke="#9A6B20" />
      <Path d="M22 28l46-14 6 14" fill="none" stroke="#5EEAD4" strokeOpacity={0.5} strokeWidth={2} />
      <Path d="M14 36a8 8 0 0 1 8-8h70a8 8 0 0 1 8 8v40a8 8 0 0 1-8 8H22a8 8 0 0 1-8-8z" fill="url(#wal)" stroke="#5EEAD4" strokeOpacity={0.5} />
      <Path d="M78 48h26v18H78a9 9 0 0 1 0-18z" fill="#0B1530" stroke="#E8B84A" />
      <Circle cx={82} cy={57} r={3.5} fill="#E8B84A" />
    </Svg>
  );
}

export function DepositScreen({ navigation }: Props) {
  const [amountInr, setAmountInr] = useState('500');
  const [statusMsg, setStatusMsg] = useState<{ ok: boolean; text: string } | null>(null);
  const [busy, setBusy] = useState(false);
  const token = useAppStore(s => s.token);
  const wallet = useAppStore(s => s.wallet);
  const setWallet = useAppStore(s => s.setWallet);
  const creditWalletPaise = useAppStore(s => s.creditWalletPaise);
  const availableInr = (wallet.availableBalancePaise / 100).toFixed(2);

  /** Adds money: through the server (sandbox test credit) when logged in online, else locally. */
  const addMoney = async (inr: number) => {
    if (busy) return;
    setStatusMsg(null);
    if (!Number.isFinite(inr) || inr < 10) {
      setStatusMsg({ ok: false, text: 'Minimum amount is ₹10.' });
      return;
    }
    const amountPaise = Math.round(inr) * 100;
    setBusy(true);
    try {
      if (token && token !== OFFLINE_TOKEN) {
        const res = await apiRequest<{ wallet: ServerWallet }>('/wallet/test-credit', {
          method: 'POST',
          token,
          body: { amountPaise },
        });
        setWallet({
          availableBalancePaise: Number(res.wallet.available_balance_paise),
          lockedBalancePaise: Number(res.wallet.locked_balance_paise),
          pendingDepositPaise: Number(res.wallet.pending_deposit_paise),
          pendingWithdrawalPaise: Number(res.wallet.pending_withdrawal_paise),
          withdrawablePaise: wallet.withdrawablePaise ?? 0,
        });
      } else {
        creditWalletPaise(amountPaise);
      }
      soundManager.play('add_cash_successful');
      setStatusMsg({ ok: true, text: `₹${Math.round(inr)} added to your wallet` });
    } catch (err) {
      if (handleStaleSession(err)) return;
      setStatusMsg({ ok: false, text: err instanceof Error ? err.message : 'Unable to add cash' });
    } finally {
      setBusy(false);
    }
  };

  return (
    <Screen testID="route-Deposit">
      <ScreenHeader
        title="Add Cash"
        subtitle="Test mode · money is not real"
        onBack={() => navigation.goBack()}
        right={<BalancePill amountInr={availableInr} />}
      />
      <ScrollView contentContainerStyle={styles.body} showsVerticalScrollIndicator={false}>
        <View style={styles.columns}>
          <Panel style={styles.testPanel} glow="rgba(46,194,126,0.5)">
            <View style={styles.testHeader}>
              <GameIcon name="gift" size={18} color={UI.green} />
              <Text style={styles.testTitle}>Instant Test Credit</Text>
            </View>
            <WalletHero />
            <View style={styles.testBtns}>
              {TEST_CREDITS.map(v => (
                <Pressable
                  key={v}
                  disabled={busy}
                  onPress={() => addMoney(v)}
                  style={({ pressed }) => [styles.testBtn, pressed && styles.pressed]}>
                  <CoinStack amount={v} size={34} />
                  <Text style={styles.testBtnText}>+ ₹{v.toLocaleString('en-IN')}</Text>
                </Pressable>
              ))}
            </View>
          </Panel>

          <Panel style={styles.customPanel}>
            <Text style={styles.sectionLabel}>CHOOSE AMOUNT</Text>
            <View style={styles.presetGrid}>
              {PRESETS.map(p => {
                const active = Number(amountInr) === p;
                return (
                  <Pressable
                    key={p}
                    style={[styles.preset, active && styles.presetActive]}
                    onPress={() => setAmountInr(String(p))}>
                    <CoinStack amount={p} size={30} />
                    <Text style={[styles.presetText, active && styles.presetTextActive]}>
                      ₹{p.toLocaleString('en-IN')}
                    </Text>
                    {active ? (
                      <View style={styles.check}>
                        <GameIcon name="check" size={10} color="#0B1530" />
                      </View>
                    ) : null}
                  </Pressable>
                );
              })}
            </View>
            <View style={styles.inputRow}>
              <Text style={styles.rupee}>₹</Text>
              <TextInput
                style={styles.input}
                keyboardType="numeric"
                value={amountInr}
                onChangeText={setAmountInr}
                placeholder="Amount"
                placeholderTextColor="#64748B"
              />
              <GoldButton
                label={busy ? 'Adding…' : `Add ₹${amountInr || '0'}`}
                icon="plus"
                disabled={busy}
                onPress={() => addMoney(Number(amountInr))}
              />
            </View>
            {statusMsg ? (
              <View style={[styles.status, statusMsg.ok ? styles.statusOk : styles.statusErr]}>
                <GameIcon
                  name={statusMsg.ok ? 'check' : 'help'}
                  size={14}
                  color={statusMsg.ok ? UI.green : UI.coral}
                />
                <Text style={styles.statusText}>{statusMsg.text}</Text>
              </View>
            ) : null}
            <View style={styles.trustRow}>
              <GameIcon name="shield" size={14} color={UI.muted} />
              <Text style={styles.trustText}>Sandbox wallet. Real payments are switched off.</Text>
            </View>
          </Panel>
        </View>
      </ScrollView>
    </Screen>
  );
}

const styles = StyleSheet.create({
  body: { paddingBottom: 12 },
  columns: { flexDirection: 'row', gap: 14 },
  testPanel: { width: 260, alignItems: 'center', gap: 8 },
  testHeader: { flexDirection: 'row', alignItems: 'center', gap: 6, alignSelf: 'flex-start' },
  testTitle: { color: UI.text, fontFamily: FONTS.bold, fontSize: 14 },
  testBtns: { flexDirection: 'row', gap: 10, width: '100%' },
  testBtn: {
    flex: 1,
    alignItems: 'center',
    gap: 2,
    backgroundColor: 'rgba(46,194,126,0.14)',
    borderWidth: 1,
    borderColor: 'rgba(46,194,126,0.6)',
    borderRadius: 14,
    paddingVertical: 8,
  },
  testBtnText: { color: UI.text, fontFamily: FONTS.bold, fontSize: 15 },
  customPanel: { flex: 1, gap: 10 },
  sectionLabel: { color: UI.muted, fontFamily: FONTS.semiBold, fontSize: 11, letterSpacing: 1.2 },
  presetGrid: { flexDirection: 'row', flexWrap: 'wrap', gap: 8 },
  preset: {
    width: '31.5%',
    flexDirection: 'row',
    alignItems: 'center',
    gap: 6,
    backgroundColor: 'rgba(255,255,255,0.05)',
    borderRadius: 12,
    borderWidth: 1,
    borderColor: UI.border,
    paddingHorizontal: 8,
    paddingVertical: 4,
  },
  presetActive: { borderColor: UI.gold, backgroundColor: 'rgba(232,184,74,0.12)' },
  presetText: { color: UI.text, fontFamily: FONTS.bold, fontSize: 14 },
  presetTextActive: { color: UI.gold },
  check: {
    position: 'absolute',
    top: 4,
    right: 4,
    width: 14,
    height: 14,
    borderRadius: 7,
    backgroundColor: UI.gold,
    alignItems: 'center',
    justifyContent: 'center',
  },
  inputRow: { flexDirection: 'row', alignItems: 'center', gap: 8 },
  rupee: { color: UI.gold, fontFamily: FONTS.bold, fontSize: 20 },
  input: {
    flex: 1,
    height: 44,
    backgroundColor: '#0B1530',
    borderRadius: 12,
    borderWidth: 1,
    borderColor: UI.border,
    color: UI.text,
    fontFamily: FONTS.bold,
    fontSize: 16,
    paddingHorizontal: 12,
  },
  status: { flexDirection: 'row', alignItems: 'center', gap: 6, borderRadius: 10, padding: 8 },
  statusOk: { backgroundColor: 'rgba(46,194,126,0.14)' },
  statusErr: { backgroundColor: 'rgba(255,122,89,0.14)' },
  statusText: { color: UI.text, fontFamily: FONTS.semiBold, fontSize: 12 },
  trustRow: { flexDirection: 'row', alignItems: 'center', gap: 6 },
  trustText: { color: UI.muted, fontFamily: FONTS.medium, fontSize: 11 },
  pressed: { transform: [{ scale: 0.97 }] },
});
