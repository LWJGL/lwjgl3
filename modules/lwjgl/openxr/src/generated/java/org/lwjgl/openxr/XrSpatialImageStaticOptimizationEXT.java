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

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.MemoryStack.*;

/**
 * <pre>{@code
 * struct XrSpatialImageStaticOptimizationEXT {
 *     XrStructureType type;
 *     void const * next;
 *     XrBool32 optimizeForStaticImage;
 * }}</pre>
 */
public class XrSpatialImageStaticOptimizationEXT extends Struct<XrSpatialImageStaticOptimizationEXT> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        OPTIMIZEFORSTATICIMAGE;

    static {
        Layout layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        NEXT = layout.offsetof(1);
        OPTIMIZEFORSTATICIMAGE = layout.offsetof(2);
    }

    protected XrSpatialImageStaticOptimizationEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrSpatialImageStaticOptimizationEXT create(long address, @Nullable ByteBuffer container) {
        return new XrSpatialImageStaticOptimizationEXT(address, container);
    }

    /**
     * Creates a {@code XrSpatialImageStaticOptimizationEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrSpatialImageStaticOptimizationEXT(ByteBuffer container) {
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
    /** @return the value of the {@code optimizeForStaticImage} field. */
    @NativeType("XrBool32")
    public boolean optimizeForStaticImage() { return noptimizeForStaticImage(address()) != 0; }

    /** Sets the specified value to the {@code type} field. */
    public XrSpatialImageStaticOptimizationEXT type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link EXTSpatialImageTracking#XR_TYPE_SPATIAL_IMAGE_STATIC_OPTIMIZATION_EXT TYPE_SPATIAL_IMAGE_STATIC_OPTIMIZATION_EXT} value to the {@code type} field. */
    public XrSpatialImageStaticOptimizationEXT type$Default() { return type(EXTSpatialImageTracking.XR_TYPE_SPATIAL_IMAGE_STATIC_OPTIMIZATION_EXT); }
    /** Sets the specified value to the {@code next} field. */
    public XrSpatialImageStaticOptimizationEXT next(@NativeType("void const *") long value) { nnext(address(), value); return this; }
    /** Sets the specified value to the {@code optimizeForStaticImage} field. */
    public XrSpatialImageStaticOptimizationEXT optimizeForStaticImage(@NativeType("XrBool32") boolean value) { noptimizeForStaticImage(address(), value ? 1 : 0); return this; }

    /** Initializes this struct with the specified values. */
    public XrSpatialImageStaticOptimizationEXT set(
        int type,
        long next,
        boolean optimizeForStaticImage
    ) {
        type(type);
        next(next);
        optimizeForStaticImage(optimizeForStaticImage);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrSpatialImageStaticOptimizationEXT set(XrSpatialImageStaticOptimizationEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrSpatialImageStaticOptimizationEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrSpatialImageStaticOptimizationEXT malloc() {
        return new XrSpatialImageStaticOptimizationEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialImageStaticOptimizationEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrSpatialImageStaticOptimizationEXT calloc() {
        return new XrSpatialImageStaticOptimizationEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialImageStaticOptimizationEXT} instance allocated with {@link BufferUtils}. */
    public static XrSpatialImageStaticOptimizationEXT create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrSpatialImageStaticOptimizationEXT(memAddress(container), container);
    }

    /** Returns a new {@code XrSpatialImageStaticOptimizationEXT} instance for the specified memory address. */
    public static XrSpatialImageStaticOptimizationEXT create(long address) {
        return new XrSpatialImageStaticOptimizationEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrSpatialImageStaticOptimizationEXT createSafe(long address) {
        return address == NULL ? null : new XrSpatialImageStaticOptimizationEXT(address, null);
    }

    /**
     * Returns a new {@link XrSpatialImageStaticOptimizationEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialImageStaticOptimizationEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrSpatialImageStaticOptimizationEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialImageStaticOptimizationEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialImageStaticOptimizationEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialImageStaticOptimizationEXT.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrSpatialImageStaticOptimizationEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrSpatialImageStaticOptimizationEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrSpatialImageStaticOptimizationEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrSpatialImageStaticOptimizationEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialImageStaticOptimizationEXT malloc(MemoryStack stack) {
        return new XrSpatialImageStaticOptimizationEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrSpatialImageStaticOptimizationEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialImageStaticOptimizationEXT calloc(MemoryStack stack) {
        return new XrSpatialImageStaticOptimizationEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrSpatialImageStaticOptimizationEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialImageStaticOptimizationEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialImageStaticOptimizationEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialImageStaticOptimizationEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrSpatialImageStaticOptimizationEXT.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrSpatialImageStaticOptimizationEXT.NEXT); }
    /** Unsafe version of {@link #optimizeForStaticImage}. */
    public static int noptimizeForStaticImage(long struct) { return memGetInt(struct + XrSpatialImageStaticOptimizationEXT.OPTIMIZEFORSTATICIMAGE); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrSpatialImageStaticOptimizationEXT.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrSpatialImageStaticOptimizationEXT.NEXT, value); }
    /** Unsafe version of {@link #optimizeForStaticImage(boolean) optimizeForStaticImage}. */
    public static void noptimizeForStaticImage(long struct, int value) { memPutInt(struct + XrSpatialImageStaticOptimizationEXT.OPTIMIZEFORSTATICIMAGE, value); }

    // -----------------------------------

    /** An array of {@link XrSpatialImageStaticOptimizationEXT} structs. */
    public static class Buffer extends StructBuffer<XrSpatialImageStaticOptimizationEXT, Buffer> implements NativeResource {

        private static final XrSpatialImageStaticOptimizationEXT ELEMENT_FACTORY = XrSpatialImageStaticOptimizationEXT.create(-1L);

        /**
         * Creates a new {@code XrSpatialImageStaticOptimizationEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrSpatialImageStaticOptimizationEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrSpatialImageStaticOptimizationEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrSpatialImageStaticOptimizationEXT.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void const *")
        public long next() { return XrSpatialImageStaticOptimizationEXT.nnext(address()); }
        /** @return the value of the {@code optimizeForStaticImage} field. */
        @NativeType("XrBool32")
        public boolean optimizeForStaticImage() { return XrSpatialImageStaticOptimizationEXT.noptimizeForStaticImage(address()) != 0; }

        /** Sets the specified value to the {@code type} field. */
        public XrSpatialImageStaticOptimizationEXT.Buffer type(@NativeType("XrStructureType") int value) { XrSpatialImageStaticOptimizationEXT.ntype(address(), value); return this; }
        /** Sets the {@link EXTSpatialImageTracking#XR_TYPE_SPATIAL_IMAGE_STATIC_OPTIMIZATION_EXT TYPE_SPATIAL_IMAGE_STATIC_OPTIMIZATION_EXT} value to the {@code type} field. */
        public XrSpatialImageStaticOptimizationEXT.Buffer type$Default() { return type(EXTSpatialImageTracking.XR_TYPE_SPATIAL_IMAGE_STATIC_OPTIMIZATION_EXT); }
        /** Sets the specified value to the {@code next} field. */
        public XrSpatialImageStaticOptimizationEXT.Buffer next(@NativeType("void const *") long value) { XrSpatialImageStaticOptimizationEXT.nnext(address(), value); return this; }
        /** Sets the specified value to the {@code optimizeForStaticImage} field. */
        public XrSpatialImageStaticOptimizationEXT.Buffer optimizeForStaticImage(@NativeType("XrBool32") boolean value) { XrSpatialImageStaticOptimizationEXT.noptimizeForStaticImage(address(), value ? 1 : 0); return this; }

    }

}