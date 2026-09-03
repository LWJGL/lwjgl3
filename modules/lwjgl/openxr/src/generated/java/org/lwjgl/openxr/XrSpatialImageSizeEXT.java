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
 * struct XrSpatialImageSizeEXT {
 *     XrStructureType type;
 *     void const * next;
 *     float physicalWidth;
 * }}</pre>
 */
public class XrSpatialImageSizeEXT extends Struct<XrSpatialImageSizeEXT> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        PHYSICALWIDTH;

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
        PHYSICALWIDTH = layout.offsetof(2);
    }

    protected XrSpatialImageSizeEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrSpatialImageSizeEXT create(long address, @Nullable ByteBuffer container) {
        return new XrSpatialImageSizeEXT(address, container);
    }

    /**
     * Creates a {@code XrSpatialImageSizeEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrSpatialImageSizeEXT(ByteBuffer container) {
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
    /** @return the value of the {@code physicalWidth} field. */
    public float physicalWidth() { return nphysicalWidth(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrSpatialImageSizeEXT type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link EXTSpatialImageTracking#XR_TYPE_SPATIAL_IMAGE_SIZE_EXT TYPE_SPATIAL_IMAGE_SIZE_EXT} value to the {@code type} field. */
    public XrSpatialImageSizeEXT type$Default() { return type(EXTSpatialImageTracking.XR_TYPE_SPATIAL_IMAGE_SIZE_EXT); }
    /** Sets the specified value to the {@code next} field. */
    public XrSpatialImageSizeEXT next(@NativeType("void const *") long value) { nnext(address(), value); return this; }
    /** Sets the specified value to the {@code physicalWidth} field. */
    public XrSpatialImageSizeEXT physicalWidth(float value) { nphysicalWidth(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrSpatialImageSizeEXT set(
        int type,
        long next,
        float physicalWidth
    ) {
        type(type);
        next(next);
        physicalWidth(physicalWidth);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrSpatialImageSizeEXT set(XrSpatialImageSizeEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrSpatialImageSizeEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrSpatialImageSizeEXT malloc() {
        return new XrSpatialImageSizeEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialImageSizeEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrSpatialImageSizeEXT calloc() {
        return new XrSpatialImageSizeEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialImageSizeEXT} instance allocated with {@link BufferUtils}. */
    public static XrSpatialImageSizeEXT create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrSpatialImageSizeEXT(memAddress(container), container);
    }

    /** Returns a new {@code XrSpatialImageSizeEXT} instance for the specified memory address. */
    public static XrSpatialImageSizeEXT create(long address) {
        return new XrSpatialImageSizeEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrSpatialImageSizeEXT createSafe(long address) {
        return address == NULL ? null : new XrSpatialImageSizeEXT(address, null);
    }

    /**
     * Returns a new {@link XrSpatialImageSizeEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialImageSizeEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrSpatialImageSizeEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialImageSizeEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialImageSizeEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialImageSizeEXT.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrSpatialImageSizeEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrSpatialImageSizeEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrSpatialImageSizeEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrSpatialImageSizeEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialImageSizeEXT malloc(MemoryStack stack) {
        return new XrSpatialImageSizeEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrSpatialImageSizeEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialImageSizeEXT calloc(MemoryStack stack) {
        return new XrSpatialImageSizeEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrSpatialImageSizeEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialImageSizeEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialImageSizeEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialImageSizeEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrSpatialImageSizeEXT.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrSpatialImageSizeEXT.NEXT); }
    /** Unsafe version of {@link #physicalWidth}. */
    public static float nphysicalWidth(long struct) { return memGetFloat(struct + XrSpatialImageSizeEXT.PHYSICALWIDTH); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrSpatialImageSizeEXT.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrSpatialImageSizeEXT.NEXT, value); }
    /** Unsafe version of {@link #physicalWidth(float) physicalWidth}. */
    public static void nphysicalWidth(long struct, float value) { memPutFloat(struct + XrSpatialImageSizeEXT.PHYSICALWIDTH, value); }

    // -----------------------------------

    /** An array of {@link XrSpatialImageSizeEXT} structs. */
    public static class Buffer extends StructBuffer<XrSpatialImageSizeEXT, Buffer> implements NativeResource {

        private static final XrSpatialImageSizeEXT ELEMENT_FACTORY = XrSpatialImageSizeEXT.create(-1L);

        /**
         * Creates a new {@code XrSpatialImageSizeEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrSpatialImageSizeEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrSpatialImageSizeEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrSpatialImageSizeEXT.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void const *")
        public long next() { return XrSpatialImageSizeEXT.nnext(address()); }
        /** @return the value of the {@code physicalWidth} field. */
        public float physicalWidth() { return XrSpatialImageSizeEXT.nphysicalWidth(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrSpatialImageSizeEXT.Buffer type(@NativeType("XrStructureType") int value) { XrSpatialImageSizeEXT.ntype(address(), value); return this; }
        /** Sets the {@link EXTSpatialImageTracking#XR_TYPE_SPATIAL_IMAGE_SIZE_EXT TYPE_SPATIAL_IMAGE_SIZE_EXT} value to the {@code type} field. */
        public XrSpatialImageSizeEXT.Buffer type$Default() { return type(EXTSpatialImageTracking.XR_TYPE_SPATIAL_IMAGE_SIZE_EXT); }
        /** Sets the specified value to the {@code next} field. */
        public XrSpatialImageSizeEXT.Buffer next(@NativeType("void const *") long value) { XrSpatialImageSizeEXT.nnext(address(), value); return this; }
        /** Sets the specified value to the {@code physicalWidth} field. */
        public XrSpatialImageSizeEXT.Buffer physicalWidth(float value) { XrSpatialImageSizeEXT.nphysicalWidth(address(), value); return this; }

    }

}