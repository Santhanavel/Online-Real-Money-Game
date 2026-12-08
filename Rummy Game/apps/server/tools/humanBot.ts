/**
 * Human-like test player for RummyLife multiplayer.
 *
 * It logs in like a phone (sandbox OTP), connects the live socket, and plays
 * real online games: matchmaking, friend invites, ready-up, pick / discard /
 * declare, and submitting groups after someone else's valid show. It thinks
 * for a few seconds per move like a person and never sees hidden cards.
 *
 * Usage (from apps/server):
 *   npx tsx tools/humanBot.ts                      one bot, Pool 101, 2 players, free
 *   npx tsx tools/humanBot.ts --mode pool_201 --fee 200
 *   npx tsx tools/humanBot.ts --bots 5 --players 6 one 6-seat table worth of bots
 *   npx tsx tools/humanBot.ts --invites-only       wait for friend requests/invites
 *   npx tsx tools/humanBot.ts --fast               short think time
 * Options: --server http://127.0.0.1:4100  --phone 9000000101  --loop  --no-drop
 */
import crypto from 'node:crypto';
import WebSocket from 'ws';
import {
  validateHandDeclaration,
  type Card,
  type GameState,
  type JokerConfig,
} from '@royaldeck/shared';
import { arrangeHand, chooseDiscard, isJokerCard } from '../src/services/handArranger';

const argv = process.argv.slice(2);
const opt = (name: string, def?: string) => {
  const i = argv.indexOf(`--${name}`);
  return i >= 0 && argv[i + 1] && !argv[i + 1].startsWith('--') ? argv[i + 1] : def;
};
const flag = (name: string) => argv.includes(`--${name}`);

const SERVER = (opt('server', 'http://127.0.0.1:4100') as string).replace(/\/$/, '');
const WS_URL = SERVER.replace(/^http/, 'ws') + '/ws';
const MODE = opt('mode', 'pool_101') as string;
const PLAYERS = Number(opt('players', '2'));
const FEE_PAISE = Math.round(Number(opt('fee', '0')) * 100);
const BOTS = Number(opt('bots', '1'));
const FIRST_PHONE = Number(opt('phone', '9000000101'));
const INVITES_ONLY = flag('invites-only');
const LOOP = flag('loop');
const NO_DROP = flag('no-drop');
const FAST = flag('fast');

type State = GameState & { version: number };

const sleep = (ms: number) => new Promise(r => setTimeout(r, ms));
const think = (min: number, max: number) =>
  sleep(FAST ? 300 + Math.random() * 500 : min + Math.random() * (max - min));
const cardText = (c: Card) => (c.isPrintedJoker ? 'PJ' : `${c.rank}${c.suit[0].toUpperCase()}`);

class HumanBot {
  private token = '';
  private userId = '';
  private name = '';
  private ws: WebSocket | null = null;
  private tableId: string | null = null;
  private state: State | null = null;
  private busy = false;
  private actedKey = '';
  private submittedDeal = '';

  constructor(private readonly phone: string, private readonly tag: string) {}

  private log(...args: unknown[]) {
    console.log(`[${this.tag}${this.name ? ' ' + this.name : ''}]`, ...args);
  }

  private async http(method: string, path: string, body?: unknown) {
    const res = await fetch(SERVER + path, {
      method,
      headers: {
        'Content-Type': 'application/json',
        ...(this.token ? { Authorization: `Bearer ${this.token}` } : {}),
      },
      body: body !== undefined ? JSON.stringify(body) : undefined,
    });
    const data = (await res.json().catch(() => ({}))) as any;
    if (!res.ok) throw new Error(`${method} ${path} -> ${res.status} ${data?.error ?? data?.message ?? ''}`);
    return data;
  }

  async start() {
    await this.http('POST', '/auth/request-otp', { phone: this.phone });
    const v = await this.http('POST', '/auth/verify-otp', { phone: this.phone, otp: '1234' });
    this.token = v.token;
    this.userId = v.user?.id ?? v.userId;
    const me = await this.http('GET', '/social/me').catch(() => null);
    this.name = me?.username ?? me?.displayName ?? this.phone.slice(-4);
    await this.http('GET', '/wallet').catch(() => undefined); // sandbox welcome balance
    this.log(`logged in  id=${me?.playerId ?? this.userId}  username=${me?.username ?? '-'}`);
    await this.connect();
    this.pollFriendRequests();
    if (!INVITES_ONLY) await this.queue();
    else this.log('waiting for friend requests / invites (add me by Player ID or username)');
  }

  private connect(): Promise<void> {
    return new Promise((resolve, reject) => {
      const ws = new WebSocket(`${WS_URL}?token=${encodeURIComponent(this.token)}`);
      this.ws = ws;
      ws.on('open', () => resolve());
      ws.on('error', err => reject(err));
      ws.on('message', raw => void this.onMessage(JSON.parse(raw.toString())));
      ws.on('close', code => {
        this.log(`socket closed (${code}), reconnecting in 2s`);
        setTimeout(() => void this.connect().then(() => this.resubscribe()).catch(() => undefined), 2000);
      });
    });
  }

  private resubscribe() {
    if (this.tableId) this.send({ type: 'room:subscribe', tableId: this.tableId });
  }

  private send(msg: unknown) {
    if (this.ws?.readyState === WebSocket.OPEN) this.ws.send(JSON.stringify(msg));
  }

  private act(action: unknown) {
    if (!this.state || !this.tableId) return;
    this.send({
      type: 'game:action',
      tableId: this.tableId,
      actionId: crypto.randomUUID(),
      expectedVersion: this.state.version,
      action,
    });
  }

  private async queue() {
    try {
      await this.http('POST', '/matchmaking/queue', {
        mode: MODE,
        maxPlayers: PLAYERS,
        entryFeePaise: FEE_PAISE,
      });
      this.log(`searching: ${MODE}, ${PLAYERS} players, entry ₹${FEE_PAISE / 100}`);
    } catch (e) {
      this.log('queue failed:', (e as Error).message, '- retrying in 5s');
      setTimeout(() => void this.queue(), 5000);
    }
  }

  private pollFriendRequests() {
    const tick = async () => {
      try {
        const r = await this.http('GET', '/social/friend-requests');
        for (const req of r.incoming ?? []) {
          await think(800, 2000);
          await this.http('POST', `/social/friend-requests/${req.requestId}/accept`);
          this.log(`accepted friend request from ${req.player?.username ?? req.player?.userId}`);
        }
      } catch {
        // ignore; try again next tick
      }
    };
    void tick();
    setInterval(() => void tick(), 4000).unref?.();
  }

  private joinTable(tableId: string) {
    this.tableId = tableId;
    this.state = null;
    this.actedKey = '';
    this.send({ type: 'room:subscribe', tableId });
  }

  private async onMessage(msg: any) {
    switch (msg.type) {
      case 'match:found':
        this.log(`match found -> table ${msg.payload.tableId} (${msg.payload.players} players)`);
        this.joinTable(msg.payload.tableId);
        return;
      case 'invite:received': {
        const host = msg.payload.host?.username ?? msg.payload.host?.displayName ?? 'someone';
        this.log(`invite from ${host}, accepting`);
        await think(1000, 2500);
        try {
          const res = await this.http('POST', `/social/invitations/${msg.payload.invitationId}/accept`);
          const tid = res?.tableId ?? res?.state?.config?.tableId;
          if (tid) this.joinTable(tid);
        } catch (e) {
          this.log('accept failed:', (e as Error).message);
        }
        return;
      }
      case 'session:replaced':
        this.log('session replaced by another login of this account; stopping');
        process.exit(1);
        return;
      case 'game:action_ack':
        if (!msg.ok) {
          this.log('move rejected:', msg.error?.message ?? msg.error);
          this.actedKey = ''; // let the next state retry
        }
        return;
      case 'room:state':
        if (msg.tableId && !this.tableId) this.tableId = msg.tableId;
        if (msg.tableId !== this.tableId || !msg.payload) return;
        this.state = msg.payload;
        await this.decide();
        return;
      default:
    }
  }

  private me() {
    return this.state?.players.find(p => p.id === this.userId);
  }

  private async decide() {
    const s = this.state;
    const me = this.me();
    if (!s || !me || this.busy) return;
    const jc: JokerConfig = s.jokerConfig;

    if (s.phase === 'waiting_room') {
      const ready = (s as any).readyPlayerIds as string[] | undefined;
      if (ready && !ready.includes(this.userId) && this.actedKey !== `ready:${s.config.tableId}`) {
        this.actedKey = `ready:${s.config.tableId}`;
        await think(800, 2000);
        this.act({ type: 'ready', ready: true });
        this.log('ready');
      }
      return;
    }

    if (s.phase === 'declaring' && s.declaration) {
      const key = `${s.config.tableId}:${s.dealNumber}`;
      if (
        s.declaration.declarerId !== this.userId &&
        me.status === 'active' &&
        !s.declaration.submittedIds.includes(this.userId) &&
        this.submittedDeal !== key
      ) {
        this.submittedDeal = key;
        this.busy = true;
        await think(3000, 7000); // arranging cards takes a moment
        this.busy = false;
        const arr = arrangeHand(me.hand, jc);
        this.act({ type: 'submit_groups', groups: arr.groups });
        this.log(`submitted groups: ${this.describe(arr.groups)}  -> ${arr.deadwood} pts`);
      }
      return;
    }

    if (s.phase === 'scoreboard' || s.phase === 'completed') {
      const key = `end:${s.config.tableId}:${s.dealNumber}:${s.phase}`;
      if (this.actedKey === key) return;
      this.actedKey = key;
      const line = s.players.map(p => `${p.displayName}: ${p.dealScore} (${p.totalScore})`).join(' | ');
      this.log(`deal ${s.dealNumber} over: ${line}`);
      if (s.phase === 'completed') {
        this.log(s.winnerId === this.userId ? 'I WON the match' : 'match over');
        this.tableId = null;
        if (LOOP && !INVITES_ONLY) {
          await sleep(5000);
          await this.queue();
        }
      }
      return;
    }

    if (s.phase !== 'in_progress' || s.turn.activePlayerId !== this.userId) return;
    const key = `${s.config.tableId}:${s.dealNumber}:${me.turnsTaken}:${s.turn.phase}`;
    if (this.actedKey === key) return;
    this.actedKey = key;
    this.busy = true;
    try {
      // Opening clock may start a few seconds in the future (client intro).
      const startIn = s.turn.turnStartedAt - Date.now();
      if (startIn > 0) await sleep(startIn);

      if (s.turn.phase === 'draw') {
        const now = arrangeHand(me.hand, jc);
        if (
          !NO_DROP &&
          me.turnsTaken === 0 &&
          now.deadwood >= 70 &&
          !now.groups.some(g => validateHandDeclaration([g], jc).hasPureSequence) &&
          Math.random() < 0.35
        ) {
          await think(2000, 4000);
          this.act({ type: 'drop' });
          this.log(`dropped (hand too weak, ${now.deadwood} pts)`);
          return;
        }
        const top = s.deck.openPile[s.deck.openPile.length - 1];
        let source: 'open' | 'closed' = 'closed';
        if (top) {
          const withTop = chooseDiscard([...me.hand, top], jc);
          const helps =
            isJokerCard(top, jc) ||
            (withTop.discard.id !== top.id && withTop.after.deadwood < now.deadwood - 2) ||
            (withTop.after.valid && withTop.discard.id !== top.id);
          if (helps) source = 'open';
        }
        await think(1500, 4500);
        this.act({ type: 'draw', source });
        this.log(`picked from ${source}${source === 'open' && top ? ' ' + cardText(top) : ''}`);
        return;
      }

      // discard phase: 14 cards
      const pick = chooseDiscard(me.hand, jc);
      await think(2000, 5500);
      if (pick.after.valid) {
        this.act({
          type: 'declare',
          groups: pick.after.groups,
          closingDiscardId: pick.discard.id,
        });
        this.log(`DECLARED: ${this.describe(pick.after.groups)} (closing ${cardText(pick.discard)})`);
        return;
      }
      this.act({ type: 'discard', cardId: pick.discard.id });
      this.log(`discarded ${cardText(pick.discard)}  (hand now ${pick.after.deadwood} pts)`);
    } finally {
      this.busy = false;
    }
  }

  private describe(groups: { cards: Card[] }[]) {
    return groups.map(g => `[${g.cards.map(cardText).join(' ')}]`).join(' ');
  }
}

async function main() {
  console.log(
    `RummyLife human bot x${BOTS} -> ${SERVER}  ${INVITES_ONLY ? '(invites only)' : `${MODE} ${PLAYERS}p ₹${FEE_PAISE / 100}`}`,
  );
  for (let i = 0; i < BOTS; i++) {
    const bot = new HumanBot(`+91${FIRST_PHONE + i}`, `bot${i + 1}`);
    await bot.start().catch(e => console.error(`[bot${i + 1}] failed:`, (e as Error).message));
    await sleep(300);
  }
}

void main();
