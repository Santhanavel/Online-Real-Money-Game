import React from 'react';
import Svg, { Circle, Path, Rect, Text as SvgText } from 'react-native-svg';
import { COLORS } from '../theme/tokens';

export const ChipIcon: React.FC<{ size?: number }> = ({ size = 18 }) => (
  <Svg width={size} height={size} viewBox="0 0 24 24">
    <Circle cx="12" cy="12" r="10.5" fill="#FDC830" stroke="#9C5D00" strokeWidth="1.5" />
    <Circle cx="12" cy="12" r="7.5" fill="none" stroke="#FFFFFF" strokeWidth="1.2" strokeDasharray="3 2" />
    <Circle cx="12" cy="12" r="5" fill="#E48B05" />
    <SvgText x="12" y="15" fontSize="8" fontWeight="bold" fill="#FFFFFF" textAnchor="middle">
      ₹
    </SvgText>
  </Svg>
);

export const MenuIcon: React.FC<{ size?: number; color?: string }> = ({ size = 18, color = '#FFF' }) => (
  <Svg width={size} height={size} viewBox="0 0 24 24">
    <Rect x="3" y="5" width="18" height="2.4" rx="1.2" fill={color} />
    <Rect x="3" y="10.8" width="18" height="2.4" rx="1.2" fill={color} />
    <Rect x="3" y="16.6" width="18" height="2.4" rx="1.2" fill={color} />
  </Svg>
);

export const GiftIcon: React.FC<{ size?: number }> = ({ size = 16 }) => (
  <Svg width={size} height={size} viewBox="0 0 24 24">
    <Rect x="3" y="10" width="18" height="11" rx="2" fill="#FDC830" />
    <Rect x="2" y="7" width="20" height="4" rx="1" fill="#F37335" />
    <Rect x="10.5" y="7" width="3" height="14" fill="#FFFFFF" />
    <Path d="M12 7 C9 3, 5 5, 8 7 Z" fill="#FFE84C" />
    <Path d="M12 7 C15 3, 19 5, 16 7 Z" fill="#FFE84C" />
  </Svg>
);

export const HistoryIcon: React.FC<{ size?: number; color?: string }> = ({ size = 16, color = '#FFF' }) => (
  <Svg width={size} height={size} viewBox="0 0 24 24">
    <Circle cx="12" cy="12" r="9" fill="none" stroke={color} strokeWidth="2" />
    <Path d="M12 7 V12 L15.5 14" fill="none" stroke={color} strokeWidth="2" strokeLinecap="round" />
  </Svg>
);

export const SettingsIcon: React.FC<{ size?: number; color?: string }> = ({ size = 16, color = '#FFF' }) => (
  <Svg width={size} height={size} viewBox="0 0 24 24">
    <Circle cx="12" cy="12" r="3.5" fill="none" stroke={color} strokeWidth="2" />
    <Path
      d="M12 2v3M12 19v3M4.9 4.9l2.1 2.1M17 17l2.1 2.1M2 12h3M19 12h3M4.9 19.1L7 17M17 7l2.1-2.1"
      stroke={color}
      strokeWidth="2"
      strokeLinecap="round"
    />
  </Svg>
);

export const InfoIcon: React.FC<{ size?: number; color?: string }> = ({ size = 16, color = '#FFF' }) => (
  <Svg width={size} height={size} viewBox="0 0 24 24">
    <Circle cx="12" cy="12" r="9.5" fill="none" stroke={color} strokeWidth="1.8" />
    <Circle cx="12" cy="7.5" r="1.2" fill={color} />
    <Rect x="11" y="10.5" width="2" height="6.5" rx="1" fill={color} />
  </Svg>
);

export const TrophyIcon: React.FC<{ size?: number }> = ({ size = 22 }) => (
  <Svg width={size} height={size} viewBox="0 0 24 24">
    <Path d="M6 4h12v5a6 6 0 0 1-12 0V4z" fill={COLORS.SUNGLOW} />
    <Path d="M6 6H3v2a3 3 0 0 0 3 3M18 6h3v2a3 3 0 0 1-3 3" fill="none" stroke={COLORS.SUNGLOW} strokeWidth="1.8" />
    <Rect x="10.5" y="15" width="3" height="4" fill={COLORS.TAHITI_GOLD} />
    <Rect x="7" y="19" width="10" height="2.5" rx="1" fill={COLORS.SUNGLOW} />
  </Svg>
);

export const CardsFanIcon: React.FC<{ size?: number }> = ({ size = 34 }) => (
  <Svg width={size} height={size} viewBox="0 0 36 36">
    <Rect x="6" y="7" width="14" height="20" rx="2" fill="#FFFFFF" stroke="#BFBFBF" strokeWidth="1" transform="rotate(-12 13 17)" />
    <Rect x="14" y="6" width="14" height="20" rx="2" fill="#FFFFFF" stroke="#BFBFBF" strokeWidth="1" transform="rotate(10 21 16)" />
    <SvgText x="21" y="18" fontSize="10" fill="#D00036" textAnchor="middle">♥</SvgText>
  </Svg>
);
