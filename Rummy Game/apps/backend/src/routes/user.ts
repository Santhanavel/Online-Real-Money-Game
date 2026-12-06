import { Router } from 'express';
import { z } from 'zod';
import { AuthedRequest, requireAuth } from '../middleware/auth';
import { prisma } from '../prisma';

export const userRouter = Router();
userRouter.use(requireAuth);

userRouter.get('/summary', async (req: AuthedRequest, res) => {
  const user = await prisma.user.findUnique({ where: { id: req.user!.userId } });
  if (!user) {
    res.status(404).json({ error: 'User not found' });
    return;
  }
  res.json({ user });
});

userRouter.patch('/profile', async (req: AuthedRequest, res) => {
  const schema = z.object({
    displayName: z.string().min(2).max(24).optional(),
    email: z.string().email().optional().or(z.literal('')),
    avatarId: z.number().int().min(0).max(5).optional(),
    language: z.enum(['en', 'hi', 'ta', 'kn', 'te', 'ml']).optional(),
  });
  const parsed = schema.safeParse(req.body);
  if (!parsed.success) {
    res.status(400).json({ error: parsed.error.issues[0].message });
    return;
  }
  const updated = await prisma.user.update({
    where: { id: req.user!.userId },
    data: {
      ...(parsed.data.displayName ? { displayName: parsed.data.displayName } : {}),
      ...(parsed.data.email !== undefined ? { email: parsed.data.email || null } : {}),
      ...(parsed.data.avatarId !== undefined ? { avatarId: parsed.data.avatarId } : {}),
      ...(parsed.data.language ? { language: parsed.data.language } : {}),
    },
  });
  res.json({ user: updated });
});

userRouter.patch('/responsible-gaming', async (req: AuthedRequest, res) => {
  const schema = z.object({ dailyPlayLimit: z.number().int().min(0).nullable() });
  const parsed = schema.safeParse(req.body);
  if (!parsed.success) {
    res.status(400).json({ error: 'Invalid limit' });
    return;
  }
  const updated = await prisma.user.update({
    where: { id: req.user!.userId },
    data: { dailyPlayLimit: parsed.data.dailyPlayLimit },
  });
  res.json({ user: updated });
});

userRouter.post('/daily-reward', async (req: AuthedRequest, res) => {
  const userId = req.user!.userId;
  const result = await prisma.$transaction(async (tx) => {
    const user = await tx.user.findUniqueOrThrow({ where: { id: userId } });
    const reward = 1000;
    const updated = await tx.user.update({
      where: { id: userId },
      data: { chips: user.chips + reward },
    });
    await tx.walletTransaction.create({
      data: {
        userId,
        type: 'DAILY_CLAIM',
        amount: reward,
        balanceAfter: updated.chips,
        description: 'Daily Login Reward Claimed',
      },
    });
    return updated;
  });
  res.json({ user: result, reward: 1000 });
});

userRouter.post('/add-chips', async (req: AuthedRequest, res) => {
  const schema = z.object({ amount: z.number().int().min(100).max(100000) });
  const parsed = schema.safeParse(req.body);
  if (!parsed.success) {
    res.status(400).json({ error: 'Invalid chip pack amount' });
    return;
  }
  const userId = req.user!.userId;
  const updated = await prisma.$transaction(async (tx) => {
    const u = await tx.user.findUniqueOrThrow({ where: { id: userId } });
    const next = await tx.user.update({
      where: { id: userId },
      data: { chips: u.chips + parsed.data.amount },
    });
    await tx.walletTransaction.create({
      data: {
        userId,
        type: 'DAILY_CLAIM',
        amount: parsed.data.amount,
        balanceAfter: next.chips,
        description: `Practice Chips Top-Up (+${parsed.data.amount})`,
      },
    });
    return next;
  });
  res.json({ user: updated });
});

userRouter.get('/transactions', async (req: AuthedRequest, res) => {
  const transactions = await prisma.walletTransaction.findMany({
    where: { userId: req.user!.userId },
    orderBy: { createdAt: 'desc' },
    take: 50,
  });
  res.json({ transactions });
});

userRouter.get('/history', async (req: AuthedRequest, res) => {
  const seats = await prisma.tableSeat.findMany({
    where: { userId: req.user!.userId },
    select: { tableId: true },
  });
  const tableIds = seats.map((s) => s.tableId);
  const history = await prisma.gameHistory.findMany({
    where: { tableId: { in: tableIds } },
    orderBy: { createdAt: 'desc' },
    take: 30,
  });
  res.json({ history });
});

userRouter.get('/notifications', async (req: AuthedRequest, res) => {
  const notifications = await prisma.notification.findMany({
    where: { userId: req.user!.userId },
    orderBy: { createdAt: 'desc' },
    take: 30,
  });
  res.json({ notifications });
});

userRouter.post('/notifications/:id/read', async (req: AuthedRequest, res) => {
  await prisma.notification.updateMany({
    where: { id: String(req.params.id), userId: req.user!.userId },
    data: { isRead: true },
  });
  res.json({ success: true });
});

userRouter.get('/tickets', async (req: AuthedRequest, res) => {
  const tickets = await prisma.supportTicket.findMany({
    where: { userId: req.user!.userId },
    orderBy: { createdAt: 'desc' },
  });
  res.json({ tickets });
});

userRouter.post('/tickets', async (req: AuthedRequest, res) => {
  const schema = z.object({
    subject: z.string().min(3).max(100),
    category: z.string().min(2).max(40),
    message: z.string().min(5).max(1000),
  });
  const parsed = schema.safeParse(req.body);
  if (!parsed.success) {
    res.status(400).json({ error: parsed.error.issues[0].message });
    return;
  }
  const ticket = await prisma.supportTicket.create({
    data: { userId: req.user!.userId, ...parsed.data },
  });
  res.status(201).json({ ticket });
});
