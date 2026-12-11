/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system.ffm;

import org.testng.*;
import org.testng.annotations.*;

import java.lang.foreign.*;
import java.lang.invoke.*;
import java.util.*;

import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;
import static org.testng.Assert.*;

@Test
public class StdioTest {

    private static String MESSAGE = "The answer to life the universe and everything";
    private static int    ANSWER  = 42;

    private static final Stdio $ = ffmGenerate(Stdio.class, MethodHandles.lookup());

    private static final SymbolLookup LIBC = Linker.nativeLinker().defaultLookup();

    @FFMFunctionAddress
    interface Stdio {
        int sscanf(MemorySegment __functionAddress, String buffer, String format, @FFMFirstVariadicArg @FFMPointer long message, @FFMPointer long answer);
        int snprintf(MemorySegment __functionAddress, @FFMPointer long buffer, long bufferSize, String format, @FFMFirstVariadicArg String message, int answer);
    }

    /** Variadic arguments that do not use their promoted C types. */
    @FFMFunctionAddress
    interface StdioUnpromoted {
        int snprintf(MemorySegment __functionAddress, @FFMPointer long buffer, long bufferSize, String format, @FFMFirstVariadicArg float value);

        @FFMFirstVariadicArg(3)
        int snprintfShort(MemorySegment __functionAddress, @FFMPointer long buffer, long bufferSize, String format, short value);
    }

    public void testScanf() {
        var INPUT  = String.format(Locale.US, "%s = %d", MESSAGE, ANSWER);
        var FORMAT = "%[A-Za-z ]%*[= ]%d";

        try (var stack = stackPush()) {
            var message = stack.malloc(64);
            var answer  = stack.mallocInt(1);

            var args = $.sscanf(
                LIBC.findOrThrow("sscanf"),
                INPUT,
                FORMAT,
                memAddress(message),
                memAddress(answer)
            );

            // validate
            assertEquals(args, 2);
            assertEquals(memASCII(message, memLengthNT1(message)).trim(), MESSAGE);
            assertEquals(answer.get(0), ANSWER);
        }
    }

    public void testPrintf() {
        var FORMAT = "%s = %d";

        try (var stack = stackPush()) {
            var buffer = stack.malloc(64);

            var chars = $.snprintf(
                LIBC.findOrThrow("snprintf"),
                memAddress(buffer),
                buffer.remaining(),
                FORMAT,
                MESSAGE,
                ANSWER
            );

            // validate
            var expected = String.format(Locale.US, FORMAT, MESSAGE, ANSWER);

            assertEquals(chars, expected.length());
            assertEquals(memUTF8(buffer, chars), expected);
        }
    }

    public void testVariadicPromotions() {
        var unpromoted = ffmGenerate(StdioUnpromoted.class, MethodHandles.lookup());
        var snprintf   = LIBC.findOrThrow("snprintf");

        try (var stack = stackPush()) {
            var buffer = stack.malloc(64);

            assertPromotedTo("double", () -> unpromoted.snprintf(snprintf, memAddress(buffer), buffer.remaining(), "%f", 0.5f));
            assertPromotedTo("int", () -> unpromoted.snprintfShort(snprintf, memAddress(buffer), buffer.remaining(), "%d", (short)1));
        }
    }

    private static void assertPromotedTo(String promoted, Assert.ThrowingRunnable call) {
        var e = expectThrows(Throwable.class, call);
        while (!(e instanceof IllegalStateException) && e.getCause() != null) {
            e = e.getCause();
        }
        assertTrue(e instanceof IllegalStateException ise && ise.getMessage().endsWith("declare it as " + promoted + "."), String.valueOf(e));
    }
}