# Windows Environment Audit Report

**Audit Date:** 2026-11-26  
**Workspace:** `D:\personal\Rummy game\Rummy Game`  

---

## 1. System & Hardware Summary

| Property | Value |
| :--- | :--- |
| **OS** | Microsoft Windows 11 Home Single Language (10.0.26300, Build 26300) |
| **System Architecture** | 64-bit |
| **CPU** | 13th Gen Intel(R) Core(TM) i5-13420H (8 cores) |
| **RAM** | 15.7 GB |
| **Disk `C:` Free / Total** | 21.66 GB / 325.42 GB |
| **Disk `D:` Free / Total** | 25.73 GB / 150.00 GB |
| **PowerShell Version** | 5.1.26100.9818 |

---

## 2. Environment Variables

| Variable | Current Value | Status |
| :--- | :--- | :--- |
| `JAVA_HOME` | `C:\Program Files\Eclipse Adoptium\jdk-17.0.21.10002-hotspot\` | Set and valid |
| `ANDROID_HOME` | *(Not set)* | **Missing** (SDK exists at `C:\Users\santh\AppData\Local\Android\Sdk`) |
| `ANDROID_SDK_ROOT` | *(Not set)* | **Missing** (SDK exists at `C:\Users\santh\AppData\Local\Android\Sdk`) |
| `PATH` | Includes JDK 17 `bin`, Node.js, Git, `uv` (`~/.local/bin`), npm | Missing Android SDK `platform-tools` and `cmdline-tools\latest\bin` |

---

## 3. Installed Tools & Versions

| Tool | Status | Version / Details | Path |
| :--- | :--- | :--- | :--- |
| **Java (`java`)** | Installed | OpenJDK `17.0.21.1` (Temurin) | `C:\Program Files\Eclipse Adoptium\jdk-17.0.21.10002-hotspot\bin\java.exe` |
| **Java Compiler (`javac`)** | Installed | `17.0.21.1` | `C:\Program Files\Eclipse Adoptium\jdk-17.0.21.10002-hotspot\bin\javac.exe` |
| **Node.js (`node`)** | Installed | `v24.19.0` | `C:\Program Files\nodejs\node.exe` |
| **npm (`npm.cmd`)** | Installed | `11.17.0` (`npm.ps1` blocked by ExecutionPolicy) | `C:\Program Files\nodejs\npm.ps1` / `npm.cmd` |
| **Git (`git`)** | Installed | `2.56.1.windows.1` | `C:\Program Files\Git\cmd\git.exe` |
| **Android SDK** | Installed (Partial) | `platforms/android-35`, `build-tools/34.0.0`, `35.0.0`, `ndk`, `cmake` | `C:\Users\santh\AppData\Local\Android\Sdk` |
| **ADB (`adb`)** | Installed (Not on `PATH`) | `1.0.41` (Version `37.0.3-16887417`) | `C:\Users\santh\AppData\Local\Android\Sdk\platform-tools\adb.exe` |
| **Android Cmdline Tools** | Installed (Not on `PATH`) | `latest` (`apkanalyzer.bat`, `avdmanager.bat`, `sdkmanager.bat`, etc.) | `C:\Users\santh\AppData\Local\Android\Sdk\cmdline-tools\latest\bin` |
| **Package Managers** | Installed | `winget`, `uv` | `winget.exe`, `C:\Users\santh\.local\bin\uv.exe` |

---

## 4. Missing Tools

| Tool | Status | Notes |
| :--- | :--- | :--- |
| **Android Studio** | Missing | Not found in `Program Files`, `Program Files (x86)`, or `LocalAppData\Programs` |
| **Android Emulator & System Images** | Missing | `emulator` and `system-images` directories not present in Android SDK |
| **JADX (`jadx` / `jadx-gui`)** | Missing | Required for Phase 5 static APK inspection |
| **APKTool (`apktool`)** | Missing | Required for Phase 5 resource/manifest decoding |
| **Python (`python` / `pip`)** | Missing | `python` points to Microsoft Store App Execution Alias; `uv` is available to install Python |
| **Maestro (`maestro`)** | Missing | Required for Phase 10 automated Android UI testing |

---

## 5. Compatibility & Environment Issues

1. **PowerShell Script Execution Policy:** Running `npm` in PowerShell fails on `npm.ps1` because script execution is disabled (`running scripts is disabled on this system`). Workaround: invoke `npm.cmd`, or set `Set-ExecutionPolicy -Scope CurrentUser RemoteSigned` (with user approval).
2. **Unset Android Environment Variables:** `ANDROID_HOME` and `ANDROID_SDK_ROOT` are not set, and `platform-tools` / `cmdline-tools\latest\bin` are not on `PATH`, so `adb` and `apkanalyzer` cannot be invoked directly by name.
3. **Low Free Disk Space on `C:`:** `C:` has **21.66 GB** free. Installing Android Studio + Android Emulator + an x86_64 system image (often 8–12 GB combined) will leave `C:` tight. Using a physical Android device via USB debugging (if available) would save significant disk space.
4. **Node.js Version (`v24.19.0`):** Current version is Node 24; React Native projects typically target Node 20/22 LTS, though Node 24 generally works—this will be verified during Phase 9 project setup.

---

## 6. Reference APK Discovery

- **Status:** Found
- **Path:** `C:\Users\santh\Downloads\RummyCulture.apk`
- **File Size:** `48,268,773` bytes (~46.03 MB)
- **Last Modified:** `2026-11-25 22:32:29`
- **SHA256:** `7FF954213F297692CD0870BA6F05832C520BF643B2BD9C5EEC9C9E5DD3037640`

---

## 7. Recommended Next Actions (Phase 2)

Before proceeding with Phase 2 installations and configuration, please confirm/approve:

1. **Configure User Environment Variables:** Set `ANDROID_HOME` and `ANDROID_SDK_ROOT` to `C:\Users\santh\AppData\Local\Android\Sdk` and add `platform-tools` and `cmdline-tools\latest\bin` to User `PATH` (preserving all existing values).
2. **Install Missing Inspection & Testing Tools:**
   - **JADX** (from official GitHub `skylot/jadx` or `winget`).
   - **APKTool** (official `apktool.org` `.jar` + wrapper).
   - **Python** (via `uv` or official `winget` Python 3.12).
   - **Maestro** (official `maestro.dev` CLI).
3. **Android Runtime Choice (Phase 6):**
   - Confirm whether you have a **physical Android device** (with USB debugging) or want to install the **Android Emulator + System Image** (and optionally **Android Studio**) on `C:` (noting 21.66 GB free space).
4. **PowerShell ExecutionPolicy (Optional):** Approve `Set-ExecutionPolicy -Scope CurrentUser RemoteSigned` so `npm` works directly in PowerShell without `.cmd`.
