import http from 'node:http';
import cors from 'cors';
import express, { type Express } from 'express';
import rateLimit from 'express-rate-limit';
import { env, validateProductionEnv, type FeatureFlags } from './config/env';
import { logger } from './config/logger';
import { createPgDatabaseHandle, runMigrations, type DatabaseHandle } from './db/client';
import { errorHandler, notFoundHandler } from './middleware/errorHandler';
import { createAdminRouter } from './routes/admin';
import { createAuthRouter } from './routes/auth';
import { createComplianceRouter } from './routes/compliance';
import { healthRouter } from './routes/health';
import { createSocialRouter } from './routes/social';
import { createTablesRouter } from './routes/tables';
import { createWalletRouter } from './routes/wallet';
import { ComplianceService } from './services/complianceService';
import { createCoordStore, type CoordStore } from './services/coordStore';
import { DepositService } from './services/depositService';
import { GameRoomManager, type RoomTimerConfig } from './services/gameRoomManager';
import { InvitationService } from './services/invitationService';
import { MatchmakingService } from './services/matchmakingService';
import { SocialService } from './services/socialService';
import { UserHub } from './services/userHub';
import { SandboxPaymentProvider } from './services/paymentProvider';
import { SettlementService } from './services/settlementService';
import { WalletService } from './services/walletService';
import { WithdrawalService } from './services/withdrawalService';
import { attachWebSocketServer } from './ws/socketServer';

export interface AppDependencies {
  db?: DatabaseHandle;
  features?: FeatureFlags;
  coordStore?: CoordStore;
  timerConfig?: RoomTimerConfig;
  workerId?: string;
  inviteTtlMs?: number;
  matchmakingPartialAfterMs?: number;
  matchmakingSweepMs?: number;
}

export function createApp(deps: AppDependencies = {}): {
  app: Express;
  db: DatabaseHandle;
  coordStore: CoordStore;
  walletService: WalletService;
  depositService: DepositService;
  withdrawalService: WithdrawalService;
  settlementService: SettlementService;
  complianceService: ComplianceService;
  roomManager: GameRoomManager;
  userHub: UserHub;
  social: SocialService;
  invitations: InvitationService;
  matchmaking: MatchmakingService;
} {
  const db = deps.db ?? createPgDatabaseHandle();
  const features = deps.features ?? env.features;
  const coordStore = deps.coordStore ?? createCoordStore(env.redisUrl);

  const walletService = new WalletService(db);
  const complianceService = new ComplianceService(db);
  const paymentProvider = new SandboxPaymentProvider();
  const depositService = new DepositService(
    db,
    walletService,
    paymentProvider,
    complianceService,
    features,
  );
  const withdrawalService = new WithdrawalService(
    db,
    walletService,
    complianceService,
    features,
  );
  const settlementService = new SettlementService(db, walletService, features);
  const roomManager = new GameRoomManager(db, walletService, settlementService, {
    coordStore,
    workerId: deps.workerId ?? env.workerId,
    timerConfig: deps.timerConfig ?? { enableTimers: true },
  });
  const userHub = new UserHub();
  const social = new SocialService(db, userHub, roomManager);
  const invitations = new InvitationService(db, userHub, roomManager, social, features, {
    inviteTtlMs: deps.inviteTtlMs ?? env.inviteTtlSeconds * 1000,
    platformFeeBps: env.platformFeeBps,
  });
  const matchmaking = new MatchmakingService(db, userHub, roomManager, social, features, {
    platformFeeBps: env.platformFeeBps,
    partialMatchAfterMs: deps.matchmakingPartialAfterMs ?? env.matchmakingPartialAfterSeconds * 1000,
    sweepIntervalMs: deps.matchmakingSweepMs ?? 2_000,
  });

  const app = express();
  app.use(
    cors({
      origin: env.corsOrigins.includes('*') ? true : env.corsOrigins,
    }),
  );
  app.use(
    rateLimit({
      windowMs: 60_000,
      max: 300,
      standardHeaders: true,
      legacyHeaders: false,
    }),
  );
  app.use(
    express.json({
      verify: (req, _res, buf) => {
        (req as express.Request & { rawBody?: string }).rawBody = buf.toString('utf8');
      },
    }),
  );

  app.use(healthRouter);
  app.get('/ready', async (_req, res) => {
    try {
      await db.query('SELECT 1');
      res.status(200).json({ ready: true, workerId: roomManager.getWorkerId() });
    } catch {
      res.status(503).json({ ready: false });
    }
  });
  app.use(createAuthRouter(db, env.sandboxMode, coordStore));
  app.use(createWalletRouter(walletService, depositService, withdrawalService));
  app.use(createComplianceRouter(db, complianceService, features));
  app.use(createTablesRouter(db, roomManager, features, env.platformFeeBps, invitations));
  app.use(createSocialRouter(social, invitations, matchmaking, roomManager));
  app.use(createAdminRouter(db, withdrawalService, complianceService));

  app.use(notFoundHandler);
  app.use(errorHandler);

  return {
    app,
    db,
    coordStore,
    walletService,
    depositService,
    withdrawalService,
    settlementService,
    complianceService,
    roomManager,
    userHub,
    social,
    invitations,
    matchmaking,
  };
}

if (require.main === module) {
  validateProductionEnv(env);
  // DATABASE_URL=memory runs on an in-memory Postgres (pg-mem): no install needed, data resets on restart.
  let memDb: DatabaseHandle | undefined;
  if (env.databaseUrl === 'memory') {
    // eslint-disable-next-line @typescript-eslint/no-var-requires
    const { newDb } = require('pg-mem') as typeof import('pg-mem');
    const pg = newDb({ autoCreateForeignKeyIndices: true }).adapters.createPg();
    memDb = createPgDatabaseHandle(new pg.Pool(), true);
    logger.warn('Using in-memory database: all data is lost when the server stops');
  }
  const { app, db, roomManager, coordStore, userHub, invitations, matchmaking } = createApp({ db: memDb });
  runMigrations(db)
    .then(async () => {
      await roomManager.recoverRoomsFromStore();
      const server = http.createServer(app);
      const wss = attachWebSocketServer(server, roomManager, userHub);
      server.listen(env.port, '0.0.0.0', () => {
        logger.info(
          { port: env.port, wsPath: env.wsPath, workerId: roomManager.getWorkerId() },
          'RoyalDeck backend listening',
        );
      });

      const gracefulShutdown = async (signal: string) => {
        logger.info({ signal }, 'Shutting down gracefully');
        roomManager.shutdown();
        invitations.shutdown();
        matchmaking.shutdown();
        wss.close();
        server.close(async () => {
          if (coordStore.close) {
            await coordStore.close();
          }
          await db.close();
          process.exit(0);
        });
      };

      process.on('SIGTERM', () => void gracefulShutdown('SIGTERM'));
      process.on('SIGINT', () => void gracefulShutdown('SIGINT'));
    })
    .catch(err => {
      logger.error({ err }, 'Failed to run migrations on startup');
      process.exit(1);
    });
}
