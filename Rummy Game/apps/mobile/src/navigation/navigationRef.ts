import { createNavigationContainerRef } from '@react-navigation/native';
import type { MainStackParamList, RootStackParamList } from './types';

export const navigationRef = createNavigationContainerRef<RootStackParamList>();

/** Navigate to a screen of the signed-in (main) stack from anywhere. */
export function navigateMain<K extends keyof MainStackParamList>(
  name: K,
  params: MainStackParamList[K],
): void {
  if (!navigationRef.isReady()) return;
  (navigationRef.navigate as unknown as (n: string, p: unknown) => void)('MainFlow', {
    screen: name,
    params,
  });
}
