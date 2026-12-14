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
 * struct drm_syncobj_transfer {
 *     __u32 src_handle;
 *     __u32 dst_handle;
 *     __u64 src_point;
 *     __u64 dst_point;
 *     __u32 flags;
 *     __u32 pad;
 * }}</pre>
 */
@NativeType("struct drm_syncobj_transfer")
public class drm_syncobj_transfer extends Struct<drm_syncobj_transfer> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        SRC_HANDLE,
        DST_HANDLE,
        SRC_POINT,
        DST_POINT,
        FLAGS,
        PAD;

    static {
        Layout layout = __struct(
            __member(4),
            __member(4),
            __member(8),
            __member(8),
            __member(4),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        SRC_HANDLE = layout.offsetof(0);
        DST_HANDLE = layout.offsetof(1);
        SRC_POINT = layout.offsetof(2);
        DST_POINT = layout.offsetof(3);
        FLAGS = layout.offsetof(4);
        PAD = layout.offsetof(5);
    }

    protected drm_syncobj_transfer(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drm_syncobj_transfer create(long address, @Nullable ByteBuffer container) {
        return new drm_syncobj_transfer(address, container);
    }

    /**
     * Creates a {@code drm_syncobj_transfer} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drm_syncobj_transfer(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code src_handle} field. */
    @NativeType("__u32")
    public int src_handle() { return nsrc_handle(address()); }
    /** @return the value of the {@code dst_handle} field. */
    @NativeType("__u32")
    public int dst_handle() { return ndst_handle(address()); }
    /** @return the value of the {@code src_point} field. */
    @NativeType("__u64")
    public long src_point() { return nsrc_point(address()); }
    /** @return the value of the {@code dst_point} field. */
    @NativeType("__u64")
    public long dst_point() { return ndst_point(address()); }
    /** @return the value of the {@code flags} field. */
    @NativeType("__u32")
    public int flags() { return nflags(address()); }
    /** @return the value of the {@code pad} field. */
    @NativeType("__u32")
    public int pad() { return npad(address()); }

    /** Sets the specified value to the {@code src_handle} field. */
    public drm_syncobj_transfer src_handle(@NativeType("__u32") int value) { nsrc_handle(address(), value); return this; }
    /** Sets the specified value to the {@code dst_handle} field. */
    public drm_syncobj_transfer dst_handle(@NativeType("__u32") int value) { ndst_handle(address(), value); return this; }
    /** Sets the specified value to the {@code src_point} field. */
    public drm_syncobj_transfer src_point(@NativeType("__u64") long value) { nsrc_point(address(), value); return this; }
    /** Sets the specified value to the {@code dst_point} field. */
    public drm_syncobj_transfer dst_point(@NativeType("__u64") long value) { ndst_point(address(), value); return this; }
    /** Sets the specified value to the {@code flags} field. */
    public drm_syncobj_transfer flags(@NativeType("__u32") int value) { nflags(address(), value); return this; }
    /** Sets the specified value to the {@code pad} field. */
    public drm_syncobj_transfer pad(@NativeType("__u32") int value) { npad(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drm_syncobj_transfer set(
        int src_handle,
        int dst_handle,
        long src_point,
        long dst_point,
        int flags,
        int pad
    ) {
        src_handle(src_handle);
        dst_handle(dst_handle);
        src_point(src_point);
        dst_point(dst_point);
        flags(flags);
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
    public drm_syncobj_transfer set(drm_syncobj_transfer src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drm_syncobj_transfer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drm_syncobj_transfer malloc() {
        return new drm_syncobj_transfer(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drm_syncobj_transfer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drm_syncobj_transfer calloc() {
        return new drm_syncobj_transfer(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drm_syncobj_transfer} instance allocated with {@link BufferUtils}. */
    public static drm_syncobj_transfer create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drm_syncobj_transfer(memAddress(container), container);
    }

    /** Returns a new {@code drm_syncobj_transfer} instance for the specified memory address. */
    public static drm_syncobj_transfer create(long address) {
        return new drm_syncobj_transfer(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drm_syncobj_transfer createSafe(long address) {
        return address == NULL ? null : new drm_syncobj_transfer(address, null);
    }

    /**
     * Returns a new {@link drm_syncobj_transfer.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_syncobj_transfer.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drm_syncobj_transfer.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_syncobj_transfer.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_syncobj_transfer.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drm_syncobj_transfer.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drm_syncobj_transfer.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drm_syncobj_transfer.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drm_syncobj_transfer.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drm_syncobj_transfer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_syncobj_transfer malloc(MemoryStack stack) {
        return new drm_syncobj_transfer(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drm_syncobj_transfer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_syncobj_transfer calloc(MemoryStack stack) {
        return new drm_syncobj_transfer(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drm_syncobj_transfer.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_syncobj_transfer.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_syncobj_transfer.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_syncobj_transfer.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #src_handle}. */
    public static int nsrc_handle(long struct) { return memGetInt(struct + drm_syncobj_transfer.SRC_HANDLE); }
    /** Unsafe version of {@link #dst_handle}. */
    public static int ndst_handle(long struct) { return memGetInt(struct + drm_syncobj_transfer.DST_HANDLE); }
    /** Unsafe version of {@link #src_point}. */
    public static long nsrc_point(long struct) { return memGetLong(struct + drm_syncobj_transfer.SRC_POINT); }
    /** Unsafe version of {@link #dst_point}. */
    public static long ndst_point(long struct) { return memGetLong(struct + drm_syncobj_transfer.DST_POINT); }
    /** Unsafe version of {@link #flags}. */
    public static int nflags(long struct) { return memGetInt(struct + drm_syncobj_transfer.FLAGS); }
    /** Unsafe version of {@link #pad}. */
    public static int npad(long struct) { return memGetInt(struct + drm_syncobj_transfer.PAD); }

    /** Unsafe version of {@link #src_handle(int) src_handle}. */
    public static void nsrc_handle(long struct, int value) { memPutInt(struct + drm_syncobj_transfer.SRC_HANDLE, value); }
    /** Unsafe version of {@link #dst_handle(int) dst_handle}. */
    public static void ndst_handle(long struct, int value) { memPutInt(struct + drm_syncobj_transfer.DST_HANDLE, value); }
    /** Unsafe version of {@link #src_point(long) src_point}. */
    public static void nsrc_point(long struct, long value) { memPutLong(struct + drm_syncobj_transfer.SRC_POINT, value); }
    /** Unsafe version of {@link #dst_point(long) dst_point}. */
    public static void ndst_point(long struct, long value) { memPutLong(struct + drm_syncobj_transfer.DST_POINT, value); }
    /** Unsafe version of {@link #flags(int) flags}. */
    public static void nflags(long struct, int value) { memPutInt(struct + drm_syncobj_transfer.FLAGS, value); }
    /** Unsafe version of {@link #pad(int) pad}. */
    public static void npad(long struct, int value) { memPutInt(struct + drm_syncobj_transfer.PAD, value); }

    // -----------------------------------

    /** An array of {@link drm_syncobj_transfer} structs. */
    public static class Buffer extends StructBuffer<drm_syncobj_transfer, Buffer> implements NativeResource {

        private static final drm_syncobj_transfer ELEMENT_FACTORY = drm_syncobj_transfer.create(-1L);

        /**
         * Creates a new {@code drm_syncobj_transfer.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drm_syncobj_transfer#SIZEOF}, and its mark will be undefined.</p>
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
        protected drm_syncobj_transfer getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code src_handle} field. */
        @NativeType("__u32")
        public int src_handle() { return drm_syncobj_transfer.nsrc_handle(address()); }
        /** @return the value of the {@code dst_handle} field. */
        @NativeType("__u32")
        public int dst_handle() { return drm_syncobj_transfer.ndst_handle(address()); }
        /** @return the value of the {@code src_point} field. */
        @NativeType("__u64")
        public long src_point() { return drm_syncobj_transfer.nsrc_point(address()); }
        /** @return the value of the {@code dst_point} field. */
        @NativeType("__u64")
        public long dst_point() { return drm_syncobj_transfer.ndst_point(address()); }
        /** @return the value of the {@code flags} field. */
        @NativeType("__u32")
        public int flags() { return drm_syncobj_transfer.nflags(address()); }
        /** @return the value of the {@code pad} field. */
        @NativeType("__u32")
        public int pad() { return drm_syncobj_transfer.npad(address()); }

        /** Sets the specified value to the {@code src_handle} field. */
        public drm_syncobj_transfer.Buffer src_handle(@NativeType("__u32") int value) { drm_syncobj_transfer.nsrc_handle(address(), value); return this; }
        /** Sets the specified value to the {@code dst_handle} field. */
        public drm_syncobj_transfer.Buffer dst_handle(@NativeType("__u32") int value) { drm_syncobj_transfer.ndst_handle(address(), value); return this; }
        /** Sets the specified value to the {@code src_point} field. */
        public drm_syncobj_transfer.Buffer src_point(@NativeType("__u64") long value) { drm_syncobj_transfer.nsrc_point(address(), value); return this; }
        /** Sets the specified value to the {@code dst_point} field. */
        public drm_syncobj_transfer.Buffer dst_point(@NativeType("__u64") long value) { drm_syncobj_transfer.ndst_point(address(), value); return this; }
        /** Sets the specified value to the {@code flags} field. */
        public drm_syncobj_transfer.Buffer flags(@NativeType("__u32") int value) { drm_syncobj_transfer.nflags(address(), value); return this; }
        /** Sets the specified value to the {@code pad} field. */
        public drm_syncobj_transfer.Buffer pad(@NativeType("__u32") int value) { drm_syncobj_transfer.npad(address(), value); return this; }

    }

}