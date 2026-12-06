import React from 'react';
import { Pressable, StyleSheet, Text, View } from 'react-native';
import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import { SafeAreaView } from 'react-native-safe-area-context';
import type { MainStackParamList } from '../navigation/types';
import { COLORS } from '../theme/tokens';

type Props = NativeStackScreenProps<MainStackParamList, 'Pool101'>;

export function Pool101Screen({ navigation }: Props) {
  return (
    <SafeAreaView style={styles.container}>
      <View style={styles.card} testID="route-Pool101">
        <Text style={styles.title}>101 Pool Rummy — Official Rules</Text>
        <Text style={styles.rule}>• 13-card Indian Rummy with 2 decks + 2 Printed Jokers.</Text>
        <Text style={styles.rule}>• Minimum 2 sequences required, including at least 1 Pure Sequence.</Text>
        <Text style={styles.rule}>• First Drop: 20 pts | Middle Drop: 40 pts | Full Count: 80 pts.</Text>
        <Text style={styles.rule}>• Players reaching 101+ total points are eliminated; Rejoin allowed if highest active score ≤ 79.</Text>
        <View style={styles.row}>
          <Pressable
            style={styles.cta}
            onPress={() =>
              navigation.navigate('TableSelection', { mode: 'pool_101', isPractice: false })
            }>
            <Text style={styles.ctaText}>Play 101 Pool</Text>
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
    backgroundColor: COLORS.pool101Green,
    borderRadius: 16,
    padding: 20,
    gap: 8,
  },
  title: { color: '#FFFFFF', fontSize: 20, fontWeight: '800', marginBottom: 6 },
  rule: { color: '#ECFDF5', fontSize: 13 },
  row: { flexDirection: 'row', gap: 12, marginTop: 14 },
  cta: { backgroundColor: COLORS.ctaGold, paddingHorizontal: 18, paddingVertical: 10, borderRadius: 8 },
  ctaText: { color: '#111827', fontWeight: '800' },
  back: { backgroundColor: 'rgba(0,0,0,0.3)', paddingHorizontal: 16, paddingVertical: 10, borderRadius: 8 },
  backText: { color: '#FFFFFF', fontWeight: '700' },
});
