#!/usr/bin/env bash
# Compile and run BoundedBlockingQueue demo or tests from this folder.
# Usage:
#   ./run.sh          # run tests
#   ./run.sh demo     # run BoundedBlockingQueue.main
#   ./run.sh test     # run BoundedBlockingQueueTest (same as default)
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

echo "==> Compiling BoundedBlockingQueue"
javac -d "$TMP" \
  "$DIR/BoundedBlockingQueue.java" \
  "$DIR/BoundedBlockingQueueTest.java"

case "$MODE" in
  demo)
    echo "==> Running demo (BoundedBlockingQueue.main)"
    java -cp "$TMP" BoundedBlockingQueue
    ;;
  test|"")
    echo "==> Running tests (BoundedBlockingQueueTest)"
    java -cp "$TMP" BoundedBlockingQueueTest
    ;;
  *)
    echo "Usage: $0 [test|demo]" >&2
    exit 1
    ;;
esac
