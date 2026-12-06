import React from 'react';
import { Image, Pressable, ScrollView, StyleSheet, Text, View } from 'react-native';
import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import { SafeAreaView } from 'react-native-safe-area-context';
import { PlayingCard } from '../components/PlayingCard';
import { getPoolConfig, isWildCard } from '../engine/localBotRummy';
import type { MainStackParamList } from '../navigation/types';
import { useAppStore } from '../store/useAppStore';
import { FONTS } from '../theme/tokens';

const RC_SMALL_IMG = require('../assets/branding/rc_logo_small.png');
const JOKER_HAT_IMG = require('../assets/ui/jokerhat.png');
const WON_IMG = require('../assets/ui/won.png');
const TROPHY_IMG = require('../assets/ui/winnertrophy.png');

type Props = NativeStackScreenProps<MainStackParamList, 'Results'>;

export function ResultsScreen({ navigation, route }: Props) {
  const { tableId, winnerName, prizeInr } = route.params;
  const tables = useAppStore(s => s.tables);
  const removeTable = useAppStore(s => s.removeTable);
  const cardTheme = useAppStore(s => s.cardTheme);

  const localMatch = tables[tableId] ?? null;
  const poolCfg = getPoolConfig(localMatch?.mode ?? 'pool_101');
  const wildRank = localMatch?.wildRank ?? '7';
  const entryInr = (localMatch?.entryFeePaise ?? 5000) / 100;
  const playerScore = localMatch?.playerGameScore ?? 0;
  const botScore = localMatch?.botGameScore ?? 0;
  const result = localMatch?.lastDealResult;
  const youWon = winnerName === 'You';

  const standings =
    result?.playerRows && result.playerRows.length > 0
      ? [...result.playerRows]
          .sort((a, b) => a.gameScore - b.gameScore)
          .map((r, idx) => ({
            rank: idx + 1,
            name: r.name,
            isSelf: r.isSelf,
            won: idx === 0 && r.gameScore < poolCfg.limit,
            cards: r.cards,
            dealScore: r.dealScore,
            gameScore: r.gameScore,
          }))
      : [
          {
            rank: playerScore <= botScore ? 1 : 2,
            name: 'You',
            isSelf: true,
            won: youWon,
            cards: result?.playerCards ?? localMatch?.playerHand ?? [],
            dealScore: result?.playerDealScore ?? 0,
            gameScore: playerScore,
          },
          {
            rank: botScore < playerScore ? 1 : 2,
            name: 'RummyBot',
            isSelf: false,
            won: !youWon,
            cards: result?.botCards ?? localMatch?.botHand ?? [],
            dealScore: result?.botDealScore ?? 0,
            gameScore: botScore,
          },
        ].sort((a, b) => a.rank - b.rank);

  const handlePlayAgain = (stakeInr: number) => {
    const mode = localMatch?.mode ?? 'pool_101';
    const maxPlayers = localMatch?.maxPlayers ?? 2;
    removeTable(tableId);
    navigation.reset({
      index: 1,
      routes: [
        { name: 'Lobby' },
        {
          name: 'WaitingRoom',
          params: {
            tableId: `tbl_bot_${Date.now()}`,
            mode,
            maxPlayers,
            entryFeePaise: stakeInr * 100,
          },
        },
      ],
    });
  };

  return (
    <SafeAreaView style={styles.container}>
      <View style={styles.root} testID="route-Results">
        <View style={styles.topBar}>
          <View style={styles.topLeft}>
            <Image source={RC_SMALL_IMG} style={styles.rcLogo} resizeMode="contain" />
            <Text style={styles.topMeta}>
              {poolCfg.label} • ₹{entryInr} • #{tableId.slice(-8)}
            </Text>
            <View style={styles.dealBadge}>
              <Text style={styles.dealBadgeText}>
                Deal {localMatch?.dealNumber ?? 1}
              </Text>
            </View>
          </View>

          <View style={styles.topRight}>
            <Pressable
              style={styles.outlineOrangeBtn}
              onPress={() => {
                removeTable(tableId);
                navigation.popToTop();
              }}>
              <Text style={styles.outlineOrangeText}>Go to lobby</Text>
            </Pressable>
            <Pressable
              style={styles.filledOrangeBtn}
              onPress={() => handlePlayAgain(entryInr)}>
              <Text style={styles.darkBtnText}>
                Play ₹{entryInr} {poolCfg.label}
              </Text>
            </Pressable>
          </View>
        </View>

        <View style={styles.winnerBanner}>
          <Image source={TROPHY_IMG} style={styles.trophyBannerImg} resizeMode="contain" />
          <Text style={styles.congratsText}>
            {youWon
              ? `Congrats! You won ₹${prizeInr}`
              : `${winnerName} won ₹${prizeInr}`}
          </Text>
        </View>

        <View style={styles.tableCard}>
          <View style={styles.rowHeader}>
            <Text style={[styles.col, styles.colRank]}>Rank</Text>
            <Text style={[styles.col, styles.colPlayer]}>Player</Text>
            <View style={[styles.colCards, { flexDirection: 'row', alignItems: 'center', gap: 4 }]}>
              <Text style={styles.col}>Cards •</Text>
              <Image source={JOKER_HAT_IMG} style={{ width: 14, height: 14 }} resizeMode="contain" />
              <Text style={styles.col}>Joker {wildRank}♦</Text>
            </View>
            <Text style={[styles.col, styles.colScore]}>Deal Score</Text>
            <Text style={[styles.col, styles.colScore]}>Game Score</Text>
          </View>

          {standings.map(row => (
            <View
              key={`${row.rank}_${row.name}`}
              style={[styles.row, row.isSelf && styles.selfRowHighlight]}>
              <View style={styles.colRank}>
                {row.won ? (
                  <Image source={WON_IMG} style={styles.wonImg} resizeMode="contain" />
                ) : (
                  <Text style={styles.cell}>{row.rank}</Text>
                )}
              </View>

              <View style={[styles.playerCol, styles.colPlayer]}>
                <Text style={styles.playerName}>{row.name}</Text>
                {row.won ? (
                  <View style={styles.dealWinnerPill}>
                    <Text style={styles.dealWinnerText}>Deal winner</Text>
                  </View>
                ) : null}
              </View>

              <ScrollView
                horizontal
                style={styles.colCards}
                showsHorizontalScrollIndicator={false}>
                {row.cards.slice(0, 13).map(c => (
                  <PlayingCard
                    key={c.id}
                    suit={c.suit}
                    rank={c.rank}
                    isWildJoker={isWildCard(c, wildRank)}
                    themeId={cardTheme}
                    width={24}
                    height={34}
                  />
                ))}
              </ScrollView>

              <Text style={[styles.scoreCell, styles.colScore]}>{row.dealScore}</Text>
              <Text style={[styles.scoreCell, styles.colScore]}>{row.gameScore}</Text>
            </View>
          ))}
        </View>

        <View style={styles.bottomBar}>
          <View style={styles.bottomLeft}>
            <Pressable
              style={styles.addGameWrap}
              onPress={() => {
                removeTable(tableId);
                navigation.popToTop();
              }}>
              <View style={styles.addGameCircle}>
                <Text style={styles.addGamePlus}>+</Text>
              </View>
              <Text style={styles.miniSubLabel}>Add Game</Text>
            </Pressable>

            <View style={styles.miniTableWrap}>
              <View style={styles.miniOvalWon}>
                <Text style={styles.miniOvalWonText}>
                  {youWon ? '1 WON' : 'ENDED'}
                </Text>
              </View>
              <Text style={styles.miniSubLabel}>
                {poolCfg.label}, ₹{entryInr}
              </Text>
            </View>
          </View>
        </View>
      </View>
    </SafeAreaView>
  );
}

const styles = StyleSheet.create({
  container: { flex: 1, backgroundColor: '#0E1317' },
  root: { flex: 1, backgroundColor: '#0E1317', paddingHorizontal: 14, paddingVertical: 8 },
  topBar: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'space-between',
    marginBottom: 8,
  },
  topLeft: { flexDirection: 'row', alignItems: 'center', gap: 8 },
  topRight: { flexDirection: 'row', alignItems: 'center', gap: 8 },
  rcLogo: { width: 20, height: 20 },
  topMeta: { color: '#CBD5E1', fontFamily: FONTS.semiBold, fontSize: 12 },
  dealBadge: {
    backgroundColor: '#143322',
    paddingHorizontal: 8,
    paddingVertical: 2,
    borderRadius: 6,
  },
  dealBadgeText: { color: '#4ADE80', fontFamily: FONTS.bold, fontSize: 11 },
  outlineOrangeBtn: {
    borderWidth: 1,
    borderColor: '#F59E0B',
    paddingHorizontal: 14,
    paddingVertical: 6,
    borderRadius: 16,
  },
  outlineOrangeText: { color: '#F59E0B', fontFamily: FONTS.bold, fontSize: 11 },
  filledOrangeBtn: {
    backgroundColor: '#F59E0B',
    paddingHorizontal: 14,
    paddingVertical: 6,
    borderRadius: 16,
  },
  darkBtnText: { color: '#111827', fontFamily: FONTS.bold, fontSize: 11 },
  winnerBanner: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: 10,
    marginBottom: 8,
  },
  trophyBannerImg: { width: 28, height: 28 },
  wonImg: { width: 42, height: 22 },
  congratsText: { color: '#FCBD31', fontFamily: FONTS.bold, fontSize: 20 },
  tableCard: {
    flex: 1,
    backgroundColor: '#101317',
    borderRadius: 12,
    paddingHorizontal: 12,
    paddingVertical: 8,
    borderWidth: 1,
    borderColor: 'rgba(255,255,255,0.08)',
  },
  rowHeader: {
    flexDirection: 'row',
    alignItems: 'center',
    paddingBottom: 6,
    borderBottomWidth: 1,
    borderBottomColor: 'rgba(255,255,255,0.08)',
  },
  col: { color: '#94A3B8', fontFamily: FONTS.medium, fontSize: 11 },
  colRank: { width: 58 },
  colPlayer: { width: 135 },
  colCards: { flex: 1, marginRight: 8 },
  colScore: { width: 72, textAlign: 'right' },
  row: {
    flexDirection: 'row',
    alignItems: 'center',
    paddingVertical: 10,
    paddingHorizontal: 6,
    borderRadius: 8,
    marginTop: 4,
  },
  selfRowHighlight: {
    borderWidth: 1,
    borderColor: '#9A6B20',
    backgroundColor: 'rgba(245,184,0,0.05)',
  },
  wonBadge: {
    backgroundColor: '#FCBD31',
    paddingHorizontal: 6,
    paddingVertical: 2,
    borderRadius: 6,
    alignSelf: 'flex-start',
  },
  wonBadgeText: { color: '#111827', fontFamily: FONTS.bold, fontSize: 9 },
  cell: { color: '#FFFFFF', fontFamily: FONTS.semiBold, fontSize: 13 },
  playerCol: { flexDirection: 'row', alignItems: 'center', gap: 6 },
  playerName: { color: '#FFFFFF', fontFamily: FONTS.semiBold, fontSize: 13 },
  dealWinnerPill: {
    backgroundColor: '#143322',
    paddingHorizontal: 6,
    paddingVertical: 2,
    borderRadius: 4,
  },
  dealWinnerText: { color: '#4ADE80', fontFamily: FONTS.bold, fontSize: 9 },
  scoreCell: { color: '#FFFFFF', fontFamily: FONTS.bold, fontSize: 14 },
  bottomBar: { marginTop: 8 },
  bottomLeft: { flexDirection: 'row', alignItems: 'flex-end', gap: 10 },
  addGameWrap: { alignItems: 'center', gap: 2 },
  addGameCircle: {
    width: 28,
    height: 28,
    borderRadius: 14,
    backgroundColor: '#1E222B',
    borderWidth: 1,
    borderColor: 'rgba(255,255,255,0.22)',
    alignItems: 'center',
    justifyContent: 'center',
  },
  addGamePlus: { color: '#FFFFFF', fontFamily: FONTS.bold, fontSize: 16, lineHeight: 19 },
  miniTableWrap: { alignItems: 'center', gap: 2 },
  miniOvalWon: {
    paddingHorizontal: 14,
    height: 26,
    borderRadius: 13,
    backgroundColor: '#FCBD31',
    alignItems: 'center',
    justifyContent: 'center',
  },
  miniOvalWonText: { color: '#111827', fontFamily: FONTS.bold, fontSize: 10 },
  miniSubLabel: { color: '#CBD5E1', fontFamily: FONTS.medium, fontSize: 8 },
});
