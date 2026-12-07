import React, { useState } from 'react';
import { Pressable, ScrollView, StyleSheet, Text, TextInput, View } from 'react-native';
import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import { GameIcon, type GameIconName } from '../components/art/GameIcon';
import { GoldButton, IconBadge, Panel, Screen, ScreenHeader, UI } from '../components/ui/Premium';
import { ENDPOINTS } from '../config/endpoints';
import type { MainStackParamList } from '../navigation/types';
import { soundManager } from '../services/soundManager';
import { useAppStore } from '../store/useAppStore';
import { FONTS } from '../theme/tokens';

type Props = NativeStackScreenProps<MainStackParamList, 'Settings'>;

/** Big tappable tile with an icon that lights up when on. */
function ToggleTile({
  on,
  iconOn,
  iconOff,
  label,
  onPress,
}: {
  on: boolean;
  iconOn: GameIconName;
  iconOff: GameIconName;
  label: string;
  onPress: () => void;
}) {
  return (
    <Pressable onPress={onPress} style={({ pressed }) => [styles.toggleTile, on && styles.toggleOn, pressed && styles.pressed]}>
      <IconBadge
        name={on ? iconOn : iconOff}
        size={46}
        from={on ? '#1C8C83' : '#1C2B57'}
        to={on ? '#0B3B3C' : '#0B1530'}
        color={on ? '#FFFFFF' : UI.muted}
        ring={on ? UI.teal : UI.border}
      />
      <Text style={styles.toggleLabel}>{label}</Text>
      <View style={[styles.switchTrack, on && styles.switchTrackOn]}>
        <View style={[styles.switchKnob, on && styles.switchKnobOn]} />
      </View>
    </Pressable>
  );
}

export function SettingsScreen({ navigation }: Props) {
  const soundEnabled = useAppStore(s => s.soundEnabled);
  const setSoundEnabled = useAppStore(s => s.setSoundEnabled);
  const vibrationEnabled = useAppStore(s => s.vibrationEnabled);
  const setVibrationEnabled = useAppStore(s => s.setVibrationEnabled);
  const dropAfterMoves = useAppStore(s => s.dropAfterMoves);
  const setDropAfterMoves = useAppStore(s => s.setDropAfterMoves);
  const serverHost = useAppStore(s => s.serverHost);
  const setServerHost = useAppStore(s => s.setServerHost);
  const [hostDraft, setHostDraft] = useState(serverHost);
  const [serverStatus, setServerStatus] = useState<{ ok: boolean; text: string } | null>(null);

  const testServer = async () => {
    setServerHost(hostDraft);
    setServerStatus({ ok: true, text: 'Checking…' });
    const controller = new AbortController();
    const timer = setTimeout(() => controller.abort(), 4000);
    try {
      const res = await fetch(`${ENDPOINTS.apiBaseUrl}/health`, { signal: controller.signal });
      setServerStatus(
        res.ok
          ? { ok: true, text: 'Connected. Log out and back in to play online.' }
          : { ok: false, text: `Server error ${res.status}` },
      );
    } catch {
      setServerStatus({ ok: false, text: 'Not reachable. Same Wi-Fi? Server running? Firewall?' });
    } finally {
      clearTimeout(timer);
    }
  };

  return (
    <Screen testID="route-Settings">
      <ScreenHeader title="Settings" subtitle="Sound, vibration & connection" onBack={() => navigation.goBack()} />
      <ScrollView contentContainerStyle={styles.body} showsVerticalScrollIndicator={false}>
        <View style={styles.row}>
          <View style={styles.toggles}>
            <ToggleTile
              on={soundEnabled}
              iconOn="sound"
              iconOff="mute"
              label="Sound"
              onPress={() => setSoundEnabled(!soundEnabled)}
            />
            <ToggleTile
              on={vibrationEnabled}
              iconOn="vibrate"
              iconOff="vibrate"
              label="Vibration"
              onPress={() => {
                const v = !vibrationEnabled;
                setVibrationEnabled(v);
                if (v) soundManager.haptic(25);
              }}
            />
            <Pressable
              style={({ pressed }) => [styles.toggleTile, pressed && styles.pressed]}
              onPress={() => setDropAfterMoves(dropAfterMoves === 3 ? 1 : ((dropAfterMoves + 1) as 1 | 2 | 3))}>
              <IconBadge name="timer" size={46} />
              <Text style={styles.toggleLabel}>Auto-drop</Text>
              <View style={styles.dots}>
                {[1, 2, 3].map(n => (
                  <View key={n} style={[styles.dot, n <= dropAfterMoves && styles.dotOn]} />
                ))}
              </View>
              <Text style={styles.dropHint}>
                after {dropAfterMoves} missed {dropAfterMoves > 1 ? 'turns' : 'turn'}
              </Text>
            </Pressable>
          </View>

          <Panel style={styles.serverPanel}>
            <View style={styles.panelHead}>
              <GameIcon name="server" size={16} color={UI.gold} />
              <Text style={styles.panelTitle}>Game Server</Text>
            </View>
            <TextInput
              style={styles.serverInput}
              value={hostDraft}
              onChangeText={setHostDraft}
              autoCapitalize="none"
              autoCorrect={false}
              placeholder="192.168.1.17:4100"
              placeholderTextColor="#64748B"
            />
            <GoldButton label="Save & Test" icon="check" onPress={testServer} />
            {serverStatus ? (
              <Text style={[styles.serverStatus, { color: serverStatus.ok ? UI.green : UI.coral }]}>
                {serverStatus.text}
              </Text>
            ) : null}
          </Panel>
        </View>

      </ScrollView>
    </Screen>
  );
}

const styles = StyleSheet.create({
  body: { gap: 12, paddingBottom: 12 },
  row: { flexDirection: 'row', gap: 12 },
  toggles: { flex: 1.4, flexDirection: 'row', gap: 10 },
  toggleTile: {
    flex: 1,
    alignItems: 'center',
    gap: 6,
    backgroundColor: 'rgba(15,26,56,0.92)',
    borderRadius: 18,
    borderWidth: 1,
    borderColor: UI.border,
    paddingVertical: 14,
  },
  toggleOn: { borderColor: 'rgba(45,212,191,0.55)' },
  toggleLabel: { color: UI.text, fontFamily: FONTS.bold, fontSize: 13 },
  switchTrack: { width: 38, height: 20, borderRadius: 10, backgroundColor: '#1C2B57', padding: 2 },
  switchTrackOn: { backgroundColor: UI.teal },
  switchKnob: { width: 16, height: 16, borderRadius: 8, backgroundColor: '#FFFFFF' },
  switchKnobOn: { transform: [{ translateX: 18 }] },
  dots: { flexDirection: 'row', gap: 4 },
  dot: { width: 10, height: 10, borderRadius: 5, backgroundColor: '#1C2B57' },
  dotOn: { backgroundColor: UI.gold },
  dropHint: { color: UI.muted, fontFamily: FONTS.medium, fontSize: 10 },
  serverPanel: { flex: 1, gap: 8 },
  panelHead: { flexDirection: 'row', alignItems: 'center', gap: 6, marginBottom: 6 },
  panelTitle: { color: UI.text, fontFamily: FONTS.bold, fontSize: 14 },
  serverInput: {
    height: 40,
    backgroundColor: '#0B1530',
    borderRadius: 12,
    borderWidth: 1,
    borderColor: UI.border,
    color: UI.text,
    fontFamily: FONTS.semiBold,
    paddingHorizontal: 12,
  },
  serverStatus: { fontFamily: FONTS.semiBold, fontSize: 11 },
  themeRow: { flexDirection: 'row', gap: 10 },
  themeChip: {
    flex: 1,
    alignItems: 'center',
    gap: 8,
    backgroundColor: 'rgba(255,255,255,0.04)',
    borderRadius: 14,
    borderWidth: 1.5,
    borderColor: 'transparent',
    paddingVertical: 10,
  },
  themeActive: { borderColor: UI.gold, backgroundColor: 'rgba(232,184,74,0.10)' },
  previewPair: { flexDirection: 'row', alignItems: 'flex-end' },
  previewBack: { transform: [{ rotate: '-10deg' }], marginRight: -18 },
  previewFront: { transform: [{ rotate: '10deg' }], marginLeft: -18 },
  themeLabelRow: { flexDirection: 'row', alignItems: 'center', gap: 4 },
  themeText: { color: UI.text, fontFamily: FONTS.bold, fontSize: 12 },
  pressed: { transform: [{ scale: 0.97 }] },
});
