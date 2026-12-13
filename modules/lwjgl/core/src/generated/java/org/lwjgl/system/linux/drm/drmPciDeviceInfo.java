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
 * struct drmPciDeviceInfo {
 *     uint16_t vendor_id;
 *     uint16_t device_id;
 *     uint16_t subvendor_id;
 *     uint16_t subdevice_id;
 *     uint8_t revision_id;
 * }}</pre>
 */
public class drmPciDeviceInfo extends Struct<drmPciDeviceInfo> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        VENDOR_ID,
        DEVICE_ID,
        SUBVENDOR_ID,
        SUBDEVICE_ID,
        REVISION_ID;

    static {
        Layout layout = __struct(
            __member(2),
            __member(2),
            __member(2),
            __member(2),
            __member(1)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        VENDOR_ID = layout.offsetof(0);
        DEVICE_ID = layout.offsetof(1);
        SUBVENDOR_ID = layout.offsetof(2);
        SUBDEVICE_ID = layout.offsetof(3);
        REVISION_ID = layout.offsetof(4);
    }

    protected drmPciDeviceInfo(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drmPciDeviceInfo create(long address, @Nullable ByteBuffer container) {
        return new drmPciDeviceInfo(address, container);
    }

    /**
     * Creates a {@code drmPciDeviceInfo} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drmPciDeviceInfo(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code vendor_id} field. */
    @NativeType("uint16_t")
    public short vendor_id() { return nvendor_id(address()); }
    /** @return the value of the {@code device_id} field. */
    @NativeType("uint16_t")
    public short device_id() { return ndevice_id(address()); }
    /** @return the value of the {@code subvendor_id} field. */
    @NativeType("uint16_t")
    public short subvendor_id() { return nsubvendor_id(address()); }
    /** @return the value of the {@code subdevice_id} field. */
    @NativeType("uint16_t")
    public short subdevice_id() { return nsubdevice_id(address()); }
    /** @return the value of the {@code revision_id} field. */
    @NativeType("uint8_t")
    public byte revision_id() { return nrevision_id(address()); }

    /** Sets the specified value to the {@code vendor_id} field. */
    public drmPciDeviceInfo vendor_id(@NativeType("uint16_t") short value) { nvendor_id(address(), value); return this; }
    /** Sets the specified value to the {@code device_id} field. */
    public drmPciDeviceInfo device_id(@NativeType("uint16_t") short value) { ndevice_id(address(), value); return this; }
    /** Sets the specified value to the {@code subvendor_id} field. */
    public drmPciDeviceInfo subvendor_id(@NativeType("uint16_t") short value) { nsubvendor_id(address(), value); return this; }
    /** Sets the specified value to the {@code subdevice_id} field. */
    public drmPciDeviceInfo subdevice_id(@NativeType("uint16_t") short value) { nsubdevice_id(address(), value); return this; }
    /** Sets the specified value to the {@code revision_id} field. */
    public drmPciDeviceInfo revision_id(@NativeType("uint8_t") byte value) { nrevision_id(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drmPciDeviceInfo set(
        short vendor_id,
        short device_id,
        short subvendor_id,
        short subdevice_id,
        byte revision_id
    ) {
        vendor_id(vendor_id);
        device_id(device_id);
        subvendor_id(subvendor_id);
        subdevice_id(subdevice_id);
        revision_id(revision_id);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drmPciDeviceInfo set(drmPciDeviceInfo src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drmPciDeviceInfo} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drmPciDeviceInfo malloc() {
        return new drmPciDeviceInfo(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drmPciDeviceInfo} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drmPciDeviceInfo calloc() {
        return new drmPciDeviceInfo(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drmPciDeviceInfo} instance allocated with {@link BufferUtils}. */
    public static drmPciDeviceInfo create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drmPciDeviceInfo(memAddress(container), container);
    }

    /** Returns a new {@code drmPciDeviceInfo} instance for the specified memory address. */
    public static drmPciDeviceInfo create(long address) {
        return new drmPciDeviceInfo(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drmPciDeviceInfo createSafe(long address) {
        return address == NULL ? null : new drmPciDeviceInfo(address, null);
    }

    /**
     * Returns a new {@link drmPciDeviceInfo.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmPciDeviceInfo.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drmPciDeviceInfo.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmPciDeviceInfo.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmPciDeviceInfo.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drmPciDeviceInfo.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drmPciDeviceInfo.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drmPciDeviceInfo.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drmPciDeviceInfo.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drmPciDeviceInfo} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drmPciDeviceInfo malloc(MemoryStack stack) {
        return new drmPciDeviceInfo(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drmPciDeviceInfo} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drmPciDeviceInfo calloc(MemoryStack stack) {
        return new drmPciDeviceInfo(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drmPciDeviceInfo.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmPciDeviceInfo.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmPciDeviceInfo.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmPciDeviceInfo.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #vendor_id}. */
    public static short nvendor_id(long struct) { return memGetShort(struct + drmPciDeviceInfo.VENDOR_ID); }
    /** Unsafe version of {@link #device_id}. */
    public static short ndevice_id(long struct) { return memGetShort(struct + drmPciDeviceInfo.DEVICE_ID); }
    /** Unsafe version of {@link #subvendor_id}. */
    public static short nsubvendor_id(long struct) { return memGetShort(struct + drmPciDeviceInfo.SUBVENDOR_ID); }
    /** Unsafe version of {@link #subdevice_id}. */
    public static short nsubdevice_id(long struct) { return memGetShort(struct + drmPciDeviceInfo.SUBDEVICE_ID); }
    /** Unsafe version of {@link #revision_id}. */
    public static byte nrevision_id(long struct) { return memGetByte(struct + drmPciDeviceInfo.REVISION_ID); }

    /** Unsafe version of {@link #vendor_id(short) vendor_id}. */
    public static void nvendor_id(long struct, short value) { memPutShort(struct + drmPciDeviceInfo.VENDOR_ID, value); }
    /** Unsafe version of {@link #device_id(short) device_id}. */
    public static void ndevice_id(long struct, short value) { memPutShort(struct + drmPciDeviceInfo.DEVICE_ID, value); }
    /** Unsafe version of {@link #subvendor_id(short) subvendor_id}. */
    public static void nsubvendor_id(long struct, short value) { memPutShort(struct + drmPciDeviceInfo.SUBVENDOR_ID, value); }
    /** Unsafe version of {@link #subdevice_id(short) subdevice_id}. */
    public static void nsubdevice_id(long struct, short value) { memPutShort(struct + drmPciDeviceInfo.SUBDEVICE_ID, value); }
    /** Unsafe version of {@link #revision_id(byte) revision_id}. */
    public static void nrevision_id(long struct, byte value) { memPutByte(struct + drmPciDeviceInfo.REVISION_ID, value); }

    // -----------------------------------

    /** An array of {@link drmPciDeviceInfo} structs. */
    public static class Buffer extends StructBuffer<drmPciDeviceInfo, Buffer> implements NativeResource {

        private static final drmPciDeviceInfo ELEMENT_FACTORY = drmPciDeviceInfo.create(-1L);

        /**
         * Creates a new {@code drmPciDeviceInfo.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drmPciDeviceInfo#SIZEOF}, and its mark will be undefined.</p>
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
        protected drmPciDeviceInfo getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code vendor_id} field. */
        @NativeType("uint16_t")
        public short vendor_id() { return drmPciDeviceInfo.nvendor_id(address()); }
        /** @return the value of the {@code device_id} field. */
        @NativeType("uint16_t")
        public short device_id() { return drmPciDeviceInfo.ndevice_id(address()); }
        /** @return the value of the {@code subvendor_id} field. */
        @NativeType("uint16_t")
        public short subvendor_id() { return drmPciDeviceInfo.nsubvendor_id(address()); }
        /** @return the value of the {@code subdevice_id} field. */
        @NativeType("uint16_t")
        public short subdevice_id() { return drmPciDeviceInfo.nsubdevice_id(address()); }
        /** @return the value of the {@code revision_id} field. */
        @NativeType("uint8_t")
        public byte revision_id() { return drmPciDeviceInfo.nrevision_id(address()); }

        /** Sets the specified value to the {@code vendor_id} field. */
        public drmPciDeviceInfo.Buffer vendor_id(@NativeType("uint16_t") short value) { drmPciDeviceInfo.nvendor_id(address(), value); return this; }
        /** Sets the specified value to the {@code device_id} field. */
        public drmPciDeviceInfo.Buffer device_id(@NativeType("uint16_t") short value) { drmPciDeviceInfo.ndevice_id(address(), value); return this; }
        /** Sets the specified value to the {@code subvendor_id} field. */
        public drmPciDeviceInfo.Buffer subvendor_id(@NativeType("uint16_t") short value) { drmPciDeviceInfo.nsubvendor_id(address(), value); return this; }
        /** Sets the specified value to the {@code subdevice_id} field. */
        public drmPciDeviceInfo.Buffer subdevice_id(@NativeType("uint16_t") short value) { drmPciDeviceInfo.nsubdevice_id(address(), value); return this; }
        /** Sets the specified value to the {@code revision_id} field. */
        public drmPciDeviceInfo.Buffer revision_id(@NativeType("uint8_t") byte value) { drmPciDeviceInfo.nrevision_id(address(), value); return this; }

    }

}