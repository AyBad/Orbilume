#!/bin/bash
set -eu
B=${B:-$ANDROID_HOME/build-tools/35.0.0}
J=${J:-$ANDROID_HOME/platforms/android-35/android.jar}
mkdir -p build
cd build
"$B/aapt" package -f -M ../AndroidManifest.xml -S ../res -A ../assets -I "$J" --version-code "${CODE:-1}" --version-name "${VERSION:-0.1.0}" -F base.apk
${COMPILER:-javac} -source 8 -target 8 -classpath "$J" -d . ../Game.java
"$B/d8" --min-api 26 --lib "$J" com/aybad/orbilume/*.class
zip -q base.apk classes.dex
"$B/zipalign" -f 4 base.apk aligned.apk
if [[ ! -f signing.jks ]]; then
 keytool -genkeypair -keystore signing.jks -storepass "${PASS:-android}" -alias orbit -keyalg RSA -validity 10000 -dname CN=Orbilume
fi
"$B/apksigner" sign --ks signing.jks --ks-pass "pass:${PASS:-android}" --out Orbilume.apk aligned.apk
"$B/apksigner" verify --verbose Orbilume.apk
