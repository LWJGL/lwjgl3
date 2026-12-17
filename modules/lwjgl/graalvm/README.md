# GraalVM Native Image support in LWJGL

For application builds, see the [GraalVM Native Image guide](../../../doc/GRAALVM.md).

LWJGL can prepare **how to call** a native function as soon as it knows its
signature and the target ABI. **Which function to call** can depend on a
library, driver, context or device in the running process. The distinction
lets us compile adapters for Java's Foreign Function & Memory API (FFM)
ahead of time while retaining runtime library loading, lazy symbol
resolution and per-instance dispatch.

## What changes under ahead-of-time compilation?

On HotSpot, [`FFM.ffmGenerate`](../core/src/main/java/org/lwjgl/system/ffm/FFM.java)
generates a hidden implementation class with its configuration and method
metadata attached as class data. An ordinary downcall method loads a method
handle via a dynamic constant (`CONSTANT_Dynamic`). The JVM runs its
bootstrap method on first use and caches the result. A hidden class can
unload independently of its defining class loader once references to it
disappear.

[Native Image](https://www.graalvm.org/latest/reference-manual/native-image/)
assumes a **closed world**. Starting from the application's entry points,
the builder follows references to determine which code and data can be
reached. It compiles the reachable code ahead of time (AOT) and stores
selected Java objects in the executable's initial **image heap**. Arbitrary
bytecode generated after the build would be invisible to that analysis.

LWJGL runs the same bytecode generator in the JVM that builds the image
(the **hosted** environment). The implementation classes can still be
hidden. Their reachable code becomes part of the executable, so unloading
individual classes no longer matters. Binding instances, callback delegates
and native allocations retain their own runtime lifetimes.

## How the builder discovers bindings

A Native Image *feature* is a set of hooks into the builder.
[`FFMFeature`](src/main/java/org/lwjgl/system/ffm/FFMFeature.java) uses two
discovery strategies. Static **binders** describe struct and union layouts,
accessors or callback signatures. We must mark the types declaring these
fields for build-time initialization before the builder seals its class
initialization policy. Downcall **bindings** can wait until
reachability analysis identifies the interfaces the application actually uses.

1. **`afterRegistration`** selects classes for build-time initialization.
   The feature scans the application class path and module path for LWJGL
   binder interfaces on the target platform and adds custom interfaces
   listed in `lwjgl.binders`. It prepares callback registrations here.
   The scoped `Prelinked.INITIALIZER` lets the generator apply the same
   initialization policy to classes it defines during binder discovery.
2. **`duringSetup`** [registers the bootstrap methods](https://docs.oracle.com/en/graalvm/jdk/25i/sdk/org/graalvm/nativeimage/hosted/Feature.DuringSetupAccess.html)
   that the builder may evaluate. `Prelinked.link` prepares downcall handles,
   `Prelinked.data` retrieves adapter class data and `UpcallContainerFactory.bootstrap`
   prepares callback containers. These use dynamic constants. The
   `invokedynamic` bootstrap `GroupBinder.bootstrapRecord` links `equals`,
   `hashCode` and `toString` while it can still reflect on the hidden
   implementation's getters.
3. **`beforeAnalysis`** installs runtime defaults for settings that affect
   code generation and field value transformers for specialized callbacks.
4. **`duringAnalysis`** discovers downcall interfaces in reachable code.
   The feature calls `FFM.generateClass` once per matching interface, stores
   its constructor and metadata in [`Prelinked.BINDINGS`](../core/src/main/java/org/lwjgl/system/ffm/Prelinked.java)
   and requests another analysis iteration so the builder sees the additions.

### Identifying downcall interfaces

GraalVM tells us which classes and methods are reachable. Its public feature
API does not expose the values passed at each call site.
[`BindingDiscovery`](src/main/java/org/lwjgl/system/ffm/BindingDiscovery.java)
reads each newly reachable application class once with the JDK Class-File
API. It looks for calls to `FFM.ffmGenerate` and `FFM.ffmGenerateFactory`
in both LWJGL and application code, without running initializers.

[`BindingArguments`](src/main/java/org/lwjgl/system/ffm/BindingArguments.java)
tracks class literals and method parameters through the operand stack and
local variables. At a control-flow join it keeps a source only if all paths
agree. This distinguishes the binding from unrelated literals, including
ones used to construct the configuration. When a static helper forwards one
of its parameters, discovery follows that parameter back to reachable callers.
Callers and helpers can become reachable in different analysis iterations.

The feature requires both a reachable caller and a reachable interface.
GraalVM reports class initializer reachability at class granularity. It can
also eliminate a branch within a reachable method, so a binding in that
branch may still be prepared if its interface is reachable elsewhere.

For a runtime choice, an opaque helper or unavailable bytecode, a reachable
interface annotated with [`@FFMPrelink`](../core/src/main/java/org/lwjgl/system/ffm/FFMPrelink.java)
is sufficient. The annotation neither makes a class reachable nor registers
it for reflection.

Reachability is finer-grained than generation. LWJGL generates a whole
implementation class, but each downcall has its own dynamic constant.
The builder can link the methods it reaches and omit unused ones.

## Why downcalls need no `registerForDowncall`

A **downcall** transfers control from Java to native code. The FFM
[linker](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/foreign/Linker.html)
can create an *unbound* handle whose first argument is the target address.
For a function with the signature `int abs(int)`, the two stages reduce to
the following operations.

```java
// Image build time
MethodHandle call = Linker.nativeLinker()
    .downcallHandle(FunctionDescriptor.of(JAVA_INT, JAVA_INT));

// Runtime, with the address of abs obtained from a SymbolLookup
int result = (int)call.invokeExact(address, -42);
```

When analysis reaches a downcall, `Prelinked.link` invokes
[`BCCallDown`](../core/src/main/java/org/lwjgl/system/ffm/BCCallDown.java)
to generate an adapter that accepts the address at runtime. The descriptor,
linker options and Java conversions are known at this point. GraalVM sees
the reachable handle in the image heap and can compile the transition
between the Java and native calling conventions. The executable only has
to **invoke** it.

[`ForeignAccess.registerForDowncall`](https://docs.oracle.com/en/graalvm/jdk/25i/sdk/org/graalvm/nativeimage/dynamicaccess/ForeignAccess.html)
covers a different operation, **creating** a handle from a descriptor and
options via `Linker.downcallHandle` at runtime. Registering those pairs
again would add no information for the prelinked path. If a new binding
constructs handles at runtime, check whether its descriptor and options
need explicit registration.

This also explains why we can dispense with tracing for LWJGL downcalls.
The builder derives descriptors from reachable methods, including paths
that a particular run of the tracing agent might never exercise.

The hand-written [Windows bootstrap](../core/src/main/java/org/lwjgl/system/windows/WindowsLibrary.java)
follows the same rule. `WindowsLibrary.Bootstrap` prepares unbound handles
for `GetModuleHandleW` and `GetProcAddress` at build time. The enclosing
`WindowsLibrary` opens `kernel32` and resolves both addresses in the process.

## What is lazy in the executable?

Consider [`GLFW.glfwGetVersionString()`](../glfw/src/generated/java/org/lwjgl/glfw/GLFW.java).
The builder has prepared the implementation of `GLFW.Binding` and linked
the reachable `GetVersionString` method. The address of the native function
is still unknown.

1. The first active use of `GLFW` runs its class initializer. It loads the
   library and adds its symbol lookup to `LazyInit.BINDER_CONFIG` to create
   `LIBRARY_CONFIG`. It passes that configuration to `ffmGenerate` to
   initialize the static `$` field.
2. In the executable, `ffmGenerate` dispatches to `Prelinked.create`.
   It invokes the stored constructor with a fresh `Prelinked.Targets`.
   Each instance retains only the symbol lookup and its own cache of
   resolved values alongside the prelinked binding. Several instances can
   share one compiled implementation.
3. The first `$.GetVersionString()` resolves `glfwGetVersionString` through
   that lookup. The generated method passes the address to the prelinked
   handle, and the Java wrapper decodes the returned string. Subsequent
   calls on that instance reuse the address.

This separates class initialization, binding construction and symbol
resolution. A reachable call in a branch that never executes need not load
GLFW at all. Conversely, an initializer that calls a binding method can
force a lookup as soon as the class initializes.

| Access path | When the process obtains the value |
| --- | --- |
| Named method on an ordinary binding | `Targets.address` resolves and caches the address on first use. `@FFMAddress` adds an indirection through the symbol. |
| `@FFMConstant` | `Targets.constant` reads the native value on first use and caches it, including a null result. |
| [`BindingFactory.create(lookup)`](../core/src/main/java/org/lwjgl/system/ffm/BindingFactory.java) | Resolves every named function before returning, including functions the caller may never invoke. Factories reject `@FFMConstant`. |
| `@FFMFunctionAddress` | The caller passes the address on every invocation. The binding performs no symbol lookup. |

`Prelinked` prepares an `FFM.ConstantReader` for each constant during the
build. It resolves the return layout, charset or group binder while the
builder can inspect annotations and binder fields. The reader captures
no native address. At first use, a struct or union passed by value is
copied, while a pointer yields a view of the underlying storage.

Driver APIs often use the last path. Building a capabilities object can
resolve many addresses at once. OpenGL does this for the current context,
Vulkan separates global, instance and device commands, and OpenAL builds
capabilities for the library, device and context. These tables depend on
runtime state even when every adapter has been compiled ahead of time.

## Why upcalls need registration

An **upcall** lets native code invoke Java through a function pointer.
The callback descriptor is known during the build, but the delegate,
exception handler and arena belong to the running application.
[`UpcallBinder`](../core/src/main/java/org/lwjgl/system/ffm/UpcallBinder.java)
binds the delegate at runtime and `Linker.upcallStub` creates a pointer
whose lifetime is tied to the arena. GraalVM needs to know in advance
which native entry points to compile for those runtime requests.

`FFMFeature.registerBinder` uses `AccessCondition.typeReached` to make
each registration conditional on the callback interface being reached.
Discovery can see hundreds of callbacks in the input JARs. This lets
analysis omit entry points for unused callbacks. Adding a generated
callback requires no per-callback JSON.

- **Generic upcall.** `registerForUpcall` registers the descriptor. The
  stub dispatches through the bound method handle. This covers aggregate
  returns, callbacks with return storage and other shapes that
  [`DirectUpcall.supports`](src/main/java/org/lwjgl/system/ffm/DirectUpcall.java)
  excludes.
- **Direct virtual upcall.** `registerForDirectUpcall` also identifies a
  concrete Java target. An interface method or hidden conversion bridge
  cannot serve directly as that target. LWJGL generates a named receiver
  class with an `invoke` method that calls the delegate or its conversion
  bridge. GraalVM 25.6 can specialize this virtual call when the runtime
  handle binds exactly one receiver. The delegate and handler are fields
  of that receiver, so each callback can have its own state.

A field value transformer substitutes `DirectUpcall` for the original
binder in the image. Hosted generation still sees the original binder and
can obtain its conversion handle. Both HotSpot and Native Image use
[`BCUpcallReceiver`](../core/src/main/java/org/lwjgl/system/ffm/BCUpcallReceiver.java)
to emit exception handling inside the receiver. Wrapping the direct target
in `MethodHandles.catchException` would hide it behind another adapter.

## Class initialization and configuration

Build-time initialization can preserve static field values in the image
heap. Layouts and accessors can survive that transition. Library handles
and native addresses belong to the process that obtained them. Loading a
library in the builder also makes it a build dependency, even when the
application only needs a layout. Keep library loading and native allocation
in runtime initializers.

`FFMFeature` uses the same `FFM.findBinderField` lookup as HotSpot. It
starts at the interface, searches enclosing classes and marks the type
that declares the matching field for build-time initialization. Its
superclasses must also be safe to initialize. For generated by-value
structs and unions, `Foo.FFM` identifies the layout and `Foo.$` holds
the binder. `Struct` computes layouts without loading LWJGL. Both runtimes
can read `Foo.$` and check its size and alignment against `SIZEOF` and
`ALIGNOF` when preparing an upcall that returns a struct by value.

Structs, unions and callbacks use a shared binder configuration, such as
`GLFW.LazyInit.BINDER_CONFIG`. The static nested class isolates initialization
from the enclosing class that loads the library. Its initializer creates
only the lookup and configuration to avoid cycles between binders.
The generator's `Module.binderConfigOwner` selects the enclosing class.
For example, Clang bindings can use `LLVMCore.LazyInit.BINDER_CONFIG` even
when LLVM itself is unavailable.

Each library keeps its own `LIBRARY_CONFIG` in a static field. At runtime,
`FFMConfig.withSymbolLookup` adds the library's symbol lookup while sharing
the binder configuration's `MethodHandles.Lookup`, generation settings and
binder registry. Bindings that pass function addresses directly can reuse
the binder configuration unchanged. LWJGL passes these configurations
explicitly, so initialization order cannot select a package default.

`Version` reads the input JAR's manifest during the build while
`Configuration` and `Checks` initialize in the executable.

Some configuration values affect the generated bytecode.
`FFMFeature.beforeAnalysis` uses [`RuntimeSystemProperties`](https://docs.oracle.com/en/graalvm/jdk/25i/sdk/org/graalvm/nativeimage/hosted/RuntimeSystemProperties.html)
to give the executable matching defaults. It forwards the checks setting
and any explicit small-integer ABI override. For nullable annotations it
stores the resolved class name or `none`. Repeating `auto` discovery at
runtime would probe optional classes that may be absent from the image.

`FFMFeature.register` creates a configuration with the image defaults for
each reachable binding package. It passes that configuration to
`Prelinked.link` as hidden class data, so all methods in the package
reuse the same binder registry. Each implementation is still defined
with its own generation lookup. The application's configuration may
depend on runtime state, including its symbol lookup.
`Prelinked.lookup` therefore checks that
`withChecks` and `withNullableAnnotation` agree with the image defaults when
creating a binding or factory. Rebuilding with the same defaults cannot
resolve a per-binding mismatch. It also compares the effective
[unsigned ABI](../core/src/main/java/org/lwjgl/system/ffm/UnsignedABI.java)
so an irrelevant platform override is harmless. Per-binding tracing and
critical overrides require different method bodies and are rejected.

## Packaging and module boundaries

Official builds include the feature in `org.lwjgl:lwjgl`. This keeps
`org.lwjgl.system.ffm` in one Java module and lets the feature share
package-private generator code. [`native-image.properties`](src/main/resources/META-INF/native-image/org.lwjgl/lwjgl/native-image.properties)
enables the feature automatically.

### Where generated classes are defined

On HotSpot the caller supplies a full-privilege `MethodHandles.Lookup`.
LWJGL uses it to define a hidden implementation and invokes the constructor
with the returned lookup. This works even in a package closed to core.

For downcalls the image builder sees the interface before the application's
`ffmGenerate` call runs. Executing the call to get its lookup could also load
a library or resolve process-specific addresses. `FFMFeature.generationLookup`
therefore chooses a lookup at build time in the following order.

1. Within the same module, including a shared unnamed module, use
   `privateLookupIn` directly.
2. Reuse the lookup of a hidden class created during binder initialization
   in the same runtime package. The feature caches these lookups only for
   the build. This lets the private WGL and GLX interfaces in `GL` share
   access with the OpenGL binders without opening the module.
3. If the package is open to core, add a read edge and use
   `privateLookupIn`. Crossing a module boundary drops `MODULE` access,
   which `defineHiddenClass` requires. The lookup retains `PACKAGE` access,
   so `defineClass` can define a package-private helper that calls
   `MethodHandles.lookup()` locally. Cache its full-privilege lookup for
   subsequent bindings in that package.
4. For an exported public interface, generate in core. The generated code
   must also be able to access the types in the method signatures. If the
   interface is inaccessible, report the qualified `--add-opens` option
   for the image build.

## Reachability metadata

Keep metadata with the code that performs the dynamic lookup. Each Java
artifact uses `META-INF/native-image/org.lwjgl/<artifact>/reachability-metadata.json`.
Ant copies binding resources into the class output so loose class paths and
release JARs see the same entries.

The [sample asset patterns](src/test/resources/META-INF/native-image/org.lwjgl/lwjgl-samples/reachability-metadata.json)
belong to the GraalVM test resources. Only the sample launchers and tests
need them. Putting them in core would embed matching assets from every
application's class path.

### Library loading

When adding a library, list every default filename after platform name
mapping in the binding's Java resources. See the [GLFW example](../glfw/src/main/resources/META-INF/native-image/org.lwjgl/lwjgl-glfw/reachability-metadata.json).
Use exact filenames without `typeReached`. Bindings that probe the same
name must each register it so they also work independently.

`Library.findResource` tries the platform-specific path for bundled
libraries, then the class path root. Both lookups can miss when the user
deploys native libraries on disk. Exact metadata must cover those misses
for the loader to reach the filesystem fallback.

Resource globs match paths across the build class path. A pattern for
another platform adds no library bytes if the file is absent. If it is
present, Native Image can embed it even when `FFMFeature.onTargetPlatform`
skips that platform's bindings. Select the target's native classifiers
when assembling the build dependencies.

- [Core](src/main/resources/META-INF/native-image/org.lwjgl/lwjgl/reachability-metadata.json)
  covers the shared platform paths, checksums, manifests and core library names.
- [`ModuleInfo`](../../ant/src/main/java/org/lwjgl/ModuleInfo.java)
  emits class path and module-qualified entries for the files in each native
  JAR. The executable embeds the bytes and extracts them at runtime.
- `FFMFeature.registerModuleResources` registers checksums and manifests for
  each resolved LWJGL module. Class path globs alone miss these resources on
  the module path, silently disabling hash checks and platform diagnostics.

### Reflection and JNI

Core registers the constructors selected by `MemoryBackend` and `MemoryUtil`.
The `$CL32` suffix means a 32-bit C `long`, including on 64-bit Windows.
The Unsafe implementations scan NIO fields for offsets and allocate direct
buffer views with `Unsafe.allocateInstance`. These operations require
field access and `unsafeAllocated` respectively. The native missing-function
handler also looks up two `Thread` methods through JNI.

`MemoryManage` probes optional allocator classes even when their JARs are
absent. Core registers those class names so a missing allocator can fall
through to the next candidate. Each [allocator binding](../mimalloc/src/main/resources/META-INF/native-image/org.lwjgl/lwjgl-mimalloc/reachability-metadata.json)
registers its own constructor.

For reflective calls across optional modules, check whether Native Image can
resolve the target from constant arguments. [NanoVG](../nanovg/src/main/resources/META-INF/native-image/org.lwjgl/lwjgl-nanovg/reachability-metadata.json)
selects GL or GLES by name in a shared helper. Its method registrations
are conditional on `NanoVGGLConfig` so unrelated NanoVG uses can omit them.
For finite sets of constants, prefer generating the lookup directly, as
[`GLFWErrorCallback.createPrint`](../glfw/src/templates/kotlin/glfw/GLFWTypes.kt)
does for GLFW error names.

Build with `--exact-reachability-metadata` and run with
`-XX:MissingRegistrationReportingMode=Exit` to catch missing registrations
even when a fallback catches the error.

## Build LWJGL itself

Run `ant release` on JDK 27 or later with `JAVA25_HOME` pointing to JDK 25.
For Native Image support, point `JAVA25_HOME` to GraalVM 25 or pass
`-Dgraalvm.home=<path to GraalVM 25>` to use a separate installation.

Local releases enable support when Ant finds GraalVM in the JDK running Ant
or in `JAVA25_HOME`. Specifying `graalvm.home` or `build.revision` makes it
mandatory, so a missing SDK fails the build before packaging a CI snapshot
or release. Override either default with `-Dbuild.graalvm=true` to require
support or `-Dbuild.graalvm=false` to omit the feature, its static module
dependency and all Native Image metadata from the distribution.

For local development, run `ant compile` followed by
`ant -f modules/lwjgl/graalvm/build.xml` with GraalVM 25 as `JAVA_HOME`. The
second command compiles the feature into `bin/classes/lwjgl/graalvm`.
Run `ant -f modules/lwjgl/graalvm/build.xml tests` to exercise the feature on the JVM
with the feature and test classes patched into `org.lwjgl`.

In IntelliJ IDEA, register the JDKs as `25`, `27` and `graalvm-25` under
**Project Structure → SDKs**. The project uses JDK 27's compiler with each
module's configured SDK. The `lwjgl.graalvm` module gets the Native Image API
from `graalvm-25`.
