import React from 'react';
import { Pressable, StyleSheet, Text, View } from 'react-native';
import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import { SafeAreaView } from 'react-native-safe-area-context';
import type { MainStackParamList } from '../navigation/types';
import { COLORS } from '../theme/tokens';

type Props = NativeStackScreenProps<MainStackParamList, 'Pool201'>;

export function Pool201Screen({ navigation }: Props) {
  return (
    <SafeAreaView style={styles.container}>
      <View style={styles.card} testID="route-Pool201">
        <Text style={styles.title}>201 Pool Rummy — Official Rules</Text>
        <Text style={styles.rule}>• Extended Pool format; players eliminated at 201+ total points.</Text>
        <Text style={styles.rule}>• First Drop: 25 pts | Middle Drop: 50 pts | Full Count: 80 pts.</Text>
        <Text style={styles.rule}>• Rejoin allowed if highest active score ≤ 174.</Text>
        <Text style={styles.rule}>• Prize Split voting available when 2–3 players remain.</Text>
        <View style={styles.row}>
          <Pressable
            style={styles.cta}
            onPress={() =>
              navigation.navigate('TableSelection', { mode: 'pool_201', isPractice: false })
            }>
            <Text style={styles.ctaText}>Play 201 Pool</Text>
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
  card: {
    backgroundColor: COLORS.pool201Red,
    borderRadius: 16,
    padding: 20,
    gap: 8,
  },
  title: { color: '#FFFFFF', fontSize: 20, fontWeight: '800', marginBottom: 6 },
  rule: { color: '#FEF2F2', fontSize: 13 },
  row: { flexDirection: 'row', gap: 12, marginTop: 14 },
  cta: { backgroundColor: COLORS.ctaGold, paddingHorizontal: 18, paddingVertical: 10, borderRadius: 8 },
  ctaText: { color: '#111827', fontWeight: '800' },
  back: { backgroundColor: 'rgba(0,0,0,0.3)', paddingHorizontal: 16, paddingVertical: 10, borderRadius: 8 },
  backText: { color: '#FFFFFF', fontWeight: '700' },
});
