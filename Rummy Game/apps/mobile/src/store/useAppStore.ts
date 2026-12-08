import { DEFAULT_SERVER_HOST, getServerHost, setServerHost } from '../config/endpoints';
import { NativeModules } from 'react-native';
import { create } from 'zustand';
import { getPoolConfig, type LocalMatchState } from '../engine/localBotRummy';
import { reconcileTableAt } from '../engine/tableTimerManager';
import type { CardThemeId } from '../theme/tokens';

export function isTableEnded(match: LocalMatchState): boolean {
  const cfg = getPoolConfig(match.mode);
  const opps = match.opponents ?? [];
  const allOppsElim =
    opps.length > 0
      ? opps.every(o => o.eliminated || o.gameScore >= cfg.limit)
      : match.botGameScore >= cfg.limit;
  return (
    match.phase === 'ended' ||
    Boolean(match.prizeCredited) ||
    match.splitSettledInr != null ||
    match.playerGameScore >= cfg.limit ||
    allOppsElim
  );
}

const SESSION_KEY = 'rc_tn_session_v1';
const SessionPrefs = NativeModules.SessionPrefs as
  | {
      getItem: (k: string) => Promise<string | null>;
      setItem: (k: string, v: string) => Promise<boolean>;
      removeItem: (k: string) => Promise<boolean>;
    }
  | undefined;

function savePersistedState(state: AppState) {
  if (!SessionPrefs?.setItem) return;
  const payload = {
    isAuthenticated: state.isAuthenticated,
    token: state.token,
    userId: state.userId,
    phone: state.phone,
    displayName: state.displayName,
    stateCode: state.stateCode,
    wallet: state.wallet,
    cardTheme: state.cardTheme,
    soundEnabled: state.soundEnabled,
    vibrationEnabled: state.vibrationEnabled,
    dropAfterMoves: state.dropAfterMoves,
    serverHost: state.serverHost,
    bankAccounts: state.bankAccounts,
    avatarIndex: state.avatarIndex,
    welcomeCreditGiven: state.welcomeCreditGiven,
  };
  SessionPrefs.setItem(SESSION_KEY, JSON.stringify(payload)).catch(() => {});
}

export interface WalletSummary {
  availableBalancePaise: number;
  lockedBalancePaise: number;
  pendingDepositPaise: number;
  pendingWithdrawalPaise: number;
  /** Winnings only: the part of the available balance that can be withdrawn. */
  withdrawablePaise?: number;
}

export interface BankAccount {
  id: string;
  holderName: string;
  bankName: string;
  accountNumber: string;
  ifsc: string;
}

export interface LedgerItem {
  id: string;
  txType: string;
  amountPaise: number;
  status: string;
  referenceId: string;
  createdAt: string;
}

interface AppState {
  isHydrated: boolean;
  isAuthenticated: boolean;
  token: string | null;
  userId: string | null;
  phone: string;
  displayName: string;
  stateCode: string;
  kycStatus: 'unverified' | 'pending' | 'verified' | 'rejected' | 'reverification_required';
  wallet: WalletSummary;
  transactions: LedgerItem[];
  cardTheme: CardThemeId;
  soundEnabled: boolean;
  vibrationEnabled: boolean;
  dropAfterMoves: 1 | 2 | 3;
  tables: Record<string, LocalMatchState>;
  selectedCardIdsByTable: Record<string, string[]>;
  activeTableId: string | null;
  onlineModeEnabled: boolean;
  serverHost: string;
  bankAccounts: BankAccount[];
  avatarIndex: number;
  setAvatarIndex: (i: number) => void;
  welcomeCreditGiven: boolean;
  addBankAccount: (acc: Omit<BankAccount, 'id'>) => void;
  removeBankAccount: (id: string) => void;
  grantWelcomeCredit: () => void;
  setServerHost: (host: string) => void;
  onlineMeta: Record<
    string,
    { serverVersion: number; serverPhase: string; inviteCode?: string; winnerId?: string }
  >;
  setOnlineModeEnabled: (enabled: boolean) => void;
  syncOnlineTableState: (
    tableId: string,
    match: LocalMatchState,
    meta: { serverVersion: number; serverPhase: string; inviteCode?: string; winnerId?: string },
  ) => void;
  setAuthSession: (params: {
    token: string;
    userId: string;
    phone: string;
    displayName: string;
  }) => void;
  hydrateSession: () => Promise<void>;
  logout: () => void;
  setStateCode: (stateCode: string) => void;
  setDisplayName: (name: string) => void;
  setKycStatus: (status: AppState['kycStatus']) => void;
  setWallet: (wallet: WalletSummary) => void;
  debitWalletPaise: (amountPaise: number) => void;
  setDropAfterMoves: (moves: 1 | 2 | 3) => void;
  creditWalletPaise: (amountPaise: number) => void;
  creditWinningsPaise: (amountPaise: number) => void;
  debitWithdrawalPaise: (amountPaise: number) => void;
  setTransactions: (transactions: LedgerItem[]) => void;
  setCardTheme: (theme: CardThemeId) => void;
  setSoundEnabled: (enabled: boolean) => void;
  setVibrationEnabled: (enabled: boolean) => void;
  addOrSelectTable: (tableId: string, match: LocalMatchState) => void;
  updateTable: (tableId: string, match: LocalMatchState) => void;
  removeTable: (tableId: string) => void;
  setTableSelectedIds: (tableId: string, ids: string[]) => void;
  setActiveTableId: (tableId: string | null) => void;
  reconcileTableTimer: (tableId: string, now?: number) => void;
  reconcileAllActiveTables: (now?: number) => void;
}

export const useAppStore = create<AppState>(set => ({
  isHydrated: false,
  isAuthenticated: false,
  token: null,
  userId: null,
  phone: '',
  displayName: 'Player',
  stateCode: 'KA',
  kycStatus: 'unverified',
  wallet: {
    availableBalancePaise: 0,
    lockedBalancePaise: 0,
    pendingDepositPaise: 0,
    pendingWithdrawalPaise: 0,
  },
  transactions: [],
  cardTheme: 'classic',
  soundEnabled: true,
  vibrationEnabled: true,
  dropAfterMoves: 3,
  tables: {},
  selectedCardIdsByTable: {},
  activeTableId: null,
  onlineModeEnabled: false,
  serverHost: DEFAULT_SERVER_HOST,
  bankAccounts: [],
  avatarIndex: 0,
  setAvatarIndex: avatarIndex =>
    set(state => {
      const next = { ...state, avatarIndex };
      savePersistedState(next);
      return next;
    }),
  welcomeCreditGiven: false,
  addBankAccount: acc =>
    set(state => {
      const next = {
        ...state,
        bankAccounts: [...state.bankAccounts, { ...acc, id: `bank_${Date.now()}` }],
      };
      savePersistedState(next);
      return next;
    }),
  removeBankAccount: id =>
    set(state => {
      const next = { ...state, bankAccounts: state.bankAccounts.filter(b => b.id !== id) };
      savePersistedState(next);
      return next;
    }),
  /** One-time ₹1,000 test balance for the offline/practice wallet. */
  grantWelcomeCredit: () =>
    set(state => {
      if (state.welcomeCreditGiven) return state;
      const next = {
        ...state,
        welcomeCreditGiven: true,
        wallet: {
          ...state.wallet,
          availableBalancePaise: state.wallet.availableBalancePaise + 1000_00,
        },
      };
      savePersistedState(next);
      return next;
    }),
  setServerHost: host => {
    setServerHost(host);
    set({ serverHost: getServerHost() });
    savePersistedState(useAppStore.getState());
  },
  onlineMeta: {},
  setOnlineModeEnabled: onlineModeEnabled => set({ onlineModeEnabled }),
  syncOnlineTableState: (tableId, match, meta) =>
    set(state => {
      const existingMeta = state.onlineMeta[tableId];
      const existingMatch = state.tables[tableId];
      if (existingMeta && meta.serverVersion < existingMeta.serverVersion) {
        return state;
      }
      const nextMatch: LocalMatchState =
        existingMeta &&
        meta.serverVersion === existingMeta.serverVersion &&
        existingMatch
          ? {
              ...match,
              playerHand: existingMatch.playerHand,
              lastDealtDealNumber: existingMatch.lastDealtDealNumber,
              nextDealDeadlineAt: existingMatch.nextDealDeadlineAt,
              declareWaitDeadlineAt: existingMatch.declareWaitDeadlineAt,
              lastProcessedDiscardId: existingMatch.lastProcessedDiscardId,
            }
          : match;
      return {
        tables: { ...state.tables, [tableId]: nextMatch },
        onlineMeta: { ...state.onlineMeta, [tableId]: meta },
        activeTableId: state.activeTableId ?? tableId,
      };
    }),
  setAuthSession: ({ token, userId, phone, displayName }) =>
    set(state => {
      const next = {
        ...state,
        isAuthenticated: true,
        token,
        userId,
        phone,
        displayName,
      };
      savePersistedState(next);
      return next;
    }),
  hydrateSession: async () => {
    try {
      if (!SessionPrefs?.getItem) return;
      const raw = await SessionPrefs.getItem(SESSION_KEY);
      if (!raw) return;
      const parsed = JSON.parse(raw);
      if (parsed && typeof parsed === 'object') {
        set(state => ({
          ...state,
          isAuthenticated: Boolean(parsed.isAuthenticated),
          token: parsed.token ?? state.token,
          userId: parsed.userId ?? state.userId,
          phone: parsed.phone ?? state.phone,
          displayName: parsed.displayName ?? state.displayName,
          stateCode: parsed.stateCode ?? state.stateCode,
          wallet: parsed.wallet ?? state.wallet,
          cardTheme: 'classic',
          avatarIndex: typeof parsed.avatarIndex === 'number' ? parsed.avatarIndex : 0,
          bankAccounts: Array.isArray(parsed.bankAccounts) ? parsed.bankAccounts : state.bankAccounts,
          welcomeCreditGiven: Boolean(parsed.welcomeCreditGiven),
          soundEnabled:
            typeof parsed.soundEnabled === 'boolean' ? parsed.soundEnabled : state.soundEnabled,
          vibrationEnabled:
            typeof parsed.vibrationEnabled === 'boolean'
              ? parsed.vibrationEnabled
              : state.vibrationEnabled,
          dropAfterMoves: parsed.dropAfterMoves ?? state.dropAfterMoves,
          serverHost: typeof parsed.serverHost === 'string' ? parsed.serverHost : state.serverHost,
        }));
        if (typeof parsed.serverHost === 'string') {
          setServerHost(parsed.serverHost);
        }
      }
    } catch {
      // ignore corrupted prefs
    } finally {
      set({ isHydrated: true });
    }
  },
  logout: () =>
    set(state => {
      const next = {
        ...state,
        isAuthenticated: false,
        token: null,
        userId: null,
        tables: {},
        selectedCardIdsByTable: {},
        activeTableId: null,
      };
      savePersistedState(next);
      return next;
    }),
  setStateCode: stateCode =>
    set(state => {
      const next = { ...state, stateCode };
      savePersistedState(next);
      return next;
    }),
  setDisplayName: displayName =>
    set(state => {
      const next = { ...state, displayName };
      savePersistedState(next);
      return next;
    }),
  setKycStatus: kycStatus => set({ kycStatus }),
  setWallet: wallet => set({ wallet }),
  creditWalletPaise: amountPaise =>
    set(state => {
      const next = {
        ...state,
        wallet: {
          ...state.wallet,
          availableBalancePaise: state.wallet.availableBalancePaise + amountPaise,
        },
      };
      savePersistedState(next);
      return next;
    }),
  debitWalletPaise: amountPaise =>
    set(state => {
      const next = {
        ...state,
        wallet: {
          ...state.wallet,
          availableBalancePaise: Math.max(0, state.wallet.availableBalancePaise - amountPaise),
          withdrawablePaise: Math.min(
            state.wallet.withdrawablePaise ?? 0,
            Math.max(0, state.wallet.availableBalancePaise - amountPaise),
          ),
        },
      };
      savePersistedState(next);
      return next;
    }),
  creditWinningsPaise: amountPaise =>
    set(state => {
      const next = {
        ...state,
        wallet: {
          ...state.wallet,
          availableBalancePaise: state.wallet.availableBalancePaise + amountPaise,
          withdrawablePaise: (state.wallet.withdrawablePaise ?? 0) + amountPaise,
        },
      };
      savePersistedState(next);
      return next;
    }),
  debitWithdrawalPaise: amountPaise =>
    set(state => {
      const next = {
        ...state,
        wallet: {
          ...state.wallet,
          availableBalancePaise: Math.max(0, state.wallet.availableBalancePaise - amountPaise),
          withdrawablePaise: Math.max(0, (state.wallet.withdrawablePaise ?? 0) - amountPaise),
        },
      };
      savePersistedState(next);
      return next;
    }),
  setDropAfterMoves: dropAfterMoves =>
    set(state => {
      const next = { ...state, dropAfterMoves };
      savePersistedState(next);
      return next;
    }),
  setTransactions: transactions => set({ transactions }),
  setCardTheme: cardTheme =>
    set(state => {
      const next = { ...state, cardTheme };
      savePersistedState(next);
      return next;
    }),
  setSoundEnabled: soundEnabled =>
    set(state => {
      const next = { ...state, soundEnabled };
      savePersistedState(next);
      return next;
    }),
  setVibrationEnabled: vibrationEnabled =>
    set(state => {
      const next = { ...state, vibrationEnabled };
      savePersistedState(next);
      return next;
    }),
  addOrSelectTable: (tableId, match) =>
    set(state => ({
      tables: { ...state.tables, [tableId]: match },
      activeTableId: tableId,
    })),
  updateTable: (tableId, match) =>
    set(state => ({
      tables: state.tables[tableId] ? { ...state.tables, [tableId]: match } : state.tables,
    })),
  removeTable: tableId =>
    set(state => {
      const next = { ...state.tables };
      delete next[tableId];
      const nextMeta = { ...state.onlineMeta };
      delete nextMeta[tableId];
      const nextSelected = { ...state.selectedCardIdsByTable };
      delete nextSelected[tableId];
      const remainingIds = Object.keys(next);
      return {
        tables: next,
        onlineMeta: nextMeta,
        selectedCardIdsByTable: nextSelected,
        activeTableId:
          state.activeTableId === tableId
            ? remainingIds[0] ?? null
            : state.activeTableId,
      };
    }),
  setTableSelectedIds: (tableId, ids) =>
    set(state => ({
      selectedCardIdsByTable: {
        ...state.selectedCardIdsByTable,
        [tableId]: ids,
      },
    })),
  setActiveTableId: activeTableId => set({ activeTableId }),
  reconcileTableTimer: (tableId, now = Date.now()) =>
    set(state => {
      if (state.onlineMeta[tableId]) return state;
      const existing = state.tables[tableId];
      if (!existing) return state;
      const updated = reconcileTableAt(tableId, existing, now, state.dropAfterMoves);
      if (updated === existing) return state;
      return {
        tables: { ...state.tables, [tableId]: updated },
      };
    }),
  reconcileAllActiveTables: (now = Date.now()) =>
    set(state => {
      let changed = false;
      const nextTables: Record<string, LocalMatchState> = {};
      for (const [tid, tMatch] of Object.entries(state.tables)) {
        if (state.onlineMeta[tid]) {
          nextTables[tid] = tMatch;
          continue;
        }
        const updated = reconcileTableAt(tid, tMatch, now, state.dropAfterMoves);
        nextTables[tid] = updated;
        if (updated !== tMatch) changed = true;
      }
      return changed ? { tables: nextTables } : state;
    }),
}));
