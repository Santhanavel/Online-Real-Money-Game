import { Platform } from 'react-native';

export const API_BASE_URL =
  Platform.OS === 'android' ? 'http://192.168.1.17:4000' : 'http://localhost:4000';

let authToken: string | null = null;

export function setApiToken(token: string | null) {
  authToken = token;
}

async function request<T>(path: string, options: RequestInit = {}): Promise<T> {
  const headers: Record<string, string> = {
    'Content-Type': 'application/json',
    ...(options.headers as Record<string, string>),
  };
  if (authToken) {
    headers.Authorization = `Bearer ${authToken}`;
  }

  const res = await fetch(`${API_BASE_URL}${path}`, { ...options, headers });
  const data = await res.json().catch(() => ({}));
  if (!res.ok) {
    throw new Error(data.error ?? `Request failed (${res.status})`);
  }
  return data as T;
}

export const api = {
  requestOtp: (phone: string) =>
    request<{ success: boolean; devOtp?: string }>('/api/auth/request-otp', {
      method: 'POST',
      body: JSON.stringify({ phone }),
    }),
  verifyOtp: (phone: string, code: string, displayName?: string) =>
    request<{ token: string; user: any; isNewUser: boolean }>('/api/auth/verify-otp', {
      method: 'POST',
      body: JSON.stringify({ phone, code, displayName }),
    }),
  guestLogin: () =>
    request<{ token: string; user: any; isNewUser: boolean }>('/api/auth/guest', {
      method: 'POST',
    }),
  getSession: () => request<{ user: any }>('/api/auth/session'),
  getVariants: () => request<{ variants: any[] }>('/api/lobby/variants'),
  getJoinedGames: () => request<{ joinedGames: any[] }>('/api/lobby/joined-games'),
  getUserSummary: () => request<{ user: any }>('/api/user/summary'),
  updateProfile: (payload: { displayName?: string; email?: string; avatarId?: number; language?: string }) =>
    request<{ user: any }>('/api/user/profile', {
      method: 'PATCH',
      body: JSON.stringify(payload),
    }),
  claimDailyReward: () =>
    request<{ user: any; reward: number }>('/api/user/daily-reward', { method: 'POST' }),
  addChips: (amount: number) =>
    request<{ user: any }>('/api/user/add-chips', {
      method: 'POST',
      body: JSON.stringify({ amount }),
    }),
  getTransactions: () => request<{ transactions: any[] }>('/api/user/transactions'),
  getHistory: () => request<{ history: any[] }>('/api/user/history'),
  getNotifications: () => request<{ notifications: any[] }>('/api/user/notifications'),
  markNotificationRead: (id: string) =>
    request<{ success: boolean }>(`/api/user/notifications/${id}/read`, { method: 'POST' }),
  getTickets: () => request<{ tickets: any[] }>('/api/user/tickets'),
  createTicket: (payload: { subject: string; category: string; message: string }) =>
    request<{ ticket: any }>('/api/user/tickets', {
      method: 'POST',
      body: JSON.stringify(payload),
    }),
  updateResponsibleLimit: (dailyPlayLimit: number | null) =>
    request<{ user: any }>('/api/user/responsible-gaming', {
      method: 'PATCH',
      body: JSON.stringify({ dailyPlayLimit }),
    }),
};
