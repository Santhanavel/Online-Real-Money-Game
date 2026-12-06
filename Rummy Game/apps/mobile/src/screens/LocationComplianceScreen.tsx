import React from 'react';
import { Pressable, StyleSheet, Text, View } from 'react-native';
import { SafeAreaView } from 'react-native-safe-area-context';
import { soundManager } from '../services/soundManager';
import { useAppStore } from '../store/useAppStore';
import { COLORS, FONTS } from '../theme/tokens';

export function LocationComplianceScreen() {
  const stateCode = useAppStore(s => s.stateCode);
  const setAuthSession = useAppStore(s => s.setAuthSession);
  const userId = useAppStore(s => s.userId);
  const phone = useAppStore(s => s.phone);
  const displayName = useAppStore(s => s.displayName);
  const token = useAppStore(s => s.token);

  const handleConfirm = () => {
    soundManager.playWithHaptic('enterlobby', 20);
    setAuthSession({
      token: token ?? 'offline-bot-token',
      userId: userId ?? 'usr_player',
      phone,
      displayName,
    });
  };

  return (
    <SafeAreaView style={styles.container}>
      <View style={styles.card} testID="route-LocationCompliance">
        <View style={styles.iconCircle}>
          <Text style={styles.iconText}>📍</Text>
        </View>
        <Text style={styles.title}>Location &amp; 18+ Verification</Text>
        <Text style={styles.body}>
          Region: IN-{stateCode}. Offline 1v1 Bot Practice Mode is enabled so you can
          test all RummyCulture UI, animations, and gameplay without a server.
        </Text>
        <Pressable style={styles.cta} onPress={handleConfirm}>
          <Text style={styles.ctaText}>Allow &amp; Enter Lobby</Text>
        </Pressable>
      </View>
    </SafeAreaView>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: COLORS.authBg,
    justifyContent: 'center',
    padding: 20,
  },
  card: {
    backgroundColor: COLORS.modalGreen,
    borderRadius: 16,
    padding: 22,
    borderWidth: 1,
    borderColor: 'rgba(28,168,72,0.45)',
    alignItems: 'center',
  },
  iconCircle: {
    width: 52,
    height: 52,
    borderRadius: 26,
    backgroundColor: 'rgba(28,168,72,0.2)',
    alignItems: 'center',
    justifyContent: 'center',
    marginBottom: 12,
  },
  iconText: { fontSize: 24 },
  title: {
    color: COLORS.textPrimary,
    fontFamily: FONTS.bold,
    fontSize: 20,
    marginBottom: 10,
    textAlign: 'center',
  },
  body: {
    color: '#D1FAE5',
    fontFamily: FONTS.regular,
    fontSize: 13,
    lineHeight: 20,
    textAlign: 'center',
  },
  cta: {
    width: '100%',
    backgroundColor: COLORS.ctaGreen,
    borderRadius: 10,
    height: 48,
    alignItems: 'center',
    justifyContent: 'center',
    marginTop: 18,
  },
  ctaText: {
    color: COLORS.textPrimary,
    fontFamily: FONTS.bold,
    fontSize: 15,
  },
});
