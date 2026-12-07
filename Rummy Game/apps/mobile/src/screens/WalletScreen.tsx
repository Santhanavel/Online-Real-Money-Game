import React, { useEffect } from 'react';
import { Pressable, StyleSheet, Text, View } from 'react-native';
import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import { GameIcon } from '../components/art/GameIcon';
import { IconBadge, Panel, Screen, ScreenHeader, UI } from '../components/ui/Premium';
import type { MainStackParamList } from '../navigation/types';
import { refreshWallet } from '../services/walletSync';
import { useAppStore } from '../store/useAppStore';
import { FONTS } from '../theme/tokens';
import { WalletHero } from './DepositScreen';
import { TxRow } from './TransactionHistoryScreen';

type Props = NativeStackScreenProps<MainStackParamList, 'Wallet'>;

export const inr = (paise: number) =>
  `₹${(paise / 100).toLocaleString('en-IN', { minimumFractionDigits: 0, maximumFractionDigits: 2 })}`;

const ACTIONS = [
  { icon: 'plus', title: 'Add Cash', sub: 'Instant test credit', from: '#2EC27E', to: '#14532D', route: 'Deposit' },
  { icon: 'bank', title: 'Withdraw', sub: 'To your bank account', from: '#5BC0EB', to: '#1D4E89', route: 'Withdrawal' },
  { icon: 'history', title: 'Transactions', sub: 'Every rupee tracked', from: '#A78BFA', to: '#4C1D95', route: 'TransactionHistory' },
] as const;

export function WalletScreen({ navigation }: Props) {
  const wallet = useAppStore(s => s.wallet);
  const transactions = useAppStore(s => s.transactions);
  const total = wallet.availableBalancePaise + wallet.lockedBalancePaise;

  useEffect(() => {
    refreshWallet();
  }, []);

  return (
    <Screen testID="route-Wallet">
      <ScreenHeader title="My Wallet" subtitle="Test mode · money is not real" onBack={() => navigation.goBack()} />
      <View style={styles.row}>
        <Panel style={styles.hero} glow="rgba(232,184,74,0.45)">
          <WalletHero width={110} />
          <Text style={styles.totalLabel}>TOTAL BALANCE</Text>
          <Text style={styles.total}>{inr(total)}</Text>
          <View style={styles.split}>
            <View style={styles.splitCol}>
              <View style={[styles.dot, { backgroundColor: UI.green }]} />
              <Text style={styles.splitLabel}>Playable</Text>
              <Text style={styles.splitValue}>{inr(wallet.availableBalancePaise)}</Text>
            </View>
            <View style={styles.divider} />
            <View style={styles.splitCol}>
              <View style={[styles.dot, { backgroundColor: UI.gold }]} />
              <Text style={styles.splitLabel}>In play</Text>
              <Text style={styles.splitValue}>{inr(wallet.lockedBalancePaise)}</Text>
            </View>
            <View style={styles.divider} />
            <View style={styles.splitCol}>
              <View style={[styles.dot, { backgroundColor: '#5BC0EB' }]} />
              <Text style={styles.splitLabel}>Withdrawing</Text>
              <Text style={styles.splitValue}>{inr(wallet.pendingWithdrawalPaise)}</Text>
            </View>
          </View>
        </Panel>

        <View style={styles.right}>
          <View style={styles.actions}>
            {ACTIONS.map(a => (
              <Pressable
                key={a.title}
                style={({ pressed }) => [styles.action, pressed && styles.pressed]}
                onPress={() => navigation.navigate(a.route)}>
                <IconBadge name={a.icon} size={48} from={a.from} to={a.to} color="#FFFFFF" ring={a.from} />
                <Text style={styles.actionTitle}>{a.title}</Text>
                <Text style={styles.actionSub}>{a.sub}</Text>
              </Pressable>
            ))}
          </View>
          <Panel style={styles.recent}>
            <View style={styles.recentHead}>
              <Text style={styles.sectionLabel}>RECENT ACTIVITY</Text>
              <Pressable onPress={() => navigation.navigate('TransactionHistory')} hitSlop={8}>
                <Text style={styles.seeAll}>See all »</Text>
              </Pressable>
            </View>
            {transactions.length === 0 ? (
              <View style={styles.empty}>
                <GameIcon name="history" size={18} color={UI.muted} />
                <Text style={styles.emptyText}>No activity yet. Add cash or play a table.</Text>
              </View>
            ) : (
              transactions.slice(0, 3).map(t => <TxRow key={t.id} tx={t} compact />)
            )}
          </Panel>
        </View>
      </View>
    </Screen>
  );
}

const styles = StyleSheet.create({
  row: { flex: 1, flexDirection: 'row', gap: 14 },
  hero: { width: 280, alignItems: 'center', justifyContent: 'center', gap: 4 },
  totalLabel: { color: UI.muted, fontFamily: FONTS.semiBold, fontSize: 11, letterSpacing: 1.4, marginTop: 4 },
  total: { color: UI.gold, fontFamily: FONTS.bold, fontSize: 32 },
  split: {
    flexDirection: 'row',
    alignSelf: 'stretch',
    backgroundColor: '#0B1530',
    borderRadius: 14,
    paddingVertical: 10,
    marginTop: 6,
  },
  splitCol: { flex: 1, alignItems: 'center', gap: 2 },
  dot: { width: 8, height: 8, borderRadius: 4 },
  splitLabel: { color: UI.muted, fontFamily: FONTS.medium, fontSize: 10 },
  splitValue: { color: UI.text, fontFamily: FONTS.bold, fontSize: 13 },
  divider: { width: 1, backgroundColor: UI.border },
  right: { flex: 1, gap: 12 },
  actions: { flexDirection: 'row', gap: 12 },
  action: {
    flex: 1,
    alignItems: 'center',
    gap: 4,
    backgroundColor: 'rgba(15,26,56,0.92)',
    borderRadius: 18,
    borderWidth: 1,
    borderColor: UI.border,
    paddingVertical: 14,
  },
  actionTitle: { color: UI.text, fontFamily: FONTS.bold, fontSize: 14 },
  actionSub: { color: UI.muted, fontFamily: FONTS.medium, fontSize: 10 },
  recent: { flex: 1, gap: 4, paddingVertical: 10 },
  recentHead: { flexDirection: 'row', justifyContent: 'space-between', alignItems: 'center', marginBottom: 2 },
  sectionLabel: { color: UI.muted, fontFamily: FONTS.semiBold, fontSize: 11, letterSpacing: 1.2 },
  seeAll: { color: UI.gold, fontFamily: FONTS.bold, fontSize: 12 },
  empty: { flex: 1, flexDirection: 'row', alignItems: 'center', justifyContent: 'center', gap: 8 },
  emptyText: { color: UI.muted, fontFamily: FONTS.medium, fontSize: 12 },
  pressed: { transform: [{ scale: 0.97 }], opacity: 0.9 },
});
