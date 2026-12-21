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
 * struct VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV {
 *     VkStructureType sType;
 *     void * pNext;
 *     VkBool32 prefersDownsampledPictures;
 *     VkVideoEncodeDownsampledReferenceSourceFlagBitsNV preferredReferenceSource;
 *     VkVideoEncodeDownsampleFactorFlagsNV usedDownsampleFactors;
 * }}</pre>
 */
public class VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV extends Struct<VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        STYPE,
        PNEXT,
        PREFERSDOWNSAMPLEDPICTURES,
        PREFERREDREFERENCESOURCE,
        USEDDOWNSAMPLEFACTORS;

    static {
        var layout = __struct(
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
        PREFERSDOWNSAMPLEDPICTURES = layout.offsetof(2);
        PREFERREDREFERENCESOURCE = layout.offsetof(3);
        USEDDOWNSAMPLEFACTORS = layout.offsetof(4);
    }

    protected VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV create(long address, @Nullable ByteBuffer container) {
        return new VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV(address, container);
    }

    /**
     * Creates a {@code VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code sType} field. */
    public @NativeType("VkStructureType") int sType() { return nsType(address()); }
    /** @return the value of the {@code pNext} field. */
    public @NativeType("void *") long pNext() { return npNext(address()); }
    /** @return the value of the {@code prefersDownsampledPictures} field. */
    public @NativeType("VkBool32") boolean prefersDownsampledPictures() { return nprefersDownsampledPictures(address()) != 0; }
    /** @return the value of the {@code preferredReferenceSource} field. */
    public @NativeType("VkVideoEncodeDownsampledReferenceSourceFlagBitsNV") int preferredReferenceSource() { return npreferredReferenceSource(address()); }
    /** @return the value of the {@code usedDownsampleFactors} field. */
    public @NativeType("VkVideoEncodeDownsampleFactorFlagsNV") int usedDownsampleFactors() { return nusedDownsampleFactors(address()); }

    /** Sets the specified value to the {@code sType} field. */
    public VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV sType(@NativeType("VkStructureType") int value) { nsType(address(), value); return this; }
    /** Sets the {@link NVVideoEncodeDownsampledPictures#VK_STRUCTURE_TYPE_VIDEO_ENCODE_QUALITY_LEVEL_DOWNSAMPLED_PICTURES_PROPERTIES_NV STRUCTURE_TYPE_VIDEO_ENCODE_QUALITY_LEVEL_DOWNSAMPLED_PICTURES_PROPERTIES_NV} value to the {@code sType} field. */
    public VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV sType$Default() { return sType(NVVideoEncodeDownsampledPictures.VK_STRUCTURE_TYPE_VIDEO_ENCODE_QUALITY_LEVEL_DOWNSAMPLED_PICTURES_PROPERTIES_NV); }
    /** Sets the specified value to the {@code pNext} field. */
    public VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV pNext(@NativeType("void *") long value) { npNext(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV set(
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
    public VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV set(VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV malloc() {
        return new VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV calloc() {
        return new VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV} instance allocated with {@link BufferUtils}. */
    public static VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV(memAddress(container), container);
    }

    /** Returns a new {@code VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV} instance for the specified memory address. */
    public static VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV create(long address) {
        return new VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV createSafe(long address) {
        return address == NULL ? null : new VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV(address, null);
    }

    /**
     * Returns a new {@link VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV malloc(MemoryStack stack) {
        return new VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV calloc(MemoryStack stack) {
        return new VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #sType() sType}. */
    public static int nsType(long struct) { return memGetInt(struct + VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV.STYPE); }
    /** Unsafe version of {@link #pNext() pNext}. */
    public static long npNext(long struct) { return memGetAddress(struct + VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV.PNEXT); }
    /** Unsafe version of {@link #prefersDownsampledPictures() prefersDownsampledPictures}. */
    public static int nprefersDownsampledPictures(long struct) { return memGetInt(struct + VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV.PREFERSDOWNSAMPLEDPICTURES); }
    /** Unsafe version of {@link #preferredReferenceSource() preferredReferenceSource}. */
    public static int npreferredReferenceSource(long struct) { return memGetInt(struct + VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV.PREFERREDREFERENCESOURCE); }
    /** Unsafe version of {@link #usedDownsampleFactors() usedDownsampleFactors}. */
    public static int nusedDownsampleFactors(long struct) { return memGetInt(struct + VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV.USEDDOWNSAMPLEFACTORS); }

    /** Unsafe version of {@link #sType(int) sType}. */
    public static void nsType(long struct, int value) { memPutInt(struct + VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV.STYPE, value); }
    /** Unsafe version of {@link #pNext(long) pNext}. */
    public static void npNext(long struct, long value) { memPutAddress(struct + VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV.PNEXT, value); }

    // -----------------------------------

    /** An array of {@link VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV} structs. */
    public static class Buffer extends StructBuffer<VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV, Buffer> implements NativeResource {

        private static final VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV ELEMENT_FACTORY = VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV.create(-1L);

        /**
         * Creates a new {@code VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV#SIZEOF}, and its mark will be undefined.</p>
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
        protected VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code sType} field. */
        public @NativeType("VkStructureType") int sType() { return VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV.nsType(address()); }
        /** @return the value of the {@code pNext} field. */
        public @NativeType("void *") long pNext() { return VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV.npNext(address()); }
        /** @return the value of the {@code prefersDownsampledPictures} field. */
        public @NativeType("VkBool32") boolean prefersDownsampledPictures() { return VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV.nprefersDownsampledPictures(address()) != 0; }
        /** @return the value of the {@code preferredReferenceSource} field. */
        public @NativeType("VkVideoEncodeDownsampledReferenceSourceFlagBitsNV") int preferredReferenceSource() { return VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV.npreferredReferenceSource(address()); }
        /** @return the value of the {@code usedDownsampleFactors} field. */
        public @NativeType("VkVideoEncodeDownsampleFactorFlagsNV") int usedDownsampleFactors() { return VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV.nusedDownsampleFactors(address()); }

        /** Sets the specified value to the {@code sType} field. */
        public VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV.Buffer sType(@NativeType("VkStructureType") int value) { VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV.nsType(address(), value); return this; }
        /** Sets the {@link NVVideoEncodeDownsampledPictures#VK_STRUCTURE_TYPE_VIDEO_ENCODE_QUALITY_LEVEL_DOWNSAMPLED_PICTURES_PROPERTIES_NV STRUCTURE_TYPE_VIDEO_ENCODE_QUALITY_LEVEL_DOWNSAMPLED_PICTURES_PROPERTIES_NV} value to the {@code sType} field. */
        public VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV.Buffer sType$Default() { return sType(NVVideoEncodeDownsampledPictures.VK_STRUCTURE_TYPE_VIDEO_ENCODE_QUALITY_LEVEL_DOWNSAMPLED_PICTURES_PROPERTIES_NV); }
        /** Sets the specified value to the {@code pNext} field. */
        public VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV.Buffer pNext(@NativeType("void *") long value) { VkVideoEncodeQualityLevelDownsampledPicturesPropertiesNV.npNext(address(), value); return this; }

    }

}