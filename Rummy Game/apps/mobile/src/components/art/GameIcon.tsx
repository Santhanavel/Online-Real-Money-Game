/**
 * RummyLife original icon set (24x24 grid, rounded stroke style).
 */
import React, { memo } from 'react';
import Svg, { Circle, G, Path, Rect } from 'react-native-svg';
import { starPath } from './suits';

export type GameIconName =
  | 'leave'
  | 'settings'
  | 'help'
  | 'trophy'
  | 'discards'
  | 'history'
  | 'show'
  | 'discard'
  | 'group'
  | 'cash'
  | 'practice'
  | 'tournament'
  | 'myGames'
  | 'plus'
  | 'wallet'
  | 'medal'
  | 'star'
  | 'sound'
  | 'mute'
  | 'vibrate'
  | 'palette'
  | 'server'
  | 'user'
  | 'logout'
  | 'shield'
  | 'idCard'
  | 'bank'
  | 'back'
  | 'check'
  | 'coins'
  | 'gift'
  | 'cards'
  | 'timer';

export const GameIcon = memo(function GameIcon({
  name,
  size = 18,
  color = '#FFFFFF',
}: {
  name: GameIconName;
  size?: number;
  color?: string;
}) {
  const s = { stroke: color, strokeWidth: 2, strokeLinecap: 'round' as const, strokeLinejoin: 'round' as const, fill: 'none' };
  return (
    <Svg width={size} height={size} viewBox="0 0 24 24">
      {name === 'leave' && (
        <G {...s}>
          <Path d="M10 4H6a2 2 0 0 0-2 2v12a2 2 0 0 0 2 2h4" />
          <Path d="M15 8l4 4-4 4" />
          <Path d="M9 12h10" />
        </G>
      )}
      {name === 'settings' && (
        <G {...s}>
          <Circle cx={12} cy={12} r={3} />
          <Path d="M12 2.5v2.2M12 19.3v2.2M2.5 12h2.2M19.3 12h2.2M5.3 5.3l1.6 1.6M17.1 17.1l1.6 1.6M5.3 18.7l1.6-1.6M17.1 6.9l1.6-1.6" />
          <Circle cx={12} cy={12} r={6.5} />
        </G>
      )}
      {name === 'help' && (
        <G {...s}>
          <Circle cx={12} cy={12} r={9.5} />
          <Path d="M9.3 9.3a2.8 2.8 0 0 1 5.4 1c0 1.9-2.7 2.4-2.7 4" />
          <Circle cx={12} cy={17.6} r={0.6} fill={color} />
        </G>
      )}
      {name === 'trophy' && (
        <G {...s}>
          <Path d="M7 4h10v5a5 5 0 0 1-10 0z" fill={color} fillOpacity={0.25} />
          <Path d="M7 6H4a3 3 0 0 0 3 4M17 6h3a3 3 0 0 1-3 4" />
          <Path d="M12 14v4M8 21h8M9.5 18h5" />
        </G>
      )}
      {name === 'discards' && (
        <G {...s}>
          <Rect x={4} y={6} width={10} height={14} rx={2} />
          <Path d="M9 3.5h9a2 2 0 0 1 2 2V17" />
          <Path d="M7 13h4" />
        </G>
      )}
      {name === 'history' && (
        <G {...s}>
          <Path d="M3.5 12a8.5 8.5 0 1 0 2.5-6" />
          <Path d="M3 3.5V8h4.5" />
          <Path d="M12 7.5V12l3 2" />
        </G>
      )}
      {name === 'show' && (
        <G {...s}>
          <Path d="M3 12s3.5-6.5 9-6.5S21 12 21 12s-3.5 6.5-9 6.5S3 12 3 12z" />
          <Circle cx={12} cy={12} r={2.8} />
        </G>
      )}
      {name === 'discard' && (
        <G {...s}>
          <Rect x={6} y={3} width={12} height={16} rx={2} />
          <Path d="M12 8v6M9.5 11.5L12 14l2.5-2.5" />
          <Path d="M8 22h8" />
        </G>
      )}
      {name === 'group' && (
        <G {...s}>
          <Rect x={3} y={7} width={8} height={12} rx={1.6} />
          <Rect x={8} y={5} width={8} height={12} rx={1.6} />
          <Rect x={13} y={3} width={8} height={12} rx={1.6} />
        </G>
      )}
      {name === 'cash' && (
        <G {...s}>
          <Rect x={2.5} y={6} width={19} height={12} rx={2} />
          <Circle cx={12} cy={12} r={2.8} />
          <Path d="M6 9.5v5M18 9.5v5" />
        </G>
      )}
      {name === 'practice' && (
        <G {...s}>
          <Circle cx={12} cy={12} r={9} />
          <Circle cx={12} cy={12} r={5} />
          <Circle cx={12} cy={12} r={1.2} fill={color} />
        </G>
      )}
      {name === 'tournament' && (
        <G {...s}>
          <Path d="M4 4h4v4h4v4h4v4h4" />
          <Path d="M4 20h4v-4" />
          <Path d={starPath(18, 6, 3.5, 1.5)} fill={color} />
        </G>
      )}
      {name === 'myGames' && (
        <G {...s}>
          <Rect x={3} y={4} width={18} height={16} rx={2.5} />
          <Path d="M7 9h10M7 13h10M7 17h6" />
        </G>
      )}
      {name === 'plus' && (
        <G {...s}>
          <Path d="M12 5v14M5 12h14" />
        </G>
      )}
      {name === 'wallet' && (
        <G {...s}>
          <Path d="M4 7h14a2 2 0 0 1 2 2v9a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2V6a2 2 0 0 1 2-2h11" />
          <Path d="M20 11h-4a1.8 1.8 0 0 0 0 3.6h4z" />
        </G>
      )}
      {name === 'medal' && (
        <G {...s}>
          <Path d="M8 3l2.5 6M16 3l-2.5 6" />
          <Circle cx={12} cy={15} r={6} fill={color} fillOpacity={0.25} />
          <Path d="M12 12.5v5" />
        </G>
      )}
      {name === 'star' && <Path d={starPath(12, 12.6, 10, 4.2)} fill={color} />}
      {name === 'sound' && (
        <G {...s}>
          <Path d="M4 9.5h3.5L12 5v14l-4.5-4.5H4z" fill={color} fillOpacity={0.25} />
          <Path d="M15.5 9a4 4 0 0 1 0 6M18 6.5a7.5 7.5 0 0 1 0 11" />
        </G>
      )}
      {name === 'mute' && (
        <G {...s}>
          <Path d="M4 9.5h3.5L12 5v14l-4.5-4.5H4z" fill={color} fillOpacity={0.25} />
          <Path d="M16 9.5l5 5M21 9.5l-5 5" />
        </G>
      )}
      {name === 'vibrate' && (
        <G {...s}>
          <Rect x={7.5} y={3.5} width={9} height={17} rx={2} />
          <Path d="M4 8v8M20 8v8M2 10v4M22 10v4" />
        </G>
      )}
      {name === 'palette' && (
        <G {...s}>
          <Path d="M12 3a9 9 0 1 0 0 18c1.3 0 1.8-1 1.4-2-.5-1.3.3-2.5 1.7-2.5H18a3 3 0 0 0 3-3C21 7 17 3 12 3z" />
          <Circle cx={7.5} cy={11} r={1.2} fill={color} />
          <Circle cx={10} cy={7} r={1.2} fill={color} />
          <Circle cx={15} cy={7.5} r={1.2} fill={color} />
        </G>
      )}
      {name === 'server' && (
        <G {...s}>
          <Rect x={3.5} y={4} width={17} height={7} rx={2} />
          <Rect x={3.5} y={13} width={17} height={7} rx={2} />
          <Circle cx={7.5} cy={7.5} r={0.8} fill={color} />
          <Circle cx={7.5} cy={16.5} r={0.8} fill={color} />
        </G>
      )}
      {name === 'user' && (
        <G {...s}>
          <Circle cx={12} cy={8} r={4} />
          <Path d="M4 21a8 8 0 0 1 16 0" />
        </G>
      )}
      {name === 'logout' && (
        <G {...s}>
          <Path d="M14 4h4a2 2 0 0 1 2 2v12a2 2 0 0 1-2 2h-4" />
          <Path d="M9 8l-4 4 4 4" />
          <Path d="M5 12h10" />
        </G>
      )}
      {name === 'shield' && (
        <G {...s}>
          <Path d="M12 3l8 3v6c0 4.5-3.4 8-8 9-4.6-1-8-4.5-8-9V6z" />
          <Path d="M8.5 12l2.5 2.5 4.5-5" />
        </G>
      )}
      {name === 'idCard' && (
        <G {...s}>
          <Rect x={2.5} y={5} width={19} height={14} rx={2} />
          <Circle cx={8.5} cy={11} r={2.2} />
          <Path d="M5.5 16a3 3 0 0 1 6 0M14 10h4.5M14 13.5h3" />
        </G>
      )}
      {name === 'bank' && (
        <G {...s}>
          <Path d="M3 9.5L12 4l9 5.5z" />
          <Path d="M5.5 10v7M10 10v7M14 10v7M18.5 10v7M3 20h18" />
        </G>
      )}
      {name === 'back' && (
        <G {...s}>
          <Path d="M15 5l-7 7 7 7" />
        </G>
      )}
      {name === 'check' && (
        <G {...s}>
          <Path d="M5 12.5l4.5 4.5L19 7.5" />
        </G>
      )}
      {name === 'coins' && (
        <G {...s}>
          <Path d="M3.5 7c0-1.4 2.9-2.5 6.5-2.5s6.5 1.1 6.5 2.5-2.9 2.5-6.5 2.5S3.5 8.4 3.5 7z" fill={color} fillOpacity={0.25} />
          <Path d="M3.5 7v4c0 1.4 2.9 2.5 6.5 2.5M3.5 11v4c0 1.4 2.9 2.5 6.5 2.5" />
          <Circle cx={16} cy={15} r={4.5} fill={color} fillOpacity={0.25} />
        </G>
      )}
      {name === 'gift' && (
        <G {...s}>
          <Rect x={3.5} y={8} width={17} height={4} rx={1} />
          <Path d="M5 12v8h14v-8M12 8v12" />
          <Path d="M12 8C10 4 6.5 4.5 7.5 7c.4 1 2.5 1 4.5 1zM12 8c2-4 5.5-3.5 4.5-1-.4 1-2.5 1-4.5 1z" />
        </G>
      )}
      {name === 'cards' && (
        <G {...s}>
          <Rect x={3} y={6} width={11} height={15} rx={2} transform="rotate(-10 8.5 13.5)" />
          <Rect x={10} y={4} width={11} height={15} rx={2} fill={color} fillOpacity={0.2} />
        </G>
      )}
      {name === 'timer' && (
        <G {...s}>
          <Circle cx={12} cy={13.5} r={7.5} />
          <Path d="M12 9.5v4l2.5 2M9.5 3h5" />
        </G>
      )}
    </Svg>
  );
});
