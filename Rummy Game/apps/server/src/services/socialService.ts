import crypto from 'node:crypto';
import type { DatabaseHandle } from '../db/client';
import { HttpError } from '../middleware/errorHandler';
import type { GameRoomManager } from './gameRoomManager';
import type { UserHub } from './userHub';

export type PresenceStatus = 'online' | 'in_lobby' | 'in_game' | 'offline' | 'busy';

export interface PublicPlayer {
  userId: string;
  playerId: string;
  username: string;
  displayName: string;
}

export type Relation =
  | 'self'
  | 'friend'
  | 'request_sent'
  | 'request_received'
  | 'blocked'
  | 'none';

interface UserRow {
  id: string;
  player_id: string | null;
  username: string | null;
  display_name: string;
  is_busy?: boolean;
}

const USERNAME_RE = /^[a-z0-9_.]{3,20}$/;

/** Simple per-key async mutex (one worker process owns social writes). */
class KeyedMutex {
  private readonly tails = new Map<string, Promise<unknown>>();
  async run<T>(key: string, fn: () => Promise<T>): Promise<T> {
    const prev = this.tails.get(key) ?? Promise.resolve();
    const next = prev.then(fn, fn);
    this.tails.set(
      key,
      next.catch(() => undefined),
    );
    try {
      return await next;
    } finally {
      if (this.tails.get(key) === next) this.tails.delete(key);
    }
  }
}

export function pairKey(a: string, b: string): [string, string] {
  return a < b ? [a, b] : [b, a];
}

function normalizePhoneQuery(q: string): string[] | null {
  const digits = q.replace(/[\s()-]/g, '');
  if (!/^\+?\d{10,15}$/.test(digits)) return null;
  const bare = digits.replace(/^\+/, '');
  const last10 = bare.slice(-10);
  return Array.from(new Set([digits, `+${bare}`, bare, last10, `+91${last10}`, `91${last10}`]));
}

/**
 * Friends, blocks, search, presence and recent players.
 * Mobile numbers are only ever used for exact-match lookup; never returned.
 */
export class SocialService {
  private readonly mutex = new KeyedMutex();
  private readonly queuedUsers = new Set<string>();

  constructor(
    private readonly db: DatabaseHandle,
    private readonly hub: UserHub,
    private readonly roomManager: GameRoomManager,
  ) {
    hub.onPresence(userId => {
      void this.broadcastPresence(userId);
    });
    roomManager.getCoordStore().subscribeRoomEvents(event => {
      const room = roomManager.findRoom(event.tableId);
      if (!room) return;
      const humans = room.state.players
        .map(p => p.id)
        .filter(id => !room.botIds.includes(id));
      if (
        event.type === 'player_joined' ||
        event.type === 'player_left' ||
        event.type === 'toss_result' ||
        event.type === 'match_completed' ||
        (event.type === 'room_state' && room.state.phase === 'cancelled')
      ) {
        humans.forEach(id => void this.broadcastPresence(id));
        const leftId = event.payload?.userId;
        if (typeof leftId === 'string' && !humans.includes(leftId)) {
          void this.broadcastPresence(leftId);
        }
      }
      if (event.type === 'toss_result') {
        void this.recordRecentPlayers(event.tableId, humans);
      }
    });
  }

  // ---------- identity ----------

  async ensureIdentity(userId: string): Promise<PublicPlayer & { isBusy: boolean }> {
    const res = await this.db.query<UserRow>(
      `SELECT id, player_id, username, display_name, is_busy FROM users WHERE id = $1`,
      [userId],
    );
    if (res.rows.length === 0) throw new HttpError(404, 'User not found');
    const u = res.rows[0];
    let playerId = u.player_id;
    let username = u.username;
    for (let attempt = 0; attempt < 8 && (!playerId || !username); attempt++) {
      const candidateId = playerId ?? `RL${crypto.randomInt(10_000_000, 99_999_999)}`;
      const base =
        u.display_name
          .toLowerCase()
          .replace(/[^a-z0-9_.]/g, '')
          .slice(0, 14) || 'player';
      const candidateName = username ?? `${base.length >= 3 ? base : 'player'}${crypto.randomInt(1000, 9999)}`;
      const clash = await this.db.query<{ id: string }>(
        `SELECT id FROM users WHERE (player_id = $1 OR username = $2) AND id <> $3`,
        [candidateId, candidateName, userId],
      );
      if (clash.rows.length > 0) continue; // collision: try new candidates
      await this.db.query(`UPDATE users SET player_id = $2, username = $3 WHERE id = $1`, [
        userId,
        candidateId,
        candidateName,
      ]);
      playerId = candidateId;
      username = candidateName;
    }
    if (!playerId || !username) throw new HttpError(500, 'Could not assign a Player ID');
    return {
      userId,
      playerId,
      username,
      displayName: u.display_name,
      isBusy: Boolean(u.is_busy),
    };
  }

  async updateMe(userId: string, patch: { username?: string; isBusy?: boolean }) {
    await this.ensureIdentity(userId);
    if (patch.username !== undefined) {
      const name = patch.username.trim().toLowerCase();
      if (!USERNAME_RE.test(name)) {
        throw new HttpError(400, 'Username: 3-20 letters, numbers, _ or .');
      }
      const clash = await this.db.query<{ id: string }>(
        `SELECT id FROM users WHERE username = $1 AND id <> $2`,
        [name, userId],
      );
      if (clash.rows.length > 0) throw new HttpError(409, 'Username is taken');
      await this.db.query(`UPDATE users SET username = $2 WHERE id = $1`, [userId, name]);
    }
    if (patch.isBusy !== undefined) {
      await this.db.query(`UPDATE users SET is_busy = $2 WHERE id = $1`, [userId, patch.isBusy]);
      void this.broadcastPresence(userId);
    }
    return this.ensureIdentity(userId);
  }

  private toPublic(u: UserRow): PublicPlayer {
    return {
      userId: u.id,
      playerId: u.player_id ?? '',
      username: u.username ?? '',
      displayName: u.display_name,
    };
  }

  // ---------- presence ----------

  setQueued(userId: string, queued: boolean): void {
    if (queued) this.queuedUsers.add(userId);
    else this.queuedUsers.delete(userId);
    void this.broadcastPresence(userId);
  }

  presenceOf(userId: string, isBusy: boolean): { status: PresenceStatus; tableId?: string } {
    if (!this.hub.isOnline(userId)) return { status: 'offline' };
    const room = this.roomManager.findActiveRoomForUser(userId);
    if (room) {
      return {
        status: room.state.phase === 'waiting_room' ? 'in_lobby' : 'in_game',
        tableId: room.state.config.tableId,
      };
    }
    if (isBusy) return { status: 'busy' };
    if (this.queuedUsers.has(userId)) return { status: 'in_lobby' };
    return { status: 'online' };
  }

  private async busyFlag(userId: string): Promise<boolean> {
    const r = await this.db.query<{ is_busy: boolean }>(
      `SELECT is_busy FROM users WHERE id = $1`,
      [userId],
    );
    return Boolean(r.rows[0]?.is_busy);
  }

  async broadcastPresence(userId: string): Promise<void> {
    try {
      const status = this.presenceOf(userId, await this.busyFlag(userId));
      const friends = await this.friendIds(userId);
      for (const f of friends) {
        this.hub.sendToUser(f, {
          type: 'presence:update',
          payload: { userId, status: status.status },
        });
      }
    } catch {
      // presence is best effort
    }
  }

  // ---------- relations ----------

  async friendIds(userId: string): Promise<string[]> {
    const r = await this.db.query<{ user_a: string; user_b: string }>(
      `SELECT user_a, user_b FROM friendships WHERE user_a = $1 OR user_b = $1`,
      [userId],
    );
    return r.rows.map(row => (row.user_a === userId ? row.user_b : row.user_a));
  }

  async areFriends(a: string, b: string): Promise<boolean> {
    const [x, y] = pairKey(a, b);
    const r = await this.db.query(
      `SELECT 1 FROM friendships WHERE user_a = $1 AND user_b = $2`,
      [x, y],
    );
    return r.rows.length > 0;
  }

  /** True when either player has blocked the other. */
  async isBlockedEitherWay(a: string, b: string): Promise<boolean> {
    const r = await this.db.query(
      `SELECT 1 FROM user_blocks
       WHERE (blocker_id = $1 AND blocked_id = $2) OR (blocker_id = $2 AND blocked_id = $1)`,
      [a, b],
    );
    return r.rows.length > 0;
  }

  private async relationOf(me: string, other: string): Promise<Relation> {
    if (me === other) return 'self';
    const blocked = await this.db.query(
      `SELECT 1 FROM user_blocks WHERE blocker_id = $1 AND blocked_id = $2`,
      [me, other],
    );
    if (blocked.rows.length > 0) return 'blocked';
    if (await this.areFriends(me, other)) return 'friend';
    const req = await this.db.query<{ from_user_id: string }>(
      `SELECT from_user_id FROM friend_requests
       WHERE status = 'pending' AND
         ((from_user_id = $1 AND to_user_id = $2) OR (from_user_id = $2 AND to_user_id = $1))`,
      [me, other],
    );
    if (req.rows.length > 0) {
      return req.rows[0].from_user_id === me ? 'request_sent' : 'request_received';
    }
    return 'none';
  }

  // ---------- search ----------

  async search(me: string, rawQuery: string) {
    const q = rawQuery.trim();
    if (q.length < 3) throw new HttpError(400, 'Type at least 3 characters');
    let rows: UserRow[] = [];
    if (/^rl\d{8}$/i.test(q)) {
      rows = (
        await this.db.query<UserRow>(
          `SELECT id, player_id, username, display_name FROM users WHERE player_id = $1`,
          [q.toUpperCase()],
        )
      ).rows;
    } else {
      const phones = normalizePhoneQuery(q);
      if (phones) {
        // Exact match on a verified number only; the number is never returned.
        const placeholders = phones.map((_, i) => `$${i + 1}`).join(',');
        rows = (
          await this.db.query<UserRow>(
            `SELECT id, player_id, username, display_name FROM users
             WHERE phone_verified = TRUE AND phone IN (${placeholders})`,
            phones,
          )
        ).rows;
      } else {
        rows = (
          await this.db.query<UserRow>(
            `SELECT id, player_id, username, display_name FROM users
             WHERE LOWER(username) LIKE $1 ORDER BY username LIMIT 20`,
            [`${q.toLowerCase().replace(/[%_]/g, '')}%`],
          )
        ).rows;
      }
    }
    const out: Array<PublicPlayer & { relation: Relation }> = [];
    for (const u of rows) {
      if (u.id === me) continue;
      // Someone who blocked you does not appear in your search.
      const blockedMe = await this.db.query(
        `SELECT 1 FROM user_blocks WHERE blocker_id = $1 AND blocked_id = $2`,
        [u.id, me],
      );
      if (blockedMe.rows.length > 0) continue;
      if (!u.player_id || !u.username) {
        const ident = await this.ensureIdentity(u.id);
        u.player_id = ident.playerId;
        u.username = ident.username;
      }
      out.push({ ...this.toPublic(u), relation: await this.relationOf(me, u.id) });
    }
    return out;
  }

  // ---------- friend requests ----------

  async sendRequest(from: string, to: string) {
    if (from === to) throw new HttpError(400, 'You cannot add yourself');
    const [a, b] = pairKey(from, to);
    return this.mutex.run(`pair:${a}:${b}`, async () => {
      const target = await this.db.query(`SELECT id FROM users WHERE id = $1`, [to]);
      if (target.rows.length === 0) throw new HttpError(404, 'Player not found');
      const iBlocked = await this.db.query(
        `SELECT 1 FROM user_blocks WHERE blocker_id = $1 AND blocked_id = $2`,
        [from, to],
      );
      if (iBlocked.rows.length > 0) throw new HttpError(409, 'Unblock this player first');
      if (await this.isBlockedEitherWay(from, to)) {
        throw new HttpError(403, 'Unable to send a friend request to this player');
      }
      if (await this.areFriends(from, to)) throw new HttpError(409, 'Already friends');
      const pending = await this.db.query<{ id: string; from_user_id: string }>(
        `SELECT id, from_user_id FROM friend_requests
         WHERE status = 'pending' AND
           ((from_user_id = $1 AND to_user_id = $2) OR (from_user_id = $2 AND to_user_id = $1))`,
        [from, to],
      );
      if (pending.rows.length > 0) {
        const existing = pending.rows[0];
        if (existing.from_user_id === from) {
          throw new HttpError(409, 'Friend request already sent');
        }
        // They already asked you: adding them back accepts it.
        await this.acceptInternal(existing.id, from);
        return { requestId: existing.id, status: 'accepted' as const };
      }
      const id = `frq_${crypto.randomUUID().slice(0, 12)}`;
      await this.db.query(
        `INSERT INTO friend_requests (id, from_user_id, to_user_id, status) VALUES ($1,$2,$3,'pending')`,
        [id, from, to],
      );
      const sender = await this.ensureIdentity(from);
      this.hub.sendToUser(to, {
        type: 'friend:request',
        payload: { requestId: id, from: sender },
      });
      return { requestId: id, status: 'pending' as const };
    });
  }

  private async loadRequest(id: string) {
    const r = await this.db.query<{
      id: string;
      from_user_id: string;
      to_user_id: string;
      status: string;
    }>(`SELECT id, from_user_id, to_user_id, status FROM friend_requests WHERE id = $1`, [id]);
    if (r.rows.length === 0) throw new HttpError(404, 'Friend request not found');
    return r.rows[0];
  }

  private async acceptInternal(requestId: string, userId: string) {
    const req = await this.loadRequest(requestId);
    if (req.to_user_id !== userId) throw new HttpError(403, 'Not your request');
    if (req.status !== 'pending') throw new HttpError(409, `Request already ${req.status}`);
    if (await this.isBlockedEitherWay(req.from_user_id, req.to_user_id)) {
      throw new HttpError(403, 'Unable to accept this request');
    }
    await this.db.withTransaction(async tx => {
      const upd = await tx.query(
        `UPDATE friend_requests SET status = 'accepted', responded_at = NOW()
         WHERE id = $1 AND status = 'pending' RETURNING id`,
        [requestId],
      );
      if (upd.rows.length === 0) throw new HttpError(409, 'Request is no longer pending');
      const [a, b] = pairKey(req.from_user_id, req.to_user_id);
      const exists = await tx.query(
        `SELECT 1 FROM friendships WHERE user_a = $1 AND user_b = $2`,
        [a, b],
      );
      if (exists.rows.length === 0) {
        await tx.query(`INSERT INTO friendships (user_a, user_b) VALUES ($1,$2)`, [a, b]);
      }
    });
    const accepter = await this.ensureIdentity(userId);
    this.hub.sendToUser(req.from_user_id, {
      type: 'friend:accepted',
      payload: { requestId, friend: accepter },
    });
    void this.broadcastPresence(userId);
    void this.broadcastPresence(req.from_user_id);
  }

  async respond(requestId: string, userId: string, action: 'accept' | 'reject' | 'cancel') {
    const req = await this.loadRequest(requestId);
    const [a, b] = pairKey(req.from_user_id, req.to_user_id);
    return this.mutex.run(`pair:${a}:${b}`, async () => {
      if (action === 'accept') {
        await this.acceptInternal(requestId, userId);
        return { status: 'accepted' };
      }
      const fresh = await this.loadRequest(requestId);
      if (fresh.status !== 'pending') throw new HttpError(409, `Request already ${fresh.status}`);
      if (action === 'reject') {
        if (fresh.to_user_id !== userId) throw new HttpError(403, 'Not your request');
        await this.db.query(
          `UPDATE friend_requests SET status = 'rejected', responded_at = NOW() WHERE id = $1`,
          [requestId],
        );
        this.hub.sendToUser(fresh.from_user_id, {
          type: 'friend:rejected',
          payload: { requestId },
        });
        return { status: 'rejected' };
      }
      if (fresh.from_user_id !== userId) throw new HttpError(403, 'Not your request');
      await this.db.query(
        `UPDATE friend_requests SET status = 'cancelled', responded_at = NOW() WHERE id = $1`,
        [requestId],
      );
      this.hub.sendToUser(fresh.to_user_id, { type: 'friend:cancelled', payload: { requestId } });
      return { status: 'cancelled' };
    });
  }

  async listRequests(userId: string) {
    const rows = await this.db.query<{
      id: string;
      from_user_id: string;
      to_user_id: string;
      created_at: string;
    }>(
      `SELECT id, from_user_id, to_user_id, created_at FROM friend_requests
       WHERE status = 'pending' AND (from_user_id = $1 OR to_user_id = $1)
       ORDER BY created_at DESC`,
      [userId],
    );
    const incoming = [];
    const outgoing = [];
    for (const r of rows.rows) {
      const otherId = r.from_user_id === userId ? r.to_user_id : r.from_user_id;
      const other = await this.ensureIdentity(otherId);
      const item = {
        requestId: r.id,
        player: {
          userId: otherId,
          playerId: other.playerId,
          username: other.username,
          displayName: other.displayName,
        },
        createdAt: r.created_at,
      };
      if (r.to_user_id === userId) incoming.push(item);
      else outgoing.push(item);
    }
    return { incoming, outgoing };
  }

  async listFriends(userId: string) {
    const ids = await this.friendIds(userId);
    const friends = [];
    for (const id of ids) {
      const ident = await this.ensureIdentity(id);
      const presence = this.presenceOf(id, ident.isBusy);
      friends.push({
        userId: id,
        playerId: ident.playerId,
        username: ident.username,
        displayName: ident.displayName,
        status: presence.status,
      });
    }
    const order: Record<PresenceStatus, number> = {
      online: 0,
      in_lobby: 1,
      in_game: 2,
      busy: 3,
      offline: 4,
    };
    friends.sort(
      (x, y) => order[x.status] - order[y.status] || x.displayName.localeCompare(y.displayName),
    );
    return friends;
  }

  async removeFriend(userId: string, friendId: string) {
    const [a, b] = pairKey(userId, friendId);
    await this.db.query(`DELETE FROM friendships WHERE user_a = $1 AND user_b = $2`, [a, b]);
    this.hub.sendToUser(friendId, { type: 'friend:removed', payload: { userId } });
    return { removed: true };
  }

  async block(userId: string, targetId: string, onBlocked?: (a: string, b: string) => Promise<void>) {
    if (userId === targetId) throw new HttpError(400, 'You cannot block yourself');
    const t = await this.db.query(`SELECT id FROM users WHERE id = $1`, [targetId]);
    if (t.rows.length === 0) throw new HttpError(404, 'Player not found');
    const [a, b] = pairKey(userId, targetId);
    await this.mutex.run(`pair:${a}:${b}`, async () => {
      const exists = await this.db.query(
        `SELECT 1 FROM user_blocks WHERE blocker_id = $1 AND blocked_id = $2`,
        [userId, targetId],
      );
      if (exists.rows.length === 0) {
        await this.db.query(`INSERT INTO user_blocks (blocker_id, blocked_id) VALUES ($1,$2)`, [
          userId,
          targetId,
        ]);
      }
      await this.db.query(`DELETE FROM friendships WHERE user_a = $1 AND user_b = $2`, [a, b]);
      await this.db.query(
        `UPDATE friend_requests SET status = 'cancelled', responded_at = NOW()
         WHERE status = 'pending' AND
           ((from_user_id = $1 AND to_user_id = $2) OR (from_user_id = $2 AND to_user_id = $1))`,
        [userId, targetId],
      );
    });
    if (onBlocked) await onBlocked(userId, targetId);
    return { blocked: true };
  }

  async unblock(userId: string, targetId: string) {
    await this.db.query(`DELETE FROM user_blocks WHERE blocker_id = $1 AND blocked_id = $2`, [
      userId,
      targetId,
    ]);
    return { unblocked: true };
  }

  async listBlocked(userId: string) {
    const r = await this.db.query<{ blocked_id: string }>(
      `SELECT blocked_id FROM user_blocks WHERE blocker_id = $1`,
      [userId],
    );
    const out = [];
    for (const row of r.rows) out.push(await this.ensureIdentity(row.blocked_id));
    return out.map(p => ({ userId: p.userId, playerId: p.playerId, username: p.username, displayName: p.displayName }));
  }

  // ---------- recent players ----------

  async recordRecentPlayers(matchId: string, userIds: string[]): Promise<void> {
    const humans = userIds.filter(id => !id.startsWith('bot_'));
    for (const u of humans) {
      for (const o of humans) {
        if (u === o) continue;
        try {
          const upd = await this.db.query(
            `UPDATE recent_players SET last_match_id = $3, last_played_at = NOW()
             WHERE user_id = $1 AND other_user_id = $2 RETURNING user_id`,
            [u, o, matchId],
          );
          if (upd.rows.length === 0) {
            await this.db.query(
              `INSERT INTO recent_players (user_id, other_user_id, last_match_id) VALUES ($1,$2,$3)`,
              [u, o, matchId],
            );
          }
        } catch {
          // best effort
        }
      }
    }
  }

  async listRecent(userId: string) {
    const r = await this.db.query<{ other_user_id: string; last_played_at: string }>(
      `SELECT other_user_id, last_played_at FROM recent_players
       WHERE user_id = $1 ORDER BY last_played_at DESC LIMIT 30`,
      [userId],
    );
    const out = [];
    for (const row of r.rows) {
      if (await this.isBlockedEitherWay(userId, row.other_user_id)) continue;
      const p = await this.ensureIdentity(row.other_user_id);
      out.push({
        userId: p.userId,
        playerId: p.playerId,
        username: p.username,
        displayName: p.displayName,
        lastPlayedAt: row.last_played_at,
        relation: await this.relationOf(userId, row.other_user_id),
      });
    }
    return out;
  }
}
