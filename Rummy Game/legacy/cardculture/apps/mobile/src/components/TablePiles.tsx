import { Card } from '@cardculture/rummy-engine';
import React from 'react';
import { StyleSheet, Text, TouchableOpacity, View } from 'react-native';
import { CARD_ASPECT_RATIO, COLORS, FONTS } from '../theme/tokens';
import { PlayingCard } from './PlayingCard';

export const JokerIndicator: React.FC<{
  wildJokerCard: Card | null;
  cardWidth: number;
  theme?: 'Classic' | 'Majestic' | 'Regal' | 'Grand';
}> = ({ wildJokerCard, cardWidth, theme }) => {
  if (!wildJokerCard) return null;
  return (
    <View style={styles.jokerWrap}>
      <View style={styles.jokerRotated}>
        <PlayingCard card={wildJokerCard} width={cardWidth * 0.88} theme={theme} disabled />
      </View>
      <Text style={styles.pileLabel}>JOKER</Text>
    </View>
  );
};

export const CardDeck: React.FC<{
  count: number;
  cardWidth: number;
  theme?: 'Classic' | 'Majestic' | 'Regal' | 'Grand';
  onPress?: () => void;
  disabled?: boolean;
}> = ({ count, cardWidth, theme, onPress, disabled }) => (
  <View style={styles.pileColumn}>
    <PlayingCard faceDown width={cardWidth} theme={theme} onPress={onPress} disabled={disabled} />
    <Text style={styles.pileLabel}>CLOSE ({count})</Text>
  </View>
);

export const DrawPile: React.FC<{
  closeDeckCount: number;
  wildJokerCard: Card | null;
  cardWidth: number;
  theme?: 'Classic' | 'Majestic' | 'Regal' | 'Grand';
  canPick: boolean;
  onPickClose: () => void;
}> = ({ closeDeckCount, wildJokerCard, cardWidth, theme, canPick, onPickClose }) => (
  <View style={styles.drawPileContainer}>
    <JokerIndicator wildJokerCard={wildJokerCard} cardWidth={cardWidth} theme={theme} />
    <View style={canPick ? styles.pickGlow : undefined}>
      <CardDeck
        count={closeDeckCount}
        cardWidth={cardWidth}
        theme={theme}
        onPress={onPickClose}
        disabled={!canPick}
      />
    </View>
  </View>
);

export const DiscardPile: React.FC<{
  topCard: Card | null;
  count: number;
  wildJokerRank: number | null;
  cardWidth: number;
  theme?: 'Classic' | 'Majestic' | 'Regal' | 'Grand';
  canPick: boolean;
  onPickOpen: () => void;
}> = ({ topCard, count, wildJokerRank, cardWidth, theme, canPick, onPickOpen }) => (
  <View style={styles.pileColumn}>
    <TouchableOpacity
      activeOpacity={0.85}
      disabled={!canPick || !topCard}
      onPress={onPickOpen}
      style={[
        styles.openSlot,
        { width: cardWidth, height: cardWidth * CARD_ASPECT_RATIO },
        canPick && styles.pickGlow,
      ]}
    >
      {topCard ? (
        <PlayingCard
          card={topCard}
          width={cardWidth}
          wildJokerRank={wildJokerRank}
          theme={theme}
          onPress={canPick ? onPickOpen : undefined}
          disabled={!canPick}
        />
      ) : (
        <Text style={styles.emptyText}>OPEN</Text>
      )}
    </TouchableOpacity>
    <Text style={styles.pileLabel}>OPEN ({count})</Text>
  </View>
);

export const FinishSlot: React.FC<{
  finishCard: Card | null;
  cardWidth: number;
  wildJokerRank: number | null;
  canFinish: boolean;
  onFinish: () => void;
}> = ({ finishCard, cardWidth, wildJokerRank, canFinish, onFinish }) => (
  <View style={styles.pileColumn}>
    <TouchableOpacity
      activeOpacity={0.85}
      disabled={!canFinish}
      onPress={onFinish}
      style={[
        styles.finishSlot,
        { width: cardWidth, height: cardWidth * CARD_ASPECT_RATIO },
        canFinish && styles.finishGlow,
      ]}
    >
      {finishCard ? (
        <PlayingCard card={finishCard} width={cardWidth} wildJokerRank={wildJokerRank} disabled />
      ) : (
        <Text style={[styles.finishLabel, canFinish && { color: COLORS.SUNGLOW }]}>FINISH</Text>
      )}
    </TouchableOpacity>
    <Text style={styles.pileLabel}>DECLARE</Text>
  </View>
);

const styles = StyleSheet.create({
  drawPileContainer: { flexDirection: 'row', alignItems: 'center', gap: 4 },
  jokerWrap: { alignItems: 'center', marginRight: -16, zIndex: 0 },
  jokerRotated: { transform: [{ rotate: '-18deg' }] },
  pileColumn: { alignItems: 'center', zIndex: 1 },
  pileLabel: { color: COLORS.TEXT_PRIMARY, fontFamily: FONTS.BODY_BOLD, fontSize: 9, marginTop: 4 },
  openSlot: {
    borderRadius: 6,
    borderWidth: 1,
    borderColor: 'rgba(255,255,255,0.2)',
    justifyContent: 'center',
    alignItems: 'center',
    backgroundColor: 'rgba(0,0,0,0.25)',
  },
  pickGlow: { borderRadius: 8, borderWidth: 2, borderColor: COLORS.TIMER_GREEN },
  emptyText: { color: COLORS.TEXT_SECONDARY, fontSize: 10 },
  finishSlot: {
    borderRadius: 6,
    borderWidth: 1.5,
    borderStyle: 'dashed',
    borderColor: 'rgba(255,255,255,0.35)',
    justifyContent: 'center',
    alignItems: 'center',
    backgroundColor: 'rgba(0,0,0,0.3)',
  },
  finishGlow: {
    borderColor: COLORS.SUNGLOW,
    backgroundColor: 'rgba(253, 200, 48, 0.16)',
  },
  finishLabel: {
    color: COLORS.TEXT_SECONDARY,
    fontFamily: FONTS.HEADING,
    fontSize: 9,
    fontWeight: 'bold',
  },
});
