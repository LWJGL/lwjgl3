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
 * struct drm_wait_vblank_request {
 *     enum drm_vblank_seq_type type;
 *     unsigned int sequence;
 *     unsigned long signal;
 * }}</pre>
 */
@NativeType("struct drm_wait_vblank_request")
public class drm_wait_vblank_request extends Struct<drm_wait_vblank_request> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        SEQUENCE,
        SIGNAL;

    static {
        Layout layout = __struct(
            __member(4),
            __member(4),
            __member(CLONG_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        SEQUENCE = layout.offsetof(1);
        SIGNAL = layout.offsetof(2);
    }

    protected drm_wait_vblank_request(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drm_wait_vblank_request create(long address, @Nullable ByteBuffer container) {
        return new drm_wait_vblank_request(address, container);
    }

    /**
     * Creates a {@code drm_wait_vblank_request} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drm_wait_vblank_request(ByteBuffer container) {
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
    /** @return the value of the {@code signal} field. */
    @NativeType("unsigned long")
    public long signal() { return nsignal(address()); }

    /** Sets the specified value to the {@code type} field. */
    public drm_wait_vblank_request type(@NativeType("enum drm_vblank_seq_type") int value) { ntype(address(), value); return this; }
    /** Sets the specified value to the {@code sequence} field. */
    public drm_wait_vblank_request sequence(@NativeType("unsigned int") int value) { nsequence(address(), value); return this; }
    /** Sets the specified value to the {@code signal} field. */
    public drm_wait_vblank_request signal(@NativeType("unsigned long") long value) { nsignal(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drm_wait_vblank_request set(
        int type,
        int sequence,
        long signal
    ) {
        type(type);
        sequence(sequence);
        signal(signal);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drm_wait_vblank_request set(drm_wait_vblank_request src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drm_wait_vblank_request} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drm_wait_vblank_request malloc() {
        return new drm_wait_vblank_request(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drm_wait_vblank_request} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drm_wait_vblank_request calloc() {
        return new drm_wait_vblank_request(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drm_wait_vblank_request} instance allocated with {@link BufferUtils}. */
    public static drm_wait_vblank_request create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drm_wait_vblank_request(memAddress(container), container);
    }

    /** Returns a new {@code drm_wait_vblank_request} instance for the specified memory address. */
    public static drm_wait_vblank_request create(long address) {
        return new drm_wait_vblank_request(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drm_wait_vblank_request createSafe(long address) {
        return address == NULL ? null : new drm_wait_vblank_request(address, null);
    }

    /**
     * Returns a new {@link drm_wait_vblank_request.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_wait_vblank_request.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drm_wait_vblank_request.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_wait_vblank_request.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_wait_vblank_request.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drm_wait_vblank_request.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drm_wait_vblank_request.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drm_wait_vblank_request.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drm_wait_vblank_request.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drm_wait_vblank_request} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_wait_vblank_request malloc(MemoryStack stack) {
        return new drm_wait_vblank_request(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drm_wait_vblank_request} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_wait_vblank_request calloc(MemoryStack stack) {
        return new drm_wait_vblank_request(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drm_wait_vblank_request.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_wait_vblank_request.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_wait_vblank_request.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_wait_vblank_request.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + drm_wait_vblank_request.TYPE); }
    /** Unsafe version of {@link #sequence}. */
    public static int nsequence(long struct) { return memGetInt(struct + drm_wait_vblank_request.SEQUENCE); }
    /** Unsafe version of {@link #signal}. */
    public static long nsignal(long struct) { return memGetCLong(struct + drm_wait_vblank_request.SIGNAL); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + drm_wait_vblank_request.TYPE, value); }
    /** Unsafe version of {@link #sequence(int) sequence}. */
    public static void nsequence(long struct, int value) { memPutInt(struct + drm_wait_vblank_request.SEQUENCE, value); }
    /** Unsafe version of {@link #signal(long) signal}. */
    public static void nsignal(long struct, long value) { memPutCLong(struct + drm_wait_vblank_request.SIGNAL, value); }

    // -----------------------------------

    /** An array of {@link drm_wait_vblank_request} structs. */
    public static class Buffer extends StructBuffer<drm_wait_vblank_request, Buffer> implements NativeResource {

        private static final drm_wait_vblank_request ELEMENT_FACTORY = drm_wait_vblank_request.create(-1L);

        /**
         * Creates a new {@code drm_wait_vblank_request.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drm_wait_vblank_request#SIZEOF}, and its mark will be undefined.</p>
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
        protected drm_wait_vblank_request getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("enum drm_vblank_seq_type")
        public int type() { return drm_wait_vblank_request.ntype(address()); }
        /** @return the value of the {@code sequence} field. */
        @NativeType("unsigned int")
        public int sequence() { return drm_wait_vblank_request.nsequence(address()); }
        /** @return the value of the {@code signal} field. */
        @NativeType("unsigned long")
        public long signal() { return drm_wait_vblank_request.nsignal(address()); }

        /** Sets the specified value to the {@code type} field. */
        public drm_wait_vblank_request.Buffer type(@NativeType("enum drm_vblank_seq_type") int value) { drm_wait_vblank_request.ntype(address(), value); return this; }
        /** Sets the specified value to the {@code sequence} field. */
        public drm_wait_vblank_request.Buffer sequence(@NativeType("unsigned int") int value) { drm_wait_vblank_request.nsequence(address(), value); return this; }
        /** Sets the specified value to the {@code signal} field. */
        public drm_wait_vblank_request.Buffer signal(@NativeType("unsigned long") long value) { drm_wait_vblank_request.nsignal(address(), value); return this; }

    }

}