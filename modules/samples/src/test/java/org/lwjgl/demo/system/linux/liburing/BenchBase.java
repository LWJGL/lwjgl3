/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.demo.system.linux.liburing;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import java.io.*;
import java.lang.foreign.*;
import java.lang.invoke.*;
import java.nio.*;
import java.nio.channels.*;
import java.nio.file.*;
import java.util.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

final class BenchBase {
    /** The POSIX functions that the samples use. LWJGL does not bind them, so they are loaded from libc with FFM. */
    interface LibC {
        LibC $ = ffmGenerate(
            LibC.class,
            ffmConfigBuilder(MethodHandles.lookup())
                .withSymbolLookup(Linker.nativeLinker().defaultLookup())
                .build()
        );

        @FFMFirstVariadicArg(2)
        int open(@FFMCaptureCallState("errno") MemorySegment errno, @FFMPointer long pathname, int flags, int mode);
        long read(@FFMCaptureCallState("errno") MemorySegment errno, int fd, @FFMPointer long buf, long count);
        int close(@FFMCaptureCallState("errno") MemorySegment errno, int fd);
        @FFMPointer long mmap(@FFMCaptureCallState("errno") MemorySegment errno, @FFMNullable @FFMPointer long addr, long length, int prot, int flags, int fd, long offset);
        int munmap(@FFMCaptureCallState("errno") MemorySegment errno, @FFMPointer long addr, long length);
        @FFMPointer long strerror(int errnum);
    }

    static final int O_RDONLY = 0;

    static final int
        PROT_READ  = 0x1,
        PROT_WRITE = 0x2;

    static final int
        MAP_SHARED   = 0x01,
        MAP_POPULATE = 0x08000;

    static final long MAP_FAILED = -1L;

    private static final long ERRNO = Linker.Option.captureStateLayout().byteOffset(MemoryLayout.PathElement.groupElement("errno"));

    // The wrappers below store errno in the specified buffer, if not null.

    private static void errno(IntBuffer errno, MemorySegment state) {
        if (errno != null) {
            errno.put(errno.position(), state.get(ValueLayout.JAVA_INT, ERRNO));
        }
    }

    static int open(IntBuffer errno, String pathname, int flags, int mode) {
        try (var stack = MemoryStack.stackPush()) {
            var state  = stack.calloc(Linker.Option.captureStateLayout());
            var result = LibC.$.open(state, memAddress(stack.UTF8(pathname)), flags, mode);
            errno(errno, state);
            return result;
        }
    }

    static long read(IntBuffer errno, int fd, ByteBuffer buf) {
        try (var stack = MemoryStack.stackPush()) {
            var state  = stack.calloc(Linker.Option.captureStateLayout());
            var result = LibC.$.read(state, fd, memAddress(buf), buf.remaining());
            errno(errno, state);
            return result;
        }
    }

    static int close(IntBuffer errno, int fd) {
        try (var stack = MemoryStack.stackPush()) {
            var state  = stack.calloc(Linker.Option.captureStateLayout());
            var result = LibC.$.close(state, fd);
            errno(errno, state);
            return result;
        }
    }

    static long mmap(IntBuffer errno, long addr, long length, int prot, int flags, int fd, long offset) {
        try (var stack = MemoryStack.stackPush()) {
            var state  = stack.calloc(Linker.Option.captureStateLayout());
            var result = LibC.$.mmap(state, addr, length, prot, flags, fd, offset);
            errno(errno, state);
            return result;
        }
    }

    static String strerror(int errnum) {
        return memUTF8(LibC.$.strerror(errnum));
    }

    static int munmap(IntBuffer errno, long addr, long length) {
        try (var stack = MemoryStack.stackPush()) {
            var state  = stack.calloc(Linker.Option.captureStateLayout());
            var result = LibC.$.munmap(state, addr, length);
            errno(errno, state);
            return result;
        }
    }

    static final int WARMUP_ITERS = 100;
    static final int BENCH_ITERS  = 1000;

    static final int BLOCK_SIZE = 1024 * 64;

    static final int QUEUE_DEPTH = 16;

    static int REFERENCE_HASHCODE;

    private BenchBase() { }

    static void benchInit(String filePath, int fileLength) {
        var data = new byte[fileLength];
        benchIOInner(filePath, data);
        REFERENCE_HASHCODE = Arrays.hashCode(data);

        for (var i = 0; i < 100_000; i++) {
            System.nanoTime();
        }
    }

    static void benchIO(String filePath, int fileLength) {
        var data = new byte[fileLength];

        benchIOInner(filePath, data);
        if (Arrays.hashCode(data) != REFERENCE_HASHCODE) {
            throw new IllegalStateException();
        }

        for (var i = 0; i < WARMUP_ITERS; i++) {
            benchIOInner(filePath, data);
        }

        var t = System.nanoTime();
        for (var i = 0; i < BENCH_ITERS; i++) {
            benchIOInner(filePath, data);
        }
        t = System.nanoTime() - t;
        System.out.println("java.io:\n\t" + (t / BENCH_ITERS));
    }

    private static void benchIOInner(String filePath, byte[] data) {
        try (var bis = new BufferedInputStream(new FileInputStream(filePath), BLOCK_SIZE)) {
            int b;
            var offset = 0;
            while ((b = bis.read(data, offset, data.length - offset)) != -1) {
                offset += b;
                if (offset == data.length) {
                    break;
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static void benchNIO(String filePath, int fileLength) {
        var buffer = memAlloc(fileLength);

        benchNIOInner(filePath, buffer);
        if (benchHashCode(buffer) != REFERENCE_HASHCODE) {
            throw new IllegalStateException();
        }

        for (var i = 0; i < WARMUP_ITERS; i++) {
            benchNIOInner(filePath, buffer);
        }

        var t = System.nanoTime();
        for (var i = 0; i < BENCH_ITERS; i++) {
            benchNIOInner(filePath, buffer);
        }
        t = System.nanoTime() - t;
        System.out.println("java.nio:\n\t" + (t / BENCH_ITERS));

        memFree(buffer);
    }

    private static int benchNIOInner(String filePath, ByteBuffer buffer) {
        var sum = 0;
        try (var fc = FileChannel.open(Paths.get(filePath), StandardOpenOption.READ)) {
            while (fc.read(buffer) != -1) {
                if (buffer.remaining() == 0) {
                    buffer.clear();
                    break;
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return sum;
    }

    static void benchFRAB(String filePath) {
        if (Arrays.hashCode(benchFRABInner(filePath)) != REFERENCE_HASHCODE) {
            throw new IllegalStateException();
        }

        for (var i = 0; i < WARMUP_ITERS; i++) {
            benchFRABInner(filePath);
        }

        var t = System.nanoTime();
        for (var i = 0; i < BENCH_ITERS; i++) {
            benchFRABInner(filePath);
        }
        t = System.nanoTime() - t;
        System.err.println("Files.readAllBytes:\n\t" + (t / BENCH_ITERS));
    }

    private static byte[] benchFRABInner(String filePath) {
        try {
            return Files.readAllBytes(Paths.get(filePath));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static void benchLibC(String filePath, int fileLength) {
        var buffer = memAlloc(fileLength);

        benchLibCInner(filePath, buffer);
        if (benchHashCode(buffer) != REFERENCE_HASHCODE) {
            throw new IllegalStateException();
        }

        for (var i = 0; i < WARMUP_ITERS; i++) {
            benchLibCInner(filePath, buffer);
        }

        var t = System.nanoTime();
        for (var i = 0; i < BENCH_ITERS; i++) {
            benchLibCInner(filePath, buffer);
        }
        t = System.nanoTime() - t;
        System.out.println("libc:\n\t" + (t / BENCH_ITERS));

        memFree(buffer);
    }

    private static void benchLibCInner(String filePath, ByteBuffer buffer) {
        try (var stack = MemoryStack.stackPush()) {
            var errno = stack.mallocInt(1);

            var fileFD = open(errno, filePath, O_RDONLY, 0);
            if (fileFD < 0) {
                throw new IllegalStateException("Failed to open file: " + strerror(errno.get(0)));
            }

            long b;
            while (0 < (b = read(errno, fileFD, buffer))) {
                buffer.position(buffer.position() + (int)b);
            }

            if (b == -1) {
                throw new IllegalStateException("Failed to read file: " + strerror(errno.get(0)));
            }

            buffer.clear();

            if (close(errno, fileFD) != 0) {
                System.err.println("Failed to close file fd: " + strerror(errno.get(0)));
            }
        }
    }

    static int benchHashCode(ByteBuffer buffer) {
        var hash = 1;
        for (var i = buffer.position(); i < buffer.limit(); i++) {
            hash = 31 * hash + buffer.get(i);
        }
        return hash;
    }
}
