# Simmer Street - Android APK project
Published by Gu Mi Ho Software

## Before you build
1. In the Apps Script editor: Deploy > New deployment > type "Web app".
   Set "Who has access" to **Anyone**. Copy the URL ending in `/exec`.
   (The `/dev` test URL only works for the script owner and asks for a Google sign-in.)
2. Open `capacitor.config.json` and replace `PASTE_YOUR_EXEC_URL_HERE` with that `/exec` URL.

## Build without installing anything (GitHub Actions)
1. Create a new GitHub repo and upload everything in this folder.
2. Go to the Actions tab > "Build Simmer Street APK" > Run workflow.
3. When it finishes, download `SimmerStreet-debug-apk` from the run page, unzip it, and sideload `app-debug.apk`.

## Build locally
Needs Node 20+, JDK 21 and Android Studio/SDK:
    npm install
    npx cap add android
    cp patches/MainActivity.java android/app/src/main/java/com/gumiho/simmerstreet/MainActivity.java
    npx capacitor-assets generate --android
    npx cap sync android
    cd android && ./gradlew assembleDebug

The APK lands in `android/app/build/outputs/apk/debug/`.

## Hiding the "created by a Google Apps Script user" banner
`patches/MainActivity.java` injects a small script that hides the warning bar (the app equivalent of a uBlock custom filter).
It finds the bar by its text, so it is untested against Google's live page. If the banner still shows,
send the filter uBlock created for you (uBlock > Dashboard > My filters) and swap it in as an exact CSS rule.

## If the GitHub build fails
1. Open the repo > Actions > the failed run, and click the red step. The last 30 lines of that step say what went wrong.
2. The most common cause: the files ended up inside a subfolder. `package.json` and `.github/` must sit at the TOP of the repo.
   Upload the contents of the unzipped folder, not the folder itself. `.github` is a hidden folder, so make sure it uploaded.
3. Still stuck? Send the red step's last lines to whoever is helping you.

## Notes
- This is a debug-signed APK, good for testing and sideloading. Google Play needs a release-signed AAB with your own keystore.
- Not built or tested in the environment this was generated in.
