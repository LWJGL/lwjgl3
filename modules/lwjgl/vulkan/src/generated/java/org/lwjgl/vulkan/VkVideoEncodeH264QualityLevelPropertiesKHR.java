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
 * <pre><code>
 * struct VkVideoEncodeH264QualityLevelPropertiesKHR {
 *     VkStructureType sType;
 *     void * pNext;
 *     VkVideoEncodeH264RateControlFlagsKHR preferredRateControlFlags;
 *     uint32_t preferredGopFrameCount;
 *     uint32_t preferredIdrPeriod;
 *     uint32_t preferredConsecutiveBFrameCount;
 *     uint32_t preferredTemporalLayerCount;
 *     {@link VkVideoEncodeH264QpKHR VkVideoEncodeH264QpKHR} preferredConstantQp;
 *     uint32_t preferredMaxL0ReferenceCount;
 *     uint32_t preferredMaxL1ReferenceCount;
 *     VkBool32 preferredStdEntropyCodingModeFlag;
 * }</code></pre>
 */
public class VkVideoEncodeH264QualityLevelPropertiesKHR extends Struct<VkVideoEncodeH264QualityLevelPropertiesKHR> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        STYPE,
        PNEXT,
        PREFERREDRATECONTROLFLAGS,
        PREFERREDGOPFRAMECOUNT,
        PREFERREDIDRPERIOD,
        PREFERREDCONSECUTIVEBFRAMECOUNT,
        PREFERREDTEMPORALLAYERCOUNT,
        PREFERREDCONSTANTQP,
        PREFERREDMAXL0REFERENCECOUNT,
        PREFERREDMAXL1REFERENCECOUNT,
        PREFERREDSTDENTROPYCODINGMODEFLAG;

    static {
        VkVideoEncodeH264QpKHR.createSafe(NULL);

        var layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(VkVideoEncodeH264QpKHR.SIZEOF, VkVideoEncodeH264QpKHR.ALIGNOF),
            __member(4),
            __member(4),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        STYPE = layout.offsetof(0);
        PNEXT = layout.offsetof(1);
        PREFERREDRATECONTROLFLAGS = layout.offsetof(2);
        PREFERREDGOPFRAMECOUNT = layout.offsetof(3);
        PREFERREDIDRPERIOD = layout.offsetof(4);
        PREFERREDCONSECUTIVEBFRAMECOUNT = layout.offsetof(5);
        PREFERREDTEMPORALLAYERCOUNT = layout.offsetof(6);
        PREFERREDCONSTANTQP = layout.offsetof(7);
        PREFERREDMAXL0REFERENCECOUNT = layout.offsetof(8);
        PREFERREDMAXL1REFERENCECOUNT = layout.offsetof(9);
        PREFERREDSTDENTROPYCODINGMODEFLAG = layout.offsetof(10);
    }

    protected VkVideoEncodeH264QualityLevelPropertiesKHR(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected VkVideoEncodeH264QualityLevelPropertiesKHR create(long address, @Nullable ByteBuffer container) {
        return new VkVideoEncodeH264QualityLevelPropertiesKHR(address, container);
    }

    /**
     * Creates a {@code VkVideoEncodeH264QualityLevelPropertiesKHR} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public VkVideoEncodeH264QualityLevelPropertiesKHR(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code sType} field. */
    public @NativeType("VkStructureType") int sType() { return nsType(address()); }
    /** @return the value of the {@code pNext} field. */
    public @NativeType("void *") long pNext() { return npNext(address()); }
    /** @return the value of the {@code preferredRateControlFlags} field. */
    public @NativeType("VkVideoEncodeH264RateControlFlagsKHR") int preferredRateControlFlags() { return npreferredRateControlFlags(address()); }
    /** @return the value of the {@code preferredGopFrameCount} field. */
    public @NativeType("uint32_t") int preferredGopFrameCount() { return npreferredGopFrameCount(address()); }
    /** @return the value of the {@code preferredIdrPeriod} field. */
    public @NativeType("uint32_t") int preferredIdrPeriod() { return npreferredIdrPeriod(address()); }
    /** @return the value of the {@code preferredConsecutiveBFrameCount} field. */
    public @NativeType("uint32_t") int preferredConsecutiveBFrameCount() { return npreferredConsecutiveBFrameCount(address()); }
    /** @return the value of the {@code preferredTemporalLayerCount} field. */
    public @NativeType("uint32_t") int preferredTemporalLayerCount() { return npreferredTemporalLayerCount(address()); }
    /** @return a {@link VkVideoEncodeH264QpKHR} view of the {@code preferredConstantQp} field. */
    public VkVideoEncodeH264QpKHR preferredConstantQp() { return npreferredConstantQp(address()); }
    /** @return the value of the {@code preferredMaxL0ReferenceCount} field. */
    public @NativeType("uint32_t") int preferredMaxL0ReferenceCount() { return npreferredMaxL0ReferenceCount(address()); }
    /** @return the value of the {@code preferredMaxL1ReferenceCount} field. */
    public @NativeType("uint32_t") int preferredMaxL1ReferenceCount() { return npreferredMaxL1ReferenceCount(address()); }
    /** @return the value of the {@code preferredStdEntropyCodingModeFlag} field. */
    public @NativeType("VkBool32") boolean preferredStdEntropyCodingModeFlag() { return npreferredStdEntropyCodingModeFlag(address()) != 0; }

    /** Sets the specified value to the {@code sType} field. */
    public VkVideoEncodeH264QualityLevelPropertiesKHR sType(@NativeType("VkStructureType") int value) { nsType(address(), value); return this; }
    /** Sets the {@link KHRVideoEncodeH264#VK_STRUCTURE_TYPE_VIDEO_ENCODE_H264_QUALITY_LEVEL_PROPERTIES_KHR STRUCTURE_TYPE_VIDEO_ENCODE_H264_QUALITY_LEVEL_PROPERTIES_KHR} value to the {@code sType} field. */
    public VkVideoEncodeH264QualityLevelPropertiesKHR sType$Default() { return sType(KHRVideoEncodeH264.VK_STRUCTURE_TYPE_VIDEO_ENCODE_H264_QUALITY_LEVEL_PROPERTIES_KHR); }
    /** Sets the specified value to the {@code pNext} field. */
    public VkVideoEncodeH264QualityLevelPropertiesKHR pNext(@NativeType("void *") long value) { npNext(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public VkVideoEncodeH264QualityLevelPropertiesKHR set(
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
    public VkVideoEncodeH264QualityLevelPropertiesKHR set(VkVideoEncodeH264QualityLevelPropertiesKHR src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code VkVideoEncodeH264QualityLevelPropertiesKHR} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static VkVideoEncodeH264QualityLevelPropertiesKHR malloc() {
        return new VkVideoEncodeH264QualityLevelPropertiesKHR(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code VkVideoEncodeH264QualityLevelPropertiesKHR} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static VkVideoEncodeH264QualityLevelPropertiesKHR calloc() {
        return new VkVideoEncodeH264QualityLevelPropertiesKHR(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code VkVideoEncodeH264QualityLevelPropertiesKHR} instance allocated with {@link BufferUtils}. */
    public static VkVideoEncodeH264QualityLevelPropertiesKHR create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new VkVideoEncodeH264QualityLevelPropertiesKHR(memAddress(container), container);
    }

    /** Returns a new {@code VkVideoEncodeH264QualityLevelPropertiesKHR} instance for the specified memory address. */
    public static VkVideoEncodeH264QualityLevelPropertiesKHR create(long address) {
        return new VkVideoEncodeH264QualityLevelPropertiesKHR(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable VkVideoEncodeH264QualityLevelPropertiesKHR createSafe(long address) {
        return address == NULL ? null : new VkVideoEncodeH264QualityLevelPropertiesKHR(address, null);
    }

    /**
     * Returns a new {@link VkVideoEncodeH264QualityLevelPropertiesKHR.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkVideoEncodeH264QualityLevelPropertiesKHR.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link VkVideoEncodeH264QualityLevelPropertiesKHR.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkVideoEncodeH264QualityLevelPropertiesKHR.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkVideoEncodeH264QualityLevelPropertiesKHR.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static VkVideoEncodeH264QualityLevelPropertiesKHR.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link VkVideoEncodeH264QualityLevelPropertiesKHR.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static VkVideoEncodeH264QualityLevelPropertiesKHR.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static VkVideoEncodeH264QualityLevelPropertiesKHR.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code VkVideoEncodeH264QualityLevelPropertiesKHR} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static VkVideoEncodeH264QualityLevelPropertiesKHR malloc(MemoryStack stack) {
        return new VkVideoEncodeH264QualityLevelPropertiesKHR(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code VkVideoEncodeH264QualityLevelPropertiesKHR} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static VkVideoEncodeH264QualityLevelPropertiesKHR calloc(MemoryStack stack) {
        return new VkVideoEncodeH264QualityLevelPropertiesKHR(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link VkVideoEncodeH264QualityLevelPropertiesKHR.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkVideoEncodeH264QualityLevelPropertiesKHR.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkVideoEncodeH264QualityLevelPropertiesKHR.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkVideoEncodeH264QualityLevelPropertiesKHR.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #sType() sType}. */
    public static int nsType(long struct) { return memGetInt(struct + VkVideoEncodeH264QualityLevelPropertiesKHR.STYPE); }
    /** Unsafe version of {@link #pNext() pNext}. */
    public static long npNext(long struct) { return memGetAddress(struct + VkVideoEncodeH264QualityLevelPropertiesKHR.PNEXT); }
    /** Unsafe version of {@link #preferredRateControlFlags() preferredRateControlFlags}. */
    public static int npreferredRateControlFlags(long struct) { return memGetInt(struct + VkVideoEncodeH264QualityLevelPropertiesKHR.PREFERREDRATECONTROLFLAGS); }
    /** Unsafe version of {@link #preferredGopFrameCount() preferredGopFrameCount}. */
    public static int npreferredGopFrameCount(long struct) { return memGetInt(struct + VkVideoEncodeH264QualityLevelPropertiesKHR.PREFERREDGOPFRAMECOUNT); }
    /** Unsafe version of {@link #preferredIdrPeriod() preferredIdrPeriod}. */
    public static int npreferredIdrPeriod(long struct) { return memGetInt(struct + VkVideoEncodeH264QualityLevelPropertiesKHR.PREFERREDIDRPERIOD); }
    /** Unsafe version of {@link #preferredConsecutiveBFrameCount() preferredConsecutiveBFrameCount}. */
    public static int npreferredConsecutiveBFrameCount(long struct) { return memGetInt(struct + VkVideoEncodeH264QualityLevelPropertiesKHR.PREFERREDCONSECUTIVEBFRAMECOUNT); }
    /** Unsafe version of {@link #preferredTemporalLayerCount() preferredTemporalLayerCount}. */
    public static int npreferredTemporalLayerCount(long struct) { return memGetInt(struct + VkVideoEncodeH264QualityLevelPropertiesKHR.PREFERREDTEMPORALLAYERCOUNT); }
    /** Unsafe version of {@link #preferredConstantQp() preferredConstantQp}. */
    public static VkVideoEncodeH264QpKHR npreferredConstantQp(long struct) { return VkVideoEncodeH264QpKHR.create(struct + VkVideoEncodeH264QualityLevelPropertiesKHR.PREFERREDCONSTANTQP); }
    /** Unsafe version of {@link #preferredMaxL0ReferenceCount() preferredMaxL0ReferenceCount}. */
    public static int npreferredMaxL0ReferenceCount(long struct) { return memGetInt(struct + VkVideoEncodeH264QualityLevelPropertiesKHR.PREFERREDMAXL0REFERENCECOUNT); }
    /** Unsafe version of {@link #preferredMaxL1ReferenceCount() preferredMaxL1ReferenceCount}. */
    public static int npreferredMaxL1ReferenceCount(long struct) { return memGetInt(struct + VkVideoEncodeH264QualityLevelPropertiesKHR.PREFERREDMAXL1REFERENCECOUNT); }
    /** Unsafe version of {@link #preferredStdEntropyCodingModeFlag() preferredStdEntropyCodingModeFlag}. */
    public static int npreferredStdEntropyCodingModeFlag(long struct) { return memGetInt(struct + VkVideoEncodeH264QualityLevelPropertiesKHR.PREFERREDSTDENTROPYCODINGMODEFLAG); }

    /** Unsafe version of {@link #sType(int) sType}. */
    public static void nsType(long struct, int value) { memPutInt(struct + VkVideoEncodeH264QualityLevelPropertiesKHR.STYPE, value); }
    /** Unsafe version of {@link #pNext(long) pNext}. */
    public static void npNext(long struct, long value) { memPutAddress(struct + VkVideoEncodeH264QualityLevelPropertiesKHR.PNEXT, value); }

    // -----------------------------------

    /** An array of {@link VkVideoEncodeH264QualityLevelPropertiesKHR} structs. */
    public static class Buffer extends StructBuffer<VkVideoEncodeH264QualityLevelPropertiesKHR, Buffer> implements NativeResource {

        private static final VkVideoEncodeH264QualityLevelPropertiesKHR ELEMENT_FACTORY = VkVideoEncodeH264QualityLevelPropertiesKHR.create(-1L);

        /**
         * Creates a new {@code VkVideoEncodeH264QualityLevelPropertiesKHR.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link VkVideoEncodeH264QualityLevelPropertiesKHR#SIZEOF}, and its mark will be undefined.</p>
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
        protected VkVideoEncodeH264QualityLevelPropertiesKHR getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code sType} field. */
        public @NativeType("VkStructureType") int sType() { return VkVideoEncodeH264QualityLevelPropertiesKHR.nsType(address()); }
        /** @return the value of the {@code pNext} field. */
        public @NativeType("void *") long pNext() { return VkVideoEncodeH264QualityLevelPropertiesKHR.npNext(address()); }
        /** @return the value of the {@code preferredRateControlFlags} field. */
        public @NativeType("VkVideoEncodeH264RateControlFlagsKHR") int preferredRateControlFlags() { return VkVideoEncodeH264QualityLevelPropertiesKHR.npreferredRateControlFlags(address()); }
        /** @return the value of the {@code preferredGopFrameCount} field. */
        public @NativeType("uint32_t") int preferredGopFrameCount() { return VkVideoEncodeH264QualityLevelPropertiesKHR.npreferredGopFrameCount(address()); }
        /** @return the value of the {@code preferredIdrPeriod} field. */
        public @NativeType("uint32_t") int preferredIdrPeriod() { return VkVideoEncodeH264QualityLevelPropertiesKHR.npreferredIdrPeriod(address()); }
        /** @return the value of the {@code preferredConsecutiveBFrameCount} field. */
        public @NativeType("uint32_t") int preferredConsecutiveBFrameCount() { return VkVideoEncodeH264QualityLevelPropertiesKHR.npreferredConsecutiveBFrameCount(address()); }
        /** @return the value of the {@code preferredTemporalLayerCount} field. */
        public @NativeType("uint32_t") int preferredTemporalLayerCount() { return VkVideoEncodeH264QualityLevelPropertiesKHR.npreferredTemporalLayerCount(address()); }
        /** @return a {@link VkVideoEncodeH264QpKHR} view of the {@code preferredConstantQp} field. */
        public VkVideoEncodeH264QpKHR preferredConstantQp() { return VkVideoEncodeH264QualityLevelPropertiesKHR.npreferredConstantQp(address()); }
        /** @return the value of the {@code preferredMaxL0ReferenceCount} field. */
        public @NativeType("uint32_t") int preferredMaxL0ReferenceCount() { return VkVideoEncodeH264QualityLevelPropertiesKHR.npreferredMaxL0ReferenceCount(address()); }
        /** @return the value of the {@code preferredMaxL1ReferenceCount} field. */
        public @NativeType("uint32_t") int preferredMaxL1ReferenceCount() { return VkVideoEncodeH264QualityLevelPropertiesKHR.npreferredMaxL1ReferenceCount(address()); }
        /** @return the value of the {@code preferredStdEntropyCodingModeFlag} field. */
        public @NativeType("VkBool32") boolean preferredStdEntropyCodingModeFlag() { return VkVideoEncodeH264QualityLevelPropertiesKHR.npreferredStdEntropyCodingModeFlag(address()) != 0; }

        /** Sets the specified value to the {@code sType} field. */
        public VkVideoEncodeH264QualityLevelPropertiesKHR.Buffer sType(@NativeType("VkStructureType") int value) { VkVideoEncodeH264QualityLevelPropertiesKHR.nsType(address(), value); return this; }
        /** Sets the {@link KHRVideoEncodeH264#VK_STRUCTURE_TYPE_VIDEO_ENCODE_H264_QUALITY_LEVEL_PROPERTIES_KHR STRUCTURE_TYPE_VIDEO_ENCODE_H264_QUALITY_LEVEL_PROPERTIES_KHR} value to the {@code sType} field. */
        public VkVideoEncodeH264QualityLevelPropertiesKHR.Buffer sType$Default() { return sType(KHRVideoEncodeH264.VK_STRUCTURE_TYPE_VIDEO_ENCODE_H264_QUALITY_LEVEL_PROPERTIES_KHR); }
        /** Sets the specified value to the {@code pNext} field. */
        public VkVideoEncodeH264QualityLevelPropertiesKHR.Buffer pNext(@NativeType("void *") long value) { VkVideoEncodeH264QualityLevelPropertiesKHR.npNext(address(), value); return this; }

    }

}