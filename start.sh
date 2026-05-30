#!/usr/bin/env bash
set -e

PROJECT_ROOT="$(cd "$(dirname "$0")" && pwd)"

echo "==> Starting PostgreSQL via Docker Compose..."
docker compose -f "$PROJECT_ROOT/docker/docker-compose.yml" up -d --build

echo "==> Waiting for PostgreSQL to be ready..."
until docker exec scripture-postgres pg_isready -U scripture_user -d scripture_db > /dev/null 2>&1; do
  echo "    PostgreSQL not ready yet, retrying in 2s..."
  sleep 2
done
echo "    PostgreSQL is ready."

echo "==> Running mvn clean install..."
mvn -f "$PROJECT_ROOT/pom.xml" clean install

echo "==> Starting Spring Boot application..."
mvn -f "$PROJECT_ROOT/pom.xml" spring-boot:run
