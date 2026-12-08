import http from 'node:http';
import crypto from 'node:crypto';
import { newDb } from 'pg-mem';
import WebSocket from 'ws';
import { createPgDatabaseHandle, runMigrations, type DatabaseHandle } from '../db/client';
import { createApp } from '../server';
import { MemoryCoordStore } from '../services/coordStore';
import { attachWebSocketServer } from '../ws/socketServer';

interface TestClient {
  userId: string;
  token: string;
  ws: WebSocket;
  messages: any[];
  latestState: any;
}

async function createTestDatabase(): Promise<DatabaseHandle> {
  const mem = newDb({ autoCreateForeignKeyIndices: true });
  const pg = mem.adapters.createPg();
  const pool = new pg.Pool();
  const db = createPgDatabaseHandle(pool, true);
  await runMigrations(db);
  return db;
}

async function httpJson(
  baseUrl: string,
  path: string,
  method: 'GET' | 'POST',
  body?: unknown,
  token?: string,
): Promise<{ status: number; data: any }> {
  const res = await fetch(`${baseUrl}${path}`, {
    method,
    headers: {
      'Content-Type': 'application/json',
      ...(token ? { Authorization: `Bearer ${token}` } : {}),
    },
    body: body !== undefined ? JSON.stringify(body) : undefined,
  });
  const data = await res.json();
  return { status: res.status, data };
}

function connectWsClient(
  wsUrl: string,
  userId: string,
  token: string,
): Promise<TestClient> {
  return new Promise((resolve, reject) => {
    const ws = new WebSocket(wsUrl, {
      headers: { Authorization: `Bearer ${token}` },
    });
    const client: TestClient = {
      userId,
      token,
      ws,
      messages: [],
      latestState: null,
    };
    ws.on('message', raw => {
      const msg = JSON.parse(raw.toString());
      client.messages.push(msg);
      if (msg.type === 'room:state') {
        client.latestState = msg.payload;
      }
      if (msg.type === 'connection:ack') {
        resolve(client);
      }
    });
    ws.on('error', reject);
  });
}

async function waitFor(
  predicate: () => boolean,
  timeoutMs = 5000,
): Promise<void> {
  const start = Date.now();
  while (!predicate()) {
    if (Date.now() - start > timeoutMs) {
      throw new Error('Timed out waiting for condition');
    }
    await new Promise(r => setTimeout(r, 20));
  }
}

async function authenticateUser(
  baseUrl: string,
  wsUrl: string,
  phone: string,
): Promise<TestClient> {
  await httpJson(baseUrl, '/auth/request-otp', 'POST', { phone });
  const verify = await httpJson(baseUrl, '/auth/verify-otp', 'POST', {
    phone,
    otp: '1234',
  });
  if (verify.status !== 200) {
    throw new Error(`Auth failed: ${JSON.stringify(verify.data)}`);
  }
  return connectWsClient(wsUrl, verify.data.user.id, verify.data.token);
}

describe('Online Multiplayer End-to-End Scenarios', () => {
  let db: DatabaseHandle;
  let coordStore: MemoryCoordStore;
  let server: http.Server;
  let wss: ReturnType<typeof attachWebSocketServer>;
  let roomManager: ReturnType<typeof createApp>['roomManager'];
  let baseUrl: string;
  let wsUrl: string;
  const openSockets: WebSocket[] = [];

  beforeEach(async () => {
    db = await createTestDatabase();
    coordStore = new MemoryCoordStore();
    const built = createApp({
      db,
      coordStore,
      workerId: 'worker-primary',
      timerConfig: {
        enableTimers: true,
        primaryTurnMs: 120,
        extraTurnMs: 120,
        scoreboardDelayMs: 80,
        botTurnDelayMs: 30,
      },
    });
    roomManager = built.roomManager;
    server = http.createServer(built.app);
    wss = attachWebSocketServer(server, roomManager);
    await new Promise<void>(resolve => {
      server.listen(0, '127.0.0.1', () => resolve());
    });
    const addr = server.address() as { port: number };
    baseUrl = `http://127.0.0.1:${addr.port}`;
    wsUrl = `ws://127.0.0.1:${addr.port}/ws`;
  });

  afterEach(async () => {
    for (const ws of openSockets) {
      if (ws.readyState === WebSocket.OPEN || ws.readyState === WebSocket.CONNECTING) {
        ws.close();
      }
    }
    openSockets.length = 0;
    roomManager.shutdown();
    wss.close();
    await new Promise<void>(resolve => server.close(() => resolve()));
    await db.close();
  });

  function track(c: TestClient): TestClient {
    openSockets.push(c.ws);
    return c;
  }

  test('1. Two human players complete a full Pool 61 match with accurate scoreboard', async () => {
    const p1 = track(await authenticateUser(baseUrl, wsUrl, '+919000000001'));
    const p2 = track(await authenticateUser(baseUrl, wsUrl, '+919000000002'));

    const join1 = await httpJson(
      baseUrl,
      '/tables/join',
      'POST',
      { mode: 'pool_61', maxPlayers: 2, entryFeePaise: 0 },
      p1.token,
    );
    expect(join1.status).toBe(200);
    const tableId = join1.data.state.config.tableId;

    const join2 = await httpJson(
      baseUrl,
      '/tables/join',
      'POST',
      { mode: 'pool_61', maxPlayers: 2, entryFeePaise: 0 },
      p2.token,
    );
    expect(join2.status).toBe(200);
    expect(join2.data.state.phase).toBe('in_progress');

    p1.ws.send(JSON.stringify({ type: 'room:subscribe', tableId }));
    p2.ws.send(JSON.stringify({ type: 'room:subscribe', tableId }));
    await waitFor(() => Boolean(p1.latestState && p2.latestState));

    // Play deals until one player reaches >= 61 and match completes
    let safety = 0;
    while (p1.latestState.phase !== 'completed' && safety < 20) {
      safety++;
      if (p1.latestState.phase !== 'in_progress') {
        await new Promise(r => setTimeout(r, 30));
        continue;
      }
      const activeId = p1.latestState.turn.activePlayerId;
      const actor = activeId === p1.userId ? p1 : p2;
      const state = actor.latestState;

      // Drop to finish deal cleanly
      actor.ws.send(
        JSON.stringify({
          type: 'game:action',
          tableId,
          actionId: crypto.randomUUID(),
          expectedVersion: state.version,
          action: { type: 'drop' },
        }),
      );
      await new Promise(r => setTimeout(r, 50));
    }

    await waitFor(() => p1.latestState.phase === 'completed', 4000);
    expect(p1.latestState.winnerId).toBeDefined();
    const winner = p1.latestState.players.find(
      (p: any) => p.id === p1.latestState.winnerId,
    );
    const loser = p1.latestState.players.find(
      (p: any) => p.id !== p1.latestState.winnerId,
    );
    expect(winner.status).not.toBe('eliminated');
    expect(loser.totalScore).toBeGreaterThanOrEqual(61);
  });

  test('2. Six human players join and complete a full match', async () => {
    const clients: TestClient[] = [];
    for (let i = 1; i <= 6; i++) {
      clients.push(
        track(await authenticateUser(baseUrl, wsUrl, `+91900000001${i}`)),
      );
    }

    let tableId = '';
    for (const c of clients) {
      const res = await httpJson(
        baseUrl,
        '/tables/join',
        'POST',
        { mode: 'pool_61', maxPlayers: 6, entryFeePaise: 0 },
        c.token,
      );
      expect(res.status).toBe(200);
      tableId = res.data.state.config.tableId;
    }

    for (const c of clients) {
      c.ws.send(JSON.stringify({ type: 'room:subscribe', tableId }));
    }
    await waitFor(() => clients.every(c => Boolean(c.latestState)));
    expect(clients[0].latestState.players).toHaveLength(6);

    let safety = 0;
    while (clients[0].latestState.phase !== 'completed' && safety < 80) {
      safety++;
      const curState = clients[0].latestState;
      if (curState.phase !== 'in_progress') {
        await new Promise(r => setTimeout(r, 25));
        continue;
      }
      const actor = clients.find(c => c.userId === curState.turn.activePlayerId)!;
      actor.ws.send(
        JSON.stringify({
          type: 'game:action',
          tableId,
          actionId: crypto.randomUUID(),
          expectedVersion: actor.latestState.version,
          action: { type: 'drop' },
        }),
      );
      await new Promise(r => setTimeout(r, 30));
    }

    await waitFor(() => clients[0].latestState.phase === 'completed', 5000);
    expect(clients[0].latestState.winnerId).toBeDefined();
  });

  test('3. Human player and server bots play together', async () => {
    const human = track(await authenticateUser(baseUrl, wsUrl, '+919000000021'));
    const join = await httpJson(
      baseUrl,
      '/tables/join',
      'POST',
      { mode: 'pool_101', maxPlayers: 2, entryFeePaise: 0 },
      human.token,
    );
    const tableId = join.data.state.config.tableId;
    human.ws.send(JSON.stringify({ type: 'room:subscribe', tableId }));

    const botsRes = await httpJson(
      baseUrl,
      `/tables/${tableId}/bots`,
      'POST',
      { count: 1 },
      human.token,
    );
    expect(botsRes.status).toBe(200);
    expect(botsRes.data.state.phase).toBe('in_progress');
    expect(botsRes.data.state.players).toHaveLength(2);

    await waitFor(() => human.latestState?.phase === 'in_progress');

    // If human goes first, draw & discard so bot takes its server-scheduled turn
    if (human.latestState.turn.activePlayerId === human.userId) {
      human.ws.send(
        JSON.stringify({
          type: 'game:action',
          tableId,
          actionId: crypto.randomUUID(),
          expectedVersion: human.latestState.version,
          action: { type: 'draw', source: 'closed' },
        }),
      );
      await waitFor(() => human.latestState.turn.phase === 'discard');
      const cardId = human.latestState.players.find(
        (p: any) => p.id === human.userId,
      ).hand[0].id;
      human.ws.send(
        JSON.stringify({
          type: 'game:action',
          tableId,
          actionId: crypto.randomUUID(),
          expectedVersion: human.latestState.version,
          action: { type: 'discard', cardId },
        }),
      );
    }

    // Bot should automatically draw, discard, and pass turn back to human
    await waitFor(
      () =>
        human.messages.some(m => m.type === 'card_discarded' && m.payload?.isBot === true),
      3000,
    );
    await waitFor(() => human.latestState.turn.activePlayerId === human.userId, 3000);
  });

  test('4. Player disconnects and reconnects receiving private hand and current version', async () => {
    const p1 = track(await authenticateUser(baseUrl, wsUrl, '+919000000031'));
    const p2 = track(await authenticateUser(baseUrl, wsUrl, '+919000000032'));

    const join1 = await httpJson(
      baseUrl,
      '/tables/join',
      'POST',
      { mode: 'pool_101', maxPlayers: 2, entryFeePaise: 0 },
      p1.token,
    );
    const tableId = join1.data.state.config.tableId;
    await httpJson(
      baseUrl,
      '/tables/join',
      'POST',
      { mode: 'pool_101', maxPlayers: 2, entryFeePaise: 0 },
      p2.token,
    );

    p1.ws.send(JSON.stringify({ type: 'room:subscribe', tableId }));
    await waitFor(() => Boolean(p1.latestState));
    const originalHandIds = p1.latestState.players
      .find((p: any) => p.id === p1.userId)
      .hand.map((c: any) => c.id);
    expect(originalHandIds).toHaveLength(13);

    p1.ws.close();
    await new Promise(r => setTimeout(r, 40));

    const p1Reconnected = track(await connectWsClient(wsUrl, p1.userId, p1.token));
    p1Reconnected.ws.send(JSON.stringify({ type: 'room:subscribe', tableId }));
    await waitFor(() => Boolean(p1Reconnected.latestState));

    const recoveredHand = p1Reconnected.latestState.players.find(
      (p: any) => p.id === p1.userId,
    ).hand;
    expect(recoveredHand.map((c: any) => c.id)).toEqual(originalHandIds);
    expect(
      p1Reconnected.latestState.players.find((p: any) => p.id === p2.userId).hand,
    ).toEqual([]);
  });

  test('5 & 6 & 7. Rejects invalid/forged actions, deduplicates actionId, and blocks hidden cards', async () => {
    const p1 = track(await authenticateUser(baseUrl, wsUrl, '+919000000041'));
    const p2 = track(await authenticateUser(baseUrl, wsUrl, '+919000000042'));
    const outsider = track(await authenticateUser(baseUrl, wsUrl, '+919000000043'));

    const join1 = await httpJson(
      baseUrl,
      '/tables/join',
      'POST',
      { mode: 'pool_101', maxPlayers: 2, entryFeePaise: 0 },
      p1.token,
    );
    const tableId = join1.data.state.config.tableId;
    await httpJson(
      baseUrl,
      '/tables/join',
      'POST',
      { mode: 'pool_101', maxPlayers: 2, entryFeePaise: 0 },
      p2.token,
    );

    // 7. Outsider cannot subscribe to table
    outsider.ws.send(JSON.stringify({ type: 'room:subscribe', tableId }));
    await waitFor(() => outsider.messages.some(m => m.type === 'error'));
    expect(outsider.messages.find(m => m.type === 'error').code).toBe('FORBIDDEN');

    p1.ws.send(JSON.stringify({ type: 'room:subscribe', tableId }));
    p2.ws.send(JSON.stringify({ type: 'room:subscribe', tableId }));
    await waitFor(() => Boolean(p1.latestState && p2.latestState));

    // 7b. Seated player sees empty hand for opponent & empty closedPile
    expect(p1.latestState.deck.closedPile).toEqual([]);
    expect(p1.latestState.players.find((p: any) => p.id === p2.userId).hand).toEqual([]);

    const active = p1.latestState.turn.activePlayerId === p1.userId ? p1 : p2;
    const inactive = active === p1 ? p2 : p1;

    // 5a. Inactive player cannot draw
    const badTurnActionId = crypto.randomUUID();
    inactive.ws.send(
      JSON.stringify({
        type: 'game:action',
        tableId,
        actionId: badTurnActionId,
        expectedVersion: inactive.latestState.version,
        action: { type: 'draw', source: 'closed' },
      }),
    );
    await waitFor(() =>
      inactive.messages.some(
        m => m.type === 'game:action_ack' && m.actionId === badTurnActionId,
      ),
    );
    const badAck = inactive.messages.find(m => m.actionId === badTurnActionId);
    expect(badAck.ok).toBe(false);

    // 6. Duplicate actionId is idempotent
    const drawActionId = crypto.randomUUID();
    const versionBefore = active.latestState.version;
    active.ws.send(
      JSON.stringify({
        type: 'game:action',
        tableId,
        actionId: drawActionId,
        expectedVersion: versionBefore,
        action: { type: 'draw', source: 'closed' },
      }),
    );
    await waitFor(() =>
      active.messages.some(
        m => m.type === 'game:action_ack' && m.actionId === drawActionId && m.ok,
      ),
    );
    active.ws.send(
      JSON.stringify({
        type: 'game:action',
        tableId,
        actionId: drawActionId,
        expectedVersion: versionBefore,
        action: { type: 'draw', source: 'closed' },
      }),
    );
    await waitFor(
      () =>
        active.messages.filter(
          m => m.type === 'game:action_ack' && m.actionId === drawActionId,
        ).length === 2,
    );
    const dupAck = active.messages.filter(m => m.actionId === drawActionId)[1];
    expect(dupAck.duplicate).toBe(true);
    expect(
      active.latestState.players.find((p: any) => p.id === active.userId).hand,
    ).toHaveLength(14);
  });

  test('8. Player timeout triggers extra time then auto-drop', async () => {
    const p1 = track(await authenticateUser(baseUrl, wsUrl, '+919000000051'));
    const p2 = track(await authenticateUser(baseUrl, wsUrl, '+919000000052'));

    const join1 = await httpJson(
      baseUrl,
      '/tables/join',
      'POST',
      { mode: 'pool_101', maxPlayers: 2, entryFeePaise: 0 },
      p1.token,
    );
    const tableId = join1.data.state.config.tableId;
    await httpJson(
      baseUrl,
      '/tables/join',
      'POST',
      { mode: 'pool_101', maxPlayers: 2, entryFeePaise: 0 },
      p2.token,
    );

    p1.ws.send(JSON.stringify({ type: 'room:subscribe', tableId }));
    await waitFor(() => Boolean(p1.latestState));

    // Do nothing: primary (120ms) -> extra (120ms) -> auto-drop -> deal concludes
    await waitFor(
      () => p1.messages.some(m => m.type === 'player_dropped'),
      2500,
    );
    expect(
      p1.messages.some(
        m => m.type === 'turn_started' && m.payload?.isExtraTime === true,
      ),
    ).toBe(true);
  });

  test('9. Room owner fails and a second worker recovers the room seamlessly', async () => {
    const p1 = track(await authenticateUser(baseUrl, wsUrl, '+919000000061'));
    const p2 = track(await authenticateUser(baseUrl, wsUrl, '+919000000062'));

    const join1 = await httpJson(
      baseUrl,
      '/tables/join',
      'POST',
      { mode: 'pool_101', maxPlayers: 2, entryFeePaise: 0 },
      p1.token,
    );
    const tableId = join1.data.state.config.tableId;
    await httpJson(
      baseUrl,
      '/tables/join',
      'POST',
      { mode: 'pool_101', maxPlayers: 2, entryFeePaise: 0 },
      p2.token,
    );

    // Simulate worker-primary crash and lease expiration
    roomManager.shutdown();
    const lease = await coordStore.getRoomLease(tableId);
    expect(lease).not.toBeNull();
    await coordStore.releaseRoomLease(tableId, 'worker-primary', lease!.fencingToken);

    const backup = createApp({
      db,
      coordStore,
      workerId: 'worker-backup',
      timerConfig: { enableTimers: true, primaryTurnMs: 5000, extraTurnMs: 5000 },
    });
    const recoveredIds = await backup.roomManager.recoverRoomsFromStore();
    expect(recoveredIds).toContain(tableId);

    const recoveredState = backup.roomManager.getSanitizedStateForPlayer(
      tableId,
      p1.userId,
    );
    expect(recoveredState.phase).toBe('in_progress');
    expect(recoveredState.players.find(p => p.id === p1.userId)?.hand).toHaveLength(13);
    backup.roomManager.shutdown();
  });

  test('10. Valid declaration opens a declare window; the opponent is scored on submitted groups', async () => {
    const p1 = track(await authenticateUser(baseUrl, wsUrl, '+919000000071'));
    const p2 = track(await authenticateUser(baseUrl, wsUrl, '+919000000072'));
    const join1 = await httpJson(baseUrl, '/tables/join', 'POST',
      { mode: 'pool_101', maxPlayers: 2, entryFeePaise: 0 }, p1.token);
    const tableId = join1.data.state.config.tableId;
    await httpJson(baseUrl, '/tables/join', 'POST',
      { mode: 'pool_101', maxPlayers: 2, entryFeePaise: 0 }, p2.token);
    p1.ws.send(JSON.stringify({ type: 'room:subscribe', tableId }));
    p2.ws.send(JSON.stringify({ type: 'room:subscribe', tableId }));
    await waitFor(() => Boolean(p1.latestState && p2.latestState));

    // Rig a known deal (wild joker K, not in either hand).
    let n = 0;
    const c = (suit: string, rank: string) => ({ id: `t${n++}`, suit, rank, deckIndex: 0, isPrintedJoker: false });
    const g = (...cards: any[]) => ({ id: `g${n++}`, cards });
    const d1 = [
      g(c('hearts', '2'), c('hearts', '3'), c('hearts', '4')),
      g(c('spades', '5'), c('spades', '6'), c('spades', '7')),
      g(c('hearts', '9'), c('spades', '9'), c('diamonds', '9')),
      g(c('diamonds', '2'), c('diamonds', '3'), c('diamonds', '4'), c('diamonds', '5')),
    ];
    const closing = c('clubs', 'A');
    const o1 = g(c('clubs', '2'), c('clubs', '3'), c('clubs', '4'));
    const o2 = g(c('hearts', '5'), c('hearts', '6'), c('hearts', '7'));
    const junk = g(c('spades', '9'), c('diamonds', 'J'), c('diamonds', 'Q'), c('clubs', '8'),
      c('spades', '2'), c('hearts', 'J'), c('clubs', 'Q'));
    const room = (roomManager as any).rooms.get(tableId);
    room.state.jokerConfig = { wildJokerRank: 'K' };
    const me = room.state.players.find((p: any) => p.id === p1.userId);
    const opp = room.state.players.find((p: any) => p.id === p2.userId);
    me.hand = [...d1.flatMap(x => x.cards), closing];
    opp.hand = [...o1.cards, ...o2.cards, ...junk.cards];
    room.state.turn.activePlayerId = p1.userId;
    room.state.turn.phase = 'discard';

    p1.ws.send(JSON.stringify({
      type: 'game:action', tableId, actionId: crypto.randomUUID(), expectedVersion: room.version,
      action: { type: 'declare', groups: d1, closingDiscardId: closing.id },
    }));
    await waitFor(() => p2.latestState?.phase === 'declaring');
    expect(p2.latestState.declaration.declarerId).toBe(p1.userId);
    expect(p2.latestState.declaration.deadlineAt).toBeGreaterThan(Date.now());

    // Stale version on purpose: submissions are not version-checked.
    p2.ws.send(JSON.stringify({
      type: 'game:action', tableId, actionId: crypto.randomUUID(), expectedVersion: 0,
      action: { type: 'submit_groups', groups: [o1, o2, junk] },
    }));
    await waitFor(() => p1.latestState?.phase === 'scoreboard' || p1.latestState?.phase === 'completed');
    const loser = p1.latestState.players.find((p: any) => p.id === p2.userId);
    // Pure + second sequence: only the 7 ungrouped cards count (9+10+10+8+2+10+10).
    expect(loser.dealScore).toBe(59);
    expect(loser.groups?.length).toBe(3);
  });
});
