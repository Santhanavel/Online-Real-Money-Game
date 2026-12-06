# Tools Installation & Configuration Report (Phase 2)

**Date:** 2026-11-26  
**Workspace:** `D:\personal\Rummy game\Rummy Game`  

---

## 1. Environment Variables Configured (User Scope)

All existing User `PATH` entries were preserved.

| Variable | Value |
| :--- | :--- |
| `ANDROID_HOME` | `C:\Users\santh\AppData\Local\Android\Sdk` |
| `ANDROID_SDK_ROOT` | `C:\Users\santh\AppData\Local\Android\Sdk` |

### Directories Appended to User `PATH`
- `C:\Users\santh\AppData\Local\Android\Sdk\platform-tools`
- `C:\Users\santh\AppData\Local\Android\Sdk\cmdline-tools\latest\bin`
- `C:\Users\santh\tools\jadx\bin`
- `C:\Users\santh\tools\apktool`
- `C:\Users\santh\tools\maestro\bin`

*(Note: `C:\Users\santh\.local\bin` for `uv` and `python` was already present in User `PATH`.)*

---

## 2. Installed & Verified Tools

| Tool | Source | Install Path | Verified Version | Verification Command & Status |
| :--- | :--- | :--- | :--- | :--- |
| **JADX** | Official GitHub (`skylot/jadx` `v1.5.7`) | `C:\Users\santh\tools\jadx\bin\jadx.bat` | `1.5.7` | `jadx --version` → Passed |
| **APKTool** | Official GitHub (`iBotPeaches/Apktool` `v3.0.3` + official `apktool.bat`) | `C:\Users\santh\tools\apktool\apktool.bat` (`apktool.jar`) | `3.0.3` | `apktool --version` → Passed (see note below on `pause`) |
| **Python** | `uv python install 3.12 --default` | `C:\Users\santh\.local\bin\python.exe` | `Python 3.12.13` | `python --version` → Passed |
| **pip** | Bundled with CPython 3.12 (`uv`) | `python -m pip` | `pip 26.1.2` | `python -m pip --version` → Passed (`pip.exe` not standalone on `PATH`; use `python -m pip` or `uv pip`) |
| **Maestro** | Official GitHub (`mobile-dev-inc/Maestro` `cli-2.12.1`) | `C:\Users\santh\tools\maestro\bin\maestro.bat` | `2.12.1` | `maestro --version` → Passed |
| **ADB** | Existing Android SDK | `C:\Users\santh\AppData\Local\Android\Sdk\platform-tools\adb.exe` | `1.0.41` (`37.0.3-16887417`) | `adb version` → Passed |
| **APK Analyzer** | Existing Android SDK | `C:\Users\santh\AppData\Local\Android\Sdk\cmdline-tools\latest\bin\apkanalyzer.bat` | Android SDK `cmdline-tools/latest` | `apkanalyzer.bat --help` → Passed (prints usage) |
| **Java / javac** | Existing Temurin JDK 17 | `C:\Program Files\Eclipse Adoptium\jdk-17.0.21.10002-hotspot\bin\` | `17.0.21.1` | `java -version`, `javac -version` → Passed |
| **Node.js / npm** | Existing Node.js | `C:\Program Files\nodejs\` | Node `v24.19.0`, npm `11.17.0` | `node -v`, `npm.cmd -v` → Passed |
| **Git** | Existing Git for Windows | `C:\Program Files\Git\cmd\git.exe` | `2.56.1.windows.1` | `git --version` → Passed |

---

## 3. Skipped / Unchanged Items (Per User Instructions)

- **Android Studio & Android Emulator:** Intentionally not installed; physical Android device will be used in Phase 6.
- **PowerShell ExecutionPolicy:** Left unchanged; `npm.cmd` is used instead of `npm.ps1`.
- **Existing Projects:** Untouched; no existing files deleted or modified.

---

## 4. Known Quirks & Notes

1. **APKTool `pause` prompt:** The official Windows `apktool.bat` wrapper ends with `pause` (`Press any key to continue . . .`). In automated/non-interactive invocations, pipe a newline (e.g., `echo. | apktool ...`) or invoke `java -jar C:\Users\santh\tools\apktool\apktool.jar` directly.
2. **pip invocation:** `pip` as a standalone command is not on `PATH`; invoke via `python -m pip` or `uv pip`.
3. **Storage Impact:**
   - `C:` free space: **21.14 GB** / 325.42 GB (~0.52 GB used for Python 3.12, JADX, APKTool, and Maestro).
   - `D:` free space: **25.73 GB** / 150.00 GB (unchanged).
4. **New Terminal Sessions:** Existing open terminals must be restarted (or reload `PATH` / `ANDROID_HOME` / `ANDROID_SDK_ROOT`) to pick up the updated User environment variables.
