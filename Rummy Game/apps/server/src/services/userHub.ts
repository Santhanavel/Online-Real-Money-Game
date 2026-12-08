import { EventEmitter } from 'node:events';

/** Minimal socket shape the hub needs (ws WebSocket satisfies it). */
export interface HubSocket {
  readyState: number;
  send(data: string): void;
  close(code?: number, reason?: string): void;
}

/**
 * Per-user connection registry: who is connected, user-addressed pushes,
 * and one live session per player (a newer connection replaces the older).
 */
export class UserHub {
  private readonly sockets = new Map<string, HubSocket>();
  private readonly emitter = new EventEmitter();

  constructor() {
    this.emitter.setMaxListeners(50);
  }

  /** Register a socket. Returns the replaced socket, if any (already closed). */
  register(userId: string, socket: HubSocket): HubSocket | null {
    const previous = this.sockets.get(userId) ?? null;
    this.sockets.set(userId, socket);
    if (previous && previous !== socket) {
      try {
        previous.send(
          JSON.stringify({
            type: 'session:replaced',
            payload: { reason: 'Signed in on another device or connection.' },
          }),
        );
        previous.close(4002, 'Session replaced');
      } catch {
        // ignore
      }
    }
    if (!previous) this.emitter.emit('presence', userId, true);
    return previous && previous !== socket ? previous : null;
  }

  unregister(userId: string, socket: HubSocket): void {
    if (this.sockets.get(userId) !== socket) return; // replaced already
    this.sockets.delete(userId);
    this.emitter.emit('presence', userId, false);
  }

  isOnline(userId: string): boolean {
    const s = this.sockets.get(userId);
    return Boolean(s && s.readyState === 1);
  }

  sendToUser(userId: string, message: unknown): boolean {
    const s = this.sockets.get(userId);
    if (!s || s.readyState !== 1) return false;
    try {
      s.send(JSON.stringify(message));
      return true;
    } catch {
      return false;
    }
  }

  /** Fires when a user goes online (first socket) or offline (last socket). */
  onPresence(listener: (userId: string, online: boolean) => void): () => void {
    this.emitter.on('presence', listener);
    return () => this.emitter.off('presence', listener);
  }
}
