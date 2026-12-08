# Chinese dragon deck generator

This folder builds the RummyLife card and table art from code: SVG templates rendered to PNG with Sharp. No image is drawn by hand or by AI, so you can change a colour or a motif and rebuild the whole deck in about 25 seconds.

## Regenerate

```sh
cd apps/mobile/scripts/card-art
npm install          # once; installs Sharp into this folder only, not into the app
npm run generate     # writes 61 PNGs, manifest.json and contact-sheet.png
npm run validate     # checks every file and writes VALIDATION.md
```

The output goes to `apps/mobile/src/assets/art/`:

| Path | Size | Notes |
|---|---|---|
| `cards/{ace,2..10,jack,queen,king}_{spades,hearts,diamonds,clubs}.png` | 600 × 840 | 52 standard cards |
| `cards/joker_1.png` | 600 × 840 | Blue celestial dragon |
| `cards/joker_2.png` | 600 × 840 | Red phoenix |
| `cards/back.png` | 600 × 840 | Navy and gold, twin dragons, "RL" monogram |
| `cards/pip_{suit}.png` | 400 × 300 | Transparent ornaments |
| `table/felt.png` | 1600 × 700 | Seamless blue felt |
| `table/room.png` | 1920 × 1080 | Blurred palace room with lanterns |

Every PNG is sRGB with an embedded sRGB ICC profile. Only the pip ornaments have transparency.

## Safety

`generate.js` will not overwrite a file it didn't create (as recorded in `manifest.json`). To override that, pass `node generate.js --force`.

`validate.js` compares the art that was there before the first run (the avatars and the older `.jpg` art) against `art-baseline.json` and reports any change.

## Where things live

- `lib/components.js`: the palette, suit colours, suit glyphs with engraved inner motifs, auspicious clouds, key-pattern (fret) borders, corner brackets, the parametric dragon (body built along any curve), the flaming pearl and the phoenix.
- `lib/cards.js`: the shared card frame and corner index, pip layouts, aces, the 12 court figures, jokers, back and pip ornaments.
- `lib/table.js`: felt and room.
- `generate.js`: renders, exports, writes the manifest and builds the contact sheet.
- `validate.js`: checks names, dimensions, format, colour space, ICC profile and alpha, and confirms the earlier art was not touched.

## Common edits

- **Colours:** change `PALETTE` or `SUITS` in `lib/components.js`.
- **Court cards:** each one is a combination of headwear (by rank) and the item it holds (by suit), set in the `COURT` table in `lib/cards.js`. Items are defined in `ITEMS`.
- **Pip positions:** `LAYOUT` in `lib/cards.js`.
- **Dragon pose:** change the `curve` function passed to `dragon()`. Index `t = 0` is the head.

## Known limitation

The card back is identical when rotated 180°, except for the "RL" monogram. Letters can't read the same upside down.
