import crypto from 'node:crypto';
import type { PoolMode } from '@royaldeck/shared';
import type { FeatureFlags } from '../config/env';
import { logger } from '../config/logger';
import type { DatabaseHandle } from '../db/client';
import { HttpError } from '../middleware/errorHandler';
import { assertPlayerEligibility } from './eligibility';
import type { GameRoomManager, RoomRecord } from './gameRoomManager';
import type { SocialService } from './socialService';
import type { UserHub } from './userHub';

export type InvitationStatus = 'pending' | 'accepted' | 'rejected' | 'expired' | 'revoked';

interface InvitationRow {
  id: string;
  table_id: string;
  host_user_id: string;
  invitee_user_id: string;
  link_token: string;
  status: InvitationStatus;
  status_reason: string | null;
  expires_at: string | Date;
  created_at: string | Date;
  responded_at: string | Date | null;
}

/** Friend tables wait this long for invitees before starting / cancelling. */
const FRIEND_TABLE_WAIT_SECONDS = 600;

export interface InvitationConfig {
  inviteTtlMs: number;
  platformFeeBps: number;
}

/**
 * Play with Friends: friend tables, individually tracked invitations,
 * atomic seat claims (via the room lock), expiry and automatic revocation.
 */
export class InvitationService {
  private readonly expiryTimers = new Map<string, NodeJS.Timeout>();

  constructor(
    private readonly db: DatabaseHandle,
    private readonly hub: UserHub,
    private readonly roomManager: GameRoomManager,
    private readonly social: SocialService,
    private readonly features: FeatureFlags,
    private readonly config: InvitationConfig,
  ) {
    roomManager.getCoordStore().subscribeRoomEvents(event => {
      const room = roomManager.findRoom(event.tableId);
      if (!room || !room.state.config.isFriendTable) return;
      const full = room.state.players.length >= room.state.config.maxPlayers;
      if (room.state.phase !== 'waiting_room') {
        void this.revokeAllPending(
          event.tableId,
          room.state.phase === 'cancelled' ? 'table_closed' : 'game_started',
        );
      } else if (full) {
        void this.revokeAllPending(event.tableId, 'table_full');
      }
      if (event.type === 'player_joined' || event.type === 'player_left') {
        void this.pushHostSummary(event.tableId);
      }
    });
  }

  shutdown(): void {
    for (const t of this.expiryTimers.values()) clearTimeout(t);
    this.expiryTimers.clear();
  }

  // ---------- friend table ----------

  async createFriendTable(
    hostId: string,
    params: { mode: PoolMode; maxPlayers: 2 | 6; entryFeePaise: number },
  ) {
    const displayName = await assertPlayerEligibility(
      this.db,
      this.features,
      hostId,
      params.entryFeePaise,
    );
    if (this.roomManager.findActiveRoomForUser(hostId)) {
      throw new HttpError(409, 'You are already playing another match');
    }
    const room = await this.roomManager.createTable({
      mode: params.mode,
      maxPlayers: params.maxPlayers,
      entryFeePaise: params.entryFeePaise,
      platformFeeBps: params.entryFeePaise > 0 ? this.config.platformFeeBps : 0,
      isPrivate: true,
      isFriendTable: true,
      hostUserId: hostId,
      waitingTimeoutSeconds: FRIEND_TABLE_WAIT_SECONDS,
    });
    if (params.entryFeePaise > 0) {
      // Anti-collusion: every paid private friend table is flagged for review.
      logger.warn(
        { tableId: room.state.config.tableId, hostId, entryFeePaise: params.entryFeePaise },
        'Cash friend table created (collusion review)',
      );
    }
    const state = await this.roomManager.joinTable({
      tableId: room.state.config.tableId,
      userId: hostId,
      displayName,
      exclusive: true,
    });
    return state;
  }

  private assertHost(room: RoomRecord, userId: string) {
    if (!room.state.config.isFriendTable) {
      throw new HttpError(400, 'Not a friend table');
    }
    if (room.state.config.hostUserId !== userId) {
      throw new HttpError(403, 'Only the host can manage invitations');
    }
  }

  // ---------- sending ----------

  async invite(hostId: string, tableId: string, friendIds: string[]) {
    const unique = Array.from(new Set(friendIds));
    if (unique.length === 0) throw new HttpError(400, 'Select at least one friend');
    const room = this.roomManager.findRoom(tableId);
    if (!room) throw new HttpError(404, 'Table not found');
    this.assertHost(room, hostId);
    if (room.state.phase !== 'waiting_room') {
      throw new HttpError(409, 'The game has already started');
    }

    await this.expireDue(tableId);
    const pending = await this.listRows(tableId, ['pending']);
    const seated = room.state.players.length;
    const free = room.state.config.maxPlayers - seated - pending.length;
    if (unique.length > free) {
      throw new HttpError(
        409,
        free <= 0
          ? 'No seats left to invite to'
          : `Only ${free} seat${free === 1 ? '' : 's'} available`,
      );
    }

    const host = await this.social.ensureIdentity(hostId);
    const results: Array<{ friendId: string; ok: boolean; invitationId?: string; error?: string }> = [];
    for (const friendId of unique) {
      try {
        if (friendId === hostId) throw new HttpError(400, 'You cannot invite yourself');
        if (!(await this.social.areFriends(hostId, friendId))) {
          throw new HttpError(403, 'Only friends can be invited');
        }
        if (await this.social.isBlockedEitherWay(hostId, friendId)) {
          throw new HttpError(403, 'This player cannot be invited');
        }
        if (room.state.players.some(p => p.id === friendId)) {
          throw new HttpError(409, 'Already at this table');
        }
        if (pending.some(p => p.invitee_user_id === friendId)) {
          throw new HttpError(409, 'Already invited');
        }
        const ident = await this.social.ensureIdentity(friendId);
        const presence = this.social.presenceOf(friendId, ident.isBusy);
        if (presence.status !== 'online') {
          throw new HttpError(409, `Friend is ${presence.status.replace('_', ' ')}`);
        }
        await assertPlayerEligibility(this.db, this.features, friendId, room.state.config.entryFee);

        const id = `inv_${crypto.randomUUID().slice(0, 12)}`;
        const token = crypto.randomBytes(16).toString('hex');
        const expiresAt = new Date(Date.now() + this.config.inviteTtlMs);
        await this.db.query(
          `INSERT INTO table_invitations (id, table_id, host_user_id, invitee_user_id, link_token, status, expires_at)
           VALUES ($1,$2,$3,$4,$5,'pending',$6)`,
          [id, tableId, hostId, friendId, token, expiresAt.toISOString()],
        );
        pending.push({
          id,
          table_id: tableId,
          host_user_id: hostId,
          invitee_user_id: friendId,
          link_token: token,
          status: 'pending',
          status_reason: null,
          expires_at: expiresAt,
          created_at: new Date(),
          responded_at: null,
        });
        this.scheduleExpiry(id, expiresAt.getTime());
        this.hub.sendToUser(friendId, {
          type: 'invite:received',
          payload: {
            invitationId: id,
            linkToken: token,
            link: `rummylife://invite/${token}`,
            expiresAt: expiresAt.getTime(),
            host: {
              userId: host.userId,
              playerId: host.playerId,
              username: host.username,
              displayName: host.displayName,
            },
            table: this.tableInfo(room),
          },
        });
        results.push({ friendId, ok: true, invitationId: id });
      } catch (err) {
        results.push({
          friendId,
          ok: false,
          error: err instanceof Error ? err.message : 'Could not invite',
        });
      }
    }
    await this.pushHostSummary(tableId);
    return { results, summary: await this.summary(tableId) };
  }

  private tableInfo(room: RoomRecord) {
    const c = room.state.config;
    return {
      tableId: c.tableId,
      mode: c.mode,
      maxPlayers: c.maxPlayers,
      entryFeePaise: c.entryFee,
      isCash: c.entryFee > 0,
      seated: room.state.players.length,
      inviteCode: c.inviteCode,
    };
  }

  // ---------- responding ----------

  private async loadById(id: string): Promise<InvitationRow> {
    const r = await this.db.query<InvitationRow>(`SELECT * FROM table_invitations WHERE id = $1`, [id]);
    if (r.rows.length === 0) throw new HttpError(404, 'Invitation not found');
    return r.rows[0];
  }

  private async loadByToken(token: string): Promise<InvitationRow> {
    const r = await this.db.query<InvitationRow>(
      `SELECT * FROM table_invitations WHERE link_token = $1`,
      [token],
    );
    if (r.rows.length === 0) throw new HttpError(404, 'Invitation link is not valid');
    return r.rows[0];
  }

  private closedMessage(inv: InvitationRow): string {
    switch (inv.status) {
      case 'accepted':
        return 'Invitation already accepted';
      case 'rejected':
        return 'Invitation was declined';
      case 'expired':
        return 'Invitation has expired';
      case 'revoked':
        return inv.status_reason === 'table_full'
          ? 'Table is full'
          : inv.status_reason === 'game_started'
            ? 'The game has already started'
            : 'Invitation was cancelled';
      default:
        return 'Invitation is closed';
    }
  }

  /** Conditional status change: only one transition out of pending wins. */
  private async transition(
    id: string,
    to: InvitationStatus,
    reason: string | null = null,
  ): Promise<boolean> {
    const r = await this.db.query(
      `UPDATE table_invitations SET status = $2, status_reason = $3, responded_at = NOW()
       WHERE id = $1 AND status = 'pending' RETURNING id`,
      [id, to, reason],
    );
    if (r.rows.length > 0) {
      const t = this.expiryTimers.get(id);
      if (t) clearTimeout(t);
      this.expiryTimers.delete(id);
      return true;
    }
    return false;
  }

  async accept(userId: string, ref: { invitationId?: string; token?: string }) {
    const inv = ref.token ? await this.loadByToken(ref.token) : await this.loadById(ref.invitationId!);
    if (inv.invitee_user_id !== userId) throw new HttpError(403, 'This invitation is for another player');
    if (inv.status !== 'pending') throw new HttpError(410, this.closedMessage(inv));
    if (new Date(inv.expires_at).getTime() <= Date.now()) {
      await this.expire(inv.id);
      throw new HttpError(410, 'Invitation has expired');
    }
    const room = this.roomManager.findRoom(inv.table_id);
    if (!room || room.state.phase !== 'waiting_room') {
      await this.transition(inv.id, 'revoked', room ? 'game_started' : 'table_closed');
      throw new HttpError(410, room ? 'The game has already started' : 'Table is closed');
    }
    if (await this.social.isBlockedEitherWay(inv.host_user_id, userId)) {
      await this.transition(inv.id, 'revoked', 'blocked');
      throw new HttpError(403, 'Invitation is no longer valid');
    }
    const displayName = await assertPlayerEligibility(
      this.db,
      this.features,
      userId,
      room.state.config.entryFee,
    );

    // Claim the invitation first; then take the seat under the room lock.
    if (!(await this.transition(inv.id, 'accepted'))) {
      const fresh = await this.loadById(inv.id);
      throw new HttpError(410, this.closedMessage(fresh));
    }
    try {
      const state = await this.roomManager.joinTable({
        tableId: inv.table_id,
        userId,
        displayName,
        exclusive: true,
      });
      this.notifyHost(inv, 'accepted');
      await this.pushHostSummary(inv.table_id);
      return { state, invitationId: inv.id };
    } catch (err) {
      const message = err instanceof Error ? err.message : 'Could not join';
      const reason = /full/i.test(message) ? 'table_full' : 'join_failed';
      await this.db.query(
        `UPDATE table_invitations SET status = 'revoked', status_reason = $2 WHERE id = $1`,
        [inv.id, reason],
      );
      this.notifyHost({ ...inv }, 'revoked', reason);
      await this.pushHostSummary(inv.table_id);
      throw err;
    }
  }

  async reject(userId: string, ref: { invitationId?: string; token?: string }) {
    const inv = ref.token ? await this.loadByToken(ref.token) : await this.loadById(ref.invitationId!);
    if (inv.invitee_user_id !== userId) throw new HttpError(403, 'This invitation is for another player');
    if (!(await this.transition(inv.id, 'rejected'))) {
      throw new HttpError(410, this.closedMessage(await this.loadById(inv.id)));
    }
    this.notifyHost(inv, 'rejected');
    await this.pushHostSummary(inv.table_id);
    return { status: 'rejected' as const };
  }

  async revoke(hostId: string, invitationId: string) {
    const inv = await this.loadById(invitationId);
    if (inv.host_user_id !== hostId) throw new HttpError(403, 'Only the host can cancel this invitation');
    if (!(await this.transition(inv.id, 'revoked', 'host_cancelled'))) {
      throw new HttpError(410, this.closedMessage(await this.loadById(inv.id)));
    }
    this.hub.sendToUser(inv.invitee_user_id, {
      type: 'invite:closed',
      payload: { invitationId: inv.id, status: 'revoked', reason: 'host_cancelled' },
    });
    await this.pushHostSummary(inv.table_id);
    return { status: 'revoked' as const };
  }

  /** Close every pending invitation of a table (full, started, closed). */
  async revokeAllPending(tableId: string, reason: string) {
    const pending = await this.listRows(tableId, ['pending']);
    for (const inv of pending) {
      if (await this.transition(inv.id, 'revoked', reason)) {
        this.hub.sendToUser(inv.invitee_user_id, {
          type: 'invite:closed',
          payload: { invitationId: inv.id, status: 'revoked', reason },
        });
      }
    }
    if (pending.length > 0) {
      if (reason === 'table_full') {
        const room = this.roomManager.findRoom(tableId);
        const hostId = room?.state.config.hostUserId;
        if (hostId) {
          this.hub.sendToUser(hostId, { type: 'table:full', payload: { tableId } });
        }
      }
      await this.pushHostSummary(tableId);
    }
  }

  /** Called when two players block each other: drop their open invitations. */
  async revokeBetween(a: string, b: string) {
    const r = await this.db.query<InvitationRow>(
      `SELECT * FROM table_invitations WHERE status = 'pending' AND
         ((host_user_id = $1 AND invitee_user_id = $2) OR (host_user_id = $2 AND invitee_user_id = $1))`,
      [a, b],
    );
    for (const inv of r.rows) {
      if (await this.transition(inv.id, 'revoked', 'blocked')) {
        this.hub.sendToUser(inv.invitee_user_id, {
          type: 'invite:closed',
          payload: { invitationId: inv.id, status: 'revoked', reason: 'blocked' },
        });
        await this.pushHostSummary(inv.table_id);
      }
    }
  }

  // ---------- expiry ----------

  private scheduleExpiry(id: string, at: number) {
    const t = setTimeout(() => {
      void this.expire(id).catch(err => logger.warn({ err, id }, 'Invitation expiry failed'));
    }, Math.max(0, at - Date.now()));
    t.unref();
    this.expiryTimers.set(id, t);
  }

  private async expire(id: string) {
    const inv = await this.loadById(id);
    if (await this.transition(id, 'expired')) {
      this.hub.sendToUser(inv.invitee_user_id, {
        type: 'invite:closed',
        payload: { invitationId: id, status: 'expired' },
      });
      this.notifyHost(inv, 'expired');
      await this.pushHostSummary(inv.table_id);
    }
  }

  /** Lazy expiry (covers restarts where the timer was lost). */
  private async expireDue(tableId?: string, inviteeId?: string) {
    const r = await this.db.query<InvitationRow>(
      `SELECT * FROM table_invitations WHERE status = 'pending' AND expires_at <= $1
       ${tableId ? 'AND table_id = $2' : inviteeId ? 'AND invitee_user_id = $2' : ''}`,
      tableId || inviteeId
        ? [new Date().toISOString(), tableId ?? inviteeId]
        : [new Date().toISOString()],
    );
    for (const inv of r.rows) await this.expire(inv.id);
  }

  // ---------- views ----------

  private async listRows(tableId: string, statuses?: InvitationStatus[]): Promise<InvitationRow[]> {
    const r = await this.db.query<InvitationRow>(
      `SELECT * FROM table_invitations WHERE table_id = $1 ORDER BY created_at ASC`,
      [tableId],
    );
    return statuses ? r.rows.filter(row => statuses.includes(row.status)) : r.rows;
  }

  private notifyHost(inv: InvitationRow, status: InvitationStatus, reason?: string) {
    void (async () => {
      const invitee = await this.social.ensureIdentity(inv.invitee_user_id);
      this.hub.sendToUser(inv.host_user_id, {
        type: 'invite:status',
        payload: {
          invitationId: inv.id,
          tableId: inv.table_id,
          status,
          reason,
          player: {
            userId: invitee.userId,
            username: invitee.username,
            displayName: invitee.displayName,
          },
        },
      });
    })().catch(() => undefined);
  }

  async summary(tableId: string) {
    const room = this.roomManager.findRoom(tableId);
    if (!room) throw new HttpError(404, 'Table not found');
    const rows = await this.listRows(tableId);
    const invitations = [];
    for (const row of rows) {
      const p = await this.social.ensureIdentity(row.invitee_user_id);
      invitations.push({
        invitationId: row.id,
        status: row.status,
        reason: row.status_reason,
        expiresAt: new Date(row.expires_at).getTime(),
        player: {
          userId: p.userId,
          playerId: p.playerId,
          username: p.username,
          displayName: p.displayName,
        },
      });
    }
    const count = (s: InvitationStatus) => rows.filter(r => r.status === s).length;
    const seated = room.state.players.length;
    return {
      table: this.tableInfo(room),
      phase: room.state.phase,
      hostUserId: room.state.config.hostUserId,
      seats: {
        capacity: room.state.config.maxPlayers,
        occupied: seated,
        available: Math.max(0, room.state.config.maxPlayers - seated),
        invitable: Math.max(0, room.state.config.maxPlayers - seated - count('pending')),
      },
      players: room.state.players.map(p => ({
        userId: p.id,
        displayName: p.displayName,
        ready: room.readyPlayerIds.includes(p.id),
        connected: p.connected,
        isHost: p.id === room.state.config.hostUserId,
      })),
      totals: {
        invited: rows.length,
        accepted: count('accepted'),
        rejected: count('rejected'),
        pending: count('pending'),
        expired: count('expired'),
        revoked: count('revoked'),
      },
      invitations,
    };
  }

  async hostSummary(hostId: string, tableId: string) {
    const room = this.roomManager.findRoom(tableId);
    if (!room) throw new HttpError(404, 'Table not found');
    if (!room.state.players.some(p => p.id === hostId)) {
      throw new HttpError(403, 'Not seated at this table');
    }
    await this.expireDue(tableId);
    return this.summary(tableId);
  }

  private async pushHostSummary(tableId: string) {
    try {
      const room = this.roomManager.findRoom(tableId);
      if (!room?.state.config.isFriendTable) return;
      const summary = await this.summary(tableId);
      for (const p of room.state.players) {
        this.hub.sendToUser(p.id, { type: 'table:invitations', payload: summary });
      }
    } catch {
      // best effort
    }
  }

  async incomingFor(userId: string) {
    await this.expireDue(undefined, userId);
    const r = await this.db.query<InvitationRow>(
      `SELECT * FROM table_invitations WHERE invitee_user_id = $1 AND status = 'pending'
       ORDER BY created_at DESC`,
      [userId],
    );
    const out = [];
    for (const inv of r.rows) {
      const room = this.roomManager.findRoom(inv.table_id);
      if (!room) continue;
      const host = await this.social.ensureIdentity(inv.host_user_id);
      out.push({
        invitationId: inv.id,
        linkToken: inv.link_token,
        expiresAt: new Date(inv.expires_at).getTime(),
        host: {
          userId: host.userId,
          playerId: host.playerId,
          username: host.username,
          displayName: host.displayName,
        },
        table: this.tableInfo(room),
      });
    }
    return out;
  }

  /**
   * Room-code joins on friend tables: same capacity and eligibility rules,
   * and only for the host's friends or players holding a pending invitation.
   */
  async assertRoomCodeAccess(room: RoomRecord, userId: string) {
    const hostId = room.state.config.hostUserId;
    if (!hostId || hostId === userId) return;
    if (await this.social.isBlockedEitherWay(hostId, userId)) {
      throw new HttpError(403, 'You cannot join this table');
    }
    if (!room.state.config.isFriendTable) return;
    if (await this.social.areFriends(hostId, userId)) return;
    const inv = await this.db.query(
      `SELECT 1 FROM table_invitations WHERE table_id = $1 AND invitee_user_id = $2 AND status = 'pending'`,
      [room.state.config.tableId, userId],
    );
    if (inv.rows.length === 0) {
      throw new HttpError(403, 'This is a private friends table');
    }
  }

  /** Mark any pending invitation for this player at this table as accepted (room-code path). */
  async markJoinedByCode(tableId: string, userId: string) {
    const r = await this.db.query<InvitationRow>(
      `SELECT * FROM table_invitations WHERE table_id = $1 AND invitee_user_id = $2 AND status = 'pending'`,
      [tableId, userId],
    );
    for (const inv of r.rows) {
      if (await this.transition(inv.id, 'accepted', 'room_code')) this.notifyHost(inv, 'accepted');
    }
    await this.pushHostSummary(tableId);
  }
}
