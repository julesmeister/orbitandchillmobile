# ⚠️ CRITICAL: You MUST Do a Clean Rebuild!

## The Problem

Your logs show the JIT compiler is **still recompiling code during runtime**:
```
Compiler allocated 5216KB to compile AlphabeticalFastScroller
Choreographer: Skipped 32-36 frames!
```

This means **you haven't done a clean rebuild yet** or the old APK is still installed!

## Required Steps (IN ORDER!)

### Step 1: Uninstall Old APK
```bash
adb uninstall com.julesmeister.orbitandchill
```
**Why**: Old APK has cached JIT code that will interfere

### Step 2: Clean Build Directory
```bash
gradlew clean
```
**Why**: Removes all compiled code and caches

### Step 3: Kill Gradle Daemon
```bash
gradlew --stop
```
**Why**: Ensures no cached state in Gradle

### Step 4: Build Fresh APK
```bash
gradlew assembleDebug
```
**Why**: Compiles everything from scratch with optimizations

### Step 5: Install Fresh APK
```bash
adb install app/build/outputs/apk/debug/app-debug.apk
```

### Step 6: Clear App Data
```bash
adb shell pm clear com.julesmeister.orbitandchill
```
**Why**: Removes any cached state

## Verify It Worked

After installing, check logcat:

### Should see ZERO of these:
```bash
adb logcat | grep "Compiler allocated.*AlphabeticalFastScroller"
# Should be EMPTY (no compilation during runtime!)
```

### Should see MUCH LESS of these:
```bash
adb logcat | grep "Choreographer.*Skipped"
# Should be rare, not constant
```

### Should see ZERO of these:
```bash
adb logcat | grep "Vertex Debug\|ZODIAC WEDGE"
# Should be EMPTY (logs removed)
```

## Why This Matters

**JIT compilation during runtime = BAD**:
- Takes 100-200ms per compilation
- Blocks main thread
- Causes dropped frames

**Proper AOT compilation = GOOD**:
- Happens during build
- Zero runtime overhead
- Smooth 60fps

## If Still Seeing JIT Compilation After Clean Build

Then the issue is Compose compiler thinks the code is unstable. Check:

1. **Compose Compiler Metrics**:
```bash
cat app/build/compose_metrics/*-composables.txt | grep "unstable"
```

2. Look for AlphabeticalFastScroller in the report
3. Check what parameters are marked "unstable"

## Common Mistakes

❌ **Just running `gradlew assembleDebug`** - Not enough! Old code still cached
❌ **Not uninstalling old APK** - Old JIT cache interferes
❌ **Installing over old app** - Keeps old state

✅ **Follow ALL steps above in order**

## Expected Results After Clean Build

- **Zero JIT compilation** in logcat
- **Smooth 60fps scrolling**
- **No "Skipped frames" warnings**
- **Fast, responsive UI**

---

**IMPORTANT**: Do not test until you've completed ALL steps above!
