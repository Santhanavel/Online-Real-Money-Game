import { PrismaClient } from '@prisma/client';

const prisma = new PrismaClient();

async function main() {
  const variants = [
    // Points Rummy (100)
    { id: 'pts-2p-1', variantType: 100, name: 'Points Rummy (2P - ₹1/pt)', maxPlayers: 2, pointValue: 1, entryFee: 80, maxScore: 80, dealCount: 1, cardsPerPlayer: 13, isPractice: true, isTurbo: false, turnTimerSec: 30, graceTimerSec: 15 },
    { id: 'pts-2p-5', variantType: 100, name: 'Points Rummy (2P - ₹5/pt)', maxPlayers: 2, pointValue: 5, entryFee: 400, maxScore: 80, dealCount: 1, cardsPerPlayer: 13, isPractice: true, isTurbo: true, turnTimerSec: 20, graceTimerSec: 10 },
    { id: 'pts-6p-1', variantType: 100, name: 'Points Rummy (6P - ₹1/pt)', maxPlayers: 6, pointValue: 1, entryFee: 80, maxScore: 80, dealCount: 1, cardsPerPlayer: 13, isPractice: true, isTurbo: false, turnTimerSec: 30, graceTimerSec: 15 },
    { id: 'pts10-2p-1', variantType: 100, name: '10-Card Points (2P)', maxPlayers: 2, pointValue: 1, entryFee: 60, maxScore: 60, dealCount: 1, cardsPerPlayer: 10, isPractice: true, isTurbo: true, turnTimerSec: 20, graceTimerSec: 10 },
    { id: 'pts10-6p-1', variantType: 100, name: '10-Card Points (6P)', maxPlayers: 6, pointValue: 1, entryFee: 60, maxScore: 60, dealCount: 1, cardsPerPlayer: 10, isPractice: true, isTurbo: true, turnTimerSec: 20, graceTimerSec: 10 },
    // Pool 101 (200)
    { id: 'pool101-2p-50', variantType: 200, name: '101 Pool (2P - 50 Chips)', maxPlayers: 2, pointValue: 1, entryFee: 50, maxScore: 80, dealCount: 1, cardsPerPlayer: 13, isPractice: true, isTurbo: false, turnTimerSec: 30, graceTimerSec: 15 },
    { id: 'pool101-6p-100', variantType: 200, name: '101 Pool (6P - 100 Chips)', maxPlayers: 6, pointValue: 1, entryFee: 100, maxScore: 80, dealCount: 1, cardsPerPlayer: 13, isPractice: true, isTurbo: false, turnTimerSec: 30, graceTimerSec: 15 },
    // Pool 201 (201)
    { id: 'pool201-2p-50', variantType: 201, name: '201 Pool (2P - 50 Chips)', maxPlayers: 2, pointValue: 1, entryFee: 50, maxScore: 80, dealCount: 1, cardsPerPlayer: 13, isPractice: true, isTurbo: false, turnTimerSec: 30, graceTimerSec: 15 },
    { id: 'pool201-6p-100', variantType: 201, name: '201 Pool (6P - 100 Chips)', maxPlayers: 6, pointValue: 1, entryFee: 100, maxScore: 80, dealCount: 1, cardsPerPlayer: 13, isPractice: true, isTurbo: false, turnTimerSec: 30, graceTimerSec: 15 },
    // Pool 61 (202)
    { id: 'pool61-2p-50', variantType: 202, name: '61 Pool (2P - 50 Chips)', maxPlayers: 2, pointValue: 1, entryFee: 50, maxScore: 61, dealCount: 1, cardsPerPlayer: 13, isPractice: true, isTurbo: true, turnTimerSec: 25, graceTimerSec: 10 },
    { id: 'pool61-6p-100', variantType: 202, name: '61 Pool (6P - 100 Chips)', maxPlayers: 6, pointValue: 1, entryFee: 100, maxScore: 61, dealCount: 1, cardsPerPlayer: 13, isPractice: true, isTurbo: true, turnTimerSec: 25, graceTimerSec: 10 },
    // Deals Rummy (300)
    { id: 'deals-2p-2d', variantType: 300, name: 'Deals Rummy (2P - Best of 2)', maxPlayers: 2, pointValue: 1, entryFee: 50, maxScore: 80, dealCount: 2, cardsPerPlayer: 13, isPractice: true, isTurbo: false, turnTimerSec: 30, graceTimerSec: 15 },
    { id: 'deals-6p-3d', variantType: 300, name: 'Deals Rummy (6P - Best of 3)', maxPlayers: 6, pointValue: 1, entryFee: 100, maxScore: 80, dealCount: 3, cardsPerPlayer: 13, isPractice: true, isTurbo: false, turnTimerSec: 30, graceTimerSec: 15 },
  ];

  for (const v of variants) {
    await prisma.gameVariant.upsert({
      where: { id: v.id },
      update: v,
      create: v,
    });
  }

  await prisma.user.upsert({
    where: { username: 'admin' },
    update: {},
    create: {
      username: 'admin',
      displayName: 'CardCulture Admin',
      phone: '9999999999',
      isAdmin: true,
      chips: 100000,
      clubTier: 'vip',
    },
  });

  console.log('Seeded CardCulture variants and admin user.');
}

main()
  .catch((e) => {
    console.error(e);
    process.exit(1);
  })
  .finally(async () => {
    await prisma.$disconnect();
  });
