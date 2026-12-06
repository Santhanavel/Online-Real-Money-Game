import React from 'react';
import { StyleSheet, Text, TouchableOpacity, View } from 'react-native';
import LinearGradient from 'react-native-linear-gradient';
import { COLORS, FONTS } from '../theme/tokens';

export const DeclareButton: React.FC<{ onPress: () => void; disabled?: boolean }> = ({
  onPress,
  disabled,
}) => (
  <TouchableOpacity activeOpacity={0.85} disabled={disabled} onPress={onPress}>
    <LinearGradient
      colors={disabled ? ['#555', '#333'] : [...COLORS.DECLARE_GRADIENT]}
      style={styles.btn}
    >
      <Text style={[styles.btnText, { color: disabled ? '#AAA' : '#000' }]}>FINISH</Text>
    </LinearGradient>
  </TouchableOpacity>
);

export const DropButton: React.FC<{ onPress: () => void; disabled?: boolean }> = ({
  onPress,
  disabled,
}) => (
  <TouchableOpacity activeOpacity={0.85} disabled={disabled} onPress={onPress}>
    <LinearGradient
      colors={disabled ? ['#555', '#333'] : [...COLORS.DROP_GRADIENT]}
      style={styles.btn}
    >
      <Text style={[styles.btnText, { color: COLORS.TEXT_PRIMARY_SOLID }]}>DROP</Text>
    </LinearGradient>
  </TouchableOpacity>
);

interface GameToolbarProps {
  canDiscard: boolean;
  canGroup: boolean;
  canDrop: boolean;
  canFinish: boolean;
  totalPoints: number;
  onSort: () => void;
  onGroup: () => void;
  onDiscard: () => void;
  onDrop: () => void;
  onFinish: () => void;
}

export const GameToolbar: React.FC<GameToolbarProps> = ({
  canDiscard,
  canGroup,
  canDrop,
  canFinish,
  totalPoints,
  onSort,
  onGroup,
  onDiscard,
  onDrop,
  onFinish,
}) => {
  return (
    <View style={styles.bar}>
      <View style={styles.pointsPill}>
        <Text style={styles.pointsLabel}>POINTS</Text>
        <Text style={styles.pointsValue}>{totalPoints}</Text>
      </View>

      <View style={styles.actions}>
        <TouchableOpacity activeOpacity={0.85} onPress={onSort}>
          <LinearGradient colors={[...COLORS.SORT_GRADIENT]} style={styles.btn}>
            <Text style={[styles.btnText, { color: '#000' }]}>SORT</Text>
          </LinearGradient>
        </TouchableOpacity>

        {canGroup && (
          <TouchableOpacity activeOpacity={0.85} onPress={onGroup}>
            <LinearGradient colors={[...COLORS.GROUP_GRADIENT]} style={styles.btn}>
              <Text style={[styles.btnText, { color: '#000' }]}>GROUP</Text>
            </LinearGradient>
          </TouchableOpacity>
        )}

        {canDiscard && (
          <TouchableOpacity activeOpacity={0.85} onPress={onDiscard}>
            <LinearGradient colors={[...COLORS.GROUP_GRADIENT]} style={styles.btn}>
              <Text style={[styles.btnText, { color: '#000' }]}>DISCARD</Text>
            </LinearGradient>
          </TouchableOpacity>
        )}

        {canFinish && <DeclareButton onPress={onFinish} />}

        <DropButton onPress={onDrop} disabled={!canDrop} />
      </View>
    </View>
  );
};

const styles = StyleSheet.create({
  bar: {
    width: '100%',
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'space-between',
    paddingHorizontal: 14,
    paddingVertical: 6,
    backgroundColor: 'rgba(14, 19, 23, 0.92)',
    borderTopWidth: 1,
    borderTopColor: COLORS.WHITE_12,
  },
  pointsPill: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: 6,
    backgroundColor: COLORS.MAROON_G4,
    paddingHorizontal: 10,
    paddingVertical: 5,
    borderRadius: 8,
    borderWidth: 1,
    borderColor: COLORS.TAHITI_GOLD,
  },
  pointsLabel: {
    color: COLORS.TEXT_SECONDARY,
    fontSize: 10,
    fontFamily: FONTS.BODY_BOLD,
  },
  pointsValue: {
    color: COLORS.SUNGLOW,
    fontSize: 14,
    fontWeight: 'bold',
    fontFamily: FONTS.HEADING,
  },
  actions: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: 8,
  },
  btn: {
    paddingHorizontal: 14,
    paddingVertical: 7,
    borderRadius: 8,
    minWidth: 74,
    alignItems: 'center',
  },
  btnText: {
    fontFamily: FONTS.HEADING,
    fontWeight: 'bold',
    fontSize: 12,
  },
});
