/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl;

import org.jspecify.annotations.*;
import org.lwjgl.system.*;

import java.nio.*;

import static java.util.Objects.*;
import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;

/** This class is a container for architecture-independent pointer data. Its interface mirrors the {@link LongBuffer} API for convenience. */
public class PointerBuffer extends CustomBuffer<PointerBuffer> implements Comparable<PointerBuffer> {

    protected PointerBuffer(long address, @Nullable ByteBuffer container, int mark, int position, int limit, int capacity) {
        super(address, container, mark, position, limit, capacity);
    }

    /**
     * Allocates a new pointer buffer.
     *
     * <p>The new buffer's position will be zero, its limit will be its capacity, and its mark will be undefined.</p>
     *
     * @param capacity the new buffer's capacity, in pointers
     *
     * @return the new pointer buffer
     *
     * @throws IllegalArgumentException If the {@code capacity} is a negative integer
     */
    public static PointerBuffer allocateDirect(int capacity) {
        var source = BufferUtils.createByteBuffer(BufferUtils.getAllocationSize(capacity, POINTER_SHIFT));
        return new PointerBuffer(memAddress(source), source, -1, 0, capacity, capacity);
    }

    /**
     * Creates a new PointerBuffer that starts at the specified memory address and has the specified capacity.
     *
     * @param address  the starting memory address
     * @param capacity the buffer capacity, in number of pointers
     */
    public static PointerBuffer create(long address, int capacity) {
        return new PointerBuffer(address, null, -1, 0, capacity, capacity);
    }

    /**
     * Creates a new PointerBuffer using the specified ByteBuffer as its pointer data source.
     *
     * @param source the source buffer
     */
    public static PointerBuffer create(ByteBuffer source) {
        var capacity = source.remaining() >> POINTER_SHIFT;
        return new PointerBuffer(memAddress(source), source, -1, 0, capacity, capacity);
    }

    @Override
    protected PointerBuffer self() {
        return this;
    }

    @Override
    protected PointerBuffer create(long address, @Nullable ByteBuffer container, int mark, int position, int limit, int capacity) {
        return new PointerBuffer(address, container, mark, position, limit, capacity);
    }

    @Override
    public int sizeof() {
        return POINTER_SIZE;
    }

    /** @see LongBuffer#get() */
    public long get() {
        return memGetAddress(address + Integer.toUnsignedLong(nextGetIndex()) * POINTER_SIZE);
    }

    /**
     * Convenience relative get from a source ByteBuffer.
     *
     * @param source the source ByteBuffer
     */
    public static long get(ByteBuffer source) {
        if (source.remaining() < POINTER_SIZE) {
            throw new BufferUnderflowException();
        }

        try {
            return memGetAddress(memAddress(source));
        } finally {
            source.position(source.position() + POINTER_SIZE);
        }
    }

    /** @see LongBuffer#put(long) */
    public PointerBuffer put(long p) {
        memPutAddress(address + Integer.toUnsignedLong(nextPutIndex()) * POINTER_SIZE, p);
        return this;
    }

    /**
     * Convenience relative put on a target ByteBuffer.
     *
     * @param target the target ByteBuffer
     * @param p      the pointer value to be written
     */
    public static void put(ByteBuffer target, long p) {
        if (target.remaining() < POINTER_SIZE) {
            throw new BufferOverflowException();
        }

        try {
            memPutAddress(memAddress(target), p);
        } finally {
            target.position(target.position() + POINTER_SIZE);
        }
    }

    /** @see LongBuffer#get(int) */
    public long get(int index) {
        return memGetAddress(address + check(index, limit) * POINTER_SIZE);
    }

    /**
     * Convenience absolute get from a source ByteBuffer.
     *
     * @param source the source ByteBuffer
     * @param index  the index at which the pointer will be read
     */
    public static long get(ByteBuffer source, int index) {
        checkFromIndexSize(index, POINTER_SIZE, source.limit());
        return memGetAddress(memAddress0(source) + index);
    }

    /** @see LongBuffer#put(int, long) */
    public PointerBuffer put(int index, long p) {
        memPutAddress(address + check(index, limit) * POINTER_SIZE, p);
        return this;
    }

    /**
     * Convenience absolute put on a target ByteBuffer.
     *
     * @param target the target ByteBuffer
     * @param index  the index at which the pointer will be written
     * @param p      the pointer value to be written
     */
    public static void put(ByteBuffer target, int index, long p) {
        checkFromIndexSize(index, POINTER_SIZE, target.limit());
        memPutAddress(memAddress0(target) + index, p);
    }

    // -- PointerWrapper operations --

    /** Puts the pointer value of the specified {@link Pointer} at the current position and then increments the position. */
    public PointerBuffer put(Pointer pointer) {
        put(pointer.address());
        return this;
    }

    /** Puts the pointer value of the specified {@link Pointer} at the specified {@code index}. */
    public PointerBuffer put(int index, Pointer pointer) {
        put(index, pointer.address());
        return this;
    }

    // -- Buffer address operations --

    /**
     * <p>Writes the address of the specified {@code buffer} into this buffer at the current position, and then increments the position.</p>
     *
     * @param buffer the pointer to be written
     *
     * @return this buffer
     *
     * @throws BufferOverflowException If this buffer's current position is not smaller than its limit
     */
    public PointerBuffer put(ByteBuffer buffer) {
        put(memAddress(buffer));
        return this;
    }

    /**
     * <p>Writes the address of the specified {@code buffer} into this buffer at the current position, and then increments the position.</p>
     *
     * @param buffer the pointer to be written
     *
     * @return this buffer
     *
     * @throws BufferOverflowException If this buffer's current position is not smaller than its limit
     */
    public PointerBuffer put(ShortBuffer buffer) {
        put(memAddress(buffer));
        return this;
    }

    /**
     * <p>Writes the address of the specified {@code buffer} into this buffer at the current position, and then increments the position.</p>
     *
     * @param buffer the pointer to be written
     *
     * @return this buffer
     *
     * @throws BufferOverflowException If this buffer's current position is not smaller than its limit
     */
    public PointerBuffer put(IntBuffer buffer) {
        put(memAddress(buffer));
        return this;
    }

    /**
     * <p>Writes the address of the specified {@code buffer} into this buffer at the current position, and then increments the position.</p>
     *
     * @param buffer the pointer to be written
     *
     * @return this buffer
     *
     * @throws BufferOverflowException If this buffer's current position is not smaller than its limit
     */
    public PointerBuffer put(LongBuffer buffer) {
        put(memAddress(buffer));
        return this;
    }

    /**
     * <p>Writes the address of the specified {@code buffer} into this buffer at the current position, and then increments the position.</p>
     *
     * @param buffer the pointer to be written
     *
     * @return this buffer
     *
     * @throws BufferOverflowException If this buffer's current position is not smaller than its limit
     */
    public PointerBuffer put(FloatBuffer buffer) {
        put(memAddress(buffer));
        return this;
    }

    /**
     * <p>Writes the address of the specified {@code buffer} into this buffer at the current position, and then increments the position.</p>
     *
     * @param buffer the pointer to be written
     *
     * @return this buffer
     *
     * @throws BufferOverflowException If this buffer's current position is not smaller than its limit
     */
    public PointerBuffer put(DoubleBuffer buffer) {
        put(memAddress(buffer));
        return this;
    }

    /**
     * <p>Writes the address of the specified {@code buffer} into this buffer at the current position, and then increments the position.</p>
     *
     * @param buffer the pointer to be written
     *
     * @return this buffer
     *
     * @throws BufferOverflowException If this buffer's current position is not smaller than its limit
     */
    public PointerBuffer putAddressOf(CustomBuffer<?> buffer) {
        put(memAddress(buffer));
        return this;
    }

    // ---

    /** Puts the address of the specified {@code buffer} at the specified {@code index}. */
    public PointerBuffer put(int index, ByteBuffer buffer) {
        put(index, memAddress(buffer));
        return this;
    }

    /** Puts the address of the specified {@code buffer} at the specified {@code index}. */
    public PointerBuffer put(int index, ShortBuffer buffer) {
        put(index, memAddress(buffer));
        return this;
    }

    /** Puts the address of the specified {@code buffer} at the specified {@code index}. */
    public PointerBuffer put(int index, IntBuffer buffer) {
        put(index, memAddress(buffer));
        return this;
    }

    /** Puts the address of the specified {@code buffer} at the specified {@code index}. */
    public PointerBuffer put(int index, LongBuffer buffer) {
        put(index, memAddress(buffer));
        return this;
    }

    /** Puts the address of the specified {@code buffer} at the specified {@code index}. */
    public PointerBuffer put(int index, FloatBuffer buffer) {
        put(index, memAddress(buffer));
        return this;
    }

    /** Puts the address of the specified {@code buffer} at the specified {@code index}. */
    public PointerBuffer put(int index, DoubleBuffer buffer) {
        put(index, memAddress(buffer));
        return this;
    }

    /** Puts the address of the specified {@code buffer} at the specified {@code index}. */
    public PointerBuffer putAddressOf(int index, CustomBuffer<?> buffer) {
        put(index, memAddress(buffer));
        return this;
    }

    // ---

    /**
     * Reads the pointer at this buffer's current position, and then increments the position. The pointer is returned as a {@link ByteBuffer} instance that
     * starts at the pointer address and has capacity equal to the specified {@code size}.
     *
     * @throws BufferUnderflowException If the buffer's current position is not smaller than its limit
     */
    public ByteBuffer getByteBuffer(int size) { return memByteBuffer(get(), size); }

    /**
     * Reads the pointer at this buffer's current position, and then increments the position. The pointer is returned as a {@link ShortBuffer} instance that
     * starts at the pointer address and has capacity equal to the specified {@code size}.
     *
     * @throws BufferUnderflowException If the buffer's current position is not smaller than its limit
     */
    public ShortBuffer getShortBuffer(int size) { return memShortBuffer(get(), size); }

    /**
     * Reads the pointer at this buffer's current position, and then increments the position. The pointer is returned as a {@link IntBuffer} instance that
     * starts at the pointer address and has capacity equal to the specified {@code size}.
     *
     * @throws BufferUnderflowException If the buffer's current position is not smaller than its limit
     */
    public IntBuffer getIntBuffer(int size) { return memIntBuffer(get(), size); }

    /**
     * Reads the pointer at this buffer's current position, and then increments the position. The pointer is returned as a {@link LongBuffer} instance that
     * starts at the pointer address and has capacity equal to the specified {@code size}.
     *
     * @throws BufferUnderflowException If the buffer's current position is not smaller than its limit
     */
    public LongBuffer getLongBuffer(int size) { return memLongBuffer(get(), size); }

    /**
     * Reads the pointer at this buffer's current position, and then increments the position. The pointer is returned as a {@link FloatBuffer} instance that
     * starts at the pointer address and has capacity equal to the specified {@code size}.
     *
     * @throws BufferUnderflowException If the buffer's current position is not smaller than its limit
     */
    public FloatBuffer getFloatBuffer(int size) { return memFloatBuffer(get(), size); }

    /**
     * Reads the pointer at this buffer's current position, and then increments the position. The pointer is returned as a {@link DoubleBuffer} instance that
     * starts at the pointer address and has capacity equal to the specified {@code size}.
     *
     * @throws BufferUnderflowException If the buffer's current position is not smaller than its limit
     */
    public DoubleBuffer getDoubleBuffer(int size) { return memDoubleBuffer(get(), size); }

    /**
     * Reads the pointer at this buffer's current position, and then increments the position. The pointer is returned as a {@code PointerBuffer} instance that
     * starts at the pointer address and has capacity equal to the specified {@code size}.
     *
     * @throws BufferUnderflowException If the buffer's current position is not smaller than its limit
     */
    public PointerBuffer getPointerBuffer(int size) { return memPointerBuffer(get(), size); }

    /**
     * Reads the pointer at this buffer's current position, and then increments the position. The pointer is evaluated as a null-terminated ASCII string, which
     * is decoded and returned as a {@link String} instance.
     *
     * @throws BufferUnderflowException If the buffer's current position is not smaller than its limit
     */
    public String getStringASCII() { return memASCII(get()); }

    /**
     * Reads the pointer at this buffer's current position, and then increments the position. The pointer is evaluated as a null-terminated UTF-8 string, which
     * is decoded and returned as a {@link String} instance.
     *
     * @throws BufferUnderflowException If the buffer's current position is not smaller than its limit
     */
    public String getStringUTF8() { return memUTF8(get()); }

    /**
     * Reads the pointer at this buffer's current position, and then increments the position. The pointer is evaluated as a null-terminated UTF-16 string, which
     * is decoded and returned as a {@link String} instance.
     *
     * @throws BufferUnderflowException If the buffer's current position is not smaller than its limit
     */
    public String getStringUTF16() { return memUTF16(get()); }

    // ---

    /** Returns a {@link ByteBuffer} instance that starts at the address found at the specified {@code index} and has capacity equal to the specified size. */
    public ByteBuffer getByteBuffer(int index, int size) { return memByteBuffer(get(index), size); }

    /** Returns a {@link ShortBuffer} instance that starts at the address found at the specified {@code index} and has capacity equal to the specified size. */
    public ShortBuffer getShortBuffer(int index, int size) { return memShortBuffer(get(index), size); }

    /** Returns a {@link IntBuffer} instance that starts at the address found at the specified {@code index} and has capacity equal to the specified size. */
    public IntBuffer getIntBuffer(int index, int size) { return memIntBuffer(get(index), size); }

    /** Returns a {@link LongBuffer} instance that starts at the address found at the specified {@code index} and has capacity equal to the specified size. */
    public LongBuffer getLongBuffer(int index, int size) { return memLongBuffer(get(index), size); }

    /** Returns a {@link FloatBuffer} instance that starts at the address found at the specified {@code index} and has capacity equal to the specified size. */
    public FloatBuffer getFloatBuffer(int index, int size) { return memFloatBuffer(get(index), size); }

    /** Returns a {@link DoubleBuffer} instance that starts at the address found at the specified {@code index} and has capacity equal to the specified size. */
    public DoubleBuffer getDoubleBuffer(int index, int size) { return memDoubleBuffer(get(index), size); }

    /** Returns a {@code PointerBuffer} instance that starts at the address found at the specified {@code index} and has capacity equal to the specified size. */
    public PointerBuffer getPointerBuffer(int index, int size) { return memPointerBuffer(get(index), size); }

    /** Decodes the ASCII string that starts at the address found at the specified {@code index}. */
    public String getStringASCII(int index) { return memASCII(get(index)); }

    /** Decodes the UTF-8 string that starts at the address found at the specified {@code index}. */
    public String getStringUTF8(int index) { return memUTF8(get(index)); }

    /** Decodes the UTF-16 string that starts at the address found at the specified {@code index}. */
    public String getStringUTF16(int index) { return memUTF16(get(index)); }

    // -- Bulk get operations --

    /** @see LongBuffer#get(long[]) */
    public PointerBuffer get(long[] dst) {
        return get(dst, 0, dst.length);
    }

    /** @see LongBuffer#get(long[], int, int) */
    public PointerBuffer get(long[] dst, int offset, int length) {
        checkFromIndexSize(offset, length, dst.length);
        var pos = position();
        if (limit() - pos < length) {
            throw new BufferUnderflowException();
        }

        getArray(pos, dst, offset, length);

        return position(pos + length);
    }

    /** @see LongBuffer#get(int, long[]) */
    public PointerBuffer get(int index, long[] dst) {
        return get(index, dst, 0, dst.length);
    }

    /** @see LongBuffer#get(int, long[], int, int) */
    public PointerBuffer get(int index, long[] dst, int offset, int length) {
        checkFromIndexSize(index, length, limit());
        checkFromIndexSize(offset, length, dst.length);

        getArray(index, dst, offset, length);

        return this;
    }

    private void getArray(int index, long[] dst, int offset, int length) {
        memCopy(address + Integer.toUnsignedLong(index) * POINTER_SIZE, dst, offset, length);
    }

    // -- Bulk put operations --

    /** See {@link LongBuffer#put(long[])}. */
    public PointerBuffer put(long[] src) {
        return put(src, 0, src.length);
    }

    /** See {@link LongBuffer#put(long[], int, int)}. */
    public PointerBuffer put(long[] src, int offset, int length) {
        checkFromIndexSize(offset, length, src.length);
        var pos = position();
        if (limit() - pos < length) {
            throw new BufferOverflowException();
        }

        putArray(pos, src, offset, length);

        return position(pos + length);
    }

    /** See {@link LongBuffer#put(int, long[])}. */
    public PointerBuffer put(int index, long[] src) {
        return put(index, src, 0, src.length);
    }

    /** See {@link LongBuffer#put(int, long[], int, int)}. */
    public PointerBuffer put(int index, long[] src, int offset, int length) {
        checkFromIndexSize(index, length, limit());
        checkFromIndexSize(offset, length, src.length);

        putArray(index, src, offset, length);

        return this;
    }

    private void putArray(int index, long[] src, int offset, int length) {
        memCopy(src, address + Integer.toUnsignedLong(index) * POINTER_SIZE, offset, length);
    }

    /**
     * Returns the current hash code of this buffer.
     *
     * <p>The hash code of a pointer buffer depends only upon its remaining elements; that is, upon the elements from {@code position()} up to, and including,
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
     * <p>Two pointer buffers are equal if, and only if,</p>
     *
     * <ol>
     * <li>They have the same element type,</li>
     * <li>They have the same number of remaining elements, and</li>
     * <li>The two sequences of remaining elements, considered
     * independently of their starting positions, are pointwise equal.</li>
     * </ol>
     *
     * <p>A pointer buffer is not equal to any other type of object.</p>
     *
     * @param o the object to which this buffer is to be compared
     *
     * @return {@code true} if, and only if, this buffer is equal to the given object
     */
    public boolean equals(@Nullable Object o) {
        if (!(o instanceof PointerBuffer that)) {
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
     * <p>Two pointer buffers are compared by comparing their sequences of remaining elements lexicographically, without regard to the starting position of
     * each sequence within its corresponding buffer.</p>
     *
     * <p>A pointer buffer is not comparable to any other type of object.</p>
     *
     * @return A negative integer, zero, or a positive integer as this buffer is less than, equal to, or greater than the specified buffer
     */
    @Override
    public int compareTo(PointerBuffer that) {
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