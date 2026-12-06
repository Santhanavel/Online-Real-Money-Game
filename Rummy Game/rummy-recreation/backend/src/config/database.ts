import { Pool, type PoolConfig } from 'pg';
import { env } from './env';

/**
 * Database pool configuration placeholder.
 * Connections and migrations are intentionally deferred until the persistence milestone.
 */
export const databaseConfig: PoolConfig = {
  connectionString: env.databaseUrl,
  max: 10,
  idleTimeoutMillis: 30_000,
  connectionTimeoutMillis: 5_000,
};

export function createDatabasePool(): Pool {
  return new Pool(databaseConfig);
}
