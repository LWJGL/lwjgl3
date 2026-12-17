@REM Run with JAVA_HOME pointing to GraalVM 25.
call ant compile-native compile-tests || exit /b 1
call ant -f modules/lwjgl/graalvm/build.xml prepare-samples || exit /b 1

call "%JAVA_HOME%\bin\native-image.cmd" @bin/graalvm-samples/classpath.win.args ^
    --enable-native-access=ALL-UNNAMED %*