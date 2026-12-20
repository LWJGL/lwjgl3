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
 * struct drm_ctx_priv_map_t {
 *     unsigned int ctx_id;
 *     void * handle;
 * }}</pre>
 */
public class drm_ctx_priv_map_t extends Struct<drm_ctx_priv_map_t> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        CTX_ID,
        HANDLE;

    static {
        Layout layout = __struct(
            __member(4),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        CTX_ID = layout.offsetof(0);
        HANDLE = layout.offsetof(1);
    }

    protected drm_ctx_priv_map_t(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drm_ctx_priv_map_t create(long address, @Nullable ByteBuffer container) {
        return new drm_ctx_priv_map_t(address, container);
    }

    /**
     * Creates a {@code drm_ctx_priv_map_t} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drm_ctx_priv_map_t(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code ctx_id} field. */
    @NativeType("unsigned int")
    public int ctx_id() { return nctx_id(address()); }
    /** @return a {@link ByteBuffer} view of the data pointed to by the {@code handle} field. */
    @NativeType("void *")
    public ByteBuffer handle(int capacity) { return nhandle(address(), capacity); }

    /** Sets the specified value to the {@code ctx_id} field. */
    public drm_ctx_priv_map_t ctx_id(@NativeType("unsigned int") int value) { nctx_id(address(), value); return this; }
    /** Sets the address of the specified {@link ByteBuffer} to the {@code handle} field. */
    public drm_ctx_priv_map_t handle(@NativeType("void *") ByteBuffer value) { nhandle(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drm_ctx_priv_map_t set(
        int ctx_id,
        ByteBuffer handle
    ) {
        ctx_id(ctx_id);
        handle(handle);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drm_ctx_priv_map_t set(drm_ctx_priv_map_t src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drm_ctx_priv_map_t} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drm_ctx_priv_map_t malloc() {
        return new drm_ctx_priv_map_t(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drm_ctx_priv_map_t} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drm_ctx_priv_map_t calloc() {
        return new drm_ctx_priv_map_t(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drm_ctx_priv_map_t} instance allocated with {@link BufferUtils}. */
    public static drm_ctx_priv_map_t create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drm_ctx_priv_map_t(memAddress(container), container);
    }

    /** Returns a new {@code drm_ctx_priv_map_t} instance for the specified memory address. */
    public static drm_ctx_priv_map_t create(long address) {
        return new drm_ctx_priv_map_t(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drm_ctx_priv_map_t createSafe(long address) {
        return address == NULL ? null : new drm_ctx_priv_map_t(address, null);
    }

    /**
     * Returns a new {@link drm_ctx_priv_map_t.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_ctx_priv_map_t.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drm_ctx_priv_map_t.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_ctx_priv_map_t.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_ctx_priv_map_t.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drm_ctx_priv_map_t.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drm_ctx_priv_map_t.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drm_ctx_priv_map_t.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drm_ctx_priv_map_t.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drm_ctx_priv_map_t} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_ctx_priv_map_t malloc(MemoryStack stack) {
        return new drm_ctx_priv_map_t(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drm_ctx_priv_map_t} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_ctx_priv_map_t calloc(MemoryStack stack) {
        return new drm_ctx_priv_map_t(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drm_ctx_priv_map_t.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_ctx_priv_map_t.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_ctx_priv_map_t.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_ctx_priv_map_t.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #ctx_id}. */
    public static int nctx_id(long struct) { return memGetInt(struct + drm_ctx_priv_map_t.CTX_ID); }
    /** Unsafe version of {@link #handle(int) handle}. */
    public static ByteBuffer nhandle(long struct, int capacity) { return memByteBuffer(memGetAddress(struct + drm_ctx_priv_map_t.HANDLE), capacity); }

    /** Unsafe version of {@link #ctx_id(int) ctx_id}. */
    public static void nctx_id(long struct, int value) { memPutInt(struct + drm_ctx_priv_map_t.CTX_ID, value); }
    /** Unsafe version of {@link #handle(ByteBuffer) handle}. */
    public static void nhandle(long struct, ByteBuffer value) { memPutAddress(struct + drm_ctx_priv_map_t.HANDLE, memAddress(value)); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + drm_ctx_priv_map_t.HANDLE));
    }

    // -----------------------------------

    /** An array of {@link drm_ctx_priv_map_t} structs. */
    public static class Buffer extends StructBuffer<drm_ctx_priv_map_t, Buffer> implements NativeResource {

        private static final drm_ctx_priv_map_t ELEMENT_FACTORY = drm_ctx_priv_map_t.create(-1L);

        /**
         * Creates a new {@code drm_ctx_priv_map_t.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drm_ctx_priv_map_t#SIZEOF}, and its mark will be undefined.</p>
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
        protected drm_ctx_priv_map_t getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code ctx_id} field. */
        @NativeType("unsigned int")
        public int ctx_id() { return drm_ctx_priv_map_t.nctx_id(address()); }
        /** @return a {@link ByteBuffer} view of the data pointed to by the {@code handle} field. */
        @NativeType("void *")
        public ByteBuffer handle(int capacity) { return drm_ctx_priv_map_t.nhandle(address(), capacity); }

        /** Sets the specified value to the {@code ctx_id} field. */
        public drm_ctx_priv_map_t.Buffer ctx_id(@NativeType("unsigned int") int value) { drm_ctx_priv_map_t.nctx_id(address(), value); return this; }
        /** Sets the address of the specified {@link ByteBuffer} to the {@code handle} field. */
        public drm_ctx_priv_map_t.Buffer handle(@NativeType("void *") ByteBuffer value) { drm_ctx_priv_map_t.nhandle(address(), value); return this; }

    }

}