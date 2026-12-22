# LWJGL build actions

[build.yml](../workflows/build.yml) selects the runners, installs OS packages
and decides which checks run. The [compatibility policy](../../doc/COMPATIBILITY.md)
sets the compiler and runtime baselines.

## Running the build

[checks.yml](../workflows/checks.yml) calls the build on pushes to `master`.
Set the repository variable `LWJGL_BUILD_ON_PUSH` to `false` to disable that
caller. LWJGL-CI already runs the build from its publication workflow.
Dispatching `build.yml` manually always runs the checks without staging.

Reusable workflow callers can set `stage-natives: true` to save the checked
libraries as `natives-<target>` artifacts. The [staging action](stage-native/action.yml)
runs `ant stage-native` after the target's checks. It copies the existing
binaries and their Git marker into `bin/staging/<platform>/<arch>` without
rebuilding them or requiring AWS credentials. The `kotlin-artifact` output
identifies the compiled generator and templates from the same run.

The marker defaults to `HEAD`. If the checkout includes an extra configuration
commit, pass `source-revision: HEAD~1` to the workflow and use the same
`-Drevision=HEAD~1` with `cache-kotlinc` and `hydrate-kotlinc`. The revision
must be available in the checkout.

## Build order

1. `compile-templates` uses [setup](setup/action.yml) to check out the revision
   and select JDK 25. It compiles the generator, generator tests and templates
   once and uploads their classes as a single artifact.
2. [Linux](build-linux/action.yml), [macOS](build-macos/action.yml) and
   [Windows](build-windows/action.yml) each call `setup` and
   [compile-java](compile-java/action.yml). The latter downloads the artifact
   by ID into `bin/classes`, regenerates bindings and compiles Java. Each
   platform then builds native libraries and checks its own baseline.
3. [test](test/action.yml) starts with the JDK 25 selected by the build.
   It runs the full suite on 25, 27 and 28. Linux and Windows x64 also
   exercise the JDK 26 memory and FFM implementations. Each `tests-ci`
   invocation explicitly selects and verifies each backend in a separate JVM.
   TestNG writes reports under `bin/test/jdk<version>/{legacy,unsafe,ffm}`.
4. [graalvm](graalvm/action.yml) tests the [Native Image integration](../../modules/lwjgl/graalvm)
   on Linux x64, Windows x64 and macOS ARM64. It builds with exact metadata
   and runs the same binding executable with each memory backend. Missing
   registrations fail the run even when LWJGL could fall back to another backend.

The Linux cross builds stop after checking the target files.
[FreeBSD](build-freebsd/action.yml) uses `setup` and `compile-java` on the Ubuntu
host, then builds, checks and tests inside the FreeBSD 14.4 VM with its own JDK 25.

To reproduce the backend checks locally, run `ant tests-ci` on JDK 25 or 26
and `ant tests-ci -Dcore.java27=true` on JDK 27 or later. Plain `ant tests`
exports `jdk.internal.misc` for the default Unsafe backend and allows overrides.

The `$/` action references resolve at the workflow revision, so `setup` can
perform checkout itself. Shared Ant steps use Bash, including Git Bash on
Windows. Both Windows runners install Visual Studio 2026 Enterprise in the
same directory. [The Windows build](build-windows/action.yml) passes that path
and the runner's native architecture to `TheMrMilchmann/setup-msvc-dev` so a
newer Visual Studio installation won't change the compiler selection.

## Failures and reruns

The Kotlin artifact is retained for 30 days. Rerunning failed platform jobs
reuses the artifact ID from the successful `compile-templates` job. Rerunning
the entire workflow produces a new artifact named for that attempt.

On failure, [diagnostics](diagnostics/action.yml) prints the totals for failed
TestNG runs and uploads the available reports, `bin/native.log` and JVM crash
logs (`hs_err*.log`) for seven days. Each artifact identifies the failed build
and run attempt. FreeBSD copies the guest files back to the Ubuntu runner
before this step.

## Reproduce a native check

Run from the repository root after compiling Java. Start with a clean native
build so Ant records the compiler arguments in the log.

```sh
ant -emacs -verbose -logfile bin/native.log compile-native
ant -emacs check-native
```

The [Ant task](../../modules/ant/src/main/java/org/lwjgl/CheckNative.java) reads
`bin/native.log` (override with `-Dnative.log=path/to/log`) and inspects the
built and bundled libraries in `bin/libs/native/<platform>/<arch>`. Keep
`LWJGL_BUILD_ARCH` set for both commands when cross-compiling. CI passes
`-Dcheck.arch=<arch>` to verify the build matches the requested architecture.
Run `ant test-check-native` to test the parsers without a native build.

| Platform | Architectures | Host tools and checks |
| --- | --- | --- |
| Linux | `x64`, `arm64`, `ppc64le` or `riscv64` | GCC flags and ELF architecture. Only x64 enforces a glibc ceiling (`GLIBC_2.28`) with `readelf`. |
| FreeBSD | `x64` | Clang flags and x64 ELF headers. |
| macOS | `x64` or `arm64` | Apple Clang flags, `lipo` for the requested slice and `otool` for its deployment target. |
| Windows | `x64` or `arm64` | MSVC flags and `dumpbin /headers` for PE architecture. Use a VS 2026 developer shell. |
