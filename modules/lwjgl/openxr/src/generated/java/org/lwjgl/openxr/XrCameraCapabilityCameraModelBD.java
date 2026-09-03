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
 * struct XrCameraCapabilityCameraModelBD {
 *     XrStructureType type;
 *     void const * next;
 *     XrCameraModelBD model;
 * }}</pre>
 */
public class XrCameraCapabilityCameraModelBD extends Struct<XrCameraCapabilityCameraModelBD> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        MODEL;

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
        MODEL = layout.offsetof(2);
    }

    protected XrCameraCapabilityCameraModelBD(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrCameraCapabilityCameraModelBD create(long address, @Nullable ByteBuffer container) {
        return new XrCameraCapabilityCameraModelBD(address, container);
    }

    /**
     * Creates a {@code XrCameraCapabilityCameraModelBD} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrCameraCapabilityCameraModelBD(ByteBuffer container) {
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
    /** @return the value of the {@code model} field. */
    @NativeType("XrCameraModelBD")
    public int model() { return nmodel(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrCameraCapabilityCameraModelBD type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_CAPABILITY_CAMERA_MODEL_BD TYPE_CAMERA_CAPABILITY_CAMERA_MODEL_BD} value to the {@code type} field. */
    public XrCameraCapabilityCameraModelBD type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_CAPABILITY_CAMERA_MODEL_BD); }
    /** Sets the specified value to the {@code next} field. */
    public XrCameraCapabilityCameraModelBD next(@NativeType("void const *") long value) { nnext(address(), value); return this; }
    /** Sets the specified value to the {@code model} field. */
    public XrCameraCapabilityCameraModelBD model(@NativeType("XrCameraModelBD") int value) { nmodel(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrCameraCapabilityCameraModelBD set(
        int type,
        long next,
        int model
    ) {
        type(type);
        next(next);
        model(model);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrCameraCapabilityCameraModelBD set(XrCameraCapabilityCameraModelBD src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrCameraCapabilityCameraModelBD} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrCameraCapabilityCameraModelBD malloc() {
        return new XrCameraCapabilityCameraModelBD(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrCameraCapabilityCameraModelBD} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrCameraCapabilityCameraModelBD calloc() {
        return new XrCameraCapabilityCameraModelBD(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrCameraCapabilityCameraModelBD} instance allocated with {@link BufferUtils}. */
    public static XrCameraCapabilityCameraModelBD create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrCameraCapabilityCameraModelBD(memAddress(container), container);
    }

    /** Returns a new {@code XrCameraCapabilityCameraModelBD} instance for the specified memory address. */
    public static XrCameraCapabilityCameraModelBD create(long address) {
        return new XrCameraCapabilityCameraModelBD(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrCameraCapabilityCameraModelBD createSafe(long address) {
        return address == NULL ? null : new XrCameraCapabilityCameraModelBD(address, null);
    }

    /** Downcasts the specified {@code XrCameraCapabilityBaseHeaderBD} instance to {@code XrCameraCapabilityCameraModelBD}. */
    public static XrCameraCapabilityCameraModelBD create(XrCameraCapabilityBaseHeaderBD value) {
        return new XrCameraCapabilityCameraModelBD(value.address(), __getContainer(value));
    }

    /**
     * Returns a new {@link XrCameraCapabilityCameraModelBD.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraCapabilityCameraModelBD.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrCameraCapabilityCameraModelBD.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraCapabilityCameraModelBD.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraCapabilityCameraModelBD.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraCapabilityCameraModelBD.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrCameraCapabilityCameraModelBD.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrCameraCapabilityCameraModelBD.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrCameraCapabilityCameraModelBD.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /** Downcasts the specified {@code XrCameraCapabilityBaseHeaderBD.Buffer} instance to {@code XrCameraCapabilityCameraModelBD.Buffer}. */
    public static XrCameraCapabilityCameraModelBD.Buffer create(XrCameraCapabilityBaseHeaderBD.Buffer value) {
        return new XrCameraCapabilityCameraModelBD.Buffer(value.address(), __getContainer(value), -1, 0, value.remaining(), value.remaining());
    }

    /**
     * Returns a new {@code XrCameraCapabilityCameraModelBD} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraCapabilityCameraModelBD malloc(MemoryStack stack) {
        return new XrCameraCapabilityCameraModelBD(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrCameraCapabilityCameraModelBD} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraCapabilityCameraModelBD calloc(MemoryStack stack) {
        return new XrCameraCapabilityCameraModelBD(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrCameraCapabilityCameraModelBD.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraCapabilityCameraModelBD.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraCapabilityCameraModelBD.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraCapabilityCameraModelBD.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrCameraCapabilityCameraModelBD.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrCameraCapabilityCameraModelBD.NEXT); }
    /** Unsafe version of {@link #model}. */
    public static int nmodel(long struct) { return memGetInt(struct + XrCameraCapabilityCameraModelBD.MODEL); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrCameraCapabilityCameraModelBD.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrCameraCapabilityCameraModelBD.NEXT, value); }
    /** Unsafe version of {@link #model(int) model}. */
    public static void nmodel(long struct, int value) { memPutInt(struct + XrCameraCapabilityCameraModelBD.MODEL, value); }

    // -----------------------------------

    /** An array of {@link XrCameraCapabilityCameraModelBD} structs. */
    public static class Buffer extends StructBuffer<XrCameraCapabilityCameraModelBD, Buffer> implements NativeResource {

        private static final XrCameraCapabilityCameraModelBD ELEMENT_FACTORY = XrCameraCapabilityCameraModelBD.create(-1L);

        /**
         * Creates a new {@code XrCameraCapabilityCameraModelBD.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrCameraCapabilityCameraModelBD#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrCameraCapabilityCameraModelBD getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrCameraCapabilityCameraModelBD.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void const *")
        public long next() { return XrCameraCapabilityCameraModelBD.nnext(address()); }
        /** @return the value of the {@code model} field. */
        @NativeType("XrCameraModelBD")
        public int model() { return XrCameraCapabilityCameraModelBD.nmodel(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrCameraCapabilityCameraModelBD.Buffer type(@NativeType("XrStructureType") int value) { XrCameraCapabilityCameraModelBD.ntype(address(), value); return this; }
        /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_CAPABILITY_CAMERA_MODEL_BD TYPE_CAMERA_CAPABILITY_CAMERA_MODEL_BD} value to the {@code type} field. */
        public XrCameraCapabilityCameraModelBD.Buffer type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_CAPABILITY_CAMERA_MODEL_BD); }
        /** Sets the specified value to the {@code next} field. */
        public XrCameraCapabilityCameraModelBD.Buffer next(@NativeType("void const *") long value) { XrCameraCapabilityCameraModelBD.nnext(address(), value); return this; }
        /** Sets the specified value to the {@code model} field. */
        public XrCameraCapabilityCameraModelBD.Buffer model(@NativeType("XrCameraModelBD") int value) { XrCameraCapabilityCameraModelBD.nmodel(address(), value); return this; }

    }

}