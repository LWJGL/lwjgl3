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
 * struct VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV {
 *     VkStructureType sType;
 *     void * pNext;
 *     VkBool32 videoEncodeDownsampledPictures;
 * }}</pre>
 */
public class VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV extends Struct<VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        STYPE,
        PNEXT,
        VIDEOENCODEDOWNSAMPLEDPICTURES;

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
        VIDEOENCODEDOWNSAMPLEDPICTURES = layout.offsetof(2);
    }

    protected VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV create(long address, @Nullable ByteBuffer container) {
        return new VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV(address, container);
    }

    /**
     * Creates a {@code VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code sType} field. */
    public @NativeType("VkStructureType") int sType() { return nsType(address()); }
    /** @return the value of the {@code pNext} field. */
    public @NativeType("void *") long pNext() { return npNext(address()); }
    /** @return the value of the {@code videoEncodeDownsampledPictures} field. */
    public @NativeType("VkBool32") boolean videoEncodeDownsampledPictures() { return nvideoEncodeDownsampledPictures(address()) != 0; }

    /** Sets the specified value to the {@code sType} field. */
    public VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV sType(@NativeType("VkStructureType") int value) { nsType(address(), value); return this; }
    /** Sets the {@link NVVideoEncodeDownsampledPictures#VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_VIDEO_ENCODE_DOWNSAMPLED_PICTURES_FEATURES_NV STRUCTURE_TYPE_PHYSICAL_DEVICE_VIDEO_ENCODE_DOWNSAMPLED_PICTURES_FEATURES_NV} value to the {@code sType} field. */
    public VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV sType$Default() { return sType(NVVideoEncodeDownsampledPictures.VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_VIDEO_ENCODE_DOWNSAMPLED_PICTURES_FEATURES_NV); }
    /** Sets the specified value to the {@code pNext} field. */
    public VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV pNext(@NativeType("void *") long value) { npNext(address(), value); return this; }
    /** Sets the specified value to the {@code videoEncodeDownsampledPictures} field. */
    public VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV videoEncodeDownsampledPictures(@NativeType("VkBool32") boolean value) { nvideoEncodeDownsampledPictures(address(), value ? 1 : 0); return this; }

    /** Initializes this struct with the specified values. */
    public VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV set(
        int sType,
        long pNext,
        boolean videoEncodeDownsampledPictures
    ) {
        sType(sType);
        pNext(pNext);
        videoEncodeDownsampledPictures(videoEncodeDownsampledPictures);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV set(VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV malloc() {
        return new VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV calloc() {
        return new VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV} instance allocated with {@link BufferUtils}. */
    public static VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV(memAddress(container), container);
    }

    /** Returns a new {@code VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV} instance for the specified memory address. */
    public static VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV create(long address) {
        return new VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV createSafe(long address) {
        return address == NULL ? null : new VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV(address, null);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV malloc(MemoryStack stack) {
        return new VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV calloc(MemoryStack stack) {
        return new VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #sType() sType}. */
    public static int nsType(long struct) { return memGetInt(struct + VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV.STYPE); }
    /** Unsafe version of {@link #pNext() pNext}. */
    public static long npNext(long struct) { return memGetAddress(struct + VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV.PNEXT); }
    /** Unsafe version of {@link #videoEncodeDownsampledPictures() videoEncodeDownsampledPictures}. */
    public static int nvideoEncodeDownsampledPictures(long struct) { return memGetInt(struct + VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV.VIDEOENCODEDOWNSAMPLEDPICTURES); }

    /** Unsafe version of {@link #sType(int) sType}. */
    public static void nsType(long struct, int value) { memPutInt(struct + VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV.STYPE, value); }
    /** Unsafe version of {@link #pNext(long) pNext}. */
    public static void npNext(long struct, long value) { memPutAddress(struct + VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV.PNEXT, value); }
    /** Unsafe version of {@link #videoEncodeDownsampledPictures(boolean) videoEncodeDownsampledPictures}. */
    public static void nvideoEncodeDownsampledPictures(long struct, int value) { memPutInt(struct + VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV.VIDEOENCODEDOWNSAMPLEDPICTURES, value); }

    // -----------------------------------

    /** An array of {@link VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV} structs. */
    public static class Buffer extends StructBuffer<VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV, Buffer> implements NativeResource {

        private static final VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV ELEMENT_FACTORY = VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV.create(-1L);

        /**
         * Creates a new {@code VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV#SIZEOF}, and its mark will be undefined.</p>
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
        protected VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code sType} field. */
        public @NativeType("VkStructureType") int sType() { return VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV.nsType(address()); }
        /** @return the value of the {@code pNext} field. */
        public @NativeType("void *") long pNext() { return VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV.npNext(address()); }
        /** @return the value of the {@code videoEncodeDownsampledPictures} field. */
        public @NativeType("VkBool32") boolean videoEncodeDownsampledPictures() { return VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV.nvideoEncodeDownsampledPictures(address()) != 0; }

        /** Sets the specified value to the {@code sType} field. */
        public VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV.Buffer sType(@NativeType("VkStructureType") int value) { VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV.nsType(address(), value); return this; }
        /** Sets the {@link NVVideoEncodeDownsampledPictures#VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_VIDEO_ENCODE_DOWNSAMPLED_PICTURES_FEATURES_NV STRUCTURE_TYPE_PHYSICAL_DEVICE_VIDEO_ENCODE_DOWNSAMPLED_PICTURES_FEATURES_NV} value to the {@code sType} field. */
        public VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV.Buffer sType$Default() { return sType(NVVideoEncodeDownsampledPictures.VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_VIDEO_ENCODE_DOWNSAMPLED_PICTURES_FEATURES_NV); }
        /** Sets the specified value to the {@code pNext} field. */
        public VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV.Buffer pNext(@NativeType("void *") long value) { VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV.npNext(address(), value); return this; }
        /** Sets the specified value to the {@code videoEncodeDownsampledPictures} field. */
        public VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV.Buffer videoEncodeDownsampledPictures(@NativeType("VkBool32") boolean value) { VkPhysicalDeviceVideoEncodeDownsampledPicturesFeaturesNV.nvideoEncodeDownsampledPictures(address(), value ? 1 : 0); return this; }

    }

}