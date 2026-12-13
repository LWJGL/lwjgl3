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

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.MemoryStack.*;

/**
 * <pre>{@code
 * struct drmBuf {
 *     int idx;
 *     int total;
 *     int used;
 *     drmAddress address;
 * }}</pre>
 */
public class drmBuf extends Struct<drmBuf> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        IDX,
        TOTAL,
        USED,
        ADDRESS;

    static {
        Layout layout = __struct(
            __member(4),
            __member(4),
            __member(4),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        IDX = layout.offsetof(0);
        TOTAL = layout.offsetof(1);
        USED = layout.offsetof(2);
        ADDRESS = layout.offsetof(3);
    }

    protected drmBuf(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drmBuf create(long address, @Nullable ByteBuffer container) {
        return new drmBuf(address, container);
    }

    /**
     * Creates a {@code drmBuf} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drmBuf(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code idx} field. */
    public int idx() { return nidx(address()); }
    /** @return the value of the {@code total} field. */
    public int total() { return ntotal(address()); }
    /** @return the value of the {@code used} field. */
    public int used() { return nused(address()); }
    /** @return the value of the {@code address} field. */
    @NativeType("drmAddress")
    public long address$() { return naddress$(address()); }

    /** Sets the specified value to the {@code idx} field. */
    public drmBuf idx(int value) { nidx(address(), value); return this; }
    /** Sets the specified value to the {@code total} field. */
    public drmBuf total(int value) { ntotal(address(), value); return this; }
    /** Sets the specified value to the {@code used} field. */
    public drmBuf used(int value) { nused(address(), value); return this; }
    /** Sets the specified value to the {@code address} field. */
    public drmBuf address$(@NativeType("drmAddress") long value) { naddress$(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drmBuf set(
        int idx,
        int total,
        int used,
        long address$
    ) {
        idx(idx);
        total(total);
        used(used);
        address$(address$);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drmBuf set(drmBuf src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drmBuf} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drmBuf malloc() {
        return new drmBuf(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drmBuf} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drmBuf calloc() {
        return new drmBuf(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drmBuf} instance allocated with {@link BufferUtils}. */
    public static drmBuf create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drmBuf(memAddress(container), container);
    }

    /** Returns a new {@code drmBuf} instance for the specified memory address. */
    public static drmBuf create(long address) {
        return new drmBuf(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drmBuf createSafe(long address) {
        return address == NULL ? null : new drmBuf(address, null);
    }

    /**
     * Returns a new {@link drmBuf.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmBuf.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drmBuf.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmBuf.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmBuf.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drmBuf.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drmBuf.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drmBuf.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drmBuf.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drmBuf} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drmBuf malloc(MemoryStack stack) {
        return new drmBuf(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drmBuf} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drmBuf calloc(MemoryStack stack) {
        return new drmBuf(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drmBuf.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmBuf.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmBuf.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmBuf.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #idx}. */
    public static int nidx(long struct) { return memGetInt(struct + drmBuf.IDX); }
    /** Unsafe version of {@link #total}. */
    public static int ntotal(long struct) { return memGetInt(struct + drmBuf.TOTAL); }
    /** Unsafe version of {@link #used}. */
    public static int nused(long struct) { return memGetInt(struct + drmBuf.USED); }
    /** Unsafe version of {@link #address$}. */
    public static long naddress$(long struct) { return memGetAddress(struct + drmBuf.ADDRESS); }

    /** Unsafe version of {@link #idx(int) idx}. */
    public static void nidx(long struct, int value) { memPutInt(struct + drmBuf.IDX, value); }
    /** Unsafe version of {@link #total(int) total}. */
    public static void ntotal(long struct, int value) { memPutInt(struct + drmBuf.TOTAL, value); }
    /** Unsafe version of {@link #used(int) used}. */
    public static void nused(long struct, int value) { memPutInt(struct + drmBuf.USED, value); }
    /** Unsafe version of {@link #address$(long) address$}. */
    public static void naddress$(long struct, long value) { memPutAddress(struct + drmBuf.ADDRESS, check(value)); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + drmBuf.ADDRESS));
    }

    // -----------------------------------

    /** An array of {@link drmBuf} structs. */
    public static class Buffer extends StructBuffer<drmBuf, Buffer> implements NativeResource {

        private static final drmBuf ELEMENT_FACTORY = drmBuf.create(-1L);

        /**
         * Creates a new {@code drmBuf.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drmBuf#SIZEOF}, and its mark will be undefined.</p>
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
        protected drmBuf getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code idx} field. */
        public int idx() { return drmBuf.nidx(address()); }
        /** @return the value of the {@code total} field. */
        public int total() { return drmBuf.ntotal(address()); }
        /** @return the value of the {@code used} field. */
        public int used() { return drmBuf.nused(address()); }
        /** @return the value of the {@code address} field. */
        @NativeType("drmAddress")
        public long address$() { return drmBuf.naddress$(address()); }

        /** Sets the specified value to the {@code idx} field. */
        public drmBuf.Buffer idx(int value) { drmBuf.nidx(address(), value); return this; }
        /** Sets the specified value to the {@code total} field. */
        public drmBuf.Buffer total(int value) { drmBuf.ntotal(address(), value); return this; }
        /** Sets the specified value to the {@code used} field. */
        public drmBuf.Buffer used(int value) { drmBuf.nused(address(), value); return this; }
        /** Sets the specified value to the {@code address} field. */
        public drmBuf.Buffer address$(@NativeType("drmAddress") long value) { drmBuf.naddress$(address(), value); return this; }

    }

}