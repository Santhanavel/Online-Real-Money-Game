export type CardThemeId = 'classic' | 'grand' | 'deluxe' | 'regal';

export const COLORS = {
  brandPrimary: '#4A0A0E',
  brandDark: '#360609',
  brandLight: '#7B1117',
  authBg: '#12161D',
  authCard: '#1B212C',
  tableFelt: '#0D5C2E',
  tableFeltDark: '#073A1C',
  tableFrame: '#0E1116',
  ctaGreen: '#1CA848',
  ctaGold: '#D4A024',
  ctaGoldBright: '#E5A91A',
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

/** Exact color tokens from RummyCulture APK module_1053.js */
export const REA_COLORS = {
  primary1: '#FDC830',
  primary2: '#F37335',
  primary3: '#220027',
  secondary1: '#E8D3AF',
  secondary2: '#CDA777',
  accent1: '#191D1F',
  accent3: '#DB192C',
  success1: '#47C147',
  success2: '#175C17',
  jokerGreen: '#78D621',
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
