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
 * struct drm_wait_vblank_reply {
 *     enum drm_vblank_seq_type type;
 *     unsigned int sequence;
 *     long tval_sec;
 *     long tval_usec;
 * }}</pre>
 */
@NativeType("struct drm_wait_vblank_reply")
public class drm_wait_vblank_reply extends Struct<drm_wait_vblank_reply> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        SEQUENCE,
        TVAL_SEC,
        TVAL_USEC;

    static {
        Layout layout = __struct(
            __member(4),
            __member(4),
            __member(CLONG_SIZE),
            __member(CLONG_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        SEQUENCE = layout.offsetof(1);
        TVAL_SEC = layout.offsetof(2);
        TVAL_USEC = layout.offsetof(3);
    }

    protected drm_wait_vblank_reply(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drm_wait_vblank_reply create(long address, @Nullable ByteBuffer container) {
        return new drm_wait_vblank_reply(address, container);
    }

    /**
     * Creates a {@code drm_wait_vblank_reply} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drm_wait_vblank_reply(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code type} field. */
    @NativeType("enum drm_vblank_seq_type")
    public int type() { return ntype(address()); }
    /** @return the value of the {@code sequence} field. */
    @NativeType("unsigned int")
    public int sequence() { return nsequence(address()); }
    /** @return the value of the {@code tval_sec} field. */
    public long tval_sec() { return ntval_sec(address()); }
    /** @return the value of the {@code tval_usec} field. */
    public long tval_usec() { return ntval_usec(address()); }

    /** Sets the specified value to the {@code type} field. */
    public drm_wait_vblank_reply type(@NativeType("enum drm_vblank_seq_type") int value) { ntype(address(), value); return this; }
    /** Sets the specified value to the {@code sequence} field. */
    public drm_wait_vblank_reply sequence(@NativeType("unsigned int") int value) { nsequence(address(), value); return this; }
    /** Sets the specified value to the {@code tval_sec} field. */
    public drm_wait_vblank_reply tval_sec(long value) { ntval_sec(address(), value); return this; }
    /** Sets the specified value to the {@code tval_usec} field. */
    public drm_wait_vblank_reply tval_usec(long value) { ntval_usec(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drm_wait_vblank_reply set(
        int type,
        int sequence,
        long tval_sec,
        long tval_usec
    ) {
        type(type);
        sequence(sequence);
        tval_sec(tval_sec);
        tval_usec(tval_usec);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drm_wait_vblank_reply set(drm_wait_vblank_reply src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drm_wait_vblank_reply} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drm_wait_vblank_reply malloc() {
        return new drm_wait_vblank_reply(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drm_wait_vblank_reply} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drm_wait_vblank_reply calloc() {
        return new drm_wait_vblank_reply(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drm_wait_vblank_reply} instance allocated with {@link BufferUtils}. */
    public static drm_wait_vblank_reply create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drm_wait_vblank_reply(memAddress(container), container);
    }

    /** Returns a new {@code drm_wait_vblank_reply} instance for the specified memory address. */
    public static drm_wait_vblank_reply create(long address) {
        return new drm_wait_vblank_reply(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drm_wait_vblank_reply createSafe(long address) {
        return address == NULL ? null : new drm_wait_vblank_reply(address, null);
    }

    /**
     * Returns a new {@link drm_wait_vblank_reply.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_wait_vblank_reply.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drm_wait_vblank_reply.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_wait_vblank_reply.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_wait_vblank_reply.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drm_wait_vblank_reply.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drm_wait_vblank_reply.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drm_wait_vblank_reply.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drm_wait_vblank_reply.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drm_wait_vblank_reply} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_wait_vblank_reply malloc(MemoryStack stack) {
        return new drm_wait_vblank_reply(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drm_wait_vblank_reply} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_wait_vblank_reply calloc(MemoryStack stack) {
        return new drm_wait_vblank_reply(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drm_wait_vblank_reply.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_wait_vblank_reply.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_wait_vblank_reply.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_wait_vblank_reply.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + drm_wait_vblank_reply.TYPE); }
    /** Unsafe version of {@link #sequence}. */
    public static int nsequence(long struct) { return memGetInt(struct + drm_wait_vblank_reply.SEQUENCE); }
    /** Unsafe version of {@link #tval_sec}. */
    public static long ntval_sec(long struct) { return memGetCLong(struct + drm_wait_vblank_reply.TVAL_SEC); }
    /** Unsafe version of {@link #tval_usec}. */
    public static long ntval_usec(long struct) { return memGetCLong(struct + drm_wait_vblank_reply.TVAL_USEC); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + drm_wait_vblank_reply.TYPE, value); }
    /** Unsafe version of {@link #sequence(int) sequence}. */
    public static void nsequence(long struct, int value) { memPutInt(struct + drm_wait_vblank_reply.SEQUENCE, value); }
    /** Unsafe version of {@link #tval_sec(long) tval_sec}. */
    public static void ntval_sec(long struct, long value) { memPutCLong(struct + drm_wait_vblank_reply.TVAL_SEC, value); }
    /** Unsafe version of {@link #tval_usec(long) tval_usec}. */
    public static void ntval_usec(long struct, long value) { memPutCLong(struct + drm_wait_vblank_reply.TVAL_USEC, value); }

    // -----------------------------------

    /** An array of {@link drm_wait_vblank_reply} structs. */
    public static class Buffer extends StructBuffer<drm_wait_vblank_reply, Buffer> implements NativeResource {

        private static final drm_wait_vblank_reply ELEMENT_FACTORY = drm_wait_vblank_reply.create(-1L);

        /**
         * Creates a new {@code drm_wait_vblank_reply.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drm_wait_vblank_reply#SIZEOF}, and its mark will be undefined.</p>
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
        protected drm_wait_vblank_reply getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("enum drm_vblank_seq_type")
        public int type() { return drm_wait_vblank_reply.ntype(address()); }
        /** @return the value of the {@code sequence} field. */
        @NativeType("unsigned int")
        public int sequence() { return drm_wait_vblank_reply.nsequence(address()); }
        /** @return the value of the {@code tval_sec} field. */
        public long tval_sec() { return drm_wait_vblank_reply.ntval_sec(address()); }
        /** @return the value of the {@code tval_usec} field. */
        public long tval_usec() { return drm_wait_vblank_reply.ntval_usec(address()); }

        /** Sets the specified value to the {@code type} field. */
        public drm_wait_vblank_reply.Buffer type(@NativeType("enum drm_vblank_seq_type") int value) { drm_wait_vblank_reply.ntype(address(), value); return this; }
        /** Sets the specified value to the {@code sequence} field. */
        public drm_wait_vblank_reply.Buffer sequence(@NativeType("unsigned int") int value) { drm_wait_vblank_reply.nsequence(address(), value); return this; }
        /** Sets the specified value to the {@code tval_sec} field. */
        public drm_wait_vblank_reply.Buffer tval_sec(long value) { drm_wait_vblank_reply.ntval_sec(address(), value); return this; }
        /** Sets the specified value to the {@code tval_usec} field. */
        public drm_wait_vblank_reply.Buffer tval_usec(long value) { drm_wait_vblank_reply.ntval_usec(address(), value); return this; }

    }

}