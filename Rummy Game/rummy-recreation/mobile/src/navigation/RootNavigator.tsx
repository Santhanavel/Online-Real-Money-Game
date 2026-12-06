import React, { useEffect } from 'react';
import { createNativeStackNavigator } from '@react-navigation/native-stack';
import { DepositScreen } from '../screens/DepositScreen';
import { GameTableScreen } from '../screens/GameTableScreen';
import { KycScreen } from '../screens/KycScreen';
import { LobbyScreen } from '../screens/LobbyScreen';
import { LocationComplianceScreen } from '../screens/LocationComplianceScreen';
import { LoginScreen } from '../screens/LoginScreen';
import { OtpScreen } from '../screens/OtpScreen';
import { Pool101Screen } from '../screens/Pool101Screen';
import { Pool201Screen } from '../screens/Pool201Screen';
import { ProfileScreen } from '../screens/ProfileScreen';
import { ResponsibleGamingScreen } from '../screens/ResponsibleGamingScreen';
import { ResultsScreen } from '../screens/ResultsScreen';
import { ScoreboardScreen } from '../screens/ScoreboardScreen';
import { SettingsScreen } from '../screens/SettingsScreen';
import { SplashScreen } from '../screens/SplashScreen';
import { TableSelectionScreen } from '../screens/TableSelectionScreen';
import { TransactionHistoryScreen } from '../screens/TransactionHistoryScreen';
import { WaitingRoomScreen } from '../screens/WaitingRoomScreen';
import { WalletScreen } from '../screens/WalletScreen';
import { WithdrawalScreen } from '../screens/WithdrawalScreen';
import { useAppStore } from '../store/useAppStore';
import { lockOrientation } from './orientation';
import type {
  AuthStackParamList,
  MainStackParamList,
  RootStackParamList,
} from './types';

const RootStack = createNativeStackNavigator<RootStackParamList>();
const AuthStack = createNativeStackNavigator<AuthStackParamList>();
const MainStack = createNativeStackNavigator<MainStackParamList>();

function AuthNavigator() {
  useEffect(() => {
    lockOrientation('portrait');
  }, []);

  return (
    <AuthStack.Navigator
      initialRouteName="Splash"
      screenOptions={{ headerShown: false }}>
      <AuthStack.Screen name="Splash" component={SplashScreen} />
      <AuthStack.Screen name="Login" component={LoginScreen} />
      <AuthStack.Screen name="Otp" component={OtpScreen} />
      <AuthStack.Screen
        name="LocationCompliance"
        component={LocationComplianceScreen}
      />
    </AuthStack.Navigator>
  );
}

function MainNavigator() {
  useEffect(() => {
    lockOrientation('landscape');
  }, []);

  return (
    <MainStack.Navigator
      initialRouteName="Lobby"
      screenOptions={{ headerShown: false }}>
      <MainStack.Screen name="Lobby" component={LobbyScreen} />
      <MainStack.Screen name="Pool101" component={Pool101Screen} />
      <MainStack.Screen name="Pool201" component={Pool201Screen} />
      <MainStack.Screen name="TableSelection" component={TableSelectionScreen} />
      <MainStack.Screen name="WaitingRoom" component={WaitingRoomScreen} />
      <MainStack.Screen name="GameTable" component={GameTableScreen} />
      <MainStack.Screen name="Scoreboard" component={ScoreboardScreen} />
      <MainStack.Screen name="Results" component={ResultsScreen} />
      <MainStack.Screen name="Wallet" component={WalletScreen} />
      <MainStack.Screen name="Deposit" component={DepositScreen} />
      <MainStack.Screen name="Withdrawal" component={WithdrawalScreen} />
      <MainStack.Screen
        name="TransactionHistory"
        component={TransactionHistoryScreen}
      />
      <MainStack.Screen name="Kyc" component={KycScreen} />
      <MainStack.Screen name="Profile" component={ProfileScreen} />
      <MainStack.Screen name="Settings" component={SettingsScreen} />
      <MainStack.Screen
        name="ResponsibleGaming"
        component={ResponsibleGamingScreen}
      />
    </MainStack.Navigator>
  );
}

export function RootNavigator() {
  const isAuthenticated = useAppStore(state => state.isAuthenticated);

  return (
    <RootStack.Navigator screenOptions={{ headerShown: false }}>
      {isAuthenticated ? (
        <RootStack.Screen name="MainFlow" component={MainNavigator} />
      ) : (
        <RootStack.Screen name="AuthFlow" component={AuthNavigator} />
      )}
    </RootStack.Navigator>
  );
}
