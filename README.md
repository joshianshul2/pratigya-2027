# Pratigya 2027

A personal Android study app for Senior Data Engineer interview prep: an ink-reveal home screen, a Shunya → Sakar roadmap through 2027, worst-to-best interview drills, debugging playbooks, flashcards, a focus timer with an "urge to scroll" button, a Gemini coach (your own API key, stored only on the phone), and a daily study reminder.

## Getting the APK
Every push to `main` builds the app on GitHub Actions and publishes `Pratigya.apk` on the **latest** release.
On your phone: open the repo's Releases → latest → tap `Pratigya.apk` → allow "install unknown apps" for your browser → Install.

## Updating
Edit `android/app/src/main/assets/index.html` and push. Updates install over the old app and keep your progress,
because every build is signed with the same key (`android/app/pratigya.jks`). Keep this repository private.
