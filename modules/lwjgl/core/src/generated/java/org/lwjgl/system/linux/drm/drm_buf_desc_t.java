/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.system.linux.drm;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.MemoryStack.*;

/**
 * <pre>{@code
 * struct drm_buf_desc_t {
 *     int count;
 *     int size;
 *     int low_mark;
 *     int high_mark;
 *     int flags;
 *     unsigned long agp_start;
 * }}</pre>
 */
public class drm_buf_desc_t extends Struct<drm_buf_desc_t> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        COUNT,
        SIZE,
        LOW_MARK,
        HIGH_MARK,
        FLAGS,
        AGP_START;

    static {
        Layout layout = __struct(
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(CLONG_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        COUNT = layout.offsetof(0);
        SIZE = layout.offsetof(1);
        LOW_MARK = layout.offsetof(2);
        HIGH_MARK = layout.offsetof(3);
        FLAGS = layout.offsetof(4);
        AGP_START = layout.offsetof(5);
    }

    protected drm_buf_desc_t(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drm_buf_desc_t create(long address, @Nullable ByteBuffer container) {
        return new drm_buf_desc_t(address, container);
    }

    /**
     * Creates a {@code drm_buf_desc_t} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drm_buf_desc_t(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code count} field. */
    public int count() { return ncount(address()); }
    /** @return the value of the {@code size} field. */
    public int size() { return nsize(address()); }
    /** @return the value of the {@code low_mark} field. */
    public int low_mark() { return nlow_mark(address()); }
    /** @return the value of the {@code high_mark} field. */
    public int high_mark() { return nhigh_mark(address()); }
    /** @return the value of the {@code flags} field. */
    public int flags() { return nflags(address()); }
    /** @return the value of the {@code agp_start} field. */
    @NativeType("unsigned long")
    public long agp_start() { return nagp_start(address()); }

    /** Sets the specified value to the {@code count} field. */
    public drm_buf_desc_t count(int value) { ncount(address(), value); return this; }
    /** Sets the specified value to the {@code size} field. */
    public drm_buf_desc_t size(int value) { nsize(address(), value); return this; }
    /** Sets the specified value to the {@code low_mark} field. */
    public drm_buf_desc_t low_mark(int value) { nlow_mark(address(), value); return this; }
    /** Sets the specified value to the {@code high_mark} field. */
    public drm_buf_desc_t high_mark(int value) { nhigh_mark(address(), value); return this; }
    /** Sets the specified value to the {@code flags} field. */
    public drm_buf_desc_t flags(int value) { nflags(address(), value); return this; }
    /** Sets the specified value to the {@code agp_start} field. */
    public drm_buf_desc_t agp_start(@NativeType("unsigned long") long value) { nagp_start(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drm_buf_desc_t set(
        int count,
        int size,
        int low_mark,
        int high_mark,
        int flags,
        long agp_start
    ) {
        count(count);
        size(size);
        low_mark(low_mark);
        high_mark(high_mark);
        flags(flags);
        agp_start(agp_start);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drm_buf_desc_t set(drm_buf_desc_t src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drm_buf_desc_t} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drm_buf_desc_t malloc() {
        return new drm_buf_desc_t(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drm_buf_desc_t} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drm_buf_desc_t calloc() {
        return new drm_buf_desc_t(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drm_buf_desc_t} instance allocated with {@link BufferUtils}. */
    public static drm_buf_desc_t create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drm_buf_desc_t(memAddress(container), container);
    }

    /** Returns a new {@code drm_buf_desc_t} instance for the specified memory address. */
    public static drm_buf_desc_t create(long address) {
        return new drm_buf_desc_t(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drm_buf_desc_t createSafe(long address) {
        return address == NULL ? null : new drm_buf_desc_t(address, null);
    }

    /**
     * Returns a new {@link drm_buf_desc_t.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_buf_desc_t.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drm_buf_desc_t.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_buf_desc_t.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_buf_desc_t.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drm_buf_desc_t.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drm_buf_desc_t.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drm_buf_desc_t.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drm_buf_desc_t.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drm_buf_desc_t} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_buf_desc_t malloc(MemoryStack stack) {
        return new drm_buf_desc_t(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drm_buf_desc_t} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_buf_desc_t calloc(MemoryStack stack) {
        return new drm_buf_desc_t(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drm_buf_desc_t.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_buf_desc_t.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_buf_desc_t.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_buf_desc_t.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #count}. */
    public static int ncount(long struct) { return memGetInt(struct + drm_buf_desc_t.COUNT); }
    /** Unsafe version of {@link #size}. */
    public static int nsize(long struct) { return memGetInt(struct + drm_buf_desc_t.SIZE); }
    /** Unsafe version of {@link #low_mark}. */
    public static int nlow_mark(long struct) { return memGetInt(struct + drm_buf_desc_t.LOW_MARK); }
    /** Unsafe version of {@link #high_mark}. */
    public static int nhigh_mark(long struct) { return memGetInt(struct + drm_buf_desc_t.HIGH_MARK); }
    /** Unsafe version of {@link #flags}. */
    public static int nflags(long struct) { return memGetInt(struct + drm_buf_desc_t.FLAGS); }
    /** Unsafe version of {@link #agp_start}. */
    public static long nagp_start(long struct) { return memGetCLong(struct + drm_buf_desc_t.AGP_START); }

    /** Unsafe version of {@link #count(int) count}. */
    public static void ncount(long struct, int value) { memPutInt(struct + drm_buf_desc_t.COUNT, value); }
    /** Unsafe version of {@link #size(int) size}. */
    public static void nsize(long struct, int value) { memPutInt(struct + drm_buf_desc_t.SIZE, value); }
    /** Unsafe version of {@link #low_mark(int) low_mark}. */
    public static void nlow_mark(long struct, int value) { memPutInt(struct + drm_buf_desc_t.LOW_MARK, value); }
    /** Unsafe version of {@link #high_mark(int) high_mark}. */
    public static void nhigh_mark(long struct, int value) { memPutInt(struct + drm_buf_desc_t.HIGH_MARK, value); }
    /** Unsafe version of {@link #flags(int) flags}. */
    public static void nflags(long struct, int value) { memPutInt(struct + drm_buf_desc_t.FLAGS, value); }
    /** Unsafe version of {@link #agp_start(long) agp_start}. */
    public static void nagp_start(long struct, long value) { memPutCLong(struct + drm_buf_desc_t.AGP_START, value); }

    // -----------------------------------

    /** An array of {@link drm_buf_desc_t} structs. */
    public static class Buffer extends StructBuffer<drm_buf_desc_t, Buffer> implements NativeResource {

        private static final drm_buf_desc_t ELEMENT_FACTORY = drm_buf_desc_t.create(-1L);

        /**
         * Creates a new {@code drm_buf_desc_t.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drm_buf_desc_t#SIZEOF}, and its mark will be undefined.</p>
         *
         * <p>The created buffer instance holds a strong reference to the container object.</p>
         */
        public Buffer(ByteBuffer container) {
            super(container, container.remaining() / SIZEOF);
        }

        public Buffer(long address, int cap) {
            super(address, null, -1, 0, cap, cap);
        }

        Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
            super(address, container, mark, pos, lim, cap);
        }

        @Override
        protected Buffer self() {
            return this;
        }

        @Override
        protected Buffer create(long address, @Nullable ByteBuffer container, int mark, int position, int limit, int capacity) {
            return new Buffer(address, container, mark, position, limit, capacity);
        }

        @Override
        protected drm_buf_desc_t getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code count} field. */
        public int count() { return drm_buf_desc_t.ncount(address()); }
        /** @return the value of the {@code size} field. */
        public int size() { return drm_buf_desc_t.nsize(address()); }
        /** @return the value of the {@code low_mark} field. */
        public int low_mark() { return drm_buf_desc_t.nlow_mark(address()); }
        /** @return the value of the {@code high_mark} field. */
        public int high_mark() { return drm_buf_desc_t.nhigh_mark(address()); }
        /** @return the value of the {@code flags} field. */
        public int flags() { return drm_buf_desc_t.nflags(address()); }
        /** @return the value of the {@code agp_start} field. */
        @NativeType("unsigned long")
        public long agp_start() { return drm_buf_desc_t.nagp_start(address()); }

        /** Sets the specified value to the {@code count} field. */
        public drm_buf_desc_t.Buffer count(int value) { drm_buf_desc_t.ncount(address(), value); return this; }
        /** Sets the specified value to the {@code size} field. */
        public drm_buf_desc_t.Buffer size(int value) { drm_buf_desc_t.nsize(address(), value); return this; }
        /** Sets the specified value to the {@code low_mark} field. */
        public drm_buf_desc_t.Buffer low_mark(int value) { drm_buf_desc_t.nlow_mark(address(), value); return this; }
        /** Sets the specified value to the {@code high_mark} field. */
        public drm_buf_desc_t.Buffer high_mark(int value) { drm_buf_desc_t.nhigh_mark(address(), value); return this; }
        /** Sets the specified value to the {@code flags} field. */
        public drm_buf_desc_t.Buffer flags(int value) { drm_buf_desc_t.nflags(address(), value); return this; }
        /** Sets the specified value to the {@code agp_start} field. */
        public drm_buf_desc_t.Buffer agp_start(@NativeType("unsigned long") long value) { drm_buf_desc_t.nagp_start(address(), value); return this; }

    }

}