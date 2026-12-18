#!/usr/bin/env bash
# Compile and run Subarray Sum Equals K demo or tests from this folder.
# Usage:
#   ./run.sh          # run tests
#   ./run.sh demo     # run SubarraySumEqualsK.main
#   ./run.sh test     # run SubarraySumEqualsKTest (same as default)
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

echo "==> Compiling Subarray Sum Equals K"
javac -d "$TMP" \
  "$DIR/SubarraySumEqualsK.java" \
  "$DIR/SubarraySumEqualsKTest.java"

case "$MODE" in
  demo)
    echo "==> Running demo (SubarraySumEqualsK.main)"
    java -cp "$TMP" SubarraySumEqualsK
    ;;
  test|"")
    echo "==> Running tests (SubarraySumEqualsKTest)"
    java -cp "$TMP" SubarraySumEqualsKTest
    ;;
  *)
    echo "Usage: $0 [test|demo]" >&2
    exit 1
    ;;
esac
