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
 * <pre><code>
 * struct drm_ctx_res_t {
 *     int count;
 *     {@link drm_ctx struct drm_ctx} * contexts;
 * }</code></pre>
 */
public class drm_ctx_res_t extends Struct<drm_ctx_res_t> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        COUNT,
        CONTEXTS;

    static {
        Layout layout = __struct(
            __member(4),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        COUNT = layout.offsetof(0);
        CONTEXTS = layout.offsetof(1);
    }

    protected drm_ctx_res_t(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drm_ctx_res_t create(long address, @Nullable ByteBuffer container) {
        return new drm_ctx_res_t(address, container);
    }

    /**
     * Creates a {@code drm_ctx_res_t} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drm_ctx_res_t(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code count} field. */
    public int count() { return ncount(address()); }
    /** @return a {@link drm_ctx} view of the struct pointed to by the {@code contexts} field. */
    @NativeType("struct drm_ctx *")
    public drm_ctx contexts() { return ncontexts(address()); }

    /** Sets the specified value to the {@code count} field. */
    public drm_ctx_res_t count(int value) { ncount(address(), value); return this; }
    /** Sets the address of the specified {@link drm_ctx} to the {@code contexts} field. */
    public drm_ctx_res_t contexts(@NativeType("struct drm_ctx *") drm_ctx value) { ncontexts(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drm_ctx_res_t set(
        int count,
        drm_ctx contexts
    ) {
        count(count);
        contexts(contexts);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drm_ctx_res_t set(drm_ctx_res_t src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drm_ctx_res_t} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drm_ctx_res_t malloc() {
        return new drm_ctx_res_t(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drm_ctx_res_t} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drm_ctx_res_t calloc() {
        return new drm_ctx_res_t(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drm_ctx_res_t} instance allocated with {@link BufferUtils}. */
    public static drm_ctx_res_t create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drm_ctx_res_t(memAddress(container), container);
    }

    /** Returns a new {@code drm_ctx_res_t} instance for the specified memory address. */
    public static drm_ctx_res_t create(long address) {
        return new drm_ctx_res_t(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drm_ctx_res_t createSafe(long address) {
        return address == NULL ? null : new drm_ctx_res_t(address, null);
    }

    /**
     * Returns a new {@link drm_ctx_res_t.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_ctx_res_t.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drm_ctx_res_t.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_ctx_res_t.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_ctx_res_t.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drm_ctx_res_t.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drm_ctx_res_t.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drm_ctx_res_t.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drm_ctx_res_t.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drm_ctx_res_t} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_ctx_res_t malloc(MemoryStack stack) {
        return new drm_ctx_res_t(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drm_ctx_res_t} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_ctx_res_t calloc(MemoryStack stack) {
        return new drm_ctx_res_t(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drm_ctx_res_t.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_ctx_res_t.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_ctx_res_t.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_ctx_res_t.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #count}. */
    public static int ncount(long struct) { return memGetInt(struct + drm_ctx_res_t.COUNT); }
    /** Unsafe version of {@link #contexts}. */
    public static drm_ctx ncontexts(long struct) { return drm_ctx.create(memGetAddress(struct + drm_ctx_res_t.CONTEXTS)); }

    /** Unsafe version of {@link #count(int) count}. */
    public static void ncount(long struct, int value) { memPutInt(struct + drm_ctx_res_t.COUNT, value); }
    /** Unsafe version of {@link #contexts(drm_ctx) contexts}. */
    public static void ncontexts(long struct, drm_ctx value) { memPutAddress(struct + drm_ctx_res_t.CONTEXTS, value.address()); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + drm_ctx_res_t.CONTEXTS));
    }

    // -----------------------------------

    /** An array of {@link drm_ctx_res_t} structs. */
    public static class Buffer extends StructBuffer<drm_ctx_res_t, Buffer> implements NativeResource {

        private static final drm_ctx_res_t ELEMENT_FACTORY = drm_ctx_res_t.create(-1L);

        /**
         * Creates a new {@code drm_ctx_res_t.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drm_ctx_res_t#SIZEOF}, and its mark will be undefined.</p>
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
        protected drm_ctx_res_t getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code count} field. */
        public int count() { return drm_ctx_res_t.ncount(address()); }
        /** @return a {@link drm_ctx} view of the struct pointed to by the {@code contexts} field. */
        @NativeType("struct drm_ctx *")
        public drm_ctx contexts() { return drm_ctx_res_t.ncontexts(address()); }

        /** Sets the specified value to the {@code count} field. */
        public drm_ctx_res_t.Buffer count(int value) { drm_ctx_res_t.ncount(address(), value); return this; }
        /** Sets the address of the specified {@link drm_ctx} to the {@code contexts} field. */
        public drm_ctx_res_t.Buffer contexts(@NativeType("struct drm_ctx *") drm_ctx value) { drm_ctx_res_t.ncontexts(address(), value); return this; }

    }

}