import React from 'react';
import { Pressable, StyleSheet, Text, View } from 'react-native';
import { CardBackArt, CardFaceArt } from './art/CardArt';
import type { CardThemeId } from '../theme/tokens';

export type CardSuit = 'spades' | 'hearts' | 'diamonds' | 'clubs' | 'joker';

export interface PlayingCardProps {
  suit: CardSuit;
  rank: string;
  faceDown?: boolean;
  isWildJoker?: boolean;
  selected?: boolean;
  themeId?: CardThemeId;
  width?: number;
  height?: number;
  borderRadius?: number;
  onPress?: () => void;
}

export function PlayingCard({
  suit,
  rank,
  faceDown = false,
  isWildJoker = false,
  selected = false,
  themeId = 'classic',
  width = 58,
  height = 81,
  borderRadius,
  onPress,
}: PlayingCardProps) {
  const radius = borderRadius ?? Math.max(2, Math.round(height * 0.05));

  return (
    <View style={[styles.wrapper, selected && styles.selectedLift]}>
      <Pressable
        onPress={onPress}
        disabled={!onPress}
        style={[
          styles.cardContainer,
          { width, height, borderRadius: radius },
          selected && styles.selectedBorder,
        ]}>
        {faceDown ? (
          <CardBackArt themeId={themeId} width={width - (selected ? 4 : 0)} height={height - (selected ? 4 : 0)} />
        ) : (
          <CardFaceArt suit={suit} rank={rank} themeId={themeId} width={width - (selected ? 4 : 0)} height={height - (selected ? 4 : 0)} />
        )}
      </Pressable>
    </View>
  );
}

const styles = StyleSheet.create({
  wrapper: {
    marginHorizontal: 1.5,
  },
  selectedLift: {
    transform: [{ translateY: -14 }],
  },
  cardContainer: {
    overflow: 'hidden',
    backgroundColor: '#FFFFFF',
    borderWidth: 0.75,
    borderColor: 'rgba(0,0,0,0.18)',
    elevation: 4,
    shadowColor: '#000',
    shadowOffset: { width: 0, height: 2 },
    shadowOpacity: 0.35,
    shadowRadius: 3,
  },
  selectedBorder: {
    borderWidth: 2,
    borderColor: '#E8B84A',
  },
  wildFrame: {
    position: 'absolute', left: 0, right: 0, top: 0, bottom: 0,
    borderWidth: 2.5,
    borderColor: '#F5B400',
    backgroundColor: 'rgba(245,180,0,0.10)',
  },
  wildTag: {
    position: 'absolute',
    left: 0,
    bottom: 3,
    width: '20%',
    minWidth: 9,
    backgroundColor: '#F5B400',
    borderTopRightRadius: 4,
    borderBottomRightRadius: 4,
    alignItems: 'center',
    justifyContent: 'space-evenly',
  },
  wildTagText: {
    color: '#3A2200',
    fontWeight: '900',
    includeFontPadding: false,
  },
  jokerBadge: {
    position: 'absolute',
    right: 2,
    bottom: 2,
    width: 17,
    height: 17,
    borderRadius: 9,
    alignItems: 'center',
    justifyContent: 'center',
  },
  jokerHatImg: {
    width: 12,
    height: 12,
  },
});
