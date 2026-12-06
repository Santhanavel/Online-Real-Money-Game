import http from 'node:http';
import type { AddressInfo } from 'node:net';
import { createApp } from '../server';

describe('GET /health', () => {
  test('returns 200 ok payload', async () => {
    const { app } = createApp();
    const server = http.createServer(app);

    await new Promise<void>(resolve => {
      server.listen(0, '127.0.0.1', () => resolve());
    });

    try {
      const address = server.address() as AddressInfo;
      const response = await fetch(`http://127.0.0.1:${address.port}/health`);
      const body = (await response.json()) as { status: string; service: string };

      expect(response.status).toBe(200);
      expect(body.status).toBe('ok');
      expect(body.service).toBe('royaldeck-backend');
    } finally {
      await new Promise<void>((resolve, reject) => {
        server.close(err => (err ? reject(err) : resolve()));
      });
    }
  });
});
