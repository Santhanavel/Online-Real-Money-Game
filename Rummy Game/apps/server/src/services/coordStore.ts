import { EventEmitter } from 'node:events';

export interface OtpRecord {
  otp: string;
  expiresAt: number;
  attempts: number;
}

export interface RoomLease {
  tableId: string;
  ownerId: string;
  fencingToken: number;
  expiresAt: number;
}

export interface RoomLeaseResult {
  acquired: boolean;
  ownerId: string;
  fencingToken: number;
}

export interface CoordRoomEvent {
  tableId: string;
  version: number;
  type: string;
  timestamp: number;
  payload: Record<string, unknown>;
}

/**
 * Coordination & snapshot store abstraction (Redis-backed in production, in-memory for local/tests).
 */
export interface CoordStore {
  setOtp(phone: string, otp: string, ttlSeconds: number): Promise<void>;
  verifyAndConsumeOtp(
    phone: string,
    otp: string,
    maxAttempts: number,
  ): Promise<{ ok: boolean; reason?: 'expired' | 'invalid' | 'locked' }>;

  acquireRoomLease(tableId: string, workerId: string, ttlMs: number): Promise<RoomLeaseResult>;
  renewRoomLease(tableId: string, workerId: string, fencingToken: number, ttlMs: number): Promise<boolean>;
  releaseRoomLease(tableId: string, workerId: string, fencingToken: number): Promise<void>;
  getRoomLease(tableId: string): Promise<RoomLease | null>;

  saveRoomSnapshot(tableId: string, snapshotJson: string, fencingToken: number): Promise<boolean>;
  loadRoomSnapshot(tableId: string): Promise<string | null>;
  listRoomIds(): Promise<string[]>;
  deleteRoomSnapshot(tableId: string): Promise<void>;

  getProcessedAction(tableId: string, actionId: string): Promise<string | null>;
  recordProcessedAction(
    tableId: string,
    actionId: string,
    ackJson: string,
    ttlMs: number,
  ): Promise<void>;

  publishRoomEvent(event: CoordRoomEvent): Promise<void>;
  subscribeRoomEvents(listener: (event: CoordRoomEvent) => void): () => void;
  close?(): Promise<void>;
}

export class MemoryCoordStore implements CoordStore {
  private readonly otps = new Map<string, OtpRecord>();
  private readonly leases = new Map<string, RoomLease>();
  private readonly fencingCounters = new Map<string, number>();
  private readonly snapshots = new Map<string, string>();
  private readonly processedActions = new Map<string, { ackJson: string; expiresAt: number }>();
  private readonly emitter = new EventEmitter();

  async setOtp(phone: string, otp: string, ttlSeconds: number): Promise<void> {
    this.otps.set(phone, {
      otp,
      expiresAt: Date.now() + ttlSeconds * 1000,
      attempts: 0,
    });
  }

  async verifyAndConsumeOtp(
    phone: string,
    otp: string,
    maxAttempts: number,
  ): Promise<{ ok: boolean; reason?: 'expired' | 'invalid' | 'locked' }> {
    const rec = this.otps.get(phone);
    if (!rec || Date.now() > rec.expiresAt) {
      this.otps.delete(phone);
      return { ok: false, reason: 'expired' };
    }
    if (rec.attempts >= maxAttempts) {
      return { ok: false, reason: 'locked' };
    }
    if (rec.otp !== otp) {
      rec.attempts += 1;
      if (rec.attempts >= maxAttempts) {
        return { ok: false, reason: 'locked' };
      }
      return { ok: false, reason: 'invalid' };
    }
    this.otps.delete(phone);
    return { ok: true };
  }

  async acquireRoomLease(
    tableId: string,
    workerId: string,
    ttlMs: number,
  ): Promise<RoomLeaseResult> {
    const now = Date.now();
    const existing = this.leases.get(tableId);
    if (existing && existing.expiresAt > now && existing.ownerId !== workerId) {
      return {
        acquired: false,
        ownerId: existing.ownerId,
        fencingToken: existing.fencingToken,
      };
    }

    const nextToken = (this.fencingCounters.get(tableId) ?? 0) + 1;
    this.fencingCounters.set(tableId, nextToken);
    const lease: RoomLease = {
      tableId,
      ownerId: workerId,
      fencingToken: nextToken,
      expiresAt: now + ttlMs,
    };
    this.leases.set(tableId, lease);
    return {
      acquired: true,
      ownerId: workerId,
      fencingToken: nextToken,
    };
  }

  async renewRoomLease(
    tableId: string,
    workerId: string,
    fencingToken: number,
    ttlMs: number,
  ): Promise<boolean> {
    const existing = this.leases.get(tableId);
    if (
      !existing ||
      existing.ownerId !== workerId ||
      existing.fencingToken !== fencingToken
    ) {
      return false;
    }
    existing.expiresAt = Date.now() + ttlMs;
    return true;
  }

  async releaseRoomLease(
    tableId: string,
    workerId: string,
    fencingToken: number,
  ): Promise<void> {
    const existing = this.leases.get(tableId);
    if (
      existing &&
      existing.ownerId === workerId &&
      existing.fencingToken === fencingToken
    ) {
      this.leases.delete(tableId);
    }
  }

  async getRoomLease(tableId: string): Promise<RoomLease | null> {
    const existing = this.leases.get(tableId);
    if (!existing || existing.expiresAt <= Date.now()) {
      return null;
    }
    return existing;
  }

  async saveRoomSnapshot(
    tableId: string,
    snapshotJson: string,
    fencingToken: number,
  ): Promise<boolean> {
    const lease = this.leases.get(tableId);
    if (lease && lease.fencingToken !== fencingToken) {
      // Stale worker fenced out
      return false;
    }
    this.snapshots.set(tableId, snapshotJson);
    return true;
  }

  async loadRoomSnapshot(tableId: string): Promise<string | null> {
    return this.snapshots.get(tableId) ?? null;
  }

  async listRoomIds(): Promise<string[]> {
    return [...this.snapshots.keys()];
  }

  async deleteRoomSnapshot(tableId: string): Promise<void> {
    this.snapshots.delete(tableId);
    this.leases.delete(tableId);
  }

  async getProcessedAction(tableId: string, actionId: string): Promise<string | null> {
    const key = `${tableId}:${actionId}`;
    const entry = this.processedActions.get(key);
    if (!entry || entry.expiresAt <= Date.now()) {
      this.processedActions.delete(key);
      return null;
    }
    return entry.ackJson;
  }

  async recordProcessedAction(
    tableId: string,
    actionId: string,
    ackJson: string,
    ttlMs: number,
  ): Promise<void> {
    this.processedActions.set(`${tableId}:${actionId}`, {
      ackJson,
      expiresAt: Date.now() + ttlMs,
    });
  }

  async publishRoomEvent(event: CoordRoomEvent): Promise<void> {
    this.emitter.emit('room:event', event);
  }

  subscribeRoomEvents(listener: (event: CoordRoomEvent) => void): () => void {
    this.emitter.on('room:event', listener);
    return () => {
      this.emitter.off('room:event', listener);
    };
  }
}

export function createCoordStore(redisUrl?: string): CoordStore {
  if (redisUrl && redisUrl.trim().length > 0) {
    const { RedisCoordStore } = require('./redisCoordStore') as typeof import('./redisCoordStore');
    return new RedisCoordStore(redisUrl);
  }
  return new MemoryCoordStore();
}
