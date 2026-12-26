# WWE 2K16 Android Launcher – phone-only cloud build

This is an unofficial launcher UI, not an Xbox 360 emulator and not a port of WWE 2K16.

## Build the APK using only your Android phone

1. Download and extract this ZIP using your phone's Files app.
2. Create/sign in to a GitHub account at https://github.com/.
3. In GitHub, create a new repository, for example `wwe2k16-launcher`.
4. On the repository page, choose **Add file → Upload files**. Upload the *contents* of this extracted project (including the hidden `.github/workflows/android.yml` file). If your phone's file picker hides `.github`, enable hidden files or use GitHub's browser desktop-site view. The workflow file must end up at `.github/workflows/android.yml` in the repository.
5. Commit the uploaded files to the repository's default branch.
6. Open the **Actions** tab. If prompted, enable GitHub Actions.
7. Select **Build WWE 2K16 Launcher APK** in the left panel, tap **Run workflow**, then confirm.
8. Wait for the run to finish successfully. Open that run and find **Artifacts** near the bottom.
9. Download `WWE2K16-Launcher-debug-apk`, extract it, and install `app-debug.apk`. If Android asks, allow your browser/files app to install unknown apps.

## What this APK does

- Shows a modern WWE 2K16-themed launcher interface.
- Lets you select a game file using Android's document picker.
- Lets you enter an installed emulator's Android package name and open that emulator.

It does not automatically pass the selected file to an emulator. Xbox 360 emulators use different file-import/launch interfaces, so open/import the game from inside your emulator unless its documentation says otherwise.

## Important

- The APK is unsigned with a personal release key (it is a debug build) and is intended for testing.
- No WWE 2K16 game files, copyrighted artwork, emulator binaries or firmware are included.
- Use only game dumps and firmware you are legally entitled to use.
- A successful launcher build does not mean WWE 2K16 is compatible or playable on your phone.
