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
 * struct XrSpatialReferenceImagePlaneEXT {
 *     uint32_t bufferSize;
 *     uint8_t const * buffer;
 *     uint32_t rowStride;
 *     uint32_t pixelStride;
 * }}</pre>
 */
public class XrSpatialReferenceImagePlaneEXT extends Struct<XrSpatialReferenceImagePlaneEXT> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        BUFFERSIZE,
        BUFFER,
        ROWSTRIDE,
        PIXELSTRIDE;

    static {
        Layout layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(4),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        BUFFERSIZE = layout.offsetof(0);
        BUFFER = layout.offsetof(1);
        ROWSTRIDE = layout.offsetof(2);
        PIXELSTRIDE = layout.offsetof(3);
    }

    protected XrSpatialReferenceImagePlaneEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrSpatialReferenceImagePlaneEXT create(long address, @Nullable ByteBuffer container) {
        return new XrSpatialReferenceImagePlaneEXT(address, container);
    }

    /**
     * Creates a {@code XrSpatialReferenceImagePlaneEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrSpatialReferenceImagePlaneEXT(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code bufferSize} field. */
    @NativeType("uint32_t")
    public int bufferSize() { return nbufferSize(address()); }
    /** @return a {@link ByteBuffer} view of the data pointed to by the {@code buffer} field. */
    @NativeType("uint8_t const *")
    public ByteBuffer buffer() { return nbuffer(address()); }
    /** @return the value of the {@code rowStride} field. */
    @NativeType("uint32_t")
    public int rowStride() { return nrowStride(address()); }
    /** @return the value of the {@code pixelStride} field. */
    @NativeType("uint32_t")
    public int pixelStride() { return npixelStride(address()); }

    /** Sets the address of the specified {@link ByteBuffer} to the {@code buffer} field. */
    public XrSpatialReferenceImagePlaneEXT buffer(@NativeType("uint8_t const *") ByteBuffer value) { nbuffer(address(), value); return this; }
    /** Sets the specified value to the {@code rowStride} field. */
    public XrSpatialReferenceImagePlaneEXT rowStride(@NativeType("uint32_t") int value) { nrowStride(address(), value); return this; }
    /** Sets the specified value to the {@code pixelStride} field. */
    public XrSpatialReferenceImagePlaneEXT pixelStride(@NativeType("uint32_t") int value) { npixelStride(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrSpatialReferenceImagePlaneEXT set(
        ByteBuffer buffer,
        int rowStride,
        int pixelStride
    ) {
        buffer(buffer);
        rowStride(rowStride);
        pixelStride(pixelStride);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrSpatialReferenceImagePlaneEXT set(XrSpatialReferenceImagePlaneEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrSpatialReferenceImagePlaneEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrSpatialReferenceImagePlaneEXT malloc() {
        return new XrSpatialReferenceImagePlaneEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialReferenceImagePlaneEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrSpatialReferenceImagePlaneEXT calloc() {
        return new XrSpatialReferenceImagePlaneEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialReferenceImagePlaneEXT} instance allocated with {@link BufferUtils}. */
    public static XrSpatialReferenceImagePlaneEXT create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrSpatialReferenceImagePlaneEXT(memAddress(container), container);
    }

    /** Returns a new {@code XrSpatialReferenceImagePlaneEXT} instance for the specified memory address. */
    public static XrSpatialReferenceImagePlaneEXT create(long address) {
        return new XrSpatialReferenceImagePlaneEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrSpatialReferenceImagePlaneEXT createSafe(long address) {
        return address == NULL ? null : new XrSpatialReferenceImagePlaneEXT(address, null);
    }

    /**
     * Returns a new {@link XrSpatialReferenceImagePlaneEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialReferenceImagePlaneEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrSpatialReferenceImagePlaneEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialReferenceImagePlaneEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialReferenceImagePlaneEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialReferenceImagePlaneEXT.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrSpatialReferenceImagePlaneEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrSpatialReferenceImagePlaneEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrSpatialReferenceImagePlaneEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrSpatialReferenceImagePlaneEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialReferenceImagePlaneEXT malloc(MemoryStack stack) {
        return new XrSpatialReferenceImagePlaneEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrSpatialReferenceImagePlaneEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialReferenceImagePlaneEXT calloc(MemoryStack stack) {
        return new XrSpatialReferenceImagePlaneEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrSpatialReferenceImagePlaneEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialReferenceImagePlaneEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialReferenceImagePlaneEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialReferenceImagePlaneEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #bufferSize}. */
    public static int nbufferSize(long struct) { return memGetInt(struct + XrSpatialReferenceImagePlaneEXT.BUFFERSIZE); }
    /** Unsafe version of {@link #buffer() buffer}. */
    public static ByteBuffer nbuffer(long struct) { return memByteBuffer(memGetAddress(struct + XrSpatialReferenceImagePlaneEXT.BUFFER), nbufferSize(struct)); }
    /** Unsafe version of {@link #rowStride}. */
    public static int nrowStride(long struct) { return memGetInt(struct + XrSpatialReferenceImagePlaneEXT.ROWSTRIDE); }
    /** Unsafe version of {@link #pixelStride}. */
    public static int npixelStride(long struct) { return memGetInt(struct + XrSpatialReferenceImagePlaneEXT.PIXELSTRIDE); }

    /** Sets the specified value to the {@code bufferSize} field of the specified {@code struct}. */
    public static void nbufferSize(long struct, int value) { memPutInt(struct + XrSpatialReferenceImagePlaneEXT.BUFFERSIZE, value); }
    /** Unsafe version of {@link #buffer(ByteBuffer) buffer}. */
    public static void nbuffer(long struct, ByteBuffer value) { memPutAddress(struct + XrSpatialReferenceImagePlaneEXT.BUFFER, memAddress(value)); nbufferSize(struct, value.remaining()); }
    /** Unsafe version of {@link #rowStride(int) rowStride}. */
    public static void nrowStride(long struct, int value) { memPutInt(struct + XrSpatialReferenceImagePlaneEXT.ROWSTRIDE, value); }
    /** Unsafe version of {@link #pixelStride(int) pixelStride}. */
    public static void npixelStride(long struct, int value) { memPutInt(struct + XrSpatialReferenceImagePlaneEXT.PIXELSTRIDE, value); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + XrSpatialReferenceImagePlaneEXT.BUFFER));
    }

    // -----------------------------------

    /** An array of {@link XrSpatialReferenceImagePlaneEXT} structs. */
    public static class Buffer extends StructBuffer<XrSpatialReferenceImagePlaneEXT, Buffer> implements NativeResource {

        private static final XrSpatialReferenceImagePlaneEXT ELEMENT_FACTORY = XrSpatialReferenceImagePlaneEXT.create(-1L);

        /**
         * Creates a new {@code XrSpatialReferenceImagePlaneEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrSpatialReferenceImagePlaneEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrSpatialReferenceImagePlaneEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code bufferSize} field. */
        @NativeType("uint32_t")
        public int bufferSize() { return XrSpatialReferenceImagePlaneEXT.nbufferSize(address()); }
        /** @return a {@link ByteBuffer} view of the data pointed to by the {@code buffer} field. */
        @NativeType("uint8_t const *")
        public ByteBuffer buffer() { return XrSpatialReferenceImagePlaneEXT.nbuffer(address()); }
        /** @return the value of the {@code rowStride} field. */
        @NativeType("uint32_t")
        public int rowStride() { return XrSpatialReferenceImagePlaneEXT.nrowStride(address()); }
        /** @return the value of the {@code pixelStride} field. */
        @NativeType("uint32_t")
        public int pixelStride() { return XrSpatialReferenceImagePlaneEXT.npixelStride(address()); }

        /** Sets the address of the specified {@link ByteBuffer} to the {@code buffer} field. */
        public XrSpatialReferenceImagePlaneEXT.Buffer buffer(@NativeType("uint8_t const *") ByteBuffer value) { XrSpatialReferenceImagePlaneEXT.nbuffer(address(), value); return this; }
        /** Sets the specified value to the {@code rowStride} field. */
        public XrSpatialReferenceImagePlaneEXT.Buffer rowStride(@NativeType("uint32_t") int value) { XrSpatialReferenceImagePlaneEXT.nrowStride(address(), value); return this; }
        /** Sets the specified value to the {@code pixelStride} field. */
        public XrSpatialReferenceImagePlaneEXT.Buffer pixelStride(@NativeType("uint32_t") int value) { XrSpatialReferenceImagePlaneEXT.npixelStride(address(), value); return this; }

    }

}