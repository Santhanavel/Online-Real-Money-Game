import http from 'http';
import { Server } from 'socket.io';
import { createApp } from './app';
import { CONFIG } from './config';
import { TableManager } from './game/TableManager';
import { verifyToken } from './middleware/auth';

export function createRealtimeServer() {
  const app = createApp();
  const httpServer = http.createServer(app);
  const io = new Server(httpServer, {
    cors: { origin: '*' },
    path: '/socket.io',
  });

  const tableManager = new TableManager(io);

  io.use((socket, next) => {
    const token = socket.handshake.auth?.token as string | undefined;
    if (!token) return next(new Error('Authentication required'));
    try {
      const payload = verifyToken(token);
      socket.data.user = payload;
      next();
    } catch {
      next(new Error('Invalid token'));
    }
  });

  io.on('connection', (socket) => {
    const userId = socket.data.user.userId as string;
    tableManager.registerSocket(userId, socket);
    socket.emit('auth_complete', { userId });

    socket.on('join_game', async (payload: { variantId: string }, cb) => {
      try {
        const table = await tableManager.joinGame(socket, userId, payload.variantId);
        cb?.({ ok: true, tableId: table.id });
      } catch (err: any) {
        cb?.({ ok: false, error: err?.message ?? 'Join failed' });
      }
    });

    socket.on('add_bot', async (payload: { tableId: string }, cb) => {
      try {
        await tableManager.addPracticeBot(payload.tableId);
        cb?.({ ok: true });
      } catch (err: any) {
        cb?.({ ok: false, error: err?.message ?? 'Add bot failed' });
      }
    });

    socket.on('leave_table', async (payload: { tableId: string }, cb) => {
      try {
        await tableManager.leaveTable(socket, userId, payload.tableId);
        cb?.({ ok: true });
      } catch (err: any) {
        cb?.({ ok: false, error: err?.message ?? 'Leave failed' });
      }
    });

    socket.on('pick_card', async (payload: { tableId: string; source: 'open' | 'close' }, cb) => {
      try {
        await tableManager.pickCard(userId, payload.tableId, payload.source);
        cb?.({ ok: true });
      } catch (err: any) {
        cb?.({ ok: false, error: err?.message ?? 'Pick failed' });
      }
    });

    socket.on('discard_card', async (payload: { tableId: string; cardId: string }, cb) => {
      try {
        await tableManager.discardCard(userId, payload.tableId, payload.cardId);
        cb?.({ ok: true });
      } catch (err: any) {
        cb?.({ ok: false, error: err?.message ?? 'Discard failed' });
      }
    });

    socket.on('drop_turn', async (payload: { tableId: string }, cb) => {
      try {
        await tableManager.dropTurn(userId, payload.tableId);
        cb?.({ ok: true });
      } catch (err: any) {
        cb?.({ ok: false, error: err?.message ?? 'Drop failed' });
      }
    });

    socket.on('finish_hand', async (payload: { tableId: string; cardId: string; groups: any[] }, cb) => {
      try {
        const res = await tableManager.finishHand(userId, payload.tableId, payload.cardId, payload.groups);
        cb?.({ ok: true, ...res });
      } catch (err: any) {
        cb?.({ ok: false, error: err?.message ?? 'Finish failed' });
      }
    });

    socket.on('declare_hand', async (payload: { tableId: string; groups: any[] }, cb) => {
      try {
        await tableManager.declareHand(userId, payload.tableId, payload.groups);
        cb?.({ ok: true });
      } catch (err: any) {
        cb?.({ ok: false, error: err?.message ?? 'Declare failed' });
      }
    });

    socket.on('disconnect', () => {
      tableManager.handleDisconnect(userId);
    });
  });

  return { app, httpServer, io, tableManager };
}

if (require.main === module) {
  const { httpServer } = createRealtimeServer();
  httpServer.listen(CONFIG.PORT, () => {
    console.log(`CardCulture backend listening on port ${CONFIG.PORT}`);
  });
}
