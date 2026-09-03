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
 * struct XrCameraImageDataRawBufferBD {
 *     XrStructureType type;
 *     void * next;
 *     uint32_t width;
 *     uint32_t height;
 *     uint32_t stride;
 *     uint32_t bytesPerPixel;
 *     uint32_t pixelStride;
 *     uint32_t bufferSize;
 *     uint8_t * buffer;
 * }}</pre>
 */
public class XrCameraImageDataRawBufferBD extends Struct<XrCameraImageDataRawBufferBD> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        WIDTH,
        HEIGHT,
        STRIDE,
        BYTESPERPIXEL,
        PIXELSTRIDE,
        BUFFERSIZE,
        BUFFER;

    static {
        Layout layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        NEXT = layout.offsetof(1);
        WIDTH = layout.offsetof(2);
        HEIGHT = layout.offsetof(3);
        STRIDE = layout.offsetof(4);
        BYTESPERPIXEL = layout.offsetof(5);
        PIXELSTRIDE = layout.offsetof(6);
        BUFFERSIZE = layout.offsetof(7);
        BUFFER = layout.offsetof(8);
    }

    protected XrCameraImageDataRawBufferBD(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrCameraImageDataRawBufferBD create(long address, @Nullable ByteBuffer container) {
        return new XrCameraImageDataRawBufferBD(address, container);
    }

    /**
     * Creates a {@code XrCameraImageDataRawBufferBD} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrCameraImageDataRawBufferBD(ByteBuffer container) {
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
    /** @return the value of the {@code width} field. */
    @NativeType("uint32_t")
    public int width() { return nwidth(address()); }
    /** @return the value of the {@code height} field. */
    @NativeType("uint32_t")
    public int height() { return nheight(address()); }
    /** @return the value of the {@code stride} field. */
    @NativeType("uint32_t")
    public int stride() { return nstride(address()); }
    /** @return the value of the {@code bytesPerPixel} field. */
    @NativeType("uint32_t")
    public int bytesPerPixel() { return nbytesPerPixel(address()); }
    /** @return the value of the {@code pixelStride} field. */
    @NativeType("uint32_t")
    public int pixelStride() { return npixelStride(address()); }
    /** @return the value of the {@code bufferSize} field. */
    @NativeType("uint32_t")
    public int bufferSize() { return nbufferSize(address()); }
    /** @return a {@link ByteBuffer} view of the data pointed to by the {@code buffer} field. */
    @NativeType("uint8_t *")
    public ByteBuffer buffer() { return nbuffer(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrCameraImageDataRawBufferBD type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_IMAGE_DATA_RAW_BUFFER_BD TYPE_CAMERA_IMAGE_DATA_RAW_BUFFER_BD} value to the {@code type} field. */
    public XrCameraImageDataRawBufferBD type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_IMAGE_DATA_RAW_BUFFER_BD); }
    /** Sets the specified value to the {@code next} field. */
    public XrCameraImageDataRawBufferBD next(@NativeType("void *") long value) { nnext(address(), value); return this; }
    /** Sets the specified value to the {@code width} field. */
    public XrCameraImageDataRawBufferBD width(@NativeType("uint32_t") int value) { nwidth(address(), value); return this; }
    /** Sets the specified value to the {@code height} field. */
    public XrCameraImageDataRawBufferBD height(@NativeType("uint32_t") int value) { nheight(address(), value); return this; }
    /** Sets the specified value to the {@code stride} field. */
    public XrCameraImageDataRawBufferBD stride(@NativeType("uint32_t") int value) { nstride(address(), value); return this; }
    /** Sets the specified value to the {@code bytesPerPixel} field. */
    public XrCameraImageDataRawBufferBD bytesPerPixel(@NativeType("uint32_t") int value) { nbytesPerPixel(address(), value); return this; }
    /** Sets the specified value to the {@code pixelStride} field. */
    public XrCameraImageDataRawBufferBD pixelStride(@NativeType("uint32_t") int value) { npixelStride(address(), value); return this; }
    /** Sets the address of the specified {@link ByteBuffer} to the {@code buffer} field. */
    public XrCameraImageDataRawBufferBD buffer(@NativeType("uint8_t *") ByteBuffer value) { nbuffer(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrCameraImageDataRawBufferBD set(
        int type,
        long next,
        int width,
        int height,
        int stride,
        int bytesPerPixel,
        int pixelStride,
        ByteBuffer buffer
    ) {
        type(type);
        next(next);
        width(width);
        height(height);
        stride(stride);
        bytesPerPixel(bytesPerPixel);
        pixelStride(pixelStride);
        buffer(buffer);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrCameraImageDataRawBufferBD set(XrCameraImageDataRawBufferBD src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrCameraImageDataRawBufferBD} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrCameraImageDataRawBufferBD malloc() {
        return new XrCameraImageDataRawBufferBD(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrCameraImageDataRawBufferBD} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrCameraImageDataRawBufferBD calloc() {
        return new XrCameraImageDataRawBufferBD(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrCameraImageDataRawBufferBD} instance allocated with {@link BufferUtils}. */
    public static XrCameraImageDataRawBufferBD create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrCameraImageDataRawBufferBD(memAddress(container), container);
    }

    /** Returns a new {@code XrCameraImageDataRawBufferBD} instance for the specified memory address. */
    public static XrCameraImageDataRawBufferBD create(long address) {
        return new XrCameraImageDataRawBufferBD(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrCameraImageDataRawBufferBD createSafe(long address) {
        return address == NULL ? null : new XrCameraImageDataRawBufferBD(address, null);
    }

    /** Downcasts the specified {@code XrCameraImageDataBaseHeaderBD} instance to {@code XrCameraImageDataRawBufferBD}. */
    public static XrCameraImageDataRawBufferBD create(XrCameraImageDataBaseHeaderBD value) {
        return new XrCameraImageDataRawBufferBD(value.address(), __getContainer(value));
    }

    /**
     * Returns a new {@link XrCameraImageDataRawBufferBD.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraImageDataRawBufferBD.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrCameraImageDataRawBufferBD.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraImageDataRawBufferBD.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraImageDataRawBufferBD.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraImageDataRawBufferBD.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrCameraImageDataRawBufferBD.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrCameraImageDataRawBufferBD.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrCameraImageDataRawBufferBD.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /** Downcasts the specified {@code XrCameraImageDataBaseHeaderBD.Buffer} instance to {@code XrCameraImageDataRawBufferBD.Buffer}. */
    public static XrCameraImageDataRawBufferBD.Buffer create(XrCameraImageDataBaseHeaderBD.Buffer value) {
        return new XrCameraImageDataRawBufferBD.Buffer(value.address(), __getContainer(value), -1, 0, value.remaining(), value.remaining());
    }

    /**
     * Returns a new {@code XrCameraImageDataRawBufferBD} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraImageDataRawBufferBD malloc(MemoryStack stack) {
        return new XrCameraImageDataRawBufferBD(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrCameraImageDataRawBufferBD} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraImageDataRawBufferBD calloc(MemoryStack stack) {
        return new XrCameraImageDataRawBufferBD(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrCameraImageDataRawBufferBD.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraImageDataRawBufferBD.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraImageDataRawBufferBD.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraImageDataRawBufferBD.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrCameraImageDataRawBufferBD.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrCameraImageDataRawBufferBD.NEXT); }
    /** Unsafe version of {@link #width}. */
    public static int nwidth(long struct) { return memGetInt(struct + XrCameraImageDataRawBufferBD.WIDTH); }
    /** Unsafe version of {@link #height}. */
    public static int nheight(long struct) { return memGetInt(struct + XrCameraImageDataRawBufferBD.HEIGHT); }
    /** Unsafe version of {@link #stride}. */
    public static int nstride(long struct) { return memGetInt(struct + XrCameraImageDataRawBufferBD.STRIDE); }
    /** Unsafe version of {@link #bytesPerPixel}. */
    public static int nbytesPerPixel(long struct) { return memGetInt(struct + XrCameraImageDataRawBufferBD.BYTESPERPIXEL); }
    /** Unsafe version of {@link #pixelStride}. */
    public static int npixelStride(long struct) { return memGetInt(struct + XrCameraImageDataRawBufferBD.PIXELSTRIDE); }
    /** Unsafe version of {@link #bufferSize}. */
    public static int nbufferSize(long struct) { return memGetInt(struct + XrCameraImageDataRawBufferBD.BUFFERSIZE); }
    /** Unsafe version of {@link #buffer() buffer}. */
    public static ByteBuffer nbuffer(long struct) { return memByteBuffer(memGetAddress(struct + XrCameraImageDataRawBufferBD.BUFFER), nbufferSize(struct)); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrCameraImageDataRawBufferBD.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrCameraImageDataRawBufferBD.NEXT, value); }
    /** Unsafe version of {@link #width(int) width}. */
    public static void nwidth(long struct, int value) { memPutInt(struct + XrCameraImageDataRawBufferBD.WIDTH, value); }
    /** Unsafe version of {@link #height(int) height}. */
    public static void nheight(long struct, int value) { memPutInt(struct + XrCameraImageDataRawBufferBD.HEIGHT, value); }
    /** Unsafe version of {@link #stride(int) stride}. */
    public static void nstride(long struct, int value) { memPutInt(struct + XrCameraImageDataRawBufferBD.STRIDE, value); }
    /** Unsafe version of {@link #bytesPerPixel(int) bytesPerPixel}. */
    public static void nbytesPerPixel(long struct, int value) { memPutInt(struct + XrCameraImageDataRawBufferBD.BYTESPERPIXEL, value); }
    /** Unsafe version of {@link #pixelStride(int) pixelStride}. */
    public static void npixelStride(long struct, int value) { memPutInt(struct + XrCameraImageDataRawBufferBD.PIXELSTRIDE, value); }
    /** Sets the specified value to the {@code bufferSize} field of the specified {@code struct}. */
    public static void nbufferSize(long struct, int value) { memPutInt(struct + XrCameraImageDataRawBufferBD.BUFFERSIZE, value); }
    /** Unsafe version of {@link #buffer(ByteBuffer) buffer}. */
    public static void nbuffer(long struct, ByteBuffer value) { memPutAddress(struct + XrCameraImageDataRawBufferBD.BUFFER, memAddress(value)); nbufferSize(struct, value.remaining()); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + XrCameraImageDataRawBufferBD.BUFFER));
    }

    // -----------------------------------

    /** An array of {@link XrCameraImageDataRawBufferBD} structs. */
    public static class Buffer extends StructBuffer<XrCameraImageDataRawBufferBD, Buffer> implements NativeResource {

        private static final XrCameraImageDataRawBufferBD ELEMENT_FACTORY = XrCameraImageDataRawBufferBD.create(-1L);

        /**
         * Creates a new {@code XrCameraImageDataRawBufferBD.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrCameraImageDataRawBufferBD#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrCameraImageDataRawBufferBD getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrCameraImageDataRawBufferBD.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void *")
        public long next() { return XrCameraImageDataRawBufferBD.nnext(address()); }
        /** @return the value of the {@code width} field. */
        @NativeType("uint32_t")
        public int width() { return XrCameraImageDataRawBufferBD.nwidth(address()); }
        /** @return the value of the {@code height} field. */
        @NativeType("uint32_t")
        public int height() { return XrCameraImageDataRawBufferBD.nheight(address()); }
        /** @return the value of the {@code stride} field. */
        @NativeType("uint32_t")
        public int stride() { return XrCameraImageDataRawBufferBD.nstride(address()); }
        /** @return the value of the {@code bytesPerPixel} field. */
        @NativeType("uint32_t")
        public int bytesPerPixel() { return XrCameraImageDataRawBufferBD.nbytesPerPixel(address()); }
        /** @return the value of the {@code pixelStride} field. */
        @NativeType("uint32_t")
        public int pixelStride() { return XrCameraImageDataRawBufferBD.npixelStride(address()); }
        /** @return the value of the {@code bufferSize} field. */
        @NativeType("uint32_t")
        public int bufferSize() { return XrCameraImageDataRawBufferBD.nbufferSize(address()); }
        /** @return a {@link ByteBuffer} view of the data pointed to by the {@code buffer} field. */
        @NativeType("uint8_t *")
        public ByteBuffer buffer() { return XrCameraImageDataRawBufferBD.nbuffer(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrCameraImageDataRawBufferBD.Buffer type(@NativeType("XrStructureType") int value) { XrCameraImageDataRawBufferBD.ntype(address(), value); return this; }
        /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_IMAGE_DATA_RAW_BUFFER_BD TYPE_CAMERA_IMAGE_DATA_RAW_BUFFER_BD} value to the {@code type} field. */
        public XrCameraImageDataRawBufferBD.Buffer type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_IMAGE_DATA_RAW_BUFFER_BD); }
        /** Sets the specified value to the {@code next} field. */
        public XrCameraImageDataRawBufferBD.Buffer next(@NativeType("void *") long value) { XrCameraImageDataRawBufferBD.nnext(address(), value); return this; }
        /** Sets the specified value to the {@code width} field. */
        public XrCameraImageDataRawBufferBD.Buffer width(@NativeType("uint32_t") int value) { XrCameraImageDataRawBufferBD.nwidth(address(), value); return this; }
        /** Sets the specified value to the {@code height} field. */
        public XrCameraImageDataRawBufferBD.Buffer height(@NativeType("uint32_t") int value) { XrCameraImageDataRawBufferBD.nheight(address(), value); return this; }
        /** Sets the specified value to the {@code stride} field. */
        public XrCameraImageDataRawBufferBD.Buffer stride(@NativeType("uint32_t") int value) { XrCameraImageDataRawBufferBD.nstride(address(), value); return this; }
        /** Sets the specified value to the {@code bytesPerPixel} field. */
        public XrCameraImageDataRawBufferBD.Buffer bytesPerPixel(@NativeType("uint32_t") int value) { XrCameraImageDataRawBufferBD.nbytesPerPixel(address(), value); return this; }
        /** Sets the specified value to the {@code pixelStride} field. */
        public XrCameraImageDataRawBufferBD.Buffer pixelStride(@NativeType("uint32_t") int value) { XrCameraImageDataRawBufferBD.npixelStride(address(), value); return this; }
        /** Sets the address of the specified {@link ByteBuffer} to the {@code buffer} field. */
        public XrCameraImageDataRawBufferBD.Buffer buffer(@NativeType("uint8_t *") ByteBuffer value) { XrCameraImageDataRawBufferBD.nbuffer(address(), value); return this; }

    }

}