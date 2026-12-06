import fs from 'node:fs';
import path from 'node:path';
import type { Pool, PoolClient, QueryResult, QueryResultRow } from 'pg';
import { createDatabasePool } from '../config/database';

export interface Queryable {
  query<T extends QueryResultRow = QueryResultRow>(
    text: string,
    params?: unknown[],
  ): Promise<QueryResult<T>>;
}

export interface DatabaseHandle {
  pool: Pool;
  isInMemory: boolean;
  query<T extends QueryResultRow = QueryResultRow>(
    text: string,
    params?: unknown[],
  ): Promise<QueryResult<T>>;
  withTransaction<T>(fn: (client: Queryable) => Promise<T>): Promise<T>;
  close(): Promise<void>;
}

export function createPgDatabaseHandle(
  existingPool?: Pool,
  isInMemory = false,
): DatabaseHandle {
  const pool = existingPool ?? createDatabasePool();
  // Serializes transactions when using in-memory pg-mem to emulate PostgreSQL row locks.
  let txQueue: Promise<unknown> = Promise.resolve();

  const runTx = async <T>(fn: (client: Queryable) => Promise<T>): Promise<T> => {
    const client: PoolClient = await pool.connect();
    try {
      await client.query('BEGIN');
      const result = await fn(client);
      await client.query('COMMIT');
      return result;
    } catch (err) {
      await client.query('ROLLBACK');
      throw err;
    } finally {
      client.release();
    }
  };

  return {
    pool,
    isInMemory,
    query: (text, params) => pool.query(text, params),
    withTransaction: fn => {
      if (!isInMemory) {
        return runTx(fn);
      }
      const next = txQueue.then(() => runTx(fn));
      txQueue = next.catch(() => undefined);
      return next;
    },
    close: () => pool.end(),
  };
}

export async function runMigrations(db: DatabaseHandle): Promise<void> {
  await db.query(`
    CREATE TABLE IF NOT EXISTS schema_migrations (
      filename TEXT PRIMARY KEY,
      applied_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
    );
  `);

  const migrationsDir = path.join(__dirname, 'migrations');
  const files = fs
    .readdirSync(migrationsDir)
    .filter(f => f.endsWith('.sql'))
    .sort();

  for (const file of files) {
    const applied = await db.query<{ filename: string }>(
      `SELECT filename FROM schema_migrations WHERE filename = $1`,
      [file],
    );
    if (applied.rows.length > 0) {
      continue;
    }
    const sql = fs.readFileSync(path.join(migrationsDir, file), 'utf8');
    await db.query(sql);
    await db.query(
      `INSERT INTO schema_migrations (filename) VALUES ($1) ON CONFLICT (filename) DO NOTHING`,
      [file],
    );
  }
}
