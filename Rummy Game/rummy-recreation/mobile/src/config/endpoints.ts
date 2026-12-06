import { Platform } from 'react-native';

/**
 * Centralized backend, WebSocket, and payment gateway configuration.
 * Replace these URLs with your custom server and payment endpoints.
 */
export const ENDPOINTS = {
  offlineBotMode: true,
  requestTimeoutMs: 2500,
  apiBaseUrl: Platform.OS === 'android' ? 'http://10.0.2.2:4100' : 'http://localhost:4100',
  wsUrl: Platform.OS === 'android' ? 'ws://10.0.2.2:4100/ws' : 'ws://localhost:4100/ws',
  paymentDepositPath: '/wallet/deposit',
  paymentWithdrawPath: '/wallet/withdraw',
} as const;
