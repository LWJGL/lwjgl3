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
 * struct XrLightEstimationDataSphericalHarmonicsBD {
 *     XrStructureType type;
 *     void const * next;
 *     XrSphericalHarmonicsKindBD kind;
 *     uint32_t coefficientCapacityInput;
 *     uint32_t coefficientCountOutput;
 *     float * coefficients;
 * }}</pre>
 */
public class XrLightEstimationDataSphericalHarmonicsBD extends Struct<XrLightEstimationDataSphericalHarmonicsBD> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        KIND,
        COEFFICIENTCAPACITYINPUT,
        COEFFICIENTCOUNTOUTPUT,
        COEFFICIENTS;

    static {
        Layout layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(4),
            __member(4),
            __member(4),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        NEXT = layout.offsetof(1);
        KIND = layout.offsetof(2);
        COEFFICIENTCAPACITYINPUT = layout.offsetof(3);
        COEFFICIENTCOUNTOUTPUT = layout.offsetof(4);
        COEFFICIENTS = layout.offsetof(5);
    }

    protected XrLightEstimationDataSphericalHarmonicsBD(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrLightEstimationDataSphericalHarmonicsBD create(long address, @Nullable ByteBuffer container) {
        return new XrLightEstimationDataSphericalHarmonicsBD(address, container);
    }

    /**
     * Creates a {@code XrLightEstimationDataSphericalHarmonicsBD} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrLightEstimationDataSphericalHarmonicsBD(ByteBuffer container) {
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
    /** @return the value of the {@code kind} field. */
    @NativeType("XrSphericalHarmonicsKindBD")
    public int kind() { return nkind(address()); }
    /** @return the value of the {@code coefficientCapacityInput} field. */
    @NativeType("uint32_t")
    public int coefficientCapacityInput() { return ncoefficientCapacityInput(address()); }
    /** @return the value of the {@code coefficientCountOutput} field. */
    @NativeType("uint32_t")
    public int coefficientCountOutput() { return ncoefficientCountOutput(address()); }
    /** @return a {@link FloatBuffer} view of the data pointed to by the {@code coefficients} field. */
    @NativeType("float *")
    public @Nullable FloatBuffer coefficients() { return ncoefficients(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrLightEstimationDataSphericalHarmonicsBD type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link BDSpatialLightEstimation#XR_TYPE_LIGHT_ESTIMATION_DATA_SPHERICAL_HARMONICS_BD TYPE_LIGHT_ESTIMATION_DATA_SPHERICAL_HARMONICS_BD} value to the {@code type} field. */
    public XrLightEstimationDataSphericalHarmonicsBD type$Default() { return type(BDSpatialLightEstimation.XR_TYPE_LIGHT_ESTIMATION_DATA_SPHERICAL_HARMONICS_BD); }
    /** Sets the specified value to the {@code next} field. */
    public XrLightEstimationDataSphericalHarmonicsBD next(@NativeType("void const *") long value) { nnext(address(), value); return this; }
    /** Sets the specified value to the {@code kind} field. */
    public XrLightEstimationDataSphericalHarmonicsBD kind(@NativeType("XrSphericalHarmonicsKindBD") int value) { nkind(address(), value); return this; }
    /** Sets the specified value to the {@code coefficientCapacityInput} field. */
    public XrLightEstimationDataSphericalHarmonicsBD coefficientCapacityInput(@NativeType("uint32_t") int value) { ncoefficientCapacityInput(address(), value); return this; }
    /** Sets the specified value to the {@code coefficientCountOutput} field. */
    public XrLightEstimationDataSphericalHarmonicsBD coefficientCountOutput(@NativeType("uint32_t") int value) { ncoefficientCountOutput(address(), value); return this; }
    /** Sets the address of the specified {@link FloatBuffer} to the {@code coefficients} field. */
    public XrLightEstimationDataSphericalHarmonicsBD coefficients(@Nullable @NativeType("float *") FloatBuffer value) { ncoefficients(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrLightEstimationDataSphericalHarmonicsBD set(
        int type,
        long next,
        int kind,
        int coefficientCapacityInput,
        int coefficientCountOutput,
        @Nullable FloatBuffer coefficients
    ) {
        type(type);
        next(next);
        kind(kind);
        coefficientCapacityInput(coefficientCapacityInput);
        coefficientCountOutput(coefficientCountOutput);
        coefficients(coefficients);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrLightEstimationDataSphericalHarmonicsBD set(XrLightEstimationDataSphericalHarmonicsBD src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrLightEstimationDataSphericalHarmonicsBD} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrLightEstimationDataSphericalHarmonicsBD malloc() {
        return new XrLightEstimationDataSphericalHarmonicsBD(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrLightEstimationDataSphericalHarmonicsBD} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrLightEstimationDataSphericalHarmonicsBD calloc() {
        return new XrLightEstimationDataSphericalHarmonicsBD(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrLightEstimationDataSphericalHarmonicsBD} instance allocated with {@link BufferUtils}. */
    public static XrLightEstimationDataSphericalHarmonicsBD create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrLightEstimationDataSphericalHarmonicsBD(memAddress(container), container);
    }

    /** Returns a new {@code XrLightEstimationDataSphericalHarmonicsBD} instance for the specified memory address. */
    public static XrLightEstimationDataSphericalHarmonicsBD create(long address) {
        return new XrLightEstimationDataSphericalHarmonicsBD(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrLightEstimationDataSphericalHarmonicsBD createSafe(long address) {
        return address == NULL ? null : new XrLightEstimationDataSphericalHarmonicsBD(address, null);
    }

    /**
     * Returns a new {@link XrLightEstimationDataSphericalHarmonicsBD.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrLightEstimationDataSphericalHarmonicsBD.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrLightEstimationDataSphericalHarmonicsBD.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrLightEstimationDataSphericalHarmonicsBD.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrLightEstimationDataSphericalHarmonicsBD.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrLightEstimationDataSphericalHarmonicsBD.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrLightEstimationDataSphericalHarmonicsBD.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrLightEstimationDataSphericalHarmonicsBD.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrLightEstimationDataSphericalHarmonicsBD.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrLightEstimationDataSphericalHarmonicsBD} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrLightEstimationDataSphericalHarmonicsBD malloc(MemoryStack stack) {
        return new XrLightEstimationDataSphericalHarmonicsBD(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrLightEstimationDataSphericalHarmonicsBD} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrLightEstimationDataSphericalHarmonicsBD calloc(MemoryStack stack) {
        return new XrLightEstimationDataSphericalHarmonicsBD(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrLightEstimationDataSphericalHarmonicsBD.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrLightEstimationDataSphericalHarmonicsBD.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrLightEstimationDataSphericalHarmonicsBD.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrLightEstimationDataSphericalHarmonicsBD.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrLightEstimationDataSphericalHarmonicsBD.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrLightEstimationDataSphericalHarmonicsBD.NEXT); }
    /** Unsafe version of {@link #kind}. */
    public static int nkind(long struct) { return memGetInt(struct + XrLightEstimationDataSphericalHarmonicsBD.KIND); }
    /** Unsafe version of {@link #coefficientCapacityInput}. */
    public static int ncoefficientCapacityInput(long struct) { return memGetInt(struct + XrLightEstimationDataSphericalHarmonicsBD.COEFFICIENTCAPACITYINPUT); }
    /** Unsafe version of {@link #coefficientCountOutput}. */
    public static int ncoefficientCountOutput(long struct) { return memGetInt(struct + XrLightEstimationDataSphericalHarmonicsBD.COEFFICIENTCOUNTOUTPUT); }
    /** Unsafe version of {@link #coefficients() coefficients}. */
    public static @Nullable FloatBuffer ncoefficients(long struct) { return memFloatBufferSafe(memGetAddress(struct + XrLightEstimationDataSphericalHarmonicsBD.COEFFICIENTS), ncoefficientCapacityInput(struct)); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrLightEstimationDataSphericalHarmonicsBD.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrLightEstimationDataSphericalHarmonicsBD.NEXT, value); }
    /** Unsafe version of {@link #kind(int) kind}. */
    public static void nkind(long struct, int value) { memPutInt(struct + XrLightEstimationDataSphericalHarmonicsBD.KIND, value); }
    /** Sets the specified value to the {@code coefficientCapacityInput} field of the specified {@code struct}. */
    public static void ncoefficientCapacityInput(long struct, int value) { memPutInt(struct + XrLightEstimationDataSphericalHarmonicsBD.COEFFICIENTCAPACITYINPUT, value); }
    /** Unsafe version of {@link #coefficientCountOutput(int) coefficientCountOutput}. */
    public static void ncoefficientCountOutput(long struct, int value) { memPutInt(struct + XrLightEstimationDataSphericalHarmonicsBD.COEFFICIENTCOUNTOUTPUT, value); }
    /** Unsafe version of {@link #coefficients(FloatBuffer) coefficients}. */
    public static void ncoefficients(long struct, @Nullable FloatBuffer value) { memPutAddress(struct + XrLightEstimationDataSphericalHarmonicsBD.COEFFICIENTS, memAddressSafe(value)); if (value != null) { ncoefficientCapacityInput(struct, value.remaining()); } }

    // -----------------------------------

    /** An array of {@link XrLightEstimationDataSphericalHarmonicsBD} structs. */
    public static class Buffer extends StructBuffer<XrLightEstimationDataSphericalHarmonicsBD, Buffer> implements NativeResource {

        private static final XrLightEstimationDataSphericalHarmonicsBD ELEMENT_FACTORY = XrLightEstimationDataSphericalHarmonicsBD.create(-1L);

        /**
         * Creates a new {@code XrLightEstimationDataSphericalHarmonicsBD.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrLightEstimationDataSphericalHarmonicsBD#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrLightEstimationDataSphericalHarmonicsBD getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrLightEstimationDataSphericalHarmonicsBD.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void const *")
        public long next() { return XrLightEstimationDataSphericalHarmonicsBD.nnext(address()); }
        /** @return the value of the {@code kind} field. */
        @NativeType("XrSphericalHarmonicsKindBD")
        public int kind() { return XrLightEstimationDataSphericalHarmonicsBD.nkind(address()); }
        /** @return the value of the {@code coefficientCapacityInput} field. */
        @NativeType("uint32_t")
        public int coefficientCapacityInput() { return XrLightEstimationDataSphericalHarmonicsBD.ncoefficientCapacityInput(address()); }
        /** @return the value of the {@code coefficientCountOutput} field. */
        @NativeType("uint32_t")
        public int coefficientCountOutput() { return XrLightEstimationDataSphericalHarmonicsBD.ncoefficientCountOutput(address()); }
        /** @return a {@link FloatBuffer} view of the data pointed to by the {@code coefficients} field. */
        @NativeType("float *")
        public @Nullable FloatBuffer coefficients() { return XrLightEstimationDataSphericalHarmonicsBD.ncoefficients(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrLightEstimationDataSphericalHarmonicsBD.Buffer type(@NativeType("XrStructureType") int value) { XrLightEstimationDataSphericalHarmonicsBD.ntype(address(), value); return this; }
        /** Sets the {@link BDSpatialLightEstimation#XR_TYPE_LIGHT_ESTIMATION_DATA_SPHERICAL_HARMONICS_BD TYPE_LIGHT_ESTIMATION_DATA_SPHERICAL_HARMONICS_BD} value to the {@code type} field. */
        public XrLightEstimationDataSphericalHarmonicsBD.Buffer type$Default() { return type(BDSpatialLightEstimation.XR_TYPE_LIGHT_ESTIMATION_DATA_SPHERICAL_HARMONICS_BD); }
        /** Sets the specified value to the {@code next} field. */
        public XrLightEstimationDataSphericalHarmonicsBD.Buffer next(@NativeType("void const *") long value) { XrLightEstimationDataSphericalHarmonicsBD.nnext(address(), value); return this; }
        /** Sets the specified value to the {@code kind} field. */
        public XrLightEstimationDataSphericalHarmonicsBD.Buffer kind(@NativeType("XrSphericalHarmonicsKindBD") int value) { XrLightEstimationDataSphericalHarmonicsBD.nkind(address(), value); return this; }
        /** Sets the specified value to the {@code coefficientCapacityInput} field. */
        public XrLightEstimationDataSphericalHarmonicsBD.Buffer coefficientCapacityInput(@NativeType("uint32_t") int value) { XrLightEstimationDataSphericalHarmonicsBD.ncoefficientCapacityInput(address(), value); return this; }
        /** Sets the specified value to the {@code coefficientCountOutput} field. */
        public XrLightEstimationDataSphericalHarmonicsBD.Buffer coefficientCountOutput(@NativeType("uint32_t") int value) { XrLightEstimationDataSphericalHarmonicsBD.ncoefficientCountOutput(address(), value); return this; }
        /** Sets the address of the specified {@link FloatBuffer} to the {@code coefficients} field. */
        public XrLightEstimationDataSphericalHarmonicsBD.Buffer coefficients(@Nullable @NativeType("float *") FloatBuffer value) { XrLightEstimationDataSphericalHarmonicsBD.ncoefficients(address(), value); return this; }

    }

}