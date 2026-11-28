# Episeerr Android App

Android TV / mobile client for [Episeerr](https://github.com/vansmak/episeerr). Optional companion app — Episeerr runs fully without it. Browse your Series/Movies library with bulk rule assignment, handle pending deletion approvals, missed watch events, and watchlist requests, review activity logs, and configure services, all from your phone or TV.

## Building

APKs are automatically built via GitHub Actions on every push to `main`, and published as the **[Latest Release](https://github.com/vansmak/EpiseerrApp/releases/latest)** — always the current `main`, no manual version bumps needed. You can also trigger a build manually from the Actions tab. No secrets or signing setup required: debug builds use a stable keystore committed to the repo (`app/debug.keystore`, standard debug password, not sensitive), so a new install always upgrades cleanly over the last one instead of needing an uninstall first.

---

## Download the APK

**Easiest:** grab `EpiseerrApp-latest.apk` from the **[Latest Release](https://github.com/vansmak/EpiseerrApp/releases/latest)** page.

**Or, to get an exact build from a specific commit:**
1. Go to the repo on GitHub → **Actions** tab
2. Click the workflow run you want
3. Scroll to **Artifacts** at the bottom, download **Episeerr-debug**, extract the zip — the APK is inside (artifacts expire after 30 days; the Release above doesn't)

---

## Install on Android TV or Mobile

### Sideloading on Android TV

1. On your Android TV, enable **Developer options**:
   - Go to **Settings → Device Preferences → About**
   - Click **Build** 7 times to unlock developer options
   - Go back to **Settings → Device Preferences → Developer options**
   - Enable **USB debugging** and **Unknown sources** (or **Install unknown apps**)

2. Transfer the APK to the TV:
   - Via USB drive: copy APK to a USB stick and open it with a file manager app (e.g. FX File Explorer)
   - Via ADB over network:
     ```bash
     adb connect <tv-ip-address>
     adb install app-debug.apk
     ```
   - Via file sharing: upload to Google Drive / Dropbox and download on the TV

### Sideloading on Android Mobile

1. On your phone, go to **Settings → Apps → Special app access → Install unknown apps**
2. Allow your file manager or browser to install unknown apps
3. Transfer the APK to the device and tap it to install
