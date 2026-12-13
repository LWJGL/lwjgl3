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
 * struct drm_control {
 *     int func;
 *     int irq;
 * }}</pre>
 */
@NativeType("struct drm_control")
public class drm_control extends Struct<drm_control> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        FUNC,
        IRQ;

    static {
        Layout layout = __struct(
            __member(4),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        FUNC = layout.offsetof(0);
        IRQ = layout.offsetof(1);
    }

    protected drm_control(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drm_control create(long address, @Nullable ByteBuffer container) {
        return new drm_control(address, container);
    }

    /**
     * Creates a {@code drm_control} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drm_control(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code func} field. */
    public int func() { return nfunc(address()); }
    /** @return the value of the {@code irq} field. */
    public int irq() { return nirq(address()); }

    /** Sets the specified value to the {@code func} field. */
    public drm_control func(int value) { nfunc(address(), value); return this; }
    /** Sets the specified value to the {@code irq} field. */
    public drm_control irq(int value) { nirq(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drm_control set(
        int func,
        int irq
    ) {
        func(func);
        irq(irq);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drm_control set(drm_control src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drm_control} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drm_control malloc() {
        return new drm_control(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drm_control} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drm_control calloc() {
        return new drm_control(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drm_control} instance allocated with {@link BufferUtils}. */
    public static drm_control create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drm_control(memAddress(container), container);
    }

    /** Returns a new {@code drm_control} instance for the specified memory address. */
    public static drm_control create(long address) {
        return new drm_control(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drm_control createSafe(long address) {
        return address == NULL ? null : new drm_control(address, null);
    }

    /**
     * Returns a new {@link drm_control.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_control.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drm_control.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_control.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_control.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drm_control.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drm_control.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drm_control.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drm_control.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drm_control} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_control malloc(MemoryStack stack) {
        return new drm_control(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drm_control} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_control calloc(MemoryStack stack) {
        return new drm_control(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drm_control.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_control.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_control.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_control.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #func}. */
    public static int nfunc(long struct) { return memGetInt(struct + drm_control.FUNC); }
    /** Unsafe version of {@link #irq}. */
    public static int nirq(long struct) { return memGetInt(struct + drm_control.IRQ); }

    /** Unsafe version of {@link #func(int) func}. */
    public static void nfunc(long struct, int value) { memPutInt(struct + drm_control.FUNC, value); }
    /** Unsafe version of {@link #irq(int) irq}. */
    public static void nirq(long struct, int value) { memPutInt(struct + drm_control.IRQ, value); }

    // -----------------------------------

    /** An array of {@link drm_control} structs. */
    public static class Buffer extends StructBuffer<drm_control, Buffer> implements NativeResource {

        private static final drm_control ELEMENT_FACTORY = drm_control.create(-1L);

        /**
         * Creates a new {@code drm_control.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drm_control#SIZEOF}, and its mark will be undefined.</p>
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
        protected drm_control getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code func} field. */
        public int func() { return drm_control.nfunc(address()); }
        /** @return the value of the {@code irq} field. */
        public int irq() { return drm_control.nirq(address()); }

        /** Sets the specified value to the {@code func} field. */
        public drm_control.Buffer func(int value) { drm_control.nfunc(address(), value); return this; }
        /** Sets the specified value to the {@code irq} field. */
        public drm_control.Buffer irq(int value) { drm_control.nirq(address(), value); return this; }

    }

}