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
 * struct VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV {
 *     VkStructureType sType;
 *     void * pNext;
 *     VkVideoEncodeRateLimitedQuantizationMapFlagsNV rateLimitedDeltaFlags;
 * }}</pre>
 */
public class VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV extends Struct<VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        STYPE,
        PNEXT,
        RATELIMITEDDELTAFLAGS;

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
        RATELIMITEDDELTAFLAGS = layout.offsetof(2);
    }

    protected VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV create(long address, @Nullable ByteBuffer container) {
        return new VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV(address, container);
    }

    /**
     * Creates a {@code VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code sType} field. */
    public @NativeType("VkStructureType") int sType() { return nsType(address()); }
    /** @return the value of the {@code pNext} field. */
    public @NativeType("void *") long pNext() { return npNext(address()); }
    /** @return the value of the {@code rateLimitedDeltaFlags} field. */
    public @NativeType("VkVideoEncodeRateLimitedQuantizationMapFlagsNV") int rateLimitedDeltaFlags() { return nrateLimitedDeltaFlags(address()); }

    /** Sets the specified value to the {@code sType} field. */
    public VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV sType(@NativeType("VkStructureType") int value) { nsType(address(), value); return this; }
    /** Sets the {@link NVVideoEncodeRateLimitedQuantizationMap#VK_STRUCTURE_TYPE_VIDEO_ENCODE_RATE_LIMITED_QUANTIZATION_MAP_CAPABILITIES_NV STRUCTURE_TYPE_VIDEO_ENCODE_RATE_LIMITED_QUANTIZATION_MAP_CAPABILITIES_NV} value to the {@code sType} field. */
    public VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV sType$Default() { return sType(NVVideoEncodeRateLimitedQuantizationMap.VK_STRUCTURE_TYPE_VIDEO_ENCODE_RATE_LIMITED_QUANTIZATION_MAP_CAPABILITIES_NV); }
    /** Sets the specified value to the {@code pNext} field. */
    public VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV pNext(@NativeType("void *") long value) { npNext(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV set(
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
    public VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV set(VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV malloc() {
        return new VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV calloc() {
        return new VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV} instance allocated with {@link BufferUtils}. */
    public static VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV(memAddress(container), container);
    }

    /** Returns a new {@code VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV} instance for the specified memory address. */
    public static VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV create(long address) {
        return new VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV createSafe(long address) {
        return address == NULL ? null : new VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV(address, null);
    }

    /**
     * Returns a new {@link VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV malloc(MemoryStack stack) {
        return new VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV calloc(MemoryStack stack) {
        return new VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #sType() sType}. */
    public static int nsType(long struct) { return memGetInt(struct + VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV.STYPE); }
    /** Unsafe version of {@link #pNext() pNext}. */
    public static long npNext(long struct) { return memGetAddress(struct + VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV.PNEXT); }
    /** Unsafe version of {@link #rateLimitedDeltaFlags() rateLimitedDeltaFlags}. */
    public static int nrateLimitedDeltaFlags(long struct) { return memGetInt(struct + VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV.RATELIMITEDDELTAFLAGS); }

    /** Unsafe version of {@link #sType(int) sType}. */
    public static void nsType(long struct, int value) { memPutInt(struct + VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV.STYPE, value); }
    /** Unsafe version of {@link #pNext(long) pNext}. */
    public static void npNext(long struct, long value) { memPutAddress(struct + VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV.PNEXT, value); }

    // -----------------------------------

    /** An array of {@link VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV} structs. */
    public static class Buffer extends StructBuffer<VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV, Buffer> implements NativeResource {

        private static final VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV ELEMENT_FACTORY = VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV.create(-1L);

        /**
         * Creates a new {@code VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV#SIZEOF}, and its mark will be undefined.</p>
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
        protected VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code sType} field. */
        public @NativeType("VkStructureType") int sType() { return VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV.nsType(address()); }
        /** @return the value of the {@code pNext} field. */
        public @NativeType("void *") long pNext() { return VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV.npNext(address()); }
        /** @return the value of the {@code rateLimitedDeltaFlags} field. */
        public @NativeType("VkVideoEncodeRateLimitedQuantizationMapFlagsNV") int rateLimitedDeltaFlags() { return VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV.nrateLimitedDeltaFlags(address()); }

        /** Sets the specified value to the {@code sType} field. */
        public VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV.Buffer sType(@NativeType("VkStructureType") int value) { VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV.nsType(address(), value); return this; }
        /** Sets the {@link NVVideoEncodeRateLimitedQuantizationMap#VK_STRUCTURE_TYPE_VIDEO_ENCODE_RATE_LIMITED_QUANTIZATION_MAP_CAPABILITIES_NV STRUCTURE_TYPE_VIDEO_ENCODE_RATE_LIMITED_QUANTIZATION_MAP_CAPABILITIES_NV} value to the {@code sType} field. */
        public VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV.Buffer sType$Default() { return sType(NVVideoEncodeRateLimitedQuantizationMap.VK_STRUCTURE_TYPE_VIDEO_ENCODE_RATE_LIMITED_QUANTIZATION_MAP_CAPABILITIES_NV); }
        /** Sets the specified value to the {@code pNext} field. */
        public VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV.Buffer pNext(@NativeType("void *") long value) { VkVideoEncodeRateLimitedQuantizationMapCapabilitiesNV.npNext(address(), value); return this; }

    }

}