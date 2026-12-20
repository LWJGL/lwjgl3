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
 * struct drmVBlankReply {
 *     drmVBlankSeqType type;
 *     unsigned int sequence;
 *     long tval_sec;
 *     long tval_usec;
 * }}</pre>
 */
public class drmVBlankReply extends Struct<drmVBlankReply> implements NativeResource {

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

    protected drmVBlankReply(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drmVBlankReply create(long address, @Nullable ByteBuffer container) {
        return new drmVBlankReply(address, container);
    }

    /**
     * Creates a {@code drmVBlankReply} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drmVBlankReply(ByteBuffer container) {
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
    /** @return the value of the {@code tval_sec} field. */
    public long tval_sec() { return ntval_sec(address()); }
    /** @return the value of the {@code tval_usec} field. */
    public long tval_usec() { return ntval_usec(address()); }

    /** Sets the specified value to the {@code type} field. */
    public drmVBlankReply type(@NativeType("drmVBlankSeqType") int value) { ntype(address(), value); return this; }
    /** Sets the specified value to the {@code sequence} field. */
    public drmVBlankReply sequence(@NativeType("unsigned int") int value) { nsequence(address(), value); return this; }
    /** Sets the specified value to the {@code tval_sec} field. */
    public drmVBlankReply tval_sec(long value) { ntval_sec(address(), value); return this; }
    /** Sets the specified value to the {@code tval_usec} field. */
    public drmVBlankReply tval_usec(long value) { ntval_usec(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drmVBlankReply set(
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
    public drmVBlankReply set(drmVBlankReply src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drmVBlankReply} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drmVBlankReply malloc() {
        return new drmVBlankReply(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drmVBlankReply} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drmVBlankReply calloc() {
        return new drmVBlankReply(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drmVBlankReply} instance allocated with {@link BufferUtils}. */
    public static drmVBlankReply create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drmVBlankReply(memAddress(container), container);
    }

    /** Returns a new {@code drmVBlankReply} instance for the specified memory address. */
    public static drmVBlankReply create(long address) {
        return new drmVBlankReply(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drmVBlankReply createSafe(long address) {
        return address == NULL ? null : new drmVBlankReply(address, null);
    }

    /**
     * Returns a new {@link drmVBlankReply.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmVBlankReply.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drmVBlankReply.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmVBlankReply.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmVBlankReply.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drmVBlankReply.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drmVBlankReply.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drmVBlankReply.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drmVBlankReply.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drmVBlankReply} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drmVBlankReply malloc(MemoryStack stack) {
        return new drmVBlankReply(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drmVBlankReply} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drmVBlankReply calloc(MemoryStack stack) {
        return new drmVBlankReply(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drmVBlankReply.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmVBlankReply.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmVBlankReply.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmVBlankReply.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + drmVBlankReply.TYPE); }
    /** Unsafe version of {@link #sequence}. */
    public static int nsequence(long struct) { return memGetInt(struct + drmVBlankReply.SEQUENCE); }
    /** Unsafe version of {@link #tval_sec}. */
    public static long ntval_sec(long struct) { return memGetCLong(struct + drmVBlankReply.TVAL_SEC); }
    /** Unsafe version of {@link #tval_usec}. */
    public static long ntval_usec(long struct) { return memGetCLong(struct + drmVBlankReply.TVAL_USEC); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + drmVBlankReply.TYPE, value); }
    /** Unsafe version of {@link #sequence(int) sequence}. */
    public static void nsequence(long struct, int value) { memPutInt(struct + drmVBlankReply.SEQUENCE, value); }
    /** Unsafe version of {@link #tval_sec(long) tval_sec}. */
    public static void ntval_sec(long struct, long value) { memPutCLong(struct + drmVBlankReply.TVAL_SEC, value); }
    /** Unsafe version of {@link #tval_usec(long) tval_usec}. */
    public static void ntval_usec(long struct, long value) { memPutCLong(struct + drmVBlankReply.TVAL_USEC, value); }

    // -----------------------------------

    /** An array of {@link drmVBlankReply} structs. */
    public static class Buffer extends StructBuffer<drmVBlankReply, Buffer> implements NativeResource {

        private static final drmVBlankReply ELEMENT_FACTORY = drmVBlankReply.create(-1L);

        /**
         * Creates a new {@code drmVBlankReply.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drmVBlankReply#SIZEOF}, and its mark will be undefined.</p>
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
        protected drmVBlankReply getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("drmVBlankSeqType")
        public int type() { return drmVBlankReply.ntype(address()); }
        /** @return the value of the {@code sequence} field. */
        @NativeType("unsigned int")
        public int sequence() { return drmVBlankReply.nsequence(address()); }
        /** @return the value of the {@code tval_sec} field. */
        public long tval_sec() { return drmVBlankReply.ntval_sec(address()); }
        /** @return the value of the {@code tval_usec} field. */
        public long tval_usec() { return drmVBlankReply.ntval_usec(address()); }

        /** Sets the specified value to the {@code type} field. */
        public drmVBlankReply.Buffer type(@NativeType("drmVBlankSeqType") int value) { drmVBlankReply.ntype(address(), value); return this; }
        /** Sets the specified value to the {@code sequence} field. */
        public drmVBlankReply.Buffer sequence(@NativeType("unsigned int") int value) { drmVBlankReply.nsequence(address(), value); return this; }
        /** Sets the specified value to the {@code tval_sec} field. */
        public drmVBlankReply.Buffer tval_sec(long value) { drmVBlankReply.ntval_sec(address(), value); return this; }
        /** Sets the specified value to the {@code tval_usec} field. */
        public drmVBlankReply.Buffer tval_usec(long value) { drmVBlankReply.ntval_usec(address(), value); return this; }

    }

}