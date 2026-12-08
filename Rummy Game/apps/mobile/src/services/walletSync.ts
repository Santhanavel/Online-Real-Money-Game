import { showDialog } from '../components/ui/AppDialog';
import { apiRequest } from './apiClient';
import { useAppStore } from '../store/useAppStore';

export const OFFLINE_TOKEN = 'offline-bot-token';

interface ServerWallet {
  available_balance_paise: number;
  locked_balance_paise: number;
  pending_deposit_paise: number;
  pending_withdrawal_paise: number;
  withdrawable_paise?: number;
}

interface ServerLedgerRow {
  id: string;
  tx_type: string;
  amount_paise: number;
  status: string;
  reference_id: string;
  created_at: string;
}

const STALE_SESSION_RE = /user not found|wallet not found|invalid or expired|missing bearer/i;

/**
 * The local test server keeps data in memory, so after it restarts the saved login
 * points to a user that no longer exists. Detect that and send the player back to login.
 * Returns true when the error was a stale session.
 */
export function handleStaleSession(err: unknown): boolean {
  const msg = err instanceof Error ? err.message : String(err);
  if (!STALE_SESSION_RE.test(msg)) return false;
  showDialog('Please sign in again', 'The game server was restarted. Log in with OTP 1234 to continue.', [
    { text: 'OK', onPress: () => useAppStore.getState().logout() },
  ]);
  return true;
}

export function applyServerWallet(w: ServerWallet) {
  useAppStore.getState().setWallet({
    availableBalancePaise: Number(w.available_balance_paise),
    lockedBalancePaise: Number(w.locked_balance_paise),
    pendingDepositPaise: Number(w.pending_deposit_paise),
    pendingWithdrawalPaise: Number(w.pending_withdrawal_paise),
    withdrawablePaise: Number(w.withdrawable_paise ?? 0),
  });
}

/**
 * Pulls the wallet and ledger from the server when signed in online.
 * Offline/practice players get a one-time ₹1,000 test balance instead.
 * (The server also gives every new online player ₹1,000 in sandbox mode.)
 */
export async function refreshWallet(): Promise<void> {
  const { token, grantWelcomeCredit, setTransactions } = useAppStore.getState();
  if (!token || token === OFFLINE_TOKEN) {
    grantWelcomeCredit();
    return;
  }
  try {
    const { wallet } = await apiRequest<{ wallet: ServerWallet }>('/wallet', { token });
    applyServerWallet(wallet);
    const { transactions } = await apiRequest<{ transactions: ServerLedgerRow[] }>(
      '/wallet/transactions',
      { token },
    );
    setTransactions(
      transactions.map(t => ({
        id: t.id,
        txType: t.tx_type,
        amountPaise: Number(t.amount_paise),
        status: t.status,
        referenceId: t.reference_id,
        createdAt: String(t.created_at),
      })),
    );
  } catch (err) {
    // Server unreachable: keep the last known balance.
    handleStaleSession(err);
  }
}
