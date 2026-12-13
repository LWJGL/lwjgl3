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
 * struct drmUsbBusInfo {
 *     uint8_t bus;
 *     uint8_t dev;
 * }}</pre>
 */
public class drmUsbBusInfo extends Struct<drmUsbBusInfo> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        BUS,
        DEV;

    static {
        Layout layout = __struct(
            __member(1),
            __member(1)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        BUS = layout.offsetof(0);
        DEV = layout.offsetof(1);
    }

    protected drmUsbBusInfo(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drmUsbBusInfo create(long address, @Nullable ByteBuffer container) {
        return new drmUsbBusInfo(address, container);
    }

    /**
     * Creates a {@code drmUsbBusInfo} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drmUsbBusInfo(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code bus} field. */
    @NativeType("uint8_t")
    public byte bus() { return nbus(address()); }
    /** @return the value of the {@code dev} field. */
    @NativeType("uint8_t")
    public byte dev() { return ndev(address()); }

    /** Sets the specified value to the {@code bus} field. */
    public drmUsbBusInfo bus(@NativeType("uint8_t") byte value) { nbus(address(), value); return this; }
    /** Sets the specified value to the {@code dev} field. */
    public drmUsbBusInfo dev(@NativeType("uint8_t") byte value) { ndev(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drmUsbBusInfo set(
        byte bus,
        byte dev
    ) {
        bus(bus);
        dev(dev);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drmUsbBusInfo set(drmUsbBusInfo src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drmUsbBusInfo} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drmUsbBusInfo malloc() {
        return new drmUsbBusInfo(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drmUsbBusInfo} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drmUsbBusInfo calloc() {
        return new drmUsbBusInfo(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drmUsbBusInfo} instance allocated with {@link BufferUtils}. */
    public static drmUsbBusInfo create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drmUsbBusInfo(memAddress(container), container);
    }

    /** Returns a new {@code drmUsbBusInfo} instance for the specified memory address. */
    public static drmUsbBusInfo create(long address) {
        return new drmUsbBusInfo(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drmUsbBusInfo createSafe(long address) {
        return address == NULL ? null : new drmUsbBusInfo(address, null);
    }

    /**
     * Returns a new {@link drmUsbBusInfo.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmUsbBusInfo.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drmUsbBusInfo.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmUsbBusInfo.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmUsbBusInfo.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drmUsbBusInfo.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drmUsbBusInfo.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drmUsbBusInfo.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drmUsbBusInfo.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drmUsbBusInfo} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drmUsbBusInfo malloc(MemoryStack stack) {
        return new drmUsbBusInfo(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drmUsbBusInfo} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drmUsbBusInfo calloc(MemoryStack stack) {
        return new drmUsbBusInfo(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drmUsbBusInfo.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmUsbBusInfo.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmUsbBusInfo.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmUsbBusInfo.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #bus}. */
    public static byte nbus(long struct) { return memGetByte(struct + drmUsbBusInfo.BUS); }
    /** Unsafe version of {@link #dev}. */
    public static byte ndev(long struct) { return memGetByte(struct + drmUsbBusInfo.DEV); }

    /** Unsafe version of {@link #bus(byte) bus}. */
    public static void nbus(long struct, byte value) { memPutByte(struct + drmUsbBusInfo.BUS, value); }
    /** Unsafe version of {@link #dev(byte) dev}. */
    public static void ndev(long struct, byte value) { memPutByte(struct + drmUsbBusInfo.DEV, value); }

    // -----------------------------------

    /** An array of {@link drmUsbBusInfo} structs. */
    public static class Buffer extends StructBuffer<drmUsbBusInfo, Buffer> implements NativeResource {

        private static final drmUsbBusInfo ELEMENT_FACTORY = drmUsbBusInfo.create(-1L);

        /**
         * Creates a new {@code drmUsbBusInfo.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drmUsbBusInfo#SIZEOF}, and its mark will be undefined.</p>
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
        protected drmUsbBusInfo getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code bus} field. */
        @NativeType("uint8_t")
        public byte bus() { return drmUsbBusInfo.nbus(address()); }
        /** @return the value of the {@code dev} field. */
        @NativeType("uint8_t")
        public byte dev() { return drmUsbBusInfo.ndev(address()); }

        /** Sets the specified value to the {@code bus} field. */
        public drmUsbBusInfo.Buffer bus(@NativeType("uint8_t") byte value) { drmUsbBusInfo.nbus(address(), value); return this; }
        /** Sets the specified value to the {@code dev} field. */
        public drmUsbBusInfo.Buffer dev(@NativeType("uint8_t") byte value) { drmUsbBusInfo.ndev(address(), value); return this; }

    }

}