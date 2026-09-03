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
 * struct XrCameraPropertyFacingBD {
 *     XrStructureType type;
 *     void const * next;
 *     XrCameraFacingBD facing;
 * }}</pre>
 */
public class XrCameraPropertyFacingBD extends Struct<XrCameraPropertyFacingBD> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        FACING;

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
        FACING = layout.offsetof(2);
    }

    protected XrCameraPropertyFacingBD(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrCameraPropertyFacingBD create(long address, @Nullable ByteBuffer container) {
        return new XrCameraPropertyFacingBD(address, container);
    }

    /**
     * Creates a {@code XrCameraPropertyFacingBD} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrCameraPropertyFacingBD(ByteBuffer container) {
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
    /** @return the value of the {@code facing} field. */
    @NativeType("XrCameraFacingBD")
    public int facing() { return nfacing(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrCameraPropertyFacingBD type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_PROPERTY_FACING_BD TYPE_CAMERA_PROPERTY_FACING_BD} value to the {@code type} field. */
    public XrCameraPropertyFacingBD type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_PROPERTY_FACING_BD); }
    /** Sets the specified value to the {@code next} field. */
    public XrCameraPropertyFacingBD next(@NativeType("void const *") long value) { nnext(address(), value); return this; }
    /** Sets the specified value to the {@code facing} field. */
    public XrCameraPropertyFacingBD facing(@NativeType("XrCameraFacingBD") int value) { nfacing(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrCameraPropertyFacingBD set(
        int type,
        long next,
        int facing
    ) {
        type(type);
        next(next);
        facing(facing);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrCameraPropertyFacingBD set(XrCameraPropertyFacingBD src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrCameraPropertyFacingBD} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrCameraPropertyFacingBD malloc() {
        return new XrCameraPropertyFacingBD(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrCameraPropertyFacingBD} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrCameraPropertyFacingBD calloc() {
        return new XrCameraPropertyFacingBD(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrCameraPropertyFacingBD} instance allocated with {@link BufferUtils}. */
    public static XrCameraPropertyFacingBD create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrCameraPropertyFacingBD(memAddress(container), container);
    }

    /** Returns a new {@code XrCameraPropertyFacingBD} instance for the specified memory address. */
    public static XrCameraPropertyFacingBD create(long address) {
        return new XrCameraPropertyFacingBD(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrCameraPropertyFacingBD createSafe(long address) {
        return address == NULL ? null : new XrCameraPropertyFacingBD(address, null);
    }

    /** Downcasts the specified {@code XrCameraPropertyBaseHeaderBD} instance to {@code XrCameraPropertyFacingBD}. */
    public static XrCameraPropertyFacingBD create(XrCameraPropertyBaseHeaderBD value) {
        return new XrCameraPropertyFacingBD(value.address(), __getContainer(value));
    }

    /**
     * Returns a new {@link XrCameraPropertyFacingBD.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraPropertyFacingBD.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrCameraPropertyFacingBD.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraPropertyFacingBD.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraPropertyFacingBD.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraPropertyFacingBD.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrCameraPropertyFacingBD.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrCameraPropertyFacingBD.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrCameraPropertyFacingBD.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /** Downcasts the specified {@code XrCameraPropertyBaseHeaderBD.Buffer} instance to {@code XrCameraPropertyFacingBD.Buffer}. */
    public static XrCameraPropertyFacingBD.Buffer create(XrCameraPropertyBaseHeaderBD.Buffer value) {
        return new XrCameraPropertyFacingBD.Buffer(value.address(), __getContainer(value), -1, 0, value.remaining(), value.remaining());
    }

    /**
     * Returns a new {@code XrCameraPropertyFacingBD} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraPropertyFacingBD malloc(MemoryStack stack) {
        return new XrCameraPropertyFacingBD(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrCameraPropertyFacingBD} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraPropertyFacingBD calloc(MemoryStack stack) {
        return new XrCameraPropertyFacingBD(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrCameraPropertyFacingBD.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraPropertyFacingBD.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraPropertyFacingBD.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraPropertyFacingBD.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrCameraPropertyFacingBD.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrCameraPropertyFacingBD.NEXT); }
    /** Unsafe version of {@link #facing}. */
    public static int nfacing(long struct) { return memGetInt(struct + XrCameraPropertyFacingBD.FACING); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrCameraPropertyFacingBD.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrCameraPropertyFacingBD.NEXT, value); }
    /** Unsafe version of {@link #facing(int) facing}. */
    public static void nfacing(long struct, int value) { memPutInt(struct + XrCameraPropertyFacingBD.FACING, value); }

    // -----------------------------------

    /** An array of {@link XrCameraPropertyFacingBD} structs. */
    public static class Buffer extends StructBuffer<XrCameraPropertyFacingBD, Buffer> implements NativeResource {

        private static final XrCameraPropertyFacingBD ELEMENT_FACTORY = XrCameraPropertyFacingBD.create(-1L);

        /**
         * Creates a new {@code XrCameraPropertyFacingBD.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrCameraPropertyFacingBD#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrCameraPropertyFacingBD getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrCameraPropertyFacingBD.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void const *")
        public long next() { return XrCameraPropertyFacingBD.nnext(address()); }
        /** @return the value of the {@code facing} field. */
        @NativeType("XrCameraFacingBD")
        public int facing() { return XrCameraPropertyFacingBD.nfacing(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrCameraPropertyFacingBD.Buffer type(@NativeType("XrStructureType") int value) { XrCameraPropertyFacingBD.ntype(address(), value); return this; }
        /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_PROPERTY_FACING_BD TYPE_CAMERA_PROPERTY_FACING_BD} value to the {@code type} field. */
        public XrCameraPropertyFacingBD.Buffer type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_PROPERTY_FACING_BD); }
        /** Sets the specified value to the {@code next} field. */
        public XrCameraPropertyFacingBD.Buffer next(@NativeType("void const *") long value) { XrCameraPropertyFacingBD.nnext(address(), value); return this; }
        /** Sets the specified value to the {@code facing} field. */
        public XrCameraPropertyFacingBD.Buffer facing(@NativeType("XrCameraFacingBD") int value) { XrCameraPropertyFacingBD.nfacing(address(), value); return this; }

    }

}