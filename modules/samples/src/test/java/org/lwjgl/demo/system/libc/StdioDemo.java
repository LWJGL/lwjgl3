/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.demo.system.libc;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import java.lang.foreign.*;
import java.lang.invoke.*;
import java.nio.charset.*;

import static org.lwjgl.system.ffm.FFM.*;
import static org.testng.Assert.*;

public final class StdioDemo {

    private static final SymbolLookup LIBC = Linker.nativeLinker().defaultLookup();

    static {
        ffmConfig(StdioDemo.class, ffmConfigBuilder(MethodHandles.lookup())
            .withSymbolLookup(LIBC)
            .build());
    }

    interface MyStdio {
        int fscanf(@FFMPointer long stream, String format, @FFMFirstVariadicArg MemorySegment input);

        int sscanf(String buffer, String format, @FFMFirstVariadicArg MemorySegment input, MemorySegment number);

        @FFMFirstVariadicArg(2)
        int fprintf(@FFMPointer long stream, String format);
        int fprintf(@FFMPointer long stream, String format, @FFMFirstVariadicArg int x, int y, double z, String text);

        // Simple version
        int snprintf(MemorySegment buffer, long size, String format, @FFMFirstVariadicArg int x, int y, double z, String text);
        // Tests @FFMFirstVariadicArg implementation with additional virtual parameters
        @FFMFunctionAddress
        int snprintf(MemorySegment address, SegmentAllocator allocator, MemorySegment buffer, long size, String format, @FFMFirstVariadicArg int x, int y, double z, String text);

        int fflush(@FFMNullable @FFMPointer long stream);

        // Windows: returns the standard streams of the Universal CRT
        @FFMPointer long __acrt_iob_func(int index);
    }

    private static final MyStdio stdio = ffmGenerate(MyStdio.class);

    private static final long stdin  = stdStream(0, "stdin", "__stdinp");
    private static final long stdout = stdStream(1, "stdout", "__stdoutp");

    /** Returns the {@code FILE *} of a standard stream. */
    private static long stdStream(int index, String glibcName, String bsdName) {
        return switch (Platform.get()) {
            case WINDOWS -> stdio.__acrt_iob_func(index);
            case LINUX -> readPointer(glibcName);
            case FREEBSD, MACOSX -> readPointer(bsdName);
        };
    }

    private static long readPointer(String symbol) {
        return LIBC.findOrThrow(symbol)
            .reinterpret(ValueLayout.ADDRESS.byteSize())
            .get(ValueLayout.ADDRESS, 0L)
            .address();
    }

    private StdioDemo() {
    }

    static void main() {
        check(stdio.fprintf(stdout, "Please input a word: "));
        check(stdio.fflush(stdout));

        try (var arena = Arena.ofConfined()) {
            var input  = arena.allocate(8);
            var number = arena.allocate(ValueLayout.JAVA_INT);
            var output = arena.allocate(256);

            var matched = check(stdio.fscanf(stdin, "%7s", input));
            assertEquals(matched, 1);

            var word = input.getString(0L, StandardCharsets.UTF_8);

            check(stdio.sscanf(word + " 42", "%7s%d", input, number));
            assertEquals(word, input.getString(0L, StandardCharsets.UTF_8));
            assertEquals(number.get(ValueLayout.JAVA_INT, 0L), 42);

            check(stdio.fprintf(stdout, "Hello %d|%d|%g world and your word: %0s!\n", 42, 7, 3.14, word));
            check(stdio.fflush(stdout));

            {
                var expected = "Hello " + 42 + "|" + 7 + "|" + 3.14 + " world and your word: " + word + "!\n";

                check(stdio.snprintf(
                    output, output.byteSize(),
                    "Hello %d|%d|%g world and your word: %0s!\n",
                    42, 7, 3.14, word
                ));
                assertEquals(output.getString(0L, StandardCharsets.UTF_8), expected);

                output.fill((byte)0);

                check(stdio.snprintf(
                    LIBC.findOrThrow("snprintf"), arena,
                    output, output.byteSize(),
                    "Hello %d|%d|%g world and your word: %0s!\n",
                    42, 7, 3.14, word
                ));
                assertEquals(output.getString(0L, StandardCharsets.UTF_8), expected);
            }
        }
    }

    private static int check(int result) {
        if (result < 0) {
            throw new RuntimeException("I/O error occurred: " + result);
        }
        return result;
    }

}