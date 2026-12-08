import React, { useEffect } from 'react';
import { NavigationContainer } from '@react-navigation/native';
import { navigationRef } from './navigation/navigationRef';
import { GestureHandlerRootView } from 'react-native-gesture-handler';
import { SafeAreaProvider } from 'react-native-safe-area-context';
import { AppState, StatusBar, StyleSheet, View } from 'react-native';
import { AppDialogHost } from './components/ui/AppDialog';
import { RootNavigator } from './navigation/RootNavigator';
import { useAppStore } from './store/useAppStore';

export function App() {
  const hydrateSession = useAppStore(s => s.hydrateSession);
  const reconcileAllActiveTables = useAppStore(s => s.reconcileAllActiveTables);
  const isHydrated = useAppStore(s => s.isHydrated);

  useEffect(() => {
    hydrateSession();
  }, [hydrateSession]);

  useEffect(() => {
    const sub = AppState.addEventListener('change', nextState => {
      if (nextState === 'active') {
        reconcileAllActiveTables(Date.now());
      }
    });
    return () => sub.remove();
  }, [reconcileAllActiveTables]);

  return (
    <GestureHandlerRootView style={styles.root}>
      <StatusBar hidden />
      <SafeAreaProvider>
        {isHydrated ? (
          <NavigationContainer ref={navigationRef}>
            <RootNavigator />
          </NavigationContainer>
        ) : (
          <View style={styles.loading} />
        )}
        <AppDialogHost />
      </SafeAreaProvider>
    </GestureHandlerRootView>
  );
}

const styles = StyleSheet.create({
  root: {
    flex: 1,
  },
  loading: {
    flex: 1,
    backgroundColor: '#070E22',
  },
});

export default App;
