import React, { useEffect, useMemo, useState } from 'react';
import { FlatList, Pressable, StyleSheet, Text, View } from 'react-native';
import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import { GameIcon, type GameIconName } from '../components/art/GameIcon';
import { BalancePill, IconBadge, Panel, Screen, ScreenHeader, UI } from '../components/ui/Premium';
import type { MainStackParamList } from '../navigation/types';
import { refreshWallet } from '../services/walletSync';
import { useAppStore, type LedgerItem } from '../store/useAppStore';
import { FONTS } from '../theme/tokens';

type Props = NativeStackScreenProps<MainStackParamList, 'TransactionHistory'>;

type Filter = 'all' | 'added' | 'withdrawn' | 'games';

interface TxLook {
  title: string;
  icon: GameIconName;
  color: string;
  sign: '+' | '-' | '';
  group: Exclude<Filter, 'all'>;
}

function lookOf(txType: string): TxLook {
  const t = txType.toLowerCase();
  if (t.startsWith('deposit')) {
    if (t.includes('failed')) return { title: 'Add cash failed', icon: 'help', color: UI.coral, sign: '', group: 'added' };
    if (t.includes('pending')) return { title: 'Add cash pending', icon: 'timer', color: UI.gold, sign: '', group: 'added' };
    return { title: 'Cash added', icon: 'plus', color: UI.green, sign: '+', group: 'added' };
  }
  if (t.startsWith('withdraw')) {
    if (t.includes('reversal')) return { title: 'Withdrawal returned', icon: 'back', color: UI.green, sign: '+', group: 'withdrawn' };
    if (t.includes('settled')) return { title: 'Sent to bank', icon: 'bank', color: '#5BC0EB', sign: '-', group: 'withdrawn' };
    return { title: 'Withdrawal requested', icon: 'bank', color: UI.gold, sign: '-', group: 'withdrawn' };
  }
  if (t.includes('prize') || t.includes('win')) return { title: 'Table winnings', icon: 'trophy', color: UI.green, sign: '+', group: 'games' };
  if (t.includes('refund')) return { title: 'Entry refunded', icon: 'back', color: UI.green, sign: '+', group: 'games' };
  if (t.includes('entry') || t.includes('lock')) return { title: 'Table entry', icon: 'cards', color: UI.coral, sign: '-', group: 'games' };
  return { title: txType.replace(/_/g, ' '), icon: 'coins', color: UI.muted, sign: '', group: 'games' };
}

function when(iso: string) {
  const d = new Date(iso);
  if (Number.isNaN(d.getTime())) return '';
  return d.toLocaleString('en-IN', { day: 'numeric', month: 'short', hour: '2-digit', minute: '2-digit' });
}

export function TxRow({ tx, compact }: { tx: LedgerItem; compact?: boolean }) {
  const look = lookOf(tx.txType);
  return (
    <View style={[styles.row, compact && styles.rowCompact]}>
      <IconBadge name={look.icon} size={compact ? 30 : 38} color={look.color} ring={look.color} />
      <View style={styles.rowMid}>
        <Text style={styles.rowTitle}>{look.title}</Text>
        <Text style={styles.rowSub}>{when(tx.createdAt)}</Text>
      </View>
      {!compact ? (
        <View style={styles.statusChip}>
          <Text style={styles.statusText}>{tx.status}</Text>
        </View>
      ) : null}
      <Text style={[styles.amount, { color: look.sign === '-' ? UI.coral : look.sign === '+' ? UI.green : UI.text }]}>
        {look.sign}₹{(tx.amountPaise / 100).toLocaleString('en-IN')}
      </Text>
    </View>
  );
}

const FILTERS: { id: Filter; label: string; icon: GameIconName }[] = [
  { id: 'all', label: 'All', icon: 'history' },
  { id: 'added', label: 'Added', icon: 'plus' },
  { id: 'withdrawn', label: 'Withdrawn', icon: 'bank' },
  { id: 'games', label: 'Games', icon: 'cards' },
];

export function TransactionHistoryScreen({ navigation }: Props) {
  const transactions = useAppStore(s => s.transactions);
  const wallet = useAppStore(s => s.wallet);
  const [filter, setFilter] = useState<Filter>('all');

  useEffect(() => {
    refreshWallet();
  }, []);

  const list = useMemo(
    () => (filter === 'all' ? transactions : transactions.filter(t => lookOf(t.txType).group === filter)),
    [transactions, filter],
  );

  return (
    <Screen testID="route-TransactionHistory">
      <ScreenHeader
        title="Transactions"
        onBack={() => navigation.goBack()}
        right={<BalancePill amountInr={(wallet.availableBalancePaise / 100).toFixed(2)} />}
      />
      <View style={styles.body}>
        <View style={styles.filters}>
          {FILTERS.map(f => {
            const active = f.id === filter;
            return (
              <Pressable key={f.id} onPress={() => setFilter(f.id)} style={[styles.filter, active && styles.filterOn]}>
                <GameIcon name={f.icon} size={16} color={active ? '#0B1530' : UI.muted} />
                <Text style={[styles.filterText, active && styles.filterTextOn]}>{f.label}</Text>
              </Pressable>
            );
          })}
        </View>
        <Panel style={styles.listPanel}>
          {list.length === 0 ? (
            <View style={styles.empty}>
              <IconBadge name="history" size={54} />
              <Text style={styles.emptyTitle}>Nothing here yet</Text>
              <Text style={styles.emptySub}>Your added cash, withdrawals and table entries show up here.</Text>
            </View>
          ) : (
            <FlatList
              data={list}
              keyExtractor={item => item.id}
              renderItem={({ item }) => <TxRow tx={item} />}
              ItemSeparatorComponent={() => <View style={styles.sep} />}
              showsVerticalScrollIndicator={false}
            />
          )}
        </Panel>
      </View>
    </Screen>
  );
}

const styles = StyleSheet.create({
  body: { flex: 1, flexDirection: 'row', gap: 14 },
  filters: { width: 140, gap: 8 },
  filter: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: 8,
    borderRadius: 14,
    borderWidth: 1,
    borderColor: UI.border,
    backgroundColor: 'rgba(15,26,56,0.92)',
    paddingHorizontal: 12,
    paddingVertical: 10,
  },
  filterOn: { backgroundColor: UI.gold, borderColor: UI.gold },
  filterText: { color: UI.muted, fontFamily: FONTS.bold, fontSize: 13 },
  filterTextOn: { color: '#0B1530' },
  listPanel: { flex: 1, paddingVertical: 6 },
  row: { flexDirection: 'row', alignItems: 'center', gap: 10, paddingVertical: 8 },
  rowCompact: { paddingVertical: 4 },
  rowMid: { flex: 1 },
  rowTitle: { color: UI.text, fontFamily: FONTS.bold, fontSize: 13 },
  rowSub: { color: UI.muted, fontFamily: FONTS.medium, fontSize: 10, marginTop: 1 },
  statusChip: { borderWidth: 1, borderColor: UI.border, borderRadius: 10, paddingHorizontal: 8, paddingVertical: 2 },
  statusText: { color: UI.muted, fontFamily: FONTS.semiBold, fontSize: 10, textTransform: 'capitalize' },
  amount: { fontFamily: FONTS.bold, fontSize: 15, minWidth: 80, textAlign: 'right' },
  sep: { height: 1, backgroundColor: UI.border },
  empty: { flex: 1, alignItems: 'center', justifyContent: 'center', gap: 6 },
  emptyTitle: { color: UI.text, fontFamily: FONTS.bold, fontSize: 15 },
  emptySub: { color: UI.muted, fontFamily: FONTS.medium, fontSize: 12 },
});
