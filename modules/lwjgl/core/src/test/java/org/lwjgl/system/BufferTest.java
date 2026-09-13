/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system;

import org.lwjgl.*;
import org.lwjgl.system.jni.*;
import org.testng.*;
import org.testng.annotations.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.testng.Assert.*;

@Test
public class BufferTest {

    public void testCustomBufferIOOBE() {
        if (!Checks.CHECKS) {
            throw new SkipException("This test may not run with checks disabled.");
        }

        var pb = memAlloc(16);
        var pp = memAllocPointer(16);

        expectThrows(IndexOutOfBoundsException.class, () -> pb.get(-1));
        expectThrows(IndexOutOfBoundsException.class, () -> pp.get(-1));
        pb.get(0);
        pp.get(0);
        pb.get(15);
        pp.get(15);
        expectThrows(IndexOutOfBoundsException.class, () -> pb.get(16));
        expectThrows(IndexOutOfBoundsException.class, () -> pp.get(16));

        pb.limit(10);
        pp.limit(10);
        pb.get(9);
        pp.get(9);
        expectThrows(IndexOutOfBoundsException.class, () -> pb.get(10));
        expectThrows(IndexOutOfBoundsException.class, () -> pp.get(10));

        pb.position(10);
        pp.position(10);

        memFree(pp);
        memFree(pb);
    }

    public void testLargeBufferNIO() {
        // ByteBuffer.allocateDirect supports up to Integer.MAX_VALUE bytes
        expectThrows(IllegalArgumentException.class, () -> BufferUtils.createShortBuffer(0x3FFFFFFF + 1));
    }

    public void testLargeBuffer() {
        if (BACKEND instanceof MemoryBackendFFM) {
            throw new SkipException("The FFM backend creates typed views through a ByteBuffer limited to Integer.MAX_VALUE bytes.");
        }

        var size = 0x3FFFFFFF + 1;

        var a = nmemAlloc((long)size * Short.BYTES);
        try {
            var buffer = memShortBuffer(a, size);

            buffer.put(buffer.limit() - 1, (short)0xBEEF);
            assertEquals(buffer.get(buffer.limit() - 1), (short)0xBEEF);
        } finally {
            nmemFree(a);
        }
    }

    public void testPointerBuffer() {
        var buffer = memCallocPointer(8);
        var array  = new long[buffer.capacity()];

        for (var i = 0; i < buffer.capacity(); i++) {
            buffer.put(i);
        }
        buffer.flip().get(array);
        assertEquals(buffer.remaining(), 0);
        buffer.flip();
        for (var l : array) {
            assertEquals(l, buffer.get());
        }

        for (var i = 0; i < array.length; i++) {
            array[i] = array.length - i;
        }
        buffer.flip().put(array);
        assertEquals(buffer.remaining(), 0);
        buffer.flip();
        for (var l : array) {
            assertEquals(buffer.get(), l);
        }

        memFree(buffer);
    }

    public void testPointerBufferBulkOffset() {
        try (var stack = MemoryStack.stackPush()) {
            var buffer = stack.pointers(11L, 22L, 33L, 44L);
            var array  = new long[2];

            buffer.position(2).get(array);
            assertEquals(array, new long[]{33L, 44L});
            assertEquals(buffer.position(), 4);
            buffer.get(1, array);
            assertEquals(array, new long[]{22L, 33L});
            assertEquals(buffer.position(), 4);

            buffer.position(2).put(new long[]{55L, 66L});
            assertEquals(buffer.position(), 4);
            assertEquals(buffer.get(1), 22L);
            assertEquals(buffer.get(2), 55L);
            assertEquals(buffer.get(3), 66L);
            buffer.put(1, array);
            assertEquals(buffer.position(), 4);
            assertEquals(buffer.get(0), 11L);
            assertEquals(buffer.get(1), 22L);
            assertEquals(buffer.get(2), 33L);
            assertEquals(buffer.get(3), 66L);
        }
    }

    private static long fillBuffer(JNINativeMethod.Buffer buffer) {
        long sum = 0;
        for (var i = 0; i < buffer.remaining(); i++) {
            buffer.get(i).fnPtr(i + 1);
            sum += (i + 1);
        }
        return sum;
    }

    public void testStructBufferIterable() {
        var buffer = JNINativeMethod.malloc(10);

        var  expected = fillBuffer(buffer);
        long actual   = 0;
        for (var struct : buffer) {
            actual += struct.fnPtr();
        }

        assertEquals(actual, expected);

        buffer.free();
    }

    public void testStructBufferStream() {
        var buffer = JNINativeMethod.malloc(10);

        var expected = fillBuffer(buffer);
        var actual = buffer
            .stream()
            .mapToLong(JNINativeMethod::fnPtr)
            .sum();

        assertEquals(actual, expected);

        buffer.free();
    }

    public void testStructBufferParallelStream() {
        var buffer = JNINativeMethod.malloc(10 * 1024);

        var expected = fillBuffer(buffer);
        var actual = buffer
            .parallelStream()
            .mapToLong(JNINativeMethod::fnPtr)
            .sum();

        assertEquals(actual, expected);

        buffer.free();
    }

}
