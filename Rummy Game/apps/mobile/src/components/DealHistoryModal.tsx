import React, { useEffect, useState } from 'react';
import { Modal, Pressable, ScrollView, StyleSheet, Text, View } from 'react-native';
import { PlayingCard } from './PlayingCard';
import {
  type DealResult,
  getContiguousGroups,
  isWildCard,
} from '../engine/localBotRummy';
import { FONTS, BRAND_COLORS, type CardThemeId } from '../theme/tokens';

interface DealHistoryModalProps {
  visible: boolean;
  history: DealResult[];
  wildRank: string;
  cardTheme: CardThemeId;
  tableLabel?: string;
  entryInr?: number;
  tableId?: string;
  onClose: () => void;
}

export function DealHistoryModal({
  visible,
  history,
  wildRank,
  cardTheme,
  tableLabel = '101 Pool',
  entryInr = 100,
  tableId = '',
  onClose,
}: DealHistoryModalProps) {
  const [tab, setTab] = useState<'deal' | 'scorecard'>('deal');
  const [selectedDeal, setSelectedDeal] = useState<number>(
    history[history.length - 1]?.dealNumber ?? 1,
  );
  const [showDealDropdown, setShowDealDropdown] = useState(false);

  useEffect(() => {
    if (visible && history.length > 0) {
      setSelectedDeal(history[history.length - 1].dealNumber);
      setShowDealDropdown(false);
    }
  }, [history, visible]);

  const activeDeal =
    history.find(h => h.dealNumber === selectedDeal) ?? history[history.length - 1];
  const dealOptions = [...history].reverse();
  const displayWildRank = activeDeal?.wildRank ?? wildRank;

  return (
    <Modal visible={visible} transparent animationType="fade">
      <View style={styles.overlay}>
        <Pressable style={styles.backdrop} onPress={onClose} />
        <View style={styles.drawer}>
          {/* Header: X + Game History */}
          <View style={styles.header}>
            <Pressable style={styles.closeBtn} onPress={onClose}>
              <Text style={styles.closeText}>✕</Text>
            </Pressable>
            <Text style={styles.title}>Game History</Text>
          </View>

          {/* Table Pill Row (matching REA drawer) */}
          <View style={styles.tablePillRow}>
            <View style={styles.activeTablePill}>
              <Text style={styles.activeTablePillText}>{tableLabel}</Text>
              <Text style={styles.activeTablePillSub}>₹{entryInr}</Text>
            </View>
          </View>

          {/* Sub-tabs: Deal View | Scorecard | Deal N dropdown | #id + Joker */}
          <View style={styles.subTabsRow}>
            <View style={styles.tabs}>
              <Pressable
                style={[styles.tabBtn, tab === 'deal' && styles.tabBtnActive]}
                onPress={() => setTab('deal')}>
                <Text style={[styles.tabText, tab === 'deal' && styles.tabTextActive]}>
                  Deal View
                </Text>
              </Pressable>
              <Pressable
                style={[styles.tabBtn, tab === 'scorecard' && styles.tabBtnActive]}
                onPress={() => setTab('scorecard')}>
                <Text
                  style={[styles.tabText, tab === 'scorecard' && styles.tabTextActive]}>
                  Scorecard
                </Text>
              </Pressable>
              {tab === 'deal' && activeDeal ? (
                <Pressable
                  style={styles.dealDropdownBtn}
                  onPress={() => setShowDealDropdown(v => !v)}>
                  <Text style={styles.dealDropdownText}>
                    Deal {activeDeal.dealNumber} ▾
                  </Text>
                </Pressable>
              ) : null}
            </View>

            <View style={styles.metaRight}>
              {tableId ? (
                <Text style={styles.tableIdText}>#{tableId.slice(-8)} •</Text>
              ) : null}
              <Text style={styles.jokerLabel}>Joker</Text>
              <View style={styles.jokerMini}>
                <Text style={styles.jokerMiniText}>{displayWildRank}♠</Text>
              </View>
            </View>
          </View>

          {showDealDropdown && tab === 'deal' && dealOptions.length > 0 ? (
            <View style={styles.dropdownMenu}>
              {dealOptions.map(d => {
                const isSelected = d.dealNumber === activeDeal?.dealNumber;
                return (
                  <Pressable
                    key={d.dealNumber}
                    style={[
                      styles.dropdownItem,
                      isSelected && styles.dropdownItemActive,
                    ]}
                    onPress={() => {
                      setSelectedDeal(d.dealNumber);
                      setShowDealDropdown(false);
                    }}>
                    <Text
                      style={[
                        styles.dropdownItemText,
                        isSelected && styles.dropdownItemTextActive,
                      ]}>
                      Deal {d.dealNumber}
                    </Text>
                    {isSelected ? (
                      <Text style={styles.dropdownTick}>✓</Text>
                    ) : null}
                  </Pressable>
                );
              })}
            </View>
          ) : null}

          {history.length === 0 ? (
            <Text style={styles.empty}>No deals completed yet.</Text>
          ) : tab === 'deal' && activeDeal ? (
            <ScrollView style={styles.bodyScroll} showsVerticalScrollIndicator={false}>
              <View style={styles.tableHead}>
                <Text style={[styles.col, styles.colRank]}>Rank</Text>
                <Text style={[styles.col, styles.colPlayer]}>Player</Text>
                <Text style={[styles.col, styles.colCards]}>Cards</Text>
                <Text style={[styles.col, styles.colScore]}>Deal Score</Text>
                <Text style={[styles.col, styles.colScore]}>Game Score</Text>
              </View>

              {(activeDeal.playerRows && activeDeal.playerRows.length > 0
                ? [...activeDeal.playerRows]
                    .sort((a, b) => a.gameScore - b.gameScore)
                    .map((r, idx) => ({
                      name: r.name,
                      isSelf: r.isSelf,
                      rank: idx + 1,
                      winner: r.isWinner,
                      dropped: r.isDropped,
                      cards: r.cards,
                      dealScore: r.dealScore,
                      gameScore: r.gameScore,
                    }))
                : [
                    {
                      name: 'You',
                      isSelf: true,
                      rank: activeDeal.playerGameScore <= activeDeal.botGameScore ? 1 : 2,
                      winner: activeDeal.winner === 'player',
                      dropped: activeDeal.reason === 'drop',
                      cards: activeDeal.playerCards,
                      dealScore: activeDeal.playerDealScore,
                      gameScore: activeDeal.playerGameScore,
                    },
                    {
                      name: activeDeal.winnerName ?? 'RummyBot',
                      isSelf: false,
                      rank: activeDeal.botGameScore < activeDeal.playerGameScore ? 1 : 2,
                      winner: activeDeal.winner === 'bot',
                      dropped: false,
                      cards: activeDeal.botCards,
                      dealScore: activeDeal.botDealScore,
                      gameScore: activeDeal.botGameScore,
                    },
                  ].sort((a, b) => a.rank - b.rank)
              ).map(row => {
                  const groups = getContiguousGroups(row.cards.slice(0, 13));
                  return (
                    <View key={row.name} style={styles.row}>
                      <View style={styles.colRank}>
                        <View style={styles.rankCircle}>
                          <Text
                            style={[
                              styles.rankCircleText,
                              row.isSelf && styles.selfTextAccent,
                            ]}>
                            {row.rank}
                          </Text>
                        </View>
                      </View>
                      <View style={[styles.playerCol, styles.colPlayer]}>
                        <Text
                          style={[
                            styles.playerName,
                            row.isSelf && styles.selfTextAccent,
                          ]}
                          numberOfLines={1}>
                          {row.name}
                        </Text>
                        {row.winner ? (
                          <Text style={styles.winnerPill}>Deal Winner</Text>
                        ) : null}
                      </View>
                      <View style={styles.colCards}>
                        {row.dropped ? (
                          <Text style={styles.droppedText}>Dropped</Text>
                        ) : (
                          <ScrollView horizontal showsHorizontalScrollIndicator={false}>
                            <View style={styles.cardGroups}>
                              {groups.map((grp, gIdx) => (
                                <View key={gIdx} style={styles.miniGroup}>
                                  {grp.map((c, cIdx) => (
                                    <View
                                      key={c.id}
                                      style={cIdx > 0 ? styles.miniOverlap : undefined}>
                                      <PlayingCard
                                        suit={c.suit}
                                        rank={c.rank}
                                        isWildJoker={isWildCard(c, displayWildRank)}
                                        themeId={cardTheme}
                                        width={20}
                                        height={28}
                                        borderRadius={2}
                                      />
                                    </View>
                                  ))}
                                </View>
                              ))}
                            </View>
                          </ScrollView>
                        )}
                      </View>
                      <Text
                        style={[
                          styles.scoreVal,
                          styles.colScore,
                          row.isSelf && styles.selfTextAccent,
                        ]}>
                        {row.dealScore}
                      </Text>
                      <Text
                        style={[
                          styles.scoreVal,
                          styles.colScore,
                          row.isSelf && styles.selfTextAccent,
                        ]}>
                        {row.gameScore}
                      </Text>
                    </View>
                  );
                })}
            </ScrollView>
          ) : (
            <ScrollView style={styles.bodyScroll} showsVerticalScrollIndicator={false}>
              <ScrollView horizontal showsHorizontalScrollIndicator={false}>
                <View>
                  <View style={styles.tableHead}>
                    <Text style={[styles.col, styles.scColRank]}>Rank</Text>
                    <Text style={[styles.col, styles.scColPlayer]}>Players</Text>
                    {history.map(h => (
                      <Text key={h.dealNumber} style={[styles.col, styles.scColDeal]}>
                        D{h.dealNumber}
                      </Text>
                    ))}
                    <Text style={[styles.col, styles.scColTotal]}>Total</Text>
                  </View>
                  {(() => {
                    const lastRows = history[history.length - 1]?.playerRows;
                    const rawPlayers =
                      lastRows && lastRows.length > 0
                        ? lastRows.map(r => ({ id: r.id, name: r.name, isSelf: r.isSelf }))
                        : [
                            { id: 'player', name: 'You', isSelf: true },
                            {
                              id: 'bot',
                              name: history[history.length - 1]?.winnerName ?? 'RummyBot',
                              isSelf: false,
                            },
                          ];
                    // Rotate so `You` is first, matching REA module_2693.js
                    const selfIdx = rawPlayers.findIndex(p => p.isSelf);
                    const players =
                      selfIdx > 0
                        ? [...rawPlayers.slice(selfIdx), ...rawPlayers.slice(0, selfIdx)]
                        : rawPlayers;

                    const computed = players.map(p => {
                      let total = 0;
                      let eliminated = false;
                      const dealScores = history.map(h => {
                        const row = h.playerRows?.find(r => r.id === p.id);
                        const pts = row
                          ? row.dealScore
                          : p.isSelf
                            ? h.playerDealScore
                            : h.botDealScore;
                        total = row
                          ? row.gameScore
                          : p.isSelf
                            ? h.playerGameScore
                            : h.botGameScore;
                        if (row?.isEliminated) eliminated = true;
                        return { dealNumber: h.dealNumber, pts };
                      });
                      return { ...p, total, eliminated, dealScores };
                    });
                    const rankOrder = [...computed].sort((a, b) => a.total - b.total);

                    return computed.map(p => {
                      const rank = rankOrder.findIndex(x => x.id === p.id) + 1;
                      return (
                        <View key={p.id} style={styles.row}>
                          <View style={styles.scColRank}>
                            <View style={styles.rankCircle}>
                              <Text
                                style={[
                                  styles.rankCircleText,
                                  p.isSelf && styles.selfTextAccent,
                                ]}>
                                {rank}
                              </Text>
                            </View>
                          </View>
                          <View style={styles.scColPlayer}>
                            <Text
                              style={[
                                styles.playerName,
                                p.isSelf && styles.selfTextAccent,
                              ]}
                              numberOfLines={1}>
                              {p.name}
                            </Text>
                            {p.eliminated ? (
                              <Text style={styles.elimTag}>Out</Text>
                            ) : null}
                          </View>
                          {p.dealScores.map(ds => (
                            <Text
                              key={ds.dealNumber}
                              style={[
                                styles.scoreVal,
                                styles.scColDeal,
                                p.isSelf && styles.selfTextAccent,
                              ]}>
                              {ds.pts}
                            </Text>
                          ))}
                          <Text
                            style={[
                              styles.scoreVal,
                              styles.scColTotal,
                              p.isSelf && styles.selfTextAccent,
                            ]}>
                            {p.total}
                          </Text>
                        </View>
                      );
                    });
                  })()}
                </View>
              </ScrollView>
            </ScrollView>
          )}
        </View>
      </View>
    </Modal>
  );
}

const styles = StyleSheet.create({
  overlay: {
    flex: 1,
    flexDirection: 'row',
    justifyContent: 'flex-end',
    backgroundColor: 'rgba(0,0,0,0.55)',
  },
  backdrop: { flex: 1 },
  drawer: {
    width: '58%',
    height: '100%',
    backgroundColor: '#1C2B57',
    borderTopLeftRadius: 12,
    borderBottomLeftRadius: 12,
    paddingHorizontal: 14,
    paddingVertical: 10,
    borderLeftWidth: 1,
    borderColor: 'rgba(255,255,255,0.14)',
    gap: 8,
  },
  header: { flexDirection: 'row', alignItems: 'center', gap: 12 },
  closeBtn: { padding: 4 },
  closeText: { color: '#FFFFFF', fontSize: 16, fontWeight: '700' },
  title: { color: '#FFFFFF', fontFamily: FONTS.bold, fontSize: 15 },
  tablePillRow: { flexDirection: 'row', alignItems: 'center', gap: 8 },
  activeTablePill: {
    backgroundColor: '#F59E0B',
    borderRadius: 16,
    paddingHorizontal: 14,
    paddingVertical: 4,
    alignItems: 'center',
  },
  activeTablePillText: { color: '#111827', fontFamily: FONTS.bold, fontSize: 10 },
  activeTablePillSub: { color: '#111827', fontFamily: FONTS.semiBold, fontSize: 9 },
  subTabsRow: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'space-between',
    borderBottomWidth: 1,
    borderBottomColor: 'rgba(255,255,255,0.12)',
    paddingBottom: 6,
  },
  tabs: { flexDirection: 'row', alignItems: 'center', gap: 12 },
  tabBtn: { paddingBottom: 4, borderBottomWidth: 2, borderBottomColor: 'transparent' },
  tabBtnActive: { borderBottomColor: '#FFFFFF' },
  tabText: { color: 'rgba(255,255,255,0.6)', fontFamily: FONTS.bold, fontSize: 11 },
  tabTextActive: { color: '#FFFFFF' },
  dealDropdownBtn: {
    backgroundColor: 'rgba(245,158,11,0.22)',
    borderWidth: 1,
    borderColor: '#F59E0B',
    borderRadius: 6,
    paddingHorizontal: 8,
    paddingVertical: 2,
  },
  dealDropdownText: { color: '#FDE68A', fontFamily: FONTS.bold, fontSize: 10 },
  metaRight: { flexDirection: 'row', alignItems: 'center', gap: 4 },
  tableIdText: { color: 'rgba(255,255,255,0.65)', fontFamily: FONTS.medium, fontSize: 9 },
  jokerLabel: { color: 'rgba(255,255,255,0.8)', fontFamily: FONTS.semiBold, fontSize: 9 },
  jokerMini: {
    backgroundColor: '#FFFFFF',
    borderRadius: 3,
    paddingHorizontal: 4,
    paddingVertical: 1,
  },
  jokerMiniText: { color: '#111827', fontFamily: FONTS.bold, fontSize: 9 },
  empty: {
    color: 'rgba(255,255,255,0.7)',
    fontFamily: FONTS.medium,
    fontSize: 12,
    textAlign: 'center',
    padding: 20,
  },
  bodyScroll: { flex: 1 },
  tableHead: {
    flexDirection: 'row',
    alignItems: 'center',
    paddingBottom: 6,
    borderBottomWidth: 1,
    borderBottomColor: 'rgba(255,255,255,0.1)',
  },
  col: { color: 'rgba(255,255,255,0.65)', fontFamily: FONTS.medium, fontSize: 9 },
  colRank: { width: 32, alignItems: 'center' },
  colPlayer: { width: 78 },
  colCards: { flex: 1, marginRight: 6 },
  colScore: { width: 52, textAlign: 'right' },
  row: {
    flexDirection: 'row',
    alignItems: 'center',
    paddingVertical: 8,
    borderBottomWidth: 1,
    borderBottomColor: 'rgba(255,255,255,0.06)',
  },
  rankCircle: {
    width: 20,
    height: 20,
    borderRadius: 10,
    backgroundColor: '#0F1C3D',
    alignItems: 'center',
    justifyContent: 'center',
  },
  rankCircleText: { color: '#FFFFFF', fontFamily: FONTS.bold, fontSize: 10 },
  playerCol: { gap: 2 },
  playerName: { color: '#FFFFFF', fontFamily: FONTS.bold, fontSize: 11 },
  selfTextAccent: { color: '#F59E0B' },
  winnerPill: {
    alignSelf: 'flex-start',
    backgroundColor: '#0F3D3B',
    color: '#4ADE80',
    fontFamily: FONTS.bold,
    fontSize: 7,
    paddingHorizontal: 5,
    paddingVertical: 1,
    borderRadius: 4,
  },
  cardGroups: { flexDirection: 'row', alignItems: 'center', gap: 6 },
  miniGroup: { flexDirection: 'row', alignItems: 'center' },
  miniOverlap: { marginLeft: -7 },
  droppedText: { color: '#EF4444', fontFamily: FONTS.semiBold, fontSize: 11 },
  scoreVal: { color: '#FFFFFF', fontFamily: FONTS.bold, fontSize: 12 },
  scoreRow: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    paddingVertical: 8,
    borderBottomWidth: 1,
    borderBottomColor: 'rgba(255,255,255,0.08)',
  },
  histDeal: { color: BRAND_COLORS.primary1, fontFamily: FONTS.bold, fontSize: 12 },
  histPts: { color: '#FFFFFF', fontFamily: FONTS.medium, fontSize: 12 },
  scColRank: { width: 38, alignItems: 'center' },
  scColPlayer: { width: 92 },
  scColDeal: { width: 40, textAlign: 'center' },
  scColTotal: { width: 52, textAlign: 'right' },
  elimTag: { color: '#EF4444', fontFamily: FONTS.bold, fontSize: 8 },
  dropdownMenu: {
    position: 'absolute',
    top: 102,
    left: 164,
    zIndex: 40,
    minWidth: 112,
    backgroundColor: '#0F1C3D',
    borderRadius: 8,
    borderWidth: 1,
    borderColor: '#F59E0B',
    paddingVertical: 4,
    elevation: 12,
  },
  dropdownItem: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'space-between',
    paddingHorizontal: 10,
    paddingVertical: 6,
  },
  dropdownItemActive: {
    backgroundColor: 'rgba(245,158,11,0.18)',
  },
  dropdownItemText: {
    color: '#E2E8F0',
    fontFamily: FONTS.semiBold,
    fontSize: 11,
  },
  dropdownItemTextActive: {
    color: '#F59E0B',
    fontFamily: FONTS.bold,
  },
  dropdownTick: {
    color: '#F59E0B',
    fontFamily: FONTS.bold,
    fontSize: 11,
  },
});
