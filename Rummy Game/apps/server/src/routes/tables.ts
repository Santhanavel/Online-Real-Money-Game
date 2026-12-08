import { PoolModeSchema } from '@royaldeck/validation';
import { Router } from 'express';
import { z } from 'zod';
import type { FeatureFlags } from '../config/env';
import { evaluateCashGameEligibility } from '../config/jurisdiction';
import type { DatabaseHandle } from '../db/client';
import { requireAuth, type AuthenticatedRequest } from '../middleware/auth';
import { HttpError } from '../middleware/errorHandler';
import type { GameRoomManager } from '../services/gameRoomManager';
import type { InvitationService } from '../services/invitationService';

const joinSchema = z.object({
  mode: PoolModeSchema,
  maxPlayers: z.union([z.literal(2), z.literal(6)]),
  entryFeePaise: z.number().int().min(0),
});

const privateTableSchema = z.object({
  action: z.enum(['create', 'join']),
  mode: PoolModeSchema.optional(),
  maxPlayers: z.union([z.literal(2), z.literal(6)]).optional(),
  entryFeePaise: z.number().int().min(0).optional(),
  inviteCode: z.string().min(4).max(12).optional(),
});

const actionSchema = z.object({
  action: z.enum(['draw_closed', 'draw_open', 'discard', 'drop', 'declare', 'rejoin', 'split', 'ready', 'leave']),
  cardId: z.string().optional(),
  groups: z.array(z.object({ id: z.string(), cards: z.array(z.any()) })).optional(),
  acceptSplit: z.boolean().optional(),
  ready: z.boolean().optional(),
  actionId: z.string().optional(),
  expectedVersion: z.number().int().nonnegative().optional(),
});

export function createTablesRouter(
  db: DatabaseHandle,
  roomManager: GameRoomManager,
  features: FeatureFlags,
  platformFeeBps: number,
  invitations?: InvitationService,
): Router {
  const router = Router();

  async function assertEligibility(userId: string, entryFeePaise: number) {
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

  router.get('/tables', requireAuth, (_req, res) => {
    res.status(200).json({ tables: roomManager.listPublicTables() });
  });

  router.post('/tables/join', requireAuth, async (req: AuthenticatedRequest, res, next) => {
    try {
      const body = joinSchema.parse(req.body);
      const displayName = await assertEligibility(req.auth!.userId, body.entryFeePaise);
      const room = await roomManager.findOrCreatePublicTable({
        mode: body.mode,
        maxPlayers: body.maxPlayers,
        entryFeePaise: body.entryFeePaise,
        platformFeeBps: body.entryFeePaise > 0 ? platformFeeBps : 0,
      });
      const state = await roomManager.joinTable({
        tableId: room.state.config.tableId,
        userId: req.auth!.userId,
        displayName,
      });
      res.status(200).json({ state });
    } catch (err) {
      next(err);
    }
  });

  router.post('/tables/private', requireAuth, async (req: AuthenticatedRequest, res, next) => {
    try {
      const body = privateTableSchema.parse(req.body);
      if (body.action === 'create') {
        const entryFee = body.entryFeePaise ?? 0;
        const displayName = await assertEligibility(req.auth!.userId, entryFee);
        const room = await roomManager.createTable({
          mode: body.mode ?? 'pool_101',
          maxPlayers: body.maxPlayers ?? 2,
          entryFeePaise: entryFee,
          platformFeeBps: entryFee > 0 ? platformFeeBps : 0,
          isPrivate: true,
        });
        const state = await roomManager.joinTable({
          tableId: room.state.config.tableId,
          userId: req.auth!.userId,
          displayName,
        });
        res.status(201).json({ state });
        return;
      }

      if (!body.inviteCode) {
        throw new HttpError(400, 'inviteCode required');
      }
      const room = roomManager.findByInviteCode(body.inviteCode);
      if (room.state.phase !== 'waiting_room' && !roomManager.isUserInRoom(room.state.config.tableId, req.auth!.userId)) {
        throw new HttpError(409, room.state.phase === 'cancelled' ? 'Table is closed' : 'The game has already started');
      }
      if (invitations) await invitations.assertRoomCodeAccess(room, req.auth!.userId);
      const displayName = await assertEligibility(
        req.auth!.userId,
        room.state.config.entryFee,
      );
      const state = await roomManager.joinTable({
        tableId: room.state.config.tableId,
        userId: req.auth!.userId,
        displayName,
        exclusive: true,
      });
      if (invitations && room.state.config.isFriendTable) {
        await invitations.markJoinedByCode(room.state.config.tableId, req.auth!.userId);
      }
      res.status(200).json({ state });
    } catch (err) {
      next(err);
    }
  });

  router.get('/tables/:id/state', requireAuth, (req: AuthenticatedRequest, res, next) => {
    try {
      const state = roomManager.getSanitizedStateForPlayer(
        String(req.params.id),
        req.auth!.userId,
      );
      res.status(200).json({ state });
    } catch (err) {
      next(err);
    }
  });

  router.post(
    '/tables/:id/action',
    requireAuth,
    async (req: AuthenticatedRequest, res, next) => {
      try {
        const tableId = String(req.params.id);
        const userId = req.auth!.userId;
        const body = actionSchema.parse(req.body);

        if (body.actionId && body.expectedVersion !== undefined) {
          let mappedAction:
            | { type: 'draw'; source: 'closed' | 'open' }
            | { type: 'discard'; cardId: string }
            | { type: 'drop' }
            | { type: 'declare'; groups: { id: string; cards: any[] }[]; closingDiscardId?: string }
            | { type: 'rejoin' }
            | { type: 'split_vote'; accept: boolean }
            | { type: 'ready'; ready: boolean }
            | { type: 'leave' };

          if (body.action === 'draw_closed') {
            mappedAction = { type: 'draw', source: 'closed' };
          } else if (body.action === 'draw_open') {
            mappedAction = { type: 'draw', source: 'open' };
          } else if (body.action === 'discard') {
            if (!body.cardId) throw new HttpError(400, 'cardId required');
            mappedAction = { type: 'discard', cardId: body.cardId };
          } else if (body.action === 'drop') {
            mappedAction = { type: 'drop' };
          } else if (body.action === 'declare') {
            mappedAction = {
              type: 'declare',
              groups: body.groups ?? [],
              closingDiscardId: body.cardId,
            };
          } else if (body.action === 'rejoin') {
            mappedAction = { type: 'rejoin' };
          } else if (body.action === 'split') {
            mappedAction = { type: 'split_vote', accept: Boolean(body.acceptSplit) };
          } else if (body.action === 'ready') {
            mappedAction = { type: 'ready', ready: body.ready ?? true };
          } else {
            mappedAction = { type: 'leave' };
          }

          const { ack, state } = await roomManager.processClientAction(tableId, userId, {
            actionId: body.actionId,
            expectedVersion: body.expectedVersion,
            action: mappedAction,
          });
          res.status(200).json({ ack, state });
          return;
        }

        if (body.action === 'draw_closed') {
          roomManager.drawCard(tableId, userId, 'closed');
        } else if (body.action === 'draw_open') {
          roomManager.drawCard(tableId, userId, 'open');
        } else if (body.action === 'discard') {
          if (!body.cardId) throw new HttpError(400, 'cardId required');
          roomManager.discardCard(tableId, userId, body.cardId);
        } else if (body.action === 'drop') {
          await roomManager.dropPlayer(tableId, userId);
        } else if (body.action === 'declare') {
          await roomManager.declareHand(tableId, userId, body.groups ?? [], body.cardId);
        } else if (body.action === 'rejoin') {
          await roomManager.rejoinPlayer(tableId, userId);
        } else if (body.action === 'split') {
          await roomManager.votePrizeSplit(tableId, userId, Boolean(body.acceptSplit));
        } else if (body.action === 'ready') {
          await roomManager.setPlayerReady(tableId, userId, body.ready ?? true);
        } else if (body.action === 'leave') {
          await roomManager.leaveTable(tableId, userId);
        }

        const state = roomManager.getSanitizedStateForPlayer(tableId, userId);
        res.status(200).json({ state });
      } catch (err) {
        next(err);
      }
    },
  );

  router.post('/tables/:id/bots', requireAuth, async (req: AuthenticatedRequest, res, next) => {
    try {
      const tableId = String(req.params.id);
      if (!roomManager.isUserInRoom(tableId, req.auth!.userId)) {
        throw new HttpError(403, 'Not seated at this table');
      }
      const count = typeof req.body?.count === 'number' ? req.body.count : undefined;
      await roomManager.addBotsToTable(tableId, count);
      const state = roomManager.getSanitizedStateForPlayer(tableId, req.auth!.userId);
      res.status(200).json({ state });
    } catch (err) {
      next(err);
    }
  });

  router.post('/tables/:id/leave', requireAuth, async (req: AuthenticatedRequest, res, next) => {
    try {
      const tableId = String(req.params.id);
      await roomManager.leaveTable(tableId, req.auth!.userId);
      res.status(200).json({ left: true });
    } catch (err) {
      next(err);
    }
  });

  return router;
}
