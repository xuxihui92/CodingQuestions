#!/usr/bin/env bash
# Compile and run Course Schedule demo or tests from this folder.
# Usage:
#   ./run.sh          # run tests
#   ./run.sh demo     # run CourseScheduleSkeleton.main
#   ./run.sh test     # run CourseScheduleTest (same as default)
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

echo "==> Compiling Course Schedule"
javac -d "$TMP" \
  "$DIR/CourseScheduleSkeleton.java" \
  "$DIR/CourseScheduleTest.java"

case "$MODE" in
  demo)
    echo "==> Running demo (CourseScheduleSkeleton.main)"
    java -cp "$TMP" CourseScheduleSkeleton
    ;;
  test|"")
    echo "==> Running tests (CourseScheduleTest)"
    java -cp "$TMP" CourseScheduleTest
    ;;
  *)
    echo "Usage: $0 [test|demo]" >&2
    exit 1
    ;;
esac
