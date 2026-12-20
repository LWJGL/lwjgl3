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
 * struct drmVBlankReq {
 *     drmVBlankSeqType type;
 *     unsigned int sequence;
 *     unsigned long signal;
 * }}</pre>
 */
public class drmVBlankReq extends Struct<drmVBlankReq> implements NativeResource {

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

    protected drmVBlankReq(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drmVBlankReq create(long address, @Nullable ByteBuffer container) {
        return new drmVBlankReq(address, container);
    }

    /**
     * Creates a {@code drmVBlankReq} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drmVBlankReq(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code type} field. */
    @NativeType("drmVBlankSeqType")
    public int type() { return ntype(address()); }
    /** @return the value of the {@code sequence} field. */
    @NativeType("unsigned int")
    public int sequence() { return nsequence(address()); }
    /** @return the value of the {@code signal} field. */
    @NativeType("unsigned long")
    public long signal() { return nsignal(address()); }

    /** Sets the specified value to the {@code type} field. */
    public drmVBlankReq type(@NativeType("drmVBlankSeqType") int value) { ntype(address(), value); return this; }
    /** Sets the specified value to the {@code sequence} field. */
    public drmVBlankReq sequence(@NativeType("unsigned int") int value) { nsequence(address(), value); return this; }
    /** Sets the specified value to the {@code signal} field. */
    public drmVBlankReq signal(@NativeType("unsigned long") long value) { nsignal(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drmVBlankReq set(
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
    public drmVBlankReq set(drmVBlankReq src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drmVBlankReq} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drmVBlankReq malloc() {
        return new drmVBlankReq(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drmVBlankReq} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drmVBlankReq calloc() {
        return new drmVBlankReq(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drmVBlankReq} instance allocated with {@link BufferUtils}. */
    public static drmVBlankReq create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drmVBlankReq(memAddress(container), container);
    }

    /** Returns a new {@code drmVBlankReq} instance for the specified memory address. */
    public static drmVBlankReq create(long address) {
        return new drmVBlankReq(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drmVBlankReq createSafe(long address) {
        return address == NULL ? null : new drmVBlankReq(address, null);
    }

    /**
     * Returns a new {@link drmVBlankReq.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmVBlankReq.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drmVBlankReq.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmVBlankReq.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmVBlankReq.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drmVBlankReq.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drmVBlankReq.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drmVBlankReq.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drmVBlankReq.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drmVBlankReq} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drmVBlankReq malloc(MemoryStack stack) {
        return new drmVBlankReq(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drmVBlankReq} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drmVBlankReq calloc(MemoryStack stack) {
        return new drmVBlankReq(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drmVBlankReq.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmVBlankReq.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmVBlankReq.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmVBlankReq.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + drmVBlankReq.TYPE); }
    /** Unsafe version of {@link #sequence}. */
    public static int nsequence(long struct) { return memGetInt(struct + drmVBlankReq.SEQUENCE); }
    /** Unsafe version of {@link #signal}. */
    public static long nsignal(long struct) { return memGetCLong(struct + drmVBlankReq.SIGNAL); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + drmVBlankReq.TYPE, value); }
    /** Unsafe version of {@link #sequence(int) sequence}. */
    public static void nsequence(long struct, int value) { memPutInt(struct + drmVBlankReq.SEQUENCE, value); }
    /** Unsafe version of {@link #signal(long) signal}. */
    public static void nsignal(long struct, long value) { memPutCLong(struct + drmVBlankReq.SIGNAL, value); }

    // -----------------------------------

    /** An array of {@link drmVBlankReq} structs. */
    public static class Buffer extends StructBuffer<drmVBlankReq, Buffer> implements NativeResource {

        private static final drmVBlankReq ELEMENT_FACTORY = drmVBlankReq.create(-1L);

        /**
         * Creates a new {@code drmVBlankReq.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drmVBlankReq#SIZEOF}, and its mark will be undefined.</p>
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
        protected drmVBlankReq getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("drmVBlankSeqType")
        public int type() { return drmVBlankReq.ntype(address()); }
        /** @return the value of the {@code sequence} field. */
        @NativeType("unsigned int")
        public int sequence() { return drmVBlankReq.nsequence(address()); }
        /** @return the value of the {@code signal} field. */
        @NativeType("unsigned long")
        public long signal() { return drmVBlankReq.nsignal(address()); }

        /** Sets the specified value to the {@code type} field. */
        public drmVBlankReq.Buffer type(@NativeType("drmVBlankSeqType") int value) { drmVBlankReq.ntype(address(), value); return this; }
        /** Sets the specified value to the {@code sequence} field. */
        public drmVBlankReq.Buffer sequence(@NativeType("unsigned int") int value) { drmVBlankReq.nsequence(address(), value); return this; }
        /** Sets the specified value to the {@code signal} field. */
        public drmVBlankReq.Buffer signal(@NativeType("unsigned long") long value) { drmVBlankReq.nsignal(address(), value); return this; }

    }

}