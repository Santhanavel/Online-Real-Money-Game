import { Card, isPrintedJoker, isWildJoker } from '@cardculture/rummy-engine';
import React from 'react';
import { StyleSheet, Text, TouchableOpacity, View } from 'react-native';
import LinearGradient from 'react-native-linear-gradient';
import Svg, { Circle, Path, Polygon, Rect, Text as SvgText } from 'react-native-svg';
import { CARD_ASPECT_RATIO, COLORS, FONTS } from '../theme/tokens';

interface PlayingCardProps {
  card?: Card;
  faceDown?: boolean;
  width: number;
  selected?: boolean;
  wildJokerRank?: number | null;
  theme?: 'Classic' | 'Majestic' | 'Regal' | 'Grand';
  onPress?: () => void;
  disabled?: boolean;
}

const RANK_LABELS: Record<number, string> = { 1: 'A', 11: 'J', 12: 'Q', 13: 'K' };

const SUIT_META: Record<string, { symbol: string; color: string }> = {
  spades: { symbol: '♠', color: '#141414' },
  hearts: { symbol: '♥', color: '#D00036' },
  diamonds: { symbol: '♦', color: '#D00036' },
  clubs: { symbol: '♣', color: '#141414' },
  joker: { symbol: '★', color: '#78006B' },
};

const BACK_PALETTES: Record<string, { grad: [string, string]; border: string }> = {
  Classic: { grad: ['#9E0D0E', '#4A0404'], border: '#FDC830' },
  Majestic: { grad: ['#52055D', '#1D0233'], border: '#E8D3AF' },
  Regal: { grad: ['#105E80', '#020037'], border: '#94CBFF' },
  Grand: { grad: ['#C2751A', '#5D0607'], border: '#FFE84C' },
};

const SuitPipSvg: React.FC<{ suit: string; size: number; color: string }> = ({ suit, size, color }) => {
  if (suit === 'hearts') {
    return (
      <Svg width={size} height={size} viewBox="0 0 24 24">
        <Path
          d="M12 21.35l-1.45-1.32C5.4 15.36 2 12.28 2 8.5 2 5.42 4.42 3 7.5 3c1.74 0 3.41.81 4.5 2.09C13.09 3.81 14.76 3 16.5 3 19.58 3 22 5.42 22 8.5c0 3.78-3.4 6.86-8.55 11.54L12 21.35z"
          fill={color}
        />
      </Svg>
    );
  }
  if (suit === 'diamonds') {
    return (
      <Svg width={size} height={size} viewBox="0 0 24 24">
        <Polygon points="12,2 21,12 12,22 3,12" fill={color} />
      </Svg>
    );
  }
  if (suit === 'spades') {
    return (
      <Svg width={size} height={size} viewBox="0 0 24 24">
        <Path
          d="M12 2C9 6.5 3 10.5 3 14.5a4.5 4.5 0 0 0 7.7 3.2L9.5 22h5l-1.2-4.3A4.5 4.5 0 0 0 21 14.5C21 10.5 15 6.5 12 2z"
          fill={color}
        />
      </Svg>
    );
  }
  if (suit === 'clubs') {
    return (
      <Svg width={size} height={size} viewBox="0 0 24 24">
        <Circle cx="12" cy="7" r="4.2" fill={color} />
        <Circle cx="7" cy="13.5" r="4.2" fill={color} />
        <Circle cx="17" cy="13.5" r="4.2" fill={color} />
        <Polygon points="10.5,14 13.5,14 14.5,22 9.5,22" fill={color} />
      </Svg>
    );
  }
  return (
    <Svg width={size} height={size} viewBox="0 0 24 24">
      <Path d="M4 17l2-9 6 4 6-4 2 9H4z" fill="#78006B" />
      <Circle cx="6" cy="7" r="1.8" fill="#FDC830" />
      <Circle cx="12" cy="5" r="2" fill="#FDC830" />
      <Circle cx="18" cy="7" r="1.8" fill="#FDC830" />
      <Rect x="4" y="18" width="16" height="2.5" rx="1" fill="#FDC830" />
    </Svg>
  );
};

export const PlayingCard: React.FC<PlayingCardProps> = ({
  card,
  faceDown = false,
  width,
  selected = false,
  wildJokerRank = null,
  theme = 'Classic',
  onPress,
  disabled = false,
}) => {
  const height = width * CARD_ASPECT_RATIO;
  const borderRadius = height * 0.06;

  if (faceDown || !card) {
    const pal = BACK_PALETTES[theme] ?? BACK_PALETTES.Classic;
    return (
      <TouchableOpacity
        activeOpacity={0.85}
        disabled={disabled || !onPress}
        onPress={onPress}
        style={[
          styles.cardBase,
          { width, height, borderRadius, transform: [{ translateY: selected ? -14 : 0 }] },
        ]}
      >
        <LinearGradient colors={[...pal.grad]} style={[styles.backInner, { borderRadius: borderRadius - 1 }]}>
          <Svg width="100%" height="100%" viewBox="0 0 70 100">
            <Rect x="4" y="4" width="62" height="92" rx="4" fill="none" stroke={pal.border} strokeWidth="1.5" />
            <Polygon points="35,14 58,50 35,86 12,50" fill="none" stroke={pal.border} strokeWidth="1.2" opacity="0.7" />
            <Polygon points="35,24 50,50 35,76 20,50" fill={pal.border} opacity="0.18" />
            <Circle cx="35" cy="50" r="10" fill="none" stroke={pal.border} strokeWidth="1.4" />
            <SvgText x="35" y="54" fontSize="10" fontWeight="bold" fill={pal.border} textAnchor="middle">
              CC
            </SvgText>
          </Svg>
        </LinearGradient>
      </TouchableOpacity>
    );
  }

  const printed = isPrintedJoker(card);
  const wild = isWildJoker(card, wildJokerRank as any);
  const rankText = printed ? 'JKR' : RANK_LABELS[card.rank] ?? String(card.rank);
  const meta = SUIT_META[card.suit] ?? SUIT_META.spades;
  const isCourt = !printed && card.rank >= 11;

  return (
    <TouchableOpacity
      activeOpacity={0.9}
      disabled={disabled || !onPress}
      onPress={onPress}
      style={[
        styles.cardBase,
        selected && styles.cardSelected,
        { width, height, borderRadius, transform: [{ translateY: selected ? -14 : 0 }] },
      ]}
    >
      <LinearGradient
        colors={['#FFFFFF', '#FAFAFA', '#EFEFEF']}
        style={[styles.faceInner, { borderRadius: borderRadius - 1 }]}
      >
        {/* Top-left corner index */}
        <View style={styles.cornerTop}>
          <Text style={[styles.rankText, { color: meta.color, fontSize: Math.max(10, width * 0.25) }]}>
            {rankText}
          </Text>
          <SuitPipSvg suit={card.suit} size={Math.max(8, width * 0.2)} color={meta.color} />
        </View>

        {/* Center artwork */}
        <View style={styles.center}>
          {isCourt ? (
            <View style={[styles.courtFrame, { borderColor: meta.color }]}>
              <Text style={[styles.courtLetter, { color: meta.color, fontSize: width * 0.34 }]}>
                {rankText}
              </Text>
              <SuitPipSvg suit={card.suit} size={width * 0.28} color={meta.color} />
            </View>
          ) : (
            <SuitPipSvg suit={card.suit} size={Math.max(16, width * 0.48)} color={meta.color} />
          )}
        </View>

        {/* Bottom-right mirrored corner index */}
        <View style={styles.cornerBottom}>
          <Text style={[styles.rankText, { color: meta.color, fontSize: Math.max(9, width * 0.22) }]}>
            {rankText}
          </Text>
        </View>

        {wild && (
          <View style={styles.jokerBadge}>
            <Text style={styles.jokerBadgeText}>★</Text>
          </View>
        )}
      </LinearGradient>
    </TouchableOpacity>
  );
};

const styles = StyleSheet.create({
  cardBase: {
    backgroundColor: '#FFFFFF',
    borderWidth: 1,
    borderColor: '#C8C8C8',
    elevation: 5,
    shadowColor: '#000',
    shadowOffset: { width: 0, height: 2 },
    shadowOpacity: 0.35,
    shadowRadius: 3,
  },
  cardSelected: {
    borderColor: COLORS.SUNGLOW,
    borderWidth: 2.2,
    elevation: 9,
  },
  faceInner: {
    flex: 1,
    padding: 3,
    justifyContent: 'space-between',
  },
  backInner: {
    flex: 1,
    margin: 2,
    overflow: 'hidden',
  },
  cornerTop: {
    alignItems: 'center',
    alignSelf: 'flex-start',
  },
  cornerBottom: {
    alignItems: 'center',
    alignSelf: 'flex-end',
    transform: [{ rotate: '180deg' }],
  },
  rankText: {
    fontFamily: FONTS.HEADING,
    fontWeight: 'bold',
    lineHeight: 15,
  },
  center: {
    flex: 1,
    justifyContent: 'center',
    alignItems: 'center',
  },
  courtFrame: {
    width: '68%',
    height: '66%',
    borderWidth: 1,
    borderRadius: 4,
    backgroundColor: 'rgba(253, 200, 48, 0.08)',
    justifyContent: 'center',
    alignItems: 'center',
  },
  courtLetter: {
    fontFamily: FONTS.HEADING,
    fontWeight: 'bold',
    lineHeight: 20,
  },
  jokerBadge: {
    position: 'absolute',
    bottom: 3,
    left: 3,
    backgroundColor: COLORS.SUNGLOW,
    borderRadius: 7,
    width: 14,
    height: 14,
    justifyContent: 'center',
    alignItems: 'center',
    borderWidth: 1,
    borderColor: '#9C5D00',
  },
  jokerBadgeText: {
    fontSize: 9,
    fontWeight: 'bold',
    color: COLORS.TEXT_BLACK,
  },
});
