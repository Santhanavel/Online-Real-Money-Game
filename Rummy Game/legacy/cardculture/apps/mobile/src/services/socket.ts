import { io, Socket } from 'socket.io-client';
import { setAlertMessage, setTableState, store } from '../store/store';
import { API_BASE_URL } from './api';

class RealtimeClient {
  private socket: Socket | null = null;

  connect(token: string): Socket {
    if (this.socket?.connected) return this.socket;
    this.socket = io(API_BASE_URL, {
      auth: { token },
      path: '/socket.io',
      transports: ['websocket'],
      reconnection: true,
      reconnectionAttempts: Infinity,
      reconnectionDelay: 1000,
    });

    this.socket.off('table_state');
    this.socket.on('table_state', (next) => {
      store.dispatch(setTableState(next));
    });

    this.socket.off('table_alert');
    this.socket.on('table_alert', (msg: { message?: string }) => {
      if (msg?.message) store.dispatch(setAlertMessage(msg.message));
    });

    return this.socket;
  }

  getSocket(): Socket | null {
    return this.socket;
  }

  disconnect() {
    this.socket?.disconnect();
    this.socket = null;
  }

  emitAck<T = any>(event: string, payload: any): Promise<T> {
    return new Promise((resolve, reject) => {
      if (!this.socket) return reject(new Error('Socket not connected'));
      this.socket.emit(event, payload, (res: any) => {
        if (res?.ok === false) reject(new Error(res.error ?? 'Action failed'));
        else resolve(res as T);
      });
    });
  }
}

export const realtime = new RealtimeClient();
