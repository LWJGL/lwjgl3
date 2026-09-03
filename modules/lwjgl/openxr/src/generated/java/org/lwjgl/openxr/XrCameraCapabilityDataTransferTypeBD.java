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
 * struct XrCameraCapabilityDataTransferTypeBD {
 *     XrStructureType type;
 *     void const * next;
 *     XrCameraDataTransferTypeBD transferType;
 * }}</pre>
 */
public class XrCameraCapabilityDataTransferTypeBD extends Struct<XrCameraCapabilityDataTransferTypeBD> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        TRANSFERTYPE;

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
        TRANSFERTYPE = layout.offsetof(2);
    }

    protected XrCameraCapabilityDataTransferTypeBD(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrCameraCapabilityDataTransferTypeBD create(long address, @Nullable ByteBuffer container) {
        return new XrCameraCapabilityDataTransferTypeBD(address, container);
    }

    /**
     * Creates a {@code XrCameraCapabilityDataTransferTypeBD} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrCameraCapabilityDataTransferTypeBD(ByteBuffer container) {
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
    /** @return the value of the {@code transferType} field. */
    @NativeType("XrCameraDataTransferTypeBD")
    public int transferType() { return ntransferType(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrCameraCapabilityDataTransferTypeBD type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_CAPABILITY_DATA_TRANSFER_TYPE_BD TYPE_CAMERA_CAPABILITY_DATA_TRANSFER_TYPE_BD} value to the {@code type} field. */
    public XrCameraCapabilityDataTransferTypeBD type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_CAPABILITY_DATA_TRANSFER_TYPE_BD); }
    /** Sets the specified value to the {@code next} field. */
    public XrCameraCapabilityDataTransferTypeBD next(@NativeType("void const *") long value) { nnext(address(), value); return this; }
    /** Sets the specified value to the {@code transferType} field. */
    public XrCameraCapabilityDataTransferTypeBD transferType(@NativeType("XrCameraDataTransferTypeBD") int value) { ntransferType(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrCameraCapabilityDataTransferTypeBD set(
        int type,
        long next,
        int transferType
    ) {
        type(type);
        next(next);
        transferType(transferType);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrCameraCapabilityDataTransferTypeBD set(XrCameraCapabilityDataTransferTypeBD src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrCameraCapabilityDataTransferTypeBD} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrCameraCapabilityDataTransferTypeBD malloc() {
        return new XrCameraCapabilityDataTransferTypeBD(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrCameraCapabilityDataTransferTypeBD} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrCameraCapabilityDataTransferTypeBD calloc() {
        return new XrCameraCapabilityDataTransferTypeBD(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrCameraCapabilityDataTransferTypeBD} instance allocated with {@link BufferUtils}. */
    public static XrCameraCapabilityDataTransferTypeBD create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrCameraCapabilityDataTransferTypeBD(memAddress(container), container);
    }

    /** Returns a new {@code XrCameraCapabilityDataTransferTypeBD} instance for the specified memory address. */
    public static XrCameraCapabilityDataTransferTypeBD create(long address) {
        return new XrCameraCapabilityDataTransferTypeBD(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrCameraCapabilityDataTransferTypeBD createSafe(long address) {
        return address == NULL ? null : new XrCameraCapabilityDataTransferTypeBD(address, null);
    }

    /** Downcasts the specified {@code XrCameraCapabilityBaseHeaderBD} instance to {@code XrCameraCapabilityDataTransferTypeBD}. */
    public static XrCameraCapabilityDataTransferTypeBD create(XrCameraCapabilityBaseHeaderBD value) {
        return new XrCameraCapabilityDataTransferTypeBD(value.address(), __getContainer(value));
    }

    /**
     * Returns a new {@link XrCameraCapabilityDataTransferTypeBD.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraCapabilityDataTransferTypeBD.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrCameraCapabilityDataTransferTypeBD.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraCapabilityDataTransferTypeBD.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraCapabilityDataTransferTypeBD.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraCapabilityDataTransferTypeBD.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrCameraCapabilityDataTransferTypeBD.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrCameraCapabilityDataTransferTypeBD.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrCameraCapabilityDataTransferTypeBD.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /** Downcasts the specified {@code XrCameraCapabilityBaseHeaderBD.Buffer} instance to {@code XrCameraCapabilityDataTransferTypeBD.Buffer}. */
    public static XrCameraCapabilityDataTransferTypeBD.Buffer create(XrCameraCapabilityBaseHeaderBD.Buffer value) {
        return new XrCameraCapabilityDataTransferTypeBD.Buffer(value.address(), __getContainer(value), -1, 0, value.remaining(), value.remaining());
    }

    /**
     * Returns a new {@code XrCameraCapabilityDataTransferTypeBD} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraCapabilityDataTransferTypeBD malloc(MemoryStack stack) {
        return new XrCameraCapabilityDataTransferTypeBD(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrCameraCapabilityDataTransferTypeBD} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraCapabilityDataTransferTypeBD calloc(MemoryStack stack) {
        return new XrCameraCapabilityDataTransferTypeBD(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrCameraCapabilityDataTransferTypeBD.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraCapabilityDataTransferTypeBD.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraCapabilityDataTransferTypeBD.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraCapabilityDataTransferTypeBD.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrCameraCapabilityDataTransferTypeBD.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrCameraCapabilityDataTransferTypeBD.NEXT); }
    /** Unsafe version of {@link #transferType}. */
    public static int ntransferType(long struct) { return memGetInt(struct + XrCameraCapabilityDataTransferTypeBD.TRANSFERTYPE); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrCameraCapabilityDataTransferTypeBD.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrCameraCapabilityDataTransferTypeBD.NEXT, value); }
    /** Unsafe version of {@link #transferType(int) transferType}. */
    public static void ntransferType(long struct, int value) { memPutInt(struct + XrCameraCapabilityDataTransferTypeBD.TRANSFERTYPE, value); }

    // -----------------------------------

    /** An array of {@link XrCameraCapabilityDataTransferTypeBD} structs. */
    public static class Buffer extends StructBuffer<XrCameraCapabilityDataTransferTypeBD, Buffer> implements NativeResource {

        private static final XrCameraCapabilityDataTransferTypeBD ELEMENT_FACTORY = XrCameraCapabilityDataTransferTypeBD.create(-1L);

        /**
         * Creates a new {@code XrCameraCapabilityDataTransferTypeBD.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrCameraCapabilityDataTransferTypeBD#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrCameraCapabilityDataTransferTypeBD getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrCameraCapabilityDataTransferTypeBD.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void const *")
        public long next() { return XrCameraCapabilityDataTransferTypeBD.nnext(address()); }
        /** @return the value of the {@code transferType} field. */
        @NativeType("XrCameraDataTransferTypeBD")
        public int transferType() { return XrCameraCapabilityDataTransferTypeBD.ntransferType(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrCameraCapabilityDataTransferTypeBD.Buffer type(@NativeType("XrStructureType") int value) { XrCameraCapabilityDataTransferTypeBD.ntype(address(), value); return this; }
        /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_CAPABILITY_DATA_TRANSFER_TYPE_BD TYPE_CAMERA_CAPABILITY_DATA_TRANSFER_TYPE_BD} value to the {@code type} field. */
        public XrCameraCapabilityDataTransferTypeBD.Buffer type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_CAPABILITY_DATA_TRANSFER_TYPE_BD); }
        /** Sets the specified value to the {@code next} field. */
        public XrCameraCapabilityDataTransferTypeBD.Buffer next(@NativeType("void const *") long value) { XrCameraCapabilityDataTransferTypeBD.nnext(address(), value); return this; }
        /** Sets the specified value to the {@code transferType} field. */
        public XrCameraCapabilityDataTransferTypeBD.Buffer transferType(@NativeType("XrCameraDataTransferTypeBD") int value) { XrCameraCapabilityDataTransferTypeBD.ntransferType(address(), value); return this; }

    }

}