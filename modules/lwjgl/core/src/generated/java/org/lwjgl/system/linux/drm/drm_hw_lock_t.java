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
 * struct drm_hw_lock_t {
 *     unsigned int lock;
 *     char padding[60];
 * }}</pre>
 */
public class drm_hw_lock_t extends Struct<drm_hw_lock_t> implements NativeResource {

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

    protected drm_hw_lock_t(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drm_hw_lock_t create(long address, @Nullable ByteBuffer container) {
        return new drm_hw_lock_t(address, container);
    }

    /**
     * Creates a {@code drm_hw_lock_t} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drm_hw_lock_t(ByteBuffer container) {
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
    public drm_hw_lock_t lock(@NativeType("unsigned int") int value) { nlock(address(), value); return this; }
    /** Copies the specified {@link ByteBuffer} to the {@code padding} field. */
    public drm_hw_lock_t padding(@NativeType("char[60]") ByteBuffer value) { npadding(address(), value); return this; }
    /** Sets the specified value at the specified index of the {@code padding} field. */
    public drm_hw_lock_t padding(int index, @NativeType("char") byte value) { npadding(address(), index, value); return this; }

    /** Initializes this struct with the specified values. */
    public drm_hw_lock_t set(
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
    public drm_hw_lock_t set(drm_hw_lock_t src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drm_hw_lock_t} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drm_hw_lock_t malloc() {
        return new drm_hw_lock_t(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drm_hw_lock_t} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drm_hw_lock_t calloc() {
        return new drm_hw_lock_t(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drm_hw_lock_t} instance allocated with {@link BufferUtils}. */
    public static drm_hw_lock_t create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drm_hw_lock_t(memAddress(container), container);
    }

    /** Returns a new {@code drm_hw_lock_t} instance for the specified memory address. */
    public static drm_hw_lock_t create(long address) {
        return new drm_hw_lock_t(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drm_hw_lock_t createSafe(long address) {
        return address == NULL ? null : new drm_hw_lock_t(address, null);
    }

    /**
     * Returns a new {@link drm_hw_lock_t.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_hw_lock_t.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drm_hw_lock_t.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_hw_lock_t.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_hw_lock_t.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drm_hw_lock_t.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drm_hw_lock_t.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drm_hw_lock_t.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drm_hw_lock_t.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drm_hw_lock_t} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_hw_lock_t malloc(MemoryStack stack) {
        return new drm_hw_lock_t(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drm_hw_lock_t} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_hw_lock_t calloc(MemoryStack stack) {
        return new drm_hw_lock_t(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drm_hw_lock_t.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_hw_lock_t.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_hw_lock_t.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_hw_lock_t.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #lock}. */
    public static int nlock(long struct) { return memGetInt(struct + drm_hw_lock_t.LOCK); }
    /** Unsafe version of {@link #padding}. */
    public static ByteBuffer npadding(long struct) { return memByteBuffer(struct + drm_hw_lock_t.PADDING, 60); }
    /** Unsafe version of {@link #padding(int) padding}. */
    public static byte npadding(long struct, int index) {
        return memGetByte(struct + drm_hw_lock_t.PADDING + check(index, 60) * 1);
    }

    /** Unsafe version of {@link #lock(int) lock}. */
    public static void nlock(long struct, int value) { memPutInt(struct + drm_hw_lock_t.LOCK, value); }
    /** Unsafe version of {@link #padding(ByteBuffer) padding}. */
    public static void npadding(long struct, ByteBuffer value) {
        if (CHECKS) { checkGT(value, 60); }
        memCopy(memAddress(value), struct + drm_hw_lock_t.PADDING, value.remaining() * 1);
    }
    /** Unsafe version of {@link #padding(int, byte) padding}. */
    public static void npadding(long struct, int index, byte value) {
        memPutByte(struct + drm_hw_lock_t.PADDING + check(index, 60) * 1, value);
    }

    // -----------------------------------

    /** An array of {@link drm_hw_lock_t} structs. */
    public static class Buffer extends StructBuffer<drm_hw_lock_t, Buffer> implements NativeResource {

        private static final drm_hw_lock_t ELEMENT_FACTORY = drm_hw_lock_t.create(-1L);

        /**
         * Creates a new {@code drm_hw_lock_t.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drm_hw_lock_t#SIZEOF}, and its mark will be undefined.</p>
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
        protected drm_hw_lock_t getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code lock} field. */
        @NativeType("unsigned int")
        public int lock() { return drm_hw_lock_t.nlock(address()); }
        /** @return a {@link ByteBuffer} view of the {@code padding} field. */
        @NativeType("char[60]")
        public ByteBuffer padding() { return drm_hw_lock_t.npadding(address()); }
        /** @return the value at the specified index of the {@code padding} field. */
        @NativeType("char")
        public byte padding(int index) { return drm_hw_lock_t.npadding(address(), index); }

        /** Sets the specified value to the {@code lock} field. */
        public drm_hw_lock_t.Buffer lock(@NativeType("unsigned int") int value) { drm_hw_lock_t.nlock(address(), value); return this; }
        /** Copies the specified {@link ByteBuffer} to the {@code padding} field. */
        public drm_hw_lock_t.Buffer padding(@NativeType("char[60]") ByteBuffer value) { drm_hw_lock_t.npadding(address(), value); return this; }
        /** Sets the specified value at the specified index of the {@code padding} field. */
        public drm_hw_lock_t.Buffer padding(int index, @NativeType("char") byte value) { drm_hw_lock_t.npadding(address(), index, value); return this; }

    }

}