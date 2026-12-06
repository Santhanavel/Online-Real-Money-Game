import { Router } from 'express';
import { z } from 'zod';
import { AuthedRequest, requireAdmin, requireAuth } from '../middleware/auth';
import { prisma } from '../prisma';

export const lobbyRouter = Router();

lobbyRouter.get('/variants', async (_req, res) => {
  const variants = await prisma.gameVariant.findMany({
    orderBy: [{ variantType: 'asc' }, { maxPlayers: 'asc' }, { entryFee: 'asc' }],
  });
  res.json({ variants });
});

lobbyRouter.get('/joined-games', requireAuth, async (req: AuthedRequest, res) => {
  const seats = await prisma.tableSeat.findMany({
    where: {
      userId: req.user!.userId,
      table: { status: { lt: 11 } },
    },
    include: { table: { include: { variant: true, seats: true } } },
  });
  res.json({
    joinedGames: seats.map((s) => ({
      tableId: s.tableId,
      variantId: s.table.variantId,
      variantName: s.table.variant.name,
      status: s.table.status,
      playerCount: s.table.seats.length,
      maxPlayers: s.table.variant.maxPlayers,
    })),
  });
});

lobbyRouter.get('/admin/tables', requireAuth, requireAdmin, async (_req, res) => {
  const tables = await prisma.gameTable.findMany({
    include: { variant: true, seats: { include: { user: { select: { id: true, displayName: true } } } } },
    orderBy: { createdAt: 'desc' },
    take: 50,
  });
  res.json({ tables });
});

lobbyRouter.post('/admin/users/:id/chips', requireAuth, requireAdmin, async (req, res) => {
  const schema = z.object({ amount: z.number().int(), reason: z.string().min(2) });
  const parsed = schema.safeParse(req.body);
  if (!parsed.success) {
    res.status(400).json({ error: 'Invalid adjustment' });
    return;
  }
  const user = await prisma.$transaction(async (tx) => {
    const existing = await tx.user.findUniqueOrThrow({ where: { id: String(req.params.id) } });
    const nextChips = Math.max(0, existing.chips + parsed.data.amount);
    const updated = await tx.user.update({ where: { id: existing.id }, data: { chips: nextChips } });
    await tx.walletTransaction.create({
      data: {
        userId: existing.id,
        type: 'ADMIN_ADJUST',
        amount: parsed.data.amount,
        balanceAfter: nextChips,
        description: parsed.data.reason,
      },
    });
    return updated;
  });
  res.json({ user });
});
