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
 * struct XrSpatialContainerBoundsModeRequestInfoEXT {
 *     XrStructureType type;
 *     void const * next;
 *     XrSpatialContainerBoundsModeEXT boundsMode;
 * }}</pre>
 */
public class XrSpatialContainerBoundsModeRequestInfoEXT extends Struct<XrSpatialContainerBoundsModeRequestInfoEXT> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        BOUNDSMODE;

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
        BOUNDSMODE = layout.offsetof(2);
    }

    protected XrSpatialContainerBoundsModeRequestInfoEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrSpatialContainerBoundsModeRequestInfoEXT create(long address, @Nullable ByteBuffer container) {
        return new XrSpatialContainerBoundsModeRequestInfoEXT(address, container);
    }

    /**
     * Creates a {@code XrSpatialContainerBoundsModeRequestInfoEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrSpatialContainerBoundsModeRequestInfoEXT(ByteBuffer container) {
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
    /** @return the value of the {@code boundsMode} field. */
    @NativeType("XrSpatialContainerBoundsModeEXT")
    public int boundsMode() { return nboundsMode(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrSpatialContainerBoundsModeRequestInfoEXT type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link EXTSpatialContainer#XR_TYPE_SPATIAL_CONTAINER_BOUNDS_MODE_REQUEST_INFO_EXT TYPE_SPATIAL_CONTAINER_BOUNDS_MODE_REQUEST_INFO_EXT} value to the {@code type} field. */
    public XrSpatialContainerBoundsModeRequestInfoEXT type$Default() { return type(EXTSpatialContainer.XR_TYPE_SPATIAL_CONTAINER_BOUNDS_MODE_REQUEST_INFO_EXT); }
    /** Sets the specified value to the {@code next} field. */
    public XrSpatialContainerBoundsModeRequestInfoEXT next(@NativeType("void const *") long value) { nnext(address(), value); return this; }
    /** Sets the specified value to the {@code boundsMode} field. */
    public XrSpatialContainerBoundsModeRequestInfoEXT boundsMode(@NativeType("XrSpatialContainerBoundsModeEXT") int value) { nboundsMode(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrSpatialContainerBoundsModeRequestInfoEXT set(
        int type,
        long next,
        int boundsMode
    ) {
        type(type);
        next(next);
        boundsMode(boundsMode);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrSpatialContainerBoundsModeRequestInfoEXT set(XrSpatialContainerBoundsModeRequestInfoEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrSpatialContainerBoundsModeRequestInfoEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrSpatialContainerBoundsModeRequestInfoEXT malloc() {
        return new XrSpatialContainerBoundsModeRequestInfoEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialContainerBoundsModeRequestInfoEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrSpatialContainerBoundsModeRequestInfoEXT calloc() {
        return new XrSpatialContainerBoundsModeRequestInfoEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialContainerBoundsModeRequestInfoEXT} instance allocated with {@link BufferUtils}. */
    public static XrSpatialContainerBoundsModeRequestInfoEXT create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrSpatialContainerBoundsModeRequestInfoEXT(memAddress(container), container);
    }

    /** Returns a new {@code XrSpatialContainerBoundsModeRequestInfoEXT} instance for the specified memory address. */
    public static XrSpatialContainerBoundsModeRequestInfoEXT create(long address) {
        return new XrSpatialContainerBoundsModeRequestInfoEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrSpatialContainerBoundsModeRequestInfoEXT createSafe(long address) {
        return address == NULL ? null : new XrSpatialContainerBoundsModeRequestInfoEXT(address, null);
    }

    /**
     * Returns a new {@link XrSpatialContainerBoundsModeRequestInfoEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerBoundsModeRequestInfoEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrSpatialContainerBoundsModeRequestInfoEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerBoundsModeRequestInfoEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialContainerBoundsModeRequestInfoEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerBoundsModeRequestInfoEXT.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrSpatialContainerBoundsModeRequestInfoEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerBoundsModeRequestInfoEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrSpatialContainerBoundsModeRequestInfoEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrSpatialContainerBoundsModeRequestInfoEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialContainerBoundsModeRequestInfoEXT malloc(MemoryStack stack) {
        return new XrSpatialContainerBoundsModeRequestInfoEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrSpatialContainerBoundsModeRequestInfoEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialContainerBoundsModeRequestInfoEXT calloc(MemoryStack stack) {
        return new XrSpatialContainerBoundsModeRequestInfoEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrSpatialContainerBoundsModeRequestInfoEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerBoundsModeRequestInfoEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialContainerBoundsModeRequestInfoEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerBoundsModeRequestInfoEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrSpatialContainerBoundsModeRequestInfoEXT.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrSpatialContainerBoundsModeRequestInfoEXT.NEXT); }
    /** Unsafe version of {@link #boundsMode}. */
    public static int nboundsMode(long struct) { return memGetInt(struct + XrSpatialContainerBoundsModeRequestInfoEXT.BOUNDSMODE); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrSpatialContainerBoundsModeRequestInfoEXT.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrSpatialContainerBoundsModeRequestInfoEXT.NEXT, value); }
    /** Unsafe version of {@link #boundsMode(int) boundsMode}. */
    public static void nboundsMode(long struct, int value) { memPutInt(struct + XrSpatialContainerBoundsModeRequestInfoEXT.BOUNDSMODE, value); }

    // -----------------------------------

    /** An array of {@link XrSpatialContainerBoundsModeRequestInfoEXT} structs. */
    public static class Buffer extends StructBuffer<XrSpatialContainerBoundsModeRequestInfoEXT, Buffer> implements NativeResource {

        private static final XrSpatialContainerBoundsModeRequestInfoEXT ELEMENT_FACTORY = XrSpatialContainerBoundsModeRequestInfoEXT.create(-1L);

        /**
         * Creates a new {@code XrSpatialContainerBoundsModeRequestInfoEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrSpatialContainerBoundsModeRequestInfoEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrSpatialContainerBoundsModeRequestInfoEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrSpatialContainerBoundsModeRequestInfoEXT.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void const *")
        public long next() { return XrSpatialContainerBoundsModeRequestInfoEXT.nnext(address()); }
        /** @return the value of the {@code boundsMode} field. */
        @NativeType("XrSpatialContainerBoundsModeEXT")
        public int boundsMode() { return XrSpatialContainerBoundsModeRequestInfoEXT.nboundsMode(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrSpatialContainerBoundsModeRequestInfoEXT.Buffer type(@NativeType("XrStructureType") int value) { XrSpatialContainerBoundsModeRequestInfoEXT.ntype(address(), value); return this; }
        /** Sets the {@link EXTSpatialContainer#XR_TYPE_SPATIAL_CONTAINER_BOUNDS_MODE_REQUEST_INFO_EXT TYPE_SPATIAL_CONTAINER_BOUNDS_MODE_REQUEST_INFO_EXT} value to the {@code type} field. */
        public XrSpatialContainerBoundsModeRequestInfoEXT.Buffer type$Default() { return type(EXTSpatialContainer.XR_TYPE_SPATIAL_CONTAINER_BOUNDS_MODE_REQUEST_INFO_EXT); }
        /** Sets the specified value to the {@code next} field. */
        public XrSpatialContainerBoundsModeRequestInfoEXT.Buffer next(@NativeType("void const *") long value) { XrSpatialContainerBoundsModeRequestInfoEXT.nnext(address(), value); return this; }
        /** Sets the specified value to the {@code boundsMode} field. */
        public XrSpatialContainerBoundsModeRequestInfoEXT.Buffer boundsMode(@NativeType("XrSpatialContainerBoundsModeEXT") int value) { XrSpatialContainerBoundsModeRequestInfoEXT.nboundsMode(address(), value); return this; }

    }

}