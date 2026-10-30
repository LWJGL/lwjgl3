/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system.ffm;

import org.jspecify.annotations.*;
import org.testng.annotations.Test;

import java.lang.foreign.*;
import java.util.*;

import static java.lang.foreign.ValueLayout.*;
import static java.nio.charset.StandardCharsets.*;
import static java.lang.invoke.MethodHandles.*;
import static org.lwjgl.system.ffm.FFM.*;
import static org.testng.Assert.*;

@NullMarked
@Test
public class ConstantTest {

    private static final FFMConfig CONFIG = ffmConfigBuilder(lookup()).build();

    static {
        // Struct and upcall binders of nested types
        ffmConfig(ConstantTest.class, CONFIG);
    }

    @FFMPrefix("test_")
    public interface Constants {
        @FFMConstant boolean bool();
        @FFMConstant @FFMBooleanInt boolean boolInt();
        @FFMConstant byte i8();
        @FFMConstant short i16();
        @FFMConstant int i32();
        @FFMConstant long i64();
        @FFMConstant @FFMCLong long clong();
        @FFMConstant float f32();
        @FFMConstant double f64();
        @FFMConstant @FFMPointer long pointer();
        @FFMConstant MemorySegment address();
        @FFMConstant @FFMName("renamed") int named();
    }

    private static void assertValues(Constants constants) {
        assertTrue(constants.bool());
        assertTrue(constants.boolInt());
        assertEquals(constants.i8(), (byte)-8);
        assertEquals(constants.i16(), (short)-16);
        assertEquals(constants.i32(), -32);
        assertEquals(constants.i64(), Long.MIN_VALUE + 64);
        assertEquals(constants.clong(), -3L);
        assertEquals(constants.f32(), 1.5f);
        assertEquals(constants.f64(), -2.25);
        assertEquals(constants.pointer(), 0x1234_5678_9ABCL);
        assertEquals(constants.address().address(), 0xCAFE_F00DL);
        assertEquals(constants.named(), 42);
    }

    public void testValuesAreReadOnce() {
        try (var arena = Arena.ofConfined()) {
            var bool = arena.allocate(JAVA_BOOLEAN);
            bool.set(JAVA_BOOLEAN, 0, true);
            var symbols = Map.ofEntries(
                Map.entry("test_bool", bool),
                // Any non-zero value is true.
                Map.entry("test_boolInt", arena.allocateFrom(JAVA_INT, 2)),
                Map.entry("test_i8", arena.allocateFrom(JAVA_BYTE, (byte)-8)),
                Map.entry("test_i16", arena.allocateFrom(JAVA_SHORT, (short)-16)),
                Map.entry("test_i32", arena.allocateFrom(JAVA_INT, -32)),
                Map.entry("test_i64", arena.allocateFrom(JAVA_LONG, Long.MIN_VALUE + 64)),
                Map.entry("test_clong", BCCall.CLONG32 ? arena.allocateFrom(JAVA_INT, -3) : arena.allocateFrom(JAVA_LONG, -3L)),
                Map.entry("test_f32", arena.allocateFrom(JAVA_FLOAT, 1.5f)),
                Map.entry("test_f64", arena.allocateFrom(JAVA_DOUBLE, -2.25)),
                Map.entry("test_pointer", arena.allocateFrom(JAVA_LONG, 0x1234_5678_9ABCL)),
                Map.entry("test_address", arena.allocateFrom(ADDRESS, MemorySegment.ofAddress(0xCAFE_F00DL))),
                Map.entry("renamed", arena.allocateFrom(JAVA_INT, 42))
            );

            var resolutions = new HashMap<String, Integer>();
            var constants = ffmGenerate(Constants.class, ffmConfigBuilder(lookup()).withSymbolLookup(name -> {
                resolutions.merge(name, 1, Integer::sum);
                return Optional.ofNullable(symbols.get(name));
            }).build());
            assertEquals(resolutions, Map.of());

            assertValues(constants);
            // Later invocations return the stored values.
            symbols.values().forEach(it -> it.fill((byte)0));
            assertValues(constants);

            var once = new HashMap<String, Integer>();
            symbols.keySet().forEach(it -> once.put(it, 1));
            assertEquals(resolutions, once);
        }
    }

    @FFMPrefix("test_")
    public interface Strings {
        @FFMConstant String latin1();
        @FFMConstant @FFMCharset(FFMCharset.Type.UTF8) String utf8();
        @FFMConstant @Nullable String none();
    }

    public void testStrings() {
        try (var arena = Arena.ofConfined()) {
            var symbols = Map.of(
                "test_latin1", arena.allocateFrom(ADDRESS, arena.allocateFrom("Café", ISO_8859_1)),
                "test_utf8", arena.allocateFrom(ADDRESS, arena.allocateFrom("été ☃", UTF_8)),
                "test_none", arena.allocateFrom(ADDRESS, MemorySegment.NULL)
            );
            var strings = ffmGenerate(Strings.class, ffmConfigBuilder(lookup()).withSymbolLookup(name -> Optional.ofNullable(symbols.get(name))).build());
            assertEquals(strings.latin1(), "Café");
            assertEquals(strings.utf8(), "été ☃");
            assertNull(strings.none());
        }
    }

    public interface Pair {
        StructBinder<Pair> $ = ffmStruct(Pair.class).m("a", jint).m("b", jint).build();
        int a();
        Pair a(int a);
        int b();
        Pair b(int b);
    }

    @FFMPrefix("test_")
    public interface Structs {
        @FFMConstant @FFMByValue Pair value();
        @FFMConstant Pair pointer();
        @FFMConstant @Nullable Pair none();
    }

    public void testStructs() {
        try (var arena = Arena.ofConfined()) {
            var value = Pair.$.allocate(arena).a(1).b(2);
            var pointer = Pair.$.allocate(arena).a(3).b(4);
            var symbols = Map.of(
                "test_value", Pair.$.asSegment(value),
                "test_pointer", arena.allocateFrom(ADDRESS, Pair.$.asSegment(pointer)),
                "test_none", arena.allocateFrom(ADDRESS, MemorySegment.NULL)
            );
            var structs = ffmGenerate(Structs.class, ffmConfigBuilder(lookup()).withSymbolLookup(name -> Optional.ofNullable(symbols.get(name))).build());
            assertEquals(structs.value().a(), 1);
            assertEquals(structs.value().b(), 2);
            assertEquals(structs.pointer().a(), 3);
            assertEquals(structs.pointer().b(), 4);
            assertNull(structs.none());
            assertSame(structs.value(), structs.value());
            assertSame(structs.pointer(), structs.pointer());

            // A struct value is a copy, a struct pointer is mapped.
            value.a(10);
            pointer.a(30);
            assertEquals(structs.value().a(), 1);
            assertEquals(structs.pointer().a(), 30);
        }
    }

    @FFMPrefix("test_")
    public interface Indirect {
        @FFMConstant @FFMAddress int value();
        @FFMConstant @FFMAddress String string();
    }

    public void testIndirect() {
        try (var arena = Arena.ofConfined()) {
            var symbols = Map.of(
                "test_value", arena.allocateFrom(ADDRESS, arena.allocateFrom(JAVA_INT, 7)),
                "test_string", arena.allocateFrom(ADDRESS, arena.allocateFrom(ADDRESS, arena.allocateFrom("text", ISO_8859_1)))
            );
            var indirect = ffmGenerate(Indirect.class, ffmConfigBuilder(lookup()).withSymbolLookup(name -> Optional.ofNullable(symbols.get(name))).build());
            assertEquals(indirect.value(), 7);
            assertEquals(indirect.string(), "text");
        }
    }

    @FunctionalInterface
    public interface Callback {
        UpcallBinder<Callback> $ = ffmUpcall(Callback.class);
        int invoke(int value);
    }

    public interface Missing {
        @FFMConstant int missing();
        @FFMConstant int unavailable();
        @FFMConstant @FFMAddress int empty();
        @FFMConstant Callback callback();
    }

    private static void assertBootstrapFails(Runnable constant) {
        var error = expectThrows(BootstrapMethodError.class, constant::run);
        assertTrue(error.getCause() instanceof IllegalStateException, String.valueOf(error.getCause()));
    }

    public void testUnresolvedValues() {
        try (var arena = Arena.ofConfined()) {
            var symbols = Map.of(
                // A lookup may return NULL for unavailable symbols.
                "unavailable", MemorySegment.NULL,
                "empty", arena.allocateFrom(ADDRESS, MemorySegment.NULL),
                "callback", arena.allocateFrom(ADDRESS, MemorySegment.NULL)
            );
            var missing = ffmGenerate(Missing.class, ffmConfigBuilder(lookup()).withSymbolLookup(name -> Optional.ofNullable(symbols.get(name))).build());
            assertBootstrapFails(missing::missing);
            assertBootstrapFails(missing::unavailable);
            assertBootstrapFails(missing::empty);
            assertBootstrapFails(missing::callback);
        }
    }

    public interface WithParameter {
        @FFMConstant int constant(int value);
    }

    public interface WithChar {
        @FFMConstant char constant();
    }

    public void testInvalidDeclarations() {
        var config = ffmConfigBuilder(lookup()).withSymbolLookup(_ -> Optional.empty()).build();
        assertThrows(IllegalStateException.class, () -> ffmGenerate(WithParameter.class, config));
        assertThrows(IllegalStateException.class, () -> ffmGenerate(WithChar.class, config));
        assertThrows(IllegalStateException.class, () -> ffmGenerateFactory(Constants.class, config));
    }
}
