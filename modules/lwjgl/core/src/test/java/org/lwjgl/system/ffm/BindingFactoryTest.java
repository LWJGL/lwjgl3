/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system.ffm;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.shared.*;
import org.testng.annotations.Test;

import java.lang.foreign.*;
import java.lang.invoke.*;
import java.lang.reflect.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.function.*;

import static java.lang.foreign.ValueLayout.*;
import static java.lang.invoke.MethodHandles.*;
import static java.lang.invoke.MethodType.*;
import static org.lwjgl.system.ffm.FFM.*;
import static org.testng.Assert.*;

@NullMarked
@Test
public class BindingFactoryTest {

    private static final FFMConfig CONFIG = ffmConfigBuilder(lookup()).build();

    static {
        ffmConfig(BindingFactoryTest.class, CONFIG);
    }

    @FFMPrefix("test_")
    public interface Arithmetic {
        int add(int value);
        @FFMName("wide") long add(long value);
        @FFMNoPrefix int constant();

        default int twice(int value) { return add(add(value)); }
        static int ignored() { return 0; }
    }

    private static MemorySegment constant(Arena arena, int value, MemoryLayout... parameters) {
        var descriptor = FunctionDescriptor.of(JAVA_INT, parameters);
        return Linker.nativeLinker().upcallStub(
            dropArguments(MethodHandles.constant(int.class, value), 0, descriptor.toMethodType().parameterList()), descriptor, arena
        );
    }

    private static SymbolLookup arithmetic(Arena arena, int offset, Map<String, Integer> resolutions) throws ReflectiveOperationException {
        var symbols = Map.of(
            "test_add", Linker.nativeLinker().upcallStub(insertArguments(lookup().findStatic(Math.class, "addExact", methodType(int.class, int.class, int.class)), 0, offset), FunctionDescriptor.of(JAVA_INT, JAVA_INT), arena),
            "wide", Linker.nativeLinker().upcallStub(insertArguments(lookup().findStatic(Math.class, "addExact", methodType(long.class, long.class, long.class)), 0, (long)offset), FunctionDescriptor.of(JAVA_LONG, JAVA_LONG), arena),
            "constant", constant(arena, offset)
        );
        return name -> {
            resolutions.merge(name, 1, Integer::sum);
            return Optional.ofNullable(symbols.get(name));
        };
    }

    public void testSharedClassAndIndependentFinalTargets() throws ReflectiveOperationException {
        var config = ffmConfigBuilder(lookup()).withSymbolLookup(_ -> { throw new AssertionError("Default lookup must not be used"); }).build();
        var factory = ffmGenerateFactory(Arithmetic.class, config);
        try (var arena = Arena.ofConfined()) {
            var resolutions = new HashMap<String, Integer>();
            var first = factory.create(arithmetic(arena, 1, resolutions));
            var second = factory.create(arithmetic(arena, 10, resolutions));
            assertEquals(resolutions, Map.of("test_add", 2, "wide", 2, "constant", 2));
            assertNotSame(first, second);
            assertSame(first.getClass(), second.getClass());
            assertTrue(first.getClass().isHidden());
            for (var i = 0; i < 1000; i++) {
                assertEquals(first.add(i), i + 1);
                assertEquals(second.add(i), i + 10);
            }
            assertEquals(first.twice(5), 7);
            assertEquals(second.add(1L << 40), (1L << 40) + 10);
            assertEquals(first.constant(), 1);
            assertEquals(second.constant(), 10);
            assertEquals(resolutions, Map.of("test_add", 2, "wide", 2, "constant", 2));
            for (var field : first.getClass().getDeclaredFields()) {
                assertEquals(field.getType(), MemorySegment.class);
                assertTrue(Modifier.isFinal(field.getModifiers()));
                field.setAccessible(true);
                assertThrows(IllegalAccessException.class, () -> field.set(first, MemorySegment.NULL));
            }
        }
    }

    public interface Checked {
        int read(@FFMPointer long pointer);
        @FFMBooleanInt boolean truth(@FFMBooleanInt boolean value);
    }

    public void testSharedTransformationsAndFixedConfiguration() {
        var linked = new AtomicInteger();
        var traced = new ArrayList<Integer>();
        var config = ffmConfigBuilder(lookup())
            .withChecks(true)
            .withCriticalOverride(_ -> { linked.incrementAndGet(); return false; })
            .withTracing((_, result, _) -> traced.add((Integer)result))
            .build();
        var factory = ffmGenerateFactory(Checked.class, config);
        try (var arena = Arena.ofConfined()) {
            var a = constant(arena, 7, JAVA_LONG);
            var b = constant(arena, 19, JAVA_LONG);
            var truth = constant(arena, 42, JAVA_INT);
            var first = factory.create(name -> Optional.of(name.equals("read") ? a : truth));
            var second = factory.create(name -> Optional.of(name.equals("read") ? b : truth));
            assertEquals(linked.get(), 0);
            assertEquals(first.read(1L), 7);
            assertEquals(second.read(1L), 19);
            assertTrue(first.truth(false));
            assertTrue(second.truth(true));
            assertThrows(IllegalArgumentException.class, () -> first.read(0L));
            assertThrows(IllegalArgumentException.class, () -> second.read(0L));
            assertEquals(linked.get(), 2);
            assertEquals(traced, List.of(7, 19, 42, 42));
        }
    }

    public interface Mixed {
        int resolved(int value);
        @FFMFunctionAddress int explicit(MemorySegment address, int value);
    }

    public void testMissingAndExplicitTargets() {
        var factory = ffmGenerateFactory(Mixed.class);
        assertThrows(IllegalStateException.class, () -> factory.create(_ -> Optional.empty()));
        try (var arena = Arena.ofConfined()) {
            var address = constant(arena, 17, JAVA_INT);
            var unavailable = factory.create(name -> {
                assertEquals(name, "resolved");
                return Optional.of(MemorySegment.NULL);
            });
            var available = factory.create(_ -> Optional.of(address));
            assertThrows(IllegalArgumentException.class, () -> unavailable.resolved(1));
            assertEquals(available.resolved(1), 17);
            assertEquals(unavailable.explicit(address, 2), 17);
            assertThrows(IllegalArgumentException.class, () -> available.explicit(MemorySegment.NULL, 2));

            var explicitFactory = ffmGenerateFactory(ChecksTest.ExplicitDowncall.class, CONFIG);
            var explicit = explicitFactory.create(_ -> { throw new AssertionError("Explicit target must not be resolved"); });
            assertThrows(IllegalArgumentException.class, () -> explicit.invoke(MemorySegment.NULL));
        }
    }

    public interface Point {
        StructBinder<Point> $ = ffmStruct(Point.class).m("value", int64_t).build();
        long value();
        Point value(long value);
    }

    @FunctionalInterface
    public interface Callback {
        UpcallBinder<Callback> $ = ffmUpcall(Callback.class);
        int invoke(int value);
    }

    @FunctionalInterface
    public interface PointerCallback {
        UpcallBinder<PointerCallback> $ = ffmUpcall(PointerCallback.class);
        @FFMPointer long invoke(@FFMPointer long value);
    }

    @FunctionalInterface
    public interface BooleanCallback {
        UpcallBinder<BooleanCallback> $ = ffmUpcall(BooleanCallback.class);
        boolean invoke(boolean value);
    }

    public void testAnnotatedUpcalls() throws Throwable {
        assertEquals(PointerCallback.$.descriptor(), FunctionDescriptor.of(ADDRESS, ADDRESS));
        assertEquals(BooleanCallback.$.descriptor(), FunctionDescriptor.of(JAVA_BOOLEAN, JAVA_BOOLEAN));

        try (var arena = Arena.ofConfined()) {
            var pointer = PointerCallback.$.allocate(arena, value -> value + 16L);
            var pointerCall = Linker.nativeLinker().downcallHandle(pointer, PointerCallback.$.descriptor());
            var result = (MemorySegment)pointerCall.invokeWithArguments(MemorySegment.ofAddress(32L));
            assertEquals(result.address(), 48L);

            var booleanStub = BooleanCallback.$.allocate(arena, value -> !value);
            var booleanCall = Linker.nativeLinker().downcallHandle(booleanStub, BooleanCallback.$.descriptor());
            assertEquals(booleanCall.invokeWithArguments(true), false);
            assertEquals(booleanCall.invokeWithArguments(false), true);
        }
    }

    @FunctionalInterface
    public interface FloatCallback {
        float invoke();
    }

    @FunctionalInterface
    public interface PointCallback {
        @FFMByValue Point invoke();
    }

    public void testUpcallExceptionResults() throws Throwable {
        var failure = new IllegalStateException();
        var caught = new ArrayList<Throwable>();
        try (var arena = Arena.ofConfined()) {
            // A custom binder need not be stored in a static field on the callback interface.
            var longs = ffmUpcall(LongSupplier.class, lookup());
            var floats = ffmUpcall(FloatCallback.class, lookup());
            var doubles = ffmUpcall(DoubleSupplier.class, lookup());
            var points = ffmUpcall(PointCallback.class, lookup());

            var l = longs.bind((LongSupplier)() -> { throw failure; }, arena, caught::add);
            var f = floats.bind((FloatCallback)() -> { throw failure; }, arena, caught::add);
            var d = doubles.bind((DoubleSupplier)() -> { throw failure; }, arena, caught::add);
            var b = BooleanCallback.$.bind((BooleanCallback)value -> { throw failure; }, arena, caught::add);
            var p = PointerCallback.$.bind((PointerCallback)value -> { throw failure; }, arena, caught::add);
            var s = points.bind((PointCallback)() -> { throw failure; }, arena, caught::add);

            assertEquals((long)l.invokeExact(), 0L);
            assertEquals((float)f.invokeExact(), 0.0f);
            assertEquals((double)d.invokeExact(), 0.0);
            assertFalse((boolean)b.invokeExact(true));
            assertSame((MemorySegment)p.invokeExact(MemorySegment.NULL), MemorySegment.NULL);
            assertEquals(Point.$.get((MemorySegment)s.invokeExact()).value(), 0L);
            assertEquals(caught, Collections.nCopies(6, failure));
        }
    }

    public interface Transformed {
        @FFMByValue Point copy(SegmentAllocator allocator, @FFMByValue Point point);
        @FFMName("copy") @FFMByValue Point copyCaptured(SegmentAllocator allocator, @FFMCaptureCallState("errno") MemorySegment state, @FFMByValue Point point);
        int apply(Arena arena, Callback callback, int value);
        @FFMReturn(1) int output(int value);
        @FFMReturn(1) String text(@FFMReturn.Size int capacity);
        @FFMReturn(3) @FFMReturn.SizeOut(4) String textWide(long marker, @FFMReturn.Size long capacity, double value);
    }

    @FFMFunctionAddress
    public interface ExplicitTransformed {
        @FFMByValue Point copy(MemorySegment address, SegmentAllocator allocator, @FFMByValue Point point);
        @FFMByValue Point copyCaptured(MemorySegment address, SegmentAllocator allocator, @FFMCaptureCallState("errno") MemorySegment state, @FFMByValue Point point);
        int apply(MemorySegment address, Arena arena, Callback callback, int value);
        @FFMReturn(1) int output(MemorySegment address, int value);
        @FFMReturn(1) String text(MemorySegment address, @FFMReturn.Size int capacity);
        @FFMReturn(3) @FFMReturn.SizeOut(4) String textWide(MemorySegment address, long marker, @FFMReturn.Size long capacity, double value);
    }

    private static int applyCallback(MemorySegment callback, int value) {
        try {
            return (int)Linker.nativeLinker().downcallHandle(FunctionDescriptor.of(JAVA_INT, JAVA_INT)).invokeExact(callback, value);
        } catch (Throwable t) {
            throw new AssertionError(t);
        }
    }

    private static void output(int value, MemorySegment output) {
        output.reinterpret(4L).set(JAVA_INT, 0L, value);
    }

    private static int text(int capacity, MemorySegment output) {
        output.reinterpret(capacity).setString(0L, "hello");
        return 5;
    }

    private static void textWide(long marker, long capacity, double value, MemorySegment output, MemorySegment length) {
        var text = marker + "/" + value;
        output.reinterpret(capacity).setString(0L, text);
        length.reinterpret(Long.BYTES).set(JAVA_LONG, 0L, text.length());
    }

    private static MemorySegment stub(Arena arena, String name, FunctionDescriptor descriptor) throws ReflectiveOperationException {
        return Linker.nativeLinker().upcallStub(lookup().findStatic(BindingFactoryTest.class, name, descriptor.toMethodType()), descriptor, arena);
    }

    public void testStructsCallbacksAndReturnBuffers() throws ReflectiveOperationException {
        var factory = ffmGenerateFactory(Transformed.class);
        try (var arena = Arena.ofConfined()) {
            var symbols = Map.of(
                "copy", Linker.nativeLinker().upcallStub(identity(MemorySegment.class), FunctionDescriptor.of(Point.$.layout(), Point.$.layout()), arena),
                "apply", stub(arena, "applyCallback", FunctionDescriptor.of(JAVA_INT, ADDRESS, JAVA_INT)),
                "output", stub(arena, "output", FunctionDescriptor.ofVoid(JAVA_INT, ADDRESS)),
                "text", stub(arena, "text", FunctionDescriptor.of(JAVA_INT, JAVA_INT, ADDRESS)),
                "textWide", stub(arena, "textWide", FunctionDescriptor.ofVoid(JAVA_LONG, JAVA_LONG, JAVA_DOUBLE, ADDRESS, ADDRESS))
            );
            var first = factory.create(name -> Optional.ofNullable(symbols.get(name)));
            var second = factory.create(name -> Optional.ofNullable(symbols.get(name)));
            var state = arena.allocate(Linker.Option.captureStateLayout());
            for (var binding : List.of(first, second)) {
                var input = Point.$.allocate(arena).value(123L);
                var copy = binding.copy(arena, input);
                assertEquals(copy.value(), 123L);
                copy.value(456L);
                assertEquals(input.value(), 123L);
                assertEquals(binding.copyCaptured(arena, state, input).value(), 123L);
                assertEquals(binding.apply(arena, value -> value + 5, 10), 15);
                assertEquals(binding.output(42), 42);
                assertEquals(binding.text(16), "hello");
                assertEquals(binding.textWide(123L, 32L, 4.5), "123/4.5");
            }
            var explicitFactory = ffmGenerateFactory(ExplicitTransformed.class);
            for (var binding : List.of(
                ffmGenerate(ExplicitTransformed.class),
                explicitFactory.create(_ -> { throw new AssertionError("Explicit target must not be resolved"); })
            )) {
                var input = Point.$.allocate(arena).value(123L);
                assertEquals(binding.copy(symbols.get("copy"), arena, input).value(), 123L);
                assertEquals(binding.copyCaptured(symbols.get("copy"), arena, state, input).value(), 123L);
                assertEquals(binding.apply(symbols.get("apply"), arena, value -> value + 5, 10), 15);
                assertEquals(binding.output(symbols.get("output"), 42), 42);
                assertEquals(binding.text(symbols.get("text"), 16), "hello");
                assertEquals(binding.textWide(symbols.get("textWide"), 123L, 32L, 4.5), "123/4.5");
            }
        }
    }

    public interface LeadingOutput {
        @FFMReturn(0) int invoke(int value);
    }

    @FFMFunctionAddress
    public interface ExplicitLeadingOutput {
        @FFMReturn(0) int invoke(MemorySegment address, int value);
    }

    private static void leadingOutput(MemorySegment output, int value) {
        output.reinterpret(JAVA_INT.byteSize()).set(JAVA_INT, 0L, value + 1);
    }

    public void testTargetPrecedesInjectedOutput() throws ReflectiveOperationException {
        try (var arena = Arena.ofConfined()) {
            var address = stub(arena, "leadingOutput", FunctionDescriptor.ofVoid(ADDRESS, JAVA_INT));
            SymbolLookup symbols = _ -> Optional.of(address);
            var config = ffmConfigBuilder(lookup()).withSymbolLookup(symbols).build();
            assertEquals(ffmGenerate(LeadingOutput.class, config).invoke(41), 42);
            assertEquals(ffmGenerateFactory(LeadingOutput.class).create(symbols).invoke(41), 42);
            assertEquals(ffmGenerate(ExplicitLeadingOutput.class).invoke(address, 41), 42);
            assertEquals(ffmGenerateFactory(ExplicitLeadingOutput.class).create(symbols).invoke(address, 41), 42);
        }
    }

    public interface Capture {
        int abs(@FFMCaptureCallState("errno") MemorySegment state, int value);
        @FFMCLong long strtol(@FFMCaptureCallState("errno") MemorySegment state, String text, @Nullable MemorySegment end, int base);
    }

    public void testCaptureStateAndStrings() {
        var factory = ffmGenerateFactory(Capture.class);
        try (var arena = Arena.ofConfined()) {
            var state = arena.allocate(Linker.Option.captureStateLayout());
            var first = factory.create(Linker.nativeLinker().defaultLookup());
            var second = factory.create(Linker.nativeLinker().defaultLookup());
            assertEquals(first.abs(state, -123), 123);
            assertEquals(second.abs(state, -456), 456);
            assertEquals(first.strtol(state, "12345", null, 10), 12345L);
            assertEquals(second.strtol(state, "-54321", null, 10), -54321L);
        }
    }

    public void testConcurrentInstantiation() throws Exception {
        var factory = ffmGenerateFactory(Mixed.class);
        try (var arena = Arena.ofShared(); var executor = Executors.newFixedThreadPool(4)) {
            var first = constant(arena, 11, JAVA_INT);
            var second = constant(arena, 22, JAVA_INT);
            var tasks = new ArrayList<Callable<Class<?>>>();
            for (var i = 0; i < 32; i++) {
                var even = i % 2 == 0;
                tasks.add(() -> {
                    var binding = factory.create(_ -> Optional.of(even ? first : second));
                    assertEquals(binding.resolved(0), even ? 11 : 22);
                    return binding.getClass();
                });
            }
            Class<?> implementation = null;
            for (var result : executor.invokeAll(tasks)) {
                if (implementation == null) {
                    implementation = result.get();
                } else {
                    assertSame(result.get(), implementation);
                }
            }
        }
    }

    public void testDefaultGenerationRemainsLazy() {
        var resolutions = new AtomicInteger();
        try (var arena = Arena.ofConfined()) {
            var address = constant(arena, 23, JAVA_INT);
            var binding = ffmGenerate(Mixed.class, ffmConfigBuilder(lookup()).withSymbolLookup(_ -> {
                resolutions.incrementAndGet();
                return Optional.of(address);
            }).build());
            assertEquals(resolutions.get(), 0);
            assertEquals(binding.resolved(1), 23);
            assertEquals(binding.resolved(2), 23);
            assertEquals(resolutions.get(), 1);
        }
    }

    public interface Initialized {
        FFMConfig CONFIG = getConfig(Initialized.class);
        int abs(int value);
        default FFMConfig configuration() { return CONFIG; }
    }

    public void testSeparateLookupAndDefaultInterfaceInitialization() {
        var factory = ffmGenerateFactory(Initialized.class, SharedBindings.CONFIG, lookup());
        var binding = factory.create(Linker.nativeLinker().defaultLookup());
        assertSame(binding.configuration(), SharedBindings.CONFIG);
        assertEquals(binding.abs(-123), 123);
        assertEquals(binding.getClass().getPackageName(), getClass().getPackageName());
    }
}
