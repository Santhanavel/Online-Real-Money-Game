import { Router } from 'express';
import { z } from 'zod';
import { requireAuth, AuthedRequest, signToken } from '../middleware/auth';
import { prisma } from '../prisma';

export const authRouter = Router();

const phoneSchema = z.object({ phone: z.string().regex(/^\d{10}$/, '10-digit phone number required') });
const verifySchema = z.object({
  phone: z.string().regex(/^\d{10}$/),
  code: z.string().length(4),
  displayName: z.string().min(2).max(24).optional(),
});

authRouter.post('/request-otp', async (req, res) => {
  const parsed = phoneSchema.safeParse(req.body);
  if (!parsed.success) {
    res.status(400).json({ error: parsed.error.issues[0].message });
    return;
  }
  // In development/demo, deterministic or random 4-digit OTP (always 1234 in test/dev or logged)
  const code = process.env.NODE_ENV === 'production' ? String(Math.floor(1000 + Math.random() * 9000)) : '1234';
  await prisma.otpSession.create({
    data: {
      phone: parsed.data.phone,
      code,
      expiresAt: new Date(Date.now() + 5 * 60 * 1000),
    },
  });
  res.json({
    success: true,
    message: 'OTP sent',
    devOtp: process.env.NODE_ENV !== 'production' ? code : undefined,
  });
});

authRouter.post('/verify-otp', async (req, res) => {
  const parsed = verifySchema.safeParse(req.body);
  if (!parsed.success) {
    res.status(400).json({ error: 'Invalid phone or OTP format' });
    return;
  }
  const { phone, code, displayName } = parsed.data;
  const session = await prisma.otpSession.findFirst({
    where: { phone, code, verified: false, expiresAt: { gt: new Date() } },
    orderBy: { createdAt: 'desc' },
  });
  if (!session) {
    res.status(400).json({ error: 'Invalid or expired OTP' });
    return;
  }
  await prisma.otpSession.update({ where: { id: session.id }, data: { verified: true } });

  let user = await prisma.user.findUnique({ where: { phone } });
  let isNewUser = false;
  if (!user) {
    isNewUser = true;
    user = await prisma.$transaction(async (tx) => {
      const created = await tx.user.create({
        data: {
          phone,
          username: `player_${phone.slice(-4)}_${Date.now().toString(36).slice(-3)}`,
          displayName: displayName ?? `Player ${phone.slice(-4)}`,
          chips: 10000,
          bonusChips: 500,
          avatarId: Math.floor(Math.random() * 6),
        },
      });
      await tx.walletTransaction.create({
        data: {
          userId: created.id,
          type: 'BONUS',
          amount: 10000,
          balanceAfter: 10000,
          description: 'Welcome practice chips',
        },
      });
      await tx.notification.create({
        data: {
          userId: created.id,
          title: 'Welcome to CardCulture!',
          body: 'You received 10,000 practice chips to start playing.',
          channel: 'GKCDefault',
        },
      });
      return created;
    });
  }

  if (user.isBlocked) {
    res.status(403).json({ error: 'Account is blocked' });
    return;
  }

  const token = signToken({ userId: user.id, username: user.username, isAdmin: user.isAdmin });
  res.json({ token, user, isNewUser });
});

authRouter.post('/guest', async (req, res) => {
  const suffix = Math.random().toString(36).substring(2, 7).toUpperCase();
  const user = await prisma.$transaction(async (tx) => {
    const created = await tx.user.create({
      data: {
        username: `guest_${suffix.toLowerCase()}`,
        displayName: `Guest_${suffix}`,
        isGuest: true,
        chips: 10000,
        bonusChips: 500,
        avatarId: Math.floor(Math.random() * 6),
      },
    });
    await tx.walletTransaction.create({
      data: {
        userId: created.id,
        type: 'BONUS',
        amount: 10000,
        balanceAfter: 10000,
        description: 'Guest starter chips',
      },
    });
    return created;
  });

  const token = signToken({ userId: user.id, username: user.username, isAdmin: false });
  res.json({ token, user, isNewUser: true });
});

authRouter.get('/session', requireAuth, async (req: AuthedRequest, res) => {
  const user = await prisma.user.findUnique({ where: { id: req.user!.userId } });
  if (!user || user.isBlocked) {
    res.status(401).json({ error: 'Session invalid' });
    return;
  }
  res.json({ user });
});
