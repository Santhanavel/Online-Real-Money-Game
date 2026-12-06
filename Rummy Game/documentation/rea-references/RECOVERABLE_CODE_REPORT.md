# Recoverable Code Report — RummyCulture APK

**Date:** 2026-11-26  
**Tools Used:** `apkanalyzer`, `apktool 3.0.3`, `jadx 1.5.7` (5,223 classes processed; 25 minor method decompilation errors)  

> **Note:** Decompiled DEX output (`jadx-out`) and minified Metro JS (`index.android.bundle`) are compiled/bundled artifacts, **not** original source code. Proprietary logic is not copied or reproduced.

---

## 1. Custom Native Android Modules (`com.gameskraft.rummyculture`)

| Class | Purpose (Observed from Public Signatures) | `@ReactMethod` Count |
| :--- | :--- | :--- |
| `MainApplication` | `ReactApplication` entry point; initializes CleverTap, SoLoader, CodePush bundle loader, and registers native packages | — |
| `MainActivity` | `ReactActivity` (`portrait`, `singleTask`); handles deep links (`nrh9x.app.goo.gl`, `links.rummyculture.com`, `rummyculture.onelink.me`), notification intent extras, and immersive UI flags | — |
| `BackgroundTimerModule` | Background timer bridge for JS | 5 |
| `GetDimensionsModule` | Screen/window dimensions and logged-in immersive mode state | 4 |
| `InstalledAppRetrieverRNModule` | Installed app enumeration | 2 |
| `RNInstalledApps` | Installed app checks | 3 |
| `RNSystemNavigation` | Android system navigation bar control | 2 |
| `NotificationManager` | Custom notification handling | 1 |
| `SharedPreferencesManager` | Native key-value storage bridge | 3 |
| `UpdateManager` | In-app update management | 3 |
| `Utilities` | General native utility bridge | 1 |
| `MyFirebaseMessagingService` | FCM push notification receiver | — |
| `MiPushModule` / `MiPushPackage` | Xiaomi MiPush bridge | — |

---

## 2. Fraud & Device Telemetry SDK (`com.gameskraft.fraudsdk`)

Packages present in `jadx-out/sources/com/gameskraft/fraudsdk/`:
- `features/AppCloning`
- `features/LocationHandler`
- `Logger`, `Profiling`, `StoreLoader`, `helpers`, `workmanager` (`configs`, `workers`), `FDsdkPakage`

---

## 3. JS Bundle Indicators (`assets/index.android.bundle`)

- **Size:** `12,517,398` bytes (~11.94 MB), **4,858** Metro `__d(function...)` modules.
- **Navigation Factories:** `createSwitchNavigator`, `createStackNavigator`, `createBottomTabNavigator`, `createMaterialTopTabNavigator`, `createDrawerNavigator`.
- **Domain Signal Counts (string/identifier occurrences):**
  - `Declare`: 641
  - `Lobby`: 608
  - `Meld`: 431
  - `Toss`: 285
  - `GameTable`: 187
  - `Scoreboard`: 32
  - `PureSequence`: 4
