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
 * struct VkYcbcrImageMipmapsImageFormatPropertiesNV {
 *     VkStructureType sType;
 *     void * pNext;
 *     VkBool32 multiLevelViews;
 *     VkBool32 multiLevelYcbcrConversion;
 *     VkBool32 preciseLevelDimensions;
 * }}</pre>
 */
public class VkYcbcrImageMipmapsImageFormatPropertiesNV extends Struct<VkYcbcrImageMipmapsImageFormatPropertiesNV> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        STYPE,
        PNEXT,
        MULTILEVELVIEWS,
        MULTILEVELYCBCRCONVERSION,
        PRECISELEVELDIMENSIONS;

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
        MULTILEVELVIEWS = layout.offsetof(2);
        MULTILEVELYCBCRCONVERSION = layout.offsetof(3);
        PRECISELEVELDIMENSIONS = layout.offsetof(4);
    }

    protected VkYcbcrImageMipmapsImageFormatPropertiesNV(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected VkYcbcrImageMipmapsImageFormatPropertiesNV create(long address, @Nullable ByteBuffer container) {
        return new VkYcbcrImageMipmapsImageFormatPropertiesNV(address, container);
    }

    /**
     * Creates a {@code VkYcbcrImageMipmapsImageFormatPropertiesNV} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public VkYcbcrImageMipmapsImageFormatPropertiesNV(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code sType} field. */
    public @NativeType("VkStructureType") int sType() { return nsType(address()); }
    /** @return the value of the {@code pNext} field. */
    public @NativeType("void *") long pNext() { return npNext(address()); }
    /** @return the value of the {@code multiLevelViews} field. */
    public @NativeType("VkBool32") boolean multiLevelViews() { return nmultiLevelViews(address()) != 0; }
    /** @return the value of the {@code multiLevelYcbcrConversion} field. */
    public @NativeType("VkBool32") boolean multiLevelYcbcrConversion() { return nmultiLevelYcbcrConversion(address()) != 0; }
    /** @return the value of the {@code preciseLevelDimensions} field. */
    public @NativeType("VkBool32") boolean preciseLevelDimensions() { return npreciseLevelDimensions(address()) != 0; }

    /** Sets the specified value to the {@code sType} field. */
    public VkYcbcrImageMipmapsImageFormatPropertiesNV sType(@NativeType("VkStructureType") int value) { nsType(address(), value); return this; }
    /** Sets the {@link NVYcbcrImageMipmaps#VK_STRUCTURE_TYPE_YCBCR_IMAGE_MIPMAPS_IMAGE_FORMAT_PROPERTIES_NV STRUCTURE_TYPE_YCBCR_IMAGE_MIPMAPS_IMAGE_FORMAT_PROPERTIES_NV} value to the {@code sType} field. */
    public VkYcbcrImageMipmapsImageFormatPropertiesNV sType$Default() { return sType(NVYcbcrImageMipmaps.VK_STRUCTURE_TYPE_YCBCR_IMAGE_MIPMAPS_IMAGE_FORMAT_PROPERTIES_NV); }
    /** Sets the specified value to the {@code pNext} field. */
    public VkYcbcrImageMipmapsImageFormatPropertiesNV pNext(@NativeType("void *") long value) { npNext(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public VkYcbcrImageMipmapsImageFormatPropertiesNV set(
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
    public VkYcbcrImageMipmapsImageFormatPropertiesNV set(VkYcbcrImageMipmapsImageFormatPropertiesNV src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code VkYcbcrImageMipmapsImageFormatPropertiesNV} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static VkYcbcrImageMipmapsImageFormatPropertiesNV malloc() {
        return new VkYcbcrImageMipmapsImageFormatPropertiesNV(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code VkYcbcrImageMipmapsImageFormatPropertiesNV} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static VkYcbcrImageMipmapsImageFormatPropertiesNV calloc() {
        return new VkYcbcrImageMipmapsImageFormatPropertiesNV(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code VkYcbcrImageMipmapsImageFormatPropertiesNV} instance allocated with {@link BufferUtils}. */
    public static VkYcbcrImageMipmapsImageFormatPropertiesNV create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new VkYcbcrImageMipmapsImageFormatPropertiesNV(memAddress(container), container);
    }

    /** Returns a new {@code VkYcbcrImageMipmapsImageFormatPropertiesNV} instance for the specified memory address. */
    public static VkYcbcrImageMipmapsImageFormatPropertiesNV create(long address) {
        return new VkYcbcrImageMipmapsImageFormatPropertiesNV(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable VkYcbcrImageMipmapsImageFormatPropertiesNV createSafe(long address) {
        return address == NULL ? null : new VkYcbcrImageMipmapsImageFormatPropertiesNV(address, null);
    }

    /**
     * Returns a new {@link VkYcbcrImageMipmapsImageFormatPropertiesNV.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkYcbcrImageMipmapsImageFormatPropertiesNV.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link VkYcbcrImageMipmapsImageFormatPropertiesNV.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkYcbcrImageMipmapsImageFormatPropertiesNV.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkYcbcrImageMipmapsImageFormatPropertiesNV.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static VkYcbcrImageMipmapsImageFormatPropertiesNV.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link VkYcbcrImageMipmapsImageFormatPropertiesNV.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static VkYcbcrImageMipmapsImageFormatPropertiesNV.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static VkYcbcrImageMipmapsImageFormatPropertiesNV.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code VkYcbcrImageMipmapsImageFormatPropertiesNV} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static VkYcbcrImageMipmapsImageFormatPropertiesNV malloc(MemoryStack stack) {
        return new VkYcbcrImageMipmapsImageFormatPropertiesNV(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code VkYcbcrImageMipmapsImageFormatPropertiesNV} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static VkYcbcrImageMipmapsImageFormatPropertiesNV calloc(MemoryStack stack) {
        return new VkYcbcrImageMipmapsImageFormatPropertiesNV(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link VkYcbcrImageMipmapsImageFormatPropertiesNV.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkYcbcrImageMipmapsImageFormatPropertiesNV.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkYcbcrImageMipmapsImageFormatPropertiesNV.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkYcbcrImageMipmapsImageFormatPropertiesNV.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #sType() sType}. */
    public static int nsType(long struct) { return memGetInt(struct + VkYcbcrImageMipmapsImageFormatPropertiesNV.STYPE); }
    /** Unsafe version of {@link #pNext() pNext}. */
    public static long npNext(long struct) { return memGetAddress(struct + VkYcbcrImageMipmapsImageFormatPropertiesNV.PNEXT); }
    /** Unsafe version of {@link #multiLevelViews() multiLevelViews}. */
    public static int nmultiLevelViews(long struct) { return memGetInt(struct + VkYcbcrImageMipmapsImageFormatPropertiesNV.MULTILEVELVIEWS); }
    /** Unsafe version of {@link #multiLevelYcbcrConversion() multiLevelYcbcrConversion}. */
    public static int nmultiLevelYcbcrConversion(long struct) { return memGetInt(struct + VkYcbcrImageMipmapsImageFormatPropertiesNV.MULTILEVELYCBCRCONVERSION); }
    /** Unsafe version of {@link #preciseLevelDimensions() preciseLevelDimensions}. */
    public static int npreciseLevelDimensions(long struct) { return memGetInt(struct + VkYcbcrImageMipmapsImageFormatPropertiesNV.PRECISELEVELDIMENSIONS); }

    /** Unsafe version of {@link #sType(int) sType}. */
    public static void nsType(long struct, int value) { memPutInt(struct + VkYcbcrImageMipmapsImageFormatPropertiesNV.STYPE, value); }
    /** Unsafe version of {@link #pNext(long) pNext}. */
    public static void npNext(long struct, long value) { memPutAddress(struct + VkYcbcrImageMipmapsImageFormatPropertiesNV.PNEXT, value); }

    // -----------------------------------

    /** An array of {@link VkYcbcrImageMipmapsImageFormatPropertiesNV} structs. */
    public static class Buffer extends StructBuffer<VkYcbcrImageMipmapsImageFormatPropertiesNV, Buffer> implements NativeResource {

        private static final VkYcbcrImageMipmapsImageFormatPropertiesNV ELEMENT_FACTORY = VkYcbcrImageMipmapsImageFormatPropertiesNV.create(-1L);

        /**
         * Creates a new {@code VkYcbcrImageMipmapsImageFormatPropertiesNV.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link VkYcbcrImageMipmapsImageFormatPropertiesNV#SIZEOF}, and its mark will be undefined.</p>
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
        protected VkYcbcrImageMipmapsImageFormatPropertiesNV getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code sType} field. */
        public @NativeType("VkStructureType") int sType() { return VkYcbcrImageMipmapsImageFormatPropertiesNV.nsType(address()); }
        /** @return the value of the {@code pNext} field. */
        public @NativeType("void *") long pNext() { return VkYcbcrImageMipmapsImageFormatPropertiesNV.npNext(address()); }
        /** @return the value of the {@code multiLevelViews} field. */
        public @NativeType("VkBool32") boolean multiLevelViews() { return VkYcbcrImageMipmapsImageFormatPropertiesNV.nmultiLevelViews(address()) != 0; }
        /** @return the value of the {@code multiLevelYcbcrConversion} field. */
        public @NativeType("VkBool32") boolean multiLevelYcbcrConversion() { return VkYcbcrImageMipmapsImageFormatPropertiesNV.nmultiLevelYcbcrConversion(address()) != 0; }
        /** @return the value of the {@code preciseLevelDimensions} field. */
        public @NativeType("VkBool32") boolean preciseLevelDimensions() { return VkYcbcrImageMipmapsImageFormatPropertiesNV.npreciseLevelDimensions(address()) != 0; }

        /** Sets the specified value to the {@code sType} field. */
        public VkYcbcrImageMipmapsImageFormatPropertiesNV.Buffer sType(@NativeType("VkStructureType") int value) { VkYcbcrImageMipmapsImageFormatPropertiesNV.nsType(address(), value); return this; }
        /** Sets the {@link NVYcbcrImageMipmaps#VK_STRUCTURE_TYPE_YCBCR_IMAGE_MIPMAPS_IMAGE_FORMAT_PROPERTIES_NV STRUCTURE_TYPE_YCBCR_IMAGE_MIPMAPS_IMAGE_FORMAT_PROPERTIES_NV} value to the {@code sType} field. */
        public VkYcbcrImageMipmapsImageFormatPropertiesNV.Buffer sType$Default() { return sType(NVYcbcrImageMipmaps.VK_STRUCTURE_TYPE_YCBCR_IMAGE_MIPMAPS_IMAGE_FORMAT_PROPERTIES_NV); }
        /** Sets the specified value to the {@code pNext} field. */
        public VkYcbcrImageMipmapsImageFormatPropertiesNV.Buffer pNext(@NativeType("void *") long value) { VkYcbcrImageMipmapsImageFormatPropertiesNV.npNext(address(), value); return this; }

    }

}