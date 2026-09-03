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
 * <pre>{@code
 * struct XrSpatialContainerEndInfoEXT {
 *     XrStructureType type;
 *     void const * next;
 *     XrSpatialContainerEXT spatialContainer;
 * }}</pre>
 */
public class XrSpatialContainerEndInfoEXT extends Struct<XrSpatialContainerEndInfoEXT> implements NativeResource {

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

    protected XrSpatialContainerEndInfoEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrSpatialContainerEndInfoEXT create(long address, @Nullable ByteBuffer container) {
        return new XrSpatialContainerEndInfoEXT(address, container);
    }

    /**
     * Creates a {@code XrSpatialContainerEndInfoEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrSpatialContainerEndInfoEXT(ByteBuffer container) {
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
    public XrSpatialContainerEndInfoEXT type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link EXTSpatialContainerSelfRendering#XR_TYPE_SPATIAL_CONTAINER_END_INFO_EXT TYPE_SPATIAL_CONTAINER_END_INFO_EXT} value to the {@code type} field. */
    public XrSpatialContainerEndInfoEXT type$Default() { return type(EXTSpatialContainerSelfRendering.XR_TYPE_SPATIAL_CONTAINER_END_INFO_EXT); }
    /** Sets the specified value to the {@code next} field. */
    public XrSpatialContainerEndInfoEXT next(@NativeType("void const *") long value) { nnext(address(), value); return this; }
    /** Sets the specified value to the {@code spatialContainer} field. */
    public XrSpatialContainerEndInfoEXT spatialContainer(XrSpatialContainerEXT value) { nspatialContainer(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrSpatialContainerEndInfoEXT set(
        int type,
        long next,
        XrSpatialContainerEXT spatialContainer
    ) {
        type(type);
        next(next);
        spatialContainer(spatialContainer);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrSpatialContainerEndInfoEXT set(XrSpatialContainerEndInfoEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrSpatialContainerEndInfoEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrSpatialContainerEndInfoEXT malloc() {
        return new XrSpatialContainerEndInfoEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialContainerEndInfoEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrSpatialContainerEndInfoEXT calloc() {
        return new XrSpatialContainerEndInfoEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialContainerEndInfoEXT} instance allocated with {@link BufferUtils}. */
    public static XrSpatialContainerEndInfoEXT create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrSpatialContainerEndInfoEXT(memAddress(container), container);
    }

    /** Returns a new {@code XrSpatialContainerEndInfoEXT} instance for the specified memory address. */
    public static XrSpatialContainerEndInfoEXT create(long address) {
        return new XrSpatialContainerEndInfoEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrSpatialContainerEndInfoEXT createSafe(long address) {
        return address == NULL ? null : new XrSpatialContainerEndInfoEXT(address, null);
    }

    /**
     * Returns a new {@link XrSpatialContainerEndInfoEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerEndInfoEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrSpatialContainerEndInfoEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerEndInfoEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialContainerEndInfoEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerEndInfoEXT.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrSpatialContainerEndInfoEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerEndInfoEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrSpatialContainerEndInfoEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrSpatialContainerEndInfoEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialContainerEndInfoEXT malloc(MemoryStack stack) {
        return new XrSpatialContainerEndInfoEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrSpatialContainerEndInfoEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialContainerEndInfoEXT calloc(MemoryStack stack) {
        return new XrSpatialContainerEndInfoEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrSpatialContainerEndInfoEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerEndInfoEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialContainerEndInfoEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerEndInfoEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrSpatialContainerEndInfoEXT.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrSpatialContainerEndInfoEXT.NEXT); }
    /** Unsafe version of {@link #spatialContainer}. */
    public static long nspatialContainer(long struct) { return memGetAddress(struct + XrSpatialContainerEndInfoEXT.SPATIALCONTAINER); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrSpatialContainerEndInfoEXT.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrSpatialContainerEndInfoEXT.NEXT, value); }
    /** Unsafe version of {@link #spatialContainer(XrSpatialContainerEXT) spatialContainer}. */
    public static void nspatialContainer(long struct, XrSpatialContainerEXT value) { memPutAddress(struct + XrSpatialContainerEndInfoEXT.SPATIALCONTAINER, value.address()); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + XrSpatialContainerEndInfoEXT.SPATIALCONTAINER));
    }

    // -----------------------------------

    /** An array of {@link XrSpatialContainerEndInfoEXT} structs. */
    public static class Buffer extends StructBuffer<XrSpatialContainerEndInfoEXT, Buffer> implements NativeResource {

        private static final XrSpatialContainerEndInfoEXT ELEMENT_FACTORY = XrSpatialContainerEndInfoEXT.create(-1L);

        /**
         * Creates a new {@code XrSpatialContainerEndInfoEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrSpatialContainerEndInfoEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrSpatialContainerEndInfoEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrSpatialContainerEndInfoEXT.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void const *")
        public long next() { return XrSpatialContainerEndInfoEXT.nnext(address()); }
        /** @return the value of the {@code spatialContainer} field. */
        @NativeType("XrSpatialContainerEXT")
        public long spatialContainer() { return XrSpatialContainerEndInfoEXT.nspatialContainer(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrSpatialContainerEndInfoEXT.Buffer type(@NativeType("XrStructureType") int value) { XrSpatialContainerEndInfoEXT.ntype(address(), value); return this; }
        /** Sets the {@link EXTSpatialContainerSelfRendering#XR_TYPE_SPATIAL_CONTAINER_END_INFO_EXT TYPE_SPATIAL_CONTAINER_END_INFO_EXT} value to the {@code type} field. */
        public XrSpatialContainerEndInfoEXT.Buffer type$Default() { return type(EXTSpatialContainerSelfRendering.XR_TYPE_SPATIAL_CONTAINER_END_INFO_EXT); }
        /** Sets the specified value to the {@code next} field. */
        public XrSpatialContainerEndInfoEXT.Buffer next(@NativeType("void const *") long value) { XrSpatialContainerEndInfoEXT.nnext(address(), value); return this; }
        /** Sets the specified value to the {@code spatialContainer} field. */
        public XrSpatialContainerEndInfoEXT.Buffer spatialContainer(XrSpatialContainerEXT value) { XrSpatialContainerEndInfoEXT.nspatialContainer(address(), value); return this; }

    }

}