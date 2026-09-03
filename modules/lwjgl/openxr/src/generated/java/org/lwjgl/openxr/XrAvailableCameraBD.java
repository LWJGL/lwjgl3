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
 * struct XrAvailableCameraBD {
 *     XrStructureType type;
 *     void * next;
 *     XrCameraIdBD cameraId;
 * }}</pre>
 */
public class XrAvailableCameraBD extends Struct<XrAvailableCameraBD> implements NativeResource {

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

    protected XrAvailableCameraBD(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrAvailableCameraBD create(long address, @Nullable ByteBuffer container) {
        return new XrAvailableCameraBD(address, container);
    }

    /**
     * Creates a {@code XrAvailableCameraBD} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrAvailableCameraBD(ByteBuffer container) {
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
    /** @return the value of the {@code cameraId} field. */
    @NativeType("XrCameraIdBD")
    public long cameraId() { return ncameraId(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrAvailableCameraBD type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link BDCameraImage#XR_TYPE_AVAILABLE_CAMERA_BD TYPE_AVAILABLE_CAMERA_BD} value to the {@code type} field. */
    public XrAvailableCameraBD type$Default() { return type(BDCameraImage.XR_TYPE_AVAILABLE_CAMERA_BD); }
    /** Sets the specified value to the {@code next} field. */
    public XrAvailableCameraBD next(@NativeType("void *") long value) { nnext(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrAvailableCameraBD set(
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
    public XrAvailableCameraBD set(XrAvailableCameraBD src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrAvailableCameraBD} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrAvailableCameraBD malloc() {
        return new XrAvailableCameraBD(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrAvailableCameraBD} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrAvailableCameraBD calloc() {
        return new XrAvailableCameraBD(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrAvailableCameraBD} instance allocated with {@link BufferUtils}. */
    public static XrAvailableCameraBD create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrAvailableCameraBD(memAddress(container), container);
    }

    /** Returns a new {@code XrAvailableCameraBD} instance for the specified memory address. */
    public static XrAvailableCameraBD create(long address) {
        return new XrAvailableCameraBD(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrAvailableCameraBD createSafe(long address) {
        return address == NULL ? null : new XrAvailableCameraBD(address, null);
    }

    /**
     * Returns a new {@link XrAvailableCameraBD.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrAvailableCameraBD.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrAvailableCameraBD.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrAvailableCameraBD.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrAvailableCameraBD.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrAvailableCameraBD.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrAvailableCameraBD.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrAvailableCameraBD.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrAvailableCameraBD.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrAvailableCameraBD} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrAvailableCameraBD malloc(MemoryStack stack) {
        return new XrAvailableCameraBD(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrAvailableCameraBD} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrAvailableCameraBD calloc(MemoryStack stack) {
        return new XrAvailableCameraBD(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrAvailableCameraBD.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrAvailableCameraBD.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrAvailableCameraBD.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrAvailableCameraBD.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrAvailableCameraBD.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrAvailableCameraBD.NEXT); }
    /** Unsafe version of {@link #cameraId}. */
    public static long ncameraId(long struct) { return memGetLong(struct + XrAvailableCameraBD.CAMERAID); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrAvailableCameraBD.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrAvailableCameraBD.NEXT, value); }

    // -----------------------------------

    /** An array of {@link XrAvailableCameraBD} structs. */
    public static class Buffer extends StructBuffer<XrAvailableCameraBD, Buffer> implements NativeResource {

        private static final XrAvailableCameraBD ELEMENT_FACTORY = XrAvailableCameraBD.create(-1L);

        /**
         * Creates a new {@code XrAvailableCameraBD.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrAvailableCameraBD#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrAvailableCameraBD getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrAvailableCameraBD.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void *")
        public long next() { return XrAvailableCameraBD.nnext(address()); }
        /** @return the value of the {@code cameraId} field. */
        @NativeType("XrCameraIdBD")
        public long cameraId() { return XrAvailableCameraBD.ncameraId(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrAvailableCameraBD.Buffer type(@NativeType("XrStructureType") int value) { XrAvailableCameraBD.ntype(address(), value); return this; }
        /** Sets the {@link BDCameraImage#XR_TYPE_AVAILABLE_CAMERA_BD TYPE_AVAILABLE_CAMERA_BD} value to the {@code type} field. */
        public XrAvailableCameraBD.Buffer type$Default() { return type(BDCameraImage.XR_TYPE_AVAILABLE_CAMERA_BD); }
        /** Sets the specified value to the {@code next} field. */
        public XrAvailableCameraBD.Buffer next(@NativeType("void *") long value) { XrAvailableCameraBD.nnext(address(), value); return this; }

    }

}