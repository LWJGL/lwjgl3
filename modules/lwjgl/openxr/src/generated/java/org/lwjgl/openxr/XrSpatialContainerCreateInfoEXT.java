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
 * struct XrSpatialContainerCreateInfoEXT {
 *     XrStructureType type;
 *     void const * next;
 *     XrSpatialContainerGraphicsPresentationEXT graphicsPresentation;
 *     {@link XrExtent3Df XrExtent3Df} suggestedBounds;
 * }</code></pre>
 */
public class XrSpatialContainerCreateInfoEXT extends Struct<XrSpatialContainerCreateInfoEXT> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        GRAPHICSPRESENTATION,
        SUGGESTEDBOUNDS;

    static {
        XrExtent3Df.createSafe(NULL);

        Layout layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(4),
            __member(XrExtent3Df.SIZEOF, XrExtent3Df.ALIGNOF)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        NEXT = layout.offsetof(1);
        GRAPHICSPRESENTATION = layout.offsetof(2);
        SUGGESTEDBOUNDS = layout.offsetof(3);
    }

    protected XrSpatialContainerCreateInfoEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrSpatialContainerCreateInfoEXT create(long address, @Nullable ByteBuffer container) {
        return new XrSpatialContainerCreateInfoEXT(address, container);
    }

    /**
     * Creates a {@code XrSpatialContainerCreateInfoEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrSpatialContainerCreateInfoEXT(ByteBuffer container) {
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
    /** @return the value of the {@code graphicsPresentation} field. */
    @NativeType("XrSpatialContainerGraphicsPresentationEXT")
    public int graphicsPresentation() { return ngraphicsPresentation(address()); }
    /** @return a {@link XrExtent3Df} view of the {@code suggestedBounds} field. */
    public XrExtent3Df suggestedBounds() { return nsuggestedBounds(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrSpatialContainerCreateInfoEXT type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link EXTSpatialContainer#XR_TYPE_SPATIAL_CONTAINER_CREATE_INFO_EXT TYPE_SPATIAL_CONTAINER_CREATE_INFO_EXT} value to the {@code type} field. */
    public XrSpatialContainerCreateInfoEXT type$Default() { return type(EXTSpatialContainer.XR_TYPE_SPATIAL_CONTAINER_CREATE_INFO_EXT); }
    /** Sets the specified value to the {@code next} field. */
    public XrSpatialContainerCreateInfoEXT next(@NativeType("void const *") long value) { nnext(address(), value); return this; }
    /** Sets the specified value to the {@code graphicsPresentation} field. */
    public XrSpatialContainerCreateInfoEXT graphicsPresentation(@NativeType("XrSpatialContainerGraphicsPresentationEXT") int value) { ngraphicsPresentation(address(), value); return this; }
    /** Copies the specified {@link XrExtent3Df} to the {@code suggestedBounds} field. */
    public XrSpatialContainerCreateInfoEXT suggestedBounds(XrExtent3Df value) { nsuggestedBounds(address(), value); return this; }
    /** Passes the {@code suggestedBounds} field to the specified {@link java.util.function.Consumer Consumer}. */
    public XrSpatialContainerCreateInfoEXT suggestedBounds(java.util.function.Consumer<XrExtent3Df> consumer) { consumer.accept(suggestedBounds()); return this; }

    /** Initializes this struct with the specified values. */
    public XrSpatialContainerCreateInfoEXT set(
        int type,
        long next,
        int graphicsPresentation,
        XrExtent3Df suggestedBounds
    ) {
        type(type);
        next(next);
        graphicsPresentation(graphicsPresentation);
        suggestedBounds(suggestedBounds);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrSpatialContainerCreateInfoEXT set(XrSpatialContainerCreateInfoEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrSpatialContainerCreateInfoEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrSpatialContainerCreateInfoEXT malloc() {
        return new XrSpatialContainerCreateInfoEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialContainerCreateInfoEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrSpatialContainerCreateInfoEXT calloc() {
        return new XrSpatialContainerCreateInfoEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialContainerCreateInfoEXT} instance allocated with {@link BufferUtils}. */
    public static XrSpatialContainerCreateInfoEXT create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrSpatialContainerCreateInfoEXT(memAddress(container), container);
    }

    /** Returns a new {@code XrSpatialContainerCreateInfoEXT} instance for the specified memory address. */
    public static XrSpatialContainerCreateInfoEXT create(long address) {
        return new XrSpatialContainerCreateInfoEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrSpatialContainerCreateInfoEXT createSafe(long address) {
        return address == NULL ? null : new XrSpatialContainerCreateInfoEXT(address, null);
    }

    /**
     * Returns a new {@link XrSpatialContainerCreateInfoEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerCreateInfoEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrSpatialContainerCreateInfoEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerCreateInfoEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialContainerCreateInfoEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerCreateInfoEXT.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrSpatialContainerCreateInfoEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerCreateInfoEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrSpatialContainerCreateInfoEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrSpatialContainerCreateInfoEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialContainerCreateInfoEXT malloc(MemoryStack stack) {
        return new XrSpatialContainerCreateInfoEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrSpatialContainerCreateInfoEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialContainerCreateInfoEXT calloc(MemoryStack stack) {
        return new XrSpatialContainerCreateInfoEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrSpatialContainerCreateInfoEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerCreateInfoEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialContainerCreateInfoEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerCreateInfoEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrSpatialContainerCreateInfoEXT.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrSpatialContainerCreateInfoEXT.NEXT); }
    /** Unsafe version of {@link #graphicsPresentation}. */
    public static int ngraphicsPresentation(long struct) { return memGetInt(struct + XrSpatialContainerCreateInfoEXT.GRAPHICSPRESENTATION); }
    /** Unsafe version of {@link #suggestedBounds}. */
    public static XrExtent3Df nsuggestedBounds(long struct) { return XrExtent3Df.create(struct + XrSpatialContainerCreateInfoEXT.SUGGESTEDBOUNDS); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrSpatialContainerCreateInfoEXT.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrSpatialContainerCreateInfoEXT.NEXT, value); }
    /** Unsafe version of {@link #graphicsPresentation(int) graphicsPresentation}. */
    public static void ngraphicsPresentation(long struct, int value) { memPutInt(struct + XrSpatialContainerCreateInfoEXT.GRAPHICSPRESENTATION, value); }
    /** Unsafe version of {@link #suggestedBounds(XrExtent3Df) suggestedBounds}. */
    public static void nsuggestedBounds(long struct, XrExtent3Df value) { memCopy(value.address(), struct + XrSpatialContainerCreateInfoEXT.SUGGESTEDBOUNDS, XrExtent3Df.SIZEOF); }

    // -----------------------------------

    /** An array of {@link XrSpatialContainerCreateInfoEXT} structs. */
    public static class Buffer extends StructBuffer<XrSpatialContainerCreateInfoEXT, Buffer> implements NativeResource {

        private static final XrSpatialContainerCreateInfoEXT ELEMENT_FACTORY = XrSpatialContainerCreateInfoEXT.create(-1L);

        /**
         * Creates a new {@code XrSpatialContainerCreateInfoEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrSpatialContainerCreateInfoEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrSpatialContainerCreateInfoEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrSpatialContainerCreateInfoEXT.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void const *")
        public long next() { return XrSpatialContainerCreateInfoEXT.nnext(address()); }
        /** @return the value of the {@code graphicsPresentation} field. */
        @NativeType("XrSpatialContainerGraphicsPresentationEXT")
        public int graphicsPresentation() { return XrSpatialContainerCreateInfoEXT.ngraphicsPresentation(address()); }
        /** @return a {@link XrExtent3Df} view of the {@code suggestedBounds} field. */
        public XrExtent3Df suggestedBounds() { return XrSpatialContainerCreateInfoEXT.nsuggestedBounds(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrSpatialContainerCreateInfoEXT.Buffer type(@NativeType("XrStructureType") int value) { XrSpatialContainerCreateInfoEXT.ntype(address(), value); return this; }
        /** Sets the {@link EXTSpatialContainer#XR_TYPE_SPATIAL_CONTAINER_CREATE_INFO_EXT TYPE_SPATIAL_CONTAINER_CREATE_INFO_EXT} value to the {@code type} field. */
        public XrSpatialContainerCreateInfoEXT.Buffer type$Default() { return type(EXTSpatialContainer.XR_TYPE_SPATIAL_CONTAINER_CREATE_INFO_EXT); }
        /** Sets the specified value to the {@code next} field. */
        public XrSpatialContainerCreateInfoEXT.Buffer next(@NativeType("void const *") long value) { XrSpatialContainerCreateInfoEXT.nnext(address(), value); return this; }
        /** Sets the specified value to the {@code graphicsPresentation} field. */
        public XrSpatialContainerCreateInfoEXT.Buffer graphicsPresentation(@NativeType("XrSpatialContainerGraphicsPresentationEXT") int value) { XrSpatialContainerCreateInfoEXT.ngraphicsPresentation(address(), value); return this; }
        /** Copies the specified {@link XrExtent3Df} to the {@code suggestedBounds} field. */
        public XrSpatialContainerCreateInfoEXT.Buffer suggestedBounds(XrExtent3Df value) { XrSpatialContainerCreateInfoEXT.nsuggestedBounds(address(), value); return this; }
        /** Passes the {@code suggestedBounds} field to the specified {@link java.util.function.Consumer Consumer}. */
        public XrSpatialContainerCreateInfoEXT.Buffer suggestedBounds(java.util.function.Consumer<XrExtent3Df> consumer) { consumer.accept(suggestedBounds()); return this; }

    }

}