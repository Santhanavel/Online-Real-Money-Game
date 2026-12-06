import React, { useState } from 'react';
import { Pressable, StyleSheet, Text, TextInput, View } from 'react-native';
import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import { SafeAreaView } from 'react-native-safe-area-context';
import type { MainStackParamList } from '../navigation/types';
import { apiRequest } from '../services/apiClient';
import { useAppStore } from '../store/useAppStore';
import { COLORS } from '../theme/tokens';

type Props = NativeStackScreenProps<MainStackParamList, 'Kyc'>;

export function KycScreen({ navigation }: Props) {
  const [docType, setDocType] = useState<'pan' | 'aadhaar' | 'passport'>('pan');
  const [docNum, setDocNum] = useState('');
  const [msg, setMsg] = useState<string | null>(null);
  const token = useAppStore(s => s.token);
  const kycStatus = useAppStore(s => s.kycStatus);
  const setKycStatus = useAppStore(s => s.setKycStatus);

  const handleSubmit = async () => {
    setMsg(null);
    try {
      await apiRequest('/kyc/submit', {
        method: 'POST',
        token,
        body: { documentType: docType, documentNumber: docNum },
      });
      setKycStatus('pending');
      setMsg('KYC document submitted for compliance review.');
    } catch (err) {
      setMsg(err instanceof Error ? err.message : 'KYC submission failed');
    }
  };

  return (
    <SafeAreaView style={styles.container}>
      <View style={styles.card} testID="route-Kyc">
        <Text style={styles.title}>KYC Verification (Status: {kycStatus})</Text>
        <View style={styles.row}>
          {(['pan', 'aadhaar', 'passport'] as const).map(t => (
            <Pressable
              key={t}
              style={[styles.chip, docType === t && styles.chipActive]}
              onPress={() => setDocType(t)}>
              <Text style={styles.chipText}>{t.toUpperCase()}</Text>
            </Pressable>
          ))}
        </View>
        <TextInput
          style={styles.input}
          value={docNum}
          onChangeText={setDocNum}
          placeholder="Document Number"
          placeholderTextColor={COLORS.textMuted}
        />
        {msg ? <Text style={styles.msg}>{msg}</Text> : null}
        <View style={styles.row}>
          <Pressable style={styles.cta} onPress={handleSubmit}>
            <Text style={styles.ctaText}>Submit for Review</Text>
          </Pressable>
          <Pressable style={styles.back} onPress={() => navigation.goBack()}>
            <Text style={styles.backText}>Back</Text>
          </Pressable>
        </View>
      </View>
    </SafeAreaView>
  );
}

const styles = StyleSheet.create({
  container: { flex: 1, backgroundColor: COLORS.brandDark, padding: 20, justifyContent: 'center' },
  card: { backgroundColor: COLORS.authCard, borderRadius: 16, padding: 18, gap: 10 },
  title: { color: COLORS.ctaGold, fontSize: 18, fontWeight: '800' },
  row: { flexDirection: 'row', gap: 8 },
  chip: { backgroundColor: '#0E1218', paddingHorizontal: 12, paddingVertical: 8, borderRadius: 8 },
  chipActive: { backgroundColor: COLORS.ctaGold },
  chipText: { color: '#FFFFFF', fontWeight: '700', fontSize: 12 },
  input: { backgroundColor: '#0E1218', borderRadius: 8, paddingHorizontal: 12, height: 42, color: '#FFFFFF' },
  msg: { color: '#FDE68A', fontSize: 12 },
  cta: { backgroundColor: COLORS.ctaGreen, paddingHorizontal: 16, paddingVertical: 10, borderRadius: 8 },
  ctaText: { color: '#FFFFFF', fontWeight: '800', fontSize: 12 },
  back: { backgroundColor: 'rgba(255,255,255,0.12)', paddingHorizontal: 16, paddingVertical: 10, borderRadius: 8 },
  backText: { color: '#FFFFFF', fontWeight: '700', fontSize: 12 },
});
