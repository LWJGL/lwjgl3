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
 * struct VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX {
 *     VkStructureType sType;
 *     void * pNext;
 *     VkBool32 multiLevelAccelerationStructure;
 * }}</pre>
 */
public class VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX extends Struct<VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        STYPE,
        PNEXT,
        MULTILEVELACCELERATIONSTRUCTURE;

    static {
        var layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        STYPE = layout.offsetof(0);
        PNEXT = layout.offsetof(1);
        MULTILEVELACCELERATIONSTRUCTURE = layout.offsetof(2);
    }

    protected VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX create(long address, @Nullable ByteBuffer container) {
        return new VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX(address, container);
    }

    /**
     * Creates a {@code VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code sType} field. */
    public @NativeType("VkStructureType") int sType() { return nsType(address()); }
    /** @return the value of the {@code pNext} field. */
    public @NativeType("void *") long pNext() { return npNext(address()); }
    /** @return the value of the {@code multiLevelAccelerationStructure} field. */
    public @NativeType("VkBool32") boolean multiLevelAccelerationStructure() { return nmultiLevelAccelerationStructure(address()) != 0; }

    /** Sets the specified value to the {@code sType} field. */
    public VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX sType(@NativeType("VkStructureType") int value) { nsType(address(), value); return this; }
    /** Sets the {@link AMDXMultiLevelAccelerationStructure#VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_MULTI_LEVEL_ACCELERATION_STRUCTURE_FEATURES_AMDX STRUCTURE_TYPE_PHYSICAL_DEVICE_MULTI_LEVEL_ACCELERATION_STRUCTURE_FEATURES_AMDX} value to the {@code sType} field. */
    public VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX sType$Default() { return sType(AMDXMultiLevelAccelerationStructure.VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_MULTI_LEVEL_ACCELERATION_STRUCTURE_FEATURES_AMDX); }
    /** Sets the specified value to the {@code pNext} field. */
    public VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX pNext(@NativeType("void *") long value) { npNext(address(), value); return this; }
    /** Sets the specified value to the {@code multiLevelAccelerationStructure} field. */
    public VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX multiLevelAccelerationStructure(@NativeType("VkBool32") boolean value) { nmultiLevelAccelerationStructure(address(), value ? 1 : 0); return this; }

    /** Initializes this struct with the specified values. */
    public VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX set(
        int sType,
        long pNext,
        boolean multiLevelAccelerationStructure
    ) {
        sType(sType);
        pNext(pNext);
        multiLevelAccelerationStructure(multiLevelAccelerationStructure);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX set(VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX malloc() {
        return new VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX calloc() {
        return new VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX} instance allocated with {@link BufferUtils}. */
    public static VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX(memAddress(container), container);
    }

    /** Returns a new {@code VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX} instance for the specified memory address. */
    public static VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX create(long address) {
        return new VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX createSafe(long address) {
        return address == NULL ? null : new VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX(address, null);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX malloc(MemoryStack stack) {
        return new VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX calloc(MemoryStack stack) {
        return new VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #sType() sType}. */
    public static int nsType(long struct) { return memGetInt(struct + VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX.STYPE); }
    /** Unsafe version of {@link #pNext() pNext}. */
    public static long npNext(long struct) { return memGetAddress(struct + VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX.PNEXT); }
    /** Unsafe version of {@link #multiLevelAccelerationStructure() multiLevelAccelerationStructure}. */
    public static int nmultiLevelAccelerationStructure(long struct) { return memGetInt(struct + VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX.MULTILEVELACCELERATIONSTRUCTURE); }

    /** Unsafe version of {@link #sType(int) sType}. */
    public static void nsType(long struct, int value) { memPutInt(struct + VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX.STYPE, value); }
    /** Unsafe version of {@link #pNext(long) pNext}. */
    public static void npNext(long struct, long value) { memPutAddress(struct + VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX.PNEXT, value); }
    /** Unsafe version of {@link #multiLevelAccelerationStructure(boolean) multiLevelAccelerationStructure}. */
    public static void nmultiLevelAccelerationStructure(long struct, int value) { memPutInt(struct + VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX.MULTILEVELACCELERATIONSTRUCTURE, value); }

    // -----------------------------------

    /** An array of {@link VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX} structs. */
    public static class Buffer extends StructBuffer<VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX, Buffer> implements NativeResource {

        private static final VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX ELEMENT_FACTORY = VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX.create(-1L);

        /**
         * Creates a new {@code VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX#SIZEOF}, and its mark will be undefined.</p>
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
        protected VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code sType} field. */
        public @NativeType("VkStructureType") int sType() { return VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX.nsType(address()); }
        /** @return the value of the {@code pNext} field. */
        public @NativeType("void *") long pNext() { return VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX.npNext(address()); }
        /** @return the value of the {@code multiLevelAccelerationStructure} field. */
        public @NativeType("VkBool32") boolean multiLevelAccelerationStructure() { return VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX.nmultiLevelAccelerationStructure(address()) != 0; }

        /** Sets the specified value to the {@code sType} field. */
        public VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX.Buffer sType(@NativeType("VkStructureType") int value) { VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX.nsType(address(), value); return this; }
        /** Sets the {@link AMDXMultiLevelAccelerationStructure#VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_MULTI_LEVEL_ACCELERATION_STRUCTURE_FEATURES_AMDX STRUCTURE_TYPE_PHYSICAL_DEVICE_MULTI_LEVEL_ACCELERATION_STRUCTURE_FEATURES_AMDX} value to the {@code sType} field. */
        public VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX.Buffer sType$Default() { return sType(AMDXMultiLevelAccelerationStructure.VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_MULTI_LEVEL_ACCELERATION_STRUCTURE_FEATURES_AMDX); }
        /** Sets the specified value to the {@code pNext} field. */
        public VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX.Buffer pNext(@NativeType("void *") long value) { VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX.npNext(address(), value); return this; }
        /** Sets the specified value to the {@code multiLevelAccelerationStructure} field. */
        public VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX.Buffer multiLevelAccelerationStructure(@NativeType("VkBool32") boolean value) { VkPhysicalDeviceMultiLevelAccelerationStructureFeaturesAMDX.nmultiLevelAccelerationStructure(address(), value ? 1 : 0); return this; }

    }

}