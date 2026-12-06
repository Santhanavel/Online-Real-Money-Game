# Application Structure — RummyCulture (`com.gameskraft.rummyculturelite`)

**Date:** 2026-11-26  

---

## 1. High-Level Architecture

```text
Android Native Shell (MainApplication / MainActivity, Portrait, singleTask)
 ├── React Native 0.65.1 Runtime (V8 / JSC + CodePush OTA)
 ├── Native Bridges (Custom Gameskraft modules + RN community packages)
 │    ├── UI/Media: Reanimated, Gesture Handler, Screens, SVG, Lottie, FastImage, Sound
 │    ├── Storage: AsyncStorage, SharedPreferencesManager
 │    ├── Networking: WebSocket, Socket.IO, OkHttp/Axios
 │    ├── Security/Telemetry: FraudSDK, JailMonkey, Sentry, Crashlytics
 │    └── Payments/Push: Juspay HyperSDK, Amazon Pay, FCM, Notifee, CleverTap, MiPush
 └── JS Application Bundle (assets/index.android.bundle, 4,858 Metro modules)
      ├── Navigation (React Navigation: Switch, Stack, BottomTab, MaterialTopTab, Drawer)
      ├── State Management (Redux)
      ├── Design System ("odin" core assets/icons + Barlow/DMSans/OpenSans fonts)
      └── Rummy Domain Modules (Lobby, Toss, GameTable, Meld, Declare, Scoreboard)
```

---

## 2. Manifest & Entry Points (`AndroidManifest.xml`)

- **Launcher Activity:** `com.gameskraft.rummyculture.MainActivity` (`screenOrientation="portrait"`, `launchMode="singleTask"`, `windowSoftInputMode="adjustPan"`).
- **Deep Links:**
  - `https://nrh9x.app.goo.gl/`
  - `https://links.rummyculture.com/`
  - `https://rummyculture.onelink.me/WTkY`
- **Permissions:** Internet, Network/Wi-Fi state, Camera, Storage, Fine/Coarse Location, Phone State, Contacts, Calendar, Biometric/Fingerprint, Audio/Bluetooth, Vibration, Wake Lock, System Alert Window.

---

## 3. Observable Functional Modules (From Native + Resource + Bundle Signals)

1. **App Launch & OTA Update:** Splash/CodePush check (`UpdateManager`, CodePush).
2. **Authentication & Onboarding:** Deep links, SMS retriever (`me.furtado.smsretriever`), onboarding audio cues (`onboarding_*.mp3`).
3. **Lobby & Navigation:** Bottom tabs, top tabs (game types with `lobby_game_type_tab_sound.mp3`), drawer, `enterlobby.mp3`.
4. **Rummy Gameplay Table:**
   - Toss (`toss_win_v1.mp3`)
   - Card dealing & shuffling (`deal.mp3`, `shuffle.mp3`, `cardshuffle.mp3`)
   - Turn management & timer (`player_turn.mp3`, `other_player_turn_sound.mp3`, `timer_tick.mp3`)
   - Card actions (`pick_card.mp3`, `discard_card.mp3`, `hand_action.mp3`)
   - Melding, Drop, Declare, Scoreboard (`drop.mp3`, `declare.mp3`, `wrong_declare.mp3`, `winning_sound.mp3`)
   - Card visual themes (Default, Grand, Majestic, Regal)
5. **Wallet & Payments (Practice/Cash):** Juspay HyperSDK, Amazon Pay, UPI intent queries, `add_cash_successful.mp3`.
6. **Notifications & Live/Support:** FCM, Notifee, CleverTap, 100ms (`react-native-hmssdk`), WebView.

---

## 4. Next Step

Proceed to **Phase 3 (YouTube Reference Analysis)** once you provide the YouTube video links (or local video files/screenshots).
