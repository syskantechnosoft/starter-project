#!/usr/bin/env bash
set -euo pipefail
mvn -B clean verify
docker build -t orders-api:local .
docker run --rm -d --name orders-api -p 8080:8080 orders-api:local
sleep 8
curl --fail http://localhost:8080/api/orders/health
docker stop orders-api
