import React, { useCallback, useEffect, useMemo, useState } from 'react';
import {
  ActivityIndicator,
  FlatList,
  Pressable,
  StyleSheet,
  Switch,
  Text,
  TextInput,
  View,
} from 'react-native';
import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import { AvatarArt } from '../components/art/TableArt';
import { showDialog } from '../components/ui/AppDialog';
import { Screen, ScreenHeader, UI } from '../components/ui/Premium';
import type { MainStackParamList } from '../navigation/types';
import { onlineMultiplayerClient } from '../services/onlineMultiplayerClient';
import {
  socialApi,
  STATUS_COLOR,
  STATUS_LABEL,
  type Friend,
  type MyIdentity,
  type PublicPlayer,
  type Relation,
} from '../services/socialApi';
import { useAppStore } from '../store/useAppStore';
import { FONTS } from '../theme/tokens';

type Props = NativeStackScreenProps<MainStackParamList, 'Friends'>;
type Tab = 'friends' | 'requests' | 'add' | 'recent' | 'blocked';

const TABS: Array<{ id: Tab; label: string }> = [
  { id: 'friends', label: 'Friends' },
  { id: 'requests', label: 'Requests' },
  { id: 'add', label: 'Add Friends' },
  { id: 'recent', label: 'Recent Players' },
  { id: 'blocked', label: 'Blocked' },
];

const errText = (e: unknown) => (e instanceof Error ? e.message : 'Something went wrong');

function PlayerRow({
  player,
  sub,
  subColor,
  actions,
}: {
  player: PublicPlayer;
  sub?: string;
  subColor?: string;
  actions?: React.ReactNode;
}) {
  return (
    <View style={styles.row}>
      <AvatarArt name={player.displayName} size={38} />
      <View style={styles.rowText}>
        <Text style={styles.rowName} numberOfLines={1}>
          {player.displayName} <Text style={styles.rowUser}>@{player.username}</Text>
        </Text>
        <View style={styles.rowSubLine}>
          {sub ? (
            <>
              {subColor ? <View style={[styles.dot, { backgroundColor: subColor }]} /> : null}
              <Text style={styles.rowSub}>{sub}</Text>
            </>
          ) : null}
          <Text style={styles.rowId}>ID {player.playerId}</Text>
        </View>
      </View>
      <View style={styles.rowActions}>{actions}</View>
    </View>
  );
}

function SmallBtn({
  label,
  onPress,
  tone = 'gold',
  disabled,
}: {
  label: string;
  onPress: () => void;
  tone?: 'gold' | 'ghost' | 'danger';
  disabled?: boolean;
}) {
  return (
    <Pressable
      disabled={disabled}
      onPress={onPress}
      style={({ pressed }) => [
        styles.smallBtn,
        tone === 'ghost' && styles.smallBtnGhost,
        tone === 'danger' && styles.smallBtnDanger,
        (pressed || disabled) && { opacity: 0.6 },
      ]}>
      <Text style={[styles.smallBtnText, tone !== 'gold' && { color: UI.text }]}>{label}</Text>
    </Pressable>
  );
}

export function FriendsScreen({ navigation, route }: Props) {
  const token = useAppStore(s => s.token) ?? '';
  const [tab, setTab] = useState<Tab>(route.params?.tab ?? 'friends');
  const [me, setMe] = useState<MyIdentity | null>(null);
  const [friends, setFriends] = useState<Friend[]>([]);
  const [requests, setRequests] = useState<Awaited<ReturnType<typeof socialApi.requests>>>({
    incoming: [],
    outgoing: [],
  });
  const [recent, setRecent] = useState<Array<PublicPlayer & { relation: Relation; lastPlayedAt: string }>>([]);
  const [blocked, setBlocked] = useState<PublicPlayer[]>([]);
  const [query, setQuery] = useState('');
  const [friendFilter, setFriendFilter] = useState('');
  const [results, setResults] = useState<Array<PublicPlayer & { relation: Relation }>>([]);
  const [searching, setSearching] = useState(false);
  const [loading, setLoading] = useState(true);
  const [editingName, setEditingName] = useState(false);
  const [nameDraft, setNameDraft] = useState('');

  const loadAll = useCallback(async () => {
    if (!token) return;
    try {
      const [m, f, r, rc, b] = await Promise.all([
        socialApi.me(token),
        socialApi.friends(token),
        socialApi.requests(token),
        socialApi.recent(token),
        socialApi.blocked(token),
      ]);
      setMe(m);
      setFriends(f.friends);
      setRequests(r);
      setRecent(rc.players);
      setBlocked(b.blocked);
    } catch (e) {
      showDialog('Friends', errText(e));
    } finally {
      setLoading(false);
    }
  }, [token]);

  useEffect(() => {
    void loadAll();
  }, [loadAll]);

  // Live updates: presence, requests, acceptances.
  useEffect(() => {
    if (token) onlineMultiplayerClient.connect(token);
    return onlineMultiplayerClient.onMessage(msg => {
      if (msg?.type === 'presence:update') {
        setFriends(prev =>
          prev.map(f => (f.userId === msg.payload.userId ? { ...f, status: msg.payload.status } : f)),
        );
      } else if (
        msg?.type === 'friend:request' ||
        msg?.type === 'friend:accepted' ||
        msg?.type === 'friend:rejected' ||
        msg?.type === 'friend:cancelled' ||
        msg?.type === 'friend:removed'
      ) {
        void loadAll();
      }
    });
  }, [loadAll, token]);

  const runSearch = async () => {
    if (query.trim().length < 3) {
      showDialog('Search Players', 'Type at least 3 characters: a username, mobile number or Player ID.');
      return;
    }
    setSearching(true);
    try {
      setResults((await socialApi.search(token, query.trim())).results);
    } catch (e) {
      showDialog('Search Players', errText(e));
    } finally {
      setSearching(false);
    }
  };

  const act = async (fn: () => Promise<unknown>, after?: () => void) => {
    try {
      await fn();
      after?.();
      await loadAll();
      if (results.length > 0 && query.trim().length >= 3) {
        setResults((await socialApi.search(token, query.trim())).results);
      }
    } catch (e) {
      showDialog('Friends', errText(e));
    }
  };

  const relationActions = (p: PublicPlayer & { relation: Relation }) => {
    switch (p.relation) {
      case 'friend':
        return <Text style={styles.tag}>Friends</Text>;
      case 'request_sent':
        return <Text style={styles.tag}>Request sent</Text>;
      case 'request_received': {
        const req = requests.incoming.find(r => r.player.userId === p.userId);
        return req ? (
          <SmallBtn label="Accept" onPress={() => act(() => socialApi.respondRequest(token, req.requestId, 'accept'))} />
        ) : (
          <Text style={styles.tag}>Wants to add you</Text>
        );
      }
      case 'blocked':
        return <SmallBtn label="Unblock" tone="ghost" onPress={() => act(() => socialApi.unblock(token, p.userId))} />;
      default:
        return <SmallBtn label="Add Friend" onPress={() => act(() => socialApi.sendRequest(token, p.userId))} />;
    }
  };

  const confirmRemove = (f: Friend) =>
    showDialog('Remove Friend', `Remove ${f.displayName} from your friends?`, [
      { text: 'Cancel', style: 'cancel' },
      { text: 'Remove', style: 'destructive', onPress: () => act(() => socialApi.removeFriend(token, f.userId)) },
    ]);
  const confirmBlock = (p: PublicPlayer) =>
    showDialog('Block Player', `${p.displayName} will not be able to find you, send requests or invite you.`, [
      { text: 'Cancel', style: 'cancel' },
      { text: 'Block', style: 'destructive', onPress: () => act(() => socialApi.block(token, p.userId)) },
    ]);

  const saveName = async () => {
    try {
      setMe(await socialApi.updateMe(token, { username: nameDraft }));
      setEditingName(false);
    } catch (e) {
      showDialog('Username', errText(e));
    }
  };

  const visibleFriends = useMemo(() => {
    const f = friendFilter.trim().toLowerCase();
    if (!f) return friends;
    return friends.filter(
      x => x.displayName.toLowerCase().includes(f) || x.username.includes(f) || x.playerId.toLowerCase().includes(f),
    );
  }, [friendFilter, friends]);

  const requestCount = requests.incoming.length;
  const onlineCount = friends.filter(f => f.status !== 'offline').length;

  const body = () => {
    if (loading) return <ActivityIndicator color={UI.gold} style={{ marginTop: 40 }} />;
    if (tab === 'friends') {
      return (
        <>
          <TextInput
            style={styles.input}
            placeholder="Search your friends"
            placeholderTextColor={UI.muted}
            value={friendFilter}
            onChangeText={setFriendFilter}
          />
          <FlatList
            data={visibleFriends}
            keyExtractor={f => f.userId}
            ListEmptyComponent={
              <Text style={styles.empty}>No friends yet. Use Add Friends to find players.</Text>
            }
            renderItem={({ item }) => (
              <PlayerRow
                player={item}
                sub={STATUS_LABEL[item.status]}
                subColor={STATUS_COLOR[item.status]}
                actions={
                  <>
                    <SmallBtn label="Remove" tone="ghost" onPress={() => confirmRemove(item)} />
                    <SmallBtn label="Block" tone="danger" onPress={() => confirmBlock(item)} />
                  </>
                }
              />
            )}
          />
        </>
      );
    }
    if (tab === 'requests') {
      return (
        <FlatList
          data={[
            ...requests.incoming.map(r => ({ ...r, dir: 'in' as const })),
            ...requests.outgoing.map(r => ({ ...r, dir: 'out' as const })),
          ]}
          keyExtractor={r => r.requestId}
          ListEmptyComponent={<Text style={styles.empty}>No pending friend requests.</Text>}
          renderItem={({ item }) => (
            <PlayerRow
              player={item.player}
              sub={item.dir === 'in' ? 'Incoming request' : 'Outgoing request'}
              actions={
                item.dir === 'in' ? (
                  <>
                    <SmallBtn label="Accept" onPress={() => act(() => socialApi.respondRequest(token, item.requestId, 'accept'))} />
                    <SmallBtn label="Reject" tone="ghost" onPress={() => act(() => socialApi.respondRequest(token, item.requestId, 'reject'))} />
                  </>
                ) : (
                  <SmallBtn label="Cancel" tone="ghost" onPress={() => act(() => socialApi.respondRequest(token, item.requestId, 'cancel'))} />
                )
              }
            />
          )}
        />
      );
    }
    if (tab === 'add') {
      return (
        <>
          <View style={styles.searchRow}>
            <TextInput
              style={[styles.input, { flex: 1, marginBottom: 0 }]}
              placeholder="Username, mobile number or Player ID (RL…)"
              placeholderTextColor={UI.muted}
              value={query}
              onChangeText={setQuery}
              onSubmitEditing={runSearch}
              autoCapitalize="none"
              returnKeyType="search"
            />
            <SmallBtn label={searching ? '…' : 'Search'} onPress={runSearch} disabled={searching} />
          </View>
          <Text style={styles.note}>Mobile numbers only match exactly and are never shown.</Text>
          <FlatList
            data={results}
            keyExtractor={r => r.userId}
            ListEmptyComponent={
              <Text style={styles.empty}>{searching ? 'Searching…' : 'Search for players to add.'}</Text>
            }
            renderItem={({ item }) => (
              <PlayerRow
                player={item}
                actions={
                  <>
                    {relationActions(item)}
                    {item.relation !== 'blocked' ? (
                      <SmallBtn label="Block" tone="danger" onPress={() => confirmBlock(item)} />
                    ) : null}
                  </>
                }
              />
            )}
          />
        </>
      );
    }
    if (tab === 'recent') {
      return (
        <FlatList
          data={recent}
          keyExtractor={r => r.userId}
          ListEmptyComponent={<Text style={styles.empty}>Players from your online games appear here.</Text>}
          renderItem={({ item }) => (
            <PlayerRow
              player={item}
              sub={`Played ${new Date(item.lastPlayedAt).toLocaleDateString()}`}
              actions={relationActions(item)}
            />
          )}
        />
      );
    }
    return (
      <FlatList
        data={blocked}
        keyExtractor={r => r.userId}
        ListEmptyComponent={<Text style={styles.empty}>You have not blocked anyone.</Text>}
        renderItem={({ item }) => (
          <PlayerRow
            player={item}
            actions={<SmallBtn label="Unblock" tone="ghost" onPress={() => act(() => socialApi.unblock(token, item.userId))} />}
          />
        )}
      />
    );
  };

  return (
    <Screen>
      <ScreenHeader
        title="Friends"
        subtitle={`${onlineCount} online · ${friends.length} friends`}
        onBack={() => navigation.goBack()}
        right={
          me ? (
            <View style={styles.meCard}>
              {editingName ? (
                <View style={styles.searchRow}>
                  <TextInput
                    style={[styles.input, styles.nameInput]}
                    value={nameDraft}
                    onChangeText={setNameDraft}
                    autoCapitalize="none"
                    maxLength={20}
                  />
                  <SmallBtn label="Save" onPress={saveName} />
                </View>
              ) : (
                <Pressable
                  onPress={() => {
                    setNameDraft(me.username);
                    setEditingName(true);
                  }}>
                  <Text style={styles.meName}>@{me.username} ✎</Text>
                </Pressable>
              )}
              <Text style={styles.meId}>Player ID {me.playerId}</Text>
              <View style={styles.busyRow}>
                <Text style={styles.busyText}>Busy (no invitations)</Text>
                <Switch
                  value={me.isBusy}
                  onValueChange={v => act(async () => setMe(await socialApi.updateMe(token, { isBusy: v })))}
                  trackColor={{ true: UI.goldDeep, false: '#33405F' }}
                  thumbColor={me.isBusy ? UI.gold : '#CBD5E1'}
                />
              </View>
            </View>
          ) : null
        }
      />
      <View style={styles.body}>
        <View style={styles.rail}>
          {TABS.map(t => (
            <Pressable
              key={t.id}
              onPress={() => setTab(t.id)}
              style={[styles.railBtn, tab === t.id && styles.railBtnOn]}>
              <Text style={[styles.railText, tab === t.id && styles.railTextOn]}>{t.label}</Text>
              {t.id === 'requests' && requestCount > 0 ? (
                <View style={styles.badge}>
                  <Text style={styles.badgeText}>{requestCount}</Text>
                </View>
              ) : null}
            </Pressable>
          ))}
        </View>
        <View style={styles.content}>{body()}</View>
      </View>
    </Screen>
  );
}

const styles = StyleSheet.create({
  body: { flex: 1, flexDirection: 'row', gap: 14 },
  rail: { width: 150, gap: 6 },
  railBtn: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'space-between',
    paddingVertical: 10,
    paddingHorizontal: 12,
    borderRadius: 12,
    backgroundColor: UI.panel,
    borderWidth: 1,
    borderColor: UI.border,
  },
  railBtnOn: { borderColor: UI.gold, backgroundColor: UI.panelHi },
  railText: { color: UI.muted, fontFamily: FONTS.semiBold, fontSize: 13 },
  railTextOn: { color: UI.gold },
  badge: { backgroundColor: UI.coral, borderRadius: 9, minWidth: 18, paddingHorizontal: 5, alignItems: 'center' },
  badgeText: { color: '#fff', fontFamily: FONTS.bold, fontSize: 11 },
  content: {
    flex: 1,
    backgroundColor: UI.panel,
    borderRadius: 14,
    borderWidth: 1,
    borderColor: UI.border,
    padding: 12,
  },
  input: {
    backgroundColor: '#0A1430',
    borderWidth: 1,
    borderColor: UI.border,
    borderRadius: 10,
    color: UI.text,
    fontFamily: FONTS.medium,
    fontSize: 13,
    paddingHorizontal: 12,
    paddingVertical: 8,
    marginBottom: 8,
  },
  nameInput: { width: 150, marginBottom: 0, paddingVertical: 4 },
  searchRow: { flexDirection: 'row', alignItems: 'center', gap: 8 },
  note: { color: UI.muted, fontFamily: FONTS.medium, fontSize: 10, marginVertical: 6 },
  row: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: 10,
    paddingVertical: 8,
    borderBottomWidth: 1,
    borderBottomColor: 'rgba(255,255,255,0.06)',
  },
  rowText: { flex: 1 },
  rowName: { color: UI.text, fontFamily: FONTS.bold, fontSize: 14 },
  rowUser: { color: UI.muted, fontFamily: FONTS.medium, fontSize: 12 },
  rowSubLine: { flexDirection: 'row', alignItems: 'center', gap: 6, marginTop: 2 },
  rowSub: { color: UI.text, fontFamily: FONTS.medium, fontSize: 11 },
  rowId: { color: UI.muted, fontFamily: FONTS.medium, fontSize: 10 },
  dot: { width: 8, height: 8, borderRadius: 4 },
  rowActions: { flexDirection: 'row', gap: 6, alignItems: 'center' },
  smallBtn: {
    backgroundColor: UI.gold,
    borderRadius: 14,
    paddingHorizontal: 12,
    paddingVertical: 6,
  },
  smallBtnGhost: { backgroundColor: 'transparent', borderWidth: 1, borderColor: UI.border },
  smallBtnDanger: { backgroundColor: 'rgba(255,122,89,0.18)', borderWidth: 1, borderColor: UI.coral },
  smallBtnText: { color: '#0B1530', fontFamily: FONTS.bold, fontSize: 12 },
  tag: { color: UI.muted, fontFamily: FONTS.semiBold, fontSize: 11 },
  empty: { color: UI.muted, fontFamily: FONTS.medium, fontSize: 13, textAlign: 'center', marginTop: 30 },
  meCard: { alignItems: 'flex-end' },
  meName: { color: UI.gold, fontFamily: FONTS.bold, fontSize: 14 },
  meId: { color: UI.muted, fontFamily: FONTS.medium, fontSize: 11 },
  busyRow: { flexDirection: 'row', alignItems: 'center', gap: 4 },
  busyText: { color: UI.muted, fontFamily: FONTS.medium, fontSize: 10 },
});
