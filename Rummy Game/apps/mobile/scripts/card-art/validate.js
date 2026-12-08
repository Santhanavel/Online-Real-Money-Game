#!/usr/bin/env node
// Validates every generated asset and writes VALIDATION.md.
// Also confirms that pre-existing art (anything not in manifest.json) was not
// modified, by comparing against art-baseline.json (hashes taken before the
// first generation).
const fs = require('fs');
const path = require('path');
const crypto = require('crypto');
const sharp = require('sharp');

const OUT = path.resolve(__dirname, '../../src/assets/art');
const manifest = JSON.parse(fs.readFileSync(path.join(__dirname, 'manifest.json'), 'utf8'));
const SUITS = ['spades', 'hearts', 'diamonds', 'clubs'];
const RANKS = ['ace', 2, 3, 4, 5, 6, 7, 8, 9, 10, 'jack', 'queen', 'king'];

const expected = [];
for (const s of SUITS) for (const r of RANKS) expected.push({ file: `cards/${r}_${s}.png`, w: 600, h: 840, alpha: false });
['joker_1', 'joker_2', 'back'].forEach(n => expected.push({ file: `cards/${n}.png`, w: 600, h: 840, alpha: false }));
SUITS.forEach(s => expected.push({ file: `cards/pip_${s}.png`, w: 400, h: 300, alpha: true }));
expected.push({ file: 'table/felt.png', w: 1600, h: 700, alpha: false });
expected.push({ file: 'table/room.png', w: 1920, h: 1080, alpha: false });

const sha = p => crypto.createHash('md5').update(fs.readFileSync(p)).digest('hex');
const walk = d => fs.readdirSync(d, { withFileTypes: true }).flatMap(e => (e.isDirectory() ? walk(path.join(d, e.name)) : [path.join(d, e.name)]));

(async () => {
  const rows = [];
  let fail = 0;
  for (const e of expected) {
    const p = path.join(OUT, e.file);
    const issues = [];
    let m = {};
    if (!fs.existsSync(p)) issues.push('missing');
    else {
      m = await sharp(p).metadata();
      if (m.format !== 'png') issues.push(`format ${m.format}`);
      if (m.width !== e.w || m.height !== e.h) issues.push(`size ${m.width}x${m.height}`);
      if (m.space !== 'srgb') issues.push(`space ${m.space}`);
      if (!m.icc) issues.push('no ICC profile');
      if (e.alpha && !m.hasAlpha) issues.push('expected transparency');
      if (!e.alpha && m.hasAlpha) issues.push('unexpected alpha');
    }
    if (issues.length) fail++;
    rows.push(`| ${e.file} | ${m.width ?? '-'}x${m.height ?? '-'} | ${m.format ?? '-'} | ${m.space ?? '-'} | ${m.icc ? 'sRGB' : '-'} | ${m.hasAlpha ? 'yes' : 'no'} | ${issues.length ? 'FAIL: ' + issues.join(', ') : 'OK'} |`);
  }
  const generated = new Set(manifest.assets.map(a => a.file));
  const extra = [...generated].filter(f => !expected.some(e => e.file === f));

  // Pre-existing assets untouched?
  const baseFile = path.join(__dirname, 'art-baseline.json');
  let preserved = 'No baseline found; skipped.';
  if (fs.existsSync(baseFile)) {
    const base = JSON.parse(fs.readFileSync(baseFile, 'utf8'));
    const changed = Object.entries(base).filter(([rel, h]) => {
      const p = path.join(OUT, rel);
      return !fs.existsSync(p) || sha(p) !== h;
    });
    preserved = changed.length
      ? `FAIL: ${changed.length} pre-existing file(s) changed or removed: ${changed.map(c => c[0]).join(', ')}`
      : `OK: all ${Object.keys(base).length} pre-existing files (avatars, earlier .jpg art) are byte-identical.`;
    if (changed.length) fail++;
  }
  const counts = {
    standard: expected.filter(e => /cards\/(ace|\d+|jack|queen|king)_/.test(e.file) && fs.existsSync(path.join(OUT, e.file))).length,
  };
  const report = `# Asset validation report

Generated: ${new Date().toISOString()}

- Standard cards present: **${counts.standard} / 52**
- Jokers: ${['joker_1', 'joker_2'].every(n => fs.existsSync(path.join(OUT, `cards/${n}.png`))) ? 'both present' : 'MISSING'}
- Card back: ${fs.existsSync(path.join(OUT, 'cards/back.png')) ? 'present' : 'MISSING'}
- Unexpected files in manifest: ${extra.length ? extra.join(', ') : 'none'}
- Pre-existing assets: ${preserved}
- Result: **${fail ? `${fail} problem(s)` : 'all checks passed'}**

| File | Size | Format | Colour space | ICC | Alpha | Status |
|---|---|---|---|---|---|---|
${rows.join('\n')}

Known limitation: the card back is 180-degree symmetric except for the "RL" monogram, because letters cannot read the same upside down.
`;
  fs.writeFileSync(path.join(__dirname, 'VALIDATION.md'), report);
  console.log(fail ? `${fail} problem(s); see VALIDATION.md` : 'All checks passed; see VALIDATION.md');
  process.exit(fail ? 1 : 0);
})();
