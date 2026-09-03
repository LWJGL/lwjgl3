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
 * struct XrCameraDeviceCreateInfoBD {
 *     XrStructureType type;
 *     void const * next;
 *     XrCameraIdBD cameraId;
 * }}</pre>
 */
public class XrCameraDeviceCreateInfoBD extends Struct<XrCameraDeviceCreateInfoBD> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        CAMERAID;

    static {
        Layout layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(8)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        NEXT = layout.offsetof(1);
        CAMERAID = layout.offsetof(2);
    }

    protected XrCameraDeviceCreateInfoBD(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrCameraDeviceCreateInfoBD create(long address, @Nullable ByteBuffer container) {
        return new XrCameraDeviceCreateInfoBD(address, container);
    }

    /**
     * Creates a {@code XrCameraDeviceCreateInfoBD} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrCameraDeviceCreateInfoBD(ByteBuffer container) {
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
    /** @return the value of the {@code cameraId} field. */
    @NativeType("XrCameraIdBD")
    public long cameraId() { return ncameraId(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrCameraDeviceCreateInfoBD type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_DEVICE_CREATE_INFO_BD TYPE_CAMERA_DEVICE_CREATE_INFO_BD} value to the {@code type} field. */
    public XrCameraDeviceCreateInfoBD type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_DEVICE_CREATE_INFO_BD); }
    /** Sets the specified value to the {@code next} field. */
    public XrCameraDeviceCreateInfoBD next(@NativeType("void const *") long value) { nnext(address(), value); return this; }
    /** Sets the specified value to the {@code cameraId} field. */
    public XrCameraDeviceCreateInfoBD cameraId(@NativeType("XrCameraIdBD") long value) { ncameraId(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrCameraDeviceCreateInfoBD set(
        int type,
        long next,
        long cameraId
    ) {
        type(type);
        next(next);
        cameraId(cameraId);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrCameraDeviceCreateInfoBD set(XrCameraDeviceCreateInfoBD src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrCameraDeviceCreateInfoBD} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrCameraDeviceCreateInfoBD malloc() {
        return new XrCameraDeviceCreateInfoBD(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrCameraDeviceCreateInfoBD} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrCameraDeviceCreateInfoBD calloc() {
        return new XrCameraDeviceCreateInfoBD(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrCameraDeviceCreateInfoBD} instance allocated with {@link BufferUtils}. */
    public static XrCameraDeviceCreateInfoBD create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrCameraDeviceCreateInfoBD(memAddress(container), container);
    }

    /** Returns a new {@code XrCameraDeviceCreateInfoBD} instance for the specified memory address. */
    public static XrCameraDeviceCreateInfoBD create(long address) {
        return new XrCameraDeviceCreateInfoBD(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrCameraDeviceCreateInfoBD createSafe(long address) {
        return address == NULL ? null : new XrCameraDeviceCreateInfoBD(address, null);
    }

    /**
     * Returns a new {@link XrCameraDeviceCreateInfoBD.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraDeviceCreateInfoBD.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrCameraDeviceCreateInfoBD.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraDeviceCreateInfoBD.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraDeviceCreateInfoBD.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraDeviceCreateInfoBD.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrCameraDeviceCreateInfoBD.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrCameraDeviceCreateInfoBD.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrCameraDeviceCreateInfoBD.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrCameraDeviceCreateInfoBD} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraDeviceCreateInfoBD malloc(MemoryStack stack) {
        return new XrCameraDeviceCreateInfoBD(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrCameraDeviceCreateInfoBD} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraDeviceCreateInfoBD calloc(MemoryStack stack) {
        return new XrCameraDeviceCreateInfoBD(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrCameraDeviceCreateInfoBD.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraDeviceCreateInfoBD.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraDeviceCreateInfoBD.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraDeviceCreateInfoBD.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrCameraDeviceCreateInfoBD.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrCameraDeviceCreateInfoBD.NEXT); }
    /** Unsafe version of {@link #cameraId}. */
    public static long ncameraId(long struct) { return memGetLong(struct + XrCameraDeviceCreateInfoBD.CAMERAID); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrCameraDeviceCreateInfoBD.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrCameraDeviceCreateInfoBD.NEXT, value); }
    /** Unsafe version of {@link #cameraId(long) cameraId}. */
    public static void ncameraId(long struct, long value) { memPutLong(struct + XrCameraDeviceCreateInfoBD.CAMERAID, value); }

    // -----------------------------------

    /** An array of {@link XrCameraDeviceCreateInfoBD} structs. */
    public static class Buffer extends StructBuffer<XrCameraDeviceCreateInfoBD, Buffer> implements NativeResource {

        private static final XrCameraDeviceCreateInfoBD ELEMENT_FACTORY = XrCameraDeviceCreateInfoBD.create(-1L);

        /**
         * Creates a new {@code XrCameraDeviceCreateInfoBD.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrCameraDeviceCreateInfoBD#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrCameraDeviceCreateInfoBD getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrCameraDeviceCreateInfoBD.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void const *")
        public long next() { return XrCameraDeviceCreateInfoBD.nnext(address()); }
        /** @return the value of the {@code cameraId} field. */
        @NativeType("XrCameraIdBD")
        public long cameraId() { return XrCameraDeviceCreateInfoBD.ncameraId(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrCameraDeviceCreateInfoBD.Buffer type(@NativeType("XrStructureType") int value) { XrCameraDeviceCreateInfoBD.ntype(address(), value); return this; }
        /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_DEVICE_CREATE_INFO_BD TYPE_CAMERA_DEVICE_CREATE_INFO_BD} value to the {@code type} field. */
        public XrCameraDeviceCreateInfoBD.Buffer type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_DEVICE_CREATE_INFO_BD); }
        /** Sets the specified value to the {@code next} field. */
        public XrCameraDeviceCreateInfoBD.Buffer next(@NativeType("void const *") long value) { XrCameraDeviceCreateInfoBD.nnext(address(), value); return this; }
        /** Sets the specified value to the {@code cameraId} field. */
        public XrCameraDeviceCreateInfoBD.Buffer cameraId(@NativeType("XrCameraIdBD") long value) { XrCameraDeviceCreateInfoBD.ncameraId(address(), value); return this; }

    }

}