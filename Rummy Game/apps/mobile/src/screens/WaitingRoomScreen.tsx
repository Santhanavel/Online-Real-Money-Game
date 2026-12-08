import React, { useEffect, useMemo, useRef, useState } from 'react';
import {
  Animated,
  Easing,
  Pressable,
  StyleSheet,
  Text,
  View,
} from 'react-native';
import { AvatarArt, TableArt, TableRoom } from '../components/art/TableArt';
import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import { SafeAreaView } from 'react-native-safe-area-context';
import { PlayingCard, type CardSuit } from '../components/PlayingCard';
import { TurnTimerRing } from '../components/TurnTimerRing';
import { GameIcon } from '../components/art/GameIcon';
import { getPoolConfig, startNewDeal } from '../engine/localBotRummy';
import {
  getRestPlayersWithCoordinates,
  separateMeAndRestPlayers,
} from '../engine/playerSeatLayout';
import type { MainStackParamList } from '../navigation/types';
import {
  mapServerStateToLocalMatchState,
  onlineMultiplayerClient,
} from '../services/onlineMultiplayerClient';
import { soundManager } from '../services/soundManager';
import { useAppStore } from '../store/useAppStore';
import { COLORS, FONTS, BRAND_COLORS } from '../theme/tokens';


const BOT_NAMES_6P = ['Arjun', 'Priya', 'Kavin', 'Advika', 'Jeevan', 'Meera', 'Ravi'];
const TOSS_SUITS: Exclude<CardSuit, 'joker'>[] = ['spades', 'hearts', 'clubs', 'diamonds'];
const TOSS_RANKS: Array<{ rank: string; value: number }> = [
  { rank: '2', value: 2 },
  { rank: '3', value: 3 },
  { rank: '4', value: 4 },
  { rank: '5', value: 5 },
  { rank: '6', value: 6 },
  { rank: '7', value: 7 },
  { rank: '8', value: 8 },
  { rank: '9', value: 9 },
  { rank: '10', value: 10 },
  { rank: 'J', value: 11 },
  { rank: 'Q', value: 12 },
  { rank: 'K', value: 13 },
  { rank: 'A', value: 14 },
];

type Props = NativeStackScreenProps<MainStackParamList, 'WaitingRoom'>;

/** Old route kept for safety: the waiting stage now runs on the game table itself. */
export function WaitingRoomScreen({ navigation, route }: Props) {
  useEffect(() => {
    navigation.replace('GameTable', { ...route.params, pregame: true });
  }, [navigation, route.params]);
  return <View style={{ flex: 1, backgroundColor: '#070E22' }} />;
}

export interface WaitingRoomLayerProps {
  tableId: string;
  mode: MainStackParamList['WaitingRoom']['mode'];
  maxPlayers: 2 | 6 | 8;
  entryFeePaise: number;
  inviteCode?: string;
  isOnline?: boolean;
  /** Waiting, toss and seating are done: start dealing on the same table. */
  onStart: () => void;
}

/**
 * Waiting -> toss -> seating, drawn inside the game table screen (same table,
 * same seats), so the game starts without changing screens.
 */
export function WaitingRoomLayer({
  tableId,
  mode,
  maxPlayers,
  entryFeePaise,
  inviteCode,
  isOnline,
  onStart,
}: WaitingRoomLayerProps) {
  const addOrSelectTable = useAppStore(s => s.addOrSelectTable);
  const syncOnlineTableState = useAppStore(s => s.syncOnlineTableState);
  const token = useAppStore(s => s.token);
  const userId = useAppStore(s => s.userId);
  const onlineMeta = useAppStore(s => s.onlineMeta[tableId]);
  const [countdown, setCountdown] = useState(3);
  const [phase, setPhase] = useState<'waiting' | 'toss' | 'reseat'>('waiting');

  const practiceToss = useMemo(() => {
    // Pick distinct random toss ranks for player + all active bots (1 or 5)
    const pool = [...TOSS_RANKS];
    for (let i = pool.length - 1; i > 0; i--) {
      const j = Math.floor(Math.random() * (i + 1));
      [pool[i], pool[j]] = [pool[j], pool[i]];
    }
    const botCount = maxPlayers - 1;
    const pRank = pool[0];
    const playerCard = {
      suit: TOSS_SUITS[Math.floor(Math.random() * TOSS_SUITS.length)],
      rank: pRank.rank,
      value: pRank.value,
    };
    const botCards = Array.from({ length: botCount }, (_, idx) => {
      const bRank = pool[idx + 1];
      return {
        id: maxPlayers > 2 ? `bot_${idx}` : 'bot',
        name: maxPlayers > 2 ? BOT_NAMES_6P[idx] : 'RummyBot',
        suit: TOSS_SUITS[Math.floor(Math.random() * TOSS_SUITS.length)],
        rank: bRank.rank,
        value: bRank.value,
      };
    });

    let winnerId = 'player';
    let winnerName = 'You';
    let bestValue = playerCard.value;
    for (const b of botCards) {
      if (b.value > bestValue) {
        bestValue = b.value;
        winnerId = b.id;
        winnerName = b.name;
      }
    }

    // Re-seat by toss (REA): highest card first, then descending, clockwise.
    // You stay at bottom centre, so the order is rotated to start after you.
    const ranked = [
      { key: -1, value: playerCard.value },
      ...botCards.map((b, idx) => ({ key: idx, value: b.value })),
    ].sort((a, b) => b.value - a.value);
    const meAt = ranked.findIndex(r => r.key === -1);
    const newOrder = [...ranked.slice(meAt + 1), ...ranked.slice(0, meAt)].map(r => r.key);
    // newSeatOf[botIdx] = seat index after re-seating
    const newSeatOf: number[] = [];
    newOrder.forEach((botIdx, seatIdx) => {
      newSeatOf[botIdx] = seatIdx;
    });

    return {
      playerCard,
      botCards,
      winnerId,
      winnerName,
      newOrder,
      newSeatOf,
    };
  }, [maxPlayers]);

  // Online: the server's real toss and seating drive the same animation.
  const [onlineToss, setOnlineToss] = useState<typeof practiceToss | null>(null);
  const tossDraw = onlineToss ?? practiceToss;
  const onlineOppList = useAppStore(s => s.tables[tableId]?.opponents);
  const waitingOppsRef = useRef<{ id: string; name: string }[]>([]);
  useEffect(() => {
    if (isOnline && onlineMeta?.serverPhase === 'waiting_room' && onlineOppList) {
      waitingOppsRef.current = onlineOppList.map(o => ({ id: o.id, name: o.name }));
    }
  }, [isOnline, onlineMeta?.serverPhase, onlineOppList]);

  const onlineOpponents = useAppStore(s => s.tables[tableId]?.opponents?.length ?? 0);
  const [practiceJoined, setPracticeJoined] = useState(0);
  useEffect(() => {
    if (isOnline) return undefined;
    const total = maxPlayers - 1;
    if (practiceJoined >= total) return undefined;
    const t = setTimeout(() => setPracticeJoined(n => n + 1), 320);
    return () => clearTimeout(t);
  }, [isOnline, maxPlayers, practiceJoined]);
  const joinedCount = phase !== 'waiting' ? maxPlayers - 1 : isOnline ? onlineOpponents : practiceJoined;

  const tossCardAnim = useRef(new Animated.Value(0)).current;
  const tossWonAnim = useRef(new Animated.Value(0)).current;
  const reseatAnim = useRef(new Animated.Value(0)).current;

  useEffect(() => {
    if (isOnline) {
      if (!token || !userId) return;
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
    }

    return undefined;
  }, [
    addOrSelectTable,
    entryFeePaise,
    isOnline,
    maxPlayers,
    mode,
    syncOnlineTableState,
    tableId,
    token,
    tossDraw.winnerId,
    userId,
  ]);

  const onlineTossStartedRef = useRef(false);
  useEffect(() => {
    if (!isOnline || onlineMeta?.serverPhase !== 'in_progress' || onlineTossStartedRef.current) {
      return;
    }
    const m = useAppStore.getState().tables[tableId];
    if (!m) return;
    onlineTossStartedRef.current = true;
    const cards = m.tossCards;
    const finalOpps = m.opponents ?? [];
    // Rejoining a running match, or no toss data: straight to the table.
    if (!cards || !cards.player || (m.dealNumber ?? 1) > 1) {
      onStart();
      return;
    }
    // Seats before the toss = join order; after = the server's toss order.
    // Server's pre-toss seats (rotated so you are at the bottom), else what we saw.
    const order = m.tossSeatOrderBefore;
    const meAt = order ? order.indexOf('player') : -1;
    const fromServer = order && meAt >= 0
      ? [...order.slice(meAt + 1), ...order.slice(0, meAt)]
          .map(id => finalOpps.find(o => o.id === id))
          .filter((o): o is NonNullable<typeof o> => Boolean(o))
          .map(o => ({ id: o.id, name: o.name }))
      : null;
    const before = (fromServer ?? waitingOppsRef.current).filter(w =>
      finalOpps.some(o => o.id === w.id),
    );
    for (const o of finalOpps) {
      if (!before.some(b => b.id === o.id)) before.push({ id: o.id, name: o.name });
    }
    type TossSuit = typeof practiceToss.playerCard.suit;
    const botCards = before.map(b => ({
      id: b.id,
      name: b.name,
      suit: (cards[b.id]?.suit ?? 'spades') as TossSuit,
      rank: cards[b.id]?.rank ?? 'A',
      value: 0,
    }));
    const newSeatOf = before.map(b => Math.max(0, finalOpps.findIndex(o => o.id === b.id)));
    const newOrder = finalOpps.map(o => Math.max(0, before.findIndex(b => b.id === o.id)));
    const winnerId = m.tossWinnerId ?? 'player';
    setOnlineToss({
      playerCard: { suit: cards.player.suit as TossSuit, rank: cards.player.rank, value: 0 },
      botCards,
      winnerId,
      winnerName:
        winnerId === 'player' ? 'You' : botCards.find(b => b.id === winnerId)?.name ?? 'Player',
      newOrder,
      newSeatOf,
    } as typeof practiceToss);
    // Same sequence as offline: "Game starts in 3..2..1", toss, re-seat.
    setCountdown(3);
  }, [isOnline, onStart, onlineMeta?.serverPhase, tableId]);

  useEffect(() => {
    if (isOnline && !onlineToss) {
      return undefined;
    }
    if (phase === 'waiting') {
      if (countdown <= 0) {
        setPhase('toss');
        return undefined;
      }
      const t = setTimeout(() => setCountdown(c => c - 1), 1000);
      return () => clearTimeout(t);
    }

    if (phase === 'toss') {
      tossCardAnim.setValue(0);
      tossWonAnim.setValue(0);
      soundManager.play('cardshuffle', 0.7);
      let holdTimer: ReturnType<typeof setTimeout> | null = null;
      const revealAnim = Animated.timing(tossCardAnim, {
        toValue: 1,
        duration: 380,
        easing: Easing.out(Easing.back(1.2)),
        useNativeDriver: true,
      });
      const badgeAnim = Animated.timing(tossWonAnim, {
        toValue: 1,
        duration: 400,
        easing: Easing.linear,
        useNativeDriver: true,
      });

      revealAnim.start(({ finished }) => {
        if (!finished) return;
        soundManager.play('toss_win_v1', 0.8);
        badgeAnim.start(({ finished: badgeFinished }) => {
          if (!badgeFinished) return;
          holdTimer = setTimeout(() => setPhase('reseat'), 700);
        });
      });

      return () => {
        revealAnim.stop();
        badgeAnim.stop();
        if (holdTimer) clearTimeout(holdTimer);
      };
    }

    // phase === 'reseat': real repositioning along the table rim without hiding seats
    reseatAnim.setValue(0);
    soundManager.play('shuffle', 0.7);
    const anyMove = tossDraw.newSeatOf.some((seat, idx) => seat !== idx);
    const moveAnim = Animated.sequence([
      Animated.delay(250),
      Animated.timing(reseatAnim, {
        toValue: 1,
        duration: anyMove ? 1400 : 300,
        easing: Easing.inOut(Easing.cubic),
        useNativeDriver: false,
      }),
      Animated.delay(450),
    ]);
    moveAnim.start(({ finished }) => {
      if (!finished) return;
      if (isOnline) {
        // The server already dealt in toss order; just reveal the table.
        onStart();
        return;
      }
      // Opponents in their new seat order; ids follow the seat (bot_0 = first
      // after you), names travel with the player.
      const seated = tossDraw.newOrder.map(botIdx => ({
        id: '',
        name: tossDraw.botCards[botIdx].name,
        hand: [],
        gameScore: 0,
        dropped: false,
        eliminated: false,
      }));
      const winnerBotIdx = tossDraw.botCards.findIndex(b => b.id === tossDraw.winnerId);
      const winnerSeatId =
        tossDraw.winnerId === 'player'
          ? 'player'
          : maxPlayers > 2
            ? `bot_${tossDraw.newSeatOf[winnerBotIdx]}`
            : 'bot';
      const deal = startNewDeal(
        mode,
        entryFeePaise,
        1,
        0,
        0,
        [],
        winnerSeatId,
        maxPlayers,
        maxPlayers > 2 ? seated : undefined,
      );
      addOrSelectTable(tableId, {
        ...deal,
        tossCards: undefined,
        tossDeadlineAt: undefined,
        tossShown: true,
      });
      onStart();
    });

    return () => {
      moveAnim.stop();
      soundManager.stop('shuffle');
    };
  }, [
    countdown,
    entryFeePaise,
    maxPlayers,
    mode,
    onStart,
    addOrSelectTable,
    tossDraw.winnerId,
    phase,
    reseatAnim,
    tableId,
    tossCardAnim,
    tossWonAnim,
    isOnline,
    onlineToss,
  ]);

    const [, orderedBots] = separateMeAndRestPlayers(
    [
      { id: 'player', seatPosition: 1, botIdx: -1 },
      ...tossDraw.botCards.map((b, idx) => ({
        id: b.id,
        seatPosition: idx + 2,
        botIdx: idx,
      })),
    ],
    'player',
  );
  // Same seat spots as the game table (percent of the table box).
  const seatCoords = getRestPlayersWithCoordinates(orderedBots);
  const seatAt = (seatIdx: number) => seatCoords[seatIdx] ?? seatCoords[0];

  return (
    <View style={styles.layer} pointerEvents="box-none">
      {/* Same table as the game, drawn over it until cards are dealt. */}
      <TableArt style={styles.tableRect} showLogo={false} />
      <View style={styles.felt} testID="route-WaitingRoom" pointerEvents="box-none">
        {/* Top Rim Locked / Reseating Seats */}
        <View style={styles.topSeatsRow} />
        <View style={styles.seatOverlay} pointerEvents="none">
          {seatCoords.map((seat, idx) => {
            const baseInfo = tossDraw.botCards[seat.botIdx] ?? tossDraw.botCards[0];
            const botInfo =
              isOnline && !onlineToss
                ? { ...baseInfo, name: onlineOppList?.[idx]?.name ?? baseInfo.name }
                : baseInfo;
            const joined = idx < joinedCount;
            const isWinner = tossDraw.winnerId === botInfo.id;
            // Re-seat: glide from the joined seat to the seat won in the toss.
            const to = seatAt(tossDraw.newSeatOf[seat.botIdx] ?? idx);
            const left = reseatAnim.interpolate({
              inputRange: [0, 1],
              outputRange: [`${seat.xPercent}%`, `${to.xPercent}%`],
            });
            const top = reseatAnim.interpolate({
              inputRange: [0, 1],
              outputRange: [`${seat.yPercent}%`, `${to.yPercent}%`],
            });
            return (
              <Animated.View
                key={seat.id}
                style={[styles.absSeat, { left, top }]}>
                {joined ? (
                  <TurnTimerRing
                    secondsRemaining={24}
                    totalSeconds={24}
                    avatarName={botInfo.name}
                    isBot
                    namePill={phase !== 'waiting' ? botInfo.name : 'Joined'}
                  />
                ) : (
                  <>
                    <View style={styles.emptyAvatar} />
                    <Text style={styles.emptyLabel}>Waiting…</Text>
                  </>
                )}
                {phase === 'toss' ? (
                  <Animated.View
                    style={[
                      styles.tossCardWrap,
                      {
                        opacity: tossCardAnim,
                        transform: [
                          {
                            scale: tossCardAnim.interpolate({
                              inputRange: [0, 1],
                              outputRange: [0.3, 1],
                            }),
                          },
                        ],
                      },
                    ]}>
                    <PlayingCard
                      suit={botInfo.suit}
                      rank={botInfo.rank}
                      width={26}
                      height={36}
                    />
                    {isWinner ? (
                      <Animated.View
                        style={[
                          styles.tossWonBadge,
                          {
                            opacity: tossWonAnim,
                            transform: [
                              {
                                translateY: tossWonAnim.interpolate({
                                  inputRange: [0, 1],
                                  outputRange: [0, -6],
                                }),
                              },
                              {
                                scale: tossWonAnim.interpolate({
                                  inputRange: [0, 1],
                                  outputRange: [0.3, 1],
                                }),
                              },
                            ],
                          },
                        ]}>
                        <Text style={styles.tossWonText}>TOSS WON</Text>
                      </Animated.View>
                    ) : null}
                  </Animated.View>
                ) : null}
              </Animated.View>
            );
          })}
        </View>

        {/* REA Waiting / Toss / Reseat Overlay */}
        <View style={styles.centerOnTable} pointerEvents="none">
        <View style={styles.overlayCenter}>
          {phase === 'waiting' ? (
            <>
              {isOnline && !onlineToss ? (
                <Text style={styles.startingText}>
                  Waiting for players ({joinedCount + 1}/{maxPlayers})
                </Text>
              ) : (
                <>
                  <Text style={styles.startingText}>Game starts in...</Text>
                  <Text style={styles.bigRedTimer}>{Math.max(1, countdown)}</Text>
                </>
              )}
              <View style={styles.pillNotice}>
                <Text style={styles.pillNoticeText}>
                  🔒 Players are locked in. Game is about to begin.
                </Text>
              </View>
              {inviteCode ? (
                <Text style={styles.invite}>Table Code: {inviteCode}</Text>
              ) : null}
            </>
          ) : phase === 'toss' ? (
            <View style={styles.reseatBanner}>
              <Text style={styles.reseatText}>
                {tossDraw.winnerId === 'player'
                  ? 'You won the toss! Preparing seats...'
                  : `${tossDraw.winnerName} won the toss! Preparing seats...`}
              </Text>
            </View>
          ) : (
            <View style={styles.reseatBanner}>
              <Text style={styles.reseatText}>
                Re-seating players by toss order...
              </Text>
            </View>
          )}
        </View>

        </View>

        {/* Bottom Rim Seat (You) */}
        <Animated.View
          style={[
            styles.bottomSeatWrap,
          ]}>
          {phase === 'toss' ? (
            <Animated.View
              style={[
                styles.tossWonRow,
                {
                  opacity: tossCardAnim,
                  transform: [
                    {
                      scale: tossCardAnim.interpolate({
                        inputRange: [0, 1],
                        outputRange: [0.3, 1],
                      }),
                    },
                  ],
                },
              ]}>
              <PlayingCard
                suit={tossDraw.playerCard.suit}
                rank={tossDraw.playerCard.rank}
                width={28}
                height={38}
              />
              {tossDraw.winnerId === 'player' ? (
                <Animated.View
                  style={[
                    styles.tossWonBadge,
                    {
                      opacity: tossWonAnim,
                      transform: [
                        {
                          translateY: tossWonAnim.interpolate({
                            inputRange: [0, 1],
                            outputRange: [0, -12],
                          }),
                        },
                        {
                          scale: tossWonAnim.interpolate({
                            inputRange: [0, 1],
                            outputRange: [0.3, 1],
                          }),
                        },
                      ],
                    },
                  ]}>
                  <Text style={styles.tossWonText}>TOSS WON</Text>
                </Animated.View>
              ) : null}
            </Animated.View>
          ) : null}

        </Animated.View>

        {/* Bottom-Right Secure Privacy Notice */}
        {phase === 'waiting' ? (
          <View style={styles.secureTextContainer}>
            <Text style={styles.secureText}>
              🛡️ For a secure experience,{'\n'}names are hidden till toss.
            </Text>
          </View>
        ) : null}
      </View>
    </View>
  );
}

const styles = StyleSheet.create({
  container: { flex: 1, backgroundColor: '#070E22' },
  tableRect: { top: 70, bottom: 53, left: '9%', right: '9%' },
  felt: {
    flex: 1,
    alignItems: 'center',
    justifyContent: 'space-between',
    paddingTop: 46,
    paddingBottom: 12,
  },
  topSeatsRow: { width: '100%', height: 92 },
  seatOverlay: { position: 'absolute', top: 70, bottom: 53, left: '9%', right: '9%' },
  emptyAvatar: { width: 54, height: 54, borderRadius: 27, backgroundColor: '#0A1022', borderWidth: 2, borderColor: 'rgba(255,255,255,0.25)', borderStyle: 'dashed' },
  emptyLabel: { color: '#94A3B8', fontFamily: FONTS.semiBold, fontSize: 10, marginTop: 3, backgroundColor: 'rgba(11,21,48,0.9)', paddingHorizontal: 8, borderRadius: 8 },
  topBar: { position: 'absolute', top: 4, left: 0, right: 0, alignItems: 'center', zIndex: 30 },
  topBarInner: { flexDirection: 'row', alignItems: 'center', gap: 10, backgroundColor: 'rgba(16,27,56,0.94)', borderRadius: 22, borderWidth: 1, borderColor: 'rgba(184,146,58,0.6)', paddingLeft: 6, paddingRight: 14, paddingVertical: 2 },
  leaveIconBtn: { padding: 5 },
  topBarText: { color: '#FFFFFF', fontFamily: FONTS.bold, fontSize: 12 },
  absSeat: {
    position: 'absolute',
    marginLeft: -56,
    marginTop: -27,
    width: 112,
    alignItems: 'center',
    gap: 2,
  },
  avatar: {
    width: 40,
    height: 40,
    borderRadius: 20,
    alignItems: 'center',
    justifyContent: 'center',
    borderWidth: 2,
    borderColor: BRAND_COLORS.primary1,
  },
  seatLabel: {
    color: '#FFFFFF',
    fontFamily: FONTS.bold,
    fontSize: 9,
    backgroundColor: 'rgba(0,0,0,0.68)',
    paddingHorizontal: 6,
    paddingVertical: 2,
    borderRadius: 8,
  },
  tossCardWrap: { marginTop: 2, alignItems: 'center', gap: 2 },
  layer: { position: 'absolute', left: 0, right: 0, top: 0, bottom: 0, zIndex: 20 },
  centerOnTable: { position: 'absolute', top: 70, bottom: 53, left: '9%', right: '9%', alignItems: 'center', justifyContent: 'center' },
  overlayCenter: {
    alignItems: 'center',
    justifyContent: 'center',
    backgroundColor: 'rgba(15,28,64,0.92)',
    borderWidth: 1.5,
    borderColor: '#B8923A',
    paddingHorizontal: 24,
    paddingVertical: 14,
    borderRadius: 16,
    gap: 6,
  },
  startingText: {
    color: 'rgba(255,255,255,0.9)',
    fontFamily: FONTS.semiBold,
    fontSize: 14,
  },
  bigRedTimer: {
    color: '#BE201F',
    fontFamily: FONTS.bold,
    fontSize: 64,
    lineHeight: 70,
    textShadowColor: 'rgba(0,0,0,0.5)',
    textShadowOffset: { width: -3, height: 3 },
    textShadowRadius: 1,
  },
  pillNotice: {
    paddingHorizontal: 14,
    paddingVertical: 5,
    backgroundColor: 'rgba(255,255,255,0.06)',
    borderWidth: 1,
    borderColor: 'rgba(255,255,255,0.12)',
    borderRadius: 40,
  },
  pillNoticeText: { color: '#FFFFFF', fontFamily: FONTS.medium, fontSize: 12 },
  invite: { color: '#A7F3D0', fontFamily: FONTS.bold, fontSize: 12 },
  leaveBtn: {
    position: 'absolute',
    top: 12,
    left: 12,
    zIndex: 20,
    backgroundColor: COLORS.dangerRed,
    paddingHorizontal: 14,
    paddingVertical: 5,
    borderRadius: 14,
  },
  leaveText: { color: '#FFFFFF', fontFamily: FONTS.bold, fontSize: 11 },
  reseatBanner: {
    backgroundColor: 'rgba(25,29,31,0.95)',
    borderWidth: 1,
    borderColor: BRAND_COLORS.primary1,
    paddingHorizontal: 18,
    paddingVertical: 10,
    borderRadius: 16,
  },
  reseatText: { color: BRAND_COLORS.primary1, fontFamily: FONTS.bold, fontSize: 14 },
  // You: on the bottom edge of the table, centred, like the game table.
  bottomSeatWrap: { position: 'absolute', left: '50%', marginLeft: -56, width: 112, bottom: 84, alignItems: 'center', gap: 2 },
  tossWonRow: { flexDirection: 'row', alignItems: 'center', gap: 6, marginBottom: 2 },
  tossWonBadge: {
    backgroundColor: BRAND_COLORS.primary1,
    paddingHorizontal: 8,
    paddingVertical: 3,
    borderRadius: 10,
  },
  tossWonText: { color: '#111827', fontFamily: FONTS.bold, fontSize: 9 },
  secureTextContainer: {
    position: 'absolute',
    right: 16,
    bottom: 16,
    backgroundColor: 'rgba(0,0,0,0.55)',
    paddingHorizontal: 10,
    paddingVertical: 6,
    borderRadius: 10,
  },
  secureText: {
    color: 'rgba(255,255,255,0.85)',
    fontFamily: FONTS.medium,
    fontSize: 10,
    textAlign: 'right',
  },
});
