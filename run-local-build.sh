#!/bin/bash
# Local build for Khutooti — applies the checklist network workarounds:
# JAVA_TOOL_OPTIONS carries preferIPv4Stack + explicit proxy props (extracted
# from $https_proxy at runtime; credentials are never written to any file).
# GRADLE_USER_HOME is project-local, seeded once from Coursaty's warm cache.
set -e
cd "$(dirname "$0")"
export JAVA_HOME="$HOME/workspace/jdk17"
export PATH="$JAVA_HOME/bin:$HOME/build-tools-env/gradle-9.0.0/bin:$PATH"
export GRADLE_USER_HOME="$HOME/workspace/english-zero-app/.gradle-user-home"

PROXY_PROPS=$(python3 - <<'PYEOF'
import os, urllib.parse
u = urllib.parse.urlparse(os.environ.get("https_proxy", ""))
if u.hostname:
    parts = [f"-Dhttp.proxyHost={u.hostname}", f"-Dhttps.proxyHost={u.hostname}"]
    if u.port:
        parts += [f"-Dhttp.proxyPort={u.port}", f"-Dhttps.proxyPort={u.port}"]
    if u.username:
        parts += [f"-Dhttp.proxyUser={urllib.parse.unquote(u.username)}",
                  f"-Dhttps.proxyUser={urllib.parse.unquote(u.username)}"]
    if u.password:
        parts += [f"-Dhttp.proxyPassword={urllib.parse.unquote(u.password)}",
                  f"-Dhttps.proxyPassword={urllib.parse.unquote(u.password)}"]
    print(" ".join(parts))
PYEOF
)
export JAVA_TOOL_OPTIONS="-Djava.net.preferIPv4Stack=true $PROXY_PROPS"
export GRADLE_OPTS="-Djava.net.preferIPv4Stack=true"

# Import the egress proxy CA into this JDK's cacerts (Gradle ignores
# -Djavax.net.ssl.trustStore; checklist, PDF Tools incident). The CA ROTATES:
# if the on-disk fingerprint is not yet in cacerts, import under a NEW alias.
if [ -f /etc/ssl/certs/hatch-egress-ca.pem ]; then
  CA_FP=$(keytool -printcert -file /etc/ssl/certs/hatch-egress-ca.pem 2>/dev/null | grep -i 'SHA256:' | head -1 | sed 's/.*SHA256: *//')
  if [ -n "$CA_FP" ] && ! keytool -list -cacerts -storepass changeit -v 2>/dev/null | grep -qiF "$CA_FP"; then
    for alias in hatch-egress-cur hatch-egress-2 hatch-egress-3 hatch-egress-4 hatch-egress-5 hatch-egress-6; do
      if keytool -importcert -noprompt -cacerts -storepass changeit \
          -alias "$alias" -file /etc/ssl/certs/hatch-egress-ca.pem 2>/dev/null; then
        echo "Imported current egress CA as $alias"
        break
      fi
    done
  fi
fi

gradle :app:testDebugUnitTest :app:assembleRelease --no-daemon --max-workers=2 "$@"
