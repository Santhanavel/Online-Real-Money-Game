import React, { useCallback, useEffect, useMemo, useRef, useState } from 'react';
import {
  Alert,
  Image,
  Modal,
  Pressable,
  ScrollView,
  StyleSheet,
  Text,
  View,
} from 'react-native';
import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import { SafeAreaView } from 'react-native-safe-area-context';
import { PlayingCard } from '../components/PlayingCard';
import {
  getContiguousGroups,
  getPoolConfig,
  isWildCard,
  startNewDeal,
} from '../engine/localBotRummy';
import type { MainStackParamList } from '../navigation/types';
import {
  mapServerStateToLocalMatchState,
  onlineMultiplayerClient,
} from '../services/onlineMultiplayerClient';
import { soundManager } from '../services/soundManager';
import { isTableEnded, useAppStore } from '../store/useAppStore';
import { COLORS, FONTS } from '../theme/tokens';

const RC_SMALL_IMG = require('../assets/branding/rc_logo_small.png');
const JOKER_HAT_IMG = require('../assets/ui/jokerhat.png');
const WON_IMG = require('../assets/ui/won.png');
const TROPHY_IMG = require('../assets/ui/winnertrophy.png');
const RANK_ONE_IMG = require('../assets/ui/rank_one_self.png');

type Props = NativeStackScreenProps<MainStackParamList, 'Scoreboard'>;

export function ScoreboardScreen({ navigation, route }: Props) {
  const { tableId, dealNumber } = route.params;
  const tables = useAppStore(s => s.tables);
  const updateTable = useAppStore(s => s.updateTable);
  const removeTable = useAppStore(s => s.removeTable);
  const setActiveTableId = useAppStore(s => s.setActiveTableId);
  const creditWalletPaise = useAppStore(s => s.creditWalletPaise);
  const debitWalletPaise = useAppStore(s => s.debitWalletPaise);
  const wallet = useAppStore(s => s.wallet);
  const cardTheme = useAppStore(s => s.cardTheme);

  const localMatch = tables[tableId] ?? null;
  const onlineMeta = useAppStore(s => s.onlineMeta[tableId]);
  const isOnlineTable = Boolean(onlineMeta);
  const token = useAppStore(s => s.token);
  const userId = useAppStore(s => s.userId);
  const syncOnlineTableState = useAppStore(s => s.syncOnlineTableState);
  const result = localMatch?.lastDealResult;
  const initialWaiting = Boolean(
    result?.reason === 'declare' &&
      !localMatch?.prizeCredited &&
      (!localMatch?.declareWaitDeadlineAt || Date.now() < localMatch.declareWaitDeadlineAt),
  );
  const [waitingForDeclare, setWaitingForDeclare] = useState(initialWaiting);
  const [declareWaitSeconds, setDeclareWaitSeconds] = useState(() =>
    localMatch?.declareWaitDeadlineAt
      ? Math.max(0, Math.ceil((localMatch.declareWaitDeadlineAt - Date.now()) / 1000))
      : 26,
  );
  const [nextDealSeconds, setNextDealSeconds] = useState(() =>
    localMatch?.nextDealDeadlineAt
      ? Math.max(0, Math.ceil((localMatch.nextDealDeadlineAt - Date.now()) / 1000))
      : 10,
  );
  const [showWinModal, setShowWinModal] = useState(false);
  const [showSplitModal, setShowSplitModal] = useState(false);
  const [splitSettledInr, setSplitSettledInr] = useState<number | null>(
    localMatch?.splitSettledInr ?? null,
  );
  const creditedRef = useRef(Boolean(localMatch?.prizeCredited));

  const poolCfg = getPoolConfig(localMatch?.mode ?? 'pool_101');
  const wildRank = localMatch?.wildRank ?? '7';
  const maxLimit = poolCfg.limit;
  const playerCount = (localMatch?.maxPlayers ?? 2) === 6 ? 6 : 2;
  const entryInr = (localMatch?.entryFeePaise ?? 5000) / 100;
  const prizeInr = Math.round(entryInr * playerCount * 0.9);
  const effectiveSplitInr = splitSettledInr ?? localMatch?.splitSettledInr ?? null;
  const effectivePrizeInr = effectiveSplitInr ?? prizeInr;
  const playerScore = result?.playerGameScore ?? localMatch?.playerGameScore ?? 0;
  const botScore = result?.botGameScore ?? localMatch?.botGameScore ?? 0;
  const opponents = localMatch?.opponents ?? [];
  const activeOpps = opponents.filter(o => !o.eliminated && o.gameScore < maxLimit);
  const playerEliminated = playerScore >= maxLimit;
  const botEliminated =
    opponents.length > 0 ? activeOpps.length === 0 : botScore >= maxLimit;
  const bestOppScore =
    opponents.length > 0
      ? Math.min(...opponents.map(o => o.gameScore))
      : botScore;
  const matchOver = playerEliminated || botEliminated || effectiveSplitInr !== null;
  const canRejoin =
    effectiveSplitInr === null && playerEliminated && !botEliminated;
  const youWonMatch =
    effectiveSplitInr !== null ||
    (matchOver &&
      ((!playerEliminated && botEliminated) ||
        (playerEliminated && botEliminated && playerScore <= bestOppScore)));
  const splitThreshold = Math.floor(maxLimit * 0.65);
  const canOfferSplit =
    !matchOver &&
    playerScore >= splitThreshold &&
    (opponents.length > 0
      ? activeOpps.length > 0 && activeOpps.every(o => o.gameScore >= splitThreshold)
      : botScore >= splitThreshold);
  const splitShareInr = Math.round(
    prizeInr / (opponents.length > 0 ? 1 + activeOpps.length : 2),
  );

  useEffect(() => {
    creditedRef.current = Boolean(localMatch?.prizeCredited);
  }, [localMatch?.prizeCredited, tableId]);

  useEffect(() => {
    if (!waitingForDeclare || !localMatch) return undefined;
    let deadline = localMatch.declareWaitDeadlineAt;
    if (!deadline) {
      deadline = Date.now() + 26_000;
      updateTable(tableId, { ...localMatch, declareWaitDeadlineAt: deadline });
    }
    const tick = () => {
      const rem = Math.max(0, Math.ceil((deadline! - Date.now()) / 1000));
      setDeclareWaitSeconds(rem);
      if (rem <= 24) {
        setWaitingForDeclare(false);
      }
    };
    tick();
    const interval = setInterval(tick, 1000);
    return () => clearInterval(interval);
  }, [localMatch, tableId, updateTable, waitingForDeclare]);

  useEffect(() => {
    if (waitingForDeclare) return undefined;
    if (matchOver && youWonMatch) {
      if (!localMatch?.prizeCredited && !creditedRef.current) {
        creditedRef.current = true;
        if (localMatch) {
          updateTable(tableId, {
            ...localMatch,
            phase: 'ended',
            prizeCredited: true,
            splitSettledInr: effectiveSplitInr,
          });
        }
        creditWalletPaise(effectivePrizeInr * 100);
        setShowWinModal(true);
        soundManager.play('winning_sound', 0.85);
        soundManager.play('clapping', 0.75);
        return () => {
          soundManager.stop('winning_sound');
          soundManager.stop('clapping');
        };
      }
      return () => {
        soundManager.stop('winning_sound');
        soundManager.stop('clapping');
      };
    }
    if (!matchOver && result?.winner === 'player') {
      soundManager.play('winning_sound', 0.85);
      return () => {
        soundManager.stop('winning_sound');
      };
    }
    return undefined;
  }, [
    creditWalletPaise,
    effectivePrizeInr,
    effectiveSplitInr,
    localMatch,
    matchOver,
    result?.winner,
    tableId,
    updateTable,
    waitingForDeclare,
    youWonMatch,
  ]);

  useEffect(() => {
    if (!isOnlineTable || !token || !userId) return undefined;
    onlineMultiplayerClient.connect(token);
    onlineMultiplayerClient.subscribe(tableId);
    const unsub = onlineMultiplayerClient.onMessage(msg => {
      if (msg.type === 'room:state' && msg.tableId === tableId && msg.payload) {
        const prev = useAppStore.getState().tables[tableId];
        const mapped = mapServerStateToLocalMatchState(msg.payload, userId, prev);
        syncOnlineTableState(tableId, mapped, {
          serverVersion: msg.payload.version,
          serverPhase: msg.payload.phase,
          inviteCode: msg.payload.config?.inviteCode,
          winnerId: msg.payload.winnerId,
        });
      }
    });
    return unsub;
  }, [isOnlineTable, syncOnlineTableState, tableId, token, userId]);

  useEffect(() => {
    if (isOnlineTable && onlineMeta?.serverPhase === 'in_progress' && localMatch) {
      navigation.replace('GameTable', {
        tableId,
        mode: localMatch.mode,
        maxPlayers: localMatch.maxPlayers ?? 2,
        entryFeePaise: localMatch.entryFeePaise,
        isOnline: true,
      });
    }
  }, [isOnlineTable, localMatch, navigation, onlineMeta?.serverPhase, tableId]);

  const handleNextDeal = useCallback(() => {
    if (isOnlineTable) {
      // Server-authoritative next-deal transition arrives via WebSocket
      return;
    }
    if (!localMatch) {
      navigation.goBack();
      return;
    }
    const next = startNewDeal(
      localMatch.mode,
      localMatch.entryFeePaise,
      localMatch.dealNumber + 1,
      localMatch.playerGameScore,
      localMatch.botGameScore,
      localMatch.dealHistory,
      undefined,
      localMatch.maxPlayers ?? 2,
      localMatch.opponents,
    );
    updateTable(tableId, next);
    navigation.goBack();
  }, [localMatch, navigation, tableId, updateTable]);

  const handleRejoin = () => {
    if (!localMatch) return;
    if (isOnlineTable && onlineMeta) {
      try {
        onlineMultiplayerClient.sendAction(tableId, onlineMeta.serverVersion, {
          type: 'rejoin',
        });
      } catch (err) {
        Alert.alert('Connection Error', err instanceof Error ? err.message : 'Retry');
      }
      return;
    }
    if (wallet.availableBalancePaise < localMatch.entryFeePaise) {
      Alert.alert(
        'Insufficient Balance',
        `You need ₹${localMatch.entryFeePaise / 100} to rejoin this table.`,
        [
          { text: 'Cancel', style: 'cancel' },
          { text: 'Add Cash', onPress: () => navigation.navigate('Deposit') },
        ],
      );
      return;
    }
    debitWalletPaise(localMatch.entryFeePaise);
    const highestOpp =
      activeOpps.length > 0
        ? Math.max(...activeOpps.map(o => o.gameScore))
        : botScore;
    const rejoinScore = Math.min(maxLimit - 1, highestOpp + 1);
    const next = startNewDeal(
      localMatch.mode,
      localMatch.entryFeePaise,
      localMatch.dealNumber + 1,
      rejoinScore,
      localMatch.botGameScore,
      localMatch.dealHistory,
      undefined,
      localMatch.maxPlayers ?? 2,
      localMatch.opponents,
    );
    updateTable(tableId, next);
    navigation.goBack();
  };

  const handleGoToLobby = () => {
    removeTable(tableId);
    navigation.popToTop();
  };

  const handleAddGame = () => {
    if (Object.keys(tables).length >= 3) {
      Alert.alert('Table Limit Reached', 'You can play on up to 3 tables at a time.');
      return;
    }
    navigation.navigate('Lobby');
  };

  const handlePlayAgain = () => {
    const mode = localMatch?.mode ?? 'pool_101';
    const fee = localMatch?.entryFeePaise ?? 5000;
    if (wallet.availableBalancePaise < fee) {
      Alert.alert(
        'Insufficient Balance',
        `You need ₹${fee / 100} to play again.`,
        [
          { text: 'Cancel', style: 'cancel' },
          { text: 'Add Cash', onPress: () => navigation.navigate('Deposit') },
        ],
      );
      return;
    }
    debitWalletPaise(fee);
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
            maxPlayers: localMatch?.maxPlayers ?? 2,
            entryFeePaise: fee,
          },
        },
      ],
    });
  };

  useEffect(() => {
    if (waitingForDeclare || matchOver || !localMatch) return undefined;
    let deadline = localMatch.nextDealDeadlineAt;
    if (!deadline) {
      deadline = Date.now() + 10_000;
      updateTable(tableId, { ...localMatch, nextDealDeadlineAt: deadline });
    }
    const tick = () => {
      const rem = Math.max(0, Math.ceil((deadline! - Date.now()) / 1000));
      setNextDealSeconds(rem);
      if (rem <= 0) {
        clearInterval(interval);
        handleNextDeal();
      }
    };
    const interval = setInterval(tick, 1000);
    tick();
    return () => clearInterval(interval);
  }, [handleNextDeal, localMatch, matchOver, tableId, updateTable, waitingForDeclare]);

  const rows = useMemo(() => {
    if (result?.playerRows && result.playerRows.length > 0) {
      const sorted = [...result.playerRows].sort((a, b) => a.gameScore - b.gameScore);
      return sorted.map((r, idx) => ({
        ...r,
        rank: idx + 1,
        wonMatch: matchOver && idx === 0 && r.gameScore < maxLimit,
      }));
    }
    return [
      {
        isSelf: true,
        rank: playerScore <= botScore ? 1 : 2,
        name: 'You',
        cards: result?.playerCards ?? localMatch?.playerHand ?? [],
        dealScore: result?.playerDealScore ?? 0,
        gameScore: playerScore,
        isWinner: result?.winner === 'player',
        isDropped: result?.reason === 'drop',
        wonMatch: matchOver && !playerEliminated && botEliminated,
      },
      {
        isSelf: false,
        rank: botScore < playerScore ? 1 : 2,
        name: result?.winnerName ?? 'RummyBot',
        cards: result?.botCards ?? localMatch?.botHand ?? [],
        dealScore: result?.botDealScore ?? 0,
        gameScore: botScore,
        isWinner: result?.winner === 'bot',
        isDropped: false,
        wonMatch: matchOver && playerEliminated && !botEliminated,
      },
    ].sort((a, b) => a.rank - b.rank);
  }, [
    botEliminated,
    botScore,
    localMatch?.botHand,
    localMatch?.playerHand,
    matchOver,
    maxLimit,
    playerEliminated,
    playerScore,
    result,
  ]);

  const curDeal = result?.dealNumber ?? dealNumber;
  const tableEntries = Object.entries(tables);

  return (
    <SafeAreaView style={styles.container}>
      <View style={styles.root} testID="route-Scoreboard">
        {/* Top Bar */}
        <View style={styles.topBar}>
          <View style={styles.topLeft}>
            <Image source={RC_SMALL_IMG} style={styles.rcLogo} resizeMode="contain" />
            <Text style={styles.topMeta}>
              {poolCfg.label} • ₹{entryInr} • #{tableId.slice(-8)}
            </Text>
            <View style={styles.dealBadge}>
              <Text style={styles.dealBadgeText}>Deal {curDeal}</Text>
            </View>
          </View>

          <View style={styles.topRight}>
            {!waitingForDeclare && matchOver ? (
              <>
                <Pressable style={styles.backToTableBtn} onPress={handleGoToLobby}>
                  <Text style={styles.backToTableText}>Go to lobby</Text>
                </Pressable>
                <Pressable style={styles.nextDealBtn} onPress={handlePlayAgain}>
                  <Text style={styles.darkBtnText}>
                    Play ₹{entryInr} {poolCfg.label}
                  </Text>
                </Pressable>
              </>
            ) : (
              <Pressable
                style={styles.backToTableBtn}
                onPress={waitingForDeclare ? () => navigation.goBack() : handleNextDeal}>
                <Text style={styles.backToTableText}>Back to Table</Text>
              </Pressable>
            )}
          </View>
        </View>

        {/* Status / Winner Banner */}
        {waitingForDeclare ? (
          <View style={styles.statusRow}>
            <View style={styles.waitingClockCircle}>
              <Text style={styles.waitingClockIcon}>🕒</Text>
            </View>
            <Text style={styles.statusText}>
              {playerCount > 2
                ? 'Waiting for players to declare in '
                : 'Waiting for opponent to declare in '}
              <Text style={styles.waitingSecText}>{declareWaitSeconds}</Text>
            </Text>
          </View>
        ) : matchOver ? (
          <View style={styles.statusRow}>
            <Text style={styles.congratsText}>
              {youWonMatch
                ? `Congrats! You won ₹${effectivePrizeInr}`
                : `${
                    opponents.length > 0
                      ? ([...opponents].sort((a, b) => a.gameScore - b.gameScore)[0]?.name ?? 'RummyBot')
                      : (result?.winnerName ?? 'RummyBot')
                  } won ₹${effectivePrizeInr}`}
            </Text>
          </View>
        ) : (
          <View style={styles.statusRow}>
            <View style={styles.yellowDot} />
            <Text style={styles.statusText}>
              Deal {curDeal} has finished. Deal {curDeal + 1} starts in {nextDealSeconds}
            </Text>
          </View>
        )}

        {result?.reason === 'wrong_declare' ? (
          <View style={styles.invalidDeclareBox}>
            <Text style={styles.invalidDeclareText}>
              ✕ Invalid Declaration • 80 penalty points added
            </Text>
          </View>
        ) : null}

        {/* Unified Scoreboard Table Card */}
        <View style={styles.tableCard}>
          <View style={styles.rowHeader}>
            <Text style={[styles.col, styles.colRank]}>Rank</Text>
            <Text style={[styles.col, styles.colPlayer]}>Player</Text>
            <View style={[styles.colCardsHeader, styles.colCards]}>
              <Text style={styles.col}>Cards •</Text>
              <Image source={JOKER_HAT_IMG} style={styles.jokerHatIcon} resizeMode="contain" />
              <Text style={styles.jokerHeaderText}>Joker</Text>
              <View style={styles.jokerMini}>
                <Text style={styles.jokerMiniText}>{wildRank}♠</Text>
              </View>
            </View>
            <Text style={[styles.col, styles.colScore]}>Deal Score</Text>
            <Text style={[styles.col, styles.colScore]}>Game Score</Text>
          </View>

          <ScrollView showsVerticalScrollIndicator={false}>
            {rows.map(row => {
            const cardGroups = getContiguousGroups(row.cards.slice(0, 13));
            const isPendingOpponent = waitingForDeclare && !row.isSelf;
            return (
              <View
                key={`${row.rank}_${row.name}`}
                style={[
                  styles.row,
                  row.isSelf
                    ? styles.selfRowHighlight
                    : !waitingForDeclare && row.isWinner && styles.winnerRowHighlight,
                ]}>
                <View style={styles.colRank}>
                  {waitingForDeclare ? (
                    <Text style={styles.cell} />
                  ) : row.wonMatch ? (
                    <Image source={WON_IMG} style={styles.wonImg} resizeMode="contain" />
                  ) : row.rank === 1 && row.isSelf ? (
                    <Image source={RANK_ONE_IMG} style={styles.wonImg} resizeMode="contain" />
                  ) : (
                    <Text style={styles.cell}>{row.rank}</Text>
                  )}
                </View>

                <View style={[styles.playerCol, styles.colPlayer]}>
                  <Text style={styles.playerName}>{row.name}</Text>
                  {row.isWinner ? (
                    <View style={styles.dealWinnerPill}>
                      <Text style={styles.dealWinnerText}>Deal Winner</Text>
                    </View>
                  ) : null}
                </View>

                <View style={styles.colCards}>
                  {isPendingOpponent ? (
                    <View style={styles.waitingSkeletonBar} />
                  ) : row.isDropped ? (
                    <Text style={styles.droppedText}>DROPPED</Text>
                  ) : (
                    <ScrollView horizontal showsHorizontalScrollIndicator={false}>
                      <View style={styles.groupedStrip}>
                        {cardGroups.map((grp, idx) => (
                          <View key={idx} style={styles.miniGroup}>
                            {grp.map((c, cIdx) => (
                              <View
                                key={c.id}
                                style={[
                                  styles.miniCardShadow,
                                  cIdx > 0 ? styles.miniCardOverlap : undefined,
                                ]}>
                                <PlayingCard
                                  suit={c.suit}
                                  rank={c.rank}
                                  isWildJoker={isWildCard(c, wildRank)}
                                  themeId={cardTheme}
                                  width={26}
                                  height={36}
                                  borderRadius={3}
                                />
                              </View>
                            ))}
                          </View>
                        ))}
                      </View>
                    </ScrollView>
                  )}
                </View>

                <Text style={[styles.scoreCell, styles.colScore]}>
                  {isPendingOpponent ? '–' : row.dealScore}
                </Text>
                <Text style={[styles.scoreCell, styles.colScore]}>
                  {isPendingOpponent ? '–' : row.gameScore}
                </Text>
              </View>
            );
          })}
          </ScrollView>
        </View>

        {/* Bottom Bar with All Joined Tables + Green "+ Game" Pill */}
        <View style={styles.bottomBar}>
          <View style={styles.bottomLeft}>
            {tableEntries.map(([tid, tMatch]) => {
              const cfg = getPoolConfig(tMatch.mode);
              const isCurrent = tid === tableId;
              const tOpps = tMatch.opponents ?? [];
              const tAllBotsElim =
                tOpps.length > 0
                  ? tOpps.every(o => o.eliminated || o.gameScore >= cfg.limit)
                  : tMatch.botGameScore >= cfg.limit;
              const tBestOppScore =
                tOpps.length > 0
                  ? Math.min(...tOpps.map(o => o.gameScore))
                  : tMatch.botGameScore;
              const tPlayerElim = tMatch.playerGameScore >= cfg.limit;
              const tEnded = isTableEnded(tMatch);
              const tWon =
                tEnded &&
                (tMatch.splitSettledInr != null ||
                  (!tPlayerElim && tAllBotsElim) ||
                  (tPlayerElim && tAllBotsElim && tMatch.playerGameScore <= tBestOppScore));
              return (
                <Pressable
                  key={tid}
                  style={styles.miniTableWrap}
                  onPress={() => {
                    if (!isCurrent) {
                      soundManager.stop('winning_sound');
                      soundManager.stop('clapping');
                      setActiveTableId(tid);
                      if (tEnded) {
                        navigation.replace('Scoreboard', {
                          tableId: tid,
                          dealNumber: tMatch.dealNumber,
                        });
                      } else {
                        navigation.goBack();
                      }
                    }
                  }}>
                  <View
                    style={[
                      styles.miniOval,
                      isCurrent && matchOver && youWonMatch && styles.miniOvalWon,
                      !isCurrent && tWon && styles.miniOvalWon,
                    ]}>
                    <Text
                      style={[
                        styles.miniOvalText,
                        isCurrent && matchOver && youWonMatch && styles.miniOvalWonText,
                        !isCurrent && tWon && styles.miniOvalWonText,
                      ]}>
                      {isCurrent
                        ? waitingForDeclare
                          ? `Results in ${declareWaitSeconds}`
                          : matchOver
                            ? youWonMatch
                              ? '1 WON'
                              : 'ENDED'
                            : `Results in ${nextDealSeconds}`
                        : tEnded
                          ? tWon
                            ? '1 WON'
                            : 'ENDED'
                          : 'Active'}
                    </Text>
                  </View>
                  <Text style={styles.miniSubLabel}>
                    {cfg.label}, ₹{tMatch.entryFeePaise / 100}
                  </Text>
                </Pressable>
              );
            })}

            <Pressable style={styles.addGamePill} onPress={handleAddGame}>
              <Text style={styles.addGamePillText}>+ Game</Text>
            </Pressable>
          </View>

          <View style={styles.bottomRight}>
            {!waitingForDeclare && canOfferSplit ? (
              <Pressable
                style={styles.backToTableBtn}
                onPress={() => {
                  soundManager.play('dialog');
                  setShowSplitModal(true);
                }}>
                <Text style={styles.backToTableText}>Split Prize</Text>
              </Pressable>
            ) : null}
            {!waitingForDeclare && canRejoin ? (
              <Pressable style={styles.nextDealBtn} onPress={handleRejoin}>
                <Text style={styles.darkBtnText}>Rejoin</Text>
              </Pressable>
            ) : null}
            {!waitingForDeclare && !matchOver ? (
              <Pressable style={styles.nextDealBtn} onPress={handleNextDeal}>
                <Text style={styles.darkBtnText}>Next Deal</Text>
              </Pressable>
            ) : null}
          </View>
        </View>

        {/* Match Win Celebration Modal (Added to Wallet) */}
        <Modal visible={showWinModal} transparent animationType="fade">
          <View style={styles.winModalOverlay}>
            <View style={styles.winModalCard}>
              <Image source={TROPHY_IMG} style={styles.trophyImg} resizeMode="contain" />
              <Text style={styles.winModalTitle}>
                Congrats! You won ₹{effectivePrizeInr}
              </Text>
              <Text style={styles.winModalSub}>
                Added to your wallet • {poolCfg.label}
              </Text>
              <Pressable
                style={styles.nextDealBtn}
                onPress={() => setShowWinModal(false)}>
                <Text style={styles.darkBtnText}>Continue</Text>
              </Pressable>
            </View>
          </View>
        </Modal>

        {/* Prize Split Modal */}
        <Modal visible={showSplitModal} transparent animationType="fade">
          <View style={styles.winModalOverlay}>
            <View style={styles.winModalCard}>
              <Text style={styles.winModalTitle}>
                Split Prize &amp; Win ₹{splitShareInr}
              </Text>
              <Text style={styles.winModalSub}>
                {opponents.length > 0
                  ? `You: ${playerScore} pts • ${activeOpps.length} active opponents`
                  : `You: ${playerScore} pts • RummyBot: ${botScore} pts`}
              </Text>
              <View style={styles.modalBtnRow}>
                <Pressable
                  style={styles.backToTableBtn}
                  onPress={() => setShowSplitModal(false)}>
                  <Text style={styles.backToTableText}>Don&apos;t Split</Text>
                </Pressable>
                <Pressable
                  style={styles.nextDealBtn}
                  onPress={() => {
                    setShowSplitModal(false);
                    setSplitSettledInr(splitShareInr);
                    if (localMatch) {
                      updateTable(tableId, {
                        ...localMatch,
                        phase: 'ended',
                        splitSettledInr: splitShareInr,
                      });
                    }
                  }}>
                  <Text style={styles.darkBtnText}>Split &amp; Win</Text>
                </Pressable>
              </View>
            </View>
          </View>
        </Modal>
      </View>
    </SafeAreaView>
  );
}

const styles = StyleSheet.create({
  container: { flex: 1, backgroundColor: '#080A0D' },
  root: { flex: 1, backgroundColor: '#080A0D', paddingHorizontal: 14, paddingVertical: 8 },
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
  historyBtn: {
    backgroundColor: '#1B212C',
    borderWidth: 1,
    borderColor: 'rgba(255,255,255,0.18)',
    paddingHorizontal: 12,
    paddingVertical: 6,
    borderRadius: 16,
  },
  historyBtnText: { color: '#E2E8F0', fontFamily: FONTS.bold, fontSize: 11 },
  backToTableBtn: {
    borderWidth: 1,
    borderColor: '#D4A024',
    paddingHorizontal: 14,
    paddingVertical: 6,
    borderRadius: 16,
  },
  backToTableText: { color: '#FDE68A', fontFamily: FONTS.bold, fontSize: 11 },
  statusRow: { flexDirection: 'row', alignItems: 'center', gap: 8, marginBottom: 8 },
  waitingClockCircle: {
    width: 28,
    height: 28,
    borderRadius: 14,
    backgroundColor: '#262B34',
    alignItems: 'center',
    justifyContent: 'center',
  },
  waitingClockIcon: { fontSize: 13 },
  waitingSecText: { color: '#FCBD31', fontFamily: FONTS.bold, fontSize: 14 },
  waitingSkeletonBar: {
    width: '78%',
    height: 22,
    borderRadius: 6,
    backgroundColor: '#4B5563',
    opacity: 0.7,
  },
  yellowDot: {
    width: 14,
    height: 14,
    borderRadius: 7,
    backgroundColor: '#F5B800',
  },
  statusText: { color: '#FFFFFF', fontFamily: FONTS.bold, fontSize: 14 },
  congratsText: { color: '#FCBD31', fontFamily: FONTS.bold, fontSize: 18 },
  tableCard: {
    flex: 1,
    backgroundColor: '#191D1F',
    borderRadius: 14,
    paddingHorizontal: 14,
    paddingVertical: 10,
    borderWidth: 1,
    borderColor: '#34373B',
  },
  rowHeader: {
    flexDirection: 'row',
    alignItems: 'center',
    paddingBottom: 6,
    borderBottomWidth: 1,
    borderBottomColor: 'rgba(255,255,255,0.08)',
  },
  col: { color: '#94A3B8', fontFamily: FONTS.medium, fontSize: 11 },
  colRank: { width: 52 },
  colPlayer: { width: 135 },
  colCardsHeader: { flexDirection: 'row', alignItems: 'center', gap: 6 },
  colCards: { flex: 1, marginRight: 8 },
  colScore: { width: 72, textAlign: 'right' },
  jokerMini: {
    backgroundColor: '#FFFFFF',
    paddingHorizontal: 5,
    paddingVertical: 1,
    borderRadius: 4,
  },
  jokerMiniText: { color: '#111827', fontFamily: FONTS.bold, fontSize: 10 },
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
  winnerRowHighlight: {
    borderWidth: 1,
    borderColor: '#FFFFFF',
    borderRadius: 12,
  },
  jokerHeaderText: { color: '#78D621', fontFamily: FONTS.bold, fontSize: 11 },
  invalidDeclareBox: {
    backgroundColor: '#220027',
    borderColor: '#DB192C',
    borderWidth: 1,
    borderRadius: 8,
    paddingHorizontal: 12,
    paddingVertical: 6,
    alignSelf: 'center',
    marginBottom: 6,
  },
  invalidDeclareText: { color: '#FFFFFF', fontFamily: FONTS.bold, fontSize: 12 },
  miniCardShadow: {
    shadowColor: '#000000',
    shadowOffset: { width: 1, height: 1 },
    shadowOpacity: 0.9,
    shadowRadius: 1,
    elevation: 2,
  },
  winModalOverlay: {
    flex: 1,
    backgroundColor: 'rgba(0,0,0,0.78)',
    alignItems: 'center',
    justifyContent: 'center',
  },
  winModalCard: {
    width: 340,
    backgroundColor: '#191D1F',
    borderRadius: 14,
    padding: 18,
    alignItems: 'center',
    gap: 10,
    borderWidth: 1.5,
    borderColor: '#FDC830',
  },
  winModalTitle: { color: '#FDC830', fontFamily: FONTS.bold, fontSize: 17, textAlign: 'center' },
  winModalSub: { color: '#4ADE80', fontFamily: FONTS.semiBold, fontSize: 12, textAlign: 'center' },
  modalBtnRow: { flexDirection: 'row', gap: 12, marginTop: 4 },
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
  groupedStrip: { flexDirection: 'row', alignItems: 'center', gap: 10 },
  miniGroup: { flexDirection: 'row', alignItems: 'center' },
  miniCardOverlap: { marginLeft: -10 },
  droppedText: { color: '#EF4444', fontFamily: FONTS.bold, fontSize: 12 },
  scoreCell: { color: '#FFFFFF', fontFamily: FONTS.bold, fontSize: 14 },
  bottomBar: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'flex-end',
    marginTop: 8,
  },
  bottomLeft: { flexDirection: 'row', alignItems: 'flex-end', gap: 8 },
  addGamePill: {
    backgroundColor: '#1CA848',
    paddingHorizontal: 12,
    paddingVertical: 6,
    borderRadius: 16,
    marginBottom: 8,
  },
  addGamePillText: { color: '#FFFFFF', fontFamily: FONTS.bold, fontSize: 11 },
  wonImg: { width: 42, height: 22 },
  jokerHatIcon: { width: 14, height: 14 },
  trophyImg: { width: 48, height: 48, marginBottom: 6 },
  miniTableWrap: { alignItems: 'center', gap: 2 },
  miniOval: {
    paddingHorizontal: 12,
    height: 26,
    borderRadius: 13,
    backgroundColor: '#111419',
    borderWidth: 1.5,
    borderColor: '#4ADE80',
    alignItems: 'center',
    justifyContent: 'center',
  },
  miniOvalWon: {
    backgroundColor: '#FCBD31',
    borderColor: '#FCBD31',
  },
  miniOvalText: { color: '#FFFFFF', fontFamily: FONTS.bold, fontSize: 9 },
  miniOvalWonText: { color: '#111827' },
  miniSubLabel: { color: '#CBD5E1', fontFamily: FONTS.medium, fontSize: 8 },
  bottomRight: { flexDirection: 'row', alignItems: 'center', gap: 10 },
  nextDealBtn: {
    backgroundColor: '#F59E0B',
    paddingHorizontal: 16,
    paddingVertical: 7,
    borderRadius: 16,
  },
  darkBtnText: { color: '#111827', fontFamily: FONTS.bold, fontSize: 11 },
  modalOverlay: {
    flex: 1,
    backgroundColor: 'rgba(0,0,0,0.72)',
    alignItems: 'center',
    justifyContent: 'center',
  },
  modalCard: {
    backgroundColor: COLORS.authCard,
    borderRadius: 14,
    padding: 16,
    width: 380,
    maxHeight: 260,
    alignItems: 'center',
    gap: 10,
    borderWidth: 1,
    borderColor: COLORS.borderSubtle,
  },
  modalTitle: { color: '#FFFFFF', fontFamily: FONTS.bold, fontSize: 15 },
  historyList: { width: '100%' },
  emptyHist: { color: '#94A3B8', fontFamily: FONTS.medium, fontSize: 12, textAlign: 'center' },
  historyRow: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    paddingVertical: 6,
    borderBottomWidth: 1,
    borderBottomColor: 'rgba(255,255,255,0.08)',
  },
  histDeal: { color: '#FDE68A', fontFamily: FONTS.bold, fontSize: 12 },
  histPts: { color: '#FFFFFF', fontFamily: FONTS.medium, fontSize: 12 },
});
