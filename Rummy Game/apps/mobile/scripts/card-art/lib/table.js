// Table artwork: seamless blue felt and a blurred Chinese palace room.
const { PALETTE: P, cloud, fretBand, f } = require('./components');

// 1600 x 700. Tile is 200 x 175 so the pattern repeats an exact number of times
// across the image (8 x 4) and the image itself tiles seamlessly.
function felt() {
  const tw = 200;
  const th = 175;
  // Each motif sits fully inside the tile so nothing is cut at tile edges.
  const tile = `${cloud(70, 60, 9, '#2A4F9E', { sw: 2.2, opacity: 0.5 })}${cloud(150, 140, 7, '#2A4F9E', { sw: 2, opacity: 0.4, flip: true })}
    <path d="M160 30 l6 6 l-6 6 l-6 -6 Z M40 130 l6 6 l-6 6 l-6 -6 Z" fill="none" stroke="#2A4F9E" stroke-width="1.6" opacity="0.45"/>`;
  return `<svg xmlns="http://www.w3.org/2000/svg" width="1600" height="700" viewBox="0 0 1600 700">
  <defs>
    <pattern id="motif" width="${tw}" height="${th}" patternUnits="userSpaceOnUse">${tile}</pattern>
    <filter id="nap" x="0" y="0" width="100%" height="100%">
      <feTurbulence type="fractalNoise" baseFrequency="0.75" numOctaves="3" seed="11" stitchTiles="stitch" result="n"/>
      <feColorMatrix type="matrix" values="0 0 0 0 0.08  0 0 0 0 0.14  0 0 0 0 0.35  0 0 0 0.22 0"/>
    </filter>
  </defs>
  <rect width="1600" height="700" fill="#12306F"/>
  <rect width="1600" height="700" fill="url(#motif)"/>
  <rect width="1600" height="700" filter="url(#nap)"/>
</svg>`;
}

function roof(cx, y, w, color, gold) {
  const h = w * 0.16;
  return `<path d="M${f(cx - w / 2)} ${f(y)} C${f(cx - w * 0.36)} ${f(y - h * 0.2)} ${f(cx - w * 0.28)} ${f(y - h * 0.8)} ${f(cx - w * 0.2)} ${f(y - h)} L${f(cx + w * 0.2)} ${f(y - h)} C${f(cx + w * 0.28)} ${f(y - h * 0.8)} ${f(cx + w * 0.36)} ${f(y - h * 0.2)} ${f(cx + w / 2)} ${f(y)} C${f(cx + w * 0.42)} ${f(y + h * 0.1)} ${f(cx - w * 0.42)} ${f(y + h * 0.1)} ${f(cx - w / 2)} ${f(y)} Z" fill="${color}"/>
    <path d="M${f(cx - w * 0.2)} ${f(y - h)} L${f(cx + w * 0.2)} ${f(y - h)}" stroke="${gold}" stroke-width="4"/>`;
}

function lantern(x, y, s) {
  return `<g transform="translate(${x} ${y}) scale(${s})">
    <line x1="0" y1="-200" x2="0" y2="-62" stroke="#2A1A14" stroke-width="3"/>
    <circle cx="0" cy="0" r="120" fill="url(#lglow)"/>
    <rect x="-22" y="-66" width="44" height="12" fill="#B8923A"/>
    <ellipse cx="0" cy="0" rx="48" ry="58" fill="#C62F2A"/>
    <path d="M-24 -52 C-36 0 -36 0 -24 52 M24 -52 C36 0 36 0 24 52 M0 -58 L0 58" stroke="#E8B84A" stroke-width="2.4" fill="none" opacity="0.8"/>
    <rect x="-22" y="54" width="44" height="12" fill="#B8923A"/>
    <path d="M-6 66 L-8 100 M0 66 L0 104 M6 66 L8 100" stroke="#C62F2A" stroke-width="3"/>
  </g>`;
}

// 1920 x 1080. Rendered sharp, then blurred by the generator.
function room() {
  let pillars = '';
  [180, 520, 1400, 1740].forEach(x => {
    pillars += `<rect x="${x - 34}" y="300" width="68" height="780" fill="#5A1A22"/><rect x="${x - 34}" y="300" width="14" height="780" fill="#7A2A30"/><rect x="${x - 44}" y="290" width="88" height="24" fill="#B8923A"/>`;
  });
  let lattice = '';
  for (let i = 0; i < 6; i++) {
    const x = 620 + i * 115;
    lattice += `<rect x="${x}" y="360" width="100" height="250" fill="none" stroke="#8FB4DE" stroke-width="3" opacity="0.35"/><path d="M${x} 485 H${x + 100} M${x + 50} 360 V610" stroke="#8FB4DE" stroke-width="2" opacity="0.3"/>`;
  }
  const clouds = [[300, 140, 30], [900, 110, 26], [1500, 150, 32], [1180, 220, 20], [620, 230, 18]]
    .map(([x, y, r], i) => cloud(x, y, r, '#E3EEF8', { sw: 5, opacity: 0.45, flip: i % 2 === 1 }))
    .join('');
  const eaves = `${fretBand(0, 270, 1920, 26, '#B8923A', 3)}`;
  return `<svg xmlns="http://www.w3.org/2000/svg" width="1920" height="1080" viewBox="0 0 1920 1080">
  <defs>
    <linearGradient id="sky" x1="0" y1="0" x2="0" y2="1">
      <stop offset="0" stop-color="#9CC3EA"/><stop offset="0.45" stop-color="#4E7FC2"/><stop offset="1" stop-color="#0E1D45"/>
    </linearGradient>
    <radialGradient id="lglow" cx="0.5" cy="0.5" r="0.5">
      <stop offset="0" stop-color="#FFD89A" stop-opacity="0.65"/><stop offset="1" stop-color="#FFD89A" stop-opacity="0"/>
    </radialGradient>
    <radialGradient id="vignette" cx="0.5" cy="0.62" r="0.62">
      <stop offset="0" stop-color="#050A1A" stop-opacity="0.62"/><stop offset="0.6" stop-color="#050A1A" stop-opacity="0.35"/><stop offset="1" stop-color="#050A1A" stop-opacity="0.7"/>
    </radialGradient>
  </defs>
  <rect width="1920" height="1080" fill="url(#sky)"/>
  ${clouds}
  ${roof(960, 250, 1500, '#16244A', '#B8923A')}
  ${roof(960, 120, 700, '#1F3A8A', '#B8923A')}
  <rect x="0" y="262" width="1920" height="40" fill="#14275C"/>
  ${eaves}
  <rect x="0" y="300" width="1920" height="780" fill="#1A2C5E"/>
  ${lattice}
  ${pillars}
  <rect x="0" y="760" width="1920" height="320" fill="#0F1C40"/>
  ${lantern(350, 420, 1.2)}${lantern(1570, 420, 1.2)}${lantern(800, 340, 0.8)}${lantern(1120, 340, 0.8)}
  <rect width="1920" height="1080" fill="url(#vignette)"/>
</svg>`;
}

module.exports = { felt, room };
