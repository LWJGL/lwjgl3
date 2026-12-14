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
 * struct drm_irq_busid_t {
 *     int irq;
 *     int busnum;
 *     int devnum;
 *     int funcnum;
 * }}</pre>
 */
public class drm_irq_busid_t extends Struct<drm_irq_busid_t> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        IRQ,
        BUSNUM,
        DEVNUM,
        FUNCNUM;

    static {
        Layout layout = __struct(
            __member(4),
            __member(4),
            __member(4),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        IRQ = layout.offsetof(0);
        BUSNUM = layout.offsetof(1);
        DEVNUM = layout.offsetof(2);
        FUNCNUM = layout.offsetof(3);
    }

    protected drm_irq_busid_t(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drm_irq_busid_t create(long address, @Nullable ByteBuffer container) {
        return new drm_irq_busid_t(address, container);
    }

    /**
     * Creates a {@code drm_irq_busid_t} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drm_irq_busid_t(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code irq} field. */
    public int irq() { return nirq(address()); }
    /** @return the value of the {@code busnum} field. */
    public int busnum() { return nbusnum(address()); }
    /** @return the value of the {@code devnum} field. */
    public int devnum() { return ndevnum(address()); }
    /** @return the value of the {@code funcnum} field. */
    public int funcnum() { return nfuncnum(address()); }

    /** Sets the specified value to the {@code irq} field. */
    public drm_irq_busid_t irq(int value) { nirq(address(), value); return this; }
    /** Sets the specified value to the {@code busnum} field. */
    public drm_irq_busid_t busnum(int value) { nbusnum(address(), value); return this; }
    /** Sets the specified value to the {@code devnum} field. */
    public drm_irq_busid_t devnum(int value) { ndevnum(address(), value); return this; }
    /** Sets the specified value to the {@code funcnum} field. */
    public drm_irq_busid_t funcnum(int value) { nfuncnum(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drm_irq_busid_t set(
        int irq,
        int busnum,
        int devnum,
        int funcnum
    ) {
        irq(irq);
        busnum(busnum);
        devnum(devnum);
        funcnum(funcnum);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drm_irq_busid_t set(drm_irq_busid_t src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drm_irq_busid_t} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drm_irq_busid_t malloc() {
        return new drm_irq_busid_t(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drm_irq_busid_t} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drm_irq_busid_t calloc() {
        return new drm_irq_busid_t(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drm_irq_busid_t} instance allocated with {@link BufferUtils}. */
    public static drm_irq_busid_t create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drm_irq_busid_t(memAddress(container), container);
    }

    /** Returns a new {@code drm_irq_busid_t} instance for the specified memory address. */
    public static drm_irq_busid_t create(long address) {
        return new drm_irq_busid_t(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drm_irq_busid_t createSafe(long address) {
        return address == NULL ? null : new drm_irq_busid_t(address, null);
    }

    /**
     * Returns a new {@link drm_irq_busid_t.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_irq_busid_t.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drm_irq_busid_t.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_irq_busid_t.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_irq_busid_t.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drm_irq_busid_t.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drm_irq_busid_t.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drm_irq_busid_t.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drm_irq_busid_t.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drm_irq_busid_t} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_irq_busid_t malloc(MemoryStack stack) {
        return new drm_irq_busid_t(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drm_irq_busid_t} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_irq_busid_t calloc(MemoryStack stack) {
        return new drm_irq_busid_t(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drm_irq_busid_t.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_irq_busid_t.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_irq_busid_t.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_irq_busid_t.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #irq}. */
    public static int nirq(long struct) { return memGetInt(struct + drm_irq_busid_t.IRQ); }
    /** Unsafe version of {@link #busnum}. */
    public static int nbusnum(long struct) { return memGetInt(struct + drm_irq_busid_t.BUSNUM); }
    /** Unsafe version of {@link #devnum}. */
    public static int ndevnum(long struct) { return memGetInt(struct + drm_irq_busid_t.DEVNUM); }
    /** Unsafe version of {@link #funcnum}. */
    public static int nfuncnum(long struct) { return memGetInt(struct + drm_irq_busid_t.FUNCNUM); }

    /** Unsafe version of {@link #irq(int) irq}. */
    public static void nirq(long struct, int value) { memPutInt(struct + drm_irq_busid_t.IRQ, value); }
    /** Unsafe version of {@link #busnum(int) busnum}. */
    public static void nbusnum(long struct, int value) { memPutInt(struct + drm_irq_busid_t.BUSNUM, value); }
    /** Unsafe version of {@link #devnum(int) devnum}. */
    public static void ndevnum(long struct, int value) { memPutInt(struct + drm_irq_busid_t.DEVNUM, value); }
    /** Unsafe version of {@link #funcnum(int) funcnum}. */
    public static void nfuncnum(long struct, int value) { memPutInt(struct + drm_irq_busid_t.FUNCNUM, value); }

    // -----------------------------------

    /** An array of {@link drm_irq_busid_t} structs. */
    public static class Buffer extends StructBuffer<drm_irq_busid_t, Buffer> implements NativeResource {

        private static final drm_irq_busid_t ELEMENT_FACTORY = drm_irq_busid_t.create(-1L);

        /**
         * Creates a new {@code drm_irq_busid_t.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drm_irq_busid_t#SIZEOF}, and its mark will be undefined.</p>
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
        protected drm_irq_busid_t getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code irq} field. */
        public int irq() { return drm_irq_busid_t.nirq(address()); }
        /** @return the value of the {@code busnum} field. */
        public int busnum() { return drm_irq_busid_t.nbusnum(address()); }
        /** @return the value of the {@code devnum} field. */
        public int devnum() { return drm_irq_busid_t.ndevnum(address()); }
        /** @return the value of the {@code funcnum} field. */
        public int funcnum() { return drm_irq_busid_t.nfuncnum(address()); }

        /** Sets the specified value to the {@code irq} field. */
        public drm_irq_busid_t.Buffer irq(int value) { drm_irq_busid_t.nirq(address(), value); return this; }
        /** Sets the specified value to the {@code busnum} field. */
        public drm_irq_busid_t.Buffer busnum(int value) { drm_irq_busid_t.nbusnum(address(), value); return this; }
        /** Sets the specified value to the {@code devnum} field. */
        public drm_irq_busid_t.Buffer devnum(int value) { drm_irq_busid_t.ndevnum(address(), value); return this; }
        /** Sets the specified value to the {@code funcnum} field. */
        public drm_irq_busid_t.Buffer funcnum(int value) { drm_irq_busid_t.nfuncnum(address(), value); return this; }

    }

}