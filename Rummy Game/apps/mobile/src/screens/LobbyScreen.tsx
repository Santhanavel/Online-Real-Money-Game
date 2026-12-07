import React, { useEffect, useState } from 'react';
import {
  Pressable,
  ScrollView,
  StyleSheet,
  Text,
  View,
} from 'react-native';
import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import { SafeAreaView } from 'react-native-safe-area-context';
import { MiniTableBubble } from '../components/MiniTableBubble';
import { GameIcon } from '../components/art/GameIcon';
import { AvatarArt, BrandLogo } from '../components/art/TableArt';
import { ModeTileArt } from '../components/art/Badges';
import { Backdrop, IconBadge } from '../components/ui/Premium';
import { POOL_MODES } from './RulesScreen';
import { getPoolConfig } from '../engine/localBotRummy';
import type { MainStackParamList, PoolMode } from '../navigation/types';
import { soundManager } from '../services/soundManager';
import { refreshWallet } from '../services/walletSync';
import { isTableEnded, useAppStore } from '../store/useAppStore';
import { COLORS, FONTS } from '../theme/tokens';

type Props = NativeStackScreenProps<MainStackParamList, 'Lobby'>;
type RailTab = 'cash' | 'tournaments' | 'practice' | 'my_games';

interface ModeTile {
  id: PoolMode;
  title: string;
  subtitle: string;
  bg: string;
  border: string;
}

const TILE_GAP = 18;

const MODE_TILES: ModeTile[] = POOL_MODES.map(m => ({
  id: m.id,
  title: `${getPoolConfig(m.id).limit} POOL`,
  subtitle: `Out at ${getPoolConfig(m.id).limit} pts`,
  bg: m.bg,
  border: m.accent,
}));

export function LobbyScreen({ navigation }: Props) {
  const wallet = useAppStore(s => s.wallet);
  const displayName = useAppStore(s => s.displayName);
  const tables = useAppStore(s => s.tables);
  const setActiveTableId = useAppStore(s => s.setActiveTableId);
  const onlineModeEnabled = useAppStore(s => s.onlineModeEnabled);
  const setOnlineModeEnabled = useAppStore(s => s.setOnlineModeEnabled);
  const [railTab, setRailTab] = useState<RailTab>(onlineModeEnabled ? 'cash' : 'practice');
  const [tileSize, setTileSize] = useState({ w: 0, h: 0 });
  const activeTableIds = Object.keys(tables);
  const availableInr = (wallet.availableBalancePaise / 100).toFixed(2);

  useEffect(() => {
    soundManager.play('enterlobby', 0.7);
  }, []);

  useEffect(() => {
    const unsub = navigation.addListener('focus', () => {
      refreshWallet();
    });
    refreshWallet();
    return unsub;
  }, [navigation]);

  const openMode = (tile: ModeTile) => {
    soundManager.playWithHaptic('lobby_game_type_tab_sound', 15);
    navigation.navigate('TableSelection', {
      mode: tile.id,
      isPractice: !onlineModeEnabled,
    });
  };

  return (
    <SafeAreaView style={styles.container}>
      <Backdrop />
      <View style={styles.root} testID="route-Lobby">
        {/* Top Header Bar */}
        <View style={styles.header}>
          <View>
            <BrandLogo width={140} />
            <Pressable onPress={() => setOnlineModeEnabled(!onlineModeEnabled)}>
              <Text style={styles.onlineTotal}>
                {onlineModeEnabled ? '● Online Multiplayer · tap to switch' : '● Offline Bot Practice · tap for Online'}
              </Text>
            </Pressable>
          </View>

          <View style={styles.headerRight}>
            <Pressable
              style={styles.addCashPill}
              onPress={() => navigation.navigate('Deposit')}>
              <GameIcon name="coins" size={16} color="#E8B84A" />
              <Text style={styles.addCashLabel}>₹{availableInr}</Text>
              <View style={styles.addCashBadge}>
                <GameIcon name="plus" size={12} color="#0B1530" />
                <Text style={styles.addCashBadgeText}>ADD</Text>
              </View>
            </Pressable>
            <Pressable
              style={styles.profilePill}
              onPress={() => navigation.navigate('Profile')}>
              <View style={styles.profileText}>
                <Text style={styles.profileName} numberOfLines={1}>{displayName}</Text>
                <Text style={styles.profileSub}>My Profile</Text>
              </View>
              <View style={styles.profileRing}>
                <AvatarArt name={displayName} isSelf size={34} />
              </View>
            </Pressable>
          </View>
        </View>

        {/* Main Content: Left Vertical REA Rail + Right Carousel & Utility Bar */}
        <View style={styles.mainSplit}>
          <View style={styles.leftRail}>
            <Pressable
              style={styles.railBtn}
              onPress={() => {
                setRailTab('cash');
                setOnlineModeEnabled(true);
              }}>
              <IconBadge name="cash" size={40} color={railTab === 'cash' ? '#0B1530' : '#9FB3D1'} from={railTab === 'cash' ? '#FFE08A' : '#16244A'} to={railTab === 'cash' ? '#D9982B' : '#0B1530'} ring={railTab === 'cash' ? '#E8B84A' : 'rgba(255,255,255,0.12)'} />
              <Text style={[styles.railLabel, railTab === 'cash' && styles.railLabelActive]}>
                ONLINE
              </Text>
            </Pressable>

            <Pressable
              style={styles.railBtn}
              onPress={() => {
                setRailTab('practice');
                setOnlineModeEnabled(false);
              }}>
              <IconBadge name="practice" size={40} color={railTab === 'practice' ? '#0B1530' : '#9FB3D1'} from={railTab === 'practice' ? '#FFE08A' : '#16244A'} to={railTab === 'practice' ? '#D9982B' : '#0B1530'} ring={railTab === 'practice' ? '#E8B84A' : 'rgba(255,255,255,0.12)'} />
              <Text style={[styles.railLabel, railTab === 'practice' && styles.railLabelActive]}>
                PRACTICE
              </Text>
            </Pressable>

            <Pressable
              style={styles.railBtn}
              onPress={() => {
                setRailTab('tournaments');
                navigation.navigate('Pool101');
              }}>
              <IconBadge name="help" size={40} color={railTab === 'tournaments' ? '#0B1530' : '#9FB3D1'} from={railTab === 'tournaments' ? '#FFE08A' : '#16244A'} to={railTab === 'tournaments' ? '#D9982B' : '#0B1530'} ring={railTab === 'tournaments' ? '#E8B84A' : 'rgba(255,255,255,0.12)'} />
              <Text
                style={[styles.railLabel, railTab === 'tournaments' && styles.railLabelActive]}>
                RULES
              </Text>
            </Pressable>

            <Pressable
              style={styles.railBtn}
              onPress={() => {
                setRailTab('my_games');
                navigation.navigate('Wallet');
              }}>
              <IconBadge name="wallet" size={40} color={railTab === 'my_games' ? '#0B1530' : '#9FB3D1'} from={railTab === 'my_games' ? '#FFE08A' : '#16244A'} to={railTab === 'my_games' ? '#D9982B' : '#0B1530'} ring={railTab === 'my_games' ? '#E8B84A' : 'rgba(255,255,255,0.12)'} />
              <Text style={[styles.railLabel, railTab === 'my_games' && styles.railLabelActive]}>
                WALLET
              </Text>
            </Pressable>
          </View>

          <View style={styles.rightContent}>
            {/* Pool Mode Cards: fill the space, 4 across */}
            <View
              style={styles.cardsRow}
              onLayout={e => {
                const { width, height } = e.nativeEvent.layout;
                const w = Math.floor((width - TILE_GAP * 3) / 4);
                setTileSize({ w, h: Math.floor(Math.min(height, w * 1.3)) });
              }}>
              {tileSize.w > 0 &&
                MODE_TILES.map(tile => (
                  <Pressable
                    key={tile.id}
                    style={({ pressed }) => [
                      styles.modeTile,
                      { width: tileSize.w, height: tileSize.h },
                      pressed && styles.tilePressed,
                    ]}
                    onPress={() => openMode(tile)}>
                    <View style={StyleSheet.absoluteFill}>
                      <ModeTileArt limit={getPoolConfig(tile.id).limit} accent={tile.border} bg={tile.bg} width={tileSize.w} height={tileSize.h} />
                    </View>
                    <View style={styles.tileContent}>
                      <Text style={[styles.modeNumber, { color: tile.border }]}>{getPoolConfig(tile.id).limit}</Text>
                      <Text style={styles.modeTitle}>POOL RUMMY</Text>
                    </View>
                  </Pressable>
                ))}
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
                              isOnline: Boolean(useAppStore.getState().onlineMeta[tid]),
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
          </View>
        </View>
      </View>
    </SafeAreaView>
  );
}

const styles = StyleSheet.create({
  container: { flex: 1, backgroundColor: '#070E22' },
  root: {
    flex: 1,
    backgroundColor: 'transparent',
    paddingHorizontal: 14,
    paddingVertical: 8,
  },
  mainSplit: {
    flex: 1,
    flexDirection: 'row',
    gap: 12,
  },
  leftRail: {
    width: 68,
    backgroundColor: 'rgba(15,26,56,0.85)',
    borderRadius: 20,
    borderWidth: 1,
    borderColor: 'rgba(255,255,255,0.12)',
    paddingVertical: 8,
    alignItems: 'center',
    justifyContent: 'space-around',
  },
  railBtn: {
    alignItems: 'center',
    justifyContent: 'center',
    gap: 3,
    paddingVertical: 4,
    width: '100%',
  },
  railIcon: { width: 32, height: 32 },
  railLabel: { color: '#CBD5E1', fontFamily: FONTS.semiBold, fontSize: 8 },
  railLabelActive: { color: '#E8B84A', fontFamily: FONTS.bold },
  rightContent: { flex: 1 },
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
    flexDirection: 'row',
    alignItems: 'center',
    gap: 6,
    backgroundColor: 'rgba(0,0,0,0.32)',
    paddingHorizontal: 12,
    paddingVertical: 6,
    borderRadius: 16,
    borderWidth: 1,
    borderColor: 'rgba(255,255,255,0.16)',
  },
  dcText: { color: '#FFFFFF', fontFamily: FONTS.semiBold, fontSize: 11 },
  addCashPill: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: 6,
    backgroundColor: 'rgba(0,0,0,0.35)',
    borderWidth: 1,
    borderColor: '#D9982B',
    paddingLeft: 10,
    paddingRight: 4,
    paddingVertical: 4,
    borderRadius: 20,
  },
  addCashLabel: { color: '#FDE68A', fontFamily: FONTS.bold, fontSize: 13 },
  profilePill: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: 8,
    backgroundColor: 'rgba(15,26,56,0.92)',
    borderWidth: 1,
    borderColor: 'rgba(255,255,255,0.14)',
    borderRadius: 24,
    paddingLeft: 12,
    paddingRight: 3,
    paddingVertical: 3,
  },
  profileText: { alignItems: 'flex-end', maxWidth: 110 },
  profileName: { color: '#FFFFFF', fontFamily: FONTS.bold, fontSize: 12 },
  profileSub: { color: '#9FB3D1', fontFamily: FONTS.medium, fontSize: 9 },
  profileRing: { borderWidth: 1.5, borderColor: '#E8B84A', borderRadius: 20, padding: 1 },
  addCashBadge: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: 3,
    backgroundColor: '#E8B84A',
    borderRadius: 12,
    paddingHorizontal: 8,
    paddingVertical: 4,
  },
  addCashBadgeText: { color: '#0B1530', fontFamily: FONTS.bold, fontSize: 10 },
  modeArtImg: { width: 64, height: 42, marginBottom: 4 },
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
    flex: 1,
    flexDirection: 'row',
    gap: TILE_GAP,
    alignItems: 'center',
    justifyContent: 'center',
    paddingVertical: 4,
  },
  modeTile: {
    borderRadius: 18,
    overflow: 'hidden',
    elevation: 8,
  },
  tilePressed: { transform: [{ scale: 0.96 }] },
  tileContent: { flex: 1, alignItems: 'center', justifyContent: 'flex-end', paddingBottom: 18, gap: 2 },
  modeNumber: { fontFamily: FONTS.bold, fontSize: 46, lineHeight: 50 },
  playChip: { borderRadius: 10, paddingHorizontal: 10, paddingVertical: 3, marginTop: 4 },
  playChipText: { color: '#0B1530', fontFamily: FONTS.bold, fontSize: 10, letterSpacing: 0.8 },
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
  modeTitle: { color: '#FFFFFF', fontFamily: FONTS.bold, fontSize: 13, letterSpacing: 2 },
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
    backgroundColor: 'rgba(15,26,56,0.92)',
    borderRadius: 16,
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
    borderColor: '#E8B84A',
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
