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
 * struct XrCameraSupportedCapabilityDataTransferTypeBD {
 *     XrStructureType type;
 *     void * next;
 *     uint32_t transferTypeCapacityInput;
 *     uint32_t transferTypeCountOutput;
 *     XrCameraDataTransferTypeBD * transferTypes;
 * }}</pre>
 */
public class XrCameraSupportedCapabilityDataTransferTypeBD extends Struct<XrCameraSupportedCapabilityDataTransferTypeBD> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        TRANSFERTYPECAPACITYINPUT,
        TRANSFERTYPECOUNTOUTPUT,
        TRANSFERTYPES;

    static {
        Layout layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(4),
            __member(4),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        NEXT = layout.offsetof(1);
        TRANSFERTYPECAPACITYINPUT = layout.offsetof(2);
        TRANSFERTYPECOUNTOUTPUT = layout.offsetof(3);
        TRANSFERTYPES = layout.offsetof(4);
    }

    protected XrCameraSupportedCapabilityDataTransferTypeBD(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrCameraSupportedCapabilityDataTransferTypeBD create(long address, @Nullable ByteBuffer container) {
        return new XrCameraSupportedCapabilityDataTransferTypeBD(address, container);
    }

    /**
     * Creates a {@code XrCameraSupportedCapabilityDataTransferTypeBD} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrCameraSupportedCapabilityDataTransferTypeBD(ByteBuffer container) {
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
    /** @return the value of the {@code transferTypeCapacityInput} field. */
    @NativeType("uint32_t")
    public int transferTypeCapacityInput() { return ntransferTypeCapacityInput(address()); }
    /** @return the value of the {@code transferTypeCountOutput} field. */
    @NativeType("uint32_t")
    public int transferTypeCountOutput() { return ntransferTypeCountOutput(address()); }
    /** @return a {@link IntBuffer} view of the data pointed to by the {@code transferTypes} field. */
    @NativeType("XrCameraDataTransferTypeBD *")
    public @Nullable IntBuffer transferTypes() { return ntransferTypes(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrCameraSupportedCapabilityDataTransferTypeBD type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_SUPPORTED_CAPABILITY_DATA_TRANSFER_TYPE_BD TYPE_CAMERA_SUPPORTED_CAPABILITY_DATA_TRANSFER_TYPE_BD} value to the {@code type} field. */
    public XrCameraSupportedCapabilityDataTransferTypeBD type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_SUPPORTED_CAPABILITY_DATA_TRANSFER_TYPE_BD); }
    /** Sets the specified value to the {@code next} field. */
    public XrCameraSupportedCapabilityDataTransferTypeBD next(@NativeType("void *") long value) { nnext(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrCameraSupportedCapabilityDataTransferTypeBD set(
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
    public XrCameraSupportedCapabilityDataTransferTypeBD set(XrCameraSupportedCapabilityDataTransferTypeBD src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrCameraSupportedCapabilityDataTransferTypeBD} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrCameraSupportedCapabilityDataTransferTypeBD malloc() {
        return new XrCameraSupportedCapabilityDataTransferTypeBD(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrCameraSupportedCapabilityDataTransferTypeBD} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrCameraSupportedCapabilityDataTransferTypeBD calloc() {
        return new XrCameraSupportedCapabilityDataTransferTypeBD(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrCameraSupportedCapabilityDataTransferTypeBD} instance allocated with {@link BufferUtils}. */
    public static XrCameraSupportedCapabilityDataTransferTypeBD create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrCameraSupportedCapabilityDataTransferTypeBD(memAddress(container), container);
    }

    /** Returns a new {@code XrCameraSupportedCapabilityDataTransferTypeBD} instance for the specified memory address. */
    public static XrCameraSupportedCapabilityDataTransferTypeBD create(long address) {
        return new XrCameraSupportedCapabilityDataTransferTypeBD(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrCameraSupportedCapabilityDataTransferTypeBD createSafe(long address) {
        return address == NULL ? null : new XrCameraSupportedCapabilityDataTransferTypeBD(address, null);
    }

    /** Downcasts the specified {@code XrCameraSupportedCapabilityBaseHeaderBD} instance to {@code XrCameraSupportedCapabilityDataTransferTypeBD}. */
    public static XrCameraSupportedCapabilityDataTransferTypeBD create(XrCameraSupportedCapabilityBaseHeaderBD value) {
        return new XrCameraSupportedCapabilityDataTransferTypeBD(value.address(), __getContainer(value));
    }

    /**
     * Returns a new {@link XrCameraSupportedCapabilityDataTransferTypeBD.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraSupportedCapabilityDataTransferTypeBD.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrCameraSupportedCapabilityDataTransferTypeBD.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraSupportedCapabilityDataTransferTypeBD.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraSupportedCapabilityDataTransferTypeBD.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraSupportedCapabilityDataTransferTypeBD.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrCameraSupportedCapabilityDataTransferTypeBD.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrCameraSupportedCapabilityDataTransferTypeBD.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrCameraSupportedCapabilityDataTransferTypeBD.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /** Downcasts the specified {@code XrCameraSupportedCapabilityBaseHeaderBD.Buffer} instance to {@code XrCameraSupportedCapabilityDataTransferTypeBD.Buffer}. */
    public static XrCameraSupportedCapabilityDataTransferTypeBD.Buffer create(XrCameraSupportedCapabilityBaseHeaderBD.Buffer value) {
        return new XrCameraSupportedCapabilityDataTransferTypeBD.Buffer(value.address(), __getContainer(value), -1, 0, value.remaining(), value.remaining());
    }

    /**
     * Returns a new {@code XrCameraSupportedCapabilityDataTransferTypeBD} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraSupportedCapabilityDataTransferTypeBD malloc(MemoryStack stack) {
        return new XrCameraSupportedCapabilityDataTransferTypeBD(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrCameraSupportedCapabilityDataTransferTypeBD} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraSupportedCapabilityDataTransferTypeBD calloc(MemoryStack stack) {
        return new XrCameraSupportedCapabilityDataTransferTypeBD(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrCameraSupportedCapabilityDataTransferTypeBD.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraSupportedCapabilityDataTransferTypeBD.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraSupportedCapabilityDataTransferTypeBD.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraSupportedCapabilityDataTransferTypeBD.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrCameraSupportedCapabilityDataTransferTypeBD.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrCameraSupportedCapabilityDataTransferTypeBD.NEXT); }
    /** Unsafe version of {@link #transferTypeCapacityInput}. */
    public static int ntransferTypeCapacityInput(long struct) { return memGetInt(struct + XrCameraSupportedCapabilityDataTransferTypeBD.TRANSFERTYPECAPACITYINPUT); }
    /** Unsafe version of {@link #transferTypeCountOutput}. */
    public static int ntransferTypeCountOutput(long struct) { return memGetInt(struct + XrCameraSupportedCapabilityDataTransferTypeBD.TRANSFERTYPECOUNTOUTPUT); }
    /** Unsafe version of {@link #transferTypes() transferTypes}. */
    public static @Nullable IntBuffer ntransferTypes(long struct) { return memIntBufferSafe(memGetAddress(struct + XrCameraSupportedCapabilityDataTransferTypeBD.TRANSFERTYPES), ntransferTypeCapacityInput(struct)); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrCameraSupportedCapabilityDataTransferTypeBD.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrCameraSupportedCapabilityDataTransferTypeBD.NEXT, value); }

    // -----------------------------------

    /** An array of {@link XrCameraSupportedCapabilityDataTransferTypeBD} structs. */
    public static class Buffer extends StructBuffer<XrCameraSupportedCapabilityDataTransferTypeBD, Buffer> implements NativeResource {

        private static final XrCameraSupportedCapabilityDataTransferTypeBD ELEMENT_FACTORY = XrCameraSupportedCapabilityDataTransferTypeBD.create(-1L);

        /**
         * Creates a new {@code XrCameraSupportedCapabilityDataTransferTypeBD.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrCameraSupportedCapabilityDataTransferTypeBD#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrCameraSupportedCapabilityDataTransferTypeBD getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrCameraSupportedCapabilityDataTransferTypeBD.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void *")
        public long next() { return XrCameraSupportedCapabilityDataTransferTypeBD.nnext(address()); }
        /** @return the value of the {@code transferTypeCapacityInput} field. */
        @NativeType("uint32_t")
        public int transferTypeCapacityInput() { return XrCameraSupportedCapabilityDataTransferTypeBD.ntransferTypeCapacityInput(address()); }
        /** @return the value of the {@code transferTypeCountOutput} field. */
        @NativeType("uint32_t")
        public int transferTypeCountOutput() { return XrCameraSupportedCapabilityDataTransferTypeBD.ntransferTypeCountOutput(address()); }
        /** @return a {@link IntBuffer} view of the data pointed to by the {@code transferTypes} field. */
        @NativeType("XrCameraDataTransferTypeBD *")
        public @Nullable IntBuffer transferTypes() { return XrCameraSupportedCapabilityDataTransferTypeBD.ntransferTypes(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrCameraSupportedCapabilityDataTransferTypeBD.Buffer type(@NativeType("XrStructureType") int value) { XrCameraSupportedCapabilityDataTransferTypeBD.ntype(address(), value); return this; }
        /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_SUPPORTED_CAPABILITY_DATA_TRANSFER_TYPE_BD TYPE_CAMERA_SUPPORTED_CAPABILITY_DATA_TRANSFER_TYPE_BD} value to the {@code type} field. */
        public XrCameraSupportedCapabilityDataTransferTypeBD.Buffer type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_SUPPORTED_CAPABILITY_DATA_TRANSFER_TYPE_BD); }
        /** Sets the specified value to the {@code next} field. */
        public XrCameraSupportedCapabilityDataTransferTypeBD.Buffer next(@NativeType("void *") long value) { XrCameraSupportedCapabilityDataTransferTypeBD.nnext(address(), value); return this; }

    }

}