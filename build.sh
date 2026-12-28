#!/bin/sh
# Builds lab3.war without Maven, using the libraries inside WildFly.
# Usage: WILDFLY_HOME=$HOME/wildfly sh build.sh
set -e
cd "$(dirname "$0")"
: "${WILDFLY_HOME:?set WILDFLY_HOME to the WildFly folder}"
API=$(find "$WILDFLY_HOME/modules" -name 'jakarta.servlet-api-*.jar' | head -n 1)
rm -rf build && mkdir -p build/war/WEB-INF/classes
cp -r src/main/webapp/. build/war/
javac --release 17 -encoding UTF-8 -cp "$API" -d build/war/WEB-INF/classes src/main/java/web/*.java
(cd build/war && jar cf ../../lab3.war .)
echo "Built lab3.war"
