import http from 'node:http';
import { newDb } from 'pg-mem';
import WebSocket from 'ws';
import { createPgDatabaseHandle, runMigrations, type DatabaseHandle } from '../db/client';
import { createApp } from '../server';
import { MemoryCoordStore } from '../services/coordStore';
import { attachWebSocketServer } from '../ws/socketServer';

interface Client {
  userId: string;
  token: string;
  ws: WebSocket;
  messages: any[];
}

async function createTestDatabase(): Promise<DatabaseHandle> {
  const mem = newDb({ autoCreateForeignKeyIndices: true });
  const pg = mem.adapters.createPg();
  const db = createPgDatabaseHandle(new pg.Pool(), true);
  await runMigrations(db);
  return db;
}

async function api(
  baseUrl: string,
  path: string,
  method: 'GET' | 'POST' | 'DELETE',
  token?: string,
  body?: unknown,
): Promise<{ status: number; data: any }> {
  const res = await fetch(`${baseUrl}${path}`, {
    method,
    headers: {
      'Content-Type': 'application/json',
      ...(token ? { Authorization: `Bearer ${token}` } : {}),
    },
    body: body !== undefined ? JSON.stringify(body) : undefined,
  });
  return { status: res.status, data: await res.json() };
}

async function waitFor(predicate: () => boolean, timeoutMs = 4000) {
  const start = Date.now();
  while (!predicate()) {
    if (Date.now() - start > timeoutMs) throw new Error('Timed out waiting');
    await new Promise(r => setTimeout(r, 15));
  }
}

function openSocket(wsUrl: string, token: string, messages: any[]): Promise<WebSocket> {
  return new Promise((resolve, reject) => {
    const ws = new WebSocket(wsUrl, { headers: { Authorization: `Bearer ${token}` } });
    ws.on('message', raw => {
      const msg = JSON.parse(raw.toString());
      messages.push(msg);
      if (msg.type === 'connection:ack') resolve(ws);
    });
    ws.on('error', reject);
  });
}

describe('Friends, invitations & matchmaking', () => {
  let db: DatabaseHandle;
  let server: http.Server;
  let wss: ReturnType<typeof attachWebSocketServer>;
  let built: ReturnType<typeof createApp>;
  let baseUrl: string;
  let wsUrl: string;
  const sockets: WebSocket[] = [];

  async function login(phone: string, connect = true): Promise<Client> {
    await api(baseUrl, '/auth/request-otp', 'POST', undefined, { phone });
    const v = await api(baseUrl, '/auth/verify-otp', 'POST', undefined, { phone, otp: '1234' });
    if (v.status !== 200) throw new Error(JSON.stringify(v.data));
    const messages: any[] = [];
    const client: Client = { userId: v.data.user.id, token: v.data.token, ws: null as any, messages };
    if (connect) {
      client.ws = await openSocket(wsUrl, v.data.token, messages);
      sockets.push(client.ws);
    }
    return client;
  }

  async function befriend(a: Client, b: Client) {
    const r = await api(baseUrl, '/social/friend-requests', 'POST', a.token, { toUserId: b.userId });
    expect(r.status).toBe(201);
    const acc = await api(baseUrl, `/social/friend-requests/${r.data.requestId}/accept`, 'POST', b.token);
    expect(acc.status).toBe(200);
  }

  beforeEach(async () => {
    db = await createTestDatabase();
    built = createApp({
      db,
      coordStore: new MemoryCoordStore(),
      workerId: 'worker-social',
      timerConfig: { enableTimers: false },
      inviteTtlMs: 60_000,
      matchmakingPartialAfterMs: 60_000,
      matchmakingSweepMs: 50,
    });
    server = http.createServer(built.app);
    wss = attachWebSocketServer(server, built.roomManager, built.userHub);
    await new Promise<void>(r => server.listen(0, '127.0.0.1', () => r()));
    const port = (server.address() as { port: number }).port;
    baseUrl = `http://127.0.0.1:${port}`;
    wsUrl = `ws://127.0.0.1:${port}/ws`;
  });

  afterEach(async () => {
    sockets.forEach(s => s.readyState <= 1 && s.close());
    sockets.length = 0;
    built.invitations.shutdown();
    built.matchmaking.shutdown();
    built.roomManager.shutdown();
    wss.close();
    await new Promise<void>(r => server.close(() => r()));
    await db.close();
  });

  test('Player ID, username and search (no phone numbers exposed, self excluded)', async () => {
    const a = await login('+919100000001');
    const b = await login('+919100000002');
    const meB = await api(baseUrl, '/social/me', 'GET', b.token);
    expect(meB.data.playerId).toMatch(/^RL\d{8}$/);
    const rename = await api(baseUrl, '/social/me', 'POST', b.token, { username: 'arun_k' });
    expect(rename.data.username).toBe('arun_k');
    const taken = await api(baseUrl, '/social/me', 'POST', a.token, { username: 'arun_k' });
    expect(taken.status).toBe(409);

    const byName = await api(baseUrl, '/social/search?q=aru', 'GET', a.token);
    expect(byName.data.results.map((r: any) => r.userId)).toEqual([b.userId]);
    const byId = await api(baseUrl, `/social/search?q=${meB.data.playerId}`, 'GET', a.token);
    expect(byId.data.results[0].userId).toBe(b.userId);
    const byPhone = await api(baseUrl, '/social/search?q=9100000002', 'GET', a.token);
    expect(byPhone.data.results[0].userId).toBe(b.userId);
    expect(JSON.stringify(byPhone.data)).not.toContain('9100000002');
    const self = await api(baseUrl, '/social/search?q=9100000001', 'GET', a.token);
    expect(self.data.results).toEqual([]);
  });

  test('Friend requests: self/duplicate rules, accept, reject, cancel, mutual, remove', async () => {
    const a = await login('+919100000011');
    const b = await login('+919100000012');
    const c = await login('+919100000013');

    expect((await api(baseUrl, '/social/friend-requests', 'POST', a.token, { toUserId: a.userId })).status).toBe(400);
    const r1 = await api(baseUrl, '/social/friend-requests', 'POST', a.token, { toUserId: b.userId });
    expect(r1.status).toBe(201);
    await waitFor(() => b.messages.some(m => m.type === 'friend:request'));
    expect((await api(baseUrl, '/social/friend-requests', 'POST', a.token, { toUserId: b.userId })).status).toBe(409);

    const lists = await api(baseUrl, '/social/friend-requests', 'GET', b.token);
    expect(lists.data.incoming).toHaveLength(1);
    // Only the receiver can accept.
    expect((await api(baseUrl, `/social/friend-requests/${r1.data.requestId}/accept`, 'POST', a.token)).status).toBe(403);
    expect((await api(baseUrl, `/social/friend-requests/${r1.data.requestId}/accept`, 'POST', b.token)).status).toBe(200);
    await waitFor(() => a.messages.some(m => m.type === 'friend:accepted'));
    const fa = await api(baseUrl, '/social/friends', 'GET', a.token);
    expect(fa.data.friends.map((f: any) => f.userId)).toEqual([b.userId]);
    expect(fa.data.friends[0].status).toBe('online');

    // Reject and cancel
    const r2 = await api(baseUrl, '/social/friend-requests', 'POST', c.token, { toUserId: a.userId });
    expect((await api(baseUrl, `/social/friend-requests/${r2.data.requestId}/reject`, 'POST', a.token)).data.status).toBe('rejected');
    const r3 = await api(baseUrl, '/social/friend-requests', 'POST', c.token, { toUserId: b.userId });
    expect((await api(baseUrl, `/social/friend-requests/${r3.data.requestId}/cancel`, 'POST', c.token)).data.status).toBe('cancelled');

    // Mutual: c asks b, b adds c back -> accepted
    await api(baseUrl, '/social/friend-requests', 'POST', c.token, { toUserId: b.userId });
    const mutual = await api(baseUrl, '/social/friend-requests', 'POST', b.token, { toUserId: c.userId });
    expect(mutual.data.status).toBe('accepted');

    await api(baseUrl, `/social/friends/${b.userId}`, 'DELETE', a.token);
    expect((await api(baseUrl, '/social/friends', 'GET', a.token)).data.friends).toEqual([]);
  });

  test('Blocking removes the friendship, blocks requests and hides from search', async () => {
    const a = await login('+919100000021');
    const b = await login('+919100000022');
    await befriend(a, b);
    await api(baseUrl, '/social/blocks', 'POST', a.token, { userId: b.userId });
    expect((await api(baseUrl, '/social/friends', 'GET', b.token)).data.friends).toEqual([]);
    expect((await api(baseUrl, '/social/friend-requests', 'POST', b.token, { toUserId: a.userId })).status).toBe(403);
    expect((await api(baseUrl, '/social/search?q=9100000021', 'GET', b.token)).data.results).toEqual([]);
    await api(baseUrl, `/social/blocks/${b.userId}`, 'DELETE', a.token);
    expect((await api(baseUrl, '/social/friend-requests', 'POST', b.token, { toUserId: a.userId })).status).toBe(201);
  });

  test('Presence: offline friends; in lobby after creating a friend table', async () => {
    const a = await login('+919100000031');
    const b = await login('+919100000032');
    await befriend(a, b);
    const t = await api(baseUrl, '/social/tables', 'POST', a.token, { mode: 'pool_101', maxPlayers: 6, entryFeePaise: 0 });
    expect(t.status).toBe(201);
    const fb = await api(baseUrl, '/social/friends', 'GET', b.token);
    expect(fb.data.friends[0].status).toBe('in_lobby');
    b.ws.close();
    await waitFor(() => !built.userHub.isOnline(b.userId));
    const fa = await api(baseUrl, '/social/friends', 'GET', a.token);
    expect(fa.data.friends[0].status).toBe('offline');
  });

  test('Invitations: capacity, eligibility, accept / reject tracking for the host', async () => {
    const host = await login('+919100000041');
    const f1 = await login('+919100000042');
    const f2 = await login('+919100000043');
    const offline = await login('+919100000044');
    await befriend(host, f1);
    await befriend(host, f2);
    await befriend(host, offline);
    offline.ws.close();
    await waitFor(() => !built.userHub.isOnline(offline.userId));

    const t = await api(baseUrl, '/social/tables', 'POST', host.token, { mode: 'pool_61', maxPlayers: 6, entryFeePaise: 0 });
    const tableId = t.data.state.config.tableId;

    const inv = await api(baseUrl, `/social/tables/${tableId}/invitations`, 'POST', host.token, {
      friendIds: [f1.userId, f2.userId, offline.userId],
    });
    expect(inv.status).toBe(200);
    const byId = Object.fromEntries(inv.data.results.map((r: any) => [r.friendId, r]));
    expect(byId[f1.userId].ok).toBe(true);
    expect(byId[offline.userId].ok).toBe(false);
    await waitFor(() => f1.messages.some(m => m.type === 'invite:received'));

    // Re-inviting a pending friend is refused
    const again = await api(baseUrl, `/social/tables/${tableId}/invitations`, 'POST', host.token, { friendIds: [f1.userId] });
    expect(again.data.results[0].ok).toBe(false);

    const incoming = await api(baseUrl, '/social/invitations', 'GET', f1.token);
    const f1Inv = incoming.data.invitations[0];
    expect(f1Inv.host.userId).toBe(host.userId);
    expect(f1Inv.table.mode).toBe('pool_61');

    const acc = await api(baseUrl, `/social/invitations/${f1Inv.invitationId}/accept`, 'POST', f1.token);
    expect(acc.status).toBe(200);
    const f2Inv = (await api(baseUrl, '/social/invitations', 'GET', f2.token)).data.invitations[0];
    expect((await api(baseUrl, `/social/invitations/${f2Inv.invitationId}/reject`, 'POST', f2.token)).status).toBe(200);
    // Closed invitation cannot be used again
    expect((await api(baseUrl, `/social/invitations/${f2Inv.invitationId}/accept`, 'POST', f2.token)).status).toBe(410);

    await waitFor(() =>
      host.messages.some(m => m.type === 'invite:status' && m.payload.status === 'rejected'),
    );
    const summary = await api(baseUrl, `/social/tables/${tableId}/invitations`, 'GET', host.token);
    expect(summary.data.totals).toMatchObject({ invited: 2, accepted: 1, rejected: 1, pending: 0 });
    expect(summary.data.seats).toMatchObject({ capacity: 6, occupied: 2, available: 4 });
  });

  test('Cannot invite more friends than free seats (2-seat table: 1)', async () => {
    const host = await login('+919100000051');
    const f1 = await login('+919100000052');
    const f2 = await login('+919100000053');
    await befriend(host, f1);
    await befriend(host, f2);
    const t = await api(baseUrl, '/social/tables', 'POST', host.token, { mode: 'pool_101', maxPlayers: 2, entryFeePaise: 0 });
    const tableId = t.data.state.config.tableId;
    const tooMany = await api(baseUrl, `/social/tables/${tableId}/invitations`, 'POST', host.token, {
      friendIds: [f1.userId, f2.userId],
    });
    expect(tooMany.status).toBe(409);
    const one = await api(baseUrl, `/social/tables/${tableId}/invitations`, 'POST', host.token, { friendIds: [f1.userId] });
    expect(one.data.results[0].ok).toBe(true);
    const none = await api(baseUrl, `/social/tables/${tableId}/invitations`, 'POST', host.token, { friendIds: [f2.userId] });
    expect(none.status).toBe(409);
  });

  test('Table full by room code revokes pending invitations', async () => {
    const host = await login('+919100000061');
    const invited = await login('+919100000062');
    const coder = await login('+919100000063');
    await befriend(host, invited);
    await befriend(host, coder);
    const t = await api(baseUrl, '/social/tables', 'POST', host.token, { mode: 'pool_101', maxPlayers: 2, entryFeePaise: 0 });
    const tableId = t.data.state.config.tableId;
    const code = t.data.state.config.inviteCode;
    await api(baseUrl, `/social/tables/${tableId}/invitations`, 'POST', host.token, { friendIds: [invited.userId] });
    const inv = (await api(baseUrl, '/social/invitations', 'GET', invited.token)).data.invitations[0];

    const join = await api(baseUrl, '/tables/private', 'POST', coder.token, { action: 'join', inviteCode: code });
    expect(join.status).toBe(200);
    await waitFor(() => invited.messages.some(m => m.type === 'invite:closed'));
    const late = await api(baseUrl, `/social/invitations/${inv.invitationId}/accept`, 'POST', invited.token);
    expect(late.status).toBe(410);
  });

  test('Room code on a friend table: strangers refused', async () => {
    const host = await login('+919100000071');
    const stranger = await login('+919100000072');
    const t = await api(baseUrl, '/social/tables', 'POST', host.token, { mode: 'pool_101', maxPlayers: 6, entryFeePaise: 0 });
    const r = await api(baseUrl, '/tables/private', 'POST', stranger.token, { action: 'join', inviteCode: t.data.state.config.inviteCode });
    expect(r.status).toBe(403);
  });

  test('Simultaneous acceptances never exceed capacity; link tokens are per player', async () => {
    const host = await login('+919100000081');
    const friends: Client[] = [];
    for (let i = 0; i < 5; i++) {
      const f = await login(`+91910000009${i}`);
      await befriend(host, f);
      friends.push(f);
    }
    const t = await api(baseUrl, '/social/tables', 'POST', host.token, { mode: 'pool_201', maxPlayers: 6, entryFeePaise: 0 });
    const tableId = t.data.state.config.tableId;
    await api(baseUrl, `/social/tables/${tableId}/invitations`, 'POST', host.token, { friendIds: friends.map(f => f.userId) });
    const tokens = await Promise.all(
      friends.map(async f => (await api(baseUrl, '/social/invitations', 'GET', f.token)).data.invitations[0].linkToken),
    );
    // Someone else's link does not work
    expect((await api(baseUrl, `/social/invite-links/${tokens[0]}/accept`, 'POST', friends[1].token)).status).toBe(403);
    const results = await Promise.all(
      friends.map((f, i) => api(baseUrl, `/social/invite-links/${tokens[i]}/accept`, 'POST', f.token)),
    );
    expect(results.every(r => r.status === 200)).toBe(true);
    const room = built.roomManager.findRoom(tableId)!;
    expect(room.state.players).toHaveLength(6);
    expect(new Set(room.state.players.map(p => p.id)).size).toBe(6);
    expect(room.state.phase).not.toBe('waiting_room'); // full table starts
  });

  test('Invitations expire after the timeout (not treated as rejection)', async () => {
    await new Promise<void>(r => server.close(() => r()));
    built.invitations.shutdown();
    built.matchmaking.shutdown();
    built = createApp({
      db,
      coordStore: new MemoryCoordStore(),
      timerConfig: { enableTimers: false },
      inviteTtlMs: 250,
      matchmakingSweepMs: 50,
    });
    wss.close();
    server = http.createServer(built.app);
    wss = attachWebSocketServer(server, built.roomManager, built.userHub);
    await new Promise<void>(r => server.listen(0, '127.0.0.1', () => r()));
    const port = (server.address() as { port: number }).port;
    baseUrl = `http://127.0.0.1:${port}`;
    wsUrl = `ws://127.0.0.1:${port}/ws`;

    const host = await login('+919100000101');
    const f = await login('+919100000102');
    await befriend(host, f);
    const t = await api(baseUrl, '/social/tables', 'POST', host.token, { mode: 'pool_101', maxPlayers: 2, entryFeePaise: 0 });
    const tableId = t.data.state.config.tableId;
    await api(baseUrl, `/social/tables/${tableId}/invitations`, 'POST', host.token, { friendIds: [f.userId] });
    await waitFor(() => host.messages.some(m => m.type === 'invite:status' && m.payload.status === 'expired'));
    const summary = await api(baseUrl, `/social/tables/${tableId}/invitations`, 'GET', host.token);
    expect(summary.data.totals).toMatchObject({ expired: 1, rejected: 0 });
    // The seat is free again: the host can invite once more
    const re = await api(baseUrl, `/social/tables/${tableId}/invitations`, 'POST', host.token, { friendIds: [f.userId] });
    expect(re.data.results[0].ok).toBe(true);
  });

  test('Auto matchmaking: same config matched, different pool not, cancel, one match at a time', async () => {
    const p1 = await login('+919100000111');
    const p2 = await login('+919100000112');
    const p3 = await login('+919100000113');
    const cfg = { mode: 'pool_101', maxPlayers: 2, entryFeePaise: 0 };
    const q1 = await api(baseUrl, '/matchmaking/queue', 'POST', p1.token, cfg);
    expect(q1.data.queued).toBe(true);
    // Different pool is a different queue
    await api(baseUrl, '/matchmaking/queue', 'POST', p3.token, { ...cfg, mode: 'pool_241' });
    await api(baseUrl, '/matchmaking/queue', 'POST', p2.token, cfg);
    await waitFor(() => p1.messages.some(m => m.type === 'match:found') && p2.messages.some(m => m.type === 'match:found'));
    const t1 = p1.messages.find(m => m.type === 'match:found').payload.tableId;
    const t2 = p2.messages.find(m => m.type === 'match:found').payload.tableId;
    expect(t1).toBe(t2);
    expect(p3.messages.some(m => m.type === 'match:found')).toBe(false);
    const room = built.roomManager.findRoom(t1)!;
    expect(room.state.config.isFriendTable).toBeFalsy();

    // p1 is in a match now: cannot queue again
    expect((await api(baseUrl, '/matchmaking/queue', 'POST', p1.token, cfg)).status).toBe(409);
    const active = await api(baseUrl, '/me/active-table', 'GET', p1.token);
    expect(active.data.active.tableId).toBe(t1);

    expect((await api(baseUrl, '/matchmaking/queue', 'DELETE', p3.token)).data.cancelled).toBe(true);
    expect((await api(baseUrl, '/matchmaking/queue', 'GET', p3.token)).data.queued).toBe(false);
  });

  test('One live session per player: a new connection replaces the old one', async () => {
    const a = await login('+919100000121');
    const second: any[] = [];
    const ws2 = await openSocket(wsUrl, a.token, second);
    sockets.push(ws2);
    await waitFor(() => a.messages.some(m => m.type === 'session:replaced'));
    expect(built.userHub.isOnline(a.userId)).toBe(true);
  });
});
