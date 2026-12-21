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
 * struct VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV {
 *     VkStructureType sType;
 *     void * pNext;
 *     VkBool32 videoEncodeRateLimitedQuantizationMap;
 * }}</pre>
 */
public class VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV extends Struct<VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        STYPE,
        PNEXT,
        VIDEOENCODERATELIMITEDQUANTIZATIONMAP;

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
        VIDEOENCODERATELIMITEDQUANTIZATIONMAP = layout.offsetof(2);
    }

    protected VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV create(long address, @Nullable ByteBuffer container) {
        return new VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV(address, container);
    }

    /**
     * Creates a {@code VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code sType} field. */
    public @NativeType("VkStructureType") int sType() { return nsType(address()); }
    /** @return the value of the {@code pNext} field. */
    public @NativeType("void *") long pNext() { return npNext(address()); }
    /** @return the value of the {@code videoEncodeRateLimitedQuantizationMap} field. */
    public @NativeType("VkBool32") boolean videoEncodeRateLimitedQuantizationMap() { return nvideoEncodeRateLimitedQuantizationMap(address()) != 0; }

    /** Sets the specified value to the {@code sType} field. */
    public VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV sType(@NativeType("VkStructureType") int value) { nsType(address(), value); return this; }
    /** Sets the {@link NVVideoEncodeRateLimitedQuantizationMap#VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_VIDEO_ENCODE_RATE_LIMITED_QUANTIZATION_MAP_FEATURES_NV STRUCTURE_TYPE_PHYSICAL_DEVICE_VIDEO_ENCODE_RATE_LIMITED_QUANTIZATION_MAP_FEATURES_NV} value to the {@code sType} field. */
    public VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV sType$Default() { return sType(NVVideoEncodeRateLimitedQuantizationMap.VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_VIDEO_ENCODE_RATE_LIMITED_QUANTIZATION_MAP_FEATURES_NV); }
    /** Sets the specified value to the {@code pNext} field. */
    public VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV pNext(@NativeType("void *") long value) { npNext(address(), value); return this; }
    /** Sets the specified value to the {@code videoEncodeRateLimitedQuantizationMap} field. */
    public VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV videoEncodeRateLimitedQuantizationMap(@NativeType("VkBool32") boolean value) { nvideoEncodeRateLimitedQuantizationMap(address(), value ? 1 : 0); return this; }

    /** Initializes this struct with the specified values. */
    public VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV set(
        int sType,
        long pNext,
        boolean videoEncodeRateLimitedQuantizationMap
    ) {
        sType(sType);
        pNext(pNext);
        videoEncodeRateLimitedQuantizationMap(videoEncodeRateLimitedQuantizationMap);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV set(VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV malloc() {
        return new VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV calloc() {
        return new VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV} instance allocated with {@link BufferUtils}. */
    public static VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV(memAddress(container), container);
    }

    /** Returns a new {@code VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV} instance for the specified memory address. */
    public static VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV create(long address) {
        return new VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV createSafe(long address) {
        return address == NULL ? null : new VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV(address, null);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV malloc(MemoryStack stack) {
        return new VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV calloc(MemoryStack stack) {
        return new VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #sType() sType}. */
    public static int nsType(long struct) { return memGetInt(struct + VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV.STYPE); }
    /** Unsafe version of {@link #pNext() pNext}. */
    public static long npNext(long struct) { return memGetAddress(struct + VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV.PNEXT); }
    /** Unsafe version of {@link #videoEncodeRateLimitedQuantizationMap() videoEncodeRateLimitedQuantizationMap}. */
    public static int nvideoEncodeRateLimitedQuantizationMap(long struct) { return memGetInt(struct + VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV.VIDEOENCODERATELIMITEDQUANTIZATIONMAP); }

    /** Unsafe version of {@link #sType(int) sType}. */
    public static void nsType(long struct, int value) { memPutInt(struct + VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV.STYPE, value); }
    /** Unsafe version of {@link #pNext(long) pNext}. */
    public static void npNext(long struct, long value) { memPutAddress(struct + VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV.PNEXT, value); }
    /** Unsafe version of {@link #videoEncodeRateLimitedQuantizationMap(boolean) videoEncodeRateLimitedQuantizationMap}. */
    public static void nvideoEncodeRateLimitedQuantizationMap(long struct, int value) { memPutInt(struct + VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV.VIDEOENCODERATELIMITEDQUANTIZATIONMAP, value); }

    // -----------------------------------

    /** An array of {@link VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV} structs. */
    public static class Buffer extends StructBuffer<VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV, Buffer> implements NativeResource {

        private static final VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV ELEMENT_FACTORY = VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV.create(-1L);

        /**
         * Creates a new {@code VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV#SIZEOF}, and its mark will be undefined.</p>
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
        protected VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code sType} field. */
        public @NativeType("VkStructureType") int sType() { return VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV.nsType(address()); }
        /** @return the value of the {@code pNext} field. */
        public @NativeType("void *") long pNext() { return VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV.npNext(address()); }
        /** @return the value of the {@code videoEncodeRateLimitedQuantizationMap} field. */
        public @NativeType("VkBool32") boolean videoEncodeRateLimitedQuantizationMap() { return VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV.nvideoEncodeRateLimitedQuantizationMap(address()) != 0; }

        /** Sets the specified value to the {@code sType} field. */
        public VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV.Buffer sType(@NativeType("VkStructureType") int value) { VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV.nsType(address(), value); return this; }
        /** Sets the {@link NVVideoEncodeRateLimitedQuantizationMap#VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_VIDEO_ENCODE_RATE_LIMITED_QUANTIZATION_MAP_FEATURES_NV STRUCTURE_TYPE_PHYSICAL_DEVICE_VIDEO_ENCODE_RATE_LIMITED_QUANTIZATION_MAP_FEATURES_NV} value to the {@code sType} field. */
        public VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV.Buffer sType$Default() { return sType(NVVideoEncodeRateLimitedQuantizationMap.VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_VIDEO_ENCODE_RATE_LIMITED_QUANTIZATION_MAP_FEATURES_NV); }
        /** Sets the specified value to the {@code pNext} field. */
        public VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV.Buffer pNext(@NativeType("void *") long value) { VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV.npNext(address(), value); return this; }
        /** Sets the specified value to the {@code videoEncodeRateLimitedQuantizationMap} field. */
        public VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV.Buffer videoEncodeRateLimitedQuantizationMap(@NativeType("VkBool32") boolean value) { VkPhysicalDeviceVideoEncodeRateLimitedQuantizationMapFeaturesNV.nvideoEncodeRateLimitedQuantizationMap(address(), value ? 1 : 0); return this; }

    }

}