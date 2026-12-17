/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system.ffm;

import org.graalvm.nativeimage.dynamicaccess.*;
import org.graalvm.nativeimage.hosted.*;
import org.lwjgl.system.*;
import org.lwjgl.util.lz4.*;

import java.lang.annotation.*;
import java.lang.classfile.*;
import java.lang.constant.*;
import java.lang.foreign.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.function.*;

import static org.lwjgl.system.ffm.FFM.*;
import static org.lwjgl.util.lz4.LZ4Frame.*;

/** Run the same binding checks on HotSpot and in a closed-world image. */
public final class BindingTest {

    // Number may initialize before BindingTest. Reading a field on BindingTest would also initialize PAIR, which needs Number.$.
    private static final class LazyInit {
        static final FFMConfig BINDER_CONFIG = ffmConfigBuilder(MethodHandles.lookup()).build();
    }

    // A separate loader gives the fixture its own open module, even on the class path.
    // Exercise the image builder's cross-module path without packaging modular test JARs.
    private static void crossModuleLookups() throws ReflectiveOperationException {
        class Loader extends ClassLoader {
            Class<?> binding(String name) {
                var bytes = ClassFile.of().build(ClassDesc.of("example.ffi", name), cb ->
                    cb.withFlags(ClassFile.ACC_INTERFACE | ClassFile.ACC_ABSTRACT));
                return defineClass(null, bytes, 0, bytes.length);
            }
        }

        var feature = new FFMFeature();
        for (var loader : List.of(new Loader(), new Loader())) {
            for (var name : List.of("First", "Second")) {
                var type = loader.binding(name);
                var lookup = feature.generationLookup(type);
                if (!lookup.hasFullPrivilegeAccess() || lookup.lookupClass() != type) {
                    throw new AssertionError("Expected a full local lookup for " + type);
                }
                var binding = ffmGenerate(type, lookup);
                if (binding.getClass().getModule() != type.getModule()) throw new AssertionError("Wrong binding module");
            }
        }
    }

    private interface Strings {
        long strlen(String value);
    }

    private interface FactoryOnly {
        long strlen(String value);
    }

    public interface Forwarded {
        long strlen(String value);
    }

    @FFMPrelink
    public interface Dynamic {
        long strlen(String value);
    }

    public interface Dormant {
        long strlen(String value);
    }

    private static Dormant neverCalled() {
        return ffmGenerate(Dormant.class, MethodHandles.lookup());
    }

    private static <T> T bind(Class<?> unrelated, Class<T> type, SymbolLookup symbols) {
        if (unrelated == type) throw new AssertionError();
        return ffmGenerate(type, ffmConfigBuilder(MethodHandles.lookup()).withSymbolLookup(symbols).build());
    }

    @Retention(RetentionPolicy.RUNTIME)
    public @interface CustomNullable {}

    public interface Unused {
        // Unsupported by the linker. The declaration itself must not cause generation.
        Object unused(Object value);
    }

    // A class literal and a field of the same type before a different binding's generation
    // used to fool the initializer scanner into prelinking both interfaces.
    public interface Unrelated {
        Unrelated INSTANCE = Unrelated.class.cast(new Unrelated() {});
        Unused BINDING = ffmGenerate(Unused.class, lookup(Unrelated.class));

        private static MethodHandles.Lookup lookup(Class<?> type) {
            return MethodHandles.lookup().in(type);
        }
    }

    private static void discovery(boolean flag) {
        if (Unrelated.BINDING == null) throw new AssertionError("Missing binding");
        if (Prelinked.BINDINGS != null) {
            if (Prelinked.BINDINGS.containsKey(Unrelated.class)) throw new AssertionError("Prelinked an unrelated interface");
            if (Prelinked.BINDINGS.containsKey(Dormant.class)) throw new AssertionError("Prelinked an unreachable call");
        }

        var type = Forwarded.class;
        var libc = Linker.nativeLinker().defaultLookup();
        var forwarded = bind(Unrelated.class, type, flag ? libc : SymbolLookup.loaderLookup().or(libc));
        if (forwarded.strlen("abc") != 3) throw new AssertionError("Forwarded binding");

        var registry = List.of(Dynamic.class);
        var dynamic = ffmGenerate(registry.getFirst(), ffmConfigBuilder(MethodHandles.lookup()).withSymbolLookup(libc).build());
        if (dynamic.strlen("abc") != 3) throw new AssertionError("Dynamic binding");
    }

    private interface Number {
        UnionBinder<Number> $ = ffmUnion(Number.class, LazyInit.BINDER_CONFIG)
            .m("bits", int32_t)
            .m("value", float32)
            .build();

        int bits();
        Number value(float value);
    }

    private interface Pair {
        Number number();
        int tag();
        Pair tag(int tag);
    }

    // Exercise both supported locations. Pair's binder is on its enclosing class, Number's on the interface.
    public static final StructBinder<Pair> PAIR = ffmStruct(Pair.class, LazyInit.BINDER_CONFIG)
        .m("number", Number.$)
        .m("tag", int32_t)
        .build();

    private interface Constants {
        @FFMConstant @FFMByValue Pair value();
        @FFMConstant Pair pointer();
        @FFMConstant Pair none();
        @FFMConstant @FFMByValue Number number();
    }

    private static void groups() {
        try (var arena = Arena.ofConfined()) {
            var pair = PAIR.allocate(arena).tag(42);
            pair.number().value(1.0f);
            var bits = Float.floatToIntBits(1.0f);
            if (pair.number().bits() != bits || pair.tag() != 42) {
                throw new AssertionError("Invalid nested union");
            }

            var symbols = Map.of(
                "value", PAIR.asSegment(pair),
                "pointer", arena.allocateFrom(ValueLayout.ADDRESS, PAIR.asSegment(pair)),
                "none", arena.allocateFrom(ValueLayout.ADDRESS, MemorySegment.NULL),
                "number", Number.$.asSegment(pair.number())
            );
            int[] lookups = { 0 };
            var constants = ffmGenerate(Constants.class, LazyInit.BINDER_CONFIG.withSymbolLookup(name -> {
                lookups[0]++;
                return Optional.ofNullable(symbols.get(name));
            }));
            if (lookups[0] != 0) throw new AssertionError("Eager constant lookup");

            var copy = constants.value();
            if (!pair.equals(copy) || pair.hashCode() != copy.hashCode() || !pair.toString().equals("Pair[number=Number[bits=" + bits + "], tag=42]")) {
                throw new AssertionError("Invalid struct object methods: " + pair);
            }
            if (constants.pointer().tag() != 42 || constants.none() != null || constants.number().bits() != bits) {
                throw new AssertionError("Invalid group constant");
            }
            pair.tag(43);
            if (pair.equals(copy) || constants.value() != copy || copy.tag() != 42 || constants.pointer().tag() != 43
                || constants.none() != null || lookups[0] != symbols.size()) {
                throw new AssertionError("Expected a cached copy, live pointer and cached null");
            }
        }
    }

    @FunctionalInterface
    private interface Increment extends Callback {
        UpcallBinder<Increment> $ = ffmUpcall(Increment.class, LazyInit.BINDER_CONFIG);

        @Override
        default UpcallBinder<Increment> binder() { return $; }

        int invoke(int value);
    }

    @FunctionalInterface
    public interface ReadPair {
        UpcallBinder<ReadPair> $ = ffmUpcall(ReadPair.class, LazyInit.BINDER_CONFIG);
        int invoke(Pair value);
    }

    @FunctionalInterface
    public interface ReadValue {
        UpcallBinder<ReadValue> $ = ffmUpcall(ReadValue.class, LazyInit.BINDER_CONFIG);
        int invoke(@FFMByValue Pair value);
    }

    @FunctionalInterface
    public interface ReturnMemory {
        UpcallBinder<ReturnMemory> $ = ffmUpcall(ReturnMemory.class, LazyInit.BINDER_CONFIG);
        void invoke(@FFMPointer long state, @FFMUpcallReturn LZ4FCustomMem result);
    }

    @FFMFunctionAddress
    private interface Calls {
        int increment(MemorySegment address, int value);
        int readPair(MemorySegment address, Pair pair);
        int readValue(MemorySegment address, @FFMByValue Pair pair);
        @FFMByValue LZ4FCustomMem.FFM memory(MemorySegment address, SegmentAllocator allocator, @FFMPointer long state);
        void release(MemorySegment address, @FFMPointer long state, @FFMPointer long pointer);
    }

    /** A static, ABI-compatible target can additionally use GraalVM's direct upcall path. */
    public static final class Direct implements Feature {
        @Override
        public void afterRegistration(AfterRegistrationAccess access) {
            access.getForeignAccess().registerForDirectUpcall(AccessCondition.unconditional(), target(), FunctionDescriptor.of(ValueLayout.JAVA_INT, ValueLayout.JAVA_INT));
        }
    }

    public static int increment(int value) {
        return value + 1;
    }

    private static MethodHandle target() {
        try {
            return MethodHandles.lookup().findStatic(BindingTest.class, "increment", MethodType.methodType(int.class, int.class));
        } catch (ReflectiveOperationException e) {
            throw new AssertionError(e);
        }
    }

    private static void callbacks() throws Throwable {
        if (Prelinked.BINDINGS != null && (!(Increment.$ instanceof DirectUpcall<?>) || !(LZ4FFreeFunction.$ instanceof DirectUpcall<?>)
            || ReturnMemory.$ instanceof DirectUpcall<?>)) {
            throw new AssertionError("Unexpected Native Image callback strategy");
        }
        var calls = ffmGenerate(Calls.class, LazyInit.BINDER_CONFIG);
        try (var arena = Arena.ofConfined()) {
            var direct = Linker.nativeLinker().upcallStub(target(), Increment.$.descriptor(), arena);
            if (calls.increment(direct, 41) != 42) {
                throw new AssertionError("Direct static upcall");
            }
            int[] count = { 0 };
            var first = Increment.$.allocate(arena, value -> value + ++count[0]);
            var second = Increment.$.allocate(arena, value -> value - 1);
            if (calls.increment(first, 41) != 42 || calls.increment(second, 41) != 40 || calls.increment(first, 40) != 42) {
                throw new AssertionError("Callback state leaked between instances");
            }
            var reader = ReadPair.$.allocate(arena, Pair::tag);
            if (calls.readPair(reader, PAIR.allocate(arena).tag(42)) != 42) {
                throw new AssertionError("Callback struct argument");
            }
            var valueReader = ReadValue.$.allocate(arena, Pair::tag);
            if (calls.readValue(valueReader, PAIR.allocate(arena).tag(43)) != 43) {
                throw new AssertionError("Callback by-value argument");
            }
            var memory = ReturnMemory.$.allocate(arena, (state, result) -> result.opaqueState(state));
            var returned = calls.memory(memory, arena, 42L);
            if (LZ4FCustomMem.create(LZ4FCustomMem.$.addressOf(returned)).opaqueState() != 42L) {
                throw new AssertionError("Struct return storage");
            }

            long[] observed = { 0 };
            LZ4FFreeFunction delegate = (state, pointer) -> observed[0] = state + pointer;
            try (var callback = LZ4FFreeFunction.create(delegate)) {
                var address = callback.address();
                if (address != callback.address() || Upcalls.get(address) != delegate) {
                    throw new AssertionError("Callback identity");
                }
                calls.release(MemorySegment.ofAddress(address), 12L, 30L);
                if (observed[0] != 42) throw new AssertionError("Callback pointer conversion");
            }
        }
        exceptionHandler(calls);
    }

    private static void exceptionHandler(Calls calls) throws Throwable {
        var failure = new IllegalStateException("Expected callback failure");
        var caught = new ArrayList<Throwable>();
        var previous = Configuration.FFM_UPCALL_EXCEPTION_HANDLER.get();
        var previousCatch = Configuration.FFM_UPCALL_EXCEPTION_CATCH.get();
        Configuration.FFM_UPCALL_EXCEPTION_CATCH.set(true);
        Configuration.FFM_UPCALL_EXCEPTION_HANDLER.set((Consumer<Throwable>)caught::add);
        try (var arena = Arena.ofConfined()) {
            Increment throwing = value -> { throw failure; };
            long address = throwing.address();
            try {
                if (calls.increment(MemorySegment.ofAddress(address), 42) != 0 || !caught.equals(List.of(failure))) {
                    throw new AssertionError("Expected the configured handler and the default integer result");
                }
            } finally {
                Upcalls.free(address);
            }
            caught.clear();
            try (var callback = LZ4FFreeFunction.create((state, pointer) -> { throw failure; })) {
                calls.release(MemorySegment.ofAddress(callback.address()), 12L, 30L);
                if (!caught.equals(List.of(failure))) throw new AssertionError("Exception in a void pointer callback");
            }

            caught.clear();
            ReturnMemory partial = (state, result) -> {
                result.opaqueState(state);
                throw failure;
            };
            var binder = ReturnMemory.$;
            var stub = Linker.nativeLinker().upcallStub(binder.bind(partial, arena, caught::add), binder.descriptor(), arena);
            var returned = calls.memory(stub, arena, 42L);
            if (LZ4FCustomMem.create(LZ4FCustomMem.$.addressOf(returned)).opaqueState() != 0L || !caught.equals(List.of(failure))) {
                throw new AssertionError("Expected cleared storage after a failed by-value return");
            }

            // Exercise the raw target in Java. Letting an exception cross a native frame would terminate the VM.
            caught.clear();
            try {
                int unexpected = (int)Increment.$.bind(throwing, arena, null).invokeExact(42);
                throw new AssertionError("Raw upcall swallowed the exception and returned " + unexpected);
            } catch (IllegalStateException e) {
                if (e != failure || !caught.isEmpty()) throw new AssertionError("Raw upcall exception policy", e);
            }
        } finally {
            Configuration.FFM_UPCALL_EXCEPTION_HANDLER.set(previous);
            Configuration.FFM_UPCALL_EXCEPTION_CATCH.set(previousCatch);
        }
    }

    private static void checkMemoryBackend() {
        // A failed reflective constructor lookup can silently select the default backend.
        var expected = switch (System.getProperty(Configuration.MEMORY_BACKEND.getProperty(), "")) {
            case "unsafe" -> "Unsafe";
            case "legacy" -> "UnsafeLegacy";
            case "ffm" -> "FFM";
            default -> null;
        };
        if (expected != null) {
            var actual = MemoryUtil.memBackend().getClass().getName();
            var suffix = Pointer.CLONG_SIZE == 4 ? "$CL32" : "";
            if (!actual.equals("org.lwjgl.system.MemoryBackend" + expected + suffix)) {
                throw new AssertionError("Expected " + expected + " memory backend, got " + actual);
            }
        }
    }

    public static void main(String[] args) throws Throwable {
        if (Prelinked.BINDINGS == null) {
            crossModuleLookups();
        }
        // CI passes these options only to native-image. The executable must inherit them.
        if (Arrays.asList(args).contains("--check-image-defaults")) {
            if (Checks.CHECKS || !"none".equals(Configuration.FFM_DEFAULT_NULLABLE_ANNOTATION.get())
                || !Configuration.FFM_CLANG_SMALLINT_ABI_COMPAT.get(false)
                || Configuration.FFM_MSVC_HFA_ABI_COMPAT.get(true)) {
                throw new AssertionError("Missing Native Image generator defaults");
            }
            checkMemoryBackend();
        }
        discovery(args.length == 0);
        groups();
        callbacks();
        var lookup = MethodHandles.lookup();
        var libc = Linker.nativeLinker().defaultLookup();
        int[] lookups = { 0 };
        var config = LazyInit.BINDER_CONFIG.withSymbolLookup(name -> {
            lookups[0]++;
            return libc.find(name);
        });
        if (Prelinked.BINDINGS != null) {
            try {
                ffmGenerate(Strings.class, ffmConfigBuilder(lookup).withChecks(!config.checks()).build());
                throw new AssertionError("Accepted incompatible checks");
            } catch (IllegalArgumentException expected) {
                if (!expected.getMessage().contains("withChecks") || !expected.getMessage().contains(Configuration.DISABLE_CHECKS.getProperty())) throw expected;
            }
            try {
                ffmGenerateFactory(FactoryOnly.class, ffmConfigBuilder(lookup).withNullableAnnotation(CustomNullable.class).build());
                throw new AssertionError("Accepted incompatible nullable annotation");
            } catch (IllegalArgumentException expected) {
                if (!expected.getMessage().contains("withNullableAnnotation") || !expected.getMessage().contains(CustomNullable.class.getName())) throw expected;
            }
        }
        var strings = ffmGenerate(Strings.class, config);
        if (lookups[0] != 0 || strings.strlen("a") != 1 || strings.strlen("abc") != 3 || lookups[0] != 1) {
            throw new AssertionError("Expected lazy symbol lookup and UTF-8 conversion");
        }
        var factory = ffmGenerateFactory(FactoryOnly.class, lookup);
        if (factory.create(libc).strlen("test") != 4) {
            throw new AssertionError("Factory invocation failed");
        }
        try {
            factory.create(name -> Optional.empty());
            throw new AssertionError("Expected eager resolution in factory.create");
        } catch (IllegalStateException expected) {
            if (!expected.getMessage().contains("strlen")) throw expected;
        }

        long context = LZ4F_createCompressionContext_advanced(LZ4F_defaultCMem, LZ4F_VERSION);
        if (context == 0L || LZ4F_isError(LZ4F_freeCompressionContext(context))) {
            throw new AssertionError("Failed to pass LZ4F_CustomMem by value");
        }
    }
}
