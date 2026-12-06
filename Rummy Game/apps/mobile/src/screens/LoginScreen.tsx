import AsyncStorage from '@react-native-async-storage/async-storage';
import React, { useEffect, useState } from 'react';
import {
  ActivityIndicator,
  Alert,
  KeyboardAvoidingView,
  Platform,
  StyleSheet,
  Text,
  TextInput,
  TouchableOpacity,
  View,
} from 'react-native';
import LinearGradient from 'react-native-linear-gradient';
import Orientation from 'react-native-orientation-locker';
import { useDispatch } from 'react-redux';
import { api, setApiToken } from '../services/api';
import { realtime } from '../services/socket';
import { setAuth } from '../store/store';
import { COLORS, FONTS } from '../theme/tokens';

export const LoginScreen: React.FC<{ navigation: any }> = ({ navigation }) => {
  const dispatch = useDispatch();
  const [phone, setPhone] = useState('');
  const [otp, setOtp] = useState('');
  const [otpSent, setOtpSent] = useState(false);
  const [loading, setLoading] = useState(false);

  useEffect(() => {
    Orientation.lockToPortrait();
  }, []);

  const completeAuth = async (token: string, user: any) => {
    await AsyncStorage.setItem('cc_token', token);
    setApiToken(token);
    dispatch(setAuth({ token, user }));
    realtime.connect(token);
    navigation.replace('LobbyStack');
  };

  const handleRequestOtp = async () => {
    if (!/^\d{10}$/.test(phone)) {
      Alert.alert('Invalid Number', 'Please enter a valid 10-digit mobile number.');
      return;
    }
    setLoading(true);
    try {
      const res = await api.requestOtp(phone);
      setOtpSent(true);
      if (res.devOtp) setOtp(res.devOtp);
    } catch (e: any) {
      Alert.alert('Error', e.message);
    } finally {
      setLoading(false);
    }
  };

  const handleVerifyOtp = async () => {
    setLoading(true);
    try {
      const { token, user } = await api.verifyOtp(phone, otp);
      await completeAuth(token, user);
    } catch (e: any) {
      Alert.alert('Verification Failed', e.message);
    } finally {
      setLoading(false);
    }
  };

  const handleGuest = async () => {
    setLoading(true);
    try {
      const { token, user } = await api.guestLogin();
      await completeAuth(token, user);
    } catch (e: any) {
      Alert.alert('Guest Login Failed', e.message);
    } finally {
      setLoading(false);
    }
  };

  const isPhoneValid = /^\d{10}$/.test(phone);

  return (
    <LinearGradient colors={[COLORS.MAROON_G1, COLORS.APP_THEME, COLORS.BLACK_BACKGROUND]} style={styles.container}>
      <KeyboardAvoidingView behavior={Platform.OS === 'ios' ? 'padding' : undefined} style={styles.inner}>
        {/* Top Brand Crest */}
        <View style={styles.headerBlock}>
          <View style={styles.crestBadge}>
            <Text style={styles.crestText}>♠ ♥ ♦ ♣</Text>
          </View>
          <Text style={styles.brand}>CardCulture</Text>
          <Text style={styles.tagline}>Play Points, 101/201 Pool & Deals Rummy</Text>
        </View>

        {/* Form Container matching APK LOGIN_EDITBOX */}
        <View style={styles.formWrap}>
          <Text style={styles.inputLabel}>Enter mobile number</Text>
          <View style={styles.phoneBox}>
            <Text style={styles.flag}>🇮🇳</Text>
            <Text style={styles.prefix}>+91</Text>
            <View style={styles.vSep} />
            <TextInput
              style={styles.phTextInput}
              keyboardType="number-pad"
              maxLength={10}
              placeholder="Enter mobile number"
              placeholderTextColor="#808080"
              value={phone}
              onChangeText={setPhone}
              editable={!otpSent}
              selectionColor="#FFFFFF"
            />
            {isPhoneValid && <Text style={styles.greenTick}>✓</Text>}
          </View>

          {otpSent && (
            <View style={styles.otpSection}>
              <Text style={styles.inputLabel}>Enter 4 digit OTP</Text>
              <TextInput
                style={styles.otpTextBox}
                keyboardType="number-pad"
                maxLength={4}
                placeholder="Enter 4 digit OTP"
                placeholderTextColor="#808080"
                value={otp}
                onChangeText={setOtp}
                autoFocus
                selectionColor="#FFFFFF"
              />
              <View style={styles.resendRow}>
                <Text style={styles.resendText}>Didn’t get OTP? </Text>
                <TouchableOpacity onPress={handleRequestOtp}>
                  <Text style={styles.resendLink}>Resend OTP</Text>
                </TouchableOpacity>
              </View>
            </View>
          )}
        </View>

        {/* Bottom Action Area matching APK bottomView */}
        <View style={styles.bottomView}>
          <Text style={styles.tncText}>
            By logging in, you agree to our <Text style={styles.tncLink}>T&C</Text>
          </Text>

          <TouchableOpacity
            activeOpacity={0.85}
            disabled={loading}
            onPress={otpSent ? handleVerifyOtp : handleRequestOtp}
          >
            <LinearGradient colors={[...COLORS.GREEN_GRADIENT]} style={styles.continueBtn}>
              {loading ? (
                <ActivityIndicator color="#FFFFFF" />
              ) : (
                <Text style={styles.continueText}>{otpSent ? 'PLAY NOW' : 'CONTINUE'}</Text>
              )}
            </LinearGradient>
          </TouchableOpacity>

          <TouchableOpacity activeOpacity={0.8} disabled={loading} onPress={handleGuest} style={styles.guestBtn}>
            <Text style={styles.guestText}>Continue as Guest (10,000 Free Chips)</Text>
          </TouchableOpacity>
        </View>
      </KeyboardAvoidingView>
    </LinearGradient>
  );
};

const styles = StyleSheet.create({
  container: { flex: 1 },
  inner: { flex: 1, justifyContent: 'space-between', paddingHorizontal: 22, paddingVertical: 32 },
  headerBlock: { alignItems: 'center', marginTop: 24 },
  crestBadge: {
    paddingHorizontal: 14,
    paddingVertical: 6,
    borderRadius: 16,
    borderWidth: 1,
    borderColor: COLORS.SUNGLOW,
    backgroundColor: COLORS.MAROON_G3,
    marginBottom: 10,
  },
  crestText: { color: COLORS.SUNGLOW, fontSize: 13, letterSpacing: 3 },
  brand: {
    color: COLORS.TEXT_PRIMARY_SOLID,
    fontFamily: FONTS.HEADING,
    fontSize: 32,
    fontWeight: 'bold',
  },
  tagline: {
    color: COLORS.TEXT_SECONDARY,
    fontFamily: FONTS.BODY,
    fontSize: 13,
    marginTop: 4,
  },
  formWrap: { width: '100%' },
  inputLabel: {
    color: COLORS.TEXT_PRIMARY,
    fontFamily: FONTS.BODY_MEDIUM,
    fontSize: 12,
    marginBottom: 8,
  },
  phoneBox: {
    flexDirection: 'row',
    alignItems: 'center',
    backgroundColor: COLORS.LOGIN_EDITBOX,
    borderRadius: 8,
    borderWidth: 1,
    borderColor: COLORS.WHITE_12,
    paddingHorizontal: 12,
    height: 50,
  },
  flag: { fontSize: 18, marginRight: 6 },
  prefix: { color: COLORS.TEXT_PRIMARY_SOLID, fontFamily: FONTS.BODY_BOLD, fontSize: 15 },
  vSep: { width: 1, height: 22, backgroundColor: COLORS.WHITE_12, marginHorizontal: 10 },
  phTextInput: {
    flex: 1,
    color: COLORS.TEXT_PRIMARY_SOLID,
    fontFamily: FONTS.BODY,
    fontSize: 15,
  },
  greenTick: { color: COLORS.TIMER_GREEN, fontSize: 18, fontWeight: 'bold' },
  otpSection: { marginTop: 18 },
  otpTextBox: {
    backgroundColor: COLORS.LOGIN_EDITBOX,
    borderRadius: 8,
    borderWidth: 1,
    borderColor: COLORS.TAHITI_GOLD,
    color: COLORS.TEXT_PRIMARY_SOLID,
    fontFamily: FONTS.HEADING,
    fontSize: 18,
    height: 50,
    paddingHorizontal: 14,
    letterSpacing: 10,
  },
  resendRow: { flexDirection: 'row', marginTop: 8, justifyContent: 'flex-end' },
  resendText: { color: COLORS.TEXT_SECONDARY, fontSize: 12 },
  resendLink: { color: COLORS.SUNGLOW, fontSize: 12, fontWeight: 'bold' },
  bottomView: { gap: 12 },
  tncText: { color: COLORS.TEXT_SECONDARY, fontSize: 11, textAlign: 'center' },
  tncLink: { color: COLORS.TEXT_PRIMARY_SOLID, textDecorationLine: 'underline' },
  continueBtn: {
    height: 48,
    borderRadius: 8,
    justifyContent: 'center',
    alignItems: 'center',
  },
  continueText: {
    color: COLORS.TEXT_PRIMARY_SOLID,
    fontFamily: FONTS.HEADING,
    fontWeight: 'bold',
    fontSize: 15,
    letterSpacing: 1,
  },
  guestBtn: {
    height: 44,
    borderRadius: 8,
    borderWidth: 1,
    borderColor: COLORS.SUNGLOW,
    justifyContent: 'center',
    alignItems: 'center',
    backgroundColor: 'rgba(253, 200, 48, 0.08)',
  },
  guestText: { color: COLORS.SUNGLOW, fontFamily: FONTS.BODY_BOLD, fontSize: 13 },
});
