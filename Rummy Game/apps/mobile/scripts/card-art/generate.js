#!/usr/bin/env node
// Generates the Chinese dragon deck, jokers, back, pip decorations and table art
// as sRGB PNGs, then writes a manifest and a contact sheet.
//
//   cd apps/mobile/scripts/card-art && npm install && npm run generate
//
// Safety: refuses to overwrite any file it did not create (tracked in
// manifest.json). Pass --force to override.
const fs = require('fs');
const path = require('path');
const sharp = require('sharp');
const cards = require('./lib/cards');
const table = require('./lib/table');

const OUT = path.resolve(__dirname, '../../src/assets/art');
const MANIFEST = path.join(__dirname, 'manifest.json');
const FORCE = process.argv.includes('--force');
const SUITS = ['spades', 'hearts', 'diamonds', 'clubs'];
const RANKS = ['ace', 2, 3, 4, 5, 6, 7, 8, 9, 10, 'jack', 'queen', 'king'];

const previous = fs.existsSync(MANIFEST) ? new Set(JSON.parse(fs.readFileSync(MANIFEST, 'utf8')).assets.map(a => a.file)) : new Set();

function jobs() {
  const list = [];
  for (const suit of SUITS) {
    for (const rank of RANKS) {
      const file = `cards/${rank}_${suit}.png`;
      const svg =
        rank === 'ace'
          ? () => cards.aceCard(suit)
          : typeof rank === 'number'
            ? () => cards.numberCard(rank, suit)
            : () => cards.courtCard(rank, suit);
      list.push({ file, svg, w: 600, h: 840, kind: 'card' });
    }
  }
  list.push({ file: 'cards/joker_1.png', svg: cards.joker1, w: 600, h: 840, kind: 'joker' });
  list.push({ file: 'cards/joker_2.png', svg: cards.joker2, w: 600, h: 840, kind: 'joker' });
  list.push({ file: 'cards/back.png', svg: cards.cardBack, w: 600, h: 840, kind: 'back' });
  for (const suit of SUITS) {
    list.push({ file: `cards/pip_${suit}.png`, svg: () => cards.pipDecoration(suit), w: 400, h: 300, kind: 'pip', alpha: true });
  }
  list.push({ file: 'table/felt.png', svg: table.felt, w: 1600, h: 700, kind: 'table' });
  list.push({ file: 'table/room.png', svg: table.room, w: 1920, h: 1080, kind: 'table', blur: 7 });
  return list;
}

async function render(job) {
  const target = path.join(OUT, job.file);
  if (fs.existsSync(target) && !previous.has(job.file) && !FORCE) {
    throw new Error(`Refusing to overwrite ${job.file}: not created by this generator (use --force).`);
  }
  fs.mkdirSync(path.dirname(target), { recursive: true });
  let img = sharp(Buffer.from(job.svg()), { density: 72 }).resize(job.w, job.h, { fit: 'fill' });
  if (job.blur) img = sharp(await img.png().toBuffer()).blur(job.blur);
  if (!job.alpha) img = img.flatten({ background: '#F8F2E4' }).removeAlpha();
  await img.toColourspace('srgb').withIccProfile('srgb').png({ compressionLevel: 9 }).toFile(target);
  const meta = await sharp(target).metadata();
  return { file: job.file, kind: job.kind, width: meta.width, height: meta.height, format: meta.format, channels: meta.channels, space: meta.space, iccProfile: Boolean(meta.icc) };
}

async function contactSheet(assets) {
  const tw = 120;
  const th = 168;
  const gap = 10;
  const cols = 13;
  const rowsCards = 4;
  const extras = assets.filter(a => a.kind === 'joker' || a.kind === 'back' || a.kind === 'pip');
  const width = cols * (tw + gap) + gap;
  const height = (rowsCards + 1) * (th + gap) + gap + 40;
  const composites = [];
  const place = async (file, x, y, w, h) => {
    const buf = await sharp(path.join(OUT, file)).resize(w, h, { fit: 'contain', background: '#00000000' }).png().toBuffer();
    composites.push({ input: buf, left: x, top: y });
  };
  for (let s = 0; s < SUITS.length; s++) {
    for (let r = 0; r < RANKS.length; r++) {
      await place(`cards/${RANKS[r]}_${SUITS[s]}.png`, gap + r * (tw + gap), gap + s * (th + gap), tw, th);
    }
  }
  let x = gap;
  const y = gap + rowsCards * (th + gap);
  for (const a of extras) {
    const w = a.kind === 'pip' ? 160 : tw;
    await place(a.file, x, y, w, th);
    x += w + gap;
  }
  const file = path.join(__dirname, 'contact-sheet.png');
  await sharp({ create: { width, height, channels: 3, background: '#2A3550' } }).composite(composites).withIccProfile('srgb').png().toFile(file);
  return file;
}

(async () => {
  const list = jobs();
  const assets = [];
  for (const job of list) {
    assets.push(await render(job));
    process.stdout.write('.');
  }
  process.stdout.write('\n');
  fs.writeFileSync(MANIFEST, JSON.stringify({ generatedAt: new Date().toISOString(), outputDir: 'apps/mobile/src/assets/art', assets }, null, 2));
  const sheet = await contactSheet(assets);
  console.log(`Wrote ${assets.length} assets, manifest.json and ${path.basename(sheet)}`);
})().catch(e => {
  console.error(e.message);
  process.exit(1);
});
