import React, { useEffect, useState } from 'react';
import {
  Alert,
  ScrollView,
  StyleSheet,
  Text,
  TextInput,
  TouchableOpacity,
  View,
} from 'react-native';
import LinearGradient from 'react-native-linear-gradient';
import Orientation from 'react-native-orientation-locker';
import { useDispatch, useSelector } from 'react-redux';
import { PlayerAvatar } from '../components/PlayerAvatar';
import { api } from '../services/api';
import { RootState, setUser } from '../store/store';
import { COLORS, FONTS, LANGUAGES } from '../theme/tokens';

const ScreenShell: React.FC<{ title: string; navigation: any; children: React.ReactNode }> = ({
  title,
  navigation,
  children,
}) => {
  useEffect(() => {
    Orientation.lockToPortrait();
    return () => Orientation.lockToLandscape();
  }, []);

  return (
    <View style={styles.shell}>
      <View style={styles.topBar}>
        <TouchableOpacity onPress={() => navigation.goBack()} style={styles.backBtn}>
          <Text style={styles.backText}>← Back</Text>
        </TouchableOpacity>
        <Text style={styles.topTitle}>{title}</Text>
        <View style={{ width: 60 }} />
      </View>
      <ScrollView contentContainerStyle={styles.scroll}>{children}</ScrollView>
    </View>
  );
};

export const ProfileScreen: React.FC<{ navigation: any }> = ({ navigation }) => {
  const dispatch = useDispatch();
  const user = useSelector((s: RootState) => s.auth.user);
  const [displayName, setDisplayName] = useState(user?.displayName ?? '');
  const [email, setEmail] = useState(user?.email ?? '');

  const handleSave = async () => {
    try {
      const res = await api.updateProfile({ displayName, email });
      dispatch(setUser(res.user));
      Alert.alert('Saved', 'Profile updated.');
    } catch (e: any) {
      Alert.alert('Error', e.message);
    }
  };

  return (
    <ScreenShell title="My Profile" navigation={navigation}>
      <View style={styles.center}>
        <PlayerAvatar avatarId={user?.avatarId} clubTier={user?.clubTier} size={74} />
        <Text style={styles.subText}>Club Tier: {(user?.clubTier ?? 'bronze').toUpperCase()}</Text>
        <Text style={styles.subText}>
          Games: {user?.totalGames ?? 0} • Wins: {user?.totalWins ?? 0}
        </Text>
      </View>

      <Text style={styles.label}>Display Name</Text>
      <TextInput style={styles.input} value={displayName} onChangeText={setDisplayName} />

      <Text style={styles.label}>Email</Text>
      <TextInput
        style={styles.input}
        value={email}
        onChangeText={setEmail}
        placeholder="you@example.com"
        placeholderTextColor={COLORS.TEXT_SECONDARY}
      />

      <TouchableOpacity onPress={handleSave}>
        <LinearGradient colors={[...COLORS.GOLD_GRADIENT]} style={styles.cta}>
          <Text style={styles.ctaText}>SAVE PROFILE</Text>
        </LinearGradient>
      </TouchableOpacity>
    </ScreenShell>
  );
};

export const WalletScreen: React.FC<{ navigation: any }> = ({ navigation }) => {
  const dispatch = useDispatch();
  const user = useSelector((s: RootState) => s.auth.user);
  const [txns, setTxns] = useState<any[]>([]);

  const load = async () => {
    const res = await api.getTransactions().catch(() => ({ transactions: [] }));
    setTxns(res.transactions);
  };

  useEffect(() => {
    load();
  }, []);

  const topUp = async (amount: number) => {
    const res = await api.addChips(amount);
    dispatch(setUser(res.user));
    load();
    Alert.alert('Chips Added', `+${amount.toLocaleString()} practice chips added!`);
  };

  return (
    <ScreenShell title="Wallet & Chips" navigation={navigation}>
      <View style={styles.card}>
        <Text style={styles.label}>Available Practice Chips</Text>
        <Text style={styles.bigVal}>🪙 {(user?.chips ?? 0).toLocaleString()}</Text>
      </View>

      <Text style={styles.sectionTitle}>Quick Top-Up Packs</Text>
      <View style={styles.packsRow}>
        {[1000, 5000, 10000].map((amt) => (
          <TouchableOpacity key={amt} style={styles.packBtn} onPress={() => topUp(amt)}>
            <Text style={styles.packText}>+{amt.toLocaleString()}</Text>
          </TouchableOpacity>
        ))}
      </View>

      <Text style={styles.sectionTitle}>Account Statement</Text>
      {txns.map((t) => (
        <View key={t.id} style={styles.listRow}>
          <View>
            <Text style={styles.rowTitle}>{t.description}</Text>
            <Text style={styles.rowSub}>{new Date(t.createdAt).toLocaleString()}</Text>
          </View>
          <Text style={[styles.rowAmt, { color: t.amount >= 0 ? COLORS.TIMER_GREEN : COLORS.TIMER_RED }]}>
            {t.amount >= 0 ? `+${t.amount}` : t.amount}
          </Text>
        </View>
      ))}
    </ScreenShell>
  );
};

export const GameHistoryScreen: React.FC<{ navigation: any }> = ({ navigation }) => {
  const [history, setHistory] = useState<any[]>([]);
  useEffect(() => {
    api.getHistory().then((r) => setHistory(r.history)).catch(() => {});
  }, []);

  return (
    <ScreenShell title="Game History" navigation={navigation}>
      {history.length === 0 ? (
        <Text style={styles.subText}>No completed games yet.</Text>
      ) : (
        history.map((h) => (
          <View key={h.id} style={styles.listRow}>
            <View>
              <Text style={styles.rowTitle}>Table {h.tableId.slice(-6)} • Round {h.roundNumber}</Text>
              <Text style={styles.rowSub}>{new Date(h.createdAt).toLocaleString()}</Text>
            </View>
            <Text style={styles.rowAmt}>Pot {h.potAmount}</Text>
          </View>
        ))
      )}
    </ScreenShell>
  );
};

export const NotificationsScreen: React.FC<{ navigation: any }> = ({ navigation }) => {
  const [items, setItems] = useState<any[]>([]);
  useEffect(() => {
    api.getNotifications().then((r) => setItems(r.notifications)).catch(() => {});
  }, []);

  return (
    <ScreenShell title="Notifications" navigation={navigation}>
      {items.length === 0 ? (
        <Text style={styles.subText}>You're all caught up.</Text>
      ) : (
        items.map((n) => (
          <View key={n.id} style={styles.card}>
            <Text style={styles.rowTitle}>{n.title}</Text>
            <Text style={styles.rowSub}>{n.body}</Text>
          </View>
        ))
      )}
    </ScreenShell>
  );
};

export const SupportScreen: React.FC<{ navigation: any }> = ({ navigation }) => {
  const [subject, setSubject] = useState('');
  const [message, setMessage] = useState('');
  const [tickets, setTickets] = useState<any[]>([]);

  const load = () => api.getTickets().then((r) => setTickets(r.tickets)).catch(() => {});
  useEffect(() => {
    load();
  }, []);

  const submit = async () => {
    try {
      await api.createTicket({ subject, category: 'Gameplay', message });
      setSubject('');
      setMessage('');
      load();
      Alert.alert('Submitted', 'Support ticket created.');
    } catch (e: any) {
      Alert.alert('Error', e.message);
    }
  };

  return (
    <ScreenShell title="Help & Support" navigation={navigation}>
      <Text style={styles.label}>Subject</Text>
      <TextInput style={styles.input} value={subject} onChangeText={setSubject} />
      <Text style={styles.label}>Message</Text>
      <TextInput style={[styles.input, { height: 84 }]} multiline value={message} onChangeText={setMessage} />
      <TouchableOpacity onPress={submit}>
        <LinearGradient colors={[...COLORS.GOLD_GRADIENT]} style={styles.cta}>
          <Text style={styles.ctaText}>SUBMIT TICKET</Text>
        </LinearGradient>
      </TouchableOpacity>

      <Text style={styles.sectionTitle}>Your Tickets</Text>
      {tickets.map((t) => (
        <View key={t.id} style={styles.card}>
          <Text style={styles.rowTitle}>{t.subject} ({t.status})</Text>
          <Text style={styles.rowSub}>{t.message}</Text>
        </View>
      ))}
    </ScreenShell>
  );
};

export const SettingsScreen: React.FC<{ navigation: any }> = ({ navigation }) => {
  const dispatch = useDispatch();
  const user = useSelector((s: RootState) => s.auth.user);

  const changeLang = async (lang: string) => {
    const res = await api.updateProfile({ language: lang });
    dispatch(setUser(res.user));
  };

  return (
    <ScreenShell title="Settings & Language" navigation={navigation}>
      <Text style={styles.sectionTitle}>App Language</Text>
      <View style={styles.packsRow}>
        {LANGUAGES.map((l) => (
          <TouchableOpacity
            key={l.key}
            style={[styles.packBtn, user?.language === l.key && { borderColor: COLORS.SUNGLOW }]}
            onPress={() => changeLang(l.key)}
          >
            <Text style={styles.packText}>{l.display}</Text>
          </TouchableOpacity>
        ))}
      </View>
    </ScreenShell>
  );
};

const styles = StyleSheet.create({
  shell: { flex: 1, backgroundColor: COLORS.APP_BG_COLOR },
  topBar: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'space-between',
    padding: 14,
    borderBottomWidth: 1,
    borderBottomColor: COLORS.WHITE_12,
  },
  backBtn: { paddingHorizontal: 10, paddingVertical: 6, backgroundColor: COLORS.WHITE_08, borderRadius: 8 },
  backText: { color: COLORS.TEXT_PRIMARY_SOLID, fontWeight: '600' },
  topTitle: { color: COLORS.SUNGLOW, fontFamily: FONTS.HEADING, fontSize: 18, fontWeight: 'bold' },
  scroll: { padding: 16, gap: 12 },
  center: { alignItems: 'center', gap: 6, marginBottom: 12 },
  subText: { color: COLORS.TEXT_SECONDARY, fontSize: 13 },
  label: { color: COLORS.TEXT_SECONDARY, fontSize: 12, marginTop: 8 },
  input: {
    backgroundColor: COLORS.LOGIN_EDITBOX,
    borderRadius: 10,
    borderWidth: 1,
    borderColor: COLORS.WHITE_12,
    color: COLORS.TEXT_PRIMARY_SOLID,
    paddingHorizontal: 12,
    height: 44,
    marginTop: 4,
  },
  cta: { marginTop: 14, paddingVertical: 12, borderRadius: 10, alignItems: 'center' },
  ctaText: { color: COLORS.TEXT_BLACK, fontWeight: 'bold' },
  card: {
    backgroundColor: COLORS.LOGIN_EDITBOX,
    padding: 14,
    borderRadius: 12,
    borderWidth: 1,
    borderColor: COLORS.WHITE_12,
  },
  bigVal: { color: COLORS.SUNGLOW, fontSize: 24, fontWeight: 'bold', marginTop: 4 },
  sectionTitle: { color: COLORS.TEXT_PRIMARY_SOLID, fontWeight: 'bold', fontSize: 15, marginTop: 12 },
  packsRow: { flexDirection: 'row', flexWrap: 'wrap', gap: 10 },
  packBtn: {
    backgroundColor: COLORS.LOGIN_EDITBOX,
    paddingHorizontal: 16,
    paddingVertical: 10,
    borderRadius: 10,
    borderWidth: 1,
    borderColor: COLORS.WHITE_12,
  },
  packText: { color: COLORS.SUNGLOW, fontWeight: 'bold' },
  listRow: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'center',
    backgroundColor: COLORS.LOGIN_EDITBOX,
    padding: 12,
    borderRadius: 10,
  },
  rowTitle: { color: COLORS.TEXT_PRIMARY_SOLID, fontWeight: '600', fontSize: 13 },
  rowSub: { color: COLORS.TEXT_SECONDARY, fontSize: 11, marginTop: 2 },
  rowAmt: { fontWeight: 'bold', fontSize: 14, color: COLORS.SUNGLOW },
});
