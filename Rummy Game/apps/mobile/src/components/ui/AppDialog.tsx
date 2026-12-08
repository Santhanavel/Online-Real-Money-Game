/**
 * RummyLife themed dialog. Drop-in replacement for Alert.alert:
 *   showDialog('Title', 'Message', [{ text: 'OK', onPress }], { icon: 'coins' })
 * Render <AppDialogHost /> once at the app root.
 */
import React, { useEffect, useRef } from 'react';
import { Animated, Modal, Pressable, StyleSheet, Text, View } from 'react-native';
import { create } from 'zustand';
import { GameIcon, type GameIconName } from '../art/GameIcon';
import { IconBadge, UI } from './Premium';
import { FONTS } from '../../theme/tokens';

export interface DialogButton {
  text: string;
  style?: 'default' | 'cancel' | 'destructive';
  onPress?: () => void;
}

interface DialogState {
  visible: boolean;
  title: string;
  message?: string;
  icon?: GameIconName;
  tone: 'gold' | 'danger' | 'info';
  buttons: DialogButton[];
}

const useDialog = create<DialogState>(() => ({
  visible: false,
  title: '',
  tone: 'gold',
  buttons: [],
}));

export function showDialog(
  title: string,
  message?: string,
  buttons: DialogButton[] = [{ text: 'OK' }],
  opts: { icon?: GameIconName; tone?: DialogState['tone'] } = {},
) {
  const tone = opts.tone ?? (buttons.some(b => b.style === 'destructive') ? 'danger' : 'gold');
  useDialog.setState({
    visible: true,
    title,
    message,
    buttons: buttons.length ? buttons : [{ text: 'OK' }],
    icon: opts.icon ?? (tone === 'danger' ? 'leave' : 'help'),
    tone,
  });
}

const TONE = {
  gold: { ring: UI.gold, from: '#3B2A0A', to: '#0B1530', color: UI.gold },
  danger: { ring: UI.coral, from: '#4A1A12', to: '#0B1530', color: UI.coral },
  info: { ring: UI.teal, from: '#0F4C5C', to: '#0B1530', color: UI.teal },
};

export function AppDialogHost() {
  const { visible, title, message, icon, tone, buttons } = useDialog();
  const scale = useRef(new Animated.Value(0.9)).current;

  useEffect(() => {
    if (visible) {
      scale.setValue(0.9);
      Animated.spring(scale, { toValue: 1, useNativeDriver: true, friction: 6, tension: 120 }).start();
    }
  }, [visible, scale]);

  const close = (b?: DialogButton) => {
    useDialog.setState({ visible: false });
    b?.onPress?.();
  };
  const t = TONE[tone];
  const cancel = buttons.find(b => b.style === 'cancel');

  return (
    <Modal visible={visible} transparent animationType="fade" supportedOrientations={['portrait', 'landscape']} onRequestClose={() => close(cancel)}>
      <Pressable style={styles.scrim} onPress={() => cancel && close(cancel)}>
        <Animated.View style={[styles.card, { borderColor: t.ring, transform: [{ scale }] }]}>
          <Pressable>
            <View style={styles.iconWrap}>
              <IconBadge name={icon ?? 'help'} size={54} from={t.from} to={t.to} color={t.color} ring={t.ring} />
            </View>
            <Text style={styles.title}>{title}</Text>
            {message ? <Text style={styles.message}>{message}</Text> : null}
            <View style={styles.btnRow}>
              {buttons.map(b => {
                const primary = b.style !== 'cancel';
                const danger = b.style === 'destructive';
                return (
                  <Pressable
                    key={b.text}
                    onPress={() => close(b)}
                    style={({ pressed }) => [
                      styles.btn,
                      primary ? { backgroundColor: danger ? UI.coral : UI.gold } : styles.btnGhost,
                      pressed && styles.pressed,
                    ]}>
                    {danger ? <GameIcon name="leave" size={14} color="#0B1530" /> : null}
                    <Text style={[styles.btnText, !primary && { color: UI.text }]}>{b.text}</Text>
                  </Pressable>
                );
              })}
            </View>
          </Pressable>
        </Animated.View>
      </Pressable>
    </Modal>
  );
}

const styles = StyleSheet.create({
  scrim: { flex: 1, backgroundColor: 'rgba(3,6,16,0.72)', alignItems: 'center', justifyContent: 'center' },
  card: {
    width: 340,
    backgroundColor: '#0F1A38',
    borderRadius: 22,
    borderWidth: 1.5,
    paddingTop: 34,
    paddingBottom: 16,
    paddingHorizontal: 18,
    marginTop: 27,
  },
  iconWrap: { position: 'absolute', top: -62, alignSelf: 'center' },
  title: { color: UI.text, fontFamily: FONTS.bold, fontSize: 18, textAlign: 'center' },
  message: { color: UI.muted, fontFamily: FONTS.medium, fontSize: 13, lineHeight: 18, textAlign: 'center', marginTop: 6 },
  btnRow: { flexDirection: 'row', gap: 10, marginTop: 16 },
  btn: {
    flex: 1,
    flexDirection: 'row',
    gap: 6,
    alignItems: 'center',
    justifyContent: 'center',
    borderRadius: 14,
    paddingVertical: 11,
  },
  btnGhost: { backgroundColor: 'rgba(255,255,255,0.07)', borderWidth: 1, borderColor: UI.border },
  btnText: { color: '#0B1530', fontFamily: FONTS.bold, fontSize: 14 },
  pressed: { transform: [{ scale: 0.97 }], opacity: 0.9 },
});
