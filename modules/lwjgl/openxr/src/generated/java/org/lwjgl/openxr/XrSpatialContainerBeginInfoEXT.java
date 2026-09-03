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
 * struct XrSpatialContainerBeginInfoEXT {
 *     XrStructureType type;
 *     void const * next;
 *     XrSpatialContainerEXT spatialContainer;
 *     XrViewConfigurationType primaryViewConfigurationType;
 * }}</pre>
 */
public class XrSpatialContainerBeginInfoEXT extends Struct<XrSpatialContainerBeginInfoEXT> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        SPATIALCONTAINER,
        PRIMARYVIEWCONFIGURATIONTYPE;

    static {
        Layout layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        NEXT = layout.offsetof(1);
        SPATIALCONTAINER = layout.offsetof(2);
        PRIMARYVIEWCONFIGURATIONTYPE = layout.offsetof(3);
    }

    protected XrSpatialContainerBeginInfoEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrSpatialContainerBeginInfoEXT create(long address, @Nullable ByteBuffer container) {
        return new XrSpatialContainerBeginInfoEXT(address, container);
    }

    /**
     * Creates a {@code XrSpatialContainerBeginInfoEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrSpatialContainerBeginInfoEXT(ByteBuffer container) {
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
    /** @return the value of the {@code primaryViewConfigurationType} field. */
    @NativeType("XrViewConfigurationType")
    public int primaryViewConfigurationType() { return nprimaryViewConfigurationType(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrSpatialContainerBeginInfoEXT type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link EXTSpatialContainerSelfRendering#XR_TYPE_SPATIAL_CONTAINER_BEGIN_INFO_EXT TYPE_SPATIAL_CONTAINER_BEGIN_INFO_EXT} value to the {@code type} field. */
    public XrSpatialContainerBeginInfoEXT type$Default() { return type(EXTSpatialContainerSelfRendering.XR_TYPE_SPATIAL_CONTAINER_BEGIN_INFO_EXT); }
    /** Sets the specified value to the {@code next} field. */
    public XrSpatialContainerBeginInfoEXT next(@NativeType("void const *") long value) { nnext(address(), value); return this; }
    /** Sets the specified value to the {@code spatialContainer} field. */
    public XrSpatialContainerBeginInfoEXT spatialContainer(XrSpatialContainerEXT value) { nspatialContainer(address(), value); return this; }
    /** Sets the specified value to the {@code primaryViewConfigurationType} field. */
    public XrSpatialContainerBeginInfoEXT primaryViewConfigurationType(@NativeType("XrViewConfigurationType") int value) { nprimaryViewConfigurationType(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrSpatialContainerBeginInfoEXT set(
        int type,
        long next,
        XrSpatialContainerEXT spatialContainer,
        int primaryViewConfigurationType
    ) {
        type(type);
        next(next);
        spatialContainer(spatialContainer);
        primaryViewConfigurationType(primaryViewConfigurationType);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrSpatialContainerBeginInfoEXT set(XrSpatialContainerBeginInfoEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrSpatialContainerBeginInfoEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrSpatialContainerBeginInfoEXT malloc() {
        return new XrSpatialContainerBeginInfoEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialContainerBeginInfoEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrSpatialContainerBeginInfoEXT calloc() {
        return new XrSpatialContainerBeginInfoEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialContainerBeginInfoEXT} instance allocated with {@link BufferUtils}. */
    public static XrSpatialContainerBeginInfoEXT create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrSpatialContainerBeginInfoEXT(memAddress(container), container);
    }

    /** Returns a new {@code XrSpatialContainerBeginInfoEXT} instance for the specified memory address. */
    public static XrSpatialContainerBeginInfoEXT create(long address) {
        return new XrSpatialContainerBeginInfoEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrSpatialContainerBeginInfoEXT createSafe(long address) {
        return address == NULL ? null : new XrSpatialContainerBeginInfoEXT(address, null);
    }

    /**
     * Returns a new {@link XrSpatialContainerBeginInfoEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerBeginInfoEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrSpatialContainerBeginInfoEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerBeginInfoEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialContainerBeginInfoEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerBeginInfoEXT.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrSpatialContainerBeginInfoEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerBeginInfoEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrSpatialContainerBeginInfoEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrSpatialContainerBeginInfoEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialContainerBeginInfoEXT malloc(MemoryStack stack) {
        return new XrSpatialContainerBeginInfoEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrSpatialContainerBeginInfoEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialContainerBeginInfoEXT calloc(MemoryStack stack) {
        return new XrSpatialContainerBeginInfoEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrSpatialContainerBeginInfoEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerBeginInfoEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialContainerBeginInfoEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerBeginInfoEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrSpatialContainerBeginInfoEXT.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrSpatialContainerBeginInfoEXT.NEXT); }
    /** Unsafe version of {@link #spatialContainer}. */
    public static long nspatialContainer(long struct) { return memGetAddress(struct + XrSpatialContainerBeginInfoEXT.SPATIALCONTAINER); }
    /** Unsafe version of {@link #primaryViewConfigurationType}. */
    public static int nprimaryViewConfigurationType(long struct) { return memGetInt(struct + XrSpatialContainerBeginInfoEXT.PRIMARYVIEWCONFIGURATIONTYPE); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrSpatialContainerBeginInfoEXT.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrSpatialContainerBeginInfoEXT.NEXT, value); }
    /** Unsafe version of {@link #spatialContainer(XrSpatialContainerEXT) spatialContainer}. */
    public static void nspatialContainer(long struct, XrSpatialContainerEXT value) { memPutAddress(struct + XrSpatialContainerBeginInfoEXT.SPATIALCONTAINER, value.address()); }
    /** Unsafe version of {@link #primaryViewConfigurationType(int) primaryViewConfigurationType}. */
    public static void nprimaryViewConfigurationType(long struct, int value) { memPutInt(struct + XrSpatialContainerBeginInfoEXT.PRIMARYVIEWCONFIGURATIONTYPE, value); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + XrSpatialContainerBeginInfoEXT.SPATIALCONTAINER));
    }

    // -----------------------------------

    /** An array of {@link XrSpatialContainerBeginInfoEXT} structs. */
    public static class Buffer extends StructBuffer<XrSpatialContainerBeginInfoEXT, Buffer> implements NativeResource {

        private static final XrSpatialContainerBeginInfoEXT ELEMENT_FACTORY = XrSpatialContainerBeginInfoEXT.create(-1L);

        /**
         * Creates a new {@code XrSpatialContainerBeginInfoEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrSpatialContainerBeginInfoEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrSpatialContainerBeginInfoEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrSpatialContainerBeginInfoEXT.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void const *")
        public long next() { return XrSpatialContainerBeginInfoEXT.nnext(address()); }
        /** @return the value of the {@code spatialContainer} field. */
        @NativeType("XrSpatialContainerEXT")
        public long spatialContainer() { return XrSpatialContainerBeginInfoEXT.nspatialContainer(address()); }
        /** @return the value of the {@code primaryViewConfigurationType} field. */
        @NativeType("XrViewConfigurationType")
        public int primaryViewConfigurationType() { return XrSpatialContainerBeginInfoEXT.nprimaryViewConfigurationType(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrSpatialContainerBeginInfoEXT.Buffer type(@NativeType("XrStructureType") int value) { XrSpatialContainerBeginInfoEXT.ntype(address(), value); return this; }
        /** Sets the {@link EXTSpatialContainerSelfRendering#XR_TYPE_SPATIAL_CONTAINER_BEGIN_INFO_EXT TYPE_SPATIAL_CONTAINER_BEGIN_INFO_EXT} value to the {@code type} field. */
        public XrSpatialContainerBeginInfoEXT.Buffer type$Default() { return type(EXTSpatialContainerSelfRendering.XR_TYPE_SPATIAL_CONTAINER_BEGIN_INFO_EXT); }
        /** Sets the specified value to the {@code next} field. */
        public XrSpatialContainerBeginInfoEXT.Buffer next(@NativeType("void const *") long value) { XrSpatialContainerBeginInfoEXT.nnext(address(), value); return this; }
        /** Sets the specified value to the {@code spatialContainer} field. */
        public XrSpatialContainerBeginInfoEXT.Buffer spatialContainer(XrSpatialContainerEXT value) { XrSpatialContainerBeginInfoEXT.nspatialContainer(address(), value); return this; }
        /** Sets the specified value to the {@code primaryViewConfigurationType} field. */
        public XrSpatialContainerBeginInfoEXT.Buffer primaryViewConfigurationType(@NativeType("XrViewConfigurationType") int value) { XrSpatialContainerBeginInfoEXT.nprimaryViewConfigurationType(address(), value); return this; }

    }

}