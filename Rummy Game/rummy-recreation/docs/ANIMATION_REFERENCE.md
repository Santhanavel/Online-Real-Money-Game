# Animation Reference — RummyCulture

**Date:** 2026-11-26  

---

## 1. Observable UI & Gameplay Animations (From V1b & V2–V5)

| Interaction / Event | Observed Behavior | Evidence Source |
| :--- | :--- | :--- |
| **Splash & Brand Intro** | Maroon splash (`R CASH`) -> centered logo + sequential trust badge reveal | V3 (`00:07–00:13`) |
| **Orientation Transition** | Portrait (Auth) -> Landscape (Lobby & Gameplay) | V3 (`00:30–00:31`) |
| **Toss & Re-seating** | Cards dealt face-up to all seats; `TOSS WON` badge + `"Re-seating players after toss"` toast | V1b (`00:00–00:03`) |
| **Card Sort / Group** | Smooth horizontal reordering of 13-card hand into suit/sequence clusters | V1b (`00:08`, `08:02`, `17:11`) |
| **Card Selection & Draw/Discard** | Selected cards lift vertically; drawn card inserts into hand; discarded card moves to Open Deck | V1b (`00:11–00:13`, `09:17–09:22`) |
| **Turn Timer Ring** | Green circular progress ring around active player's avatar (`24s` -> `0s`), switching to red `Extra 45s` badge | V1b (`00:04–02:15`) |
| **Drop / Declare Banners** | Bottom/top translucent dark toast banners (`"You've dropped..."`, `"Jayhanuman made a valid declaration..."`) | V1b (`03:47`, `04:50`) |
| **Modals & Drawers** | Slide-over account/wallet drawers; centered confirmation & scoreboard/split modals | V1b (`12:58`, `28:52`), V4 (`00:05`), V5 (`01:49`) |

---

## 2. APK Animation & Sound Mapping
- **Animation Engine:** `react-native-reanimated`, `lottie-react-native`, `react-native-gesture-handler`, `react-native-screens`.
- **Audio Cues (`res/raw/*.mp3`):** `toss_win_v1.mp3`, `cardshuffle.mp3`, `deal.mp3`, `pick_card.mp3`, `discard_card.mp3`, `player_turn.mp3`, `other_player_turn_sound.mp3`, `timer_tick.mp3`, `drop.mp3`, `declare.mp3`, `wrong_declare.mp3`, `winning_sound.mp3`.
