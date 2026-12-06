export type PoolMode = 'pool_61' | 'pool_101' | 'pool_201' | 'pool_241';

export type AuthStackParamList = {
  Splash: undefined;
  Login: undefined;
  Otp: { phoneNumber: string };
  LocationCompliance: undefined;
};

export type MainStackParamList = {
  Lobby: undefined;
  Pool101: undefined;
  Pool201: undefined;
  TableSelection: { mode: PoolMode; isPractice: boolean };
  WaitingRoom: {
    tableId: string;
    mode: PoolMode;
    maxPlayers: 2 | 6;
    entryFeePaise: number;
    inviteCode?: string;
    isOnline?: boolean;
  };
  GameTable: {
    tableId: string;
    mode: PoolMode;
    maxPlayers: 2 | 6;
    entryFeePaise: number;
    isOnline?: boolean;
  };
  Scoreboard: { tableId: string; dealNumber: number };
  Results: { tableId: string; winnerName: string; prizeInr: number };
  Wallet: undefined;
  Deposit: undefined;
  Withdrawal: undefined;
  TransactionHistory: undefined;
  Kyc: undefined;
  Profile: undefined;
  Settings: undefined;
  ResponsibleGaming: undefined;
};

export type RootStackParamList = {
  AuthFlow: undefined;
  MainFlow: undefined;
};
