import type { FeatureFlags } from './env';

export interface JurisdictionRule {
  countryCode: string;
  stateCode: string;
  currency: string;
  minimumAge: number;
  cashGamesPermitted: boolean;
  depositsPermitted: boolean;
  withdrawalsPermitted: boolean;
  kycRequired: boolean;
  amlRequired: boolean;
  permittedProducts: ('pool_61' | 'pool_101' | 'pool_201' | 'pool_241' | 'practice')[];
  restrictionReason?: string;
}

const RESTRICTED_IN_STATES = new Set(['AP', 'TG', 'AS', 'OR', 'NL', 'SK']);

export function getJurisdictionRule(
  countryCode: string,
  stateCode: string,
): JurisdictionRule {
  const normalizedCountry = countryCode.toUpperCase();
  const normalizedState = stateCode.toUpperCase();

  if (normalizedCountry !== 'IN') {
    return {
      countryCode: normalizedCountry,
      stateCode: normalizedState,
      currency: 'INR',
      minimumAge: 18,
      cashGamesPermitted: false,
      depositsPermitted: false,
      withdrawalsPermitted: false,
      kycRequired: true,
      amlRequired: true,
      permittedProducts: ['practice'],
      restrictionReason: 'Real-money cash games are disabled outside authorized regions.',
    };
  }

  if (RESTRICTED_IN_STATES.has(normalizedState)) {
    return {
      countryCode: 'IN',
      stateCode: normalizedState,
      currency: 'INR',
      minimumAge: 18,
      cashGamesPermitted: false,
      depositsPermitted: false,
      withdrawalsPermitted: false,
      kycRequired: true,
      amlRequired: true,
      permittedProducts: ['practice'],
      restrictionReason: `Real-money gaming is restricted in state ${normalizedState}.`,
    };
  }

  return {
    countryCode: 'IN',
    stateCode: normalizedState,
    currency: 'INR',
    minimumAge: 18,
    cashGamesPermitted: true,
    depositsPermitted: true,
    withdrawalsPermitted: true,
    kycRequired: true,
    amlRequired: true,
    permittedProducts: ['pool_61', 'pool_101', 'pool_201', 'pool_241', 'practice'],
  };
}

export interface ComplianceCheckResult {
  allowed: boolean;
  reason?: string;
}

export function evaluateCashGameEligibility(
  params: {
    countryCode: string;
    stateCode: string;
    dateOfBirth: string | null;
    accountStatus: string;
    kycStatus: string;
    selfExcludedUntil?: Date | null;
    coolingOffUntil?: Date | null;
  },
  features: FeatureFlags,
): ComplianceCheckResult {
  if (params.accountStatus !== 'active') {
    return { allowed: false, reason: `Account is ${params.accountStatus}.` };
  }

  const now = new Date();
  if (params.selfExcludedUntil && params.selfExcludedUntil > now) {
    return { allowed: false, reason: 'Account is currently self-excluded.' };
  }
  if (params.coolingOffUntil && params.coolingOffUntil > now) {
    return { allowed: false, reason: 'Account is in a cooling-off period.' };
  }

  if (!features.CASH_GAMES_ENABLED) {
    return {
      allowed: false,
      reason: 'Cash games are disabled in the current environment configuration.',
    };
  }

  if (features.JURISDICTION_RESTRICTIONS_ENABLED) {
    const rule = getJurisdictionRule(params.countryCode, params.stateCode);
    if (!rule.cashGamesPermitted) {
      return {
        allowed: false,
        reason: rule.restrictionReason ?? 'Jurisdiction not permitted.',
      };
    }

    if (params.dateOfBirth) {
      const dob = new Date(params.dateOfBirth);
      const age =
        (now.getTime() - dob.getTime()) / (365.25 * 24 * 60 * 60 * 1000);
      if (age < rule.minimumAge) {
        return {
          allowed: false,
          reason: `Minimum age requirement (${rule.minimumAge}) not met.`,
        };
      }
    }
  }

  if (features.KYC_REQUIRED && params.kycStatus !== 'verified') {
    return { allowed: false, reason: 'KYC verification required for cash operations.' };
  }

  return { allowed: true };
}
