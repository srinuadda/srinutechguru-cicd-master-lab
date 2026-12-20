#!/usr/bin/env bash
set -euo pipefail

APP_NAME="${APP_NAME:-sample-maven-web-application-2026}"
TOMCAT_URL="${TOMCAT_URL:-http://localhost:8088}"
SONAR_URL="${SONAR_URL:-http://localhost:9000}"
NEXUS_URL="${NEXUS_URL:-http://localhost:8081}"
TOMCAT_HOME="${TOMCAT_HOME:-/opt/homebrew/opt/tomcat/libexec}"

echo "=== P01 Validation Checks ==="
echo "1. Checking Java 17 & Maven 3..."
java -version 2>&1 | head -n 1
mvn -version | head -n 1

echo "2. Checking Derby JDBC driver in Tomcat lib/..."
ls "${TOMCAT_HOME}/lib"/derby-*.jar >/dev/null 2>&1 \
  && echo "  [OK] Derby JAR present" \
  || echo "  [WARN] Derby JAR missing (Jenkins stage 5 will copy/download it)"

echo "3. Checking local services..."
for name_url in "SonarQube|${SONAR_URL}/api/system/status" "Nexus|${NEXUS_URL}" "Tomcat|${TOMCAT_URL}/${APP_NAME}/"; do
  name="${name_url%%|*}"
  url="${name_url#*|}"
  code=$(curl -s -o /dev/null -w "%{http_code}" --max-time 5 "${url}" || echo "000")
  echo "  ${name}: HTTP ${code} (${url})"
done
