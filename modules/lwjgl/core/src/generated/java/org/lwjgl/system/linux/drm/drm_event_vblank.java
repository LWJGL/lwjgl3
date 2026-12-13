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
 * <pre><code>
 * struct drm_event_vblank {
 *     {@link drm_event struct drm_event} base;
 *     __u64 user_data;
 *     __u32 tv_sec;
 *     __u32 tv_usec;
 *     __u32 sequence;
 *     __u32 crtc_id;
 * }</code></pre>
 */
@NativeType("struct drm_event_vblank")
public class drm_event_vblank extends Struct<drm_event_vblank> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        BASE,
        USER_DATA,
        TV_SEC,
        TV_USEC,
        SEQUENCE,
        CRTC_ID;

    static {
        drm_event.createSafe(NULL);

        Layout layout = __struct(
            __member(drm_event.SIZEOF, drm_event.ALIGNOF),
            __member(8),
            __member(4),
            __member(4),
            __member(4),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        BASE = layout.offsetof(0);
        USER_DATA = layout.offsetof(1);
        TV_SEC = layout.offsetof(2);
        TV_USEC = layout.offsetof(3);
        SEQUENCE = layout.offsetof(4);
        CRTC_ID = layout.offsetof(5);
    }

    protected drm_event_vblank(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drm_event_vblank create(long address, @Nullable ByteBuffer container) {
        return new drm_event_vblank(address, container);
    }

    /**
     * Creates a {@code drm_event_vblank} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drm_event_vblank(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return a {@link drm_event} view of the {@code base} field. */
    @NativeType("struct drm_event")
    public drm_event base() { return nbase(address()); }
    /** @return the value of the {@code user_data} field. */
    @NativeType("__u64")
    public long user_data() { return nuser_data(address()); }
    /** @return the value of the {@code tv_sec} field. */
    @NativeType("__u32")
    public int tv_sec() { return ntv_sec(address()); }
    /** @return the value of the {@code tv_usec} field. */
    @NativeType("__u32")
    public int tv_usec() { return ntv_usec(address()); }
    /** @return the value of the {@code sequence} field. */
    @NativeType("__u32")
    public int sequence() { return nsequence(address()); }
    /** @return the value of the {@code crtc_id} field. */
    @NativeType("__u32")
    public int crtc_id() { return ncrtc_id(address()); }

    /** Copies the specified {@link drm_event} to the {@code base} field. */
    public drm_event_vblank base(@NativeType("struct drm_event") drm_event value) { nbase(address(), value); return this; }
    /** Passes the {@code base} field to the specified {@link java.util.function.Consumer Consumer}. */
    public drm_event_vblank base(java.util.function.Consumer<drm_event> consumer) { consumer.accept(base()); return this; }
    /** Sets the specified value to the {@code user_data} field. */
    public drm_event_vblank user_data(@NativeType("__u64") long value) { nuser_data(address(), value); return this; }
    /** Sets the specified value to the {@code tv_sec} field. */
    public drm_event_vblank tv_sec(@NativeType("__u32") int value) { ntv_sec(address(), value); return this; }
    /** Sets the specified value to the {@code tv_usec} field. */
    public drm_event_vblank tv_usec(@NativeType("__u32") int value) { ntv_usec(address(), value); return this; }
    /** Sets the specified value to the {@code sequence} field. */
    public drm_event_vblank sequence(@NativeType("__u32") int value) { nsequence(address(), value); return this; }
    /** Sets the specified value to the {@code crtc_id} field. */
    public drm_event_vblank crtc_id(@NativeType("__u32") int value) { ncrtc_id(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drm_event_vblank set(
        drm_event base,
        long user_data,
        int tv_sec,
        int tv_usec,
        int sequence,
        int crtc_id
    ) {
        base(base);
        user_data(user_data);
        tv_sec(tv_sec);
        tv_usec(tv_usec);
        sequence(sequence);
        crtc_id(crtc_id);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drm_event_vblank set(drm_event_vblank src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drm_event_vblank} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drm_event_vblank malloc() {
        return new drm_event_vblank(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drm_event_vblank} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drm_event_vblank calloc() {
        return new drm_event_vblank(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drm_event_vblank} instance allocated with {@link BufferUtils}. */
    public static drm_event_vblank create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drm_event_vblank(memAddress(container), container);
    }

    /** Returns a new {@code drm_event_vblank} instance for the specified memory address. */
    public static drm_event_vblank create(long address) {
        return new drm_event_vblank(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drm_event_vblank createSafe(long address) {
        return address == NULL ? null : new drm_event_vblank(address, null);
    }

    /**
     * Returns a new {@link drm_event_vblank.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_event_vblank.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drm_event_vblank.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_event_vblank.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_event_vblank.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drm_event_vblank.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drm_event_vblank.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drm_event_vblank.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drm_event_vblank.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drm_event_vblank} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_event_vblank malloc(MemoryStack stack) {
        return new drm_event_vblank(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drm_event_vblank} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_event_vblank calloc(MemoryStack stack) {
        return new drm_event_vblank(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drm_event_vblank.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_event_vblank.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_event_vblank.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_event_vblank.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #base}. */
    public static drm_event nbase(long struct) { return drm_event.create(struct + drm_event_vblank.BASE); }
    /** Unsafe version of {@link #user_data}. */
    public static long nuser_data(long struct) { return memGetLong(struct + drm_event_vblank.USER_DATA); }
    /** Unsafe version of {@link #tv_sec}. */
    public static int ntv_sec(long struct) { return memGetInt(struct + drm_event_vblank.TV_SEC); }
    /** Unsafe version of {@link #tv_usec}. */
    public static int ntv_usec(long struct) { return memGetInt(struct + drm_event_vblank.TV_USEC); }
    /** Unsafe version of {@link #sequence}. */
    public static int nsequence(long struct) { return memGetInt(struct + drm_event_vblank.SEQUENCE); }
    /** Unsafe version of {@link #crtc_id}. */
    public static int ncrtc_id(long struct) { return memGetInt(struct + drm_event_vblank.CRTC_ID); }

    /** Unsafe version of {@link #base(drm_event) base}. */
    public static void nbase(long struct, drm_event value) { memCopy(value.address(), struct + drm_event_vblank.BASE, drm_event.SIZEOF); }
    /** Unsafe version of {@link #user_data(long) user_data}. */
    public static void nuser_data(long struct, long value) { memPutLong(struct + drm_event_vblank.USER_DATA, value); }
    /** Unsafe version of {@link #tv_sec(int) tv_sec}. */
    public static void ntv_sec(long struct, int value) { memPutInt(struct + drm_event_vblank.TV_SEC, value); }
    /** Unsafe version of {@link #tv_usec(int) tv_usec}. */
    public static void ntv_usec(long struct, int value) { memPutInt(struct + drm_event_vblank.TV_USEC, value); }
    /** Unsafe version of {@link #sequence(int) sequence}. */
    public static void nsequence(long struct, int value) { memPutInt(struct + drm_event_vblank.SEQUENCE, value); }
    /** Unsafe version of {@link #crtc_id(int) crtc_id}. */
    public static void ncrtc_id(long struct, int value) { memPutInt(struct + drm_event_vblank.CRTC_ID, value); }

    // -----------------------------------

    /** An array of {@link drm_event_vblank} structs. */
    public static class Buffer extends StructBuffer<drm_event_vblank, Buffer> implements NativeResource {

        private static final drm_event_vblank ELEMENT_FACTORY = drm_event_vblank.create(-1L);

        /**
         * Creates a new {@code drm_event_vblank.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drm_event_vblank#SIZEOF}, and its mark will be undefined.</p>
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
        protected drm_event_vblank getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return a {@link drm_event} view of the {@code base} field. */
        @NativeType("struct drm_event")
        public drm_event base() { return drm_event_vblank.nbase(address()); }
        /** @return the value of the {@code user_data} field. */
        @NativeType("__u64")
        public long user_data() { return drm_event_vblank.nuser_data(address()); }
        /** @return the value of the {@code tv_sec} field. */
        @NativeType("__u32")
        public int tv_sec() { return drm_event_vblank.ntv_sec(address()); }
        /** @return the value of the {@code tv_usec} field. */
        @NativeType("__u32")
        public int tv_usec() { return drm_event_vblank.ntv_usec(address()); }
        /** @return the value of the {@code sequence} field. */
        @NativeType("__u32")
        public int sequence() { return drm_event_vblank.nsequence(address()); }
        /** @return the value of the {@code crtc_id} field. */
        @NativeType("__u32")
        public int crtc_id() { return drm_event_vblank.ncrtc_id(address()); }

        /** Copies the specified {@link drm_event} to the {@code base} field. */
        public drm_event_vblank.Buffer base(@NativeType("struct drm_event") drm_event value) { drm_event_vblank.nbase(address(), value); return this; }
        /** Passes the {@code base} field to the specified {@link java.util.function.Consumer Consumer}. */
        public drm_event_vblank.Buffer base(java.util.function.Consumer<drm_event> consumer) { consumer.accept(base()); return this; }
        /** Sets the specified value to the {@code user_data} field. */
        public drm_event_vblank.Buffer user_data(@NativeType("__u64") long value) { drm_event_vblank.nuser_data(address(), value); return this; }
        /** Sets the specified value to the {@code tv_sec} field. */
        public drm_event_vblank.Buffer tv_sec(@NativeType("__u32") int value) { drm_event_vblank.ntv_sec(address(), value); return this; }
        /** Sets the specified value to the {@code tv_usec} field. */
        public drm_event_vblank.Buffer tv_usec(@NativeType("__u32") int value) { drm_event_vblank.ntv_usec(address(), value); return this; }
        /** Sets the specified value to the {@code sequence} field. */
        public drm_event_vblank.Buffer sequence(@NativeType("__u32") int value) { drm_event_vblank.nsequence(address(), value); return this; }
        /** Sets the specified value to the {@code crtc_id} field. */
        public drm_event_vblank.Buffer crtc_id(@NativeType("__u32") int value) { drm_event_vblank.ncrtc_id(address(), value); return this; }

    }

}