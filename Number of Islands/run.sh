#!/usr/bin/env bash
# Compile and run Number of Islands demo or tests from this folder.
# Usage:
#   ./run.sh          # run tests
#   ./run.sh demo     # run NumberOfIslands.main
#   ./run.sh test     # run NumberOfIslandsTest (same as default)
set -euo pipefail

DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
MODE="${1:-test}"

if ! command -v javac >/dev/null 2>&1; then
  for candidate in \
    "$HOME/Developer/tooling/jdk-21.0.13.1+2/Contents/Home" \
    "/Library/Java/JavaVirtualMachines"/*/Contents/Home; do
    if [[ -x "${candidate}/bin/javac" ]]; then
      export JAVA_HOME="$candidate"
      export PATH="$JAVA_HOME/bin:$PATH"
      break
    fi
  done
fi

if ! command -v javac >/dev/null 2>&1; then
  echo "javac not found. Install a JDK and add it to PATH." >&2
  exit 1
fi

TMP="$(mktemp -d)"
trap 'rm -rf "$TMP"' EXIT

echo "==> Compiling Number of Islands"
javac -d "$TMP" \
  "$DIR/NumberOfIslands.java" \
  "$DIR/NumberOfIslandsTest.java"

case "$MODE" in
  demo)
    echo "==> Running demo (NumberOfIslands.main)"
    java -cp "$TMP" NumberOfIslands
    ;;
  test|"")
    echo "==> Running tests (NumberOfIslandsTest)"
    java -cp "$TMP" NumberOfIslandsTest
    ;;
  *)
    echo "Usage: $0 [test|demo]" >&2
    exit 1
    ;;
esac
