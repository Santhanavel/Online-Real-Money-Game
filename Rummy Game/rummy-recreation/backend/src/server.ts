import http from 'node:http';
import cors from 'cors';
import express, { type Express } from 'express';
import rateLimit from 'express-rate-limit';
import { env, type FeatureFlags } from './config/env';
import { logger } from './config/logger';
import { createPgDatabaseHandle, runMigrations, type DatabaseHandle } from './db/client';
import { errorHandler, notFoundHandler } from './middleware/errorHandler';
import { createAdminRouter } from './routes/admin';
import { createAuthRouter } from './routes/auth';
import { createComplianceRouter } from './routes/compliance';
import { healthRouter } from './routes/health';
import { createTablesRouter } from './routes/tables';
import { createWalletRouter } from './routes/wallet';
import { ComplianceService } from './services/complianceService';
import { DepositService } from './services/depositService';
import { GameRoomManager } from './services/gameRoomManager';
import { SandboxPaymentProvider } from './services/paymentProvider';
import { SettlementService } from './services/settlementService';
import { WalletService } from './services/walletService';
import { WithdrawalService } from './services/withdrawalService';
import { attachWebSocketServer } from './ws/socketServer';

export interface AppDependencies {
  db?: DatabaseHandle;
  features?: FeatureFlags;
}

export function createApp(deps: AppDependencies = {}): {
  app: Express;
  db: DatabaseHandle;
  walletService: WalletService;
  depositService: DepositService;
  withdrawalService: WithdrawalService;
  settlementService: SettlementService;
  complianceService: ComplianceService;
  roomManager: GameRoomManager;
} {
  const db = deps.db ?? createPgDatabaseHandle();
  const features = deps.features ?? env.features;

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
  const roomManager = new GameRoomManager(db, walletService, settlementService);

  const app = express();
  app.use(cors());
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
  app.use(createAuthRouter(db, env.sandboxMode));
  app.use(createWalletRouter(walletService, depositService, withdrawalService));
  app.use(createComplianceRouter(db, complianceService, features));
  app.use(createTablesRouter(db, roomManager, features, env.platformFeeBps));
  app.use(createAdminRouter(db, withdrawalService, complianceService));

  app.use(notFoundHandler);
  app.use(errorHandler);

  return {
    app,
    db,
    walletService,
    depositService,
    withdrawalService,
    settlementService,
    complianceService,
    roomManager,
  };
}

if (require.main === module) {
  const { app, db, roomManager } = createApp();
  runMigrations(db)
    .then(() => {
      const server = http.createServer(app);
      attachWebSocketServer(server, roomManager);
      server.listen(env.port, () => {
        logger.info({ port: env.port, wsPath: env.wsPath }, 'RoyalDeck backend listening');
      });
    })
    .catch(err => {
      logger.error({ err }, 'Failed to run migrations on startup');
      process.exit(1);
    });
}
