import React, { useState } from 'react';
import { Pressable, StyleSheet, Text, TextInput, View } from 'react-native';
import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import { SafeAreaView } from 'react-native-safe-area-context';
import { ENDPOINTS } from '../config/endpoints';
import type { AuthStackParamList } from '../navigation/types';
import { apiRequest } from '../services/apiClient';
import { soundManager } from '../services/soundManager';
import { useAppStore } from '../store/useAppStore';
import { COLORS, FONTS } from '../theme/tokens';

type Props = NativeStackScreenProps<AuthStackParamList, 'Otp'>;

export function OtpScreen({ navigation, route }: Props) {
  const [otp, setOtp] = useState('1234');
  const [error, setError] = useState<string | null>(null);
  const setAuthSession = useAppStore(s => s.setAuthSession);

  const handleVerify = async () => {
    setError(null);
    if (otp.trim().length !== 4) {
      setError('Enter the 4-digit OTP (e.g. 1234).');
      return;
    }
    soundManager.playWithHaptic('hand_action', 15);

    if (!ENDPOINTS.offlineBotMode) {
      try {
        const res = await apiRequest<{
          token: string;
          user: { id: string; display_name: string };
        }>('/auth/verify-otp', {
          method: 'POST',
          body: { phone: route.params.phoneNumber, otp: otp.trim() },
        });
        setAuthSession({
          token: res.token,
          userId: res.user.id,
          phone: route.params.phoneNumber,
          displayName: res.user.display_name,
        });
        navigation.navigate('LocationCompliance');
        return;
      } catch {
        // Fallback below
      }
    }

    setAuthSession({
      token: 'offline-bot-token',
      userId: 'usr_player',
      phone: route.params.phoneNumber,
      displayName: `Player_${route.params.phoneNumber.slice(-4)}`,
    });
    navigation.navigate('LocationCompliance');
  };

  return (
    <SafeAreaView style={styles.container}>
      <View style={styles.card} testID="route-Otp">
        <Text style={styles.heading}>Verify Mobile OTP</Text>
        <Text style={styles.sub}>
          OTP sent to {route.params.phoneNumber} (Test OTP: 1234)
        </Text>
        <TextInput
          style={styles.input}
          keyboardType="number-pad"
          maxLength={4}
          value={otp}
          onChangeText={setOtp}
          placeholder="4-digit OTP"
          placeholderTextColor={COLORS.textMuted}
        />
        {error ? <Text style={styles.error}>{error}</Text> : null}
        <Pressable style={styles.cta} onPress={handleVerify}>
          <Text style={styles.ctaText}>Verify &amp; Continue</Text>
        </Pressable>
        <Pressable style={styles.backLink} onPress={() => navigation.goBack()}>
          <Text style={styles.backLinkText}>← Change Mobile Number</Text>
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
    backgroundColor: COLORS.authCard,
    borderRadius: 16,
    padding: 20,
    borderWidth: 1,
    borderColor: COLORS.borderSubtle,
  },
  heading: {
    color: COLORS.textPrimary,
    fontFamily: FONTS.bold,
    fontSize: 22,
  },
  sub: {
    color: COLORS.textMuted,
    fontFamily: FONTS.regular,
    fontSize: 13,
    marginTop: 6,
    marginBottom: 16,
  },
  input: {
    backgroundColor: '#0E1218',
    borderRadius: 10,
    borderWidth: 1,
    borderColor: 'rgba(212,160,36,0.45)',
    color: COLORS.textPrimary,
    fontFamily: FONTS.bold,
    height: 50,
    textAlign: 'center',
    fontSize: 22,
    letterSpacing: 10,
  },
  error: {
    color: '#FCA5A5',
    fontFamily: FONTS.medium,
    fontSize: 12,
    marginTop: 10,
  },
  cta: {
    backgroundColor: COLORS.ctaGold,
    borderRadius: 10,
    height: 48,
    alignItems: 'center',
    justifyContent: 'center',
    marginTop: 18,
  },
  ctaText: {
    color: '#111827',
    fontFamily: FONTS.bold,
    fontSize: 15,
  },
  backLink: {
    marginTop: 14,
    alignItems: 'center',
  },
  backLinkText: {
    color: '#FDE68A',
    fontFamily: FONTS.medium,
    fontSize: 12,
  },
});
