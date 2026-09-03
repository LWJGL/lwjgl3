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
 * struct XrSpatialReferenceImageEXT {
 *     XrStructureType type;
 *     void const * next;
 *     uint32_t width;
 *     uint32_t height;
 *     XrSpatialReferenceImageFormatEXT format;
 *     uint32_t planeCount;
 *     {@link XrSpatialReferenceImagePlaneEXT XrSpatialReferenceImagePlaneEXT} const * planes;
 * }</code></pre>
 */
public class XrSpatialReferenceImageEXT extends Struct<XrSpatialReferenceImageEXT> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        WIDTH,
        HEIGHT,
        FORMAT,
        PLANECOUNT,
        PLANES;

    static {
        Layout layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        NEXT = layout.offsetof(1);
        WIDTH = layout.offsetof(2);
        HEIGHT = layout.offsetof(3);
        FORMAT = layout.offsetof(4);
        PLANECOUNT = layout.offsetof(5);
        PLANES = layout.offsetof(6);
    }

    protected XrSpatialReferenceImageEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrSpatialReferenceImageEXT create(long address, @Nullable ByteBuffer container) {
        return new XrSpatialReferenceImageEXT(address, container);
    }

    /**
     * Creates a {@code XrSpatialReferenceImageEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrSpatialReferenceImageEXT(ByteBuffer container) {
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
    /** @return the value of the {@code width} field. */
    @NativeType("uint32_t")
    public int width() { return nwidth(address()); }
    /** @return the value of the {@code height} field. */
    @NativeType("uint32_t")
    public int height() { return nheight(address()); }
    /** @return the value of the {@code format} field. */
    @NativeType("XrSpatialReferenceImageFormatEXT")
    public int format() { return nformat(address()); }
    /** @return the value of the {@code planeCount} field. */
    @NativeType("uint32_t")
    public int planeCount() { return nplaneCount(address()); }
    /** @return a {@link XrSpatialReferenceImagePlaneEXT.Buffer} view of the struct array pointed to by the {@code planes} field. */
    @NativeType("XrSpatialReferenceImagePlaneEXT const *")
    public XrSpatialReferenceImagePlaneEXT.Buffer planes() { return nplanes(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrSpatialReferenceImageEXT type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link EXTSpatialImageTracking#XR_TYPE_SPATIAL_REFERENCE_IMAGE_EXT TYPE_SPATIAL_REFERENCE_IMAGE_EXT} value to the {@code type} field. */
    public XrSpatialReferenceImageEXT type$Default() { return type(EXTSpatialImageTracking.XR_TYPE_SPATIAL_REFERENCE_IMAGE_EXT); }
    /** Sets the specified value to the {@code next} field. */
    public XrSpatialReferenceImageEXT next(@NativeType("void const *") long value) { nnext(address(), value); return this; }
    /** Prepends the specified {@link XrSpatialImageSizeEXT} value to the {@code next} chain. */
    public XrSpatialReferenceImageEXT next(XrSpatialImageSizeEXT value) { return this.next(value.next(this.next()).address()); }
    /** Prepends the specified {@link XrSpatialImageStaticOptimizationEXT} value to the {@code next} chain. */
    public XrSpatialReferenceImageEXT next(XrSpatialImageStaticOptimizationEXT value) { return this.next(value.next(this.next()).address()); }
    /** Sets the specified value to the {@code width} field. */
    public XrSpatialReferenceImageEXT width(@NativeType("uint32_t") int value) { nwidth(address(), value); return this; }
    /** Sets the specified value to the {@code height} field. */
    public XrSpatialReferenceImageEXT height(@NativeType("uint32_t") int value) { nheight(address(), value); return this; }
    /** Sets the specified value to the {@code format} field. */
    public XrSpatialReferenceImageEXT format(@NativeType("XrSpatialReferenceImageFormatEXT") int value) { nformat(address(), value); return this; }
    /** Sets the address of the specified {@link XrSpatialReferenceImagePlaneEXT.Buffer} to the {@code planes} field. */
    public XrSpatialReferenceImageEXT planes(@NativeType("XrSpatialReferenceImagePlaneEXT const *") XrSpatialReferenceImagePlaneEXT.Buffer value) { nplanes(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrSpatialReferenceImageEXT set(
        int type,
        long next,
        int width,
        int height,
        int format,
        XrSpatialReferenceImagePlaneEXT.Buffer planes
    ) {
        type(type);
        next(next);
        width(width);
        height(height);
        format(format);
        planes(planes);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrSpatialReferenceImageEXT set(XrSpatialReferenceImageEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrSpatialReferenceImageEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrSpatialReferenceImageEXT malloc() {
        return new XrSpatialReferenceImageEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialReferenceImageEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrSpatialReferenceImageEXT calloc() {
        return new XrSpatialReferenceImageEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialReferenceImageEXT} instance allocated with {@link BufferUtils}. */
    public static XrSpatialReferenceImageEXT create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrSpatialReferenceImageEXT(memAddress(container), container);
    }

    /** Returns a new {@code XrSpatialReferenceImageEXT} instance for the specified memory address. */
    public static XrSpatialReferenceImageEXT create(long address) {
        return new XrSpatialReferenceImageEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrSpatialReferenceImageEXT createSafe(long address) {
        return address == NULL ? null : new XrSpatialReferenceImageEXT(address, null);
    }

    /**
     * Returns a new {@link XrSpatialReferenceImageEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialReferenceImageEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrSpatialReferenceImageEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialReferenceImageEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialReferenceImageEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialReferenceImageEXT.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrSpatialReferenceImageEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrSpatialReferenceImageEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrSpatialReferenceImageEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrSpatialReferenceImageEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialReferenceImageEXT malloc(MemoryStack stack) {
        return new XrSpatialReferenceImageEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrSpatialReferenceImageEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialReferenceImageEXT calloc(MemoryStack stack) {
        return new XrSpatialReferenceImageEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrSpatialReferenceImageEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialReferenceImageEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialReferenceImageEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialReferenceImageEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrSpatialReferenceImageEXT.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrSpatialReferenceImageEXT.NEXT); }
    /** Unsafe version of {@link #width}. */
    public static int nwidth(long struct) { return memGetInt(struct + XrSpatialReferenceImageEXT.WIDTH); }
    /** Unsafe version of {@link #height}. */
    public static int nheight(long struct) { return memGetInt(struct + XrSpatialReferenceImageEXT.HEIGHT); }
    /** Unsafe version of {@link #format}. */
    public static int nformat(long struct) { return memGetInt(struct + XrSpatialReferenceImageEXT.FORMAT); }
    /** Unsafe version of {@link #planeCount}. */
    public static int nplaneCount(long struct) { return memGetInt(struct + XrSpatialReferenceImageEXT.PLANECOUNT); }
    /** Unsafe version of {@link #planes}. */
    public static XrSpatialReferenceImagePlaneEXT.Buffer nplanes(long struct) { return XrSpatialReferenceImagePlaneEXT.create(memGetAddress(struct + XrSpatialReferenceImageEXT.PLANES), nplaneCount(struct)); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrSpatialReferenceImageEXT.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrSpatialReferenceImageEXT.NEXT, value); }
    /** Unsafe version of {@link #width(int) width}. */
    public static void nwidth(long struct, int value) { memPutInt(struct + XrSpatialReferenceImageEXT.WIDTH, value); }
    /** Unsafe version of {@link #height(int) height}. */
    public static void nheight(long struct, int value) { memPutInt(struct + XrSpatialReferenceImageEXT.HEIGHT, value); }
    /** Unsafe version of {@link #format(int) format}. */
    public static void nformat(long struct, int value) { memPutInt(struct + XrSpatialReferenceImageEXT.FORMAT, value); }
    /** Sets the specified value to the {@code planeCount} field of the specified {@code struct}. */
    public static void nplaneCount(long struct, int value) { memPutInt(struct + XrSpatialReferenceImageEXT.PLANECOUNT, value); }
    /** Unsafe version of {@link #planes(XrSpatialReferenceImagePlaneEXT.Buffer) planes}. */
    public static void nplanes(long struct, XrSpatialReferenceImagePlaneEXT.Buffer value) { memPutAddress(struct + XrSpatialReferenceImageEXT.PLANES, value.address()); nplaneCount(struct, value.remaining()); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        int planeCount = nplaneCount(struct);
        long planes = memGetAddress(struct + XrSpatialReferenceImageEXT.PLANES);
        check(planes);
        validate(planes, planeCount, XrSpatialReferenceImagePlaneEXT.SIZEOF, XrSpatialReferenceImagePlaneEXT::validate);
    }

    // -----------------------------------

    /** An array of {@link XrSpatialReferenceImageEXT} structs. */
    public static class Buffer extends StructBuffer<XrSpatialReferenceImageEXT, Buffer> implements NativeResource {

        private static final XrSpatialReferenceImageEXT ELEMENT_FACTORY = XrSpatialReferenceImageEXT.create(-1L);

        /**
         * Creates a new {@code XrSpatialReferenceImageEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrSpatialReferenceImageEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrSpatialReferenceImageEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrSpatialReferenceImageEXT.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void const *")
        public long next() { return XrSpatialReferenceImageEXT.nnext(address()); }
        /** @return the value of the {@code width} field. */
        @NativeType("uint32_t")
        public int width() { return XrSpatialReferenceImageEXT.nwidth(address()); }
        /** @return the value of the {@code height} field. */
        @NativeType("uint32_t")
        public int height() { return XrSpatialReferenceImageEXT.nheight(address()); }
        /** @return the value of the {@code format} field. */
        @NativeType("XrSpatialReferenceImageFormatEXT")
        public int format() { return XrSpatialReferenceImageEXT.nformat(address()); }
        /** @return the value of the {@code planeCount} field. */
        @NativeType("uint32_t")
        public int planeCount() { return XrSpatialReferenceImageEXT.nplaneCount(address()); }
        /** @return a {@link XrSpatialReferenceImagePlaneEXT.Buffer} view of the struct array pointed to by the {@code planes} field. */
        @NativeType("XrSpatialReferenceImagePlaneEXT const *")
        public XrSpatialReferenceImagePlaneEXT.Buffer planes() { return XrSpatialReferenceImageEXT.nplanes(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrSpatialReferenceImageEXT.Buffer type(@NativeType("XrStructureType") int value) { XrSpatialReferenceImageEXT.ntype(address(), value); return this; }
        /** Sets the {@link EXTSpatialImageTracking#XR_TYPE_SPATIAL_REFERENCE_IMAGE_EXT TYPE_SPATIAL_REFERENCE_IMAGE_EXT} value to the {@code type} field. */
        public XrSpatialReferenceImageEXT.Buffer type$Default() { return type(EXTSpatialImageTracking.XR_TYPE_SPATIAL_REFERENCE_IMAGE_EXT); }
        /** Sets the specified value to the {@code next} field. */
        public XrSpatialReferenceImageEXT.Buffer next(@NativeType("void const *") long value) { XrSpatialReferenceImageEXT.nnext(address(), value); return this; }
        /** Prepends the specified {@link XrSpatialImageSizeEXT} value to the {@code next} chain. */
        public XrSpatialReferenceImageEXT.Buffer next(XrSpatialImageSizeEXT value) { return this.next(value.next(this.next()).address()); }
        /** Prepends the specified {@link XrSpatialImageStaticOptimizationEXT} value to the {@code next} chain. */
        public XrSpatialReferenceImageEXT.Buffer next(XrSpatialImageStaticOptimizationEXT value) { return this.next(value.next(this.next()).address()); }
        /** Sets the specified value to the {@code width} field. */
        public XrSpatialReferenceImageEXT.Buffer width(@NativeType("uint32_t") int value) { XrSpatialReferenceImageEXT.nwidth(address(), value); return this; }
        /** Sets the specified value to the {@code height} field. */
        public XrSpatialReferenceImageEXT.Buffer height(@NativeType("uint32_t") int value) { XrSpatialReferenceImageEXT.nheight(address(), value); return this; }
        /** Sets the specified value to the {@code format} field. */
        public XrSpatialReferenceImageEXT.Buffer format(@NativeType("XrSpatialReferenceImageFormatEXT") int value) { XrSpatialReferenceImageEXT.nformat(address(), value); return this; }
        /** Sets the address of the specified {@link XrSpatialReferenceImagePlaneEXT.Buffer} to the {@code planes} field. */
        public XrSpatialReferenceImageEXT.Buffer planes(@NativeType("XrSpatialReferenceImagePlaneEXT const *") XrSpatialReferenceImagePlaneEXT.Buffer value) { XrSpatialReferenceImageEXT.nplanes(address(), value); return this; }

    }

}