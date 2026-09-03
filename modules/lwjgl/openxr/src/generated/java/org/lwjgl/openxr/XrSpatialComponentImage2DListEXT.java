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
 * struct XrSpatialComponentImage2DListEXT {
 *     XrStructureType type;
 *     void const * next;
 *     uint32_t imageCount;
 *     {@link XrSpatialImage2DDataEXT XrSpatialImage2DDataEXT} * images;
 * }</code></pre>
 */
public class XrSpatialComponentImage2DListEXT extends Struct<XrSpatialComponentImage2DListEXT> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        IMAGECOUNT,
        IMAGES;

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
        IMAGECOUNT = layout.offsetof(2);
        IMAGES = layout.offsetof(3);
    }

    protected XrSpatialComponentImage2DListEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrSpatialComponentImage2DListEXT create(long address, @Nullable ByteBuffer container) {
        return new XrSpatialComponentImage2DListEXT(address, container);
    }

    /**
     * Creates a {@code XrSpatialComponentImage2DListEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrSpatialComponentImage2DListEXT(ByteBuffer container) {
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
    /** @return the value of the {@code imageCount} field. */
    @NativeType("uint32_t")
    public int imageCount() { return nimageCount(address()); }
    /** @return a {@link XrSpatialImage2DDataEXT.Buffer} view of the struct array pointed to by the {@code images} field. */
    @NativeType("XrSpatialImage2DDataEXT *")
    public XrSpatialImage2DDataEXT.Buffer images() { return nimages(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrSpatialComponentImage2DListEXT type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link EXTSpatialImageTracking#XR_TYPE_SPATIAL_COMPONENT_IMAGE_2D_LIST_EXT TYPE_SPATIAL_COMPONENT_IMAGE_2D_LIST_EXT} value to the {@code type} field. */
    public XrSpatialComponentImage2DListEXT type$Default() { return type(EXTSpatialImageTracking.XR_TYPE_SPATIAL_COMPONENT_IMAGE_2D_LIST_EXT); }
    /** Sets the specified value to the {@code next} field. */
    public XrSpatialComponentImage2DListEXT next(@NativeType("void const *") long value) { nnext(address(), value); return this; }
    /** Sets the address of the specified {@link XrSpatialImage2DDataEXT.Buffer} to the {@code images} field. */
    public XrSpatialComponentImage2DListEXT images(@NativeType("XrSpatialImage2DDataEXT *") XrSpatialImage2DDataEXT.Buffer value) { nimages(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrSpatialComponentImage2DListEXT set(
        int type,
        long next,
        XrSpatialImage2DDataEXT.Buffer images
    ) {
        type(type);
        next(next);
        images(images);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrSpatialComponentImage2DListEXT set(XrSpatialComponentImage2DListEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrSpatialComponentImage2DListEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrSpatialComponentImage2DListEXT malloc() {
        return new XrSpatialComponentImage2DListEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialComponentImage2DListEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrSpatialComponentImage2DListEXT calloc() {
        return new XrSpatialComponentImage2DListEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialComponentImage2DListEXT} instance allocated with {@link BufferUtils}. */
    public static XrSpatialComponentImage2DListEXT create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrSpatialComponentImage2DListEXT(memAddress(container), container);
    }

    /** Returns a new {@code XrSpatialComponentImage2DListEXT} instance for the specified memory address. */
    public static XrSpatialComponentImage2DListEXT create(long address) {
        return new XrSpatialComponentImage2DListEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrSpatialComponentImage2DListEXT createSafe(long address) {
        return address == NULL ? null : new XrSpatialComponentImage2DListEXT(address, null);
    }

    /**
     * Returns a new {@link XrSpatialComponentImage2DListEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialComponentImage2DListEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrSpatialComponentImage2DListEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialComponentImage2DListEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialComponentImage2DListEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialComponentImage2DListEXT.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrSpatialComponentImage2DListEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrSpatialComponentImage2DListEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrSpatialComponentImage2DListEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrSpatialComponentImage2DListEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialComponentImage2DListEXT malloc(MemoryStack stack) {
        return new XrSpatialComponentImage2DListEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrSpatialComponentImage2DListEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialComponentImage2DListEXT calloc(MemoryStack stack) {
        return new XrSpatialComponentImage2DListEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrSpatialComponentImage2DListEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialComponentImage2DListEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialComponentImage2DListEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialComponentImage2DListEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrSpatialComponentImage2DListEXT.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrSpatialComponentImage2DListEXT.NEXT); }
    /** Unsafe version of {@link #imageCount}. */
    public static int nimageCount(long struct) { return memGetInt(struct + XrSpatialComponentImage2DListEXT.IMAGECOUNT); }
    /** Unsafe version of {@link #images}. */
    public static XrSpatialImage2DDataEXT.Buffer nimages(long struct) { return XrSpatialImage2DDataEXT.create(memGetAddress(struct + XrSpatialComponentImage2DListEXT.IMAGES), nimageCount(struct)); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrSpatialComponentImage2DListEXT.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrSpatialComponentImage2DListEXT.NEXT, value); }
    /** Sets the specified value to the {@code imageCount} field of the specified {@code struct}. */
    public static void nimageCount(long struct, int value) { memPutInt(struct + XrSpatialComponentImage2DListEXT.IMAGECOUNT, value); }
    /** Unsafe version of {@link #images(XrSpatialImage2DDataEXT.Buffer) images}. */
    public static void nimages(long struct, XrSpatialImage2DDataEXT.Buffer value) { memPutAddress(struct + XrSpatialComponentImage2DListEXT.IMAGES, value.address()); nimageCount(struct, value.remaining()); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        int imageCount = nimageCount(struct);
        long images = memGetAddress(struct + XrSpatialComponentImage2DListEXT.IMAGES);
        check(images);
        validate(images, imageCount, XrSpatialImage2DDataEXT.SIZEOF, XrSpatialImage2DDataEXT::validate);
    }

    // -----------------------------------

    /** An array of {@link XrSpatialComponentImage2DListEXT} structs. */
    public static class Buffer extends StructBuffer<XrSpatialComponentImage2DListEXT, Buffer> implements NativeResource {

        private static final XrSpatialComponentImage2DListEXT ELEMENT_FACTORY = XrSpatialComponentImage2DListEXT.create(-1L);

        /**
         * Creates a new {@code XrSpatialComponentImage2DListEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrSpatialComponentImage2DListEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrSpatialComponentImage2DListEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrSpatialComponentImage2DListEXT.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void const *")
        public long next() { return XrSpatialComponentImage2DListEXT.nnext(address()); }
        /** @return the value of the {@code imageCount} field. */
        @NativeType("uint32_t")
        public int imageCount() { return XrSpatialComponentImage2DListEXT.nimageCount(address()); }
        /** @return a {@link XrSpatialImage2DDataEXT.Buffer} view of the struct array pointed to by the {@code images} field. */
        @NativeType("XrSpatialImage2DDataEXT *")
        public XrSpatialImage2DDataEXT.Buffer images() { return XrSpatialComponentImage2DListEXT.nimages(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrSpatialComponentImage2DListEXT.Buffer type(@NativeType("XrStructureType") int value) { XrSpatialComponentImage2DListEXT.ntype(address(), value); return this; }
        /** Sets the {@link EXTSpatialImageTracking#XR_TYPE_SPATIAL_COMPONENT_IMAGE_2D_LIST_EXT TYPE_SPATIAL_COMPONENT_IMAGE_2D_LIST_EXT} value to the {@code type} field. */
        public XrSpatialComponentImage2DListEXT.Buffer type$Default() { return type(EXTSpatialImageTracking.XR_TYPE_SPATIAL_COMPONENT_IMAGE_2D_LIST_EXT); }
        /** Sets the specified value to the {@code next} field. */
        public XrSpatialComponentImage2DListEXT.Buffer next(@NativeType("void const *") long value) { XrSpatialComponentImage2DListEXT.nnext(address(), value); return this; }
        /** Sets the address of the specified {@link XrSpatialImage2DDataEXT.Buffer} to the {@code images} field. */
        public XrSpatialComponentImage2DListEXT.Buffer images(@NativeType("XrSpatialImage2DDataEXT *") XrSpatialImage2DDataEXT.Buffer value) { XrSpatialComponentImage2DListEXT.nimages(address(), value); return this; }

    }

}