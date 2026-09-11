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

/**
 * <pre>{@code
 * struct XrCameraCapabilityTypesBD {
 *     XrStructureType type;
 *     void * next;
 *     uint32_t capabilityTypeCapacityInput;
 *     uint32_t capabilityTypeCountOutput;
 *     XrCameraCapabilityTypeBD * capabilityTypes;
 * }}</pre>
 */
public class XrCameraCapabilityTypesBD extends Struct<XrCameraCapabilityTypesBD> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        CAPABILITYTYPECAPACITYINPUT,
        CAPABILITYTYPECOUNTOUTPUT,
        CAPABILITYTYPES;

    static {
        var layout = __struct(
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
        CAPABILITYTYPECAPACITYINPUT = layout.offsetof(2);
        CAPABILITYTYPECOUNTOUTPUT = layout.offsetof(3);
        CAPABILITYTYPES = layout.offsetof(4);
    }

    protected XrCameraCapabilityTypesBD(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrCameraCapabilityTypesBD create(long address, @Nullable ByteBuffer container) {
        return new XrCameraCapabilityTypesBD(address, container);
    }

    /**
     * Creates a {@code XrCameraCapabilityTypesBD} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrCameraCapabilityTypesBD(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code type} field. */
    public @NativeType("XrStructureType") int type() { return ntype(address()); }
    /** @return the value of the {@code next} field. */
    public @NativeType("void *") long next() { return nnext(address()); }
    /** @return the value of the {@code capabilityTypeCapacityInput} field. */
    public @NativeType("uint32_t") int capabilityTypeCapacityInput() { return ncapabilityTypeCapacityInput(address()); }
    /** @return the value of the {@code capabilityTypeCountOutput} field. */
    public @NativeType("uint32_t") int capabilityTypeCountOutput() { return ncapabilityTypeCountOutput(address()); }
    /** @return a {@link IntBuffer} view of the data pointed to by the {@code capabilityTypes} field. */
    public @Nullable @NativeType("XrCameraCapabilityTypeBD *") IntBuffer capabilityTypes() { return ncapabilityTypes(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrCameraCapabilityTypesBD type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_CAPABILITY_TYPES_BD TYPE_CAMERA_CAPABILITY_TYPES_BD} value to the {@code type} field. */
    public XrCameraCapabilityTypesBD type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_CAPABILITY_TYPES_BD); }
    /** Sets the specified value to the {@code next} field. */
    public XrCameraCapabilityTypesBD next(@NativeType("void *") long value) { nnext(address(), value); return this; }
    /** Sets the specified value to the {@code capabilityTypeCapacityInput} field. */
    public XrCameraCapabilityTypesBD capabilityTypeCapacityInput(@NativeType("uint32_t") int value) { ncapabilityTypeCapacityInput(address(), value); return this; }
    /** Sets the specified value to the {@code capabilityTypeCountOutput} field. */
    public XrCameraCapabilityTypesBD capabilityTypeCountOutput(@NativeType("uint32_t") int value) { ncapabilityTypeCountOutput(address(), value); return this; }
    /** Sets the address of the specified {@link IntBuffer} to the {@code capabilityTypes} field. */
    public XrCameraCapabilityTypesBD capabilityTypes(@Nullable @NativeType("XrCameraCapabilityTypeBD *") IntBuffer value) { ncapabilityTypes(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrCameraCapabilityTypesBD set(
        int type,
        long next,
        int capabilityTypeCapacityInput,
        int capabilityTypeCountOutput,
        @Nullable IntBuffer capabilityTypes
    ) {
        type(type);
        next(next);
        capabilityTypeCapacityInput(capabilityTypeCapacityInput);
        capabilityTypeCountOutput(capabilityTypeCountOutput);
        capabilityTypes(capabilityTypes);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrCameraCapabilityTypesBD set(XrCameraCapabilityTypesBD src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrCameraCapabilityTypesBD} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrCameraCapabilityTypesBD malloc() {
        return new XrCameraCapabilityTypesBD(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrCameraCapabilityTypesBD} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrCameraCapabilityTypesBD calloc() {
        return new XrCameraCapabilityTypesBD(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrCameraCapabilityTypesBD} instance allocated with {@link BufferUtils}. */
    public static XrCameraCapabilityTypesBD create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrCameraCapabilityTypesBD(memAddress(container), container);
    }

    /** Returns a new {@code XrCameraCapabilityTypesBD} instance for the specified memory address. */
    public static XrCameraCapabilityTypesBD create(long address) {
        return new XrCameraCapabilityTypesBD(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrCameraCapabilityTypesBD createSafe(long address) {
        return address == NULL ? null : new XrCameraCapabilityTypesBD(address, null);
    }

    /**
     * Returns a new {@link XrCameraCapabilityTypesBD.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraCapabilityTypesBD.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrCameraCapabilityTypesBD.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraCapabilityTypesBD.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraCapabilityTypesBD.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraCapabilityTypesBD.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrCameraCapabilityTypesBD.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrCameraCapabilityTypesBD.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrCameraCapabilityTypesBD.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrCameraCapabilityTypesBD} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraCapabilityTypesBD malloc(MemoryStack stack) {
        return new XrCameraCapabilityTypesBD(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrCameraCapabilityTypesBD} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraCapabilityTypesBD calloc(MemoryStack stack) {
        return new XrCameraCapabilityTypesBD(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrCameraCapabilityTypesBD.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraCapabilityTypesBD.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraCapabilityTypesBD.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraCapabilityTypesBD.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type() type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrCameraCapabilityTypesBD.TYPE); }
    /** Unsafe version of {@link #next() next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrCameraCapabilityTypesBD.NEXT); }
    /** Unsafe version of {@link #capabilityTypeCapacityInput() capabilityTypeCapacityInput}. */
    public static int ncapabilityTypeCapacityInput(long struct) { return memGetInt(struct + XrCameraCapabilityTypesBD.CAPABILITYTYPECAPACITYINPUT); }
    /** Unsafe version of {@link #capabilityTypeCountOutput() capabilityTypeCountOutput}. */
    public static int ncapabilityTypeCountOutput(long struct) { return memGetInt(struct + XrCameraCapabilityTypesBD.CAPABILITYTYPECOUNTOUTPUT); }
    /** Unsafe version of {@link #capabilityTypes() capabilityTypes}. */
    public static @Nullable IntBuffer ncapabilityTypes(long struct) { return memIntBufferSafe(memGetAddress(struct + XrCameraCapabilityTypesBD.CAPABILITYTYPES), ncapabilityTypeCapacityInput(struct)); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrCameraCapabilityTypesBD.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrCameraCapabilityTypesBD.NEXT, value); }
    /** Sets the specified value to the {@code capabilityTypeCapacityInput} field of the specified {@code struct}. */
    public static void ncapabilityTypeCapacityInput(long struct, int value) { memPutInt(struct + XrCameraCapabilityTypesBD.CAPABILITYTYPECAPACITYINPUT, value); }
    /** Unsafe version of {@link #capabilityTypeCountOutput(int) capabilityTypeCountOutput}. */
    public static void ncapabilityTypeCountOutput(long struct, int value) { memPutInt(struct + XrCameraCapabilityTypesBD.CAPABILITYTYPECOUNTOUTPUT, value); }
    /** Unsafe version of {@link #capabilityTypes(IntBuffer) capabilityTypes}. */
    public static void ncapabilityTypes(long struct, @Nullable IntBuffer value) {
        memPutAddress(struct + XrCameraCapabilityTypesBD.CAPABILITYTYPES, memAddressSafe(value));
        if (value != null) {
            ncapabilityTypeCapacityInput(struct, value.remaining());
        }
    }

    // -----------------------------------

    /** An array of {@link XrCameraCapabilityTypesBD} structs. */
    public static class Buffer extends StructBuffer<XrCameraCapabilityTypesBD, Buffer> implements NativeResource {

        private static final XrCameraCapabilityTypesBD ELEMENT_FACTORY = XrCameraCapabilityTypesBD.create(-1L);

        /**
         * Creates a new {@code XrCameraCapabilityTypesBD.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrCameraCapabilityTypesBD#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrCameraCapabilityTypesBD getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        public @NativeType("XrStructureType") int type() { return XrCameraCapabilityTypesBD.ntype(address()); }
        /** @return the value of the {@code next} field. */
        public @NativeType("void *") long next() { return XrCameraCapabilityTypesBD.nnext(address()); }
        /** @return the value of the {@code capabilityTypeCapacityInput} field. */
        public @NativeType("uint32_t") int capabilityTypeCapacityInput() { return XrCameraCapabilityTypesBD.ncapabilityTypeCapacityInput(address()); }
        /** @return the value of the {@code capabilityTypeCountOutput} field. */
        public @NativeType("uint32_t") int capabilityTypeCountOutput() { return XrCameraCapabilityTypesBD.ncapabilityTypeCountOutput(address()); }
        /** @return a {@link IntBuffer} view of the data pointed to by the {@code capabilityTypes} field. */
        public @Nullable @NativeType("XrCameraCapabilityTypeBD *") IntBuffer capabilityTypes() { return XrCameraCapabilityTypesBD.ncapabilityTypes(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrCameraCapabilityTypesBD.Buffer type(@NativeType("XrStructureType") int value) { XrCameraCapabilityTypesBD.ntype(address(), value); return this; }
        /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_CAPABILITY_TYPES_BD TYPE_CAMERA_CAPABILITY_TYPES_BD} value to the {@code type} field. */
        public XrCameraCapabilityTypesBD.Buffer type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_CAPABILITY_TYPES_BD); }
        /** Sets the specified value to the {@code next} field. */
        public XrCameraCapabilityTypesBD.Buffer next(@NativeType("void *") long value) { XrCameraCapabilityTypesBD.nnext(address(), value); return this; }
        /** Sets the specified value to the {@code capabilityTypeCapacityInput} field. */
        public XrCameraCapabilityTypesBD.Buffer capabilityTypeCapacityInput(@NativeType("uint32_t") int value) { XrCameraCapabilityTypesBD.ncapabilityTypeCapacityInput(address(), value); return this; }
        /** Sets the specified value to the {@code capabilityTypeCountOutput} field. */
        public XrCameraCapabilityTypesBD.Buffer capabilityTypeCountOutput(@NativeType("uint32_t") int value) { XrCameraCapabilityTypesBD.ncapabilityTypeCountOutput(address(), value); return this; }
        /** Sets the address of the specified {@link IntBuffer} to the {@code capabilityTypes} field. */
        public XrCameraCapabilityTypesBD.Buffer capabilityTypes(@Nullable @NativeType("XrCameraCapabilityTypeBD *") IntBuffer value) { XrCameraCapabilityTypesBD.ncapabilityTypes(address(), value); return this; }

    }

}