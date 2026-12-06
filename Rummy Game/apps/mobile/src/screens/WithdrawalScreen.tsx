import React, { useState } from 'react';
import { Pressable, StyleSheet, Text, TextInput, View } from 'react-native';
import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import { SafeAreaView } from 'react-native-safe-area-context';
import type { MainStackParamList } from '../navigation/types';
import { apiRequest } from '../services/apiClient';
import { useAppStore } from '../store/useAppStore';
import { COLORS } from '../theme/tokens';

type Props = NativeStackScreenProps<MainStackParamList, 'Withdrawal'>;

export function WithdrawalScreen({ navigation }: Props) {
  const [amountInr, setAmountInr] = useState('200');
  const [destination, setDestination] = useState('upi:player@bank');
  const [statusMsg, setStatusMsg] = useState<string | null>(null);
  const token = useAppStore(s => s.token);
  const kycStatus = useAppStore(s => s.kycStatus);

  const handleWithdraw = async () => {
    setStatusMsg(null);
    const amountPaise = Math.round(Number(amountInr) * 100);
    try {
      const res = await apiRequest<{ withdrawal: { id: string; status: string } }>(
        '/wallet/withdraw',
        {
          method: 'POST',
          token,
          body: {
            amountPaise,
            payoutDestination: destination,
            idempotencyKey: `mob_wd_${Date.now()}`,
          },
        },
      );
      setStatusMsg(`Withdrawal ${res.withdrawal.id} submitted (${res.withdrawal.status}).`);
    } catch (err) {
      setStatusMsg(err instanceof Error ? err.message : 'Withdrawal failed');
    }
  };

  return (
    <SafeAreaView style={styles.container}>
      <View style={styles.card} testID="route-Withdrawal">
        <Text style={styles.title}>Withdrawals (KYC Status: {kycStatus})</Text>
        <TextInput
          style={styles.input}
          keyboardType="numeric"
          value={amountInr}
          onChangeText={setAmountInr}
          placeholder="Amount in INR"
          placeholderTextColor={COLORS.textMuted}
        />
        <TextInput
          style={styles.input}
          value={destination}
          onChangeText={setDestination}
          placeholder="UPI / Bank Reference"
          placeholderTextColor={COLORS.textMuted}
        />
        {statusMsg ? <Text style={styles.msg}>{statusMsg}</Text> : null}
        <View style={styles.row}>
          <Pressable style={styles.cta} onPress={handleWithdraw}>
            <Text style={styles.ctaText}>Submit Request</Text>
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
  container: { flex: 1, backgroundColor: COLORS.brandDark, padding: 20, justifyContent: 'center' },
  card: { backgroundColor: COLORS.authCard, borderRadius: 16, padding: 18, gap: 10 },
  title: { color: COLORS.ctaGold, fontSize: 18, fontWeight: '800' },
  input: { backgroundColor: '#0E1218', borderRadius: 8, paddingHorizontal: 12, height: 42, color: '#FFFFFF' },
  msg: { color: '#FDE68A', fontSize: 12 },
  row: { flexDirection: 'row', gap: 10, marginTop: 4 },
  cta: { backgroundColor: COLORS.ctaGold, paddingHorizontal: 16, paddingVertical: 10, borderRadius: 8 },
  ctaText: { color: '#111827', fontWeight: '800', fontSize: 12 },
  back: { backgroundColor: 'rgba(255,255,255,0.12)', paddingHorizontal: 16, paddingVertical: 10, borderRadius: 8 },
  backText: { color: '#FFFFFF', fontWeight: '700', fontSize: 12 },
});
