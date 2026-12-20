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

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.MemoryStack.*;

/**
 * <pre>{@code
 * struct drmLock {
 *     unsigned int lock;
 *     char padding[60];
 * }}</pre>
 */
public class drmLock extends Struct<drmLock> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        LOCK,
        PADDING;

    static {
        Layout layout = __struct(
            __member(4),
            __array(1, 60)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        LOCK = layout.offsetof(0);
        PADDING = layout.offsetof(1);
    }

    protected drmLock(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drmLock create(long address, @Nullable ByteBuffer container) {
        return new drmLock(address, container);
    }

    /**
     * Creates a {@code drmLock} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drmLock(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code lock} field. */
    @NativeType("unsigned int")
    public int lock() { return nlock(address()); }
    /** @return a {@link ByteBuffer} view of the {@code padding} field. */
    @NativeType("char[60]")
    public ByteBuffer padding() { return npadding(address()); }
    /** @return the value at the specified index of the {@code padding} field. */
    @NativeType("char")
    public byte padding(int index) { return npadding(address(), index); }

    /** Sets the specified value to the {@code lock} field. */
    public drmLock lock(@NativeType("unsigned int") int value) { nlock(address(), value); return this; }
    /** Copies the specified {@link ByteBuffer} to the {@code padding} field. */
    public drmLock padding(@NativeType("char[60]") ByteBuffer value) { npadding(address(), value); return this; }
    /** Sets the specified value at the specified index of the {@code padding} field. */
    public drmLock padding(int index, @NativeType("char") byte value) { npadding(address(), index, value); return this; }

    /** Initializes this struct with the specified values. */
    public drmLock set(
        int lock,
        ByteBuffer padding
    ) {
        lock(lock);
        padding(padding);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drmLock set(drmLock src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drmLock} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drmLock malloc() {
        return new drmLock(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drmLock} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drmLock calloc() {
        return new drmLock(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drmLock} instance allocated with {@link BufferUtils}. */
    public static drmLock create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drmLock(memAddress(container), container);
    }

    /** Returns a new {@code drmLock} instance for the specified memory address. */
    public static drmLock create(long address) {
        return new drmLock(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drmLock createSafe(long address) {
        return address == NULL ? null : new drmLock(address, null);
    }

    /**
     * Returns a new {@link drmLock.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmLock.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drmLock.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmLock.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmLock.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drmLock.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drmLock.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drmLock.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drmLock.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drmLock} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drmLock malloc(MemoryStack stack) {
        return new drmLock(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drmLock} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drmLock calloc(MemoryStack stack) {
        return new drmLock(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drmLock.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmLock.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmLock.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmLock.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #lock}. */
    public static int nlock(long struct) { return memGetInt(struct + drmLock.LOCK); }
    /** Unsafe version of {@link #padding}. */
    public static ByteBuffer npadding(long struct) { return memByteBuffer(struct + drmLock.PADDING, 60); }
    /** Unsafe version of {@link #padding(int) padding}. */
    public static byte npadding(long struct, int index) {
        return memGetByte(struct + drmLock.PADDING + check(index, 60) * 1);
    }

    /** Unsafe version of {@link #lock(int) lock}. */
    public static void nlock(long struct, int value) { memPutInt(struct + drmLock.LOCK, value); }
    /** Unsafe version of {@link #padding(ByteBuffer) padding}. */
    public static void npadding(long struct, ByteBuffer value) {
        if (CHECKS) { checkGT(value, 60); }
        memCopy(memAddress(value), struct + drmLock.PADDING, value.remaining() * 1);
    }
    /** Unsafe version of {@link #padding(int, byte) padding}. */
    public static void npadding(long struct, int index, byte value) {
        memPutByte(struct + drmLock.PADDING + check(index, 60) * 1, value);
    }

    // -----------------------------------

    /** An array of {@link drmLock} structs. */
    public static class Buffer extends StructBuffer<drmLock, Buffer> implements NativeResource {

        private static final drmLock ELEMENT_FACTORY = drmLock.create(-1L);

        /**
         * Creates a new {@code drmLock.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drmLock#SIZEOF}, and its mark will be undefined.</p>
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
        protected drmLock getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code lock} field. */
        @NativeType("unsigned int")
        public int lock() { return drmLock.nlock(address()); }
        /** @return a {@link ByteBuffer} view of the {@code padding} field. */
        @NativeType("char[60]")
        public ByteBuffer padding() { return drmLock.npadding(address()); }
        /** @return the value at the specified index of the {@code padding} field. */
        @NativeType("char")
        public byte padding(int index) { return drmLock.npadding(address(), index); }

        /** Sets the specified value to the {@code lock} field. */
        public drmLock.Buffer lock(@NativeType("unsigned int") int value) { drmLock.nlock(address(), value); return this; }
        /** Copies the specified {@link ByteBuffer} to the {@code padding} field. */
        public drmLock.Buffer padding(@NativeType("char[60]") ByteBuffer value) { drmLock.npadding(address(), value); return this; }
        /** Sets the specified value at the specified index of the {@code padding} field. */
        public drmLock.Buffer padding(int index, @NativeType("char") byte value) { drmLock.npadding(address(), index, value); return this; }

    }

}