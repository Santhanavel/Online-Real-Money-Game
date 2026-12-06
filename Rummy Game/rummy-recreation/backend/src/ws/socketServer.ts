import type { Server as HttpServer } from 'node:http';
import { WebSocketServer, type WebSocket } from 'ws';
import { env } from '../config/env';
import { logger } from '../config/logger';
import { verifyAuthToken } from '../middleware/auth';
import type { GameRoomManager } from '../services/gameRoomManager';

export interface AuthenticatedSocket extends WebSocket {
  userId?: string;
  tableId?: string;
}

export function attachWebSocketServer(
  server: HttpServer,
  roomManager?: GameRoomManager,
): WebSocketServer {
  const wss = new WebSocketServer({
    server,
    path: env.wsPath,
  });

  wss.on('connection', (socket: AuthenticatedSocket, req) => {
    try {
      const url = new URL(req.url ?? '', `http://localhost:${env.port}`);
      const token = url.searchParams.get('token');
      if (!token) {
        socket.close(4001, 'Authentication token required');
        return;
      }

      const auth = verifyAuthToken(token);
      socket.userId = auth.userId;

      socket.send(
        JSON.stringify({
          type: 'connection:ack',
          payload: { userId: auth.userId, status: 'authenticated' },
        }),
      );

      socket.on('message', raw => {
        try {
          const msg = JSON.parse(raw.toString()) as {
            type: string;
            tableId?: string;
          };
          if (msg.type === 'room:subscribe' && msg.tableId && roomManager) {
            socket.tableId = msg.tableId;
            roomManager.setConnectionState(msg.tableId, auth.userId, true);
            const state = roomManager.getSanitizedStateForPlayer(
              msg.tableId,
              auth.userId,
            );
            socket.send(JSON.stringify({ type: 'room:state', payload: state }));
          }
        } catch (err) {
          logger.warn({ err }, 'Invalid WS message');
        }
      });

      socket.on('close', () => {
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
