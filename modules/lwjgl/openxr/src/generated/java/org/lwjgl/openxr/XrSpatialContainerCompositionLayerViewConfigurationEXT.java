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
 * struct XrSpatialContainerCompositionLayerViewConfigurationEXT {
 *     XrStructureType type;
 *     void const * next;
 *     XrViewConfigurationType viewConfigurationType;
 * }}</pre>
 */
public class XrSpatialContainerCompositionLayerViewConfigurationEXT extends Struct<XrSpatialContainerCompositionLayerViewConfigurationEXT> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        VIEWCONFIGURATIONTYPE;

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
        VIEWCONFIGURATIONTYPE = layout.offsetof(2);
    }

    protected XrSpatialContainerCompositionLayerViewConfigurationEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrSpatialContainerCompositionLayerViewConfigurationEXT create(long address, @Nullable ByteBuffer container) {
        return new XrSpatialContainerCompositionLayerViewConfigurationEXT(address, container);
    }

    /**
     * Creates a {@code XrSpatialContainerCompositionLayerViewConfigurationEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrSpatialContainerCompositionLayerViewConfigurationEXT(ByteBuffer container) {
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

    /** Sets the specified value to the {@code type} field. */
    public XrSpatialContainerCompositionLayerViewConfigurationEXT type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link EXTSpatialContainerSelfRendering#XR_TYPE_SPATIAL_CONTAINER_COMPOSITION_LAYER_VIEW_CONFIGURATION_EXT TYPE_SPATIAL_CONTAINER_COMPOSITION_LAYER_VIEW_CONFIGURATION_EXT} value to the {@code type} field. */
    public XrSpatialContainerCompositionLayerViewConfigurationEXT type$Default() { return type(EXTSpatialContainerSelfRendering.XR_TYPE_SPATIAL_CONTAINER_COMPOSITION_LAYER_VIEW_CONFIGURATION_EXT); }
    /** Sets the specified value to the {@code next} field. */
    public XrSpatialContainerCompositionLayerViewConfigurationEXT next(@NativeType("void const *") long value) { nnext(address(), value); return this; }
    /** Sets the specified value to the {@code viewConfigurationType} field. */
    public XrSpatialContainerCompositionLayerViewConfigurationEXT viewConfigurationType(@NativeType("XrViewConfigurationType") int value) { nviewConfigurationType(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrSpatialContainerCompositionLayerViewConfigurationEXT set(
        int type,
        long next,
        int viewConfigurationType
    ) {
        type(type);
        next(next);
        viewConfigurationType(viewConfigurationType);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrSpatialContainerCompositionLayerViewConfigurationEXT set(XrSpatialContainerCompositionLayerViewConfigurationEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrSpatialContainerCompositionLayerViewConfigurationEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrSpatialContainerCompositionLayerViewConfigurationEXT malloc() {
        return new XrSpatialContainerCompositionLayerViewConfigurationEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialContainerCompositionLayerViewConfigurationEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrSpatialContainerCompositionLayerViewConfigurationEXT calloc() {
        return new XrSpatialContainerCompositionLayerViewConfigurationEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialContainerCompositionLayerViewConfigurationEXT} instance allocated with {@link BufferUtils}. */
    public static XrSpatialContainerCompositionLayerViewConfigurationEXT create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrSpatialContainerCompositionLayerViewConfigurationEXT(memAddress(container), container);
    }

    /** Returns a new {@code XrSpatialContainerCompositionLayerViewConfigurationEXT} instance for the specified memory address. */
    public static XrSpatialContainerCompositionLayerViewConfigurationEXT create(long address) {
        return new XrSpatialContainerCompositionLayerViewConfigurationEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrSpatialContainerCompositionLayerViewConfigurationEXT createSafe(long address) {
        return address == NULL ? null : new XrSpatialContainerCompositionLayerViewConfigurationEXT(address, null);
    }

    /**
     * Returns a new {@link XrSpatialContainerCompositionLayerViewConfigurationEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerCompositionLayerViewConfigurationEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrSpatialContainerCompositionLayerViewConfigurationEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerCompositionLayerViewConfigurationEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialContainerCompositionLayerViewConfigurationEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerCompositionLayerViewConfigurationEXT.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrSpatialContainerCompositionLayerViewConfigurationEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerCompositionLayerViewConfigurationEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrSpatialContainerCompositionLayerViewConfigurationEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrSpatialContainerCompositionLayerViewConfigurationEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialContainerCompositionLayerViewConfigurationEXT malloc(MemoryStack stack) {
        return new XrSpatialContainerCompositionLayerViewConfigurationEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrSpatialContainerCompositionLayerViewConfigurationEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialContainerCompositionLayerViewConfigurationEXT calloc(MemoryStack stack) {
        return new XrSpatialContainerCompositionLayerViewConfigurationEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrSpatialContainerCompositionLayerViewConfigurationEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerCompositionLayerViewConfigurationEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialContainerCompositionLayerViewConfigurationEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerCompositionLayerViewConfigurationEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrSpatialContainerCompositionLayerViewConfigurationEXT.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrSpatialContainerCompositionLayerViewConfigurationEXT.NEXT); }
    /** Unsafe version of {@link #viewConfigurationType}. */
    public static int nviewConfigurationType(long struct) { return memGetInt(struct + XrSpatialContainerCompositionLayerViewConfigurationEXT.VIEWCONFIGURATIONTYPE); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrSpatialContainerCompositionLayerViewConfigurationEXT.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrSpatialContainerCompositionLayerViewConfigurationEXT.NEXT, value); }
    /** Unsafe version of {@link #viewConfigurationType(int) viewConfigurationType}. */
    public static void nviewConfigurationType(long struct, int value) { memPutInt(struct + XrSpatialContainerCompositionLayerViewConfigurationEXT.VIEWCONFIGURATIONTYPE, value); }

    // -----------------------------------

    /** An array of {@link XrSpatialContainerCompositionLayerViewConfigurationEXT} structs. */
    public static class Buffer extends StructBuffer<XrSpatialContainerCompositionLayerViewConfigurationEXT, Buffer> implements NativeResource {

        private static final XrSpatialContainerCompositionLayerViewConfigurationEXT ELEMENT_FACTORY = XrSpatialContainerCompositionLayerViewConfigurationEXT.create(-1L);

        /**
         * Creates a new {@code XrSpatialContainerCompositionLayerViewConfigurationEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrSpatialContainerCompositionLayerViewConfigurationEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrSpatialContainerCompositionLayerViewConfigurationEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrSpatialContainerCompositionLayerViewConfigurationEXT.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void const *")
        public long next() { return XrSpatialContainerCompositionLayerViewConfigurationEXT.nnext(address()); }
        /** @return the value of the {@code viewConfigurationType} field. */
        @NativeType("XrViewConfigurationType")
        public int viewConfigurationType() { return XrSpatialContainerCompositionLayerViewConfigurationEXT.nviewConfigurationType(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrSpatialContainerCompositionLayerViewConfigurationEXT.Buffer type(@NativeType("XrStructureType") int value) { XrSpatialContainerCompositionLayerViewConfigurationEXT.ntype(address(), value); return this; }
        /** Sets the {@link EXTSpatialContainerSelfRendering#XR_TYPE_SPATIAL_CONTAINER_COMPOSITION_LAYER_VIEW_CONFIGURATION_EXT TYPE_SPATIAL_CONTAINER_COMPOSITION_LAYER_VIEW_CONFIGURATION_EXT} value to the {@code type} field. */
        public XrSpatialContainerCompositionLayerViewConfigurationEXT.Buffer type$Default() { return type(EXTSpatialContainerSelfRendering.XR_TYPE_SPATIAL_CONTAINER_COMPOSITION_LAYER_VIEW_CONFIGURATION_EXT); }
        /** Sets the specified value to the {@code next} field. */
        public XrSpatialContainerCompositionLayerViewConfigurationEXT.Buffer next(@NativeType("void const *") long value) { XrSpatialContainerCompositionLayerViewConfigurationEXT.nnext(address(), value); return this; }
        /** Sets the specified value to the {@code viewConfigurationType} field. */
        public XrSpatialContainerCompositionLayerViewConfigurationEXT.Buffer viewConfigurationType(@NativeType("XrViewConfigurationType") int value) { XrSpatialContainerCompositionLayerViewConfigurationEXT.nviewConfigurationType(address(), value); return this; }

    }

}