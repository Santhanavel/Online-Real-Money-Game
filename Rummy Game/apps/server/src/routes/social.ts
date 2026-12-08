import { PoolModeSchema } from '@royaldeck/validation';
import { Router } from 'express';
import { z } from 'zod';
import { requireAuth, type AuthenticatedRequest } from '../middleware/auth';
import type { GameRoomManager } from '../services/gameRoomManager';
import type { InvitationService } from '../services/invitationService';
import type { MatchmakingService } from '../services/matchmakingService';
import type { SocialService } from '../services/socialService';

const tableConfigSchema = z.object({
  mode: PoolModeSchema,
  maxPlayers: z.union([z.literal(2), z.literal(6)]),
  entryFeePaise: z.number().int().min(0),
});

type Handler = (req: AuthenticatedRequest) => Promise<unknown> | unknown;

export function createSocialRouter(
  social: SocialService,
  invitations: InvitationService,
  matchmaking: MatchmakingService,
  roomManager: GameRoomManager,
): Router {
  const router = Router();
  const route = (handler: Handler, status = 200) =>
    async (req: AuthenticatedRequest, res: import('express').Response, next: import('express').NextFunction) => {
      try {
        res.status(status).json(await handler(req));
      } catch (err) {
        next(err);
      }
    };
  const me = (req: AuthenticatedRequest) => req.auth!.userId;
  const param = (req: AuthenticatedRequest, name: string) => String(req.params[name]);

  // ----- identity -----
  router.get('/social/me', requireAuth, route(req => social.ensureIdentity(me(req))));
  router.post(
    '/social/me',
    requireAuth,
    route(req => {
      const body = z
        .object({ username: z.string().optional(), isBusy: z.boolean().optional() })
        .parse(req.body);
      return social.updateMe(me(req), body);
    }),
  );

  // ----- search & friends -----
  router.get(
    '/social/search',
    requireAuth,
    route(async req => ({ results: await social.search(me(req), String(req.query.q ?? '')) })),
  );
  router.get('/social/friends', requireAuth, route(async req => ({ friends: await social.listFriends(me(req)) })));
  router.delete('/social/friends/:userId', requireAuth, route(req => social.removeFriend(me(req), param(req, 'userId'))));
  router.get('/social/friend-requests', requireAuth, route(req => social.listRequests(me(req))));
  router.post(
    '/social/friend-requests',
    requireAuth,
    route(req => social.sendRequest(me(req), z.object({ toUserId: z.string().min(1) }).parse(req.body).toUserId), 201),
  );
  for (const action of ['accept', 'reject', 'cancel'] as const) {
    router.post(
      `/social/friend-requests/:id/${action}`,
      requireAuth,
      route(req => social.respond(param(req, 'id'), me(req), action)),
    );
  }
  router.get('/social/blocks', requireAuth, route(async req => ({ blocked: await social.listBlocked(me(req)) })));
  router.post(
    '/social/blocks',
    requireAuth,
    route(req =>
      social.block(me(req), z.object({ userId: z.string().min(1) }).parse(req.body).userId, (a, b) =>
        invitations.revokeBetween(a, b),
      ),
    ),
  );
  router.delete('/social/blocks/:userId', requireAuth, route(req => social.unblock(me(req), param(req, 'userId'))));
  router.get('/social/recent', requireAuth, route(async req => ({ players: await social.listRecent(me(req)) })));

  // ----- play with friends -----
  router.post(
    '/social/tables',
    requireAuth,
    route(async req => ({ state: await invitations.createFriendTable(me(req), tableConfigSchema.parse(req.body)) }), 201),
  );
  router.get('/social/tables/:id/invitations', requireAuth, route(req => invitations.hostSummary(me(req), param(req, 'id'))));
  router.post(
    '/social/tables/:id/invitations',
    requireAuth,
    route(req =>
      invitations.invite(
        me(req),
        param(req, 'id'),
        z.object({ friendIds: z.array(z.string().min(1)).min(1).max(5) }).parse(req.body).friendIds,
      ),
    ),
  );
  router.get('/social/invitations', requireAuth, route(async req => ({ invitations: await invitations.incomingFor(me(req)) })));
  router.post('/social/invitations/:id/accept', requireAuth, route(req => invitations.accept(me(req), { invitationId: param(req, 'id') })));
  router.post('/social/invitations/:id/reject', requireAuth, route(req => invitations.reject(me(req), { invitationId: param(req, 'id') })));
  router.post('/social/invitations/:id/revoke', requireAuth, route(req => invitations.revoke(me(req), param(req, 'id'))));
  router.post('/social/invite-links/:token/accept', requireAuth, route(req => invitations.accept(me(req), { token: param(req, 'token') })));
  router.post('/social/invite-links/:token/reject', requireAuth, route(req => invitations.reject(me(req), { token: param(req, 'token') })));

  // ----- auto matchmaking -----
  router.post('/matchmaking/queue', requireAuth, route(req => matchmaking.enqueue(me(req), tableConfigSchema.parse(req.body))));
  router.get('/matchmaking/queue', requireAuth, route(req => matchmaking.status(me(req))));
  router.delete('/matchmaking/queue', requireAuth, route(req => matchmaking.cancel(me(req))));

  // ----- reconnection -----
  router.get(
    '/me/active-table',
    requireAuth,
    route(req => {
      const room = roomManager.findActiveRoomForUser(me(req));
      if (!room) return { active: null };
      const c = room.state.config;
      return {
        active: {
          tableId: c.tableId,
          mode: c.mode,
          maxPlayers: c.maxPlayers,
          entryFeePaise: c.entryFee,
          phase: room.state.phase,
          isFriendTable: Boolean(c.isFriendTable),
        },
      };
    }),
  );

  return router;
}
