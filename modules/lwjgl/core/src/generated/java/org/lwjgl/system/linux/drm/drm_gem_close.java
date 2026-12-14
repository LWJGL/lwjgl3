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
 * struct drm_gem_close {
 *     __u32 handle;
 *     __u32 pad;
 * }}</pre>
 */
@NativeType("struct drm_gem_close")
public class drm_gem_close extends Struct<drm_gem_close> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        HANDLE,
        PAD;

    static {
        Layout layout = __struct(
            __member(4),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        HANDLE = layout.offsetof(0);
        PAD = layout.offsetof(1);
    }

    protected drm_gem_close(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drm_gem_close create(long address, @Nullable ByteBuffer container) {
        return new drm_gem_close(address, container);
    }

    /**
     * Creates a {@code drm_gem_close} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drm_gem_close(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code handle} field. */
    @NativeType("__u32")
    public int handle() { return nhandle(address()); }
    /** @return the value of the {@code pad} field. */
    @NativeType("__u32")
    public int pad() { return npad(address()); }

    /** Sets the specified value to the {@code handle} field. */
    public drm_gem_close handle(@NativeType("__u32") int value) { nhandle(address(), value); return this; }
    /** Sets the specified value to the {@code pad} field. */
    public drm_gem_close pad(@NativeType("__u32") int value) { npad(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drm_gem_close set(
        int handle,
        int pad
    ) {
        handle(handle);
        pad(pad);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drm_gem_close set(drm_gem_close src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drm_gem_close} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drm_gem_close malloc() {
        return new drm_gem_close(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drm_gem_close} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drm_gem_close calloc() {
        return new drm_gem_close(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drm_gem_close} instance allocated with {@link BufferUtils}. */
    public static drm_gem_close create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drm_gem_close(memAddress(container), container);
    }

    /** Returns a new {@code drm_gem_close} instance for the specified memory address. */
    public static drm_gem_close create(long address) {
        return new drm_gem_close(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drm_gem_close createSafe(long address) {
        return address == NULL ? null : new drm_gem_close(address, null);
    }

    /**
     * Returns a new {@link drm_gem_close.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_gem_close.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drm_gem_close.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_gem_close.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_gem_close.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drm_gem_close.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drm_gem_close.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drm_gem_close.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drm_gem_close.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drm_gem_close} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_gem_close malloc(MemoryStack stack) {
        return new drm_gem_close(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drm_gem_close} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_gem_close calloc(MemoryStack stack) {
        return new drm_gem_close(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drm_gem_close.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_gem_close.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_gem_close.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_gem_close.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #handle}. */
    public static int nhandle(long struct) { return memGetInt(struct + drm_gem_close.HANDLE); }
    /** Unsafe version of {@link #pad}. */
    public static int npad(long struct) { return memGetInt(struct + drm_gem_close.PAD); }

    /** Unsafe version of {@link #handle(int) handle}. */
    public static void nhandle(long struct, int value) { memPutInt(struct + drm_gem_close.HANDLE, value); }
    /** Unsafe version of {@link #pad(int) pad}. */
    public static void npad(long struct, int value) { memPutInt(struct + drm_gem_close.PAD, value); }

    // -----------------------------------

    /** An array of {@link drm_gem_close} structs. */
    public static class Buffer extends StructBuffer<drm_gem_close, Buffer> implements NativeResource {

        private static final drm_gem_close ELEMENT_FACTORY = drm_gem_close.create(-1L);

        /**
         * Creates a new {@code drm_gem_close.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drm_gem_close#SIZEOF}, and its mark will be undefined.</p>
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
        protected drm_gem_close getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code handle} field. */
        @NativeType("__u32")
        public int handle() { return drm_gem_close.nhandle(address()); }
        /** @return the value of the {@code pad} field. */
        @NativeType("__u32")
        public int pad() { return drm_gem_close.npad(address()); }

        /** Sets the specified value to the {@code handle} field. */
        public drm_gem_close.Buffer handle(@NativeType("__u32") int value) { drm_gem_close.nhandle(address(), value); return this; }
        /** Sets the specified value to the {@code pad} field. */
        public drm_gem_close.Buffer pad(@NativeType("__u32") int value) { drm_gem_close.npad(address(), value); return this; }

    }

}