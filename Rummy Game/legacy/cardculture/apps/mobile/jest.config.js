module.exports = {
  preset: 'react-native',
  transformIgnorePatterns: [
    'node_modules/(?!(react-native|@react-native|@react-navigation|react-native-gesture-handler|react-native-reanimated|react-native-linear-gradient|react-native-orientation-locker|@reduxjs/toolkit|immer)/)',
  ],
};
