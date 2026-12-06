import React from 'react';
import { FlatList, Pressable, StyleSheet, Text, View } from 'react-native';
import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import { SafeAreaView } from 'react-native-safe-area-context';
import type { MainStackParamList } from '../navigation/types';
import { useAppStore } from '../store/useAppStore';
import { COLORS } from '../theme/tokens';

type Props = NativeStackScreenProps<MainStackParamList, 'TransactionHistory'>;

export function TransactionHistoryScreen({ navigation }: Props) {
  const transactions = useAppStore(s => s.transactions);

  return (
    <SafeAreaView style={styles.container}>
      <View style={styles.card} testID="route-TransactionHistory">
        <View style={styles.header}>
          <Text style={styles.title}>Double-Entry Ledger History</Text>
          <Pressable style={styles.back} onPress={() => navigation.goBack()}>
            <Text style={styles.backText}>Back</Text>
          </Pressable>
        </View>
        {transactions.length === 0 ? (
          <Text style={styles.empty}>No ledger transactions recorded yet.</Text>
        ) : (
          <FlatList
            data={transactions}
            keyExtractor={item => item.id}
            renderItem={({ item }) => (
              <View style={styles.row}>
                <Text style={styles.txType}>{item.txType}</Text>
                <Text style={styles.txAmt}>₹{(item.amountPaise / 100).toFixed(2)}</Text>
                <Text style={styles.txStatus}>{item.status}</Text>
              </View>
            )}
          />
        )}
      </View>
    </SafeAreaView>
  );
}

const styles = StyleSheet.create({
  container: { flex: 1, backgroundColor: COLORS.brandDark, padding: 16 },
  card: { flex: 1, backgroundColor: COLORS.authCard, borderRadius: 16, padding: 16, gap: 10 },
  header: { flexDirection: 'row', justifyContent: 'space-between', alignItems: 'center' },
  title: { color: COLORS.ctaGold, fontSize: 17, fontWeight: '800' },
  back: { backgroundColor: 'rgba(255,255,255,0.12)', paddingHorizontal: 14, paddingVertical: 6, borderRadius: 8 },
  backText: { color: '#FFFFFF', fontWeight: '700', fontSize: 12 },
  empty: { color: COLORS.textMuted, fontSize: 13 },
  row: { flexDirection: 'row', justifyContent: 'space-between', paddingVertical: 8, borderBottomWidth: 1, borderBottomColor: COLORS.borderSubtle },
  txType: { color: '#FFFFFF', fontSize: 12, fontWeight: '700' },
  txAmt: { color: '#86EFAC', fontSize: 12, fontWeight: '700' },
  txStatus: { color: COLORS.textMuted, fontSize: 12 },
});
