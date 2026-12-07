import React, { useState } from 'react';
import { Alert, Pressable, StyleSheet, Text, View } from 'react-native';
import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import { GameIcon, type GameIconName } from '../components/art/GameIcon';
import { GoldButton, IconBadge, Panel, Screen, ScreenHeader, UI } from '../components/ui/Premium';
import type { MainStackParamList } from '../navigation/types';
import { apiRequest } from '../services/apiClient';
import { OFFLINE_TOKEN } from '../services/walletSync';
import { useAppStore } from '../store/useAppStore';
import { FONTS } from '../theme/tokens';

type Props = NativeStackScreenProps<MainStackParamList, 'ResponsibleGaming'>;

const DAILY_LIMITS = [1000, 2000, 5000, 10000];
const SESSION_LIMITS = [30, 60, 120, 180];

const BREAKS: { icon: GameIconName; title: string; sub: string; color: string; payload: Record<string, number> }[] = [
  { icon: 'timer', title: 'Take a 24h break', sub: 'Pause play until tomorrow', color: UI.gold, payload: { coolingOffHours: 24 } },
  { icon: 'history', title: '7-day break', sub: 'A week away from tables', color: '#5BC0EB', payload: { coolingOffHours: 168 } },
  { icon: 'shield', title: 'Self-exclude 30 days', sub: 'Lock your account for a month', color: UI.coral, payload: { selfExcludeDays: 30 } },
];

function ChoiceRow<T extends number>({
  values,
  value,
  onChange,
  format,
}: {
  values: T[];
  value: T;
  onChange: (v: T) => void;
  format: (v: T) => string;
}) {
  return (
    <View style={styles.choiceRow}>
      {values.map(v => {
        const on = v === value;
        return (
          <Pressable key={v} onPress={() => onChange(v)} style={[styles.choice, on && styles.choiceOn]}>
            <Text style={[styles.choiceText, on && styles.choiceTextOn]}>{format(v)}</Text>
          </Pressable>
        );
      })}
    </View>
  );
}

export function ResponsibleGamingScreen({ navigation }: Props) {
  const token = useAppStore(s => s.token);
  const [dailyLimit, setDailyLimit] = useState(5000);
  const [sessionMins, setSessionMins] = useState(120);
  const [msg, setMsg] = useState<{ ok: boolean; text: string } | null>(null);

  const send = async (payload: Record<string, unknown>, label: string) => {
    setMsg(null);
    try {
      if (token && token !== OFFLINE_TOKEN) {
        await apiRequest('/responsible-gaming', { method: 'POST', token, body: payload });
      }
      setMsg({ ok: true, text: `${label} saved.` });
    } catch (err) {
      setMsg({ ok: false, text: err instanceof Error ? err.message : 'Unable to save' });
    }
  };

  const confirmBreak = (b: (typeof BREAKS)[number]) =>
    Alert.alert(b.title, 'You will not be able to join tables during this time. Continue?', [
      { text: 'Cancel', style: 'cancel' },
      { text: 'Yes, start', style: 'destructive', onPress: () => send(b.payload, b.title) },
    ]);

  return (
    <Screen testID="route-ResponsibleGaming">
      <ScreenHeader title="Play Safe" subtitle="Stay in control of your time and money" onBack={() => navigation.goBack()} />
      <View style={styles.row}>
        <Panel style={styles.limits}>
          <View style={styles.limitBlock}>
            <View style={styles.limitHead}>
              <IconBadge name="coins" size={34} />
              <View>
                <Text style={styles.limitTitle}>Daily add-cash limit</Text>
                <Text style={styles.limitSub}>Max you can add in one day</Text>
              </View>
            </View>
            <ChoiceRow values={DAILY_LIMITS} value={dailyLimit} onChange={setDailyLimit} format={v => `₹${v.toLocaleString('en-IN')}`} />
          </View>
          <View style={styles.limitBlock}>
            <View style={styles.limitHead}>
              <IconBadge name="timer" size={34} color={UI.teal} ring={UI.teal} />
              <View>
                <Text style={styles.limitTitle}>Session reminder</Text>
                <Text style={styles.limitSub}>We nudge you after this long</Text>
              </View>
            </View>
            <ChoiceRow
              values={SESSION_LIMITS}
              value={sessionMins}
              onChange={setSessionMins}
              format={v => (v < 60 ? `${v} min` : `${v / 60} hr`)}
            />
          </View>
          <GoldButton
            label="Save limits"
            icon="check"
            onPress={() => send({ dailyDepositLimitPaise: dailyLimit * 100, sessionLimitMinutes: sessionMins }, 'Limits')}
          />
          {msg ? (
            <Text style={[styles.msg, { color: msg.ok ? UI.green : UI.coral }]}>{msg.text}</Text>
          ) : null}
        </Panel>

        <View style={styles.breaks}>
          {BREAKS.map(b => (
            <Pressable key={b.title} style={({ pressed }) => [styles.breakTile, pressed && styles.pressed]} onPress={() => confirmBreak(b)}>
              <IconBadge name={b.icon} size={44} color={b.color} ring={b.color} />
              <View style={styles.flex}>
                <Text style={styles.limitTitle}>{b.title}</Text>
                <Text style={styles.limitSub}>{b.sub}</Text>
              </View>
              <View style={styles.chev}>
                <GameIcon name="back" size={14} color={UI.muted} />
              </View>
            </Pressable>
          ))}
        </View>
      </View>
    </Screen>
  );
}

const styles = StyleSheet.create({
  flex: { flex: 1 },
  row: { flex: 1, flexDirection: 'row', gap: 14 },
  limits: { flex: 1.2, gap: 12, justifyContent: 'center' },
  limitBlock: { gap: 8 },
  limitHead: { flexDirection: 'row', alignItems: 'center', gap: 10 },
  limitTitle: { color: UI.text, fontFamily: FONTS.bold, fontSize: 14 },
  limitSub: { color: UI.muted, fontFamily: FONTS.medium, fontSize: 11 },
  choiceRow: { flexDirection: 'row', gap: 8 },
  choice: {
    flex: 1,
    alignItems: 'center',
    borderRadius: 12,
    borderWidth: 1,
    borderColor: UI.border,
    backgroundColor: 'rgba(255,255,255,0.05)',
    paddingVertical: 8,
  },
  choiceOn: { borderColor: UI.gold, backgroundColor: 'rgba(232,184,74,0.15)' },
  choiceText: { color: UI.muted, fontFamily: FONTS.bold, fontSize: 13 },
  choiceTextOn: { color: UI.gold },
  msg: { fontFamily: FONTS.semiBold, fontSize: 12 },
  breaks: { flex: 1, gap: 10, justifyContent: 'center' },
  breakTile: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: 12,
    backgroundColor: 'rgba(15,26,56,0.92)',
    borderRadius: 18,
    borderWidth: 1,
    borderColor: UI.border,
    padding: 14,
  },
  chev: { transform: [{ rotate: "180deg" }] },
  pressed: { transform: [{ scale: 0.98 }], opacity: 0.9 },
});
