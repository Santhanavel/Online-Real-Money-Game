import React, { useEffect, useRef, useState } from 'react';
import { Animated, Easing, Modal, Pressable, StyleSheet, Text, View } from 'react-native';
import { FONTS } from '../theme/tokens';

interface Props {
  visible: boolean;
  soundEnabled: boolean;
  vibrationEnabled: boolean;
  dropAfterMoves: 1 | 2 | 3;
  onToggleSound: () => void;
  onToggleVibration: () => void;
  onCycleDropAfter: () => void;
  onClose: () => void;
}

const DRAWER_W = 320;

/** In-game settings: a drawer that slides in from the left, closed with ✕ or a tap outside. */
export function GameSettingsDrawer({
  visible,
  soundEnabled,
  vibrationEnabled,
  dropAfterMoves,
  onToggleSound,
  onToggleVibration,
  onCycleDropAfter,
  onClose,
}: Props) {
  const slide = useRef(new Animated.Value(0)).current;
  const [mounted, setMounted] = useState(visible);

  useEffect(() => {
    if (visible) setMounted(true);
    Animated.timing(slide, {
      toValue: visible ? 1 : 0,
      duration: 220,
      easing: Easing.out(Easing.cubic),
      useNativeDriver: true,
    }).start(({ finished }) => {
      if (finished && !visible) setMounted(false);
    });
  }, [slide, visible]);

  if (!mounted) return null;

  return (
    <Modal visible transparent animationType="none" onRequestClose={onClose}>
      <View style={styles.overlay}>
        <Animated.View
          style={[
            styles.drawer,
            { transform: [{ translateX: slide.interpolate({ inputRange: [0, 1], outputRange: [-DRAWER_W, 0] }) }] },
          ]}>
          <View style={styles.header}>
            <Pressable style={styles.closeBtn} onPress={onClose} hitSlop={10}>
              <Text style={styles.closeText}>✕</Text>
            </Pressable>
            <Text style={styles.title}>Game Settings</Text>
          </View>

          <Row label="Sound" value={soundEnabled} onPress={onToggleSound} />
          <Row label="Vibration" value={vibrationEnabled} onPress={onToggleVibration} />
          <Pressable style={styles.row} onPress={onCycleDropAfter}>
            <Text style={styles.rowLabel}>Auto-drop after missed moves</Text>
            <View style={styles.valuePill}>
              <Text style={styles.valueText}>{dropAfterMoves}</Text>
            </View>
          </Pressable>
          <Text style={styles.hint}>Tap a row to change it.</Text>
        </Animated.View>
        <Pressable style={styles.backdrop} onPress={onClose} />
      </View>
    </Modal>
  );
}

function Row({ label, value, onPress }: { label: string; value: boolean; onPress: () => void }) {
  return (
    <Pressable style={styles.row} onPress={onPress}>
      <Text style={styles.rowLabel}>{label}</Text>
      <View style={[styles.switch, value && styles.switchOn]}>
        <View style={[styles.knob, value && styles.knobOn]} />
      </View>
    </Pressable>
  );
}

const styles = StyleSheet.create({
  overlay: { flex: 1, flexDirection: 'row', backgroundColor: 'rgba(0,0,0,0.55)' },
  backdrop: { flex: 1 },
  drawer: {
    width: DRAWER_W,
    height: '100%',
    backgroundColor: '#0F1C40',
    borderTopRightRadius: 14,
    borderBottomRightRadius: 14,
    borderRightWidth: 1.5,
    borderColor: '#B8923A',
    paddingHorizontal: 16,
    paddingVertical: 12,
    gap: 10,
  },
  header: { flexDirection: 'row', alignItems: 'center', gap: 12, marginBottom: 4 },
  closeBtn: { padding: 4 },
  closeText: { color: '#FFFFFF', fontSize: 16, fontWeight: '700' },
  title: { color: '#FFE08A', fontFamily: FONTS.bold, fontSize: 15 },
  row: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'space-between',
    backgroundColor: 'rgba(255,255,255,0.06)',
    borderRadius: 10,
    paddingHorizontal: 12,
    paddingVertical: 10,
  },
  rowLabel: { color: '#FFFFFF', fontFamily: FONTS.semiBold, fontSize: 13, flexShrink: 1 },
  switch: {
    width: 40,
    height: 22,
    borderRadius: 11,
    backgroundColor: 'rgba(255,255,255,0.18)',
    padding: 2,
    justifyContent: 'center',
  },
  switchOn: { backgroundColor: '#E8B84A' },
  knob: { width: 18, height: 18, borderRadius: 9, backgroundColor: '#FFFFFF' },
  knobOn: { alignSelf: 'flex-end' },
  valuePill: {
    minWidth: 30,
    paddingHorizontal: 10,
    paddingVertical: 3,
    borderRadius: 12,
    backgroundColor: '#E8B84A',
    alignItems: 'center',
  },
  valueText: { color: '#1A1205', fontFamily: FONTS.bold, fontSize: 13 },
  hint: { color: '#94A3B8', fontFamily: FONTS.medium, fontSize: 11 },
});
