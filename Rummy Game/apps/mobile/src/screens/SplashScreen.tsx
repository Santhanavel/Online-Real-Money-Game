import React, { useEffect, useRef } from 'react';
import { Animated, Image, StyleSheet, Text, View } from 'react-native';
import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import { SafeAreaView } from 'react-native-safe-area-context';
import type { AuthStackParamList } from '../navigation/types';
import { FONTS } from '../theme/tokens';
import { soundManager } from '../services/soundManager';

const LOGO_IMG = require('../assets/branding/rummyculture_logo.png');

type Props = NativeStackScreenProps<AuthStackParamList, 'Splash'>;

export function SplashScreen({ navigation }: Props) {
  const fadeAnim = useRef(new Animated.Value(0)).current;

  useEffect(() => {
    soundManager.play('animation_sound', 0.7);
    Animated.timing(fadeAnim, {
      toValue: 1,
      duration: 500,
      useNativeDriver: true,
    }).start();
    const timer = setTimeout(() => {
      navigation.replace('Login');
    }, 950);
    return () => clearTimeout(timer);
  }, [fadeAnim, navigation]);

  return (
    <SafeAreaView style={styles.container}>
      <Animated.View style={[styles.center, { opacity: fadeAnim }]} testID="route-Splash">
        <Image source={LOGO_IMG} style={styles.logo} resizeMode="contain" />
        <Text style={styles.practiceBadge}>PRACTICE</Text>

        <View style={styles.footer}>
          <Text style={styles.tagline}>INDIA&apos;S MOST TRUSTED RUMMY</Text>
          <View style={styles.trustRow}>
            <Text style={styles.trustText}>✓ RNG Certified</Text>
            <Text style={styles.trustSep}>|</Text>
            <Text style={styles.trustText}>100% Safe &amp; Secure</Text>
            <Text style={styles.trustSep}>|</Text>
            <Text style={styles.trustText}>18+ Only</Text>
          </View>
        </View>
      </Animated.View>
    </SafeAreaView>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: '#240507',
  },
  center: {
    flex: 1,
    alignItems: 'center',
    justifyContent: 'center',
    padding: 24,
  },
  logo: {
    width: 240,
    height: 64,
  },
  practiceBadge: {
    color: '#F5B800',
    fontFamily: FONTS.bold,
    fontSize: 13,
    letterSpacing: 3,
    marginTop: 6,
  },
  footer: {
    position: 'absolute',
    bottom: 36,
    alignItems: 'center',
    gap: 8,
  },
  tagline: {
    color: '#FDE68A',
    fontFamily: FONTS.semiBold,
    fontSize: 12,
    letterSpacing: 1.2,
  },
  trustRow: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: 8,
  },
  trustText: {
    color: '#CBD5E1',
    fontFamily: FONTS.medium,
    fontSize: 11,
  },
  trustSep: {
    color: '#64748B',
    fontSize: 11,
  },
});
