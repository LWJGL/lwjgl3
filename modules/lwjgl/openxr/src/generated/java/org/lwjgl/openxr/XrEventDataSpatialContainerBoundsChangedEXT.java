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
 * struct XrEventDataSpatialContainerBoundsChangedEXT {
 *     XrStructureType type;
 *     void const * next;
 *     XrSpatialContainerEXT spatialContainer;
 *     {@link XrExtent3Df XrExtent3Df} bounds;
 *     XrBool32 infiniteBounds;
 *     XrSpatialContainerBoundsModeEXT boundsMode;
 * }</code></pre>
 */
public class XrEventDataSpatialContainerBoundsChangedEXT extends Struct<XrEventDataSpatialContainerBoundsChangedEXT> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        SPATIALCONTAINER,
        BOUNDS,
        INFINITEBOUNDS,
        BOUNDSMODE;

    static {
        XrExtent3Df.createSafe(NULL);

        Layout layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(XrExtent3Df.SIZEOF, XrExtent3Df.ALIGNOF),
            __member(4),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        NEXT = layout.offsetof(1);
        SPATIALCONTAINER = layout.offsetof(2);
        BOUNDS = layout.offsetof(3);
        INFINITEBOUNDS = layout.offsetof(4);
        BOUNDSMODE = layout.offsetof(5);
    }

    protected XrEventDataSpatialContainerBoundsChangedEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrEventDataSpatialContainerBoundsChangedEXT create(long address, @Nullable ByteBuffer container) {
        return new XrEventDataSpatialContainerBoundsChangedEXT(address, container);
    }

    /**
     * Creates a {@code XrEventDataSpatialContainerBoundsChangedEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrEventDataSpatialContainerBoundsChangedEXT(ByteBuffer container) {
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
    /** @return the value of the {@code spatialContainer} field. */
    @NativeType("XrSpatialContainerEXT")
    public long spatialContainer() { return nspatialContainer(address()); }
    /** @return a {@link XrExtent3Df} view of the {@code bounds} field. */
    public XrExtent3Df bounds() { return nbounds(address()); }
    /** @return the value of the {@code infiniteBounds} field. */
    @NativeType("XrBool32")
    public boolean infiniteBounds() { return ninfiniteBounds(address()) != 0; }
    /** @return the value of the {@code boundsMode} field. */
    @NativeType("XrSpatialContainerBoundsModeEXT")
    public int boundsMode() { return nboundsMode(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrEventDataSpatialContainerBoundsChangedEXT type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link EXTSpatialContainer#XR_TYPE_EVENT_DATA_SPATIAL_CONTAINER_BOUNDS_CHANGED_EXT TYPE_EVENT_DATA_SPATIAL_CONTAINER_BOUNDS_CHANGED_EXT} value to the {@code type} field. */
    public XrEventDataSpatialContainerBoundsChangedEXT type$Default() { return type(EXTSpatialContainer.XR_TYPE_EVENT_DATA_SPATIAL_CONTAINER_BOUNDS_CHANGED_EXT); }
    /** Sets the specified value to the {@code next} field. */
    public XrEventDataSpatialContainerBoundsChangedEXT next(@NativeType("void const *") long value) { nnext(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrEventDataSpatialContainerBoundsChangedEXT set(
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
    public XrEventDataSpatialContainerBoundsChangedEXT set(XrEventDataSpatialContainerBoundsChangedEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrEventDataSpatialContainerBoundsChangedEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrEventDataSpatialContainerBoundsChangedEXT malloc() {
        return new XrEventDataSpatialContainerBoundsChangedEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrEventDataSpatialContainerBoundsChangedEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrEventDataSpatialContainerBoundsChangedEXT calloc() {
        return new XrEventDataSpatialContainerBoundsChangedEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrEventDataSpatialContainerBoundsChangedEXT} instance allocated with {@link BufferUtils}. */
    public static XrEventDataSpatialContainerBoundsChangedEXT create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrEventDataSpatialContainerBoundsChangedEXT(memAddress(container), container);
    }

    /** Returns a new {@code XrEventDataSpatialContainerBoundsChangedEXT} instance for the specified memory address. */
    public static XrEventDataSpatialContainerBoundsChangedEXT create(long address) {
        return new XrEventDataSpatialContainerBoundsChangedEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrEventDataSpatialContainerBoundsChangedEXT createSafe(long address) {
        return address == NULL ? null : new XrEventDataSpatialContainerBoundsChangedEXT(address, null);
    }

    /** Downcasts the specified {@code XrEventDataBaseHeader} instance to {@code XrEventDataSpatialContainerBoundsChangedEXT}. */
    public static XrEventDataSpatialContainerBoundsChangedEXT create(XrEventDataBaseHeader value) {
        return new XrEventDataSpatialContainerBoundsChangedEXT(value.address(), __getContainer(value));
    }

    /**
     * Returns a new {@link XrEventDataSpatialContainerBoundsChangedEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrEventDataSpatialContainerBoundsChangedEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrEventDataSpatialContainerBoundsChangedEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrEventDataSpatialContainerBoundsChangedEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrEventDataSpatialContainerBoundsChangedEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrEventDataSpatialContainerBoundsChangedEXT.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrEventDataSpatialContainerBoundsChangedEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrEventDataSpatialContainerBoundsChangedEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrEventDataSpatialContainerBoundsChangedEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /** Downcasts the specified {@code XrEventDataBaseHeader.Buffer} instance to {@code XrEventDataSpatialContainerBoundsChangedEXT.Buffer}. */
    public static XrEventDataSpatialContainerBoundsChangedEXT.Buffer create(XrEventDataBaseHeader.Buffer value) {
        return new XrEventDataSpatialContainerBoundsChangedEXT.Buffer(value.address(), __getContainer(value), -1, 0, value.remaining(), value.remaining());
    }

    /**
     * Returns a new {@code XrEventDataSpatialContainerBoundsChangedEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrEventDataSpatialContainerBoundsChangedEXT malloc(MemoryStack stack) {
        return new XrEventDataSpatialContainerBoundsChangedEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrEventDataSpatialContainerBoundsChangedEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrEventDataSpatialContainerBoundsChangedEXT calloc(MemoryStack stack) {
        return new XrEventDataSpatialContainerBoundsChangedEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrEventDataSpatialContainerBoundsChangedEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrEventDataSpatialContainerBoundsChangedEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrEventDataSpatialContainerBoundsChangedEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrEventDataSpatialContainerBoundsChangedEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrEventDataSpatialContainerBoundsChangedEXT.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrEventDataSpatialContainerBoundsChangedEXT.NEXT); }
    /** Unsafe version of {@link #spatialContainer}. */
    public static long nspatialContainer(long struct) { return memGetAddress(struct + XrEventDataSpatialContainerBoundsChangedEXT.SPATIALCONTAINER); }
    /** Unsafe version of {@link #bounds}. */
    public static XrExtent3Df nbounds(long struct) { return XrExtent3Df.create(struct + XrEventDataSpatialContainerBoundsChangedEXT.BOUNDS); }
    /** Unsafe version of {@link #infiniteBounds}. */
    public static int ninfiniteBounds(long struct) { return memGetInt(struct + XrEventDataSpatialContainerBoundsChangedEXT.INFINITEBOUNDS); }
    /** Unsafe version of {@link #boundsMode}. */
    public static int nboundsMode(long struct) { return memGetInt(struct + XrEventDataSpatialContainerBoundsChangedEXT.BOUNDSMODE); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrEventDataSpatialContainerBoundsChangedEXT.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrEventDataSpatialContainerBoundsChangedEXT.NEXT, value); }

    // -----------------------------------

    /** An array of {@link XrEventDataSpatialContainerBoundsChangedEXT} structs. */
    public static class Buffer extends StructBuffer<XrEventDataSpatialContainerBoundsChangedEXT, Buffer> implements NativeResource {

        private static final XrEventDataSpatialContainerBoundsChangedEXT ELEMENT_FACTORY = XrEventDataSpatialContainerBoundsChangedEXT.create(-1L);

        /**
         * Creates a new {@code XrEventDataSpatialContainerBoundsChangedEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrEventDataSpatialContainerBoundsChangedEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrEventDataSpatialContainerBoundsChangedEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrEventDataSpatialContainerBoundsChangedEXT.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void const *")
        public long next() { return XrEventDataSpatialContainerBoundsChangedEXT.nnext(address()); }
        /** @return the value of the {@code spatialContainer} field. */
        @NativeType("XrSpatialContainerEXT")
        public long spatialContainer() { return XrEventDataSpatialContainerBoundsChangedEXT.nspatialContainer(address()); }
        /** @return a {@link XrExtent3Df} view of the {@code bounds} field. */
        public XrExtent3Df bounds() { return XrEventDataSpatialContainerBoundsChangedEXT.nbounds(address()); }
        /** @return the value of the {@code infiniteBounds} field. */
        @NativeType("XrBool32")
        public boolean infiniteBounds() { return XrEventDataSpatialContainerBoundsChangedEXT.ninfiniteBounds(address()) != 0; }
        /** @return the value of the {@code boundsMode} field. */
        @NativeType("XrSpatialContainerBoundsModeEXT")
        public int boundsMode() { return XrEventDataSpatialContainerBoundsChangedEXT.nboundsMode(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrEventDataSpatialContainerBoundsChangedEXT.Buffer type(@NativeType("XrStructureType") int value) { XrEventDataSpatialContainerBoundsChangedEXT.ntype(address(), value); return this; }
        /** Sets the {@link EXTSpatialContainer#XR_TYPE_EVENT_DATA_SPATIAL_CONTAINER_BOUNDS_CHANGED_EXT TYPE_EVENT_DATA_SPATIAL_CONTAINER_BOUNDS_CHANGED_EXT} value to the {@code type} field. */
        public XrEventDataSpatialContainerBoundsChangedEXT.Buffer type$Default() { return type(EXTSpatialContainer.XR_TYPE_EVENT_DATA_SPATIAL_CONTAINER_BOUNDS_CHANGED_EXT); }
        /** Sets the specified value to the {@code next} field. */
        public XrEventDataSpatialContainerBoundsChangedEXT.Buffer next(@NativeType("void const *") long value) { XrEventDataSpatialContainerBoundsChangedEXT.nnext(address(), value); return this; }

    }

}