#!/usr/bin/env bash
set -e
cd "$(dirname "$0")"
export ANDROID_HOME="${ANDROID_HOME:-$HOME/android-sdk}"
export ANDROID_SDK_ROOT="$ANDROID_HOME"
if command -v aapt2 >/dev/null && [ -n "${TERMUX_VERSION:-}" ]; then gradle --offline -Pandroid.aapt2FromMavenOverride="$(command -v aapt2)" assembleDebug; else gradle assembleDebug; fi
