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
 * struct XrCameraSupportedCapabilityImageFormatBD {
 *     XrStructureType type;
 *     void * next;
 *     uint32_t formatCapacityInput;
 *     uint32_t formatCountOutput;
 *     XrCameraImageFormatBD * formats;
 * }}</pre>
 */
public class XrCameraSupportedCapabilityImageFormatBD extends Struct<XrCameraSupportedCapabilityImageFormatBD> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        FORMATCAPACITYINPUT,
        FORMATCOUNTOUTPUT,
        FORMATS;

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
        FORMATCAPACITYINPUT = layout.offsetof(2);
        FORMATCOUNTOUTPUT = layout.offsetof(3);
        FORMATS = layout.offsetof(4);
    }

    protected XrCameraSupportedCapabilityImageFormatBD(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrCameraSupportedCapabilityImageFormatBD create(long address, @Nullable ByteBuffer container) {
        return new XrCameraSupportedCapabilityImageFormatBD(address, container);
    }

    /**
     * Creates a {@code XrCameraSupportedCapabilityImageFormatBD} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrCameraSupportedCapabilityImageFormatBD(ByteBuffer container) {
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
    /** @return the value of the {@code formatCapacityInput} field. */
    @NativeType("uint32_t")
    public int formatCapacityInput() { return nformatCapacityInput(address()); }
    /** @return the value of the {@code formatCountOutput} field. */
    @NativeType("uint32_t")
    public int formatCountOutput() { return nformatCountOutput(address()); }
    /** @return a {@link IntBuffer} view of the data pointed to by the {@code formats} field. */
    @NativeType("XrCameraImageFormatBD *")
    public @Nullable IntBuffer formats() { return nformats(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrCameraSupportedCapabilityImageFormatBD type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_SUPPORTED_CAPABILITY_IMAGE_FORMAT_BD TYPE_CAMERA_SUPPORTED_CAPABILITY_IMAGE_FORMAT_BD} value to the {@code type} field. */
    public XrCameraSupportedCapabilityImageFormatBD type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_SUPPORTED_CAPABILITY_IMAGE_FORMAT_BD); }
    /** Sets the specified value to the {@code next} field. */
    public XrCameraSupportedCapabilityImageFormatBD next(@NativeType("void *") long value) { nnext(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrCameraSupportedCapabilityImageFormatBD set(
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
    public XrCameraSupportedCapabilityImageFormatBD set(XrCameraSupportedCapabilityImageFormatBD src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrCameraSupportedCapabilityImageFormatBD} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrCameraSupportedCapabilityImageFormatBD malloc() {
        return new XrCameraSupportedCapabilityImageFormatBD(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrCameraSupportedCapabilityImageFormatBD} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrCameraSupportedCapabilityImageFormatBD calloc() {
        return new XrCameraSupportedCapabilityImageFormatBD(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrCameraSupportedCapabilityImageFormatBD} instance allocated with {@link BufferUtils}. */
    public static XrCameraSupportedCapabilityImageFormatBD create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrCameraSupportedCapabilityImageFormatBD(memAddress(container), container);
    }

    /** Returns a new {@code XrCameraSupportedCapabilityImageFormatBD} instance for the specified memory address. */
    public static XrCameraSupportedCapabilityImageFormatBD create(long address) {
        return new XrCameraSupportedCapabilityImageFormatBD(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrCameraSupportedCapabilityImageFormatBD createSafe(long address) {
        return address == NULL ? null : new XrCameraSupportedCapabilityImageFormatBD(address, null);
    }

    /** Downcasts the specified {@code XrCameraSupportedCapabilityBaseHeaderBD} instance to {@code XrCameraSupportedCapabilityImageFormatBD}. */
    public static XrCameraSupportedCapabilityImageFormatBD create(XrCameraSupportedCapabilityBaseHeaderBD value) {
        return new XrCameraSupportedCapabilityImageFormatBD(value.address(), __getContainer(value));
    }

    /**
     * Returns a new {@link XrCameraSupportedCapabilityImageFormatBD.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraSupportedCapabilityImageFormatBD.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrCameraSupportedCapabilityImageFormatBD.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraSupportedCapabilityImageFormatBD.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraSupportedCapabilityImageFormatBD.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraSupportedCapabilityImageFormatBD.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrCameraSupportedCapabilityImageFormatBD.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrCameraSupportedCapabilityImageFormatBD.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrCameraSupportedCapabilityImageFormatBD.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /** Downcasts the specified {@code XrCameraSupportedCapabilityBaseHeaderBD.Buffer} instance to {@code XrCameraSupportedCapabilityImageFormatBD.Buffer}. */
    public static XrCameraSupportedCapabilityImageFormatBD.Buffer create(XrCameraSupportedCapabilityBaseHeaderBD.Buffer value) {
        return new XrCameraSupportedCapabilityImageFormatBD.Buffer(value.address(), __getContainer(value), -1, 0, value.remaining(), value.remaining());
    }

    /**
     * Returns a new {@code XrCameraSupportedCapabilityImageFormatBD} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraSupportedCapabilityImageFormatBD malloc(MemoryStack stack) {
        return new XrCameraSupportedCapabilityImageFormatBD(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrCameraSupportedCapabilityImageFormatBD} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraSupportedCapabilityImageFormatBD calloc(MemoryStack stack) {
        return new XrCameraSupportedCapabilityImageFormatBD(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrCameraSupportedCapabilityImageFormatBD.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraSupportedCapabilityImageFormatBD.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraSupportedCapabilityImageFormatBD.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraSupportedCapabilityImageFormatBD.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrCameraSupportedCapabilityImageFormatBD.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrCameraSupportedCapabilityImageFormatBD.NEXT); }
    /** Unsafe version of {@link #formatCapacityInput}. */
    public static int nformatCapacityInput(long struct) { return memGetInt(struct + XrCameraSupportedCapabilityImageFormatBD.FORMATCAPACITYINPUT); }
    /** Unsafe version of {@link #formatCountOutput}. */
    public static int nformatCountOutput(long struct) { return memGetInt(struct + XrCameraSupportedCapabilityImageFormatBD.FORMATCOUNTOUTPUT); }
    /** Unsafe version of {@link #formats() formats}. */
    public static @Nullable IntBuffer nformats(long struct) { return memIntBufferSafe(memGetAddress(struct + XrCameraSupportedCapabilityImageFormatBD.FORMATS), nformatCapacityInput(struct)); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrCameraSupportedCapabilityImageFormatBD.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrCameraSupportedCapabilityImageFormatBD.NEXT, value); }

    // -----------------------------------

    /** An array of {@link XrCameraSupportedCapabilityImageFormatBD} structs. */
    public static class Buffer extends StructBuffer<XrCameraSupportedCapabilityImageFormatBD, Buffer> implements NativeResource {

        private static final XrCameraSupportedCapabilityImageFormatBD ELEMENT_FACTORY = XrCameraSupportedCapabilityImageFormatBD.create(-1L);

        /**
         * Creates a new {@code XrCameraSupportedCapabilityImageFormatBD.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrCameraSupportedCapabilityImageFormatBD#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrCameraSupportedCapabilityImageFormatBD getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrCameraSupportedCapabilityImageFormatBD.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void *")
        public long next() { return XrCameraSupportedCapabilityImageFormatBD.nnext(address()); }
        /** @return the value of the {@code formatCapacityInput} field. */
        @NativeType("uint32_t")
        public int formatCapacityInput() { return XrCameraSupportedCapabilityImageFormatBD.nformatCapacityInput(address()); }
        /** @return the value of the {@code formatCountOutput} field. */
        @NativeType("uint32_t")
        public int formatCountOutput() { return XrCameraSupportedCapabilityImageFormatBD.nformatCountOutput(address()); }
        /** @return a {@link IntBuffer} view of the data pointed to by the {@code formats} field. */
        @NativeType("XrCameraImageFormatBD *")
        public @Nullable IntBuffer formats() { return XrCameraSupportedCapabilityImageFormatBD.nformats(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrCameraSupportedCapabilityImageFormatBD.Buffer type(@NativeType("XrStructureType") int value) { XrCameraSupportedCapabilityImageFormatBD.ntype(address(), value); return this; }
        /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_SUPPORTED_CAPABILITY_IMAGE_FORMAT_BD TYPE_CAMERA_SUPPORTED_CAPABILITY_IMAGE_FORMAT_BD} value to the {@code type} field. */
        public XrCameraSupportedCapabilityImageFormatBD.Buffer type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_SUPPORTED_CAPABILITY_IMAGE_FORMAT_BD); }
        /** Sets the specified value to the {@code next} field. */
        public XrCameraSupportedCapabilityImageFormatBD.Buffer next(@NativeType("void *") long value) { XrCameraSupportedCapabilityImageFormatBD.nnext(address(), value); return this; }

    }

}