import React from 'react';
import { Pressable, StyleSheet, Switch, Text, View } from 'react-native';
import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import { SafeAreaView } from 'react-native-safe-area-context';
import { PlayingCard } from '../components/PlayingCard';
import type { MainStackParamList } from '../navigation/types';
import { soundManager } from '../services/soundManager';
import { useAppStore } from '../store/useAppStore';
import { CARD_THEMES, COLORS, FONTS, REA_COLORS, type CardThemeId } from '../theme/tokens';

type Props = NativeStackScreenProps<MainStackParamList, 'Settings'>;

export function SettingsScreen({ navigation }: Props) {
  const cardTheme = useAppStore(s => s.cardTheme);
  const setCardTheme = useAppStore(s => s.setCardTheme);
  const soundEnabled = useAppStore(s => s.soundEnabled);
  const setSoundEnabled = useAppStore(s => s.setSoundEnabled);
  const vibrationEnabled = useAppStore(s => s.vibrationEnabled);
  const setVibrationEnabled = useAppStore(s => s.setVibrationEnabled);
  const dropAfterMoves = useAppStore(s => s.dropAfterMoves);
  const setDropAfterMoves = useAppStore(s => s.setDropAfterMoves);

  return (
    <SafeAreaView style={styles.container}>
      <View style={styles.card} testID="route-Settings">
        <Text style={styles.title}>Settings</Text>
        <View style={styles.toggleRow}>
          <Text style={styles.label}>Sound on</Text>
          <Switch
            value={soundEnabled}
            onValueChange={v => {
              setSoundEnabled(v);
            }}
          />
        </View>
        <View style={styles.toggleRow}>
          <Text style={styles.label}>Vibration on</Text>
          <Switch
            value={vibrationEnabled}
            onValueChange={v => {
              setVibrationEnabled(v);
              if (v) soundManager.haptic(25);
            }}
          />
        </View>
        <Text style={styles.label}>Card Theme</Text>
        <View style={styles.themeRow}>
          {(Object.keys(CARD_THEMES) as CardThemeId[]).map(id => (
            <Pressable
              key={id}
              style={[
                styles.themeChip,
                cardTheme === id && styles.themeActive,
              ]}
              onPress={() => {
                setCardTheme(id);
              }}>
              <View style={styles.previewPair}>
                <PlayingCard suit="spades" rank="A" themeId={id} width={36} height={50} />
                <PlayingCard suit="hearts" rank="K" faceDown themeId={id} width={36} height={50} />
              </View>
              <View style={styles.themeLabelRow}>
                <Text style={styles.themeText}>{CARD_THEMES[id].label}</Text>
                {cardTheme === id ? <Text style={styles.yellowTick}>✓</Text> : null}
              </View>
            </Pressable>
          ))}
        </View>

        <View style={styles.disconnectionBox}>
          <Text style={styles.label}>Disconnection Preferences</Text>
          <Pressable
            style={styles.dropOffBtn}
            onPress={() => {
              setDropAfterMoves(dropAfterMoves === 3 ? 1 : ((dropAfterMoves + 1) as 1 | 2 | 3));
            }}>
            <Text style={styles.dropOffText}>
              Drop after {dropAfterMoves} missed {dropAfterMoves > 1 ? 'moves' : 'move'} ▾
            </Text>
          </Pressable>
        </View>
        <Pressable
          style={styles.back}
          onPress={() => navigation.goBack()}>
          <Text style={styles.backText}>Done</Text>
        </Pressable>
      </View>
    </SafeAreaView>
  );
}

const styles = StyleSheet.create({
  container: { flex: 1, backgroundColor: COLORS.brandDark, padding: 20, justifyContent: 'center' },
  card: { backgroundColor: COLORS.authCard, borderRadius: 16, padding: 18, gap: 12 },
  title: { color: COLORS.ctaGoldBright, fontFamily: FONTS.bold, fontSize: 18 },
  toggleRow: { flexDirection: 'row', justifyContent: 'space-between', alignItems: 'center' },
  label: { color: '#FFFFFF', fontFamily: FONTS.semiBold, fontSize: 14 },
  themeRow: { flexDirection: 'row', gap: 10, flexWrap: 'wrap' },
  themeChip: {
    backgroundColor: 'rgba(255,255,255,0.06)',
    paddingHorizontal: 10,
    paddingVertical: 8,
    borderRadius: 10,
    borderWidth: 2,
    borderColor: 'transparent',
    alignItems: 'center',
    gap: 6,
  },
  themeActive: { borderColor: COLORS.ctaGoldBright, backgroundColor: 'rgba(229,169,26,0.12)' },
  previewPair: { flexDirection: 'row', alignItems: 'center' },
  themeLabelRow: { flexDirection: 'row', alignItems: 'center', gap: 4 },
  themeText: { color: '#FFFFFF', fontFamily: FONTS.bold, fontSize: 11 },
  yellowTick: { color: REA_COLORS.primary1, fontFamily: FONTS.bold, fontSize: 12 },
  disconnectionBox: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'center',
    paddingTop: 6,
    borderTopWidth: 1,
    borderTopColor: 'rgba(255,255,255,0.1)',
  },
  dropOffBtn: {
    backgroundColor: REA_COLORS.accent1,
    borderWidth: 1,
    borderColor: 'rgba(255,255,255,0.2)',
    borderRadius: 8,
    paddingHorizontal: 10,
    paddingVertical: 6,
  },
  dropOffText: { color: REA_COLORS.secondary1, fontFamily: FONTS.semiBold, fontSize: 12 },
  back: {
    alignSelf: 'flex-start',
    backgroundColor: COLORS.ctaGreen,
    paddingHorizontal: 18,
    paddingVertical: 10,
    borderRadius: 8,
  },
  backText: { color: '#FFFFFF', fontFamily: FONTS.bold, fontSize: 12 },
});
