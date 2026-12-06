# APK Technology Report — RummyCulture (`com.gameskraft.rummyculturelite`)

**Date:** 2026-11-26  
**Source APK:** `C:\Users\santh\Downloads\RummyCulture.apk`  
**SHA256:** `7FF954213F297692CD0870BA6F05832C520BF643B2BD9C5EEC9C9E5DD3037640`  
**Size:** `48,268,773` bytes (~46.03 MB)  

---

## 1. Confirmed Application Technology Stack

| Layer | Verified Finding | Evidence Source |
| :--- | :--- | :--- |
| **Primary Framework** | **React Native `0.65.1`** | `jadx-out/.../systeminfo/b.java` (`ReactNativeVersion.java`: `major=0, minor=65, patch=1`), `MainApplication.java`, `MainActivity.java` |
| **JavaScript Engine** | **V8 / JSC** (NOT Hermes) | `/assets/index.android.bundle` (12,517,398 bytes plain minified Metro JS starting with `var __BUNDLE_START_TIME__=...`); `libv8executor.so`, `libv8android.so`, `libjscexecutor.so` in `/lib/arm64-v8a` & `/lib/armeabi-v7a`; no `libhermes.so` |
| **Native Architectures** | `arm64-v8a`, `armeabi-v7a` | `/lib/` directory inspection |
| **Android SDK Targets** | `minSdkVersion: 21`, `targetSdkVersion: 30`, `compileSdkVersion: 30` | `apktool.yml`, `AndroidManifest.xml` |
| **Package / Version** | `com.gameskraft.rummyculturelite`, `versionCode: 206`, `versionName: 28.03`, `FLAVOR: practice`, `APP_TYPE: PRACTICE_APP` | `apkanalyzer apk summary`, `BuildConfig.java` |
| **OTA Updates** | Microsoft CodePush (`com.microsoft.codepush.react`) | `MainApplication.java` (`getJSBundleFile()`), `BuildConfig.java`, `PackageList.java` |

---

## 2. Verified Native & React Native Libraries (`PackageList.java` + `.so`)

- **Navigation & Screens:** `react-navigation` (`createStackNavigator`, `createSwitchNavigator`, `createBottomTabNavigator`, `createMaterialTopTabNavigator`, `createDrawerNavigator`), `react-native-screens` (`com.swmansion.rnscreens`), `react-native-gesture-handler` (`com.swmansion.gesturehandler`), `react-native-safe-area-context`, `react-native-pager-view`.
- **Animations & Graphics:** `react-native-reanimated` (`com.swmansion.reanimated`), `lottie-react-native` (`com.airbnb.android.react.lottie`), `react-native-svg` (`com.horcrux.svg`), `react-native-linear-gradient`, `react-native-fast-image`, `react-native-drop-shadow`.
- **State & Storage:** `redux`, `@react-native-async-storage/async-storage`, `SharedPreferencesManager` (custom native module), `androidx.room` / `androidx.sqlite`.
- **Networking & Real-Time:** `WebSocket`, `socket.io`, `axios`, `okhttp3`.
- **Audio & Media:** `react-native-sound` (`com.zmxv.RNSound`), `react-native-hmssdk` (100ms SDK), `react-native-webview`.
- **Payments & Analytics / Monitoring:** Juspay HyperSDK (`in.juspay.hypersdkreact`), Amazon Pay (`com.amazon.apay`), Firebase (Analytics, Crashlytics, Dynamic Links, Messaging, Perf, Remote Config), Notifee, CleverTap + Xiaomi MiPush, AppsFlyer, Mixpanel, Sentry (`io.sentry.react`), `JailMonkey`, custom `com.gameskraft.fraudsdk`.

---

## 3. Confirmed vs. Assumed

- **Confirmed:** React Native `0.65.1`, plain minified Metro JS bundle (`4,858` `__d` modules), V8/JSC native libraries, React Navigation (v4-style navigator factories), Redux, Reanimated, Lottie, SVG, Sound, WebSocket/Socket.IO, and custom Gameskraft native modules.
- **Assumed / Unverified (Requires Runtime/Video):** Exact screen-by-screen visual layout, card animations, table matchmaking rules, and server-side gameplay state machine.
