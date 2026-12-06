import React, { useState } from 'react';
import { Image, Pressable, StyleSheet, Text, TextInput, View } from 'react-native';
import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import { SafeAreaView } from 'react-native-safe-area-context';
import { ENDPOINTS } from '../config/endpoints';
import type { AuthStackParamList } from '../navigation/types';
import { apiRequest } from '../services/apiClient';
import { soundManager } from '../services/soundManager';
import { COLORS, FONTS } from '../theme/tokens';

const LOGO_IMG = require('../assets/branding/rummyculture_logo.png');

type Props = NativeStackScreenProps<AuthStackParamList, 'Login'>;

export function LoginScreen({ navigation }: Props) {
  const [phone, setPhone] = useState('9876543210');
  const [acceptedTerms, setAcceptedTerms] = useState(true);
  const [error, setError] = useState<string | null>(null);

  const handleContinue = async () => {
    setError(null);
    const digits = phone.replace(/\D/g, '');
    if (digits.length < 10) {
      setError('Please enter a valid 10-digit mobile number.');
      return;
    }
    if (!acceptedTerms) {
      setError('You must confirm you are 18+ and accept the Terms.');
      return;
    }
    const normalized = `+91${digits.slice(-10)}`;
    soundManager.playWithHaptic('hand_action', 15);

    if (!ENDPOINTS.offlineBotMode) {
      try {
        await apiRequest('/auth/request-otp', {
          method: 'POST',
          body: { phone: normalized },
        });
      } catch {
        // Fallback to offline OTP screen
      }
    }
    navigation.navigate('Otp', { phoneNumber: normalized });
  };

  return (
    <SafeAreaView style={styles.container}>
      <View style={styles.topSection}>
        <Image source={LOGO_IMG} style={styles.logo} resizeMode="contain" />
        <View style={styles.highlightsRow}>
          <View style={styles.highlightChip}>
            <Text style={styles.highlightText}>5 Cr+ Players</Text>
          </View>
          <View style={styles.highlightChip}>
            <Text style={styles.highlightText}>Instant Withdrawals</Text>
          </View>
          <View style={styles.highlightChip}>
            <Text style={styles.highlightText}>RNG Certified</Text>
          </View>
        </View>
      </View>

      <View style={styles.bottomSheet} testID="route-Login">
        <Text style={styles.heading}>Sign In / Sign Up</Text>
        <Text style={styles.subHeading}>Enter your 10-digit mobile number</Text>

        <View style={styles.inputRow}>
          <Text style={styles.prefix}>+91</Text>
          <View style={styles.divider} />
          <TextInput
            style={styles.input}
            keyboardType="phone-pad"
            maxLength={10}
            value={phone}
            onChangeText={setPhone}
            placeholder="Mobile Number"
            placeholderTextColor={COLORS.textMuted}
          />
        </View>

        <Pressable
          style={styles.termsRow}
          onPress={() => setAcceptedTerms(v => !v)}>
          <View style={[styles.checkbox, acceptedTerms && styles.checkboxChecked]}>
            {acceptedTerms ? <Text style={styles.checkMark}>✓</Text> : null}
          </View>
          <Text style={styles.termsText}>
            I am 18+ years old &amp; agree to the Terms &amp; Conditions.
          </Text>
        </Pressable>

        {error ? <Text style={styles.error}>{error}</Text> : null}

        <Pressable style={styles.cta} onPress={handleContinue}>
          <Text style={styles.ctaText}>Continue</Text>
        </Pressable>
      </View>
    </SafeAreaView>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: '#240507',
    justifyContent: 'space-between',
  },
  topSection: {
    flex: 1,
    alignItems: 'center',
    justifyContent: 'center',
    paddingHorizontal: 20,
    gap: 16,
  },
  logo: {
    width: 220,
    height: 58,
  },
  highlightsRow: {
    flexDirection: 'row',
    flexWrap: 'wrap',
    justifyContent: 'center',
    gap: 8,
  },
  highlightChip: {
    backgroundColor: 'rgba(255,255,255,0.09)',
    paddingHorizontal: 10,
    paddingVertical: 5,
    borderRadius: 14,
    borderWidth: 1,
    borderColor: 'rgba(245,184,0,0.35)',
  },
  highlightText: {
    color: '#FDE68A',
    fontFamily: FONTS.semiBold,
    fontSize: 11,
  },
  bottomSheet: {
    backgroundColor: '#12161D',
    borderTopLeftRadius: 24,
    borderTopRightRadius: 24,
    paddingHorizontal: 22,
    paddingTop: 24,
    paddingBottom: 28,
    borderTopWidth: 1,
    borderColor: 'rgba(245,184,0,0.28)',
  },
  heading: {
    color: COLORS.textPrimary,
    fontFamily: FONTS.bold,
    fontSize: 20,
  },
  subHeading: {
    color: COLORS.textMuted,
    fontFamily: FONTS.regular,
    fontSize: 12,
    marginTop: 4,
    marginBottom: 16,
  },
  inputRow: {
    flexDirection: 'row',
    alignItems: 'center',
    backgroundColor: '#1B212C',
    borderRadius: 10,
    borderWidth: 1,
    borderColor: 'rgba(255,255,255,0.18)',
    paddingHorizontal: 14,
    height: 50,
  },
  prefix: {
    color: COLORS.textPrimary,
    fontFamily: FONTS.bold,
    fontSize: 15,
  },
  divider: {
    width: 1,
    height: 22,
    backgroundColor: 'rgba(255,255,255,0.2)',
    marginHorizontal: 12,
  },
  input: {
    flex: 1,
    color: COLORS.textPrimary,
    fontFamily: FONTS.semiBold,
    fontSize: 16,
  },
  termsRow: {
    flexDirection: 'row',
    alignItems: 'center',
    marginTop: 14,
    gap: 10,
  },
  checkbox: {
    width: 20,
    height: 20,
    borderRadius: 4,
    borderWidth: 1.5,
    borderColor: COLORS.ctaGoldBright,
    alignItems: 'center',
    justifyContent: 'center',
  },
  checkboxChecked: {
    backgroundColor: COLORS.ctaGoldBright,
  },
  checkMark: {
    color: '#111827',
    fontFamily: FONTS.bold,
    fontSize: 12,
  },
  termsText: {
    flex: 1,
    color: COLORS.textMuted,
    fontFamily: FONTS.regular,
    fontSize: 11,
  },
  error: {
    color: '#FCA5A5',
    fontFamily: FONTS.medium,
    fontSize: 12,
    marginTop: 10,
  },
  cta: {
    backgroundColor: '#F5B800',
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
});
