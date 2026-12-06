import { Card, ServerTableState, TurnPhase, VariantType } from '@cardculture/rummy-engine';
import { configureStore, createSlice, PayloadAction } from '@reduxjs/toolkit';

export interface UserProfile {
  id: string;
  phone?: string | null;
  username: string;
  displayName: string;
  email?: string | null;
  avatarId: number;
  isGuest: boolean;
  clubTier: string;
  language: string;
  chips: number;
  bonusChips: number;
  totalGames: number;
  totalWins: number;
  dailyPlayLimit?: number | null;
}

export interface GameVariantDto {
  id: string;
  variantType: VariantType;
  name: string;
  maxPlayers: number;
  pointValue: number;
  entryFee: number;
  maxScore: number;
  dealCount: number;
  cardsPerPlayer: number;
  isPractice: boolean;
  isTurbo: boolean;
  turnTimerSec: number;
  graceTimerSec: number;
}

export interface TableSeatDto {
  userId: string;
  displayName: string;
  avatarId: number;
  chips: number;
  seatIndex: number;
  status: string;
  roundScore: number;
  totalScore: number;
  isDropped: boolean;
  isConnected: boolean;
  cardCount: number;
  hand?: Card[];
  melds?: { id: string; cards: Card[] }[];
}

export interface TableStateDto {
  tableId: string;
  variantId: string;
  variantType: VariantType;
  variantName: string;
  maxPlayers: number;
  pointValue: number;
  entryFee: number;
  status: ServerTableState;
  currentRound: number;
  dealerSeat: number;
  wildJokerRank: number | null;
  wildJokerCard: Card | null;
  openTopCard: Card | null;
  openDeckCount: number;
  closeDeckCount: number;
  finishCard: Card | null;
  winnerSeat: number | null;
  currentTurnSeat: number | null;
  turnPhase: TurnPhase;
  turnExpiresAt: number | null;
  potAmount: number;
  mySeatIndex: number;
  seats: TableSeatDto[];
}

const authSlice = createSlice({
  name: 'auth',
  initialState: {
    token: null as string | null,
    user: null as UserProfile | null,
    soundEnabled: true,
    vibrationEnabled: true,
    cardTheme: 'Classic' as 'Classic' | 'Majestic' | 'Regal' | 'Grand',
    hintsEnabled: true,
  },
  reducers: {
    setAuth(state, action: PayloadAction<{ token: string; user: UserProfile }>) {
      state.token = action.payload.token;
      state.user = action.payload.user;
    },
    setUser(state, action: PayloadAction<UserProfile>) {
      state.user = action.payload;
    },
    logout(state) {
      state.token = null;
      state.user = null;
    },
    toggleSound(state) {
      state.soundEnabled = !state.soundEnabled;
    },
    toggleVibration(state) {
      state.vibrationEnabled = !state.vibrationEnabled;
    },
    setCardTheme(state, action: PayloadAction<'Classic' | 'Majestic' | 'Regal' | 'Grand'>) {
      state.cardTheme = action.payload;
    },
    toggleHints(state) {
      state.hintsEnabled = !state.hintsEnabled;
    },
  },
});

const lobbySlice = createSlice({
  name: 'lobby',
  initialState: {
    variants: [] as GameVariantDto[],
    joinedGames: [] as any[],
    activeCategory: 'practice' as 'practice' | 'cash' | 'tournament',
  },
  reducers: {
    setVariants(state, action: PayloadAction<GameVariantDto[]>) {
      state.variants = action.payload;
    },
    setJoinedGames(state, action: PayloadAction<any[]>) {
      state.joinedGames = action.payload;
    },
    setActiveCategory(state, action: PayloadAction<'practice' | 'cash' | 'tournament'>) {
      state.activeCategory = action.payload;
    },
  },
});

const tableSlice = createSlice({
  name: 'table',
  initialState: {
    table: null as TableStateDto | null,
    alertMessage: null as string | null,
  },
  reducers: {
    setTableState(state, action: PayloadAction<TableStateDto | null>) {
      state.table = action.payload;
    },
    setAlertMessage(state, action: PayloadAction<string | null>) {
      state.alertMessage = action.payload;
    },
  },
});

export const { setAuth, setUser, logout, toggleSound, toggleVibration, setCardTheme, toggleHints } = authSlice.actions;
export const { setVariants, setJoinedGames, setActiveCategory } = lobbySlice.actions;
export const { setTableState, setAlertMessage } = tableSlice.actions;

export const store = configureStore({
  reducer: {
    auth: authSlice.reducer,
    lobby: lobbySlice.reducer,
    table: tableSlice.reducer,
  },
});

export type RootState = ReturnType<typeof store.getState>;
export type AppDispatch = typeof store.dispatch;
