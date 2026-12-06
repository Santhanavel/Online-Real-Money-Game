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
  wsPath: string;
  jwtSecret: string;
  paymentWebhookSecret: string;
  sandboxMode: boolean;
  platformFeeBps: number;
  features: FeatureFlags;
}

export const env: AppConfig = {
  nodeEnv: process.env.NODE_ENV ?? 'development',
  port: Number(process.env.PORT ?? 4100),
  logLevel: process.env.LOG_LEVEL ?? 'info',
  databaseUrl:
    process.env.DATABASE_URL ??
    'postgresql://postgres:postgres@localhost:5432/royaldeck_dev',
  wsPath: process.env.WS_PATH ?? '/ws',
  jwtSecret: process.env.JWT_SECRET ?? 'dev-only-change-in-production-jwt-secret',
  paymentWebhookSecret:
    process.env.PAYMENT_WEBHOOK_SECRET ?? 'dev-only-sandbox-webhook-secret',
  sandboxMode: parseBool(process.env.SANDBOX_MODE, true),
  platformFeeBps: Number(process.env.PLATFORM_FEE_BPS ?? 1000),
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
