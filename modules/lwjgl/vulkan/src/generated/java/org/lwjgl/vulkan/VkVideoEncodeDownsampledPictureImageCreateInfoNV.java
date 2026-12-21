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
 * struct VkVideoEncodeDownsampledPictureImageCreateInfoNV {
 *     VkStructureType sType;
 *     void const * pNext;
 *     VkVideoEncodeDownsampleFactorFlagsNV downsampleFactors;
 * }}</pre>
 */
public class VkVideoEncodeDownsampledPictureImageCreateInfoNV extends Struct<VkVideoEncodeDownsampledPictureImageCreateInfoNV> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        STYPE,
        PNEXT,
        DOWNSAMPLEFACTORS;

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
        DOWNSAMPLEFACTORS = layout.offsetof(2);
    }

    protected VkVideoEncodeDownsampledPictureImageCreateInfoNV(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected VkVideoEncodeDownsampledPictureImageCreateInfoNV create(long address, @Nullable ByteBuffer container) {
        return new VkVideoEncodeDownsampledPictureImageCreateInfoNV(address, container);
    }

    /**
     * Creates a {@code VkVideoEncodeDownsampledPictureImageCreateInfoNV} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public VkVideoEncodeDownsampledPictureImageCreateInfoNV(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code sType} field. */
    public @NativeType("VkStructureType") int sType() { return nsType(address()); }
    /** @return the value of the {@code pNext} field. */
    public @NativeType("void const *") long pNext() { return npNext(address()); }
    /** @return the value of the {@code downsampleFactors} field. */
    public @NativeType("VkVideoEncodeDownsampleFactorFlagsNV") int downsampleFactors() { return ndownsampleFactors(address()); }

    /** Sets the specified value to the {@code sType} field. */
    public VkVideoEncodeDownsampledPictureImageCreateInfoNV sType(@NativeType("VkStructureType") int value) { nsType(address(), value); return this; }
    /** Sets the {@link NVVideoEncodeDownsampledPictures#VK_STRUCTURE_TYPE_VIDEO_ENCODE_DOWNSAMPLED_PICTURE_IMAGE_CREATE_INFO_NV STRUCTURE_TYPE_VIDEO_ENCODE_DOWNSAMPLED_PICTURE_IMAGE_CREATE_INFO_NV} value to the {@code sType} field. */
    public VkVideoEncodeDownsampledPictureImageCreateInfoNV sType$Default() { return sType(NVVideoEncodeDownsampledPictures.VK_STRUCTURE_TYPE_VIDEO_ENCODE_DOWNSAMPLED_PICTURE_IMAGE_CREATE_INFO_NV); }
    /** Sets the specified value to the {@code pNext} field. */
    public VkVideoEncodeDownsampledPictureImageCreateInfoNV pNext(@NativeType("void const *") long value) { npNext(address(), value); return this; }
    /** Sets the specified value to the {@code downsampleFactors} field. */
    public VkVideoEncodeDownsampledPictureImageCreateInfoNV downsampleFactors(@NativeType("VkVideoEncodeDownsampleFactorFlagsNV") int value) { ndownsampleFactors(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public VkVideoEncodeDownsampledPictureImageCreateInfoNV set(
        int sType,
        long pNext,
        int downsampleFactors
    ) {
        sType(sType);
        pNext(pNext);
        downsampleFactors(downsampleFactors);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public VkVideoEncodeDownsampledPictureImageCreateInfoNV set(VkVideoEncodeDownsampledPictureImageCreateInfoNV src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code VkVideoEncodeDownsampledPictureImageCreateInfoNV} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static VkVideoEncodeDownsampledPictureImageCreateInfoNV malloc() {
        return new VkVideoEncodeDownsampledPictureImageCreateInfoNV(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code VkVideoEncodeDownsampledPictureImageCreateInfoNV} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static VkVideoEncodeDownsampledPictureImageCreateInfoNV calloc() {
        return new VkVideoEncodeDownsampledPictureImageCreateInfoNV(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code VkVideoEncodeDownsampledPictureImageCreateInfoNV} instance allocated with {@link BufferUtils}. */
    public static VkVideoEncodeDownsampledPictureImageCreateInfoNV create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new VkVideoEncodeDownsampledPictureImageCreateInfoNV(memAddress(container), container);
    }

    /** Returns a new {@code VkVideoEncodeDownsampledPictureImageCreateInfoNV} instance for the specified memory address. */
    public static VkVideoEncodeDownsampledPictureImageCreateInfoNV create(long address) {
        return new VkVideoEncodeDownsampledPictureImageCreateInfoNV(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable VkVideoEncodeDownsampledPictureImageCreateInfoNV createSafe(long address) {
        return address == NULL ? null : new VkVideoEncodeDownsampledPictureImageCreateInfoNV(address, null);
    }

    /**
     * Returns a new {@link VkVideoEncodeDownsampledPictureImageCreateInfoNV.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkVideoEncodeDownsampledPictureImageCreateInfoNV.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link VkVideoEncodeDownsampledPictureImageCreateInfoNV.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkVideoEncodeDownsampledPictureImageCreateInfoNV.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkVideoEncodeDownsampledPictureImageCreateInfoNV.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static VkVideoEncodeDownsampledPictureImageCreateInfoNV.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link VkVideoEncodeDownsampledPictureImageCreateInfoNV.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static VkVideoEncodeDownsampledPictureImageCreateInfoNV.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static VkVideoEncodeDownsampledPictureImageCreateInfoNV.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code VkVideoEncodeDownsampledPictureImageCreateInfoNV} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static VkVideoEncodeDownsampledPictureImageCreateInfoNV malloc(MemoryStack stack) {
        return new VkVideoEncodeDownsampledPictureImageCreateInfoNV(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code VkVideoEncodeDownsampledPictureImageCreateInfoNV} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static VkVideoEncodeDownsampledPictureImageCreateInfoNV calloc(MemoryStack stack) {
        return new VkVideoEncodeDownsampledPictureImageCreateInfoNV(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link VkVideoEncodeDownsampledPictureImageCreateInfoNV.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkVideoEncodeDownsampledPictureImageCreateInfoNV.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkVideoEncodeDownsampledPictureImageCreateInfoNV.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkVideoEncodeDownsampledPictureImageCreateInfoNV.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #sType() sType}. */
    public static int nsType(long struct) { return memGetInt(struct + VkVideoEncodeDownsampledPictureImageCreateInfoNV.STYPE); }
    /** Unsafe version of {@link #pNext() pNext}. */
    public static long npNext(long struct) { return memGetAddress(struct + VkVideoEncodeDownsampledPictureImageCreateInfoNV.PNEXT); }
    /** Unsafe version of {@link #downsampleFactors() downsampleFactors}. */
    public static int ndownsampleFactors(long struct) { return memGetInt(struct + VkVideoEncodeDownsampledPictureImageCreateInfoNV.DOWNSAMPLEFACTORS); }

    /** Unsafe version of {@link #sType(int) sType}. */
    public static void nsType(long struct, int value) { memPutInt(struct + VkVideoEncodeDownsampledPictureImageCreateInfoNV.STYPE, value); }
    /** Unsafe version of {@link #pNext(long) pNext}. */
    public static void npNext(long struct, long value) { memPutAddress(struct + VkVideoEncodeDownsampledPictureImageCreateInfoNV.PNEXT, value); }
    /** Unsafe version of {@link #downsampleFactors(int) downsampleFactors}. */
    public static void ndownsampleFactors(long struct, int value) { memPutInt(struct + VkVideoEncodeDownsampledPictureImageCreateInfoNV.DOWNSAMPLEFACTORS, value); }

    // -----------------------------------

    /** An array of {@link VkVideoEncodeDownsampledPictureImageCreateInfoNV} structs. */
    public static class Buffer extends StructBuffer<VkVideoEncodeDownsampledPictureImageCreateInfoNV, Buffer> implements NativeResource {

        private static final VkVideoEncodeDownsampledPictureImageCreateInfoNV ELEMENT_FACTORY = VkVideoEncodeDownsampledPictureImageCreateInfoNV.create(-1L);

        /**
         * Creates a new {@code VkVideoEncodeDownsampledPictureImageCreateInfoNV.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link VkVideoEncodeDownsampledPictureImageCreateInfoNV#SIZEOF}, and its mark will be undefined.</p>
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
        protected VkVideoEncodeDownsampledPictureImageCreateInfoNV getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code sType} field. */
        public @NativeType("VkStructureType") int sType() { return VkVideoEncodeDownsampledPictureImageCreateInfoNV.nsType(address()); }
        /** @return the value of the {@code pNext} field. */
        public @NativeType("void const *") long pNext() { return VkVideoEncodeDownsampledPictureImageCreateInfoNV.npNext(address()); }
        /** @return the value of the {@code downsampleFactors} field. */
        public @NativeType("VkVideoEncodeDownsampleFactorFlagsNV") int downsampleFactors() { return VkVideoEncodeDownsampledPictureImageCreateInfoNV.ndownsampleFactors(address()); }

        /** Sets the specified value to the {@code sType} field. */
        public VkVideoEncodeDownsampledPictureImageCreateInfoNV.Buffer sType(@NativeType("VkStructureType") int value) { VkVideoEncodeDownsampledPictureImageCreateInfoNV.nsType(address(), value); return this; }
        /** Sets the {@link NVVideoEncodeDownsampledPictures#VK_STRUCTURE_TYPE_VIDEO_ENCODE_DOWNSAMPLED_PICTURE_IMAGE_CREATE_INFO_NV STRUCTURE_TYPE_VIDEO_ENCODE_DOWNSAMPLED_PICTURE_IMAGE_CREATE_INFO_NV} value to the {@code sType} field. */
        public VkVideoEncodeDownsampledPictureImageCreateInfoNV.Buffer sType$Default() { return sType(NVVideoEncodeDownsampledPictures.VK_STRUCTURE_TYPE_VIDEO_ENCODE_DOWNSAMPLED_PICTURE_IMAGE_CREATE_INFO_NV); }
        /** Sets the specified value to the {@code pNext} field. */
        public VkVideoEncodeDownsampledPictureImageCreateInfoNV.Buffer pNext(@NativeType("void const *") long value) { VkVideoEncodeDownsampledPictureImageCreateInfoNV.npNext(address(), value); return this; }
        /** Sets the specified value to the {@code downsampleFactors} field. */
        public VkVideoEncodeDownsampledPictureImageCreateInfoNV.Buffer downsampleFactors(@NativeType("VkVideoEncodeDownsampleFactorFlagsNV") int value) { VkVideoEncodeDownsampledPictureImageCreateInfoNV.ndownsampleFactors(address(), value); return this; }

    }

}