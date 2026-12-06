import crypto from 'node:crypto';
import http from 'node:http';
import type { AddressInfo } from 'node:net';
import { newDb } from 'pg-mem';
import { env, type FeatureFlags } from '../config/env';
import { createPgDatabaseHandle, runMigrations } from '../db/client';
import { signAuthToken } from '../middleware/auth';
import { createApp } from '../server';

const TEST_FEATURES: FeatureFlags = {
  CASH_GAMES_ENABLED: true,
  DEPOSITS_ENABLED: true,
  WITHDRAWALS_ENABLED: true,
  PRIZE_SETTLEMENT_ENABLED: true,
  KYC_REQUIRED: true,
  JURISDICTION_RESTRICTIONS_ENABLED: true,
};

async function createTestHarness(features: FeatureFlags = TEST_FEATURES) {
  const mem = newDb();
  const { Pool } = mem.adapters.createPg();
  const db = createPgDatabaseHandle(new Pool(), true);
  await runMigrations(db);

  const ctx = createApp({ db, features });
  const server = http.createServer(ctx.app);
  await new Promise<void>(resolve => server.listen(0, '127.0.0.1', () => resolve()));
  const port = (server.address() as AddressInfo).port;
  const baseUrl = `http://127.0.0.1:${port}`;

  async function seedUser(id: string, phone: string, stateCode = 'KA', kycStatus = 'verified') {
    await db.query(
      `INSERT INTO users (id, phone, display_name, role, account_status, kyc_status, country_code, state_code, date_of_birth)
       VALUES ($1,$2,$3,'player','active',$4,'IN',$5,'1994-05-10')`,
      [id, phone, `User_${id}`, kycStatus, stateCode],
    );
    await db.query(`INSERT INTO wallets (user_id, currency) VALUES ($1, 'INR')`, [id]);
    return signAuthToken({ userId: id, role: 'player' });
  }

  function signWebhook(rawPayload: string) {
    return crypto
      .createHmac('sha256', env.paymentWebhookSecret)
      .update(rawPayload)
      .digest('hex');
  }

  return {
    ...ctx,
    baseUrl,
    seedUser,
    signWebhook,
    close: async () => {
      await new Promise<void>((resolve, reject) =>
        server.close(err => (err ? reject(err) : resolve())),
      );
      await db.close();
    },
  };
}

describe('RoyalDeck Financial, Concurrency, Settlement & Compliance Suite', () => {
  test('deposit idempotency, webhook signature verification, and duplicate webhook prevention', async () => {
    const h = await createTestHarness();
    try {
      const token = await h.seedUser('u1', '+919999000001');

      const dep1 = await fetch(`${h.baseUrl}/wallet/deposit`, {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
          Authorization: `Bearer ${token}`,
        },
        body: JSON.stringify({ amountPaise: 50000, idempotencyKey: 'dep-key-1' }),
      });
      expect(dep1.status).toBe(201);
      const dep1Json = (await dep1.json()) as { order: { id: string }; deduplicated: boolean };
      expect(dep1Json.deduplicated).toBe(false);

      // Duplicate deposit request with same idempotencyKey
      const dep2 = await fetch(`${h.baseUrl}/wallet/deposit`, {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
          Authorization: `Bearer ${token}`,
        },
        body: JSON.stringify({ amountPaise: 50000, idempotencyKey: 'dep-key-1' }),
      });
      const dep2Json = (await dep2.json()) as { deduplicated: boolean };
      expect(dep2Json.deduplicated).toBe(true);

      const webhookBody = JSON.stringify({
        orderId: dep1Json.order.id,
        providerPaymentId: 'pay_sbx_001',
        status: 'succeeded',
        amountPaise: 50000,
      });

      // Invalid signature rejected
      const badHook = await fetch(`${h.baseUrl}/webhooks/payment`, {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
          'x-webhook-signature': 'invalid-sig',
        },
        body: webhookBody,
      });
      expect(badHook.status).toBe(401);

      // Valid webhook credits once
      const goodHook = await fetch(`${h.baseUrl}/webhooks/payment`, {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
          'x-webhook-signature': h.signWebhook(webhookBody),
        },
        body: webhookBody,
      });
      expect(goodHook.status).toBe(200);

      // Duplicate webhook does NOT double credit
      const dupHook = await fetch(`${h.baseUrl}/webhooks/payment`, {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
          'x-webhook-signature': h.signWebhook(webhookBody),
        },
        body: webhookBody,
      });
      const dupJson = (await dupHook.json()) as { deduplicated: boolean };
      expect(dupJson.deduplicated).toBe(true);

      const wallet = await h.walletService.getWallet('u1');
      expect(wallet.available_balance_paise).toBe(50000);
      expect(wallet.pending_deposit_paise).toBe(0);

      const rec = await h.walletService.reconcileWallet('u1');
      expect(rec.consistent).toBe(true);
    } finally {
      await h.close();
    }
  });

  test('prevents concurrent overspending via transactional row locking', async () => {
    const h = await createTestHarness();
    try {
      await h.seedUser('u_conc', '+919999000002');
      await h.db.withTransaction(client =>
        h.walletService.applyMutationInTx(client, {
          userId: 'u_conc',
          txType: 'deposit_credit',
          amountPaise: 20000,
          referenceId: 'seed_1',
          idempotencyKey: 'seed_1',
          deltaAvailablePaise: 20000,
          status: 'completed',
        }),
      );

      // 5 concurrent 10,000-paise reservations on a 20,000-paise wallet -> max 2 succeed
      const attempts = await Promise.allSettled(
        [1, 2, 3, 4, 5].map(i =>
          h.walletService.reserveMatchEntry('u_conc', `m_${i}`, 10000, `conc_${i}`),
        ),
      );

      const fulfilled = attempts.filter(a => a.status === 'fulfilled');
      const rejected = attempts.filter(a => a.status === 'rejected');
      expect(fulfilled).toHaveLength(2);
      expect(rejected).toHaveLength(3);

      const wallet = await h.walletService.getWallet('u_conc');
      expect(wallet.available_balance_paise).toBe(0);
      expect(wallet.locked_balance_paise).toBe(20000);
    } finally {
      await h.close();
    }
  });

  test('enforces KYC for withdrawals, locks funds, and reverses on admin rejection', async () => {
    const h = await createTestHarness();
    try {
      const tokenUnverified = await h.seedUser('u_kyc', '+919999000003', 'KA', 'unverified');
      const adminToken = signAuthToken({ userId: 'adm_1', role: 'admin' });

      await h.db.withTransaction(client =>
        h.walletService.applyMutationInTx(client, {
          userId: 'u_kyc',
          txType: 'deposit_credit',
          amountPaise: 50000,
          referenceId: 'seed_wd',
          idempotencyKey: 'seed_wd',
          deltaAvailablePaise: 50000,
          status: 'completed',
        }),
      );

      // Unverified KYC blocked
      const blocked = await fetch(`${h.baseUrl}/wallet/withdraw`, {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
          Authorization: `Bearer ${tokenUnverified}`,
        },
        body: JSON.stringify({
          amountPaise: 20000,
          payoutDestination: 'upi:test@bank',
          idempotencyKey: 'wd_1',
        }),
      });
      expect(blocked.status).toBe(403);

      // Submit & approve KYC
      const subRes = await fetch(`${h.baseUrl}/kyc/submit`, {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
          Authorization: `Bearer ${tokenUnverified}`,
        },
        body: JSON.stringify({ documentType: 'pan', documentNumber: 'ABCDE1234F' }),
      });
      const subJson = (await subRes.json()) as { id: string };

      const revRes = await fetch(`${h.baseUrl}/admin/kyc/${subJson.id}/review`, {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
          Authorization: `Bearer ${adminToken}`,
        },
        body: JSON.stringify({ status: 'verified' }),
      });
      expect(revRes.status).toBe(200);

      // Request withdrawal -> locks 20,000 paise
      const wdRes = await fetch(`${h.baseUrl}/wallet/withdraw`, {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
          Authorization: `Bearer ${tokenUnverified}`,
        },
        body: JSON.stringify({
          amountPaise: 20000,
          payoutDestination: 'upi:test@bank',
          idempotencyKey: 'wd_1',
        }),
      });
      expect(wdRes.status).toBe(201);
      const wdJson = (await wdRes.json()) as { withdrawal: { id: string } };

      let wallet = await h.walletService.getWallet('u_kyc');
      expect(wallet.available_balance_paise).toBe(30000);
      expect(wallet.locked_balance_paise).toBe(20000);

      // Admin rejects withdrawal -> reverses & restores 50,000 available
      const rejRes = await fetch(
        `${h.baseUrl}/admin/withdrawals/${wdJson.withdrawal.id}/review`,
        {
          method: 'POST',
          headers: {
            'Content-Type': 'application/json',
            Authorization: `Bearer ${adminToken}`,
          },
          body: JSON.stringify({ approve: false, reason: 'Mismatch test' }),
        },
      );
      expect(rejRes.status).toBe(200);

      wallet = await h.walletService.getWallet('u_kyc');
      expect(wallet.available_balance_paise).toBe(50000);
      expect(wallet.locked_balance_paise).toBe(0);
    } finally {
      await h.close();
    }
  });

  test('executes Pool 101 match settlement idempotently and handles cancellation refunds', async () => {
    const h = await createTestHarness();
    try {
      const t1 = await h.seedUser('p1', '+919999000011');
      const t2 = await h.seedUser('p2', '+919999000012');
      const tRestricted = await h.seedUser('p_ap', '+919999000013', 'AP');

      for (const uid of ['p1', 'p2']) {
        await h.db.withTransaction(client =>
          h.walletService.applyMutationInTx(client, {
            userId: uid,
            txType: 'deposit_credit',
            amountPaise: 100000,
            referenceId: `seed_${uid}`,
            idempotencyKey: `seed_${uid}`,
            deltaAvailablePaise: 100000,
            status: 'completed',
          }),
        );
      }

      // Restricted jurisdiction blocked even for private table
      const blockedPrivate = await fetch(`${h.baseUrl}/tables/private`, {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
          Authorization: `Bearer ${tRestricted}`,
        },
        body: JSON.stringify({
          action: 'create',
          mode: 'pool_101',
          maxPlayers: 2,
          entryFeePaise: 10000,
        }),
      });
      expect(blockedPrivate.status).toBe(403);

      // Join 2-player Pool 101 cash table (10,000 paise each -> 20,000 pool)
      const j1 = await fetch(`${h.baseUrl}/tables/join`, {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
          Authorization: `Bearer ${t1}`,
        },
        body: JSON.stringify({ mode: 'pool_101', maxPlayers: 2, entryFeePaise: 10000 }),
      });
      expect(j1.status).toBe(200);

      const j2 = await fetch(`${h.baseUrl}/tables/join`, {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
          Authorization: `Bearer ${t2}`,
        },
        body: JSON.stringify({ mode: 'pool_101', maxPlayers: 2, entryFeePaise: 10000 }),
      });
      const j2Json = (await j2.json()) as {
        state: { config: { tableId: string }; phase: string; players: { id: string; hand: unknown[] }[] };
      };
      expect(j2Json.state.phase).toBe('in_progress');
      // Verify hidden-card masking: p2 sees own 13 cards, p1 hand is masked ([])
      const p1ViewFromP2 = j2Json.state.players.find(p => p.id === 'p1');
      const p2ViewFromP2 = j2Json.state.players.find(p => p.id === 'p2');
      expect(p1ViewFromP2?.hand).toHaveLength(0);
      expect(p2ViewFromP2?.hand).toHaveLength(13);

      // Settle match idempotently (winner p1 receives 18,000 after 10% fee)
      const s1 = await h.settlementService.settleMatch({
        matchId: j2Json.state.config.tableId,
        participantUserIds: ['p1', 'p2'],
        totalPoolPaise: 20000,
        platformFeeBps: 1000,
        payouts: [{ userId: 'p1', amountPaise: 18000 }],
        lockedPerUserPaise: { p1: 10000, p2: 10000 },
        idempotencyKey: 'settle_test_1',
      });
      expect(s1.deduplicated).toBe(false);

      // Duplicate settlement call returns deduplicated
      const s2 = await h.settlementService.settleMatch({
        matchId: j2Json.state.config.tableId,
        participantUserIds: ['p1', 'p2'],
        totalPoolPaise: 20000,
        platformFeeBps: 1000,
        payouts: [{ userId: 'p1', amountPaise: 18000 }],
        lockedPerUserPaise: { p1: 10000, p2: 10000 },
        idempotencyKey: 'settle_test_1',
      });
      expect(s2.deduplicated).toBe(true);

      const w1 = await h.walletService.getWallet('p1');
      const w2 = await h.walletService.getWallet('p2');
      expect(w1.available_balance_paise).toBe(108000);
      expect(w1.locked_balance_paise).toBe(0);
      expect(w2.available_balance_paise).toBe(90000);
      expect(w2.locked_balance_paise).toBe(0);

      // Test match cancellation refund on separate table
      const cancelRoom = await h.roomManager.createTable({
        mode: 'pool_201',
        maxPlayers: 2,
        entryFeePaise: 5000,
        platformFeeBps: 1000,
        isPrivate: false,
      });
      await h.roomManager.joinTable({
        tableId: cancelRoom.state.config.tableId,
        userId: 'p2',
        displayName: 'User_p2',
      });
      await h.settlementService.cancelAndRefundMatch({
        matchId: cancelRoom.state.config.tableId,
        lockedPerUserPaise: cancelRoom.lockedPerUserPaise,
        reason: 'Waiting timeout',
      });
      const w2AfterRefund = await h.walletService.getWallet('p2');
      expect(w2AfterRefund.available_balance_paise).toBe(90000);
      expect(w2AfterRefund.locked_balance_paise).toBe(0);
    } finally {
      await h.close();
    }
  });
});
