import AsyncStorage from '@react-native-async-storage/async-storage';
import React from 'react';
import { ScrollView, StyleSheet, Text, TouchableOpacity, View } from 'react-native';
import { useDispatch, useSelector } from 'react-redux';
import { PlayerAvatar } from '../components/PlayerAvatar';
import { setApiToken } from '../services/api';
import { realtime } from '../services/socket';
import { logout, RootState } from '../store/store';
import { COLORS, FONTS } from '../theme/tokens';

const MENU_ITEMS = [
  { label: 'My Profile', route: 'Profile' },
  { label: 'Wallet & Statement', route: 'Wallet' },
  { label: 'Game History', route: 'GameHistory' },
  { label: 'Notifications', route: 'Notifications' },
  { label: 'Settings & Language', route: 'Settings' },
  { label: 'Help & Support', route: 'Support' },
];

export const DrawerContent: React.FC<{ navigation: any }> = ({ navigation }) => {
  const dispatch = useDispatch();
  const user = useSelector((s: RootState) => s.auth.user);

  const handleLogout = async () => {
    await AsyncStorage.removeItem('cc_token');
    setApiToken(null);
    realtime.disconnect();
    dispatch(logout());
    navigation.reset({ index: 0, routes: [{ name: 'Login' }] });
  };

  return (
    <View style={styles.container}>
      <View style={styles.header}>
        <PlayerAvatar avatarId={user?.avatarId} clubTier={user?.clubTier} size={46} />
        <View>
          <Text style={styles.name}>{user?.displayName ?? 'Player'}</Text>
          <Text style={styles.club}>{(user?.clubTier ?? 'bronze').toUpperCase()} CLUB</Text>
        </View>
      </View>

      <ScrollView style={styles.list}>
        {MENU_ITEMS.map((item) => (
          <TouchableOpacity
            key={item.route}
            style={styles.menuRow}
            onPress={() => {
              navigation.closeDrawer();
              navigation.navigate(item.route);
            }}
          >
            <Text style={styles.menuText}>{item.label}</Text>
          </TouchableOpacity>
        ))}

        <TouchableOpacity style={[styles.menuRow, styles.logoutRow]} onPress={handleLogout}>
          <Text style={styles.logoutText}>Logout</Text>
        </TouchableOpacity>
      </ScrollView>
    </View>
  );
};

const styles = StyleSheet.create({
  container: { flex: 1, backgroundColor: COLORS.BOTTOM_SHEET, padding: 16 },
  header: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: 12,
    paddingBottom: 14,
    borderBottomWidth: 1,
    borderBottomColor: COLORS.BOTTOM_SHEET_SEPARATOR,
  },
  name: { color: COLORS.TEXT_PRIMARY_SOLID, fontFamily: FONTS.HEADING, fontSize: 16, fontWeight: 'bold' },
  club: { color: COLORS.SUNGLOW, fontSize: 11 },
  list: { marginTop: 10 },
  menuRow: { paddingVertical: 11, borderBottomWidth: 1, borderBottomColor: COLORS.WHITE_08 },
  menuText: { color: COLORS.TEXT_PRIMARY, fontSize: 14, fontWeight: '500' },
  logoutRow: { borderBottomWidth: 0, marginTop: 10 },
  logoutText: { color: COLORS.TIMER_RED, fontSize: 14, fontWeight: 'bold' },
});
