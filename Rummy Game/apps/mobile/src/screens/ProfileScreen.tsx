import { showDialog } from '../components/ui/AppDialog';
import React, { useEffect, useState } from 'react';
import { Modal, Pressable, StyleSheet, Text, TextInput, View } from 'react-native';
import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import { GameIcon, type GameIconName } from '../components/art/GameIcon';
import { AvatarArt } from '../components/art/TableArt';
import { GoldButton, IconBadge, Screen, ScreenHeader, UI } from '../components/ui/Premium';
import type { MainStackParamList } from '../navigation/types';
import { apiRequest } from '../services/apiClient';
import { handleStaleSession, OFFLINE_TOKEN, refreshWallet } from '../services/walletSync';
import { useAppStore } from '../store/useAppStore';
import { FONTS } from '../theme/tokens';
import { inr } from './WalletScreen';
import { AVATAR_IMAGES } from '../assets/art';

type Props = NativeStackScreenProps<MainStackParamList, 'Profile'>;

type MenuItem = {
  icon: GameIconName;
  title: string;
  sub: string;
  from: string;
  to: string;
  route: 'Wallet' | 'Withdrawal' | 'TransactionHistory' | 'Pool101' | 'Settings';
};

const MENU: MenuItem[] = [
  { icon: 'wallet', title: 'Wallet', sub: 'Balance', from: '#1C8C83', to: '#0B3B3C', route: 'Wallet' },
  { icon: 'bank', title: 'Withdraw', sub: 'To bank', from: '#5BC0EB', to: '#1D4E89', route: 'Withdrawal' },
  { icon: 'history', title: 'Transactions', sub: 'History', from: '#A78BFA', to: '#4C1D95', route: 'TransactionHistory' },
  { icon: 'help', title: 'How to Play', sub: 'Rules', from: '#E8B84A', to: '#92400E', route: 'Pool101' },
  { icon: 'settings', title: 'Settings', sub: 'Sound & server', from: '#64748B', to: '#1E293B', route: 'Settings' },
];

const STATES = ['KA', 'TN', 'KL', 'MH', 'DL', 'UP', 'GJ', 'WB', 'RJ', 'AP', 'TS'];

function EditProfileModal({ visible, onClose }: { visible: boolean; onClose: () => void }) {
  const displayName = useAppStore(s => s.displayName);
  const stateCode = useAppStore(s => s.stateCode);
  const token = useAppStore(s => s.token);
  const setDisplayName = useAppStore(s => s.setDisplayName);
  const setStateCode = useAppStore(s => s.setStateCode);
  const avatarIndex = useAppStore(s => s.avatarIndex);
  const setAvatarIndex = useAppStore(s => s.setAvatarIndex);
  const [pic, setPic] = useState(avatarIndex);
  const [name, setName] = useState(displayName);
  const [st, setSt] = useState(stateCode);
  const [err, setErr] = useState<string | null>(null);
  const [busy, setBusy] = useState(false);

  useEffect(() => {
    if (visible) {
      setName(displayName);
      setSt(stateCode);
      setPic(avatarIndex);
      setErr(null);
    }
  }, [visible, displayName, stateCode, avatarIndex]);

  const save = async () => {
    const clean = name.trim().replace(/\s+/g, ' ');
    if (clean.length < 3 || clean.length > 20) return setErr('Name must be 3–20 characters.');
    if (!/^[\p{L}\p{N} _.]+$/u.test(clean)) return setErr('Use letters, numbers, space, _ or . only.');
    setBusy(true);
    try {
      if (token && token !== OFFLINE_TOKEN) {
        await apiRequest('/auth/profile', { method: 'POST', token, body: { displayName: clean, stateCode: st } });
      }
      setDisplayName(clean);
      setStateCode(st);
      setAvatarIndex(pic);
      onClose();
    } catch (e) {
      if (!handleStaleSession(e)) setErr(e instanceof Error ? e.message : 'Could not save');
    } finally {
      setBusy(false);
    }
  };

  return (
    <Modal visible={visible} transparent animationType="fade" supportedOrientations={['landscape', 'portrait']} onRequestClose={onClose}>
      <View style={styles.scrim}>
        <View style={styles.sheet}>
          <View style={styles.sheetHead}>
            <AvatarArt name={name || displayName} isSelf avatarIndex={pic} size={46} />
            <Text style={styles.sheetTitle}>Edit Profile</Text>
            <Pressable onPress={onClose} hitSlop={10} style={styles.closeBtn}>
              <GameIcon name="leave" size={16} color={UI.muted} />
            </Pressable>
          </View>
          <Text style={styles.fieldLabel}>AVATAR</Text>
          <View style={styles.avatarGrid}>
            {AVATAR_IMAGES.map((_, i) => (
              <Pressable
                key={i}
                accessibilityLabel={`Avatar ${i + 1}`}
                onPress={() => setPic(i)}
                style={[styles.avatarPick, pic === i && styles.avatarPickOn]}>
                <AvatarArt name="" avatarIndex={i} size={36} />
              </Pressable>
            ))}
          </View>
          <Text style={styles.fieldLabel}>PLAYER NAME</Text>
          <TextInput
            style={styles.field}
            value={name}
            onChangeText={setName}
            maxLength={20}
            placeholder="Your table name"
            placeholderTextColor="#64748B"
          />
          <Text style={styles.fieldLabel}>STATE</Text>
          <View style={styles.stateRow}>
            {STATES.map(code => (
              <Pressable key={code} onPress={() => setSt(code)} style={[styles.stateChip, st === code && styles.stateOn]}>
                <Text style={[styles.stateText, st === code && { color: '#0B1530' }]}>{code}</Text>
              </Pressable>
            ))}
          </View>
          {err ? <Text style={styles.err}>{err}</Text> : null}
          <GoldButton label={busy ? 'Saving…' : 'Save changes'} icon="check" onPress={save} disabled={busy} />
        </View>
      </View>
    </Modal>
  );
}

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
  const onlineModeEnabled = useAppStore(s => s.onlineModeEnabled);
  const logout = useAppStore(s => s.logout);
  const [editing, setEditing] = useState(false);

  useEffect(() => {
    refreshWallet();
  }, []);

  const confirmLogout = () =>
    showDialog(
      'Sign out?',
      'You can sign back in any time with your phone number.',
      [
        { text: 'Stay', style: 'cancel' },
        { text: 'Sign out', style: 'destructive', onPress: logout },
      ],
      { icon: 'logout' },
    );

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
        <View style={styles.avatarRing}>
          <AvatarArt name={displayName} isSelf size={64} />
        </View>
        <View style={styles.identity}>
          <View style={styles.nameRow}>
            <Text style={styles.name} numberOfLines={1}>{displayName}</Text>
            <Pressable style={styles.editBtn} onPress={() => setEditing(true)} hitSlop={8}>
              <GameIcon name="palette" size={13} color={UI.gold} />
              <Text style={styles.editText}>Edit</Text>
            </Pressable>
          </View>
          <View style={styles.idRow}>
            <GameIcon name="user" size={13} color={UI.muted} />
            <Text style={styles.phone}>{phone || 'Guest player'}</Text>
            <View style={[styles.modeChip, { borderColor: onlineModeEnabled ? UI.teal : UI.border }]}>
              <View style={[styles.dot, { backgroundColor: onlineModeEnabled ? UI.teal : UI.muted }]} />
              <Text style={styles.modeChipText}>{onlineModeEnabled ? 'Online' : 'Practice'}</Text>
            </View>
          </View>
          <View style={styles.stats}>
            <Stat icon="coins" label="Available balance" value={inr(wallet.availableBalancePaise)} color={UI.gold} />
            <Stat icon="bank" label="Withdrawable" value={inr(wallet.withdrawablePaise ?? 0)} color={UI.green} />
          </View>
        </View>
        <GoldButton label="Add Cash" icon="plus" onPress={() => navigation.navigate('Deposit')} style={styles.addCash} />
      </View>
      <EditProfileModal visible={editing} onClose={() => setEditing(false)} />

      {/* Menu */}
      <View style={styles.menu}>
        {MENU.map(item => (
          <Pressable
            key={item.title}
            style={({ pressed }) => [styles.tile, pressed && styles.pressed]}
            onPress={() => navigation.navigate(item.route)}>
            <IconBadge name={item.icon} size={38} from={item.from} to={item.to} color="#FFFFFF" ring={item.from} />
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
    borderWidth: 1.5,
    borderColor: 'rgba(232,184,74,0.55)',
    backgroundColor: '#1B1F4A',
    paddingHorizontal: 20,
    paddingVertical: 20,
  },
  avatarRing: { padding: 4, borderRadius: 48, borderWidth: 2, borderColor: UI.gold },
  identity: { flex: 1, gap: 3, minWidth: 0 },
  nameRow: { flexDirection: 'row', alignItems: 'center', gap: 8 },
  editBtn: { flexDirection: 'row', alignItems: 'center', gap: 4, borderWidth: 1, borderColor: 'rgba(232,184,74,0.6)', borderRadius: 12, paddingHorizontal: 8, paddingVertical: 2 },
  editText: { color: UI.gold, fontFamily: FONTS.bold, fontSize: 11 },
  name: { color: UI.text, fontFamily: FONTS.bold, fontSize: 20, flexShrink: 1 },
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
  stats: { flexDirection: 'row', flexWrap: 'wrap', columnGap: 20, rowGap: 4, marginTop: 4 },
  stat: { flexDirection: 'row', alignItems: 'center', gap: 6 },
  statValue: { fontFamily: FONTS.bold, fontSize: 15 },
  statLabel: { color: UI.muted, fontFamily: FONTS.medium, fontSize: 10 },
  addCash: { alignSelf: 'center' },
  menu: { flexDirection: 'row', gap: 10, marginTop: 12 },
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
    paddingVertical: 10,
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
  scrim: { flex: 1, backgroundColor: 'rgba(3,6,16,0.75)', alignItems: 'center', justifyContent: 'center' },
  sheet: {
    width: 560,
    backgroundColor: '#0F1A38',
    borderRadius: 22,
    borderWidth: 1.5,
    borderColor: 'rgba(232,184,74,0.6)',
    padding: 16,
    gap: 8,
  },
  sheetHead: { flexDirection: 'row', alignItems: 'center', gap: 10 },
  sheetTitle: { flex: 1, color: UI.text, fontFamily: FONTS.bold, fontSize: 18 },
  closeBtn: { padding: 4 },
  fieldLabel: { color: UI.muted, fontFamily: FONTS.semiBold, fontSize: 10, letterSpacing: 1.2, marginTop: 2 },
  field: {
    height: 42,
    backgroundColor: '#0B1530',
    borderRadius: 12,
    borderWidth: 1,
    borderColor: UI.border,
    color: UI.text,
    fontFamily: FONTS.bold,
    fontSize: 15,
    paddingHorizontal: 12,
  },
  avatarGrid: { flexDirection: 'row', flexWrap: 'wrap', gap: 6 },
  avatarPick: { borderRadius: 24, padding: 2, borderWidth: 2, borderColor: 'transparent' },
  avatarPickOn: { borderColor: UI.gold },
  stateRow: { flexDirection: 'row', flexWrap: 'wrap', gap: 6 },
  stateChip: { borderWidth: 1, borderColor: UI.border, borderRadius: 10, paddingHorizontal: 9, paddingVertical: 4 },
  stateOn: { backgroundColor: UI.gold, borderColor: UI.gold },
  stateText: { color: UI.muted, fontFamily: FONTS.bold, fontSize: 11 },
  err: { color: UI.coral, fontFamily: FONTS.semiBold, fontSize: 11 },
});
