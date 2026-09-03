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
 * struct XrSpatialContainerViewStateEXT {
 *     XrStructureType type;
 *     void * next;
 *     XrViewStateFlags viewStateFlags;
 *     XrViewConfigurationType viewConfigurationType;
 *     XrBool32 shouldSubmitLayers;
 *     {@link XrExtent2Di XrExtent2Di} recommendedImageExtent;
 * }</code></pre>
 */
public class XrSpatialContainerViewStateEXT extends Struct<XrSpatialContainerViewStateEXT> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        VIEWSTATEFLAGS,
        VIEWCONFIGURATIONTYPE,
        SHOULDSUBMITLAYERS,
        RECOMMENDEDIMAGEEXTENT;

    static {
        XrExtent2Di.createSafe(NULL);

        Layout layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(8),
            __member(4),
            __member(4),
            __member(XrExtent2Di.SIZEOF, XrExtent2Di.ALIGNOF)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        NEXT = layout.offsetof(1);
        VIEWSTATEFLAGS = layout.offsetof(2);
        VIEWCONFIGURATIONTYPE = layout.offsetof(3);
        SHOULDSUBMITLAYERS = layout.offsetof(4);
        RECOMMENDEDIMAGEEXTENT = layout.offsetof(5);
    }

    protected XrSpatialContainerViewStateEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrSpatialContainerViewStateEXT create(long address, @Nullable ByteBuffer container) {
        return new XrSpatialContainerViewStateEXT(address, container);
    }

    /**
     * Creates a {@code XrSpatialContainerViewStateEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrSpatialContainerViewStateEXT(ByteBuffer container) {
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
    /** @return the value of the {@code viewStateFlags} field. */
    @NativeType("XrViewStateFlags")
    public long viewStateFlags() { return nviewStateFlags(address()); }
    /** @return the value of the {@code viewConfigurationType} field. */
    @NativeType("XrViewConfigurationType")
    public int viewConfigurationType() { return nviewConfigurationType(address()); }
    /** @return the value of the {@code shouldSubmitLayers} field. */
    @NativeType("XrBool32")
    public boolean shouldSubmitLayers() { return nshouldSubmitLayers(address()) != 0; }
    /** @return a {@link XrExtent2Di} view of the {@code recommendedImageExtent} field. */
    public XrExtent2Di recommendedImageExtent() { return nrecommendedImageExtent(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrSpatialContainerViewStateEXT type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link EXTSpatialContainerSelfRendering#XR_TYPE_SPATIAL_CONTAINER_VIEW_STATE_EXT TYPE_SPATIAL_CONTAINER_VIEW_STATE_EXT} value to the {@code type} field. */
    public XrSpatialContainerViewStateEXT type$Default() { return type(EXTSpatialContainerSelfRendering.XR_TYPE_SPATIAL_CONTAINER_VIEW_STATE_EXT); }
    /** Sets the specified value to the {@code next} field. */
    public XrSpatialContainerViewStateEXT next(@NativeType("void *") long value) { nnext(address(), value); return this; }
    /** Sets the specified value to the {@code viewStateFlags} field. */
    public XrSpatialContainerViewStateEXT viewStateFlags(@NativeType("XrViewStateFlags") long value) { nviewStateFlags(address(), value); return this; }
    /** Sets the specified value to the {@code viewConfigurationType} field. */
    public XrSpatialContainerViewStateEXT viewConfigurationType(@NativeType("XrViewConfigurationType") int value) { nviewConfigurationType(address(), value); return this; }
    /** Sets the specified value to the {@code shouldSubmitLayers} field. */
    public XrSpatialContainerViewStateEXT shouldSubmitLayers(@NativeType("XrBool32") boolean value) { nshouldSubmitLayers(address(), value ? 1 : 0); return this; }
    /** Copies the specified {@link XrExtent2Di} to the {@code recommendedImageExtent} field. */
    public XrSpatialContainerViewStateEXT recommendedImageExtent(XrExtent2Di value) { nrecommendedImageExtent(address(), value); return this; }
    /** Passes the {@code recommendedImageExtent} field to the specified {@link java.util.function.Consumer Consumer}. */
    public XrSpatialContainerViewStateEXT recommendedImageExtent(java.util.function.Consumer<XrExtent2Di> consumer) { consumer.accept(recommendedImageExtent()); return this; }

    /** Initializes this struct with the specified values. */
    public XrSpatialContainerViewStateEXT set(
        int type,
        long next,
        long viewStateFlags,
        int viewConfigurationType,
        boolean shouldSubmitLayers,
        XrExtent2Di recommendedImageExtent
    ) {
        type(type);
        next(next);
        viewStateFlags(viewStateFlags);
        viewConfigurationType(viewConfigurationType);
        shouldSubmitLayers(shouldSubmitLayers);
        recommendedImageExtent(recommendedImageExtent);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrSpatialContainerViewStateEXT set(XrSpatialContainerViewStateEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrSpatialContainerViewStateEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrSpatialContainerViewStateEXT malloc() {
        return new XrSpatialContainerViewStateEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialContainerViewStateEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrSpatialContainerViewStateEXT calloc() {
        return new XrSpatialContainerViewStateEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialContainerViewStateEXT} instance allocated with {@link BufferUtils}. */
    public static XrSpatialContainerViewStateEXT create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrSpatialContainerViewStateEXT(memAddress(container), container);
    }

    /** Returns a new {@code XrSpatialContainerViewStateEXT} instance for the specified memory address. */
    public static XrSpatialContainerViewStateEXT create(long address) {
        return new XrSpatialContainerViewStateEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrSpatialContainerViewStateEXT createSafe(long address) {
        return address == NULL ? null : new XrSpatialContainerViewStateEXT(address, null);
    }

    /**
     * Returns a new {@link XrSpatialContainerViewStateEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerViewStateEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrSpatialContainerViewStateEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerViewStateEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialContainerViewStateEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerViewStateEXT.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrSpatialContainerViewStateEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerViewStateEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrSpatialContainerViewStateEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrSpatialContainerViewStateEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialContainerViewStateEXT malloc(MemoryStack stack) {
        return new XrSpatialContainerViewStateEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrSpatialContainerViewStateEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialContainerViewStateEXT calloc(MemoryStack stack) {
        return new XrSpatialContainerViewStateEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrSpatialContainerViewStateEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerViewStateEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialContainerViewStateEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerViewStateEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrSpatialContainerViewStateEXT.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrSpatialContainerViewStateEXT.NEXT); }
    /** Unsafe version of {@link #viewStateFlags}. */
    public static long nviewStateFlags(long struct) { return memGetLong(struct + XrSpatialContainerViewStateEXT.VIEWSTATEFLAGS); }
    /** Unsafe version of {@link #viewConfigurationType}. */
    public static int nviewConfigurationType(long struct) { return memGetInt(struct + XrSpatialContainerViewStateEXT.VIEWCONFIGURATIONTYPE); }
    /** Unsafe version of {@link #shouldSubmitLayers}. */
    public static int nshouldSubmitLayers(long struct) { return memGetInt(struct + XrSpatialContainerViewStateEXT.SHOULDSUBMITLAYERS); }
    /** Unsafe version of {@link #recommendedImageExtent}. */
    public static XrExtent2Di nrecommendedImageExtent(long struct) { return XrExtent2Di.create(struct + XrSpatialContainerViewStateEXT.RECOMMENDEDIMAGEEXTENT); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrSpatialContainerViewStateEXT.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrSpatialContainerViewStateEXT.NEXT, value); }
    /** Unsafe version of {@link #viewStateFlags(long) viewStateFlags}. */
    public static void nviewStateFlags(long struct, long value) { memPutLong(struct + XrSpatialContainerViewStateEXT.VIEWSTATEFLAGS, value); }
    /** Unsafe version of {@link #viewConfigurationType(int) viewConfigurationType}. */
    public static void nviewConfigurationType(long struct, int value) { memPutInt(struct + XrSpatialContainerViewStateEXT.VIEWCONFIGURATIONTYPE, value); }
    /** Unsafe version of {@link #shouldSubmitLayers(boolean) shouldSubmitLayers}. */
    public static void nshouldSubmitLayers(long struct, int value) { memPutInt(struct + XrSpatialContainerViewStateEXT.SHOULDSUBMITLAYERS, value); }
    /** Unsafe version of {@link #recommendedImageExtent(XrExtent2Di) recommendedImageExtent}. */
    public static void nrecommendedImageExtent(long struct, XrExtent2Di value) { memCopy(value.address(), struct + XrSpatialContainerViewStateEXT.RECOMMENDEDIMAGEEXTENT, XrExtent2Di.SIZEOF); }

    // -----------------------------------

    /** An array of {@link XrSpatialContainerViewStateEXT} structs. */
    public static class Buffer extends StructBuffer<XrSpatialContainerViewStateEXT, Buffer> implements NativeResource {

        private static final XrSpatialContainerViewStateEXT ELEMENT_FACTORY = XrSpatialContainerViewStateEXT.create(-1L);

        /**
         * Creates a new {@code XrSpatialContainerViewStateEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrSpatialContainerViewStateEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrSpatialContainerViewStateEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrSpatialContainerViewStateEXT.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void *")
        public long next() { return XrSpatialContainerViewStateEXT.nnext(address()); }
        /** @return the value of the {@code viewStateFlags} field. */
        @NativeType("XrViewStateFlags")
        public long viewStateFlags() { return XrSpatialContainerViewStateEXT.nviewStateFlags(address()); }
        /** @return the value of the {@code viewConfigurationType} field. */
        @NativeType("XrViewConfigurationType")
        public int viewConfigurationType() { return XrSpatialContainerViewStateEXT.nviewConfigurationType(address()); }
        /** @return the value of the {@code shouldSubmitLayers} field. */
        @NativeType("XrBool32")
        public boolean shouldSubmitLayers() { return XrSpatialContainerViewStateEXT.nshouldSubmitLayers(address()) != 0; }
        /** @return a {@link XrExtent2Di} view of the {@code recommendedImageExtent} field. */
        public XrExtent2Di recommendedImageExtent() { return XrSpatialContainerViewStateEXT.nrecommendedImageExtent(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrSpatialContainerViewStateEXT.Buffer type(@NativeType("XrStructureType") int value) { XrSpatialContainerViewStateEXT.ntype(address(), value); return this; }
        /** Sets the {@link EXTSpatialContainerSelfRendering#XR_TYPE_SPATIAL_CONTAINER_VIEW_STATE_EXT TYPE_SPATIAL_CONTAINER_VIEW_STATE_EXT} value to the {@code type} field. */
        public XrSpatialContainerViewStateEXT.Buffer type$Default() { return type(EXTSpatialContainerSelfRendering.XR_TYPE_SPATIAL_CONTAINER_VIEW_STATE_EXT); }
        /** Sets the specified value to the {@code next} field. */
        public XrSpatialContainerViewStateEXT.Buffer next(@NativeType("void *") long value) { XrSpatialContainerViewStateEXT.nnext(address(), value); return this; }
        /** Sets the specified value to the {@code viewStateFlags} field. */
        public XrSpatialContainerViewStateEXT.Buffer viewStateFlags(@NativeType("XrViewStateFlags") long value) { XrSpatialContainerViewStateEXT.nviewStateFlags(address(), value); return this; }
        /** Sets the specified value to the {@code viewConfigurationType} field. */
        public XrSpatialContainerViewStateEXT.Buffer viewConfigurationType(@NativeType("XrViewConfigurationType") int value) { XrSpatialContainerViewStateEXT.nviewConfigurationType(address(), value); return this; }
        /** Sets the specified value to the {@code shouldSubmitLayers} field. */
        public XrSpatialContainerViewStateEXT.Buffer shouldSubmitLayers(@NativeType("XrBool32") boolean value) { XrSpatialContainerViewStateEXT.nshouldSubmitLayers(address(), value ? 1 : 0); return this; }
        /** Copies the specified {@link XrExtent2Di} to the {@code recommendedImageExtent} field. */
        public XrSpatialContainerViewStateEXT.Buffer recommendedImageExtent(XrExtent2Di value) { XrSpatialContainerViewStateEXT.nrecommendedImageExtent(address(), value); return this; }
        /** Passes the {@code recommendedImageExtent} field to the specified {@link java.util.function.Consumer Consumer}. */
        public XrSpatialContainerViewStateEXT.Buffer recommendedImageExtent(java.util.function.Consumer<XrExtent2Di> consumer) { consumer.accept(recommendedImageExtent()); return this; }

    }

}