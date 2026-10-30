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
import static java.lang.invoke.MethodHandles.*;
import static java.lang.invoke.MethodType.*;
import static org.lwjgl.system.ffm.FFM.*;
import static org.testng.Assert.*;

@NullMarked
@Test
public class AddressTest {

    @FFMPrefix("test_")
    public interface Functions {
        // Bound directly to the target
        @FFMAddress int increment(int value);
        // Wrapped to check the pointer, the target is passed as class data
        @FFMAddress int checked(@FFMPointer long pointer);
    }

    /** Returns symbols that hold the addresses of the functions, like variables initialized with function pointers. */
    private static Map<String, MemorySegment> pointers(Arena arena) throws ReflectiveOperationException {
        var increment = Linker.nativeLinker().upcallStub(
            insertArguments(lookup().findStatic(Math.class, "addExact", methodType(int.class, int.class, int.class)), 0, 1),
            FunctionDescriptor.of(JAVA_INT, JAVA_INT),
            arena
        );
        var checked = Linker.nativeLinker().upcallStub(
            dropArguments(constant(int.class, 7), 0, long.class),
            FunctionDescriptor.of(JAVA_INT, JAVA_LONG),
            arena
        );
        return Map.of(
            "test_increment", arena.allocateFrom(ADDRESS, increment),
            "test_checked", arena.allocateFrom(ADDRESS, checked)
        );
    }

    private static SymbolLookup counting(Map<String, MemorySegment> symbols, Map<String, Integer> resolutions) {
        return name -> {
            resolutions.merge(name, 1, Integer::sum);
            return Optional.ofNullable(symbols.get(name));
        };
    }

    private static void assertCalls(Functions functions) {
        assertEquals(functions.increment(41), 42);
        assertEquals(functions.checked(1L), 7);
        assertThrows(IllegalArgumentException.class, () -> functions.checked(0L));
    }

    public void testFunctionPointers() throws ReflectiveOperationException {
        try (var arena = Arena.ofConfined()) {
            var resolutions = new HashMap<String, Integer>();
            var config = ffmConfigBuilder(lookup()).withChecks(true).withSymbolLookup(counting(pointers(arena), resolutions)).build();
            var functions = ffmGenerate(Functions.class, config);
            assertCalls(functions);
            assertCalls(functions);
            assertEquals(resolutions, Map.of("test_increment", 1, "test_checked", 1));
        }
    }

    public void testFactory() throws ReflectiveOperationException {
        var factory = ffmGenerateFactory(Functions.class, ffmConfigBuilder(lookup()).withChecks(true).build());
        try (var arena = Arena.ofConfined()) {
            var resolutions = new HashMap<String, Integer>();
            var functions = factory.create(counting(pointers(arena), resolutions));
            assertEquals(resolutions, Map.of("test_increment", 1, "test_checked", 1));
            assertCalls(functions);

            // Symbols resolved to NULL, and NULL function pointers, fail in the FFM downcall.
            var unavailable = factory.create(name -> Optional.of(name.equals("test_increment") ? MemorySegment.NULL : arena.allocateFrom(ADDRESS, MemorySegment.NULL)));
            assertThrows(IllegalArgumentException.class, () -> unavailable.increment(1));
            assertThrows(IllegalArgumentException.class, () -> unavailable.checked(1L));
        }
    }

    public interface Explicit {
        @FFMAddress @FFMFunctionAddress int invoke(MemorySegment address);
    }

    public void testExplicitAddress() {
        var explicit = ffmGenerate(Explicit.class, lookup());
        var error = expectThrows(BootstrapMethodError.class, () -> explicit.invoke(MemorySegment.NULL));
        assertTrue(error.getCause() instanceof IllegalStateException, String.valueOf(error.getCause()));
    }
}
