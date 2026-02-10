#!/usr/bin/env bash
set -euo pipefail

# Run the DB setup SQL file. Configure these env vars if needed:
#  PG_SUPERUSER (default: postgres)
#  PG_SUPERPASS (optional, if your postgres requires a password)
#  PGHOST (default: localhost)
#  PGPORT (default: 5432)

PGUSER="${PG_SUPERUSER:-postgres}"
PGHOST="${PGHOST:-localhost}"
PGPORT="${PGPORT:-5432}"
export PGPASSWORD="${PG_SUPERPASS:-}"

echo "Running db/setup.sql as user ${PGUSER} on ${PGHOST}:${PGPORT}"
psql -U "${PGUSER}" -h "${PGHOST}" -p "${PGPORT}" -f "$(dirname "$0")/setup.sql"

echo "Database setup finished."
