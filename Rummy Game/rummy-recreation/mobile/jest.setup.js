/* eslint-env jest */
jest.mock('react-native-gesture-handler', () => {
  const React = require('react');
  const { View } = require('react-native');
  return {
    GestureHandlerRootView: ({ children, ...props }) =>
      React.createElement(View, props, children),
    Directions: {},
    State: {},
  };
});

jest.mock('react-native-orientation-locker', () => ({
  lockToPortrait: jest.fn(),
  lockToLandscape: jest.fn(),
  unlockAllOrientations: jest.fn(),
}));

jest.mock('react-native-screens', () => ({
  enableScreens: jest.fn(),
}));

jest.mock('react-native-reanimated', () => {
  const React = require('react');
  const { View } = require('react-native');
  return {
    __esModule: true,
    default: {
      View: ({ children, ...props }) => React.createElement(View, props, children),
    },
    useSharedValue: initial => ({ value: initial }),
    useAnimatedStyle: fn => fn(),
    withSpring: val => val,
  };
});

jest.mock('react-native-sound', () => {
  const SoundMock = jest.fn().mockImplementation(() => ({
    play: jest.fn().mockReturnThis(),
    stop: jest.fn(),
    release: jest.fn(),
    setVolume: jest.fn(),
  }));
  SoundMock.setCategory = jest.fn();
  SoundMock.MAIN_BUNDLE = '';
  return { __esModule: true, default: SoundMock };
});
