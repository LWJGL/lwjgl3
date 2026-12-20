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
 * struct drm_syncobj_create {
 *     __u32 handle;
 *     __u32 flags;
 * }}</pre>
 */
@NativeType("struct drm_syncobj_create")
public class drm_syncobj_create extends Struct<drm_syncobj_create> implements NativeResource {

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

    protected drm_syncobj_create(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drm_syncobj_create create(long address, @Nullable ByteBuffer container) {
        return new drm_syncobj_create(address, container);
    }

    /**
     * Creates a {@code drm_syncobj_create} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drm_syncobj_create(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code handle} field. */
    @NativeType("__u32")
    public int handle() { return nhandle(address()); }
    /** @return the value of the {@code flags} field. */
    @NativeType("__u32")
    public int flags() { return nflags(address()); }

    /** Sets the specified value to the {@code handle} field. */
    public drm_syncobj_create handle(@NativeType("__u32") int value) { nhandle(address(), value); return this; }
    /** Sets the specified value to the {@code flags} field. */
    public drm_syncobj_create flags(@NativeType("__u32") int value) { nflags(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drm_syncobj_create set(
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
    public drm_syncobj_create set(drm_syncobj_create src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drm_syncobj_create} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drm_syncobj_create malloc() {
        return new drm_syncobj_create(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drm_syncobj_create} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drm_syncobj_create calloc() {
        return new drm_syncobj_create(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drm_syncobj_create} instance allocated with {@link BufferUtils}. */
    public static drm_syncobj_create create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drm_syncobj_create(memAddress(container), container);
    }

    /** Returns a new {@code drm_syncobj_create} instance for the specified memory address. */
    public static drm_syncobj_create create(long address) {
        return new drm_syncobj_create(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drm_syncobj_create createSafe(long address) {
        return address == NULL ? null : new drm_syncobj_create(address, null);
    }

    /**
     * Returns a new {@link drm_syncobj_create.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_syncobj_create.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drm_syncobj_create.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_syncobj_create.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_syncobj_create.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drm_syncobj_create.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drm_syncobj_create.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drm_syncobj_create.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drm_syncobj_create.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drm_syncobj_create} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_syncobj_create malloc(MemoryStack stack) {
        return new drm_syncobj_create(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drm_syncobj_create} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_syncobj_create calloc(MemoryStack stack) {
        return new drm_syncobj_create(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drm_syncobj_create.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_syncobj_create.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_syncobj_create.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_syncobj_create.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #handle}. */
    public static int nhandle(long struct) { return memGetInt(struct + drm_syncobj_create.HANDLE); }
    /** Unsafe version of {@link #flags}. */
    public static int nflags(long struct) { return memGetInt(struct + drm_syncobj_create.FLAGS); }

    /** Unsafe version of {@link #handle(int) handle}. */
    public static void nhandle(long struct, int value) { memPutInt(struct + drm_syncobj_create.HANDLE, value); }
    /** Unsafe version of {@link #flags(int) flags}. */
    public static void nflags(long struct, int value) { memPutInt(struct + drm_syncobj_create.FLAGS, value); }

    // -----------------------------------

    /** An array of {@link drm_syncobj_create} structs. */
    public static class Buffer extends StructBuffer<drm_syncobj_create, Buffer> implements NativeResource {

        private static final drm_syncobj_create ELEMENT_FACTORY = drm_syncobj_create.create(-1L);

        /**
         * Creates a new {@code drm_syncobj_create.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drm_syncobj_create#SIZEOF}, and its mark will be undefined.</p>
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
        protected drm_syncobj_create getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code handle} field. */
        @NativeType("__u32")
        public int handle() { return drm_syncobj_create.nhandle(address()); }
        /** @return the value of the {@code flags} field. */
        @NativeType("__u32")
        public int flags() { return drm_syncobj_create.nflags(address()); }

        /** Sets the specified value to the {@code handle} field. */
        public drm_syncobj_create.Buffer handle(@NativeType("__u32") int value) { drm_syncobj_create.nhandle(address(), value); return this; }
        /** Sets the specified value to the {@code flags} field. */
        public drm_syncobj_create.Buffer flags(@NativeType("__u32") int value) { drm_syncobj_create.nflags(address(), value); return this; }

    }

}