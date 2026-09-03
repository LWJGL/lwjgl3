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
 * struct XrLightEstimationDataEnvironmentTextureRawBD {
 *     XrStructureType type;
 *     void const * next;
 *     XrEnvironmentTexturePixelFormatBD pixelFormat;
 *     uint32_t cubemapFaceBufferSize;
 *     uint8_t * rightCubemapFaceBuffer;
 *     uint8_t * leftCubemapFaceBuffer;
 *     uint8_t * topCubemapFaceBuffer;
 *     uint8_t * bottomCubemapFaceBuffer;
 *     uint8_t * frontCubemapFaceBuffer;
 *     uint8_t * backCubemapFaceBuffer;
 * }}</pre>
 */
public class XrLightEstimationDataEnvironmentTextureRawBD extends Struct<XrLightEstimationDataEnvironmentTextureRawBD> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        PIXELFORMAT,
        CUBEMAPFACEBUFFERSIZE,
        RIGHTCUBEMAPFACEBUFFER,
        LEFTCUBEMAPFACEBUFFER,
        TOPCUBEMAPFACEBUFFER,
        BOTTOMCUBEMAPFACEBUFFER,
        FRONTCUBEMAPFACEBUFFER,
        BACKCUBEMAPFACEBUFFER;

    static {
        Layout layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(4),
            __member(4),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        NEXT = layout.offsetof(1);
        PIXELFORMAT = layout.offsetof(2);
        CUBEMAPFACEBUFFERSIZE = layout.offsetof(3);
        RIGHTCUBEMAPFACEBUFFER = layout.offsetof(4);
        LEFTCUBEMAPFACEBUFFER = layout.offsetof(5);
        TOPCUBEMAPFACEBUFFER = layout.offsetof(6);
        BOTTOMCUBEMAPFACEBUFFER = layout.offsetof(7);
        FRONTCUBEMAPFACEBUFFER = layout.offsetof(8);
        BACKCUBEMAPFACEBUFFER = layout.offsetof(9);
    }

    protected XrLightEstimationDataEnvironmentTextureRawBD(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrLightEstimationDataEnvironmentTextureRawBD create(long address, @Nullable ByteBuffer container) {
        return new XrLightEstimationDataEnvironmentTextureRawBD(address, container);
    }

    /**
     * Creates a {@code XrLightEstimationDataEnvironmentTextureRawBD} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrLightEstimationDataEnvironmentTextureRawBD(ByteBuffer container) {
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
    /** @return the value of the {@code cubemapFaceBufferSize} field. */
    @NativeType("uint32_t")
    public int cubemapFaceBufferSize() { return ncubemapFaceBufferSize(address()); }
    /** @return a {@link ByteBuffer} view of the data pointed to by the {@code rightCubemapFaceBuffer} field. */
    @NativeType("uint8_t *")
    public ByteBuffer rightCubemapFaceBuffer() { return nrightCubemapFaceBuffer(address()); }
    /** @return a {@link ByteBuffer} view of the data pointed to by the {@code leftCubemapFaceBuffer} field. */
    @NativeType("uint8_t *")
    public ByteBuffer leftCubemapFaceBuffer() { return nleftCubemapFaceBuffer(address()); }
    /** @return a {@link ByteBuffer} view of the data pointed to by the {@code topCubemapFaceBuffer} field. */
    @NativeType("uint8_t *")
    public ByteBuffer topCubemapFaceBuffer() { return ntopCubemapFaceBuffer(address()); }
    /** @return a {@link ByteBuffer} view of the data pointed to by the {@code bottomCubemapFaceBuffer} field. */
    @NativeType("uint8_t *")
    public ByteBuffer bottomCubemapFaceBuffer() { return nbottomCubemapFaceBuffer(address()); }
    /** @return a {@link ByteBuffer} view of the data pointed to by the {@code frontCubemapFaceBuffer} field. */
    @NativeType("uint8_t *")
    public ByteBuffer frontCubemapFaceBuffer() { return nfrontCubemapFaceBuffer(address()); }
    /** @return a {@link ByteBuffer} view of the data pointed to by the {@code backCubemapFaceBuffer} field. */
    @NativeType("uint8_t *")
    public ByteBuffer backCubemapFaceBuffer() { return nbackCubemapFaceBuffer(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrLightEstimationDataEnvironmentTextureRawBD type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link BDSpatialLightEstimation#XR_TYPE_LIGHT_ESTIMATION_DATA_ENVIRONMENT_TEXTURE_RAW_BD TYPE_LIGHT_ESTIMATION_DATA_ENVIRONMENT_TEXTURE_RAW_BD} value to the {@code type} field. */
    public XrLightEstimationDataEnvironmentTextureRawBD type$Default() { return type(BDSpatialLightEstimation.XR_TYPE_LIGHT_ESTIMATION_DATA_ENVIRONMENT_TEXTURE_RAW_BD); }
    /** Sets the specified value to the {@code next} field. */
    public XrLightEstimationDataEnvironmentTextureRawBD next(@NativeType("void const *") long value) { nnext(address(), value); return this; }
    /** Sets the specified value to the {@code pixelFormat} field. */
    public XrLightEstimationDataEnvironmentTextureRawBD pixelFormat(@NativeType("XrEnvironmentTexturePixelFormatBD") int value) { npixelFormat(address(), value); return this; }
    /** Sets the specified value to the {@code cubemapFaceBufferSize} field. */
    public XrLightEstimationDataEnvironmentTextureRawBD cubemapFaceBufferSize(@NativeType("uint32_t") int value) { ncubemapFaceBufferSize(address(), value); return this; }
    /** Sets the address of the specified {@link ByteBuffer} to the {@code rightCubemapFaceBuffer} field. */
    public XrLightEstimationDataEnvironmentTextureRawBD rightCubemapFaceBuffer(@NativeType("uint8_t *") ByteBuffer value) { nrightCubemapFaceBuffer(address(), value); return this; }
    /** Sets the address of the specified {@link ByteBuffer} to the {@code leftCubemapFaceBuffer} field. */
    public XrLightEstimationDataEnvironmentTextureRawBD leftCubemapFaceBuffer(@NativeType("uint8_t *") ByteBuffer value) { nleftCubemapFaceBuffer(address(), value); return this; }
    /** Sets the address of the specified {@link ByteBuffer} to the {@code topCubemapFaceBuffer} field. */
    public XrLightEstimationDataEnvironmentTextureRawBD topCubemapFaceBuffer(@NativeType("uint8_t *") ByteBuffer value) { ntopCubemapFaceBuffer(address(), value); return this; }
    /** Sets the address of the specified {@link ByteBuffer} to the {@code bottomCubemapFaceBuffer} field. */
    public XrLightEstimationDataEnvironmentTextureRawBD bottomCubemapFaceBuffer(@NativeType("uint8_t *") ByteBuffer value) { nbottomCubemapFaceBuffer(address(), value); return this; }
    /** Sets the address of the specified {@link ByteBuffer} to the {@code frontCubemapFaceBuffer} field. */
    public XrLightEstimationDataEnvironmentTextureRawBD frontCubemapFaceBuffer(@NativeType("uint8_t *") ByteBuffer value) { nfrontCubemapFaceBuffer(address(), value); return this; }
    /** Sets the address of the specified {@link ByteBuffer} to the {@code backCubemapFaceBuffer} field. */
    public XrLightEstimationDataEnvironmentTextureRawBD backCubemapFaceBuffer(@NativeType("uint8_t *") ByteBuffer value) { nbackCubemapFaceBuffer(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrLightEstimationDataEnvironmentTextureRawBD set(
        int type,
        long next,
        int pixelFormat,
        int cubemapFaceBufferSize,
        ByteBuffer rightCubemapFaceBuffer,
        ByteBuffer leftCubemapFaceBuffer,
        ByteBuffer topCubemapFaceBuffer,
        ByteBuffer bottomCubemapFaceBuffer,
        ByteBuffer frontCubemapFaceBuffer,
        ByteBuffer backCubemapFaceBuffer
    ) {
        type(type);
        next(next);
        pixelFormat(pixelFormat);
        cubemapFaceBufferSize(cubemapFaceBufferSize);
        rightCubemapFaceBuffer(rightCubemapFaceBuffer);
        leftCubemapFaceBuffer(leftCubemapFaceBuffer);
        topCubemapFaceBuffer(topCubemapFaceBuffer);
        bottomCubemapFaceBuffer(bottomCubemapFaceBuffer);
        frontCubemapFaceBuffer(frontCubemapFaceBuffer);
        backCubemapFaceBuffer(backCubemapFaceBuffer);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrLightEstimationDataEnvironmentTextureRawBD set(XrLightEstimationDataEnvironmentTextureRawBD src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrLightEstimationDataEnvironmentTextureRawBD} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrLightEstimationDataEnvironmentTextureRawBD malloc() {
        return new XrLightEstimationDataEnvironmentTextureRawBD(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrLightEstimationDataEnvironmentTextureRawBD} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrLightEstimationDataEnvironmentTextureRawBD calloc() {
        return new XrLightEstimationDataEnvironmentTextureRawBD(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrLightEstimationDataEnvironmentTextureRawBD} instance allocated with {@link BufferUtils}. */
    public static XrLightEstimationDataEnvironmentTextureRawBD create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrLightEstimationDataEnvironmentTextureRawBD(memAddress(container), container);
    }

    /** Returns a new {@code XrLightEstimationDataEnvironmentTextureRawBD} instance for the specified memory address. */
    public static XrLightEstimationDataEnvironmentTextureRawBD create(long address) {
        return new XrLightEstimationDataEnvironmentTextureRawBD(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrLightEstimationDataEnvironmentTextureRawBD createSafe(long address) {
        return address == NULL ? null : new XrLightEstimationDataEnvironmentTextureRawBD(address, null);
    }

    /**
     * Returns a new {@link XrLightEstimationDataEnvironmentTextureRawBD.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrLightEstimationDataEnvironmentTextureRawBD.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrLightEstimationDataEnvironmentTextureRawBD.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrLightEstimationDataEnvironmentTextureRawBD.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrLightEstimationDataEnvironmentTextureRawBD.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrLightEstimationDataEnvironmentTextureRawBD.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrLightEstimationDataEnvironmentTextureRawBD.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrLightEstimationDataEnvironmentTextureRawBD.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrLightEstimationDataEnvironmentTextureRawBD.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrLightEstimationDataEnvironmentTextureRawBD} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrLightEstimationDataEnvironmentTextureRawBD malloc(MemoryStack stack) {
        return new XrLightEstimationDataEnvironmentTextureRawBD(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrLightEstimationDataEnvironmentTextureRawBD} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrLightEstimationDataEnvironmentTextureRawBD calloc(MemoryStack stack) {
        return new XrLightEstimationDataEnvironmentTextureRawBD(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrLightEstimationDataEnvironmentTextureRawBD.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrLightEstimationDataEnvironmentTextureRawBD.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrLightEstimationDataEnvironmentTextureRawBD.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrLightEstimationDataEnvironmentTextureRawBD.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrLightEstimationDataEnvironmentTextureRawBD.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrLightEstimationDataEnvironmentTextureRawBD.NEXT); }
    /** Unsafe version of {@link #pixelFormat}. */
    public static int npixelFormat(long struct) { return memGetInt(struct + XrLightEstimationDataEnvironmentTextureRawBD.PIXELFORMAT); }
    /** Unsafe version of {@link #cubemapFaceBufferSize}. */
    public static int ncubemapFaceBufferSize(long struct) { return memGetInt(struct + XrLightEstimationDataEnvironmentTextureRawBD.CUBEMAPFACEBUFFERSIZE); }
    /** Unsafe version of {@link #rightCubemapFaceBuffer() rightCubemapFaceBuffer}. */
    public static ByteBuffer nrightCubemapFaceBuffer(long struct) { return memByteBuffer(memGetAddress(struct + XrLightEstimationDataEnvironmentTextureRawBD.RIGHTCUBEMAPFACEBUFFER), ncubemapFaceBufferSize(struct)); }
    /** Unsafe version of {@link #leftCubemapFaceBuffer() leftCubemapFaceBuffer}. */
    public static ByteBuffer nleftCubemapFaceBuffer(long struct) { return memByteBuffer(memGetAddress(struct + XrLightEstimationDataEnvironmentTextureRawBD.LEFTCUBEMAPFACEBUFFER), ncubemapFaceBufferSize(struct)); }
    /** Unsafe version of {@link #topCubemapFaceBuffer() topCubemapFaceBuffer}. */
    public static ByteBuffer ntopCubemapFaceBuffer(long struct) { return memByteBuffer(memGetAddress(struct + XrLightEstimationDataEnvironmentTextureRawBD.TOPCUBEMAPFACEBUFFER), ncubemapFaceBufferSize(struct)); }
    /** Unsafe version of {@link #bottomCubemapFaceBuffer() bottomCubemapFaceBuffer}. */
    public static ByteBuffer nbottomCubemapFaceBuffer(long struct) { return memByteBuffer(memGetAddress(struct + XrLightEstimationDataEnvironmentTextureRawBD.BOTTOMCUBEMAPFACEBUFFER), ncubemapFaceBufferSize(struct)); }
    /** Unsafe version of {@link #frontCubemapFaceBuffer() frontCubemapFaceBuffer}. */
    public static ByteBuffer nfrontCubemapFaceBuffer(long struct) { return memByteBuffer(memGetAddress(struct + XrLightEstimationDataEnvironmentTextureRawBD.FRONTCUBEMAPFACEBUFFER), ncubemapFaceBufferSize(struct)); }
    /** Unsafe version of {@link #backCubemapFaceBuffer() backCubemapFaceBuffer}. */
    public static ByteBuffer nbackCubemapFaceBuffer(long struct) { return memByteBuffer(memGetAddress(struct + XrLightEstimationDataEnvironmentTextureRawBD.BACKCUBEMAPFACEBUFFER), ncubemapFaceBufferSize(struct)); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrLightEstimationDataEnvironmentTextureRawBD.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrLightEstimationDataEnvironmentTextureRawBD.NEXT, value); }
    /** Unsafe version of {@link #pixelFormat(int) pixelFormat}. */
    public static void npixelFormat(long struct, int value) { memPutInt(struct + XrLightEstimationDataEnvironmentTextureRawBD.PIXELFORMAT, value); }
    /** Sets the specified value to the {@code cubemapFaceBufferSize} field of the specified {@code struct}. */
    public static void ncubemapFaceBufferSize(long struct, int value) { memPutInt(struct + XrLightEstimationDataEnvironmentTextureRawBD.CUBEMAPFACEBUFFERSIZE, value); }
    /** Unsafe version of {@link #rightCubemapFaceBuffer(ByteBuffer) rightCubemapFaceBuffer}. */
    public static void nrightCubemapFaceBuffer(long struct, ByteBuffer value) { memPutAddress(struct + XrLightEstimationDataEnvironmentTextureRawBD.RIGHTCUBEMAPFACEBUFFER, memAddress(value)); }
    /** Unsafe version of {@link #leftCubemapFaceBuffer(ByteBuffer) leftCubemapFaceBuffer}. */
    public static void nleftCubemapFaceBuffer(long struct, ByteBuffer value) { memPutAddress(struct + XrLightEstimationDataEnvironmentTextureRawBD.LEFTCUBEMAPFACEBUFFER, memAddress(value)); }
    /** Unsafe version of {@link #topCubemapFaceBuffer(ByteBuffer) topCubemapFaceBuffer}. */
    public static void ntopCubemapFaceBuffer(long struct, ByteBuffer value) { memPutAddress(struct + XrLightEstimationDataEnvironmentTextureRawBD.TOPCUBEMAPFACEBUFFER, memAddress(value)); }
    /** Unsafe version of {@link #bottomCubemapFaceBuffer(ByteBuffer) bottomCubemapFaceBuffer}. */
    public static void nbottomCubemapFaceBuffer(long struct, ByteBuffer value) { memPutAddress(struct + XrLightEstimationDataEnvironmentTextureRawBD.BOTTOMCUBEMAPFACEBUFFER, memAddress(value)); }
    /** Unsafe version of {@link #frontCubemapFaceBuffer(ByteBuffer) frontCubemapFaceBuffer}. */
    public static void nfrontCubemapFaceBuffer(long struct, ByteBuffer value) { memPutAddress(struct + XrLightEstimationDataEnvironmentTextureRawBD.FRONTCUBEMAPFACEBUFFER, memAddress(value)); }
    /** Unsafe version of {@link #backCubemapFaceBuffer(ByteBuffer) backCubemapFaceBuffer}. */
    public static void nbackCubemapFaceBuffer(long struct, ByteBuffer value) { memPutAddress(struct + XrLightEstimationDataEnvironmentTextureRawBD.BACKCUBEMAPFACEBUFFER, memAddress(value)); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + XrLightEstimationDataEnvironmentTextureRawBD.RIGHTCUBEMAPFACEBUFFER));
        check(memGetAddress(struct + XrLightEstimationDataEnvironmentTextureRawBD.LEFTCUBEMAPFACEBUFFER));
        check(memGetAddress(struct + XrLightEstimationDataEnvironmentTextureRawBD.TOPCUBEMAPFACEBUFFER));
        check(memGetAddress(struct + XrLightEstimationDataEnvironmentTextureRawBD.BOTTOMCUBEMAPFACEBUFFER));
        check(memGetAddress(struct + XrLightEstimationDataEnvironmentTextureRawBD.FRONTCUBEMAPFACEBUFFER));
        check(memGetAddress(struct + XrLightEstimationDataEnvironmentTextureRawBD.BACKCUBEMAPFACEBUFFER));
    }

    // -----------------------------------

    /** An array of {@link XrLightEstimationDataEnvironmentTextureRawBD} structs. */
    public static class Buffer extends StructBuffer<XrLightEstimationDataEnvironmentTextureRawBD, Buffer> implements NativeResource {

        private static final XrLightEstimationDataEnvironmentTextureRawBD ELEMENT_FACTORY = XrLightEstimationDataEnvironmentTextureRawBD.create(-1L);

        /**
         * Creates a new {@code XrLightEstimationDataEnvironmentTextureRawBD.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrLightEstimationDataEnvironmentTextureRawBD#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrLightEstimationDataEnvironmentTextureRawBD getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrLightEstimationDataEnvironmentTextureRawBD.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void const *")
        public long next() { return XrLightEstimationDataEnvironmentTextureRawBD.nnext(address()); }
        /** @return the value of the {@code pixelFormat} field. */
        @NativeType("XrEnvironmentTexturePixelFormatBD")
        public int pixelFormat() { return XrLightEstimationDataEnvironmentTextureRawBD.npixelFormat(address()); }
        /** @return the value of the {@code cubemapFaceBufferSize} field. */
        @NativeType("uint32_t")
        public int cubemapFaceBufferSize() { return XrLightEstimationDataEnvironmentTextureRawBD.ncubemapFaceBufferSize(address()); }
        /** @return a {@link ByteBuffer} view of the data pointed to by the {@code rightCubemapFaceBuffer} field. */
        @NativeType("uint8_t *")
        public ByteBuffer rightCubemapFaceBuffer() { return XrLightEstimationDataEnvironmentTextureRawBD.nrightCubemapFaceBuffer(address()); }
        /** @return a {@link ByteBuffer} view of the data pointed to by the {@code leftCubemapFaceBuffer} field. */
        @NativeType("uint8_t *")
        public ByteBuffer leftCubemapFaceBuffer() { return XrLightEstimationDataEnvironmentTextureRawBD.nleftCubemapFaceBuffer(address()); }
        /** @return a {@link ByteBuffer} view of the data pointed to by the {@code topCubemapFaceBuffer} field. */
        @NativeType("uint8_t *")
        public ByteBuffer topCubemapFaceBuffer() { return XrLightEstimationDataEnvironmentTextureRawBD.ntopCubemapFaceBuffer(address()); }
        /** @return a {@link ByteBuffer} view of the data pointed to by the {@code bottomCubemapFaceBuffer} field. */
        @NativeType("uint8_t *")
        public ByteBuffer bottomCubemapFaceBuffer() { return XrLightEstimationDataEnvironmentTextureRawBD.nbottomCubemapFaceBuffer(address()); }
        /** @return a {@link ByteBuffer} view of the data pointed to by the {@code frontCubemapFaceBuffer} field. */
        @NativeType("uint8_t *")
        public ByteBuffer frontCubemapFaceBuffer() { return XrLightEstimationDataEnvironmentTextureRawBD.nfrontCubemapFaceBuffer(address()); }
        /** @return a {@link ByteBuffer} view of the data pointed to by the {@code backCubemapFaceBuffer} field. */
        @NativeType("uint8_t *")
        public ByteBuffer backCubemapFaceBuffer() { return XrLightEstimationDataEnvironmentTextureRawBD.nbackCubemapFaceBuffer(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrLightEstimationDataEnvironmentTextureRawBD.Buffer type(@NativeType("XrStructureType") int value) { XrLightEstimationDataEnvironmentTextureRawBD.ntype(address(), value); return this; }
        /** Sets the {@link BDSpatialLightEstimation#XR_TYPE_LIGHT_ESTIMATION_DATA_ENVIRONMENT_TEXTURE_RAW_BD TYPE_LIGHT_ESTIMATION_DATA_ENVIRONMENT_TEXTURE_RAW_BD} value to the {@code type} field. */
        public XrLightEstimationDataEnvironmentTextureRawBD.Buffer type$Default() { return type(BDSpatialLightEstimation.XR_TYPE_LIGHT_ESTIMATION_DATA_ENVIRONMENT_TEXTURE_RAW_BD); }
        /** Sets the specified value to the {@code next} field. */
        public XrLightEstimationDataEnvironmentTextureRawBD.Buffer next(@NativeType("void const *") long value) { XrLightEstimationDataEnvironmentTextureRawBD.nnext(address(), value); return this; }
        /** Sets the specified value to the {@code pixelFormat} field. */
        public XrLightEstimationDataEnvironmentTextureRawBD.Buffer pixelFormat(@NativeType("XrEnvironmentTexturePixelFormatBD") int value) { XrLightEstimationDataEnvironmentTextureRawBD.npixelFormat(address(), value); return this; }
        /** Sets the specified value to the {@code cubemapFaceBufferSize} field. */
        public XrLightEstimationDataEnvironmentTextureRawBD.Buffer cubemapFaceBufferSize(@NativeType("uint32_t") int value) { XrLightEstimationDataEnvironmentTextureRawBD.ncubemapFaceBufferSize(address(), value); return this; }
        /** Sets the address of the specified {@link ByteBuffer} to the {@code rightCubemapFaceBuffer} field. */
        public XrLightEstimationDataEnvironmentTextureRawBD.Buffer rightCubemapFaceBuffer(@NativeType("uint8_t *") ByteBuffer value) { XrLightEstimationDataEnvironmentTextureRawBD.nrightCubemapFaceBuffer(address(), value); return this; }
        /** Sets the address of the specified {@link ByteBuffer} to the {@code leftCubemapFaceBuffer} field. */
        public XrLightEstimationDataEnvironmentTextureRawBD.Buffer leftCubemapFaceBuffer(@NativeType("uint8_t *") ByteBuffer value) { XrLightEstimationDataEnvironmentTextureRawBD.nleftCubemapFaceBuffer(address(), value); return this; }
        /** Sets the address of the specified {@link ByteBuffer} to the {@code topCubemapFaceBuffer} field. */
        public XrLightEstimationDataEnvironmentTextureRawBD.Buffer topCubemapFaceBuffer(@NativeType("uint8_t *") ByteBuffer value) { XrLightEstimationDataEnvironmentTextureRawBD.ntopCubemapFaceBuffer(address(), value); return this; }
        /** Sets the address of the specified {@link ByteBuffer} to the {@code bottomCubemapFaceBuffer} field. */
        public XrLightEstimationDataEnvironmentTextureRawBD.Buffer bottomCubemapFaceBuffer(@NativeType("uint8_t *") ByteBuffer value) { XrLightEstimationDataEnvironmentTextureRawBD.nbottomCubemapFaceBuffer(address(), value); return this; }
        /** Sets the address of the specified {@link ByteBuffer} to the {@code frontCubemapFaceBuffer} field. */
        public XrLightEstimationDataEnvironmentTextureRawBD.Buffer frontCubemapFaceBuffer(@NativeType("uint8_t *") ByteBuffer value) { XrLightEstimationDataEnvironmentTextureRawBD.nfrontCubemapFaceBuffer(address(), value); return this; }
        /** Sets the address of the specified {@link ByteBuffer} to the {@code backCubemapFaceBuffer} field. */
        public XrLightEstimationDataEnvironmentTextureRawBD.Buffer backCubemapFaceBuffer(@NativeType("uint8_t *") ByteBuffer value) { XrLightEstimationDataEnvironmentTextureRawBD.nbackCubemapFaceBuffer(address(), value); return this; }

    }

}