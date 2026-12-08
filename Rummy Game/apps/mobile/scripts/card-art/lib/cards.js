// Card templates: number cards, aces, court cards, jokers, back, pip decorations.
const C = require('./components');
const { PALETTE: P, SUITS, suitGlyph, cloud, fretFrame, fretBand, cornerOrnament, dragon, pearl, phoenix, spiral, f } = C;

const W = 600;
const H = 840;
const FONT = "'Times New Roman', Times, serif";

const svgDoc = (w, h, body, bg = P.ivory) =>
  `<svg xmlns="http://www.w3.org/2000/svg" width="${w}" height="${h}" viewBox="0 0 ${w} ${h}">${
    bg ? `<rect width="${w}" height="${h}" fill="${bg}"/>` : ''
  }${body}</svg>`;

// Fine paper grain (very low contrast) shared by all ivory cards.
const GRAIN = `<defs><filter id="grain" x="0" y="0" width="100%" height="100%"><feTurbulence type="fractalNoise" baseFrequency="0.9" numOctaves="2" seed="7" result="n"/><feColorMatrix type="matrix" values="0 0 0 0 0.45  0 0 0 0 0.38  0 0 0 0 0.25  0 0 0 0.05 0"/></filter></defs><rect width="${W}" height="${H}" filter="url(#grain)"/>`;

// Standard frame used by every face: double gold rule + corner brackets.
function frame() {
  return `<rect x="14" y="14" width="${W - 28}" height="${H - 28}" fill="none" stroke="${P.gold}" stroke-width="2.4"/>
  <rect x="21" y="21" width="${W - 42}" height="${H - 42}" fill="none" stroke="${P.gold}" stroke-width="0.9"/>
  ${cornerOrnament(27, 27, 22, P.gold, 0)}${cornerOrnament(W - 27, 27, 22, P.gold, 90)}
  ${cornerOrnament(W - 27, H - 27, 22, P.gold, 180)}${cornerOrnament(27, H - 27, 22, P.gold, 270)}`;
}

const RANK_LABEL = { ace: 'A', jack: 'J', queen: 'Q', king: 'K' };

function cornerIndex(rank, suit) {
  const label = RANK_LABEL[rank] || String(rank);
  const col = SUITS[suit].main;
  const ten = label === '10';
  const one = `<text transform="translate(63 134) scale(${ten ? 0.66 : 1} 1)" text-anchor="middle" font-family="${FONT}" font-weight="700" font-size="${ten ? 120 : 129}" fill="${col}">${label}</text>${suitGlyph(suit, 63, 190, 64, { inner: true })}`;
  return `${one}<g transform="rotate(180 ${W / 2} ${H / 2})">${one}</g>`;
}

// ---------------------------------------------------------------- number cards
// Pip positions: columns L/C/R and rows 0..1 across the pip field.
const COL = { L: 205, C: 300, R: 395 };
const Y0 = 196;
const Y1 = 644;
const LAYOUT = {
  2: [['C', 0], ['C', 1]],
  3: [['C', 0], ['C', 0.5], ['C', 1]],
  4: [['L', 0], ['R', 0], ['L', 1], ['R', 1]],
  5: [['L', 0], ['R', 0], ['C', 0.5], ['L', 1], ['R', 1]],
  6: [['L', 0], ['R', 0], ['L', 0.5], ['R', 0.5], ['L', 1], ['R', 1]],
  7: [['L', 0], ['R', 0], ['C', 0.25], ['L', 0.5], ['R', 0.5], ['L', 1], ['R', 1]],
  8: [['L', 0], ['R', 0], ['C', 0.25], ['L', 0.5], ['R', 0.5], ['C', 0.75], ['L', 1], ['R', 1]],
  9: [['L', 0], ['R', 0], ['L', 1 / 3], ['R', 1 / 3], ['C', 0.5], ['L', 2 / 3], ['R', 2 / 3], ['L', 1], ['R', 1]],
  10: [['L', 0], ['R', 0], ['C', 1 / 6], ['L', 1 / 3], ['R', 1 / 3], ['L', 2 / 3], ['R', 2 / 3], ['C', 5 / 6], ['L', 1], ['R', 1]],
};

function numberCard(rank, suit) {
  const size = rank >= 9 ? 92 : 100;
  const pips = LAYOUT[rank]
    .map(([c, r]) => suitGlyph(suit, COL[c], Y0 + (Y1 - Y0) * r, size, { rotate: r > 0.5 ? 180 : 0 }))
    .join('');
  const pale = SUITS[suit].light;
  const deco = `${cloud(300, 96, 9, pale, { sw: 2 })}<g transform="rotate(180 300 420)">${cloud(300, 96, 9, pale, { sw: 2 })}</g>`;
  return svgDoc(W, H, `${GRAIN}${frame()}${deco}${pips}${cornerIndex(rank, suit)}`);
}

function aceCard(suit) {
  const s = SUITS[suit];
  const ring = `<circle cx="300" cy="420" r="186" fill="${s.pale}" stroke="${P.gold}" stroke-width="3"/>
    <circle cx="300" cy="420" r="174" fill="none" stroke="${P.gold}" stroke-width="1"/>
    <circle cx="300" cy="420" r="160" fill="none" stroke="${s.light}" stroke-width="1.5" stroke-dasharray="2 7"/>`;
  const clouds = [0, 90, 180, 270]
    .map(a => `<g transform="rotate(${a + 45} 300 420)">${cloud(300, 205, 12, P.gold, { sw: 2.4 })}</g>`)
    .join('');
  let feature = '';
  if (suit === 'spades') {
    // dragon coiled around the ring, chasing the pearl at the top
    feature = dragon({
      curve: t => {
        const a = -Math.PI * 0.32 + t * Math.PI * 1.55;
        const r = 205 - t * 12;
        return [300 + r * Math.cos(a), 420 + r * Math.sin(a)];
      },
      width: 17,
      body: s.main,
      belly: P.sky,
      fin: P.crimson,
      gold: P.gold,
      claws: [0.25, 0.55],
    }) + pearl(205, 205, 16, P.gold);
  }
  const big = suitGlyph(suit, 300, 420, 220);
  const body = `${ring}${clouds}${feature}${big}`;
  return svgDoc(W, H, `${GRAIN}${frame()}${body}${cornerIndex('ace', suit)}`);
}

// ---------------------------------------------------------------- court cards
const ITEMS = {
  sword: (c) => `<path d="M-6 -6 L-6 -230 L0 -250 L6 -230 L6 -6 Z" fill="#DCE3EC" stroke="${P.ink}" stroke-width="1.5"/><path d="M0 -20 L0 -228" stroke="#9AA7B8" stroke-width="1.5"/><rect x="-26" y="-10" width="52" height="10" fill="${P.gold}"/><rect x="-5" y="0" width="10" height="44" fill="${c.deep}"/><circle cx="0" cy="50" r="8" fill="${P.gold}"/><path d="M0 58 C-6 72 6 82 -2 96" stroke="${P.crimson}" stroke-width="4" fill="none"/>`,
  ruyi: (c) => `<path d="M0 40 C10 -40 -14 -120 6 -190" stroke="${P.gold}" stroke-width="11" fill="none" stroke-linecap="round"/><path d="${spiral(10, -205, 26, 1.2, 1)}" stroke="${P.gold}" stroke-width="10" fill="none" stroke-linecap="round"/><circle cx="2" cy="-80" r="10" fill="${c.main}" stroke="${P.gold}" stroke-width="3"/>`,
  axe: (c) => `<rect x="-5" y="-210" width="10" height="260" fill="${P.ink}"/><path d="M5 -200 C60 -210 80 -160 70 -120 C50 -140 30 -140 5 -130 Z" fill="${P.goldLight}" stroke="${P.gold}" stroke-width="3"/><path d="M20 -170 C40 -172 52 -160 54 -146" stroke="${c.main}" stroke-width="3" fill="none"/><circle cx="0" cy="-214" r="9" fill="${P.gold}"/>`,
  scroll: (c) => `<g transform="rotate(-70)"><rect x="-10" y="-30" width="170" height="60" fill="${P.ivory}" stroke="${P.gold}" stroke-width="3"/><rect x="-18" y="-36" width="12" height="72" fill="${c.deep}"/><rect x="154" y="-36" width="12" height="72" fill="${c.deep}"/><path d="M14 -12 H130 M14 2 H118 M14 16 H124" stroke="${c.main}" stroke-width="3"/></g>`,
  fan: (c) => `<rect x="-4" y="-80" width="8" height="120" fill="${P.ink}"/><circle cx="0" cy="-130" r="58" fill="${c.pale}" stroke="${P.gold}" stroke-width="4"/>${cloud(0, -136, 11, c.main, { sw: 2.6 })}<path d="M0 40 C-8 56 8 66 0 80" stroke="${P.crimson}" stroke-width="4" fill="none"/>`,
  lotus: (c) => `<path d="M0 40 C-6 -40 6 -100 0 -150" stroke="#3F7D4E" stroke-width="7" fill="none"/>${[-50, -25, 0, 25, 50].map(a => `<path d="M0 -150 C-16 -176 -10 -206 0 -222 C10 -206 16 -176 0 -150 Z" transform="rotate(${a} 0 -150)" fill="${a === 0 ? c.main : c.light}" stroke="${P.gold}" stroke-width="2"/>`).join('')}<path d="M-20 -110 C-60 -120 -70 -96 -40 -88 Z" fill="#3F7D4E"/>`,
  mirror: (c) => `<rect x="-6" y="-70" width="12" height="110" fill="${P.gold}"/><circle cx="0" cy="-130" r="62" fill="${P.goldLight}" stroke="${P.gold}" stroke-width="5"/><circle cx="0" cy="-130" r="46" fill="${c.pale}"/><path d="M0 -172 L40 -130 L0 -88 L-40 -130 Z M0 -156 L24 -130 L0 -104 L-24 -130 Z" fill="none" stroke="${c.main}" stroke-width="3"/><path d="M0 40 C8 54 -6 64 2 80" stroke="${P.crimson}" stroke-width="4" fill="none"/>`,
  plum: (c) => `<path d="M0 40 C4 -20 -10 -60 10 -120 C20 -150 40 -170 60 -200 M8 -100 C-20 -130 -30 -150 -50 -170" stroke="#4A3527" stroke-width="7" fill="none" stroke-linecap="round"/>${[[60, -200], [30, -150], [-50, -170], [-20, -128], [12, -80]].map(([x, y]) => [0, 72, 144, 216, 288].map(a => `<circle cx="${f(x + 9 * Math.cos((a * Math.PI) / 180))}" cy="${f(y + 9 * Math.sin((a * Math.PI) / 180))}" r="7" fill="${P.ivory}" stroke="${c.main}" stroke-width="2"/>`).join('') + `<circle cx="${x}" cy="${y}" r="4" fill="${P.gold}"/>`).join('')}`,
  spear: (c) => `<rect x="-4" y="-260" width="8" height="310" fill="${P.ink}"/><path d="M0 -300 L12 -262 L0 -252 L-12 -262 Z" fill="#DCE3EC" stroke="${P.ink}" stroke-width="1.5"/><path d="M-4 -250 C-24 -230 -16 -210 -26 -196 M4 -250 C22 -232 16 -212 26 -198 M0 -250 C-4 -226 4 -210 0 -192" stroke="${P.crimson}" stroke-width="5" fill="none" stroke-linecap="round"/><rect x="-7" y="-252" width="14" height="8" fill="${P.gold}"/>`,
  flute: (c) => `<g transform="rotate(-40)"><rect x="-6" y="-200" width="12" height="230" fill="#6B8F4E" stroke="${P.gold}" stroke-width="2"/>${[-170, -140, -110, -80].map(y => `<circle cx="0" cy="${y}" r="3.4" fill="${P.ink}"/>`).join('')}<path d="M0 30 C-8 44 8 54 0 70" stroke="${c.main}" stroke-width="4" fill="none"/></g>`,
  glaive: (c) => `<rect x="-5" y="-220" width="10" height="270" fill="${P.ink}"/><path d="M5 -214 C40 -250 46 -300 30 -330 C20 -290 10 -270 -5 -250 L-5 -214 Z" fill="#DCE3EC" stroke="${P.ink}" stroke-width="2"/><path d="M14 -246 C26 -262 30 -280 28 -300" stroke="${c.main}" stroke-width="3" fill="none"/><circle cx="0" cy="-214" r="9" fill="${P.gold}"/>`,
  lantern: (c) => `<rect x="-4" y="-200" width="8" height="250" fill="#4A3527"/><path d="M0 -200 C30 -200 50 -196 60 -186" stroke="#4A3527" stroke-width="6" fill="none"/><line x1="60" y1="-186" x2="60" y2="-170" stroke="${P.gold}" stroke-width="3"/><ellipse cx="60" cy="-130" rx="34" ry="42" fill="${P.crimson}" stroke="${P.gold}" stroke-width="3"/><path d="M42 -164 C34 -130 34 -130 42 -96 M78 -164 C86 -130 86 -130 78 -96 M60 -172 L60 -88" stroke="${P.gold}" stroke-width="2" fill="none"/><rect x="46" y="-176" width="28" height="8" fill="${P.gold}"/><rect x="46" y="-92" width="28" height="8" fill="${P.gold}"/><path d="M60 -84 L60 -60" stroke="${P.crimson}" stroke-width="4"/>`,
};

const COURT = {
  king_spades: { item: 'sword', hat: 'mian' },
  king_hearts: { item: 'ruyi', hat: 'mian' },
  king_diamonds: { item: 'axe', hat: 'mian' },
  king_clubs: { item: 'scroll', hat: 'mian' },
  queen_spades: { item: 'fan', hat: 'phoenixCrown' },
  queen_hearts: { item: 'lotus', hat: 'phoenixCrown' },
  queen_diamonds: { item: 'mirror', hat: 'phoenixCrown' },
  queen_clubs: { item: 'plum', hat: 'phoenixCrown' },
  jack_spades: { item: 'spear', hat: 'helmet' },
  jack_hearts: { item: 'flute', hat: 'futou' },
  jack_diamonds: { item: 'glaive', hat: 'helmet' },
  jack_clubs: { item: 'lantern', hat: 'futou' },
};

function robePattern(suit, c) {
  let out = '';
  const pts = [[205, 382], [255, 345], [345, 345], [395, 382], [300, 400], [178, 410], [422, 410]];
  pts.forEach(([x, y]) => {
    if (suit === 'spades') out += cloud(x, y, 6, c.light, { sw: 1.8 });
    else if (suit === 'hearts') out += `<path d="M${x} ${y - 10} C${x + 10} ${y - 2} ${x + 6} ${y + 8} ${x} ${y + 10} C${x - 6} ${y + 8} ${x - 10} ${y - 2} ${x} ${y - 10} Z" fill="none" stroke="${c.light}" stroke-width="2"/>`;
    else if (suit === 'diamonds') out += `<path d="M${x} ${y - 11} L${x + 9} ${y} L${x} ${y + 11} L${x - 9} ${y} Z M${x} ${y - 5} L${x + 4} ${y} L${x} ${y + 5} L${x - 4} ${y} Z" fill="none" stroke="${c.light}" stroke-width="1.8"/>`;
    else out += [0, 72, 144, 216, 288].map(a => `<circle cx="${f(x + 6 * Math.cos((a * Math.PI) / 180))}" cy="${f(y + 6 * Math.sin((a * Math.PI) / 180))}" r="4" fill="none" stroke="${c.light}" stroke-width="1.6"/>`).join('');
  });
  return out;
}

function headwear(kind, c) {
  if (kind === 'mian') {
    let tassels = '';
    for (let x = 226; x <= 374; x += 16) {
      tassels += `<line x1="${x}" y1="140" x2="${x}" y2="170" stroke="${P.gold}" stroke-width="1.5"/>`;
      [150, 160, 170].forEach((y, i) => (tassels += `<circle cx="${x}" cy="${y}" r="3" fill="${i % 2 ? P.crimson : P.goldLight}"/>`));
    }
    return `<path d="M252 176 L254 140 L346 140 L348 176 Z" fill="${c.deep}" stroke="${P.gold}" stroke-width="2.5"/><path d="M270 150 H330" stroke="${P.gold}" stroke-width="2"/><rect x="214" y="126" width="172" height="14" fill="${P.ink}" stroke="${P.gold}" stroke-width="2.5"/>${tassels}<line x1="300" y1="126" x2="300" y2="104" stroke="${P.gold}" stroke-width="4"/><circle cx="300" cy="100" r="7" fill="${P.gold}"/>`;
  }
  if (kind === 'phoenixCrown') {
    const pend = side => `<path d="M${300 + side * 72} 176 L${300 + side * 80} 236" stroke="${P.gold}" stroke-width="1.6"/>${[196, 212, 228].map(y => `<circle cx="${f(300 + side * (72 + (y - 176) * 0.13))}" cy="${y}" r="3.4" fill="${y === 212 ? c.main : P.goldLight}"/>`).join('')}`;
    return `<path d="M228 180 C232 118 368 118 372 180 C340 166 260 166 228 180 Z" fill="${P.goldLight}" stroke="${P.gold}" stroke-width="2.5"/>${[250, 275, 300, 325, 350].map((x, i) => `<circle cx="${x}" cy="${i === 2 ? 138 : 150}" r="${i === 2 ? 9 : 6}" fill="${c.main}" stroke="${P.gold}" stroke-width="2"/>`).join('')}<path d="M300 128 C292 104 272 96 258 98 M300 128 C302 102 300 88 296 76 M300 128 C310 104 330 96 344 100" stroke="${P.gold}" stroke-width="3.2" fill="none" stroke-linecap="round"/><circle cx="258" cy="98" r="4" fill="${c.main}"/><circle cx="296" cy="76" r="4" fill="${c.main}"/><circle cx="344" cy="100" r="4" fill="${c.main}"/>${pend(1)}${pend(-1)}`;
  }
  if (kind === 'helmet') {
    return `<path d="M232 186 C230 120 370 120 368 186 Z" fill="${c.deep}" stroke="${P.gold}" stroke-width="3"/><path d="M232 186 H368" stroke="${P.gold}" stroke-width="7"/><path d="M300 126 L300 184 M268 136 C266 150 264 168 264 184 M332 136 C334 150 336 168 336 184" stroke="${P.gold}" stroke-width="2.4" fill="none"/><path d="M300 126 L300 96" stroke="${P.gold}" stroke-width="5"/><path d="M300 96 C280 76 286 56 270 40 C296 50 304 66 300 96 Z" fill="${P.crimson}"/><path d="M226 186 C212 210 214 236 222 252 L240 246 L236 192 Z M374 186 C388 210 386 236 378 252 L360 246 L364 192 Z" fill="${c.deep}" stroke="${P.gold}" stroke-width="2"/>`;
  }
  // futou scholar hat with long side wings
  return `<path d="M248 178 C246 130 354 130 352 178 Z" fill="${P.ink}"/><path d="M262 140 C270 120 330 120 338 140 Z" fill="${P.ink}"/><path d="M248 168 L170 156 M352 168 L430 156" stroke="${P.ink}" stroke-width="7" stroke-linecap="round"/><ellipse cx="166" cy="155" rx="12" ry="7" fill="${P.ink}"/><ellipse cx="434" cy="155" rx="12" ry="7" fill="${P.ink}"/><path d="M248 172 H352" stroke="${P.gold}" stroke-width="3"/>`;
}

function face(rank, c) {
  const hairBack =
    rank === 'queen'
      ? `<ellipse cx="300" cy="196" rx="70" ry="60" fill="${P.ink}"/><ellipse cx="236" cy="230" rx="22" ry="38" fill="${P.ink}"/><ellipse cx="364" cy="230" rx="22" ry="38" fill="${P.ink}"/>`
      : `<ellipse cx="300" cy="196" rx="52" ry="50" fill="${P.ink}"/>`;
  const features = `<ellipse cx="300" cy="222" rx="44" ry="52" fill="${P.skin}"/>
    <ellipse cx="256" cy="226" rx="6" ry="11" fill="${P.skin}"/><ellipse cx="344" cy="226" rx="6" ry="11" fill="${P.skin}"/>
    <path d="M268 182 C278 176 290 176 296 182 C292 178 286 174 280 174" fill="${P.ink}"/>
    <path d="M304 182 C310 176 322 176 332 182 C320 174 312 174 304 182 Z" fill="${P.ink}"/>
    <path d="M274 210 Q284 202 294 210 M306 210 Q316 202 326 210" stroke="${P.ink}" stroke-width="3" fill="none" stroke-linecap="round"/>
    <path d="M276 196 Q285 190 294 194 M306 194 Q315 190 324 196" stroke="${P.ink}" stroke-width="${rank === 'queen' ? 2 : 3.4}" fill="none" stroke-linecap="round"/>
    <path d="M300 212 L296 234 L303 236" stroke="#B08A6A" stroke-width="2" fill="none"/>`;
  let extra = '';
  if (rank === 'king') {
    extra = `<path d="M278 248 C288 242 296 244 300 248 C304 244 312 242 322 248 C312 246 306 250 300 252 C294 250 288 246 278 248 Z M272 244 C262 250 258 262 262 272 M328 244 C338 250 342 262 338 272" fill="${P.ink}" stroke="${P.ink}" stroke-width="2.4"/>
      <path d="M284 258 C286 290 296 312 300 324 C304 312 314 290 316 258 C306 264 294 264 284 258 Z" fill="${P.ink}"/>
      <path d="M294 254 Q300 258 306 254" stroke="${P.crimson}" stroke-width="3" fill="none"/>`;
  } else if (rank === 'queen') {
    extra = `<path d="M290 254 Q300 262 310 254 Q300 258 290 254 Z" fill="${P.crimson}" stroke="${P.crimson}" stroke-width="2"/><circle cx="274" cy="238" r="8" fill="#F2A7A0" opacity="0.55"/><circle cx="326" cy="238" r="8" fill="#F2A7A0" opacity="0.55"/><circle cx="300" cy="190" r="3" fill="${P.crimson}"/>`;
  } else {
    extra = `<path d="M290 254 Q300 260 310 254" stroke="${P.crimson}" stroke-width="3" fill="none" stroke-linecap="round"/>`;
  }
  const neck = `<rect x="284" y="262" width="32" height="40" fill="${P.skin}"/>`;
  return { hairBack, head: `${neck}${features}${extra}`, color: c };
}

function courtHalf(rank, suit) {
  const c = SUITS[suit];
  const spec = COURT[`${rank}_${suit}`];
  const fc = face(rank, c);
  const robe = `<path d="M146 420 C146 340 200 298 300 290 C400 298 454 340 454 420 Z" fill="${c.main}"/>
    <path d="M146 420 C150 364 186 330 236 312 L246 330 C206 346 176 380 170 420 Z" fill="${c.deep}"/>
    <path d="M454 420 C450 364 414 330 364 312 L354 330 C394 346 424 380 430 420 Z" fill="${c.deep}"/>
    ${robePattern(suit, c)}
    <path d="M246 296 L300 380 L354 296" fill="none" stroke="${P.gold}" stroke-width="12" stroke-linejoin="round"/>
    <path d="M246 296 L300 380 L354 296" fill="none" stroke="${P.ivory}" stroke-width="4" stroke-linejoin="round"/>
    <path d="M300 380 L300 420" stroke="${P.gold}" stroke-width="5"/>`;
  const itemSvg = ITEMS[spec.item](c);
  const mirror = spec.item === 'lantern' ? ' scale(-1 1)' : '';
  const item = `<g transform="translate(404 376) rotate(16)${mirror}">${itemSvg}</g>`;
  const hand = `<path d="M372 420 C376 396 392 380 412 378 L420 404 C406 408 398 414 396 420 Z" fill="${c.deep}"/><circle cx="406" cy="378" r="15" fill="${P.skin}"/><path d="M394 372 Q406 366 418 372" stroke="#B08A6A" stroke-width="2" fill="none"/>`;
  const bgClouds = `${cloud(188, 96, 11, c.light, { sw: 2.2, opacity: 0.8 })}${cloud(436, 300, 9, c.light, { sw: 2, opacity: 0.6, flip: true })}`;
  const emblem = suitGlyph(suit, 168, 264, 46);
  return `${bgClouds}${emblem}${fc.hairBack}${robe}${fc.head}${headwear(spec.hat, c)}${item}${hand}`;
}

function courtCard(rank, suit) {
  const c = SUITS[suit];
  const half = courtHalf(rank, suit);
  const panel = `<defs><clipPath id="panel"><rect x="112" y="40" width="376" height="760"/></clipPath><clipPath id="top"><rect x="112" y="40" width="376" height="380"/></clipPath></defs>
    <rect x="112" y="40" width="376" height="760" fill="${c.pale}"/>
    <g clip-path="url(#panel)"><g clip-path="url(#top)">${half}</g><g transform="rotate(180 300 420)"><g clip-path="url(#top)">${half}</g></g></g>
    <rect x="112" y="40" width="376" height="760" fill="none" stroke="${P.gold}" stroke-width="3"/>
    <rect x="118" y="46" width="364" height="748" fill="none" stroke="${P.gold}" stroke-width="1"/>
    <line x1="112" y1="420" x2="488" y2="420" stroke="${P.gold}" stroke-width="3"/>
    <circle cx="300" cy="420" r="15" fill="${P.ivory}" stroke="${P.gold}" stroke-width="3"/>${suitGlyph(suit, 300, 420, 18, { inner: false })}`;
  return svgDoc(W, H, `${GRAIN}${frame()}${panel}${cornerIndex(rank, suit)}`);
}

// ---------------------------------------------------------------- jokers
function jokerCorner(color) {
  const one = 'JOKER'.split('').map((ch, i) => `<text x="62" y="${100 + i * 56}" text-anchor="middle" font-family="${FONT}" font-weight="700" font-size="54" fill="${color}">${ch}</text>`).join('');
  return `${one}<g transform="rotate(180 300 420)">${one}</g>`;
}

function joker1() {
  const body = dragon({
    curve: t => [300 + 150 * Math.sin(t * Math.PI * 2.1 + 0.4) * (1 - t * 0.25), 250 + t * 470],
    width: 34,
    body: P.royal,
    belly: P.sky,
    fin: P.gold,
    gold: P.gold,
    headScale: 1.1,
    claws: [0.2, 0.42, 0.62],
  });
  const art = `${cloud(170, 690, 18, P.sky, { sw: 4 })}${cloud(440, 600, 16, P.sky, { sw: 4, flip: true })}${cloud(430, 170, 14, P.sky, { sw: 3.4, flip: true })}${pearl(420, 220, 30, P.gold)}${body}`;
  const border = `${fretFrame(104, 52, 392, 736, 16, P.royal, 1.8)}`;
  return svgDoc(W, H, `${GRAIN}${frame()}${border}${art}${jokerCorner(P.royal)}`);
}

function joker2() {
  const art = `${cloud(160, 700, 18, '#E58C86', { sw: 4 })}${cloud(450, 640, 16, '#E58C86', { sw: 4, flip: true })}${cloud(170, 170, 14, '#E58C86', { sw: 3.4 })}
    <circle cx="420" cy="190" r="46" fill="none" stroke="${P.gold}" stroke-width="3"/><circle cx="420" cy="190" r="34" fill="${P.rosePale}" stroke="${P.gold}" stroke-width="1.5"/>
    ${phoenix(300, 390, 1.05, { main: P.crimson, deep: P.crimsonDeep, light: '#E58C86', gold: P.gold })}`;
  const border = fretFrame(104, 52, 392, 736, 16, P.crimson, 1.8);
  return svgDoc(W, H, `${GRAIN}${frame()}${border}${art}${jokerCorner(P.crimson)}`);
}

// ---------------------------------------------------------------- back
function cardBack() {
  const navy = P.navy;
  const half = (() => {
    // Everything in the top half; the bottom half is the same group rotated 180.
    const d = dragon({
      curve: t => {
        const a = Math.PI * 1.08 + t * Math.PI * 0.95;
        const r = 118 - t * 6;
        return [300 + r * Math.cos(a), 420 + r * Math.sin(a)];
      },
      width: 15,
      body: P.goldLight,
      belly: navy,
      fin: P.gold,
      gold: P.goldLight,
      eye: navy,
      claws: [0.35, 0.6],
    });
    const clouds = `${cloud(190, 150, 16, P.gold, { sw: 3, opacity: 0.75 })}${cloud(410, 150, 16, P.gold, { sw: 3, opacity: 0.75, flip: true })}${cloud(300, 238, 12, P.gold, { sw: 2.6, opacity: 0.6 })}${cloud(150, 300, 10, P.gold, { sw: 2.2, opacity: 0.5 })}${cloud(450, 300, 10, P.gold, { sw: 2.2, opacity: 0.5, flip: true })}`;
    return `${clouds}${d}`;
  })();
  const center = `<circle cx="300" cy="420" r="156" fill="none" stroke="${P.gold}" stroke-width="3"/><circle cx="300" cy="420" r="146" fill="none" stroke="${P.gold}" stroke-width="1"/>`;
  const mono = `<circle cx="300" cy="420" r="58" fill="${navy}" stroke="${P.gold}" stroke-width="3"/><circle cx="300" cy="420" r="50" fill="none" stroke="${P.gold}" stroke-width="1"/><text x="300" y="440" text-anchor="middle" font-family="${FONT}" font-weight="700" font-size="56" letter-spacing="-2" fill="${P.goldLight}">RL</text>`;
  const pearls = `${pearl(300, 268, 12, P.goldLight)}<g transform="rotate(180 300 420)">${pearl(300, 268, 12, P.goldLight)}</g>`;
  const body = `<rect width="${W}" height="${H}" fill="${navy}"/>
    <rect x="16" y="16" width="${W - 32}" height="${H - 32}" fill="none" stroke="${P.gold}" stroke-width="4"/>
    <rect x="26" y="26" width="${W - 52}" height="${H - 52}" fill="none" stroke="${P.gold}" stroke-width="1.2"/>
    ${fretFrame(36, 36, W - 72, H - 72, 20, P.gold, 2)}
    <rect x="66" y="66" width="${W - 132}" height="${H - 132}" fill="#13245A" stroke="${P.gold}" stroke-width="1.6"/>
    ${cornerOrnament(76, 76, 30, P.gold, 0)}${cornerOrnament(W - 76, 76, 30, P.gold, 90)}${cornerOrnament(W - 76, H - 76, 30, P.gold, 180)}${cornerOrnament(76, H - 76, 30, P.gold, 270)}
    ${center}${half}<g transform="rotate(180 300 420)">${half}</g>${pearls}${mono}`;
  return svgDoc(W, H, body, null);
}

// ---------------------------------------------------------------- pip decorations (400 x 300, transparent)
function pipDecoration(suit) {
  const c = SUITS[suit];
  let art = '';
  if (suit === 'spades') {
    art = `${cloud(80, 230, 14, c.light, { sw: 3.4 })}${cloud(320, 70, 12, c.light, { sw: 3, flip: true })}${dragon({ curve: t => [70 + t * 270, 140 + 55 * Math.sin(t * Math.PI * 2)], width: 20, body: c.main, belly: P.sky, fin: P.crimson, gold: P.gold, claws: [0.3, 0.6] })}${pearl(52, 80, 14, P.gold)}`;
  } else if (suit === 'hearts') {
    art = `${cloud(80, 250, 13, c.light, { sw: 3 })}${cloud(330, 240, 13, c.light, { sw: 3, flip: true })}${phoenix(200, 112, 0.44, { main: c.main, deep: c.deep, light: c.light, gold: P.gold })}`;
  } else if (suit === 'diamonds') {
    const lat = [0, 1, 2].map(i => `<path d="M200 ${40 + i * 18} L${f(330 - i * 24)} 150 L200 ${f(260 - i * 18)} L${f(70 + i * 24)} 150 Z" fill="none" stroke="${i === 1 ? P.gold : c.main}" stroke-width="${i === 1 ? 2.4 : 4}"/>`).join('');
    art = `${cloud(70, 70, 12, c.light, { sw: 3 })}${cloud(330, 230, 12, c.light, { sw: 3, flip: true })}${lat}${suitGlyph(suit, 200, 150, 90)}${fretBand(110, 272, 180, 14, P.gold, 2)}`;
  } else {
    let blossoms = '';
    [[110, 120], [180, 80], [270, 110], [320, 180], [150, 200], [240, 200]].forEach(([x, y], k) => {
      blossoms += [0, 72, 144, 216, 288].map(a => `<circle cx="${f(x + 13 * Math.cos(((a + k * 20) * Math.PI) / 180))}" cy="${f(y + 13 * Math.sin(((a + k * 20) * Math.PI) / 180))}" r="10" fill="${k % 2 ? c.light : c.main}"/>`).join('') + `<circle cx="${x}" cy="${y}" r="6" fill="${P.gold}"/>`;
    });
    art = `<path d="M40 260 C110 220 140 180 200 150 C260 120 300 140 360 90 M200 150 C190 120 170 100 180 80 M200 150 C220 180 240 190 240 200" fill="none" stroke="#4A3527" stroke-width="7" stroke-linecap="round"/>${blossoms}${cloud(330, 250, 12, c.light, { sw: 3, flip: true })}`;
  }
  return svgDoc(400, 300, art, null);
}

module.exports = { W, H, numberCard, aceCard, courtCard, joker1, joker2, cardBack, pipDecoration };
