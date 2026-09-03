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
 * struct XrEnvironmentTextureCreateConfigInfoBD {
 *     XrStructureType type;
 *     void const * next;
 *     XrEnvironmentTexturePixelFormatBD pixelFormat;
 *     XrEnvironmentTextureResolutionBD resolution;
 *     XrEnvironmentTextureTransferTypeBD transferType;
 * }}</pre>
 */
public class XrEnvironmentTextureCreateConfigInfoBD extends Struct<XrEnvironmentTextureCreateConfigInfoBD> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        PIXELFORMAT,
        RESOLUTION,
        TRANSFERTYPE;

    static {
        Layout layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(4),
            __member(4),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        NEXT = layout.offsetof(1);
        PIXELFORMAT = layout.offsetof(2);
        RESOLUTION = layout.offsetof(3);
        TRANSFERTYPE = layout.offsetof(4);
    }

    protected XrEnvironmentTextureCreateConfigInfoBD(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrEnvironmentTextureCreateConfigInfoBD create(long address, @Nullable ByteBuffer container) {
        return new XrEnvironmentTextureCreateConfigInfoBD(address, container);
    }

    /**
     * Creates a {@code XrEnvironmentTextureCreateConfigInfoBD} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrEnvironmentTextureCreateConfigInfoBD(ByteBuffer container) {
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
    /** @return the value of the {@code pixelFormat} field. */
    @NativeType("XrEnvironmentTexturePixelFormatBD")
    public int pixelFormat() { return npixelFormat(address()); }
    /** @return the value of the {@code resolution} field. */
    @NativeType("XrEnvironmentTextureResolutionBD")
    public int resolution() { return nresolution(address()); }
    /** @return the value of the {@code transferType} field. */
    @NativeType("XrEnvironmentTextureTransferTypeBD")
    public int transferType() { return ntransferType(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrEnvironmentTextureCreateConfigInfoBD type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link BDSpatialLightEstimation#XR_TYPE_ENVIRONMENT_TEXTURE_CREATE_CONFIG_INFO_BD TYPE_ENVIRONMENT_TEXTURE_CREATE_CONFIG_INFO_BD} value to the {@code type} field. */
    public XrEnvironmentTextureCreateConfigInfoBD type$Default() { return type(BDSpatialLightEstimation.XR_TYPE_ENVIRONMENT_TEXTURE_CREATE_CONFIG_INFO_BD); }
    /** Sets the specified value to the {@code next} field. */
    public XrEnvironmentTextureCreateConfigInfoBD next(@NativeType("void const *") long value) { nnext(address(), value); return this; }
    /** Sets the specified value to the {@code pixelFormat} field. */
    public XrEnvironmentTextureCreateConfigInfoBD pixelFormat(@NativeType("XrEnvironmentTexturePixelFormatBD") int value) { npixelFormat(address(), value); return this; }
    /** Sets the specified value to the {@code resolution} field. */
    public XrEnvironmentTextureCreateConfigInfoBD resolution(@NativeType("XrEnvironmentTextureResolutionBD") int value) { nresolution(address(), value); return this; }
    /** Sets the specified value to the {@code transferType} field. */
    public XrEnvironmentTextureCreateConfigInfoBD transferType(@NativeType("XrEnvironmentTextureTransferTypeBD") int value) { ntransferType(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrEnvironmentTextureCreateConfigInfoBD set(
        int type,
        long next,
        int pixelFormat,
        int resolution,
        int transferType
    ) {
        type(type);
        next(next);
        pixelFormat(pixelFormat);
        resolution(resolution);
        transferType(transferType);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrEnvironmentTextureCreateConfigInfoBD set(XrEnvironmentTextureCreateConfigInfoBD src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrEnvironmentTextureCreateConfigInfoBD} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrEnvironmentTextureCreateConfigInfoBD malloc() {
        return new XrEnvironmentTextureCreateConfigInfoBD(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrEnvironmentTextureCreateConfigInfoBD} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrEnvironmentTextureCreateConfigInfoBD calloc() {
        return new XrEnvironmentTextureCreateConfigInfoBD(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrEnvironmentTextureCreateConfigInfoBD} instance allocated with {@link BufferUtils}. */
    public static XrEnvironmentTextureCreateConfigInfoBD create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrEnvironmentTextureCreateConfigInfoBD(memAddress(container), container);
    }

    /** Returns a new {@code XrEnvironmentTextureCreateConfigInfoBD} instance for the specified memory address. */
    public static XrEnvironmentTextureCreateConfigInfoBD create(long address) {
        return new XrEnvironmentTextureCreateConfigInfoBD(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrEnvironmentTextureCreateConfigInfoBD createSafe(long address) {
        return address == NULL ? null : new XrEnvironmentTextureCreateConfigInfoBD(address, null);
    }

    /**
     * Returns a new {@link XrEnvironmentTextureCreateConfigInfoBD.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrEnvironmentTextureCreateConfigInfoBD.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrEnvironmentTextureCreateConfigInfoBD.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrEnvironmentTextureCreateConfigInfoBD.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrEnvironmentTextureCreateConfigInfoBD.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrEnvironmentTextureCreateConfigInfoBD.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrEnvironmentTextureCreateConfigInfoBD.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrEnvironmentTextureCreateConfigInfoBD.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrEnvironmentTextureCreateConfigInfoBD.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrEnvironmentTextureCreateConfigInfoBD} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrEnvironmentTextureCreateConfigInfoBD malloc(MemoryStack stack) {
        return new XrEnvironmentTextureCreateConfigInfoBD(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrEnvironmentTextureCreateConfigInfoBD} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrEnvironmentTextureCreateConfigInfoBD calloc(MemoryStack stack) {
        return new XrEnvironmentTextureCreateConfigInfoBD(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrEnvironmentTextureCreateConfigInfoBD.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrEnvironmentTextureCreateConfigInfoBD.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrEnvironmentTextureCreateConfigInfoBD.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrEnvironmentTextureCreateConfigInfoBD.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrEnvironmentTextureCreateConfigInfoBD.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrEnvironmentTextureCreateConfigInfoBD.NEXT); }
    /** Unsafe version of {@link #pixelFormat}. */
    public static int npixelFormat(long struct) { return memGetInt(struct + XrEnvironmentTextureCreateConfigInfoBD.PIXELFORMAT); }
    /** Unsafe version of {@link #resolution}. */
    public static int nresolution(long struct) { return memGetInt(struct + XrEnvironmentTextureCreateConfigInfoBD.RESOLUTION); }
    /** Unsafe version of {@link #transferType}. */
    public static int ntransferType(long struct) { return memGetInt(struct + XrEnvironmentTextureCreateConfigInfoBD.TRANSFERTYPE); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrEnvironmentTextureCreateConfigInfoBD.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrEnvironmentTextureCreateConfigInfoBD.NEXT, value); }
    /** Unsafe version of {@link #pixelFormat(int) pixelFormat}. */
    public static void npixelFormat(long struct, int value) { memPutInt(struct + XrEnvironmentTextureCreateConfigInfoBD.PIXELFORMAT, value); }
    /** Unsafe version of {@link #resolution(int) resolution}. */
    public static void nresolution(long struct, int value) { memPutInt(struct + XrEnvironmentTextureCreateConfigInfoBD.RESOLUTION, value); }
    /** Unsafe version of {@link #transferType(int) transferType}. */
    public static void ntransferType(long struct, int value) { memPutInt(struct + XrEnvironmentTextureCreateConfigInfoBD.TRANSFERTYPE, value); }

    // -----------------------------------

    /** An array of {@link XrEnvironmentTextureCreateConfigInfoBD} structs. */
    public static class Buffer extends StructBuffer<XrEnvironmentTextureCreateConfigInfoBD, Buffer> implements NativeResource {

        private static final XrEnvironmentTextureCreateConfigInfoBD ELEMENT_FACTORY = XrEnvironmentTextureCreateConfigInfoBD.create(-1L);

        /**
         * Creates a new {@code XrEnvironmentTextureCreateConfigInfoBD.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrEnvironmentTextureCreateConfigInfoBD#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrEnvironmentTextureCreateConfigInfoBD getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrEnvironmentTextureCreateConfigInfoBD.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void const *")
        public long next() { return XrEnvironmentTextureCreateConfigInfoBD.nnext(address()); }
        /** @return the value of the {@code pixelFormat} field. */
        @NativeType("XrEnvironmentTexturePixelFormatBD")
        public int pixelFormat() { return XrEnvironmentTextureCreateConfigInfoBD.npixelFormat(address()); }
        /** @return the value of the {@code resolution} field. */
        @NativeType("XrEnvironmentTextureResolutionBD")
        public int resolution() { return XrEnvironmentTextureCreateConfigInfoBD.nresolution(address()); }
        /** @return the value of the {@code transferType} field. */
        @NativeType("XrEnvironmentTextureTransferTypeBD")
        public int transferType() { return XrEnvironmentTextureCreateConfigInfoBD.ntransferType(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrEnvironmentTextureCreateConfigInfoBD.Buffer type(@NativeType("XrStructureType") int value) { XrEnvironmentTextureCreateConfigInfoBD.ntype(address(), value); return this; }
        /** Sets the {@link BDSpatialLightEstimation#XR_TYPE_ENVIRONMENT_TEXTURE_CREATE_CONFIG_INFO_BD TYPE_ENVIRONMENT_TEXTURE_CREATE_CONFIG_INFO_BD} value to the {@code type} field. */
        public XrEnvironmentTextureCreateConfigInfoBD.Buffer type$Default() { return type(BDSpatialLightEstimation.XR_TYPE_ENVIRONMENT_TEXTURE_CREATE_CONFIG_INFO_BD); }
        /** Sets the specified value to the {@code next} field. */
        public XrEnvironmentTextureCreateConfigInfoBD.Buffer next(@NativeType("void const *") long value) { XrEnvironmentTextureCreateConfigInfoBD.nnext(address(), value); return this; }
        /** Sets the specified value to the {@code pixelFormat} field. */
        public XrEnvironmentTextureCreateConfigInfoBD.Buffer pixelFormat(@NativeType("XrEnvironmentTexturePixelFormatBD") int value) { XrEnvironmentTextureCreateConfigInfoBD.npixelFormat(address(), value); return this; }
        /** Sets the specified value to the {@code resolution} field. */
        public XrEnvironmentTextureCreateConfigInfoBD.Buffer resolution(@NativeType("XrEnvironmentTextureResolutionBD") int value) { XrEnvironmentTextureCreateConfigInfoBD.nresolution(address(), value); return this; }
        /** Sets the specified value to the {@code transferType} field. */
        public XrEnvironmentTextureCreateConfigInfoBD.Buffer transferType(@NativeType("XrEnvironmentTextureTransferTypeBD") int value) { XrEnvironmentTextureCreateConfigInfoBD.ntransferType(address(), value); return this; }

    }

}