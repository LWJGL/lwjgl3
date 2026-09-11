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
 * <pre><code>
 * struct XrCameraSupportedCapabilityImageResolutionAndFrameRateBD {
 *     XrStructureType type;
 *     void * next;
 *     uint32_t resolutionAndFrameRateCapacityInput;
 *     uint32_t resolutionAndFrameRateCountOutput;
 *     {@link XrCameraImageResolutionAndFrameRateBD XrCameraImageResolutionAndFrameRateBD} * resolutionAndFrameRates;
 * }</code></pre>
 */
public class XrCameraSupportedCapabilityImageResolutionAndFrameRateBD extends Struct<XrCameraSupportedCapabilityImageResolutionAndFrameRateBD> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        RESOLUTIONANDFRAMERATECAPACITYINPUT,
        RESOLUTIONANDFRAMERATECOUNTOUTPUT,
        RESOLUTIONANDFRAMERATES;

    static {
        var layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(4),
            __member(4),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        NEXT = layout.offsetof(1);
        RESOLUTIONANDFRAMERATECAPACITYINPUT = layout.offsetof(2);
        RESOLUTIONANDFRAMERATECOUNTOUTPUT = layout.offsetof(3);
        RESOLUTIONANDFRAMERATES = layout.offsetof(4);
    }

    protected XrCameraSupportedCapabilityImageResolutionAndFrameRateBD(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrCameraSupportedCapabilityImageResolutionAndFrameRateBD create(long address, @Nullable ByteBuffer container) {
        return new XrCameraSupportedCapabilityImageResolutionAndFrameRateBD(address, container);
    }

    /**
     * Creates a {@code XrCameraSupportedCapabilityImageResolutionAndFrameRateBD} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrCameraSupportedCapabilityImageResolutionAndFrameRateBD(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code type} field. */
    public @NativeType("XrStructureType") int type() { return ntype(address()); }
    /** @return the value of the {@code next} field. */
    public @NativeType("void *") long next() { return nnext(address()); }
    /** @return the value of the {@code resolutionAndFrameRateCapacityInput} field. */
    public @NativeType("uint32_t") int resolutionAndFrameRateCapacityInput() { return nresolutionAndFrameRateCapacityInput(address()); }
    /** @return the value of the {@code resolutionAndFrameRateCountOutput} field. */
    public @NativeType("uint32_t") int resolutionAndFrameRateCountOutput() { return nresolutionAndFrameRateCountOutput(address()); }
    /** @return a {@link XrCameraImageResolutionAndFrameRateBD.Buffer} view of the struct array pointed to by the {@code resolutionAndFrameRates} field. */
    public @NativeType("XrCameraImageResolutionAndFrameRateBD *") XrCameraImageResolutionAndFrameRateBD.@Nullable Buffer resolutionAndFrameRates() { return nresolutionAndFrameRates(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrCameraSupportedCapabilityImageResolutionAndFrameRateBD type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_SUPPORTED_CAPABILITY_IMAGE_RESOLUTION_AND_FRAME_RATE_BD TYPE_CAMERA_SUPPORTED_CAPABILITY_IMAGE_RESOLUTION_AND_FRAME_RATE_BD} value to the {@code type} field. */
    public XrCameraSupportedCapabilityImageResolutionAndFrameRateBD type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_SUPPORTED_CAPABILITY_IMAGE_RESOLUTION_AND_FRAME_RATE_BD); }
    /** Sets the specified value to the {@code next} field. */
    public XrCameraSupportedCapabilityImageResolutionAndFrameRateBD next(@NativeType("void *") long value) { nnext(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrCameraSupportedCapabilityImageResolutionAndFrameRateBD set(
        int type,
        long next
    ) {
        type(type);
        next(next);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrCameraSupportedCapabilityImageResolutionAndFrameRateBD set(XrCameraSupportedCapabilityImageResolutionAndFrameRateBD src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrCameraSupportedCapabilityImageResolutionAndFrameRateBD} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrCameraSupportedCapabilityImageResolutionAndFrameRateBD malloc() {
        return new XrCameraSupportedCapabilityImageResolutionAndFrameRateBD(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrCameraSupportedCapabilityImageResolutionAndFrameRateBD} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrCameraSupportedCapabilityImageResolutionAndFrameRateBD calloc() {
        return new XrCameraSupportedCapabilityImageResolutionAndFrameRateBD(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrCameraSupportedCapabilityImageResolutionAndFrameRateBD} instance allocated with {@link BufferUtils}. */
    public static XrCameraSupportedCapabilityImageResolutionAndFrameRateBD create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrCameraSupportedCapabilityImageResolutionAndFrameRateBD(memAddress(container), container);
    }

    /** Returns a new {@code XrCameraSupportedCapabilityImageResolutionAndFrameRateBD} instance for the specified memory address. */
    public static XrCameraSupportedCapabilityImageResolutionAndFrameRateBD create(long address) {
        return new XrCameraSupportedCapabilityImageResolutionAndFrameRateBD(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrCameraSupportedCapabilityImageResolutionAndFrameRateBD createSafe(long address) {
        return address == NULL ? null : new XrCameraSupportedCapabilityImageResolutionAndFrameRateBD(address, null);
    }

    /** Downcasts the specified {@code XrCameraSupportedCapabilityBaseHeaderBD} instance to {@code XrCameraSupportedCapabilityImageResolutionAndFrameRateBD}. */
    public static XrCameraSupportedCapabilityImageResolutionAndFrameRateBD create(XrCameraSupportedCapabilityBaseHeaderBD value) {
        return new XrCameraSupportedCapabilityImageResolutionAndFrameRateBD(value.address(), __getContainer(value));
    }

    /**
     * Returns a new {@link XrCameraSupportedCapabilityImageResolutionAndFrameRateBD.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraSupportedCapabilityImageResolutionAndFrameRateBD.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrCameraSupportedCapabilityImageResolutionAndFrameRateBD.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraSupportedCapabilityImageResolutionAndFrameRateBD.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraSupportedCapabilityImageResolutionAndFrameRateBD.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraSupportedCapabilityImageResolutionAndFrameRateBD.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrCameraSupportedCapabilityImageResolutionAndFrameRateBD.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrCameraSupportedCapabilityImageResolutionAndFrameRateBD.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrCameraSupportedCapabilityImageResolutionAndFrameRateBD.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /** Downcasts the specified {@code XrCameraSupportedCapabilityBaseHeaderBD.Buffer} instance to {@code XrCameraSupportedCapabilityImageResolutionAndFrameRateBD.Buffer}. */
    public static XrCameraSupportedCapabilityImageResolutionAndFrameRateBD.Buffer create(XrCameraSupportedCapabilityBaseHeaderBD.Buffer value) {
        return new XrCameraSupportedCapabilityImageResolutionAndFrameRateBD.Buffer(value.address(), __getContainer(value), -1, 0, value.remaining(), value.remaining());
    }

    /**
     * Returns a new {@code XrCameraSupportedCapabilityImageResolutionAndFrameRateBD} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraSupportedCapabilityImageResolutionAndFrameRateBD malloc(MemoryStack stack) {
        return new XrCameraSupportedCapabilityImageResolutionAndFrameRateBD(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrCameraSupportedCapabilityImageResolutionAndFrameRateBD} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraSupportedCapabilityImageResolutionAndFrameRateBD calloc(MemoryStack stack) {
        return new XrCameraSupportedCapabilityImageResolutionAndFrameRateBD(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrCameraSupportedCapabilityImageResolutionAndFrameRateBD.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraSupportedCapabilityImageResolutionAndFrameRateBD.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraSupportedCapabilityImageResolutionAndFrameRateBD.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraSupportedCapabilityImageResolutionAndFrameRateBD.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type() type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrCameraSupportedCapabilityImageResolutionAndFrameRateBD.TYPE); }
    /** Unsafe version of {@link #next() next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrCameraSupportedCapabilityImageResolutionAndFrameRateBD.NEXT); }
    /** Unsafe version of {@link #resolutionAndFrameRateCapacityInput() resolutionAndFrameRateCapacityInput}. */
    public static int nresolutionAndFrameRateCapacityInput(long struct) { return memGetInt(struct + XrCameraSupportedCapabilityImageResolutionAndFrameRateBD.RESOLUTIONANDFRAMERATECAPACITYINPUT); }
    /** Unsafe version of {@link #resolutionAndFrameRateCountOutput() resolutionAndFrameRateCountOutput}. */
    public static int nresolutionAndFrameRateCountOutput(long struct) { return memGetInt(struct + XrCameraSupportedCapabilityImageResolutionAndFrameRateBD.RESOLUTIONANDFRAMERATECOUNTOUTPUT); }
    /** Unsafe version of {@link #resolutionAndFrameRates() resolutionAndFrameRates}. */
    public static XrCameraImageResolutionAndFrameRateBD.@Nullable Buffer nresolutionAndFrameRates(long struct) { return XrCameraImageResolutionAndFrameRateBD.createSafe(memGetAddress(struct + XrCameraSupportedCapabilityImageResolutionAndFrameRateBD.RESOLUTIONANDFRAMERATES), nresolutionAndFrameRateCapacityInput(struct)); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrCameraSupportedCapabilityImageResolutionAndFrameRateBD.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrCameraSupportedCapabilityImageResolutionAndFrameRateBD.NEXT, value); }

    // -----------------------------------

    /** An array of {@link XrCameraSupportedCapabilityImageResolutionAndFrameRateBD} structs. */
    public static class Buffer extends StructBuffer<XrCameraSupportedCapabilityImageResolutionAndFrameRateBD, Buffer> implements NativeResource {

        private static final XrCameraSupportedCapabilityImageResolutionAndFrameRateBD ELEMENT_FACTORY = XrCameraSupportedCapabilityImageResolutionAndFrameRateBD.create(-1L);

        /**
         * Creates a new {@code XrCameraSupportedCapabilityImageResolutionAndFrameRateBD.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrCameraSupportedCapabilityImageResolutionAndFrameRateBD#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrCameraSupportedCapabilityImageResolutionAndFrameRateBD getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        public @NativeType("XrStructureType") int type() { return XrCameraSupportedCapabilityImageResolutionAndFrameRateBD.ntype(address()); }
        /** @return the value of the {@code next} field. */
        public @NativeType("void *") long next() { return XrCameraSupportedCapabilityImageResolutionAndFrameRateBD.nnext(address()); }
        /** @return the value of the {@code resolutionAndFrameRateCapacityInput} field. */
        public @NativeType("uint32_t") int resolutionAndFrameRateCapacityInput() { return XrCameraSupportedCapabilityImageResolutionAndFrameRateBD.nresolutionAndFrameRateCapacityInput(address()); }
        /** @return the value of the {@code resolutionAndFrameRateCountOutput} field. */
        public @NativeType("uint32_t") int resolutionAndFrameRateCountOutput() { return XrCameraSupportedCapabilityImageResolutionAndFrameRateBD.nresolutionAndFrameRateCountOutput(address()); }
        /** @return a {@link XrCameraImageResolutionAndFrameRateBD.Buffer} view of the struct array pointed to by the {@code resolutionAndFrameRates} field. */
        public @NativeType("XrCameraImageResolutionAndFrameRateBD *") XrCameraImageResolutionAndFrameRateBD.@Nullable Buffer resolutionAndFrameRates() { return XrCameraSupportedCapabilityImageResolutionAndFrameRateBD.nresolutionAndFrameRates(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrCameraSupportedCapabilityImageResolutionAndFrameRateBD.Buffer type(@NativeType("XrStructureType") int value) { XrCameraSupportedCapabilityImageResolutionAndFrameRateBD.ntype(address(), value); return this; }
        /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_SUPPORTED_CAPABILITY_IMAGE_RESOLUTION_AND_FRAME_RATE_BD TYPE_CAMERA_SUPPORTED_CAPABILITY_IMAGE_RESOLUTION_AND_FRAME_RATE_BD} value to the {@code type} field. */
        public XrCameraSupportedCapabilityImageResolutionAndFrameRateBD.Buffer type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_SUPPORTED_CAPABILITY_IMAGE_RESOLUTION_AND_FRAME_RATE_BD); }
        /** Sets the specified value to the {@code next} field. */
        public XrCameraSupportedCapabilityImageResolutionAndFrameRateBD.Buffer next(@NativeType("void *") long value) { XrCameraSupportedCapabilityImageResolutionAndFrameRateBD.nnext(address(), value); return this; }

    }

}