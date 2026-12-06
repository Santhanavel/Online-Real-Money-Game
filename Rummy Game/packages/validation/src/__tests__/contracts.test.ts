import {
  parseClientWsMessage,
  parseGameActionEnvelope,
  validateServerRoomEvent,
} from '../contracts';

describe('@royaldeck/validation contracts', () => {
  test('validates client WS messages and rejects invalid payloads', () => {
    const msg = parseClientWsMessage({
      type: 'game:action',
      tableId: 'tbl_123',
      actionId: 'act_1',
      expectedVersion: 3,
      action: { type: 'draw', source: 'closed' },
    });
    expect(msg.type).toBe('game:action');

    expect(() =>
      parseClientWsMessage({
        type: 'game:action',
        tableId: 'tbl_123',
        actionId: 'act_1',
        expectedVersion: -1,
        action: { type: 'draw', source: 'closed' },
      }),
    ).toThrow();
  });

  test('validates game action envelope and server room event', () => {
    const env = parseGameActionEnvelope({
      actionId: 'act_2',
      expectedVersion: 0,
      action: { type: 'split_vote', accept: true },
    });
    expect(env.action.type).toBe('split_vote');

    const evt = validateServerRoomEvent({
      type: 'turn_started',
      tableId: 'tbl_123',
      version: 4,
      timestamp: Date.now(),
      payload: { activePlayerId: 'usr_1' },
    });
    expect(evt.type).toBe('turn_started');
  });
});
