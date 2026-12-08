import type { PoolMode } from '@royaldeck/shared';
import type { FeatureFlags } from '../config/env';
import { logger } from '../config/logger';
import type { DatabaseHandle } from '../db/client';
import { HttpError } from '../middleware/errorHandler';
import { assertPlayerEligibility } from './eligibility';
import type { GameRoomManager } from './gameRoomManager';
import type { SocialService } from './socialService';
import type { UserHub } from './userHub';

export interface MatchmakingTableConfig {
  mode: PoolMode;
  maxPlayers: 2 | 6;
  entryFeePaise: number;
}

interface QueueEntry extends MatchmakingTableConfig {
  userId: string;
  displayName: string;
  enqueuedAt: number;
}

export interface MatchmakingConfig {
  platformFeeBps: number;
  /** A 6-seat queue forms a smaller table (min 2) after the oldest waited this long. */
  partialMatchAfterMs: number;
  sweepIntervalMs: number;
}

const keyOf = (c: MatchmakingTableConfig) => `${c.mode}|${c.maxPlayers}|${c.entryFeePaise}`;

/**
 * Public queue per exact table configuration (mode, seats, entry). Groups are
 * seated on a new public table; private friend tables are never used.
 */
export class MatchmakingService {
  private readonly queues = new Map<string, QueueEntry[]>();
  private readonly userKey = new Map<string, string>();
  private readonly forming = new Set<string>();
  private readonly sweep: NodeJS.Timeout;

  constructor(
    private readonly db: DatabaseHandle,
    private readonly hub: UserHub,
    private readonly roomManager: GameRoomManager,
    private readonly social: SocialService,
    private readonly features: FeatureFlags,
    private readonly config: MatchmakingConfig,
  ) {
    this.sweep = setInterval(() => {
      for (const key of this.queues.keys()) void this.tryForm(key);
    }, config.sweepIntervalMs);
    this.sweep.unref();
    hub.onPresence((userId, online) => {
      // Leaving the app takes you out of the queue.
      if (!online && this.userKey.has(userId)) this.removeFromQueue(userId);
    });
  }

  shutdown(): void {
    clearInterval(this.sweep);
  }

  async enqueue(userId: string, cfg: MatchmakingTableConfig) {
    const displayName = await assertPlayerEligibility(
      this.db,
      this.features,
      userId,
      cfg.entryFeePaise,
    );
    if (this.roomManager.findActiveRoomForUser(userId)) {
      throw new HttpError(409, 'You are already seated at another table. Leave it first.');
    }
    const key = keyOf(cfg);
    logger.info({ userId, key, online: this.hub.isOnline(userId) }, 'Matchmaking: enqueue');
    const current = this.userKey.get(userId);
    if (current === key) return this.status(userId);
    if (current) this.removeFromQueue(userId);
    const q = this.queues.get(key) ?? [];
    q.push({ ...cfg, userId, displayName, enqueuedAt: Date.now() });
    this.queues.set(key, q);
    this.userKey.set(userId, key);
    this.social.setQueued(userId, true);
    this.pushStatus(key);
    void this.tryForm(key);
    return this.status(userId);
  }

  cancel(userId: string) {
    if (!this.userKey.has(userId)) {
      if (this.roomManager.findActiveRoomForUser(userId)) {
        throw new HttpError(409, 'Match already found');
      }
      return { cancelled: false, queued: false };
    }
    this.removeFromQueue(userId);
    return { cancelled: true, queued: false };
  }

  status(userId: string) {
    const key = this.userKey.get(userId);
    if (!key) return { queued: false as const };
    const q = this.queues.get(key) ?? [];
    const idx = q.findIndex(e => e.userId === userId);
    const e = q[idx];
    return {
      queued: true as const,
      mode: e.mode,
      maxPlayers: e.maxPlayers,
      entryFeePaise: e.entryFeePaise,
      position: idx + 1,
      playersSearching: q.length,
      waitedMs: Date.now() - e.enqueuedAt,
    };
  }

  private removeFromQueue(userId: string) {
    const key = this.userKey.get(userId);
    if (!key) return;
    this.userKey.delete(userId);
    const q = (this.queues.get(key) ?? []).filter(e => e.userId !== userId);
    if (q.length > 0) this.queues.set(key, q);
    else this.queues.delete(key);
    this.social.setQueued(userId, false);
    this.pushStatus(key);
  }

  private pushStatus(key: string) {
    const q = this.queues.get(key) ?? [];
    q.forEach(e => {
      this.hub.sendToUser(e.userId, { type: 'matchmaking:status', payload: this.status(e.userId) });
    });
  }

  private async tryForm(key: string) {
    if (this.forming.has(key)) return;
    this.forming.add(key);
    try {
      for (;;) {
        const q = this.queues.get(key) ?? [];
        // Skip players who went offline or got into another match meanwhile.
        // (Real disconnects are removed by the presence hook; a socket that is
        // still connecting must not silently drop the player.)
        for (const e of [...q]) {
          if (this.roomManager.findActiveRoomForUser(e.userId)) {
            logger.info({ userId: e.userId, key }, 'Matchmaking: player already in a match, removed');
            this.removeFromQueue(e.userId);
            this.hub.sendToUser(e.userId, {
              type: 'matchmaking:failed',
              payload: { reason: 'You are already seated at another table. Leave it and try again.' },
            });
          }
        }
        const live = (this.queues.get(key) ?? []).filter(e => this.hub.isOnline(e.userId));
        logger.info({ key, queued: q.length, online: live.length }, 'Matchmaking: try form');
        if (live.length < 2) return;
        const seats = live[0].maxPlayers;
        let group: QueueEntry[] = [];
        if (live.length >= seats) {
          group = live.slice(0, seats);
        } else if (Date.now() - live[0].enqueuedAt >= this.config.partialMatchAfterMs) {
          group = live.slice(0, live.length);
        } else {
          return;
        }
        // Commit: leave the queue before seating (no double assignment).
        group.forEach(e => {
          this.userKey.delete(e.userId);
          this.social.setQueued(e.userId, false);
        });
        const rest = (this.queues.get(key) ?? []).filter(e => !group.includes(e));
        if (rest.length > 0) this.queues.set(key, rest);
        else this.queues.delete(key);
        await this.formMatch(key, group);
      }
    } finally {
      this.forming.delete(key);
    }
  }

  private async formMatch(key: string, group: QueueEntry[]) {
    const cfg = group[0];
    const room = await this.roomManager.createTable({
      mode: cfg.mode,
      maxPlayers: cfg.maxPlayers,
      entryFeePaise: cfg.entryFeePaise,
      platformFeeBps: cfg.entryFeePaise > 0 ? this.config.platformFeeBps : 0,
      isPrivate: true, // matchmade group only: not joinable by browsing/room-code
      waitingTimeoutSeconds: 20,
    });
    // Not a room-code table: clear the generated code.
    room.state.config.inviteCode = undefined;
    const tableId = room.state.config.tableId;
    const seated: QueueEntry[] = [];
    for (const e of group) {
      try {
        await this.roomManager.joinTable({
          tableId,
          userId: e.userId,
          displayName: e.displayName,
          exclusive: true,
        });
        seated.push(e);
      } catch (err) {
        const message = err instanceof Error ? err.message : 'Could not join the match';
        this.hub.sendToUser(e.userId, {
          type: 'matchmaking:failed',
          payload: { reason: message },
        });
      }
    }
    if (seated.length < 2) {
      await this.roomManager.cancelWaitingTable(tableId, 'matchmaking_incomplete').catch(() => undefined);
      // Put the seated survivor back at the front of the queue.
      for (const e of seated.reverse()) {
        const q = this.queues.get(key) ?? [];
        q.unshift({ ...e });
        this.queues.set(key, q);
        this.userKey.set(e.userId, key);
        this.social.setQueued(e.userId, true);
      }
      this.pushStatus(key);
      return;
    }
    const players = seated.map(e => ({ userId: e.userId }));
    for (const e of seated) {
      this.hub.sendToUser(e.userId, {
        type: 'match:found',
        payload: {
          tableId,
          mode: cfg.mode,
          maxPlayers: cfg.maxPlayers,
          entryFeePaise: cfg.entryFeePaise,
          players: players.length,
        },
      });
    }
    // A partial group (fewer than the seats) starts when everyone is ready.
    if (seated.length < cfg.maxPlayers) {
      for (const e of seated) {
        await this.roomManager.setPlayerReady(tableId, e.userId, true).catch(err =>
          logger.warn({ err, tableId }, 'Matchmaking ready failed'),
        );
      }
    }
  }
}
