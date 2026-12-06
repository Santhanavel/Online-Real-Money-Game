import React, { useEffect, useMemo, useRef, useState } from 'react';
import {
  Animated,
  Easing,
  Image,
  ImageBackground,
  Pressable,
  StyleSheet,
  Text,
  View,
} from 'react-native';
import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import { SafeAreaView } from 'react-native-safe-area-context';
import { PlayingCard, type CardSuit } from '../components/PlayingCard';
import { startNewDeal } from '../engine/localBotRummy';
import {
  PLAYER_COORDINATES,
  separateMeAndRestPlayers,
} from '../engine/playerSeatLayout';
import type { MainStackParamList } from '../navigation/types';
import {
  mapServerStateToLocalMatchState,
  onlineMultiplayerClient,
} from '../services/onlineMultiplayerClient';
import { soundManager } from '../services/soundManager';
import { useAppStore } from '../store/useAppStore';
import { COLORS, FONTS, REA_COLORS } from '../theme/tokens';

const GAMETABLE_IMG = require('../assets/ui/gametable.png');
const BOT_AVATAR_IMG = require('../assets/ui/avatar_bot.png');
const PLAYER_AVATAR_IMG = require('../assets/ui/avatar_player.png');

const BOT_NAMES_6P = ['Arjun', 'Priya', 'Kavin', 'Advika', 'Jeevan'];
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

export function WaitingRoomScreen({ navigation, route }: Props) {
  const { tableId, mode, maxPlayers, entryFeePaise, inviteCode, isOnline } = route.params;
  const addOrSelectTable = useAppStore(s => s.addOrSelectTable);
  const syncOnlineTableState = useAppStore(s => s.syncOnlineTableState);
  const token = useAppStore(s => s.token);
  const userId = useAppStore(s => s.userId);
  const onlineMeta = useAppStore(s => s.onlineMeta[tableId]);
  const [countdown, setCountdown] = useState(3);
  const [phase, setPhase] = useState<'waiting' | 'toss' | 'reseat'>('waiting');

  const tossDraw = useMemo(() => {
    // Pick distinct random toss ranks for player + all active bots (1 or 5)
    const pool = [...TOSS_RANKS];
    for (let i = pool.length - 1; i > 0; i--) {
      const j = Math.floor(Math.random() * (i + 1));
      [pool[i], pool[j]] = [pool[j], pool[i]];
    }
    const botCount = maxPlayers === 6 ? 5 : 1;
    const pRank = pool[0];
    const playerCard = {
      suit: TOSS_SUITS[Math.floor(Math.random() * TOSS_SUITS.length)],
      rank: pRank.rank,
      value: pRank.value,
    };
    const botCards = Array.from({ length: botCount }, (_, idx) => {
      const bRank = pool[idx + 1];
      return {
        id: maxPlayers === 6 ? `bot_${idx}` : 'bot',
        name: maxPlayers === 6 ? BOT_NAMES_6P[idx] : 'RummyBot',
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

    return {
      playerCard,
      botCards,
      winnerId,
      winnerName,
    };
  }, [maxPlayers]);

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

    const deal = startNewDeal(
      mode,
      entryFeePaise,
      1,
      0,
      0,
      [],
      tossDraw.winnerId,
      maxPlayers,
    );
    addOrSelectTable(tableId, deal);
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

  useEffect(() => {
    if (isOnline && onlineMeta?.serverPhase === 'in_progress') {
      navigation.replace('GameTable', {
        tableId,
        mode,
        maxPlayers,
        entryFeePaise,
        isOnline: true,
      });
    }
  }, [entryFeePaise, isOnline, maxPlayers, mode, navigation, onlineMeta?.serverPhase, tableId]);

  useEffect(() => {
    if (isOnline) {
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
    const moveAnim = Animated.timing(reseatAnim, {
      toValue: 1,
      duration: 500,
      easing: Easing.inOut(Easing.cubic),
      useNativeDriver: true,
    });
    moveAnim.start(({ finished }) => {
      if (!finished) return;
      navigation.replace('GameTable', {
        tableId,
        mode,
        maxPlayers,
        entryFeePaise,
      });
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
    navigation,
    phase,
    reseatAnim,
    tableId,
    tossCardAnim,
    tossWonAnim,
  ]);

  const botSeatCount = Math.max(1, Math.min(5, tossDraw.botCards.length));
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
  const finalCoords = PLAYER_COORDINATES[botSeatCount] ?? PLAYER_COORDINATES[1];
  const topSeatPercents = orderedBots.map(
    (_, idx) => finalCoords[idx]?.x ?? 50,
  );

  return (
    <SafeAreaView style={styles.container}>
      <ImageBackground
        source={GAMETABLE_IMG}
        style={styles.felt}
        resizeMode="stretch"
        testID="route-WaitingRoom">
        {/* Top Rim Locked / Reseating Seats */}
        <View style={styles.topSeatsRow}>
          {topSeatPercents.map((pct, idx) => {
            const botInfo = tossDraw.botCards[idx] ?? tossDraw.botCards[0];
            const isWinner = tossDraw.winnerId === botInfo.id;
            // Reposition seats along the rim from clustered pre-toss positions to final seats
            const preTossOffsetX = maxPlayers === 6 ? (50 - pct) * 2.2 : 120;
            const preTossOffsetY = maxPlayers === 6 ? (idx % 2 === 0 ? 22 : -14) : 24;
            return (
              <Animated.View
                key={pct}
                style={[
                  styles.absSeat,
                  { left: `${pct}%` },
                  phase === 'reseat' && {
                    transform: [
                      {
                        translateX: reseatAnim.interpolate({
                          inputRange: [0, 1],
                          outputRange: [preTossOffsetX, 0],
                        }),
                      },
                      {
                        translateY: reseatAnim.interpolate({
                          inputRange: [0, 1],
                          outputRange: [preTossOffsetY, 0],
                        }),
                      },
                    ],
                  },
                ]}>
                <Image source={BOT_AVATAR_IMG} style={styles.avatar} />
                <Text style={styles.seatLabel} numberOfLines={1}>
                  {phase !== 'waiting' ? botInfo.name : 'Locked'}
                </Text>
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
        <View style={styles.overlayCenter}>
          {phase === 'waiting' ? (
            <>
              <Text style={styles.startingText}>Game starts in...</Text>
              <Text style={styles.bigRedTimer}>{Math.max(1, countdown)}</Text>
              <View style={styles.pillNotice}>
                <Text style={styles.pillNoticeText}>
                  🔒 Players are locked in. Game is about to begin.
                </Text>
              </View>
              {inviteCode ? (
                <Text style={styles.invite}>Table Code: {inviteCode}</Text>
              ) : null}
              <Pressable style={styles.leaveBtn} onPress={() => navigation.goBack()}>
                <Text style={styles.leaveText}>Leave Table</Text>
              </Pressable>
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
                Re-seating players after toss...
              </Text>
            </View>
          )}
        </View>

        {/* Bottom Rim Seat (You) */}
        <Animated.View
          style={[
            styles.bottomSeatWrap,
            phase === 'reseat' && {
              transform: [
                {
                  translateX: reseatAnim.interpolate({
                    inputRange: [0, 1],
                    outputRange: [-110, 0],
                  }),
                },
                {
                  translateY: reseatAnim.interpolate({
                    inputRange: [0, 1],
                    outputRange: [-18, 0],
                  }),
                },
              ],
            },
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
          <Image source={PLAYER_AVATAR_IMG} style={styles.avatar} />
          <Text style={styles.seatLabel}>You</Text>
        </Animated.View>

        {/* Bottom-Right Secure Privacy Notice */}
        {phase === 'waiting' ? (
          <View style={styles.secureTextContainer}>
            <Text style={styles.secureText}>
              🛡️ For a secure experience,{'\n'}names are hidden till toss.
            </Text>
          </View>
        ) : null}
      </ImageBackground>
    </SafeAreaView>
  );
}

const styles = StyleSheet.create({
  container: { flex: 1, backgroundColor: '#080A0D', padding: 14 },
  felt: {
    flex: 1,
    alignItems: 'center',
    justifyContent: 'space-between',
    paddingVertical: 14,
  },
  topSeatsRow: {
    width: '100%',
    height: 92,
    position: 'relative',
  },
  absSeat: {
    position: 'absolute',
    top: 0,
    marginLeft: -36,
    width: 72,
    alignItems: 'center',
    gap: 2,
  },
  avatar: {
    width: 40,
    height: 40,
    borderRadius: 20,
    borderWidth: 2,
    borderColor: REA_COLORS.primary1,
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
  overlayCenter: {
    alignItems: 'center',
    justifyContent: 'center',
    backgroundColor: 'rgba(0,0,0,0.5)',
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
    marginTop: 4,
    backgroundColor: COLORS.dangerRed,
    paddingHorizontal: 14,
    paddingVertical: 5,
    borderRadius: 14,
  },
  leaveText: { color: '#FFFFFF', fontFamily: FONTS.bold, fontSize: 11 },
  reseatBanner: {
    backgroundColor: 'rgba(25,29,31,0.95)',
    borderWidth: 1,
    borderColor: REA_COLORS.primary1,
    paddingHorizontal: 18,
    paddingVertical: 10,
    borderRadius: 16,
  },
  reseatText: { color: REA_COLORS.primary1, fontFamily: FONTS.bold, fontSize: 14 },
  bottomSeatWrap: { alignItems: 'center', gap: 2 },
  tossWonRow: { flexDirection: 'row', alignItems: 'center', gap: 6, marginBottom: 2 },
  tossWonBadge: {
    backgroundColor: REA_COLORS.primary1,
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
