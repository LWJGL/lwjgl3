/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl;

import org.jspecify.annotations.*;
import org.lwjgl.system.*;

import java.nio.*;
import java.util.*;

import static java.util.Objects.*;
import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;

/**
 * This class is a container for C {@code long} data. Its interface mirrors the {@link LongBuffer} API for convenience.
 *
 * <p>The size of the C {@code long} type on Windows is 32-bit and on other platforms 64-bit. Most APIs prefer portable sizes, so this class is rarely
 * needed.</p>
 */
public class CLongBuffer extends CustomBuffer<CLongBuffer> implements Comparable<CLongBuffer> {

    protected CLongBuffer(long address, @Nullable ByteBuffer container, int mark, int position, int limit, int capacity) {
        super(address, container, mark, position, limit, capacity);
    }

    /**
     * Allocates a new long buffer.
     *
     * <p>The new buffer's position will be zero, its limit will be its capacity, and its mark will be undefined.</p>
     *
     * @param capacity the new buffer's capacity, in longs
     *
     * @return the new long buffer
     *
     * @throws IllegalArgumentException If the {@code capacity} is a negative integer
     */
    public static CLongBuffer allocateDirect(int capacity) {
        var source = BufferUtils.createByteBuffer(BufferUtils.getAllocationSize(capacity, CLONG_SHIFT));
        return new CLongBuffer(memAddress(source), source, -1, 0, capacity, capacity);
    }

    /**
     * Creates a new {@code CLongBuffer} that starts at the specified memory address and has the specified capacity.
     *
     * @param address  the starting memory address
     * @param capacity the buffer capacity, in number of longs
     */
    public static CLongBuffer create(long address, int capacity) {
        return new CLongBuffer(address, null, -1, 0, capacity, capacity);
    }

    /**
     * Creates a new {@code CLongBuffer} using the specified ByteBuffer as its long data source.
     *
     * @param source the source buffer
     */
    public static CLongBuffer create(ByteBuffer source) {
        var capacity = source.remaining() >> CLONG_SHIFT;
        return new CLongBuffer(memAddress(source), source, -1, 0, capacity, capacity);
    }

    @Override
    protected CLongBuffer self() {
        return this;
    }

    @Override
    protected CLongBuffer create(long address, @Nullable ByteBuffer container, int mark, int position, int limit, int capacity) {
        return new CLongBuffer(address, container, mark, position, limit, capacity);
    }

    @Override
    public int sizeof() {
        return CLONG_SIZE;
    }

    /** @see LongBuffer#get() */
    public long get() {
        return memGetCLong(address + Integer.toUnsignedLong(nextGetIndex()) * CLONG_SIZE);
    }

    /**
     * Convenience relative get from a source ByteBuffer.
     *
     * @param source the source ByteBuffer
     */
    public static long get(ByteBuffer source) {
        if (source.remaining() < CLONG_SIZE) {
            throw new BufferUnderflowException();
        }

        try {
            return memGetCLong(memAddress(source));
        } finally {
            source.position(source.position() + CLONG_SIZE);
        }
    }

    /** @see LongBuffer#put(long) */
    public CLongBuffer put(long p) {
        memPutCLong(address + Integer.toUnsignedLong(nextPutIndex()) * CLONG_SIZE, p);
        return this;
    }

    /**
     * Convenience relative put on a target ByteBuffer.
     *
     * @param target the target ByteBuffer
     * @param p      the long value to be written
     */
    public static void put(ByteBuffer target, long p) {
        if (target.remaining() < CLONG_SIZE) {
            throw new BufferOverflowException();
        }

        try {
            memPutCLong(memAddress(target), p);
        } finally {
            target.position(target.position() + CLONG_SIZE);
        }
    }

    /** @see LongBuffer#get(int) */
    public long get(int index) {
        return memGetCLong(address + check(index, limit) * CLONG_SIZE);
    }

    /**
     * Convenience absolute get from a source ByteBuffer.
     *
     * @param source the source ByteBuffer
     * @param index  the index at which the long will be read
     */
    public static long get(ByteBuffer source, int index) {
        checkFromIndexSize(index, CLONG_SIZE, source.limit());
        return memGetCLong(memAddress0(source) + index);
    }

    /** @see LongBuffer#put(int, long) */
    public CLongBuffer put(int index, long p) {
        memPutCLong(address + check(index, limit) * CLONG_SIZE, p);
        return this;
    }

    /**
     * Convenience absolute put on a target ByteBuffer.
     *
     * @param target the target ByteBuffer
     * @param index  the index at which the long will be written
     * @param p      the long value to be written
     */
    public static void put(ByteBuffer target, int index, long p) {
        checkFromIndexSize(index, CLONG_SIZE, target.limit());
        memPutCLong(memAddress0(target) + index, p);
    }

    // -- Bulk get operations --

    /** @see LongBuffer#get(long[]) */
    public CLongBuffer get(long[] dst) {
        return get(dst, 0, dst.length);
    }

    /** @see LongBuffer#get(long[], int, int) */
    public CLongBuffer get(long[] dst, int offset, int length) {
        checkFromIndexSize(offset, length, dst.length);
        var pos = position();
        if (limit() - pos < length) {
            throw new BufferUnderflowException();
        }

        getArray(pos, dst, offset, length);

        return position(pos + length);
    }

    /** @see LongBuffer#get(int, long[]) */
    public CLongBuffer get(int index, long[] dst) {
        return get(index, dst, 0, dst.length);
    }

    /** @see LongBuffer#get(int, long[], int, int) */
    public CLongBuffer get(int index, long[] dst, int offset, int length) {
        checkFromIndexSize(index, length, limit());
        checkFromIndexSize(offset, length, dst.length);

        getArray(index, dst, offset, length);

        return this;
    }

    private void getArray(int index, long[] dst, int offset, int length) {
        if (CLONG_SIZE == 8) {
            memCopy(address + Integer.toUnsignedLong(index) * CLONG_SIZE, dst, offset, length);
        } else {
            var end = offset + length;
            for (int i = offset, j = index; i < end; i++, j++) {
                dst[i] = memGetCLong(address + Integer.toUnsignedLong(j) * CLONG_SIZE);
            }
        }
    }

    // -- Bulk put operations --

    /** See {@link LongBuffer#put(long[])}. */
    public CLongBuffer put(long[] src) {
        return put(src, 0, src.length);
    }

    /** See {@link LongBuffer#put(long[], int, int)}. */
    public CLongBuffer put(long[] src, int offset, int length) {
        checkFromIndexSize(offset, length, src.length);
        var pos = position();
        if (limit() - pos < length) {
            throw new BufferOverflowException();
        }

        putArray(pos, src, offset, length);

        return position(pos + length);
    }

    /** See {@link LongBuffer#put(int, long[])}. */
    public CLongBuffer put(int index, long[] src) {
        return put(index, src, 0, src.length);
    }

    /** See {@link LongBuffer#put(int, long[], int, int)}. */
    public CLongBuffer put(int index, long[] src, int offset, int length) {
        checkFromIndexSize(index, length, limit());
        checkFromIndexSize(offset, length, src.length);

        putArray(index, src, offset, length);

        return this;
    }

    private void putArray(int index, long[] src, int offset, int length) {
        if (CLONG_SIZE == 8) {
            memCopy(src, address + Integer.toUnsignedLong(index) * CLONG_SIZE, offset, length);
        } else {
            var end = offset + length;
            for (int i = offset, j = index; i < end; i++, j++) {
                memPutCLong(address + Integer.toUnsignedLong(j) * CLONG_SIZE, src[i]);
            }
        }
    }

    /**
     * Returns the current hash code of this buffer.
     *
     * <p>The hash code of a long buffer depends only upon its remaining elements; that is, upon the elements from {@code position()} up to, and including,
     * the element at {@code limit()}&nbsp;-&nbsp;{@code 1}.</p>
     *
     * <p>Because buffer hash codes are content-dependent, it is inadvisable to use buffers as keys in hash maps or similar data structures unless it is known
     * that their contents will not change.</p>
     *
     * @return the current hash code of this buffer
     */
    public int hashCode() {
        var h = 1;
        var p = position();
        for (var i = limit() - 1; i >= p; i--) {
            h = 31 * h + (int)get(i);
        }
        return h;
    }

    /**
     * Tells whether or not this buffer is equal to another object.
     *
     * <p>Two long buffers are equal if, and only if,</p>
     *
     * <ol>
     * <li>They have the same element type,</li>
     * <li>They have the same number of remaining elements, and</li>
     * <li>The two sequences of remaining elements, considered
     * independently of their starting positions, are pointwise equal.</li>
     * </ol>
     *
     * <p>A long buffer is not equal to any other type of object.</p>
     *
     * @param o the object to which this buffer is to be compared
     *
     * @return {@code true} if, and only if, this buffer is equal to the given object
     */
    public boolean equals(@Nullable Object o) {
        if (!(o instanceof CLongBuffer that)) {
            return false;
        }
        if (this.remaining() != that.remaining()) {
            return false;
        }
        var p = this.position();
        for (int i = this.limit() - 1, j = that.limit() - 1; i >= p; i--, j--) {
            var v1 = this.get(i);
            var v2 = that.get(j);
            if (v1 != v2) {
                return false;
            }
        }
        return true;
    }

    /**
     * Compares this buffer to another.
     *
     * <p>Two long buffers are compared by comparing their sequences of remaining elements lexicographically, without regard to the starting position of
     * each sequence within its corresponding buffer.</p>
     *
     * <p>A long buffer is not comparable to any other type of object.</p>
     *
     * @return A negative integer, zero, or a positive integer as this buffer is less than, equal to, or greater than the specified buffer
     */
    @Override
    public int compareTo(CLongBuffer that) {
        var n = this.position() + Math.min(this.remaining(), that.remaining());
        for (int i = this.position(), j = that.position(); i < n; i++, j++) {
            var v1 = this.get(i);
            var v2 = that.get(j);
            if (v1 == v2) {
                continue;
            }
            if (v1 < v2) {
                return -1;
            }
            return +1;
        }
        return this.remaining() - that.remaining();
    }

}