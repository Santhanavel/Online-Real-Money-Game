# REA Design System Reference

Documented from `documentation/rea-references/` and measured assets in `rea/extracted-assets/`. Values not present in the preserved REA references are explicitly marked as **Not Documented**.

---

## 1. Color Palette

| Token | Hex / Value | Usage |
| :--- | :--- | :--- |
| Primary Brand Maroon | `#4A0A0E` → `#7B1117` (`#5B0B10`) | Lobby / Splash gradient backdrop |
| Auth Background | `#12161D` | Login / OTP / Compliance screens |
| Primary CTA Green | `#1CA848` (`#47C147` / `#175C17`) | `SELECT TABLE`, `ADD CASH`, `PLAY`, `Show`, `+ Game` |
| Secondary CTA Gold | `#D4A024` / `#E5A91A` (`#FDC830`) | `Continue`, `Confirm`, `Sort`, `Group`, Wild Joker highlights |
| Danger / Extra Timer | `#D93025` (`#DB192C`) | `45s` Extra timer, `DROPPED`, `Eliminated` |
| Mode: `POINTS` | `#4B1C8C` | Points mode card accent |
| Mode: `101 POOL` | `#0D7A3E` | 101 Pool mode card accent |
| Mode: `DEALS` | `#14489E` | Deals mode card accent |
| Mode: `61 POOL` | `#0C6E7C` | 61 Pool mode card accent |
| Mode: `201 POOL` | `#9E1B24` | 201 Pool mode card accent |
| Table Felt | `#0D5C2E` → `#073A1C` | Radial green felt oval |
| Table Outer Frame | `#0E1116` | Landscape gameplay outer frame |
| System / Error Modal | `#0B3B1E` | Dark green modal / toast surface |

---

## 2. Typography

- **Primary UI (`Barlow`):** Regular, Medium, SemiBold, Bold, Italic, Condensed
- **Secondary UI (`DM Sans`, `Open Sans`, `Lato`, `Roboto`):** Regular, Medium, SemiBold, Bold
- **Monospace (`FiraMono-Medium`):** Turn timers, table IDs, numeric counters
- **Currency (`Indian-Rupee`):** `₹` glyph rendering

---

## 3. Measured Card & Animation Specs

- **Extracted Card PNG Sizes (`rea/extracted-assets/designs/cards/`):**
  - `3x` / `5x` standard & theme cards: **`129 × 181` px** (aspect ratio `~0.713`)
  - `minified3x` cards: **`73 × 97` px**
- **Current Mobile `PlayingCard` Sizes:** Hand `62 × 88` (`reaCardEngine.ts`), Deck `46 × 64`, Tucked Wild `38 × 54` (`-90deg`), Scoreboard mini `26 × 36`.
- **Card Lift:** REA spec `-14dp`, `120ms` spring (`RECREATION_BLUEPRINT.md:L55`); current app uses `-12`.
- **Turn Timer Ring:** REA spec `24s` green SVG `strokeDashoffset` ring → `45s` red `Extra` timer (`ANIMATION_REFERENCE.md:L16`).

---

## 4. Table & Lobby Composition

- **Lobby:** Top header bar (avatar, `VIP`/`CLUB`, `OFFERS`, `BONUS`, `ADD CASH` pill), **Left Navigation Rail** (`CASH GAME`, `TOURNAMENT`, `PRACTICE`, `MY GAMES`), center mode card carousel, bottom utility bar, and left slide-over Account/Wallet drawer.
- **Game Table:** Landscape oval green felt (`#0E1116` frame), top HUD bar (Exit, battery %, mode/stake/prize, Deal & Table ID, wallet chip, Settings), 6-seat top-rim avatars with 24s/45s rings, center Closed Deck + tucked Wild Joker + Open Deck + `SHOW HERE` drop target, bottom-left `+ Game`, bottom-center `Drop`, bottom-right contextual `Sort` / `Group` / `Show` / `Discard`.

---

## 5. Measurements Not Documented in Preserved REA References

- Exact numeric button heights, horizontal/vertical padding, border radii, elevation/shadow parameters, gradient angles, icon dp sizes, spacing scale, and exact `(x, y)` seat coordinates.
