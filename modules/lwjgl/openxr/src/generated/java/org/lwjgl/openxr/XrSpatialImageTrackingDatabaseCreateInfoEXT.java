/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.MemoryStack.*;

/**
 * <pre><code>
 * struct XrSpatialImageTrackingDatabaseCreateInfoEXT {
 *     XrStructureType type;
 *     void const * next;
 *     uint32_t spatialReferenceImageCount;
 *     {@link XrSpatialReferenceImageEXT XrSpatialReferenceImageEXT} const * spatialReferenceImages;
 * }</code></pre>
 */
public class XrSpatialImageTrackingDatabaseCreateInfoEXT extends Struct<XrSpatialImageTrackingDatabaseCreateInfoEXT> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        SPATIALREFERENCEIMAGECOUNT,
        SPATIALREFERENCEIMAGES;

    static {
        Layout layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(4),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        NEXT = layout.offsetof(1);
        SPATIALREFERENCEIMAGECOUNT = layout.offsetof(2);
        SPATIALREFERENCEIMAGES = layout.offsetof(3);
    }

    protected XrSpatialImageTrackingDatabaseCreateInfoEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrSpatialImageTrackingDatabaseCreateInfoEXT create(long address, @Nullable ByteBuffer container) {
        return new XrSpatialImageTrackingDatabaseCreateInfoEXT(address, container);
    }

    /**
     * Creates a {@code XrSpatialImageTrackingDatabaseCreateInfoEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrSpatialImageTrackingDatabaseCreateInfoEXT(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code type} field. */
    @NativeType("XrStructureType")
    public int type() { return ntype(address()); }
    /** @return the value of the {@code next} field. */
    @NativeType("void const *")
    public long next() { return nnext(address()); }
    /** @return the value of the {@code spatialReferenceImageCount} field. */
    @NativeType("uint32_t")
    public int spatialReferenceImageCount() { return nspatialReferenceImageCount(address()); }
    /** @return a {@link XrSpatialReferenceImageEXT.Buffer} view of the struct array pointed to by the {@code spatialReferenceImages} field. */
    @NativeType("XrSpatialReferenceImageEXT const *")
    public XrSpatialReferenceImageEXT.Buffer spatialReferenceImages() { return nspatialReferenceImages(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrSpatialImageTrackingDatabaseCreateInfoEXT type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link EXTSpatialImageTracking#XR_TYPE_SPATIAL_IMAGE_TRACKING_DATABASE_CREATE_INFO_EXT TYPE_SPATIAL_IMAGE_TRACKING_DATABASE_CREATE_INFO_EXT} value to the {@code type} field. */
    public XrSpatialImageTrackingDatabaseCreateInfoEXT type$Default() { return type(EXTSpatialImageTracking.XR_TYPE_SPATIAL_IMAGE_TRACKING_DATABASE_CREATE_INFO_EXT); }
    /** Sets the specified value to the {@code next} field. */
    public XrSpatialImageTrackingDatabaseCreateInfoEXT next(@NativeType("void const *") long value) { nnext(address(), value); return this; }
    /** Prepends the specified {@link XrSpatialImageSizeEXT} value to the {@code next} chain. */
    public XrSpatialImageTrackingDatabaseCreateInfoEXT next(XrSpatialImageSizeEXT value) { return this.next(value.next(this.next()).address()); }
    /** Prepends the specified {@link XrSpatialImageStaticOptimizationEXT} value to the {@code next} chain. */
    public XrSpatialImageTrackingDatabaseCreateInfoEXT next(XrSpatialImageStaticOptimizationEXT value) { return this.next(value.next(this.next()).address()); }
    /** Sets the address of the specified {@link XrSpatialReferenceImageEXT.Buffer} to the {@code spatialReferenceImages} field. */
    public XrSpatialImageTrackingDatabaseCreateInfoEXT spatialReferenceImages(@NativeType("XrSpatialReferenceImageEXT const *") XrSpatialReferenceImageEXT.Buffer value) { nspatialReferenceImages(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrSpatialImageTrackingDatabaseCreateInfoEXT set(
        int type,
        long next,
        XrSpatialReferenceImageEXT.Buffer spatialReferenceImages
    ) {
        type(type);
        next(next);
        spatialReferenceImages(spatialReferenceImages);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrSpatialImageTrackingDatabaseCreateInfoEXT set(XrSpatialImageTrackingDatabaseCreateInfoEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrSpatialImageTrackingDatabaseCreateInfoEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrSpatialImageTrackingDatabaseCreateInfoEXT malloc() {
        return new XrSpatialImageTrackingDatabaseCreateInfoEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialImageTrackingDatabaseCreateInfoEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrSpatialImageTrackingDatabaseCreateInfoEXT calloc() {
        return new XrSpatialImageTrackingDatabaseCreateInfoEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialImageTrackingDatabaseCreateInfoEXT} instance allocated with {@link BufferUtils}. */
    public static XrSpatialImageTrackingDatabaseCreateInfoEXT create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrSpatialImageTrackingDatabaseCreateInfoEXT(memAddress(container), container);
    }

    /** Returns a new {@code XrSpatialImageTrackingDatabaseCreateInfoEXT} instance for the specified memory address. */
    public static XrSpatialImageTrackingDatabaseCreateInfoEXT create(long address) {
        return new XrSpatialImageTrackingDatabaseCreateInfoEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrSpatialImageTrackingDatabaseCreateInfoEXT createSafe(long address) {
        return address == NULL ? null : new XrSpatialImageTrackingDatabaseCreateInfoEXT(address, null);
    }

    /**
     * Returns a new {@link XrSpatialImageTrackingDatabaseCreateInfoEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialImageTrackingDatabaseCreateInfoEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrSpatialImageTrackingDatabaseCreateInfoEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialImageTrackingDatabaseCreateInfoEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialImageTrackingDatabaseCreateInfoEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialImageTrackingDatabaseCreateInfoEXT.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrSpatialImageTrackingDatabaseCreateInfoEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrSpatialImageTrackingDatabaseCreateInfoEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrSpatialImageTrackingDatabaseCreateInfoEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrSpatialImageTrackingDatabaseCreateInfoEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialImageTrackingDatabaseCreateInfoEXT malloc(MemoryStack stack) {
        return new XrSpatialImageTrackingDatabaseCreateInfoEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrSpatialImageTrackingDatabaseCreateInfoEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialImageTrackingDatabaseCreateInfoEXT calloc(MemoryStack stack) {
        return new XrSpatialImageTrackingDatabaseCreateInfoEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrSpatialImageTrackingDatabaseCreateInfoEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialImageTrackingDatabaseCreateInfoEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialImageTrackingDatabaseCreateInfoEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialImageTrackingDatabaseCreateInfoEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrSpatialImageTrackingDatabaseCreateInfoEXT.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrSpatialImageTrackingDatabaseCreateInfoEXT.NEXT); }
    /** Unsafe version of {@link #spatialReferenceImageCount}. */
    public static int nspatialReferenceImageCount(long struct) { return memGetInt(struct + XrSpatialImageTrackingDatabaseCreateInfoEXT.SPATIALREFERENCEIMAGECOUNT); }
    /** Unsafe version of {@link #spatialReferenceImages}. */
    public static XrSpatialReferenceImageEXT.Buffer nspatialReferenceImages(long struct) { return XrSpatialReferenceImageEXT.create(memGetAddress(struct + XrSpatialImageTrackingDatabaseCreateInfoEXT.SPATIALREFERENCEIMAGES), nspatialReferenceImageCount(struct)); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrSpatialImageTrackingDatabaseCreateInfoEXT.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrSpatialImageTrackingDatabaseCreateInfoEXT.NEXT, value); }
    /** Sets the specified value to the {@code spatialReferenceImageCount} field of the specified {@code struct}. */
    public static void nspatialReferenceImageCount(long struct, int value) { memPutInt(struct + XrSpatialImageTrackingDatabaseCreateInfoEXT.SPATIALREFERENCEIMAGECOUNT, value); }
    /** Unsafe version of {@link #spatialReferenceImages(XrSpatialReferenceImageEXT.Buffer) spatialReferenceImages}. */
    public static void nspatialReferenceImages(long struct, XrSpatialReferenceImageEXT.Buffer value) { memPutAddress(struct + XrSpatialImageTrackingDatabaseCreateInfoEXT.SPATIALREFERENCEIMAGES, value.address()); nspatialReferenceImageCount(struct, value.remaining()); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        int spatialReferenceImageCount = nspatialReferenceImageCount(struct);
        long spatialReferenceImages = memGetAddress(struct + XrSpatialImageTrackingDatabaseCreateInfoEXT.SPATIALREFERENCEIMAGES);
        check(spatialReferenceImages);
        validate(spatialReferenceImages, spatialReferenceImageCount, XrSpatialReferenceImageEXT.SIZEOF, XrSpatialReferenceImageEXT::validate);
    }

    // -----------------------------------

    /** An array of {@link XrSpatialImageTrackingDatabaseCreateInfoEXT} structs. */
    public static class Buffer extends StructBuffer<XrSpatialImageTrackingDatabaseCreateInfoEXT, Buffer> implements NativeResource {

        private static final XrSpatialImageTrackingDatabaseCreateInfoEXT ELEMENT_FACTORY = XrSpatialImageTrackingDatabaseCreateInfoEXT.create(-1L);

        /**
         * Creates a new {@code XrSpatialImageTrackingDatabaseCreateInfoEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrSpatialImageTrackingDatabaseCreateInfoEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrSpatialImageTrackingDatabaseCreateInfoEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrSpatialImageTrackingDatabaseCreateInfoEXT.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void const *")
        public long next() { return XrSpatialImageTrackingDatabaseCreateInfoEXT.nnext(address()); }
        /** @return the value of the {@code spatialReferenceImageCount} field. */
        @NativeType("uint32_t")
        public int spatialReferenceImageCount() { return XrSpatialImageTrackingDatabaseCreateInfoEXT.nspatialReferenceImageCount(address()); }
        /** @return a {@link XrSpatialReferenceImageEXT.Buffer} view of the struct array pointed to by the {@code spatialReferenceImages} field. */
        @NativeType("XrSpatialReferenceImageEXT const *")
        public XrSpatialReferenceImageEXT.Buffer spatialReferenceImages() { return XrSpatialImageTrackingDatabaseCreateInfoEXT.nspatialReferenceImages(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrSpatialImageTrackingDatabaseCreateInfoEXT.Buffer type(@NativeType("XrStructureType") int value) { XrSpatialImageTrackingDatabaseCreateInfoEXT.ntype(address(), value); return this; }
        /** Sets the {@link EXTSpatialImageTracking#XR_TYPE_SPATIAL_IMAGE_TRACKING_DATABASE_CREATE_INFO_EXT TYPE_SPATIAL_IMAGE_TRACKING_DATABASE_CREATE_INFO_EXT} value to the {@code type} field. */
        public XrSpatialImageTrackingDatabaseCreateInfoEXT.Buffer type$Default() { return type(EXTSpatialImageTracking.XR_TYPE_SPATIAL_IMAGE_TRACKING_DATABASE_CREATE_INFO_EXT); }
        /** Sets the specified value to the {@code next} field. */
        public XrSpatialImageTrackingDatabaseCreateInfoEXT.Buffer next(@NativeType("void const *") long value) { XrSpatialImageTrackingDatabaseCreateInfoEXT.nnext(address(), value); return this; }
        /** Prepends the specified {@link XrSpatialImageSizeEXT} value to the {@code next} chain. */
        public XrSpatialImageTrackingDatabaseCreateInfoEXT.Buffer next(XrSpatialImageSizeEXT value) { return this.next(value.next(this.next()).address()); }
        /** Prepends the specified {@link XrSpatialImageStaticOptimizationEXT} value to the {@code next} chain. */
        public XrSpatialImageTrackingDatabaseCreateInfoEXT.Buffer next(XrSpatialImageStaticOptimizationEXT value) { return this.next(value.next(this.next()).address()); }
        /** Sets the address of the specified {@link XrSpatialReferenceImageEXT.Buffer} to the {@code spatialReferenceImages} field. */
        public XrSpatialImageTrackingDatabaseCreateInfoEXT.Buffer spatialReferenceImages(@NativeType("XrSpatialReferenceImageEXT const *") XrSpatialReferenceImageEXT.Buffer value) { XrSpatialImageTrackingDatabaseCreateInfoEXT.nspatialReferenceImages(address(), value); return this; }

    }

}