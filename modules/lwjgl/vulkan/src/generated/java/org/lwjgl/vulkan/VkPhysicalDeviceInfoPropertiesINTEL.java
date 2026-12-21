/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.vulkan;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;

import static org.lwjgl.system.MemoryUtil.*;

/**
 * <pre>{@code
 * struct VkPhysicalDeviceInfoPropertiesINTEL {
 *     VkStructureType sType;
 *     void * pNext;
 *     uint32_t deviceIpVersionArch;
 *     uint32_t deviceIpVersionRelease;
 *     uint32_t deviceIpVersionRevision;
 * }}</pre>
 */
public class VkPhysicalDeviceInfoPropertiesINTEL extends Struct<VkPhysicalDeviceInfoPropertiesINTEL> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        STYPE,
        PNEXT,
        DEVICEIPVERSIONARCH,
        DEVICEIPVERSIONRELEASE,
        DEVICEIPVERSIONREVISION;

    static {
        var layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(4),
            __member(4),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        STYPE = layout.offsetof(0);
        PNEXT = layout.offsetof(1);
        DEVICEIPVERSIONARCH = layout.offsetof(2);
        DEVICEIPVERSIONRELEASE = layout.offsetof(3);
        DEVICEIPVERSIONREVISION = layout.offsetof(4);
    }

    protected VkPhysicalDeviceInfoPropertiesINTEL(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected VkPhysicalDeviceInfoPropertiesINTEL create(long address, @Nullable ByteBuffer container) {
        return new VkPhysicalDeviceInfoPropertiesINTEL(address, container);
    }

    /**
     * Creates a {@code VkPhysicalDeviceInfoPropertiesINTEL} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public VkPhysicalDeviceInfoPropertiesINTEL(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code sType} field. */
    public @NativeType("VkStructureType") int sType() { return nsType(address()); }
    /** @return the value of the {@code pNext} field. */
    public @NativeType("void *") long pNext() { return npNext(address()); }
    /** @return the value of the {@code deviceIpVersionArch} field. */
    public @NativeType("uint32_t") int deviceIpVersionArch() { return ndeviceIpVersionArch(address()); }
    /** @return the value of the {@code deviceIpVersionRelease} field. */
    public @NativeType("uint32_t") int deviceIpVersionRelease() { return ndeviceIpVersionRelease(address()); }
    /** @return the value of the {@code deviceIpVersionRevision} field. */
    public @NativeType("uint32_t") int deviceIpVersionRevision() { return ndeviceIpVersionRevision(address()); }

    /** Sets the specified value to the {@code sType} field. */
    public VkPhysicalDeviceInfoPropertiesINTEL sType(@NativeType("VkStructureType") int value) { nsType(address(), value); return this; }
    /** Sets the {@link INTELDeviceInfo#VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_INFO_PROPERTIES_INTEL STRUCTURE_TYPE_PHYSICAL_DEVICE_INFO_PROPERTIES_INTEL} value to the {@code sType} field. */
    public VkPhysicalDeviceInfoPropertiesINTEL sType$Default() { return sType(INTELDeviceInfo.VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_INFO_PROPERTIES_INTEL); }
    /** Sets the specified value to the {@code pNext} field. */
    public VkPhysicalDeviceInfoPropertiesINTEL pNext(@NativeType("void *") long value) { npNext(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public VkPhysicalDeviceInfoPropertiesINTEL set(
        int sType,
        long pNext
    ) {
        sType(sType);
        pNext(pNext);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public VkPhysicalDeviceInfoPropertiesINTEL set(VkPhysicalDeviceInfoPropertiesINTEL src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code VkPhysicalDeviceInfoPropertiesINTEL} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static VkPhysicalDeviceInfoPropertiesINTEL malloc() {
        return new VkPhysicalDeviceInfoPropertiesINTEL(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code VkPhysicalDeviceInfoPropertiesINTEL} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static VkPhysicalDeviceInfoPropertiesINTEL calloc() {
        return new VkPhysicalDeviceInfoPropertiesINTEL(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code VkPhysicalDeviceInfoPropertiesINTEL} instance allocated with {@link BufferUtils}. */
    public static VkPhysicalDeviceInfoPropertiesINTEL create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new VkPhysicalDeviceInfoPropertiesINTEL(memAddress(container), container);
    }

    /** Returns a new {@code VkPhysicalDeviceInfoPropertiesINTEL} instance for the specified memory address. */
    public static VkPhysicalDeviceInfoPropertiesINTEL create(long address) {
        return new VkPhysicalDeviceInfoPropertiesINTEL(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable VkPhysicalDeviceInfoPropertiesINTEL createSafe(long address) {
        return address == NULL ? null : new VkPhysicalDeviceInfoPropertiesINTEL(address, null);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceInfoPropertiesINTEL.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceInfoPropertiesINTEL.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceInfoPropertiesINTEL.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceInfoPropertiesINTEL.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceInfoPropertiesINTEL.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceInfoPropertiesINTEL.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link VkPhysicalDeviceInfoPropertiesINTEL.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceInfoPropertiesINTEL.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static VkPhysicalDeviceInfoPropertiesINTEL.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code VkPhysicalDeviceInfoPropertiesINTEL} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static VkPhysicalDeviceInfoPropertiesINTEL malloc(MemoryStack stack) {
        return new VkPhysicalDeviceInfoPropertiesINTEL(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code VkPhysicalDeviceInfoPropertiesINTEL} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static VkPhysicalDeviceInfoPropertiesINTEL calloc(MemoryStack stack) {
        return new VkPhysicalDeviceInfoPropertiesINTEL(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceInfoPropertiesINTEL.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceInfoPropertiesINTEL.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceInfoPropertiesINTEL.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceInfoPropertiesINTEL.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #sType() sType}. */
    public static int nsType(long struct) { return memGetInt(struct + VkPhysicalDeviceInfoPropertiesINTEL.STYPE); }
    /** Unsafe version of {@link #pNext() pNext}. */
    public static long npNext(long struct) { return memGetAddress(struct + VkPhysicalDeviceInfoPropertiesINTEL.PNEXT); }
    /** Unsafe version of {@link #deviceIpVersionArch() deviceIpVersionArch}. */
    public static int ndeviceIpVersionArch(long struct) { return memGetInt(struct + VkPhysicalDeviceInfoPropertiesINTEL.DEVICEIPVERSIONARCH); }
    /** Unsafe version of {@link #deviceIpVersionRelease() deviceIpVersionRelease}. */
    public static int ndeviceIpVersionRelease(long struct) { return memGetInt(struct + VkPhysicalDeviceInfoPropertiesINTEL.DEVICEIPVERSIONRELEASE); }
    /** Unsafe version of {@link #deviceIpVersionRevision() deviceIpVersionRevision}. */
    public static int ndeviceIpVersionRevision(long struct) { return memGetInt(struct + VkPhysicalDeviceInfoPropertiesINTEL.DEVICEIPVERSIONREVISION); }

    /** Unsafe version of {@link #sType(int) sType}. */
    public static void nsType(long struct, int value) { memPutInt(struct + VkPhysicalDeviceInfoPropertiesINTEL.STYPE, value); }
    /** Unsafe version of {@link #pNext(long) pNext}. */
    public static void npNext(long struct, long value) { memPutAddress(struct + VkPhysicalDeviceInfoPropertiesINTEL.PNEXT, value); }

    // -----------------------------------

    /** An array of {@link VkPhysicalDeviceInfoPropertiesINTEL} structs. */
    public static class Buffer extends StructBuffer<VkPhysicalDeviceInfoPropertiesINTEL, Buffer> implements NativeResource {

        private static final VkPhysicalDeviceInfoPropertiesINTEL ELEMENT_FACTORY = VkPhysicalDeviceInfoPropertiesINTEL.create(-1L);

        /**
         * Creates a new {@code VkPhysicalDeviceInfoPropertiesINTEL.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link VkPhysicalDeviceInfoPropertiesINTEL#SIZEOF}, and its mark will be undefined.</p>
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
        protected VkPhysicalDeviceInfoPropertiesINTEL getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code sType} field. */
        public @NativeType("VkStructureType") int sType() { return VkPhysicalDeviceInfoPropertiesINTEL.nsType(address()); }
        /** @return the value of the {@code pNext} field. */
        public @NativeType("void *") long pNext() { return VkPhysicalDeviceInfoPropertiesINTEL.npNext(address()); }
        /** @return the value of the {@code deviceIpVersionArch} field. */
        public @NativeType("uint32_t") int deviceIpVersionArch() { return VkPhysicalDeviceInfoPropertiesINTEL.ndeviceIpVersionArch(address()); }
        /** @return the value of the {@code deviceIpVersionRelease} field. */
        public @NativeType("uint32_t") int deviceIpVersionRelease() { return VkPhysicalDeviceInfoPropertiesINTEL.ndeviceIpVersionRelease(address()); }
        /** @return the value of the {@code deviceIpVersionRevision} field. */
        public @NativeType("uint32_t") int deviceIpVersionRevision() { return VkPhysicalDeviceInfoPropertiesINTEL.ndeviceIpVersionRevision(address()); }

        /** Sets the specified value to the {@code sType} field. */
        public VkPhysicalDeviceInfoPropertiesINTEL.Buffer sType(@NativeType("VkStructureType") int value) { VkPhysicalDeviceInfoPropertiesINTEL.nsType(address(), value); return this; }
        /** Sets the {@link INTELDeviceInfo#VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_INFO_PROPERTIES_INTEL STRUCTURE_TYPE_PHYSICAL_DEVICE_INFO_PROPERTIES_INTEL} value to the {@code sType} field. */
        public VkPhysicalDeviceInfoPropertiesINTEL.Buffer sType$Default() { return sType(INTELDeviceInfo.VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_INFO_PROPERTIES_INTEL); }
        /** Sets the specified value to the {@code pNext} field. */
        public VkPhysicalDeviceInfoPropertiesINTEL.Buffer pNext(@NativeType("void *") long value) { VkPhysicalDeviceInfoPropertiesINTEL.npNext(address(), value); return this; }

    }

}