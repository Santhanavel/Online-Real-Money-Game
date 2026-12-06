import { EventEmitter } from 'node:events';
import Redis from 'ioredis';
import type {
  CoordRoomEvent,
  CoordStore,
  RoomLease,
  RoomLeaseResult,
} from './coordStore';

const ACQUIRE_LEASE_LUA = `
local leaseKey = KEYS[1]
local fenceKey = KEYS[2]
local workerId = ARGV[1]
local ttlMs = tonumber(ARGV[2])

local current = redis.call('GET', leaseKey)
if current then
  local parsed = cjson.decode(current)
  if parsed.ownerId ~= workerId then
    return {0, parsed.ownerId, tostring(parsed.fencingToken)}
  end
end

local token = redis.call('INCR', fenceKey)
local payload = cjson.encode({ ownerId = workerId, fencingToken = token })
redis.call('SET', leaseKey, payload, 'PX', ttlMs)
return {1, workerId, tostring(token)}
`;

const RENEW_LEASE_LUA = `
local leaseKey = KEYS[1]
local workerId = ARGV[1]
local fencingToken = tonumber(ARGV[2])
local ttlMs = tonumber(ARGV[3])

local current = redis.call('GET', leaseKey)
if not current then
  return 0
end
local parsed = cjson.decode(current)
if parsed.ownerId ~= workerId or tonumber(parsed.fencingToken) ~= fencingToken then
  return 0
end
redis.call('PEXPIRE', leaseKey, ttlMs)
return 1
`;

const RELEASE_LEASE_LUA = `
local leaseKey = KEYS[1]
local workerId = ARGV[1]
local fencingToken = tonumber(ARGV[2])

local current = redis.call('GET', leaseKey)
if not current then
  return 0
end
local parsed = cjson.decode(current)
if parsed.ownerId == workerId and tonumber(parsed.fencingToken) == fencingToken then
  redis.call('DEL', leaseKey)
  return 1
end
return 0
`;

const SAVE_SNAPSHOT_LUA = `
local leaseKey = KEYS[1]
local snapKey = KEYS[2]
local roomsSetKey = KEYS[3]
local tableId = ARGV[1]
local snapshotJson = ARGV[2]
local fencingToken = tonumber(ARGV[3])

local current = redis.call('GET', leaseKey)
if current then
  local parsed = cjson.decode(current)
  if tonumber(parsed.fencingToken) ~= fencingToken then
    return 0
  end
end
redis.call('SET', snapKey, snapshotJson)
redis.call('SADD', roomsSetKey, tableId)
return 1
`;

const VERIFY_OTP_LUA = `
local otpKey = KEYS[1]
local submittedOtp = ARGV[1]
local maxAttempts = tonumber(ARGV[2])

local raw = redis.call('GET', otpKey)
if not raw then
  return 'expired'
end
local parsed = cjson.decode(raw)
if tonumber(parsed.attempts) >= maxAttempts then
  return 'locked'
end
if parsed.otp ~= submittedOtp then
  parsed.attempts = tonumber(parsed.attempts) + 1
  local ttl = redis.call('PTTL', otpKey)
  if ttl > 0 then
    redis.call('SET', otpKey, cjson.encode(parsed), 'PX', ttl)
  end
  if parsed.attempts >= maxAttempts then
    return 'locked'
  end
  return 'invalid'
end
redis.call('DEL', otpKey)
return 'ok'
`;

const ROOM_EVENTS_CHANNEL = 'royaldeck:room:events';
const ROOMS_INDEX_KEY = 'royaldeck:rooms:active';

export class RedisCoordStore implements CoordStore {
  private readonly pub: Redis;
  private readonly sub: Redis;
  private readonly emitter = new EventEmitter();
  private subscribed = false;

  constructor(redisUrl: string) {
    this.pub = new Redis(redisUrl, { maxRetriesPerRequest: 3 });
    this.sub = new Redis(redisUrl, { maxRetriesPerRequest: 3 });

    this.sub.on('message', (channel, message) => {
      if (channel !== ROOM_EVENTS_CHANNEL) {
        return;
      }
      try {
        const event = JSON.parse(message) as CoordRoomEvent;
        this.emitter.emit('room:event', event);
      } catch {
        // Ignore malformed pub/sub message
      }
    });
  }

  private async ensureSubscribed(): Promise<void> {
    if (!this.subscribed) {
      await this.sub.subscribe(ROOM_EVENTS_CHANNEL);
      this.subscribed = true;
    }
  }

  async setOtp(phone: string, otp: string, ttlSeconds: number): Promise<void> {
    const key = `royaldeck:otp:${phone}`;
    await this.pub.set(
      key,
      JSON.stringify({ otp, attempts: 0 }),
      'EX',
      ttlSeconds,
    );
  }

  async verifyAndConsumeOtp(
    phone: string,
    otp: string,
    maxAttempts: number,
  ): Promise<{ ok: boolean; reason?: 'expired' | 'invalid' | 'locked' }> {
    const res = (await this.pub.eval(
      VERIFY_OTP_LUA,
      1,
      `royaldeck:otp:${phone}`,
      otp,
      String(maxAttempts),
    )) as string;
    if (res === 'ok') {
      return { ok: true };
    }
    if (res === 'locked' || res === 'expired' || res === 'invalid') {
      return { ok: false, reason: res };
    }
    return { ok: false, reason: 'invalid' };
  }

  async acquireRoomLease(
    tableId: string,
    workerId: string,
    ttlMs: number,
  ): Promise<RoomLeaseResult> {
    const res = (await this.pub.eval(
      ACQUIRE_LEASE_LUA,
      2,
      `royaldeck:lease:${tableId}`,
      `royaldeck:fence:${tableId}`,
      workerId,
      String(ttlMs),
    )) as [number, string, string];
    return {
      acquired: res[0] === 1,
      ownerId: res[1],
      fencingToken: Number(res[2]),
    };
  }

  async renewRoomLease(
    tableId: string,
    workerId: string,
    fencingToken: number,
    ttlMs: number,
  ): Promise<boolean> {
    const res = (await this.pub.eval(
      RENEW_LEASE_LUA,
      1,
      `royaldeck:lease:${tableId}`,
      workerId,
      String(fencingToken),
      String(ttlMs),
    )) as number;
    return res === 1;
  }

  async releaseRoomLease(
    tableId: string,
    workerId: string,
    fencingToken: number,
  ): Promise<void> {
    await this.pub.eval(
      RELEASE_LEASE_LUA,
      1,
      `royaldeck:lease:${tableId}`,
      workerId,
      String(fencingToken),
    );
  }

  async getRoomLease(tableId: string): Promise<RoomLease | null> {
    const key = `royaldeck:lease:${tableId}`;
    const [raw, pttl] = await Promise.all([this.pub.get(key), this.pub.pttl(key)]);
    if (!raw || pttl <= 0) {
      return null;
    }
    const parsed = JSON.parse(raw) as { ownerId: string; fencingToken: number };
    return {
      tableId,
      ownerId: parsed.ownerId,
      fencingToken: parsed.fencingToken,
      expiresAt: Date.now() + pttl,
    };
  }

  async saveRoomSnapshot(
    tableId: string,
    snapshotJson: string,
    fencingToken: number,
  ): Promise<boolean> {
    const res = (await this.pub.eval(
      SAVE_SNAPSHOT_LUA,
      3,
      `royaldeck:lease:${tableId}`,
      `royaldeck:snapshot:${tableId}`,
      ROOMS_INDEX_KEY,
      tableId,
      snapshotJson,
      String(fencingToken),
    )) as number;
    return res === 1;
  }

  async loadRoomSnapshot(tableId: string): Promise<string | null> {
    return this.pub.get(`royaldeck:snapshot:${tableId}`);
  }

  async listRoomIds(): Promise<string[]> {
    return this.pub.smembers(ROOMS_INDEX_KEY);
  }

  async deleteRoomSnapshot(tableId: string): Promise<void> {
    await this.pub
      .multi()
      .del(`royaldeck:snapshot:${tableId}`)
      .del(`royaldeck:lease:${tableId}`)
      .srem(ROOMS_INDEX_KEY, tableId)
      .exec();
  }

  async getProcessedAction(tableId: string, actionId: string): Promise<string | null> {
    return this.pub.get(`royaldeck:action:${tableId}:${actionId}`);
  }

  async recordProcessedAction(
    tableId: string,
    actionId: string,
    ackJson: string,
    ttlMs: number,
  ): Promise<void> {
    await this.pub.set(`royaldeck:action:${tableId}:${actionId}`, ackJson, 'PX', ttlMs);
  }

  async publishRoomEvent(event: CoordRoomEvent): Promise<void> {
    await this.pub.publish(ROOM_EVENTS_CHANNEL, JSON.stringify(event));
  }

  subscribeRoomEvents(listener: (event: CoordRoomEvent) => void): () => void {
    void this.ensureSubscribed();
    this.emitter.on('room:event', listener);
    return () => {
      this.emitter.off('room:event', listener);
    };
  }

  async close(): Promise<void> {
    await Promise.all([this.sub.quit(), this.pub.quit()]);
  }
}
