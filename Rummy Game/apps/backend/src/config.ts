import dotenv from 'dotenv';
dotenv.config();

export const CONFIG = {
  PORT: Number(process.env.PORT ?? 4000),
  JWT_SECRET: process.env.JWT_SECRET ?? 'cardculture-dev-secret-change-in-production',
  NODE_ENV: process.env.NODE_ENV ?? 'development',
  WAITING_DEADLINE_MS: Number(process.env.WAITING_DEADLINE_MS ?? 8000),
  START_COUNTDOWN_MS: Number(process.env.START_COUNTDOWN_MS ?? 3000),
  DECLARE_TIMER_MS: Number(process.env.DECLARE_TIMER_MS ?? 25000),
};
