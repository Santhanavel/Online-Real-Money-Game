import { createDrawerNavigator } from '@react-navigation/drawer';
import { NavigationContainer } from '@react-navigation/native';
import { createNativeStackNavigator } from '@react-navigation/native-stack';
import React from 'react';
import { SafeAreaProvider } from 'react-native-safe-area-context';
import { Provider } from 'react-redux';
import { DrawerContent } from './src/navigation/DrawerContent';
import {
  GameHistoryScreen,
  NotificationsScreen,
  ProfileScreen,
  SettingsScreen,
  SupportScreen,
  WalletScreen,
} from './src/screens/AccountScreens';
import { GameDetailsScreen } from './src/screens/GameDetailsScreen';
import { GameplayScreen } from './src/screens/GameplayScreen';
import { LobbyScreen } from './src/screens/LobbyScreen';
import { LoginScreen } from './src/screens/LoginScreen';
import { SplashScreen } from './src/screens/SplashScreen';
import { store } from './src/store/store';

const RootStack = createNativeStackNavigator();
const LobbyStackNav = createNativeStackNavigator();
const Drawer = createDrawerNavigator();

function LobbyDrawer() {
  return (
    <Drawer.Navigator
      drawerContent={(props) => <DrawerContent {...props} />}
      screenOptions={{ headerShown: false, drawerStyle: { width: '50%' } }}
    >
      <Drawer.Screen name="Lobby" component={LobbyScreen} />
    </Drawer.Navigator>
  );
}

function LobbyStack() {
  return (
    <LobbyStackNav.Navigator screenOptions={{ headerShown: false }}>
      <LobbyStackNav.Screen name="LobbyDrawer" component={LobbyDrawer} />
      <LobbyStackNav.Screen name="GameDetails" component={GameDetailsScreen} />
      <LobbyStackNav.Screen name="Gameplay" component={GameplayScreen} />
      <LobbyStackNav.Screen name="Profile" component={ProfileScreen} />
      <LobbyStackNav.Screen name="Wallet" component={WalletScreen} />
      <LobbyStackNav.Screen name="GameHistory" component={GameHistoryScreen} />
      <LobbyStackNav.Screen name="Notifications" component={NotificationsScreen} />
      <LobbyStackNav.Screen name="Settings" component={SettingsScreen} />
      <LobbyStackNav.Screen name="Support" component={SupportScreen} />
    </LobbyStackNav.Navigator>
  );
}

export default function App() {
  return (
    <Provider store={store}>
      <SafeAreaProvider>
        <NavigationContainer>
          <RootStack.Navigator screenOptions={{ headerShown: false }}>
            <RootStack.Screen name="Splash" component={SplashScreen} />
            <RootStack.Screen name="Login" component={LoginScreen} />
            <RootStack.Screen name="LobbyStack" component={LobbyStack} />
          </RootStack.Navigator>
        </NavigationContainer>
      </SafeAreaProvider>
    </Provider>
  );
}
