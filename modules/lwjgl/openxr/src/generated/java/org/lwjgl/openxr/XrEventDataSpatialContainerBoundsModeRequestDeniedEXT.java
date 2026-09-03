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
 * struct XrEventDataSpatialContainerBoundsModeRequestDeniedEXT {
 *     XrStructureType type;
 *     void const * next;
 *     XrSpatialContainerEXT spatialContainer;
 * }}</pre>
 */
public class XrEventDataSpatialContainerBoundsModeRequestDeniedEXT extends Struct<XrEventDataSpatialContainerBoundsModeRequestDeniedEXT> implements NativeResource {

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

    protected XrEventDataSpatialContainerBoundsModeRequestDeniedEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrEventDataSpatialContainerBoundsModeRequestDeniedEXT create(long address, @Nullable ByteBuffer container) {
        return new XrEventDataSpatialContainerBoundsModeRequestDeniedEXT(address, container);
    }

    /**
     * Creates a {@code XrEventDataSpatialContainerBoundsModeRequestDeniedEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrEventDataSpatialContainerBoundsModeRequestDeniedEXT(ByteBuffer container) {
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
    public XrEventDataSpatialContainerBoundsModeRequestDeniedEXT type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link EXTSpatialContainer#XR_TYPE_EVENT_DATA_SPATIAL_CONTAINER_BOUNDS_MODE_REQUEST_DENIED_EXT TYPE_EVENT_DATA_SPATIAL_CONTAINER_BOUNDS_MODE_REQUEST_DENIED_EXT} value to the {@code type} field. */
    public XrEventDataSpatialContainerBoundsModeRequestDeniedEXT type$Default() { return type(EXTSpatialContainer.XR_TYPE_EVENT_DATA_SPATIAL_CONTAINER_BOUNDS_MODE_REQUEST_DENIED_EXT); }
    /** Sets the specified value to the {@code next} field. */
    public XrEventDataSpatialContainerBoundsModeRequestDeniedEXT next(@NativeType("void const *") long value) { nnext(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrEventDataSpatialContainerBoundsModeRequestDeniedEXT set(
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
    public XrEventDataSpatialContainerBoundsModeRequestDeniedEXT set(XrEventDataSpatialContainerBoundsModeRequestDeniedEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrEventDataSpatialContainerBoundsModeRequestDeniedEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrEventDataSpatialContainerBoundsModeRequestDeniedEXT malloc() {
        return new XrEventDataSpatialContainerBoundsModeRequestDeniedEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrEventDataSpatialContainerBoundsModeRequestDeniedEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrEventDataSpatialContainerBoundsModeRequestDeniedEXT calloc() {
        return new XrEventDataSpatialContainerBoundsModeRequestDeniedEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrEventDataSpatialContainerBoundsModeRequestDeniedEXT} instance allocated with {@link BufferUtils}. */
    public static XrEventDataSpatialContainerBoundsModeRequestDeniedEXT create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrEventDataSpatialContainerBoundsModeRequestDeniedEXT(memAddress(container), container);
    }

    /** Returns a new {@code XrEventDataSpatialContainerBoundsModeRequestDeniedEXT} instance for the specified memory address. */
    public static XrEventDataSpatialContainerBoundsModeRequestDeniedEXT create(long address) {
        return new XrEventDataSpatialContainerBoundsModeRequestDeniedEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrEventDataSpatialContainerBoundsModeRequestDeniedEXT createSafe(long address) {
        return address == NULL ? null : new XrEventDataSpatialContainerBoundsModeRequestDeniedEXT(address, null);
    }

    /** Downcasts the specified {@code XrEventDataBaseHeader} instance to {@code XrEventDataSpatialContainerBoundsModeRequestDeniedEXT}. */
    public static XrEventDataSpatialContainerBoundsModeRequestDeniedEXT create(XrEventDataBaseHeader value) {
        return new XrEventDataSpatialContainerBoundsModeRequestDeniedEXT(value.address(), __getContainer(value));
    }

    /**
     * Returns a new {@link XrEventDataSpatialContainerBoundsModeRequestDeniedEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrEventDataSpatialContainerBoundsModeRequestDeniedEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrEventDataSpatialContainerBoundsModeRequestDeniedEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrEventDataSpatialContainerBoundsModeRequestDeniedEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrEventDataSpatialContainerBoundsModeRequestDeniedEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrEventDataSpatialContainerBoundsModeRequestDeniedEXT.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrEventDataSpatialContainerBoundsModeRequestDeniedEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrEventDataSpatialContainerBoundsModeRequestDeniedEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrEventDataSpatialContainerBoundsModeRequestDeniedEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /** Downcasts the specified {@code XrEventDataBaseHeader.Buffer} instance to {@code XrEventDataSpatialContainerBoundsModeRequestDeniedEXT.Buffer}. */
    public static XrEventDataSpatialContainerBoundsModeRequestDeniedEXT.Buffer create(XrEventDataBaseHeader.Buffer value) {
        return new XrEventDataSpatialContainerBoundsModeRequestDeniedEXT.Buffer(value.address(), __getContainer(value), -1, 0, value.remaining(), value.remaining());
    }

    /**
     * Returns a new {@code XrEventDataSpatialContainerBoundsModeRequestDeniedEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrEventDataSpatialContainerBoundsModeRequestDeniedEXT malloc(MemoryStack stack) {
        return new XrEventDataSpatialContainerBoundsModeRequestDeniedEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrEventDataSpatialContainerBoundsModeRequestDeniedEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrEventDataSpatialContainerBoundsModeRequestDeniedEXT calloc(MemoryStack stack) {
        return new XrEventDataSpatialContainerBoundsModeRequestDeniedEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrEventDataSpatialContainerBoundsModeRequestDeniedEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrEventDataSpatialContainerBoundsModeRequestDeniedEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrEventDataSpatialContainerBoundsModeRequestDeniedEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrEventDataSpatialContainerBoundsModeRequestDeniedEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrEventDataSpatialContainerBoundsModeRequestDeniedEXT.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrEventDataSpatialContainerBoundsModeRequestDeniedEXT.NEXT); }
    /** Unsafe version of {@link #spatialContainer}. */
    public static long nspatialContainer(long struct) { return memGetAddress(struct + XrEventDataSpatialContainerBoundsModeRequestDeniedEXT.SPATIALCONTAINER); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrEventDataSpatialContainerBoundsModeRequestDeniedEXT.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrEventDataSpatialContainerBoundsModeRequestDeniedEXT.NEXT, value); }

    // -----------------------------------

    /** An array of {@link XrEventDataSpatialContainerBoundsModeRequestDeniedEXT} structs. */
    public static class Buffer extends StructBuffer<XrEventDataSpatialContainerBoundsModeRequestDeniedEXT, Buffer> implements NativeResource {

        private static final XrEventDataSpatialContainerBoundsModeRequestDeniedEXT ELEMENT_FACTORY = XrEventDataSpatialContainerBoundsModeRequestDeniedEXT.create(-1L);

        /**
         * Creates a new {@code XrEventDataSpatialContainerBoundsModeRequestDeniedEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrEventDataSpatialContainerBoundsModeRequestDeniedEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrEventDataSpatialContainerBoundsModeRequestDeniedEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrEventDataSpatialContainerBoundsModeRequestDeniedEXT.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void const *")
        public long next() { return XrEventDataSpatialContainerBoundsModeRequestDeniedEXT.nnext(address()); }
        /** @return the value of the {@code spatialContainer} field. */
        @NativeType("XrSpatialContainerEXT")
        public long spatialContainer() { return XrEventDataSpatialContainerBoundsModeRequestDeniedEXT.nspatialContainer(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrEventDataSpatialContainerBoundsModeRequestDeniedEXT.Buffer type(@NativeType("XrStructureType") int value) { XrEventDataSpatialContainerBoundsModeRequestDeniedEXT.ntype(address(), value); return this; }
        /** Sets the {@link EXTSpatialContainer#XR_TYPE_EVENT_DATA_SPATIAL_CONTAINER_BOUNDS_MODE_REQUEST_DENIED_EXT TYPE_EVENT_DATA_SPATIAL_CONTAINER_BOUNDS_MODE_REQUEST_DENIED_EXT} value to the {@code type} field. */
        public XrEventDataSpatialContainerBoundsModeRequestDeniedEXT.Buffer type$Default() { return type(EXTSpatialContainer.XR_TYPE_EVENT_DATA_SPATIAL_CONTAINER_BOUNDS_MODE_REQUEST_DENIED_EXT); }
        /** Sets the specified value to the {@code next} field. */
        public XrEventDataSpatialContainerBoundsModeRequestDeniedEXT.Buffer next(@NativeType("void const *") long value) { XrEventDataSpatialContainerBoundsModeRequestDeniedEXT.nnext(address(), value); return this; }

    }

}