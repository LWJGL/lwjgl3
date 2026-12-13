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
 * struct drm_ctx_t {
 *     drm_context_t handle;
 *     enum drm_ctx_flags flags;
 * }}</pre>
 */
public class drm_ctx_t extends Struct<drm_ctx_t> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        HANDLE,
        FLAGS;

    static {
        Layout layout = __struct(
            __member(4),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        HANDLE = layout.offsetof(0);
        FLAGS = layout.offsetof(1);
    }

    protected drm_ctx_t(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drm_ctx_t create(long address, @Nullable ByteBuffer container) {
        return new drm_ctx_t(address, container);
    }

    /**
     * Creates a {@code drm_ctx_t} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drm_ctx_t(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code handle} field. */
    @NativeType("drm_context_t")
    public int handle() { return nhandle(address()); }
    /** @return the value of the {@code flags} field. */
    @NativeType("enum drm_ctx_flags")
    public int flags() { return nflags(address()); }

    /** Sets the specified value to the {@code handle} field. */
    public drm_ctx_t handle(@NativeType("drm_context_t") int value) { nhandle(address(), value); return this; }
    /** Sets the specified value to the {@code flags} field. */
    public drm_ctx_t flags(@NativeType("enum drm_ctx_flags") int value) { nflags(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drm_ctx_t set(
        int handle,
        int flags
    ) {
        handle(handle);
        flags(flags);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drm_ctx_t set(drm_ctx_t src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drm_ctx_t} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drm_ctx_t malloc() {
        return new drm_ctx_t(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drm_ctx_t} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drm_ctx_t calloc() {
        return new drm_ctx_t(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drm_ctx_t} instance allocated with {@link BufferUtils}. */
    public static drm_ctx_t create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drm_ctx_t(memAddress(container), container);
    }

    /** Returns a new {@code drm_ctx_t} instance for the specified memory address. */
    public static drm_ctx_t create(long address) {
        return new drm_ctx_t(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drm_ctx_t createSafe(long address) {
        return address == NULL ? null : new drm_ctx_t(address, null);
    }

    /**
     * Returns a new {@link drm_ctx_t.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_ctx_t.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drm_ctx_t.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_ctx_t.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_ctx_t.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drm_ctx_t.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drm_ctx_t.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drm_ctx_t.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drm_ctx_t.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drm_ctx_t} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_ctx_t malloc(MemoryStack stack) {
        return new drm_ctx_t(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drm_ctx_t} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_ctx_t calloc(MemoryStack stack) {
        return new drm_ctx_t(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drm_ctx_t.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_ctx_t.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_ctx_t.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_ctx_t.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #handle}. */
    public static int nhandle(long struct) { return memGetInt(struct + drm_ctx_t.HANDLE); }
    /** Unsafe version of {@link #flags}. */
    public static int nflags(long struct) { return memGetInt(struct + drm_ctx_t.FLAGS); }

    /** Unsafe version of {@link #handle(int) handle}. */
    public static void nhandle(long struct, int value) { memPutInt(struct + drm_ctx_t.HANDLE, value); }
    /** Unsafe version of {@link #flags(int) flags}. */
    public static void nflags(long struct, int value) { memPutInt(struct + drm_ctx_t.FLAGS, value); }

    // -----------------------------------

    /** An array of {@link drm_ctx_t} structs. */
    public static class Buffer extends StructBuffer<drm_ctx_t, Buffer> implements NativeResource {

        private static final drm_ctx_t ELEMENT_FACTORY = drm_ctx_t.create(-1L);

        /**
         * Creates a new {@code drm_ctx_t.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drm_ctx_t#SIZEOF}, and its mark will be undefined.</p>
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
        protected drm_ctx_t getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code handle} field. */
        @NativeType("drm_context_t")
        public int handle() { return drm_ctx_t.nhandle(address()); }
        /** @return the value of the {@code flags} field. */
        @NativeType("enum drm_ctx_flags")
        public int flags() { return drm_ctx_t.nflags(address()); }

        /** Sets the specified value to the {@code handle} field. */
        public drm_ctx_t.Buffer handle(@NativeType("drm_context_t") int value) { drm_ctx_t.nhandle(address(), value); return this; }
        /** Sets the specified value to the {@code flags} field. */
        public drm_ctx_t.Buffer flags(@NativeType("enum drm_ctx_flags") int value) { drm_ctx_t.nflags(address(), value); return this; }

    }

}