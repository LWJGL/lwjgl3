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
 * struct XrCreateCameraCaptureSessionCompletionBD {
 *     XrStructureType type;
 *     void * next;
 *     XrResult futureResult;
 *     XrCameraCaptureSessionBD captureSession;
 * }}</pre>
 */
public class XrCreateCameraCaptureSessionCompletionBD extends Struct<XrCreateCameraCaptureSessionCompletionBD> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        FUTURERESULT,
        CAPTURESESSION;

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
        CAPTURESESSION = layout.offsetof(3);
    }

    protected XrCreateCameraCaptureSessionCompletionBD(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrCreateCameraCaptureSessionCompletionBD create(long address, @Nullable ByteBuffer container) {
        return new XrCreateCameraCaptureSessionCompletionBD(address, container);
    }

    /**
     * Creates a {@code XrCreateCameraCaptureSessionCompletionBD} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrCreateCameraCaptureSessionCompletionBD(ByteBuffer container) {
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
    /** @return the value of the {@code captureSession} field. */
    @NativeType("XrCameraCaptureSessionBD")
    public long captureSession() { return ncaptureSession(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrCreateCameraCaptureSessionCompletionBD type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link BDCameraImage#XR_TYPE_CREATE_CAMERA_CAPTURE_SESSION_COMPLETION_BD TYPE_CREATE_CAMERA_CAPTURE_SESSION_COMPLETION_BD} value to the {@code type} field. */
    public XrCreateCameraCaptureSessionCompletionBD type$Default() { return type(BDCameraImage.XR_TYPE_CREATE_CAMERA_CAPTURE_SESSION_COMPLETION_BD); }
    /** Sets the specified value to the {@code next} field. */
    public XrCreateCameraCaptureSessionCompletionBD next(@NativeType("void *") long value) { nnext(address(), value); return this; }
    /** Sets the specified value to the {@code futureResult} field. */
    public XrCreateCameraCaptureSessionCompletionBD futureResult(@NativeType("XrResult") int value) { nfutureResult(address(), value); return this; }
    /** Sets the specified value to the {@code captureSession} field. */
    public XrCreateCameraCaptureSessionCompletionBD captureSession(XrCameraCaptureSessionBD value) { ncaptureSession(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrCreateCameraCaptureSessionCompletionBD set(
        int type,
        long next,
        int futureResult,
        XrCameraCaptureSessionBD captureSession
    ) {
        type(type);
        next(next);
        futureResult(futureResult);
        captureSession(captureSession);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrCreateCameraCaptureSessionCompletionBD set(XrCreateCameraCaptureSessionCompletionBD src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrCreateCameraCaptureSessionCompletionBD} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrCreateCameraCaptureSessionCompletionBD malloc() {
        return new XrCreateCameraCaptureSessionCompletionBD(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrCreateCameraCaptureSessionCompletionBD} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrCreateCameraCaptureSessionCompletionBD calloc() {
        return new XrCreateCameraCaptureSessionCompletionBD(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrCreateCameraCaptureSessionCompletionBD} instance allocated with {@link BufferUtils}. */
    public static XrCreateCameraCaptureSessionCompletionBD create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrCreateCameraCaptureSessionCompletionBD(memAddress(container), container);
    }

    /** Returns a new {@code XrCreateCameraCaptureSessionCompletionBD} instance for the specified memory address. */
    public static XrCreateCameraCaptureSessionCompletionBD create(long address) {
        return new XrCreateCameraCaptureSessionCompletionBD(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrCreateCameraCaptureSessionCompletionBD createSafe(long address) {
        return address == NULL ? null : new XrCreateCameraCaptureSessionCompletionBD(address, null);
    }

    /** Downcasts the specified {@code XrFutureCompletionBaseHeaderEXT} instance to {@code XrCreateCameraCaptureSessionCompletionBD}. */
    public static XrCreateCameraCaptureSessionCompletionBD create(XrFutureCompletionBaseHeaderEXT value) {
        return new XrCreateCameraCaptureSessionCompletionBD(value.address(), __getContainer(value));
    }

    /**
     * Returns a new {@link XrCreateCameraCaptureSessionCompletionBD.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCreateCameraCaptureSessionCompletionBD.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrCreateCameraCaptureSessionCompletionBD.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCreateCameraCaptureSessionCompletionBD.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCreateCameraCaptureSessionCompletionBD.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrCreateCameraCaptureSessionCompletionBD.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrCreateCameraCaptureSessionCompletionBD.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrCreateCameraCaptureSessionCompletionBD.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrCreateCameraCaptureSessionCompletionBD.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /** Downcasts the specified {@code XrFutureCompletionBaseHeaderEXT.Buffer} instance to {@code XrCreateCameraCaptureSessionCompletionBD.Buffer}. */
    public static XrCreateCameraCaptureSessionCompletionBD.Buffer create(XrFutureCompletionBaseHeaderEXT.Buffer value) {
        return new XrCreateCameraCaptureSessionCompletionBD.Buffer(value.address(), __getContainer(value), -1, 0, value.remaining(), value.remaining());
    }

    /**
     * Returns a new {@code XrCreateCameraCaptureSessionCompletionBD} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCreateCameraCaptureSessionCompletionBD malloc(MemoryStack stack) {
        return new XrCreateCameraCaptureSessionCompletionBD(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrCreateCameraCaptureSessionCompletionBD} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCreateCameraCaptureSessionCompletionBD calloc(MemoryStack stack) {
        return new XrCreateCameraCaptureSessionCompletionBD(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrCreateCameraCaptureSessionCompletionBD.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCreateCameraCaptureSessionCompletionBD.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCreateCameraCaptureSessionCompletionBD.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCreateCameraCaptureSessionCompletionBD.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrCreateCameraCaptureSessionCompletionBD.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrCreateCameraCaptureSessionCompletionBD.NEXT); }
    /** Unsafe version of {@link #futureResult}. */
    public static int nfutureResult(long struct) { return memGetInt(struct + XrCreateCameraCaptureSessionCompletionBD.FUTURERESULT); }
    /** Unsafe version of {@link #captureSession}. */
    public static long ncaptureSession(long struct) { return memGetAddress(struct + XrCreateCameraCaptureSessionCompletionBD.CAPTURESESSION); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrCreateCameraCaptureSessionCompletionBD.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrCreateCameraCaptureSessionCompletionBD.NEXT, value); }
    /** Unsafe version of {@link #futureResult(int) futureResult}. */
    public static void nfutureResult(long struct, int value) { memPutInt(struct + XrCreateCameraCaptureSessionCompletionBD.FUTURERESULT, value); }
    /** Unsafe version of {@link #captureSession(XrCameraCaptureSessionBD) captureSession}. */
    public static void ncaptureSession(long struct, XrCameraCaptureSessionBD value) { memPutAddress(struct + XrCreateCameraCaptureSessionCompletionBD.CAPTURESESSION, value.address()); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + XrCreateCameraCaptureSessionCompletionBD.CAPTURESESSION));
    }

    // -----------------------------------

    /** An array of {@link XrCreateCameraCaptureSessionCompletionBD} structs. */
    public static class Buffer extends StructBuffer<XrCreateCameraCaptureSessionCompletionBD, Buffer> implements NativeResource {

        private static final XrCreateCameraCaptureSessionCompletionBD ELEMENT_FACTORY = XrCreateCameraCaptureSessionCompletionBD.create(-1L);

        /**
         * Creates a new {@code XrCreateCameraCaptureSessionCompletionBD.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrCreateCameraCaptureSessionCompletionBD#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrCreateCameraCaptureSessionCompletionBD getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrCreateCameraCaptureSessionCompletionBD.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void *")
        public long next() { return XrCreateCameraCaptureSessionCompletionBD.nnext(address()); }
        /** @return the value of the {@code futureResult} field. */
        @NativeType("XrResult")
        public int futureResult() { return XrCreateCameraCaptureSessionCompletionBD.nfutureResult(address()); }
        /** @return the value of the {@code captureSession} field. */
        @NativeType("XrCameraCaptureSessionBD")
        public long captureSession() { return XrCreateCameraCaptureSessionCompletionBD.ncaptureSession(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrCreateCameraCaptureSessionCompletionBD.Buffer type(@NativeType("XrStructureType") int value) { XrCreateCameraCaptureSessionCompletionBD.ntype(address(), value); return this; }
        /** Sets the {@link BDCameraImage#XR_TYPE_CREATE_CAMERA_CAPTURE_SESSION_COMPLETION_BD TYPE_CREATE_CAMERA_CAPTURE_SESSION_COMPLETION_BD} value to the {@code type} field. */
        public XrCreateCameraCaptureSessionCompletionBD.Buffer type$Default() { return type(BDCameraImage.XR_TYPE_CREATE_CAMERA_CAPTURE_SESSION_COMPLETION_BD); }
        /** Sets the specified value to the {@code next} field. */
        public XrCreateCameraCaptureSessionCompletionBD.Buffer next(@NativeType("void *") long value) { XrCreateCameraCaptureSessionCompletionBD.nnext(address(), value); return this; }
        /** Sets the specified value to the {@code futureResult} field. */
        public XrCreateCameraCaptureSessionCompletionBD.Buffer futureResult(@NativeType("XrResult") int value) { XrCreateCameraCaptureSessionCompletionBD.nfutureResult(address(), value); return this; }
        /** Sets the specified value to the {@code captureSession} field. */
        public XrCreateCameraCaptureSessionCompletionBD.Buffer captureSession(XrCameraCaptureSessionBD value) { XrCreateCameraCaptureSessionCompletionBD.ncaptureSession(address(), value); return this; }

    }

}