import { Card, evaluateHand, MeldType } from '@cardculture/rummy-engine';
import React from 'react';
import { ScrollView, StyleSheet, Text, View } from 'react-native';
import LinearGradient from 'react-native-linear-gradient';
import { COLORS, FONTS } from '../theme/tokens';
import { PlayingCard } from './PlayingCard';

interface PlayerHandProps {
  groups: { id: string; cards: Card[] }[];
  selectedIds: string[];
  wildJokerRank: number | null;
  cardWidth: number;
  visibleCardWidth: number;
  cardTheme: 'Classic' | 'Majestic' | 'Regal' | 'Grand';
  expectedCardCount?: number;
  onToggleCard: (cardId: string) => void;
}

const MELD_LABELS: Record<MeldType, string> = {
  [MeldType.PURE_SEQUENCE]: 'Pure Seq',
  [MeldType.IMPURE_SEQUENCE]: 'Impure Seq',
  [MeldType.SET]: 'Set',
  [MeldType.INVALID]: 'Invalid',
};

export const PlayerHand: React.FC<PlayerHandProps> = ({
  groups,
  selectedIds,
  wildJokerRank,
  cardWidth,
  visibleCardWidth,
  cardTheme,
  expectedCardCount = 13,
  onToggleCard,
}) => {
  const evaluation = evaluateHand(groups, wildJokerRank as any, expectedCardCount, 80);

  return (
    <View style={styles.wrapper}>
      <ScrollView
        horizontal
        showsHorizontalScrollIndicator={false}
        contentContainerStyle={styles.scrollContent}
      >
        {evaluation.groups.map((grp) => {
          const isValid = grp.type !== MeldType.INVALID;
          const badgeColors = isValid ? COLORS.MELD_VALID : COLORS.MELD_INVALID;
          return (
            <View key={grp.id} style={styles.groupContainer}>
              <View style={styles.cardsRow}>
                {grp.cards.map((card, cIdx) => {
                  const isSelected = selectedIds.includes(card.id);
                  return (
                    <View
                      key={card.id}
                      style={{
                        marginLeft: cIdx === 0 ? 0 : -(cardWidth - visibleCardWidth),
                        zIndex: cIdx + 1,
                      }}
                    >
                      <PlayingCard
                        card={card}
                        width={cardWidth}
                        selected={isSelected}
                        wildJokerRank={wildJokerRank}
                        theme={cardTheme}
                        onPress={() => onToggleCard(card.id)}
                      />
                    </View>
                  );
                })}
              </View>
              <LinearGradient colors={[...badgeColors]} style={styles.meldBadge}>
                <Text style={styles.meldText}>
                  {MELD_LABELS[grp.type]} • {grp.points}
                </Text>
              </LinearGradient>
            </View>
          );
        })}
      </ScrollView>
    </View>
  );
};

const styles = StyleSheet.create({
  wrapper: {
    width: '100%',
    justifyContent: 'center',
  },
  scrollContent: {
    paddingHorizontal: 16,
    alignItems: 'flex-end',
    gap: 12,
  },
  groupContainer: {
    alignItems: 'center',
  },
  cardsRow: {
    flexDirection: 'row',
    alignItems: 'flex-end',
    paddingTop: 14,
  },
  meldBadge: {
    marginTop: 4,
    paddingHorizontal: 8,
    paddingVertical: 2,
    borderRadius: 6,
  },
  meldText: {
    color: COLORS.TEXT_PRIMARY_SOLID,
    fontFamily: FONTS.BODY_BOLD,
    fontSize: 10,
    fontWeight: '700',
  },
});
