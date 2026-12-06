import React, { useEffect, useState } from 'react';
import { Alert, ScrollView, StyleSheet, Text, TouchableOpacity, View } from 'react-native';
import LinearGradient from 'react-native-linear-gradient';
import Orientation from 'react-native-orientation-locker';
import { useSelector } from 'react-redux';
import { realtime } from '../services/socket';
import { RootState } from '../store/store';
import { COLORS, FONTS } from '../theme/tokens';

export const GameDetailsScreen: React.FC<{ route: any; navigation: any }> = ({ route, navigation }) => {
  const { title, variantType, cardsPerPlayer } = route.params;
  const variants = useSelector((s: RootState) => s.lobby.variants);
  const user = useSelector((s: RootState) => s.auth.user);
  const [playerCount, setPlayerCount] = useState<2 | 6>(2);
  const [joiningId, setJoiningId] = useState<string | null>(null);

  useEffect(() => {
    Orientation.lockToLandscape();
  }, []);

  const filtered = variants.filter(
    (v) =>
      v.variantType === variantType &&
      v.cardsPerPlayer === cardsPerPlayer &&
      v.maxPlayers === playerCount
  );

  const handlePlay = async (variantId: string) => {
    setJoiningId(variantId);
    try {
      await realtime.emitAck('join_game', { variantId });
      navigation.replace('Gameplay');
    } catch (e: any) {
      Alert.alert('Cannot Join Table', e.message);
    } finally {
      setJoiningId(null);
    }
  };

  return (
    <View style={styles.container}>
      {/* Top Center Balance Pill matching APK Module 4829 */}
      <View style={styles.balanceView}>
        <Text style={styles.balanceText}>🪙 {(user?.chips ?? 0).toLocaleString()} Chips</Text>
      </View>

      {/* Header */}
      <View style={styles.header}>
        <TouchableOpacity style={styles.backBtn} onPress={() => navigation.goBack()}>
          <Text style={styles.backText}>← {title}</Text>
        </TouchableOpacity>
        <View style={styles.tabsView}>
          {([2, 6] as const).map((cnt) => (
            <TouchableOpacity
              key={cnt}
              style={[styles.tabPill, playerCount === cnt && styles.tabSelected]}
              onPress={() => setPlayerCount(cnt)}
            >
              <Text style={[styles.tabName, playerCount === cnt && styles.tabNameActive]}>
                {cnt} Players
              </Text>
            </TouchableOpacity>
          ))}
        </View>
        <View style={{ width: 90 }} />
      </View>

      {/* Main Crimson Panel (#820201) with Wrapped Grid of Stake Cards */}
      <View style={styles.mainView}>
        <ScrollView contentContainerStyle={styles.cardsMainView}>
          {filtered.map((v) => (
            <View key={v.id} style={styles.stakeCard}>
              <Text style={styles.stakeTitle}>{v.entryFee} CHIPS</Text>
              <Text style={styles.stakeSub}>
                {v.isTurbo ? '⚡ TURBO • ' : ''}
                {v.turnTimerSec}s Turn • {v.cardsPerPlayer} Cards
              </Text>
              <Text style={styles.stakeDesc}>{v.name}</Text>
              <TouchableOpacity
                disabled={joiningId === v.id}
                onPress={() => handlePlay(v.id)}
                style={{ width: '100%', marginTop: 8 }}
              >
                <LinearGradient colors={[...COLORS.GREEN_GRADIENT]} style={styles.playBtn}>
                  <Text style={styles.playText}>
                    {joiningId === v.id ? 'JOINING...' : 'PLAY NOW'}
                  </Text>
                </LinearGradient>
              </TouchableOpacity>
            </View>
          ))}
        </ScrollView>
      </View>
    </View>
  );
};

const styles = StyleSheet.create({
  container: { flex: 1, backgroundColor: COLORS.GAMEDETAILS_MAINBG },
  balanceView: {
    alignSelf: 'center',
    backgroundColor: COLORS.LOGIN_EDITBOX,
    paddingHorizontal: 18,
    paddingVertical: 4,
    borderBottomLeftRadius: 12,
    borderBottomRightRadius: 12,
    borderWidth: 1,
    borderTopWidth: 0,
    borderColor: COLORS.BOURBON,
  },
  balanceText: { color: COLORS.SUNGLOW, fontFamily: FONTS.HEADING, fontWeight: 'bold', fontSize: 12 },
  header: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'center',
    paddingHorizontal: 14,
    marginTop: 6,
  },
  backBtn: { paddingHorizontal: 10, paddingVertical: 5, backgroundColor: COLORS.WHITE_08, borderRadius: 8 },
  backText: { color: COLORS.TEXT_PRIMARY_SOLID, fontFamily: FONTS.HEADING, fontWeight: 'bold', fontSize: 14 },
  tabsView: { flexDirection: 'row', gap: 6 },
  tabPill: {
    width: 128,
    height: 32,
    borderTopLeftRadius: 10,
    borderTopRightRadius: 10,
    backgroundColor: COLORS.MAROON_G4,
    justifyContent: 'center',
    alignItems: 'center',
    borderWidth: 1,
    borderBottomWidth: 0,
    borderColor: COLORS.BOURBON,
  },
  tabSelected: { backgroundColor: COLORS.GAMEDETAILS_BG, borderColor: COLORS.SUNGLOW },
  tabName: { color: COLORS.TEXT_PRIMARY, fontFamily: FONTS.HEADING, fontWeight: 'bold', fontSize: 13 },
  tabNameActive: { color: COLORS.SUNGLOW },
  mainView: {
    flex: 1,
    backgroundColor: COLORS.GAMEDETAILS_BG,
    borderTopWidth: 1.5,
    borderTopColor: COLORS.SUNGLOW,
    padding: 14,
  },
  cardsMainView: {
    flexDirection: 'row',
    flexWrap: 'wrap',
    justifyContent: 'center',
    gap: 14,
  },
  stakeCard: {
    width: 210,
    backgroundColor: COLORS.MAROON_G1,
    borderRadius: 12,
    padding: 14,
    borderWidth: 1,
    borderColor: COLORS.BOURBON,
    alignItems: 'center',
  },
  stakeTitle: { color: COLORS.SUNGLOW, fontFamily: FONTS.HEADING, fontSize: 20, fontWeight: 'bold' },
  stakeSub: { color: COLORS.TEXT_PRIMARY, fontSize: 11, marginTop: 4 },
  stakeDesc: { color: COLORS.TEXT_SECONDARY, fontSize: 11, marginTop: 2, textAlign: 'center' },
  playBtn: { paddingVertical: 9, borderRadius: 8, alignItems: 'center' },
  playText: { color: COLORS.TEXT_PRIMARY_SOLID, fontFamily: FONTS.HEADING, fontWeight: 'bold', fontSize: 13 },
});
