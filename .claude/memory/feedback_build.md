---
name: build-command
description: Use bash ./gradlew directly to build APK, don't try cmd.exe or gradlew.bat variants
type: feedback
---

Use `bash -c "./gradlew assembleDebug 2>&1"` directly from the project directory. Do NOT try `./gradlew.bat`, `cmd /c`, or other Windows-specific variants — they fail or produce empty output on this system. The bash unix wrapper `./gradlew` works correctly.

**Why:** Multiple failed attempts with gradlew.bat and cmd.exe wasted time and required repeated permission prompts. The working command was found on the 6th try.

**How to apply:** When asked to build, run a single command: `cd C:/Users/User/Documents/orbitandchillmobile && bash -c "./gradlew assembleDebug 2>&1" | tail -50`
