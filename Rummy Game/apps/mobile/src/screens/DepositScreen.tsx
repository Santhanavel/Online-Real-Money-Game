import React, { useState } from 'react';
import { Pressable, StyleSheet, Text, TextInput, View } from 'react-native';
import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import { SafeAreaView } from 'react-native-safe-area-context';
import { ENDPOINTS } from '../config/endpoints';
import type { MainStackParamList } from '../navigation/types';
import { apiRequest } from '../services/apiClient';
import { soundManager } from '../services/soundManager';
import { useAppStore } from '../store/useAppStore';
import { COLORS, FONTS, REA_COLORS } from '../theme/tokens';

type Props = NativeStackScreenProps<MainStackParamList, 'Deposit'>;

const PRESETS = [100, 250, 500, 1000, 2000, 5000];

export function DepositScreen({ navigation }: Props) {
  const [amountInr, setAmountInr] = useState('500');
  const [statusMsg, setStatusMsg] = useState<string | null>(null);
  const token = useAppStore(s => s.token);
  const wallet = useAppStore(s => s.wallet);
  const creditWalletPaise = useAppStore(s => s.creditWalletPaise);
  const availableInr = (wallet.availableBalancePaise / 100).toFixed(2);

  const handleDeposit = async () => {
    setStatusMsg(null);
    const parsed = Math.max(0, Math.round(Number(amountInr) || 0));
    if (parsed <= 0) {
      setStatusMsg('Enter a valid amount.');
      return;
    }
    const amountPaise = parsed * 100;
    if (ENDPOINTS.offlineBotMode) {
      creditWalletPaise(amountPaise);
      soundManager.play('add_cash_successful');
      setStatusMsg(`₹${parsed} added to your practice wallet!`);
      return;
    }
    try {
      const res = await apiRequest<{ order: { id: string; status: string } }>(
        '/wallet/deposit',
        {
          method: 'POST',
          token,
          body: { amountPaise, idempotencyKey: `mob_dep_${Date.now()}` },
        },
      );
      setStatusMsg(`Order ${res.order.id} (${res.order.status}).`);
    } catch (err) {
      setStatusMsg(err instanceof Error ? err.message : 'Unable to add cash');
    }
  };

  return (
    <SafeAreaView style={styles.container}>
      <View style={styles.card} testID="route-Deposit">
        <View style={styles.topRow}>
          <View>
            <Text style={styles.title}>Add Cash</Text>
            <Text style={styles.sub}>100% Safe &amp; Instant Wallet Credit</Text>
          </View>
          <View style={styles.balancePill}>
            <Text style={styles.balanceLabel}>Current Balance</Text>
            <Text style={styles.balanceVal}>₹{availableInr}</Text>
          </View>
        </View>

        <View style={styles.presetRow}>
          {PRESETS.map(p => {
            const active = Number(amountInr) === p;
            return (
              <Pressable
                key={p}
                style={[styles.preset, active && styles.presetActive]}
                onPress={() => {
                  setAmountInr(String(p));
                }}>
                <Text style={[styles.presetText, active && styles.presetTextActive]}>
                  ₹{p}
                </Text>
              </Pressable>
            );
          })}
        </View>

        <TextInput
          style={styles.input}
          keyboardType="numeric"
          value={amountInr}
          onChangeText={setAmountInr}
          placeholder="Enter Amount (₹)"
          placeholderTextColor={COLORS.textMuted}
        />

        {statusMsg ? <Text style={styles.msg}>{statusMsg}</Text> : null}

        <View style={styles.row}>
          <Pressable style={styles.cta} onPress={handleDeposit}>
            <Text style={styles.ctaText}>Add ₹{amountInr || '0'} Cash</Text>
          </Pressable>
          <Pressable style={styles.back} onPress={() => navigation.goBack()}>
            <Text style={styles.backText}>Back</Text>
          </Pressable>
        </View>
      </View>
    </SafeAreaView>
  );
}

const styles = StyleSheet.create({
  container: { flex: 1, backgroundColor: REA_COLORS.primary3, padding: 20, justifyContent: 'center' },
  card: {
    backgroundColor: REA_COLORS.accent1,
    borderRadius: 16,
    padding: 18,
    gap: 12,
    borderWidth: 1,
    borderColor: 'rgba(255,255,255,0.12)',
  },
  topRow: { flexDirection: 'row', justifyContent: 'space-between', alignItems: 'center' },
  title: { color: REA_COLORS.primary1, fontFamily: FONTS.bold, fontSize: 18 },
  sub: { color: REA_COLORS.secondary1, fontFamily: FONTS.regular, fontSize: 11 },
  balancePill: {
    backgroundColor: REA_COLORS.primary3,
    borderWidth: 1,
    borderColor: REA_COLORS.primary1,
    borderRadius: 10,
    paddingHorizontal: 10,
    paddingVertical: 5,
    alignItems: 'flex-end',
  },
  balanceLabel: { color: REA_COLORS.secondary2, fontFamily: FONTS.medium, fontSize: 9 },
  balanceVal: { color: REA_COLORS.primary1, fontFamily: FONTS.bold, fontSize: 13 },
  presetRow: { flexDirection: 'row', flexWrap: 'wrap', gap: 8 },
  preset: {
    backgroundColor: 'rgba(255,255,255,0.06)',
    paddingHorizontal: 14,
    paddingVertical: 8,
    borderRadius: 8,
    borderWidth: 1,
    borderColor: 'rgba(255,255,255,0.16)',
  },
  presetActive: { borderColor: REA_COLORS.primary1, backgroundColor: 'rgba(253,200,48,0.14)' },
  presetText: { color: '#FFFFFF', fontFamily: FONTS.bold, fontSize: 12 },
  presetTextActive: { color: REA_COLORS.primary1 },
  input: {
    backgroundColor: '#0E1218',
    borderRadius: 8,
    paddingHorizontal: 12,
    height: 42,
    color: '#FFFFFF',
    fontFamily: FONTS.bold,
    borderWidth: 1,
    borderColor: 'rgba(255,255,255,0.16)',
  },
  msg: { color: REA_COLORS.jokerGreen, fontFamily: FONTS.semiBold, fontSize: 12 },
  row: { flexDirection: 'row', gap: 10 },
  cta: {
    backgroundColor: REA_COLORS.success1,
    paddingHorizontal: 18,
    paddingVertical: 10,
    borderRadius: 10,
  },
  ctaText: { color: '#FFFFFF', fontFamily: FONTS.bold, fontSize: 13 },
  back: {
    backgroundColor: 'rgba(255,255,255,0.12)',
    paddingHorizontal: 16,
    paddingVertical: 10,
    borderRadius: 10,
  },
  backText: { color: '#FFFFFF', fontFamily: FONTS.bold, fontSize: 12 },
});
