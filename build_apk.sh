#!/usr/bin/env bash
set -euo pipefail

# Build script for the standalone MC GOGO FREE companion app.
# Requires Java 17+, Gradle 8.7+, and Android SDK Platform 35.

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
cd "$ROOT_DIR"

if ! command -v java >/dev/null 2>&1; then
  echo "ERROR: Java is not installed. Install JDK 17 or newer."
  exit 1
fi

if ! command -v gradle >/dev/null 2>&1; then
  echo "ERROR: Gradle is not installed or not in PATH."
  echo "Install Gradle 8.7+ and run this script again."
  exit 1
fi

if [[ -z "${ANDROID_HOME:-}" && -z "${ANDROID_SDK_ROOT:-}" ]]; then
  echo "ERROR: Android SDK not found. Set ANDROID_HOME or ANDROID_SDK_ROOT."
  exit 1
fi

echo "Building MC GOGO FREE debug APK..."
gradle --no-daemon clean assembleDebug

APK="$ROOT_DIR/app/build/outputs/apk/debug/app-debug.apk"
if [[ -f "$APK" ]]; then
  cp "$APK" "$ROOT_DIR/MCGOGO_FREE.apk"
  echo
  echo "SUCCESS: $ROOT_DIR/MCGOGO_FREE.apk"
else
  echo "ERROR: Build finished but APK was not found at expected path."
  exit 1
fi
