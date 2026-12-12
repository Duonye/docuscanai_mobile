# DocuScanAI

**Use-case class: Personal — personal document scanning and management.**

**Assignment type: Course-assigned individual final project.**

**Implementation: Individually built.**

Developed individually as the course's final project, rather than progressively through the semester.

An Android coursework document-scanning application with camera capture, OCR, local document storage, and Gemini-powered text features.

INFO-5126 — Mobile Development Advanced, semester 6.

## Technology and repository scope

Kotlin / Android SDK 34 / Java 17 / MVVM / ViewBinding / coroutines / CameraX / ML Kit / Room / Hilt / Gemini.

The repository contains the application source.

## Setup

Open the repository in Android Studio with Java 17 and Android SDK 34. The app declares minSdk 26. Let Gradle sync using the checked-in wrapper.

For optional Gemini features, add your own key to the ignored root `local.properties`:

```properties
gemini_api_key=YOUR_LOCAL_KEY
```

Do not commit this file. The build places that value into BuildConfig, so an APK is not a secure store for a privileged server credential.

```powershell
.\gradlew.bat assembleDebug
```

Run the app on an emulator or device with API 26 or above, and grant camera permissions when requested.

## Verification

Existing Gradle test entry points are `testDebugUnitTest` and `connectedDebugAndroidTest`; the latter requires a device/emulator. Manually check capture, OCR, document persistence, detail views, summarization/proofreading, permission handling, and portrait/landscape layouts. Existing example tests do not establish feature coverage.

## Project materials and status

See [the materials reconciliation](docs/materials.md) for requirement/source mappings, provenance, and known discrepancies. This coursework archive is under review; no passing build, complete rubric compliance, live deployment, or performance result is asserted by this documentation update.

## Contributing and attribution

See [CONTRIBUTING.md](CONTRIBUTING.md). Preserve existing author, course-support, framework, and third-party notices. No repository-wide LICENSE file was found during this review; dependency metadata alone does not establish licensing terms for all repository content.
