# REA Pool Complete Screen Inventory

Source: Decompiled REA JS modules (`rea/extracted-assets/scripts/js-modules/`) and `documentation/rea-references/`.
Scope: Pool Rummy (`Pool 61` = `202`, `Pool 101` = `200`, `Pool 201` = `201`; `Pool 241` is a RoyalDeckRummy extension not present in REA).

| # | Screen / Modal | Orientation | REA Source Module(s) | Key States |
| :--- | :--- | :--- | :--- | :--- |
| 1 | **Login / OTP / Compliance** | Portrait | `UI_UX_REFERENCE.md` | Phone entry, 18+ terms, 4-digit OTP, state restriction |
| 2 | **Pool Lobby** | Landscape | `module_2167.js`, `module_2168.js`, `module_2180.js`, `module_2181.js` | Online/Cash vs Practice rail, 61/101/201 Pool cards, promo cards, active games strip |
| 3 | **Table Selection** | Landscape | `module_2183.js`, `module_2184.js`, `module_2200.js` | 2P vs 6P toggle, stake list, Play / Add Cash CTA, Private room join |
| 4 | **Waiting Room & Toss** | Landscape | `module_2491.js`, `module_2505.js`, `GAMEPLAY_REFERENCE.md` | Waiting countdown, pre-toss masked names, toss card reveal, reseat transition |
| 5 | **Game Table (2P & 6P)** | Landscape | `module_2438.js`, `module_2439.js`, `module_2491.js`, `module_2526.js`, `module_2565.js`, `module_2587.js` | Initial deal, player draw, player discard, opponent turn, extra time (`45s`), drop confirm, show/declare confirm |
| 6 | **Deal History & Open Discard Modals** | Landscape | `module_2697.js`, `module_2698.js` | Open pile history popup, deal-by-deal drawer |
| 7 | **Scoreboard (`ScoreWindow`)** | Landscape | `module_1918.js`–`module_1923.js` | Waiting for declare (`declare_pending`), deal scores, cumulative scores, Rejoin, Split vote, Next Deal countdown |
| 8 | **Results (`ScoreWindowUpsell`)** | Landscape | `module_2647.js`, `module_2650.js`, `module_2651.js` | Winner/loser rank chip (`130×130` / `80×80`), prize won banner, Play Again / Go to Lobby |
