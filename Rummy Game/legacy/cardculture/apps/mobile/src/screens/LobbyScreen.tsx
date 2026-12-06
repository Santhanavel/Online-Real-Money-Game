import { VariantType } from '@cardculture/rummy-engine';
import React, { useCallback, useEffect, useState } from 'react';
import {
  Alert,
  ScrollView,
  StyleSheet,
  Text,
  TouchableOpacity,
  View,
} from 'react-native';
import LinearGradient from 'react-native-linear-gradient';
import Orientation from 'react-native-orientation-locker';
import { useDispatch, useSelector } from 'react-redux';
import { CardsFanIcon, ChipIcon, GiftIcon, MenuIcon, TrophyIcon } from '../components/Icons';
import { PlayerAvatar } from '../components/PlayerAvatar';
import { api } from '../services/api';
import { RootState, setUser, setVariants } from '../store/store';
import { COLORS, FONTS } from '../theme/tokens';

const CATEGORY_CARDS = [
  { key: 'points', title: 'POINTS', subtitle: '13 Cards • Fastest Deal', players: '2.4K Playing', variantType: VariantType.POINTS, cards: 13, accent: ['#8E0E00', '#380000'] as const },
  { key: 'pool101', title: '101 POOL', subtitle: '13 Cards • Drop at 20', players: '1.8K Playing', variantType: VariantType.POOL_101, cards: 13, accent: ['#134E5E', '#092B36'] as const },
  { key: 'pool201', title: '201 POOL', subtitle: '13 Cards • Drop at 25', players: '1.1K Playing', variantType: VariantType.POOL_201, cards: 13, accent: ['#4A148C', '#1D063B'] as const },
  { key: 'pool61', title: '61 POOL', subtitle: '13 Cards • Quick Pool', players: '640 Playing', variantType: VariantType.POOL_61, cards: 13, accent: ['#8B4513', '#3D1D06'] as const },
  { key: 'deals', title: 'DEALS', subtitle: 'Best of 2 / 3 Deals', players: '950 Playing', variantType: VariantType.DEALS, cards: 13, accent: ['#1B5E20', '#0A2E0D'] as const },
  { key: 'points10', title: '10 CARDS', subtitle: 'Ultra-Fast Points', players: '520 Playing', variantType: VariantType.POINTS, cards: 10, accent: ['#B71C1C', '#4A0808'] as const },
];

export const LobbyScreen: React.FC<{ navigation: any }> = ({ navigation }) => {
  const dispatch = useDispatch();
  const user = useSelector((s: RootState) => s.auth.user);
  const [activeTab, setActiveTab] = useState<'cash' | 'practice' | 'tournament'>('practice');

  const loadLobby = useCallback(async () => {
    try {
      const [{ variants }, { user: freshUser }] = await Promise.all([
        api.getVariants(),
        api.getUserSummary(),
      ]);
      dispatch(setVariants(variants));
      dispatch(setUser(freshUser));
    } catch (e: any) {
      Alert.alert('Connection Issue', e.message);
    }
  }, [dispatch]);

  useEffect(() => {
    const unsub = navigation.addListener('focus', () => {
      Orientation.lockToLandscape();
      loadLobby();
    });
    Orientation.lockToLandscape();
    loadLobby();
    return unsub;
  }, [navigation, loadLobby]);

  const handleDailyReward = async () => {
    try {
      const res = await api.claimDailyReward();
      dispatch(setUser(res.user));
      Alert.alert('Daily Reward', `Claimed +${res.reward} practice chips!`);
    } catch (e: any) {
      Alert.alert('Error', e.message);
    }
  };

  return (
    <LinearGradient colors={[COLORS.MAROON_G1, COLORS.APP_THEME, COLORS.MAROON_G4]} style={styles.container}>
      {/* Top Floating Header matching APK Module 4091 & 4309 */}
      <View style={styles.topBar}>
        <TouchableOpacity style={styles.profileView} onPress={() => navigation.openDrawer()}>
          <PlayerAvatar avatarId={user?.avatarId} clubTier={user?.clubTier} size={38} />
          <View>
            <Text style={styles.profileName}>{(user?.displayName ?? 'PLAYER').slice(0, 10).toUpperCase()}</Text>
            <Text style={styles.clubText}>{(user?.clubTier ?? 'bronze').toUpperCase()} CLUB</Text>
          </View>
        </TouchableOpacity>

        <Text style={styles.brandCenter}>CardCulture</Text>

        <View style={styles.rightControls}>
          <TouchableOpacity style={styles.dlcBtn} onPress={handleDailyReward}>
            <GiftIcon size={14} />
            <Text style={styles.dlcText}>+1K</Text>
          </TouchableOpacity>

          <View style={styles.balancePill}>
            <ChipIcon size={16} />
            <Text style={styles.balanceAmt}>{(user?.chips ?? 0).toLocaleString()}</Text>
            <TouchableOpacity onPress={() => navigation.navigate('Wallet')}>
              <LinearGradient colors={[...COLORS.GOLD_GRADIENT]} style={styles.addCashPill}>
                <Text style={styles.addCashText}>+ CHIPS</Text>
              </LinearGradient>
            </TouchableOpacity>
          </View>

          <TouchableOpacity style={styles.hamburger} onPress={() => navigation.openDrawer()}>
            <MenuIcon size={18} />
          </TouchableOpacity>
        </View>
      </View>

      {/* Main Body: Left Vertical Nav Rail + Right Horizontal Game Cards */}
      <View style={styles.homeView}>
        <View style={styles.navigationTabsView}>
          {([
            { key: 'cash', label: 'CASH' },
            { key: 'practice', label: 'PRACTICE' },
            { key: 'tournament', label: 'TOURNEY' },
          ] as const).map((tab) => {
            const active = activeTab === tab.key;
            return (
              <TouchableOpacity key={tab.key} activeOpacity={0.85} onPress={() => setActiveTab(tab.key)}>
                <LinearGradient
                  colors={active ? [...COLORS.GOLD_GRADIENT] : [COLORS.MAROON_G3, COLORS.MAROON_G1]}
                  style={[styles.navItemBtn, active && styles.navItemActive]}
                >
                  <Text style={[styles.navItemText, active && styles.navItemTextActive]}>{tab.label}</Text>
                </LinearGradient>
              </TouchableOpacity>
            );
          })}
        </View>

        {activeTab === 'tournament' ? (
          <View style={styles.tourneyBox}>
            <TrophyIcon size={40} />
            <Text style={styles.tourneyTitle}>Daily Free-Roll & Chip Tournaments</Text>
            <Text style={styles.tourneySub}>Next scheduled tournament opens soon. Try Points or Pool tables now!</Text>
          </View>
        ) : (
          <ScrollView horizontal showsHorizontalScrollIndicator={false} contentContainerStyle={styles.gamesScroll}>
            {CATEGORY_CARDS.map((cat) => (
              <TouchableOpacity
                key={cat.key}
                activeOpacity={0.9}
                onPress={() =>
                  navigation.navigate('GameDetails', {
                    title: cat.title,
                    variantType: cat.variantType,
                    cardsPerPlayer: cat.cards,
                  })
                }
              >
                <LinearGradient colors={[...cat.accent]} style={styles.gameCard}>
                  <View style={styles.watermarkWrap}>
                    <CardsFanIcon size={54} />
                  </View>
                  <View>
                    <Text style={styles.gameCardTitle}>{cat.title}</Text>
                    <Text style={styles.gameCardSub}>{cat.subtitle}</Text>
                  </View>

                  <View style={styles.gameCardFooter}>
                    <View style={styles.onlineBadge}>
                      <View style={styles.greenDot} />
                      <Text style={styles.onlineText}>{cat.players}</Text>
                    </View>
                    <LinearGradient colors={[...COLORS.GOLD_GRADIENT]} style={styles.playBtn}>
                      <Text style={styles.playBtnText}>PLAY</Text>
                    </LinearGradient>
                  </View>
                </LinearGradient>
              </TouchableOpacity>
            ))}
          </ScrollView>
        )}
      </View>

      {/* Bottom-Left My Joined Games / History Shortcut */}
      <View style={styles.bottomBar}>
        <TouchableOpacity style={styles.joinedBubble} onPress={() => navigation.navigate('GameHistory')}>
          <CardsFanIcon size={16} />
          <Text style={styles.joinedText}>Game History</Text>
        </TouchableOpacity>
      </View>
    </LinearGradient>
  );
};

const styles = StyleSheet.create({
  container: { flex: 1, paddingHorizontal: 14, paddingVertical: 10, justifyContent: 'space-between' },
  topBar: { flexDirection: 'row', alignItems: 'center', justifyContent: 'space-between' },
  profileView: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: 8,
    backgroundColor: 'rgba(0,0,0,0.45)',
    paddingRight: 12,
    paddingLeft: 4,
    paddingVertical: 4,
    borderRadius: 24,
    borderWidth: 1,
    borderColor: COLORS.BOURBON,
  },
  profileName: { color: COLORS.TEXT_PRIMARY_SOLID, fontFamily: FONTS.HEADING, fontWeight: 'bold', fontSize: 12 },
  clubText: { color: COLORS.SUNGLOW, fontSize: 9, fontFamily: FONTS.BODY_BOLD },
  brandCenter: { color: COLORS.SUNGLOW, fontFamily: FONTS.HEADING, fontSize: 18, fontWeight: 'bold', letterSpacing: 0.8 },
  rightControls: { flexDirection: 'row', alignItems: 'center', gap: 8 },
  dlcBtn: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: 4,
    backgroundColor: 'rgba(42, 168, 31, 0.25)',
    borderWidth: 1,
    borderColor: COLORS.TIMER_GREEN,
    paddingHorizontal: 10,
    paddingVertical: 6,
    borderRadius: 16,
  },
  dlcText: { color: COLORS.TEXT_PRIMARY_SOLID, fontSize: 11, fontWeight: 'bold' },
  balancePill: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: 6,
    backgroundColor: 'rgba(0,0,0,0.55)',
    borderRadius: 20,
    paddingLeft: 8,
    paddingRight: 3,
    paddingVertical: 3,
    borderWidth: 1,
    borderColor: COLORS.WHITE_12,
  },
  balanceAmt: { color: COLORS.TEXT_PRIMARY_SOLID, fontFamily: FONTS.HEADING, fontWeight: 'bold', fontSize: 13 },
  addCashPill: { paddingHorizontal: 10, paddingVertical: 5, borderRadius: 16 },
  addCashText: { color: COLORS.TEXT_BLACK, fontFamily: FONTS.HEADING, fontWeight: 'bold', fontSize: 11 },
  hamburger: {
    width: 34,
    height: 34,
    borderRadius: 17,
    backgroundColor: 'rgba(0,0,0,0.5)',
    justifyContent: 'center',
    alignItems: 'center',
    borderWidth: 1,
    borderColor: COLORS.WHITE_12,
  },
  homeView: { flex: 1, flexDirection: 'row', alignItems: 'center', marginTop: 6 },
  navigationTabsView: { width: 92, gap: 10, justifyContent: 'center' },
  navItemBtn: {
    height: 52,
    borderRadius: 10,
    justifyContent: 'center',
    alignItems: 'center',
    borderWidth: 1,
    borderColor: COLORS.BOURBON,
  },
  navItemActive: { borderColor: COLORS.TEXT_PRIMARY_SOLID, borderWidth: 1.5 },
  navItemText: { color: COLORS.TEXT_PRIMARY, fontFamily: FONTS.HEADING, fontSize: 12, fontWeight: 'bold' },
  navItemTextActive: { color: COLORS.TEXT_BLACK },
  gamesScroll: { paddingLeft: 14, paddingRight: 10, gap: 14, alignItems: 'center' },
  gameCard: {
    width: 172,
    height: 190,
    borderRadius: 14,
    padding: 14,
    justifyContent: 'space-between',
    borderWidth: 1.5,
    borderColor: COLORS.BOURBON,
    overflow: 'hidden',
  },
  watermarkWrap: { position: 'absolute', right: 8, top: 44, opacity: 0.2 },
  gameCardTitle: { color: COLORS.SUNGLOW, fontFamily: FONTS.HEADING, fontSize: 20, fontWeight: 'bold' },
  gameCardSub: { color: COLORS.TEXT_PRIMARY, fontFamily: FONTS.BODY, fontSize: 11, marginTop: 3 },
  gameCardFooter: { gap: 8 },
  onlineBadge: { flexDirection: 'row', alignItems: 'center', gap: 5 },
  greenDot: { width: 7, height: 7, borderRadius: 4, backgroundColor: COLORS.TIMER_GREEN },
  onlineText: { color: COLORS.TEXT_PRIMARY, fontSize: 10, fontFamily: FONTS.BODY_MEDIUM },
  playBtn: { paddingVertical: 8, borderRadius: 8, alignItems: 'center' },
  playBtnText: { color: COLORS.TEXT_BLACK, fontFamily: FONTS.HEADING, fontWeight: 'bold', fontSize: 13 },
  tourneyBox: {
    flex: 1,
    marginLeft: 18,
    height: 180,
    borderRadius: 14,
    backgroundColor: 'rgba(0,0,0,0.45)',
    borderWidth: 1,
    borderColor: COLORS.BOURBON,
    justifyContent: 'center',
    alignItems: 'center',
    padding: 20,
    gap: 8,
  },
  tourneyTitle: { color: COLORS.SUNGLOW, fontFamily: FONTS.HEADING, fontSize: 18, fontWeight: 'bold' },
  tourneySub: { color: COLORS.TEXT_PRIMARY, fontSize: 12, textAlign: 'center' },
  bottomBar: { flexDirection: 'row', alignItems: 'center' },
  joinedBubble: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: 6,
    backgroundColor: 'rgba(3, 42, 13, 0.9)',
    borderWidth: 1,
    borderColor: COLORS.TIMER_GREEN,
    paddingHorizontal: 12,
    paddingVertical: 5,
    borderRadius: 16,
  },
  joinedText: { color: COLORS.TEXT_PRIMARY_SOLID, fontSize: 11, fontWeight: '600' },
});
