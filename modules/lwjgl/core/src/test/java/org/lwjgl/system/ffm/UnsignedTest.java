/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system.ffm;

import org.jspecify.annotations.*;
import org.lwjgl.system.*;
import org.testng.annotations.*;

import java.lang.foreign.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.Optional;

import static java.lang.foreign.MemoryLayout.*;
import static java.lang.foreign.ValueLayout.*;
import static java.lang.invoke.MethodHandles.*;
import static java.lang.invoke.MethodType.*;
import static org.lwjgl.system.Platform.Architecture.*;
import static org.lwjgl.system.ffm.FFM.*;
import static org.testng.Assert.*;

@NullMarked
@Test
public class UnsignedTest {

    public void testCarriers() {
        for (var platform : Platform.values()) {
            for (var arch : Platform.Architecture.values()) {
                var abi = UnsignedABI.of(platform, arch, null, false);

                var ppc     = platform == Platform.LINUX && arch == PPC64LE;
                var results = ppc || platform == Platform.LINUX && arch == RISCV64 || platform == Platform.MACOSX && arch == ARM64;
                var args    = results || (platform == Platform.MACOSX || platform == Platform.FREEBSD) && arch == X64;

                assertSame(abi.promote(JAVA_BYTE, false), args ? JAVA_INT : JAVA_BYTE);
                assertSame(abi.promote(JAVA_SHORT, false), args ? JAVA_CHAR : JAVA_SHORT);
                assertSame(abi.promote(JAVA_BYTE, true), results ? JAVA_INT : JAVA_BYTE);
                assertSame(abi.promote(JAVA_SHORT, true), results ? JAVA_CHAR : JAVA_SHORT);

                for (var result : new boolean[] {false, true}) {
                    assertSame(abi.promote(JAVA_INT, result), ppc ? JAVA_LONG : JAVA_INT);
                    assertSame(abi.promote(JAVA_LONG, result), JAVA_LONG);
                }
            }
        }
    }

    public void testClangCompatibility() {
        for (var platform : Platform.values()) {
            for (var arch : Platform.Architecture.values()) {
                var defaults     = UnsignedABI.of(platform, arch, null, false);
                var configurable = arch == X64 && (platform == Platform.LINUX || platform == Platform.FREEBSD);

                assertSame(UnsignedABI.of(platform, arch, true, false), configurable ? UnsignedABI.X64_EXTEND : defaults);
                assertSame(UnsignedABI.of(platform, arch, false, false), configurable ? UnsignedABI.NONE : defaults);

                assertSame(UnsignedABI.of(platform, arch, null, true), configurable && platform == Platform.LINUX ? UnsignedABI.X64_SYSV : UnsignedABI.NONE);
                assertSame(UnsignedABI.of(platform, arch, true, true), UnsignedABI.NONE);
                assertSame(UnsignedABI.of(platform, arch, false, true), configurable ? UnsignedABI.X64_SYSV : UnsignedABI.NONE);
            }
        }

        if (UnsignedABI.CANONICAL) {
            var layouts = Linker.nativeLinker().canonicalLayouts();
            var args    = List.of(layouts.get("uint8_t"), layouts.get("uint16_t"), layouts.get("uint32_t"), layouts.get("uint64_t"));
            for (var i = 0; i < args.size(); i++) {
                var layout = (ValueLayout)args.get(i);
                assertSame(UnsignedABI.NONE.argumentLayout(args, i), layout);
                assertSame(UnsignedABI.X64_SYSV.argumentLayout(args, i), i == 0 ? JAVA_BYTE : i == 1 ? JAVA_SHORT : layout);
                assertSame(UnsignedABI.X64_SYSV.promote(layout, true), layout);
            }
        } else if (Platform.getArchitecture() == X64) {
            var compat = switch (Platform.get()) {
                case LINUX -> Configuration.FFM_CLANG_SMALLINT_ABI_COMPAT.get(false);
                case FREEBSD -> Configuration.FFM_CLANG_SMALLINT_ABI_COMPAT.get(true);
                case MACOSX -> true;
                case WINDOWS -> false;
            };
            assertSame(UnsignedABI.CURRENT, compat ? UnsignedABI.X64_EXTEND : UnsignedABI.NONE);
        }
    }

    @FunctionalInterface
    public interface Integers {
        @FFMUnsigned @FFMCLong long apply(
            @FFMUnsigned byte b, @FFMUnsigned short s, @FFMUnsigned int i, @FFMUnsigned long l,
            @FFMUnsigned @FFMCLong long cl, @FFMCChar byte c, byte signed
        );
    }

    public void testIntegerDescriptors() {
        var layouts   = Linker.nativeLinker().canonicalLayouts();
        var canonical = 28 <= Platform.getJavaVersion();
        assertEquals(UnsignedABI.CANONICAL, canonical);

        var method = Integers.class.getDeclaredMethods()[0];
        var down   = new BCCallDown(ffmConfigBuilder(lookup()).build(), method, lookup(), true).descriptor;
        var up     = ffmUpcall(Integers.class, lookup()).descriptor();

        if (canonical) {
            var args = new MemoryLayout[] {
                layouts.get("uint8_t"), layouts.get("uint16_t"), layouts.get("uint32_t"), layouts.get("uint64_t"),
                layouts.get("unsigned long"), layouts.get("char"), JAVA_BYTE
            };
            assertEquals(up, FunctionDescriptor.of(layouts.get("unsigned long"), args));

            var sysv = Platform.getArchitecture() == X64 && switch (Platform.get()) {
                case LINUX -> !Configuration.FFM_CLANG_SMALLINT_ABI_COMPAT.get(false);
                case FREEBSD -> !Configuration.FFM_CLANG_SMALLINT_ABI_COMPAT.get(true);
                default -> false;
            };
            if (sysv) {
                args[0] = JAVA_BYTE;
                args[1] = JAVA_SHORT;
            }
            assertEquals(down, FunctionDescriptor.of(layouts.get("unsigned long"), args));
        } else {
            var clong = layouts.get("long");
            var abi   = UnsignedABI.CURRENT;
            assertEquals(up, FunctionDescriptor.of(clong, JAVA_BYTE, JAVA_SHORT, JAVA_INT, JAVA_LONG, clong, JAVA_BYTE, JAVA_BYTE));
            assertEquals(down, FunctionDescriptor.of(
                clong, abi.promote(JAVA_BYTE, false), abi.promote(JAVA_SHORT, false), abi.promote(JAVA_INT, false), JAVA_LONG,
                clong, cchar.signed() ? JAVA_BYTE : abi.promote(JAVA_BYTE, false), JAVA_BYTE
            ));
        }
    }

    public void testAppleRegisters() {
        var abi = UnsignedABI.APPLE_ARM64;

        var pair     = structLayout(JAVA_LONG, JAVA_LONG);
        var indirect = structLayout(JAVA_LONG, JAVA_LONG, JAVA_LONG);
        var hfa      = structLayout(sequenceLayout(2, JAVA_DOUBLE), structLayout(JAVA_DOUBLE, JAVA_DOUBLE));

        // The third HFA spills to the stack, leaving the independent integer register count unchanged.
        var args = List.<MemoryLayout>of(hfa, hfa, hfa, pair, indirect, ADDRESS, JAVA_LONG, JAVA_LONG, JAVA_DOUBLE, JAVA_INT, JAVA_BYTE, JAVA_BYTE);
        assertSame(abi.argumentLayout(args, 10), JAVA_INT);
        assertSame(abi.argumentLayout(args, 11), JAVA_BYTE);

        var spill = List.<MemoryLayout>of(pair, pair, pair, JAVA_LONG, pair, JAVA_BYTE);
        assertSame(abi.argumentLayout(spill, 5), JAVA_BYTE);

        var mixed = structLayout(JAVA_INT, JAVA_FLOAT);
        assertSame(abi.argumentLayout(List.of(pair, pair, pair, JAVA_LONG, mixed, JAVA_BYTE), 5), JAVA_BYTE);

        var flexible = structLayout(JAVA_FLOAT, sequenceLayout(0, JAVA_INT));
        assertSame(abi.argumentLayout(List.of(pair, pair, pair, JAVA_LONG, flexible, JAVA_BYTE), 5), JAVA_INT);
    }

    public interface Variadic {
        @FFMReturn(0) long valid(@FFMUnsigned byte fixed, @FFMFirstVariadicArg int value);
        @FFMReturn(0) long invalid(int fixed, @FFMFirstVariadicArg @FFMUnsigned byte value);
    }

    public void testVariadicBoundary() throws ReflectiveOperationException {
        // An injected pointer moves the first variadic argument to native index 2.
        var config = ffmConfigBuilder(lookup()).build();

        var valid   = Variadic.class.getMethod("valid", byte.class, int.class);
        var invalid = Variadic.class.getMethod("invalid", int.class, byte.class);

        new BCCallDown(config, valid, lookup(), false);

        assertThrows(IllegalStateException.class, () -> new BCCallDown(config, invalid, lookup(), false));
    }

    @FFMFunctionAddress
    public interface Calls {
        long u8(MemorySegment address, @FFMUnsigned byte x);
        long u16(MemorySegment address, @FFMUnsigned short x);
        long u32(MemorySegment address, @FFMUnsigned int x);
        long plain(MemorySegment address, @FFMCChar byte x);
        long signed(MemorySegment address, short x);

        @FFMCLong @FFMUnsigned long ulong(MemorySegment address);
        @FFMCLong long clong(MemorySegment address);
        @FFMReturn(0) @FFMCLong @FFMUnsigned long output(MemorySegment address, SegmentAllocator allocator);
        @FFMReturn(1) MemorySegment fill(MemorySegment address, SegmentAllocator allocator, @FFMReturn.Size @FFMUnsigned byte n);
        @FFMReturn(1) @FFMReturn.SizeOut(2) MemorySegment fill16(MemorySegment address, SegmentAllocator allocator, @FFMReturn.Size @FFMUnsigned short n);
        @FFMReturn(1) MemorySegment fillLong(MemorySegment address, SegmentAllocator allocator, @FFMReturn.Size @FFMCLong @FFMUnsigned long n);
        @FFMReturn(1) @FFMCharset(FFMCharset.Type.UTF16) String wide(MemorySegment address, SegmentAllocator allocator, @FFMReturn.Size @FFMUnsigned int n);
    }

    private static MemorySegment stub(Arena arena, MethodHandle handle, FunctionDescriptor descriptor) {
        return Linker.nativeLinker().upcallStub(handle, descriptor, arena);
    }

    private static MemorySegment echo(Arena arena, ValueLayout arg) throws ReflectiveOperationException {
        var layout = UnsignedABI.CURRENT.promote(arg, false);

        var type = methodType(long.class, layout.carrier());

        var target = layout == JAVA_BYTE ? lookup().findStatic(Byte.class, "toUnsignedLong", type)
            : layout == JAVA_SHORT ? lookup().findStatic(Short.class, "toUnsignedLong", type)
                : layout == JAVA_INT && arg == JAVA_INT ? lookup().findStatic(Integer.class, "toUnsignedLong", type)
                    : identity(long.class).asType(type);

        return stub(arena, target, FunctionDescriptor.of(JAVA_LONG, layout));
    }

    public void testArguments() throws ReflectiveOperationException {
        try (var arena = Arena.ofConfined()) {
            var calls = ffmGenerate(Calls.class, lookup());

            var b = echo(arena, JAVA_BYTE);
            var s = echo(arena, JAVA_SHORT);
            var i = echo(arena, JAVA_INT);

            for (var v : new int[] {0, 127, 128, 255, 32767, 32768, 65535, Integer.MIN_VALUE, -1}) {
                assertEquals(calls.u8(b, (byte)v), v & 255L);
                assertEquals(calls.u16(s, (short)v), v & 65535L);
                assertEquals(calls.u32(i, v), Integer.toUnsignedLong(v));
            }

            var signed = stub(arena, identity(long.class).asType(methodType(long.class, short.class)), FunctionDescriptor.of(JAVA_LONG, JAVA_SHORT));
            assertEquals(calls.signed(signed, (short)-1), -1L);

            var signedByte = stub(arena, identity(long.class).asType(methodType(long.class, byte.class)), FunctionDescriptor.of(JAVA_LONG, JAVA_BYTE));
            assertEquals(calls.plain(cchar.signed() ? signedByte : b, (byte)-1), cchar.signed() ? -1L : 255L);
        }
    }

    @FFMFunctionAddress
    public interface Traced {
        long u16(MemorySegment address, @FFMUnsigned short value);

        @FFMReturn(2)
        long boundary(MemorySegment address, SegmentAllocator allocator, @FFMCaptureCallState("errno") MemorySegment state,
            @FFMNullable MemorySegment first, @FFMNullable MemorySegment second,
            int a, int b, int c, int d, float depth, @FFMUnsigned byte last, @FFMUnsigned byte x, @FFMUnsigned byte y);
    }

    public void testInjectedArguments() {
        // The two pointers, injected output pointer and four ints leave x7 for last. The float uses a separate register.
        var register = UnsignedABI.CURRENT.promote(JAVA_BYTE, false);
        var stack    = UnsignedABI.CURRENT == UnsignedABI.APPLE_ARM64 ? JAVA_BYTE : register;

        var descriptor = FunctionDescriptor.ofVoid(ADDRESS, ADDRESS, ADDRESS, JAVA_INT, JAVA_INT, JAVA_INT, JAVA_INT, JAVA_FLOAT, register, stack, stack);

        var args = new ArrayList<Integer>();

        var config = ffmConfigBuilder(lookup()).withTracing((_, _, values) -> {
            for (var i = values.length - 3; i < values.length; i++) {
                args.add(((Number)values[i]).intValue());
            }
        }).build();

        try (var arena = Arena.ofConfined()) {
            var address = stub(arena, empty(descriptor.toMethodType()), descriptor);
            var state   = arena.allocate(Linker.Option.captureStateLayout());

            ffmGenerate(Traced.class, config).boundary(address, arena, state, MemorySegment.NULL, MemorySegment.NULL,
                1, 2, 3, 4, 0.5f, (byte)128, (byte)129, (byte)130);

            assertEquals(args, List.of(register == JAVA_INT ? 128 : -128, stack == JAVA_INT ? 129 : -127, stack == JAVA_INT ? 130 : -126));
        }
    }

    public void testTracing() throws ReflectiveOperationException {
        var args = new ArrayList<>();

        var config = ffmConfigBuilder(lookup()).withTracing((_, _, values) -> args.add(values[1])).build();

        try (var arena = Arena.ofConfined()) {
            var calls = ffmGenerate(Traced.class, config);
            assertEquals(calls.u16(echo(arena, JAVA_SHORT), (short)-1), 65535L);
            assertEquals(args, UnsignedABI.CURRENT.promote(JAVA_SHORT, false) == JAVA_SHORT
                ? List.of((short)-1)
                : List.of(65535));
        }
    }

    @FunctionalInterface
    public interface U8 {
        @FFMUnsigned byte apply();
    }
    @FunctionalInterface
    public interface U16 {
        @FFMUnsigned short apply();
    }
    @FunctionalInterface
    public interface U32 {
        @FFMUnsigned int apply();
    }
    @FunctionalInterface
    public interface ULong {
        long apply(@FFMCLong @FFMUnsigned long value);
    }

    public void testCallbackReturns() throws Throwable {
        var b = ffmUpcall(U8.class, lookup());
        var s = ffmUpcall(U16.class, lookup());
        var i = ffmUpcall(U32.class, lookup());

        U8  u8  = () -> (byte)-1;
        U16 u16 = () -> (short)-1;
        U32 u32 = () -> -1;

        if (UnsignedABI.CURRENT.promote(JAVA_BYTE, true) == JAVA_INT) {
            assertEquals((int)b.handle().invokeExact(u8), 255);
            assertEquals((char)s.handle().invokeExact(u16), (char)65535);
        } else {
            assertEquals((byte)b.handle().invokeExact(u8), (byte)-1);
            assertEquals((short)s.handle().invokeExact(u16), (short)-1);
        }

        if (UnsignedABI.CURRENT == UnsignedABI.PPC64LE) {
            assertEquals((long)i.handle().invokeExact(u32), 0xFFFF_FFFFL);
        } else {
            assertEquals((int)i.handle().invokeExact(u32), -1);
        }
    }

    public interface Constants {
        @FFMConstant @FFMCLong @FFMUnsigned long ulong();
    }

    private static void output(MemorySegment out) {
        unsigned_long.set(out.reinterpret(unsigned_long.layout().byteSize()), 0L, 0xFFFF_FFFFL);
    }

    public void testCLong() throws Throwable {
        try (var arena = Arena.ofConfined()) {
            var layout  = unsigned_long.layout();
            var storage = arena.allocate(layout);
            output(storage);
            assertEquals(MemoryUtil.memGetCULong(storage.address()), 0xFFFF_FFFFL);

            var config = ffmConfigBuilder(lookup()).withSymbolLookup(_ -> Optional.of(storage)).build();
            assertEquals(ffmGenerate(Constants.class, config).ulong(), 0xFFFF_FFFFL);

            var calls = ffmGenerate(Calls.class, lookup());

            var handle  = layout.byteSize() == 4 ? constant(int.class, -1) : constant(long.class, 0xFFFF_FFFFL);
            var address = stub(arena, handle, FunctionDescriptor.of(layout));
            assertEquals(calls.ulong(address), 0xFFFF_FFFFL);
            assertEquals(calls.clong(address), layout.byteSize() == 4 ? -1L : 0xFFFF_FFFFL);

            var out = lookup().findStatic(UnsignedTest.class, "output", methodType(void.class, MemorySegment.class));
            assertEquals(calls.output(stub(arena, out, FunctionDescriptor.ofVoid(ADDRESS)), arena), 0xFFFF_FFFFL);

            var cb = ffmUpcall(ULong.class, lookup()).handle().bindTo((ULong)x -> x);
            assertEquals(filterReturnValue(handle, cb).invokeWithArguments(), 0xFFFF_FFFFL);
        }
    }

    private static void length(MemorySegment ignoredBuffer, MemorySegment out) {
        out.reinterpret(2).set(JAVA_SHORT, 0, (short)0x8000);
    }

    public void testLengths() throws ReflectiveOperationException {
        try (var arena = Arena.ofConfined()) {
            var calls = ffmGenerate(Calls.class, lookup());

            var b = UnsignedABI.CURRENT.promote(JAVA_BYTE, false);
            var s = UnsignedABI.CURRENT.promote(JAVA_SHORT, false);

            var fill = dropArguments(constant(byte.class, (byte)0x80), 0, b.carrier(), MemorySegment.class);

            var address = stub(arena, fill, FunctionDescriptor.of(JAVA_BYTE, b, ADDRESS));

            assertEquals(calls.fill(address, arena, (byte)0x80).byteSize(), 128L);
            assertThrows(IndexOutOfBoundsException.class, () -> calls.fill(address, arena, (byte)127));

            var length = lookup().findStatic(UnsignedTest.class, "length", methodType(void.class, MemorySegment.class, MemorySegment.class));
            var fill16 = dropArguments(length, 0, s.carrier());

            var out = stub(arena, fill16, FunctionDescriptor.ofVoid(s, ADDRESS, ADDRESS));

            assertEquals(calls.fill16(out, arena, (short)0x8000).byteSize(), 32768L);

            var layout   = unsigned_long.layout();
            var fillLong = dropArguments(identity(layout.carrier()), 1, MemorySegment.class);
            var clong    = stub(arena, fillLong, FunctionDescriptor.of(layout, layout, ADDRESS));
            assertEquals(calls.fillLong(clong, arena, 3L).byteSize(), 3L);

            // Stop at allocation so the test never reserves a multi-gigabyte buffer.
            SegmentAllocator check = (bytes, _) -> {
                assertEquals(bytes, 0x1_FFFF_FFFEL);
                throw new UnsupportedOperationException();
            };
            assertThrows(UnsupportedOperationException.class, () -> calls.wide(MemorySegment.NULL, check, -1));
        }
    }

}
