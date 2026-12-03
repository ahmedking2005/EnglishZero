# EnglishZero v1.0.0 — Build Report (2026-12-03)

- **APK (delivered):** `~/workspace/english-zero-app/EnglishZero-v1.0.0.apk`
- **Size:** 1,173,039 bytes
- **SHA-256:** a68e3cbcb5e7c3c88b79e5e06ab19a1e42f8b7c6d26e11bb656c8ee4bc609992
- **Package:** com.ahmed.englishzero — versionName 1.0.0 / versionCode 1 — minSdk 26 / targetSdk 35
- **Cert:** CN=EnglishZero, SHA-256 45:27:59:3C:E1:55:5F:2A:2F:76:A1:42:47:07:06:34:C9:1F:D5:8F:76:86:EF:FF:0A:36:74:C5:6B:73:83:ED (fixed keystore, created for this app; getKey verified locally with recorded passwords)
- **Signing:** AGP output was v2-only (the XOS-rejected pattern) → delivered file re-signed manually per the XOS recipe (zipalign → apksigner v1+v2+v3, SAME fixed keystore). Verified: v2+v3 true, v1 files (ENGLISHZ.SF/.RSA, MANIFEST.MF) present in META-INF matching the accepted Shaghal structure, zipalign -c 4 OK, unzip -t clean, aapt badging matches. No native .so libs (universal APK).
- **Tests:** 17/17 unit tests pass (SrsEngine 5, AnswerCheck 3, Placement 4, DataIntegrity 5) — SRS intervals 1-3-7-14-30, placement scoring + trap profile, answer/order checking, full lesson-data integrity (every lesson: explanation + ≥5 vocab with translation+examples + sentences + ≥2 MCQs).
- **Content:** 16 units (Pre-A1 ×1, A1 ×12, A2 ×3), 48 lessons, 277 distinct vocab words; placement test 12 items; Arab-traps section (9 minimal pairs, 6 cluster words, 10 grammar traps, SpeechRecognizer practice with self-check fallback).
- **Toolchain (pinned):** Gradle 9.0.0, AGP 8.9.3, Kotlin 2.1.21, JDK 17, build tools 35.0.0. Local build with --no-daemon / -Xmx1536m / --max-workers=2 per checklist.
- **Incident logged to checklist:** data class named `Unit` shadowed kotlin.Unit → renamed `CourseUnit`.
- **GitHub:** repo NOT created — connector create_repository returned 403 "Resource not accessible by integration" (known limit, not retried). Project is a local git repo, staged, secrets git-ignored, workflow YAML verified locally. Ahmed must create the empty repo `ahmedking2005/EnglishZero` in the GitHub web UI, add the 4 signing secrets from `signing/ci-secrets-for-github.txt`, and paste `.github/workflows/build-apk.yml` via the web UI; then the local snapshot can be pushed.
- **REMINDER:** back up `signing/englishzero.keystore` + `signing/ci-secrets-for-github.txt` off-machine.
