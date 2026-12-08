import React, { useState } from 'react';
import { Pressable, StyleSheet, Text, TextInput, View } from 'react-native';
import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import { GameIcon, type GameIconName } from '../components/art/GameIcon';
import { showDialog } from '../components/ui/AppDialog';
import { Screen, ScreenHeader, UI } from '../components/ui/Premium';
import type { MainStackParamList } from '../navigation/types';
import { onlineMultiplayerClient } from '../services/onlineMultiplayerClient';
import { openOnlineTable } from '../services/onlineEntry';
import { inrOf, POOL_LABEL, socialApi } from '../services/socialApi';
import { refreshWallet } from '../services/walletSync';
import { useAppStore } from '../store/useAppStore';
import { FONTS } from '../theme/tokens';

type Props = NativeStackScreenProps<MainStackParamList, 'MatchType'>;

function OptionCard({
  icon,
  title,
  text,
  cta,
  onPress,
  busy,
}: {
  icon: GameIconName;
  title: string;
  text: string;
  cta: string;
  onPress: () => void;
  busy?: boolean;
}) {
  return (
    <Pressable
      disabled={busy}
      onPress={onPress}
      style={({ pressed }) => [styles.card, pressed && { transform: [{ scale: 0.98 }] }, busy && { opacity: 0.6 }]}>
      <View style={styles.cardIcon}>
        <GameIcon name={icon} size={30} color={UI.gold} />
      </View>
      <Text style={styles.cardTitle}>{title}</Text>
      <Text style={styles.cardText}>{text}</Text>
      <View style={styles.cardCta}>
        <Text style={styles.cardCtaText}>{busy ? 'Please wait…' : cta}</Text>
      </View>
    </Pressable>
  );
}

export function MatchTypeScreen({ navigation, route }: Props) {
  const { mode, maxPlayers, entryFeePaise } = route.params;
  const token = useAppStore(s => s.token) ?? '';
  const [busy, setBusy] = useState<'friends' | 'code' | null>(null);
  const [code, setCode] = useState('');

  const tableLine = `${POOL_LABEL[mode]} · ${maxPlayers} Players · Entry ${inrOf(entryFeePaise)}`;

  const playWithFriends = async () => {
    setBusy('friends');
    try {
      const res = await socialApi.createFriendTable(token, { mode, maxPlayers, entryFeePaise });
      refreshWallet();
      onlineMultiplayerClient.connect(token);
      navigation.replace('FriendTable', { tableId: res.state.config.tableId });
    } catch (e) {
      showDialog('Play with Friends', e instanceof Error ? e.message : 'Could not create the table');
    } finally {
      setBusy(null);
    }
  };

  const joinByCode = async () => {
    const c = code.trim().toUpperCase();
    if (c.length < 4) {
      showDialog('Room Code', 'Enter the room code shared by your friend.');
      return;
    }
    setBusy('code');
    try {
      const res = await onlineMultiplayerClient.joinPrivateTable(token, c);
      refreshWallet();
      if (res.state.config.isFriendTable) {
        navigation.replace('FriendTable', { tableId: res.state.config.tableId });
      } else {
        openOnlineTable(navigation, res.state, { replace: true });
      }
    } catch (e) {
      showDialog('Room Code', e instanceof Error ? e.message : 'Could not join this room');
    } finally {
      setBusy(null);
    }
  };

  return (
    <Screen>
      <ScreenHeader title="How do you want to play?" subtitle={tableLine} onBack={() => navigation.goBack()} />
      <View style={styles.row}>
        <OptionCard
          icon="user"
          title="Play with Friends"
          text={`Invite up to ${maxPlayers - 1} friend${maxPlayers - 1 === 1 ? '' : 's'} to a private table. You see who accepts, declines or doesn't answer.`}
          cta="Invite Friends"
          busy={busy === 'friends'}
          onPress={playWithFriends}
        />
        <OptionCard
          icon="cards"
          title="Auto Matchmaking"
          text="We find random players for this same table. You can cancel any time before the match is found."
          cta="Find Players"
          onPress={() => navigation.replace('MatchmakingSearch', { mode, maxPlayers, entryFeePaise })}
        />
        <View style={[styles.card, styles.codeCard]}>
          <View style={styles.cardIcon}>
            <GameIcon name="idCard" size={28} color={UI.gold} />
          </View>
          <Text style={styles.cardTitle}>Join with Room Code</Text>
          <Text style={styles.cardText}>Got a code from a friend? Enter it to join their table.</Text>
          <TextInput
            style={styles.codeInput}
            value={code}
            onChangeText={t => setCode(t.toUpperCase())}
            placeholder="ROOM CODE"
            placeholderTextColor={UI.muted}
            autoCapitalize="characters"
            maxLength={12}
          />
          <Pressable disabled={busy === 'code'} onPress={joinByCode} style={styles.cardCta}>
            <Text style={styles.cardCtaText}>{busy === 'code' ? 'Joining…' : 'Join Room'}</Text>
          </Pressable>
        </View>
      </View>
      {entryFeePaise > 0 ? (
        <Text style={styles.foot}>
          Cash table: entry {inrOf(entryFeePaise)} is held from your wallet when you take a seat. Friend tables follow the
          same eligibility rules and are reviewed for fair play.
        </Text>
      ) : (
        <Text style={styles.foot}>Free table: no entry fee and no cash winnings.</Text>
      )}
    </Screen>
  );
}

const styles = StyleSheet.create({
  row: { flex: 1, flexDirection: 'row', gap: 14, alignItems: 'stretch' },
  card: {
    flex: 1,
    backgroundColor: UI.panel,
    borderRadius: 18,
    borderWidth: 1.5,
    borderColor: 'rgba(232,184,74,0.45)',
    padding: 16,
    alignItems: 'center',
    justifyContent: 'space-between',
  },
  codeCard: { borderColor: UI.border },
  cardIcon: {
    width: 56,
    height: 56,
    borderRadius: 28,
    backgroundColor: '#16244A',
    alignItems: 'center',
    justifyContent: 'center',
    borderWidth: 1,
    borderColor: 'rgba(232,184,74,0.6)',
  },
  cardTitle: { color: UI.text, fontFamily: FONTS.bold, fontSize: 17, marginTop: 6 },
  cardText: { color: UI.muted, fontFamily: FONTS.medium, fontSize: 12, textAlign: 'center', lineHeight: 17 },
  cardCta: {
    backgroundColor: UI.gold,
    borderRadius: 18,
    paddingVertical: 9,
    paddingHorizontal: 22,
    alignSelf: 'stretch',
    alignItems: 'center',
  },
  cardCtaText: { color: '#0B1530', fontFamily: FONTS.bold, fontSize: 14 },
  codeInput: {
    alignSelf: 'stretch',
    backgroundColor: '#0A1430',
    borderRadius: 10,
    borderWidth: 1,
    borderColor: UI.border,
    color: UI.gold,
    fontFamily: FONTS.bold,
    fontSize: 18,
    letterSpacing: 4,
    textAlign: 'center',
    paddingVertical: 6,
  },
  foot: { color: UI.muted, fontFamily: FONTS.medium, fontSize: 11, textAlign: 'center', marginTop: 8 },
});
