CREATE TABLE IF NOT EXISTS users (
  id TEXT PRIMARY KEY,
  phone TEXT UNIQUE NOT NULL,
  display_name TEXT NOT NULL,
  role TEXT NOT NULL DEFAULT 'player',
  account_status TEXT NOT NULL DEFAULT 'active',
  kyc_status TEXT NOT NULL DEFAULT 'unverified',
  kyc_rejection_reason TEXT,
  country_code TEXT NOT NULL DEFAULT 'IN',
  state_code TEXT NOT NULL DEFAULT 'KA',
  date_of_birth TEXT,
  self_excluded_until TIMESTAMPTZ,
  cooling_off_until TIMESTAMPTZ,
  daily_deposit_limit_paise BIGINT NOT NULL DEFAULT 5000000,
  daily_spend_limit_paise BIGINT NOT NULL DEFAULT 5000000,
  session_limit_minutes INTEGER NOT NULL DEFAULT 240,
  created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS wallets (
  user_id TEXT PRIMARY KEY REFERENCES users(id),
  currency TEXT NOT NULL DEFAULT 'INR',
  available_balance_paise BIGINT NOT NULL DEFAULT 0 CHECK (available_balance_paise >= 0),
  locked_balance_paise BIGINT NOT NULL DEFAULT 0 CHECK (locked_balance_paise >= 0),
  pending_deposit_paise BIGINT NOT NULL DEFAULT 0 CHECK (pending_deposit_paise >= 0),
  pending_withdrawal_paise BIGINT NOT NULL DEFAULT 0 CHECK (pending_withdrawal_paise >= 0),
  updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS ledger_transactions (
  id TEXT PRIMARY KEY,
  user_id TEXT NOT NULL REFERENCES users(id),
  tx_type TEXT NOT NULL,
  amount_paise BIGINT NOT NULL CHECK (amount_paise >= 0),
  currency TEXT NOT NULL DEFAULT 'INR',
  reference_id TEXT NOT NULL,
  idempotency_key TEXT UNIQUE NOT NULL,
  prev_available_paise BIGINT NOT NULL,
  new_available_paise BIGINT NOT NULL,
  prev_locked_paise BIGINT NOT NULL,
  new_locked_paise BIGINT NOT NULL,
  status TEXT NOT NULL,
  metadata_json TEXT NOT NULL DEFAULT '{}',
  created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS payment_orders (
  id TEXT PRIMARY KEY,
  user_id TEXT NOT NULL REFERENCES users(id),
  provider TEXT NOT NULL,
  provider_order_id TEXT NOT NULL,
  provider_payment_id TEXT,
  amount_paise BIGINT NOT NULL CHECK (amount_paise > 0),
  currency TEXT NOT NULL DEFAULT 'INR',
  status TEXT NOT NULL,
  idempotency_key TEXT UNIQUE NOT NULL,
  created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
  updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS withdrawals (
  id TEXT PRIMARY KEY,
  user_id TEXT NOT NULL REFERENCES users(id),
  amount_paise BIGINT NOT NULL CHECK (amount_paise > 0),
  currency TEXT NOT NULL DEFAULT 'INR',
  payout_destination TEXT NOT NULL,
  status TEXT NOT NULL,
  idempotency_key TEXT UNIQUE NOT NULL,
  reviewed_by TEXT,
  rejection_reason TEXT,
  provider_ref TEXT,
  created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
  updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS kyc_submissions (
  id TEXT PRIMARY KEY,
  user_id TEXT NOT NULL REFERENCES users(id),
  document_type TEXT NOT NULL,
  document_last4 TEXT NOT NULL,
  document_hash TEXT NOT NULL,
  status TEXT NOT NULL,
  rejection_reason TEXT,
  reviewed_by TEXT,
  created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
  updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS aml_alerts (
  id TEXT PRIMARY KEY,
  user_id TEXT NOT NULL REFERENCES users(id),
  alert_type TEXT NOT NULL,
  severity TEXT NOT NULL,
  details_json TEXT NOT NULL,
  status TEXT NOT NULL DEFAULT 'open',
  reviewed_by TEXT,
  created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS matches (
  id TEXT PRIMARY KEY,
  mode TEXT NOT NULL,
  max_players INTEGER NOT NULL,
  entry_fee_paise BIGINT NOT NULL,
  platform_fee_bps INTEGER NOT NULL DEFAULT 0,
  prize_pool_paise BIGINT NOT NULL DEFAULT 0,
  status TEXT NOT NULL,
  winner_id TEXT,
  settlement_status TEXT NOT NULL DEFAULT 'pending',
  is_private BOOLEAN NOT NULL DEFAULT FALSE,
  invite_code TEXT,
  created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
  ended_at TIMESTAMPTZ
);

CREATE TABLE IF NOT EXISTS match_settlements (
  id TEXT PRIMARY KEY,
  match_id TEXT UNIQUE NOT NULL REFERENCES matches(id),
  total_pool_paise BIGINT NOT NULL,
  platform_fee_paise BIGINT NOT NULL,
  payout_paise BIGINT NOT NULL,
  winner_id TEXT,
  idempotency_key TEXT UNIQUE NOT NULL,
  created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS audit_logs (
  id TEXT PRIMARY KEY,
  actor_id TEXT NOT NULL,
  actor_role TEXT NOT NULL,
  action TEXT NOT NULL,
  target_type TEXT NOT NULL,
  target_id TEXT NOT NULL,
  details_json TEXT NOT NULL DEFAULT '{}',
  created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);
