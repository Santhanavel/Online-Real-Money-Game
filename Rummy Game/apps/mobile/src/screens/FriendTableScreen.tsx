import React, { useCallback, useEffect, useMemo, useRef, useState } from 'react';
import { FlatList, Pressable, ScrollView, Share, StyleSheet, Text, View } from 'react-native';
import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import { AvatarArt } from '../components/art/TableArt';
import { showDialog } from '../components/ui/AppDialog';
import { Screen, ScreenHeader, UI } from '../components/ui/Premium';
import type { MainStackParamList } from '../navigation/types';
import { onlineMultiplayerClient } from '../services/onlineMultiplayerClient';
import { openOnlineTable } from '../services/onlineEntry';
import {
  inrOf,
  POOL_LABEL,
  socialApi,
  STATUS_COLOR,
  STATUS_LABEL,
  type Friend,
  type InvitationStatus,
  type TableInvitationSummary,
} from '../services/socialApi';
import { refreshWallet } from '../services/walletSync';
import { useAppStore } from '../store/useAppStore';
import { FONTS } from '../theme/tokens';

type Props = NativeStackScreenProps<MainStackParamList, 'FriendTable'>;

const INV_LABEL: Record<InvitationStatus, string> = {
  pending: 'Pending',
  accepted: 'Accepted',
  rejected: 'Rejected',
  expired: 'Expired',
  revoked: 'Revoked',
};
const INV_COLOR: Record<InvitationStatus, string> = {
  pending: '#E8B84A',
  accepted: '#2EC27E',
  rejected: '#FF7A59',
  expired: '#6B7A99',
  revoked: '#6B7A99',
};
const errText = (e: unknown) => (e instanceof Error ? e.message : 'Something went wrong');

export function FriendTableScreen({ navigation, route }: Props) {
  const { tableId } = route.params;
  const token = useAppStore(s => s.token) ?? '';
  const userId = useAppStore(s => s.userId);
  const [summary, setSummary] = useState<TableInvitationSummary | null>(null);
  const [friends, setFriends] = useState<Friend[]>([]);
  const [selected, setSelected] = useState<string[]>([]);
  const [sending, setSending] = useState(false);
  const [now, setNow] = useState(Date.now());
  const enteredRef = useRef(false);

  const isHost = summary?.hostUserId === userId;
  const me = summary?.players.find(p => p.userId === userId);

  const load = useCallback(async () => {
    try {
      const s = await socialApi.tableInvitations(token, tableId);
      setSummary(s);
      if (s.hostUserId === useAppStore.getState().userId) {
        setFriends((await socialApi.friends(token)).friends);
      }
    } catch (e) {
      showDialog('Friends Table', errText(e));
    }
  }, [tableId, token]);

  // Leave this lobby for the game table once the match starts.
  const enterGame = useCallback(async () => {
    if (enteredRef.current) return;
    enteredRef.current = true;
    try {
      const res = await onlineMultiplayerClient.fetchState(token, tableId);
      openOnlineTable(navigation, res.state, { replace: true });
    } catch {
      enteredRef.current = false;
    }
  }, [navigation, tableId, token]);

  useEffect(() => {
    void load();
    onlineMultiplayerClient.connect(token);
    onlineMultiplayerClient.subscribe(tableId);
    const unsub = onlineMultiplayerClient.onMessage(msg => {
      if (msg?.type === 'table:invitations' && msg.payload?.table?.tableId === tableId) {
        setSummary(msg.payload);
      } else if (msg?.type === 'room:state' && msg.tableId === tableId) {
        const phase = msg.payload?.phase;
        if (phase === 'cancelled') {
          showDialog('Table Closed', 'This friends table was closed.', [
            { text: 'OK', onPress: () => navigation.goBack() },
          ]);
        } else if (phase && phase !== 'waiting_room') {
          void enterGame();
        } else {
          void load();
        }
      } else if (msg?.type === 'presence:update') {
        setFriends(prev =>
          prev.map(f => (f.userId === msg.payload.userId ? { ...f, status: msg.payload.status } : f)),
        );
      } else if (msg?.type === 'invite:status' && msg.payload?.tableId === tableId) {
        const who = msg.payload.player?.displayName ?? 'A friend';
        if (msg.payload.status === 'rejected') showDialog('Invitation Declined', `${who} declined your invitation.`);
        if (msg.payload.status === 'expired') showDialog('Invitation Expired', `${who} did not respond in time.`);
      } else if (msg?.type === 'table:full' && msg.payload?.tableId === tableId) {
        showDialog('Table Full', 'All seats are taken. Remaining invitations were closed.');
      }
    });
    const tick = setInterval(() => setNow(Date.now()), 1000);
    return () => {
      unsub();
      clearInterval(tick);
    };
  }, [enterGame, load, navigation, tableId, token]);

  useEffect(() => {
    if (summary && summary.phase !== 'waiting_room' && summary.phase !== 'cancelled') void enterGame();
  }, [enterGame, summary]);

  const blockedIds = useMemo(() => {
    const s = new Set<string>();
    summary?.players.forEach(p => s.add(p.userId));
    summary?.invitations.filter(i => i.status === 'pending').forEach(i => s.add(i.player.userId));
    return s;
  }, [summary]);

  const invitable = summary?.seats.invitable ?? 0;
  const toggle = (f: Friend) => {
    if (f.status !== 'online' || blockedIds.has(f.userId)) return;
    setSelected(prev => {
      if (prev.includes(f.userId)) return prev.filter(x => x !== f.userId);
      if (prev.length >= invitable) {
        showDialog('No Seats', `Only ${invitable} seat${invitable === 1 ? '' : 's'} left to invite to.`);
        return prev;
      }
      return [...prev, f.userId];
    });
  };

  const send = async () => {
    setSending(true);
    try {
      const res = await socialApi.invite(token, tableId, selected);
      setSummary(res.summary);
      setSelected([]);
      const failed = res.results.filter(r => !r.ok);
      if (failed.length > 0) {
        const names = failed
          .map(r => `${friends.find(f => f.userId === r.friendId)?.displayName ?? 'Friend'}: ${r.error}`)
          .join('\n');
        showDialog('Some invitations were not sent', names);
      }
    } catch (e) {
      showDialog('Send Invitations', errText(e));
    } finally {
      setSending(false);
    }
  };

  const toggleReady = async () => {
    try {
      await socialApi.setReady(token, tableId, !me?.ready);
      await load();
    } catch (e) {
      showDialog('Ready', errText(e));
    }
  };

  const leave = () =>
    showDialog('Leave Table', isHost ? 'Leave this table? Your friends can still play if 2 or more are seated.' : 'Leave this table?', [
      { text: 'Stay', style: 'cancel' },
      {
        text: 'Leave',
        style: 'destructive',
        onPress: async () => {
          try {
            await socialApi.leaveTable(token, tableId);
          } catch {
            // already gone
          }
          onlineMultiplayerClient.unsubscribe(tableId);
          refreshWallet();
          navigation.goBack();
        },
      },
    ]);

  const shareCode = () => {
    const code = summary?.table.inviteCode;
    if (!code) return;
    void Share.share({ message: `Join my Rummy Life table! Room code: ${code}` });
  };

  if (!summary) {
    return (
      <Screen>
        <ScreenHeader title="Friends Table" subtitle="Loading…" onBack={() => navigation.goBack()} />
      </Screen>
    );
  }

  const seats = Array.from({ length: summary.seats.capacity }, (_, i) => summary.players[i] ?? null);
  const readyCount = summary.players.filter(p => p.ready).length;

  return (
    <Screen>
      <ScreenHeader
        title="Private Friends Table"
        subtitle={`${POOL_LABEL[summary.table.mode]} · ${summary.seats.capacity} Players · ${inrOf(summary.table.entryFeePaise)}`}
        onBack={leave}
        right={
          summary.table.inviteCode ? (
            <Pressable style={styles.codePill} onPress={shareCode}>
              <Text style={styles.codeLabel}>ROOM CODE</Text>
              <Text style={styles.codeText}>{summary.table.inviteCode}</Text>
            </Pressable>
          ) : null
        }
      />
      <View style={styles.cols}>
        <View style={styles.left}>
          <Text style={styles.section}>
            Seats {summary.seats.occupied}/{summary.seats.capacity} · {readyCount} ready
          </Text>
          <View style={styles.seatGrid}>
            {seats.map((p, i) => (
              <View key={p?.userId ?? `empty_${i}`} style={[styles.seat, p?.ready && styles.seatReady]}>
                {p ? (
                  <>
                    <AvatarArt name={p.displayName} size={34} isSelf={p.userId === userId} />
                    <Text style={styles.seatName} numberOfLines={1}>
                      {p.userId === userId ? 'You' : p.displayName}
                      {p.isHost ? ' ★' : ''}
                    </Text>
                    <Text style={[styles.seatState, { color: p.ready ? UI.green : UI.muted }]}>
                      {!p.connected ? 'Reconnecting…' : p.ready ? 'Ready' : 'Not ready'}
                    </Text>
                  </>
                ) : (
                  <>
                    <View style={styles.emptyAvatar} />
                    <Text style={styles.seatEmpty}>Open seat</Text>
                  </>
                )}
              </View>
            ))}
          </View>
          <Text style={styles.startNote}>
            The game starts when every seat is filled, or when everyone seated (2 or more) is ready.
          </Text>
          <View style={styles.btnRow}>
            <Pressable style={[styles.bigBtn, me?.ready && styles.bigBtnGhost]} onPress={toggleReady}>
              <Text style={[styles.bigBtnText, me?.ready && { color: UI.text }]}>{me?.ready ? 'Not Ready' : "I'm Ready"}</Text>
            </Pressable>
            <Pressable style={[styles.bigBtn, styles.bigBtnGhost]} onPress={leave}>
              <Text style={[styles.bigBtnText, { color: UI.text }]}>Leave</Text>
            </Pressable>
          </View>

          {isHost ? (
            <>
              <Text style={[styles.section, { marginTop: 10 }]}>
                Invitations · {summary.totals.accepted} accepted · {summary.totals.rejected} rejected ·{' '}
                {summary.totals.pending} pending · {summary.totals.expired} expired
              </Text>
              <ScrollView style={styles.invList}>
                {summary.invitations.length === 0 ? (
                  <Text style={styles.muted}>No invitations sent yet.</Text>
                ) : (
                  summary.invitations
                    .slice()
                    .reverse()
                    .map(inv => (
                      <View key={inv.invitationId} style={styles.invRow}>
                        <Text style={styles.invName} numberOfLines={1}>
                          {inv.player.displayName}
                        </Text>
                        {inv.status === 'pending' ? (
                          <Text style={styles.muted}>{Math.max(0, Math.ceil((inv.expiresAt - now) / 1000))}s</Text>
                        ) : null}
                        <View style={[styles.chip, { borderColor: INV_COLOR[inv.status] }]}>
                          <Text style={[styles.chipText, { color: INV_COLOR[inv.status] }]}>
                            {inv.reason === 'table_full' ? 'Table full' : INV_LABEL[inv.status]}
                          </Text>
                        </View>
                        {inv.status === 'pending' ? (
                          <Pressable
                            onPress={async () => {
                              try {
                                await socialApi.revokeInvitation(token, inv.invitationId);
                                await load();
                              } catch (e) {
                                showDialog('Cancel Invitation', errText(e));
                              }
                            }}>
                            <Text style={styles.revoke}>Cancel</Text>
                          </Pressable>
                        ) : null}
                      </View>
                    ))
                )}
              </ScrollView>
            </>
          ) : null}
        </View>

        {isHost ? (
          <View style={styles.right}>
            <View style={styles.pickHead}>
              <Text style={styles.section}>Invite Friends</Text>
              <Text style={styles.counter}>
                {invitable} seat{invitable === 1 ? '' : 's'} free · {selected.length} selected
              </Text>
            </View>
            <FlatList
              data={friends}
              keyExtractor={f => f.userId}
              ListEmptyComponent={
                <Pressable onPress={() => navigation.navigate('Friends', { tab: 'add' })}>
                  <Text style={styles.muted}>No friends yet. Tap to add friends.</Text>
                </Pressable>
              }
              renderItem={({ item }) => {
                const taken = blockedIds.has(item.userId);
                const eligible = item.status === 'online' && !taken;
                const on = selected.includes(item.userId);
                return (
                  <Pressable
                    onPress={() => toggle(item)}
                    style={[styles.friendRow, !eligible && { opacity: 0.45 }]}>
                    <View style={[styles.check, on && styles.checkOn]}>
                      {on ? <Text style={styles.checkMark}>✓</Text> : null}
                    </View>
                    <AvatarArt name={item.displayName} size={30} />
                    <View style={{ flex: 1 }}>
                      <Text style={styles.friendName} numberOfLines={1}>
                        {item.displayName}
                      </Text>
                      <View style={styles.statusLine}>
                        <View style={[styles.dot, { backgroundColor: STATUS_COLOR[item.status] }]} />
                        <Text style={styles.muted}>
                          {taken ? 'Invited / seated' : STATUS_LABEL[item.status]}
                        </Text>
                      </View>
                    </View>
                  </Pressable>
                );
              }}
            />
            <Pressable
              disabled={selected.length === 0 || sending}
              onPress={send}
              style={[styles.sendBtn, (selected.length === 0 || sending) && { opacity: 0.45 }]}>
              <Text style={styles.bigBtnText}>
                {sending ? 'Sending…' : `Send Invitations${selected.length ? ` (${selected.length})` : ''}`}
              </Text>
            </Pressable>
          </View>
        ) : (
          <View style={styles.right}>
            <Text style={styles.section}>Waiting for the host</Text>
            <Text style={styles.muted}>
              You are seated. Tap “I'm Ready” — the game begins when the table is full or everyone seated is ready.
            </Text>
          </View>
        )}
      </View>
    </Screen>
  );
}

const styles = StyleSheet.create({
  cols: { flex: 1, flexDirection: 'row', gap: 14 },
  left: { flex: 1.25 },
  right: {
    flex: 1,
    backgroundColor: UI.panel,
    borderRadius: 14,
    borderWidth: 1,
    borderColor: UI.border,
    padding: 10,
  },
  section: { color: UI.gold, fontFamily: FONTS.bold, fontSize: 13, marginBottom: 6 },
  muted: { color: UI.muted, fontFamily: FONTS.medium, fontSize: 11 },
  seatGrid: { flexDirection: 'row', flexWrap: 'wrap', gap: 8 },
  seat: {
    width: 96,
    height: 82,
    borderRadius: 12,
    backgroundColor: UI.panel,
    borderWidth: 1,
    borderColor: UI.border,
    alignItems: 'center',
    justifyContent: 'center',
    padding: 4,
  },
  seatReady: { borderColor: UI.green },
  seatName: { color: UI.text, fontFamily: FONTS.bold, fontSize: 11, marginTop: 2 },
  seatState: { fontFamily: FONTS.medium, fontSize: 10 },
  seatEmpty: { color: UI.muted, fontFamily: FONTS.medium, fontSize: 10, marginTop: 4 },
  emptyAvatar: {
    width: 34,
    height: 34,
    borderRadius: 17,
    borderWidth: 1.5,
    borderStyle: 'dashed',
    borderColor: 'rgba(255,255,255,0.3)',
  },
  startNote: { color: UI.muted, fontFamily: FONTS.medium, fontSize: 10, marginTop: 6 },
  btnRow: { flexDirection: 'row', gap: 10, marginTop: 8 },
  bigBtn: {
    backgroundColor: UI.gold,
    borderRadius: 18,
    paddingVertical: 8,
    paddingHorizontal: 22,
    alignItems: 'center',
  },
  bigBtnGhost: { backgroundColor: 'transparent', borderWidth: 1, borderColor: UI.border },
  bigBtnText: { color: '#0B1530', fontFamily: FONTS.bold, fontSize: 13 },
  invList: { flex: 1 },
  invRow: { flexDirection: 'row', alignItems: 'center', gap: 8, paddingVertical: 4 },
  invName: { flex: 1, color: UI.text, fontFamily: FONTS.semiBold, fontSize: 12 },
  chip: { borderWidth: 1, borderRadius: 10, paddingHorizontal: 8, paddingVertical: 2 },
  chipText: { fontFamily: FONTS.bold, fontSize: 10 },
  revoke: { color: UI.coral, fontFamily: FONTS.bold, fontSize: 11 },
  codePill: {
    borderWidth: 1,
    borderColor: 'rgba(232,184,74,0.6)',
    borderRadius: 12,
    paddingHorizontal: 12,
    paddingVertical: 4,
    alignItems: 'center',
  },
  codeLabel: { color: UI.muted, fontFamily: FONTS.medium, fontSize: 9 },
  codeText: { color: UI.gold, fontFamily: FONTS.bold, fontSize: 16, letterSpacing: 3 },
  pickHead: { flexDirection: 'row', justifyContent: 'space-between', alignItems: 'baseline' },
  counter: { color: UI.text, fontFamily: FONTS.semiBold, fontSize: 11 },
  friendRow: { flexDirection: 'row', alignItems: 'center', gap: 8, paddingVertical: 5 },
  check: {
    width: 20,
    height: 20,
    borderRadius: 5,
    borderWidth: 1.5,
    borderColor: UI.muted,
    alignItems: 'center',
    justifyContent: 'center',
  },
  checkOn: { backgroundColor: UI.gold, borderColor: UI.gold },
  checkMark: { color: '#0B1530', fontFamily: FONTS.bold, fontSize: 13 },
  friendName: { color: UI.text, fontFamily: FONTS.bold, fontSize: 12 },
  statusLine: { flexDirection: 'row', alignItems: 'center', gap: 5 },
  dot: { width: 7, height: 7, borderRadius: 4 },
  sendBtn: {
    backgroundColor: UI.gold,
    borderRadius: 18,
    paddingVertical: 9,
    alignItems: 'center',
    marginTop: 6,
  },
});
