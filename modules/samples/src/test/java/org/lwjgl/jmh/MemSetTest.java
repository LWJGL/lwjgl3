/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.jmh;

import org.lwjgl.*;
import org.openjdk.jmh.annotations.*;
import sun.misc.*;

import java.util.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.libc.LibCString.*;

@SuppressWarnings("removal")
@State(Scope.Benchmark)
public class MemSetTest {

    @SuppressWarnings("UseOfSunClasses")
    private static final Unsafe UNSAFE = Bench.getUnsafeInstance();

    private static final int ARRAY_COUNT = 2048;
    private static final int MAX_SIZE    = 260;

    private byte[][]      arrays;
    private PointerBuffer buffers;
    private int[]         offsets;

    @Param("0")
    private byte value;

    @Setup
    public void setup() {
        var rand = new Random(7);

        arrays = new byte[ARRAY_COUNT][];
        buffers = memAllocPointer(ARRAY_COUNT);
        offsets = new int[ARRAY_COUNT];
        for (var i = 0; i < ARRAY_COUNT; i++) {
            var len = 8 + rand.nextInt(MAX_SIZE - 7);

            arrays[i] = new byte[len];
            buffers.put(i, nmemAlloc(len));
            offsets[i] = (i & 15) != 0 ? 0 : rand.nextInt(8); // 6.25% unaligned head
        }
    }

    @TearDown
    public void tearDown() {
        for (var i = 0; i < buffers.capacity(); i++) {
            nmemFree(buffers.get(i));
        }
        buffers.free();
    }

    @Benchmark
    public void offheap_LWJGL() {
        for (var i = 0; i < buffers.capacity(); i++) {
            var offset = offsets[i];
            memSet(buffers.get(i) + offset, value, arrays[i].length - offset);
        }
    }

    @Benchmark
    public void offheap_baseline() {
        for (var i = 0; i < buffers.capacity(); i++) {
            var offset = offsets[i];

            // Much better performance on JDK 23+
            //UNSAFE.setMemory(null, buffers.get(i) + offset, arrays[i].length - offset, value);

            // On x64, set/copyMemory have degraded performance with even byte counts (>2x slower).
            // Workaround by setting all but the last byte with setMemory, then setting the last byte separately.
            // Does not hurt on non-x64.
            var trg = buffers.get(i) + offset;

            var bytes = arrays[i].length - offset;

            var lastByteIndex = bytes - 1;
            UNSAFE.setMemory(null, trg, lastByteIndex + (bytes & 1), value);
            UNSAFE.putByte(null, trg + lastByteIndex, value);
        }
    }

    @Benchmark
    public void offheap_libc() {
        for (var i = 0; i < buffers.capacity(); i++) {
            var offset = offsets[i];
            nmemset(buffers.get(i) + offset, value, arrays[i].length - offset);
        }
    }

    @Benchmark
    public void array_baseline() {
        for (var i = 0; i < arrays.length; i++) {
            var array  = arrays[i];
            var offset = offsets[i];
            Arrays.fill(array, offset, array.length, value);
        }
    }

}