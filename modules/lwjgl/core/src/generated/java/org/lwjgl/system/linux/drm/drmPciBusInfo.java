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
 * struct drmPciBusInfo {
 *     uint16_t domain;
 *     uint8_t bus;
 *     uint8_t dev;
 *     uint8_t func;
 * }}</pre>
 */
public class drmPciBusInfo extends Struct<drmPciBusInfo> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        DOMAIN,
        BUS,
        DEV,
        FUNC;

    static {
        Layout layout = __struct(
            __member(2),
            __member(1),
            __member(1),
            __member(1)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        DOMAIN = layout.offsetof(0);
        BUS = layout.offsetof(1);
        DEV = layout.offsetof(2);
        FUNC = layout.offsetof(3);
    }

    protected drmPciBusInfo(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drmPciBusInfo create(long address, @Nullable ByteBuffer container) {
        return new drmPciBusInfo(address, container);
    }

    /**
     * Creates a {@code drmPciBusInfo} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drmPciBusInfo(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code domain} field. */
    @NativeType("uint16_t")
    public short domain() { return ndomain(address()); }
    /** @return the value of the {@code bus} field. */
    @NativeType("uint8_t")
    public byte bus() { return nbus(address()); }
    /** @return the value of the {@code dev} field. */
    @NativeType("uint8_t")
    public byte dev() { return ndev(address()); }
    /** @return the value of the {@code func} field. */
    @NativeType("uint8_t")
    public byte func() { return nfunc(address()); }

    /** Sets the specified value to the {@code domain} field. */
    public drmPciBusInfo domain(@NativeType("uint16_t") short value) { ndomain(address(), value); return this; }
    /** Sets the specified value to the {@code bus} field. */
    public drmPciBusInfo bus(@NativeType("uint8_t") byte value) { nbus(address(), value); return this; }
    /** Sets the specified value to the {@code dev} field. */
    public drmPciBusInfo dev(@NativeType("uint8_t") byte value) { ndev(address(), value); return this; }
    /** Sets the specified value to the {@code func} field. */
    public drmPciBusInfo func(@NativeType("uint8_t") byte value) { nfunc(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drmPciBusInfo set(
        short domain,
        byte bus,
        byte dev,
        byte func
    ) {
        domain(domain);
        bus(bus);
        dev(dev);
        func(func);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drmPciBusInfo set(drmPciBusInfo src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drmPciBusInfo} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drmPciBusInfo malloc() {
        return new drmPciBusInfo(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drmPciBusInfo} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drmPciBusInfo calloc() {
        return new drmPciBusInfo(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drmPciBusInfo} instance allocated with {@link BufferUtils}. */
    public static drmPciBusInfo create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drmPciBusInfo(memAddress(container), container);
    }

    /** Returns a new {@code drmPciBusInfo} instance for the specified memory address. */
    public static drmPciBusInfo create(long address) {
        return new drmPciBusInfo(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drmPciBusInfo createSafe(long address) {
        return address == NULL ? null : new drmPciBusInfo(address, null);
    }

    /**
     * Returns a new {@link drmPciBusInfo.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmPciBusInfo.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drmPciBusInfo.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmPciBusInfo.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmPciBusInfo.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drmPciBusInfo.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drmPciBusInfo.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drmPciBusInfo.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drmPciBusInfo.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drmPciBusInfo} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drmPciBusInfo malloc(MemoryStack stack) {
        return new drmPciBusInfo(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drmPciBusInfo} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drmPciBusInfo calloc(MemoryStack stack) {
        return new drmPciBusInfo(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drmPciBusInfo.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmPciBusInfo.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmPciBusInfo.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmPciBusInfo.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #domain}. */
    public static short ndomain(long struct) { return memGetShort(struct + drmPciBusInfo.DOMAIN); }
    /** Unsafe version of {@link #bus}. */
    public static byte nbus(long struct) { return memGetByte(struct + drmPciBusInfo.BUS); }
    /** Unsafe version of {@link #dev}. */
    public static byte ndev(long struct) { return memGetByte(struct + drmPciBusInfo.DEV); }
    /** Unsafe version of {@link #func}. */
    public static byte nfunc(long struct) { return memGetByte(struct + drmPciBusInfo.FUNC); }

    /** Unsafe version of {@link #domain(short) domain}. */
    public static void ndomain(long struct, short value) { memPutShort(struct + drmPciBusInfo.DOMAIN, value); }
    /** Unsafe version of {@link #bus(byte) bus}. */
    public static void nbus(long struct, byte value) { memPutByte(struct + drmPciBusInfo.BUS, value); }
    /** Unsafe version of {@link #dev(byte) dev}. */
    public static void ndev(long struct, byte value) { memPutByte(struct + drmPciBusInfo.DEV, value); }
    /** Unsafe version of {@link #func(byte) func}. */
    public static void nfunc(long struct, byte value) { memPutByte(struct + drmPciBusInfo.FUNC, value); }

    // -----------------------------------

    /** An array of {@link drmPciBusInfo} structs. */
    public static class Buffer extends StructBuffer<drmPciBusInfo, Buffer> implements NativeResource {

        private static final drmPciBusInfo ELEMENT_FACTORY = drmPciBusInfo.create(-1L);

        /**
         * Creates a new {@code drmPciBusInfo.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drmPciBusInfo#SIZEOF}, and its mark will be undefined.</p>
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
        protected drmPciBusInfo getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code domain} field. */
        @NativeType("uint16_t")
        public short domain() { return drmPciBusInfo.ndomain(address()); }
        /** @return the value of the {@code bus} field. */
        @NativeType("uint8_t")
        public byte bus() { return drmPciBusInfo.nbus(address()); }
        /** @return the value of the {@code dev} field. */
        @NativeType("uint8_t")
        public byte dev() { return drmPciBusInfo.ndev(address()); }
        /** @return the value of the {@code func} field. */
        @NativeType("uint8_t")
        public byte func() { return drmPciBusInfo.nfunc(address()); }

        /** Sets the specified value to the {@code domain} field. */
        public drmPciBusInfo.Buffer domain(@NativeType("uint16_t") short value) { drmPciBusInfo.ndomain(address(), value); return this; }
        /** Sets the specified value to the {@code bus} field. */
        public drmPciBusInfo.Buffer bus(@NativeType("uint8_t") byte value) { drmPciBusInfo.nbus(address(), value); return this; }
        /** Sets the specified value to the {@code dev} field. */
        public drmPciBusInfo.Buffer dev(@NativeType("uint8_t") byte value) { drmPciBusInfo.ndev(address(), value); return this; }
        /** Sets the specified value to the {@code func} field. */
        public drmPciBusInfo.Buffer func(@NativeType("uint8_t") byte value) { drmPciBusInfo.nfunc(address(), value); return this; }

    }

}