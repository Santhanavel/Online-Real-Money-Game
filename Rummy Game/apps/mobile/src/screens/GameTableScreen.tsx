import { showDialog } from '../components/ui/AppDialog';
import React, { useCallback, useEffect, useMemo, useRef, useState } from 'react';
import {
  Animated,
  Dimensions,
  Easing,
  LayoutAnimation,
  Modal,
  PanResponder,
  Platform,
  Pressable,
  ScrollView,
  StyleSheet,
  Text,
  UIManager,
  View,
} from 'react-native';
import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import { SafeAreaView } from 'react-native-safe-area-context';
import { GameSettingsDrawer } from '../components/GameSettingsDrawer';
import { WaitingRoomLayer } from './WaitingRoomScreen';
import { DealHistoryModal } from '../components/DealHistoryModal';
import { MiniTableBubble } from '../components/MiniTableBubble';
import { PlayingCard } from '../components/PlayingCard';
import { GameIcon } from '../components/art/GameIcon';
import { TableArt, TableRoom } from '../components/art/TableArt';
import { TurnTimerRing } from '../components/TurnTimerRing';
import {
  type DealPlayerRow,
  evaluateHandMelds,
  getContiguousGroups,
  getNextActiveTurn,
  getPoolConfig,
  hasValidDeclarationStructure,
  isWildCard,
  performBotTurn,
  type RummyCard,
  scoreBotHand,
  isPoolMatchOver,
  NEXT_DEAL_MS,
  sortHandBySuit,
  startNewDeal,
} from '../engine/localBotRummy';
import { getTableSeatLayout } from '../engine/playerSeatLayout';
import {
  applyPlayerLeavesDeal,
  createTurnTimerPatch,
  getRemainingSecondsFromExpiry,
} from '../engine/tableTimerManager';
import {
  CardShiftState,
  flattenGroupsToHand,
  getCardsShiftValue,
  getHandDeckWidth,
  getIsGroupOfOneCardConditionSatisfiedAndNewCardsObj,
  getMyCardsObjWithSingleCardsAtEnd,
  getNewMyCardObjOnDragEnd,
  HAND_CARD_H,
  HAND_CARD_VISIBLE_W,
  HAND_CARD_W,
  HAND_GROUP_GAP,
  HAND_MELD_W,
  type HandCardLayout,
  hasCardGroupingDiverged,
  isPanCardInTableDeckRange,
  isPanInCardBoundaries,
} from '../engine/reaCardEngine';
import type { MainStackParamList } from '../navigation/types';
import {
  mapServerStateToLocalMatchState,
  onlineMultiplayerClient,
  toSharedCard,
} from '../services/onlineMultiplayerClient';
import { soundManager } from '../services/soundManager';
import { isTableEnded, useAppStore } from '../store/useAppStore';
import { CARD_THEMES, COLORS, FONTS, type CardThemeId } from '../theme/tokens';

if (
  Platform.OS === 'android' &&
  UIManager.setLayoutAnimationEnabledExperimental
) {
  UIManager.setLayoutAnimationEnabledExperimental(true);
}


type Props = NativeStackScreenProps<MainStackParamList, 'GameTable'>;

interface Rect {
  x: number;
  y: number;
  w: number;
  h: number;
}

const HAND_ANIM_MS = 200;
const EMPTY_SELECTED_IDS: string[] = [];

interface DraggableHandCardProps {
  card: RummyCard;
  baseX: number;
  isWild: boolean;
  selected: boolean;
  isDragging: boolean;
  shiftX: number;
  zIndex: number;
  themeId: CardThemeId;
  onTap: () => void;
  onDragStart: (cardId: string, baseX: number, baseZ: number) => void;
  onDragMove: (
    cardId: string,
    dx: number,
    dy: number,
    moveX: number,
    moveY: number,
  ) => void;
  onDragEnd: (
    cardId: string,
    moveX: number,
    moveY: number,
    dx: number,
    dy: number,
  ) => boolean;
}

/**
 * Where a dragged hand card lands: the nearest other card decides the group, and the
 * side of that card's centre decides before/after. 4-5-6, drag 6 left over 5 -> 4-6-5,
 * further over 4 -> 6-4-5.
 */
function computeDropSlot(
  list: HandCardLayout[],
  draggedId: string,
  dragLeftX: number,
): { neighborId: string; after: boolean } | null {
  const centre = dragLeftX + HAND_CARD_W / 2;
  let best: HandCardLayout | null = null;
  let bestDist = Infinity;
  for (const l of list) {
    if (l.id === draggedId) continue;
    const c = l.x + (l.isLastCard ? HAND_CARD_W : HAND_CARD_VISIBLE_W) / 2;
    const d = Math.abs(c - centre);
    if (d < bestDist) {
      bestDist = d;
      best = l;
    }
  }
  if (!best) return null;
  const bestCentre = best.x + (best.isLastCard ? HAND_CARD_W : HAND_CARD_VISIBLE_W) / 2;
  return { neighborId: best.id, after: centre >= bestCentre };
}

const PAN_GRANT_OFFSET = 0.03 * Dimensions.get('window').width;

function DraggableHandCard({
  card,
  baseX,
  isWild,
  selected,
  isDragging,
  shiftX,
  zIndex,
  themeId,
  onTap,
  onDragStart,
  onDragMove,
  onDragEnd,
}: DraggableHandCardProps) {
  const pan = useRef(new Animated.ValueXY()).current;
  const animX = useRef(new Animated.Value(baseX)).current;
  const scale = useRef(new Animated.Value(1)).current;
  const baseXRef = useRef(baseX);
  const baseZRef = useRef(zIndex);
  // Keeps the card above its neighbours from pick-up until it has settled into its new slot,
  // so it never slides underneath other cards on the way back.
  const [lifted, setLifted] = useState(false);
  const settleTimerRef = useRef<ReturnType<typeof setTimeout> | null>(null);
  const settle = () => {
    if (settleTimerRef.current) clearTimeout(settleTimerRef.current);
    settleTimerRef.current = setTimeout(() => setLifted(false), HAND_ANIM_MS + 220);
  };
  useEffect(() => () => {
    if (settleTimerRef.current) clearTimeout(settleTimerRef.current);
  }, []);
  baseXRef.current = baseX;
  baseZRef.current = zIndex;

  useEffect(() => {
    if (!isDragging) {
      Animated.timing(animX, {
        toValue: baseX + shiftX,
        duration: HAND_ANIM_MS,
        useNativeDriver: false,
      }).start();
    }
  }, [animX, baseX, isDragging, shiftX]);

  const callbacksRef = useRef({ onDragStart, onDragMove, onDragEnd });
  callbacksRef.current = { onDragStart, onDragMove, onDragEnd };

  const panResponder = useMemo(
    () =>
      PanResponder.create({
        onStartShouldSetPanResponder: () => false,
        // REA HAND_DECK_PAN_CARD_GRANT_OFFSET = 3% of screen width: smaller
        // finger movement stays a tap (select), so selection is not lost.
        onMoveShouldSetPanResponder: (_, g) =>
          !(Math.abs(g.dx) < PAN_GRANT_OFFSET && Math.abs(g.dy) < PAN_GRANT_OFFSET),
        onPanResponderGrant: () => {
          animX.stopAnimation();
          pan.setValue({ x: 0, y: 0 });
          animX.setValue(baseXRef.current);
          scale.setValue(1.06);
          if (settleTimerRef.current) clearTimeout(settleTimerRef.current);
          setLifted(true);
          callbacksRef.current.onDragStart(card.id, baseXRef.current, baseZRef.current);
        },
        onPanResponderMove: (_, g) => {
          pan.setValue({ x: g.dx, y: g.dy });
          callbacksRef.current.onDragMove(card.id, g.dx, g.dy, g.moveX, g.moveY);
        },
        onPanResponderRelease: (_, g) => {
          scale.setValue(1);
          settle();
          const releaseX = baseXRef.current + g.dx;
          const handledImmediately = callbacksRef.current.onDragEnd(
            card.id,
            g.moveX,
            g.moveY,
            g.dx,
            g.dy,
          );
          if (handledImmediately) {
            animX.stopAnimation();
            animX.setValue(releaseX);
            pan.setValue({ x: 0, y: 0 });
          } else {
            Animated.spring(pan, {
              toValue: { x: 0, y: 0 },
              useNativeDriver: false,
            }).start();
          }
        },
        onPanResponderTerminationRequest: () => false,
        onPanResponderTerminate: () => {
          scale.setValue(1);
          settle();
          callbacksRef.current.onDragEnd(card.id, 0, 0, 0, 0);
          Animated.spring(pan, {
            toValue: { x: 0, y: 0 },
            useNativeDriver: false,
          }).start();
        },
      }),
    [animX, card.id, pan, scale],
  );

  return (
    <Animated.View
      {...panResponder.panHandlers}
      style={[
        styles.absHandCard,
        { zIndex: isDragging || lifted ? 999 : zIndex, elevation: isDragging || lifted ? 30 : 0 },
        (isDragging || lifted) && styles.draggingCard,
        {
          transform: [
            { translateX: Animated.add(animX, pan.x) },
            { translateY: pan.y },
            { scale },
          ],
        },
      ]}>
      <PlayingCard
        suit={card.suit}
        rank={card.rank}
        isWildJoker={isWild}
        selected={selected}
        themeId={themeId}
        width={HAND_CARD_W}
        height={HAND_CARD_H}
        onPress={onTap}
      />
    </Animated.View>
  );
}

/** The table's box inside the play area; seats sit on its edges. */
const TABLE_RECT = { top: 70, bottom: 53, left: '9%', right: '9%' } as const;

function AnimatedSeatSlot({
  tableId,
  xPercent,
  yPercent,
  setRef,
  onMeasured,
  children,
}: {
  tableId: string;
  xPercent: number;
  yPercent: number;
  setRef: (el: React.ComponentRef<typeof View> | null) => void;
  onMeasured: () => void;
  children: React.ReactNode;
}) {
  const animX = useRef(new Animated.Value(xPercent)).current;
  const animY = useRef(new Animated.Value(yPercent)).current;
  const prevTableRef = useRef(tableId);

  useEffect(() => {
    if (prevTableRef.current !== tableId) {
      prevTableRef.current = tableId;
      animX.setValue(xPercent);
      animY.setValue(yPercent);
      return;
    }
    // No reseat slide: snap seats into place.
    animX.setValue(xPercent);
    animY.setValue(yPercent);
  }, [animX, animY, tableId, xPercent, yPercent]);

  return (
    <View
      ref={setRef}
      style={[styles.absTopSeat, { left: `${xPercent}%`, top: `${yPercent}%` }]}
      onLayout={onMeasured}>
      {children}
    </View>
  );
}

export function GameTableScreen({ navigation, route }: Props) {
  const {
    tableId: routeTableId,
    mode: routeMode,
    maxPlayers: routeMaxPlayers = 2,
    entryFeePaise: routeFee,
    isOnline: routeIsOnline,
    inviteCode: routeInviteCode,
  } = route.params;
  // Waiting / toss / seating run on this same table before the first deal.
  const [pregame, setPregame] = useState(Boolean(route.params.pregame));
  const handlePregameDone = useCallback(() => setPregame(false), []);
  const cardTheme = useAppStore(s => s.cardTheme);
  const setCardTheme = useAppStore(s => s.setCardTheme);
  const soundEnabled = useAppStore(s => s.soundEnabled);
  const setSoundEnabled = useAppStore(s => s.setSoundEnabled);
  const vibrationEnabled = useAppStore(s => s.vibrationEnabled);
  const setVibrationEnabled = useAppStore(s => s.setVibrationEnabled);
  const dropAfterMoves = useAppStore(s => s.dropAfterMoves);
  const setDropAfterMoves = useAppStore(s => s.setDropAfterMoves);
  const wallet = useAppStore(s => s.wallet);

  const tables = useAppStore(s => s.tables);
  const activeTableId = useAppStore(s => s.activeTableId);
  const addOrSelectTable = useAppStore(s => s.addOrSelectTable);
  const updateTable = useAppStore(s => s.updateTable);
  const removeTable = useAppStore(s => s.removeTable);
  const setActiveTableId = useAppStore(s => s.setActiveTableId);
  const reconcileTableTimer = useAppStore(s => s.reconcileTableTimer);
  const token = useAppStore(s => s.token);
  const userId = useAppStore(s => s.userId);
  const syncOnlineTableState = useAppStore(s => s.syncOnlineTableState);

  const currentTableId =
    activeTableId && tables[activeTableId] ? activeTableId : routeTableId;
  const localMatch = tables[currentTableId] ?? null;
  const onlineMeta = useAppStore(s => s.onlineMeta[currentTableId]);
  const isOnlineTable = Boolean(onlineMeta);
  const showHintRef = useRef<((msg: string, ms?: number) => void) | null>(null);
  // Always act on the newest server version (closures can hold a stale one).
  const latestOnlineVersion = () =>
    useAppStore.getState().onlineMeta[currentTableId]?.serverVersion ?? onlineMeta?.serverVersion ?? 0;

  const selectedIds = useAppStore(
    s => s.selectedCardIdsByTable[currentTableId] ?? EMPTY_SELECTED_IDS,
  );
  const setTableSelectedIds = useAppStore(s => s.setTableSelectedIds);
  const setSelectedIds = useCallback(
    (updater: string[] | ((prev: string[]) => string[])) => {
      const cur = useAppStore.getState().selectedCardIdsByTable[currentTableId] ?? [];
      const next = typeof updater === 'function' ? updater(cur) : updater;
      setTableSelectedIds(currentTableId, next);
    },
    [currentTableId, setTableSelectedIds],
  );
  const [draggingId, setDraggingId] = useState<string | null>(null);
  const [dragZIndex, setDragZIndex] = useState<number>(2);
  const [shiftMap, setShiftMap] = useState<Record<string, number>>({});
  const [handAreaWidth, setHandAreaWidth] = useState(640);
  const [showOpenHistory, setShowOpenHistory] = useState(false);
  const [showDealHistory, setShowDealHistory] = useState(false);
  const [showDeclareConfirm, setShowDeclareConfirm] = useState(false);
  const [showDropConfirm, setShowDropConfirm] = useState(false);
  const [showQuickSettings, setShowQuickSettings] = useState(false);
  const [showDeclareChecks, setShowDeclareChecks] = useState(false);
  const [showLeaveConfirm, setShowLeaveConfirm] = useState(false);
  const [isHoveringShow, setIsHoveringShow] = useState(false);
  const [turnSeconds, setTurnSeconds] = useState(24);
  const [isExtraTime, setIsExtraTime] = useState(false);
  const isExtraTimeRef = useRef(false);
  const [botDeclareSeconds, setBotDeclareSeconds] = useState(20);
  const missedMovesRef = useRef(0);
  const autoDropRef = useRef<(forceMiddle?: boolean) => void>(() => {});
  const autoSkipTurnRef = useRef<() => void>(() => {});
  const isSubmittingRef = useRef(false);

  const closeAllModals = useCallback(() => {
    setShowOpenHistory(false);
    setShowDealHistory(false);
    setShowDeclareConfirm(false);
    setShowDropConfirm(false);
    setShowQuickSettings(false);
    setShowDeclareChecks(false);
    setShowLeaveConfirm(false);
  }, []);

  const dragOriginXRef = useRef<number>(0);
  const dragZIndexRef = useRef<number>(2);
  const cardShiftStateRef = useRef<CardShiftState>(new CardShiftState());
  const showBoxRef = useRef<React.ComponentRef<typeof View>>(null);
  const showRectRef = useRef<Rect | null>(null);
  const openDeckRef = useRef<React.ComponentRef<typeof View>>(null);
  const openRectRef = useRef<Rect | null>(null);
  const closedDeckRef = useRef<React.ComponentRef<typeof View>>(null);
  const closedRectRef = useRef<Rect | null>(null);
  const handAreaRef = useRef<React.ComponentRef<typeof View>>(null);
  const handAreaRectRef = useRef<Rect | null>(null);
  const rootRef = useRef<React.ComponentRef<typeof View>>(null);
  const rootRectRef = useRef<Rect | null>(null);
  const botSeatRef = useRef<React.ComponentRef<typeof View>>(null);
  const botRectRef = useRef<Rect | null>(null);
  const botSeatRefs = useRef<Record<string, React.ComponentRef<typeof View> | null>>({});
  const botRectsRef = useRef<Record<string, Rect>>({});
  const [flyingDiscard, setFlyingDiscard] = useState<{
    tableId: string;
    card: RummyCard;
  } | null>(null);
  const flyPos = useRef(new Animated.ValueXY()).current;
  const flyScale = useRef(new Animated.Value(1)).current;

  const activeMode = localMatch?.mode ?? routeMode;
  const activeFeePaise = localMatch?.entryFeePaise ?? routeFee;
  const poolCfg = useMemo(() => getPoolConfig(activeMode), [activeMode]);

  const matchTurn = localMatch?.turn;
  const matchDeal = localMatch?.dealNumber;
  const matchPhase = localMatch?.phase;
  const lastDealtKeyRef = useRef<string | null>(null);
  const prevTurnRef = useRef<string | undefined>(undefined);
  const lastTurnSoundAtRef = useRef(0);
  const [landedCardId, setLandedCardId] = useState<string | null>(null);
  const landedTimerRef = useRef<ReturnType<typeof setTimeout> | null>(null);
  const dealAnim = useRef(new Animated.Value(route.params.pregame ? 0 : 1)).current;
  const [isDealing, setIsDealing] = useState(false);
  const [tossNow, setTossNow] = useState(() => Date.now());
  const isTossActive = Boolean(
    localMatch?.tossCards &&
      localMatch?.tossDeadlineAt &&
      !localMatch?.tossShown &&
      tossNow < localMatch.tossDeadlineAt,
  );
  const showTossWinnerBadge = Boolean(
    isTossActive &&
      localMatch?.tossDeadlineAt &&
      localMatch.tossDeadlineAt - tossNow <= 1400,
  );

  useEffect(() => {
    const m = localMatch;
    if (!m?.tossCards || !m?.tossDeadlineAt || m.tossShown) return undefined;
    const checkToss = () => {
      const now = Date.now();
      setTossNow(now);
      if (now >= m.tossDeadlineAt!) {
        const latest = useAppStore.getState().tables[currentTableId];
        if (latest && !latest.tossShown) {
          updateTable(currentTableId, { ...latest, tossShown: true });
        }
      }
    };
    checkToss();
    const id = setInterval(checkToss, 250);
    return () => clearInterval(id);
  }, [currentTableId, localMatch, updateTable]);

  const onlineTableIdsKey = useAppStore(s => Object.keys(s.onlineMeta).sort().join(','));

  useEffect(() => {
    if (!token || !userId) return undefined;
    const onlineIds = onlineTableIdsKey ? onlineTableIdsKey.split(',').filter(Boolean) : [];
    if (!isOnlineTable && onlineIds.length === 0) return undefined;
    onlineMultiplayerClient.connect(token);
    if (isOnlineTable) {
      onlineMultiplayerClient.subscribe(currentTableId);
    }
    for (const tid of onlineIds) {
      onlineMultiplayerClient.subscribe(tid);
    }
    const unsub = onlineMultiplayerClient.onMessage(msg => {
      const state = useAppStore.getState();
      if (
        msg.type === 'room:state' &&
        msg.tableId &&
        (msg.tableId === currentTableId || state.onlineMeta[msg.tableId]) &&
        msg.payload
      ) {
        const prev = state.tables[msg.tableId];
        const mapped = mapServerStateToLocalMatchState(msg.payload, userId, prev);
        syncOnlineTableState(msg.tableId, mapped, {
          serverVersion: msg.payload.version,
          serverPhase: msg.payload.phase,
          inviteCode: msg.payload.config?.inviteCode,
          winnerId: msg.payload.winnerId,
        });
      } else if (msg.type === 'game:action_ack' && msg.tableId === currentTableId && !msg.ok) {
        const text: string = msg.error?.message ?? 'Invalid move';
        // A newer state crossed our action (timer tick, other player): the
        // fresh state is already on its way, so just ask to repeat the move.
        if (/version conflict/i.test(text)) {
          showHintRef.current?.('Table updated. Please try again.', 2000);
        } else if (/not your turn/i.test(text)) {
          showHintRef.current?.('Please wait for your turn.', 2000);
        } else {
          showDialog('Action Rejected', text);
        }
      }
    });
    return unsub;
  }, [currentTableId, isOnlineTable, onlineTableIdsKey, syncOnlineTableState, token, userId]);

  // Leave for the scoreboard once per deal: every room:state while the server
  // sits in 'scoreboard' re-runs this effect, and stacked replace() calls
  // race the native view tree (Fabric "child already has a parent" crash).
  const scoreboardNavRef = useRef<string | null>(null);
  useEffect(() => {
    if (!isOnlineTable || !onlineMeta) return;
    if (onlineMeta.serverPhase === 'scoreboard' || onlineMeta.serverPhase === 'completed') {
      const navKey = `${currentTableId}:${localMatch?.dealNumber ?? 1}:${onlineMeta.serverPhase}`;
      if (scoreboardNavRef.current === navKey) return;
      scoreboardNavRef.current = navKey;
      // Stop any in-flight card animation and let that unmount commit before
      // the screen is replaced (avoids the native "child already has a parent").
      flyPos.stopAnimation();
      flyScale.stopAnimation();
      setFlyingDiscard(null);
      setShowDeclareConfirm(false);
      const dealNumber = localMatch?.dealNumber ?? 1;
      // Not cleared on re-run: the next room:state re-runs this effect and must
      // not cancel the one navigation.
      setTimeout(() => {
        navigation.replace('Scoreboard', { tableId: currentTableId, dealNumber });
      }, 350);
    }
  }, [currentTableId, isOnlineTable, localMatch?.dealNumber, navigation, onlineMeta]);

  useEffect(() => {
    if (!pregame && !localMatch && !isOnlineTable) {
      addOrSelectTable(
        currentTableId,
        startNewDeal(routeMode, routeFee, 1, 0, 0, [], undefined, routeMaxPlayers),
      );
    }
  }, [addOrSelectTable, currentTableId, isOnlineTable, localMatch, pregame, routeFee, routeMaxPlayers, routeMode]);

  useEffect(() => {
    setDraggingId(null);
    setShiftMap({});
    setIsHoveringShow(false);
    cardShiftStateRef.current.resetShift();
    cardShiftStateRef.current.setIsPanInProgress(false);
  }, [currentTableId]);

  // Next deal (REA): one countdown, owned by the table. It starts when the
  // deal ends, keeps running whether the scoreboard is open or closed, and
  // only at zero does the next deal start (deal animation, then turn timer).
  const nextDealDeadline = localMatch?.nextDealDeadlineAt;
  const [nextDealLeft, setNextDealLeft] = useState(0);
  useEffect(() => {
    if (isOnlineTable || matchPhase !== 'ended') return;
    const m = useAppStore.getState().tables[currentTableId];
    if (!m || m.phase !== 'ended' || m.nextDealDeadlineAt || isPoolMatchOver(m)) return;
    updateTable(currentTableId, { ...m, nextDealDeadlineAt: Date.now() + NEXT_DEAL_MS });
  }, [currentTableId, isOnlineTable, matchPhase, updateTable]);
  useEffect(() => {
    if (isOnlineTable || matchPhase !== 'ended' || !nextDealDeadline) {
      setNextDealLeft(0);
      return undefined;
    }
    const tick = () =>
      setNextDealLeft(Math.max(0, Math.ceil((nextDealDeadline - Date.now()) / 1000)));
    tick();
    const iv = setInterval(tick, 500);
    const t = setTimeout(() => {
      const m = useAppStore.getState().tables[currentTableId];
      if (!m || m.phase !== 'ended' || m.nextDealDeadlineAt !== nextDealDeadline) return;
      if (isPoolMatchOver(m)) return;
      updateTable(
        currentTableId,
        startNewDeal(
          m.mode,
          m.entryFeePaise,
          m.dealNumber + 1,
          m.playerGameScore,
          m.botGameScore,
          m.dealHistory,
          undefined,
          m.maxPlayers ?? 2,
          m.opponents,
        ),
      );
    }, Math.max(0, nextDealDeadline - Date.now()));
    return () => {
      clearInterval(iv);
      clearTimeout(t);
    };
  }, [currentTableId, isOnlineTable, matchPhase, nextDealDeadline, updateTable]);

  useEffect(() => {
    if (!matchPhase || matchPhase === 'ended') return undefined;
    const latest = useAppStore.getState().tables[currentTableId];
    if (!latest) return undefined;
    const dealNum = matchDeal ?? 1;
    const dealKey = `${currentTableId}:${dealNum}`;
    const alreadyDealt =
      latest.lastDealtDealNumber === dealNum ||
      latest.hasPlayerDrawnThisDeal ||
      (latest.turnCount ?? 0) > 0;
    if (alreadyDealt || lastDealtKeyRef.current === dealKey) {
      lastDealtKeyRef.current = dealKey;
      dealAnim.setValue(1);
      setIsDealing(false);
      return undefined;
    }
    lastDealtKeyRef.current = dealKey;
    prevTurnRef.current = matchTurn;
    updateTable(currentTableId, { ...latest, lastDealtDealNumber: dealNum });
    setIsDealing(true);
    dealAnim.setValue(0);
    let anim: Animated.CompositeAnimation | null = null;
    const rafId = requestAnimationFrame(() => {
      soundManager.play('deal', 0.85);
      anim = Animated.timing(dealAnim, {
        toValue: 1,
        duration: 550,
        easing: Easing.out(Easing.cubic),
        useNativeDriver: true,
      });
      anim.start(({ finished }) => {
        setIsDealing(false);
        // Turn timer starts only once the cards are in hand.
        const m = useAppStore.getState().tables[currentTableId];
        if (finished && m && !isOnlineTable && m.phase !== 'ended') {
          updateTable(currentTableId, {
            ...m,
            ...createTurnTimerPatch(m.turn, m.turnId ?? 0, Date.now(), {
              durationMs: m.turnDurationMs,
            }),
          });
        }
        if (finished && matchTurn === 'player') {
          lastTurnSoundAtRef.current = Date.now();
          soundManager.play('player_turn', 0.75);
        }
      });
    });
    return () => {
      cancelAnimationFrame(rafId);
      anim?.stop();
      setIsDealing(false);
      soundManager.stop('deal');
    };
  }, [currentTableId, dealAnim, isOnlineTable, matchDeal, matchPhase, matchTurn, updateTable]);

  useEffect(() => {
    if (
      prevTurnRef.current &&
      prevTurnRef.current !== 'player' &&
      matchTurn === 'player' &&
      matchPhase === 'draw' &&
      !isDealing &&
      Date.now() - lastTurnSoundAtRef.current > 1500
    ) {
      lastTurnSoundAtRef.current = Date.now();
      soundManager.play('player_turn', 0.75);
    }
    prevTurnRef.current = matchTurn;
  }, [isDealing, matchPhase, matchTurn]);

  useEffect(() => {
    isSubmittingRef.current = false;
  }, [currentTableId, matchDeal, matchPhase]);
  const wildRank = localMatch?.wildRank ?? '7';

  const botTurnLockRef = useRef<string | null>(null);
  const onlineSubmitSentRef = useRef(false);

  // Reconcile elapsed background time when mounting or switching to this table
  useEffect(() => {
    reconcileTableTimer(currentTableId, Date.now());
  }, [currentTableId, reconcileTableTimer]);

  // Timestamp-driven 1s display ticker (never resets timer on table switch)
  useEffect(() => {
    const syncDisplay = () => {
      const m = useAppStore.getState().tables[currentTableId];
      if (!m || m.phase === 'ended' || m.phase === 'bot_declared') return;
      const now = Date.now();
      if (m.turnExpiryAt && now >= m.turnExpiryAt) {
        reconcileTableTimer(currentTableId, now);
        return;
      }
      const secs = getRemainingSecondsFromExpiry(m.turnExpiryAt, now, 24);
      setTurnSeconds(secs);
      const extra = Boolean(m.isExtraTime);
      isExtraTimeRef.current = extra;
      setIsExtraTime(extra);
      if (secs > 0 && secs <= 5 && m.turn === 'player') {
        soundManager.play('timer_tick', 0.45);
      }
    };

    syncDisplay();
    const interval = setInterval(syncDisplay, 1000);
    return () => clearInterval(interval);
  }, [currentTableId, reconcileTableTimer]);

  useEffect(() => {
    // Online opponents are real players: the server drives their moves.
    if (isOnlineTable) return undefined;
    if (!localMatch || localMatch.phase !== 'draw' || localMatch.turn === 'player') {
      return undefined;
    }
    const activeTurnId = localMatch.turn;
    const lockKey = `${currentTableId}:${localMatch.dealNumber}:${localMatch.turnId ?? 1}`;
    if (botTurnLockRef.current === lockKey) {
      return undefined;
    }
    botTurnLockRef.current = lockKey;
    soundManager.play('other_player_turn_sound', 0.4);
    const remainingMs = localMatch.turnExpiryAt
      ? Math.max(800, localMatch.turnExpiryAt - Date.now())
      : 5000 + Math.floor(Math.random() * 5001);
    let flyAnim: Animated.CompositeAnimation | null = null;
    const timer = setTimeout(() => {
      const latest = useAppStore.getState().tables[currentTableId];
      if (
        !latest ||
        latest.phase !== 'draw' ||
        latest.turn !== activeTurnId ||
        `${currentTableId}:${latest.dealNumber}:${latest.turnId ?? 1}` !== lockKey
      ) {
        return;
      }
      const { nextState: botRes, discarded, botDeclared } = performBotTurn(latest);
      const nextTurnId = (latest.turnId ?? 1) + 1;
      const nextState = botDeclared
        ? { ...botRes, turnId: nextTurnId }
        : {
            ...botRes,
            ...createTurnTimerPatch(botRes.turn, nextTurnId, Date.now()),
          };
      const bRect = botRectsRef.current[activeTurnId] ?? botRectRef.current;
      const oRect = openRectRef.current;
      const rRect = rootRectRef.current;
      const rx = rRect?.x ?? 0;
      const ry = rRect?.y ?? 0;

      if (botDeclared) {
        soundManager.play('declare', 0.85);
        updateTable(currentTableId, nextState);
        return;
      }

      if (bRect && oRect) {
        const endOffsetX = (HAND_CARD_W - oRect.w) / 2;
        const endOffsetY = (HAND_CARD_H - oRect.h) / 2;
        soundManager.play('discard_card', 0.75);
        setFlyingDiscard({ tableId: currentTableId, card: discarded });
        flyPos.setValue({
          x: bRect.x - rx + Math.max(0, (bRect.w - HAND_CARD_W) / 2),
          y: bRect.y - ry + 6,
        });
        flyScale.setValue(0.6);
        flyAnim = Animated.parallel([
          Animated.timing(flyPos, {
            toValue: {
              x: oRect.x - rx - endOffsetX,
              y: oRect.y - ry - endOffsetY,
            },
            duration: 240,
            useNativeDriver: true,
          }),
          Animated.timing(flyScale, {
            toValue: oRect.w / HAND_CARD_W,
            duration: 240,
            useNativeDriver: true,
          }),
        ]);
        flyAnim.start(() => {
          setFlyingDiscard(null);
          updateTable(currentTableId, nextState);
        });
      } else {
        soundManager.play('discard_card', 0.75);
        updateTable(currentTableId, nextState);
      }
    }, remainingMs);
    return () => {
      clearTimeout(timer);
      flyAnim?.stop();
    };
  }, [currentTableId, flyPos, flyScale, isOnlineTable, localMatch, updateTable]);

  const hand = useMemo(() => localMatch?.playerHand ?? [], [localMatch?.playerHand]);

  useEffect(() => {
    if (landedCardId && !hand.some(c => c.id === landedCardId)) setLandedCardId(null);
  }, [hand, landedCardId]);
  const openDeck = useMemo(() => localMatch?.openDeck ?? [], [localMatch?.openDeck]);
  const isPlayerTurn = localMatch?.turn === 'player';
  // REA in-game hint label (TIME_CONSTANTS.HINT_BASE_TIME = 3s).
  const [hint, setHint] = useState<string | null>(null);
  const hintTimerRef = useRef<ReturnType<typeof setTimeout> | null>(null);
  const showHint = useCallback((msg: string, ms = 3000) => {
    if (hintTimerRef.current) clearTimeout(hintTimerRef.current);
    setHint(msg);
    hintTimerRef.current = setTimeout(() => setHint(null), ms);
  }, []);
  showHintRef.current = showHint;
  useEffect(() => () => {
    if (hintTimerRef.current) clearTimeout(hintTimerRef.current);
  }, []);
  const playerOut = Boolean(localMatch?.playerDropped) && localMatch?.phase !== 'ended';
  const canDraw = isPlayerTurn && localMatch?.phase === 'draw';
  const isPostDraw = isPlayerTurn && localMatch?.phase === 'discard';
  const isBotDeclared = localMatch?.phase === 'bot_declared';

  const groupedHand = useMemo(() => getContiguousGroups(hand), [hand]);

  // Online declare window: send my arranged groups (as shown in my hand).
  const submitOnlineGroups = useCallback(() => {
    const m = useAppStore.getState().tables[currentTableId];
    if (!m || !m.onlineMustSubmit || m.onlineSubmitted || onlineSubmitSentRef.current) return;
    onlineSubmitSentRef.current = true;
    const groups = getContiguousGroups(m.playerHand).map((g, idx) => ({
      id: `g_${idx}`,
      cards: g.map(toSharedCard),
    }));
    try {
      soundManager.playWithHaptic('declare', 35);
      onlineMultiplayerClient.sendAction(currentTableId, latestOnlineVersion(), {
        type: 'submit_groups',
        groups,
      });
    } catch (err) {
      onlineSubmitSentRef.current = false;
      showDialog('Connection Error', err instanceof Error ? err.message : 'Retry');
    }
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [currentTableId]);

  const finalizeBotDeclaration = useCallback(() => {
    if (!localMatch) return;
    if (isOnlineTable) {
      submitOnlineGroups();
      return;
    }
    // A player who already dropped took their points when dropping.
    const cappedPts = localMatch.playerDropped ? 0 : evaluateHandMelds(hand, wildRank).points;
    const nextPlayerGame = localMatch.playerGameScore + cappedPts;
    const winnerId = localMatch.declaringBotId ?? 'bot';
    const opponents = localMatch.opponents ?? [
      {
        id: 'bot',
        name: 'RummyBot',
        hand: localMatch.botHand,
        gameScore: localMatch.botGameScore,
        dropped: false,
        eliminated: false,
      },
    ];
    const nextOpponents = opponents.map(opp => {
      if (opp.id === winnerId || opp.eliminated) return opp;
      const oppPts = scoreBotHand(opp.hand, wildRank);
      const nextScore = opp.gameScore + oppPts;
      return { ...opp, gameScore: nextScore, eliminated: nextScore >= poolCfg.limit };
    });
    const winnerBot = nextOpponents.find(o => o.id === winnerId) ?? nextOpponents[0];
    const sortedBot = sortHandBySuit(winnerBot.hand, wildRank);
    const playerRows: DealPlayerRow[] = [
      {
        id: 'player',
        name: 'You',
        isSelf: true,
        isWinner: false,
        isDropped: Boolean(localMatch.playerDropped),
        cards: hand,
        dealScore: localMatch.playerDropped ? localMatch.playerDropPoints ?? 0 : cappedPts,
        gameScore: nextPlayerGame,
      },
      ...nextOpponents.map(opp => ({
        id: opp.id,
        name: opp.name,
        isSelf: false,
        isWinner: opp.id === winnerId,
        isDropped: opp.dropped,
        cards: sortHandBySuit(opp.hand, wildRank),
        dealScore: opp.id === winnerId ? 0 : Math.max(0, opp.gameScore - (opponents.find(o => o.id === opp.id)?.gameScore ?? opp.gameScore)),
        gameScore: opp.gameScore,
      })),
    ];
    const result = {
      dealNumber: localMatch.dealNumber,
      winner: 'bot' as const,
      winnerName: winnerBot.name,
      reason: 'bot_declare' as const,
      playerDealScore: cappedPts,
      botDealScore: 0,
      playerGameScore: nextPlayerGame,
      botGameScore: nextOpponents[0]?.gameScore ?? localMatch.botGameScore,
      playerCards: hand,
      botCards: sortedBot,
      playerRows,
    };
    updateTable(currentTableId, {
      ...localMatch,
      phase: 'ended',
      opponents: nextOpponents,
      botGameScore: nextOpponents[0]?.gameScore ?? localMatch.botGameScore,
      playerGameScore: nextPlayerGame,
      lastDealResult: result,
      dealHistory: [...localMatch.dealHistory, result],
    });
    navigation.navigate('Scoreboard', {
      tableId: currentTableId,
      dealNumber: localMatch.dealNumber,
    });
  }, [currentTableId, hand, localMatch, navigation, poolCfg.limit, updateTable, wildRank]);

  // Online: the server owns the window; count down to its deadline and
  // auto-submit the current arrangement just before it closes.
  const declareDeadline = localMatch?.declareWaitDeadlineAt;
  useEffect(() => {
    if (!isOnlineTable || !isBotDeclared) {
      onlineSubmitSentRef.current = false;
      return undefined;
    }
    const tick = () => {
      const left = Math.max(0, Math.ceil(((declareDeadline ?? Date.now()) - Date.now()) / 1000));
      setBotDeclareSeconds(left);
      if (left <= 2) submitOnlineGroups();
    };
    tick();
    const interval = setInterval(tick, 500);
    return () => clearInterval(interval);
  }, [isOnlineTable, isBotDeclared, declareDeadline, submitOnlineGroups]);

  useEffect(() => {
    if (isOnlineTable) return;
    if (!isBotDeclared) return;
    if (localMatch?.playerDropped) {
      // Nothing for a dropped player to arrange: settle the deal straight away.
      const t = setTimeout(finalizeBotDeclaration, 1200);
      return () => clearTimeout(t);
    }
    setBotDeclareSeconds(20);
    const interval = setInterval(() => {
      setBotDeclareSeconds(prev => {
        if (prev <= 1) {
          clearInterval(interval);
          finalizeBotDeclaration();
          return 0;
        }
        return prev - 1;
      });
    }, 1000);
    return () => clearInterval(interval);
  }, [isBotDeclared, finalizeBotDeclaration, isOnlineTable]);

  const toggleSelect = (id: string) => {
    soundManager.playWithHaptic('hand_action', 12);
    setSelectedIds(prev =>
      prev.includes(id) ? prev.filter(x => x !== id) : [...prev, id],
    );
  };

  const discardCardById = useCallback(
    (cardId: string, silent = false) => {
      if (!localMatch || !isPostDraw) return;
      if (isOnlineTable && onlineMeta) {
        if (!silent) {
          soundManager.playWithHaptic('discard_card', 20);
        }
        try {
          onlineMultiplayerClient.sendAction(currentTableId, latestOnlineVersion(), {
            type: 'discard',
            cardId,
          });
          setSelectedIds([]);
        } catch (err) {
          showDialog('Connection Error', err instanceof Error ? err.message : 'Retry');
        }
        return;
      }
      const card = hand.find(c => c.id === cardId);
      if (!card) return;
      if (!silent) {
        soundManager.playWithHaptic('discard_card', 20);
      }
      const nextTurn = getNextActiveTurn('player', localMatch.opponents);
      const nextTurnId = (localMatch.turnId ?? 1) + 1;
      const nextBotName =
        localMatch.opponents?.find(o => o.id === nextTurn)?.name ?? 'RummyBot';
      updateTable(currentTableId, {
        ...localMatch,
        playerHand: hand.filter(c => c.id !== cardId),
        openDeck: [...openDeck, card],
        turn: nextTurn,
        phase: 'draw',
        drawnCardId: null,
        ...createTurnTimerPatch(nextTurn, nextTurnId, Date.now()),
        lastActionText: `You discarded ${card.rank}. ${nextBotName}'s turn...`,
      });
      setSelectedIds([]);
    },
    [currentTableId, hand, isPostDraw, localMatch, openDeck, updateTable],
  );

  const evaluatedMelds = useMemo(
    () => evaluateHandMelds(hand, wildRank),
    [hand, wildRank],
  );

  const handLayouts = useMemo(() => {
    const totalW = getHandDeckWidth(groupedHand);
    let curX = Math.max(4, Math.floor((handAreaWidth - totalW) / 2));
    let curZ = 2;
    const list: HandCardLayout[] = [];
    const byId: Record<string, HandCardLayout> = {};
    const melds: { key: string; left: number; label: string; valid: boolean }[] = [];
    groupedHand.forEach((grp, gIdx) => {
      const grpStartX = curX;
      const grpWidth = (grp.length - 1) * HAND_CARD_VISIBLE_W + HAND_CARD_W;
      const cls = evaluatedMelds.melds[gIdx] ?? {
        label: 'Invalid',
        valid: false,
        tone: 'invalid' as const,
        points: 0,
      };
      melds.push({
        key: `${gIdx}_${grp[0]?.id ?? gIdx}`,
        left: grpStartX + grpWidth / 2 - HAND_MELD_W / 2,
        label: cls.label,
        valid: cls.valid,
      });
      grp.forEach((c, cIdx) => {
        const entry: HandCardLayout = {
          id: c.id,
          card: c,
          x: curX,
          zIndex: curZ,
          groupIdx: gIdx,
          isVeryFirstCard: gIdx === 0 && cIdx === 0,
          isFirstCard: cIdx === 0,
          isLastCard: cIdx === grp.length - 1,
          isVeryLastCard: gIdx === groupedHand.length - 1 && cIdx === grp.length - 1,
        };
        list.push(entry);
        byId[c.id] = entry;
        curX += HAND_CARD_VISIBLE_W;
        curZ += 2;
      });
      curX += HAND_CARD_W - HAND_CARD_VISIBLE_W + HAND_GROUP_GAP;
    });
    return { list, byId, melds };
  }, [evaluatedMelds.melds, groupedHand, handAreaWidth]);

  const lastShiftKeyRef = useRef('');
  const handleDragStart = useCallback((cardId: string, baseX: number, baseZ: number) => {
    lastShiftKeyRef.current = '';
    dragOriginXRef.current = baseX;
    dragZIndexRef.current = baseZ;
    cardShiftStateRef.current.resetShift();
    cardShiftStateRef.current.setIsPanInProgress(true);
    setShiftMap({});
    setDraggingId(cardId);
    setDragZIndex(baseZ);
    setSelectedIds([]);
  }, []);

  const handleDragMove = useCallback(
    (cardId: string, dx: number, dy: number, moveX: number, moveY: number) => {
      if (dy < -65) {
        dragZIndexRef.current = 999;
        setDragZIndex(999);
        const overShow = isPanCardInTableDeckRange(
          moveX - HAND_CARD_W / 2,
          moveY - HAND_CARD_H / 2,
          showRectRef.current,
          0.2,
        );
        setIsHoveringShow(prev => (prev === overShow ? prev : overShow));
        return;
      }
      setIsHoveringShow(prev => (prev ? false : prev));
      const origX = dragOriginXRef.current;
      const slot = computeDropSlot(handLayouts.list, cardId, origX + dx);
      if (!slot) return;
      // Cards between the old and new slot slide one step to open a gap.
      const order = handLayouts.list.map(l => l.id);
      const from = order.indexOf(cardId);
      const nIdx = order.indexOf(slot.neighborId);
      let to = slot.after ? nIdx + 1 : nIdx;
      if (to > from) to -= 1;
      const next: Record<string, number> = {};
      order.forEach((id, i) => {
        if (id === cardId) return;
        if (to < from && i >= to && i < from) next[id] = HAND_CARD_VISIBLE_W;
        else if (to > from && i > from && i <= to) next[id] = -HAND_CARD_VISIBLE_W;
      });
      const key = JSON.stringify(next);
      if (key !== lastShiftKeyRef.current) {
        lastShiftKeyRef.current = key;
        setShiftMap(next);
      }
    },
    [handLayouts.list],
  );

  const handleDragEnd = useCallback(
    (
      cardId: string,
      moveX: number,
      moveY: number,
      dx: number,
      dy: number,
    ): boolean => {
      cardShiftStateRef.current.setIsPanInProgress(false);
      setShiftMap({});
      setDraggingId(null);
      setIsHoveringShow(false);

      if (!localMatch) {
        cardShiftStateRef.current.resetShift();
        return false;
      }

      // 1. Check upward drop onto SHOW HERE or Open Deck via REA isPanCardInTableDeckRange
      if (dy < -65) {
        const droppedOnShow = isPanCardInTableDeckRange(
          moveX - HAND_CARD_W / 2,
          moveY - HAND_CARD_H / 2,
          showRectRef.current,
          0.2,
        );

        const droppedOnOpen = isPanCardInTableDeckRange(
          moveX - HAND_CARD_W / 2,
          moveY - HAND_CARD_H / 2,
          openRectRef.current,
          0.2,
        );
        // REA: finish / discard by drag only with 14 cards (your turn, after
        // picking); otherwise the card goes back into the hand.
        if ((droppedOnShow || droppedOnOpen) && !isPostDraw) {
          cardShiftStateRef.current.resetShift();
          if (!isPlayerTurn || localMatch.playerDropped) {
            showHint('Please wait for your turn.', 2000);
          } else {
            showHint('Please pick a card first', 2000);
          }
          return false;
        }
        if (droppedOnShow) {
          cardShiftStateRef.current.resetShift();
          setSelectedIds([cardId]);
          soundManager.play('dialog');
          setShowDeclareConfirm(true);
          return true;
        }
        if (isPostDraw && droppedOnOpen) {
          cardShiftStateRef.current.resetShift();
          const cardObj = hand.find(c => c.id === cardId);
          const oRect = openRectRef.current;
          if (cardObj && oRect) {
            const rx = rootRectRef.current?.x ?? 0;
            const ry = rootRectRef.current?.y ?? 0;
            const endOffsetX = (HAND_CARD_W - oRect.w) / 2;
            const endOffsetY = (HAND_CARD_H - oRect.h) / 2;
            soundManager.playWithHaptic('discard_card', 20);
            setFlyingDiscard({ tableId: currentTableId, card: cardObj });
            flyPos.setValue({
              x: moveX - rx - HAND_CARD_W / 2,
              y: moveY - ry - HAND_CARD_H / 2,
            });
            flyScale.setValue(1);
            Animated.parallel([
              Animated.timing(flyPos, {
                toValue: {
                  x: oRect.x - rx - endOffsetX,
                  y: oRect.y - ry - endOffsetY,
                },
                duration: 240,
                useNativeDriver: true,
              }),
              Animated.timing(flyScale, {
                toValue: oRect.w / HAND_CARD_W,
                duration: 240,
                useNativeDriver: true,
              }),
            ]).start(() => {
              hideCardUntilGone(cardId);
              discardCardById(cardId, true);
              setFlyingDiscard(null);
            });
          } else {
            discardCardById(cardId);
          }
          return true;
        }
        cardShiftStateRef.current.resetShift();
        return false;
      }

      const draggedLayout = handLayouts.byId[cardId];
      if (!draggedLayout || Math.abs(dx) < 8) {
        cardShiftStateRef.current.resetShift();
        return false;
      }

      // 2. Move the card into the slot it was dropped on (joins that card's group).
      const slot = computeDropSlot(handLayouts.list, cardId, draggedLayout.x + dx);
      cardShiftStateRef.current.resetShift();
      if (!slot) return false;
      const moving = hand.find(c => c.id === cardId);
      if (!moving) return false;
      const groups = groupedHand.map(g => g.filter(c => c.id !== cardId));
      const gi = groups.findIndex(g => g.some(c => c.id === slot.neighborId));
      if (gi < 0) return false;
      const ni = groups[gi].findIndex(c => c.id === slot.neighborId);
      groups[gi] = [
        ...groups[gi].slice(0, slot.after ? ni + 1 : ni),
        moving,
        ...groups[gi].slice(slot.after ? ni + 1 : ni),
      ];
      const nextCards = flattenGroupsToHand(groups.filter(g => g.length > 0));
      if (!hasCardGroupingDiverged(hand, nextCards)) return false;

      soundManager.playWithHaptic('hand_action', 12);
      updateTable(currentTableId, { ...localMatch, playerHand: nextCards });
      return true;
    },
    [
      currentTableId,
      discardCardById,
      flyPos,
      flyScale,
      groupedHand,
      hand,
      handLayouts.byId,
      isPlayerTurn,
      isPostDraw,
      localMatch,
      showHint,
      updateTable,
    ],
  );

  const handleGroup = () => {
    if (!localMatch || selectedIds.length < 2) return;
    soundManager.playWithHaptic('hand_action', 18);
    const nextGroup = Math.max(...hand.map(c => c.groupIndex), 0) + 1;
    const selected = hand
      .filter(c => selectedIds.includes(c.id))
      .map(c => ({ ...c, groupIndex: nextGroup }));
    const restGroups = getContiguousGroups(
      hand.filter(c => !selectedIds.includes(c.id)),
    );
    const normalized = getMyCardsObjWithSingleCardsAtEnd([
      ...restGroups,
      selected,
    ]);
    updateTable(currentTableId, {
      ...localMatch,
      playerHand: flattenGroupsToHand(normalized),
    });
    setSelectedIds([]);
  };

  const animatePickToHandEnd = (
    drawn: RummyCard,
    fromRect: Rect | null,
    onLand: () => void,
  ) => {
    const hRect = handAreaRectRef.current;
    if (!fromRect || !hRect) {
      onLand();
      return;
    }
    const rx = rootRectRef.current?.x ?? 0;
    const ry = rootRectRef.current?.y ?? 0;
    const areaW = hRect.w > 0 ? hRect.w : handAreaWidth;
    const nextGroups =
      groupedHand.length > 0
        ? groupedHand.map((grp, idx) =>
            idx === groupedHand.length - 1 ? [...grp, drawn] : grp,
          )
        : [[drawn]];
    const nextTotalW = getHandDeckWidth(nextGroups);
    const targetX =
      hRect.x -
      rx +
      Math.max(4, Math.floor((areaW - nextTotalW) / 2)) +
      nextTotalW -
      HAND_CARD_W;
    const targetY = hRect.y - ry + 14;
    const startOffsetX = (HAND_CARD_W - fromRect.w) / 2;
    const startOffsetY = (HAND_CARD_H - fromRect.h) / 2;
    setFlyingDiscard({ tableId: currentTableId, card: drawn });
    flyPos.setValue({
      x: fromRect.x - rx - startOffsetX,
      y: fromRect.y - ry - startOffsetY,
    });
    flyScale.setValue(fromRect.w / HAND_CARD_W);
    Animated.parallel([
      Animated.timing(flyPos, {
        toValue: { x: targetX, y: targetY },
        duration: 280,
        useNativeDriver: true,
      }),
      Animated.timing(flyScale, {
        toValue: 1,
        duration: 280,
        useNativeDriver: true,
      }),
    ]).start(() => {
      setFlyingDiscard(null);
      onLand();
    });
  };

  const hideCardUntilGone = (cardId: string) => {
    setLandedCardId(cardId);
    if (landedTimerRef.current) clearTimeout(landedTimerRef.current);
    landedTimerRef.current = setTimeout(() => setLandedCardId(null), 3000);
  };

  // Online tables: the server sends whole states, so derive the move that
  // happened from the previous state and animate it (pick, discard, by anyone).
  const prevOpenCardRef = useRef<RummyCard | null>(null);
  const onlinePrevRef = useRef<{
    key: string;
    openTop?: string;
    turn: string;
    phase: string;
    handIds: string[];
  } | null>(null);
  useEffect(() => {
    if (!isOnlineTable || !localMatch) {
      onlinePrevRef.current = null;
      return;
    }
    const top = localMatch.openDeck[localMatch.openDeck.length - 1];
    const key = `${currentTableId}:${localMatch.dealNumber}`;
    const prev = onlinePrevRef.current;
    const prevOpenCard = prevOpenCardRef.current;
    prevOpenCardRef.current = top ?? null;
    onlinePrevRef.current = {
      key,
      openTop: top?.id,
      turn: localMatch.turn,
      phase: localMatch.phase,
      handIds: localMatch.playerHand.map(c => c.id),
    };
    if (!prev || prev.key !== key || localMatch.phase === 'ended') return;
    if (flyingDiscard) return;
    const rx = rootRectRef.current?.x ?? 0;
    const ry = rootRectRef.current?.y ?? 0;
    const oRect = openRectRef.current;
    const fly = (
      card: RummyCard,
      from: { x: number; y: number; scale: number },
      to: { x: number; y: number; scale: number },
      done?: () => void,
    ) => {
      setFlyingDiscard({ tableId: currentTableId, card });
      flyPos.setValue({ x: from.x, y: from.y });
      flyScale.setValue(from.scale);
      Animated.parallel([
        Animated.timing(flyPos, { toValue: { x: to.x, y: to.y }, duration: 260, useNativeDriver: true }),
        Animated.timing(flyScale, { toValue: to.scale, duration: 260, useNativeDriver: true }),
      ]).start(() => {
        setFlyingDiscard(null);
        done?.();
      });
    };
    const toOpen = oRect
      ? {
          x: oRect.x - rx - (HAND_CARD_W - oRect.w) / 2,
          y: oRect.y - ry - (HAND_CARD_H - oRect.h) / 2,
          scale: oRect.w / HAND_CARD_W,
        }
      : null;

    // 1. A new card in my hand: I picked. Fly it from the deck it came from.
    const prevIds = new Set(prev.handIds);
    const picked = localMatch.playerHand.find(c => !prevIds.has(c.id));
    if (picked && prev.handIds.length > 0 && localMatch.playerHand.length === prev.handIds.length + 1) {
      const fromOpen = prev.openTop === picked.id;
      const src = fromOpen ? openRectRef.current : closedRectRef.current;
      soundManager.playWithHaptic('pick_card', 20);
      setLandedCardId(picked.id);
      animatePickToHandEnd(picked, src, () => setLandedCardId(null));
      return;
    }

    const seatRect = (id: string) => botRectsRef.current[id] ?? null;
    const seatPoint = (r: Rect) => ({
      x: r.x - rx + Math.max(0, (r.w - HAND_CARD_W) / 2),
      y: r.y - ry + 6,
      scale: 0.5,
    });
    const deckPoint = (r: Rect) => ({
      x: r.x - rx - (HAND_CARD_W - r.w) / 2,
      y: r.y - ry - (HAND_CARD_H - r.h) / 2,
      scale: r.w / HAND_CARD_W,
    });

    // 2. An opponent picked (their turn went draw -> discard).
    if (
      prev.turn !== 'player' &&
      prev.turn === localMatch.turn &&
      prev.phase === 'draw' &&
      localMatch.phase === 'discard'
    ) {
      const seat = seatRect(localMatch.turn);
      const fromOpenPick = Boolean(prev.openTop) && top?.id !== prev.openTop;
      const src = fromOpenPick ? openRectRef.current : closedRectRef.current;
      if (seat && src) {
        soundManager.play('pick_card', 0.6);
        const prevTopCard = fromOpenPick
          ? { id: prev.openTop!, suit: 'spades', rank: 'A', groupIndex: 0 }
          : null;
        // Open pick shows the real card (it was public); closed pick face-down.
        const shown = fromOpenPick
          ? prevOpenCard ?? prevTopCard
          : { id: `pick-${localMatch.turn}`, suit: 'spades', rank: 'A', groupIndex: 0 };
        fly(shown as RummyCard, deckPoint(src), seatPoint(seat));
      }
      return;
    }

    // 3. An opponent discarded (open-pile top changed after their turn).
    // My own discards are animated locally by the drag/button already.
    if (top && toOpen && top.id !== prev.openTop && prev.turn !== 'player' && !prev.handIds.includes(top.id)) {
      const seat = seatRect(prev.turn);
      soundManager.play('discard_card', 0.75);
      if (seat) fly(top, seatPoint(seat), toOpen);
    }
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [isOnlineTable, localMatch]);

  const animateButtonFlyToTarget = (
    cardId: string,
    targetRect: Rect | null,
    onDone: () => void,
  ) => {
    if (flyingDiscard?.tableId === currentTableId || isSubmittingRef.current) return;
    const targetTableId = currentTableId;
    const cardObj = hand.find(c => c.id === cardId);
    const layout = handLayouts.byId[cardId];
    if (!cardObj || !layout) {
      onDone();
      return;
    }
    const runFly = (rRect: Rect | null, hRect: Rect | null, oRect: Rect | null) => {
      if (!hRect || !oRect) {
        onDone();
        return;
      }
      const rx = rRect?.x ?? 0;
      const ry = rRect?.y ?? 0;
      const liftedOffset = selectedIds.includes(cardId) ? -14 : 0;
      const openCardW = 46;
      const openCardH = 64;
      const endOffsetX = (HAND_CARD_W - openCardW) / 2;
      const endOffsetY = (HAND_CARD_H - openCardH) / 2;
      const innerX = oRect.x + Math.max(0, (oRect.w - openCardW) / 2);
      const innerY = oRect.y + Math.max(0, (oRect.h - openCardH) / 2);
      setFlyingDiscard({ tableId: targetTableId, card: cardObj });
      flyPos.setValue({
        x: hRect.x - rx + layout.x,
        y: hRect.y - ry + 14 + liftedOffset,
      });
      flyScale.setValue(1);
      Animated.parallel([
        Animated.timing(flyPos, {
          toValue: {
            x: innerX - rx - endOffsetX,
            y: innerY - ry - endOffsetY,
          },
          duration: 230,
          useNativeDriver: true,
        }),
        Animated.timing(flyScale, {
          toValue: openCardW / HAND_CARD_W,
          duration: 230,
          useNativeDriver: true,
        }),
      ]).start(() => {
        hideCardUntilGone(cardObj.id);
        onDone();
        setFlyingDiscard(null);
      });
    };

    const measureNode = (
      node: {
        measureInWindow?: (cb: (x: number, y: number, w: number, h: number) => void) => void;
      } | null,
      fallback: Rect | null,
      cb: (r: Rect | null) => void,
    ) => {
      if (node && typeof node.measureInWindow === 'function') {
        node.measureInWindow((x, y, w, h) => {
          cb(w > 0 ? { x, y, w, h } : fallback);
        });
      } else {
        cb(fallback);
      }
    };

    measureNode(rootRef.current, rootRectRef.current, rRect => {
      if (rRect) rootRectRef.current = rRect;
      measureNode(handAreaRef.current, handAreaRectRef.current, hRect => {
        if (hRect) handAreaRectRef.current = hRect;
        const toShow = targetRect !== null && targetRect === showRectRef.current;
        const targetNode = toShow ? showBoxRef.current : openDeckRef.current;
        if (targetRect && targetNode) {
          measureNode(targetNode, targetRect, oRect => {
            if (oRect) {
              if (toShow) showRectRef.current = oRect;
              else openRectRef.current = oRect;
            }
            runFly(rRect, hRect, oRect);
          });
        } else {
          runFly(rRect, hRect, targetRect);
        }
      });
    });
  };

  autoSkipTurnRef.current = () => {
    if (!localMatch || localMatch.turn !== 'player' || localMatch.phase === 'ended') return;
    if (localMatch.phase === 'draw') {
      const closed = [...localMatch.closedDeck];
      const drawn = closed.pop();
      if (!drawn) return;
      const nextTurn = getNextActiveTurn('player', localMatch.opponents);
      const nextTurnId = (localMatch.turnId ?? 1) + 1;
      soundManager.play('pick_card', 0.75);
      updateTable(currentTableId, {
        ...localMatch,
        closedDeck: closed,
        openDeck: [...localMatch.openDeck, drawn],
        turn: nextTurn,
        phase: 'draw',
        drawnCardId: null,
        ...createTurnTimerPatch(nextTurn, nextTurnId, Date.now()),
      });
    } else if (localMatch.phase === 'discard' && hand.length > 0) {
      discardCardById(hand[hand.length - 1].id);
    }
  };

  // REA pick validation messages (PICK_NOT_ALLOWED_NOT_YOUR_TURN / _ALREADY_PICKED).
  const pickBlockedHint = (): boolean => {
    if (!localMatch || localMatch.phase === 'ended' || localMatch.playerDropped) return true;
    if (!isPlayerTurn || isTossActive || isDealing) {
      showHint('Please wait for your turn.');
      return true;
    }
    if (localMatch.phase === 'discard') {
      showHint('You have already picked a card.');
      return true;
    }
    return false;
  };

  const handleDrawClosed = () => {
    if (pickBlockedHint()) return;
    if (!localMatch || !canDraw || flyingDiscard) return;
    if (isOnlineTable && onlineMeta) {
      soundManager.playWithHaptic('pick_card', 20);
      try {
        onlineMultiplayerClient.sendAction(currentTableId, latestOnlineVersion(), {
          type: 'draw',
          source: 'closed',
        });
      } catch (err) {
        showDialog('Connection Error', err instanceof Error ? err.message : 'Retry');
      }
      return;
    }
    let closed = [...localMatch.closedDeck];
    let open = [...localMatch.openDeck];
    if (closed.length === 0 && open.length > 1) {
      const top = open[open.length - 1];
      closed = open.slice(0, -1).reverse();
      open = [top];
    }
    if (closed.length === 0) return;
    soundManager.playWithHaptic('pick_card', 20);
    missedMovesRef.current = 0;
    isExtraTimeRef.current = false;
    setIsExtraTime(false);
    const drawn = closed.pop()!;
    const lastGroup = hand.length > 0 ? hand[hand.length - 1].groupIndex : 0;
    animatePickToHandEnd(drawn, closedRectRef.current, () => {
      updateTable(currentTableId, {
        ...localMatch,
        closedDeck: closed,
        openDeck: open,
        playerHand: [...hand, { ...drawn, groupIndex: lastGroup }],
        phase: 'discard',
        hasPlayerDrawnThisDeal: true,
        drawnCardId: drawn.id,
        missedMoves: 0,
        lastActionText: `Picked ${drawn.rank} from Closed Deck.`,
      });
    });
  };

  const handleDrawOpen = () => {
    if (pickBlockedHint()) return;
    if (!localMatch || !canDraw || flyingDiscard) return;
    if (openDeck.length === 0) return;
    if (isOnlineTable && onlineMeta) {
      soundManager.playWithHaptic('pick_card', 20);
      try {
        onlineMultiplayerClient.sendAction(currentTableId, latestOnlineVersion(), {
          type: 'draw',
          source: 'open',
        });
      } catch (err) {
        showDialog('Connection Error', err instanceof Error ? err.message : 'Retry');
      }
      return;
    }
    soundManager.playWithHaptic('pick_card', 20);
    missedMovesRef.current = 0;
    isExtraTimeRef.current = false;
    setIsExtraTime(false);
    const open = [...openDeck];
    const drawn = open.pop()!;
    const lastGroup = hand.length > 0 ? hand[hand.length - 1].groupIndex : 0;
    animatePickToHandEnd(drawn, openRectRef.current, () => {
      updateTable(currentTableId, {
        ...localMatch,
        openDeck: open,
        playerHand: [...hand, { ...drawn, groupIndex: lastGroup }],
        phase: 'discard',
        hasPlayerDrawnThisDeal: true,
        drawnCardId: drawn.id,
        missedMoves: 0,
        lastActionText: `Picked ${drawn.rank} from Open Deck.`,
      });
    });
  };

  const handleConfirmDrop = (forceMiddleDrop = false) => {
    setShowDropConfirm(false);
    if (!localMatch || localMatch.phase === 'ended' || isSubmittingRef.current) return;
    if (isOnlineTable && onlineMeta) {
      soundManager.playWithHaptic('drop', 30);
      try {
        onlineMultiplayerClient.sendAction(currentTableId, latestOnlineVersion(), {
          type: 'drop',
        });
      } catch (err) {
        showDialog('Connection Error', err instanceof Error ? err.message : 'Retry');
      }
      return;
    }
    isSubmittingRef.current = true;
    soundManager.playWithHaptic('drop', 30);
    const isFirstDrop = !forceMiddleDrop && !localMatch.hasPlayerDrawnThisDeal;
    const dropPts = isFirstDrop ? poolCfg.firstDrop : poolCfg.middleDrop;
    const next = applyPlayerLeavesDeal(localMatch, dropPts, 'drop');
    updateTable(currentTableId, next);
    if (next.phase === 'ended') {
      navigation.navigate('Scoreboard', {
        tableId: currentTableId,
        dealNumber: localMatch.dealNumber,
      });
    }
  };
  autoDropRef.current = handleConfirmDrop;

  const handleConfirmDeclare = () => {
    if (!localMatch || localMatch.phase === 'ended' || isSubmittingRef.current) return;
    if (!isPostDraw) {
      setShowDeclareConfirm(false);
      showHint(isPlayerTurn ? 'Please pick a card first' : 'Please wait for your turn.');
      return;
    }
    if (isOnlineTable && onlineMeta) {
      setShowDeclareConfirm(false);
      const closingId =
        hand.length === 14 && selectedIds.length === 1 ? selectedIds[0] : undefined;
      const cards13 = closingId ? hand.filter(c => c.id !== closingId) : hand.slice(0, 13);
      const grouped = getContiguousGroups(cards13).map((g, idx) => ({
        id: `g_${idx}`,
        cards: g.map(toSharedCard),
      }));
      try {
        soundManager.playWithHaptic('declare', 35);
        onlineMultiplayerClient.sendAction(currentTableId, latestOnlineVersion(), {
          type: 'declare',
          groups: grouped,
          closingDiscardId: closingId,
        });
      } catch (err) {
        showDialog('Connection Error', err instanceof Error ? err.message : 'Retry');
      }
      return;
    }
    isSubmittingRef.current = true;
    setShowDeclareConfirm(false);
    const handToEval =
      hand.length === 14 && selectedIds.length === 1
        ? hand.filter(c => c.id !== selectedIds[0])
        : hand.slice(0, 13);

    const isValid = hasValidDeclarationStructure(handToEval, wildRank);
    const opponents = localMatch.opponents ?? [
      {
        id: 'bot',
        name: 'RummyBot',
        hand: localMatch.botHand,
        gameScore: localMatch.botGameScore,
        dropped: false,
        eliminated: false,
      },
    ];
    const sortedBot = sortHandBySuit(opponents[0]?.hand ?? localMatch.botHand, wildRank);
    if (isValid) {
      soundManager.playWithHaptic('declare', 35);
      const nextOpponents = opponents.map(opp => {
        if (opp.eliminated) return opp;
        const pts = scoreBotHand(opp.hand, wildRank);
        const nextScore = opp.gameScore + pts;
        return { ...opp, gameScore: nextScore, eliminated: nextScore >= poolCfg.limit };
      });
      const firstOppDealPts = nextOpponents[0]
        ? nextOpponents[0].gameScore - opponents[0].gameScore
        : 0;
      const nextBotGame = nextOpponents[0]?.gameScore ?? localMatch.botGameScore;
      const playerRows: DealPlayerRow[] = [
        {
          id: 'player',
          name: 'You',
          isSelf: true,
          isWinner: true,
          isDropped: false,
          cards: handToEval,
          dealScore: 0,
          gameScore: localMatch.playerGameScore,
        },
        ...nextOpponents.map((opp, idx) => ({
          id: opp.id,
          name: opp.name,
          isSelf: false,
          isWinner: false,
          isDropped: opp.dropped,
          cards: sortHandBySuit(opp.hand, wildRank),
          dealScore: Math.max(0, opp.gameScore - (opponents[idx]?.gameScore ?? opp.gameScore)),
          gameScore: opp.gameScore,
        })),
      ];
      const result = {
        dealNumber: localMatch.dealNumber,
        winner: 'player' as const,
        winnerName: 'You',
        reason: 'declare' as const,
        playerDealScore: 0,
        botDealScore: firstOppDealPts,
        playerGameScore: localMatch.playerGameScore,
        botGameScore: nextBotGame,
        playerCards: handToEval,
        botCards: sortedBot,
        playerRows,
      };
      updateTable(currentTableId, {
        ...localMatch,
        phase: 'ended',
        opponents: nextOpponents,
        botGameScore: nextBotGame,
        lastDealResult: result,
        dealHistory: [...localMatch.dealHistory, result],
      });
      navigation.navigate('Scoreboard', {
        tableId: currentTableId,
        dealNumber: localMatch.dealNumber,
      });
    } else {
      soundManager.playWithHaptic('wrong_declare', 45);
      // Wrong show: 80 points and out of this deal; others play on.
      const next = applyPlayerLeavesDeal(
        { ...localMatch, playerHand: hand },
        80,
        'wrong_declare',
      );
      updateTable(currentTableId, next);
      if (next.phase === 'ended') {
        navigation.navigate('Scoreboard', {
          tableId: currentTableId,
          dealNumber: localMatch.dealNumber,
        });
      } else {
        isSubmittingRef.current = false;
        showDialog('Wrong Show', 'Your show was invalid: 80 points. The other players continue this deal.');
      }
    }
  };

  const handleAddGame = () => {
    closeAllModals();
    if (Object.keys(tables).length >= 3) {
      showDialog('Table Limit Reached', 'You can play on up to 3 tables at a time.');
      return;
    }
    navigation.navigate('Lobby');
  };

  const handleLeaveTable = () => {
    closeAllModals();
    removeTable(currentTableId);
    navigation.popToTop();
  };

  const topOpenCard = useMemo(() => openDeck[openDeck.length - 1], [openDeck]);
  const totalPlayers =
    1 + (localMatch?.opponents?.length ?? (routeMaxPlayers - 1));
  const prizePoolInr = Math.round((activeFeePaise / 100) * totalPlayers * 0.9);
  const walletInr = (wallet.availableBalancePaise / 100).toFixed(2);
  const history = localMatch?.dealHistory ?? [];
  const tableEntries = Object.entries(tables);

  return (
    <SafeAreaView style={styles.container}>
      <TableRoom />
      <View
        ref={rootRef}
        style={styles.root}
        testID="route-GameTable"
        onLayout={() => {
          rootRef.current?.measureInWindow((x, y, w, h) => {
            if (w > 0) rootRectRef.current = { x, y, w, h };
          });
        }}>
        {/* Corner buttons: leave + discards top-left, settings + history top-right */}
        <View style={styles.cornerLeft} pointerEvents="box-none">
          <Pressable
            style={styles.cornerBtn}
            onPress={() => {
              soundManager.play('dialog');
              setShowLeaveConfirm(true);
            }}>
            <GameIcon name="leave" size={22} />
          </Pressable>
          <Pressable
            style={styles.cornerBtn}
            onPress={() => {
              soundManager.play('tap');
              setShowOpenHistory(v => !v);
            }}>
            <GameIcon name="discards" size={20} color="#E8B84A" />
          </Pressable>
        </View>
        <View style={styles.cornerRight} pointerEvents="box-none">
            <Pressable
              style={styles.cornerBtn}
              onPress={() => {
                soundManager.play('tap');
                setShowQuickSettings(true);
              }}>
              <GameIcon name="settings" size={22} />
            </Pressable>
            <Pressable
              style={styles.cornerBtn}
              onPress={() => {
                soundManager.play('tap');
                setShowDealHistory(true);
              }}>
              <GameIcon name="history" size={20} color="#E8B84A" />
            </Pressable>
        </View>

        {/* Top Sleek Pill Header */}
        <View style={styles.topPillBar} pointerEvents="box-none">
          <View style={styles.topBarInner}>
          <View style={styles.topLeftGroup}>

          <View style={styles.centerMeta}>
            <Text style={styles.matchHeader}>
              {poolCfg.label} • 👤 {localMatch?.maxPlayers ?? routeMaxPlayers} • ₹{activeFeePaise / 100} • 🏆 ₹{prizePoolInr} • Deal {localMatch?.dealNumber ?? 1}
            </Text>
          </View>
          </View>

          <View style={styles.topRight}>
            <Pressable
              style={styles.walletPill}
              onPress={() => navigation.navigate('Deposit')}>
              <Text style={styles.walletText}>{walletInr}</Text>
              <View style={styles.plusBadge}>
                <Text style={styles.plusBadgeText}>+</Text>
              </View>
            </Pressable>
          </View>
        </View>

        </View>

        {showDeclareChecks ? (
          <View style={styles.declareChecksCard}>
            <View style={styles.declareChecksTop}>
              <Text style={styles.declareChecksHeader}>Declare Checks</Text>
              <Pressable onPress={() => setShowDeclareChecks(false)}>
                <Text style={styles.declareChecksClose}>✕</Text>
              </Pressable>
            </View>
            <View style={styles.declareCheckRow}>
              <Text style={styles.declareCheckLabel}>Pure Sequence</Text>
              <Text style={evaluatedMelds.isPureSeq ? styles.meldTick : styles.meldCross}>
                {evaluatedMelds.isPureSeq ? '✓' : '✕'}
              </Text>
            </View>
            <View style={styles.declareCheckRow}>
              <Text style={styles.declareCheckLabel}>2nd Sequence</Text>
              <Text style={evaluatedMelds.isSequence ? styles.meldTick : styles.meldCross}>
                {evaluatedMelds.isSequence ? '✓' : '✕'}
              </Text>
            </View>
            <View style={styles.declareCheckRow}>
              <Text style={styles.declareCheckLabel}>Deadwood Pts</Text>
              <Text style={styles.declareCheckPts}>{evaluatedMelds.points}</Text>
            </View>
          </View>
        ) : null}

        {isOnlineTable && isBotDeclared && !localMatch?.onlineMustSubmit ? (
          <View style={styles.botDeclareBanner}>
            <Text style={styles.botDeclareText}>
              {localMatch?.declaringBotId === 'player'
                ? `Valid show! Waiting for others to group their cards (${botDeclareSeconds}s)`
                : `${localMatch?.opponents?.find(o => o.id === localMatch?.declaringBotId)?.name ?? 'Player'} declared. Waiting for results (${botDeclareSeconds}s)`}
            </Text>
          </View>
        ) : null}

        {isOnlineTable && isBotDeclared && localMatch?.onlineMustSubmit ? (
          <View style={styles.botDeclareBanner}>
            <Text style={styles.botDeclareText}>
              {localMatch?.onlineSubmitted
                ? `Cards submitted. Waiting for others (${botDeclareSeconds}s)`
                : `${localMatch?.opponents?.find(o => o.id === localMatch?.declaringBotId)?.name ?? 'Player'} declared! Group your cards and submit (${botDeclareSeconds}s)`}
            </Text>
            {!localMatch?.onlineSubmitted ? (
              <Pressable style={styles.declareNowBtn} onPress={submitOnlineGroups}>
                <Text style={styles.actionText}>Submit</Text>
              </Pressable>
            ) : null}
          </View>
        ) : null}

        {!isOnlineTable && isBotDeclared && !localMatch?.playerDropped ? (
          <View style={styles.botDeclareBanner}>
            <Text style={styles.botDeclareText}>
              {localMatch?.opponents?.find(o => o.id === localMatch.declaringBotId)?.name ?? 'RummyBot'} declared! Group your cards ({botDeclareSeconds}s)
            </Text>
            <Pressable style={styles.declareNowBtn} onPress={finalizeBotDeclaration}>
              <Text style={styles.actionText}>Declare Now</Text>
            </Pressable>
          </View>
        ) : null}

        {/* Table Play Area (#380000 backdrop + proportional 2.58:1 oval table) */}
        <View style={styles.felt}>
          <TableArt style={styles.tableOvalImg} />
          {/* Top Rim Seats via shared REA seat layout (re-seats automatically on elimination) */}
          {(() => {
            if (localMatch) {
              const { rest } = getTableSeatLayout(localMatch, {
                includeEliminated: false,
                playerLimit: poolCfg.limit,
              });
              return (
                <>
                <View style={styles.topSeatsRow6} pointerEvents="none" />
                <View style={styles.seatOverlay} pointerEvents="box-none">
                  {rest.map(seat => {
                    const isActiveBot = !isTossActive && seat.isActiveTurn && localMatch.phase === 'draw';
                    const tossCard = isTossActive ? localMatch.tossCards?.[seat.id] : undefined;
                    const isTossWinner =
                      showTossWinnerBadge && localMatch.tossWinnerId === seat.id;
                    return (
                      <AnimatedSeatSlot
                        key={seat.id}
                        tableId={currentTableId}
                        xPercent={seat.xPercent}
                        yPercent={seat.yPercent}
                        setRef={el => {
                          botSeatRefs.current[seat.id] = el;
                        }}
                        onMeasured={() => {
                          botSeatRefs.current[seat.id]?.measureInWindow((x, y, w, h) => {
                            if (w > 0) botRectsRef.current[seat.id] = { x, y, w, h };
                            if (w > 0 && seat.id === 'bot') botRectRef.current = { x, y, w, h };
                          });
                        }}>
                        {isTossWinner ? (
                          <View style={styles.tossWonBadge}>
                            <Text style={styles.tossWonText}>TOSS WON</Text>
                          </View>
                        ) : null}
                        <TurnTimerRing
                          secondsRemaining={isActiveBot ? turnSeconds : 24}
                          totalSeconds={24}
                          active={isActiveBot}
                          dropped={seat.dropped}
                          avatarName={seat.name}
                          isBot
                          namePill={
                            seat.dropped
                              ? `Drop • ${seat.name}`
                              : `${seat.gameScore} pts • ${seat.name}`
                          }
                        />
                        {tossCard ? (
                          <View style={styles.tossCardWrap}>
                            <PlayingCard
                              suit={tossCard.suit}
                              rank={tossCard.rank}
                              themeId={cardTheme}
                              width={36}
                              height={50}
                            />
                          </View>
                        ) : null}
                      </AnimatedSeatSlot>
                    );
                  })}
                </View>
                </>
              );
            }
            return <View style={styles.topSeatsRow6} pointerEvents="none" />;
          })()}

          <View style={[styles.centerDecks, pregame && styles.hiddenSeat]} pointerEvents={pregame ? 'none' : 'auto'}>
            {/* Positions are measured on the table: decks at 34%, Show slot at 66%. */}
            <View style={styles.deckGroup}>
            <View style={styles.closedWithWildWrap}>
              <View style={styles.wildTucked}>
                <PlayingCard
                  suit="hearts"
                  rank={wildRank}
                  isWildJoker
                  themeId={cardTheme}
                  width={38}
                  height={54}
                />
              </View>
              <View
                ref={closedDeckRef}
                style={styles.deckGlowWrap}
                onLayout={() => {
                  closedDeckRef.current?.measureInWindow((x, y, w, h) => {
                    if (w > 0) closedRectRef.current = { x, y, w, h };
                  });
                }}>
                <PlayingCard
                  suit="spades"
                  rank="A"
                  faceDown
                  themeId={cardTheme}
                  width={46}
                  height={64}
                  onPress={handleDrawClosed}
                />
              </View>
            </View>

            <View
              ref={openDeckRef}
              style={styles.openDeckSlotWrap}
              onLayout={() => {
                openDeckRef.current?.measureInWindow((x, y, w, h) => {
                  if (w > 0) openRectRef.current = { x, y, w, h };
                });
              }}>
              <Pressable
                style={styles.deckGlowWrap}
                onLongPress={() => setShowOpenHistory(true)}>
                {topOpenCard ? (
                  <PlayingCard
                    suit={topOpenCard.suit}
                    rank={topOpenCard.rank}
                    isWildJoker={isWildCard(topOpenCard, wildRank)}
                    themeId={cardTheme}
                    width={46}
                    height={64}
                    onPress={handleDrawOpen}
                  />
                ) : (
                  <View style={styles.emptySlot} />
                )}
              </Pressable>
            </View>

            </View>

            <View
              ref={showBoxRef}
              style={styles.showHereSlotWrap}
              onLayout={() => {
                showBoxRef.current?.measureInWindow((x, y, w, h) => {
                  if (w > 0) showRectRef.current = { x, y, w, h };
                });
              }}>
              <Pressable
                style={[styles.showTarget, isHoveringShow && styles.showTargetHover]}
                onPress={() => {
                  // REA module_1664 "Finish Here" tap.
                  if (!localMatch || localMatch.phase === 'ended' || localMatch.playerDropped) return;
                  if (isPlayerTurn && !isTossActive && !isDealing) {
                    if (localMatch.phase !== 'draw') {
                      if (selectedIds.length === 1) {
                        soundManager.play('dialog');
                        setShowDeclareConfirm(true);
                      } else {
                        showHint('Please choose a card to finish');
                      }
                    } else {
                      showHint('Please pick a card first');
                    }
                  } else {
                    showHint('Please wait for your turn to pick a card');
                  }
                }}>
                <Text style={styles.showTargetText}>SHOW{'\n'}HERE</Text>
              </Pressable>
            </View>
          </View>

          {/* Player Hand Fan INSIDE Green Felt (Exact APK 2-4-6-8 zIndex, melds & shift animation) */}
          <Animated.View
            ref={handAreaRef}
            style={[
              styles.handArea,
              (pregame || playerOut) && styles.hiddenSeat,
              {
                opacity: dealAnim.interpolate({
                  inputRange: [0, 0.15, 1],
                  outputRange: [0, 1, 1],
                }),
                transform: [
                  {
                    translateY: dealAnim.interpolate({
                      inputRange: [0, 1],
                      outputRange: [-72, 0],
                    }),
                  },
                  {
                    scale: dealAnim.interpolate({
                      inputRange: [0, 1],
                      outputRange: [0.7, 1],
                    }),
                  },
                ],
              },
            ]}
            onLayout={e => {
              const w = e.nativeEvent.layout.width;
              if (w > 0 && Math.abs(w - handAreaWidth) > 2) {
                setHandAreaWidth(w);
              }
              handAreaRef.current?.measureInWindow((x, y, mw, mh) => {
                if (mw > 0) handAreaRectRef.current = { x, y, w: mw, h: mh };
              });
            }}>
            {handLayouts.list.map(layout => {
              if (
                (flyingDiscard?.tableId === currentTableId &&
                  flyingDiscard.card.id === layout.id) ||
                landedCardId === layout.id
              ) {
                return null;
              }
              const isCardDragging = draggingId === layout.id;
              return (
                <DraggableHandCard
                  key={layout.id}
                  card={layout.card}
                  baseX={layout.x}
                  isWild={isWildCard(layout.card, wildRank)}
                  selected={selectedIds.includes(layout.id)}
                  isDragging={isCardDragging}
                  shiftX={isCardDragging ? 0 : (shiftMap[layout.id] ?? 0)}
                  zIndex={isCardDragging ? dragZIndex : layout.zIndex}
                  themeId={cardTheme}
                  onTap={() => toggleSelect(layout.id)}
                  onDragStart={handleDragStart}
                  onDragMove={handleDragMove}
                  onDragEnd={handleDragEnd}
                />
              );
            })}
          </Animated.View>

          {/* Bottom Rim Seat (You Centered at 50%) + Drop Pill */}
          <View style={styles.bottomSeatRow}>
            <View style={{ alignItems: 'center' }}>
              {isTossActive && localMatch?.tossCards?.player ? (
                <View style={styles.tossCardWrap}>
                  <PlayingCard
                    suit={localMatch.tossCards.player.suit}
                    rank={localMatch.tossCards.player.rank}
                    themeId={cardTheme}
                    width={36}
                    height={50}
                  />
                </View>
              ) : null}
              {showTossWinnerBadge && localMatch?.tossWinnerId === 'player' ? (
                <View style={styles.tossWonBadge}>
                  <Text style={styles.tossWonText}>TOSS WON</Text>
                </View>
              ) : null}
              <TurnTimerRing
                secondsRemaining={!isTossActive && isPlayerTurn ? turnSeconds : 24}
                totalSeconds={isExtraTime ? 45 : 24}
                isExtraTime={!isTossActive && isPlayerTurn && isExtraTime}
                active={!isTossActive && isPlayerTurn}
                avatarName="You"
                isSelf
                namePill={playerOut ? `${localMatch?.playerGameScore ?? 0} pts • Dropped` : `${localMatch?.playerGameScore ?? 0} pts • You`}
              />
            </View>
            {!pregame && localMatch && !playerOut && isPlayerTurn && localMatch.phase === 'draw' && !isTossActive && !isDealing ? (
              <Pressable
                style={styles.dropPillBtn}
                onPress={() => {
                  soundManager.play('dialog');
                  setShowDropConfirm(true);
                }}>
                <Text style={styles.dropPillText}>Drop</Text>
              </Pressable>
            ) : null}
          </View>
          {!pregame && playerOut ? (
            <View style={styles.tableNotice} pointerEvents="none">
              <Text style={styles.tableNoticeTitle}>You are out of this deal</Text>
              <Text style={styles.tableNoticeSub}>
                +{localMatch?.playerDropPoints ?? 0} pts. The others are still playing.
              </Text>
            </View>
          ) : null}
          {!pregame && !isOnlineTable && localMatch?.phase === 'ended' && nextDealLeft > 0 ? (
            <View style={styles.tableNotice} pointerEvents="box-none">
              <Text style={styles.tableNoticeTitle}>Next deal starts in</Text>
              <Text style={styles.tableNoticeCount}>{nextDealLeft}</Text>
              <Pressable
                style={styles.tableNoticeBtn}
                onPress={() =>
                  navigation.navigate('Scoreboard', {
                    tableId: currentTableId,
                    dealNumber: localMatch.dealNumber,
                  })
                }>
                <Text style={styles.tableNoticeBtnText}>Scoreboard</Text>
              </Pressable>
            </View>
          ) : null}
          {pregame ? (
            <WaitingRoomLayer
              tableId={currentTableId}
              mode={routeMode}
              maxPlayers={routeMaxPlayers}
              entryFeePaise={routeFee}
              inviteCode={routeInviteCode}
              isOnline={routeIsOnline}
              onStart={handlePregameDone}
            />
          ) : null}
        </View>

        {/* Floating Bottom-Left: Joined Tables (up to 3) + Green "+ Game" Pill */}
        <View style={styles.floatingBottomLeft}>
          {tableEntries.map(([tid, tMatch]) => {
            const isActive = tid === currentTableId;
            const tEnded = isTableEnded(tMatch);
            return (
              <Pressable
                key={tid}
                onPress={() => {
                  closeAllModals();
                  setActiveTableId(tid);
                  if (tEnded) {
                    navigation.navigate('Scoreboard', {
                      tableId: tid,
                      dealNumber: tMatch.dealNumber,
                    });
                  }
                }}>
                <MiniTableBubble
                  tableId={tid}
                  match={tMatch}
                  isSelected={isActive}
                  variant="mini"
                />
              </Pressable>
            );
          })}

          <Pressable style={styles.addGamePill} onPress={handleAddGame}>
            <Text style={styles.addGamePillText}>+ Game</Text>
          </Pressable>
        </View>

        {hint ? (
          <View style={styles.hintWrap} pointerEvents="none">
            <View style={styles.hintBox}>
              <Text style={styles.hintIcon}>i</Text>
              <Text style={styles.hintText}>{hint}</Text>
            </View>
          </View>
        ) : null}

        {/* Floating Bottom-Right Contextual Action Buttons */}
        <View style={styles.floatingBottomRight}>
          {selectedIds.length >= 2 ? (
            <Pressable style={styles.groupPillBtn} onPress={handleGroup}>
              <GameIcon name="group" size={16} color="#111827" />
              <Text style={styles.darkActionText}>Group</Text>
            </Pressable>
          ) : null}
          {isPostDraw && selectedIds.length === 1 ? (
            <>
              <Pressable
                style={styles.showPillBtn}
                onPress={() => {
                  soundManager.play('dialog');
                  setShowDeclareConfirm(true);
                }}>
                <GameIcon name="show" size={16} />
                <Text style={styles.actionText}>Show</Text>
              </Pressable>
              <Pressable
                style={styles.groupPillBtn}
                onPress={() => {
                  if (flyingDiscard?.tableId === currentTableId || isSubmittingRef.current) return;
                  const id = selectedIds[0];
                  soundManager.playWithHaptic('discard_card', 20);
                  animateButtonFlyToTarget(id, openRectRef.current, () => {
                    discardCardById(id, true);
                  });
                }}>
<GameIcon name="discard" size={16} color="#111827" />
                <Text style={styles.darkActionText}>Discard</Text>
              </Pressable>
            </>
          ) : null}
          {!isOnlineTable && isBotDeclared && !localMatch?.playerDropped ? (
            <Pressable style={styles.showPillBtn} onPress={finalizeBotDeclaration}>
              <GameIcon name="show" size={16} />
              <Text style={styles.actionText}>Declare Now</Text>
            </Pressable>
          ) : null}
        </View>

        {/* Flying Discard Overlay (module_1716.js Animated.parallel to Open Deck) */}
        {flyingDiscard?.tableId === currentTableId ? (
          <Animated.View
            pointerEvents="none"
            style={[
              styles.flyOverlay,
              {
                transform: [
                  { translateX: flyPos.x },
                  { translateY: flyPos.y },
                  { scale: flyScale },
                ],
              },
            ]}>
            <PlayingCard
              suit={flyingDiscard.card.suit}
              rank={flyingDiscard.card.rank}
              isWildJoker={isWildCard(flyingDiscard.card, wildRank)}
              themeId={cardTheme}
              width={HAND_CARD_W}
              height={HAND_CARD_H}
              faceDown={flyingDiscard.card.id.startsWith('pick-')}
            />
          </Animated.View>
        ) : null}

        {/* REA Discarded Cards Floating Panel (module_2625.js + module_2626.js) */}
        {showOpenHistory ? (
          <View style={styles.discardedPanel}>
            <View style={styles.discardedHeader}>
              <Text style={styles.discardedTitle}>Discarded Cards</Text>
              <Pressable
                style={styles.discardedCloseBtn}
                onPress={() => setShowOpenHistory(false)}>
                <Text style={styles.discardedCloseText}>✕</Text>
              </Pressable>
            </View>
            <ScrollView
              style={styles.discardedScroll}
              contentContainerStyle={styles.discardedGrid}
              showsVerticalScrollIndicator={false}>
              {openDeck.map((c, idx) => {
                const isTopOpen = idx === openDeck.length - 1;
                return (
                  <View key={`${c.id}_${idx}`} style={styles.discardedCardSlot}>
                    <PlayingCard
                      suit={c.suit}
                      rank={c.rank}
                      isWildJoker={isWildCard(c, wildRank)}
                      themeId={cardTheme}
                      width={34}
                      height={46}
                      borderRadius={3}
                    />
                    {isTopOpen ? (
                      <View style={styles.discardedOpenBadge}>
                        <Text style={styles.discardedOpenBadgeText}>OPEN</Text>
                      </View>
                    ) : null}
                  </View>
                );
              })}
            </ScrollView>
          </View>
        ) : null}

        {/* Previous Deals Scorecard History Modal (REA Right-Side Drawer) */}
        <DealHistoryModal
          visible={showDealHistory}
          history={history}
          wildRank={wildRank}
          cardTheme={cardTheme}
          tableLabel={poolCfg.label}
          entryInr={activeFeePaise / 100}
          tableId={currentTableId}
          onClose={() => setShowDealHistory(false)}
        />

        {/* Drop Confirmation Modal */}
        <Modal visible={showDropConfirm} transparent animationType="fade">
          <View style={styles.modalOverlay}>
            <View style={styles.maroonModalCard}>
              <Text style={styles.modalTitle}>
                Are you sure you want to drop from this deal?
              </Text>
              <View style={styles.modalBtnRow}>
                <Pressable
                  style={styles.outlineOrangeBtn}
                  onPress={() => setShowDropConfirm(false)}>
                  <Text style={styles.outlineOrangeText}>No</Text>
                </Pressable>
                <Pressable
                  style={styles.filledOrangeBtn}
                  onPress={() => handleConfirmDrop(false)}>
                  <Text style={styles.darkActionText}>Yes</Text>
                </Pressable>
              </View>
            </View>
          </View>
        </Modal>

        {/* Show / Declare Confirmation Modal */}
        <Modal visible={showDeclareConfirm} transparent animationType="fade">
          <View style={styles.modalOverlay}>
            <View style={styles.maroonModalCard}>
              <Pressable
                style={styles.modalCloseX}
                onPress={() => setShowDeclareConfirm(false)}>
                <Text style={styles.modalCloseXText}>✕</Text>
              </Pressable>
              <Text style={styles.modalTitle}>Are you sure you want to declare?</Text>
              <View style={styles.modalBtnRow}>
                <Pressable
                  style={styles.outlineOrangeBtn}
                  onPress={() => setShowDeclareConfirm(false)}>
                  <Text style={styles.outlineOrangeText}>No</Text>
                </Pressable>
                <Pressable
                  style={styles.filledOrangeBtn}
                  onPress={() => {
                    if (isSubmittingRef.current || flyingDiscard) return;
                    if (hand.length === 14 && selectedIds.length === 1) {
                      setShowDeclareConfirm(false);
                      animateButtonFlyToTarget(
                        selectedIds[0],
                        showRectRef.current,
                        handleConfirmDeclare,
                      );
                    } else {
                      handleConfirmDeclare();
                    }
                  }}>
                  <Text style={styles.darkActionText}>Yes</Text>
                </Pressable>
              </View>
            </View>
          </View>
        </Modal>

        {/* In-Game Quick Settings Modal (module_2709.js) */}
        <GameSettingsDrawer
          visible={showQuickSettings}
          soundEnabled={soundEnabled}
          vibrationEnabled={vibrationEnabled}
          dropAfterMoves={dropAfterMoves}
          onToggleSound={() => setSoundEnabled(!soundEnabled)}
          onToggleVibration={() => {
            const next = !vibrationEnabled;
            setVibrationEnabled(next);
            if (next) soundManager.haptic(25);
          }}
          onCycleDropAfter={() => {
            soundManager.play('hand_action');
            setDropAfterMoves(dropAfterMoves === 3 ? 1 : ((dropAfterMoves + 1) as 1 | 2 | 3));
          }}
          onClose={() => setShowQuickSettings(false)}
        />
        {/* Leave Table Confirmation Modal (REA Leave Flow) */}
        <Modal visible={showLeaveConfirm} transparent animationType="fade">
          <View style={styles.modalOverlay}>
            <View style={styles.maroonModalCard}>
              <Text style={styles.modalTitle}>Leave this table?</Text>
              <Text style={styles.modalBody}>
                Leaving mid-deal will end this table from your active games.
              </Text>
              <View style={styles.modalBtnRow}>
                <Pressable
                  style={styles.outlineOrangeBtn}
                  onPress={() => setShowLeaveConfirm(false)}>
                  <Text style={styles.outlineOrangeText}>Stay</Text>
                </Pressable>
                <Pressable
                  style={styles.filledOrangeBtn}
                  onPress={() => {
                    setShowLeaveConfirm(false);
                    handleLeaveTable();
                  }}>
                  <Text style={styles.darkActionText}>Leave Table</Text>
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
  container: { flex: 1, backgroundColor: '#070E22' },
  root: { flex: 1, backgroundColor: 'transparent', paddingHorizontal: 10, paddingTop: 4 },
  // Corner header: leave + match info top-left, wallet + settings top-right,
  // so the table and its top seats can use the full screen height.
  // Centred single-line header; top seats sit below it.
  topPillBar: {
    position: 'absolute',
    top: 4,
    left: 0,
    right: 0,
    alignItems: 'center',
    zIndex: 30,
  },
  topBarInner: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: 10,
    backgroundColor: 'rgba(16,27,56,0.94)',
    borderRadius: 22,
    borderWidth: 1,
    borderColor: 'rgba(184,146,58,0.6)',
    paddingHorizontal: 6,
    paddingVertical: 4,
  },
  topLeftGroup: { flexDirection: 'row', alignItems: 'center', gap: 6, paddingLeft: 8 },
  cornerLeft: { position: 'absolute', top: 8, left: 12, gap: 10, zIndex: 31 },
  cornerRight: { position: 'absolute', top: 8, right: 12, gap: 10, zIndex: 31 },
  cornerBtn: {
    width: 40,
    height: 40,
    borderRadius: 20,
    alignItems: 'center',
    justifyContent: 'center',
    backgroundColor: 'rgba(16,27,56,0.94)',
    borderWidth: 1,
    borderColor: 'rgba(184,146,58,0.6)',
  },
  exitBtn: { padding: 5 },
  exitText: { color: '#E2E8F0', fontFamily: FONTS.bold, fontSize: 13 },
  centerMeta: { alignItems: 'center' },
  matchHeader: { color: '#FFFFFF', fontFamily: FONTS.bold, fontSize: 12 },
  dealPill: { color: '#94A3B8', fontFamily: FONTS.medium, fontSize: 9 },
  topRight: { flexDirection: 'row', alignItems: 'center', gap: 6 },
  walletPill: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: 6,
    backgroundColor: '#1A1E26',
    borderRadius: 14,
    paddingLeft: 10,
    paddingRight: 3,
    paddingVertical: 2,
    borderWidth: 1,
    borderColor: 'rgba(255,255,255,0.14)',
  },
  walletText: { color: '#FFFFFF', fontFamily: FONTS.bold, fontSize: 11 },
  plusBadge: {
    width: 18,
    height: 18,
    borderRadius: 9,
    backgroundColor: '#FFFFFF',
    alignItems: 'center',
    justifyContent: 'center',
  },
  plusBadgeText: { color: '#111827', fontFamily: FONTS.bold, fontSize: 12, lineHeight: 14 },
  menuBtn: { padding: 5 },
  menuText: { color: '#FFFFFF', fontSize: 16, fontWeight: '700' },
  subRow: {
    position: 'absolute',
    top: 6,
    left: 10,
    right: 10,
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'center',
    zIndex: 8,
  },
  subIconBtn: {
    width: 38,
    height: 38,
    borderRadius: 19,
    backgroundColor: '#14171D',
    borderWidth: 1,
    borderColor: 'rgba(212,160,36,0.55)',
    alignItems: 'center',
    justifyContent: 'center',
  },
  subIconImg: { width: 22, height: 22 },
  topRightSubRow: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: 8,
  },
  checksPillBtn: {
    backgroundColor: 'rgba(14,17,22,0.88)',
    borderWidth: 1,
    borderColor: 'rgba(212,160,36,0.65)',
    borderRadius: 14,
    paddingHorizontal: 10,
    paddingVertical: 5,
  },
  checksPillText: {
    color: '#FDE68A',
    fontFamily: FONTS.semiBold,
    fontSize: 10,
  },
  declareChecksTop: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'space-between',
    marginBottom: 4,
  },
  declareChecksClose: {
    color: '#CBD5E1',
    fontFamily: FONTS.bold,
    fontSize: 12,
    paddingLeft: 8,
  },
  declareChecksBtn: {
    backgroundColor: '#14171D',
    borderWidth: 1,
    borderColor: 'rgba(212,160,36,0.45)',
    borderRadius: 12,
    paddingHorizontal: 8,
    paddingVertical: 4,
  },
  declareChecksBtnText: { color: '#FDE68A', fontFamily: FONTS.bold, fontSize: 10 },
  declareChecksCard: {
    position: 'absolute',
    right: 16,
    top: 76,
    zIndex: 30,
    backgroundColor: '#131F3F',
    borderWidth: 1,
    borderColor: 'rgba(255,255,255,0.2)',
    borderRadius: 10,
    padding: 10,
    width: 155,
    gap: 6,
  },
  declareChecksHeader: { color: '#E8B84A', fontFamily: FONTS.bold, fontSize: 11 },
  declareCheckRow: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'center',
  },
  declareCheckLabel: { color: '#FFFFFF', fontFamily: FONTS.medium, fontSize: 10 },
  declareCheckPts: { color: '#E8B84A', fontFamily: FONTS.bold, fontSize: 10 },
  discardedPanel: {
    position: 'absolute',
    top: 48,
    left: 10,
    width: 196,
    maxHeight: 186,
    backgroundColor: '#1C2B57',
    borderRadius: 10,
    paddingBottom: 10,
    zIndex: 950,
    elevation: 18,
    overflow: 'hidden',
    borderWidth: 1,
    borderColor: 'rgba(255,255,255,0.16)',
  },
  discardedHeader: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'space-between',
    paddingHorizontal: 12,
    paddingTop: 10,
    paddingBottom: 8,
  },
  discardedTitle: {
    color: '#FFFFFF',
    fontFamily: FONTS.bold,
    fontSize: 12,
  },
  discardedCloseBtn: {
    width: 22,
    height: 22,
    alignItems: 'center',
    justifyContent: 'center',
  },
  discardedCloseText: {
    color: '#FFFFFF',
    fontFamily: FONTS.bold,
    fontSize: 13,
  },
  discardedScroll: {
    maxHeight: 138,
  },
  discardedGrid: {
    flexDirection: 'row',
    flexWrap: 'wrap',
    paddingHorizontal: 10,
    gap: 8,
  },
  discardedCardSlot: {
    position: 'relative',
    alignItems: 'center',
  },
  discardedOpenBadge: {
    position: 'absolute',
    bottom: 2,
    backgroundColor: '#F59E0B',
    borderRadius: 3,
    paddingHorizontal: 4,
    paddingVertical: 1,
  },
  discardedOpenBadgeText: {
    color: '#111827',
    fontFamily: FONTS.bold,
    fontSize: 7,
  },
  botDeclareBanner: {
    position: 'absolute',
    top: 46,
    alignSelf: 'center',
    zIndex: 20,
    flexDirection: 'row',
    alignItems: 'center',
    gap: 10,
    backgroundColor: '#1F1608',
    borderWidth: 1,
    borderColor: '#E8B84A',
    borderRadius: 16,
    paddingHorizontal: 12,
    paddingVertical: 5,
  },
  botDeclareText: { color: '#FDE68A', fontFamily: FONTS.bold, fontSize: 11 },
  declareNowBtn: {
    backgroundColor: '#22C55E',
    paddingHorizontal: 10,
    paddingVertical: 4,
    borderRadius: 12,
  },
  felt: {
    flex: 1,
    backgroundColor: 'transparent',
    alignItems: 'center',
    justifyContent: 'space-between',
    paddingTop: 4,
    paddingBottom: 10,
    position: 'relative',
  },
  tableOvalImg: TABLE_RECT,
  seatOverlay: { position: 'absolute', zIndex: 6, ...TABLE_RECT },
  topSeat: { marginTop: -4 },
  topSeatsRow6: { width: '100%', height: 110 },
  tossWonBadge: {
    backgroundColor: '#E8B84A',
    borderRadius: 6,
    paddingHorizontal: 6,
    paddingVertical: 1,
    marginBottom: 2,
    zIndex: 12,
  },
  tossWonText: {
    color: '#111827',
    fontFamily: FONTS.bold,
    fontSize: 8,
    letterSpacing: 0.4,
  },
  tossCardWrap: {
    marginTop: 3,
  },
  // Seat centred on its point on the table edge (avatar ring is 54px).
  absTopSeat: {
    position: 'absolute',
    marginLeft: -56,
    marginTop: -27,
    width: 112,
    alignItems: 'center',
  },
  absTopSeatCenter: { left: '50%' },
  absTopSeatDim: {
    position: 'absolute',
    top: 4,
    marginLeft: -22,
    width: 44,
    alignItems: 'center',
    opacity: 0.45,
  },
  emptySeatAvatar: {
    width: 32,
    height: 32,
    borderRadius: 16,
    borderWidth: 1,
    borderColor: 'rgba(255,255,255,0.35)',
  },
  emptySeatLabel: {
    color: '#CBD5E1',
    fontFamily: FONTS.medium,
    fontSize: 8,
    marginTop: 2,
  },
  turnNotePill: {
    backgroundColor: 'rgba(0,0,0,0.48)',
    paddingHorizontal: 10,
    paddingVertical: 2,
    borderRadius: 10,
  },
  turnNoteText: { color: '#FDE68A', fontFamily: FONTS.medium, fontSize: 9 },
  centerDecks: {
    width: '82%',
    alignSelf: 'center',
    height: 68,
  },
  deckGroup: {
    position: 'absolute',
    left: '34%',
    marginLeft: -50,
    top: 2,
    flexDirection: 'row',
    alignItems: 'center',
  },
  openDeckSlotWrap: {
    marginLeft: 8,
  },
  // Show slot sits at the right edge of the felt, as far from the open deck as possible.
  showHereSlotWrap: {
    position: 'absolute',
    left: '66%',
    marginLeft: -25,
    top: 2,
  },
  closedWithWildWrap: { flexDirection: 'row', alignItems: 'center' },
  wildTucked: {
    position: 'absolute',
    left: -24,
    top: 4,
    transform: [{ rotate: '-90deg' }],
  },
  deckGlowWrap: { alignItems: 'center', justifyContent: 'center' },
  deckGlow: {
    position: 'absolute',
    width: 56,
    height: 74,
    borderRadius: 8,
    borderWidth: 2,
    borderColor: '#E8B84A',
    backgroundColor: 'rgba(232,184,74,0.18)',
  },
  emptySlot: {
    width: 46,
    height: 64,
    borderRadius: 6,
    borderWidth: 1,
    borderColor: 'rgba(255,255,255,0.25)',
  },
  showTarget: {
    width: 50,
    height: 64,
    borderRadius: 6,
    borderWidth: 1.5,
    borderStyle: 'dashed',
    borderColor: 'rgba(255,224,138,0.85)',
    alignItems: 'center',
    justifyContent: 'center',
    backgroundColor: 'rgba(10,20,50,0.35)',
  },
  showTargetHover: {
    borderColor: '#4ADE80',
    backgroundColor: 'rgba(34,197,94,0.28)',
  },
  showTargetText: {
    color: '#FFE08A',
    fontFamily: FONTS.bold,
    fontSize: 10,
    textAlign: 'center',
  },
  handArea: {
    width: '80%',
    alignSelf: 'center',
    height: HAND_CARD_H + 18,
    position: 'relative',
    zIndex: 10,
  },
  meldLabelBox: {
    position: 'absolute',
    top: 0,
    width: HAND_MELD_W,
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'center',
    gap: 2,
  },
  meldTick: { color: '#4ADE80', fontFamily: FONTS.bold, fontSize: 9 },
  meldCross: { color: '#EF4444', fontFamily: FONTS.bold, fontSize: 9 },
  meldLabelText: { color: '#FFFFFF', fontFamily: FONTS.semiBold, fontSize: 9 },
  absHandCard: {
    position: 'absolute',
    left: 0,
    top: 14,
  },
  draggingCard: { zIndex: 999, elevation: 30 },
  flyOverlay: {
    position: 'absolute',
    left: 0,
    top: 0,
    zIndex: 1000,
    elevation: 20,
  },
  hiddenSeat: { opacity: 0 },
  bottomSeatRow: {
    zIndex: 22,
    width: '100%',
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'center',
    position: 'relative',
  },
  hintWrap: {
    position: 'absolute',
    top: 52,
    left: 0,
    right: 0,
    alignItems: 'center',
    zIndex: 60,
    elevation: 60,
  },
  hintBox: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: 8,
    backgroundColor: 'rgba(10,20,48,0.94)',
    borderColor: '#B8923A',
    borderWidth: 1,
    borderRadius: 18,
    paddingHorizontal: 14,
    paddingVertical: 7,
  },
  hintIcon: {
    color: '#0A1430',
    backgroundColor: '#F5D27A',
    width: 18,
    height: 18,
    borderRadius: 9,
    textAlign: 'center',
    fontFamily: FONTS.bold,
    fontSize: 12,
    overflow: 'hidden',
  },
  hintText: { color: '#FFFFFF', fontFamily: FONTS.semiBold, fontSize: 13 },
  tableNotice: {
    position: 'absolute',
    top: 70,
    bottom: 53,
    left: '9%',
    right: '9%',
    alignItems: 'center',
    justifyContent: 'center',
    zIndex: 18,
  },
  tableNoticeTitle: {
    color: '#F5D27A',
    fontFamily: FONTS.bold,
    fontSize: 16,
    backgroundColor: 'rgba(8,16,44,0.85)',
    paddingHorizontal: 16,
    paddingVertical: 6,
    borderRadius: 10,
    overflow: 'hidden',
  },
  tableNoticeSub: { color: '#E5E7EB', fontFamily: FONTS.medium, fontSize: 13, marginTop: 6 },
  tableNoticeCount: { color: '#FFFFFF', fontFamily: FONTS.bold, fontSize: 44, marginTop: 4 },
  tableNoticeBtn: {
    marginTop: 8,
    borderWidth: 1.5,
    borderColor: '#B8923A',
    backgroundColor: '#0A1430',
    paddingHorizontal: 18,
    paddingVertical: 7,
    borderRadius: 18,
  },
  tableNoticeBtnText: { color: '#F5D27A', fontFamily: FONTS.bold, fontSize: 13 },
  dropPillBtn: {
    position: 'absolute',
    left: '59%',
    bottom: -6,
    borderWidth: 1.5,
    borderColor: '#FFFFFF',
    backgroundColor: 'rgba(14,17,22,0.85)',
    paddingHorizontal: 14,
    paddingVertical: 6,
    borderRadius: 16,
  },
  dropPillText: { color: '#FFFFFF', fontFamily: FONTS.bold, fontSize: 11 },
  floatingBottomLeft: {
    position: 'absolute',
    left: 8,
    bottom: 2,
    flexDirection: 'row',
    alignItems: 'flex-end',
    gap: 8,
    zIndex: 15,
  },
  floatingBottomRight: {
    position: 'absolute',
    right: 14,
    bottom: 18,
    flexDirection: 'row',
    alignItems: 'center',
    gap: 8,
    // Above bottomSeatRow (22) and the hand: that full-width row otherwise
    // covers these buttons and swallows every tap (drag still worked).
    zIndex: 40,
    elevation: 40,
  },
  addGamePill: {
    backgroundColor: '#2EC27E',
    paddingHorizontal: 12,
    paddingVertical: 6,
    borderRadius: 16,
    marginBottom: 8,
  },
  addGamePillText: { color: '#FFFFFF', fontFamily: FONTS.bold, fontSize: 11 },
  miniTableWrap: { alignItems: 'center', gap: 2 },
  miniOval: {
    width: 64,
    height: 26,
    borderRadius: 13,
    backgroundColor: '#101B38',
    borderWidth: 1.5,
    borderColor: 'rgba(255,255,255,0.25)',
    alignItems: 'center',
    justifyContent: 'center',
  },
  miniOvalActive: {
    borderColor: '#4ADE80',
  },
  miniDotsRow: {
    flexDirection: 'row',
    flexWrap: 'wrap',
    justifyContent: 'center',
    alignItems: 'center',
    gap: 5,
    paddingHorizontal: 6,
  },
  miniDot: { width: 5, height: 5, borderRadius: 2.5, backgroundColor: '#CBD5E1' },
  miniDotPlaying: { backgroundColor: '#4ADE80' },
  miniDotDropped: { backgroundColor: '#EF4444' },
  miniDotActive: { backgroundColor: '#E8B84A' },
  miniSubLabel: { color: '#CBD5E1', fontFamily: FONTS.medium, fontSize: 8 },
  groupPillBtn: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: 6,
    backgroundColor: '#FFE84C',
    paddingHorizontal: 18,
    paddingVertical: 9,
    borderRadius: 20,
  },
  showPillBtn: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: 6,
    backgroundColor: '#2EC27E',
    paddingHorizontal: 18,
    paddingVertical: 9,
    borderRadius: 20,
  },
  actionBtnIcon: { width: 16, height: 16 },
  actionText: { color: '#FFFFFF', fontFamily: FONTS.bold, fontSize: 13 },
  darkActionText: { color: '#111827', fontFamily: FONTS.bold, fontSize: 13 },
  modalOverlay: {
    flex: 1,
    backgroundColor: 'rgba(0,0,0,0.72)',
    alignItems: 'center',
    justifyContent: 'center',
  },
  modalCard: {
    backgroundColor: '#0F1C40',
    borderRadius: 16,
    padding: 18,
    width: 380,
    alignItems: 'center',
    gap: 12,
    borderWidth: 1.5,
    borderColor: '#B8923A',
  },
  maroonModalCard: {
    backgroundColor: '#0F1C40',
    borderRadius: 16,
    padding: 18,
    width: 380,
    alignItems: 'center',
    gap: 12,
    borderWidth: 1.5,
    borderColor: '#B8923A',
  },
  modalCloseX: { position: 'absolute', right: 12, top: 10, padding: 4 },
  modalCloseXText: { color: '#CBD5E1', fontSize: 14, fontWeight: '700' },
  modalTitle: { color: '#FFFFFF', fontFamily: FONTS.bold, fontSize: 15, textAlign: 'center' },
  modalBody: { color: '#CBD5E1', fontFamily: FONTS.regular, fontSize: 12, textAlign: 'center' },
  modalBtnRow: { flexDirection: 'row', gap: 12 },
  outlineOrangeBtn: {
    borderWidth: 1.5,
    borderColor: '#E8B84A',
    paddingHorizontal: 26,
    paddingVertical: 8,
    borderRadius: 16,
  },
  outlineOrangeText: { color: '#E8B84A', fontFamily: FONTS.bold, fontSize: 12 },
  filledOrangeBtn: {
    backgroundColor: '#E8B84A',
    paddingHorizontal: 26,
    paddingVertical: 8,
    borderRadius: 16,
  },
  historyGrid: { flexDirection: 'row', flexWrap: 'wrap', gap: 6, justifyContent: 'center' },
  histScroll: { width: '100%', maxHeight: 140 },
  histRow: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    paddingVertical: 6,
    borderBottomWidth: 1,
    borderBottomColor: 'rgba(255,255,255,0.08)',
  },
  histDeal: { color: '#FDE68A', fontFamily: FONTS.bold, fontSize: 12 },
  histPts: { color: '#FFFFFF', fontFamily: FONTS.medium, fontSize: 12 },
  settingToggle: {
    backgroundColor: 'rgba(255,255,255,0.1)',
    paddingHorizontal: 16,
    paddingVertical: 8,
    borderRadius: 8,
  },
  settingLabel: { color: '#FFFFFF', fontFamily: FONTS.bold, fontSize: 12 },
  themeRow: { flexDirection: 'row', gap: 8, flexWrap: 'wrap', justifyContent: 'center' },
  themeBtn: {
    backgroundColor: 'rgba(255,255,255,0.08)',
    paddingHorizontal: 10,
    paddingVertical: 6,
    borderRadius: 6,
    borderWidth: 1.5,
    borderColor: 'transparent',
  },
  themeBtnActive: { borderColor: COLORS.ctaGoldBright },
  themeBtnText: { color: '#FFFFFF', fontFamily: FONTS.bold, fontSize: 11 },
});
