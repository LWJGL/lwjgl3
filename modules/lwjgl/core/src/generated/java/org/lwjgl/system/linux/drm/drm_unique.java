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
 * struct drm_unique {
 *     __kernel_size_t unique_len;
 *     char * unique;
 * }}</pre>
 */
@NativeType("struct drm_unique")
public class drm_unique extends Struct<drm_unique> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        UNIQUE_LEN,
        UNIQUE;

    static {
        Layout layout = __struct(
            __member(POINTER_SIZE),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        UNIQUE_LEN = layout.offsetof(0);
        UNIQUE = layout.offsetof(1);
    }

    protected drm_unique(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drm_unique create(long address, @Nullable ByteBuffer container) {
        return new drm_unique(address, container);
    }

    /**
     * Creates a {@code drm_unique} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drm_unique(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code unique_len} field. */
    @NativeType("__kernel_size_t")
    public long unique_len() { return nunique_len(address()); }
    /** @return a {@link ByteBuffer} view of the data pointed to by the {@code unique} field. */
    @NativeType("char *")
    public ByteBuffer unique(int capacity) { return nunique(address(), capacity); }

    /** Sets the specified value to the {@code unique_len} field. */
    public drm_unique unique_len(@NativeType("__kernel_size_t") long value) { nunique_len(address(), value); return this; }
    /** Sets the address of the specified {@link ByteBuffer} to the {@code unique} field. */
    public drm_unique unique(@NativeType("char *") ByteBuffer value) { nunique(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drm_unique set(
        long unique_len,
        ByteBuffer unique
    ) {
        unique_len(unique_len);
        unique(unique);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drm_unique set(drm_unique src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drm_unique} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drm_unique malloc() {
        return new drm_unique(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drm_unique} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drm_unique calloc() {
        return new drm_unique(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drm_unique} instance allocated with {@link BufferUtils}. */
    public static drm_unique create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drm_unique(memAddress(container), container);
    }

    /** Returns a new {@code drm_unique} instance for the specified memory address. */
    public static drm_unique create(long address) {
        return new drm_unique(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drm_unique createSafe(long address) {
        return address == NULL ? null : new drm_unique(address, null);
    }

    /**
     * Returns a new {@link drm_unique.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_unique.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drm_unique.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_unique.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_unique.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drm_unique.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drm_unique.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drm_unique.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drm_unique.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drm_unique} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_unique malloc(MemoryStack stack) {
        return new drm_unique(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drm_unique} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_unique calloc(MemoryStack stack) {
        return new drm_unique(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drm_unique.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_unique.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_unique.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_unique.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #unique_len}. */
    public static long nunique_len(long struct) { return memGetAddress(struct + drm_unique.UNIQUE_LEN); }
    /** Unsafe version of {@link #unique(int) unique}. */
    public static ByteBuffer nunique(long struct, int capacity) { return memByteBuffer(memGetAddress(struct + drm_unique.UNIQUE), capacity); }

    /** Unsafe version of {@link #unique_len(long) unique_len}. */
    public static void nunique_len(long struct, long value) { memPutAddress(struct + drm_unique.UNIQUE_LEN, value); }
    /** Unsafe version of {@link #unique(ByteBuffer) unique}. */
    public static void nunique(long struct, ByteBuffer value) { memPutAddress(struct + drm_unique.UNIQUE, memAddress(value)); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + drm_unique.UNIQUE));
    }

    // -----------------------------------

    /** An array of {@link drm_unique} structs. */
    public static class Buffer extends StructBuffer<drm_unique, Buffer> implements NativeResource {

        private static final drm_unique ELEMENT_FACTORY = drm_unique.create(-1L);

        /**
         * Creates a new {@code drm_unique.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drm_unique#SIZEOF}, and its mark will be undefined.</p>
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
        protected drm_unique getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code unique_len} field. */
        @NativeType("__kernel_size_t")
        public long unique_len() { return drm_unique.nunique_len(address()); }
        /** @return a {@link ByteBuffer} view of the data pointed to by the {@code unique} field. */
        @NativeType("char *")
        public ByteBuffer unique(int capacity) { return drm_unique.nunique(address(), capacity); }

        /** Sets the specified value to the {@code unique_len} field. */
        public drm_unique.Buffer unique_len(@NativeType("__kernel_size_t") long value) { drm_unique.nunique_len(address(), value); return this; }
        /** Sets the address of the specified {@link ByteBuffer} to the {@code unique} field. */
        public drm_unique.Buffer unique(@NativeType("char *") ByteBuffer value) { drm_unique.nunique(address(), value); return this; }

    }

}