import React, { useState } from 'react';
import { Pressable, StyleSheet, Text, View } from 'react-native';
import Svg, { Defs, LinearGradient, Rect, Stop } from 'react-native-svg';
import { GameIcon, type GameIconName } from '../components/art/GameIcon';
import { PlayingCard, type CardSuit } from '../components/PlayingCard';
import { GoldButton, IconBadge, Panel, Screen, ScreenHeader, UI } from '../components/ui/Premium';
import { getPoolConfig } from '../engine/localBotRummy';
import type { PoolMode } from '../navigation/types';
import { useAppStore } from '../store/useAppStore';
import { FONTS } from '../theme/tokens';

export const POOL_MODES: { id: PoolMode; accent: string; bg: string }[] = [
  { id: 'pool_61', accent: '#5BC0EB', bg: '#123E78' },
  { id: 'pool_101', accent: '#2DD4BF', bg: '#0F4C5C' },
  { id: 'pool_201', accent: '#E8B84A', bg: '#3B1F5C' },
  { id: 'pool_241', accent: '#FF7A59', bg: '#5C1F2E' },
];

type C = { suit: CardSuit; rank: string; wild?: boolean };

const EXAMPLES: { title: string; caption: string; ok: boolean; cards: C[] }[] = [
  {
    title: 'Pure Sequence',
    caption: '3+ cards in a row, same suit, no joker',
    ok: true,
    cards: [
      { suit: 'hearts', rank: '5' },
      { suit: 'hearts', rank: '6' },
      { suit: 'hearts', rank: '7' },
      { suit: 'hearts', rank: '8' },
    ],
  },
  {
    title: 'Impure Sequence',
    caption: 'A joker can fill the gap',
    ok: true,
    cards: [
      { suit: 'spades', rank: '9' },
      { suit: 'joker', rank: 'JOKER' },
      { suit: 'spades', rank: 'J' },
    ],
  },
  {
    title: 'Set',
    caption: 'Same rank, different suits',
    ok: true,
    cards: [
      { suit: 'clubs', rank: 'Q' },
      { suit: 'diamonds', rank: 'Q' },
      { suit: 'hearts', rank: 'Q' },
    ],
  },
  {
    title: 'Not valid',
    caption: 'Mixed suits are not a sequence',
    ok: false,
    cards: [
      { suit: 'clubs', rank: '4' },
      { suit: 'hearts', rank: '5' },
      { suit: 'clubs', rank: '6' },
    ],
  },
];

function MeldExample({ ex, theme }: { ex: (typeof EXAMPLES)[number]; theme: ReturnType<typeof useAppStore.getState>['cardTheme'] }) {
  return (
    <Panel style={styles.meldCard} glow={ex.ok ? 'rgba(46,194,126,0.45)' : 'rgba(255,122,89,0.45)'}>
      <View style={styles.meldTop}>
        <View style={[styles.okDot, { backgroundColor: ex.ok ? UI.green : UI.coral }]}>
          <GameIcon name={ex.ok ? 'check' : 'leave'} size={11} color="#0B1530" />
        </View>
        <Text style={styles.meldTitle}>{ex.title}</Text>
      </View>
      <View style={styles.fan}>
        {ex.cards.map((c, i) => (
          <View key={i} style={{ marginLeft: i === 0 ? 0 : -18 }}>
            <PlayingCard suit={c.suit} rank={c.rank} themeId={theme} width={52} height={73} />
          </View>
        ))}
      </View>
      <Text style={styles.meldCaption}>{ex.caption}</Text>
    </Panel>
  );
}

function StatTile({ icon, value, label, color }: { icon: GameIconName; value: string; label: string; color: string }) {
  return (
    <View style={styles.statTile}>
      <IconBadge name={icon} size={32} color={color} ring={color} />
      <Text style={[styles.statValue, { color }]}>{value}</Text>
      <Text style={styles.statLabel}>{label}</Text>
    </View>
  );
}

/** Elimination meter: shows where a player is knocked out and the rejoin cut-off. */
function EliminationMeter({ limit, rejoinMax, accent }: { limit: number; rejoinMax: number; accent: string }) {
  const rejoinPct = Math.min(100, (rejoinMax / limit) * 100);
  return (
    <View style={styles.meterWrap}>
      <Svg width="100%" height={16}>
        <Defs>
          <LinearGradient id="meter" x1="0" y1="0" x2="1" y2="0">
            <Stop offset="0" stopColor={UI.green} />
            <Stop offset="0.7" stopColor={UI.gold} />
            <Stop offset="1" stopColor={UI.coral} />
          </LinearGradient>
        </Defs>
        <Rect x="0" y="3" width="100%" height="10" rx="5" fill="url(#meter)" />
        <Rect x={`${rejoinPct}%`} y="0" width="3" height="16" fill="#FFFFFF" />
      </Svg>
      <View style={styles.meterLabels}>
        <Text style={styles.meterText}>0 pts</Text>
        <Text style={[styles.meterText, { color: UI.text }]}>Rejoin ≤ {rejoinMax}</Text>
        <Text style={[styles.meterText, { color: accent }]}>Out at {limit}</Text>
      </View>
    </View>
  );
}

export function RulesView({
  initialMode = 'pool_101',
  onBack,
  onPlay,
}: {
  initialMode?: PoolMode;
  onBack: () => void;
  onPlay: (mode: PoolMode) => void;
}) {
  const [mode, setMode] = useState<PoolMode>(initialMode);
  const cardTheme = useAppStore(s => s.cardTheme);
  const cfg = getPoolConfig(mode);
  const meta = POOL_MODES.find(m => m.id === mode) ?? POOL_MODES[1];
  const rejoinMax = cfg.limit - cfg.firstDrop - 2;

  return (
    <Screen testID="route-Rules">
      <ScreenHeader
        title="How to Play"
        subtitle="13 cards · 2 decks + 2 jokers"
        onBack={onBack}
        right={
          <View style={styles.headRight}>
            <View style={styles.tabs}>
              {POOL_MODES.map(m => {
                const active = m.id === mode;
                return (
                  <Pressable
                    key={m.id}
                    onPress={() => setMode(m.id)}
                    style={[styles.tab, { borderColor: active ? m.accent : UI.border }, active && { backgroundColor: m.bg }]}>
                    <Text style={[styles.tabText, active && { color: m.accent }]}>{getPoolConfig(m.id).limit}</Text>
                  </Pressable>
                );
              })}
            </View>
            <GoldButton label={`Play ${cfg.label}`} icon="cards" onPress={() => onPlay(mode)} />
          </View>
        }
      />
      <View style={styles.body}>
        <View style={styles.goalRow}>
          <IconBadge name="trophy" size={28} />
          <Text style={styles.goalText}>
            Arrange all 13 cards into sequences and sets. You need <Text style={styles.em}>2 sequences</Text>, and at
            least <Text style={styles.em}>1 must be pure</Text>. The last player under {cfg.limit} points wins the pool.
          </Text>
        </View>

        <View style={styles.meldRow}>
          {EXAMPLES.map(ex => (
            <MeldExample key={ex.title} ex={ex} theme={cardTheme} />
          ))}
        </View>

        <View style={styles.bottomRow}>
          <Panel style={styles.dropPanel}>
            <Text style={styles.sectionLabel}>POINTS IF YOU DROP OR LOSE</Text>
            <View style={styles.statRow}>
              <StatTile icon="leave" value={`${cfg.firstDrop}`} label="First drop" color={UI.green} />
              <StatTile icon="timer" value={`${cfg.middleDrop}`} label="Middle drop" color={UI.gold} />
              <StatTile icon="cards" value="80" label="Full count (max)" color={UI.coral} />
            </View>
          </Panel>
          <Panel style={styles.meterPanel} glow={meta.accent}>
            <Text style={styles.sectionLabel}>ELIMINATION</Text>
            <EliminationMeter limit={cfg.limit} rejoinMax={rejoinMax} accent={meta.accent} />
            <View style={styles.jokerRow}>
              <PlayingCard suit="joker" rank="JOKER" themeId={cardTheme} width={38} height={53} />
              <PlayingCard suit="diamonds" rank="7" isWildJoker themeId={cardTheme} width={38} height={53} />
              <Text style={styles.jokerText}>Printed jokers and the wild-joker rank can replace any card.</Text>
            </View>
          </Panel>
        </View>
      </View>
    </Screen>
  );
}

const styles = StyleSheet.create({
  headRight: { flexDirection: 'row', alignItems: 'center', gap: 10 },
  tabs: { flexDirection: 'row', gap: 6 },
  tab: { borderWidth: 1, borderRadius: 16, paddingHorizontal: 12, paddingVertical: 6 },
  tabText: { color: UI.muted, fontFamily: FONTS.bold, fontSize: 12, letterSpacing: 0.6 },
  body: { flex: 1, gap: 8 },
  goalRow: { flexDirection: 'row', alignItems: 'center', gap: 10 },
  goalText: { flex: 1, color: UI.muted, fontFamily: FONTS.medium, fontSize: 12, lineHeight: 16 },
  em: { color: UI.gold, fontFamily: FONTS.bold },
  meldRow: { flexDirection: 'row', gap: 10 },
  meldCard: { flex: 1, gap: 4, padding: 10, alignItems: 'center' },
  meldTop: { flexDirection: 'row', alignItems: 'center', gap: 6, alignSelf: 'flex-start' },
  okDot: { width: 18, height: 18, borderRadius: 9, alignItems: 'center', justifyContent: 'center' },
  meldTitle: { color: UI.text, fontFamily: FONTS.bold, fontSize: 13 },
  fan: { flexDirection: 'row', paddingVertical: 2 },
  meldCaption: { color: UI.muted, fontFamily: FONTS.medium, fontSize: 10, textAlign: 'center' },
  bottomRow: { flex: 1, flexDirection: 'row', gap: 10 },
  dropPanel: { flex: 1.1, gap: 6, paddingVertical: 10, justifyContent: 'center' },
  meterPanel: { flex: 1, gap: 6, paddingVertical: 10, justifyContent: 'center' },
  sectionLabel: { color: UI.muted, fontFamily: FONTS.semiBold, fontSize: 11, letterSpacing: 1.2 },
  statRow: { flexDirection: 'row', justifyContent: 'space-around' },
  statTile: { alignItems: 'center', gap: 2 },
  statValue: { fontFamily: FONTS.bold, fontSize: 20 },
  statLabel: { color: UI.muted, fontFamily: FONTS.medium, fontSize: 10 },
  meterWrap: { gap: 4 },
  meterLabels: { flexDirection: 'row', justifyContent: 'space-between' },
  meterText: { color: UI.muted, fontFamily: FONTS.semiBold, fontSize: 10 },
  jokerRow: { flexDirection: 'row', alignItems: 'center', gap: 6 },
  jokerText: { flex: 1, color: UI.muted, fontFamily: FONTS.medium, fontSize: 11 },
});
