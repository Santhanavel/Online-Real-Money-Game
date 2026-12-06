import React from 'react';
import { Image, Pressable, ScrollView, StyleSheet, Text, View } from 'react-native';
import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import { SafeAreaView } from 'react-native-safe-area-context';
import type { MainStackParamList } from '../navigation/types';
import { useAppStore } from '../store/useAppStore';
import { COLORS, FONTS, REA_COLORS } from '../theme/tokens';

const AVATAR_IMG = require('../assets/ui/profile_avatar.png');

type Props = NativeStackScreenProps<MainStackParamList, 'Profile'>;

export function ProfileScreen({ navigation }: Props) {
  const displayName = useAppStore(s => s.displayName);
  const phone = useAppStore(s => s.phone);
  const stateCode = useAppStore(s => s.stateCode);
  const kycStatus = useAppStore(s => s.kycStatus);
  const wallet = useAppStore(s => s.wallet);
  const logout = useAppStore(s => s.logout);
  const availableInr = (wallet.availableBalancePaise / 100).toFixed(2);

  return (
    <SafeAreaView style={styles.container}>
      <View style={styles.card} testID="route-Profile">
        <View style={styles.headerRow}>
          <View style={styles.userRow}>
            <Image source={AVATAR_IMG} style={styles.avatar} />
            <View>
              <Text style={styles.title}>{displayName}</Text>
              <Text style={styles.sub}>{phone || '+91 • Practice Player'} • IN-{stateCode}</Text>
            </View>
          </View>
          <View style={styles.balancePill}>
            <Text style={styles.balanceLabel}>Balance</Text>
            <Text style={styles.balanceVal}>₹{availableInr}</Text>
          </View>
        </View>

        <ScrollView contentContainerStyle={styles.menuGrid}>
          <Pressable
            style={styles.menuItem}
            onPress={() => navigation.navigate('Deposit')}>
            <Text style={styles.menuTitle}>Add Cash</Text>
            <Text style={styles.menuSub}>Instant top-up</Text>
          </Pressable>
          <Pressable
            style={styles.menuItem}
            onPress={() => navigation.navigate('Settings')}>
            <Text style={styles.menuTitle}>Game Settings</Text>
            <Text style={styles.menuSub}>Sound, Vibration, Card Theme</Text>
          </Pressable>
          <Pressable
            style={styles.menuItem}
            onPress={() => navigation.navigate('Wallet')}>
            <Text style={styles.menuTitle}>Wallet &amp; Statement</Text>
            <Text style={styles.menuSub}>Transactions &amp; balance</Text>
          </Pressable>
          <Pressable
            style={styles.menuItem}
            onPress={() => navigation.navigate('Kyc')}>
            <Text style={styles.menuTitle}>KYC Documents</Text>
            <Text style={styles.menuSub}>Status: {kycStatus}</Text>
          </Pressable>
          <Pressable
            style={styles.menuItem}
            onPress={() => navigation.navigate('ResponsibleGaming')}>
            <Text style={styles.menuTitle}>Responsible Gaming</Text>
            <Text style={styles.menuSub}>Play limits &amp; help</Text>
          </Pressable>
        </ScrollView>

        <View style={styles.row}>
          <Pressable style={styles.cta} onPress={() => navigation.goBack()}>
            <Text style={styles.ctaText}>← Back to Lobby</Text>
          </Pressable>
          <Pressable style={styles.logout} onPress={logout}>
            <Text style={styles.ctaText}>Sign Out</Text>
          </Pressable>
        </View>
      </View>
    </SafeAreaView>
  );
}

const styles = StyleSheet.create({
  container: { flex: 1, backgroundColor: REA_COLORS.primary3, padding: 16, justifyContent: 'center' },
  card: {
    flex: 1,
    backgroundColor: REA_COLORS.accent1,
    borderRadius: 16,
    padding: 16,
    borderWidth: 1,
    borderColor: 'rgba(255,255,255,0.12)',
    gap: 12,
  },
  headerRow: { flexDirection: 'row', justifyContent: 'space-between', alignItems: 'center' },
  userRow: { flexDirection: 'row', alignItems: 'center', gap: 10 },
  avatar: {
    width: 44,
    height: 44,
    borderRadius: 22,
    borderWidth: 2,
    borderColor: REA_COLORS.primary1,
  },
  title: { color: '#FFFFFF', fontFamily: FONTS.bold, fontSize: 16 },
  sub: { color: REA_COLORS.secondary1, fontFamily: FONTS.medium, fontSize: 11 },
  balancePill: {
    backgroundColor: REA_COLORS.primary3,
    borderWidth: 1,
    borderColor: REA_COLORS.primary1,
    borderRadius: 12,
    paddingHorizontal: 12,
    paddingVertical: 6,
    alignItems: 'flex-end',
  },
  balanceLabel: { color: REA_COLORS.secondary2, fontFamily: FONTS.medium, fontSize: 9 },
  balanceVal: { color: REA_COLORS.primary1, fontFamily: FONTS.bold, fontSize: 14 },
  menuGrid: { flexDirection: 'row', flexWrap: 'wrap', gap: 10 },
  menuItem: {
    width: '31.5%',
    backgroundColor: 'rgba(255,255,255,0.06)',
    borderRadius: 12,
    padding: 12,
    borderWidth: 1,
    borderColor: 'rgba(255,255,255,0.1)',
    gap: 4,
  },
  menuTitle: { color: '#FFFFFF', fontFamily: FONTS.bold, fontSize: 13 },
  menuSub: { color: REA_COLORS.secondary1, fontFamily: FONTS.regular, fontSize: 10 },
  row: { flexDirection: 'row', justifyContent: 'space-between', marginTop: 'auto' },
  cta: {
    backgroundColor: 'rgba(255,255,255,0.14)',
    paddingHorizontal: 16,
    paddingVertical: 9,
    borderRadius: 10,
  },
  logout: {
    backgroundColor: COLORS.dangerRed,
    paddingHorizontal: 16,
    paddingVertical: 9,
    borderRadius: 10,
  },
  ctaText: { color: '#FFFFFF', fontFamily: FONTS.bold, fontSize: 12 },
});
