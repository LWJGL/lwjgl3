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

/**
 * <pre>{@code
 * struct XrSpatialFeatureTrackWatertightMeshEXT {
 *     XrStructureType type;
 *     void const * next;
 *     XrBool32 enableWatertightMeshTracking;
 * }}</pre>
 */
public class XrSpatialFeatureTrackWatertightMeshEXT extends Struct<XrSpatialFeatureTrackWatertightMeshEXT> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        ENABLEWATERTIGHTMESHTRACKING;

    static {
        var layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        NEXT = layout.offsetof(1);
        ENABLEWATERTIGHTMESHTRACKING = layout.offsetof(2);
    }

    protected XrSpatialFeatureTrackWatertightMeshEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrSpatialFeatureTrackWatertightMeshEXT create(long address, @Nullable ByteBuffer container) {
        return new XrSpatialFeatureTrackWatertightMeshEXT(address, container);
    }

    /**
     * Creates a {@code XrSpatialFeatureTrackWatertightMeshEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrSpatialFeatureTrackWatertightMeshEXT(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code type} field. */
    public @NativeType("XrStructureType") int type() { return ntype(address()); }
    /** @return the value of the {@code next} field. */
    public @NativeType("void const *") long next() { return nnext(address()); }
    /** @return the value of the {@code enableWatertightMeshTracking} field. */
    public @NativeType("XrBool32") boolean enableWatertightMeshTracking() { return nenableWatertightMeshTracking(address()) != 0; }

    /** Sets the specified value to the {@code type} field. */
    public XrSpatialFeatureTrackWatertightMeshEXT type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link EXTSpatialMeshTracking#XR_TYPE_SPATIAL_FEATURE_TRACK_WATERTIGHT_MESH_EXT TYPE_SPATIAL_FEATURE_TRACK_WATERTIGHT_MESH_EXT} value to the {@code type} field. */
    public XrSpatialFeatureTrackWatertightMeshEXT type$Default() { return type(EXTSpatialMeshTracking.XR_TYPE_SPATIAL_FEATURE_TRACK_WATERTIGHT_MESH_EXT); }
    /** Sets the specified value to the {@code next} field. */
    public XrSpatialFeatureTrackWatertightMeshEXT next(@NativeType("void const *") long value) { nnext(address(), value); return this; }
    /** Sets the specified value to the {@code enableWatertightMeshTracking} field. */
    public XrSpatialFeatureTrackWatertightMeshEXT enableWatertightMeshTracking(@NativeType("XrBool32") boolean value) { nenableWatertightMeshTracking(address(), value ? 1 : 0); return this; }

    /** Initializes this struct with the specified values. */
    public XrSpatialFeatureTrackWatertightMeshEXT set(
        int type,
        long next,
        boolean enableWatertightMeshTracking
    ) {
        type(type);
        next(next);
        enableWatertightMeshTracking(enableWatertightMeshTracking);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrSpatialFeatureTrackWatertightMeshEXT set(XrSpatialFeatureTrackWatertightMeshEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrSpatialFeatureTrackWatertightMeshEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrSpatialFeatureTrackWatertightMeshEXT malloc() {
        return new XrSpatialFeatureTrackWatertightMeshEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialFeatureTrackWatertightMeshEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrSpatialFeatureTrackWatertightMeshEXT calloc() {
        return new XrSpatialFeatureTrackWatertightMeshEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialFeatureTrackWatertightMeshEXT} instance allocated with {@link BufferUtils}. */
    public static XrSpatialFeatureTrackWatertightMeshEXT create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrSpatialFeatureTrackWatertightMeshEXT(memAddress(container), container);
    }

    /** Returns a new {@code XrSpatialFeatureTrackWatertightMeshEXT} instance for the specified memory address. */
    public static XrSpatialFeatureTrackWatertightMeshEXT create(long address) {
        return new XrSpatialFeatureTrackWatertightMeshEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrSpatialFeatureTrackWatertightMeshEXT createSafe(long address) {
        return address == NULL ? null : new XrSpatialFeatureTrackWatertightMeshEXT(address, null);
    }

    /**
     * Returns a new {@link XrSpatialFeatureTrackWatertightMeshEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialFeatureTrackWatertightMeshEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrSpatialFeatureTrackWatertightMeshEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialFeatureTrackWatertightMeshEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialFeatureTrackWatertightMeshEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialFeatureTrackWatertightMeshEXT.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrSpatialFeatureTrackWatertightMeshEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrSpatialFeatureTrackWatertightMeshEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrSpatialFeatureTrackWatertightMeshEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrSpatialFeatureTrackWatertightMeshEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialFeatureTrackWatertightMeshEXT malloc(MemoryStack stack) {
        return new XrSpatialFeatureTrackWatertightMeshEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrSpatialFeatureTrackWatertightMeshEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialFeatureTrackWatertightMeshEXT calloc(MemoryStack stack) {
        return new XrSpatialFeatureTrackWatertightMeshEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrSpatialFeatureTrackWatertightMeshEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialFeatureTrackWatertightMeshEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialFeatureTrackWatertightMeshEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialFeatureTrackWatertightMeshEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type() type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrSpatialFeatureTrackWatertightMeshEXT.TYPE); }
    /** Unsafe version of {@link #next() next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrSpatialFeatureTrackWatertightMeshEXT.NEXT); }
    /** Unsafe version of {@link #enableWatertightMeshTracking() enableWatertightMeshTracking}. */
    public static int nenableWatertightMeshTracking(long struct) { return memGetInt(struct + XrSpatialFeatureTrackWatertightMeshEXT.ENABLEWATERTIGHTMESHTRACKING); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrSpatialFeatureTrackWatertightMeshEXT.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrSpatialFeatureTrackWatertightMeshEXT.NEXT, value); }
    /** Unsafe version of {@link #enableWatertightMeshTracking(boolean) enableWatertightMeshTracking}. */
    public static void nenableWatertightMeshTracking(long struct, int value) { memPutInt(struct + XrSpatialFeatureTrackWatertightMeshEXT.ENABLEWATERTIGHTMESHTRACKING, value); }

    // -----------------------------------

    /** An array of {@link XrSpatialFeatureTrackWatertightMeshEXT} structs. */
    public static class Buffer extends StructBuffer<XrSpatialFeatureTrackWatertightMeshEXT, Buffer> implements NativeResource {

        private static final XrSpatialFeatureTrackWatertightMeshEXT ELEMENT_FACTORY = XrSpatialFeatureTrackWatertightMeshEXT.create(-1L);

        /**
         * Creates a new {@code XrSpatialFeatureTrackWatertightMeshEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrSpatialFeatureTrackWatertightMeshEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrSpatialFeatureTrackWatertightMeshEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        public @NativeType("XrStructureType") int type() { return XrSpatialFeatureTrackWatertightMeshEXT.ntype(address()); }
        /** @return the value of the {@code next} field. */
        public @NativeType("void const *") long next() { return XrSpatialFeatureTrackWatertightMeshEXT.nnext(address()); }
        /** @return the value of the {@code enableWatertightMeshTracking} field. */
        public @NativeType("XrBool32") boolean enableWatertightMeshTracking() { return XrSpatialFeatureTrackWatertightMeshEXT.nenableWatertightMeshTracking(address()) != 0; }

        /** Sets the specified value to the {@code type} field. */
        public XrSpatialFeatureTrackWatertightMeshEXT.Buffer type(@NativeType("XrStructureType") int value) { XrSpatialFeatureTrackWatertightMeshEXT.ntype(address(), value); return this; }
        /** Sets the {@link EXTSpatialMeshTracking#XR_TYPE_SPATIAL_FEATURE_TRACK_WATERTIGHT_MESH_EXT TYPE_SPATIAL_FEATURE_TRACK_WATERTIGHT_MESH_EXT} value to the {@code type} field. */
        public XrSpatialFeatureTrackWatertightMeshEXT.Buffer type$Default() { return type(EXTSpatialMeshTracking.XR_TYPE_SPATIAL_FEATURE_TRACK_WATERTIGHT_MESH_EXT); }
        /** Sets the specified value to the {@code next} field. */
        public XrSpatialFeatureTrackWatertightMeshEXT.Buffer next(@NativeType("void const *") long value) { XrSpatialFeatureTrackWatertightMeshEXT.nnext(address(), value); return this; }
        /** Sets the specified value to the {@code enableWatertightMeshTracking} field. */
        public XrSpatialFeatureTrackWatertightMeshEXT.Buffer enableWatertightMeshTracking(@NativeType("XrBool32") boolean value) { XrSpatialFeatureTrackWatertightMeshEXT.nenableWatertightMeshTracking(address(), value ? 1 : 0); return this; }

    }

}