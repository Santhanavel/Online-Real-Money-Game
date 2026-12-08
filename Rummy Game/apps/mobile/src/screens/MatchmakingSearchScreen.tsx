import React, { useEffect, useRef, useState } from 'react';
import { Animated, Easing, Pressable, StyleSheet, Text, View } from 'react-native';
import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import { GameIcon } from '../components/art/GameIcon';
import { showDialog } from '../components/ui/AppDialog';
import { Screen, UI } from '../components/ui/Premium';
import type { MainStackParamList } from '../navigation/types';
import { onlineMultiplayerClient } from '../services/onlineMultiplayerClient';
import { openOnlineTable } from '../services/onlineEntry';
import { inrOf, POOL_LABEL, socialApi, type QueueStatus } from '../services/socialApi';
import { refreshWallet } from '../services/walletSync';
import { useAppStore } from '../store/useAppStore';
import { FONTS } from '../theme/tokens';

type Props = NativeStackScreenProps<MainStackParamList, 'MatchmakingSearch'>;

export function MatchmakingSearchScreen({ navigation, route }: Props) {
  const { mode, maxPlayers, entryFeePaise } = route.params;
  const token = useAppStore(s => s.token) ?? '';
  const [status, setStatus] = useState<QueueStatus | null>(null);
  const [found, setFound] = useState<{ tableId: string; players: number } | null>(null);
  const [elapsed, setElapsed] = useState(0);
  const committedRef = useRef(false);
  const spin = useRef(new Animated.Value(0)).current;
  const pulse = useRef(new Animated.Value(0)).current;

  useEffect(() => {
    const a = Animated.loop(
      Animated.timing(spin, { toValue: 1, duration: 1800, easing: Easing.linear, useNativeDriver: true }),
    );
    const p = Animated.loop(
      Animated.sequence([
        Animated.timing(pulse, { toValue: 1, duration: 900, useNativeDriver: true }),
        Animated.timing(pulse, { toValue: 0, duration: 900, useNativeDriver: true }),
      ]),
    );
    a.start();
    p.start();
    return () => {
      a.stop();
      p.stop();
    };
  }, [pulse, spin]);

  useEffect(() => {
    let alive = true;
    onlineMultiplayerClient.connect(token);
    const unsub = onlineMultiplayerClient.onMessage(msg => {
      if (msg?.type === 'matchmaking:status') setStatus(msg.payload);
      if (msg?.type === 'match:found') {
        committedRef.current = true;
        setFound({ tableId: msg.payload.tableId, players: msg.payload.players });
        refreshWallet();
        setTimeout(async () => {
          try {
            const res = await onlineMultiplayerClient.fetchState(token, msg.payload.tableId);
            if (alive) openOnlineTable(navigation, res.state, { replace: true });
          } catch (e) {
            showDialog('Match Found', e instanceof Error ? e.message : 'Could not open the table');
          }
        }, 1400);
      }
      if (msg?.type === 'matchmaking:failed') {
        committedRef.current = true;
        showDialog('Matchmaking', msg.payload?.reason ?? 'Could not join the match', [
          { text: 'OK', onPress: () => navigation.goBack() },
        ]);
      }
    });
    socialApi
      .enqueue(token, { mode, maxPlayers, entryFeePaise })
      .then(s => alive && setStatus(s))
      .catch(e => {
        committedRef.current = true;
        showDialog('Matchmaking', e instanceof Error ? e.message : 'Could not start the search', [
          { text: 'OK', onPress: () => navigation.goBack() },
        ]);
      });
    const t = setInterval(() => setElapsed(x => x + 1), 1000);
    return () => {
      alive = false;
      unsub();
      clearInterval(t);
      // Leaving the screen before a match is found leaves the queue.
      if (!committedRef.current) void socialApi.cancelQueue(token).catch(() => undefined);
    };
  }, [entryFeePaise, maxPlayers, mode, navigation, token]);

  const cancel = async () => {
    try {
      await socialApi.cancelQueue(token);
      committedRef.current = true;
      navigation.goBack();
    } catch (e) {
      // Already matched: the match-found message will move us on.
      showDialog('Cancel Search', e instanceof Error ? e.message : 'Could not cancel');
    }
  };

  const rotate = spin.interpolate({ inputRange: [0, 1], outputRange: ['0deg', '360deg'] });
  const scale = pulse.interpolate({ inputRange: [0, 1], outputRange: [1, 1.12] });
  const mm = String(Math.floor(elapsed / 60)).padStart(1, '0');
  const ss = String(elapsed % 60).padStart(2, '0');

  return (
    <Screen>
      <View style={styles.center}>
        <Text style={styles.kicker}>AUTO MATCHMAKING</Text>
        <Text style={styles.table}>
          {POOL_LABEL[mode]} · {maxPlayers} Players · Entry {inrOf(entryFeePaise)}
        </Text>
        <View style={styles.radarWrap}>
          <Animated.View style={[styles.ring, { transform: [{ scale }] }]} />
          <Animated.View style={[styles.sweep, { transform: [{ rotate }] }]} />
          <View style={styles.core}>
            <GameIcon name={found ? 'check' : 'cards'} size={34} color={found ? UI.green : UI.gold} />
          </View>
        </View>
        {found ? (
          <>
            <Text style={styles.found}>Match Found!</Text>
            <Text style={styles.sub}>{found.players} players · taking your seats…</Text>
          </>
        ) : (
          <>
            <Text style={styles.title}>Searching for players…</Text>
            <Text style={styles.sub}>
              {mm}:{ss}
              {status?.queued && status.playersSearching
                ? ` · ${status.playersSearching} player${status.playersSearching === 1 ? '' : 's'} searching this table`
                : ''}
            </Text>
            {maxPlayers === 6 ? (
              <Text style={styles.hint}>If the table doesn't fill, we start with the players found so far.</Text>
            ) : null}
            <Pressable style={styles.cancel} onPress={cancel}>
              <Text style={styles.cancelText}>Cancel Search</Text>
            </Pressable>
          </>
        )}
      </View>
    </Screen>
  );
}

const styles = StyleSheet.create({
  center: { flex: 1, alignItems: 'center', justifyContent: 'center' },
  kicker: { color: UI.gold, fontFamily: FONTS.bold, fontSize: 12, letterSpacing: 2 },
  table: { color: UI.text, fontFamily: FONTS.semiBold, fontSize: 14, marginTop: 2 },
  radarWrap: { width: 150, height: 150, alignItems: 'center', justifyContent: 'center', marginVertical: 12 },
  ring: {
    position: 'absolute',
    width: 150,
    height: 150,
    borderRadius: 75,
    borderWidth: 2,
    borderColor: 'rgba(232,184,74,0.35)',
  },
  sweep: {
    position: 'absolute',
    width: 130,
    height: 130,
    borderRadius: 65,
    borderWidth: 3,
    borderColor: 'transparent',
    borderTopColor: UI.gold,
    borderRightColor: 'rgba(232,184,74,0.4)',
  },
  core: {
    width: 80,
    height: 80,
    borderRadius: 40,
    backgroundColor: UI.panelHi,
    alignItems: 'center',
    justifyContent: 'center',
    borderWidth: 1,
    borderColor: 'rgba(232,184,74,0.6)',
  },
  title: { color: UI.text, fontFamily: FONTS.bold, fontSize: 18 },
  found: { color: UI.green, fontFamily: FONTS.bold, fontSize: 22 },
  sub: { color: UI.muted, fontFamily: FONTS.medium, fontSize: 12, marginTop: 4 },
  hint: { color: UI.muted, fontFamily: FONTS.medium, fontSize: 10, marginTop: 4 },
  cancel: {
    marginTop: 14,
    borderWidth: 1,
    borderColor: UI.coral,
    borderRadius: 18,
    paddingHorizontal: 24,
    paddingVertical: 8,
  },
  cancelText: { color: UI.coral, fontFamily: FONTS.bold, fontSize: 13 },
});
