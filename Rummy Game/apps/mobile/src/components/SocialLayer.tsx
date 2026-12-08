import React, { useCallback, useEffect, useRef, useState } from 'react';
import { Animated, Linking, Modal, Pressable, StyleSheet, Text, View } from 'react-native';
import type { NavigationProp } from '@react-navigation/native';
import { navigateMain } from '../navigation/navigationRef';
import type { MainStackParamList } from '../navigation/types';
import { onlineMultiplayerClient } from '../services/onlineMultiplayerClient';
import { openOnlineTable } from '../services/onlineEntry';
import { inrOf, POOL_LABEL, socialApi, type IncomingInvitation } from '../services/socialApi';
import { OFFLINE_TOKEN, refreshWallet } from '../services/walletSync';
import { useAppStore } from '../store/useAppStore';
import { FONTS } from '../theme/tokens';
import { AvatarArt } from './art/TableArt';
import { showDialog } from './ui/AppDialog';
import { UI } from './ui/Premium';

const CLOSED_TEXT: Record<string, string> = {
  expired: 'The invitation expired before you answered.',
  table_full: 'The table is already full.',
  game_started: 'The game has already started.',
  table_closed: 'The table was closed.',
  host_cancelled: 'The host cancelled the invitation.',
  blocked: 'This invitation is no longer available.',
};

/**
 * App-wide multiplayer presence: keeps the socket connected, shows friend
 * invitations, invitation expiry / table-full notices, invite links, the
 * reconnecting banner, the rejoin prompt and replaced-session notice.
 */
export function SocialLayer() {
  // Lives outside the main stack: route through the root navigation ref.
  const navigation = useRef({
    navigate: (name: keyof MainStackParamList, params: never) => navigateMain(name, params),
  } as unknown as NavigationProp<MainStackParamList>).current;
  const token = useAppStore(s => s.token);
  const onlineModeEnabled = useAppStore(s => s.onlineModeEnabled);
  const tables = useAppStore(s => s.tables);
  const onlineMeta = useAppStore(s => s.onlineMeta);
  const [invite, setInvite] = useState<IncomingInvitation | null>(null);
  const [now, setNow] = useState(Date.now());
  const [busy, setBusy] = useState(false);
  const [connected, setConnected] = useState(true);
  const [toast, setToast] = useState<string | null>(null);
  const toastAnim = useRef(new Animated.Value(0)).current;
  const queueRef = useRef<IncomingInvitation[]>([]);
  const checkedActiveRef = useRef(false);

  const live = Boolean(token && token !== OFFLINE_TOKEN && onlineModeEnabled);
  const hasOnlineTable = Object.keys(tables).some(id => onlineMeta[id]);

  const showToast = useCallback(
    (text: string) => {
      setToast(text);
      toastAnim.setValue(0);
      Animated.sequence([
        Animated.timing(toastAnim, { toValue: 1, duration: 200, useNativeDriver: true }),
        Animated.delay(2600),
        Animated.timing(toastAnim, { toValue: 0, duration: 250, useNativeDriver: true }),
      ]).start(() => setToast(null));
    },
    [toastAnim],
  );

  const nextInvite = useCallback(() => {
    const n = queueRef.current.shift() ?? null;
    setInvite(n);
  }, []);

  // Socket + live events.
  useEffect(() => {
    if (!live || !token) return undefined;
    onlineMultiplayerClient.connect(token);
    const offStatus = onlineMultiplayerClient.onStatus(setConnected);
    const off = onlineMultiplayerClient.onMessage(msg => {
      switch (msg?.type) {
        case 'invite:received': {
          const inv = msg.payload as IncomingInvitation;
          setInvite(cur => {
            if (!cur) return inv;
            queueRef.current.push(inv);
            return cur;
          });
          break;
        }
        case 'invite:closed': {
          const id = msg.payload?.invitationId;
          queueRef.current = queueRef.current.filter(i => i.invitationId !== id);
          setInvite(cur => {
            if (cur?.invitationId === id) {
              const reason = msg.payload.status === 'expired' ? 'expired' : msg.payload.reason;
              showDialog(
                reason === 'table_full' ? 'Table Full' : reason === 'expired' ? 'Invitation Expired' : 'Invitation Closed',
                CLOSED_TEXT[reason] ?? 'This invitation is no longer available.',
              );
              return queueRef.current.shift() ?? null;
            }
            return cur;
          });
          break;
        }
        case 'friend:request':
          showToast(`${msg.payload?.from?.displayName ?? 'Someone'} sent you a friend request`);
          break;
        case 'friend:accepted':
          showToast(`${msg.payload?.friend?.displayName ?? 'A player'} accepted your friend request`);
          break;
        case 'session:replaced':
          showDialog(
            'Signed in elsewhere',
            'Your account was opened on another device or connection. Only one session can play at a time.',
            [
              { text: 'OK', style: 'cancel' },
              { text: 'Play here', onPress: () => token && onlineMultiplayerClient.resumeSession(token) },
            ],
          );
          break;
        default:
          break;
      }
    });
    // Invitations that arrived while the app was closed.
    socialApi
      .incomingInvitations(token)
      .then(r => {
        const [first, ...rest] = r.invitations;
        if (first) {
          queueRef.current = rest;
          setInvite(cur => cur ?? first);
        }
      })
      .catch(() => undefined);
    return () => {
      off();
      offStatus();
    };
  }, [live, showToast, token]);

  // Reconnection: offer to return to an unfinished online game once per launch.
  useEffect(() => {
    if (!live || !token || checkedActiveRef.current) return;
    checkedActiveRef.current = true;
    socialApi
      .activeTable(token)
      .then(({ active }) => {
        if (!active) return;
        const open = async () => {
          if (active.isFriendTable && active.phase === 'waiting_room') {
            navigation.navigate('FriendTable', { tableId: active.tableId });
            return;
          }
          const res = await onlineMultiplayerClient.fetchState(token, active.tableId);
          openOnlineTable(navigation, res.state);
        };
        showDialog(
          'Rejoin your game?',
          `You have an unfinished ${POOL_LABEL[active.mode]} game. Your seat is saved.`,
          [
            { text: 'Later', style: 'cancel' },
            { text: 'Rejoin', onPress: () => void open().catch(() => undefined) },
          ],
        );
      })
      .catch(() => undefined);
  }, [live, navigation, token]);

  // Invite links: rummylife://invite/<token>
  useEffect(() => {
    if (!live || !token) return undefined;
    const handle = async (url?: string | null) => {
      const m = url?.match(/^rummylife:\/\/invite\/([a-f0-9]+)/i);
      if (!m) return;
      try {
        const res = await socialApi.acceptInviteLink(token, m[1]);
        refreshWallet();
        navigation.navigate('FriendTable', { tableId: res.state.config.tableId });
      } catch (e) {
        showDialog('Invitation', e instanceof Error ? e.message : 'This invitation link is not valid');
      }
    };
    Linking.getInitialURL().then(handle).catch(() => undefined);
    const sub = Linking.addEventListener('url', e => void handle(e.url));
    return () => sub.remove();
  }, [live, navigation, token]);

  useEffect(() => {
    if (!invite) return undefined;
    const t = setInterval(() => setNow(Date.now()), 500);
    return () => clearInterval(t);
  }, [invite]);

  const respond = async (accept: boolean) => {
    if (!invite || !token) return;
    setBusy(true);
    const inv = invite;
    try {
      if (accept) {
        const res = await socialApi.acceptInvitation(token, inv.invitationId);
        refreshWallet();
        queueRef.current = [];
        setInvite(null);
        navigation.navigate('FriendTable', { tableId: res.state.config.tableId });
      } else {
        await socialApi.rejectInvitation(token, inv.invitationId);
        nextInvite();
      }
    } catch (e) {
      showDialog('Invitation', e instanceof Error ? e.message : 'This invitation is no longer available');
      nextInvite();
    } finally {
      setBusy(false);
    }
  };

  const secondsLeft = invite ? Math.max(0, Math.ceil((invite.expiresAt - now) / 1000)) : 0;

  return (
    <>
      {live && hasOnlineTable && !connected ? (
        <View style={styles.banner} pointerEvents="none">
          <Text style={styles.bannerText}>Connection lost · Reconnecting… your seat is saved</Text>
        </View>
      ) : null}
      {toast ? (
        <Animated.View
          pointerEvents="none"
          style={[
            styles.toast,
            {
              opacity: toastAnim,
              transform: [{ translateY: toastAnim.interpolate({ inputRange: [0, 1], outputRange: [-20, 0] }) }],
            },
          ]}>
          <Text style={styles.toastText}>{toast}</Text>
        </Animated.View>
      ) : null}
      <Modal visible={Boolean(invite)} transparent animationType="fade" onRequestClose={() => respond(false)}>
        <View style={styles.overlay}>
          {invite ? (
            <View style={styles.card}>
              <Text style={styles.kicker}>GAME INVITATION</Text>
              <View style={styles.hostRow}>
                <AvatarArt name={invite.host.displayName} size={52} />
                <View>
                  <Text style={styles.host}>{invite.host.displayName}</Text>
                  <Text style={styles.hostSub}>@{invite.host.username} invited you to play</Text>
                </View>
              </View>
              <View style={styles.tableBox}>
                <Text style={styles.tableMain}>{POOL_LABEL[invite.table.mode]}</Text>
                <Text style={styles.tableSub}>
                  {invite.table.maxPlayers} Players · {invite.table.seated}/{invite.table.maxPlayers} seated · Entry{' '}
                  {inrOf(invite.table.entryFeePaise)}
                  {invite.table.isCash ? ' (cash)' : ' (free)'}
                </Text>
              </View>
              <Text style={styles.timer}>Expires in {secondsLeft}s</Text>
              <View style={styles.btnRow}>
                <Pressable disabled={busy} style={[styles.btn, styles.btnGhost]} onPress={() => respond(false)}>
                  <Text style={[styles.btnText, { color: UI.text }]}>Reject</Text>
                </Pressable>
                <Pressable disabled={busy} style={styles.btn} onPress={() => respond(true)}>
                  <Text style={styles.btnText}>{busy ? 'Joining…' : 'Accept'}</Text>
                </Pressable>
              </View>
            </View>
          ) : null}
        </View>
      </Modal>
    </>
  );
}

const styles = StyleSheet.create({
  banner: {
    position: 'absolute',
    top: 0,
    left: 0,
    right: 0,
    zIndex: 999,
    elevation: 50,
    backgroundColor: 'rgba(255,122,89,0.95)',
    paddingVertical: 4,
    alignItems: 'center',
  },
  bannerText: { color: '#fff', fontFamily: FONTS.bold, fontSize: 12 },
  toast: {
    position: 'absolute',
    top: 10,
    alignSelf: 'center',
    zIndex: 998,
    elevation: 49,
    backgroundColor: 'rgba(10,20,48,0.96)',
    borderColor: '#B8923A',
    borderWidth: 1,
    borderRadius: 16,
    paddingHorizontal: 16,
    paddingVertical: 8,
  },
  toastText: { color: '#fff', fontFamily: FONTS.semiBold, fontSize: 13 },
  overlay: { flex: 1, backgroundColor: 'rgba(0,0,0,0.65)', alignItems: 'center', justifyContent: 'center' },
  card: {
    width: 380,
    backgroundColor: '#0A1430',
    borderRadius: 18,
    borderWidth: 1.5,
    borderColor: '#B8923A',
    padding: 16,
    gap: 10,
  },
  kicker: { color: UI.gold, fontFamily: FONTS.bold, fontSize: 11, letterSpacing: 2, textAlign: 'center' },
  hostRow: { flexDirection: 'row', alignItems: 'center', gap: 12 },
  host: { color: UI.text, fontFamily: FONTS.bold, fontSize: 17 },
  hostSub: { color: UI.muted, fontFamily: FONTS.medium, fontSize: 12 },
  tableBox: { backgroundColor: UI.panel, borderRadius: 12, padding: 10, alignItems: 'center' },
  tableMain: { color: UI.gold, fontFamily: FONTS.bold, fontSize: 16 },
  tableSub: { color: UI.text, fontFamily: FONTS.medium, fontSize: 12, marginTop: 2 },
  timer: { color: UI.muted, fontFamily: FONTS.medium, fontSize: 12, textAlign: 'center' },
  btnRow: { flexDirection: 'row', gap: 10 },
  btn: { flex: 1, backgroundColor: UI.gold, borderRadius: 18, paddingVertical: 10, alignItems: 'center' },
  btnGhost: { backgroundColor: 'transparent', borderWidth: 1, borderColor: UI.border },
  btnText: { color: '#0B1530', fontFamily: FONTS.bold, fontSize: 14 },
});
