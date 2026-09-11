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
 * struct VkCooperativeMatrixProperties2EXT {
 *     VkStructureType sType;
 *     void * pNext;
 *     uint32_t MGranularity;
 *     uint32_t NGranularity;
 *     uint32_t KGranularity;
 *     VkComponentTypeKHR AType;
 *     VkComponentTypeKHR BType;
 *     VkComponentTypeKHR CType;
 *     VkComponentTypeKHR ResultType;
 * }}</pre>
 */
public class VkCooperativeMatrixProperties2EXT extends Struct<VkCooperativeMatrixProperties2EXT> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        STYPE,
        PNEXT,
        MGRANULARITY,
        NGRANULARITY,
        KGRANULARITY,
        ATYPE,
        BTYPE,
        CTYPE,
        RESULTTYPE;

    static {
        var layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(4),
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
        MGRANULARITY = layout.offsetof(2);
        NGRANULARITY = layout.offsetof(3);
        KGRANULARITY = layout.offsetof(4);
        ATYPE = layout.offsetof(5);
        BTYPE = layout.offsetof(6);
        CTYPE = layout.offsetof(7);
        RESULTTYPE = layout.offsetof(8);
    }

    protected VkCooperativeMatrixProperties2EXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected VkCooperativeMatrixProperties2EXT create(long address, @Nullable ByteBuffer container) {
        return new VkCooperativeMatrixProperties2EXT(address, container);
    }

    /**
     * Creates a {@code VkCooperativeMatrixProperties2EXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public VkCooperativeMatrixProperties2EXT(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code sType} field. */
    public @NativeType("VkStructureType") int sType() { return nsType(address()); }
    /** @return the value of the {@code pNext} field. */
    public @NativeType("void *") long pNext() { return npNext(address()); }
    /** @return the value of the {@code MGranularity} field. */
    public @NativeType("uint32_t") int MGranularity() { return nMGranularity(address()); }
    /** @return the value of the {@code NGranularity} field. */
    public @NativeType("uint32_t") int NGranularity() { return nNGranularity(address()); }
    /** @return the value of the {@code KGranularity} field. */
    public @NativeType("uint32_t") int KGranularity() { return nKGranularity(address()); }
    /** @return the value of the {@code AType} field. */
    public @NativeType("VkComponentTypeKHR") int AType() { return nAType(address()); }
    /** @return the value of the {@code BType} field. */
    public @NativeType("VkComponentTypeKHR") int BType() { return nBType(address()); }
    /** @return the value of the {@code CType} field. */
    public @NativeType("VkComponentTypeKHR") int CType() { return nCType(address()); }
    /** @return the value of the {@code ResultType} field. */
    public @NativeType("VkComponentTypeKHR") int ResultType() { return nResultType(address()); }

    /** Sets the specified value to the {@code sType} field. */
    public VkCooperativeMatrixProperties2EXT sType(@NativeType("VkStructureType") int value) { nsType(address(), value); return this; }
    /** Sets the {@link EXTCooperativeMatrixMaintenance1#VK_STRUCTURE_TYPE_COOPERATIVE_MATRIX_PROPERTIES_2_EXT STRUCTURE_TYPE_COOPERATIVE_MATRIX_PROPERTIES_2_EXT} value to the {@code sType} field. */
    public VkCooperativeMatrixProperties2EXT sType$Default() { return sType(EXTCooperativeMatrixMaintenance1.VK_STRUCTURE_TYPE_COOPERATIVE_MATRIX_PROPERTIES_2_EXT); }
    /** Sets the specified value to the {@code pNext} field. */
    public VkCooperativeMatrixProperties2EXT pNext(@NativeType("void *") long value) { npNext(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public VkCooperativeMatrixProperties2EXT set(
        int sType,
        long pNext
    ) {
        sType(sType);
        pNext(pNext);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public VkCooperativeMatrixProperties2EXT set(VkCooperativeMatrixProperties2EXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code VkCooperativeMatrixProperties2EXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static VkCooperativeMatrixProperties2EXT malloc() {
        return new VkCooperativeMatrixProperties2EXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code VkCooperativeMatrixProperties2EXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static VkCooperativeMatrixProperties2EXT calloc() {
        return new VkCooperativeMatrixProperties2EXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code VkCooperativeMatrixProperties2EXT} instance allocated with {@link BufferUtils}. */
    public static VkCooperativeMatrixProperties2EXT create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new VkCooperativeMatrixProperties2EXT(memAddress(container), container);
    }

    /** Returns a new {@code VkCooperativeMatrixProperties2EXT} instance for the specified memory address. */
    public static VkCooperativeMatrixProperties2EXT create(long address) {
        return new VkCooperativeMatrixProperties2EXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable VkCooperativeMatrixProperties2EXT createSafe(long address) {
        return address == NULL ? null : new VkCooperativeMatrixProperties2EXT(address, null);
    }

    /**
     * Returns a new {@link VkCooperativeMatrixProperties2EXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkCooperativeMatrixProperties2EXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link VkCooperativeMatrixProperties2EXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkCooperativeMatrixProperties2EXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkCooperativeMatrixProperties2EXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static VkCooperativeMatrixProperties2EXT.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link VkCooperativeMatrixProperties2EXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static VkCooperativeMatrixProperties2EXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static VkCooperativeMatrixProperties2EXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code VkCooperativeMatrixProperties2EXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static VkCooperativeMatrixProperties2EXT malloc(MemoryStack stack) {
        return new VkCooperativeMatrixProperties2EXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code VkCooperativeMatrixProperties2EXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static VkCooperativeMatrixProperties2EXT calloc(MemoryStack stack) {
        return new VkCooperativeMatrixProperties2EXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link VkCooperativeMatrixProperties2EXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkCooperativeMatrixProperties2EXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkCooperativeMatrixProperties2EXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkCooperativeMatrixProperties2EXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #sType() sType}. */
    public static int nsType(long struct) { return memGetInt(struct + VkCooperativeMatrixProperties2EXT.STYPE); }
    /** Unsafe version of {@link #pNext() pNext}. */
    public static long npNext(long struct) { return memGetAddress(struct + VkCooperativeMatrixProperties2EXT.PNEXT); }
    /** Unsafe version of {@link #MGranularity() MGranularity}. */
    public static int nMGranularity(long struct) { return memGetInt(struct + VkCooperativeMatrixProperties2EXT.MGRANULARITY); }
    /** Unsafe version of {@link #NGranularity() NGranularity}. */
    public static int nNGranularity(long struct) { return memGetInt(struct + VkCooperativeMatrixProperties2EXT.NGRANULARITY); }
    /** Unsafe version of {@link #KGranularity() KGranularity}. */
    public static int nKGranularity(long struct) { return memGetInt(struct + VkCooperativeMatrixProperties2EXT.KGRANULARITY); }
    /** Unsafe version of {@link #AType() AType}. */
    public static int nAType(long struct) { return memGetInt(struct + VkCooperativeMatrixProperties2EXT.ATYPE); }
    /** Unsafe version of {@link #BType() BType}. */
    public static int nBType(long struct) { return memGetInt(struct + VkCooperativeMatrixProperties2EXT.BTYPE); }
    /** Unsafe version of {@link #CType() CType}. */
    public static int nCType(long struct) { return memGetInt(struct + VkCooperativeMatrixProperties2EXT.CTYPE); }
    /** Unsafe version of {@link #ResultType() ResultType}. */
    public static int nResultType(long struct) { return memGetInt(struct + VkCooperativeMatrixProperties2EXT.RESULTTYPE); }

    /** Unsafe version of {@link #sType(int) sType}. */
    public static void nsType(long struct, int value) { memPutInt(struct + VkCooperativeMatrixProperties2EXT.STYPE, value); }
    /** Unsafe version of {@link #pNext(long) pNext}. */
    public static void npNext(long struct, long value) { memPutAddress(struct + VkCooperativeMatrixProperties2EXT.PNEXT, value); }

    // -----------------------------------

    /** An array of {@link VkCooperativeMatrixProperties2EXT} structs. */
    public static class Buffer extends StructBuffer<VkCooperativeMatrixProperties2EXT, Buffer> implements NativeResource {

        private static final VkCooperativeMatrixProperties2EXT ELEMENT_FACTORY = VkCooperativeMatrixProperties2EXT.create(-1L);

        /**
         * Creates a new {@code VkCooperativeMatrixProperties2EXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link VkCooperativeMatrixProperties2EXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected VkCooperativeMatrixProperties2EXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code sType} field. */
        public @NativeType("VkStructureType") int sType() { return VkCooperativeMatrixProperties2EXT.nsType(address()); }
        /** @return the value of the {@code pNext} field. */
        public @NativeType("void *") long pNext() { return VkCooperativeMatrixProperties2EXT.npNext(address()); }
        /** @return the value of the {@code MGranularity} field. */
        public @NativeType("uint32_t") int MGranularity() { return VkCooperativeMatrixProperties2EXT.nMGranularity(address()); }
        /** @return the value of the {@code NGranularity} field. */
        public @NativeType("uint32_t") int NGranularity() { return VkCooperativeMatrixProperties2EXT.nNGranularity(address()); }
        /** @return the value of the {@code KGranularity} field. */
        public @NativeType("uint32_t") int KGranularity() { return VkCooperativeMatrixProperties2EXT.nKGranularity(address()); }
        /** @return the value of the {@code AType} field. */
        public @NativeType("VkComponentTypeKHR") int AType() { return VkCooperativeMatrixProperties2EXT.nAType(address()); }
        /** @return the value of the {@code BType} field. */
        public @NativeType("VkComponentTypeKHR") int BType() { return VkCooperativeMatrixProperties2EXT.nBType(address()); }
        /** @return the value of the {@code CType} field. */
        public @NativeType("VkComponentTypeKHR") int CType() { return VkCooperativeMatrixProperties2EXT.nCType(address()); }
        /** @return the value of the {@code ResultType} field. */
        public @NativeType("VkComponentTypeKHR") int ResultType() { return VkCooperativeMatrixProperties2EXT.nResultType(address()); }

        /** Sets the specified value to the {@code sType} field. */
        public VkCooperativeMatrixProperties2EXT.Buffer sType(@NativeType("VkStructureType") int value) { VkCooperativeMatrixProperties2EXT.nsType(address(), value); return this; }
        /** Sets the {@link EXTCooperativeMatrixMaintenance1#VK_STRUCTURE_TYPE_COOPERATIVE_MATRIX_PROPERTIES_2_EXT STRUCTURE_TYPE_COOPERATIVE_MATRIX_PROPERTIES_2_EXT} value to the {@code sType} field. */
        public VkCooperativeMatrixProperties2EXT.Buffer sType$Default() { return sType(EXTCooperativeMatrixMaintenance1.VK_STRUCTURE_TYPE_COOPERATIVE_MATRIX_PROPERTIES_2_EXT); }
        /** Sets the specified value to the {@code pNext} field. */
        public VkCooperativeMatrixProperties2EXT.Buffer pNext(@NativeType("void *") long value) { VkCooperativeMatrixProperties2EXT.npNext(address(), value); return this; }

    }

}