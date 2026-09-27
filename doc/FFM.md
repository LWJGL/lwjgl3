# Foreign Function and Memory API (FFM) support

Starting with `3.4.0`, when LWJGL runs on JDK 25 or later, a new backend is available that implements foreign function downcalls/upcalls and off-heap memory accesses using the JDK's FFM API. It is a full replacement for the traditional bindings based on JNI for downcalls, libffi+JNI for upcalls and `sun.misc.Unsafe` for off-heap memory accesses.

With the new backend, LWJGL is fully functional when running with `--sun-misc-unsafe-memory-access=deny`.

This backend is implemented using the new runtime bindings generator in the core module and the `org.lwjgl.system.ffm` package. The API is available to users, under preview status. It can be used to easily define and access custom bindings, for APIs not supported by LWJGL.

## Known issues with the FFM backend

* The maximum buffer size is `Integer.MAX_VALUE - 8` bytes.
  - This is a limitation of the FFM API.
  - Creating a multi-byte buffer with size larger than 2GB is no longer supported, because every buffer instantiation has to go through `ByteBuffer`.
  - Such uses cases should be replaced with `MemorySegment`, which supports 64-bit addressing.
* Upcalls are not allowed to throw exceptions.
  - This is a limitation of the FFM API.
  - By default, upcalls will be wrapped in a try-catch handler that will print uncaught exceptions.
  - Use `Configuration.FFM_UPCALL_EXCEPTION_CATCH` to disable this behavior.
  - Use `Configuration.FFM_UPCALL_EXCEPTION_HANDLER` to install a custom handler.
* Upcalls have 3-4x lower overhead compared to JNI, but they are more expensive to instantiate (roughly 15x slower).
* Upcalls that return a struct by-value cannot be used in multiple threads concurrently.
  - Currently, this is relevant only to `YGMeasureFunc` in the Yoga module.
* Upcalls must be allocated in an FFM `Arena`.
  - By default, LWJGL creates an arena for each upcall. Freeing the upcall closes an implicit confined or shared arena; an automatic arena is managed by the garbage collector.
  - Use `Configuration.FFM_UPCALL_ARENA` to change the implicit arena type.
  - The `ffmScoped*` methods can be used to specify a user managed arena for upcall allocation, which is highly recommended. The caller closes this arena; `Callback.free()` still removes the callback from LWJGL's registry.

## Known issues with the bindings generator

* The entire API is in preview and subject to change.
* The amount of QoL transformations supported is limited.
  - The plan is to support more of the transformations available in the offline Kotlin generator.

## Known issues with the design

* The nullability of `MemorySegment` parameters is awkward.
  - FFM uses `MemorySegment.NULL` to represent null pointers (for efficiency). Passing `null` to a `MemorySegment` parameter, even if the native function accepts `NULL`, results in an exception.
  - This design choice hides information from the type system.
    - `@Nullable` annotations are not applicable.
    - In Valhalla world, all `MemorySegment` parameters are null-restricted, regardless of what the native side accepts.
  - LWJGL generates wrapper methods around FFM downcalls that support different behavior, depending on annotations.
    - `MemorySegment` parameters without nullability annotations are considered non-nullable. Passing `null` or `MemorySegment.NULL` will result in an exception.
    - `MemorySegment` parameters annotated with `@FFMNullable` are null-restricted (`null` results in an exception) but allow `MemorySegment.NULL` to be passed.
    - `MemorySegment` parameters with a `@Nullable` annotation are considered nullable and LWJGL automatically replaces `null` arguments with `MemorySegment.NULL`.
* The API currently uses a naming convention with `ffm` prefixes for methods and `@FFM<Name>` for annotations).
  - Consider alternatives.
* Move to a top-level package? (e.g. `org.lwjgl.ffm`)
  - Or even decouple from LWJGL altogether and ship as a separate library.

## Using the bindings generator

The bindings generator takes Java interfaces as input and produces implementations of those interfaces for downcalls, upcalls and structs/unions.

The bootstraping methods for each of these may be found in the `org.lwjgl.system.ffm.FFM` class:

* `ffmGenerate` for downcall interfaces
* `ffmUpcall` for upcall binders
* `ffmStruct` for struct binders
* `ffmUnion` for union binders

Each binding is generated with an `FFMConfig` instance. Use `ffmConfigBuilder` to create `FFMConfig` instances and `ffmConfig` to register them to the appropriate package or class level scope.

The generated classes are hidden classes, defined with a `MethodHandles.Lookup` that has full privilege access, usually `MethodHandles.lookup()`. They belong to the package of the lookup class, so they can implement the interfaces that this package can access. Each `FFMConfig` is created with such a lookup, and all bootstrapping methods are overloaded the same way:

* `(Class)` uses the configuration registered for the interface, and its lookup.
* `(Class, Lookup)` uses a default configuration, created with the lookup.
* `(Class, FFMConfig)` uses the configuration, and its lookup.
* `(Class, FFMConfig, Lookup)` uses the configuration, but defines the generated classes with the lookup. It is only needed when a configuration is shared with interfaces that its lookup cannot access, e.g. non-public interfaces in another package.

It is recommended to use static imports for the `FFM` class or methods.

### Annotations

Annotations may be used to configure the generated bindings, to produce APIs that are more fluent and convenient to use.

The annotations play the same role as the modifiers in the offline Kotlin generator. More annnotations will be added in the future.

One of the most important annotations is the nullable annotation, which signals whether a parameter or return value may be a `NULL` pointer. However, LWJGL does not define a custom nullable annotation. Instead, a preferred third-party annotation, such as `org.jspecify.annotations.Nullable`, should be configured if necessary. LWJGL will also try to detect popular nullable annotations, if available in the classpath at runtime. See `Configuration.FFM_DEFAULT_NULLABLE_ANNOTATION` for more details.

### Binders

Upcalls and structs/unions require the definition of a binder instance for each type. The binder provides utility methods for allocating & managing the corresponding type.

### Performance characteristics

* Everything is lazy.
  - A downcall will not be generated unless the corresponding interface method is invoked.
  - An upcall will not be generated unless its binder instance is accessed.
  - A struct/union will not be generated unless its binder instance is accessed.
* The implementations are created as hidden classes, with trusted final fields (or class data), similar to Java records.
  - This makes everything inlineable by the JIT compiler.
  - Implementation instances should be stored as `static final` fields when possible, to make this even easier.
  - Effectively, there is no performance overhead compared to direct FFM API usage.
* Zero-allocation & copies of struct/union instances are inlined at the bytecode level, with hardcoded byte counts.
* Upgrading to JDK 26 or newer is highly recommended.
  - It is the first version that JIT compiles on-heap & off-heap memory accesses in a uniform fashion.
  - Off-heap accesses now routinely get optimizations like loop unrolling and SIMD vectorization, even in loops with `long` (i.e. 64-bit) indexing.

### Examples

* For complete demos, see the `modules/samples/src/test/java/org/lwjgl/demo` package.
* For benchmarks, see the `modules/samples/src/test/java/org/lwjgl/jmh` package.
* For struct/union examples, see the `modules/lwjgl/core/src/test/java/org/lwjgl/system/ffm` unit test.