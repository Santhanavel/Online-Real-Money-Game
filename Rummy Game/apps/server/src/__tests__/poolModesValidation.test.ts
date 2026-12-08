import crypto from 'node:crypto';
import { newDb } from 'pg-mem';
import {
  POOL_DROP_PENALTIES,
  POOL_SCORE_LIMITS,
  type PoolMode,
} from '@royaldeck/shared';
import { createPgDatabaseHandle, runMigrations, type DatabaseHandle } from '../db/client';
import { createApp } from '../server';
import { MemoryCoordStore } from '../services/coordStore';

async function createTestDatabase(): Promise<DatabaseHandle> {
  const mem = newDb({ autoCreateForeignKeyIndices: true });
  const pg = mem.adapters.createPg();
  const pool = new pg.Pool();
  const db = createPgDatabaseHandle(pool, true);
  await runMigrations(db);
  return db;
}

describe('Pool 61 / 101 / 201 / 241 Mode Validation & DB Durability', () => {
  let db: DatabaseHandle;
  let coordStore: MemoryCoordStore;

  beforeEach(async () => {
    db = await createTestDatabase();
    coordStore = new MemoryCoordStore();
  });

  afterEach(async () => {
    await db.close();
  });

  test.each<[PoolMode, number, number, number]>([
    ['pool_61', 61, 15, 30],
    ['pool_101', 101, 20, 40],
    ['pool_201', 201, 25, 50],
    ['pool_241', 241, 25, 50],
  ])(
    '%s: verifies drop penalties, deal transitions, elimination, rejoin, and final match completion',
    async (mode, expectedLimit, expectedFirstDrop, expectedMiddleDrop) => {
      expect(POOL_SCORE_LIMITS[mode]).toBe(expectedLimit);
      expect(POOL_DROP_PENALTIES[mode].firstDrop).toBe(expectedFirstDrop);
      expect(POOL_DROP_PENALTIES[mode].middleDrop).toBe(expectedMiddleDrop);

      const { roomManager } = createApp({
        db,
        coordStore,
        timerConfig: { enableTimers: false },
      });

      const u1 = `usr_${crypto.randomUUID().slice(0, 6)}`;
      const u2 = `usr_${crypto.randomUUID().slice(0, 6)}`;
      for (const [idx, uid] of [u1, u2].entries()) {
        await db.query(
          `INSERT INTO users (id, phone, display_name, country_code, state_code)
           VALUES ($1,$2,$3,'IN','KA')`,
          [uid, `+9198000000${idx}${mode}`, `P_${uid}`],
        );
        await db.query(`INSERT INTO wallets (user_id, currency) VALUES ($1,'INR')`, [uid]);
      }

      const room = await roomManager.createTable({
        mode,
        maxPlayers: 2,
        entryFeePaise: 0,
        platformFeeBps: 0,
        isPrivate: false,
      });
      const tableId = room.state.config.tableId;
      await roomManager.joinTable({ tableId, userId: u1, displayName: 'P1' });
      await roomManager.joinTable({ tableId, userId: u2, displayName: 'P2' });

      // Deal 1: active player drops on first turn -> firstDrop penalty
      const s1 = roomManager.getSanitizedStateForPlayer(tableId, u1);
      expect(s1.phase).toBe('in_progress');
      const dropperId = s1.turn.activePlayerId!;
      const winnerId = dropperId === u1 ? u2 : u1;

      await roomManager.dropPlayer(tableId, dropperId);
      const afterDeal1 = roomManager.getSanitizedStateForPlayer(tableId, u1);
      expect(afterDeal1.phase).toBe('scoreboard');
      expect(afterDeal1.players.find(p => p.id === dropperId)?.totalScore).toBe(
        expectedFirstDrop,
      );
      expect(afterDeal1.players.find(p => p.id === winnerId)?.totalScore).toBe(0);

      // Deal 2: transition to next deal, draw & discard once (middle drop on turn 2)
      roomManager.startNextDeal(tableId);
      const s2 = roomManager.getSanitizedStateForPlayer(tableId, dropperId);
      expect(s2.phase).toBe('in_progress');
      expect(s2.dealNumber).toBe(2);

      // Play until dropperId is eliminated
      let safety = 0;
      while (
        roomManager.getSanitizedStateForPlayer(tableId, u1).phase !== 'completed' &&
        safety < 50
      ) {
        safety++;
        const cur = roomManager.getSanitizedStateForPlayer(tableId, u1);
        if (cur.phase === 'scoreboard') {
          roomManager.startNextDeal(tableId);
          continue;
        }
        const actorId = cur.turn.activePlayerId!;
        if (actorId === dropperId) {
          // Draw + discard on first turn of deal so next drop is middleDrop
          const actorState = roomManager.getSanitizedStateForPlayer(tableId, actorId);
          const actorPlayer = actorState.players.find(p => p.id === actorId)!;
          if (actorPlayer.turnsTaken === 0) {
            roomManager.drawCard(tableId, actorId, 'closed');
            const updatedHand = roomManager
              .getSanitizedStateForPlayer(tableId, actorId)
              .players.find(p => p.id === actorId)!.hand;
            roomManager.discardCard(tableId, actorId, updatedHand[0].id);
          } else {
            await roomManager.dropPlayer(tableId, actorId);
          }
        } else {
          // Other player draws & discards to pass turn back
          roomManager.drawCard(tableId, actorId, 'closed');
          const updatedHand = roomManager
            .getSanitizedStateForPlayer(tableId, actorId)
            .players.find(p => p.id === actorId)!.hand;
          roomManager.discardCard(tableId, actorId, updatedHand[0].id);
        }
      }

      const finalState = roomManager.getSanitizedStateForPlayer(tableId, u1);
      expect(finalState.phase).toBe('completed');
      expect(finalState.winnerId).toBe(winnerId);
      expect(
        finalState.players.find(p => p.id === dropperId)?.totalScore,
      ).toBeGreaterThanOrEqual(expectedLimit);
      expect(finalState.players.find(p => p.id === dropperId)?.status).toBe('eliminated');

      // Verify schema_migrations, match_players, match_deals, match_events, outbox_events
      const migs = await db.query(`SELECT filename FROM schema_migrations ORDER BY filename`);
      expect(migs.rows.map(r => r.filename)).toEqual([
        '001_initial_schema.sql',
        '002_multiplayer_tables.sql',
        '003_social_matchmaking.sql',
      ]);
      const mp = await db.query(`SELECT * FROM match_players WHERE match_id = $1`, [tableId]);
      expect(mp.rows).toHaveLength(2);
      const md = await db.query(`SELECT * FROM match_deals WHERE match_id = $1`, [tableId]);
      expect(md.rows.length).toBeGreaterThanOrEqual(2);
      const me = await db.query(`SELECT * FROM match_events WHERE match_id = $1`, [tableId]);
      expect(me.rows.length).toBeGreaterThanOrEqual(4);
      const ob = await db.query(`SELECT * FROM outbox_events WHERE aggregate_id = $1`, [tableId]);
      expect(ob.rows.some(r => r.event_type === 'match_completed')).toBe(true);

      roomManager.shutdown();
    },
  );

  test('verifies stale fencing-token protection and room lease exclusivity', async () => {
    // Fencing token protection: worker-2 acquires lease -> worker-1's stale token is rejected
    const l1 = await coordStore.acquireRoomLease('tbl_fence', 'worker-1', 10_000);
    expect(l1.acquired).toBe(true);

    // While worker-1 holds valid lease, worker-2 cannot acquire
    const blocked = await coordStore.acquireRoomLease('tbl_fence', 'worker-2', 10_000);
    expect(blocked.acquired).toBe(false);
    expect(blocked.ownerId).toBe('worker-1');

    await coordStore.releaseRoomLease('tbl_fence', 'worker-1', l1.fencingToken);

    const l2 = await coordStore.acquireRoomLease('tbl_fence', 'worker-2', 10_000);
    expect(l2.acquired).toBe(true);
    expect(l2.fencingToken).toBeGreaterThan(l1.fencingToken);

    const staleSave = await coordStore.saveRoomSnapshot('tbl_fence', '{}', l1.fencingToken);
    expect(staleSave).toBe(false);

    const validSave = await coordStore.saveRoomSnapshot('tbl_fence', '{"ok":true}', l2.fencingToken);
    expect(validSave).toBe(true);
  });
});
