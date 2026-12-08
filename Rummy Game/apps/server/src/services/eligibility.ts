import type { FeatureFlags } from '../config/env';
import { evaluateCashGameEligibility } from '../config/jurisdiction';
import type { DatabaseHandle } from '../db/client';
import { HttpError } from '../middleware/errorHandler';

/**
 * Same checks as the cash-table join: account exists, and for paid tables the
 * jurisdiction / KYC / self-exclusion rules. Returns the player's display name.
 */
export async function assertPlayerEligibility(
  db: DatabaseHandle,
  features: FeatureFlags,
  userId: string,
  entryFeePaise: number,
): Promise<string> {
  const userRes = await db.query<{
    display_name: string;
    country_code: string;
    state_code: string;
    date_of_birth: string | null;
    account_status: string;
    kyc_status: string;
    self_excluded_until: string | null;
    cooling_off_until: string | null;
  }>(
    `SELECT display_name, country_code, state_code, date_of_birth, account_status, kyc_status,
            self_excluded_until, cooling_off_until
     FROM users WHERE id = $1`,
    [userId],
  );
  if (userRes.rows.length === 0) {
    throw new HttpError(404, 'User not found');
  }
  const u = userRes.rows[0];
  if (u.account_status !== 'active') {
    throw new HttpError(403, 'Account is not active');
  }
  if (entryFeePaise > 0) {
    const check = evaluateCashGameEligibility(
      {
        countryCode: u.country_code,
        stateCode: u.state_code,
        dateOfBirth: u.date_of_birth,
        accountStatus: u.account_status,
        kycStatus: u.kyc_status,
        selfExcludedUntil: u.self_excluded_until ? new Date(u.self_excluded_until) : null,
        coolingOffUntil: u.cooling_off_until ? new Date(u.cooling_off_until) : null,
      },
      features,
    );
    if (!check.allowed) {
      throw new HttpError(403, check.reason ?? 'Not eligible for cash games');
    }
  }
  return u.display_name;
}
