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
 * struct XrCameraPropertyTypesBD {
 *     XrStructureType type;
 *     void * next;
 *     uint32_t propertyTypeCapacityInput;
 *     uint32_t propertyTypeCountOutput;
 *     XrCameraPropertyTypeBD * propertyTypes;
 * }}</pre>
 */
public class XrCameraPropertyTypesBD extends Struct<XrCameraPropertyTypesBD> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        PROPERTYTYPECAPACITYINPUT,
        PROPERTYTYPECOUNTOUTPUT,
        PROPERTYTYPES;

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
        PROPERTYTYPECAPACITYINPUT = layout.offsetof(2);
        PROPERTYTYPECOUNTOUTPUT = layout.offsetof(3);
        PROPERTYTYPES = layout.offsetof(4);
    }

    protected XrCameraPropertyTypesBD(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrCameraPropertyTypesBD create(long address, @Nullable ByteBuffer container) {
        return new XrCameraPropertyTypesBD(address, container);
    }

    /**
     * Creates a {@code XrCameraPropertyTypesBD} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrCameraPropertyTypesBD(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code type} field. */
    public @NativeType("XrStructureType") int type() { return ntype(address()); }
    /** @return the value of the {@code next} field. */
    public @NativeType("void *") long next() { return nnext(address()); }
    /** @return the value of the {@code propertyTypeCapacityInput} field. */
    public @NativeType("uint32_t") int propertyTypeCapacityInput() { return npropertyTypeCapacityInput(address()); }
    /** @return the value of the {@code propertyTypeCountOutput} field. */
    public @NativeType("uint32_t") int propertyTypeCountOutput() { return npropertyTypeCountOutput(address()); }
    /** @return a {@link IntBuffer} view of the data pointed to by the {@code propertyTypes} field. */
    public @Nullable @NativeType("XrCameraPropertyTypeBD *") IntBuffer propertyTypes() { return npropertyTypes(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrCameraPropertyTypesBD type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_PROPERTY_TYPES_BD TYPE_CAMERA_PROPERTY_TYPES_BD} value to the {@code type} field. */
    public XrCameraPropertyTypesBD type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_PROPERTY_TYPES_BD); }
    /** Sets the specified value to the {@code next} field. */
    public XrCameraPropertyTypesBD next(@NativeType("void *") long value) { nnext(address(), value); return this; }
    /** Sets the specified value to the {@code propertyTypeCapacityInput} field. */
    public XrCameraPropertyTypesBD propertyTypeCapacityInput(@NativeType("uint32_t") int value) { npropertyTypeCapacityInput(address(), value); return this; }
    /** Sets the specified value to the {@code propertyTypeCountOutput} field. */
    public XrCameraPropertyTypesBD propertyTypeCountOutput(@NativeType("uint32_t") int value) { npropertyTypeCountOutput(address(), value); return this; }
    /** Sets the address of the specified {@link IntBuffer} to the {@code propertyTypes} field. */
    public XrCameraPropertyTypesBD propertyTypes(@Nullable @NativeType("XrCameraPropertyTypeBD *") IntBuffer value) { npropertyTypes(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrCameraPropertyTypesBD set(
        int type,
        long next,
        int propertyTypeCapacityInput,
        int propertyTypeCountOutput,
        @Nullable IntBuffer propertyTypes
    ) {
        type(type);
        next(next);
        propertyTypeCapacityInput(propertyTypeCapacityInput);
        propertyTypeCountOutput(propertyTypeCountOutput);
        propertyTypes(propertyTypes);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrCameraPropertyTypesBD set(XrCameraPropertyTypesBD src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrCameraPropertyTypesBD} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrCameraPropertyTypesBD malloc() {
        return new XrCameraPropertyTypesBD(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrCameraPropertyTypesBD} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrCameraPropertyTypesBD calloc() {
        return new XrCameraPropertyTypesBD(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrCameraPropertyTypesBD} instance allocated with {@link BufferUtils}. */
    public static XrCameraPropertyTypesBD create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrCameraPropertyTypesBD(memAddress(container), container);
    }

    /** Returns a new {@code XrCameraPropertyTypesBD} instance for the specified memory address. */
    public static XrCameraPropertyTypesBD create(long address) {
        return new XrCameraPropertyTypesBD(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrCameraPropertyTypesBD createSafe(long address) {
        return address == NULL ? null : new XrCameraPropertyTypesBD(address, null);
    }

    /**
     * Returns a new {@link XrCameraPropertyTypesBD.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraPropertyTypesBD.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrCameraPropertyTypesBD.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraPropertyTypesBD.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraPropertyTypesBD.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraPropertyTypesBD.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrCameraPropertyTypesBD.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrCameraPropertyTypesBD.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrCameraPropertyTypesBD.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrCameraPropertyTypesBD} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraPropertyTypesBD malloc(MemoryStack stack) {
        return new XrCameraPropertyTypesBD(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrCameraPropertyTypesBD} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraPropertyTypesBD calloc(MemoryStack stack) {
        return new XrCameraPropertyTypesBD(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrCameraPropertyTypesBD.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraPropertyTypesBD.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraPropertyTypesBD.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraPropertyTypesBD.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type() type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrCameraPropertyTypesBD.TYPE); }
    /** Unsafe version of {@link #next() next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrCameraPropertyTypesBD.NEXT); }
    /** Unsafe version of {@link #propertyTypeCapacityInput() propertyTypeCapacityInput}. */
    public static int npropertyTypeCapacityInput(long struct) { return memGetInt(struct + XrCameraPropertyTypesBD.PROPERTYTYPECAPACITYINPUT); }
    /** Unsafe version of {@link #propertyTypeCountOutput() propertyTypeCountOutput}. */
    public static int npropertyTypeCountOutput(long struct) { return memGetInt(struct + XrCameraPropertyTypesBD.PROPERTYTYPECOUNTOUTPUT); }
    /** Unsafe version of {@link #propertyTypes() propertyTypes}. */
    public static @Nullable IntBuffer npropertyTypes(long struct) { return memIntBufferSafe(memGetAddress(struct + XrCameraPropertyTypesBD.PROPERTYTYPES), npropertyTypeCapacityInput(struct)); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrCameraPropertyTypesBD.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrCameraPropertyTypesBD.NEXT, value); }
    /** Sets the specified value to the {@code propertyTypeCapacityInput} field of the specified {@code struct}. */
    public static void npropertyTypeCapacityInput(long struct, int value) { memPutInt(struct + XrCameraPropertyTypesBD.PROPERTYTYPECAPACITYINPUT, value); }
    /** Unsafe version of {@link #propertyTypeCountOutput(int) propertyTypeCountOutput}. */
    public static void npropertyTypeCountOutput(long struct, int value) { memPutInt(struct + XrCameraPropertyTypesBD.PROPERTYTYPECOUNTOUTPUT, value); }
    /** Unsafe version of {@link #propertyTypes(IntBuffer) propertyTypes}. */
    public static void npropertyTypes(long struct, @Nullable IntBuffer value) {
        memPutAddress(struct + XrCameraPropertyTypesBD.PROPERTYTYPES, memAddressSafe(value));
        if (value != null) {
            npropertyTypeCapacityInput(struct, value.remaining());
        }
    }

    // -----------------------------------

    /** An array of {@link XrCameraPropertyTypesBD} structs. */
    public static class Buffer extends StructBuffer<XrCameraPropertyTypesBD, Buffer> implements NativeResource {

        private static final XrCameraPropertyTypesBD ELEMENT_FACTORY = XrCameraPropertyTypesBD.create(-1L);

        /**
         * Creates a new {@code XrCameraPropertyTypesBD.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrCameraPropertyTypesBD#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrCameraPropertyTypesBD getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        public @NativeType("XrStructureType") int type() { return XrCameraPropertyTypesBD.ntype(address()); }
        /** @return the value of the {@code next} field. */
        public @NativeType("void *") long next() { return XrCameraPropertyTypesBD.nnext(address()); }
        /** @return the value of the {@code propertyTypeCapacityInput} field. */
        public @NativeType("uint32_t") int propertyTypeCapacityInput() { return XrCameraPropertyTypesBD.npropertyTypeCapacityInput(address()); }
        /** @return the value of the {@code propertyTypeCountOutput} field. */
        public @NativeType("uint32_t") int propertyTypeCountOutput() { return XrCameraPropertyTypesBD.npropertyTypeCountOutput(address()); }
        /** @return a {@link IntBuffer} view of the data pointed to by the {@code propertyTypes} field. */
        public @Nullable @NativeType("XrCameraPropertyTypeBD *") IntBuffer propertyTypes() { return XrCameraPropertyTypesBD.npropertyTypes(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrCameraPropertyTypesBD.Buffer type(@NativeType("XrStructureType") int value) { XrCameraPropertyTypesBD.ntype(address(), value); return this; }
        /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_PROPERTY_TYPES_BD TYPE_CAMERA_PROPERTY_TYPES_BD} value to the {@code type} field. */
        public XrCameraPropertyTypesBD.Buffer type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_PROPERTY_TYPES_BD); }
        /** Sets the specified value to the {@code next} field. */
        public XrCameraPropertyTypesBD.Buffer next(@NativeType("void *") long value) { XrCameraPropertyTypesBD.nnext(address(), value); return this; }
        /** Sets the specified value to the {@code propertyTypeCapacityInput} field. */
        public XrCameraPropertyTypesBD.Buffer propertyTypeCapacityInput(@NativeType("uint32_t") int value) { XrCameraPropertyTypesBD.npropertyTypeCapacityInput(address(), value); return this; }
        /** Sets the specified value to the {@code propertyTypeCountOutput} field. */
        public XrCameraPropertyTypesBD.Buffer propertyTypeCountOutput(@NativeType("uint32_t") int value) { XrCameraPropertyTypesBD.npropertyTypeCountOutput(address(), value); return this; }
        /** Sets the address of the specified {@link IntBuffer} to the {@code propertyTypes} field. */
        public XrCameraPropertyTypesBD.Buffer propertyTypes(@Nullable @NativeType("XrCameraPropertyTypeBD *") IntBuffer value) { XrCameraPropertyTypesBD.npropertyTypes(address(), value); return this; }

    }

}