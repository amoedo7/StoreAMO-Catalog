#!/usr/bin/env bash
set -e
cd "$(dirname "$0")"
termux-open app/build/outputs/apk/debug/app-debug.apk
