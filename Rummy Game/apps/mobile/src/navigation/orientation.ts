import Orientation from 'react-native-orientation-locker';

export type AppOrientation = 'portrait' | 'landscape';

export function lockOrientation(mode: AppOrientation): void {
  if (mode === 'portrait') {
    Orientation.lockToPortrait();
    return;
  }
  Orientation.lockToLandscape();
}
