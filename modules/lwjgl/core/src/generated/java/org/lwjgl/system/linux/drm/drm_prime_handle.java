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
 * struct drm_prime_handle {
 *     __u32 handle;
 *     __u32 flags;
 *     __s32 fd;
 * }}</pre>
 */
@NativeType("struct drm_prime_handle")
public class drm_prime_handle extends Struct<drm_prime_handle> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        HANDLE,
        FLAGS,
        FD;

    static {
        Layout layout = __struct(
            __member(4),
            __member(4),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        HANDLE = layout.offsetof(0);
        FLAGS = layout.offsetof(1);
        FD = layout.offsetof(2);
    }

    protected drm_prime_handle(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drm_prime_handle create(long address, @Nullable ByteBuffer container) {
        return new drm_prime_handle(address, container);
    }

    /**
     * Creates a {@code drm_prime_handle} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drm_prime_handle(ByteBuffer container) {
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
    /** @return the value of the {@code fd} field. */
    @NativeType("__s32")
    public int fd() { return nfd(address()); }

    /** Sets the specified value to the {@code handle} field. */
    public drm_prime_handle handle(@NativeType("__u32") int value) { nhandle(address(), value); return this; }
    /** Sets the specified value to the {@code flags} field. */
    public drm_prime_handle flags(@NativeType("__u32") int value) { nflags(address(), value); return this; }
    /** Sets the specified value to the {@code fd} field. */
    public drm_prime_handle fd(@NativeType("__s32") int value) { nfd(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drm_prime_handle set(
        int handle,
        int flags,
        int fd
    ) {
        handle(handle);
        flags(flags);
        fd(fd);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drm_prime_handle set(drm_prime_handle src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drm_prime_handle} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drm_prime_handle malloc() {
        return new drm_prime_handle(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drm_prime_handle} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drm_prime_handle calloc() {
        return new drm_prime_handle(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drm_prime_handle} instance allocated with {@link BufferUtils}. */
    public static drm_prime_handle create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drm_prime_handle(memAddress(container), container);
    }

    /** Returns a new {@code drm_prime_handle} instance for the specified memory address. */
    public static drm_prime_handle create(long address) {
        return new drm_prime_handle(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drm_prime_handle createSafe(long address) {
        return address == NULL ? null : new drm_prime_handle(address, null);
    }

    /**
     * Returns a new {@link drm_prime_handle.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_prime_handle.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drm_prime_handle.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_prime_handle.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_prime_handle.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drm_prime_handle.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drm_prime_handle.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drm_prime_handle.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drm_prime_handle.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drm_prime_handle} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_prime_handle malloc(MemoryStack stack) {
        return new drm_prime_handle(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drm_prime_handle} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_prime_handle calloc(MemoryStack stack) {
        return new drm_prime_handle(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drm_prime_handle.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_prime_handle.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_prime_handle.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_prime_handle.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #handle}. */
    public static int nhandle(long struct) { return memGetInt(struct + drm_prime_handle.HANDLE); }
    /** Unsafe version of {@link #flags}. */
    public static int nflags(long struct) { return memGetInt(struct + drm_prime_handle.FLAGS); }
    /** Unsafe version of {@link #fd}. */
    public static int nfd(long struct) { return memGetInt(struct + drm_prime_handle.FD); }

    /** Unsafe version of {@link #handle(int) handle}. */
    public static void nhandle(long struct, int value) { memPutInt(struct + drm_prime_handle.HANDLE, value); }
    /** Unsafe version of {@link #flags(int) flags}. */
    public static void nflags(long struct, int value) { memPutInt(struct + drm_prime_handle.FLAGS, value); }
    /** Unsafe version of {@link #fd(int) fd}. */
    public static void nfd(long struct, int value) { memPutInt(struct + drm_prime_handle.FD, value); }

    // -----------------------------------

    /** An array of {@link drm_prime_handle} structs. */
    public static class Buffer extends StructBuffer<drm_prime_handle, Buffer> implements NativeResource {

        private static final drm_prime_handle ELEMENT_FACTORY = drm_prime_handle.create(-1L);

        /**
         * Creates a new {@code drm_prime_handle.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drm_prime_handle#SIZEOF}, and its mark will be undefined.</p>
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
        protected drm_prime_handle getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code handle} field. */
        @NativeType("__u32")
        public int handle() { return drm_prime_handle.nhandle(address()); }
        /** @return the value of the {@code flags} field. */
        @NativeType("__u32")
        public int flags() { return drm_prime_handle.nflags(address()); }
        /** @return the value of the {@code fd} field. */
        @NativeType("__s32")
        public int fd() { return drm_prime_handle.nfd(address()); }

        /** Sets the specified value to the {@code handle} field. */
        public drm_prime_handle.Buffer handle(@NativeType("__u32") int value) { drm_prime_handle.nhandle(address(), value); return this; }
        /** Sets the specified value to the {@code flags} field. */
        public drm_prime_handle.Buffer flags(@NativeType("__u32") int value) { drm_prime_handle.nflags(address(), value); return this; }
        /** Sets the specified value to the {@code fd} field. */
        public drm_prime_handle.Buffer fd(@NativeType("__s32") int value) { drm_prime_handle.nfd(address(), value); return this; }

    }

}