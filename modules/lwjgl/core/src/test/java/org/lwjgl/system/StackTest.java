/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system;

import org.testng.*;
import org.testng.annotations.*;

import java.nio.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.testng.Assert.*;

@Test
public class StackTest {

    public void testPushPop() {
        var stack = stackGet();

        var size = stack.getSize();

        assertEquals(stack.getPointer(), size);
        assertEquals(stack.getFrameIndex(), 0);

        try (var frame = stack.push()) {
            frame.malloc(8);
            assertEquals(frame.getPointer(), size - 8);
            assertEquals(frame.getFrameIndex(), 1);
        }

        assertEquals(stack.getPointer(), size);
        assertEquals(stack.getFrameIndex(), 0);
    }

    public void testAlignment() {
        var stack = stackGet();

        var size = stack.getSize();

        assertEquals(stack.getPointer(), size);

        for (var i = 0; i < 32; i++) {
            var pot = 1 << i;
            if (size <= pot) {
                break;
            }
            try (var frame = stack.push()) {
                frame.nmalloc(1);
                assertEquals(frame.nmalloc(pot, pot) & (pot - 1), 0);
            }
        }
    }

    public void testFailedAllocation() {
        try (var stack = MemoryStack.create(64).push()) {
            var first = stack.allocate(16, 8);
            var pointer = stack.getPointer();
            expectThrows(IndexOutOfBoundsException.class, () -> stack.allocate(-16, 8));
            assertEquals(stack.getPointer(), pointer);
            if (DEBUG) {
                expectThrows(IllegalArgumentException.class, () -> stack.malloc(Integer.MIN_VALUE, 8));
                assertEquals(stack.getPointer(), pointer);
                for (var alignment : new long[]{0, 3, -1, Long.MIN_VALUE}) {
                    expectThrows(IllegalArgumentException.class, () -> stack.allocate(8, alignment));
                    assertEquals(stack.getPointer(), pointer);
                }
            }
            expectThrows(IndexOutOfBoundsException.class, () -> stack.allocate(64, 8));
            assertEquals(stack.getPointer(), pointer);
            assertEquals(stack.allocate(8, 8).address(), first.address() - 8);
        }
    }

    public void testExternalMemory() {
        var buffer = memAlloc(32);
        for (var i = 0; i < 8; i++) {
            buffer.putInt(i * 4, i);
        }

        @SuppressWarnings("resource")
        var stack = MemoryStack.create(buffer);

        try (var frame = stack.push()) {
            var pi = frame.mallocInt(8);
            for (var i = 0; i < pi.capacity(); i++) {
                assertEquals(pi.get(i), i);
            }
        }

        try (var frame = stack.push()) {
            var pi = frame.callocInt(8);
            for (var i = 0; i < pi.capacity(); i++) {
                assertEquals(pi.get(i), 0);
            }
        }

        for (var i = 0; i < 8; i++) {
            assertEquals(buffer.get(i * 4), 0);
        }

        memFree(buffer);
    }

    public void testOOME() {
        if (!CHECKS) {
            throw new SkipException("This test may not run with checks disabled.");
        }

        expectThrows(OutOfMemoryError.class, () -> {
            try (var stack = MemoryStack.create(8).push()) {
                stack.malloc(8);
                stack.malloc(1);
            }
        });
    }

    public void testSOE() {
        if (Platform.getArchitecture() == Platform.Architecture.ARM64) {
            throw new SkipException("This test crashes the JVM on ARM architectures.");
        }

        expectThrows(StackOverflowError.class, () -> {
            var stack = MemoryStack.create();

            // Test growing of the stack frame array,
            // the Java stack should overflow before we have any issues
            recursivePush(stack);
        });
    }

    @SuppressWarnings("InfiniteRecursion")
    private static void recursivePush(MemoryStack stack) {
        recursivePush(stack.push());
    }

}