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
 * struct VkVideoEncodeRateLimitedQuantizationMapInfoNV {
 *     VkStructureType sType;
 *     void const * pNext;
 *     VkBool32 rateLimited;
 * }}</pre>
 */
public class VkVideoEncodeRateLimitedQuantizationMapInfoNV extends Struct<VkVideoEncodeRateLimitedQuantizationMapInfoNV> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        STYPE,
        PNEXT,
        RATELIMITED;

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
        RATELIMITED = layout.offsetof(2);
    }

    protected VkVideoEncodeRateLimitedQuantizationMapInfoNV(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected VkVideoEncodeRateLimitedQuantizationMapInfoNV create(long address, @Nullable ByteBuffer container) {
        return new VkVideoEncodeRateLimitedQuantizationMapInfoNV(address, container);
    }

    /**
     * Creates a {@code VkVideoEncodeRateLimitedQuantizationMapInfoNV} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public VkVideoEncodeRateLimitedQuantizationMapInfoNV(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code sType} field. */
    public @NativeType("VkStructureType") int sType() { return nsType(address()); }
    /** @return the value of the {@code pNext} field. */
    public @NativeType("void const *") long pNext() { return npNext(address()); }
    /** @return the value of the {@code rateLimited} field. */
    public @NativeType("VkBool32") boolean rateLimited() { return nrateLimited(address()) != 0; }

    /** Sets the specified value to the {@code sType} field. */
    public VkVideoEncodeRateLimitedQuantizationMapInfoNV sType(@NativeType("VkStructureType") int value) { nsType(address(), value); return this; }
    /** Sets the {@link NVVideoEncodeRateLimitedQuantizationMap#VK_STRUCTURE_TYPE_VIDEO_ENCODE_RATE_LIMITED_QUANTIZATION_MAP_INFO_NV STRUCTURE_TYPE_VIDEO_ENCODE_RATE_LIMITED_QUANTIZATION_MAP_INFO_NV} value to the {@code sType} field. */
    public VkVideoEncodeRateLimitedQuantizationMapInfoNV sType$Default() { return sType(NVVideoEncodeRateLimitedQuantizationMap.VK_STRUCTURE_TYPE_VIDEO_ENCODE_RATE_LIMITED_QUANTIZATION_MAP_INFO_NV); }
    /** Sets the specified value to the {@code pNext} field. */
    public VkVideoEncodeRateLimitedQuantizationMapInfoNV pNext(@NativeType("void const *") long value) { npNext(address(), value); return this; }
    /** Sets the specified value to the {@code rateLimited} field. */
    public VkVideoEncodeRateLimitedQuantizationMapInfoNV rateLimited(@NativeType("VkBool32") boolean value) { nrateLimited(address(), value ? 1 : 0); return this; }

    /** Initializes this struct with the specified values. */
    public VkVideoEncodeRateLimitedQuantizationMapInfoNV set(
        int sType,
        long pNext,
        boolean rateLimited
    ) {
        sType(sType);
        pNext(pNext);
        rateLimited(rateLimited);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public VkVideoEncodeRateLimitedQuantizationMapInfoNV set(VkVideoEncodeRateLimitedQuantizationMapInfoNV src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code VkVideoEncodeRateLimitedQuantizationMapInfoNV} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static VkVideoEncodeRateLimitedQuantizationMapInfoNV malloc() {
        return new VkVideoEncodeRateLimitedQuantizationMapInfoNV(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code VkVideoEncodeRateLimitedQuantizationMapInfoNV} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static VkVideoEncodeRateLimitedQuantizationMapInfoNV calloc() {
        return new VkVideoEncodeRateLimitedQuantizationMapInfoNV(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code VkVideoEncodeRateLimitedQuantizationMapInfoNV} instance allocated with {@link BufferUtils}. */
    public static VkVideoEncodeRateLimitedQuantizationMapInfoNV create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new VkVideoEncodeRateLimitedQuantizationMapInfoNV(memAddress(container), container);
    }

    /** Returns a new {@code VkVideoEncodeRateLimitedQuantizationMapInfoNV} instance for the specified memory address. */
    public static VkVideoEncodeRateLimitedQuantizationMapInfoNV create(long address) {
        return new VkVideoEncodeRateLimitedQuantizationMapInfoNV(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable VkVideoEncodeRateLimitedQuantizationMapInfoNV createSafe(long address) {
        return address == NULL ? null : new VkVideoEncodeRateLimitedQuantizationMapInfoNV(address, null);
    }

    /**
     * Returns a new {@link VkVideoEncodeRateLimitedQuantizationMapInfoNV.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkVideoEncodeRateLimitedQuantizationMapInfoNV.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link VkVideoEncodeRateLimitedQuantizationMapInfoNV.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkVideoEncodeRateLimitedQuantizationMapInfoNV.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkVideoEncodeRateLimitedQuantizationMapInfoNV.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static VkVideoEncodeRateLimitedQuantizationMapInfoNV.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link VkVideoEncodeRateLimitedQuantizationMapInfoNV.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static VkVideoEncodeRateLimitedQuantizationMapInfoNV.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static VkVideoEncodeRateLimitedQuantizationMapInfoNV.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code VkVideoEncodeRateLimitedQuantizationMapInfoNV} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static VkVideoEncodeRateLimitedQuantizationMapInfoNV malloc(MemoryStack stack) {
        return new VkVideoEncodeRateLimitedQuantizationMapInfoNV(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code VkVideoEncodeRateLimitedQuantizationMapInfoNV} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static VkVideoEncodeRateLimitedQuantizationMapInfoNV calloc(MemoryStack stack) {
        return new VkVideoEncodeRateLimitedQuantizationMapInfoNV(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link VkVideoEncodeRateLimitedQuantizationMapInfoNV.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkVideoEncodeRateLimitedQuantizationMapInfoNV.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkVideoEncodeRateLimitedQuantizationMapInfoNV.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkVideoEncodeRateLimitedQuantizationMapInfoNV.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #sType() sType}. */
    public static int nsType(long struct) { return memGetInt(struct + VkVideoEncodeRateLimitedQuantizationMapInfoNV.STYPE); }
    /** Unsafe version of {@link #pNext() pNext}. */
    public static long npNext(long struct) { return memGetAddress(struct + VkVideoEncodeRateLimitedQuantizationMapInfoNV.PNEXT); }
    /** Unsafe version of {@link #rateLimited() rateLimited}. */
    public static int nrateLimited(long struct) { return memGetInt(struct + VkVideoEncodeRateLimitedQuantizationMapInfoNV.RATELIMITED); }

    /** Unsafe version of {@link #sType(int) sType}. */
    public static void nsType(long struct, int value) { memPutInt(struct + VkVideoEncodeRateLimitedQuantizationMapInfoNV.STYPE, value); }
    /** Unsafe version of {@link #pNext(long) pNext}. */
    public static void npNext(long struct, long value) { memPutAddress(struct + VkVideoEncodeRateLimitedQuantizationMapInfoNV.PNEXT, value); }
    /** Unsafe version of {@link #rateLimited(boolean) rateLimited}. */
    public static void nrateLimited(long struct, int value) { memPutInt(struct + VkVideoEncodeRateLimitedQuantizationMapInfoNV.RATELIMITED, value); }

    // -----------------------------------

    /** An array of {@link VkVideoEncodeRateLimitedQuantizationMapInfoNV} structs. */
    public static class Buffer extends StructBuffer<VkVideoEncodeRateLimitedQuantizationMapInfoNV, Buffer> implements NativeResource {

        private static final VkVideoEncodeRateLimitedQuantizationMapInfoNV ELEMENT_FACTORY = VkVideoEncodeRateLimitedQuantizationMapInfoNV.create(-1L);

        /**
         * Creates a new {@code VkVideoEncodeRateLimitedQuantizationMapInfoNV.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link VkVideoEncodeRateLimitedQuantizationMapInfoNV#SIZEOF}, and its mark will be undefined.</p>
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
        protected VkVideoEncodeRateLimitedQuantizationMapInfoNV getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code sType} field. */
        public @NativeType("VkStructureType") int sType() { return VkVideoEncodeRateLimitedQuantizationMapInfoNV.nsType(address()); }
        /** @return the value of the {@code pNext} field. */
        public @NativeType("void const *") long pNext() { return VkVideoEncodeRateLimitedQuantizationMapInfoNV.npNext(address()); }
        /** @return the value of the {@code rateLimited} field. */
        public @NativeType("VkBool32") boolean rateLimited() { return VkVideoEncodeRateLimitedQuantizationMapInfoNV.nrateLimited(address()) != 0; }

        /** Sets the specified value to the {@code sType} field. */
        public VkVideoEncodeRateLimitedQuantizationMapInfoNV.Buffer sType(@NativeType("VkStructureType") int value) { VkVideoEncodeRateLimitedQuantizationMapInfoNV.nsType(address(), value); return this; }
        /** Sets the {@link NVVideoEncodeRateLimitedQuantizationMap#VK_STRUCTURE_TYPE_VIDEO_ENCODE_RATE_LIMITED_QUANTIZATION_MAP_INFO_NV STRUCTURE_TYPE_VIDEO_ENCODE_RATE_LIMITED_QUANTIZATION_MAP_INFO_NV} value to the {@code sType} field. */
        public VkVideoEncodeRateLimitedQuantizationMapInfoNV.Buffer sType$Default() { return sType(NVVideoEncodeRateLimitedQuantizationMap.VK_STRUCTURE_TYPE_VIDEO_ENCODE_RATE_LIMITED_QUANTIZATION_MAP_INFO_NV); }
        /** Sets the specified value to the {@code pNext} field. */
        public VkVideoEncodeRateLimitedQuantizationMapInfoNV.Buffer pNext(@NativeType("void const *") long value) { VkVideoEncodeRateLimitedQuantizationMapInfoNV.npNext(address(), value); return this; }
        /** Sets the specified value to the {@code rateLimited} field. */
        public VkVideoEncodeRateLimitedQuantizationMapInfoNV.Buffer rateLimited(@NativeType("VkBool32") boolean value) { VkVideoEncodeRateLimitedQuantizationMapInfoNV.nrateLimited(address(), value ? 1 : 0); return this; }

    }

}