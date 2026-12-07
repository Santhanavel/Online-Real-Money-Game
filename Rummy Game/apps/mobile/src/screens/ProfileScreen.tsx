import { showDialog } from '../components/ui/AppDialog';
import React, { useEffect } from 'react';
import { Pressable, StyleSheet, Text, View } from 'react-native';
import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import Svg, { Defs, LinearGradient, Rect, Stop } from 'react-native-svg';
import { GameIcon, type GameIconName } from '../components/art/GameIcon';
import { AvatarArt } from '../components/art/TableArt';
import { GoldButton, IconBadge, Screen, ScreenHeader, UI } from '../components/ui/Premium';
import type { MainStackParamList } from '../navigation/types';
import { refreshWallet } from '../services/walletSync';
import { useAppStore } from '../store/useAppStore';
import { FONTS } from '../theme/tokens';
import { inr } from './WalletScreen';

type Props = NativeStackScreenProps<MainStackParamList, 'Profile'>;

type MenuItem = {
  icon: GameIconName;
  title: string;
  sub: string;
  from: string;
  to: string;
  route: 'Wallet' | 'Withdrawal' | 'TransactionHistory' | 'Pool101' | 'Settings' | 'ResponsibleGaming';
};

const MENU: MenuItem[] = [
  { icon: 'wallet', title: 'Wallet', sub: 'Balance', from: '#1C8C83', to: '#0B3B3C', route: 'Wallet' },
  { icon: 'bank', title: 'Withdraw', sub: 'To bank', from: '#5BC0EB', to: '#1D4E89', route: 'Withdrawal' },
  { icon: 'history', title: 'Transactions', sub: 'History', from: '#A78BFA', to: '#4C1D95', route: 'TransactionHistory' },
  { icon: 'help', title: 'How to Play', sub: 'Rules', from: '#E8B84A', to: '#92400E', route: 'Pool101' },
  { icon: 'settings', title: 'Settings', sub: 'Sound & server', from: '#64748B', to: '#1E293B', route: 'Settings' },
  { icon: 'shield', title: 'Play Safe', sub: 'Limits & breaks', from: '#E55381', to: '#831843', route: 'ResponsibleGaming' },
];

function Stat({ icon, label, value, color }: { icon: GameIconName; label: string; value: string; color: string }) {
  return (
    <View style={styles.stat}>
      <GameIcon name={icon} size={18} color={color} />
      <View>
        <Text style={[styles.statValue, { color }]}>{value}</Text>
        <Text style={styles.statLabel}>{label}</Text>
      </View>
    </View>
  );
}

export function ProfileScreen({ navigation }: Props) {
  const displayName = useAppStore(s => s.displayName);
  const phone = useAppStore(s => s.phone);
  const wallet = useAppStore(s => s.wallet);
  const bankAccounts = useAppStore(s => s.bankAccounts);
  const onlineModeEnabled = useAppStore(s => s.onlineModeEnabled);
  const logout = useAppStore(s => s.logout);

  useEffect(() => {
    refreshWallet();
  }, []);

  const confirmLogout = () =>
    showDialog('Sign out?', 'You can sign back in with your phone number.', [
      { text: 'Stay', style: 'cancel' },
      { text: 'Sign out', style: 'destructive', onPress: logout },
    ]);

  return (
    <Screen testID="route-Profile">
      <ScreenHeader
        title="My Profile"
        onBack={() => navigation.goBack()}
        right={
          <Pressable style={({ pressed }) => [styles.logout, pressed && styles.pressed]} onPress={confirmLogout}>
            <GameIcon name="logout" size={15} color={UI.coral} />
            <Text style={styles.logoutText}>Sign out</Text>
          </Pressable>
        }
      />

      {/* Hero banner */}
      <View style={styles.hero}>
        <Svg width="100%" height="100%" style={StyleSheet.absoluteFill}>
          <Defs>
            <LinearGradient id="profHero" x1="0" y1="0" x2="1" y2="1">
              <Stop offset="0" stopColor="#3B1F5C" />
              <Stop offset="0.55" stopColor="#16244A" />
              <Stop offset="1" stopColor="#0F4C5C" />
            </LinearGradient>
          </Defs>
          <Rect x="0" y="0" width="100%" height="100%" rx="20" fill="url(#profHero)" />
          <Rect x="1" y="1" width="99.6%" height="98%" rx="19" fill="none" stroke="#E8B84A" strokeOpacity={0.45} />
        </Svg>
        <View style={styles.avatarRing}>
          <AvatarArt name={displayName} isSelf size={78} />
        </View>
        <View style={styles.identity}>
          <Text style={styles.name} numberOfLines={1}>{displayName}</Text>
          <View style={styles.idRow}>
            <GameIcon name="user" size={13} color={UI.muted} />
            <Text style={styles.phone}>{phone || 'Guest player'}</Text>
            <View style={[styles.modeChip, { borderColor: onlineModeEnabled ? UI.teal : UI.border }]}>
              <View style={[styles.dot, { backgroundColor: onlineModeEnabled ? UI.teal : UI.muted }]} />
              <Text style={styles.modeChipText}>{onlineModeEnabled ? 'Online' : 'Practice'}</Text>
            </View>
          </View>
          <View style={styles.stats}>
            <Stat icon="coins" label="Playable" value={inr(wallet.availableBalancePaise)} color={UI.gold} />
            <Stat icon="cards" label="In play" value={inr(wallet.lockedBalancePaise)} color={UI.text} />
            <Stat icon="bank" label="Bank accounts" value={String(bankAccounts.length)} color="#5BC0EB" />
          </View>
        </View>
        <GoldButton label="Add Cash" icon="plus" onPress={() => navigation.navigate('Deposit')} style={styles.addCash} />
      </View>

      {/* Menu */}
      <View style={styles.menu}>
        {MENU.map(item => (
          <Pressable
            key={item.title}
            style={({ pressed }) => [styles.tile, pressed && styles.pressed]}
            onPress={() => navigation.navigate(item.route)}>
            <IconBadge name={item.icon} size={46} from={item.from} to={item.to} color="#FFFFFF" ring={item.from} />
            <Text style={styles.tileTitle} numberOfLines={1}>{item.title}</Text>
            <Text style={styles.tileSub} numberOfLines={1}>{item.sub}</Text>
          </Pressable>
        ))}
      </View>
    </Screen>
  );
}

const styles = StyleSheet.create({
  hero: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: 16,
    borderRadius: 20,
    overflow: 'hidden',
    paddingHorizontal: 18,
    paddingVertical: 14,
  },
  avatarRing: { padding: 4, borderRadius: 48, borderWidth: 2, borderColor: UI.gold },
  identity: { flex: 1, gap: 4 },
  name: { color: UI.text, fontFamily: FONTS.bold, fontSize: 22 },
  idRow: { flexDirection: 'row', alignItems: 'center', gap: 6 },
  phone: { color: UI.muted, fontFamily: FONTS.medium, fontSize: 12 },
  modeChip: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: 4,
    borderWidth: 1,
    borderRadius: 10,
    paddingHorizontal: 8,
    paddingVertical: 2,
    marginLeft: 4,
  },
  dot: { width: 7, height: 7, borderRadius: 4 },
  modeChipText: { color: UI.muted, fontFamily: FONTS.semiBold, fontSize: 10 },
  stats: { flexDirection: 'row', gap: 22, marginTop: 6 },
  stat: { flexDirection: 'row', alignItems: 'center', gap: 6 },
  statValue: { fontFamily: FONTS.bold, fontSize: 16 },
  statLabel: { color: UI.muted, fontFamily: FONTS.medium, fontSize: 10 },
  addCash: { alignSelf: 'center' },
  menu: { flex: 1, flexDirection: 'row', gap: 10, marginTop: 12 },
  tile: {
    flex: 1,
    alignItems: 'center',
    justifyContent: 'center',
    gap: 4,
    backgroundColor: 'rgba(15,26,56,0.92)',
    borderRadius: 18,
    borderWidth: 1,
    borderColor: UI.border,
    paddingHorizontal: 4,
  },
  tileTitle: { color: UI.text, fontFamily: FONTS.bold, fontSize: 13 },
  tileSub: { color: UI.muted, fontFamily: FONTS.medium, fontSize: 10 },
  logout: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: 6,
    borderWidth: 1,
    borderColor: 'rgba(255,122,89,0.5)',
    borderRadius: 14,
    paddingHorizontal: 12,
    paddingVertical: 6,
  },
  logoutText: { color: UI.coral, fontFamily: FONTS.bold, fontSize: 12 },
  pressed: { transform: [{ scale: 0.97 }], opacity: 0.9 },
});
