import AsyncStorage from '@react-native-async-storage/async-storage';
import React, { useEffect } from 'react';
import { ActivityIndicator, StyleSheet, Text, View } from 'react-native';
import LinearGradient from 'react-native-linear-gradient';
import Orientation from 'react-native-orientation-locker';
import { useDispatch } from 'react-redux';
import { api, setApiToken } from '../services/api';
import { realtime } from '../services/socket';
import { setAuth } from '../store/store';
import { COLORS, FONTS } from '../theme/tokens';

export const SplashScreen: React.FC<{ navigation: any }> = ({ navigation }) => {
  const dispatch = useDispatch();

  useEffect(() => {
    Orientation.lockToPortrait();
    let mounted = true;

    const bootstrap = async () => {
      try {
        const token = await AsyncStorage.getItem('cc_token');
        if (token) {
          setApiToken(token);
          const { user } = await api.getSession();
          if (!mounted) return;
          dispatch(setAuth({ token, user }));
          realtime.connect(token);
          navigation.replace('LobbyStack');
          return;
        }
      } catch {
        await AsyncStorage.removeItem('cc_token');
        setApiToken(null);
      }
      if (mounted) navigation.replace('Login');
    };

    const timer = setTimeout(bootstrap, 900);
    return () => {
      mounted = false;
      clearTimeout(timer);
    };
  }, [dispatch, navigation]);

  return (
    <LinearGradient colors={[COLORS.MAROON_G1, COLORS.APP_THEME, COLORS.DARK_RED]} style={styles.container}>
      <View style={styles.emblemOuter}>
        <LinearGradient colors={[COLORS.MAROON_G2, COLORS.MAROON_G3]} style={styles.emblemInner}>
          <Text style={styles.suitsTop}>♠  ♥</Text>
          <Text style={styles.brandMonogram}>CC</Text>
          <Text style={styles.suitsBot}>♦  ♣</Text>
        </LinearGradient>
      </View>
      <Text style={styles.title}>CardCulture</Text>
      <Text style={styles.subtitle}>INDIA'S FINEST RUMMY EXPERIENCE</Text>
      <View style={styles.loaderWrap}>
        <ActivityIndicator color={COLORS.SUNGLOW} size="large" />
        <Text style={styles.loadingText}>Loading tables...</Text>
      </View>
    </LinearGradient>
  );
};

const styles = StyleSheet.create({
  container: { flex: 1, justifyContent: 'center', alignItems: 'center' },
  emblemOuter: {
    width: 118,
    height: 118,
    borderRadius: 59,
    borderWidth: 2.5,
    borderColor: COLORS.SUNGLOW,
    padding: 5,
    elevation: 10,
  },
  emblemInner: {
    flex: 1,
    borderRadius: 54,
    justifyContent: 'center',
    alignItems: 'center',
  },
  suitsTop: { color: COLORS.SUNGLOW, fontSize: 16, letterSpacing: 4 },
  brandMonogram: {
    color: COLORS.TEXT_PRIMARY_SOLID,
    fontFamily: FONTS.HEADING,
    fontSize: 34,
    fontWeight: 'bold',
    marginVertical: 2,
  },
  suitsBot: { color: COLORS.SUNGLOW, fontSize: 16, letterSpacing: 4 },
  title: {
    marginTop: 20,
    color: COLORS.SUNGLOW,
    fontFamily: FONTS.HEADING,
    fontSize: 34,
    fontWeight: 'bold',
    letterSpacing: 1,
  },
  subtitle: {
    color: COLORS.TEXT_PRIMARY,
    fontFamily: FONTS.BODY_MEDIUM,
    fontSize: 11,
    letterSpacing: 2,
    marginTop: 4,
  },
  loaderWrap: { position: 'absolute', bottom: 48, alignItems: 'center' },
  loadingText: { color: COLORS.TEXT_SECONDARY, fontFamily: FONTS.BODY, fontSize: 12, marginTop: 8 },
});
