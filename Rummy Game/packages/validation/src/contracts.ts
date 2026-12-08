import { z } from 'zod';

export const PoolModeSchema = z.enum(['pool_61', 'pool_101', 'pool_201', 'pool_241']);

export const CardSuitSchema = z.enum(['spades', 'hearts', 'diamonds', 'clubs', 'joker']);
export const CardRankSchema = z.enum([
  'A', '2', '3', '4', '5', '6', '7', '8', '9', '10', 'J', 'Q', 'K', 'PJ',
]);

export const CardSchema = z.object({
  id: z.string().min(1).max(64),
  suit: CardSuitSchema,
  rank: CardRankSchema,
  deckIndex: z.union([z.literal(0), z.literal(1)]),
  isPrintedJoker: z.boolean(),
});

export const MeldGroupInputSchema = z.object({
  id: z.string().min(1).max(64),
  cards: z.array(CardSchema).min(1).max(14),
});

export const DrawActionSchema = z.object({
  type: z.literal('draw'),
  source: z.enum(['closed', 'open']),
});

export const DiscardActionSchema = z.object({
  type: z.literal('discard'),
  cardId: z.string().min(1).max(64),
});

export const DropActionSchema = z.object({
  type: z.literal('drop'),
});

export const DeclareActionSchema = z.object({
  type: z.literal('declare'),
  groups: z.array(MeldGroupInputSchema).min(1).max(13),
  closingDiscardId: z.string().min(1).max(64).optional(),
});

/** After a valid declaration: the other players submit their arranged groups. */
export const SubmitGroupsActionSchema = z.object({
  type: z.literal('submit_groups'),
  groups: z.array(MeldGroupInputSchema).min(1).max(13),
});

export const RejoinActionSchema = z.object({
  type: z.literal('rejoin'),
});

export const SplitVoteActionSchema = z.object({
  type: z.literal('split_vote'),
  accept: z.boolean(),
});

export const ReadyActionSchema = z.object({
  type: z.literal('ready'),
  ready: z.boolean().default(true),
});

export const LeaveActionSchema = z.object({
  type: z.literal('leave'),
});

export const ClientActionSchema = z.discriminatedUnion('type', [
  DrawActionSchema,
  DiscardActionSchema,
  DropActionSchema,
  DeclareActionSchema,
  SubmitGroupsActionSchema,
  RejoinActionSchema,
  SplitVoteActionSchema,
  ReadyActionSchema,
  LeaveActionSchema,
]);

export type ClientAction = z.infer<typeof ClientActionSchema>;

export const GameActionEnvelopeSchema = z.object({
  actionId: z.string().min(1).max(128),
  expectedVersion: z.number().int().nonnegative(),
  action: ClientActionSchema,
});

export type GameActionEnvelope = z.infer<typeof GameActionEnvelopeSchema>;

export const ClientWsMessageSchema = z.discriminatedUnion('type', [
  z.object({
    type: z.literal('ping'),
    ts: z.number().int().nonnegative(),
  }),
  z.object({
    type: z.literal('room:subscribe'),
    tableId: z.string().min(1).max(128),
    lastVersion: z.number().int().nonnegative().optional(),
  }),
  z.object({
    type: z.literal('room:unsubscribe'),
    tableId: z.string().min(1).max(128),
  }),
  z.object({
    type: z.literal('game:action'),
    tableId: z.string().min(1).max(128),
    actionId: z.string().min(1).max(128),
    expectedVersion: z.number().int().nonnegative(),
    action: ClientActionSchema,
  }),
]);

export type ClientWsMessage = z.infer<typeof ClientWsMessageSchema>;

export const ServerEventTypeSchema = z.enum([
  'player_joined',
  'player_left',
  'room_state',
  'toss_result',
  'cards_dealt',
  'turn_started',
  'card_drawn',
  'card_discarded',
  'player_dropped',
  'declaration_result',
  'deal_completed',
  'scoreboard_updated',
  'next_deal_started',
  'match_completed',
  'player_reconnected',
]);

export type ServerEventType = z.infer<typeof ServerEventTypeSchema>;

export const ServerRoomEventSchema = z.object({
  type: ServerEventTypeSchema,
  tableId: z.string().min(1),
  version: z.number().int().nonnegative(),
  timestamp: z.number().int().nonnegative(),
  payload: z.record(z.string(), z.unknown()),
});

export type ServerRoomEvent = z.infer<typeof ServerRoomEventSchema>;

export const ActionAckSchema = z.object({
  type: z.literal('game:action_ack'),
  tableId: z.string().min(1),
  actionId: z.string().min(1),
  ok: z.boolean(),
  version: z.number().int().nonnegative().optional(),
  duplicate: z.boolean().optional(),
  error: z
    .object({
      code: z.string(),
      message: z.string(),
    })
    .optional(),
});

export type ActionAck = z.infer<typeof ActionAckSchema>;

export function parseClientWsMessage(raw: unknown): ClientWsMessage {
  return ClientWsMessageSchema.parse(raw);
}

export function parseGameActionEnvelope(raw: unknown): GameActionEnvelope {
  return GameActionEnvelopeSchema.parse(raw);
}

export function validateServerRoomEvent(raw: unknown): ServerRoomEvent {
  return ServerRoomEventSchema.parse(raw);
}
