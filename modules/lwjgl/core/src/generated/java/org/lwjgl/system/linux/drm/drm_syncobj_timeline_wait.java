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
 * struct drm_syncobj_timeline_wait {
 *     __u64 handles;
 *     __u64 points;
 *     __s64 timeout_nsec;
 *     __u32 count_handles;
 *     __u32 flags;
 *     __u32 first_signaled;
 *     __u32 pad;
 *     __u64 deadline_nsec;
 * }}</pre>
 */
@NativeType("struct drm_syncobj_timeline_wait")
public class drm_syncobj_timeline_wait extends Struct<drm_syncobj_timeline_wait> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        HANDLES,
        POINTS,
        TIMEOUT_NSEC,
        COUNT_HANDLES,
        FLAGS,
        FIRST_SIGNALED,
        PAD,
        DEADLINE_NSEC;

    static {
        Layout layout = __struct(
            __member(8),
            __member(8),
            __member(8),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(8)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        HANDLES = layout.offsetof(0);
        POINTS = layout.offsetof(1);
        TIMEOUT_NSEC = layout.offsetof(2);
        COUNT_HANDLES = layout.offsetof(3);
        FLAGS = layout.offsetof(4);
        FIRST_SIGNALED = layout.offsetof(5);
        PAD = layout.offsetof(6);
        DEADLINE_NSEC = layout.offsetof(7);
    }

    protected drm_syncobj_timeline_wait(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drm_syncobj_timeline_wait create(long address, @Nullable ByteBuffer container) {
        return new drm_syncobj_timeline_wait(address, container);
    }

    /**
     * Creates a {@code drm_syncobj_timeline_wait} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drm_syncobj_timeline_wait(ByteBuffer container) {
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
    /** @return the value of the {@code timeout_nsec} field. */
    @NativeType("__s64")
    public long timeout_nsec() { return ntimeout_nsec(address()); }
    /** @return the value of the {@code count_handles} field. */
    @NativeType("__u32")
    public int count_handles() { return ncount_handles(address()); }
    /** @return the value of the {@code flags} field. */
    @NativeType("__u32")
    public int flags() { return nflags(address()); }
    /** @return the value of the {@code first_signaled} field. */
    @NativeType("__u32")
    public int first_signaled() { return nfirst_signaled(address()); }
    /** @return the value of the {@code pad} field. */
    @NativeType("__u32")
    public int pad() { return npad(address()); }
    /** @return the value of the {@code deadline_nsec} field. */
    @NativeType("__u64")
    public long deadline_nsec() { return ndeadline_nsec(address()); }

    /** Sets the specified value to the {@code handles} field. */
    public drm_syncobj_timeline_wait handles(@NativeType("__u64") long value) { nhandles(address(), value); return this; }
    /** Sets the specified value to the {@code points} field. */
    public drm_syncobj_timeline_wait points(@NativeType("__u64") long value) { npoints(address(), value); return this; }
    /** Sets the specified value to the {@code timeout_nsec} field. */
    public drm_syncobj_timeline_wait timeout_nsec(@NativeType("__s64") long value) { ntimeout_nsec(address(), value); return this; }
    /** Sets the specified value to the {@code count_handles} field. */
    public drm_syncobj_timeline_wait count_handles(@NativeType("__u32") int value) { ncount_handles(address(), value); return this; }
    /** Sets the specified value to the {@code flags} field. */
    public drm_syncobj_timeline_wait flags(@NativeType("__u32") int value) { nflags(address(), value); return this; }
    /** Sets the specified value to the {@code first_signaled} field. */
    public drm_syncobj_timeline_wait first_signaled(@NativeType("__u32") int value) { nfirst_signaled(address(), value); return this; }
    /** Sets the specified value to the {@code pad} field. */
    public drm_syncobj_timeline_wait pad(@NativeType("__u32") int value) { npad(address(), value); return this; }
    /** Sets the specified value to the {@code deadline_nsec} field. */
    public drm_syncobj_timeline_wait deadline_nsec(@NativeType("__u64") long value) { ndeadline_nsec(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drm_syncobj_timeline_wait set(
        long handles,
        long points,
        long timeout_nsec,
        int count_handles,
        int flags,
        int first_signaled,
        int pad,
        long deadline_nsec
    ) {
        handles(handles);
        points(points);
        timeout_nsec(timeout_nsec);
        count_handles(count_handles);
        flags(flags);
        first_signaled(first_signaled);
        pad(pad);
        deadline_nsec(deadline_nsec);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drm_syncobj_timeline_wait set(drm_syncobj_timeline_wait src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drm_syncobj_timeline_wait} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drm_syncobj_timeline_wait malloc() {
        return new drm_syncobj_timeline_wait(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drm_syncobj_timeline_wait} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drm_syncobj_timeline_wait calloc() {
        return new drm_syncobj_timeline_wait(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drm_syncobj_timeline_wait} instance allocated with {@link BufferUtils}. */
    public static drm_syncobj_timeline_wait create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drm_syncobj_timeline_wait(memAddress(container), container);
    }

    /** Returns a new {@code drm_syncobj_timeline_wait} instance for the specified memory address. */
    public static drm_syncobj_timeline_wait create(long address) {
        return new drm_syncobj_timeline_wait(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drm_syncobj_timeline_wait createSafe(long address) {
        return address == NULL ? null : new drm_syncobj_timeline_wait(address, null);
    }

    /**
     * Returns a new {@link drm_syncobj_timeline_wait.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_syncobj_timeline_wait.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drm_syncobj_timeline_wait.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_syncobj_timeline_wait.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_syncobj_timeline_wait.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drm_syncobj_timeline_wait.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drm_syncobj_timeline_wait.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drm_syncobj_timeline_wait.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drm_syncobj_timeline_wait.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drm_syncobj_timeline_wait} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_syncobj_timeline_wait malloc(MemoryStack stack) {
        return new drm_syncobj_timeline_wait(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drm_syncobj_timeline_wait} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_syncobj_timeline_wait calloc(MemoryStack stack) {
        return new drm_syncobj_timeline_wait(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drm_syncobj_timeline_wait.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_syncobj_timeline_wait.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_syncobj_timeline_wait.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_syncobj_timeline_wait.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #handles}. */
    public static long nhandles(long struct) { return memGetLong(struct + drm_syncobj_timeline_wait.HANDLES); }
    /** Unsafe version of {@link #points}. */
    public static long npoints(long struct) { return memGetLong(struct + drm_syncobj_timeline_wait.POINTS); }
    /** Unsafe version of {@link #timeout_nsec}. */
    public static long ntimeout_nsec(long struct) { return memGetLong(struct + drm_syncobj_timeline_wait.TIMEOUT_NSEC); }
    /** Unsafe version of {@link #count_handles}. */
    public static int ncount_handles(long struct) { return memGetInt(struct + drm_syncobj_timeline_wait.COUNT_HANDLES); }
    /** Unsafe version of {@link #flags}. */
    public static int nflags(long struct) { return memGetInt(struct + drm_syncobj_timeline_wait.FLAGS); }
    /** Unsafe version of {@link #first_signaled}. */
    public static int nfirst_signaled(long struct) { return memGetInt(struct + drm_syncobj_timeline_wait.FIRST_SIGNALED); }
    /** Unsafe version of {@link #pad}. */
    public static int npad(long struct) { return memGetInt(struct + drm_syncobj_timeline_wait.PAD); }
    /** Unsafe version of {@link #deadline_nsec}. */
    public static long ndeadline_nsec(long struct) { return memGetLong(struct + drm_syncobj_timeline_wait.DEADLINE_NSEC); }

    /** Unsafe version of {@link #handles(long) handles}. */
    public static void nhandles(long struct, long value) { memPutLong(struct + drm_syncobj_timeline_wait.HANDLES, value); }
    /** Unsafe version of {@link #points(long) points}. */
    public static void npoints(long struct, long value) { memPutLong(struct + drm_syncobj_timeline_wait.POINTS, value); }
    /** Unsafe version of {@link #timeout_nsec(long) timeout_nsec}. */
    public static void ntimeout_nsec(long struct, long value) { memPutLong(struct + drm_syncobj_timeline_wait.TIMEOUT_NSEC, value); }
    /** Unsafe version of {@link #count_handles(int) count_handles}. */
    public static void ncount_handles(long struct, int value) { memPutInt(struct + drm_syncobj_timeline_wait.COUNT_HANDLES, value); }
    /** Unsafe version of {@link #flags(int) flags}. */
    public static void nflags(long struct, int value) { memPutInt(struct + drm_syncobj_timeline_wait.FLAGS, value); }
    /** Unsafe version of {@link #first_signaled(int) first_signaled}. */
    public static void nfirst_signaled(long struct, int value) { memPutInt(struct + drm_syncobj_timeline_wait.FIRST_SIGNALED, value); }
    /** Unsafe version of {@link #pad(int) pad}. */
    public static void npad(long struct, int value) { memPutInt(struct + drm_syncobj_timeline_wait.PAD, value); }
    /** Unsafe version of {@link #deadline_nsec(long) deadline_nsec}. */
    public static void ndeadline_nsec(long struct, long value) { memPutLong(struct + drm_syncobj_timeline_wait.DEADLINE_NSEC, value); }

    // -----------------------------------

    /** An array of {@link drm_syncobj_timeline_wait} structs. */
    public static class Buffer extends StructBuffer<drm_syncobj_timeline_wait, Buffer> implements NativeResource {

        private static final drm_syncobj_timeline_wait ELEMENT_FACTORY = drm_syncobj_timeline_wait.create(-1L);

        /**
         * Creates a new {@code drm_syncobj_timeline_wait.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drm_syncobj_timeline_wait#SIZEOF}, and its mark will be undefined.</p>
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
        protected drm_syncobj_timeline_wait getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code handles} field. */
        @NativeType("__u64")
        public long handles() { return drm_syncobj_timeline_wait.nhandles(address()); }
        /** @return the value of the {@code points} field. */
        @NativeType("__u64")
        public long points() { return drm_syncobj_timeline_wait.npoints(address()); }
        /** @return the value of the {@code timeout_nsec} field. */
        @NativeType("__s64")
        public long timeout_nsec() { return drm_syncobj_timeline_wait.ntimeout_nsec(address()); }
        /** @return the value of the {@code count_handles} field. */
        @NativeType("__u32")
        public int count_handles() { return drm_syncobj_timeline_wait.ncount_handles(address()); }
        /** @return the value of the {@code flags} field. */
        @NativeType("__u32")
        public int flags() { return drm_syncobj_timeline_wait.nflags(address()); }
        /** @return the value of the {@code first_signaled} field. */
        @NativeType("__u32")
        public int first_signaled() { return drm_syncobj_timeline_wait.nfirst_signaled(address()); }
        /** @return the value of the {@code pad} field. */
        @NativeType("__u32")
        public int pad() { return drm_syncobj_timeline_wait.npad(address()); }
        /** @return the value of the {@code deadline_nsec} field. */
        @NativeType("__u64")
        public long deadline_nsec() { return drm_syncobj_timeline_wait.ndeadline_nsec(address()); }

        /** Sets the specified value to the {@code handles} field. */
        public drm_syncobj_timeline_wait.Buffer handles(@NativeType("__u64") long value) { drm_syncobj_timeline_wait.nhandles(address(), value); return this; }
        /** Sets the specified value to the {@code points} field. */
        public drm_syncobj_timeline_wait.Buffer points(@NativeType("__u64") long value) { drm_syncobj_timeline_wait.npoints(address(), value); return this; }
        /** Sets the specified value to the {@code timeout_nsec} field. */
        public drm_syncobj_timeline_wait.Buffer timeout_nsec(@NativeType("__s64") long value) { drm_syncobj_timeline_wait.ntimeout_nsec(address(), value); return this; }
        /** Sets the specified value to the {@code count_handles} field. */
        public drm_syncobj_timeline_wait.Buffer count_handles(@NativeType("__u32") int value) { drm_syncobj_timeline_wait.ncount_handles(address(), value); return this; }
        /** Sets the specified value to the {@code flags} field. */
        public drm_syncobj_timeline_wait.Buffer flags(@NativeType("__u32") int value) { drm_syncobj_timeline_wait.nflags(address(), value); return this; }
        /** Sets the specified value to the {@code first_signaled} field. */
        public drm_syncobj_timeline_wait.Buffer first_signaled(@NativeType("__u32") int value) { drm_syncobj_timeline_wait.nfirst_signaled(address(), value); return this; }
        /** Sets the specified value to the {@code pad} field. */
        public drm_syncobj_timeline_wait.Buffer pad(@NativeType("__u32") int value) { drm_syncobj_timeline_wait.npad(address(), value); return this; }
        /** Sets the specified value to the {@code deadline_nsec} field. */
        public drm_syncobj_timeline_wait.Buffer deadline_nsec(@NativeType("__u64") long value) { drm_syncobj_timeline_wait.ndeadline_nsec(address(), value); return this; }

    }

}