// Reusable SVG building blocks for the Chinese dragon deck.
// Every function returns an SVG fragment string. Coordinates are in card pixels
// (600 x 840) unless a function says otherwise.

const PALETTE = {
  ivory: '#F8F2E4',
  cream: '#EFE5CC',
  ink: '#1B1F2E',
  indigo: '#1F3A8A',
  royal: '#2B4DB3',
  deepBlue: '#14275C',
  sky: '#A9CBEA',
  skyPale: '#E3EEF8',
  crimson: '#B3202A',
  crimsonDeep: '#861620',
  rosePale: '#F6E1DC',
  gold: '#B8923A',
  goldLight: '#D9BC72',
  skin: '#F1D9BC',
  navy: '#0F1C40',
};

const SUITS = {
  spades: { main: '#141414', deep: '#000000', light: PALETTE.sky, pale: PALETTE.skyPale, symbol: 'S' },
  hearts: { main: PALETTE.crimson, deep: PALETTE.crimsonDeep, light: '#E58C86', pale: PALETTE.rosePale, symbol: 'H' },
  diamonds: { main: PALETTE.crimson, deep: PALETTE.crimsonDeep, light: '#E8A07A', pale: '#F7E6D6', symbol: 'D' },
  clubs: { main: '#141414', deep: '#000000', light: '#8FB4DE', pale: '#E1E9F5', symbol: 'C' },
};

const f = n => Number(n.toFixed(2));

// ---------------------------------------------------------------- suit glyphs
// Paths drawn in a 100 x 100 box centred on (50, 50).
const SUIT_PATHS = {
  hearts:
    'M50 90 C18 64 4 46 4 29 C4 13 17 4 31 4 C41 4 47 10 50 19 C53 10 59 4 69 4 C83 4 96 13 96 29 C96 46 82 64 50 90 Z',
  spades:
    'M50 4 C40 23 4 39 4 60 C4 74 15 82 27 82 C37 82 44 77 47 71 C46 82 42 90 33 96 L67 96 C58 90 54 82 53 71 C56 77 63 82 73 82 C85 82 96 74 96 60 C96 39 60 23 50 4 Z',
  diamonds: 'M50 2 Q66 30 90 50 Q66 70 50 98 Q34 70 10 50 Q34 30 50 2 Z',
  clubs:
    'M50 7 A21 21 0 0 1 66 41 A21 21 0 1 1 55 72 C55 82 60 90 68 96 L32 96 C40 90 45 82 45 72 A21 21 0 1 1 34 41 A21 21 0 0 1 50 7 Z',
};

// Fine ivory ornament engraved inside each glyph (Chinese motif per suit).
const SUIT_INNER = {
  spades: // cloud curl
    '<path d="M38 64 C34 54 44 47 51 52 C57 57 51 64 46 60 M51 52 C58 44 70 50 66 60 C63 66 56 66 56 60" fill="none"/>',
  hearts: // twin-knot (love knot)
    '<path d="M50 70 C36 58 30 44 38 36 C45 30 50 38 50 44 C50 38 55 30 62 36 C70 44 64 58 50 70 Z M43 46 L57 46" fill="none"/>',
  diamonds: // nested lattice
    '<path d="M50 24 L74 50 L50 76 L26 50 Z M50 36 L62 50 L50 64 L38 50 Z M38 37 L62 63 M62 37 L38 63" fill="none"/>',
  clubs: // five-petal plum blossom
    '<g fill="none"><circle cx="50" cy="36" r="5"/><circle cx="36" cy="58" r="5"/><circle cx="64" cy="58" r="5"/><circle cx="50" cy="52" r="3"/></g>',
};

function suitGlyph(suit, cx, cy, size, { rotate = 0, inner = true, color } = {}) {
  const s = size / 100;
  const fill = color || SUITS[suit].main;
  const innerSvg =
    inner && size >= 34
      ? `<g stroke="${PALETTE.ivory}" stroke-width="${f(2.6)}" stroke-linecap="round" stroke-linejoin="round" opacity="0.9">${SUIT_INNER[suit]}</g>`
      : '';
  return `<g transform="translate(${f(cx)} ${f(cy)}) rotate(${rotate}) scale(${f(s)}) translate(-50 -50)"><path d="${SUIT_PATHS[suit]}" fill="${fill}"/>${innerSvg}</g>`;
}

// ---------------------------------------------------------------- clouds
// Archimedean spiral as a smooth polyline.
function spiral(cx, cy, r, turns = 1.35, dir = 1, start = 0) {
  const pts = [];
  const steps = 48;
  for (let i = 0; i <= steps; i++) {
    const t = i / steps;
    const ang = start + dir * t * turns * 2 * Math.PI;
    const rr = r * (1 - t * 0.78);
    pts.push(`${f(cx + rr * Math.cos(ang))} ${f(cy + rr * Math.sin(ang))}`);
  }
  return `M${pts.join(' L')}`;
}

// Auspicious cloud (xiangyun): a large curl flanked by two small curls on a
// sweeping base with a trailing tail. Width ~ 4.2 * r.
function cloud(cx, cy, r, color, { sw, flip = false, fill = 'none', opacity = 1 } = {}) {
  const w = sw ?? Math.max(1.2, r * 0.16);
  const d = [
    spiral(cx, cy - r * 0.15, r, 1.3, -1, Math.PI / 2),
    spiral(cx - r * 1.35, cy + r * 0.25, r * 0.62, 1.2, 1, Math.PI / 2),
    spiral(cx + r * 1.3, cy + r * 0.3, r * 0.55, 1.2, -1, Math.PI / 2),
    `M${f(cx - r * 2.1)} ${f(cy + r * 0.85)} C${f(cx - r)} ${f(cy + r * 1.05)} ${f(cx + r)} ${f(cy + r * 1.05)} ${f(cx + r * 2.1)} ${f(cy + r * 0.8)}`,
    `M${f(cx + r * 2.1)} ${f(cy + r * 0.8)} C${f(cx + r * 2.6)} ${f(cy + r * 0.7)} ${f(cx + r * 2.9)} ${f(cy + r * 1.1)} ${f(cx + r * 3.3)} ${f(cy + r * 0.9)}`,
  ].join(' ');
  const tf = flip ? ` transform="translate(${f(2 * cx)} 0) scale(-1 1)"` : '';
  return `<path d="${d}" fill="${fill}" stroke="${color}" stroke-width="${f(w)}" stroke-linecap="round" stroke-linejoin="round" opacity="${opacity}"${tf}/>`;
}

// ---------------------------------------------------------------- fret / key pattern
// Repeating Chinese key (hui wen) band between two points on a horizontal line.
function fretBand(x0, y, length, h, color, sw = 1.6) {
  const n = Math.max(1, Math.floor(length / h));
  const u = length / n;
  let d = '';
  for (let i = 0; i < n; i++) {
    const x = x0 + i * u;
    d += `M${f(x)} ${f(y + h)} L${f(x)} ${f(y)} L${f(x + u * 0.8)} ${f(y)} L${f(x + u * 0.8)} ${f(y + h * 0.75)} L${f(x + u * 0.25)} ${f(y + h * 0.75)} L${f(x + u * 0.25)} ${f(y + h * 0.3)} L${f(x + u * 0.55)} ${f(y + h * 0.3)} L${f(x + u * 0.55)} ${f(y + h * 0.52)} `;
  }
  return `<path d="${d}" fill="none" stroke="${color}" stroke-width="${sw}" stroke-linecap="square"/>`;
}

// Fret band running around a rectangle (top + bottom horizontal, sides rotated).
function fretFrame(x, y, w, h, band, color, sw) {
  return [
    fretBand(x, y, w, band, color, sw),
    `<g transform="rotate(180 ${f(x + w / 2)} ${f(y + h / 2)})">${fretBand(x, y, w, band, color, sw)}</g>`,
    `<g transform="translate(${f(x + w)} ${f(y)}) rotate(90)">${fretBand(0, 0, h, band, color, sw)}</g>`,
    `<g transform="translate(${f(x)} ${f(y + h)}) rotate(-90)">${fretBand(0, 0, h, band, color, sw)}</g>`,
  ].join('');
}

// Corner bracket ornament (ruyi-like) for frames, drawn for the top-left corner.
function cornerOrnament(x, y, s, color, rot = 0) {
  const d = `M0 ${f(s)} L0 0 L${f(s)} 0 M${f(s * 0.22)} ${f(s * 0.7)} L${f(s * 0.22)} ${f(s * 0.22)} L${f(s * 0.7)} ${f(s * 0.22)}`;
  return `<g transform="translate(${f(x)} ${f(y)}) rotate(${rot})"><path d="${d}" fill="none" stroke="${color}" stroke-width="2.2"/><circle cx="${f(s * 0.22)}" cy="${f(s * 0.22)}" r="${f(s * 0.07)}" fill="${color}"/></g>`;
}

// ---------------------------------------------------------------- body helpers
function sampleCurve(fn, n) {
  const pts = [];
  for (let i = 0; i <= n; i++) pts.push(fn(i / n));
  return pts;
}

function normals(pts) {
  return pts.map((p, i) => {
    const a = pts[Math.max(0, i - 1)];
    const b = pts[Math.min(pts.length - 1, i + 1)];
    const dx = b[0] - a[0];
    const dy = b[1] - a[1];
    const len = Math.hypot(dx, dy) || 1;
    return [-dy / len, dx / len, dx / len, dy / len]; // nx, ny, tx, ty
  });
}

function polyPath(pts, close = true) {
  return `M${pts.map(p => `${f(p[0])} ${f(p[1])}`).join(' L')}${close ? ' Z' : ''}`;
}

// ---------------------------------------------------------------- dragon
// A sinuous Chinese dragon. `curve(t)` maps t in [0,1] to a point (head at t=0).
function dragon({ curve, width = 26, body, belly, fin, gold, eye = PALETTE.ivory, headScale = 1, flipHead = false, n = 90, claws = [0.22, 0.48] }) {
  const pts = sampleCurve(curve, n);
  const nm = normals(pts);
  const wAt = t => width * (t < 0.08 ? 0.75 + t * 3 : 1 - Math.pow(Math.max(0, t - 0.35) / 0.65, 1.6) * 0.92);
  const left = [];
  const right = [];
  const bl = [];
  const br = [];
  pts.forEach((p, i) => {
    const t = i / n;
    const w = wAt(t);
    const [nx, ny] = nm[i];
    left.push([p[0] + nx * w, p[1] + ny * w]);
    right.push([p[0] - nx * w, p[1] - ny * w]);
    bl.push([p[0] - nx * w * 0.15, p[1] - ny * w * 0.15]);
    br.push([p[0] - nx * w * 0.8, p[1] - ny * w * 0.8]);
  });
  const bodyPath = polyPath([...left, ...right.reverse()]);
  const bellyPath = polyPath([...bl.slice(6, n - 8), ...br.slice(6, n - 8).reverse()]);

  // dorsal fins
  let fins = '';
  for (let i = 8; i < n - 10; i += 5) {
    const t = i / n;
    const w = wAt(t);
    const [nx, ny, tx, ty] = nm[i];
    const p = pts[i];
    const b0 = [p[0] + nx * w - tx * 5, p[1] + ny * w - ty * 5];
    const b1 = [p[0] + nx * w + tx * 5, p[1] + ny * w + ty * 5];
    const tip = [p[0] + nx * (w + w * 0.75) + tx * 6, p[1] + ny * (w + w * 0.75) + ty * 6];
    fins += `<path d="${polyPath([b0, tip, b1])}" fill="${fin}"/>`;
  }
  // belly scale bars
  let scales = '';
  for (let i = 9; i < n - 12; i += 3) {
    const t = i / n;
    const w = wAt(t);
    const [nx, ny] = nm[i];
    const p = pts[i];
    const a = [p[0] - nx * w * 0.2, p[1] - ny * w * 0.2];
    const b = [p[0] - nx * w * 0.75, p[1] - ny * w * 0.75];
    scales += `M${f(a[0])} ${f(a[1])} L${f(b[0])} ${f(b[1])} `;
  }
  // body scale arcs
  let arcs = '';
  for (let i = 10; i < n - 14; i += 4) {
    const t = i / n;
    const w = wAt(t);
    const [nx, ny, tx, ty] = nm[i];
    const p = pts[i];
    const c = [p[0] + nx * w * 0.45, p[1] + ny * w * 0.45];
    const r = w * 0.28;
    arcs += `M${f(c[0] - tx * r)} ${f(c[1] - ty * r)} Q${f(c[0] + nx * r)} ${f(c[1] + ny * r)} ${f(c[0] + tx * r)} ${f(c[1] + ty * r)} `;
  }
  // claws
  let clawSvg = '';
  claws.forEach(t => {
    const i = Math.round(t * n);
    const [nx, ny, tx, ty] = nm[i];
    const w = wAt(t);
    const p = pts[i];
    const base = [p[0] - nx * w * 0.7, p[1] - ny * w * 0.7];
    const knee = [base[0] - nx * w * 1.1 - tx * w * 0.6, base[1] - ny * w * 1.1 - ty * w * 0.6];
    const foot = [knee[0] + tx * w * 0.9, knee[1] + ty * w * 0.9];
    clawSvg += `<path d="M${f(base[0])} ${f(base[1])} L${f(knee[0])} ${f(knee[1])} L${f(foot[0])} ${f(foot[1])}" fill="none" stroke="${body}" stroke-width="${f(w * 0.55)}" stroke-linecap="round" stroke-linejoin="round"/>`;
    for (let k = -1; k <= 1; k++) {
      const cx = foot[0] + tx * w * 0.45 + nx * k * w * 0.35;
      const cy = foot[1] + ty * w * 0.45 + ny * k * w * 0.35;
      clawSvg += `<path d="M${f(foot[0])} ${f(foot[1])} L${f(cx)} ${f(cy)}" stroke="${gold}" stroke-width="${f(Math.max(1.5, w * 0.16))}" stroke-linecap="round"/>`;
    }
    // elbow flame
    clawSvg += `<path d="M${f(knee[0])} ${f(knee[1])} q${f(-tx * w * 0.8 - nx * w * 0.3)} ${f(-ty * w * 0.8 - ny * w * 0.3)} ${f(-tx * w * 1.2)} ${f(-ty * w * 1.2)}" fill="none" stroke="${fin}" stroke-width="${f(w * 0.2)}" stroke-linecap="round"/>`;
  });
  // tail tuft
  const tp = pts[n];
  const [tnx, tny, ttx, tty] = nm[n];
  const tail = `<path d="M${f(tp[0])} ${f(tp[1])} q${f(ttx * 18 + tnx * 14)} ${f(tty * 18 + tny * 14)} ${f(ttx * 30 + tnx * 4)} ${f(tty * 30 + tny * 4)} M${f(tp[0])} ${f(tp[1])} q${f(ttx * 18 - tnx * 14)} ${f(tty * 18 - tny * 14)} ${f(ttx * 30 - tnx * 6)} ${f(tty * 30 - tny * 6)}" fill="none" stroke="${fin}" stroke-width="${f(width * 0.22)}" stroke-linecap="round"/>`;

  // head at t=0 facing away from the body
  const h = pts[0];
  const [, , htx, hty] = nm[0];
  const ang = (Math.atan2(-hty, -htx) * 180) / Math.PI;
  const hs = (width / 26) * headScale;
  const head = dragonHead({ body, belly, fin, gold, eye, flip: flipHead });
  return `<g>${clawSvg}${fins}<path d="${bodyPath}" fill="${body}"/><path d="${bellyPath}" fill="${belly}"/><path d="${scales}" stroke="${body}" stroke-width="${f(width * 0.07)}" opacity="0.55"/><path d="${arcs}" fill="none" stroke="${belly}" stroke-width="${f(width * 0.07)}" opacity="0.7"/>${tail}<g transform="translate(${f(h[0])} ${f(h[1])}) rotate(${f(ang)}) scale(${f(hs)})">${head}</g></g>`;
}

// Dragon head in local coords: neck at origin, facing +x, about 110 x 100.
function dragonHead({ body, belly, fin, gold, eye, flip }) {
  const g = `
    <path d="M-6 -24 L-34 -40 L-16 -16 L-44 -18 L-14 -4 L-46 4 L-12 10 L-36 26 L-4 20 Z" fill="${fin}"/>
    <path d="M14 -20 C4 -40 -10 -50 -26 -54" fill="none" stroke="${gold}" stroke-width="5" stroke-linecap="round"/>
    <path d="M24 -22 C22 -42 12 -56 -2 -64" fill="none" stroke="${gold}" stroke-width="5" stroke-linecap="round"/>
    <path d="M-4 -20 C18 -32 44 -26 58 -14 L72 -10 C78 -4 74 4 66 6 L46 8 C30 18 10 22 -4 18 Z" fill="${body}"/>
    <path d="M40 -22 C48 -30 58 -26 60 -16" fill="none" stroke="${fin}" stroke-width="4" stroke-linecap="round"/>
    <path d="M26 8 L70 10 L58 16 L44 24 Z" fill="${PALETTE.crimson}"/>
    <path d="M30 10 L36 16 L42 10 L48 16 L54 10" fill="none" stroke="${PALETTE.ivory}" stroke-width="2"/>
    <path d="M2 4 C14 12 28 14 40 12" fill="none" stroke="${belly}" stroke-width="4" stroke-linecap="round"/>
    <circle cx="36" cy="-12" r="6.5" fill="${eye}"/><circle cx="38" cy="-12" r="3.2" fill="${PALETTE.ink}"/>
    <path d="M70 -4 C90 2 98 -16 118 -8" fill="none" stroke="${gold}" stroke-width="2.6" stroke-linecap="round"/>
    <path d="M66 4 C84 22 74 40 96 46" fill="none" stroke="${gold}" stroke-width="2.6" stroke-linecap="round"/>
    <path d="M20 18 C24 30 16 38 22 46 M28 20 C34 30 28 38 34 44" fill="none" stroke="${fin}" stroke-width="3" stroke-linecap="round"/>`;
  return flip ? `<g transform="scale(1 -1)">${g}</g>` : g;
}

// Flaming pearl the dragon chases.
function pearl(cx, cy, r, gold) {
  let flames = '';
  for (let i = 0; i < 8; i++) {
    const a = (i / 8) * Math.PI * 2;
    const x1 = cx + Math.cos(a) * r * 1.15;
    const y1 = cy + Math.sin(a) * r * 1.15;
    const x2 = cx + Math.cos(a + 0.35) * r * 1.75;
    const y2 = cy + Math.sin(a + 0.35) * r * 1.75;
    flames += `M${f(x1)} ${f(y1)} Q${f(cx + Math.cos(a + 0.1) * r * 1.6)} ${f(cy + Math.sin(a + 0.1) * r * 1.6)} ${f(x2)} ${f(y2)} `;
  }
  return `<path d="${flames}" fill="none" stroke="${gold}" stroke-width="${f(r * 0.18)}" stroke-linecap="round"/><circle cx="${f(cx)}" cy="${f(cy)}" r="${f(r)}" fill="${PALETTE.ivory}" stroke="${gold}" stroke-width="${f(r * 0.16)}"/><path d="${spiral(cx, cy, r * 0.62, 1.1, 1)}" fill="none" stroke="${gold}" stroke-width="${f(r * 0.12)}"/>`;
}

// ---------------------------------------------------------------- phoenix
// Phoenix in local coords centred at origin, ~ 360 wide x 420 tall at s=1.
function phoenix(cx, cy, s, { main, deep, light, gold, eye = PALETTE.ivory }) {
  const plume = (dx, sway, len, w, col) => {
    const end = [dx * 2.6 + sway, 80 + len * 0.8];
    return `<path d="M0 40 C${f(-dx * 0.5)} ${f(80 + len * 0.3)} ${f(dx * 3 - sway)} ${f(40 + len * 0.45)} ${f(end[0])} ${f(end[1])}" fill="none" stroke="${col}" stroke-width="${w}" stroke-linecap="round"/>
      <ellipse cx="${f(end[0])}" cy="${f(end[1])}" rx="${f(w * 1.7)}" ry="${f(w * 2.4)}" fill="${col}"/>
      <ellipse cx="${f(end[0])}" cy="${f(end[1])}" rx="${f(w * 0.8)}" ry="${f(w * 1.2)}" fill="${gold}"/>
      <circle cx="${f(end[0])}" cy="${f(end[1])}" r="${f(w * 0.4)}" fill="${eye}"/>`;
  };
  const feathers = (side) => {
    let out = '';
    for (let i = 0; i < 6; i++) {
      const a = (-150 + i * 17) * (Math.PI / 180);
      const L = 120 - i * 9;
      const x = side * Math.cos(a) * -L;
      const y = Math.sin(a) * L;
      out += `<path d="M${f(side * 10)} -10 Q${f(x * 0.55 + side * 10)} ${f(y * 0.55 - 26)} ${f(x)} ${f(y)} Q${f(x * 0.5)} ${f(y * 0.5 + 10)} ${f(side * 10)} 4 Z" fill="${i % 2 ? light : main}" stroke="${gold}" stroke-width="1.6"/>`;
    }
    return out;
  };
  const g = `
    ${plume(-60, -40, 230, 9, main)}
    ${plume(-20, -10, 260, 8, light)}
    ${plume(20, 20, 250, 9, main)}
    ${plume(60, 50, 215, 8, deep)}
    ${feathers(1)}${feathers(-1)}
    <path d="M-34 0 C-40 50 -10 78 0 82 C10 78 40 50 34 0 C28 -30 -28 -30 -34 0 Z" fill="${main}"/>
    <path d="M-20 10 C-20 40 0 60 0 60 C0 60 20 40 20 10" fill="none" stroke="${gold}" stroke-width="2.4"/>
    <path d="M-12 24 Q0 34 12 24 M-14 38 Q0 48 14 38" fill="none" stroke="${light}" stroke-width="2.2"/>
    <path d="M0 -16 C-6 -50 16 -76 30 -92" fill="none" stroke="${main}" stroke-width="18" stroke-linecap="round"/>
    <circle cx="34" cy="-98" r="15" fill="${main}"/>
    <path d="M46 -102 L66 -94 L46 -90 Z" fill="${gold}"/>
    <circle cx="37" cy="-101" r="4.2" fill="${eye}"/><circle cx="38" cy="-101" r="2" fill="${PALETTE.ink}"/>
    <path d="M26 -110 C20 -130 8 -136 -2 -140 M32 -112 C32 -134 24 -146 16 -154 M38 -112 C44 -132 42 -146 38 -158" fill="none" stroke="${gold}" stroke-width="3" stroke-linecap="round"/>
    <circle cx="-2" cy="-140" r="4.5" fill="${deep}"/><circle cx="16" cy="-154" r="4.5" fill="${deep}"/><circle cx="38" cy="-158" r="4.5" fill="${deep}"/>
    <path d="M30 -84 C18 -70 22 -60 12 -50" fill="none" stroke="${gold}" stroke-width="2.2"/>`;
  return `<g transform="translate(${f(cx)} ${f(cy)}) scale(${f(s)})">${g}</g>`;
}

module.exports = {
  PALETTE,
  SUITS,
  SUIT_PATHS,
  suitGlyph,
  spiral,
  cloud,
  fretBand,
  fretFrame,
  cornerOrnament,
  dragon,
  dragonHead,
  pearl,
  phoenix,
  polyPath,
  f,
};
