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
 * struct XrCameraPropertiesGetInfoBD {
 *     XrStructureType type;
 *     void const * next;
 *     XrCameraIdBD cameraId;
 * }}</pre>
 */
public class XrCameraPropertiesGetInfoBD extends Struct<XrCameraPropertiesGetInfoBD> implements NativeResource {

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

    protected XrCameraPropertiesGetInfoBD(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrCameraPropertiesGetInfoBD create(long address, @Nullable ByteBuffer container) {
        return new XrCameraPropertiesGetInfoBD(address, container);
    }

    /**
     * Creates a {@code XrCameraPropertiesGetInfoBD} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrCameraPropertiesGetInfoBD(ByteBuffer container) {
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
    public XrCameraPropertiesGetInfoBD type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_PROPERTIES_GET_INFO_BD TYPE_CAMERA_PROPERTIES_GET_INFO_BD} value to the {@code type} field. */
    public XrCameraPropertiesGetInfoBD type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_PROPERTIES_GET_INFO_BD); }
    /** Sets the specified value to the {@code next} field. */
    public XrCameraPropertiesGetInfoBD next(@NativeType("void const *") long value) { nnext(address(), value); return this; }
    /** Sets the specified value to the {@code cameraId} field. */
    public XrCameraPropertiesGetInfoBD cameraId(@NativeType("XrCameraIdBD") long value) { ncameraId(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrCameraPropertiesGetInfoBD set(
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
    public XrCameraPropertiesGetInfoBD set(XrCameraPropertiesGetInfoBD src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrCameraPropertiesGetInfoBD} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrCameraPropertiesGetInfoBD malloc() {
        return new XrCameraPropertiesGetInfoBD(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrCameraPropertiesGetInfoBD} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrCameraPropertiesGetInfoBD calloc() {
        return new XrCameraPropertiesGetInfoBD(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrCameraPropertiesGetInfoBD} instance allocated with {@link BufferUtils}. */
    public static XrCameraPropertiesGetInfoBD create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrCameraPropertiesGetInfoBD(memAddress(container), container);
    }

    /** Returns a new {@code XrCameraPropertiesGetInfoBD} instance for the specified memory address. */
    public static XrCameraPropertiesGetInfoBD create(long address) {
        return new XrCameraPropertiesGetInfoBD(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrCameraPropertiesGetInfoBD createSafe(long address) {
        return address == NULL ? null : new XrCameraPropertiesGetInfoBD(address, null);
    }

    /**
     * Returns a new {@link XrCameraPropertiesGetInfoBD.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraPropertiesGetInfoBD.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrCameraPropertiesGetInfoBD.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraPropertiesGetInfoBD.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraPropertiesGetInfoBD.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraPropertiesGetInfoBD.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrCameraPropertiesGetInfoBD.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrCameraPropertiesGetInfoBD.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrCameraPropertiesGetInfoBD.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrCameraPropertiesGetInfoBD} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraPropertiesGetInfoBD malloc(MemoryStack stack) {
        return new XrCameraPropertiesGetInfoBD(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrCameraPropertiesGetInfoBD} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraPropertiesGetInfoBD calloc(MemoryStack stack) {
        return new XrCameraPropertiesGetInfoBD(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrCameraPropertiesGetInfoBD.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraPropertiesGetInfoBD.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraPropertiesGetInfoBD.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraPropertiesGetInfoBD.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrCameraPropertiesGetInfoBD.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrCameraPropertiesGetInfoBD.NEXT); }
    /** Unsafe version of {@link #cameraId}. */
    public static long ncameraId(long struct) { return memGetLong(struct + XrCameraPropertiesGetInfoBD.CAMERAID); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrCameraPropertiesGetInfoBD.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrCameraPropertiesGetInfoBD.NEXT, value); }
    /** Unsafe version of {@link #cameraId(long) cameraId}. */
    public static void ncameraId(long struct, long value) { memPutLong(struct + XrCameraPropertiesGetInfoBD.CAMERAID, value); }

    // -----------------------------------

    /** An array of {@link XrCameraPropertiesGetInfoBD} structs. */
    public static class Buffer extends StructBuffer<XrCameraPropertiesGetInfoBD, Buffer> implements NativeResource {

        private static final XrCameraPropertiesGetInfoBD ELEMENT_FACTORY = XrCameraPropertiesGetInfoBD.create(-1L);

        /**
         * Creates a new {@code XrCameraPropertiesGetInfoBD.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrCameraPropertiesGetInfoBD#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrCameraPropertiesGetInfoBD getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrCameraPropertiesGetInfoBD.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void const *")
        public long next() { return XrCameraPropertiesGetInfoBD.nnext(address()); }
        /** @return the value of the {@code cameraId} field. */
        @NativeType("XrCameraIdBD")
        public long cameraId() { return XrCameraPropertiesGetInfoBD.ncameraId(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrCameraPropertiesGetInfoBD.Buffer type(@NativeType("XrStructureType") int value) { XrCameraPropertiesGetInfoBD.ntype(address(), value); return this; }
        /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_PROPERTIES_GET_INFO_BD TYPE_CAMERA_PROPERTIES_GET_INFO_BD} value to the {@code type} field. */
        public XrCameraPropertiesGetInfoBD.Buffer type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_PROPERTIES_GET_INFO_BD); }
        /** Sets the specified value to the {@code next} field. */
        public XrCameraPropertiesGetInfoBD.Buffer next(@NativeType("void const *") long value) { XrCameraPropertiesGetInfoBD.nnext(address(), value); return this; }
        /** Sets the specified value to the {@code cameraId} field. */
        public XrCameraPropertiesGetInfoBD.Buffer cameraId(@NativeType("XrCameraIdBD") long value) { XrCameraPropertiesGetInfoBD.ncameraId(address(), value); return this; }

    }

}