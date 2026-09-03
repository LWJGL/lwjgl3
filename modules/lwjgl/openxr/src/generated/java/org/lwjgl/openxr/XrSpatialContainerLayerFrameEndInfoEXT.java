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
 * <pre><code>
 * struct XrSpatialContainerLayerFrameEndInfoEXT {
 *     XrStructureType type;
 *     void const * next;
 *     uint32_t containerLayerCount;
 *     {@link XrSpatialContainerLayerEXT XrSpatialContainerLayerEXT} const * containerLayers;
 * }</code></pre>
 */
public class XrSpatialContainerLayerFrameEndInfoEXT extends Struct<XrSpatialContainerLayerFrameEndInfoEXT> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        CONTAINERLAYERCOUNT,
        CONTAINERLAYERS;

    static {
        Layout layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(4),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        NEXT = layout.offsetof(1);
        CONTAINERLAYERCOUNT = layout.offsetof(2);
        CONTAINERLAYERS = layout.offsetof(3);
    }

    protected XrSpatialContainerLayerFrameEndInfoEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrSpatialContainerLayerFrameEndInfoEXT create(long address, @Nullable ByteBuffer container) {
        return new XrSpatialContainerLayerFrameEndInfoEXT(address, container);
    }

    /**
     * Creates a {@code XrSpatialContainerLayerFrameEndInfoEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrSpatialContainerLayerFrameEndInfoEXT(ByteBuffer container) {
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
    /** @return the value of the {@code containerLayerCount} field. */
    @NativeType("uint32_t")
    public int containerLayerCount() { return ncontainerLayerCount(address()); }
    /** @return a {@link XrSpatialContainerLayerEXT.Buffer} view of the struct array pointed to by the {@code containerLayers} field. */
    @NativeType("XrSpatialContainerLayerEXT const *")
    public XrSpatialContainerLayerEXT.Buffer containerLayers() { return ncontainerLayers(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrSpatialContainerLayerFrameEndInfoEXT type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link EXTSpatialContainerSelfRendering#XR_TYPE_SPATIAL_CONTAINER_LAYER_FRAME_END_INFO_EXT TYPE_SPATIAL_CONTAINER_LAYER_FRAME_END_INFO_EXT} value to the {@code type} field. */
    public XrSpatialContainerLayerFrameEndInfoEXT type$Default() { return type(EXTSpatialContainerSelfRendering.XR_TYPE_SPATIAL_CONTAINER_LAYER_FRAME_END_INFO_EXT); }
    /** Sets the specified value to the {@code next} field. */
    public XrSpatialContainerLayerFrameEndInfoEXT next(@NativeType("void const *") long value) { nnext(address(), value); return this; }
    /** Sets the address of the specified {@link XrSpatialContainerLayerEXT.Buffer} to the {@code containerLayers} field. */
    public XrSpatialContainerLayerFrameEndInfoEXT containerLayers(@NativeType("XrSpatialContainerLayerEXT const *") XrSpatialContainerLayerEXT.Buffer value) { ncontainerLayers(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrSpatialContainerLayerFrameEndInfoEXT set(
        int type,
        long next,
        XrSpatialContainerLayerEXT.Buffer containerLayers
    ) {
        type(type);
        next(next);
        containerLayers(containerLayers);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrSpatialContainerLayerFrameEndInfoEXT set(XrSpatialContainerLayerFrameEndInfoEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrSpatialContainerLayerFrameEndInfoEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrSpatialContainerLayerFrameEndInfoEXT malloc() {
        return new XrSpatialContainerLayerFrameEndInfoEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialContainerLayerFrameEndInfoEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrSpatialContainerLayerFrameEndInfoEXT calloc() {
        return new XrSpatialContainerLayerFrameEndInfoEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialContainerLayerFrameEndInfoEXT} instance allocated with {@link BufferUtils}. */
    public static XrSpatialContainerLayerFrameEndInfoEXT create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrSpatialContainerLayerFrameEndInfoEXT(memAddress(container), container);
    }

    /** Returns a new {@code XrSpatialContainerLayerFrameEndInfoEXT} instance for the specified memory address. */
    public static XrSpatialContainerLayerFrameEndInfoEXT create(long address) {
        return new XrSpatialContainerLayerFrameEndInfoEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrSpatialContainerLayerFrameEndInfoEXT createSafe(long address) {
        return address == NULL ? null : new XrSpatialContainerLayerFrameEndInfoEXT(address, null);
    }

    /**
     * Returns a new {@link XrSpatialContainerLayerFrameEndInfoEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerLayerFrameEndInfoEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrSpatialContainerLayerFrameEndInfoEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerLayerFrameEndInfoEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialContainerLayerFrameEndInfoEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerLayerFrameEndInfoEXT.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrSpatialContainerLayerFrameEndInfoEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerLayerFrameEndInfoEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrSpatialContainerLayerFrameEndInfoEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrSpatialContainerLayerFrameEndInfoEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialContainerLayerFrameEndInfoEXT malloc(MemoryStack stack) {
        return new XrSpatialContainerLayerFrameEndInfoEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrSpatialContainerLayerFrameEndInfoEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialContainerLayerFrameEndInfoEXT calloc(MemoryStack stack) {
        return new XrSpatialContainerLayerFrameEndInfoEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrSpatialContainerLayerFrameEndInfoEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerLayerFrameEndInfoEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialContainerLayerFrameEndInfoEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerLayerFrameEndInfoEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrSpatialContainerLayerFrameEndInfoEXT.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrSpatialContainerLayerFrameEndInfoEXT.NEXT); }
    /** Unsafe version of {@link #containerLayerCount}. */
    public static int ncontainerLayerCount(long struct) { return memGetInt(struct + XrSpatialContainerLayerFrameEndInfoEXT.CONTAINERLAYERCOUNT); }
    /** Unsafe version of {@link #containerLayers}. */
    public static XrSpatialContainerLayerEXT.Buffer ncontainerLayers(long struct) { return XrSpatialContainerLayerEXT.create(memGetAddress(struct + XrSpatialContainerLayerFrameEndInfoEXT.CONTAINERLAYERS), ncontainerLayerCount(struct)); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrSpatialContainerLayerFrameEndInfoEXT.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrSpatialContainerLayerFrameEndInfoEXT.NEXT, value); }
    /** Sets the specified value to the {@code containerLayerCount} field of the specified {@code struct}. */
    public static void ncontainerLayerCount(long struct, int value) { memPutInt(struct + XrSpatialContainerLayerFrameEndInfoEXT.CONTAINERLAYERCOUNT, value); }
    /** Unsafe version of {@link #containerLayers(XrSpatialContainerLayerEXT.Buffer) containerLayers}. */
    public static void ncontainerLayers(long struct, XrSpatialContainerLayerEXT.Buffer value) { memPutAddress(struct + XrSpatialContainerLayerFrameEndInfoEXT.CONTAINERLAYERS, value.address()); ncontainerLayerCount(struct, value.remaining()); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        int containerLayerCount = ncontainerLayerCount(struct);
        long containerLayers = memGetAddress(struct + XrSpatialContainerLayerFrameEndInfoEXT.CONTAINERLAYERS);
        check(containerLayers);
        validate(containerLayers, containerLayerCount, XrSpatialContainerLayerEXT.SIZEOF, XrSpatialContainerLayerEXT::validate);
    }

    // -----------------------------------

    /** An array of {@link XrSpatialContainerLayerFrameEndInfoEXT} structs. */
    public static class Buffer extends StructBuffer<XrSpatialContainerLayerFrameEndInfoEXT, Buffer> implements NativeResource {

        private static final XrSpatialContainerLayerFrameEndInfoEXT ELEMENT_FACTORY = XrSpatialContainerLayerFrameEndInfoEXT.create(-1L);

        /**
         * Creates a new {@code XrSpatialContainerLayerFrameEndInfoEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrSpatialContainerLayerFrameEndInfoEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrSpatialContainerLayerFrameEndInfoEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrSpatialContainerLayerFrameEndInfoEXT.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void const *")
        public long next() { return XrSpatialContainerLayerFrameEndInfoEXT.nnext(address()); }
        /** @return the value of the {@code containerLayerCount} field. */
        @NativeType("uint32_t")
        public int containerLayerCount() { return XrSpatialContainerLayerFrameEndInfoEXT.ncontainerLayerCount(address()); }
        /** @return a {@link XrSpatialContainerLayerEXT.Buffer} view of the struct array pointed to by the {@code containerLayers} field. */
        @NativeType("XrSpatialContainerLayerEXT const *")
        public XrSpatialContainerLayerEXT.Buffer containerLayers() { return XrSpatialContainerLayerFrameEndInfoEXT.ncontainerLayers(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrSpatialContainerLayerFrameEndInfoEXT.Buffer type(@NativeType("XrStructureType") int value) { XrSpatialContainerLayerFrameEndInfoEXT.ntype(address(), value); return this; }
        /** Sets the {@link EXTSpatialContainerSelfRendering#XR_TYPE_SPATIAL_CONTAINER_LAYER_FRAME_END_INFO_EXT TYPE_SPATIAL_CONTAINER_LAYER_FRAME_END_INFO_EXT} value to the {@code type} field. */
        public XrSpatialContainerLayerFrameEndInfoEXT.Buffer type$Default() { return type(EXTSpatialContainerSelfRendering.XR_TYPE_SPATIAL_CONTAINER_LAYER_FRAME_END_INFO_EXT); }
        /** Sets the specified value to the {@code next} field. */
        public XrSpatialContainerLayerFrameEndInfoEXT.Buffer next(@NativeType("void const *") long value) { XrSpatialContainerLayerFrameEndInfoEXT.nnext(address(), value); return this; }
        /** Sets the address of the specified {@link XrSpatialContainerLayerEXT.Buffer} to the {@code containerLayers} field. */
        public XrSpatialContainerLayerFrameEndInfoEXT.Buffer containerLayers(@NativeType("XrSpatialContainerLayerEXT const *") XrSpatialContainerLayerEXT.Buffer value) { XrSpatialContainerLayerFrameEndInfoEXT.ncontainerLayers(address(), value); return this; }

    }

}