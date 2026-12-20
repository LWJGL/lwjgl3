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
 * struct drm_syncobj_timeline_array {
 *     __u64 handles;
 *     __u64 points;
 *     __u32 count_handles;
 *     __u32 flags;
 * }}</pre>
 */
@NativeType("struct drm_syncobj_timeline_array")
public class drm_syncobj_timeline_array extends Struct<drm_syncobj_timeline_array> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        HANDLES,
        POINTS,
        COUNT_HANDLES,
        FLAGS;

    static {
        Layout layout = __struct(
            __member(8),
            __member(8),
            __member(4),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        HANDLES = layout.offsetof(0);
        POINTS = layout.offsetof(1);
        COUNT_HANDLES = layout.offsetof(2);
        FLAGS = layout.offsetof(3);
    }

    protected drm_syncobj_timeline_array(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drm_syncobj_timeline_array create(long address, @Nullable ByteBuffer container) {
        return new drm_syncobj_timeline_array(address, container);
    }

    /**
     * Creates a {@code drm_syncobj_timeline_array} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drm_syncobj_timeline_array(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code handles} field. */
    @NativeType("__u64")
    public long handles() { return nhandles(address()); }
    /** @return the value of the {@code points} field. */
    @NativeType("__u64")
    public long points() { return npoints(address()); }
    /** @return the value of the {@code count_handles} field. */
    @NativeType("__u32")
    public int count_handles() { return ncount_handles(address()); }
    /** @return the value of the {@code flags} field. */
    @NativeType("__u32")
    public int flags() { return nflags(address()); }

    /** Sets the specified value to the {@code handles} field. */
    public drm_syncobj_timeline_array handles(@NativeType("__u64") long value) { nhandles(address(), value); return this; }
    /** Sets the specified value to the {@code points} field. */
    public drm_syncobj_timeline_array points(@NativeType("__u64") long value) { npoints(address(), value); return this; }
    /** Sets the specified value to the {@code count_handles} field. */
    public drm_syncobj_timeline_array count_handles(@NativeType("__u32") int value) { ncount_handles(address(), value); return this; }
    /** Sets the specified value to the {@code flags} field. */
    public drm_syncobj_timeline_array flags(@NativeType("__u32") int value) { nflags(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drm_syncobj_timeline_array set(
        long handles,
        long points,
        int count_handles,
        int flags
    ) {
        handles(handles);
        points(points);
        count_handles(count_handles);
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
    public drm_syncobj_timeline_array set(drm_syncobj_timeline_array src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drm_syncobj_timeline_array} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drm_syncobj_timeline_array malloc() {
        return new drm_syncobj_timeline_array(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drm_syncobj_timeline_array} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drm_syncobj_timeline_array calloc() {
        return new drm_syncobj_timeline_array(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drm_syncobj_timeline_array} instance allocated with {@link BufferUtils}. */
    public static drm_syncobj_timeline_array create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drm_syncobj_timeline_array(memAddress(container), container);
    }

    /** Returns a new {@code drm_syncobj_timeline_array} instance for the specified memory address. */
    public static drm_syncobj_timeline_array create(long address) {
        return new drm_syncobj_timeline_array(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drm_syncobj_timeline_array createSafe(long address) {
        return address == NULL ? null : new drm_syncobj_timeline_array(address, null);
    }

    /**
     * Returns a new {@link drm_syncobj_timeline_array.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_syncobj_timeline_array.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drm_syncobj_timeline_array.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_syncobj_timeline_array.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_syncobj_timeline_array.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drm_syncobj_timeline_array.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drm_syncobj_timeline_array.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drm_syncobj_timeline_array.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drm_syncobj_timeline_array.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drm_syncobj_timeline_array} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_syncobj_timeline_array malloc(MemoryStack stack) {
        return new drm_syncobj_timeline_array(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drm_syncobj_timeline_array} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_syncobj_timeline_array calloc(MemoryStack stack) {
        return new drm_syncobj_timeline_array(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drm_syncobj_timeline_array.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_syncobj_timeline_array.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_syncobj_timeline_array.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_syncobj_timeline_array.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #handles}. */
    public static long nhandles(long struct) { return memGetLong(struct + drm_syncobj_timeline_array.HANDLES); }
    /** Unsafe version of {@link #points}. */
    public static long npoints(long struct) { return memGetLong(struct + drm_syncobj_timeline_array.POINTS); }
    /** Unsafe version of {@link #count_handles}. */
    public static int ncount_handles(long struct) { return memGetInt(struct + drm_syncobj_timeline_array.COUNT_HANDLES); }
    /** Unsafe version of {@link #flags}. */
    public static int nflags(long struct) { return memGetInt(struct + drm_syncobj_timeline_array.FLAGS); }

    /** Unsafe version of {@link #handles(long) handles}. */
    public static void nhandles(long struct, long value) { memPutLong(struct + drm_syncobj_timeline_array.HANDLES, value); }
    /** Unsafe version of {@link #points(long) points}. */
    public static void npoints(long struct, long value) { memPutLong(struct + drm_syncobj_timeline_array.POINTS, value); }
    /** Unsafe version of {@link #count_handles(int) count_handles}. */
    public static void ncount_handles(long struct, int value) { memPutInt(struct + drm_syncobj_timeline_array.COUNT_HANDLES, value); }
    /** Unsafe version of {@link #flags(int) flags}. */
    public static void nflags(long struct, int value) { memPutInt(struct + drm_syncobj_timeline_array.FLAGS, value); }

    // -----------------------------------

    /** An array of {@link drm_syncobj_timeline_array} structs. */
    public static class Buffer extends StructBuffer<drm_syncobj_timeline_array, Buffer> implements NativeResource {

        private static final drm_syncobj_timeline_array ELEMENT_FACTORY = drm_syncobj_timeline_array.create(-1L);

        /**
         * Creates a new {@code drm_syncobj_timeline_array.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drm_syncobj_timeline_array#SIZEOF}, and its mark will be undefined.</p>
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
        protected drm_syncobj_timeline_array getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code handles} field. */
        @NativeType("__u64")
        public long handles() { return drm_syncobj_timeline_array.nhandles(address()); }
        /** @return the value of the {@code points} field. */
        @NativeType("__u64")
        public long points() { return drm_syncobj_timeline_array.npoints(address()); }
        /** @return the value of the {@code count_handles} field. */
        @NativeType("__u32")
        public int count_handles() { return drm_syncobj_timeline_array.ncount_handles(address()); }
        /** @return the value of the {@code flags} field. */
        @NativeType("__u32")
        public int flags() { return drm_syncobj_timeline_array.nflags(address()); }

        /** Sets the specified value to the {@code handles} field. */
        public drm_syncobj_timeline_array.Buffer handles(@NativeType("__u64") long value) { drm_syncobj_timeline_array.nhandles(address(), value); return this; }
        /** Sets the specified value to the {@code points} field. */
        public drm_syncobj_timeline_array.Buffer points(@NativeType("__u64") long value) { drm_syncobj_timeline_array.npoints(address(), value); return this; }
        /** Sets the specified value to the {@code count_handles} field. */
        public drm_syncobj_timeline_array.Buffer count_handles(@NativeType("__u32") int value) { drm_syncobj_timeline_array.ncount_handles(address(), value); return this; }
        /** Sets the specified value to the {@code flags} field. */
        public drm_syncobj_timeline_array.Buffer flags(@NativeType("__u32") int value) { drm_syncobj_timeline_array.nflags(address(), value); return this; }

    }

}