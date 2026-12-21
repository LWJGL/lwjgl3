/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.vulkan;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;

import static org.lwjgl.system.MemoryUtil.*;

/**
 * <pre>{@code
 * struct VkCooperativeVectorPropertiesEXT {
 *     VkStructureType sType;
 *     void * pNext;
 *     VkComponentTypeKHR inputType;
 *     VkComponentTypeKHR inputInterpretation;
 *     VkComponentTypeKHR matrixInterpretation;
 *     VkComponentTypeKHR biasInterpretation;
 *     VkComponentTypeKHR resultType;
 *     VkBool32 transpose;
 * }}</pre>
 */
public class VkCooperativeVectorPropertiesEXT extends Struct<VkCooperativeVectorPropertiesEXT> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        STYPE,
        PNEXT,
        INPUTTYPE,
        INPUTINTERPRETATION,
        MATRIXINTERPRETATION,
        BIASINTERPRETATION,
        RESULTTYPE,
        TRANSPOSE;

    static {
        var layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        STYPE = layout.offsetof(0);
        PNEXT = layout.offsetof(1);
        INPUTTYPE = layout.offsetof(2);
        INPUTINTERPRETATION = layout.offsetof(3);
        MATRIXINTERPRETATION = layout.offsetof(4);
        BIASINTERPRETATION = layout.offsetof(5);
        RESULTTYPE = layout.offsetof(6);
        TRANSPOSE = layout.offsetof(7);
    }

    protected VkCooperativeVectorPropertiesEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected VkCooperativeVectorPropertiesEXT create(long address, @Nullable ByteBuffer container) {
        return new VkCooperativeVectorPropertiesEXT(address, container);
    }

    /**
     * Creates a {@code VkCooperativeVectorPropertiesEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public VkCooperativeVectorPropertiesEXT(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code sType} field. */
    public @NativeType("VkStructureType") int sType() { return nsType(address()); }
    /** @return the value of the {@code pNext} field. */
    public @NativeType("void *") long pNext() { return npNext(address()); }
    /** @return the value of the {@code inputType} field. */
    public @NativeType("VkComponentTypeKHR") int inputType() { return ninputType(address()); }
    /** @return the value of the {@code inputInterpretation} field. */
    public @NativeType("VkComponentTypeKHR") int inputInterpretation() { return ninputInterpretation(address()); }
    /** @return the value of the {@code matrixInterpretation} field. */
    public @NativeType("VkComponentTypeKHR") int matrixInterpretation() { return nmatrixInterpretation(address()); }
    /** @return the value of the {@code biasInterpretation} field. */
    public @NativeType("VkComponentTypeKHR") int biasInterpretation() { return nbiasInterpretation(address()); }
    /** @return the value of the {@code resultType} field. */
    public @NativeType("VkComponentTypeKHR") int resultType() { return nresultType(address()); }
    /** @return the value of the {@code transpose} field. */
    public @NativeType("VkBool32") boolean transpose() { return ntranspose(address()) != 0; }

    /** Sets the specified value to the {@code sType} field. */
    public VkCooperativeVectorPropertiesEXT sType(@NativeType("VkStructureType") int value) { nsType(address(), value); return this; }
    /** Sets the {@link EXTCooperativeVector#VK_STRUCTURE_TYPE_COOPERATIVE_VECTOR_PROPERTIES_EXT STRUCTURE_TYPE_COOPERATIVE_VECTOR_PROPERTIES_EXT} value to the {@code sType} field. */
    public VkCooperativeVectorPropertiesEXT sType$Default() { return sType(EXTCooperativeVector.VK_STRUCTURE_TYPE_COOPERATIVE_VECTOR_PROPERTIES_EXT); }
    /** Sets the specified value to the {@code pNext} field. */
    public VkCooperativeVectorPropertiesEXT pNext(@NativeType("void *") long value) { npNext(address(), value); return this; }
    /** Sets the specified value to the {@code inputType} field. */
    public VkCooperativeVectorPropertiesEXT inputType(@NativeType("VkComponentTypeKHR") int value) { ninputType(address(), value); return this; }
    /** Sets the specified value to the {@code inputInterpretation} field. */
    public VkCooperativeVectorPropertiesEXT inputInterpretation(@NativeType("VkComponentTypeKHR") int value) { ninputInterpretation(address(), value); return this; }
    /** Sets the specified value to the {@code matrixInterpretation} field. */
    public VkCooperativeVectorPropertiesEXT matrixInterpretation(@NativeType("VkComponentTypeKHR") int value) { nmatrixInterpretation(address(), value); return this; }
    /** Sets the specified value to the {@code biasInterpretation} field. */
    public VkCooperativeVectorPropertiesEXT biasInterpretation(@NativeType("VkComponentTypeKHR") int value) { nbiasInterpretation(address(), value); return this; }
    /** Sets the specified value to the {@code resultType} field. */
    public VkCooperativeVectorPropertiesEXT resultType(@NativeType("VkComponentTypeKHR") int value) { nresultType(address(), value); return this; }
    /** Sets the specified value to the {@code transpose} field. */
    public VkCooperativeVectorPropertiesEXT transpose(@NativeType("VkBool32") boolean value) { ntranspose(address(), value ? 1 : 0); return this; }

    /** Initializes this struct with the specified values. */
    public VkCooperativeVectorPropertiesEXT set(
        int sType,
        long pNext,
        int inputType,
        int inputInterpretation,
        int matrixInterpretation,
        int biasInterpretation,
        int resultType,
        boolean transpose
    ) {
        sType(sType);
        pNext(pNext);
        inputType(inputType);
        inputInterpretation(inputInterpretation);
        matrixInterpretation(matrixInterpretation);
        biasInterpretation(biasInterpretation);
        resultType(resultType);
        transpose(transpose);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public VkCooperativeVectorPropertiesEXT set(VkCooperativeVectorPropertiesEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code VkCooperativeVectorPropertiesEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static VkCooperativeVectorPropertiesEXT malloc() {
        return new VkCooperativeVectorPropertiesEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code VkCooperativeVectorPropertiesEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static VkCooperativeVectorPropertiesEXT calloc() {
        return new VkCooperativeVectorPropertiesEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code VkCooperativeVectorPropertiesEXT} instance allocated with {@link BufferUtils}. */
    public static VkCooperativeVectorPropertiesEXT create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new VkCooperativeVectorPropertiesEXT(memAddress(container), container);
    }

    /** Returns a new {@code VkCooperativeVectorPropertiesEXT} instance for the specified memory address. */
    public static VkCooperativeVectorPropertiesEXT create(long address) {
        return new VkCooperativeVectorPropertiesEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable VkCooperativeVectorPropertiesEXT createSafe(long address) {
        return address == NULL ? null : new VkCooperativeVectorPropertiesEXT(address, null);
    }

    /**
     * Returns a new {@link VkCooperativeVectorPropertiesEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkCooperativeVectorPropertiesEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link VkCooperativeVectorPropertiesEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkCooperativeVectorPropertiesEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkCooperativeVectorPropertiesEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static VkCooperativeVectorPropertiesEXT.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link VkCooperativeVectorPropertiesEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static VkCooperativeVectorPropertiesEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static VkCooperativeVectorPropertiesEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code VkCooperativeVectorPropertiesEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static VkCooperativeVectorPropertiesEXT malloc(MemoryStack stack) {
        return new VkCooperativeVectorPropertiesEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code VkCooperativeVectorPropertiesEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static VkCooperativeVectorPropertiesEXT calloc(MemoryStack stack) {
        return new VkCooperativeVectorPropertiesEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link VkCooperativeVectorPropertiesEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkCooperativeVectorPropertiesEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkCooperativeVectorPropertiesEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkCooperativeVectorPropertiesEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #sType() sType}. */
    public static int nsType(long struct) { return memGetInt(struct + VkCooperativeVectorPropertiesEXT.STYPE); }
    /** Unsafe version of {@link #pNext() pNext}. */
    public static long npNext(long struct) { return memGetAddress(struct + VkCooperativeVectorPropertiesEXT.PNEXT); }
    /** Unsafe version of {@link #inputType() inputType}. */
    public static int ninputType(long struct) { return memGetInt(struct + VkCooperativeVectorPropertiesEXT.INPUTTYPE); }
    /** Unsafe version of {@link #inputInterpretation() inputInterpretation}. */
    public static int ninputInterpretation(long struct) { return memGetInt(struct + VkCooperativeVectorPropertiesEXT.INPUTINTERPRETATION); }
    /** Unsafe version of {@link #matrixInterpretation() matrixInterpretation}. */
    public static int nmatrixInterpretation(long struct) { return memGetInt(struct + VkCooperativeVectorPropertiesEXT.MATRIXINTERPRETATION); }
    /** Unsafe version of {@link #biasInterpretation() biasInterpretation}. */
    public static int nbiasInterpretation(long struct) { return memGetInt(struct + VkCooperativeVectorPropertiesEXT.BIASINTERPRETATION); }
    /** Unsafe version of {@link #resultType() resultType}. */
    public static int nresultType(long struct) { return memGetInt(struct + VkCooperativeVectorPropertiesEXT.RESULTTYPE); }
    /** Unsafe version of {@link #transpose() transpose}. */
    public static int ntranspose(long struct) { return memGetInt(struct + VkCooperativeVectorPropertiesEXT.TRANSPOSE); }

    /** Unsafe version of {@link #sType(int) sType}. */
    public static void nsType(long struct, int value) { memPutInt(struct + VkCooperativeVectorPropertiesEXT.STYPE, value); }
    /** Unsafe version of {@link #pNext(long) pNext}. */
    public static void npNext(long struct, long value) { memPutAddress(struct + VkCooperativeVectorPropertiesEXT.PNEXT, value); }
    /** Unsafe version of {@link #inputType(int) inputType}. */
    public static void ninputType(long struct, int value) { memPutInt(struct + VkCooperativeVectorPropertiesEXT.INPUTTYPE, value); }
    /** Unsafe version of {@link #inputInterpretation(int) inputInterpretation}. */
    public static void ninputInterpretation(long struct, int value) { memPutInt(struct + VkCooperativeVectorPropertiesEXT.INPUTINTERPRETATION, value); }
    /** Unsafe version of {@link #matrixInterpretation(int) matrixInterpretation}. */
    public static void nmatrixInterpretation(long struct, int value) { memPutInt(struct + VkCooperativeVectorPropertiesEXT.MATRIXINTERPRETATION, value); }
    /** Unsafe version of {@link #biasInterpretation(int) biasInterpretation}. */
    public static void nbiasInterpretation(long struct, int value) { memPutInt(struct + VkCooperativeVectorPropertiesEXT.BIASINTERPRETATION, value); }
    /** Unsafe version of {@link #resultType(int) resultType}. */
    public static void nresultType(long struct, int value) { memPutInt(struct + VkCooperativeVectorPropertiesEXT.RESULTTYPE, value); }
    /** Unsafe version of {@link #transpose(boolean) transpose}. */
    public static void ntranspose(long struct, int value) { memPutInt(struct + VkCooperativeVectorPropertiesEXT.TRANSPOSE, value); }

    // -----------------------------------

    /** An array of {@link VkCooperativeVectorPropertiesEXT} structs. */
    public static class Buffer extends StructBuffer<VkCooperativeVectorPropertiesEXT, Buffer> implements NativeResource {

        private static final VkCooperativeVectorPropertiesEXT ELEMENT_FACTORY = VkCooperativeVectorPropertiesEXT.create(-1L);

        /**
         * Creates a new {@code VkCooperativeVectorPropertiesEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link VkCooperativeVectorPropertiesEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected VkCooperativeVectorPropertiesEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code sType} field. */
        public @NativeType("VkStructureType") int sType() { return VkCooperativeVectorPropertiesEXT.nsType(address()); }
        /** @return the value of the {@code pNext} field. */
        public @NativeType("void *") long pNext() { return VkCooperativeVectorPropertiesEXT.npNext(address()); }
        /** @return the value of the {@code inputType} field. */
        public @NativeType("VkComponentTypeKHR") int inputType() { return VkCooperativeVectorPropertiesEXT.ninputType(address()); }
        /** @return the value of the {@code inputInterpretation} field. */
        public @NativeType("VkComponentTypeKHR") int inputInterpretation() { return VkCooperativeVectorPropertiesEXT.ninputInterpretation(address()); }
        /** @return the value of the {@code matrixInterpretation} field. */
        public @NativeType("VkComponentTypeKHR") int matrixInterpretation() { return VkCooperativeVectorPropertiesEXT.nmatrixInterpretation(address()); }
        /** @return the value of the {@code biasInterpretation} field. */
        public @NativeType("VkComponentTypeKHR") int biasInterpretation() { return VkCooperativeVectorPropertiesEXT.nbiasInterpretation(address()); }
        /** @return the value of the {@code resultType} field. */
        public @NativeType("VkComponentTypeKHR") int resultType() { return VkCooperativeVectorPropertiesEXT.nresultType(address()); }
        /** @return the value of the {@code transpose} field. */
        public @NativeType("VkBool32") boolean transpose() { return VkCooperativeVectorPropertiesEXT.ntranspose(address()) != 0; }

        /** Sets the specified value to the {@code sType} field. */
        public VkCooperativeVectorPropertiesEXT.Buffer sType(@NativeType("VkStructureType") int value) { VkCooperativeVectorPropertiesEXT.nsType(address(), value); return this; }
        /** Sets the {@link EXTCooperativeVector#VK_STRUCTURE_TYPE_COOPERATIVE_VECTOR_PROPERTIES_EXT STRUCTURE_TYPE_COOPERATIVE_VECTOR_PROPERTIES_EXT} value to the {@code sType} field. */
        public VkCooperativeVectorPropertiesEXT.Buffer sType$Default() { return sType(EXTCooperativeVector.VK_STRUCTURE_TYPE_COOPERATIVE_VECTOR_PROPERTIES_EXT); }
        /** Sets the specified value to the {@code pNext} field. */
        public VkCooperativeVectorPropertiesEXT.Buffer pNext(@NativeType("void *") long value) { VkCooperativeVectorPropertiesEXT.npNext(address(), value); return this; }
        /** Sets the specified value to the {@code inputType} field. */
        public VkCooperativeVectorPropertiesEXT.Buffer inputType(@NativeType("VkComponentTypeKHR") int value) { VkCooperativeVectorPropertiesEXT.ninputType(address(), value); return this; }
        /** Sets the specified value to the {@code inputInterpretation} field. */
        public VkCooperativeVectorPropertiesEXT.Buffer inputInterpretation(@NativeType("VkComponentTypeKHR") int value) { VkCooperativeVectorPropertiesEXT.ninputInterpretation(address(), value); return this; }
        /** Sets the specified value to the {@code matrixInterpretation} field. */
        public VkCooperativeVectorPropertiesEXT.Buffer matrixInterpretation(@NativeType("VkComponentTypeKHR") int value) { VkCooperativeVectorPropertiesEXT.nmatrixInterpretation(address(), value); return this; }
        /** Sets the specified value to the {@code biasInterpretation} field. */
        public VkCooperativeVectorPropertiesEXT.Buffer biasInterpretation(@NativeType("VkComponentTypeKHR") int value) { VkCooperativeVectorPropertiesEXT.nbiasInterpretation(address(), value); return this; }
        /** Sets the specified value to the {@code resultType} field. */
        public VkCooperativeVectorPropertiesEXT.Buffer resultType(@NativeType("VkComponentTypeKHR") int value) { VkCooperativeVectorPropertiesEXT.nresultType(address(), value); return this; }
        /** Sets the specified value to the {@code transpose} field. */
        public VkCooperativeVectorPropertiesEXT.Buffer transpose(@NativeType("VkBool32") boolean value) { VkCooperativeVectorPropertiesEXT.ntranspose(address(), value ? 1 : 0); return this; }

    }

}