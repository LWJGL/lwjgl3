#!/usr/bin/env bash

set -e

# Run with JAVA_HOME pointing to GraalVM 25.
ant compile-native compile-tests
ant -f modules/lwjgl/graalvm/build.xml prepare-samples

"$JAVA_HOME/bin/native-image" @bin/graalvm-samples/classpath.args \
    --enable-native-access=ALL-UNNAMED "$@"