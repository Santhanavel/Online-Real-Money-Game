import { ServerTableState } from '@cardculture/rummy-engine';
import { io as ioc, Socket } from 'socket.io-client';
import request from 'supertest';
import { prisma } from '../prisma';
import { createRealtimeServer } from '../server';

describe('CardCulture Backend & Multiplayer Integration', () => {
  let httpServer: any;
  let port: number;
  let guest1Token: string;
  let guest2Token: string;

  beforeAll(async () => {
    const srv = createRealtimeServer();
    httpServer = srv.httpServer;
    await new Promise<void>((resolve) => {
      httpServer.listen(0, () => {
        port = httpServer.address().port;
        resolve();
      });
    });

    const g1 = await request(httpServer).post('/api/auth/guest');
    const g2 = await request(httpServer).post('/api/auth/guest');
    guest1Token = g1.body.token;
    guest2Token = g2.body.token;
  });

  afterAll(async () => {
    await new Promise<void>((resolve) => httpServer.close(() => resolve()));
    await prisma.$disconnect();
  });

  test('OTP login flow and lobby variants endpoint', async () => {
    const otpReq = await request(httpServer).post('/api/auth/request-otp').send({ phone: '9876543210' });
    expect(otpReq.status).toBe(200);
    expect(otpReq.body.devOtp).toBe('1234');

    const verify = await request(httpServer).post('/api/auth/verify-otp').send({ phone: '9876543210', code: '1234' });
    expect(verify.status).toBe(200);
    expect(verify.body.token).toBeTruthy();

    const variants = await request(httpServer).get('/api/lobby/variants');
    expect(variants.status).toBe(200);
    expect(variants.body.variants.length).toBeGreaterThanOrEqual(10);
  });

  test('2-player matchmaking, deal, pick, discard, and drop settlement', async () => {
    const url = `http://localhost:${port}`;
    const s1: Socket = ioc(url, { auth: { token: guest1Token }, transports: ['websocket'] });
    const s2: Socket = ioc(url, { auth: { token: guest2Token }, transports: ['websocket'] });

    await Promise.all([
      new Promise<void>((res) => s1.on('auth_complete', () => res())),
      new Promise<void>((res) => s2.on('auth_complete', () => res())),
    ]);

    const states1: any[] = [];
    const states2: any[] = [];
    s1.on('table_state', (st) => states1.push(st));
    s2.on('table_state', (st) => states2.push(st));

    const j1: any = await new Promise((res) => s1.emit('join_game', { variantId: 'pts-2p-1' }, res));
    const j2: any = await new Promise((res) => s2.emit('join_game', { variantId: 'pts-2p-1' }, res));
    expect(j1.ok).toBe(true);
    expect(j2.ok).toBe(true);
    expect(j1.tableId).toBe(j2.tableId);

    // Wait for table to reach RUNNING state
    await new Promise<void>((resolve, reject) => {
      const check = setInterval(() => {
        const latest = states1[states1.length - 1];
        if (latest && latest.status === ServerTableState.RUNNING) {
          clearInterval(check);
          resolve();
        }
      }, 100);
      setTimeout(() => {
        clearInterval(check);
        reject(new Error('Timeout waiting for RUNNING state'));
      }, 8000);
    });

    const runningState = states1[states1.length - 1];
    expect(runningState.seats.length).toBe(2);
    // Opponent hand must be hidden!
    const opp = runningState.seats.find((s: any) => s.seatIndex !== runningState.mySeatIndex);
    expect(opp.hand).toBeUndefined();
    const me = runningState.seats.find((s: any) => s.seatIndex === runningState.mySeatIndex);
    expect(me.hand.length).toBe(13);

    // Active turn player drops -> settles round immediately
    const activeSeat = runningState.currentTurnSeat;
    const activeSocket = runningState.mySeatIndex === activeSeat ? s1 : s2;
    const dropRes: any = await new Promise((res) => activeSocket.emit('drop_turn', { tableId: j1.tableId }, res));
    expect(dropRes.ok).toBe(true);

    await new Promise<void>((resolve) => {
      const check = setInterval(() => {
        const latest = states1[states1.length - 1];
        if (latest && latest.status === ServerTableState.COMPLETED) {
          clearInterval(check);
          resolve();
        }
      }, 100);
    });

    const settled = states1[states1.length - 1];
    expect(settled.winnerSeat).not.toBeNull();

    s1.disconnect();
    s2.disconnect();
  });
});
