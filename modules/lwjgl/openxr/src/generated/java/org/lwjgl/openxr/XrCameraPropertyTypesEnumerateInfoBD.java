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
 * struct XrCameraPropertyTypesEnumerateInfoBD {
 *     XrStructureType type;
 *     void const * next;
 *     XrCameraIdBD cameraId;
 * }}</pre>
 */
public class XrCameraPropertyTypesEnumerateInfoBD extends Struct<XrCameraPropertyTypesEnumerateInfoBD> implements NativeResource {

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

    protected XrCameraPropertyTypesEnumerateInfoBD(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrCameraPropertyTypesEnumerateInfoBD create(long address, @Nullable ByteBuffer container) {
        return new XrCameraPropertyTypesEnumerateInfoBD(address, container);
    }

    /**
     * Creates a {@code XrCameraPropertyTypesEnumerateInfoBD} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrCameraPropertyTypesEnumerateInfoBD(ByteBuffer container) {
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
    public XrCameraPropertyTypesEnumerateInfoBD type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_PROPERTY_TYPES_ENUMERATE_INFO_BD TYPE_CAMERA_PROPERTY_TYPES_ENUMERATE_INFO_BD} value to the {@code type} field. */
    public XrCameraPropertyTypesEnumerateInfoBD type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_PROPERTY_TYPES_ENUMERATE_INFO_BD); }
    /** Sets the specified value to the {@code next} field. */
    public XrCameraPropertyTypesEnumerateInfoBD next(@NativeType("void const *") long value) { nnext(address(), value); return this; }
    /** Sets the specified value to the {@code cameraId} field. */
    public XrCameraPropertyTypesEnumerateInfoBD cameraId(@NativeType("XrCameraIdBD") long value) { ncameraId(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrCameraPropertyTypesEnumerateInfoBD set(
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
    public XrCameraPropertyTypesEnumerateInfoBD set(XrCameraPropertyTypesEnumerateInfoBD src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrCameraPropertyTypesEnumerateInfoBD} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrCameraPropertyTypesEnumerateInfoBD malloc() {
        return new XrCameraPropertyTypesEnumerateInfoBD(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrCameraPropertyTypesEnumerateInfoBD} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrCameraPropertyTypesEnumerateInfoBD calloc() {
        return new XrCameraPropertyTypesEnumerateInfoBD(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrCameraPropertyTypesEnumerateInfoBD} instance allocated with {@link BufferUtils}. */
    public static XrCameraPropertyTypesEnumerateInfoBD create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrCameraPropertyTypesEnumerateInfoBD(memAddress(container), container);
    }

    /** Returns a new {@code XrCameraPropertyTypesEnumerateInfoBD} instance for the specified memory address. */
    public static XrCameraPropertyTypesEnumerateInfoBD create(long address) {
        return new XrCameraPropertyTypesEnumerateInfoBD(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrCameraPropertyTypesEnumerateInfoBD createSafe(long address) {
        return address == NULL ? null : new XrCameraPropertyTypesEnumerateInfoBD(address, null);
    }

    /**
     * Returns a new {@link XrCameraPropertyTypesEnumerateInfoBD.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraPropertyTypesEnumerateInfoBD.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrCameraPropertyTypesEnumerateInfoBD.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraPropertyTypesEnumerateInfoBD.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraPropertyTypesEnumerateInfoBD.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraPropertyTypesEnumerateInfoBD.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrCameraPropertyTypesEnumerateInfoBD.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrCameraPropertyTypesEnumerateInfoBD.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrCameraPropertyTypesEnumerateInfoBD.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrCameraPropertyTypesEnumerateInfoBD} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraPropertyTypesEnumerateInfoBD malloc(MemoryStack stack) {
        return new XrCameraPropertyTypesEnumerateInfoBD(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrCameraPropertyTypesEnumerateInfoBD} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraPropertyTypesEnumerateInfoBD calloc(MemoryStack stack) {
        return new XrCameraPropertyTypesEnumerateInfoBD(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrCameraPropertyTypesEnumerateInfoBD.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraPropertyTypesEnumerateInfoBD.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraPropertyTypesEnumerateInfoBD.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraPropertyTypesEnumerateInfoBD.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrCameraPropertyTypesEnumerateInfoBD.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrCameraPropertyTypesEnumerateInfoBD.NEXT); }
    /** Unsafe version of {@link #cameraId}. */
    public static long ncameraId(long struct) { return memGetLong(struct + XrCameraPropertyTypesEnumerateInfoBD.CAMERAID); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrCameraPropertyTypesEnumerateInfoBD.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrCameraPropertyTypesEnumerateInfoBD.NEXT, value); }
    /** Unsafe version of {@link #cameraId(long) cameraId}. */
    public static void ncameraId(long struct, long value) { memPutLong(struct + XrCameraPropertyTypesEnumerateInfoBD.CAMERAID, value); }

    // -----------------------------------

    /** An array of {@link XrCameraPropertyTypesEnumerateInfoBD} structs. */
    public static class Buffer extends StructBuffer<XrCameraPropertyTypesEnumerateInfoBD, Buffer> implements NativeResource {

        private static final XrCameraPropertyTypesEnumerateInfoBD ELEMENT_FACTORY = XrCameraPropertyTypesEnumerateInfoBD.create(-1L);

        /**
         * Creates a new {@code XrCameraPropertyTypesEnumerateInfoBD.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrCameraPropertyTypesEnumerateInfoBD#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrCameraPropertyTypesEnumerateInfoBD getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrCameraPropertyTypesEnumerateInfoBD.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void const *")
        public long next() { return XrCameraPropertyTypesEnumerateInfoBD.nnext(address()); }
        /** @return the value of the {@code cameraId} field. */
        @NativeType("XrCameraIdBD")
        public long cameraId() { return XrCameraPropertyTypesEnumerateInfoBD.ncameraId(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrCameraPropertyTypesEnumerateInfoBD.Buffer type(@NativeType("XrStructureType") int value) { XrCameraPropertyTypesEnumerateInfoBD.ntype(address(), value); return this; }
        /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_PROPERTY_TYPES_ENUMERATE_INFO_BD TYPE_CAMERA_PROPERTY_TYPES_ENUMERATE_INFO_BD} value to the {@code type} field. */
        public XrCameraPropertyTypesEnumerateInfoBD.Buffer type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_PROPERTY_TYPES_ENUMERATE_INFO_BD); }
        /** Sets the specified value to the {@code next} field. */
        public XrCameraPropertyTypesEnumerateInfoBD.Buffer next(@NativeType("void const *") long value) { XrCameraPropertyTypesEnumerateInfoBD.nnext(address(), value); return this; }
        /** Sets the specified value to the {@code cameraId} field. */
        public XrCameraPropertyTypesEnumerateInfoBD.Buffer cameraId(@NativeType("XrCameraIdBD") long value) { XrCameraPropertyTypesEnumerateInfoBD.ncameraId(address(), value); return this; }

    }

}