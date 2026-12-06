-- Migration 002: Multiplayer durability, match history, event log, outbox & indexes

CREATE TABLE IF NOT EXISTS match_players (
  match_id TEXT NOT NULL REFERENCES matches(id) ON DELETE CASCADE,
  user_id TEXT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
  seat_index INT NOT NULL,
  is_bot BOOLEAN NOT NULL DEFAULT FALSE,
  status TEXT NOT NULL DEFAULT 'waiting',
  total_score INT NOT NULL DEFAULT 0,
  rejoin_count INT NOT NULL DEFAULT 0,
  joined_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
  eliminated_at TIMESTAMPTZ,
  PRIMARY KEY (match_id, user_id)
);

CREATE TABLE IF NOT EXISTS match_deals (
  id TEXT PRIMARY KEY,
  match_id TEXT NOT NULL REFERENCES matches(id) ON DELETE CASCADE,
  deal_number INT NOT NULL,
  wild_joker_rank TEXT,
  winner_user_id TEXT,
  scores_json JSONB NOT NULL,
  started_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
  ended_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
  UNIQUE (match_id, deal_number)
);

CREATE TABLE IF NOT EXISTS match_events (
  id BIGSERIAL PRIMARY KEY,
  match_id TEXT NOT NULL REFERENCES matches(id) ON DELETE CASCADE,
  version INT NOT NULL,
  event_type TEXT NOT NULL,
  actor_user_id TEXT,
  action_id TEXT,
  payload_json JSONB NOT NULL,
  created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS outbox_events (
  id BIGSERIAL PRIMARY KEY,
  aggregate_type TEXT NOT NULL,
  aggregate_id TEXT NOT NULL,
  event_type TEXT NOT NULL,
  payload_json JSONB NOT NULL,
  published_at TIMESTAMPTZ,
  created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE INDEX IF NOT EXISTS idx_ledger_user_created ON ledger_transactions (user_id, created_at DESC);
CREATE INDEX IF NOT EXISTS idx_withdrawals_status_created ON withdrawals (status, created_at DESC);
CREATE INDEX IF NOT EXISTS idx_kyc_user_status ON kyc_submissions (user_id, status);
CREATE INDEX IF NOT EXISTS idx_matches_status_created ON matches (status, created_at DESC);
CREATE INDEX IF NOT EXISTS idx_match_events_match_version ON match_events (match_id, version);
CREATE INDEX IF NOT EXISTS idx_outbox_unpublished ON outbox_events (published_at, created_at);
CREATE INDEX IF NOT EXISTS idx_audit_logs_created ON audit_logs (created_at DESC);
