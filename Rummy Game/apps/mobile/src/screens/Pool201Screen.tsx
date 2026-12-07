import React from 'react';
import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import type { MainStackParamList } from '../navigation/types';
import { useAppStore } from '../store/useAppStore';
import { RulesView } from './RulesScreen';

type Props = NativeStackScreenProps<MainStackParamList, 'Pool201'>;

export function Pool201Screen({ navigation }: Props) {
  const onlineModeEnabled = useAppStore(s => s.onlineModeEnabled);
  return (
    <RulesView
      initialMode="pool_201"
      onBack={() => navigation.goBack()}
      onPlay={mode => navigation.navigate('TableSelection', { mode, isPractice: !onlineModeEnabled })}
    />
  );
}
