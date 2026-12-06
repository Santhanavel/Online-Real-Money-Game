import React, { useEffect, useState } from 'react';
import {
  Image,
  Pressable,
  ScrollView,
  StyleSheet,
  Text,
  View,
} from 'react-native';
import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import { SafeAreaView } from 'react-native-safe-area-context';
import { MiniTableBubble } from '../components/MiniTableBubble';
import { getPoolConfig } from '../engine/localBotRummy';
import type { MainStackParamList, PoolMode } from '../navigation/types';
import { soundManager } from '../services/soundManager';
import { isTableEnded, useAppStore } from '../store/useAppStore';
import { FONTS } from '../theme/tokens';

const AVATAR_IMG = require('../assets/ui/profile_avatar.png');
const LOGO_IMG = require('../assets/branding/rummyculture_logo.png');

type Props = NativeStackScreenProps<MainStackParamList, 'Lobby'>;
type BottomTab = 'home' | 'tournaments' | 'offers' | 'refer';

interface ModeTile {
  id: PoolMode;
  title: string;
  subtitle: string;
  bg: string;
  border: string;
}

const MODE_TILES: ModeTile[] = [
  {
    id: 'pool_61',
    title: '61 POOL',
    subtitle: 'Out at 61 pts',
    bg: '#123E78',
    border: '#38BDF8',
  },
  {
    id: 'pool_101',
    title: '101 POOL',
    subtitle: 'Out at 101 pts',
    bg: '#0E5E2D',
    border: '#22C55E',
  },
  {
    id: 'pool_201',
    title: '201 POOL',
    subtitle: 'Out at 201 pts',
    bg: '#6E1418',
    border: '#F87171',
  },
  {
    id: 'pool_241',
    title: '241 POOL',
    subtitle: 'Out at 241 pts',
    bg: '#4B1C8C',
    border: '#C084FC',
  },
];

export function LobbyScreen({ navigation }: Props) {
  const [activeTab, setActiveTab] = useState<BottomTab>('home');
  const wallet = useAppStore(s => s.wallet);
  const tables = useAppStore(s => s.tables);
  const setActiveTableId = useAppStore(s => s.setActiveTableId);
  const activeTableIds = Object.keys(tables);
  const availableInr = (wallet.availableBalancePaise / 100).toFixed(2);

  useEffect(() => {
    soundManager.play('enterlobby', 0.7);
  }, []);

  const openMode = (tile: ModeTile) => {
    soundManager.playWithHaptic('lobby_game_type_tab_sound', 15);
    navigation.navigate('TableSelection', {
      mode: tile.id,
      isPractice: false,
    });
  };

  return (
    <SafeAreaView style={styles.container}>
      <View style={styles.root} testID="route-Lobby">
        {/* Top Header Bar */}
        <View style={styles.header}>
          <View style={styles.headerLeft}>
            <Pressable
              style={styles.avatarMenuBtn}
              onPress={() => navigation.navigate('Profile')}>
              <Image source={AVATAR_IMG} style={styles.avatarImg} />
              <Text style={styles.menuLines}>≡</Text>
            </Pressable>
            <View>
              <Image source={LOGO_IMG} style={styles.logoImg} resizeMode="contain" />
              <Text style={styles.onlineTotal}>1v1 Bot Practice Mode</Text>
            </View>
          </View>

          <View style={styles.headerRight}>
            <Pressable
              style={styles.dcChip}
              onPress={() => navigation.navigate('Settings')}>
              <Text style={styles.dcText}>⚙ Settings</Text>
            </Pressable>
            <Pressable
              style={styles.addCashPill}
              onPress={() => navigation.navigate('Deposit')}>
              <Text style={styles.addCashLabel}>Add Cash • {availableInr}</Text>
              <View style={styles.plusCircle}>
                <Text style={styles.plusText}>+</Text>
              </View>
            </Pressable>
          </View>
        </View>

        {/* Pool Mode Cards Row (61, 101, 201, 241 Pool) */}
        <ScrollView
          horizontal
          contentContainerStyle={styles.cardsRow}
          showsHorizontalScrollIndicator={false}>
          {MODE_TILES.map(tile => (
            <Pressable
              key={tile.id}
              style={[
                styles.modeTile,
                { backgroundColor: tile.bg },
              ]}
              onPress={() => openMode(tile)}>
              <View style={[styles.modeEmblem, { borderColor: tile.border }]}>
                <Text style={styles.modeTitle}>{tile.title}</Text>
              </View>
              <Text style={styles.playingText}>{tile.subtitle}</Text>
            </Pressable>
          ))}
        </ScrollView>

        {/* Two Promo Cards Row */}
        <View style={styles.promoRow}>
          <Pressable
            style={styles.promoCard}
            onPress={() =>
              navigation.navigate('TableSelection', {
                mode: 'pool_101',
                isPractice: false,
              })
            }>
            <View>
              <Text style={styles.promoTag}>Pool Rummy Tables</Text>
              <Text style={styles.promoTitle}>61 • 101 • 201 • 241 Pool</Text>
              <Text style={styles.promoLink}>Play vs Bot »</Text>
            </View>
            <View style={styles.promoBadge}>
              <Text style={styles.promoBadgeText}>POOL</Text>
            </View>
          </Pressable>

          <Pressable
            style={styles.promoCard}
            onPress={() => navigation.navigate('Wallet')}>
            <View>
              <Text style={styles.promoTag}>Wallet &amp; Rewards</Text>
              <Text style={styles.promoTitle}>Manage Balance</Text>
              <Text style={styles.promoLink}>Open Wallet »</Text>
            </View>
            <View style={styles.promoBadge}>
              <Text style={styles.promoBadgeText}>₹</Text>
            </View>
          </Pressable>
        </View>

        {/* Active Games Section (Ongoing Eligible Pool Tables) */}
        {(() => {
          const activeEntries = activeTableIds.filter(tid => !isTableEnded(tables[tid]));
          const endedEntries = activeTableIds.filter(tid => isTableEnded(tables[tid]));
          if (activeEntries.length === 0 && endedEntries.length === 0) return null;
          return (
            <View style={styles.activeTablesStrip}>
              {activeEntries.length > 0 ? (
                <>
                  <Text style={styles.activeTablesLabel}>
                    Active Games ({activeEntries.length}/3):
                  </Text>
                  <ScrollView
                    horizontal
                    showsHorizontalScrollIndicator={false}
                    contentContainerStyle={styles.activeTablesScroll}>
                    {activeEntries.map(tid => {
                      const tMatch = tables[tid];
                      return (
                        <Pressable
                          key={tid}
                          style={styles.activeGameCard}
                          onPress={() => {
                            setActiveTableId(tid);
                            navigation.navigate('GameTable', {
                              tableId: tid,
                              mode: tMatch.mode,
                              maxPlayers: tMatch.maxPlayers ?? 2,
                              entryFeePaise: tMatch.entryFeePaise,
                            });
                          }}>
                          <MiniTableBubble
                            tableId={tid}
                            match={tMatch}
                            variant="lobby"
                          />
                          <Text style={styles.returnBadge}>Return »</Text>
                        </Pressable>
                      );
                    })}
                  </ScrollView>
                </>
              ) : null}

              {endedEntries.length > 0 ? (
                <ScrollView
                  horizontal
                  showsHorizontalScrollIndicator={false}
                  contentContainerStyle={styles.activeTablesScroll}>
                  {endedEntries.map(tid => {
                    const tMatch = tables[tid];
                    const cfg = getPoolConfig(tMatch.mode);
                    return (
                      <Pressable
                        key={tid}
                        style={styles.activeTableChip}
                        onPress={() => {
                          setActiveTableId(tid);
                          navigation.navigate('Scoreboard', {
                            tableId: tid,
                            dealNumber: tMatch.dealNumber,
                          });
                        }}>
                        <View style={[styles.activeTableDot, styles.activeTableDotEnded]} />
                        <Text style={styles.activeTableChipText}>
                          {cfg.label} • ₹{tMatch.entryFeePaise / 100} • Ended
                        </Text>
                      </Pressable>
                    );
                  })}
                </ScrollView>
              ) : null}
            </View>
          );
        })()}

        {/* Bottom Centered Floating Pill Navigation */}
        <View style={styles.bottomNavWrap}>
          <View style={styles.bottomNavPill}>
            <Pressable
              style={[styles.navItem, activeTab === 'home' && styles.navItemActive]}
              onPress={() => setActiveTab('home')}>
              <Text style={[styles.navText, activeTab === 'home' && styles.navTextActive]}>
                Home
              </Text>
            </Pressable>
            <Pressable
              style={[styles.navItem, activeTab === 'tournaments' && styles.navItemActive]}
              onPress={() => {
                setActiveTab('tournaments');
                navigation.navigate('Pool101');
              }}>
              <Text
                style={[styles.navText, activeTab === 'tournaments' && styles.navTextActive]}>
                Rules
              </Text>
            </Pressable>
            <Pressable
              style={[styles.navItem, activeTab === 'offers' && styles.navItemActive]}
              onPress={() => {
                setActiveTab('offers');
                navigation.navigate('Wallet');
              }}>
              <Text style={[styles.navText, activeTab === 'offers' && styles.navTextActive]}>
                Wallet
              </Text>
            </Pressable>
            <Pressable
              style={[styles.navItem, activeTab === 'refer' && styles.navItemActive]}
              onPress={() => {
                setActiveTab('refer');
                navigation.navigate('Kyc');
              }}>
              <Text style={[styles.navText, activeTab === 'refer' && styles.navTextActive]}>
                Account
              </Text>
            </Pressable>
          </View>
        </View>
      </View>
    </SafeAreaView>
  );
}

const styles = StyleSheet.create({
  container: { flex: 1, backgroundColor: '#0B0D11' },
  root: { flex: 1, backgroundColor: '#0B0D11', paddingHorizontal: 14, paddingVertical: 8 },
  header: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'space-between',
    marginBottom: 10,
  },
  headerLeft: { flexDirection: 'row', alignItems: 'center', gap: 10 },
  avatarMenuBtn: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: 6,
    backgroundColor: '#171A21',
    paddingHorizontal: 8,
    paddingVertical: 4,
    borderRadius: 18,
    borderWidth: 1,
    borderColor: 'rgba(255,255,255,0.14)',
  },
  avatarImg: { width: 24, height: 24, borderRadius: 12 },
  menuLines: { color: '#CBD5E1', fontSize: 15, fontWeight: '700' },
  logoImg: { width: 125, height: 26 },
  onlineTotal: { color: '#86EFAC', fontFamily: FONTS.semiBold, fontSize: 10 },
  headerRight: { flexDirection: 'row', alignItems: 'center', gap: 10 },
  dcChip: {
    backgroundColor: '#171A21',
    paddingHorizontal: 12,
    paddingVertical: 6,
    borderRadius: 16,
    borderWidth: 1,
    borderColor: 'rgba(255,255,255,0.12)',
  },
  dcText: { color: '#CBD5E1', fontFamily: FONTS.semiBold, fontSize: 11 },
  addCashPill: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: 8,
    backgroundColor: '#1F1608',
    borderWidth: 1,
    borderColor: '#D4A024',
    paddingLeft: 12,
    paddingRight: 4,
    paddingVertical: 3,
    borderRadius: 18,
  },
  addCashLabel: { color: '#FDE68A', fontFamily: FONTS.bold, fontSize: 11 },
  plusCircle: {
    width: 24,
    height: 24,
    borderRadius: 12,
    backgroundColor: '#F59E0B',
    alignItems: 'center',
    justifyContent: 'center',
  },
  plusText: { color: '#111827', fontFamily: FONTS.bold, fontSize: 15, lineHeight: 18 },
  cardsRow: {
    flexGrow: 1,
    gap: 14,
    alignItems: 'center',
    justifyContent: 'center',
    paddingVertical: 4,
  },
  modeTile: {
    width: 142,
    height: 152,
    borderRadius: 12,
    borderWidth: 2,
    borderColor: '#FFFFFF',
    padding: 8,
    alignItems: 'center',
    justifyContent: 'space-between',
    elevation: 5,
  },
  modeEmblem: {
    flex: 1,
    width: '100%',
    borderRadius: 10,
    borderWidth: 1.5,
    backgroundColor: 'rgba(0,0,0,0.22)',
    alignItems: 'center',
    justifyContent: 'center',
    paddingHorizontal: 6,
  },
  modeTitle: {
    color: '#FFFFFF',
    fontFamily: FONTS.bold,
    fontSize: 20,
    textAlign: 'center',
  },
  playingText: {
    color: '#FDE68A',
    fontFamily: FONTS.semiBold,
    fontSize: 10,
    marginTop: 6,
  },
  promoRow: {
    flexDirection: 'row',
    gap: 12,
    marginTop: 8,
  },
  promoCard: {
    flex: 1,
    backgroundColor: '#14171E',
    borderRadius: 12,
    borderWidth: 1,
    borderColor: 'rgba(255,255,255,0.1)',
    paddingHorizontal: 14,
    paddingVertical: 10,
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'space-between',
  },
  promoTag: { color: '#FDE68A', fontFamily: FONTS.medium, fontSize: 10 },
  promoTitle: { color: '#FFFFFF', fontFamily: FONTS.bold, fontSize: 13, marginTop: 2 },
  promoLink: { color: '#F59E0B', fontFamily: FONTS.semiBold, fontSize: 11, marginTop: 2 },
  promoBadge: {
    width: 44,
    height: 44,
    borderRadius: 22,
    backgroundColor: '#78350F',
    borderWidth: 1.5,
    borderColor: '#F5B800',
    alignItems: 'center',
    justifyContent: 'center',
  },
  promoBadgeText: { color: '#FDE68A', fontFamily: FONTS.bold, fontSize: 11 },
  activeTablesStrip: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: 8,
    marginTop: 6,
    paddingHorizontal: 10,
    paddingVertical: 5,
    backgroundColor: 'rgba(25,29,31,0.9)',
    borderRadius: 12,
    borderWidth: 1,
    borderColor: 'rgba(74,222,128,0.45)',
  },
  activeTablesLabel: { color: '#4ADE80', fontFamily: FONTS.bold, fontSize: 11 },
  activeTablesScroll: { flexDirection: 'row', gap: 8 },
  activeTableChip: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: 6,
    backgroundColor: 'rgba(28,168,72,0.18)',
    borderWidth: 1,
    borderColor: '#1CA848',
    borderRadius: 14,
    paddingHorizontal: 10,
    paddingVertical: 4,
  },
  activeTableDot: { width: 6, height: 6, borderRadius: 3, backgroundColor: '#4ADE80' },
  activeTableDotEnded: { backgroundColor: '#F59E0B' },
  activeTableChipText: { color: '#FFFFFF', fontFamily: FONTS.bold, fontSize: 10 },
  activeGameCard: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: 10,
    backgroundColor: '#141A24',
    borderRadius: 12,
    borderWidth: 1,
    borderColor: 'rgba(58,218,224,0.35)',
    paddingHorizontal: 10,
    paddingVertical: 6,
  },
  returnBadge: {
    color: '#4ADE80',
    fontFamily: FONTS.bold,
    fontSize: 10,
  },
  bottomNavWrap: {
    alignItems: 'center',
    marginTop: 10,
  },
  bottomNavPill: {
    flexDirection: 'row',
    backgroundColor: '#14171E',
    borderRadius: 22,
    padding: 4,
    borderWidth: 1,
    borderColor: 'rgba(255,255,255,0.12)',
    gap: 6,
  },
  navItem: {
    paddingHorizontal: 18,
    paddingVertical: 6,
    borderRadius: 18,
    alignItems: 'center',
    justifyContent: 'center',
  },
  navItemActive: {
    backgroundColor: '#2B1508',
    borderWidth: 1,
    borderColor: '#F59E0B',
  },
  navText: { color: '#CBD5E1', fontFamily: FONTS.semiBold, fontSize: 11 },
  navTextActive: { color: '#F59E0B', fontFamily: FONTS.bold },
});
