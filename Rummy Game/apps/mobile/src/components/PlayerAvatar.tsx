import React from 'react';
import { StyleSheet, View } from 'react-native';
import LinearGradient from 'react-native-linear-gradient';
import Svg, { Circle, Path } from 'react-native-svg';
import { CLUB_COLORS, COLORS } from '../theme/tokens';

const AVATAR_COLORS = ['#E48B05', '#2C9E2D', '#42AAFF', '#FB5263', '#9F59C0', '#3ADAE0'];

interface PlayerAvatarProps {
  avatarId?: number;
  clubTier?: string;
  size?: number;
}

export const PlayerAvatar: React.FC<PlayerAvatarProps> = ({
  avatarId = 0,
  clubTier = 'bronze',
  size = 44,
}) => {
  const borderColor = CLUB_COLORS[clubTier] ?? COLORS.BOURBON;
  const shirtColor = AVATAR_COLORS[avatarId % AVATAR_COLORS.length];

  return (
    <LinearGradient
      colors={['#433A22', '#88701C']}
      style={[
        styles.circle,
        {
          width: size,
          height: size,
          borderRadius: size / 2,
          borderColor,
        },
      ]}
    >
      <View style={styles.svgWrap}>
        <Svg width={size * 0.78} height={size * 0.78} viewBox="0 0 32 32">
          <Circle cx="16" cy="11" r="5.5" fill="#F5D0A9" />
          <Path d="M10.5 10 C10.5 5, 21.5 5, 21.5 10 C20 7, 12 7, 10.5 10 Z" fill="#1C1C1C" />
          <Path d="M5 29 C5 21, 27 21, 27 29 Z" fill={shirtColor} />
        </Svg>
      </View>
    </LinearGradient>
  );
};

const styles = StyleSheet.create({
  circle: {
    borderWidth: 2,
    justifyContent: 'center',
    alignItems: 'center',
    overflow: 'hidden',
  },
  svgWrap: {
    justifyContent: 'center',
    alignItems: 'center',
  },
});
