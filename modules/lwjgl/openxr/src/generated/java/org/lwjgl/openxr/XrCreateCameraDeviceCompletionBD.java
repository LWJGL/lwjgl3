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
 * struct XrCreateCameraDeviceCompletionBD {
 *     XrStructureType type;
 *     void * next;
 *     XrResult futureResult;
 *     XrCameraDeviceBD device;
 * }}</pre>
 */
public class XrCreateCameraDeviceCompletionBD extends Struct<XrCreateCameraDeviceCompletionBD> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        FUTURERESULT,
        DEVICE;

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
        FUTURERESULT = layout.offsetof(2);
        DEVICE = layout.offsetof(3);
    }

    protected XrCreateCameraDeviceCompletionBD(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrCreateCameraDeviceCompletionBD create(long address, @Nullable ByteBuffer container) {
        return new XrCreateCameraDeviceCompletionBD(address, container);
    }

    /**
     * Creates a {@code XrCreateCameraDeviceCompletionBD} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrCreateCameraDeviceCompletionBD(ByteBuffer container) {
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
    /** @return the value of the {@code futureResult} field. */
    @NativeType("XrResult")
    public int futureResult() { return nfutureResult(address()); }
    /** @return the value of the {@code device} field. */
    @NativeType("XrCameraDeviceBD")
    public long device() { return ndevice(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrCreateCameraDeviceCompletionBD type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link BDCameraImage#XR_TYPE_CREATE_CAMERA_DEVICE_COMPLETION_BD TYPE_CREATE_CAMERA_DEVICE_COMPLETION_BD} value to the {@code type} field. */
    public XrCreateCameraDeviceCompletionBD type$Default() { return type(BDCameraImage.XR_TYPE_CREATE_CAMERA_DEVICE_COMPLETION_BD); }
    /** Sets the specified value to the {@code next} field. */
    public XrCreateCameraDeviceCompletionBD next(@NativeType("void *") long value) { nnext(address(), value); return this; }
    /** Sets the specified value to the {@code futureResult} field. */
    public XrCreateCameraDeviceCompletionBD futureResult(@NativeType("XrResult") int value) { nfutureResult(address(), value); return this; }
    /** Sets the specified value to the {@code device} field. */
    public XrCreateCameraDeviceCompletionBD device(XrCameraDeviceBD value) { ndevice(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrCreateCameraDeviceCompletionBD set(
        int type,
        long next,
        int futureResult,
        XrCameraDeviceBD device
    ) {
        type(type);
        next(next);
        futureResult(futureResult);
        device(device);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrCreateCameraDeviceCompletionBD set(XrCreateCameraDeviceCompletionBD src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrCreateCameraDeviceCompletionBD} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrCreateCameraDeviceCompletionBD malloc() {
        return new XrCreateCameraDeviceCompletionBD(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrCreateCameraDeviceCompletionBD} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrCreateCameraDeviceCompletionBD calloc() {
        return new XrCreateCameraDeviceCompletionBD(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrCreateCameraDeviceCompletionBD} instance allocated with {@link BufferUtils}. */
    public static XrCreateCameraDeviceCompletionBD create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrCreateCameraDeviceCompletionBD(memAddress(container), container);
    }

    /** Returns a new {@code XrCreateCameraDeviceCompletionBD} instance for the specified memory address. */
    public static XrCreateCameraDeviceCompletionBD create(long address) {
        return new XrCreateCameraDeviceCompletionBD(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrCreateCameraDeviceCompletionBD createSafe(long address) {
        return address == NULL ? null : new XrCreateCameraDeviceCompletionBD(address, null);
    }

    /** Downcasts the specified {@code XrFutureCompletionBaseHeaderEXT} instance to {@code XrCreateCameraDeviceCompletionBD}. */
    public static XrCreateCameraDeviceCompletionBD create(XrFutureCompletionBaseHeaderEXT value) {
        return new XrCreateCameraDeviceCompletionBD(value.address(), __getContainer(value));
    }

    /**
     * Returns a new {@link XrCreateCameraDeviceCompletionBD.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCreateCameraDeviceCompletionBD.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrCreateCameraDeviceCompletionBD.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCreateCameraDeviceCompletionBD.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCreateCameraDeviceCompletionBD.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrCreateCameraDeviceCompletionBD.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrCreateCameraDeviceCompletionBD.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrCreateCameraDeviceCompletionBD.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrCreateCameraDeviceCompletionBD.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /** Downcasts the specified {@code XrFutureCompletionBaseHeaderEXT.Buffer} instance to {@code XrCreateCameraDeviceCompletionBD.Buffer}. */
    public static XrCreateCameraDeviceCompletionBD.Buffer create(XrFutureCompletionBaseHeaderEXT.Buffer value) {
        return new XrCreateCameraDeviceCompletionBD.Buffer(value.address(), __getContainer(value), -1, 0, value.remaining(), value.remaining());
    }

    /**
     * Returns a new {@code XrCreateCameraDeviceCompletionBD} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCreateCameraDeviceCompletionBD malloc(MemoryStack stack) {
        return new XrCreateCameraDeviceCompletionBD(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrCreateCameraDeviceCompletionBD} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCreateCameraDeviceCompletionBD calloc(MemoryStack stack) {
        return new XrCreateCameraDeviceCompletionBD(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrCreateCameraDeviceCompletionBD.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCreateCameraDeviceCompletionBD.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCreateCameraDeviceCompletionBD.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCreateCameraDeviceCompletionBD.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrCreateCameraDeviceCompletionBD.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrCreateCameraDeviceCompletionBD.NEXT); }
    /** Unsafe version of {@link #futureResult}. */
    public static int nfutureResult(long struct) { return memGetInt(struct + XrCreateCameraDeviceCompletionBD.FUTURERESULT); }
    /** Unsafe version of {@link #device}. */
    public static long ndevice(long struct) { return memGetAddress(struct + XrCreateCameraDeviceCompletionBD.DEVICE); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrCreateCameraDeviceCompletionBD.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrCreateCameraDeviceCompletionBD.NEXT, value); }
    /** Unsafe version of {@link #futureResult(int) futureResult}. */
    public static void nfutureResult(long struct, int value) { memPutInt(struct + XrCreateCameraDeviceCompletionBD.FUTURERESULT, value); }
    /** Unsafe version of {@link #device(XrCameraDeviceBD) device}. */
    public static void ndevice(long struct, XrCameraDeviceBD value) { memPutAddress(struct + XrCreateCameraDeviceCompletionBD.DEVICE, value.address()); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + XrCreateCameraDeviceCompletionBD.DEVICE));
    }

    // -----------------------------------

    /** An array of {@link XrCreateCameraDeviceCompletionBD} structs. */
    public static class Buffer extends StructBuffer<XrCreateCameraDeviceCompletionBD, Buffer> implements NativeResource {

        private static final XrCreateCameraDeviceCompletionBD ELEMENT_FACTORY = XrCreateCameraDeviceCompletionBD.create(-1L);

        /**
         * Creates a new {@code XrCreateCameraDeviceCompletionBD.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrCreateCameraDeviceCompletionBD#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrCreateCameraDeviceCompletionBD getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrCreateCameraDeviceCompletionBD.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void *")
        public long next() { return XrCreateCameraDeviceCompletionBD.nnext(address()); }
        /** @return the value of the {@code futureResult} field. */
        @NativeType("XrResult")
        public int futureResult() { return XrCreateCameraDeviceCompletionBD.nfutureResult(address()); }
        /** @return the value of the {@code device} field. */
        @NativeType("XrCameraDeviceBD")
        public long device() { return XrCreateCameraDeviceCompletionBD.ndevice(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrCreateCameraDeviceCompletionBD.Buffer type(@NativeType("XrStructureType") int value) { XrCreateCameraDeviceCompletionBD.ntype(address(), value); return this; }
        /** Sets the {@link BDCameraImage#XR_TYPE_CREATE_CAMERA_DEVICE_COMPLETION_BD TYPE_CREATE_CAMERA_DEVICE_COMPLETION_BD} value to the {@code type} field. */
        public XrCreateCameraDeviceCompletionBD.Buffer type$Default() { return type(BDCameraImage.XR_TYPE_CREATE_CAMERA_DEVICE_COMPLETION_BD); }
        /** Sets the specified value to the {@code next} field. */
        public XrCreateCameraDeviceCompletionBD.Buffer next(@NativeType("void *") long value) { XrCreateCameraDeviceCompletionBD.nnext(address(), value); return this; }
        /** Sets the specified value to the {@code futureResult} field. */
        public XrCreateCameraDeviceCompletionBD.Buffer futureResult(@NativeType("XrResult") int value) { XrCreateCameraDeviceCompletionBD.nfutureResult(address(), value); return this; }
        /** Sets the specified value to the {@code device} field. */
        public XrCreateCameraDeviceCompletionBD.Buffer device(XrCameraDeviceBD value) { XrCreateCameraDeviceCompletionBD.ndevice(address(), value); return this; }

    }

}