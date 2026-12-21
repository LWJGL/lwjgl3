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

/**
 * <pre><code>
 * struct VkVideoEncodeDownsampledPicturesInfoNV {
 *     VkStructureType sType;
 *     void const * pNext;
 *     VkVideoEncodeDownsampleFactorFlagsNV downsampleFactors;
 *     uint32_t downsampledInputPictureCount;
 *     {@link VkVideoPictureResourceInfoKHR VkVideoPictureResourceInfoKHR} const * pDownsampledInputPictures;
 *     VkVideoEncodeDownsamplingFilterClassNV filterClass;
 *     VkVideoEncodeDownsampledReferenceSourceFlagBitsNV referenceSource;
 *     VkVideoEncodeDownsampledPictureComponentFlagsNV components;
 * }</code></pre>
 */
public class VkVideoEncodeDownsampledPicturesInfoNV extends Struct<VkVideoEncodeDownsampledPicturesInfoNV> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        STYPE,
        PNEXT,
        DOWNSAMPLEFACTORS,
        DOWNSAMPLEDINPUTPICTURECOUNT,
        PDOWNSAMPLEDINPUTPICTURES,
        FILTERCLASS,
        REFERENCESOURCE,
        COMPONENTS;

    static {
        var layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(4),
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
        DOWNSAMPLEFACTORS = layout.offsetof(2);
        DOWNSAMPLEDINPUTPICTURECOUNT = layout.offsetof(3);
        PDOWNSAMPLEDINPUTPICTURES = layout.offsetof(4);
        FILTERCLASS = layout.offsetof(5);
        REFERENCESOURCE = layout.offsetof(6);
        COMPONENTS = layout.offsetof(7);
    }

    protected VkVideoEncodeDownsampledPicturesInfoNV(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected VkVideoEncodeDownsampledPicturesInfoNV create(long address, @Nullable ByteBuffer container) {
        return new VkVideoEncodeDownsampledPicturesInfoNV(address, container);
    }

    /**
     * Creates a {@code VkVideoEncodeDownsampledPicturesInfoNV} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public VkVideoEncodeDownsampledPicturesInfoNV(ByteBuffer container) {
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
    /** @return the value of the {@code downsampledInputPictureCount} field. */
    public @NativeType("uint32_t") int downsampledInputPictureCount() { return ndownsampledInputPictureCount(address()); }
    /** @return a {@link VkVideoPictureResourceInfoKHR.Buffer} view of the struct array pointed to by the {@code pDownsampledInputPictures} field. */
    public @NativeType("VkVideoPictureResourceInfoKHR const *") VkVideoPictureResourceInfoKHR.Buffer pDownsampledInputPictures() { return npDownsampledInputPictures(address()); }
    /** @return the value of the {@code filterClass} field. */
    public @NativeType("VkVideoEncodeDownsamplingFilterClassNV") int filterClass() { return nfilterClass(address()); }
    /** @return the value of the {@code referenceSource} field. */
    public @NativeType("VkVideoEncodeDownsampledReferenceSourceFlagBitsNV") int referenceSource() { return nreferenceSource(address()); }
    /** @return the value of the {@code components} field. */
    public @NativeType("VkVideoEncodeDownsampledPictureComponentFlagsNV") int components() { return ncomponents(address()); }

    /** Sets the specified value to the {@code sType} field. */
    public VkVideoEncodeDownsampledPicturesInfoNV sType(@NativeType("VkStructureType") int value) { nsType(address(), value); return this; }
    /** Sets the {@link NVVideoEncodeDownsampledPictures#VK_STRUCTURE_TYPE_VIDEO_ENCODE_DOWNSAMPLED_PICTURES_INFO_NV STRUCTURE_TYPE_VIDEO_ENCODE_DOWNSAMPLED_PICTURES_INFO_NV} value to the {@code sType} field. */
    public VkVideoEncodeDownsampledPicturesInfoNV sType$Default() { return sType(NVVideoEncodeDownsampledPictures.VK_STRUCTURE_TYPE_VIDEO_ENCODE_DOWNSAMPLED_PICTURES_INFO_NV); }
    /** Sets the specified value to the {@code pNext} field. */
    public VkVideoEncodeDownsampledPicturesInfoNV pNext(@NativeType("void const *") long value) { npNext(address(), value); return this; }
    /** Sets the specified value to the {@code downsampleFactors} field. */
    public VkVideoEncodeDownsampledPicturesInfoNV downsampleFactors(@NativeType("VkVideoEncodeDownsampleFactorFlagsNV") int value) { ndownsampleFactors(address(), value); return this; }
    /** Sets the address of the specified {@link VkVideoPictureResourceInfoKHR.Buffer} to the {@code pDownsampledInputPictures} field. */
    public VkVideoEncodeDownsampledPicturesInfoNV pDownsampledInputPictures(@NativeType("VkVideoPictureResourceInfoKHR const *") VkVideoPictureResourceInfoKHR.Buffer value) { npDownsampledInputPictures(address(), value); return this; }
    /** Sets the specified value to the {@code filterClass} field. */
    public VkVideoEncodeDownsampledPicturesInfoNV filterClass(@NativeType("VkVideoEncodeDownsamplingFilterClassNV") int value) { nfilterClass(address(), value); return this; }
    /** Sets the specified value to the {@code referenceSource} field. */
    public VkVideoEncodeDownsampledPicturesInfoNV referenceSource(@NativeType("VkVideoEncodeDownsampledReferenceSourceFlagBitsNV") int value) { nreferenceSource(address(), value); return this; }
    /** Sets the specified value to the {@code components} field. */
    public VkVideoEncodeDownsampledPicturesInfoNV components(@NativeType("VkVideoEncodeDownsampledPictureComponentFlagsNV") int value) { ncomponents(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public VkVideoEncodeDownsampledPicturesInfoNV set(
        int sType,
        long pNext,
        int downsampleFactors,
        VkVideoPictureResourceInfoKHR.Buffer pDownsampledInputPictures,
        int filterClass,
        int referenceSource,
        int components
    ) {
        sType(sType);
        pNext(pNext);
        downsampleFactors(downsampleFactors);
        pDownsampledInputPictures(pDownsampledInputPictures);
        filterClass(filterClass);
        referenceSource(referenceSource);
        components(components);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public VkVideoEncodeDownsampledPicturesInfoNV set(VkVideoEncodeDownsampledPicturesInfoNV src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code VkVideoEncodeDownsampledPicturesInfoNV} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static VkVideoEncodeDownsampledPicturesInfoNV malloc() {
        return new VkVideoEncodeDownsampledPicturesInfoNV(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code VkVideoEncodeDownsampledPicturesInfoNV} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static VkVideoEncodeDownsampledPicturesInfoNV calloc() {
        return new VkVideoEncodeDownsampledPicturesInfoNV(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code VkVideoEncodeDownsampledPicturesInfoNV} instance allocated with {@link BufferUtils}. */
    public static VkVideoEncodeDownsampledPicturesInfoNV create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new VkVideoEncodeDownsampledPicturesInfoNV(memAddress(container), container);
    }

    /** Returns a new {@code VkVideoEncodeDownsampledPicturesInfoNV} instance for the specified memory address. */
    public static VkVideoEncodeDownsampledPicturesInfoNV create(long address) {
        return new VkVideoEncodeDownsampledPicturesInfoNV(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable VkVideoEncodeDownsampledPicturesInfoNV createSafe(long address) {
        return address == NULL ? null : new VkVideoEncodeDownsampledPicturesInfoNV(address, null);
    }

    /**
     * Returns a new {@link VkVideoEncodeDownsampledPicturesInfoNV.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkVideoEncodeDownsampledPicturesInfoNV.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link VkVideoEncodeDownsampledPicturesInfoNV.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkVideoEncodeDownsampledPicturesInfoNV.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkVideoEncodeDownsampledPicturesInfoNV.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static VkVideoEncodeDownsampledPicturesInfoNV.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link VkVideoEncodeDownsampledPicturesInfoNV.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static VkVideoEncodeDownsampledPicturesInfoNV.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static VkVideoEncodeDownsampledPicturesInfoNV.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code VkVideoEncodeDownsampledPicturesInfoNV} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static VkVideoEncodeDownsampledPicturesInfoNV malloc(MemoryStack stack) {
        return new VkVideoEncodeDownsampledPicturesInfoNV(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code VkVideoEncodeDownsampledPicturesInfoNV} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static VkVideoEncodeDownsampledPicturesInfoNV calloc(MemoryStack stack) {
        return new VkVideoEncodeDownsampledPicturesInfoNV(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link VkVideoEncodeDownsampledPicturesInfoNV.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkVideoEncodeDownsampledPicturesInfoNV.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkVideoEncodeDownsampledPicturesInfoNV.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkVideoEncodeDownsampledPicturesInfoNV.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #sType() sType}. */
    public static int nsType(long struct) { return memGetInt(struct + VkVideoEncodeDownsampledPicturesInfoNV.STYPE); }
    /** Unsafe version of {@link #pNext() pNext}. */
    public static long npNext(long struct) { return memGetAddress(struct + VkVideoEncodeDownsampledPicturesInfoNV.PNEXT); }
    /** Unsafe version of {@link #downsampleFactors() downsampleFactors}. */
    public static int ndownsampleFactors(long struct) { return memGetInt(struct + VkVideoEncodeDownsampledPicturesInfoNV.DOWNSAMPLEFACTORS); }
    /** Unsafe version of {@link #downsampledInputPictureCount() downsampledInputPictureCount}. */
    public static int ndownsampledInputPictureCount(long struct) { return memGetInt(struct + VkVideoEncodeDownsampledPicturesInfoNV.DOWNSAMPLEDINPUTPICTURECOUNT); }
    /** Unsafe version of {@link #pDownsampledInputPictures() pDownsampledInputPictures}. */
    public static VkVideoPictureResourceInfoKHR.Buffer npDownsampledInputPictures(long struct) { return VkVideoPictureResourceInfoKHR.create(memGetAddress(struct + VkVideoEncodeDownsampledPicturesInfoNV.PDOWNSAMPLEDINPUTPICTURES), ndownsampledInputPictureCount(struct)); }
    /** Unsafe version of {@link #filterClass() filterClass}. */
    public static int nfilterClass(long struct) { return memGetInt(struct + VkVideoEncodeDownsampledPicturesInfoNV.FILTERCLASS); }
    /** Unsafe version of {@link #referenceSource() referenceSource}. */
    public static int nreferenceSource(long struct) { return memGetInt(struct + VkVideoEncodeDownsampledPicturesInfoNV.REFERENCESOURCE); }
    /** Unsafe version of {@link #components() components}. */
    public static int ncomponents(long struct) { return memGetInt(struct + VkVideoEncodeDownsampledPicturesInfoNV.COMPONENTS); }

    /** Unsafe version of {@link #sType(int) sType}. */
    public static void nsType(long struct, int value) { memPutInt(struct + VkVideoEncodeDownsampledPicturesInfoNV.STYPE, value); }
    /** Unsafe version of {@link #pNext(long) pNext}. */
    public static void npNext(long struct, long value) { memPutAddress(struct + VkVideoEncodeDownsampledPicturesInfoNV.PNEXT, value); }
    /** Unsafe version of {@link #downsampleFactors(int) downsampleFactors}. */
    public static void ndownsampleFactors(long struct, int value) { memPutInt(struct + VkVideoEncodeDownsampledPicturesInfoNV.DOWNSAMPLEFACTORS, value); }
    /** Sets the specified value to the {@code downsampledInputPictureCount} field of the specified {@code struct}. */
    public static void ndownsampledInputPictureCount(long struct, int value) { memPutInt(struct + VkVideoEncodeDownsampledPicturesInfoNV.DOWNSAMPLEDINPUTPICTURECOUNT, value); }
    /** Unsafe version of {@link #pDownsampledInputPictures(VkVideoPictureResourceInfoKHR.Buffer) pDownsampledInputPictures}. */
    public static void npDownsampledInputPictures(long struct, VkVideoPictureResourceInfoKHR.Buffer value) {
        memPutAddress(struct + VkVideoEncodeDownsampledPicturesInfoNV.PDOWNSAMPLEDINPUTPICTURES, value.address());
        ndownsampledInputPictureCount(struct, value.remaining());
    }
    /** Unsafe version of {@link #filterClass(int) filterClass}. */
    public static void nfilterClass(long struct, int value) { memPutInt(struct + VkVideoEncodeDownsampledPicturesInfoNV.FILTERCLASS, value); }
    /** Unsafe version of {@link #referenceSource(int) referenceSource}. */
    public static void nreferenceSource(long struct, int value) { memPutInt(struct + VkVideoEncodeDownsampledPicturesInfoNV.REFERENCESOURCE, value); }
    /** Unsafe version of {@link #components(int) components}. */
    public static void ncomponents(long struct, int value) { memPutInt(struct + VkVideoEncodeDownsampledPicturesInfoNV.COMPONENTS, value); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + VkVideoEncodeDownsampledPicturesInfoNV.PDOWNSAMPLEDINPUTPICTURES));
    }

    // -----------------------------------

    /** An array of {@link VkVideoEncodeDownsampledPicturesInfoNV} structs. */
    public static class Buffer extends StructBuffer<VkVideoEncodeDownsampledPicturesInfoNV, Buffer> implements NativeResource {

        private static final VkVideoEncodeDownsampledPicturesInfoNV ELEMENT_FACTORY = VkVideoEncodeDownsampledPicturesInfoNV.create(-1L);

        /**
         * Creates a new {@code VkVideoEncodeDownsampledPicturesInfoNV.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link VkVideoEncodeDownsampledPicturesInfoNV#SIZEOF}, and its mark will be undefined.</p>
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
        protected VkVideoEncodeDownsampledPicturesInfoNV getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code sType} field. */
        public @NativeType("VkStructureType") int sType() { return VkVideoEncodeDownsampledPicturesInfoNV.nsType(address()); }
        /** @return the value of the {@code pNext} field. */
        public @NativeType("void const *") long pNext() { return VkVideoEncodeDownsampledPicturesInfoNV.npNext(address()); }
        /** @return the value of the {@code downsampleFactors} field. */
        public @NativeType("VkVideoEncodeDownsampleFactorFlagsNV") int downsampleFactors() { return VkVideoEncodeDownsampledPicturesInfoNV.ndownsampleFactors(address()); }
        /** @return the value of the {@code downsampledInputPictureCount} field. */
        public @NativeType("uint32_t") int downsampledInputPictureCount() { return VkVideoEncodeDownsampledPicturesInfoNV.ndownsampledInputPictureCount(address()); }
        /** @return a {@link VkVideoPictureResourceInfoKHR.Buffer} view of the struct array pointed to by the {@code pDownsampledInputPictures} field. */
        public @NativeType("VkVideoPictureResourceInfoKHR const *") VkVideoPictureResourceInfoKHR.Buffer pDownsampledInputPictures() { return VkVideoEncodeDownsampledPicturesInfoNV.npDownsampledInputPictures(address()); }
        /** @return the value of the {@code filterClass} field. */
        public @NativeType("VkVideoEncodeDownsamplingFilterClassNV") int filterClass() { return VkVideoEncodeDownsampledPicturesInfoNV.nfilterClass(address()); }
        /** @return the value of the {@code referenceSource} field. */
        public @NativeType("VkVideoEncodeDownsampledReferenceSourceFlagBitsNV") int referenceSource() { return VkVideoEncodeDownsampledPicturesInfoNV.nreferenceSource(address()); }
        /** @return the value of the {@code components} field. */
        public @NativeType("VkVideoEncodeDownsampledPictureComponentFlagsNV") int components() { return VkVideoEncodeDownsampledPicturesInfoNV.ncomponents(address()); }

        /** Sets the specified value to the {@code sType} field. */
        public VkVideoEncodeDownsampledPicturesInfoNV.Buffer sType(@NativeType("VkStructureType") int value) { VkVideoEncodeDownsampledPicturesInfoNV.nsType(address(), value); return this; }
        /** Sets the {@link NVVideoEncodeDownsampledPictures#VK_STRUCTURE_TYPE_VIDEO_ENCODE_DOWNSAMPLED_PICTURES_INFO_NV STRUCTURE_TYPE_VIDEO_ENCODE_DOWNSAMPLED_PICTURES_INFO_NV} value to the {@code sType} field. */
        public VkVideoEncodeDownsampledPicturesInfoNV.Buffer sType$Default() { return sType(NVVideoEncodeDownsampledPictures.VK_STRUCTURE_TYPE_VIDEO_ENCODE_DOWNSAMPLED_PICTURES_INFO_NV); }
        /** Sets the specified value to the {@code pNext} field. */
        public VkVideoEncodeDownsampledPicturesInfoNV.Buffer pNext(@NativeType("void const *") long value) { VkVideoEncodeDownsampledPicturesInfoNV.npNext(address(), value); return this; }
        /** Sets the specified value to the {@code downsampleFactors} field. */
        public VkVideoEncodeDownsampledPicturesInfoNV.Buffer downsampleFactors(@NativeType("VkVideoEncodeDownsampleFactorFlagsNV") int value) { VkVideoEncodeDownsampledPicturesInfoNV.ndownsampleFactors(address(), value); return this; }
        /** Sets the address of the specified {@link VkVideoPictureResourceInfoKHR.Buffer} to the {@code pDownsampledInputPictures} field. */
        public VkVideoEncodeDownsampledPicturesInfoNV.Buffer pDownsampledInputPictures(@NativeType("VkVideoPictureResourceInfoKHR const *") VkVideoPictureResourceInfoKHR.Buffer value) { VkVideoEncodeDownsampledPicturesInfoNV.npDownsampledInputPictures(address(), value); return this; }
        /** Sets the specified value to the {@code filterClass} field. */
        public VkVideoEncodeDownsampledPicturesInfoNV.Buffer filterClass(@NativeType("VkVideoEncodeDownsamplingFilterClassNV") int value) { VkVideoEncodeDownsampledPicturesInfoNV.nfilterClass(address(), value); return this; }
        /** Sets the specified value to the {@code referenceSource} field. */
        public VkVideoEncodeDownsampledPicturesInfoNV.Buffer referenceSource(@NativeType("VkVideoEncodeDownsampledReferenceSourceFlagBitsNV") int value) { VkVideoEncodeDownsampledPicturesInfoNV.nreferenceSource(address(), value); return this; }
        /** Sets the specified value to the {@code components} field. */
        public VkVideoEncodeDownsampledPicturesInfoNV.Buffer components(@NativeType("VkVideoEncodeDownsampledPictureComponentFlagsNV") int value) { VkVideoEncodeDownsampledPicturesInfoNV.ncomponents(address(), value); return this; }

    }

}