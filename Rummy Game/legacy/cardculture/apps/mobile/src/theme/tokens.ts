import { Dimensions } from 'react-native';

export const COLORS = {
  // Brand & Lobby Maroon Palette (exact APK tokens)
  APP_THEME: '#380000',
  GAMEDETAILS_MAINBG: '#350502',
  GAMEDETAILS_BG: '#820201',
  MAROON_G1: '#280304',
  MAROON_G2: '#9E0D0E',
  MAROON_G3: '#41050A',
  MAROON_G4: '#320404',
  DARK_RED: '#2A0302',
  POPUP_GRADIENT: ['#2B0204', '#9E0E0F'] as const,

  // Account / Wallet Dark Teal-Black Palette
  APP_BG_COLOR: '#0A1615',
  LOGIN_EDITBOX: '#181C20',
  BLACK_BACKGROUND: '#0E1317',
  BOTTOM_SHEET: '#191D1F',
  BOTTOM_SHEET_SEPARATOR: '#35383A',
  MODAL_BORDER: '#34373B',
  RESULT_WINDOW_BG: '#101317',

  // CTAs & Accents
  GOLD_GRADIENT: ['#FDC830', '#F37335'] as const,
  GREEN_GRADIENT: ['#2C9E2D', '#058C04'] as const,
  SORT_GRADIENT: ['#B4EC51', '#429321'] as const,
  GROUP_GRADIENT: ['#FFE84C', '#FFAA00'] as const,
  DROP_GRADIENT: ['#F5515F', '#9F041B'] as const,
  DECLARE_GRADIENT: ['#B4EC51', '#429321'] as const,
  TAHITI_GOLD: '#E48B05',
  SUNGLOW: '#FDC830',
  JAFFA: '#F37335',
  RED_D0: '#D00036',
  BOURBON: '#C2751A',

  // Meld Validation Tags
  MELD_VALID: ['#055843', '#23713F'] as const,
  MELD_INVALID: ['#740009', '#972424'] as const,

  // Turn Timer Phases
  TIMER_GREEN: '#79FE0C',
  TIMER_YELLOW: '#FFCE44',
  TIMER_RED: '#D33132',

  // Text
  TEXT_PRIMARY_SOLID: '#FFFFFF',
  TEXT_PRIMARY: 'rgba(255, 255, 255, 0.88)',
  TEXT_SECONDARY: 'rgba(255, 255, 255, 0.5)',
  TEXT_TERTIARY: 'rgba(255, 255, 255, 0.24)',
  TEXT_BLACK: '#000000',
  WHITE_12: 'rgba(255, 255, 255, 0.12)',
  WHITE_08: 'rgba(255, 255, 255, 0.08)',
  BLACK_60: 'rgba(0, 0, 0, 0.6)',
};

export const FONTS = {
  HEADING: 'Barlow-Bold',
  HEADING_SEMI: 'Barlow-SemiBold',
  BODY: 'DMSans-Regular',
  BODY_MEDIUM: 'DMSans-Medium',
  BODY_BOLD: 'DMSans-Bold',
  MONO: 'FiraMono-Medium',
};

export const TIMER_PHASES = {
  high: 30,
  mid: 13,
  low: 7,
};

export const CARD_ASPECT_RATIO = 1 / 0.7; // 1.4285714

export const PLAYER_COORDINATES: Record<number, { x: number; y: number }[]> = {
  1: [{ x: 50, y: 0 }],
  2: [
    { x: 25, y: 0 },
    { x: 75, y: 0 },
  ],
  3: [
    { x: 20, y: 0 },
    { x: 50, y: 0 },
    { x: 80, y: 0 },
  ],
  4: [
    { x: 15, y: 0 },
    { x: 35, y: 0 },
    { x: 65, y: 0 },
    { x: 85, y: 0 },
  ],
  5: [
    { x: 15, y: 0 },
    { x: 30, y: 0 },
    { x: 50, y: 0 },
    { x: 70, y: 0 },
    { x: 85, y: 0 },
  ],
};

export function getLandscapeMetrics() {
  const { width, height } = Dimensions.get('window');
  const L_WIDTH = Math.max(width, height);
  const L_HEIGHT = Math.min(width, height);
  const headerHeight = 0.07 * L_HEIGHT;
  const controlsHeight = 0.14 * L_HEIGHT;
  const playAreaHeight = L_HEIGHT - headerHeight;
  const handDeckHeight = 0.28 * playAreaHeight;
  const handCardWidth = handDeckHeight / CARD_ASPECT_RATIO;
  const tableDeckHeight = 0.23 * L_HEIGHT;
  const tableCardHeight = 0.7 * tableDeckHeight;
  const tableCardWidth = tableCardHeight / CARD_ASPECT_RATIO;

  return {
    width: L_WIDTH,
    height: L_HEIGHT,
    headerHeight,
    controlsHeight,
    playAreaHeight,
    handDeckHeight,
    handCardWidth,
    handCardVisibleWidth: Math.floor(0.4 * handCardWidth),
    tableDeckWidth: 0.38 * L_WIDTH,
    tableDeckHeight,
    tableCardWidth,
    tableCardHeight,
    tableAspectRatio: 3.27,
  };
}

export const CLUB_COLORS: Record<string, string> = {
  bronze: '#543C33',
  silver: '#696C6E',
  gold: '#D3AB1E',
  diamond: '#105E80',
  platinum: '#717478',
  vip: '#2E5A95',
};

export const LANGUAGES = [
  { key: 'en', display: 'English', letters: 'Aa' },
  { key: 'hi', display: 'हिन्दी', letters: 'आ' },
  { key: 'ta', display: 'தமிழ்', letters: 'ஆ' },
  { key: 'kn', display: 'ಕನ್ನಡ', letters: 'ಎ' },
  { key: 'te', display: 'తెలుగు', letters: 'ఒ' },
  { key: 'ml', display: 'മലയാളം', letters: 'അ' },
];
