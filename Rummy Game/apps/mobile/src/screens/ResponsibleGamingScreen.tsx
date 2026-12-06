import React, { useState } from 'react';
import { Pressable, StyleSheet, Text, TextInput, View } from 'react-native';
import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import { SafeAreaView } from 'react-native-safe-area-context';
import type { MainStackParamList } from '../navigation/types';
import { apiRequest } from '../services/apiClient';
import { useAppStore } from '../store/useAppStore';
import { COLORS } from '../theme/tokens';

type Props = NativeStackScreenProps<MainStackParamList, 'ResponsibleGaming'>;

export function ResponsibleGamingScreen({ navigation }: Props) {
  const [dailyLimitInr, setDailyLimitInr] = useState('5000');
  const [sessionMins, setSessionMins] = useState('120');
  const [msg, setMsg] = useState<string | null>(null);
  const token = useAppStore(s => s.token);

  const updateControls = async (payload: Record<string, unknown>, label: string) => {
    setMsg(null);
    try {
      await apiRequest('/responsible-gaming', {
        method: 'POST',
        token,
        body: payload,
      });
      setMsg(`${label} saved and enforced on server.`);
    } catch (err) {
      setMsg(err instanceof Error ? err.message : 'Unable to update controls');
    }
  };

  return (
    <SafeAreaView style={styles.container}>
      <View style={styles.card} testID="route-ResponsibleGaming">
        <Text style={styles.title}>Responsible Gaming Controls</Text>
        <View style={styles.row}>
          <TextInput
            style={styles.input}
            keyboardType="numeric"
            value={dailyLimitInr}
            onChangeText={setDailyLimitInr}
            placeholder="Daily Deposit Limit (INR)"
            placeholderTextColor={COLORS.textMuted}
          />
          <TextInput
            style={styles.input}
            keyboardType="numeric"
            value={sessionMins}
            onChangeText={setSessionMins}
            placeholder="Session Limit (Mins)"
            placeholderTextColor={COLORS.textMuted}
          />
        </View>
        {msg ? <Text style={styles.msg}>{msg}</Text> : null}
        <View style={styles.row}>
          <Pressable
            style={styles.ctaGreen}
            onPress={() =>
              updateControls(
                {
                  dailyDepositLimitPaise: Number(dailyLimitInr) * 100,
                  sessionLimitMinutes: Number(sessionMins),
                },
                'Limits',
              )
            }>
            <Text style={styles.btnText}>Save Limits</Text>
          </Pressable>
          <Pressable
            style={styles.ctaGold}
            onPress={() => updateControls({ coolingOffHours: 24 }, '24h Cooling-Off')}>
            <Text style={styles.darkText}>24h Cool-Off</Text>
          </Pressable>
          <Pressable
            style={styles.ctaRed}
            onPress={() => updateControls({ selfExcludeDays: 30 }, '30-Day Self-Exclusion')}>
            <Text style={styles.btnText}>Self-Exclude 30d</Text>
          </Pressable>
          <Pressable style={styles.back} onPress={() => navigation.goBack()}>
            <Text style={styles.btnText}>Back</Text>
          </Pressable>
        </View>
      </View>
    </SafeAreaView>
  );
}

const styles = StyleSheet.create({
  container: { flex: 1, backgroundColor: COLORS.brandDark, padding: 20, justifyContent: 'center' },
  card: { backgroundColor: COLORS.authCard, borderRadius: 16, padding: 18, gap: 12 },
  title: { color: COLORS.ctaGold, fontSize: 18, fontWeight: '800' },
  row: { flexDirection: 'row', gap: 10 },
  input: { flex: 1, backgroundColor: '#0E1218', borderRadius: 8, paddingHorizontal: 12, height: 42, color: '#FFFFFF' },
  msg: { color: '#FDE68A', fontSize: 12 },
  ctaGreen: { backgroundColor: COLORS.ctaGreen, paddingHorizontal: 14, paddingVertical: 10, borderRadius: 8 },
  ctaGold: { backgroundColor: COLORS.ctaGold, paddingHorizontal: 14, paddingVertical: 10, borderRadius: 8 },
  ctaRed: { backgroundColor: COLORS.dangerRed, paddingHorizontal: 14, paddingVertical: 10, borderRadius: 8 },
  back: { backgroundColor: 'rgba(255,255,255,0.12)', paddingHorizontal: 14, paddingVertical: 10, borderRadius: 8 },
  btnText: { color: '#FFFFFF', fontWeight: '800', fontSize: 12 },
  darkText: { color: '#111827', fontWeight: '800', fontSize: 12 },
});
