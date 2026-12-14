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
 * struct drm_agp_binding {
 *     unsigned long handle;
 *     unsigned long offset;
 * }}</pre>
 */
@NativeType("struct drm_agp_binding")
public class drm_agp_binding extends Struct<drm_agp_binding> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        HANDLE,
        OFFSET;

    static {
        Layout layout = __struct(
            __member(CLONG_SIZE),
            __member(CLONG_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        HANDLE = layout.offsetof(0);
        OFFSET = layout.offsetof(1);
    }

    protected drm_agp_binding(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drm_agp_binding create(long address, @Nullable ByteBuffer container) {
        return new drm_agp_binding(address, container);
    }

    /**
     * Creates a {@code drm_agp_binding} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drm_agp_binding(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code handle} field. */
    @NativeType("unsigned long")
    public long handle() { return nhandle(address()); }
    /** @return the value of the {@code offset} field. */
    @NativeType("unsigned long")
    public long offset() { return noffset(address()); }

    /** Sets the specified value to the {@code handle} field. */
    public drm_agp_binding handle(@NativeType("unsigned long") long value) { nhandle(address(), value); return this; }
    /** Sets the specified value to the {@code offset} field. */
    public drm_agp_binding offset(@NativeType("unsigned long") long value) { noffset(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drm_agp_binding set(
        long handle,
        long offset
    ) {
        handle(handle);
        offset(offset);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drm_agp_binding set(drm_agp_binding src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drm_agp_binding} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drm_agp_binding malloc() {
        return new drm_agp_binding(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drm_agp_binding} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drm_agp_binding calloc() {
        return new drm_agp_binding(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drm_agp_binding} instance allocated with {@link BufferUtils}. */
    public static drm_agp_binding create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drm_agp_binding(memAddress(container), container);
    }

    /** Returns a new {@code drm_agp_binding} instance for the specified memory address. */
    public static drm_agp_binding create(long address) {
        return new drm_agp_binding(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drm_agp_binding createSafe(long address) {
        return address == NULL ? null : new drm_agp_binding(address, null);
    }

    /**
     * Returns a new {@link drm_agp_binding.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_agp_binding.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drm_agp_binding.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_agp_binding.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_agp_binding.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drm_agp_binding.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drm_agp_binding.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drm_agp_binding.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drm_agp_binding.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drm_agp_binding} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_agp_binding malloc(MemoryStack stack) {
        return new drm_agp_binding(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drm_agp_binding} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_agp_binding calloc(MemoryStack stack) {
        return new drm_agp_binding(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drm_agp_binding.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_agp_binding.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_agp_binding.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_agp_binding.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #handle}. */
    public static long nhandle(long struct) { return memGetCLong(struct + drm_agp_binding.HANDLE); }
    /** Unsafe version of {@link #offset}. */
    public static long noffset(long struct) { return memGetCLong(struct + drm_agp_binding.OFFSET); }

    /** Unsafe version of {@link #handle(long) handle}. */
    public static void nhandle(long struct, long value) { memPutCLong(struct + drm_agp_binding.HANDLE, value); }
    /** Unsafe version of {@link #offset(long) offset}. */
    public static void noffset(long struct, long value) { memPutCLong(struct + drm_agp_binding.OFFSET, value); }

    // -----------------------------------

    /** An array of {@link drm_agp_binding} structs. */
    public static class Buffer extends StructBuffer<drm_agp_binding, Buffer> implements NativeResource {

        private static final drm_agp_binding ELEMENT_FACTORY = drm_agp_binding.create(-1L);

        /**
         * Creates a new {@code drm_agp_binding.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drm_agp_binding#SIZEOF}, and its mark will be undefined.</p>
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
        protected drm_agp_binding getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code handle} field. */
        @NativeType("unsigned long")
        public long handle() { return drm_agp_binding.nhandle(address()); }
        /** @return the value of the {@code offset} field. */
        @NativeType("unsigned long")
        public long offset() { return drm_agp_binding.noffset(address()); }

        /** Sets the specified value to the {@code handle} field. */
        public drm_agp_binding.Buffer handle(@NativeType("unsigned long") long value) { drm_agp_binding.nhandle(address(), value); return this; }
        /** Sets the specified value to the {@code offset} field. */
        public drm_agp_binding.Buffer offset(@NativeType("unsigned long") long value) { drm_agp_binding.noffset(address(), value); return this; }

    }

}