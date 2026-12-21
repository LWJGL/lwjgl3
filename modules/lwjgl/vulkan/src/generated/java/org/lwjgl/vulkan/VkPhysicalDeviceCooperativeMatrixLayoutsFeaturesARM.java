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
 * struct VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM {
 *     VkStructureType sType;
 *     void * pNext;
 *     VkBool32 cooperativeMatrixArmLayouts;
 * }}</pre>
 */
public class VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM extends Struct<VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        STYPE,
        PNEXT,
        COOPERATIVEMATRIXARMLAYOUTS;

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
        COOPERATIVEMATRIXARMLAYOUTS = layout.offsetof(2);
    }

    protected VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM create(long address, @Nullable ByteBuffer container) {
        return new VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM(address, container);
    }

    /**
     * Creates a {@code VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code sType} field. */
    public @NativeType("VkStructureType") int sType() { return nsType(address()); }
    /** @return the value of the {@code pNext} field. */
    public @NativeType("void *") long pNext() { return npNext(address()); }
    /** @return the value of the {@code cooperativeMatrixArmLayouts} field. */
    public @NativeType("VkBool32") boolean cooperativeMatrixArmLayouts() { return ncooperativeMatrixArmLayouts(address()) != 0; }

    /** Sets the specified value to the {@code sType} field. */
    public VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM sType(@NativeType("VkStructureType") int value) { nsType(address(), value); return this; }
    /** Sets the {@link ARMCooperativeMatrixLayouts#VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_COOPERATIVE_MATRIX_LAYOUTS_FEATURES_ARM STRUCTURE_TYPE_PHYSICAL_DEVICE_COOPERATIVE_MATRIX_LAYOUTS_FEATURES_ARM} value to the {@code sType} field. */
    public VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM sType$Default() { return sType(ARMCooperativeMatrixLayouts.VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_COOPERATIVE_MATRIX_LAYOUTS_FEATURES_ARM); }
    /** Sets the specified value to the {@code pNext} field. */
    public VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM pNext(@NativeType("void *") long value) { npNext(address(), value); return this; }
    /** Sets the specified value to the {@code cooperativeMatrixArmLayouts} field. */
    public VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM cooperativeMatrixArmLayouts(@NativeType("VkBool32") boolean value) { ncooperativeMatrixArmLayouts(address(), value ? 1 : 0); return this; }

    /** Initializes this struct with the specified values. */
    public VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM set(
        int sType,
        long pNext,
        boolean cooperativeMatrixArmLayouts
    ) {
        sType(sType);
        pNext(pNext);
        cooperativeMatrixArmLayouts(cooperativeMatrixArmLayouts);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM set(VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM malloc() {
        return new VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM calloc() {
        return new VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM} instance allocated with {@link BufferUtils}. */
    public static VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM(memAddress(container), container);
    }

    /** Returns a new {@code VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM} instance for the specified memory address. */
    public static VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM create(long address) {
        return new VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM createSafe(long address) {
        return address == NULL ? null : new VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM(address, null);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM malloc(MemoryStack stack) {
        return new VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM calloc(MemoryStack stack) {
        return new VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #sType() sType}. */
    public static int nsType(long struct) { return memGetInt(struct + VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM.STYPE); }
    /** Unsafe version of {@link #pNext() pNext}. */
    public static long npNext(long struct) { return memGetAddress(struct + VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM.PNEXT); }
    /** Unsafe version of {@link #cooperativeMatrixArmLayouts() cooperativeMatrixArmLayouts}. */
    public static int ncooperativeMatrixArmLayouts(long struct) { return memGetInt(struct + VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM.COOPERATIVEMATRIXARMLAYOUTS); }

    /** Unsafe version of {@link #sType(int) sType}. */
    public static void nsType(long struct, int value) { memPutInt(struct + VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM.STYPE, value); }
    /** Unsafe version of {@link #pNext(long) pNext}. */
    public static void npNext(long struct, long value) { memPutAddress(struct + VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM.PNEXT, value); }
    /** Unsafe version of {@link #cooperativeMatrixArmLayouts(boolean) cooperativeMatrixArmLayouts}. */
    public static void ncooperativeMatrixArmLayouts(long struct, int value) { memPutInt(struct + VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM.COOPERATIVEMATRIXARMLAYOUTS, value); }

    // -----------------------------------

    /** An array of {@link VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM} structs. */
    public static class Buffer extends StructBuffer<VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM, Buffer> implements NativeResource {

        private static final VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM ELEMENT_FACTORY = VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM.create(-1L);

        /**
         * Creates a new {@code VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM#SIZEOF}, and its mark will be undefined.</p>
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
        protected VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code sType} field. */
        public @NativeType("VkStructureType") int sType() { return VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM.nsType(address()); }
        /** @return the value of the {@code pNext} field. */
        public @NativeType("void *") long pNext() { return VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM.npNext(address()); }
        /** @return the value of the {@code cooperativeMatrixArmLayouts} field. */
        public @NativeType("VkBool32") boolean cooperativeMatrixArmLayouts() { return VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM.ncooperativeMatrixArmLayouts(address()) != 0; }

        /** Sets the specified value to the {@code sType} field. */
        public VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM.Buffer sType(@NativeType("VkStructureType") int value) { VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM.nsType(address(), value); return this; }
        /** Sets the {@link ARMCooperativeMatrixLayouts#VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_COOPERATIVE_MATRIX_LAYOUTS_FEATURES_ARM STRUCTURE_TYPE_PHYSICAL_DEVICE_COOPERATIVE_MATRIX_LAYOUTS_FEATURES_ARM} value to the {@code sType} field. */
        public VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM.Buffer sType$Default() { return sType(ARMCooperativeMatrixLayouts.VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_COOPERATIVE_MATRIX_LAYOUTS_FEATURES_ARM); }
        /** Sets the specified value to the {@code pNext} field. */
        public VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM.Buffer pNext(@NativeType("void *") long value) { VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM.npNext(address(), value); return this; }
        /** Sets the specified value to the {@code cooperativeMatrixArmLayouts} field. */
        public VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM.Buffer cooperativeMatrixArmLayouts(@NativeType("VkBool32") boolean value) { VkPhysicalDeviceCooperativeMatrixLayoutsFeaturesARM.ncooperativeMatrixArmLayouts(address(), value ? 1 : 0); return this; }

    }

}