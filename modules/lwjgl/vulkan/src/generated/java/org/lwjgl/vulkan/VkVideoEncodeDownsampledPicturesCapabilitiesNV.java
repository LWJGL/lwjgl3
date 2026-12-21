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
 * struct VkVideoEncodeDownsampledPicturesCapabilitiesNV {
 *     VkStructureType sType;
 *     void * pNext;
 *     VkVideoEncodeDownsampledPicturesCapabilityFlagsNV flags;
 *     VkVideoEncodeDownsampledReferenceSourceFlagsNV supportedReferenceSources;
 *     {@link VkExtent2D VkExtent2D} minEncodeInputCodedExtent;
 *     VkVideoEncodeDownsampleFactorFlagsNV supportedDownsampleFactors;
 *     VkVideoEncodeDownsampledPictureComponentFlagsNV requiredComponents;
 *     {@link VkExtent2D VkExtent2D} downsampledPictureGranularity;
 * }</code></pre>
 */
public class VkVideoEncodeDownsampledPicturesCapabilitiesNV extends Struct<VkVideoEncodeDownsampledPicturesCapabilitiesNV> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        STYPE,
        PNEXT,
        FLAGS,
        SUPPORTEDREFERENCESOURCES,
        MINENCODEINPUTCODEDEXTENT,
        SUPPORTEDDOWNSAMPLEFACTORS,
        REQUIREDCOMPONENTS,
        DOWNSAMPLEDPICTUREGRANULARITY;

    static {
        VkExtent2D.createSafe(NULL);

        var layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(4),
            __member(4),
            __member(VkExtent2D.SIZEOF, VkExtent2D.ALIGNOF),
            __member(4),
            __member(4),
            __member(VkExtent2D.SIZEOF, VkExtent2D.ALIGNOF)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        STYPE = layout.offsetof(0);
        PNEXT = layout.offsetof(1);
        FLAGS = layout.offsetof(2);
        SUPPORTEDREFERENCESOURCES = layout.offsetof(3);
        MINENCODEINPUTCODEDEXTENT = layout.offsetof(4);
        SUPPORTEDDOWNSAMPLEFACTORS = layout.offsetof(5);
        REQUIREDCOMPONENTS = layout.offsetof(6);
        DOWNSAMPLEDPICTUREGRANULARITY = layout.offsetof(7);
    }

    protected VkVideoEncodeDownsampledPicturesCapabilitiesNV(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected VkVideoEncodeDownsampledPicturesCapabilitiesNV create(long address, @Nullable ByteBuffer container) {
        return new VkVideoEncodeDownsampledPicturesCapabilitiesNV(address, container);
    }

    /**
     * Creates a {@code VkVideoEncodeDownsampledPicturesCapabilitiesNV} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public VkVideoEncodeDownsampledPicturesCapabilitiesNV(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code sType} field. */
    public @NativeType("VkStructureType") int sType() { return nsType(address()); }
    /** @return the value of the {@code pNext} field. */
    public @NativeType("void *") long pNext() { return npNext(address()); }
    /** @return the value of the {@code flags} field. */
    public @NativeType("VkVideoEncodeDownsampledPicturesCapabilityFlagsNV") int flags() { return nflags(address()); }
    /** @return the value of the {@code supportedReferenceSources} field. */
    public @NativeType("VkVideoEncodeDownsampledReferenceSourceFlagsNV") int supportedReferenceSources() { return nsupportedReferenceSources(address()); }
    /** @return a {@link VkExtent2D} view of the {@code minEncodeInputCodedExtent} field. */
    public VkExtent2D minEncodeInputCodedExtent() { return nminEncodeInputCodedExtent(address()); }
    /** @return the value of the {@code supportedDownsampleFactors} field. */
    public @NativeType("VkVideoEncodeDownsampleFactorFlagsNV") int supportedDownsampleFactors() { return nsupportedDownsampleFactors(address()); }
    /** @return the value of the {@code requiredComponents} field. */
    public @NativeType("VkVideoEncodeDownsampledPictureComponentFlagsNV") int requiredComponents() { return nrequiredComponents(address()); }
    /** @return a {@link VkExtent2D} view of the {@code downsampledPictureGranularity} field. */
    public VkExtent2D downsampledPictureGranularity() { return ndownsampledPictureGranularity(address()); }

    /** Sets the specified value to the {@code sType} field. */
    public VkVideoEncodeDownsampledPicturesCapabilitiesNV sType(@NativeType("VkStructureType") int value) { nsType(address(), value); return this; }
    /** Sets the {@link NVVideoEncodeDownsampledPictures#VK_STRUCTURE_TYPE_VIDEO_ENCODE_DOWNSAMPLED_PICTURES_CAPABILITIES_NV STRUCTURE_TYPE_VIDEO_ENCODE_DOWNSAMPLED_PICTURES_CAPABILITIES_NV} value to the {@code sType} field. */
    public VkVideoEncodeDownsampledPicturesCapabilitiesNV sType$Default() { return sType(NVVideoEncodeDownsampledPictures.VK_STRUCTURE_TYPE_VIDEO_ENCODE_DOWNSAMPLED_PICTURES_CAPABILITIES_NV); }
    /** Sets the specified value to the {@code pNext} field. */
    public VkVideoEncodeDownsampledPicturesCapabilitiesNV pNext(@NativeType("void *") long value) { npNext(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public VkVideoEncodeDownsampledPicturesCapabilitiesNV set(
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
    public VkVideoEncodeDownsampledPicturesCapabilitiesNV set(VkVideoEncodeDownsampledPicturesCapabilitiesNV src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code VkVideoEncodeDownsampledPicturesCapabilitiesNV} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static VkVideoEncodeDownsampledPicturesCapabilitiesNV malloc() {
        return new VkVideoEncodeDownsampledPicturesCapabilitiesNV(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code VkVideoEncodeDownsampledPicturesCapabilitiesNV} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static VkVideoEncodeDownsampledPicturesCapabilitiesNV calloc() {
        return new VkVideoEncodeDownsampledPicturesCapabilitiesNV(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code VkVideoEncodeDownsampledPicturesCapabilitiesNV} instance allocated with {@link BufferUtils}. */
    public static VkVideoEncodeDownsampledPicturesCapabilitiesNV create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new VkVideoEncodeDownsampledPicturesCapabilitiesNV(memAddress(container), container);
    }

    /** Returns a new {@code VkVideoEncodeDownsampledPicturesCapabilitiesNV} instance for the specified memory address. */
    public static VkVideoEncodeDownsampledPicturesCapabilitiesNV create(long address) {
        return new VkVideoEncodeDownsampledPicturesCapabilitiesNV(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable VkVideoEncodeDownsampledPicturesCapabilitiesNV createSafe(long address) {
        return address == NULL ? null : new VkVideoEncodeDownsampledPicturesCapabilitiesNV(address, null);
    }

    /**
     * Returns a new {@link VkVideoEncodeDownsampledPicturesCapabilitiesNV.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkVideoEncodeDownsampledPicturesCapabilitiesNV.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link VkVideoEncodeDownsampledPicturesCapabilitiesNV.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkVideoEncodeDownsampledPicturesCapabilitiesNV.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkVideoEncodeDownsampledPicturesCapabilitiesNV.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static VkVideoEncodeDownsampledPicturesCapabilitiesNV.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link VkVideoEncodeDownsampledPicturesCapabilitiesNV.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static VkVideoEncodeDownsampledPicturesCapabilitiesNV.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static VkVideoEncodeDownsampledPicturesCapabilitiesNV.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code VkVideoEncodeDownsampledPicturesCapabilitiesNV} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static VkVideoEncodeDownsampledPicturesCapabilitiesNV malloc(MemoryStack stack) {
        return new VkVideoEncodeDownsampledPicturesCapabilitiesNV(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code VkVideoEncodeDownsampledPicturesCapabilitiesNV} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static VkVideoEncodeDownsampledPicturesCapabilitiesNV calloc(MemoryStack stack) {
        return new VkVideoEncodeDownsampledPicturesCapabilitiesNV(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link VkVideoEncodeDownsampledPicturesCapabilitiesNV.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkVideoEncodeDownsampledPicturesCapabilitiesNV.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkVideoEncodeDownsampledPicturesCapabilitiesNV.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkVideoEncodeDownsampledPicturesCapabilitiesNV.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #sType() sType}. */
    public static int nsType(long struct) { return memGetInt(struct + VkVideoEncodeDownsampledPicturesCapabilitiesNV.STYPE); }
    /** Unsafe version of {@link #pNext() pNext}. */
    public static long npNext(long struct) { return memGetAddress(struct + VkVideoEncodeDownsampledPicturesCapabilitiesNV.PNEXT); }
    /** Unsafe version of {@link #flags() flags}. */
    public static int nflags(long struct) { return memGetInt(struct + VkVideoEncodeDownsampledPicturesCapabilitiesNV.FLAGS); }
    /** Unsafe version of {@link #supportedReferenceSources() supportedReferenceSources}. */
    public static int nsupportedReferenceSources(long struct) { return memGetInt(struct + VkVideoEncodeDownsampledPicturesCapabilitiesNV.SUPPORTEDREFERENCESOURCES); }
    /** Unsafe version of {@link #minEncodeInputCodedExtent() minEncodeInputCodedExtent}. */
    public static VkExtent2D nminEncodeInputCodedExtent(long struct) { return VkExtent2D.create(struct + VkVideoEncodeDownsampledPicturesCapabilitiesNV.MINENCODEINPUTCODEDEXTENT); }
    /** Unsafe version of {@link #supportedDownsampleFactors() supportedDownsampleFactors}. */
    public static int nsupportedDownsampleFactors(long struct) { return memGetInt(struct + VkVideoEncodeDownsampledPicturesCapabilitiesNV.SUPPORTEDDOWNSAMPLEFACTORS); }
    /** Unsafe version of {@link #requiredComponents() requiredComponents}. */
    public static int nrequiredComponents(long struct) { return memGetInt(struct + VkVideoEncodeDownsampledPicturesCapabilitiesNV.REQUIREDCOMPONENTS); }
    /** Unsafe version of {@link #downsampledPictureGranularity() downsampledPictureGranularity}. */
    public static VkExtent2D ndownsampledPictureGranularity(long struct) { return VkExtent2D.create(struct + VkVideoEncodeDownsampledPicturesCapabilitiesNV.DOWNSAMPLEDPICTUREGRANULARITY); }

    /** Unsafe version of {@link #sType(int) sType}. */
    public static void nsType(long struct, int value) { memPutInt(struct + VkVideoEncodeDownsampledPicturesCapabilitiesNV.STYPE, value); }
    /** Unsafe version of {@link #pNext(long) pNext}. */
    public static void npNext(long struct, long value) { memPutAddress(struct + VkVideoEncodeDownsampledPicturesCapabilitiesNV.PNEXT, value); }

    // -----------------------------------

    /** An array of {@link VkVideoEncodeDownsampledPicturesCapabilitiesNV} structs. */
    public static class Buffer extends StructBuffer<VkVideoEncodeDownsampledPicturesCapabilitiesNV, Buffer> implements NativeResource {

        private static final VkVideoEncodeDownsampledPicturesCapabilitiesNV ELEMENT_FACTORY = VkVideoEncodeDownsampledPicturesCapabilitiesNV.create(-1L);

        /**
         * Creates a new {@code VkVideoEncodeDownsampledPicturesCapabilitiesNV.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link VkVideoEncodeDownsampledPicturesCapabilitiesNV#SIZEOF}, and its mark will be undefined.</p>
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
        protected VkVideoEncodeDownsampledPicturesCapabilitiesNV getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code sType} field. */
        public @NativeType("VkStructureType") int sType() { return VkVideoEncodeDownsampledPicturesCapabilitiesNV.nsType(address()); }
        /** @return the value of the {@code pNext} field. */
        public @NativeType("void *") long pNext() { return VkVideoEncodeDownsampledPicturesCapabilitiesNV.npNext(address()); }
        /** @return the value of the {@code flags} field. */
        public @NativeType("VkVideoEncodeDownsampledPicturesCapabilityFlagsNV") int flags() { return VkVideoEncodeDownsampledPicturesCapabilitiesNV.nflags(address()); }
        /** @return the value of the {@code supportedReferenceSources} field. */
        public @NativeType("VkVideoEncodeDownsampledReferenceSourceFlagsNV") int supportedReferenceSources() { return VkVideoEncodeDownsampledPicturesCapabilitiesNV.nsupportedReferenceSources(address()); }
        /** @return a {@link VkExtent2D} view of the {@code minEncodeInputCodedExtent} field. */
        public VkExtent2D minEncodeInputCodedExtent() { return VkVideoEncodeDownsampledPicturesCapabilitiesNV.nminEncodeInputCodedExtent(address()); }
        /** @return the value of the {@code supportedDownsampleFactors} field. */
        public @NativeType("VkVideoEncodeDownsampleFactorFlagsNV") int supportedDownsampleFactors() { return VkVideoEncodeDownsampledPicturesCapabilitiesNV.nsupportedDownsampleFactors(address()); }
        /** @return the value of the {@code requiredComponents} field. */
        public @NativeType("VkVideoEncodeDownsampledPictureComponentFlagsNV") int requiredComponents() { return VkVideoEncodeDownsampledPicturesCapabilitiesNV.nrequiredComponents(address()); }
        /** @return a {@link VkExtent2D} view of the {@code downsampledPictureGranularity} field. */
        public VkExtent2D downsampledPictureGranularity() { return VkVideoEncodeDownsampledPicturesCapabilitiesNV.ndownsampledPictureGranularity(address()); }

        /** Sets the specified value to the {@code sType} field. */
        public VkVideoEncodeDownsampledPicturesCapabilitiesNV.Buffer sType(@NativeType("VkStructureType") int value) { VkVideoEncodeDownsampledPicturesCapabilitiesNV.nsType(address(), value); return this; }
        /** Sets the {@link NVVideoEncodeDownsampledPictures#VK_STRUCTURE_TYPE_VIDEO_ENCODE_DOWNSAMPLED_PICTURES_CAPABILITIES_NV STRUCTURE_TYPE_VIDEO_ENCODE_DOWNSAMPLED_PICTURES_CAPABILITIES_NV} value to the {@code sType} field. */
        public VkVideoEncodeDownsampledPicturesCapabilitiesNV.Buffer sType$Default() { return sType(NVVideoEncodeDownsampledPictures.VK_STRUCTURE_TYPE_VIDEO_ENCODE_DOWNSAMPLED_PICTURES_CAPABILITIES_NV); }
        /** Sets the specified value to the {@code pNext} field. */
        public VkVideoEncodeDownsampledPicturesCapabilitiesNV.Buffer pNext(@NativeType("void *") long value) { VkVideoEncodeDownsampledPicturesCapabilitiesNV.npNext(address(), value); return this; }

    }

}