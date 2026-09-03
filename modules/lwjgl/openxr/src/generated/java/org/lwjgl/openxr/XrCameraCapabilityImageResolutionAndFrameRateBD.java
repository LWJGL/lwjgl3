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
 * struct XrCameraCapabilityImageResolutionAndFrameRateBD {
 *     XrStructureType type;
 *     void const * next;
 *     {@link XrExtent2Di XrExtent2Di} resolution;
 *     uint32_t frameRate;
 * }</code></pre>
 */
public class XrCameraCapabilityImageResolutionAndFrameRateBD extends Struct<XrCameraCapabilityImageResolutionAndFrameRateBD> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        RESOLUTION,
        FRAMERATE;

    static {
        XrExtent2Di.createSafe(NULL);

        Layout layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(XrExtent2Di.SIZEOF, XrExtent2Di.ALIGNOF),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        NEXT = layout.offsetof(1);
        RESOLUTION = layout.offsetof(2);
        FRAMERATE = layout.offsetof(3);
    }

    protected XrCameraCapabilityImageResolutionAndFrameRateBD(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrCameraCapabilityImageResolutionAndFrameRateBD create(long address, @Nullable ByteBuffer container) {
        return new XrCameraCapabilityImageResolutionAndFrameRateBD(address, container);
    }

    /**
     * Creates a {@code XrCameraCapabilityImageResolutionAndFrameRateBD} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrCameraCapabilityImageResolutionAndFrameRateBD(ByteBuffer container) {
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
    /** @return a {@link XrExtent2Di} view of the {@code resolution} field. */
    public XrExtent2Di resolution() { return nresolution(address()); }
    /** @return the value of the {@code frameRate} field. */
    @NativeType("uint32_t")
    public int frameRate() { return nframeRate(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrCameraCapabilityImageResolutionAndFrameRateBD type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_CAPABILITY_IMAGE_RESOLUTION_AND_FRAME_RATE_BD TYPE_CAMERA_CAPABILITY_IMAGE_RESOLUTION_AND_FRAME_RATE_BD} value to the {@code type} field. */
    public XrCameraCapabilityImageResolutionAndFrameRateBD type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_CAPABILITY_IMAGE_RESOLUTION_AND_FRAME_RATE_BD); }
    /** Sets the specified value to the {@code next} field. */
    public XrCameraCapabilityImageResolutionAndFrameRateBD next(@NativeType("void const *") long value) { nnext(address(), value); return this; }
    /** Copies the specified {@link XrExtent2Di} to the {@code resolution} field. */
    public XrCameraCapabilityImageResolutionAndFrameRateBD resolution(XrExtent2Di value) { nresolution(address(), value); return this; }
    /** Passes the {@code resolution} field to the specified {@link java.util.function.Consumer Consumer}. */
    public XrCameraCapabilityImageResolutionAndFrameRateBD resolution(java.util.function.Consumer<XrExtent2Di> consumer) { consumer.accept(resolution()); return this; }
    /** Sets the specified value to the {@code frameRate} field. */
    public XrCameraCapabilityImageResolutionAndFrameRateBD frameRate(@NativeType("uint32_t") int value) { nframeRate(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrCameraCapabilityImageResolutionAndFrameRateBD set(
        int type,
        long next,
        XrExtent2Di resolution,
        int frameRate
    ) {
        type(type);
        next(next);
        resolution(resolution);
        frameRate(frameRate);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrCameraCapabilityImageResolutionAndFrameRateBD set(XrCameraCapabilityImageResolutionAndFrameRateBD src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrCameraCapabilityImageResolutionAndFrameRateBD} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrCameraCapabilityImageResolutionAndFrameRateBD malloc() {
        return new XrCameraCapabilityImageResolutionAndFrameRateBD(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrCameraCapabilityImageResolutionAndFrameRateBD} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrCameraCapabilityImageResolutionAndFrameRateBD calloc() {
        return new XrCameraCapabilityImageResolutionAndFrameRateBD(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrCameraCapabilityImageResolutionAndFrameRateBD} instance allocated with {@link BufferUtils}. */
    public static XrCameraCapabilityImageResolutionAndFrameRateBD create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrCameraCapabilityImageResolutionAndFrameRateBD(memAddress(container), container);
    }

    /** Returns a new {@code XrCameraCapabilityImageResolutionAndFrameRateBD} instance for the specified memory address. */
    public static XrCameraCapabilityImageResolutionAndFrameRateBD create(long address) {
        return new XrCameraCapabilityImageResolutionAndFrameRateBD(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrCameraCapabilityImageResolutionAndFrameRateBD createSafe(long address) {
        return address == NULL ? null : new XrCameraCapabilityImageResolutionAndFrameRateBD(address, null);
    }

    /** Downcasts the specified {@code XrCameraCapabilityBaseHeaderBD} instance to {@code XrCameraCapabilityImageResolutionAndFrameRateBD}. */
    public static XrCameraCapabilityImageResolutionAndFrameRateBD create(XrCameraCapabilityBaseHeaderBD value) {
        return new XrCameraCapabilityImageResolutionAndFrameRateBD(value.address(), __getContainer(value));
    }

    /**
     * Returns a new {@link XrCameraCapabilityImageResolutionAndFrameRateBD.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraCapabilityImageResolutionAndFrameRateBD.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrCameraCapabilityImageResolutionAndFrameRateBD.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraCapabilityImageResolutionAndFrameRateBD.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraCapabilityImageResolutionAndFrameRateBD.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraCapabilityImageResolutionAndFrameRateBD.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrCameraCapabilityImageResolutionAndFrameRateBD.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrCameraCapabilityImageResolutionAndFrameRateBD.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrCameraCapabilityImageResolutionAndFrameRateBD.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /** Downcasts the specified {@code XrCameraCapabilityBaseHeaderBD.Buffer} instance to {@code XrCameraCapabilityImageResolutionAndFrameRateBD.Buffer}. */
    public static XrCameraCapabilityImageResolutionAndFrameRateBD.Buffer create(XrCameraCapabilityBaseHeaderBD.Buffer value) {
        return new XrCameraCapabilityImageResolutionAndFrameRateBD.Buffer(value.address(), __getContainer(value), -1, 0, value.remaining(), value.remaining());
    }

    /**
     * Returns a new {@code XrCameraCapabilityImageResolutionAndFrameRateBD} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraCapabilityImageResolutionAndFrameRateBD malloc(MemoryStack stack) {
        return new XrCameraCapabilityImageResolutionAndFrameRateBD(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrCameraCapabilityImageResolutionAndFrameRateBD} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraCapabilityImageResolutionAndFrameRateBD calloc(MemoryStack stack) {
        return new XrCameraCapabilityImageResolutionAndFrameRateBD(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrCameraCapabilityImageResolutionAndFrameRateBD.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraCapabilityImageResolutionAndFrameRateBD.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraCapabilityImageResolutionAndFrameRateBD.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraCapabilityImageResolutionAndFrameRateBD.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrCameraCapabilityImageResolutionAndFrameRateBD.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrCameraCapabilityImageResolutionAndFrameRateBD.NEXT); }
    /** Unsafe version of {@link #resolution}. */
    public static XrExtent2Di nresolution(long struct) { return XrExtent2Di.create(struct + XrCameraCapabilityImageResolutionAndFrameRateBD.RESOLUTION); }
    /** Unsafe version of {@link #frameRate}. */
    public static int nframeRate(long struct) { return memGetInt(struct + XrCameraCapabilityImageResolutionAndFrameRateBD.FRAMERATE); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrCameraCapabilityImageResolutionAndFrameRateBD.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrCameraCapabilityImageResolutionAndFrameRateBD.NEXT, value); }
    /** Unsafe version of {@link #resolution(XrExtent2Di) resolution}. */
    public static void nresolution(long struct, XrExtent2Di value) { memCopy(value.address(), struct + XrCameraCapabilityImageResolutionAndFrameRateBD.RESOLUTION, XrExtent2Di.SIZEOF); }
    /** Unsafe version of {@link #frameRate(int) frameRate}. */
    public static void nframeRate(long struct, int value) { memPutInt(struct + XrCameraCapabilityImageResolutionAndFrameRateBD.FRAMERATE, value); }

    // -----------------------------------

    /** An array of {@link XrCameraCapabilityImageResolutionAndFrameRateBD} structs. */
    public static class Buffer extends StructBuffer<XrCameraCapabilityImageResolutionAndFrameRateBD, Buffer> implements NativeResource {

        private static final XrCameraCapabilityImageResolutionAndFrameRateBD ELEMENT_FACTORY = XrCameraCapabilityImageResolutionAndFrameRateBD.create(-1L);

        /**
         * Creates a new {@code XrCameraCapabilityImageResolutionAndFrameRateBD.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrCameraCapabilityImageResolutionAndFrameRateBD#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrCameraCapabilityImageResolutionAndFrameRateBD getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrCameraCapabilityImageResolutionAndFrameRateBD.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void const *")
        public long next() { return XrCameraCapabilityImageResolutionAndFrameRateBD.nnext(address()); }
        /** @return a {@link XrExtent2Di} view of the {@code resolution} field. */
        public XrExtent2Di resolution() { return XrCameraCapabilityImageResolutionAndFrameRateBD.nresolution(address()); }
        /** @return the value of the {@code frameRate} field. */
        @NativeType("uint32_t")
        public int frameRate() { return XrCameraCapabilityImageResolutionAndFrameRateBD.nframeRate(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrCameraCapabilityImageResolutionAndFrameRateBD.Buffer type(@NativeType("XrStructureType") int value) { XrCameraCapabilityImageResolutionAndFrameRateBD.ntype(address(), value); return this; }
        /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_CAPABILITY_IMAGE_RESOLUTION_AND_FRAME_RATE_BD TYPE_CAMERA_CAPABILITY_IMAGE_RESOLUTION_AND_FRAME_RATE_BD} value to the {@code type} field. */
        public XrCameraCapabilityImageResolutionAndFrameRateBD.Buffer type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_CAPABILITY_IMAGE_RESOLUTION_AND_FRAME_RATE_BD); }
        /** Sets the specified value to the {@code next} field. */
        public XrCameraCapabilityImageResolutionAndFrameRateBD.Buffer next(@NativeType("void const *") long value) { XrCameraCapabilityImageResolutionAndFrameRateBD.nnext(address(), value); return this; }
        /** Copies the specified {@link XrExtent2Di} to the {@code resolution} field. */
        public XrCameraCapabilityImageResolutionAndFrameRateBD.Buffer resolution(XrExtent2Di value) { XrCameraCapabilityImageResolutionAndFrameRateBD.nresolution(address(), value); return this; }
        /** Passes the {@code resolution} field to the specified {@link java.util.function.Consumer Consumer}. */
        public XrCameraCapabilityImageResolutionAndFrameRateBD.Buffer resolution(java.util.function.Consumer<XrExtent2Di> consumer) { consumer.accept(resolution()); return this; }
        /** Sets the specified value to the {@code frameRate} field. */
        public XrCameraCapabilityImageResolutionAndFrameRateBD.Buffer frameRate(@NativeType("uint32_t") int value) { XrCameraCapabilityImageResolutionAndFrameRateBD.nframeRate(address(), value); return this; }

    }

}