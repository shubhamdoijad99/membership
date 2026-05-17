#!/usr/bin/env bash
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"

# Prefer project Maven Wrapper; fall back to system mvn if on PATH
if [[ -x "$ROOT/mvnw" ]]; then
  MVN="$ROOT/mvnw"
elif command -v mvn >/dev/null 2>&1; then
  MVN="mvn"
else
  echo "Error: Maven not found."
  echo "  This project includes ./mvnw — run from repo root, or install Maven:"
  echo "    brew install maven"
  exit 1
fi

# Use installed JDK when JAVA_HOME is unset (common on macOS)
if [[ -z "${JAVA_HOME:-}" ]] && command -v /usr/libexec/java_home >/dev/null 2>&1; then
  export JAVA_HOME="$(/usr/libexec/java_home 2>/dev/null || true)"
fi

echo "=== Stopping any running FirstClub services ==="
bash "$SCRIPT_DIR/stop-all.sh"
echo ""

echo "=== Building all services (using $(basename "$MVN")) ==="
cd "$ROOT" && "$MVN" -q -pl catalog-service,membership-service,discount-service,pricing-client -am package -DskipTests
echo ""

echo "=== Starting services ==="
echo "  catalog-service     → http://localhost:8081"
echo "  membership-service  → http://localhost:8082"
echo "  discount-service    → http://localhost:8083"
echo "  pricing-client      → http://localhost:8080 (starts after backends are up)"
echo ""

(cd "$ROOT/catalog-service" && "$MVN" -q spring-boot:run) &
(cd "$ROOT/membership-service" && "$MVN" -q spring-boot:run) &
(cd "$ROOT/discount-service" && "$MVN" -q spring-boot:run) &

echo "Waiting for backends to start..."
sleep 12

echo "Starting pricing-client..."
echo "Press Ctrl+C to stop pricing-client only; run ./scripts/stop-all.sh to stop every service."
echo ""

trap 'echo ""; echo "Stopped pricing-client. Backends may still be running — use: ./scripts/stop-all.sh"; exit 0' INT TERM

(cd "$ROOT/pricing-client" && "$MVN" -q spring-boot:run)
