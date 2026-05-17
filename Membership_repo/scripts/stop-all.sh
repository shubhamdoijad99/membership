#!/usr/bin/env bash
# Stops FirstClub services by listening port (default: 8080–8083).
set -euo pipefail

PORTS=(8080 8081 8082 8083)
GRACE_SECONDS="${STOP_GRACE_SECONDS:-2}"

kill_port() {
  local port="$1"
  local pids
  pids="$(lsof -ti "tcp:${port}" -sTCP:LISTEN 2>/dev/null || true)"
  if [[ -z "$pids" ]]; then
    return 0
  fi

  echo "Stopping port ${port} (PID(s): ${pids//$'\n'/ })..."
  # shellcheck disable=SC2086
  kill ${pids} 2>/dev/null || true

  local waited=0
  while [[ $waited -lt $GRACE_SECONDS ]]; do
    pids="$(lsof -ti "tcp:${port}" -sTCP:LISTEN 2>/dev/null || true)"
    [[ -z "$pids" ]] && return 0
    sleep 1
    waited=$((waited + 1))
  done

  pids="$(lsof -ti "tcp:${port}" -sTCP:LISTEN 2>/dev/null || true)"
  if [[ -n "$pids" ]]; then
    echo "Force-stopping port ${port}..."
    # shellcheck disable=SC2086
    kill -9 ${pids} 2>/dev/null || true
  fi
}

stopped=0
for port in "${PORTS[@]}"; do
  if lsof -ti "tcp:${port}" -sTCP:LISTEN >/dev/null 2>&1; then
    kill_port "$port"
    stopped=1
  fi
done

if [[ $stopped -eq 0 ]]; then
  echo "No FirstClub services found on ports ${PORTS[*]}."
else
  echo "All FirstClub services stopped."
fi
