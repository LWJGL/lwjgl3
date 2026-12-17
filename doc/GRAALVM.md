# Building an LWJGL application with GraalVM Native Image

[GraalVM Native Image](https://www.graalvm.org/latest/reference-manual/native-image/)
compiles a Java application **ahead of time (AOT)** into an executable for a
specific operating system and CPU architecture. The executable includes the
Java runtime support it needs. Users can run it without installing a JDK.

Official LWJGL 3.5 builds include Native Image support in the core JAR (`org.lwjgl:lwjgl`).
Each binding ships the metadata it needs in its own JARs.
Use the same LWJGL dependencies and Java calls as on the JVM. The built-in
bindings need no extra GraalVM dependency, configuration files or tracing
agent.

- [Build a first executable](#build-a-first-executable)
- [Use Gradle or Maven](#use-gradle-or-maven)
- [Use the Java module path](#use-the-java-module-path)
- [Configure and deploy the application](#configure-and-deploy-the-application)
- [Define your own bindings](#define-your-own-bindings)
- [Troubleshooting](#troubleshooting)

## Build a first executable

### 1. Set up the tools and dependencies

Install the latest GraalVM 25 point release and the native C toolchain for
your platform. Set `JAVA_HOME` to GraalVM and put its `bin` directory first on
`PATH`. Check `java -version` and `native-image --version` in the shell you
will use for the build. On Windows, use the Visual Studio C++ build tools.

This example asks GLFW for its version. It loads native code without opening
a window or requiring a graphics context. Use the [LWJGL build configurator](https://www.lwjgl.org/customize)
to select core and GLFW from the same LWJGL build. Put these four JARs in
an otherwise empty `lib` directory.

| Dependency | Java classes | Native code, shown for Windows x64 |
| --- | --- | --- |
| Core | `lwjgl.jar` | `lwjgl-natives-windows.jar` |
| GLFW | `lwjgl-glfw.jar` | `lwjgl-glfw-natives-windows.jar` |

For Linux x64 use `natives-linux`. For Apple silicon use `natives-macos-arm64`.
A **classifier** such as `natives-windows` selects a platform-specific JAR
from the same Maven artifact. JARs from a dependency manager may also have
a version in the filename.

Include **only the native JARs for the target operating system and CPU
architecture** on the build class path or module path. If your JVM application
ships native JARs for several platforms, filter them before running
`native-image`. Otherwise the executable can embed libraries it will never load.

### 2. Run the Java application

Save this as `Main.java` next to `lib`.

```java
package example;

import org.lwjgl.glfw.GLFW;

public class Main {
    public static void main(String[] args) {
        System.out.println(GLFW.glfwGetVersionString());
    }
}
```

Compile the application and run it on the JVM first. Use the commands for
your platform in the directory containing `Main.java` and `lib`.

**Linux and macOS**

```sh
javac -cp "lib/*" -d classes Main.java
java --enable-native-access=ALL-UNNAMED -cp "classes:lib/*" example.Main
```

**Windows (PowerShell)**

```powershell
javac -cp "lib/*" -d classes Main.java
java --enable-native-access=ALL-UNNAMED -cp "classes;lib/*" example.Main
```

`--enable-native-access` allows code to interact with native libraries.
`ALL-UNNAMED` covers the class path. The command should print the GLFW version
and platform details. Resolve any library-loading errors here first.

### 3. Build and run the executable

**Linux and macOS**

```sh
native-image --enable-native-access=ALL-UNNAMED -cp "classes:lib/*" -o hello example.Main
./hello
```

**Windows (PowerShell)**

```powershell
native-image --enable-native-access=ALL-UNNAMED -cp "classes;lib/*" -o hello example.Main
.\hello.exe
```

You should see the same GLFW version as on the JVM. To build your own
application, substitute its main class and include all its runtime
dependencies in the class path.

## Use Gradle or Maven

Start with a working JVM application and [set up the build tools](#1-set-up-the-tools-and-dependencies).
Keep core and each binding on the compile class path, and add their matching
native JARs as runtime dependencies.
The image builder needs the **full runtime class path**, including those JARs.
Use the [build configurator](https://www.lwjgl.org/customize) for the dependency
declarations. For the example above, put `Main.java` in `src/main/java/example/`.

### Gradle

In `build.gradle.kts`, merge the following into your existing build. This
uses the [Native Build Tools Gradle plugin](https://graalvm.github.io/native-build-tools/latest/gradle-plugin.html).

```kotlin
plugins {
    application
    id("org.graalvm.buildtools.native") version "1.1.21"
}

application { mainClass.set("example.Main") }

graalvmNative {
    binaries.named("main") {
        buildArgs.add("--enable-native-access=ALL-UNNAMED")
    }
}
```

Run `./gradlew nativeCompile`. The executable is in `build/native/nativeCompile/`.

### Maven

In `pom.xml`, set `maven.compiler.release` to `25` and add the
[Native Build Tools Maven plugin](https://graalvm.github.io/native-build-tools/latest/maven-plugin.html)
under `build/plugins`.

```xml
<plugin>
    <groupId>org.graalvm.buildtools</groupId>
    <artifactId>native-maven-plugin</artifactId>
    <version>1.1.21</version>
    <extensions>true</extensions>
    <configuration>
        <mainClass>example.Main</mainClass>
        <buildArgs>
            <buildArg>--enable-native-access=ALL-UNNAMED</buildArg>
        </buildArgs>
    </configuration>
</plugin>
```

Run `mvn native:compile`. The executable is in `target/`. In either build
tool, put additional Native Image options in `buildArgs`, one per entry.

## Use the Java module path

Skip this section if your application uses the class path. For a named
application module, save this as `module-info.java` beside `Main.java` from
the command-line example.

```java
module example {
    requires org.lwjgl.glfw;
}
```

GLFW brings in core transitively. Resolve the native modules explicitly so
the builder can include their resources. Enable native access for the Java
modules that perform native operations. Add your own module if it calls
restricted Java APIs directly. The following commands use Linux x64.

```sh
javac --module-path lib -d app module-info.java Main.java

mp="app:lib/lwjgl.jar:lib/lwjgl-glfw.jar:lib/lwjgl-natives-linux.jar:lib/lwjgl-glfw-natives-linux.jar"
native-image --module-path "$mp" \
    --add-modules=org.lwjgl.natives,org.lwjgl.glfw.natives \
    --enable-native-access=org.lwjgl,org.lwjgl.glfw \
    -o hello -m example/example.Main
```

Adjust the filenames and path separator for your platform. **List each JAR
as a module path entry for `native-image`.** A directory of modules works
with `javac`, but using just that directory with `native-image` can cause it
to miss LWJGL's build configuration and native libraries.

## Configure and deploy the application

### Which settings belong to the build?

Most applications can use the defaults. If you need to change one of the
following settings, pass it to `native-image` with `-D`, for example
`-Dorg.lwjgl.system.ffm.nullable=none`. LWJGL carries the chosen settings
into the executable. There is no need to repeat them when launching it.

| Build property | Effect |
| --- | --- |
| `org.lwjgl.util.NoChecks` | Set to `true` to omit basic safety checks. The recommended default is `false`. |
| `org.lwjgl.system.ffm.nullable` | Selects the annotation used for nullable values. The default `auto` searches the build class path once. Use `none` to disable discovery. |
| `org.lwjgl.system.ffm.clangSmallIntABICompat` | Selects the calling convention for small unsigned integers on Linux x64. Change it only if a native library requires it. |
| `org.lwjgl.system.ffm.msvcHFAABICompat` | Selects MSVC's convention for homogeneous floating-point aggregates with anonymous members on Windows ARM64. Set it to `false` for Clang's convention. |

Rebuild to change these choices. A conflicting runtime setting or per-binding
override can fail when LWJGL creates a binding. The same restriction applies
when setting an option programmatically via [`Configuration`](../modules/lwjgl/core/src/main/java/org/lwjgl/system/Configuration.java).

### What happens when the program runs?

Set library paths and debug options when you run the executable. For example,
`./hello -Dorg.lwjgl.util.Debug=true` enables debug output. You can also set
options in Java before the first use of the class that reads them. To control
when the OpenGL driver is loaded, call `Configuration.OPENGL_EXPLICIT_INIT.set(true)`
before touching `GL`, then call `GL.create()` when ready.

A **capabilities object** records the functions and extensions available
for a particular context, instance or device. Its contents depend on the
machine running the application.

| Binding | Library initialization | Application responsibilities |
| --- | --- | --- |
| GLFW | First use of `GLFW` loads the library. | Call `glfwInit()` before creating windows and `glfwTerminate()` when finished. |
| OpenGL | `GL` loads LWJGL's native helper. It creates the OpenGL provider automatically unless `OPENGL_EXPLICIT_INIT` is enabled. | With explicit initialization, call `GL.create()`. Make a context current, then call `GL.createCapabilities()`. Set the matching capabilities when switching contexts. |
| Vulkan | `VK` loads the Vulkan loader and resolves global commands, or waits for `VK.create()` with `VULKAN_EXPLICIT_INIT`. | Create the instance and device at runtime. Their LWJGL wrappers resolve the respective function tables. |
| OpenAL | `ALC` loads OpenAL and builds initial capabilities, or waits for `ALC.create()` with `OPENAL_EXPLICIT_INIT`. | Open a device, call `ALC.createCapabilities(device)`, make a context current and pass the device capabilities to `AL.createCapabilities(...)`. |

Follow the same initialization and cleanup sequence as on the JVM. Keep
callbacks and their memory arenas alive for as long as native code can call
them. Unregister callbacks before releasing their resources.

Leave LWJGL's class initialization settings at their defaults. Avoid both
`--initialize-at-build-time=org.lwjgl` and `--initialize-at-run-time=org.lwjgl`.

If you override a library name, an absolute path to the file on the target
machine works without additional resource configuration. For a custom
relative name, include the corresponding resource paths in your application's
[reachability metadata](https://www.graalvm.org/latest/reference-manual/native-image/metadata/),
even when you expect LWJGL to find the file on disk.

If you configure a custom memory backend, allocator or callback exception
handler by class name, register its no-argument constructor for reflection
in your application's metadata. You can also supply an instance directly
through the corresponding `Configuration` option before LWJGL uses it.

### What to ship

Build a separate executable for each target operating system and CPU
architecture. Keep the JARs intact during the build. When you include the
matching native JARs, the executable contains the bundled LWJGL libraries.
You can distribute it without those JARs or a JDK.

LWJGL extracts bundled libraries when needed, so the process needs a writable
location from which it can load shared libraries. Supply any external
libraries and application data, and document the drivers your application
requires. For example, an OpenGL application still needs a graphics driver.

Test the executable on a target machine without your development class path.
Exercise the paths that open windows, select devices and install callbacks.
A successful build alone cannot establish which extensions a driver supports.
On macOS, use the first thread of the process for GLFW window and event
operations. When testing on the JVM, start Java with `-XstartOnFirstThread`.

## Define your own bindings

Skip this section if you only use LWJGL's built-in bindings. The
[FFM guide](FFM.md) covers the general binding API.

### Downcalls

Pass the interface's class literal directly to `ffmGenerate` or
`ffmGenerateFactory`. LWJGL discovers these bindings automatically.

Save this example as `Strings.java`. It uses the system C library and prints
`5`, the length of the string in bytes.

```java
package example;

import java.lang.foreign.Linker;
import java.lang.invoke.MethodHandles;
import org.lwjgl.system.ffm.FFM;

public class Strings {
    public interface LibC {
        long strlen(String text);
    }

    public static void main(String[] args) {
        var config = FFM.ffmConfigBuilder(MethodHandles.lookup())
            .withSymbolLookup(Linker.nativeLinker().defaultLookup())
            .build();
        var libc = FFM.ffmGenerate(LibC.class, config);
        System.out.println(libc.strlen("hello"));
    }
}
```

Compile it like `Main.java` and use `example.Strings` as the main class.
Supply the symbol lookup at runtime. Leave `withChecks` and
`withNullableAnnotation` unset unless they match the image-wide settings.
Native Image bindings do not support `withTracing` or `withCriticalOverride`.
Use `@FFMCritical` on the interface or method for critical calls where appropriate.

If the application chooses an interface at runtime, for example through a
registry or reflection, annotate each possible downcall interface with
`@org.lwjgl.system.ffm.FFMPrelink`. You can also use this annotation
if the executable reports a missing Native Image binding. Make sure each
interface is reachable at build time. If you load it by name, you may also
need to register it in your application's reflection metadata.

### Structs, unions and callbacks

Declare a `public static final` binder on the interface or, for a nested
interface, on an enclosing class. The image builder initializes the type
that declares the field, including any superclasses. Keep library loading,
native allocation and other runtime state out of their static initializers.

Share one configuration across related bindings. A static nested class
lets you read the configuration without initializing the enclosing class.
Keep library loading and other binders out of that nested class. This
example shows both binder locations. Save it as `Types.java` in the same
package as your application.

```java
package example;

import java.lang.invoke.MethodHandles;
import org.lwjgl.system.ffm.FFM;
import org.lwjgl.system.ffm.FFMConfig;
import org.lwjgl.system.ffm.StructBinder;
import org.lwjgl.system.ffm.UpcallBinder;

public class Types {
    static final class LazyInit {
        static final FFMConfig BINDER_CONFIG = FFM.ffmConfigBuilder(MethodHandles.lookup()).build();
    }

    public interface Point {
        int x();
        Point x(int value);
        int y();
        Point y(int value);
    }

    public static final StructBinder<Point> POINT = FFM.ffmStruct(Point.class, LazyInit.BINDER_CONFIG)
        .m("x", FFM.int32_t).m("y", FFM.int32_t).build();

    @FunctionalInterface
    public interface Increment {
        UpcallBinder<Increment> $ = FFM.ffmUpcall(Increment.class, LazyInit.BINDER_CONFIG);

        int invoke(int value);
    }
}
```

For downcalls in the same package, use
`Types.LazyInit.BINDER_CONFIG.withSymbolLookup(symbols)` after loading the library at
runtime. Each library gets its own symbol lookup and shares the same binder
registry. The original configuration stays independent of the libraries.

Add this argument to `native-image` when using these types. List the
**binary names** of all custom binder interfaces, including those used by
other binders. Use `example.Types$Point` even though `Types` declares
`POINT`. The dollar sign separates an enclosing class from a nested
interface. Single quotes protect it in a POSIX shell or PowerShell.

```sh
'-J-Dlwjgl.binders=example.Types$Point,example.Types$Increment'
```

`-J-D` sets a property on the JVM running the builder. The executable never
needs this list.

### Private bindings in named modules

You can keep your binding interfaces and their parameter types private.
On the class path, no extra configuration is needed. On the module path,
LWJGL can often reuse access obtained when building a struct, union or
callback binder in the same package.

If the builder reports that LWJGL cannot access a binding, pass the
`--add-opens` option from the error to `native-image`. For example, for
package `example.ffi` in module `example`, use
`--add-opens=example/example.ffi=org.lwjgl`. This requires no change to
your module descriptor. You can also declare `opens example.ffi to org.lwjgl;`
in `module-info.java` if you want to grant that access on the JVM as well.

Public bindings whose signatures use public types in packages exported to
`org.lwjgl` work without opening the packages. Code that calls restricted
FFM operations directly also needs its module in `--enable-native-access`.

## Troubleshooting

| Symptom | What to check |
| --- | --- |
| LWJGL's build configuration is missing | Run `native-image --verbose` and look for LWJGL's `native-image.properties` and `org.lwjgl.system.ffm.FFMFeature` in the build log. Check the path to the core JAR and ensure any repackaging preserved each JAR's `META-INF/native-image` files. |
| A shared library cannot be located | Check the native classifier and module resolution. Run the executable with `-Dorg.lwjgl.util.Debug=true -Dorg.lwjgl.util.DebugLoader=true` to see where it looks. For an external library, check its path and dependencies on the target machine. |
| A binding reports a different build setting | Remove the conflicting configuration or rebuild with the desired option. |
| A custom downcall binding is missing | Pass a class literal or add `@FFMPrelink`. Check that the interface is reachable. |
| A struct, union or callback binder is missing | Check the binder declaration and binary names in `lwjgl.binders`. |
| LWJGL cannot access a binding | Check [private bindings in named modules](#private-bindings-in-named-modules). |
| A reflection, resource, JNI or foreign access registration is missing | Identify the code making the dynamic access. Add [reachability metadata](https://www.graalvm.org/latest/reference-manual/native-image/metadata/) for application-specific accesses. Build with `--exact-reachability-metadata` to diagnose missing entries. |

If your application or another dependency uses reflection, JNI, resources
or the Java Foreign Function & Memory API directly, you may need additional
metadata. GraalVM's tracing agent can help collect it during a JVM run.
Exercise all the relevant code paths, since the agent records only the
operations it observes.
