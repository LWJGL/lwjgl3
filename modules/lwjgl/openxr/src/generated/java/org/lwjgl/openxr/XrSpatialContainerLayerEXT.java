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
 * struct XrSpatialContainerLayerEXT {
 *     XrStructureType type;
 *     void const * next;
 *     XrSpatialContainerEXT spatialContainer;
 *     XrBool32 retainPreviousSubmission;
 *     uint32_t layerCount;
 *     {@link XrCompositionLayerBaseHeader XrCompositionLayerBaseHeader} const * const * layers;
 * }</code></pre>
 */
public class XrSpatialContainerLayerEXT extends Struct<XrSpatialContainerLayerEXT> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        SPATIALCONTAINER,
        RETAINPREVIOUSSUBMISSION,
        LAYERCOUNT,
        LAYERS;

    static {
        Layout layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(4),
            __member(4),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        NEXT = layout.offsetof(1);
        SPATIALCONTAINER = layout.offsetof(2);
        RETAINPREVIOUSSUBMISSION = layout.offsetof(3);
        LAYERCOUNT = layout.offsetof(4);
        LAYERS = layout.offsetof(5);
    }

    protected XrSpatialContainerLayerEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrSpatialContainerLayerEXT create(long address, @Nullable ByteBuffer container) {
        return new XrSpatialContainerLayerEXT(address, container);
    }

    /**
     * Creates a {@code XrSpatialContainerLayerEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrSpatialContainerLayerEXT(ByteBuffer container) {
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
    /** @return the value of the {@code retainPreviousSubmission} field. */
    @NativeType("XrBool32")
    public boolean retainPreviousSubmission() { return nretainPreviousSubmission(address()) != 0; }
    /** @return the value of the {@code layerCount} field. */
    @NativeType("uint32_t")
    public int layerCount() { return nlayerCount(address()); }
    /** @return a {@link PointerBuffer} view of the data pointed to by the {@code layers} field. */
    @NativeType("XrCompositionLayerBaseHeader const * const *")
    public @Nullable PointerBuffer layers() { return nlayers(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrSpatialContainerLayerEXT type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link EXTSpatialContainerSelfRendering#XR_TYPE_SPATIAL_CONTAINER_LAYER_EXT TYPE_SPATIAL_CONTAINER_LAYER_EXT} value to the {@code type} field. */
    public XrSpatialContainerLayerEXT type$Default() { return type(EXTSpatialContainerSelfRendering.XR_TYPE_SPATIAL_CONTAINER_LAYER_EXT); }
    /** Sets the specified value to the {@code next} field. */
    public XrSpatialContainerLayerEXT next(@NativeType("void const *") long value) { nnext(address(), value); return this; }
    /** Prepends the specified {@link XrSpatialContainerLayerVolumeClippingEXT} value to the {@code next} chain. */
    public XrSpatialContainerLayerEXT next(XrSpatialContainerLayerVolumeClippingEXT value) { return this.next(value.next(this.next()).address()); }
    /** Sets the specified value to the {@code spatialContainer} field. */
    public XrSpatialContainerLayerEXT spatialContainer(XrSpatialContainerEXT value) { nspatialContainer(address(), value); return this; }
    /** Sets the specified value to the {@code retainPreviousSubmission} field. */
    public XrSpatialContainerLayerEXT retainPreviousSubmission(@NativeType("XrBool32") boolean value) { nretainPreviousSubmission(address(), value ? 1 : 0); return this; }
    /** Sets the specified value to the {@code layerCount} field. */
    public XrSpatialContainerLayerEXT layerCount(@NativeType("uint32_t") int value) { nlayerCount(address(), value); return this; }
    /** Sets the address of the specified {@link PointerBuffer} to the {@code layers} field. */
    public XrSpatialContainerLayerEXT layers(@Nullable @NativeType("XrCompositionLayerBaseHeader const * const *") PointerBuffer value) { nlayers(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrSpatialContainerLayerEXT set(
        int type,
        long next,
        XrSpatialContainerEXT spatialContainer,
        boolean retainPreviousSubmission,
        int layerCount,
        @Nullable PointerBuffer layers
    ) {
        type(type);
        next(next);
        spatialContainer(spatialContainer);
        retainPreviousSubmission(retainPreviousSubmission);
        layerCount(layerCount);
        layers(layers);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrSpatialContainerLayerEXT set(XrSpatialContainerLayerEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrSpatialContainerLayerEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrSpatialContainerLayerEXT malloc() {
        return new XrSpatialContainerLayerEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialContainerLayerEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrSpatialContainerLayerEXT calloc() {
        return new XrSpatialContainerLayerEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialContainerLayerEXT} instance allocated with {@link BufferUtils}. */
    public static XrSpatialContainerLayerEXT create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrSpatialContainerLayerEXT(memAddress(container), container);
    }

    /** Returns a new {@code XrSpatialContainerLayerEXT} instance for the specified memory address. */
    public static XrSpatialContainerLayerEXT create(long address) {
        return new XrSpatialContainerLayerEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrSpatialContainerLayerEXT createSafe(long address) {
        return address == NULL ? null : new XrSpatialContainerLayerEXT(address, null);
    }

    /**
     * Returns a new {@link XrSpatialContainerLayerEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerLayerEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrSpatialContainerLayerEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerLayerEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialContainerLayerEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerLayerEXT.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrSpatialContainerLayerEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerLayerEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrSpatialContainerLayerEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrSpatialContainerLayerEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialContainerLayerEXT malloc(MemoryStack stack) {
        return new XrSpatialContainerLayerEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrSpatialContainerLayerEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialContainerLayerEXT calloc(MemoryStack stack) {
        return new XrSpatialContainerLayerEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrSpatialContainerLayerEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerLayerEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialContainerLayerEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerLayerEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrSpatialContainerLayerEXT.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrSpatialContainerLayerEXT.NEXT); }
    /** Unsafe version of {@link #spatialContainer}. */
    public static long nspatialContainer(long struct) { return memGetAddress(struct + XrSpatialContainerLayerEXT.SPATIALCONTAINER); }
    /** Unsafe version of {@link #retainPreviousSubmission}. */
    public static int nretainPreviousSubmission(long struct) { return memGetInt(struct + XrSpatialContainerLayerEXT.RETAINPREVIOUSSUBMISSION); }
    /** Unsafe version of {@link #layerCount}. */
    public static int nlayerCount(long struct) { return memGetInt(struct + XrSpatialContainerLayerEXT.LAYERCOUNT); }
    /** Unsafe version of {@link #layers() layers}. */
    public static @Nullable PointerBuffer nlayers(long struct) { return memPointerBufferSafe(memGetAddress(struct + XrSpatialContainerLayerEXT.LAYERS), nlayerCount(struct)); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrSpatialContainerLayerEXT.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrSpatialContainerLayerEXT.NEXT, value); }
    /** Unsafe version of {@link #spatialContainer(XrSpatialContainerEXT) spatialContainer}. */
    public static void nspatialContainer(long struct, XrSpatialContainerEXT value) { memPutAddress(struct + XrSpatialContainerLayerEXT.SPATIALCONTAINER, value.address()); }
    /** Unsafe version of {@link #retainPreviousSubmission(boolean) retainPreviousSubmission}. */
    public static void nretainPreviousSubmission(long struct, int value) { memPutInt(struct + XrSpatialContainerLayerEXT.RETAINPREVIOUSSUBMISSION, value); }
    /** Sets the specified value to the {@code layerCount} field of the specified {@code struct}. */
    public static void nlayerCount(long struct, int value) { memPutInt(struct + XrSpatialContainerLayerEXT.LAYERCOUNT, value); }
    /** Unsafe version of {@link #layers(PointerBuffer) layers}. */
    public static void nlayers(long struct, @Nullable PointerBuffer value) { memPutAddress(struct + XrSpatialContainerLayerEXT.LAYERS, memAddressSafe(value)); if (value != null) { nlayerCount(struct, value.remaining()); } }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + XrSpatialContainerLayerEXT.SPATIALCONTAINER));
    }

    // -----------------------------------

    /** An array of {@link XrSpatialContainerLayerEXT} structs. */
    public static class Buffer extends StructBuffer<XrSpatialContainerLayerEXT, Buffer> implements NativeResource {

        private static final XrSpatialContainerLayerEXT ELEMENT_FACTORY = XrSpatialContainerLayerEXT.create(-1L);

        /**
         * Creates a new {@code XrSpatialContainerLayerEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrSpatialContainerLayerEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrSpatialContainerLayerEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrSpatialContainerLayerEXT.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void const *")
        public long next() { return XrSpatialContainerLayerEXT.nnext(address()); }
        /** @return the value of the {@code spatialContainer} field. */
        @NativeType("XrSpatialContainerEXT")
        public long spatialContainer() { return XrSpatialContainerLayerEXT.nspatialContainer(address()); }
        /** @return the value of the {@code retainPreviousSubmission} field. */
        @NativeType("XrBool32")
        public boolean retainPreviousSubmission() { return XrSpatialContainerLayerEXT.nretainPreviousSubmission(address()) != 0; }
        /** @return the value of the {@code layerCount} field. */
        @NativeType("uint32_t")
        public int layerCount() { return XrSpatialContainerLayerEXT.nlayerCount(address()); }
        /** @return a {@link PointerBuffer} view of the data pointed to by the {@code layers} field. */
        @NativeType("XrCompositionLayerBaseHeader const * const *")
        public @Nullable PointerBuffer layers() { return XrSpatialContainerLayerEXT.nlayers(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrSpatialContainerLayerEXT.Buffer type(@NativeType("XrStructureType") int value) { XrSpatialContainerLayerEXT.ntype(address(), value); return this; }
        /** Sets the {@link EXTSpatialContainerSelfRendering#XR_TYPE_SPATIAL_CONTAINER_LAYER_EXT TYPE_SPATIAL_CONTAINER_LAYER_EXT} value to the {@code type} field. */
        public XrSpatialContainerLayerEXT.Buffer type$Default() { return type(EXTSpatialContainerSelfRendering.XR_TYPE_SPATIAL_CONTAINER_LAYER_EXT); }
        /** Sets the specified value to the {@code next} field. */
        public XrSpatialContainerLayerEXT.Buffer next(@NativeType("void const *") long value) { XrSpatialContainerLayerEXT.nnext(address(), value); return this; }
        /** Prepends the specified {@link XrSpatialContainerLayerVolumeClippingEXT} value to the {@code next} chain. */
        public XrSpatialContainerLayerEXT.Buffer next(XrSpatialContainerLayerVolumeClippingEXT value) { return this.next(value.next(this.next()).address()); }
        /** Sets the specified value to the {@code spatialContainer} field. */
        public XrSpatialContainerLayerEXT.Buffer spatialContainer(XrSpatialContainerEXT value) { XrSpatialContainerLayerEXT.nspatialContainer(address(), value); return this; }
        /** Sets the specified value to the {@code retainPreviousSubmission} field. */
        public XrSpatialContainerLayerEXT.Buffer retainPreviousSubmission(@NativeType("XrBool32") boolean value) { XrSpatialContainerLayerEXT.nretainPreviousSubmission(address(), value ? 1 : 0); return this; }
        /** Sets the specified value to the {@code layerCount} field. */
        public XrSpatialContainerLayerEXT.Buffer layerCount(@NativeType("uint32_t") int value) { XrSpatialContainerLayerEXT.nlayerCount(address(), value); return this; }
        /** Sets the address of the specified {@link PointerBuffer} to the {@code layers} field. */
        public XrSpatialContainerLayerEXT.Buffer layers(@Nullable @NativeType("XrCompositionLayerBaseHeader const * const *") PointerBuffer value) { XrSpatialContainerLayerEXT.nlayers(address(), value); return this; }

    }

}