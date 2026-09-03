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
 * struct XrSpatialEntityComponentDataLightEstimationBD {
 *     XrStructureType type;
 *     void * next;
 *     XrBool32 isValid;
 * }}</pre>
 */
public class XrSpatialEntityComponentDataLightEstimationBD extends Struct<XrSpatialEntityComponentDataLightEstimationBD> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        ISVALID;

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
        ISVALID = layout.offsetof(2);
    }

    protected XrSpatialEntityComponentDataLightEstimationBD(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrSpatialEntityComponentDataLightEstimationBD create(long address, @Nullable ByteBuffer container) {
        return new XrSpatialEntityComponentDataLightEstimationBD(address, container);
    }

    /**
     * Creates a {@code XrSpatialEntityComponentDataLightEstimationBD} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrSpatialEntityComponentDataLightEstimationBD(ByteBuffer container) {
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
    /** @return the value of the {@code isValid} field. */
    @NativeType("XrBool32")
    public boolean isValid() { return nisValid(address()) != 0; }

    /** Sets the specified value to the {@code type} field. */
    public XrSpatialEntityComponentDataLightEstimationBD type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link BDSpatialLightEstimation#XR_TYPE_SPATIAL_ENTITY_COMPONENT_DATA_LIGHT_ESTIMATION_BD TYPE_SPATIAL_ENTITY_COMPONENT_DATA_LIGHT_ESTIMATION_BD} value to the {@code type} field. */
    public XrSpatialEntityComponentDataLightEstimationBD type$Default() { return type(BDSpatialLightEstimation.XR_TYPE_SPATIAL_ENTITY_COMPONENT_DATA_LIGHT_ESTIMATION_BD); }
    /** Sets the specified value to the {@code next} field. */
    public XrSpatialEntityComponentDataLightEstimationBD next(@NativeType("void *") long value) { nnext(address(), value); return this; }
    /** Prepends the specified {@link XrLightEstimationDataEnvironmentTextureRawBD} value to the {@code next} chain. */
    public XrSpatialEntityComponentDataLightEstimationBD next(XrLightEstimationDataEnvironmentTextureRawBD value) { return this.next(value.next(this.next()).address()); }
    /** Prepends the specified {@link XrLightEstimationDataSphericalHarmonicsBD} value to the {@code next} chain. */
    public XrSpatialEntityComponentDataLightEstimationBD next(XrLightEstimationDataSphericalHarmonicsBD value) { return this.next(value.next(this.next()).address()); }
    /** Sets the specified value to the {@code isValid} field. */
    public XrSpatialEntityComponentDataLightEstimationBD isValid(@NativeType("XrBool32") boolean value) { nisValid(address(), value ? 1 : 0); return this; }

    /** Initializes this struct with the specified values. */
    public XrSpatialEntityComponentDataLightEstimationBD set(
        int type,
        long next,
        boolean isValid
    ) {
        type(type);
        next(next);
        isValid(isValid);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrSpatialEntityComponentDataLightEstimationBD set(XrSpatialEntityComponentDataLightEstimationBD src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrSpatialEntityComponentDataLightEstimationBD} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrSpatialEntityComponentDataLightEstimationBD malloc() {
        return new XrSpatialEntityComponentDataLightEstimationBD(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialEntityComponentDataLightEstimationBD} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrSpatialEntityComponentDataLightEstimationBD calloc() {
        return new XrSpatialEntityComponentDataLightEstimationBD(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialEntityComponentDataLightEstimationBD} instance allocated with {@link BufferUtils}. */
    public static XrSpatialEntityComponentDataLightEstimationBD create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrSpatialEntityComponentDataLightEstimationBD(memAddress(container), container);
    }

    /** Returns a new {@code XrSpatialEntityComponentDataLightEstimationBD} instance for the specified memory address. */
    public static XrSpatialEntityComponentDataLightEstimationBD create(long address) {
        return new XrSpatialEntityComponentDataLightEstimationBD(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrSpatialEntityComponentDataLightEstimationBD createSafe(long address) {
        return address == NULL ? null : new XrSpatialEntityComponentDataLightEstimationBD(address, null);
    }

    /**
     * Returns a new {@link XrSpatialEntityComponentDataLightEstimationBD.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialEntityComponentDataLightEstimationBD.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrSpatialEntityComponentDataLightEstimationBD.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialEntityComponentDataLightEstimationBD.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialEntityComponentDataLightEstimationBD.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialEntityComponentDataLightEstimationBD.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrSpatialEntityComponentDataLightEstimationBD.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrSpatialEntityComponentDataLightEstimationBD.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrSpatialEntityComponentDataLightEstimationBD.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrSpatialEntityComponentDataLightEstimationBD} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialEntityComponentDataLightEstimationBD malloc(MemoryStack stack) {
        return new XrSpatialEntityComponentDataLightEstimationBD(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrSpatialEntityComponentDataLightEstimationBD} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialEntityComponentDataLightEstimationBD calloc(MemoryStack stack) {
        return new XrSpatialEntityComponentDataLightEstimationBD(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrSpatialEntityComponentDataLightEstimationBD.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialEntityComponentDataLightEstimationBD.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialEntityComponentDataLightEstimationBD.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialEntityComponentDataLightEstimationBD.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrSpatialEntityComponentDataLightEstimationBD.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrSpatialEntityComponentDataLightEstimationBD.NEXT); }
    /** Unsafe version of {@link #isValid}. */
    public static int nisValid(long struct) { return memGetInt(struct + XrSpatialEntityComponentDataLightEstimationBD.ISVALID); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrSpatialEntityComponentDataLightEstimationBD.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrSpatialEntityComponentDataLightEstimationBD.NEXT, value); }
    /** Unsafe version of {@link #isValid(boolean) isValid}. */
    public static void nisValid(long struct, int value) { memPutInt(struct + XrSpatialEntityComponentDataLightEstimationBD.ISVALID, value); }

    // -----------------------------------

    /** An array of {@link XrSpatialEntityComponentDataLightEstimationBD} structs. */
    public static class Buffer extends StructBuffer<XrSpatialEntityComponentDataLightEstimationBD, Buffer> implements NativeResource {

        private static final XrSpatialEntityComponentDataLightEstimationBD ELEMENT_FACTORY = XrSpatialEntityComponentDataLightEstimationBD.create(-1L);

        /**
         * Creates a new {@code XrSpatialEntityComponentDataLightEstimationBD.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrSpatialEntityComponentDataLightEstimationBD#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrSpatialEntityComponentDataLightEstimationBD getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrSpatialEntityComponentDataLightEstimationBD.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void *")
        public long next() { return XrSpatialEntityComponentDataLightEstimationBD.nnext(address()); }
        /** @return the value of the {@code isValid} field. */
        @NativeType("XrBool32")
        public boolean isValid() { return XrSpatialEntityComponentDataLightEstimationBD.nisValid(address()) != 0; }

        /** Sets the specified value to the {@code type} field. */
        public XrSpatialEntityComponentDataLightEstimationBD.Buffer type(@NativeType("XrStructureType") int value) { XrSpatialEntityComponentDataLightEstimationBD.ntype(address(), value); return this; }
        /** Sets the {@link BDSpatialLightEstimation#XR_TYPE_SPATIAL_ENTITY_COMPONENT_DATA_LIGHT_ESTIMATION_BD TYPE_SPATIAL_ENTITY_COMPONENT_DATA_LIGHT_ESTIMATION_BD} value to the {@code type} field. */
        public XrSpatialEntityComponentDataLightEstimationBD.Buffer type$Default() { return type(BDSpatialLightEstimation.XR_TYPE_SPATIAL_ENTITY_COMPONENT_DATA_LIGHT_ESTIMATION_BD); }
        /** Sets the specified value to the {@code next} field. */
        public XrSpatialEntityComponentDataLightEstimationBD.Buffer next(@NativeType("void *") long value) { XrSpatialEntityComponentDataLightEstimationBD.nnext(address(), value); return this; }
        /** Prepends the specified {@link XrLightEstimationDataEnvironmentTextureRawBD} value to the {@code next} chain. */
        public XrSpatialEntityComponentDataLightEstimationBD.Buffer next(XrLightEstimationDataEnvironmentTextureRawBD value) { return this.next(value.next(this.next()).address()); }
        /** Prepends the specified {@link XrLightEstimationDataSphericalHarmonicsBD} value to the {@code next} chain. */
        public XrSpatialEntityComponentDataLightEstimationBD.Buffer next(XrLightEstimationDataSphericalHarmonicsBD value) { return this.next(value.next(this.next()).address()); }
        /** Sets the specified value to the {@code isValid} field. */
        public XrSpatialEntityComponentDataLightEstimationBD.Buffer isValid(@NativeType("XrBool32") boolean value) { XrSpatialEntityComponentDataLightEstimationBD.nisValid(address(), value ? 1 : 0); return this; }

    }

}