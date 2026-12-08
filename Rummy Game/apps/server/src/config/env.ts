import crypto from 'node:crypto';
import dotenv from 'dotenv';

dotenv.config();

function parseBool(value: string | undefined, fallback: boolean): boolean {
  if (value === undefined) {
    return fallback;
  }
  return value.toLowerCase() === 'true';
}

export interface FeatureFlags {
  CASH_GAMES_ENABLED: boolean;
  DEPOSITS_ENABLED: boolean;
  WITHDRAWALS_ENABLED: boolean;
  PRIZE_SETTLEMENT_ENABLED: boolean;
  KYC_REQUIRED: boolean;
  JURISDICTION_RESTRICTIONS_ENABLED: boolean;
}

export interface AppConfig {
  nodeEnv: string;
  port: number;
  logLevel: string;
  databaseUrl: string;
  redisUrl: string | undefined;
  corsOrigins: string[];
  workerId: string;
  wsPath: string;
  jwtSecret: string;
  paymentWebhookSecret: string;
  sandboxMode: boolean;
  platformFeeBps: number;
  inviteTtlSeconds: number;
  matchmakingPartialAfterSeconds: number;
  features: FeatureFlags;
}

const DEV_JWT_FALLBACK = 'dev-only-change-in-production-jwt-secret';
const DEV_WEBHOOK_FALLBACK = 'dev-only-sandbox-webhook-secret';

export const env: AppConfig = {
  nodeEnv: process.env.NODE_ENV ?? 'development',
  port: Number(process.env.PORT ?? 4100),
  logLevel: process.env.LOG_LEVEL ?? 'info',
  databaseUrl:
    process.env.DATABASE_URL ??
    'postgresql://postgres:postgres@localhost:5432/royaldeck_dev',
  redisUrl: process.env.REDIS_URL,
  corsOrigins: (process.env.CORS_ORIGINS ?? '*')
    .split(',')
    .map(s => s.trim())
    .filter(Boolean),
  workerId: process.env.WORKER_ID ?? `worker-${crypto.randomUUID().slice(0, 8)}`,
  wsPath: process.env.WS_PATH ?? '/ws',
  jwtSecret: process.env.JWT_SECRET ?? DEV_JWT_FALLBACK,
  paymentWebhookSecret:
    process.env.PAYMENT_WEBHOOK_SECRET ?? DEV_WEBHOOK_FALLBACK,
  sandboxMode: parseBool(process.env.SANDBOX_MODE, true),
  platformFeeBps: Number(process.env.PLATFORM_FEE_BPS ?? 1000),
  /** How long a friend invitation stays open. */
  inviteTtlSeconds: Number(process.env.INVITE_TTL_SECONDS ?? 60),
  /** 6-seat matchmaking forms a smaller table after the oldest waited this long. */
  matchmakingPartialAfterSeconds: Number(process.env.MATCHMAKING_PARTIAL_AFTER_SECONDS ?? 45),
  features: {
    CASH_GAMES_ENABLED: parseBool(process.env.CASH_GAMES_ENABLED, false),
    DEPOSITS_ENABLED: parseBool(process.env.DEPOSITS_ENABLED, false),
    WITHDRAWALS_ENABLED: parseBool(process.env.WITHDRAWALS_ENABLED, false),
    PRIZE_SETTLEMENT_ENABLED: parseBool(process.env.PRIZE_SETTLEMENT_ENABLED, false),
    KYC_REQUIRED: parseBool(process.env.KYC_REQUIRED, true),
    JURISDICTION_RESTRICTIONS_ENABLED: parseBool(
      process.env.JURISDICTION_RESTRICTIONS_ENABLED,
      true,
    ),
  },
};

export function validateProductionEnv(config: AppConfig = env): void {
  if (config.nodeEnv !== 'production') {
    return;
  }
  if (!config.jwtSecret || config.jwtSecret === DEV_JWT_FALLBACK || config.jwtSecret.length < 32) {
    throw new Error('FATAL: JWT_SECRET must be set to a >= 32-character secret in production');
  }
  if (!config.paymentWebhookSecret || config.paymentWebhookSecret === DEV_WEBHOOK_FALLBACK) {
    throw new Error('FATAL: PAYMENT_WEBHOOK_SECRET must be configured in production');
  }
  if (config.sandboxMode) {
    throw new Error('FATAL: SANDBOX_MODE must be false in production');
  }
}
