import type { Server as HttpServer } from 'node:http';
import { parseClientWsMessage } from '@royaldeck/validation';
import { WebSocketServer, type WebSocket } from 'ws';
import { env } from '../config/env';
import { logger } from '../config/logger';
import { verifyAuthToken } from '../middleware/auth';
import type { GameRoomManager } from '../services/gameRoomManager';
import type { UserHub } from '../services/userHub';

export interface AuthenticatedSocket extends WebSocket {
  userId?: string;
  tableId?: string;
  isAlive?: boolean;
}

export function attachWebSocketServer(
  server: HttpServer,
  roomManager?: GameRoomManager,
  userHub?: UserHub,
): WebSocketServer {
  const wss = new WebSocketServer({
    server,
    path: env.wsPath,
  });

  const unsubscribeCoord = roomManager
    ? roomManager.getCoordStore().subscribeRoomEvents(event => {
        for (const client of wss.clients) {
          const sock = client as AuthenticatedSocket;
          if (sock.readyState !== 1 || sock.tableId !== event.tableId || !sock.userId) {
            continue;
          }
          try {
            sock.send(JSON.stringify(event));
            const sanitized = roomManager.getSanitizedStateForPlayer(
              event.tableId,
              sock.userId,
            );
            sock.send(
              JSON.stringify({
                type: 'room:state',
                tableId: event.tableId,
                version: sanitized.version,
                payload: sanitized,
              }),
            );
          } catch (err) {
            logger.warn({ err, tableId: event.tableId }, 'Failed to push WS room update');
          }
        }
      })
    : () => undefined;

  const heartbeatInterval = setInterval(() => {
    for (const client of wss.clients) {
      const sock = client as AuthenticatedSocket;
      if (sock.isAlive === false) {
        sock.terminate();
        continue;
      }
      sock.isAlive = false;
      sock.ping();
    }
  }, 30_000);
  heartbeatInterval.unref();

  wss.on('close', () => {
    clearInterval(heartbeatInterval);
    unsubscribeCoord();
  });

  wss.on('connection', (socket: AuthenticatedSocket, req) => {
    try {
      const authHeader = req.headers.authorization;
      const bearerToken =
        authHeader && authHeader.startsWith('Bearer ')
          ? authHeader.slice('Bearer '.length).trim()
          : null;
      const url = new URL(req.url ?? '', `http://localhost:${env.port}`);
      const token = bearerToken ?? url.searchParams.get('token');
      if (!token) {
        socket.close(4001, 'Authentication token required');
        return;
      }

      const auth = verifyAuthToken(token);
      socket.userId = auth.userId;
      socket.isAlive = true;
      // One live session per player: a new connection replaces the old one.
      userHub?.register(auth.userId, socket);

      socket.on('pong', () => {
        socket.isAlive = true;
      });

      socket.send(
        JSON.stringify({
          type: 'connection:ack',
          payload: { userId: auth.userId, status: 'authenticated', serverTime: Date.now() },
        }),
      );

      socket.on('message', async raw => {
        try {
          const parsedJson = JSON.parse(raw.toString()) as unknown;
          const msg = parseClientWsMessage(parsedJson);

          if (msg.type === 'ping') {
            socket.send(
              JSON.stringify({
                type: 'pong',
                ts: msg.ts,
                serverTime: Date.now(),
              }),
            );
            return;
          }

          if (!roomManager) {
            return;
          }

          if (msg.type === 'room:subscribe') {
            if (!roomManager.isUserInRoom(msg.tableId, auth.userId)) {
              socket.send(
                JSON.stringify({
                  type: 'error',
                  code: 'FORBIDDEN',
                  message: 'You are not seated at this table',
                }),
              );
              return;
            }
            socket.tableId = msg.tableId;
            roomManager.setConnectionState(msg.tableId, auth.userId, true);
            const state = roomManager.getSanitizedStateForPlayer(
              msg.tableId,
              auth.userId,
            );
            socket.send(
              JSON.stringify({
                type: 'room:state',
                tableId: msg.tableId,
                version: state.version,
                payload: state,
              }),
            );
            return;
          }

          if (msg.type === 'room:unsubscribe') {
            if (socket.tableId === msg.tableId) {
              socket.tableId = undefined;
            }
            return;
          }

          if (msg.type === 'game:action') {
            try {
              const { ack } = await roomManager.processClientAction(
                msg.tableId,
                auth.userId,
                {
                  actionId: msg.actionId,
                  expectedVersion: msg.expectedVersion,
                  action: msg.action,
                },
              );
              socket.send(JSON.stringify(ack));
            } catch (err) {
              const message = err instanceof Error ? err.message : 'Action rejected';
              socket.send(
                JSON.stringify({
                  type: 'game:action_ack',
                  tableId: msg.tableId,
                  actionId: msg.actionId,
                  ok: false,
                  error: {
                    code: 'ACTION_REJECTED',
                    message,
                  },
                }),
              );
            }
          }
        } catch (err) {
          logger.warn({ err }, 'Invalid WS message');
          socket.send(
            JSON.stringify({
              type: 'error',
              code: 'INVALID_MESSAGE',
              message: 'Invalid WebSocket message format',
            }),
          );
        }
      });

      socket.on('close', () => {
        if (socket.userId) userHub?.unregister(socket.userId, socket);
        // A replaced session must not mark the player disconnected.
        if (socket.userId && userHub?.isOnline(socket.userId)) return;
        if (socket.tableId && socket.userId && roomManager) {
          roomManager.setConnectionState(socket.tableId, socket.userId, false);
        }
      });
    } catch {
      socket.close(4001, 'Invalid token');
    }
  });

  return wss;
}
