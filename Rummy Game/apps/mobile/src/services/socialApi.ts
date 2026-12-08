import type { PoolMode } from '../navigation/types';
import { apiRequest } from './apiClient';
import type { ServerTableResponse } from './onlineMultiplayerClient';

export type PresenceStatus = 'online' | 'in_lobby' | 'in_game' | 'offline' | 'busy';
export type Relation = 'self' | 'friend' | 'request_sent' | 'request_received' | 'blocked' | 'none';
export type InvitationStatus = 'pending' | 'accepted' | 'rejected' | 'expired' | 'revoked';

export interface PublicPlayer {
  userId: string;
  playerId: string;
  username: string;
  displayName: string;
}
export interface Friend extends PublicPlayer {
  status: PresenceStatus;
}
export interface MyIdentity extends PublicPlayer {
  isBusy: boolean;
}
export interface TableConfigInput {
  mode: PoolMode;
  maxPlayers: 2 | 6;
  entryFeePaise: number;
}
export interface InvitationTableInfo {
  tableId: string;
  mode: PoolMode;
  maxPlayers: 2 | 6;
  entryFeePaise: number;
  isCash: boolean;
  seated: number;
  inviteCode?: string;
}
export interface IncomingInvitation {
  invitationId: string;
  linkToken: string;
  expiresAt: number;
  host: PublicPlayer;
  table: InvitationTableInfo;
}
export interface TableInvitationSummary {
  table: InvitationTableInfo;
  phase: string;
  hostUserId?: string;
  seats: { capacity: number; occupied: number; available: number; invitable: number };
  players: Array<{ userId: string; displayName: string; ready: boolean; connected: boolean; isHost: boolean }>;
  totals: Record<'invited' | 'accepted' | 'rejected' | 'pending' | 'expired' | 'revoked', number>;
  invitations: Array<{
    invitationId: string;
    status: InvitationStatus;
    reason: string | null;
    expiresAt: number;
    player: PublicPlayer;
  }>;
}
export interface QueueStatus {
  queued: boolean;
  mode?: PoolMode;
  maxPlayers?: 2 | 6;
  entryFeePaise?: number;
  position?: number;
  playersSearching?: number;
  waitedMs?: number;
}
export interface ActiveTable {
  tableId: string;
  mode: PoolMode;
  maxPlayers: 2 | 6;
  entryFeePaise: number;
  phase: string;
  isFriendTable: boolean;
}

type T = string;
const get = <R>(token: T, path: string) => apiRequest<R>(path, { token });
const post = <R>(token: T, path: string, body: unknown = {}) =>
  apiRequest<R>(path, { method: 'POST', token, body });
const del = <R>(token: T, path: string) => apiRequest<R>(path, { method: 'DELETE', token });

export const socialApi = {
  me: (t: T) => get<MyIdentity>(t, '/social/me'),
  updateMe: (t: T, patch: { username?: string; isBusy?: boolean }) =>
    post<MyIdentity>(t, '/social/me', patch),
  search: (t: T, q: string) =>
    get<{ results: Array<PublicPlayer & { relation: Relation }> }>(
      t,
      `/social/search?q=${encodeURIComponent(q)}`,
    ),
  friends: (t: T) => get<{ friends: Friend[] }>(t, '/social/friends'),
  removeFriend: (t: T, userId: string) => del<{ removed: boolean }>(t, `/social/friends/${userId}`),
  requests: (t: T) =>
    get<{
      incoming: Array<{ requestId: string; player: PublicPlayer; createdAt: string }>;
      outgoing: Array<{ requestId: string; player: PublicPlayer; createdAt: string }>;
    }>(t, '/social/friend-requests'),
  sendRequest: (t: T, toUserId: string) =>
    post<{ requestId: string; status: 'pending' | 'accepted' }>(t, '/social/friend-requests', { toUserId }),
  respondRequest: (t: T, requestId: string, action: 'accept' | 'reject' | 'cancel') =>
    post<{ status: string }>(t, `/social/friend-requests/${requestId}/${action}`),
  blocked: (t: T) => get<{ blocked: PublicPlayer[] }>(t, '/social/blocks'),
  block: (t: T, userId: string) => post<{ blocked: boolean }>(t, '/social/blocks', { userId }),
  unblock: (t: T, userId: string) => del<{ unblocked: boolean }>(t, `/social/blocks/${userId}`),
  recent: (t: T) =>
    get<{ players: Array<PublicPlayer & { lastPlayedAt: string; relation: Relation }> }>(t, '/social/recent'),

  createFriendTable: (t: T, cfg: TableConfigInput) =>
    post<ServerTableResponse>(t, '/social/tables', cfg),
  tableInvitations: (t: T, tableId: string) =>
    get<TableInvitationSummary>(t, `/social/tables/${tableId}/invitations`),
  invite: (t: T, tableId: string, friendIds: string[]) =>
    post<{
      results: Array<{ friendId: string; ok: boolean; invitationId?: string; error?: string }>;
      summary: TableInvitationSummary;
    }>(t, `/social/tables/${tableId}/invitations`, { friendIds }),
  incomingInvitations: (t: T) =>
    get<{ invitations: IncomingInvitation[] }>(t, '/social/invitations'),
  acceptInvitation: (t: T, invitationId: string) =>
    post<ServerTableResponse>(t, `/social/invitations/${invitationId}/accept`),
  rejectInvitation: (t: T, invitationId: string) =>
    post<{ status: string }>(t, `/social/invitations/${invitationId}/reject`),
  revokeInvitation: (t: T, invitationId: string) =>
    post<{ status: string }>(t, `/social/invitations/${invitationId}/revoke`),
  acceptInviteLink: (t: T, token: string) =>
    post<ServerTableResponse>(t, `/social/invite-links/${token}/accept`),

  enqueue: (t: T, cfg: TableConfigInput) => post<QueueStatus>(t, '/matchmaking/queue', cfg),
  queueStatus: (t: T) => get<QueueStatus>(t, '/matchmaking/queue'),
  cancelQueue: (t: T) => del<{ cancelled: boolean }>(t, '/matchmaking/queue'),

  activeTable: (t: T) => get<{ active: ActiveTable | null }>(t, '/me/active-table'),
  setReady: (t: T, tableId: string, ready: boolean) =>
    post<ServerTableResponse>(t, `/tables/${tableId}/action`, { action: 'ready', ready }),
  leaveTable: (t: T, tableId: string) => post<{ left: boolean }>(t, `/tables/${tableId}/leave`),
};

export const STATUS_LABEL: Record<PresenceStatus, string> = {
  online: 'Online',
  in_lobby: 'In Lobby',
  in_game: 'In Game',
  offline: 'Offline',
  busy: 'Busy',
};
export const STATUS_COLOR: Record<PresenceStatus, string> = {
  online: '#2EC27E',
  in_lobby: '#E8B84A',
  in_game: '#FF7A59',
  offline: '#6B7A99',
  busy: '#B45CFF',
};
export const POOL_LABEL: Record<PoolMode, string> = {
  pool_61: '61 Pool',
  pool_101: '101 Pool',
  pool_201: '201 Pool',
  pool_241: '241 Pool',
};
export const inrOf = (paise: number) => (paise > 0 ? `₹${paise / 100}` : 'Free');
