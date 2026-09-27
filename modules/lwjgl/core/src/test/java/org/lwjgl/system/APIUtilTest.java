/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import org.testng.annotations.*;

import java.lang.foreign.*;
import java.lang.invoke.*;

import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;
import static org.testng.Assert.*;

@Test
public class APIUtilTest {

    public void testCheckFunctions() {
        var zero = MemorySegment.ofAddress(0L);
        var resolved = MemorySegment.ofAddress(1L);
        assertFalse(Checks.checkFunctions(resolved, zero));
        assertTrue(Checks.checkFunctions(resolved));

        var caps = new MemorySegment[]{null, zero, resolved};
        assertFalse(Checks.checkFunctions(_ -> NULL, caps, new int[]{0}, "missing"));
        assertTrue(Checks.checkFunctions(_ -> 2L, caps, new int[]{0, 1, 2, -1}, "a", "b", "c", "d"));
        assertEquals(caps[0].address(), 2L);
        assertEquals(caps[1].address(), 2L);
        assertSame(caps[2], resolved);
    }

    interface CallStateBinding {
        @FFMCLong long strtol(@FFMCaptureCallState("errno") MemorySegment state, @FFMPointer long string, @FFMNullable @FFMPointer long end, int base);
    }

    public void testCapturedErrno() {
        var binding = ffmGenerate(CallStateBinding.class, ffmConfigBuilder(MethodHandles.lookup())
            .withSymbolLookup(Linker.nativeLinker().defaultLookup())
            .build());

        try (var stack = stackPush()) {
            var state = MemorySegment
                .ofAddress(stack.nmalloc(CAPTURE_STATE_LAYOUT_ALIGNMENT, CAPTURE_STATE_LAYOUT_SIZE))
                .reinterpret(CAPTURE_STATE_LAYOUT_SIZE);

            state.fill((byte)0);

            // Overflow a native long on every supported platform to set errno to ERANGE.
            var string = stack.ASCII("99999999999999999999999999999999999999");
            binding.strtol(state, memAddress(string), NULL, 10);

            assertNotEquals(state.get(ValueLayout.JAVA_INT, CAPTURE_STATE_OFFSET_errno), 0);
        }
    }

    public void testParse() {
        test("1.2", 1, 2, null, null);
        test("1.2.12345", 1, 2, "12345", null);
        test("1.2.12345 LWJGL-123", 1, 2, "12345", "LWJGL-123");
        test("The API 1.2.12345 LWJGL-123", 1, 2, "12345", "LWJGL-123");
        test("The API 1.2.12345 LWJGL-123\n", 1, 2, "12345", "LWJGL-123");
        test("The API 1.2.12345 LWJGL-123 \n", 1, 2, "12345", "LWJGL-123");
        test("The API 1.2.12345 LWJGL-123\n ", 1, 2, "12345", "LWJGL-123");
        test("The API 1.2.12345 LWJGL-123\n1.2.3.4.5", 1, 2, "12345", "LWJGL-123\n1.2.3.4.5");
        test("The API 1.2.12345 LWJGL-123\n1.2.3.4.5\n", 1, 2, "12345", "LWJGL-123\n1.2.3.4.5");
        test("The API 1.2.12345 LWJGL-123\n1.2.3.4.5\n ", 1, 2, "12345", "LWJGL-123\n1.2.3.4.5");
        test("The API 1.2.12345 LWJGL-123\n1.2.3.4.5 \n", 1, 2, "12345", "LWJGL-123\n1.2.3.4.5");

        expectThrows(IllegalArgumentException.class, () ->
            test("The\nAPI 1.2.12345 LWJGL-123", 1, 2, "12345", "LWJGL-123"));
        expectThrows(IllegalArgumentException.class, () ->
            test("The #1 API 1.2.12345 LWJGL-123", 1, 2, "12345", "LWJGL-123"));
    }

    private static void test(String versionString, int major, int minor, @Nullable String revision, @Nullable String implementation) {
        var version = apiParseVersion(versionString);

        assertEquals(version.major(), major);
        assertEquals(version.minor(), minor);
        assertEquals(version.revision(), revision);
        assertEquals(version.implementation(), implementation);
    }
}
