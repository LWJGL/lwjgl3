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
 * struct drm_crtc_queue_sequence {
 *     __u32 crtc_id;
 *     __u32 flags;
 *     __u64 sequence;
 *     __u64 user_data;
 * }}</pre>
 */
@NativeType("struct drm_crtc_queue_sequence")
public class drm_crtc_queue_sequence extends Struct<drm_crtc_queue_sequence> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        CRTC_ID,
        FLAGS,
        SEQUENCE,
        USER_DATA;

    static {
        Layout layout = __struct(
            __member(4),
            __member(4),
            __member(8),
            __member(8)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        CRTC_ID = layout.offsetof(0);
        FLAGS = layout.offsetof(1);
        SEQUENCE = layout.offsetof(2);
        USER_DATA = layout.offsetof(3);
    }

    protected drm_crtc_queue_sequence(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drm_crtc_queue_sequence create(long address, @Nullable ByteBuffer container) {
        return new drm_crtc_queue_sequence(address, container);
    }

    /**
     * Creates a {@code drm_crtc_queue_sequence} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drm_crtc_queue_sequence(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code crtc_id} field. */
    @NativeType("__u32")
    public int crtc_id() { return ncrtc_id(address()); }
    /** @return the value of the {@code flags} field. */
    @NativeType("__u32")
    public int flags() { return nflags(address()); }
    /** @return the value of the {@code sequence} field. */
    @NativeType("__u64")
    public long sequence() { return nsequence(address()); }
    /** @return the value of the {@code user_data} field. */
    @NativeType("__u64")
    public long user_data() { return nuser_data(address()); }

    /** Sets the specified value to the {@code crtc_id} field. */
    public drm_crtc_queue_sequence crtc_id(@NativeType("__u32") int value) { ncrtc_id(address(), value); return this; }
    /** Sets the specified value to the {@code flags} field. */
    public drm_crtc_queue_sequence flags(@NativeType("__u32") int value) { nflags(address(), value); return this; }
    /** Sets the specified value to the {@code sequence} field. */
    public drm_crtc_queue_sequence sequence(@NativeType("__u64") long value) { nsequence(address(), value); return this; }
    /** Sets the specified value to the {@code user_data} field. */
    public drm_crtc_queue_sequence user_data(@NativeType("__u64") long value) { nuser_data(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drm_crtc_queue_sequence set(
        int crtc_id,
        int flags,
        long sequence,
        long user_data
    ) {
        crtc_id(crtc_id);
        flags(flags);
        sequence(sequence);
        user_data(user_data);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drm_crtc_queue_sequence set(drm_crtc_queue_sequence src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drm_crtc_queue_sequence} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drm_crtc_queue_sequence malloc() {
        return new drm_crtc_queue_sequence(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drm_crtc_queue_sequence} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drm_crtc_queue_sequence calloc() {
        return new drm_crtc_queue_sequence(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drm_crtc_queue_sequence} instance allocated with {@link BufferUtils}. */
    public static drm_crtc_queue_sequence create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drm_crtc_queue_sequence(memAddress(container), container);
    }

    /** Returns a new {@code drm_crtc_queue_sequence} instance for the specified memory address. */
    public static drm_crtc_queue_sequence create(long address) {
        return new drm_crtc_queue_sequence(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drm_crtc_queue_sequence createSafe(long address) {
        return address == NULL ? null : new drm_crtc_queue_sequence(address, null);
    }

    /**
     * Returns a new {@link drm_crtc_queue_sequence.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_crtc_queue_sequence.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drm_crtc_queue_sequence.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_crtc_queue_sequence.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_crtc_queue_sequence.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drm_crtc_queue_sequence.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drm_crtc_queue_sequence.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drm_crtc_queue_sequence.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drm_crtc_queue_sequence.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drm_crtc_queue_sequence} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_crtc_queue_sequence malloc(MemoryStack stack) {
        return new drm_crtc_queue_sequence(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drm_crtc_queue_sequence} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_crtc_queue_sequence calloc(MemoryStack stack) {
        return new drm_crtc_queue_sequence(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drm_crtc_queue_sequence.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_crtc_queue_sequence.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_crtc_queue_sequence.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_crtc_queue_sequence.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #crtc_id}. */
    public static int ncrtc_id(long struct) { return memGetInt(struct + drm_crtc_queue_sequence.CRTC_ID); }
    /** Unsafe version of {@link #flags}. */
    public static int nflags(long struct) { return memGetInt(struct + drm_crtc_queue_sequence.FLAGS); }
    /** Unsafe version of {@link #sequence}. */
    public static long nsequence(long struct) { return memGetLong(struct + drm_crtc_queue_sequence.SEQUENCE); }
    /** Unsafe version of {@link #user_data}. */
    public static long nuser_data(long struct) { return memGetLong(struct + drm_crtc_queue_sequence.USER_DATA); }

    /** Unsafe version of {@link #crtc_id(int) crtc_id}. */
    public static void ncrtc_id(long struct, int value) { memPutInt(struct + drm_crtc_queue_sequence.CRTC_ID, value); }
    /** Unsafe version of {@link #flags(int) flags}. */
    public static void nflags(long struct, int value) { memPutInt(struct + drm_crtc_queue_sequence.FLAGS, value); }
    /** Unsafe version of {@link #sequence(long) sequence}. */
    public static void nsequence(long struct, long value) { memPutLong(struct + drm_crtc_queue_sequence.SEQUENCE, value); }
    /** Unsafe version of {@link #user_data(long) user_data}. */
    public static void nuser_data(long struct, long value) { memPutLong(struct + drm_crtc_queue_sequence.USER_DATA, value); }

    // -----------------------------------

    /** An array of {@link drm_crtc_queue_sequence} structs. */
    public static class Buffer extends StructBuffer<drm_crtc_queue_sequence, Buffer> implements NativeResource {

        private static final drm_crtc_queue_sequence ELEMENT_FACTORY = drm_crtc_queue_sequence.create(-1L);

        /**
         * Creates a new {@code drm_crtc_queue_sequence.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drm_crtc_queue_sequence#SIZEOF}, and its mark will be undefined.</p>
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
        protected drm_crtc_queue_sequence getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code crtc_id} field. */
        @NativeType("__u32")
        public int crtc_id() { return drm_crtc_queue_sequence.ncrtc_id(address()); }
        /** @return the value of the {@code flags} field. */
        @NativeType("__u32")
        public int flags() { return drm_crtc_queue_sequence.nflags(address()); }
        /** @return the value of the {@code sequence} field. */
        @NativeType("__u64")
        public long sequence() { return drm_crtc_queue_sequence.nsequence(address()); }
        /** @return the value of the {@code user_data} field. */
        @NativeType("__u64")
        public long user_data() { return drm_crtc_queue_sequence.nuser_data(address()); }

        /** Sets the specified value to the {@code crtc_id} field. */
        public drm_crtc_queue_sequence.Buffer crtc_id(@NativeType("__u32") int value) { drm_crtc_queue_sequence.ncrtc_id(address(), value); return this; }
        /** Sets the specified value to the {@code flags} field. */
        public drm_crtc_queue_sequence.Buffer flags(@NativeType("__u32") int value) { drm_crtc_queue_sequence.nflags(address(), value); return this; }
        /** Sets the specified value to the {@code sequence} field. */
        public drm_crtc_queue_sequence.Buffer sequence(@NativeType("__u64") long value) { drm_crtc_queue_sequence.nsequence(address(), value); return this; }
        /** Sets the specified value to the {@code user_data} field. */
        public drm_crtc_queue_sequence.Buffer user_data(@NativeType("__u64") long value) { drm_crtc_queue_sequence.nuser_data(address(), value); return this; }

    }

}