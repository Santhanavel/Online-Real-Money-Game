import React from 'react';
import { Image, Pressable, StyleSheet, Text, View } from 'react-native';
import { getCardImageSource } from '../assets/cardAssets';
import type { CardThemeId } from '../theme/tokens';

const JOKER_HAT_IMG = require('../assets/ui/jokerhat.png');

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
  const source = getCardImageSource(themeId, suit, rank, faceDown);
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
        <Image
          source={source}
          style={{
            width: width - (selected ? 4 : 0),
            height: height - (selected ? 4 : 0),
            borderRadius: radius,
          }}
          resizeMode="stretch"
        />
        {!faceDown && isWildJoker ? (
          <View style={styles.jokerBadge}>
            <Image source={JOKER_HAT_IMG} style={styles.jokerHatImg} resizeMode="contain" />
          </View>
        ) : null}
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
    borderColor: '#E5A91A',
  },
  jokerBadge: {
    position: 'absolute',
    right: 2,
    bottom: 2,
    width: 17,
    height: 17,
    borderRadius: 9,
    backgroundColor: '#9B0088',
    alignItems: 'center',
    justifyContent: 'center',
    borderWidth: 1,
    borderColor: '#FDC830',
  },
  jokerHatImg: {
    width: 12,
    height: 12,
  },
});
