# Aetheria Android Edition

A fullscreen Android WebView wrapper for the existing Aetheria browser game.

- App: Aetheria
- Package: `com.sambhav.aetheria`
- Orientation: landscape
- Immersive fullscreen: enabled
- Game URL: `https://sambhav-glitch07.github.io/AETHERIA/`
- Loading screen: uses the supplied Aurelis castle artwork
- Build: GitHub Actions workflow in `.github/workflows/build-apk.yml`

## Build APK using GitHub Actions

1. Create a new GitHub repository, for example `Aetheria-Android`.
2. Upload the contents of this project (not the containing folder) to the repository.
3. Open **Actions** and select **Build Aetheria APK**.
4. Run workflow if it has not run automatically.
5. Open the successful run and download the `Aetheria-Android-APK` artifact.
6. Extract it to get `app-debug.apk` and install it on your Android device.

## Notes

This is a WebView wrapper, not a native port. Your game and remote GLB assets still load from the internet.
The splash screen stays visible until the main game page finishes its initial navigation. Android WebView's
page-finished event does not guarantee that every Three.js model or texture has finished loading.
For a production release, create a signed release APK/AAB and test WebGL performance on target devices.
