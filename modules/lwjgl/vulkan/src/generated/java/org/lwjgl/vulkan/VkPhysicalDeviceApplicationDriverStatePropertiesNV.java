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

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.vulkan.VK10.*;

/**
 * <pre>{@code
 * struct VkPhysicalDeviceApplicationDriverStatePropertiesNV {
 *     VkStructureType sType;
 *     void * pNext;
 *     uint8_t driverStateCompatUUID[VK_UUID_SIZE];
 * }}</pre>
 */
public class VkPhysicalDeviceApplicationDriverStatePropertiesNV extends Struct<VkPhysicalDeviceApplicationDriverStatePropertiesNV> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        STYPE,
        PNEXT,
        DRIVERSTATECOMPATUUID;

    static {
        var layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __array(1, VK_UUID_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        STYPE = layout.offsetof(0);
        PNEXT = layout.offsetof(1);
        DRIVERSTATECOMPATUUID = layout.offsetof(2);
    }

    protected VkPhysicalDeviceApplicationDriverStatePropertiesNV(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected VkPhysicalDeviceApplicationDriverStatePropertiesNV create(long address, @Nullable ByteBuffer container) {
        return new VkPhysicalDeviceApplicationDriverStatePropertiesNV(address, container);
    }

    /**
     * Creates a {@code VkPhysicalDeviceApplicationDriverStatePropertiesNV} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public VkPhysicalDeviceApplicationDriverStatePropertiesNV(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code sType} field. */
    public @NativeType("VkStructureType") int sType() { return nsType(address()); }
    /** @return the value of the {@code pNext} field. */
    public @NativeType("void *") long pNext() { return npNext(address()); }
    /** @return a {@link ByteBuffer} view of the {@code driverStateCompatUUID} field. */
    public @NativeType("uint8_t[VK_UUID_SIZE]") ByteBuffer driverStateCompatUUID() { return ndriverStateCompatUUID(address()); }
    /** @return the value at the specified index of the {@code driverStateCompatUUID} field. */
    public @NativeType("uint8_t") byte driverStateCompatUUID(int index) { return ndriverStateCompatUUID(address(), index); }

    /** Sets the specified value to the {@code sType} field. */
    public VkPhysicalDeviceApplicationDriverStatePropertiesNV sType(@NativeType("VkStructureType") int value) { nsType(address(), value); return this; }
    /** Sets the {@link NVApplicationDriverState#VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_APPLICATION_DRIVER_STATE_PROPERTIES_NV STRUCTURE_TYPE_PHYSICAL_DEVICE_APPLICATION_DRIVER_STATE_PROPERTIES_NV} value to the {@code sType} field. */
    public VkPhysicalDeviceApplicationDriverStatePropertiesNV sType$Default() { return sType(NVApplicationDriverState.VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_APPLICATION_DRIVER_STATE_PROPERTIES_NV); }
    /** Sets the specified value to the {@code pNext} field. */
    public VkPhysicalDeviceApplicationDriverStatePropertiesNV pNext(@NativeType("void *") long value) { npNext(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public VkPhysicalDeviceApplicationDriverStatePropertiesNV set(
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
    public VkPhysicalDeviceApplicationDriverStatePropertiesNV set(VkPhysicalDeviceApplicationDriverStatePropertiesNV src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code VkPhysicalDeviceApplicationDriverStatePropertiesNV} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static VkPhysicalDeviceApplicationDriverStatePropertiesNV malloc() {
        return new VkPhysicalDeviceApplicationDriverStatePropertiesNV(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code VkPhysicalDeviceApplicationDriverStatePropertiesNV} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static VkPhysicalDeviceApplicationDriverStatePropertiesNV calloc() {
        return new VkPhysicalDeviceApplicationDriverStatePropertiesNV(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code VkPhysicalDeviceApplicationDriverStatePropertiesNV} instance allocated with {@link BufferUtils}. */
    public static VkPhysicalDeviceApplicationDriverStatePropertiesNV create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new VkPhysicalDeviceApplicationDriverStatePropertiesNV(memAddress(container), container);
    }

    /** Returns a new {@code VkPhysicalDeviceApplicationDriverStatePropertiesNV} instance for the specified memory address. */
    public static VkPhysicalDeviceApplicationDriverStatePropertiesNV create(long address) {
        return new VkPhysicalDeviceApplicationDriverStatePropertiesNV(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable VkPhysicalDeviceApplicationDriverStatePropertiesNV createSafe(long address) {
        return address == NULL ? null : new VkPhysicalDeviceApplicationDriverStatePropertiesNV(address, null);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceApplicationDriverStatePropertiesNV.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceApplicationDriverStatePropertiesNV.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceApplicationDriverStatePropertiesNV.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceApplicationDriverStatePropertiesNV.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceApplicationDriverStatePropertiesNV.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceApplicationDriverStatePropertiesNV.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link VkPhysicalDeviceApplicationDriverStatePropertiesNV.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceApplicationDriverStatePropertiesNV.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static VkPhysicalDeviceApplicationDriverStatePropertiesNV.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code VkPhysicalDeviceApplicationDriverStatePropertiesNV} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static VkPhysicalDeviceApplicationDriverStatePropertiesNV malloc(MemoryStack stack) {
        return new VkPhysicalDeviceApplicationDriverStatePropertiesNV(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code VkPhysicalDeviceApplicationDriverStatePropertiesNV} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static VkPhysicalDeviceApplicationDriverStatePropertiesNV calloc(MemoryStack stack) {
        return new VkPhysicalDeviceApplicationDriverStatePropertiesNV(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceApplicationDriverStatePropertiesNV.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceApplicationDriverStatePropertiesNV.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceApplicationDriverStatePropertiesNV.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceApplicationDriverStatePropertiesNV.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #sType() sType}. */
    public static int nsType(long struct) { return memGetInt(struct + VkPhysicalDeviceApplicationDriverStatePropertiesNV.STYPE); }
    /** Unsafe version of {@link #pNext() pNext}. */
    public static long npNext(long struct) { return memGetAddress(struct + VkPhysicalDeviceApplicationDriverStatePropertiesNV.PNEXT); }
    /** Unsafe version of {@link #driverStateCompatUUID() driverStateCompatUUID}. */
    public static ByteBuffer ndriverStateCompatUUID(long struct) { return memByteBuffer(struct + VkPhysicalDeviceApplicationDriverStatePropertiesNV.DRIVERSTATECOMPATUUID, VK_UUID_SIZE); }
    /** Unsafe version of {@link #driverStateCompatUUID(int) driverStateCompatUUID}. */
    public static byte ndriverStateCompatUUID(long struct, int index) { return memGetByte(struct + VkPhysicalDeviceApplicationDriverStatePropertiesNV.DRIVERSTATECOMPATUUID + check(index, VK_UUID_SIZE) * 1); }

    /** Unsafe version of {@link #sType(int) sType}. */
    public static void nsType(long struct, int value) { memPutInt(struct + VkPhysicalDeviceApplicationDriverStatePropertiesNV.STYPE, value); }
    /** Unsafe version of {@link #pNext(long) pNext}. */
    public static void npNext(long struct, long value) { memPutAddress(struct + VkPhysicalDeviceApplicationDriverStatePropertiesNV.PNEXT, value); }

    // -----------------------------------

    /** An array of {@link VkPhysicalDeviceApplicationDriverStatePropertiesNV} structs. */
    public static class Buffer extends StructBuffer<VkPhysicalDeviceApplicationDriverStatePropertiesNV, Buffer> implements NativeResource {

        private static final VkPhysicalDeviceApplicationDriverStatePropertiesNV ELEMENT_FACTORY = VkPhysicalDeviceApplicationDriverStatePropertiesNV.create(-1L);

        /**
         * Creates a new {@code VkPhysicalDeviceApplicationDriverStatePropertiesNV.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link VkPhysicalDeviceApplicationDriverStatePropertiesNV#SIZEOF}, and its mark will be undefined.</p>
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
        protected VkPhysicalDeviceApplicationDriverStatePropertiesNV getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code sType} field. */
        public @NativeType("VkStructureType") int sType() { return VkPhysicalDeviceApplicationDriverStatePropertiesNV.nsType(address()); }
        /** @return the value of the {@code pNext} field. */
        public @NativeType("void *") long pNext() { return VkPhysicalDeviceApplicationDriverStatePropertiesNV.npNext(address()); }
        /** @return a {@link ByteBuffer} view of the {@code driverStateCompatUUID} field. */
        public @NativeType("uint8_t[VK_UUID_SIZE]") ByteBuffer driverStateCompatUUID() { return VkPhysicalDeviceApplicationDriverStatePropertiesNV.ndriverStateCompatUUID(address()); }
        /** @return the value at the specified index of the {@code driverStateCompatUUID} field. */
        public @NativeType("uint8_t") byte driverStateCompatUUID(int index) { return VkPhysicalDeviceApplicationDriverStatePropertiesNV.ndriverStateCompatUUID(address(), index); }

        /** Sets the specified value to the {@code sType} field. */
        public VkPhysicalDeviceApplicationDriverStatePropertiesNV.Buffer sType(@NativeType("VkStructureType") int value) { VkPhysicalDeviceApplicationDriverStatePropertiesNV.nsType(address(), value); return this; }
        /** Sets the {@link NVApplicationDriverState#VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_APPLICATION_DRIVER_STATE_PROPERTIES_NV STRUCTURE_TYPE_PHYSICAL_DEVICE_APPLICATION_DRIVER_STATE_PROPERTIES_NV} value to the {@code sType} field. */
        public VkPhysicalDeviceApplicationDriverStatePropertiesNV.Buffer sType$Default() { return sType(NVApplicationDriverState.VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_APPLICATION_DRIVER_STATE_PROPERTIES_NV); }
        /** Sets the specified value to the {@code pNext} field. */
        public VkPhysicalDeviceApplicationDriverStatePropertiesNV.Buffer pNext(@NativeType("void *") long value) { VkPhysicalDeviceApplicationDriverStatePropertiesNV.npNext(address(), value); return this; }

    }

}