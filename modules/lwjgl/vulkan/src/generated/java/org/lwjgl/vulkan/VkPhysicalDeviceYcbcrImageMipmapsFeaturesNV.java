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
 * struct VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV {
 *     VkStructureType sType;
 *     void * pNext;
 *     VkBool32 ycbcrImageMipmaps;
 * }}</pre>
 */
public class VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV extends Struct<VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        STYPE,
        PNEXT,
        YCBCRIMAGEMIPMAPS;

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
        YCBCRIMAGEMIPMAPS = layout.offsetof(2);
    }

    protected VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV create(long address, @Nullable ByteBuffer container) {
        return new VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV(address, container);
    }

    /**
     * Creates a {@code VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code sType} field. */
    public @NativeType("VkStructureType") int sType() { return nsType(address()); }
    /** @return the value of the {@code pNext} field. */
    public @NativeType("void *") long pNext() { return npNext(address()); }
    /** @return the value of the {@code ycbcrImageMipmaps} field. */
    public @NativeType("VkBool32") boolean ycbcrImageMipmaps() { return nycbcrImageMipmaps(address()) != 0; }

    /** Sets the specified value to the {@code sType} field. */
    public VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV sType(@NativeType("VkStructureType") int value) { nsType(address(), value); return this; }
    /** Sets the {@link NVYcbcrImageMipmaps#VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_YCBCR_IMAGE_MIPMAPS_FEATURES_NV STRUCTURE_TYPE_PHYSICAL_DEVICE_YCBCR_IMAGE_MIPMAPS_FEATURES_NV} value to the {@code sType} field. */
    public VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV sType$Default() { return sType(NVYcbcrImageMipmaps.VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_YCBCR_IMAGE_MIPMAPS_FEATURES_NV); }
    /** Sets the specified value to the {@code pNext} field. */
    public VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV pNext(@NativeType("void *") long value) { npNext(address(), value); return this; }
    /** Sets the specified value to the {@code ycbcrImageMipmaps} field. */
    public VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV ycbcrImageMipmaps(@NativeType("VkBool32") boolean value) { nycbcrImageMipmaps(address(), value ? 1 : 0); return this; }

    /** Initializes this struct with the specified values. */
    public VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV set(
        int sType,
        long pNext,
        boolean ycbcrImageMipmaps
    ) {
        sType(sType);
        pNext(pNext);
        ycbcrImageMipmaps(ycbcrImageMipmaps);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV set(VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV malloc() {
        return new VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV calloc() {
        return new VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV} instance allocated with {@link BufferUtils}. */
    public static VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV(memAddress(container), container);
    }

    /** Returns a new {@code VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV} instance for the specified memory address. */
    public static VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV create(long address) {
        return new VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV createSafe(long address) {
        return address == NULL ? null : new VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV(address, null);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV malloc(MemoryStack stack) {
        return new VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV calloc(MemoryStack stack) {
        return new VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #sType() sType}. */
    public static int nsType(long struct) { return memGetInt(struct + VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV.STYPE); }
    /** Unsafe version of {@link #pNext() pNext}. */
    public static long npNext(long struct) { return memGetAddress(struct + VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV.PNEXT); }
    /** Unsafe version of {@link #ycbcrImageMipmaps() ycbcrImageMipmaps}. */
    public static int nycbcrImageMipmaps(long struct) { return memGetInt(struct + VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV.YCBCRIMAGEMIPMAPS); }

    /** Unsafe version of {@link #sType(int) sType}. */
    public static void nsType(long struct, int value) { memPutInt(struct + VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV.STYPE, value); }
    /** Unsafe version of {@link #pNext(long) pNext}. */
    public static void npNext(long struct, long value) { memPutAddress(struct + VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV.PNEXT, value); }
    /** Unsafe version of {@link #ycbcrImageMipmaps(boolean) ycbcrImageMipmaps}. */
    public static void nycbcrImageMipmaps(long struct, int value) { memPutInt(struct + VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV.YCBCRIMAGEMIPMAPS, value); }

    // -----------------------------------

    /** An array of {@link VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV} structs. */
    public static class Buffer extends StructBuffer<VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV, Buffer> implements NativeResource {

        private static final VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV ELEMENT_FACTORY = VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV.create(-1L);

        /**
         * Creates a new {@code VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV#SIZEOF}, and its mark will be undefined.</p>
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
        protected VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code sType} field. */
        public @NativeType("VkStructureType") int sType() { return VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV.nsType(address()); }
        /** @return the value of the {@code pNext} field. */
        public @NativeType("void *") long pNext() { return VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV.npNext(address()); }
        /** @return the value of the {@code ycbcrImageMipmaps} field. */
        public @NativeType("VkBool32") boolean ycbcrImageMipmaps() { return VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV.nycbcrImageMipmaps(address()) != 0; }

        /** Sets the specified value to the {@code sType} field. */
        public VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV.Buffer sType(@NativeType("VkStructureType") int value) { VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV.nsType(address(), value); return this; }
        /** Sets the {@link NVYcbcrImageMipmaps#VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_YCBCR_IMAGE_MIPMAPS_FEATURES_NV STRUCTURE_TYPE_PHYSICAL_DEVICE_YCBCR_IMAGE_MIPMAPS_FEATURES_NV} value to the {@code sType} field. */
        public VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV.Buffer sType$Default() { return sType(NVYcbcrImageMipmaps.VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_YCBCR_IMAGE_MIPMAPS_FEATURES_NV); }
        /** Sets the specified value to the {@code pNext} field. */
        public VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV.Buffer pNext(@NativeType("void *") long value) { VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV.npNext(address(), value); return this; }
        /** Sets the specified value to the {@code ycbcrImageMipmaps} field. */
        public VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV.Buffer ycbcrImageMipmaps(@NativeType("VkBool32") boolean value) { VkPhysicalDeviceYcbcrImageMipmapsFeaturesNV.nycbcrImageMipmaps(address(), value ? 1 : 0); return this; }

    }

}