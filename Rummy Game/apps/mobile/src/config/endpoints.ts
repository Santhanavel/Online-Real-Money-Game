/**
 * Backend, WebSocket and payment configuration.
 * The server host is editable at runtime (Settings → Game Server) and persisted in the app store.
 * Default: the PC running `npm run dev:server` on the local Wi-Fi.
 */
export const DEFAULT_SERVER_HOST = '192.168.1.17:4100';

let serverHost = DEFAULT_SERVER_HOST;

export function setServerHost(host: string): void {
  const cleaned = host.trim().replace(/^https?:\/\//, '').replace(/^wss?:\/\//, '').replace(/\/+$/, '');
  if (cleaned) {
    serverHost = cleaned.includes(':') ? cleaned : `${cleaned}:4100`;
  }
}

export function getServerHost(): string {
  return serverHost;
}

export const ENDPOINTS = {
  /** When false the app logs in against the server and falls back to offline practice if unreachable. */
  offlineBotMode: false,
  requestTimeoutMs: 4000,
  get apiBaseUrl(): string {
    return `http://${serverHost}`;
  },
  get wsUrl(): string {
    return `ws://${serverHost}/ws`;
  },
  paymentDepositPath: '/wallet/deposit',
  paymentWithdrawPath: '/wallet/withdraw',
};
