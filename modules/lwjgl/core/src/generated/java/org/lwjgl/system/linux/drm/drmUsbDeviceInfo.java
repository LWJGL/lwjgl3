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
 * struct drmUsbDeviceInfo {
 *     uint16_t vendor;
 *     uint16_t product;
 * }}</pre>
 */
public class drmUsbDeviceInfo extends Struct<drmUsbDeviceInfo> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        VENDOR,
        PRODUCT;

    static {
        Layout layout = __struct(
            __member(2),
            __member(2)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        VENDOR = layout.offsetof(0);
        PRODUCT = layout.offsetof(1);
    }

    protected drmUsbDeviceInfo(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drmUsbDeviceInfo create(long address, @Nullable ByteBuffer container) {
        return new drmUsbDeviceInfo(address, container);
    }

    /**
     * Creates a {@code drmUsbDeviceInfo} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drmUsbDeviceInfo(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code vendor} field. */
    @NativeType("uint16_t")
    public short vendor() { return nvendor(address()); }
    /** @return the value of the {@code product} field. */
    @NativeType("uint16_t")
    public short product() { return nproduct(address()); }

    /** Sets the specified value to the {@code vendor} field. */
    public drmUsbDeviceInfo vendor(@NativeType("uint16_t") short value) { nvendor(address(), value); return this; }
    /** Sets the specified value to the {@code product} field. */
    public drmUsbDeviceInfo product(@NativeType("uint16_t") short value) { nproduct(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drmUsbDeviceInfo set(
        short vendor,
        short product
    ) {
        vendor(vendor);
        product(product);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drmUsbDeviceInfo set(drmUsbDeviceInfo src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drmUsbDeviceInfo} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drmUsbDeviceInfo malloc() {
        return new drmUsbDeviceInfo(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drmUsbDeviceInfo} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drmUsbDeviceInfo calloc() {
        return new drmUsbDeviceInfo(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drmUsbDeviceInfo} instance allocated with {@link BufferUtils}. */
    public static drmUsbDeviceInfo create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drmUsbDeviceInfo(memAddress(container), container);
    }

    /** Returns a new {@code drmUsbDeviceInfo} instance for the specified memory address. */
    public static drmUsbDeviceInfo create(long address) {
        return new drmUsbDeviceInfo(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drmUsbDeviceInfo createSafe(long address) {
        return address == NULL ? null : new drmUsbDeviceInfo(address, null);
    }

    /**
     * Returns a new {@link drmUsbDeviceInfo.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmUsbDeviceInfo.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drmUsbDeviceInfo.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmUsbDeviceInfo.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmUsbDeviceInfo.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drmUsbDeviceInfo.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drmUsbDeviceInfo.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drmUsbDeviceInfo.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drmUsbDeviceInfo.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drmUsbDeviceInfo} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drmUsbDeviceInfo malloc(MemoryStack stack) {
        return new drmUsbDeviceInfo(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drmUsbDeviceInfo} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drmUsbDeviceInfo calloc(MemoryStack stack) {
        return new drmUsbDeviceInfo(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drmUsbDeviceInfo.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmUsbDeviceInfo.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmUsbDeviceInfo.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmUsbDeviceInfo.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #vendor}. */
    public static short nvendor(long struct) { return memGetShort(struct + drmUsbDeviceInfo.VENDOR); }
    /** Unsafe version of {@link #product}. */
    public static short nproduct(long struct) { return memGetShort(struct + drmUsbDeviceInfo.PRODUCT); }

    /** Unsafe version of {@link #vendor(short) vendor}. */
    public static void nvendor(long struct, short value) { memPutShort(struct + drmUsbDeviceInfo.VENDOR, value); }
    /** Unsafe version of {@link #product(short) product}. */
    public static void nproduct(long struct, short value) { memPutShort(struct + drmUsbDeviceInfo.PRODUCT, value); }

    // -----------------------------------

    /** An array of {@link drmUsbDeviceInfo} structs. */
    public static class Buffer extends StructBuffer<drmUsbDeviceInfo, Buffer> implements NativeResource {

        private static final drmUsbDeviceInfo ELEMENT_FACTORY = drmUsbDeviceInfo.create(-1L);

        /**
         * Creates a new {@code drmUsbDeviceInfo.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drmUsbDeviceInfo#SIZEOF}, and its mark will be undefined.</p>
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
        protected drmUsbDeviceInfo getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code vendor} field. */
        @NativeType("uint16_t")
        public short vendor() { return drmUsbDeviceInfo.nvendor(address()); }
        /** @return the value of the {@code product} field. */
        @NativeType("uint16_t")
        public short product() { return drmUsbDeviceInfo.nproduct(address()); }

        /** Sets the specified value to the {@code vendor} field. */
        public drmUsbDeviceInfo.Buffer vendor(@NativeType("uint16_t") short value) { drmUsbDeviceInfo.nvendor(address(), value); return this; }
        /** Sets the specified value to the {@code product} field. */
        public drmUsbDeviceInfo.Buffer product(@NativeType("uint16_t") short value) { drmUsbDeviceInfo.nproduct(address(), value); return this; }

    }

}