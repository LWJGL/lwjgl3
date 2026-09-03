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
 * struct XrSpatialContainerViewLocateInfoEXT {
 *     XrStructureType type;
 *     void const * next;
 *     XrViewConfigurationType viewConfigurationType;
 *     XrSpace space;
 *     XrSpatialContainerEXT spatialContainer;
 * }}</pre>
 */
public class XrSpatialContainerViewLocateInfoEXT extends Struct<XrSpatialContainerViewLocateInfoEXT> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        VIEWCONFIGURATIONTYPE,
        SPACE,
        SPATIALCONTAINER;

    static {
        Layout layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(4),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        NEXT = layout.offsetof(1);
        VIEWCONFIGURATIONTYPE = layout.offsetof(2);
        SPACE = layout.offsetof(3);
        SPATIALCONTAINER = layout.offsetof(4);
    }

    protected XrSpatialContainerViewLocateInfoEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrSpatialContainerViewLocateInfoEXT create(long address, @Nullable ByteBuffer container) {
        return new XrSpatialContainerViewLocateInfoEXT(address, container);
    }

    /**
     * Creates a {@code XrSpatialContainerViewLocateInfoEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrSpatialContainerViewLocateInfoEXT(ByteBuffer container) {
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
    /** @return the value of the {@code viewConfigurationType} field. */
    @NativeType("XrViewConfigurationType")
    public int viewConfigurationType() { return nviewConfigurationType(address()); }
    /** @return the value of the {@code space} field. */
    @NativeType("XrSpace")
    public long space() { return nspace(address()); }
    /** @return the value of the {@code spatialContainer} field. */
    @NativeType("XrSpatialContainerEXT")
    public long spatialContainer() { return nspatialContainer(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrSpatialContainerViewLocateInfoEXT type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link EXTSpatialContainerSelfRendering#XR_TYPE_SPATIAL_CONTAINER_VIEW_LOCATE_INFO_EXT TYPE_SPATIAL_CONTAINER_VIEW_LOCATE_INFO_EXT} value to the {@code type} field. */
    public XrSpatialContainerViewLocateInfoEXT type$Default() { return type(EXTSpatialContainerSelfRendering.XR_TYPE_SPATIAL_CONTAINER_VIEW_LOCATE_INFO_EXT); }
    /** Sets the specified value to the {@code next} field. */
    public XrSpatialContainerViewLocateInfoEXT next(@NativeType("void const *") long value) { nnext(address(), value); return this; }
    /** Sets the specified value to the {@code viewConfigurationType} field. */
    public XrSpatialContainerViewLocateInfoEXT viewConfigurationType(@NativeType("XrViewConfigurationType") int value) { nviewConfigurationType(address(), value); return this; }
    /** Sets the specified value to the {@code space} field. */
    public XrSpatialContainerViewLocateInfoEXT space(XrSpace value) { nspace(address(), value); return this; }
    /** Sets the specified value to the {@code spatialContainer} field. */
    public XrSpatialContainerViewLocateInfoEXT spatialContainer(XrSpatialContainerEXT value) { nspatialContainer(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrSpatialContainerViewLocateInfoEXT set(
        int type,
        long next,
        int viewConfigurationType,
        XrSpace space,
        XrSpatialContainerEXT spatialContainer
    ) {
        type(type);
        next(next);
        viewConfigurationType(viewConfigurationType);
        space(space);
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
    public XrSpatialContainerViewLocateInfoEXT set(XrSpatialContainerViewLocateInfoEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrSpatialContainerViewLocateInfoEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrSpatialContainerViewLocateInfoEXT malloc() {
        return new XrSpatialContainerViewLocateInfoEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialContainerViewLocateInfoEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrSpatialContainerViewLocateInfoEXT calloc() {
        return new XrSpatialContainerViewLocateInfoEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialContainerViewLocateInfoEXT} instance allocated with {@link BufferUtils}. */
    public static XrSpatialContainerViewLocateInfoEXT create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrSpatialContainerViewLocateInfoEXT(memAddress(container), container);
    }

    /** Returns a new {@code XrSpatialContainerViewLocateInfoEXT} instance for the specified memory address. */
    public static XrSpatialContainerViewLocateInfoEXT create(long address) {
        return new XrSpatialContainerViewLocateInfoEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrSpatialContainerViewLocateInfoEXT createSafe(long address) {
        return address == NULL ? null : new XrSpatialContainerViewLocateInfoEXT(address, null);
    }

    /**
     * Returns a new {@link XrSpatialContainerViewLocateInfoEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerViewLocateInfoEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrSpatialContainerViewLocateInfoEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerViewLocateInfoEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialContainerViewLocateInfoEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerViewLocateInfoEXT.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrSpatialContainerViewLocateInfoEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerViewLocateInfoEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrSpatialContainerViewLocateInfoEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrSpatialContainerViewLocateInfoEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialContainerViewLocateInfoEXT malloc(MemoryStack stack) {
        return new XrSpatialContainerViewLocateInfoEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrSpatialContainerViewLocateInfoEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialContainerViewLocateInfoEXT calloc(MemoryStack stack) {
        return new XrSpatialContainerViewLocateInfoEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrSpatialContainerViewLocateInfoEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerViewLocateInfoEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialContainerViewLocateInfoEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerViewLocateInfoEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrSpatialContainerViewLocateInfoEXT.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrSpatialContainerViewLocateInfoEXT.NEXT); }
    /** Unsafe version of {@link #viewConfigurationType}. */
    public static int nviewConfigurationType(long struct) { return memGetInt(struct + XrSpatialContainerViewLocateInfoEXT.VIEWCONFIGURATIONTYPE); }
    /** Unsafe version of {@link #space}. */
    public static long nspace(long struct) { return memGetAddress(struct + XrSpatialContainerViewLocateInfoEXT.SPACE); }
    /** Unsafe version of {@link #spatialContainer}. */
    public static long nspatialContainer(long struct) { return memGetAddress(struct + XrSpatialContainerViewLocateInfoEXT.SPATIALCONTAINER); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrSpatialContainerViewLocateInfoEXT.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrSpatialContainerViewLocateInfoEXT.NEXT, value); }
    /** Unsafe version of {@link #viewConfigurationType(int) viewConfigurationType}. */
    public static void nviewConfigurationType(long struct, int value) { memPutInt(struct + XrSpatialContainerViewLocateInfoEXT.VIEWCONFIGURATIONTYPE, value); }
    /** Unsafe version of {@link #space(XrSpace) space}. */
    public static void nspace(long struct, XrSpace value) { memPutAddress(struct + XrSpatialContainerViewLocateInfoEXT.SPACE, value.address()); }
    /** Unsafe version of {@link #spatialContainer(XrSpatialContainerEXT) spatialContainer}. */
    public static void nspatialContainer(long struct, XrSpatialContainerEXT value) { memPutAddress(struct + XrSpatialContainerViewLocateInfoEXT.SPATIALCONTAINER, value.address()); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + XrSpatialContainerViewLocateInfoEXT.SPACE));
        check(memGetAddress(struct + XrSpatialContainerViewLocateInfoEXT.SPATIALCONTAINER));
    }

    // -----------------------------------

    /** An array of {@link XrSpatialContainerViewLocateInfoEXT} structs. */
    public static class Buffer extends StructBuffer<XrSpatialContainerViewLocateInfoEXT, Buffer> implements NativeResource {

        private static final XrSpatialContainerViewLocateInfoEXT ELEMENT_FACTORY = XrSpatialContainerViewLocateInfoEXT.create(-1L);

        /**
         * Creates a new {@code XrSpatialContainerViewLocateInfoEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrSpatialContainerViewLocateInfoEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrSpatialContainerViewLocateInfoEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrSpatialContainerViewLocateInfoEXT.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void const *")
        public long next() { return XrSpatialContainerViewLocateInfoEXT.nnext(address()); }
        /** @return the value of the {@code viewConfigurationType} field. */
        @NativeType("XrViewConfigurationType")
        public int viewConfigurationType() { return XrSpatialContainerViewLocateInfoEXT.nviewConfigurationType(address()); }
        /** @return the value of the {@code space} field. */
        @NativeType("XrSpace")
        public long space() { return XrSpatialContainerViewLocateInfoEXT.nspace(address()); }
        /** @return the value of the {@code spatialContainer} field. */
        @NativeType("XrSpatialContainerEXT")
        public long spatialContainer() { return XrSpatialContainerViewLocateInfoEXT.nspatialContainer(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrSpatialContainerViewLocateInfoEXT.Buffer type(@NativeType("XrStructureType") int value) { XrSpatialContainerViewLocateInfoEXT.ntype(address(), value); return this; }
        /** Sets the {@link EXTSpatialContainerSelfRendering#XR_TYPE_SPATIAL_CONTAINER_VIEW_LOCATE_INFO_EXT TYPE_SPATIAL_CONTAINER_VIEW_LOCATE_INFO_EXT} value to the {@code type} field. */
        public XrSpatialContainerViewLocateInfoEXT.Buffer type$Default() { return type(EXTSpatialContainerSelfRendering.XR_TYPE_SPATIAL_CONTAINER_VIEW_LOCATE_INFO_EXT); }
        /** Sets the specified value to the {@code next} field. */
        public XrSpatialContainerViewLocateInfoEXT.Buffer next(@NativeType("void const *") long value) { XrSpatialContainerViewLocateInfoEXT.nnext(address(), value); return this; }
        /** Sets the specified value to the {@code viewConfigurationType} field. */
        public XrSpatialContainerViewLocateInfoEXT.Buffer viewConfigurationType(@NativeType("XrViewConfigurationType") int value) { XrSpatialContainerViewLocateInfoEXT.nviewConfigurationType(address(), value); return this; }
        /** Sets the specified value to the {@code space} field. */
        public XrSpatialContainerViewLocateInfoEXT.Buffer space(XrSpace value) { XrSpatialContainerViewLocateInfoEXT.nspace(address(), value); return this; }
        /** Sets the specified value to the {@code spatialContainer} field. */
        public XrSpatialContainerViewLocateInfoEXT.Buffer spatialContainer(XrSpatialContainerEXT value) { XrSpatialContainerViewLocateInfoEXT.nspatialContainer(address(), value); return this; }

    }

}