import React from 'react';
import { StyleSheet, Text, TouchableOpacity, View } from 'react-native';
import { COLORS, FONTS } from '../theme/tokens';
import { ChipIcon, HistoryIcon, InfoIcon, SettingsIcon } from './Icons';

interface GameHeaderProps {
  variantName: string;
  roundNumber: number;
  potAmount: number;
  onExit: () => void;
  onSettings: () => void;
  onInfo: () => void;
  onHistory: () => void;
}

export const GameHeader: React.FC<GameHeaderProps> = ({
  variantName,
  roundNumber,
  potAmount,
  onExit,
  onSettings,
  onInfo,
  onHistory,
}) => {
  return (
    <View style={styles.header}>
      <TouchableOpacity style={styles.iconBtn} onPress={onExit}>
        <Text style={styles.btnText}>← Exit</Text>
      </TouchableOpacity>

      <View style={styles.centerInfo}>
        <Text style={styles.variantTitle}>{variantName}</Text>
        <View style={styles.potRow}>
          <ChipIcon size={12} />
          <Text style={styles.subTitle}>
            Round {roundNumber} • Pot: {potAmount}
          </Text>
        </View>
      </View>

      <View style={styles.rightBtns}>
        <TouchableOpacity style={styles.iconBtn} onPress={onHistory}>
          <HistoryIcon size={15} />
        </TouchableOpacity>
        <TouchableOpacity style={styles.iconBtn} onPress={onInfo}>
          <InfoIcon size={15} />
        </TouchableOpacity>
        <TouchableOpacity style={styles.iconBtn} onPress={onSettings}>
          <SettingsIcon size={15} />
        </TouchableOpacity>
      </View>
    </View>
  );
};

const styles = StyleSheet.create({
  header: {
    width: '100%',
    height: 38,
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'space-between',
    paddingHorizontal: 12,
    backgroundColor: 'rgba(0, 0, 0, 0.78)',
    borderBottomWidth: 1,
    borderBottomColor: COLORS.WHITE_12,
  },
  iconBtn: {
    paddingHorizontal: 9,
    paddingVertical: 5,
    borderRadius: 6,
    backgroundColor: COLORS.WHITE_08,
    justifyContent: 'center',
    alignItems: 'center',
  },
  btnText: {
    color: COLORS.TEXT_PRIMARY_SOLID,
    fontFamily: FONTS.BODY_MEDIUM,
    fontSize: 12,
  },
  centerInfo: { alignItems: 'center' },
  variantTitle: {
    color: COLORS.SUNGLOW,
    fontFamily: FONTS.HEADING,
    fontWeight: 'bold',
    fontSize: 12,
  },
  potRow: { flexDirection: 'row', alignItems: 'center', gap: 4 },
  subTitle: { color: COLORS.TEXT_SECONDARY, fontSize: 10 },
  rightBtns: { flexDirection: 'row', gap: 6 },
});
