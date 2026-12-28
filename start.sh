#!/bin/sh
# Deploys lab3.war and starts WildFly (standalone) on your ports.
# Usage: WILDFLY_HOME=$HOME/wildfly sh start.sh PORTBASE
set -e
cd "$(dirname "$0")"
: "${WILDFLY_HOME:?set WILDFLY_HOME to the WildFly folder}"
P=${1:?give your portbase, for example: sh start.sh 24000}
CONF=$WILDFLY_HOME/standalone/configuration

# copy of the config where the two fixed transaction ports can be changed too
sed -e 's/port="4712"/port="${lab.txn.recovery.port:4712}"/' \
    -e 's/port="4713"/port="${lab.txn.status.port:4713}"/' \
    "$CONF/standalone.xml" > "$CONF/standalone-lab3.xml"

cp lab3.war "$WILDFLY_HOME/standalone/deployments/"

# smaller memory limits for a shared server
export JAVA_OPTS="-Xms64m -Xmx256m -XX:MaxMetaspaceSize=256m -Djava.net.preferIPv4Stack=true -Djboss.modules.system.pkgs=org.jboss.byteman -Djava.awt.headless=true"

# -b 0.0.0.0: HTTP is open for all IPs; management stays on 127.0.0.1
exec "$WILDFLY_HOME/bin/standalone.sh" -c standalone-lab3.xml -b 0.0.0.0 \
    -Djboss.http.port=$P \
    -Djboss.https.port=$((P + 1)) \
    -Djboss.management.http.port=$((P + 2)) \
    -Djboss.management.https.port=$((P + 3)) \
    -Dlab.txn.recovery.port=$((P + 4)) \
    -Dlab.txn.status.port=$((P + 5))
