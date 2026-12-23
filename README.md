# PBS Meter Reading App

Starter Android app with an ICBS WebView, a separate meter-reading form, local saved-reading history, and a GitHub Actions workflow to build a debug APK.

## Important
- This starter app does not submit readings to ICBS. It stores readings locally on the phone.
- Direct ICBS integration requires an authorized API or approval from the ICBS administrator.
- Do not upload ICBS passwords, customer exports, or confidential data to a public repository.

## Build on GitHub
Upload the contents of this folder (including the hidden `.github` folder) to a GitHub repository. The workflow runs on push to `main`/`master`, or manually from Actions. Download the `PBS-Meter-Reading-APK` artifact from a successful workflow run and extract `app-debug.apk`.
