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
 * struct XrEventDataSpatialContainerVisibleRequestDeniedEXT {
 *     XrStructureType type;
 *     void const * next;
 *     XrSpatialContainerEXT spatialContainer;
 * }}</pre>
 */
public class XrEventDataSpatialContainerVisibleRequestDeniedEXT extends Struct<XrEventDataSpatialContainerVisibleRequestDeniedEXT> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        SPATIALCONTAINER;

    static {
        Layout layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        NEXT = layout.offsetof(1);
        SPATIALCONTAINER = layout.offsetof(2);
    }

    protected XrEventDataSpatialContainerVisibleRequestDeniedEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrEventDataSpatialContainerVisibleRequestDeniedEXT create(long address, @Nullable ByteBuffer container) {
        return new XrEventDataSpatialContainerVisibleRequestDeniedEXT(address, container);
    }

    /**
     * Creates a {@code XrEventDataSpatialContainerVisibleRequestDeniedEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrEventDataSpatialContainerVisibleRequestDeniedEXT(ByteBuffer container) {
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

    /** Sets the specified value to the {@code type} field. */
    public XrEventDataSpatialContainerVisibleRequestDeniedEXT type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link EXTSpatialContainer#XR_TYPE_EVENT_DATA_SPATIAL_CONTAINER_VISIBLE_REQUEST_DENIED_EXT TYPE_EVENT_DATA_SPATIAL_CONTAINER_VISIBLE_REQUEST_DENIED_EXT} value to the {@code type} field. */
    public XrEventDataSpatialContainerVisibleRequestDeniedEXT type$Default() { return type(EXTSpatialContainer.XR_TYPE_EVENT_DATA_SPATIAL_CONTAINER_VISIBLE_REQUEST_DENIED_EXT); }
    /** Sets the specified value to the {@code next} field. */
    public XrEventDataSpatialContainerVisibleRequestDeniedEXT next(@NativeType("void const *") long value) { nnext(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrEventDataSpatialContainerVisibleRequestDeniedEXT set(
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
    public XrEventDataSpatialContainerVisibleRequestDeniedEXT set(XrEventDataSpatialContainerVisibleRequestDeniedEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrEventDataSpatialContainerVisibleRequestDeniedEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrEventDataSpatialContainerVisibleRequestDeniedEXT malloc() {
        return new XrEventDataSpatialContainerVisibleRequestDeniedEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrEventDataSpatialContainerVisibleRequestDeniedEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrEventDataSpatialContainerVisibleRequestDeniedEXT calloc() {
        return new XrEventDataSpatialContainerVisibleRequestDeniedEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrEventDataSpatialContainerVisibleRequestDeniedEXT} instance allocated with {@link BufferUtils}. */
    public static XrEventDataSpatialContainerVisibleRequestDeniedEXT create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrEventDataSpatialContainerVisibleRequestDeniedEXT(memAddress(container), container);
    }

    /** Returns a new {@code XrEventDataSpatialContainerVisibleRequestDeniedEXT} instance for the specified memory address. */
    public static XrEventDataSpatialContainerVisibleRequestDeniedEXT create(long address) {
        return new XrEventDataSpatialContainerVisibleRequestDeniedEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrEventDataSpatialContainerVisibleRequestDeniedEXT createSafe(long address) {
        return address == NULL ? null : new XrEventDataSpatialContainerVisibleRequestDeniedEXT(address, null);
    }

    /** Downcasts the specified {@code XrEventDataBaseHeader} instance to {@code XrEventDataSpatialContainerVisibleRequestDeniedEXT}. */
    public static XrEventDataSpatialContainerVisibleRequestDeniedEXT create(XrEventDataBaseHeader value) {
        return new XrEventDataSpatialContainerVisibleRequestDeniedEXT(value.address(), __getContainer(value));
    }

    /**
     * Returns a new {@link XrEventDataSpatialContainerVisibleRequestDeniedEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrEventDataSpatialContainerVisibleRequestDeniedEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrEventDataSpatialContainerVisibleRequestDeniedEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrEventDataSpatialContainerVisibleRequestDeniedEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrEventDataSpatialContainerVisibleRequestDeniedEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrEventDataSpatialContainerVisibleRequestDeniedEXT.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrEventDataSpatialContainerVisibleRequestDeniedEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrEventDataSpatialContainerVisibleRequestDeniedEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrEventDataSpatialContainerVisibleRequestDeniedEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /** Downcasts the specified {@code XrEventDataBaseHeader.Buffer} instance to {@code XrEventDataSpatialContainerVisibleRequestDeniedEXT.Buffer}. */
    public static XrEventDataSpatialContainerVisibleRequestDeniedEXT.Buffer create(XrEventDataBaseHeader.Buffer value) {
        return new XrEventDataSpatialContainerVisibleRequestDeniedEXT.Buffer(value.address(), __getContainer(value), -1, 0, value.remaining(), value.remaining());
    }

    /**
     * Returns a new {@code XrEventDataSpatialContainerVisibleRequestDeniedEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrEventDataSpatialContainerVisibleRequestDeniedEXT malloc(MemoryStack stack) {
        return new XrEventDataSpatialContainerVisibleRequestDeniedEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrEventDataSpatialContainerVisibleRequestDeniedEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrEventDataSpatialContainerVisibleRequestDeniedEXT calloc(MemoryStack stack) {
        return new XrEventDataSpatialContainerVisibleRequestDeniedEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrEventDataSpatialContainerVisibleRequestDeniedEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrEventDataSpatialContainerVisibleRequestDeniedEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrEventDataSpatialContainerVisibleRequestDeniedEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrEventDataSpatialContainerVisibleRequestDeniedEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrEventDataSpatialContainerVisibleRequestDeniedEXT.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrEventDataSpatialContainerVisibleRequestDeniedEXT.NEXT); }
    /** Unsafe version of {@link #spatialContainer}. */
    public static long nspatialContainer(long struct) { return memGetAddress(struct + XrEventDataSpatialContainerVisibleRequestDeniedEXT.SPATIALCONTAINER); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrEventDataSpatialContainerVisibleRequestDeniedEXT.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrEventDataSpatialContainerVisibleRequestDeniedEXT.NEXT, value); }

    // -----------------------------------

    /** An array of {@link XrEventDataSpatialContainerVisibleRequestDeniedEXT} structs. */
    public static class Buffer extends StructBuffer<XrEventDataSpatialContainerVisibleRequestDeniedEXT, Buffer> implements NativeResource {

        private static final XrEventDataSpatialContainerVisibleRequestDeniedEXT ELEMENT_FACTORY = XrEventDataSpatialContainerVisibleRequestDeniedEXT.create(-1L);

        /**
         * Creates a new {@code XrEventDataSpatialContainerVisibleRequestDeniedEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrEventDataSpatialContainerVisibleRequestDeniedEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrEventDataSpatialContainerVisibleRequestDeniedEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrEventDataSpatialContainerVisibleRequestDeniedEXT.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void const *")
        public long next() { return XrEventDataSpatialContainerVisibleRequestDeniedEXT.nnext(address()); }
        /** @return the value of the {@code spatialContainer} field. */
        @NativeType("XrSpatialContainerEXT")
        public long spatialContainer() { return XrEventDataSpatialContainerVisibleRequestDeniedEXT.nspatialContainer(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrEventDataSpatialContainerVisibleRequestDeniedEXT.Buffer type(@NativeType("XrStructureType") int value) { XrEventDataSpatialContainerVisibleRequestDeniedEXT.ntype(address(), value); return this; }
        /** Sets the {@link EXTSpatialContainer#XR_TYPE_EVENT_DATA_SPATIAL_CONTAINER_VISIBLE_REQUEST_DENIED_EXT TYPE_EVENT_DATA_SPATIAL_CONTAINER_VISIBLE_REQUEST_DENIED_EXT} value to the {@code type} field. */
        public XrEventDataSpatialContainerVisibleRequestDeniedEXT.Buffer type$Default() { return type(EXTSpatialContainer.XR_TYPE_EVENT_DATA_SPATIAL_CONTAINER_VISIBLE_REQUEST_DENIED_EXT); }
        /** Sets the specified value to the {@code next} field. */
        public XrEventDataSpatialContainerVisibleRequestDeniedEXT.Buffer next(@NativeType("void const *") long value) { XrEventDataSpatialContainerVisibleRequestDeniedEXT.nnext(address(), value); return this; }

    }

}