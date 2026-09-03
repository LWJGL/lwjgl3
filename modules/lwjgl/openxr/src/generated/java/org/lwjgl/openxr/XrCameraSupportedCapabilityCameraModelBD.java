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
 * struct XrCameraSupportedCapabilityCameraModelBD {
 *     XrStructureType type;
 *     void * next;
 *     uint32_t modelCapacityInput;
 *     uint32_t modelCountOutput;
 *     XrCameraModelBD * models;
 * }}</pre>
 */
public class XrCameraSupportedCapabilityCameraModelBD extends Struct<XrCameraSupportedCapabilityCameraModelBD> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        MODELCAPACITYINPUT,
        MODELCOUNTOUTPUT,
        MODELS;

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
        MODELCAPACITYINPUT = layout.offsetof(2);
        MODELCOUNTOUTPUT = layout.offsetof(3);
        MODELS = layout.offsetof(4);
    }

    protected XrCameraSupportedCapabilityCameraModelBD(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrCameraSupportedCapabilityCameraModelBD create(long address, @Nullable ByteBuffer container) {
        return new XrCameraSupportedCapabilityCameraModelBD(address, container);
    }

    /**
     * Creates a {@code XrCameraSupportedCapabilityCameraModelBD} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrCameraSupportedCapabilityCameraModelBD(ByteBuffer container) {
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
    /** @return the value of the {@code modelCapacityInput} field. */
    @NativeType("uint32_t")
    public int modelCapacityInput() { return nmodelCapacityInput(address()); }
    /** @return the value of the {@code modelCountOutput} field. */
    @NativeType("uint32_t")
    public int modelCountOutput() { return nmodelCountOutput(address()); }
    /** @return a {@link IntBuffer} view of the data pointed to by the {@code models} field. */
    @NativeType("XrCameraModelBD *")
    public @Nullable IntBuffer models() { return nmodels(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrCameraSupportedCapabilityCameraModelBD type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_SUPPORTED_CAPABILITY_CAMERA_MODEL_BD TYPE_CAMERA_SUPPORTED_CAPABILITY_CAMERA_MODEL_BD} value to the {@code type} field. */
    public XrCameraSupportedCapabilityCameraModelBD type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_SUPPORTED_CAPABILITY_CAMERA_MODEL_BD); }
    /** Sets the specified value to the {@code next} field. */
    public XrCameraSupportedCapabilityCameraModelBD next(@NativeType("void *") long value) { nnext(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrCameraSupportedCapabilityCameraModelBD set(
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
    public XrCameraSupportedCapabilityCameraModelBD set(XrCameraSupportedCapabilityCameraModelBD src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrCameraSupportedCapabilityCameraModelBD} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrCameraSupportedCapabilityCameraModelBD malloc() {
        return new XrCameraSupportedCapabilityCameraModelBD(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrCameraSupportedCapabilityCameraModelBD} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrCameraSupportedCapabilityCameraModelBD calloc() {
        return new XrCameraSupportedCapabilityCameraModelBD(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrCameraSupportedCapabilityCameraModelBD} instance allocated with {@link BufferUtils}. */
    public static XrCameraSupportedCapabilityCameraModelBD create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrCameraSupportedCapabilityCameraModelBD(memAddress(container), container);
    }

    /** Returns a new {@code XrCameraSupportedCapabilityCameraModelBD} instance for the specified memory address. */
    public static XrCameraSupportedCapabilityCameraModelBD create(long address) {
        return new XrCameraSupportedCapabilityCameraModelBD(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrCameraSupportedCapabilityCameraModelBD createSafe(long address) {
        return address == NULL ? null : new XrCameraSupportedCapabilityCameraModelBD(address, null);
    }

    /** Downcasts the specified {@code XrCameraSupportedCapabilityBaseHeaderBD} instance to {@code XrCameraSupportedCapabilityCameraModelBD}. */
    public static XrCameraSupportedCapabilityCameraModelBD create(XrCameraSupportedCapabilityBaseHeaderBD value) {
        return new XrCameraSupportedCapabilityCameraModelBD(value.address(), __getContainer(value));
    }

    /**
     * Returns a new {@link XrCameraSupportedCapabilityCameraModelBD.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraSupportedCapabilityCameraModelBD.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrCameraSupportedCapabilityCameraModelBD.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraSupportedCapabilityCameraModelBD.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraSupportedCapabilityCameraModelBD.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraSupportedCapabilityCameraModelBD.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrCameraSupportedCapabilityCameraModelBD.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrCameraSupportedCapabilityCameraModelBD.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrCameraSupportedCapabilityCameraModelBD.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /** Downcasts the specified {@code XrCameraSupportedCapabilityBaseHeaderBD.Buffer} instance to {@code XrCameraSupportedCapabilityCameraModelBD.Buffer}. */
    public static XrCameraSupportedCapabilityCameraModelBD.Buffer create(XrCameraSupportedCapabilityBaseHeaderBD.Buffer value) {
        return new XrCameraSupportedCapabilityCameraModelBD.Buffer(value.address(), __getContainer(value), -1, 0, value.remaining(), value.remaining());
    }

    /**
     * Returns a new {@code XrCameraSupportedCapabilityCameraModelBD} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraSupportedCapabilityCameraModelBD malloc(MemoryStack stack) {
        return new XrCameraSupportedCapabilityCameraModelBD(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrCameraSupportedCapabilityCameraModelBD} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraSupportedCapabilityCameraModelBD calloc(MemoryStack stack) {
        return new XrCameraSupportedCapabilityCameraModelBD(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrCameraSupportedCapabilityCameraModelBD.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraSupportedCapabilityCameraModelBD.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraSupportedCapabilityCameraModelBD.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraSupportedCapabilityCameraModelBD.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrCameraSupportedCapabilityCameraModelBD.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrCameraSupportedCapabilityCameraModelBD.NEXT); }
    /** Unsafe version of {@link #modelCapacityInput}. */
    public static int nmodelCapacityInput(long struct) { return memGetInt(struct + XrCameraSupportedCapabilityCameraModelBD.MODELCAPACITYINPUT); }
    /** Unsafe version of {@link #modelCountOutput}. */
    public static int nmodelCountOutput(long struct) { return memGetInt(struct + XrCameraSupportedCapabilityCameraModelBD.MODELCOUNTOUTPUT); }
    /** Unsafe version of {@link #models() models}. */
    public static @Nullable IntBuffer nmodels(long struct) { return memIntBufferSafe(memGetAddress(struct + XrCameraSupportedCapabilityCameraModelBD.MODELS), nmodelCapacityInput(struct)); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrCameraSupportedCapabilityCameraModelBD.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrCameraSupportedCapabilityCameraModelBD.NEXT, value); }

    // -----------------------------------

    /** An array of {@link XrCameraSupportedCapabilityCameraModelBD} structs. */
    public static class Buffer extends StructBuffer<XrCameraSupportedCapabilityCameraModelBD, Buffer> implements NativeResource {

        private static final XrCameraSupportedCapabilityCameraModelBD ELEMENT_FACTORY = XrCameraSupportedCapabilityCameraModelBD.create(-1L);

        /**
         * Creates a new {@code XrCameraSupportedCapabilityCameraModelBD.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrCameraSupportedCapabilityCameraModelBD#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrCameraSupportedCapabilityCameraModelBD getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrCameraSupportedCapabilityCameraModelBD.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void *")
        public long next() { return XrCameraSupportedCapabilityCameraModelBD.nnext(address()); }
        /** @return the value of the {@code modelCapacityInput} field. */
        @NativeType("uint32_t")
        public int modelCapacityInput() { return XrCameraSupportedCapabilityCameraModelBD.nmodelCapacityInput(address()); }
        /** @return the value of the {@code modelCountOutput} field. */
        @NativeType("uint32_t")
        public int modelCountOutput() { return XrCameraSupportedCapabilityCameraModelBD.nmodelCountOutput(address()); }
        /** @return a {@link IntBuffer} view of the data pointed to by the {@code models} field. */
        @NativeType("XrCameraModelBD *")
        public @Nullable IntBuffer models() { return XrCameraSupportedCapabilityCameraModelBD.nmodels(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrCameraSupportedCapabilityCameraModelBD.Buffer type(@NativeType("XrStructureType") int value) { XrCameraSupportedCapabilityCameraModelBD.ntype(address(), value); return this; }
        /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_SUPPORTED_CAPABILITY_CAMERA_MODEL_BD TYPE_CAMERA_SUPPORTED_CAPABILITY_CAMERA_MODEL_BD} value to the {@code type} field. */
        public XrCameraSupportedCapabilityCameraModelBD.Buffer type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_SUPPORTED_CAPABILITY_CAMERA_MODEL_BD); }
        /** Sets the specified value to the {@code next} field. */
        public XrCameraSupportedCapabilityCameraModelBD.Buffer next(@NativeType("void *") long value) { XrCameraSupportedCapabilityCameraModelBD.nnext(address(), value); return this; }

    }

}