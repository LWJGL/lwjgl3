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
 * struct drm_syncobj_eventfd {
 *     __u32 handle;
 *     __u32 flags;
 *     __u64 point;
 *     __s32 fd;
 *     __u32 pad;
 * }}</pre>
 */
@NativeType("struct drm_syncobj_eventfd")
public class drm_syncobj_eventfd extends Struct<drm_syncobj_eventfd> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        HANDLE,
        FLAGS,
        POINT,
        FD,
        PAD;

    static {
        Layout layout = __struct(
            __member(4),
            __member(4),
            __member(8),
            __member(4),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        HANDLE = layout.offsetof(0);
        FLAGS = layout.offsetof(1);
        POINT = layout.offsetof(2);
        FD = layout.offsetof(3);
        PAD = layout.offsetof(4);
    }

    protected drm_syncobj_eventfd(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drm_syncobj_eventfd create(long address, @Nullable ByteBuffer container) {
        return new drm_syncobj_eventfd(address, container);
    }

    /**
     * Creates a {@code drm_syncobj_eventfd} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drm_syncobj_eventfd(ByteBuffer container) {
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
    /** @return the value of the {@code point} field. */
    @NativeType("__u64")
    public long point() { return npoint(address()); }
    /** @return the value of the {@code fd} field. */
    @NativeType("__s32")
    public int fd() { return nfd(address()); }
    /** @return the value of the {@code pad} field. */
    @NativeType("__u32")
    public int pad() { return npad(address()); }

    /** Sets the specified value to the {@code handle} field. */
    public drm_syncobj_eventfd handle(@NativeType("__u32") int value) { nhandle(address(), value); return this; }
    /** Sets the specified value to the {@code flags} field. */
    public drm_syncobj_eventfd flags(@NativeType("__u32") int value) { nflags(address(), value); return this; }
    /** Sets the specified value to the {@code point} field. */
    public drm_syncobj_eventfd point(@NativeType("__u64") long value) { npoint(address(), value); return this; }
    /** Sets the specified value to the {@code fd} field. */
    public drm_syncobj_eventfd fd(@NativeType("__s32") int value) { nfd(address(), value); return this; }
    /** Sets the specified value to the {@code pad} field. */
    public drm_syncobj_eventfd pad(@NativeType("__u32") int value) { npad(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drm_syncobj_eventfd set(
        int handle,
        int flags,
        long point,
        int fd,
        int pad
    ) {
        handle(handle);
        flags(flags);
        point(point);
        fd(fd);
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
    public drm_syncobj_eventfd set(drm_syncobj_eventfd src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drm_syncobj_eventfd} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drm_syncobj_eventfd malloc() {
        return new drm_syncobj_eventfd(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drm_syncobj_eventfd} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drm_syncobj_eventfd calloc() {
        return new drm_syncobj_eventfd(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drm_syncobj_eventfd} instance allocated with {@link BufferUtils}. */
    public static drm_syncobj_eventfd create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drm_syncobj_eventfd(memAddress(container), container);
    }

    /** Returns a new {@code drm_syncobj_eventfd} instance for the specified memory address. */
    public static drm_syncobj_eventfd create(long address) {
        return new drm_syncobj_eventfd(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drm_syncobj_eventfd createSafe(long address) {
        return address == NULL ? null : new drm_syncobj_eventfd(address, null);
    }

    /**
     * Returns a new {@link drm_syncobj_eventfd.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_syncobj_eventfd.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drm_syncobj_eventfd.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_syncobj_eventfd.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_syncobj_eventfd.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drm_syncobj_eventfd.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drm_syncobj_eventfd.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drm_syncobj_eventfd.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drm_syncobj_eventfd.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drm_syncobj_eventfd} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_syncobj_eventfd malloc(MemoryStack stack) {
        return new drm_syncobj_eventfd(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drm_syncobj_eventfd} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_syncobj_eventfd calloc(MemoryStack stack) {
        return new drm_syncobj_eventfd(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drm_syncobj_eventfd.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_syncobj_eventfd.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_syncobj_eventfd.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_syncobj_eventfd.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #handle}. */
    public static int nhandle(long struct) { return memGetInt(struct + drm_syncobj_eventfd.HANDLE); }
    /** Unsafe version of {@link #flags}. */
    public static int nflags(long struct) { return memGetInt(struct + drm_syncobj_eventfd.FLAGS); }
    /** Unsafe version of {@link #point}. */
    public static long npoint(long struct) { return memGetLong(struct + drm_syncobj_eventfd.POINT); }
    /** Unsafe version of {@link #fd}. */
    public static int nfd(long struct) { return memGetInt(struct + drm_syncobj_eventfd.FD); }
    /** Unsafe version of {@link #pad}. */
    public static int npad(long struct) { return memGetInt(struct + drm_syncobj_eventfd.PAD); }

    /** Unsafe version of {@link #handle(int) handle}. */
    public static void nhandle(long struct, int value) { memPutInt(struct + drm_syncobj_eventfd.HANDLE, value); }
    /** Unsafe version of {@link #flags(int) flags}. */
    public static void nflags(long struct, int value) { memPutInt(struct + drm_syncobj_eventfd.FLAGS, value); }
    /** Unsafe version of {@link #point(long) point}. */
    public static void npoint(long struct, long value) { memPutLong(struct + drm_syncobj_eventfd.POINT, value); }
    /** Unsafe version of {@link #fd(int) fd}. */
    public static void nfd(long struct, int value) { memPutInt(struct + drm_syncobj_eventfd.FD, value); }
    /** Unsafe version of {@link #pad(int) pad}. */
    public static void npad(long struct, int value) { memPutInt(struct + drm_syncobj_eventfd.PAD, value); }

    // -----------------------------------

    /** An array of {@link drm_syncobj_eventfd} structs. */
    public static class Buffer extends StructBuffer<drm_syncobj_eventfd, Buffer> implements NativeResource {

        private static final drm_syncobj_eventfd ELEMENT_FACTORY = drm_syncobj_eventfd.create(-1L);

        /**
         * Creates a new {@code drm_syncobj_eventfd.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drm_syncobj_eventfd#SIZEOF}, and its mark will be undefined.</p>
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
        protected drm_syncobj_eventfd getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code handle} field. */
        @NativeType("__u32")
        public int handle() { return drm_syncobj_eventfd.nhandle(address()); }
        /** @return the value of the {@code flags} field. */
        @NativeType("__u32")
        public int flags() { return drm_syncobj_eventfd.nflags(address()); }
        /** @return the value of the {@code point} field. */
        @NativeType("__u64")
        public long point() { return drm_syncobj_eventfd.npoint(address()); }
        /** @return the value of the {@code fd} field. */
        @NativeType("__s32")
        public int fd() { return drm_syncobj_eventfd.nfd(address()); }
        /** @return the value of the {@code pad} field. */
        @NativeType("__u32")
        public int pad() { return drm_syncobj_eventfd.npad(address()); }

        /** Sets the specified value to the {@code handle} field. */
        public drm_syncobj_eventfd.Buffer handle(@NativeType("__u32") int value) { drm_syncobj_eventfd.nhandle(address(), value); return this; }
        /** Sets the specified value to the {@code flags} field. */
        public drm_syncobj_eventfd.Buffer flags(@NativeType("__u32") int value) { drm_syncobj_eventfd.nflags(address(), value); return this; }
        /** Sets the specified value to the {@code point} field. */
        public drm_syncobj_eventfd.Buffer point(@NativeType("__u64") long value) { drm_syncobj_eventfd.npoint(address(), value); return this; }
        /** Sets the specified value to the {@code fd} field. */
        public drm_syncobj_eventfd.Buffer fd(@NativeType("__s32") int value) { drm_syncobj_eventfd.nfd(address(), value); return this; }
        /** Sets the specified value to the {@code pad} field. */
        public drm_syncobj_eventfd.Buffer pad(@NativeType("__u32") int value) { drm_syncobj_eventfd.npad(address(), value); return this; }

    }

}