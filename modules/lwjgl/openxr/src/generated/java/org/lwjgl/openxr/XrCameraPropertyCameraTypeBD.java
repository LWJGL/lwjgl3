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
 * struct XrCameraPropertyCameraTypeBD {
 *     XrStructureType type;
 *     void const * next;
 *     XrCameraTypeBD cameraType;
 * }}</pre>
 */
public class XrCameraPropertyCameraTypeBD extends Struct<XrCameraPropertyCameraTypeBD> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        CAMERATYPE;

    static {
        Layout layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        NEXT = layout.offsetof(1);
        CAMERATYPE = layout.offsetof(2);
    }

    protected XrCameraPropertyCameraTypeBD(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrCameraPropertyCameraTypeBD create(long address, @Nullable ByteBuffer container) {
        return new XrCameraPropertyCameraTypeBD(address, container);
    }

    /**
     * Creates a {@code XrCameraPropertyCameraTypeBD} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrCameraPropertyCameraTypeBD(ByteBuffer container) {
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
    /** @return the value of the {@code cameraType} field. */
    @NativeType("XrCameraTypeBD")
    public int cameraType() { return ncameraType(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrCameraPropertyCameraTypeBD type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_PROPERTY_CAMERA_TYPE_BD TYPE_CAMERA_PROPERTY_CAMERA_TYPE_BD} value to the {@code type} field. */
    public XrCameraPropertyCameraTypeBD type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_PROPERTY_CAMERA_TYPE_BD); }
    /** Sets the specified value to the {@code next} field. */
    public XrCameraPropertyCameraTypeBD next(@NativeType("void const *") long value) { nnext(address(), value); return this; }
    /** Sets the specified value to the {@code cameraType} field. */
    public XrCameraPropertyCameraTypeBD cameraType(@NativeType("XrCameraTypeBD") int value) { ncameraType(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrCameraPropertyCameraTypeBD set(
        int type,
        long next,
        int cameraType
    ) {
        type(type);
        next(next);
        cameraType(cameraType);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrCameraPropertyCameraTypeBD set(XrCameraPropertyCameraTypeBD src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrCameraPropertyCameraTypeBD} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrCameraPropertyCameraTypeBD malloc() {
        return new XrCameraPropertyCameraTypeBD(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrCameraPropertyCameraTypeBD} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrCameraPropertyCameraTypeBD calloc() {
        return new XrCameraPropertyCameraTypeBD(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrCameraPropertyCameraTypeBD} instance allocated with {@link BufferUtils}. */
    public static XrCameraPropertyCameraTypeBD create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrCameraPropertyCameraTypeBD(memAddress(container), container);
    }

    /** Returns a new {@code XrCameraPropertyCameraTypeBD} instance for the specified memory address. */
    public static XrCameraPropertyCameraTypeBD create(long address) {
        return new XrCameraPropertyCameraTypeBD(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrCameraPropertyCameraTypeBD createSafe(long address) {
        return address == NULL ? null : new XrCameraPropertyCameraTypeBD(address, null);
    }

    /** Downcasts the specified {@code XrCameraPropertyBaseHeaderBD} instance to {@code XrCameraPropertyCameraTypeBD}. */
    public static XrCameraPropertyCameraTypeBD create(XrCameraPropertyBaseHeaderBD value) {
        return new XrCameraPropertyCameraTypeBD(value.address(), __getContainer(value));
    }

    /**
     * Returns a new {@link XrCameraPropertyCameraTypeBD.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraPropertyCameraTypeBD.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrCameraPropertyCameraTypeBD.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraPropertyCameraTypeBD.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraPropertyCameraTypeBD.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraPropertyCameraTypeBD.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrCameraPropertyCameraTypeBD.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrCameraPropertyCameraTypeBD.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrCameraPropertyCameraTypeBD.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /** Downcasts the specified {@code XrCameraPropertyBaseHeaderBD.Buffer} instance to {@code XrCameraPropertyCameraTypeBD.Buffer}. */
    public static XrCameraPropertyCameraTypeBD.Buffer create(XrCameraPropertyBaseHeaderBD.Buffer value) {
        return new XrCameraPropertyCameraTypeBD.Buffer(value.address(), __getContainer(value), -1, 0, value.remaining(), value.remaining());
    }

    /**
     * Returns a new {@code XrCameraPropertyCameraTypeBD} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraPropertyCameraTypeBD malloc(MemoryStack stack) {
        return new XrCameraPropertyCameraTypeBD(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrCameraPropertyCameraTypeBD} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraPropertyCameraTypeBD calloc(MemoryStack stack) {
        return new XrCameraPropertyCameraTypeBD(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrCameraPropertyCameraTypeBD.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraPropertyCameraTypeBD.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraPropertyCameraTypeBD.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraPropertyCameraTypeBD.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrCameraPropertyCameraTypeBD.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrCameraPropertyCameraTypeBD.NEXT); }
    /** Unsafe version of {@link #cameraType}. */
    public static int ncameraType(long struct) { return memGetInt(struct + XrCameraPropertyCameraTypeBD.CAMERATYPE); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrCameraPropertyCameraTypeBD.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrCameraPropertyCameraTypeBD.NEXT, value); }
    /** Unsafe version of {@link #cameraType(int) cameraType}. */
    public static void ncameraType(long struct, int value) { memPutInt(struct + XrCameraPropertyCameraTypeBD.CAMERATYPE, value); }

    // -----------------------------------

    /** An array of {@link XrCameraPropertyCameraTypeBD} structs. */
    public static class Buffer extends StructBuffer<XrCameraPropertyCameraTypeBD, Buffer> implements NativeResource {

        private static final XrCameraPropertyCameraTypeBD ELEMENT_FACTORY = XrCameraPropertyCameraTypeBD.create(-1L);

        /**
         * Creates a new {@code XrCameraPropertyCameraTypeBD.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrCameraPropertyCameraTypeBD#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrCameraPropertyCameraTypeBD getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrCameraPropertyCameraTypeBD.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void const *")
        public long next() { return XrCameraPropertyCameraTypeBD.nnext(address()); }
        /** @return the value of the {@code cameraType} field. */
        @NativeType("XrCameraTypeBD")
        public int cameraType() { return XrCameraPropertyCameraTypeBD.ncameraType(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrCameraPropertyCameraTypeBD.Buffer type(@NativeType("XrStructureType") int value) { XrCameraPropertyCameraTypeBD.ntype(address(), value); return this; }
        /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_PROPERTY_CAMERA_TYPE_BD TYPE_CAMERA_PROPERTY_CAMERA_TYPE_BD} value to the {@code type} field. */
        public XrCameraPropertyCameraTypeBD.Buffer type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_PROPERTY_CAMERA_TYPE_BD); }
        /** Sets the specified value to the {@code next} field. */
        public XrCameraPropertyCameraTypeBD.Buffer next(@NativeType("void const *") long value) { XrCameraPropertyCameraTypeBD.nnext(address(), value); return this; }
        /** Sets the specified value to the {@code cameraType} field. */
        public XrCameraPropertyCameraTypeBD.Buffer cameraType(@NativeType("XrCameraTypeBD") int value) { XrCameraPropertyCameraTypeBD.ncameraType(address(), value); return this; }

    }

}