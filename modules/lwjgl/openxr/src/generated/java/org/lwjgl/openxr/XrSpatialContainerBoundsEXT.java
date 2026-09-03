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
 * <pre><code>
 * struct XrSpatialContainerBoundsEXT {
 *     XrStructureType type;
 *     void * next;
 *     {@link XrExtent3Df XrExtent3Df} bounds;
 *     XrBool32 infiniteBounds;
 * }</code></pre>
 */
public class XrSpatialContainerBoundsEXT extends Struct<XrSpatialContainerBoundsEXT> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        BOUNDS,
        INFINITEBOUNDS;

    static {
        XrExtent3Df.createSafe(NULL);

        Layout layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(XrExtent3Df.SIZEOF, XrExtent3Df.ALIGNOF),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        NEXT = layout.offsetof(1);
        BOUNDS = layout.offsetof(2);
        INFINITEBOUNDS = layout.offsetof(3);
    }

    protected XrSpatialContainerBoundsEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrSpatialContainerBoundsEXT create(long address, @Nullable ByteBuffer container) {
        return new XrSpatialContainerBoundsEXT(address, container);
    }

    /**
     * Creates a {@code XrSpatialContainerBoundsEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrSpatialContainerBoundsEXT(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code type} field. */
    @NativeType("XrStructureType")
    public int type() { return ntype(address()); }
    /** @return the value of the {@code next} field. */
    @NativeType("void *")
    public long next() { return nnext(address()); }
    /** @return a {@link XrExtent3Df} view of the {@code bounds} field. */
    public XrExtent3Df bounds() { return nbounds(address()); }
    /** @return the value of the {@code infiniteBounds} field. */
    @NativeType("XrBool32")
    public boolean infiniteBounds() { return ninfiniteBounds(address()) != 0; }

    /** Sets the specified value to the {@code type} field. */
    public XrSpatialContainerBoundsEXT type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link EXTSpatialContainer#XR_TYPE_SPATIAL_CONTAINER_BOUNDS_EXT TYPE_SPATIAL_CONTAINER_BOUNDS_EXT} value to the {@code type} field. */
    public XrSpatialContainerBoundsEXT type$Default() { return type(EXTSpatialContainer.XR_TYPE_SPATIAL_CONTAINER_BOUNDS_EXT); }
    /** Sets the specified value to the {@code next} field. */
    public XrSpatialContainerBoundsEXT next(@NativeType("void *") long value) { nnext(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrSpatialContainerBoundsEXT set(
        int type,
        long next
    ) {
        type(type);
        next(next);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrSpatialContainerBoundsEXT set(XrSpatialContainerBoundsEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrSpatialContainerBoundsEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrSpatialContainerBoundsEXT malloc() {
        return new XrSpatialContainerBoundsEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialContainerBoundsEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrSpatialContainerBoundsEXT calloc() {
        return new XrSpatialContainerBoundsEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialContainerBoundsEXT} instance allocated with {@link BufferUtils}. */
    public static XrSpatialContainerBoundsEXT create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrSpatialContainerBoundsEXT(memAddress(container), container);
    }

    /** Returns a new {@code XrSpatialContainerBoundsEXT} instance for the specified memory address. */
    public static XrSpatialContainerBoundsEXT create(long address) {
        return new XrSpatialContainerBoundsEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrSpatialContainerBoundsEXT createSafe(long address) {
        return address == NULL ? null : new XrSpatialContainerBoundsEXT(address, null);
    }

    /**
     * Returns a new {@link XrSpatialContainerBoundsEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerBoundsEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrSpatialContainerBoundsEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerBoundsEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialContainerBoundsEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerBoundsEXT.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrSpatialContainerBoundsEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerBoundsEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrSpatialContainerBoundsEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrSpatialContainerBoundsEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialContainerBoundsEXT malloc(MemoryStack stack) {
        return new XrSpatialContainerBoundsEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrSpatialContainerBoundsEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialContainerBoundsEXT calloc(MemoryStack stack) {
        return new XrSpatialContainerBoundsEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrSpatialContainerBoundsEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerBoundsEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialContainerBoundsEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerBoundsEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrSpatialContainerBoundsEXT.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrSpatialContainerBoundsEXT.NEXT); }
    /** Unsafe version of {@link #bounds}. */
    public static XrExtent3Df nbounds(long struct) { return XrExtent3Df.create(struct + XrSpatialContainerBoundsEXT.BOUNDS); }
    /** Unsafe version of {@link #infiniteBounds}. */
    public static int ninfiniteBounds(long struct) { return memGetInt(struct + XrSpatialContainerBoundsEXT.INFINITEBOUNDS); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrSpatialContainerBoundsEXT.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrSpatialContainerBoundsEXT.NEXT, value); }

    // -----------------------------------

    /** An array of {@link XrSpatialContainerBoundsEXT} structs. */
    public static class Buffer extends StructBuffer<XrSpatialContainerBoundsEXT, Buffer> implements NativeResource {

        private static final XrSpatialContainerBoundsEXT ELEMENT_FACTORY = XrSpatialContainerBoundsEXT.create(-1L);

        /**
         * Creates a new {@code XrSpatialContainerBoundsEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrSpatialContainerBoundsEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrSpatialContainerBoundsEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrSpatialContainerBoundsEXT.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void *")
        public long next() { return XrSpatialContainerBoundsEXT.nnext(address()); }
        /** @return a {@link XrExtent3Df} view of the {@code bounds} field. */
        public XrExtent3Df bounds() { return XrSpatialContainerBoundsEXT.nbounds(address()); }
        /** @return the value of the {@code infiniteBounds} field. */
        @NativeType("XrBool32")
        public boolean infiniteBounds() { return XrSpatialContainerBoundsEXT.ninfiniteBounds(address()) != 0; }

        /** Sets the specified value to the {@code type} field. */
        public XrSpatialContainerBoundsEXT.Buffer type(@NativeType("XrStructureType") int value) { XrSpatialContainerBoundsEXT.ntype(address(), value); return this; }
        /** Sets the {@link EXTSpatialContainer#XR_TYPE_SPATIAL_CONTAINER_BOUNDS_EXT TYPE_SPATIAL_CONTAINER_BOUNDS_EXT} value to the {@code type} field. */
        public XrSpatialContainerBoundsEXT.Buffer type$Default() { return type(EXTSpatialContainer.XR_TYPE_SPATIAL_CONTAINER_BOUNDS_EXT); }
        /** Sets the specified value to the {@code next} field. */
        public XrSpatialContainerBoundsEXT.Buffer next(@NativeType("void *") long value) { XrSpatialContainerBoundsEXT.nnext(address(), value); return this; }

    }

}