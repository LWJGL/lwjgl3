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
 * struct drm_buf_pub_t {
 *     int idx;
 *     int total;
 *     int used;
 *     void * address;
 * }}</pre>
 */
public class drm_buf_pub_t extends Struct<drm_buf_pub_t> implements NativeResource {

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

    protected drm_buf_pub_t(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drm_buf_pub_t create(long address, @Nullable ByteBuffer container) {
        return new drm_buf_pub_t(address, container);
    }

    /**
     * Creates a {@code drm_buf_pub_t} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drm_buf_pub_t(ByteBuffer container) {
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
    /** @return a {@link ByteBuffer} view of the data pointed to by the {@code address} field. */
    @NativeType("void *")
    public ByteBuffer address$(int capacity) { return naddress$(address(), capacity); }

    /** Sets the specified value to the {@code idx} field. */
    public drm_buf_pub_t idx(int value) { nidx(address(), value); return this; }
    /** Sets the specified value to the {@code total} field. */
    public drm_buf_pub_t total(int value) { ntotal(address(), value); return this; }
    /** Sets the specified value to the {@code used} field. */
    public drm_buf_pub_t used(int value) { nused(address(), value); return this; }
    /** Sets the address of the specified {@link ByteBuffer} to the {@code address} field. */
    public drm_buf_pub_t address$(@NativeType("void *") ByteBuffer value) { naddress$(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drm_buf_pub_t set(
        int idx,
        int total,
        int used,
        ByteBuffer address$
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
    public drm_buf_pub_t set(drm_buf_pub_t src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drm_buf_pub_t} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drm_buf_pub_t malloc() {
        return new drm_buf_pub_t(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drm_buf_pub_t} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drm_buf_pub_t calloc() {
        return new drm_buf_pub_t(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drm_buf_pub_t} instance allocated with {@link BufferUtils}. */
    public static drm_buf_pub_t create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drm_buf_pub_t(memAddress(container), container);
    }

    /** Returns a new {@code drm_buf_pub_t} instance for the specified memory address. */
    public static drm_buf_pub_t create(long address) {
        return new drm_buf_pub_t(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drm_buf_pub_t createSafe(long address) {
        return address == NULL ? null : new drm_buf_pub_t(address, null);
    }

    /**
     * Returns a new {@link drm_buf_pub_t.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_buf_pub_t.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drm_buf_pub_t.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_buf_pub_t.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_buf_pub_t.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drm_buf_pub_t.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drm_buf_pub_t.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drm_buf_pub_t.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drm_buf_pub_t.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drm_buf_pub_t} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_buf_pub_t malloc(MemoryStack stack) {
        return new drm_buf_pub_t(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drm_buf_pub_t} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_buf_pub_t calloc(MemoryStack stack) {
        return new drm_buf_pub_t(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drm_buf_pub_t.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_buf_pub_t.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_buf_pub_t.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_buf_pub_t.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #idx}. */
    public static int nidx(long struct) { return memGetInt(struct + drm_buf_pub_t.IDX); }
    /** Unsafe version of {@link #total}. */
    public static int ntotal(long struct) { return memGetInt(struct + drm_buf_pub_t.TOTAL); }
    /** Unsafe version of {@link #used}. */
    public static int nused(long struct) { return memGetInt(struct + drm_buf_pub_t.USED); }
    /** Unsafe version of {@link #address$(int) address$}. */
    public static ByteBuffer naddress$(long struct, int capacity) { return memByteBuffer(memGetAddress(struct + drm_buf_pub_t.ADDRESS), capacity); }

    /** Unsafe version of {@link #idx(int) idx}. */
    public static void nidx(long struct, int value) { memPutInt(struct + drm_buf_pub_t.IDX, value); }
    /** Unsafe version of {@link #total(int) total}. */
    public static void ntotal(long struct, int value) { memPutInt(struct + drm_buf_pub_t.TOTAL, value); }
    /** Unsafe version of {@link #used(int) used}. */
    public static void nused(long struct, int value) { memPutInt(struct + drm_buf_pub_t.USED, value); }
    /** Unsafe version of {@link #address$(ByteBuffer) address$}. */
    public static void naddress$(long struct, ByteBuffer value) { memPutAddress(struct + drm_buf_pub_t.ADDRESS, memAddress(value)); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + drm_buf_pub_t.ADDRESS));
    }

    // -----------------------------------

    /** An array of {@link drm_buf_pub_t} structs. */
    public static class Buffer extends StructBuffer<drm_buf_pub_t, Buffer> implements NativeResource {

        private static final drm_buf_pub_t ELEMENT_FACTORY = drm_buf_pub_t.create(-1L);

        /**
         * Creates a new {@code drm_buf_pub_t.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drm_buf_pub_t#SIZEOF}, and its mark will be undefined.</p>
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
        protected drm_buf_pub_t getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code idx} field. */
        public int idx() { return drm_buf_pub_t.nidx(address()); }
        /** @return the value of the {@code total} field. */
        public int total() { return drm_buf_pub_t.ntotal(address()); }
        /** @return the value of the {@code used} field. */
        public int used() { return drm_buf_pub_t.nused(address()); }
        /** @return a {@link ByteBuffer} view of the data pointed to by the {@code address} field. */
        @NativeType("void *")
        public ByteBuffer address$(int capacity) { return drm_buf_pub_t.naddress$(address(), capacity); }

        /** Sets the specified value to the {@code idx} field. */
        public drm_buf_pub_t.Buffer idx(int value) { drm_buf_pub_t.nidx(address(), value); return this; }
        /** Sets the specified value to the {@code total} field. */
        public drm_buf_pub_t.Buffer total(int value) { drm_buf_pub_t.ntotal(address(), value); return this; }
        /** Sets the specified value to the {@code used} field. */
        public drm_buf_pub_t.Buffer used(int value) { drm_buf_pub_t.nused(address(), value); return this; }
        /** Sets the address of the specified {@link ByteBuffer} to the {@code address} field. */
        public drm_buf_pub_t.Buffer address$(@NativeType("void *") ByteBuffer value) { drm_buf_pub_t.naddress$(address(), value); return this; }

    }

}