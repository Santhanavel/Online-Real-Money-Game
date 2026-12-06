import React from 'react';
import { Pressable, StyleSheet, Text, View } from 'react-native';
import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import { SafeAreaView } from 'react-native-safe-area-context';
import type { MainStackParamList } from '../navigation/types';
import { useAppStore } from '../store/useAppStore';
import { COLORS } from '../theme/tokens';

type Props = NativeStackScreenProps<MainStackParamList, 'Wallet'>;

export function WalletScreen({ navigation }: Props) {
  const wallet = useAppStore(s => s.wallet);
  const fmt = (paise: number) => `₹${(paise / 100).toFixed(2)}`;

  return (
    <SafeAreaView style={styles.container}>
      <View style={styles.card} testID="route-Wallet">
        <Text style={styles.title}>Wallet Overview</Text>
        <View style={styles.grid}>
          <View style={styles.stat}>
            <Text style={styles.label}>Available</Text>
            <Text style={styles.val}>{fmt(wallet.availableBalancePaise)}</Text>
          </View>
          <View style={styles.stat}>
            <Text style={styles.label}>Locked</Text>
            <Text style={styles.val}>{fmt(wallet.lockedBalancePaise)}</Text>
          </View>
          <View style={styles.stat}>
            <Text style={styles.label}>Pending Deposits</Text>
            <Text style={styles.val}>{fmt(wallet.pendingDepositPaise)}</Text>
          </View>
          <View style={styles.stat}>
            <Text style={styles.label}>Pending Withdrawals</Text>
            <Text style={styles.val}>{fmt(wallet.pendingWithdrawalPaise)}</Text>
          </View>
        </View>
        <View style={styles.actions}>
          <Pressable style={styles.greenBtn} onPress={() => navigation.navigate('Deposit')}>
            <Text style={styles.btnText}>Deposit</Text>
          </Pressable>
          <Pressable style={styles.goldBtn} onPress={() => navigation.navigate('Withdrawal')}>
            <Text style={styles.darkText}>Withdraw</Text>
          </Pressable>
          <Pressable
            style={styles.mutedBtn}
            onPress={() => navigation.navigate('TransactionHistory')}>
            <Text style={styles.btnText}>Ledger History</Text>
          </Pressable>
          <Pressable style={styles.mutedBtn} onPress={() => navigation.goBack()}>
            <Text style={styles.btnText}>Back</Text>
          </Pressable>
        </View>
      </View>
    </SafeAreaView>
  );
}

const styles = StyleSheet.create({
  container: { flex: 1, backgroundColor: COLORS.brandDark, padding: 16, justifyContent: 'center' },
  card: { backgroundColor: COLORS.authCard, borderRadius: 16, padding: 18, gap: 14 },
  title: { color: COLORS.ctaGold, fontSize: 18, fontWeight: '800' },
  grid: { flexDirection: 'row', gap: 10 },
  stat: { flex: 1, backgroundColor: '#0E1218', borderRadius: 10, padding: 12 },
  label: { color: COLORS.textMuted, fontSize: 11 },
  val: { color: '#FFFFFF', fontSize: 16, fontWeight: '800', marginTop: 4 },
  actions: { flexDirection: 'row', gap: 10 },
  greenBtn: { backgroundColor: COLORS.ctaGreen, paddingHorizontal: 16, paddingVertical: 10, borderRadius: 8 },
  goldBtn: { backgroundColor: COLORS.ctaGold, paddingHorizontal: 16, paddingVertical: 10, borderRadius: 8 },
  mutedBtn: { backgroundColor: 'rgba(255,255,255,0.12)', paddingHorizontal: 14, paddingVertical: 10, borderRadius: 8 },
  btnText: { color: '#FFFFFF', fontWeight: '800', fontSize: 12 },
  darkText: { color: '#111827', fontWeight: '800', fontSize: 12 },
});
