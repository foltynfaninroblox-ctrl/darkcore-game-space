#!/usr/bin/env sh
set -eu
GRADLE_VERSION="8.2"
GRADLE_HOME="${GRADLE_USER_HOME:-$HOME/.gradle}/darkcore-gradle/gradle-$GRADLE_VERSION"
GRADLE_BIN="$GRADLE_HOME/bin/gradle"

if [ ! -x "$GRADLE_BIN" ]; then
  mkdir -p "$(dirname "$GRADLE_HOME")"
  ZIP_FILE="$(dirname "$GRADLE_HOME")/gradle-$GRADLE_VERSION-bin.zip"
  curl -fsSL "https://services.gradle.org/distributions/gradle-$GRADLE_VERSION-bin.zip" -o "$ZIP_FILE"
  unzip -q -o "$ZIP_FILE" -d "$(dirname "$GRADLE_HOME")"
fi

exec "$GRADLE_BIN" "$@"
