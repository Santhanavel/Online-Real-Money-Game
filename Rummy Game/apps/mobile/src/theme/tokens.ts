export type CardThemeId = 'classic' | 'grand' | 'deluxe' | 'regal';

export const COLORS = {
  brandPrimary: '#0B1530',
  brandDark: '#070E22',
  brandLight: '#1C2B57',
  authBg: '#12161D',
  authCard: '#1B212C',
  tableFelt: '#0F5F5C',
  tableFeltDark: '#083B3C',
  tableFrame: '#0E1116',
  ctaGreen: '#1CA848',
  ctaGold: '#D9982B',
  ctaGoldBright: '#E8B84A',
  dangerRed: '#D93025',
  pointsPurple: '#4B1C8C',
  pool101Green: '#0D7A3E',
  dealsBlue: '#14489E',
  pool61Teal: '#0C6E7C',
  pool201Red: '#9E1B24',
  modalGreen: '#0B3B1E',
  textPrimary: '#FFFFFF',
  textMuted: '#A8B3C5',
  borderSubtle: 'rgba(255,255,255,0.14)',
} as const;

/** RummyLife brand palette (original). */
export const BRAND_COLORS = {
  primary1: '#E8B84A', // royal gold
  primary2: '#FF7A59', // coral accent
  primary3: '#0B1530', // midnight navy
  secondary1: '#E6EDF7',
  secondary2: '#9FB3D1',
  accent1: '#111827',
  accent3: '#E5484D',
  success1: '#2EC27E',
  success2: '#14532D',
  jokerGreen: '#5EEAD4',
} as const;

export const FONTS = {
  regular: 'Barlow-Regular',
  medium: 'Barlow-Medium',
  semiBold: 'Barlow-SemiBold',
  bold: 'Barlow-Bold',
  dmRegular: 'DMSans-Regular',
  dmMedium: 'DMSans-Medium',
  dmBold: 'DMSans-Bold',
  openRegular: 'OpenSans-Regular',
  openSemiBold: 'OpenSans-SemiBold',
  openBold: 'OpenSans-Bold',
  mono: 'FiraMono-Medium',
  rupee: 'Indian-Rupee',
} as const;

export const CARD_THEMES: Record<
  CardThemeId,
  { label: string; backBg: string; backAccent: string; faceBg: string; border: string }
> = {
  classic: {
    label: 'Classic',
    backBg: '#8B141B',
    backAccent: '#E5A91A',
    faceBg: '#FFFFFF',
    border: '#CBD5E1',
  },
  grand: {
    label: 'Grand',
    backBg: '#143E78',
    backAccent: '#F2C94C',
    faceBg: '#FFFDF7',
    border: '#D4AF37',
  },
  deluxe: {
    label: 'Majestic',
    backBg: '#0F5C3A',
    backAccent: '#A7F3D0',
    faceBg: '#F8FAFC',
    border: '#94A3B8',
  },
  regal: {
    label: 'Regal',
    backBg: '#4B1C8C',
    backAccent: '#FDE68A',
    faceBg: '#FFFBEB',
    border: '#C084FC',
  },
};
