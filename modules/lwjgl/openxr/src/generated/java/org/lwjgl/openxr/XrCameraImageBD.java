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
 * struct XrCameraImageBD {
 *     XrStructureType type;
 *     void const * next;
 *     XrBool32 available;
 *     XrTime captureTime;
 *     XrCameraImageIdBD imageId;
 * }}</pre>
 */
public class XrCameraImageBD extends Struct<XrCameraImageBD> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        AVAILABLE,
        CAPTURETIME,
        IMAGEID;

    static {
        Layout layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(4),
            __member(8),
            __member(8)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        NEXT = layout.offsetof(1);
        AVAILABLE = layout.offsetof(2);
        CAPTURETIME = layout.offsetof(3);
        IMAGEID = layout.offsetof(4);
    }

    protected XrCameraImageBD(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrCameraImageBD create(long address, @Nullable ByteBuffer container) {
        return new XrCameraImageBD(address, container);
    }

    /**
     * Creates a {@code XrCameraImageBD} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrCameraImageBD(ByteBuffer container) {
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
    /** @return the value of the {@code available} field. */
    @NativeType("XrBool32")
    public boolean available() { return navailable(address()) != 0; }
    /** @return the value of the {@code captureTime} field. */
    @NativeType("XrTime")
    public long captureTime() { return ncaptureTime(address()); }
    /** @return the value of the {@code imageId} field. */
    @NativeType("XrCameraImageIdBD")
    public long imageId() { return nimageId(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrCameraImageBD type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_IMAGE_BD TYPE_CAMERA_IMAGE_BD} value to the {@code type} field. */
    public XrCameraImageBD type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_IMAGE_BD); }
    /** Sets the specified value to the {@code next} field. */
    public XrCameraImageBD next(@NativeType("void const *") long value) { nnext(address(), value); return this; }
    /** Sets the specified value to the {@code available} field. */
    public XrCameraImageBD available(@NativeType("XrBool32") boolean value) { navailable(address(), value ? 1 : 0); return this; }
    /** Sets the specified value to the {@code captureTime} field. */
    public XrCameraImageBD captureTime(@NativeType("XrTime") long value) { ncaptureTime(address(), value); return this; }
    /** Sets the specified value to the {@code imageId} field. */
    public XrCameraImageBD imageId(@NativeType("XrCameraImageIdBD") long value) { nimageId(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrCameraImageBD set(
        int type,
        long next,
        boolean available,
        long captureTime,
        long imageId
    ) {
        type(type);
        next(next);
        available(available);
        captureTime(captureTime);
        imageId(imageId);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrCameraImageBD set(XrCameraImageBD src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrCameraImageBD} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrCameraImageBD malloc() {
        return new XrCameraImageBD(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrCameraImageBD} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrCameraImageBD calloc() {
        return new XrCameraImageBD(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrCameraImageBD} instance allocated with {@link BufferUtils}. */
    public static XrCameraImageBD create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrCameraImageBD(memAddress(container), container);
    }

    /** Returns a new {@code XrCameraImageBD} instance for the specified memory address. */
    public static XrCameraImageBD create(long address) {
        return new XrCameraImageBD(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrCameraImageBD createSafe(long address) {
        return address == NULL ? null : new XrCameraImageBD(address, null);
    }

    /**
     * Returns a new {@link XrCameraImageBD.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraImageBD.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrCameraImageBD.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraImageBD.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraImageBD.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraImageBD.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrCameraImageBD.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrCameraImageBD.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrCameraImageBD.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrCameraImageBD} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraImageBD malloc(MemoryStack stack) {
        return new XrCameraImageBD(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrCameraImageBD} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraImageBD calloc(MemoryStack stack) {
        return new XrCameraImageBD(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrCameraImageBD.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraImageBD.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraImageBD.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraImageBD.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrCameraImageBD.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrCameraImageBD.NEXT); }
    /** Unsafe version of {@link #available}. */
    public static int navailable(long struct) { return memGetInt(struct + XrCameraImageBD.AVAILABLE); }
    /** Unsafe version of {@link #captureTime}. */
    public static long ncaptureTime(long struct) { return memGetLong(struct + XrCameraImageBD.CAPTURETIME); }
    /** Unsafe version of {@link #imageId}. */
    public static long nimageId(long struct) { return memGetLong(struct + XrCameraImageBD.IMAGEID); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrCameraImageBD.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrCameraImageBD.NEXT, value); }
    /** Unsafe version of {@link #available(boolean) available}. */
    public static void navailable(long struct, int value) { memPutInt(struct + XrCameraImageBD.AVAILABLE, value); }
    /** Unsafe version of {@link #captureTime(long) captureTime}. */
    public static void ncaptureTime(long struct, long value) { memPutLong(struct + XrCameraImageBD.CAPTURETIME, value); }
    /** Unsafe version of {@link #imageId(long) imageId}. */
    public static void nimageId(long struct, long value) { memPutLong(struct + XrCameraImageBD.IMAGEID, value); }

    // -----------------------------------

    /** An array of {@link XrCameraImageBD} structs. */
    public static class Buffer extends StructBuffer<XrCameraImageBD, Buffer> implements NativeResource {

        private static final XrCameraImageBD ELEMENT_FACTORY = XrCameraImageBD.create(-1L);

        /**
         * Creates a new {@code XrCameraImageBD.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrCameraImageBD#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrCameraImageBD getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrCameraImageBD.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void const *")
        public long next() { return XrCameraImageBD.nnext(address()); }
        /** @return the value of the {@code available} field. */
        @NativeType("XrBool32")
        public boolean available() { return XrCameraImageBD.navailable(address()) != 0; }
        /** @return the value of the {@code captureTime} field. */
        @NativeType("XrTime")
        public long captureTime() { return XrCameraImageBD.ncaptureTime(address()); }
        /** @return the value of the {@code imageId} field. */
        @NativeType("XrCameraImageIdBD")
        public long imageId() { return XrCameraImageBD.nimageId(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrCameraImageBD.Buffer type(@NativeType("XrStructureType") int value) { XrCameraImageBD.ntype(address(), value); return this; }
        /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_IMAGE_BD TYPE_CAMERA_IMAGE_BD} value to the {@code type} field. */
        public XrCameraImageBD.Buffer type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_IMAGE_BD); }
        /** Sets the specified value to the {@code next} field. */
        public XrCameraImageBD.Buffer next(@NativeType("void const *") long value) { XrCameraImageBD.nnext(address(), value); return this; }
        /** Sets the specified value to the {@code available} field. */
        public XrCameraImageBD.Buffer available(@NativeType("XrBool32") boolean value) { XrCameraImageBD.navailable(address(), value ? 1 : 0); return this; }
        /** Sets the specified value to the {@code captureTime} field. */
        public XrCameraImageBD.Buffer captureTime(@NativeType("XrTime") long value) { XrCameraImageBD.ncaptureTime(address(), value); return this; }
        /** Sets the specified value to the {@code imageId} field. */
        public XrCameraImageBD.Buffer imageId(@NativeType("XrCameraImageIdBD") long value) { XrCameraImageBD.nimageId(address(), value); return this; }

    }

}