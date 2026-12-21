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
 * <pre><code>
 * struct VkConvertCooperativeVectorMatrixInfoNV {
 *     VkStructureType sType;
 *     void const * pNext;
 *     size_t srcSize;
 *     {@link VkDeviceOrHostAddressConstKHR VkDeviceOrHostAddressConstKHR} srcData;
 *     size_t * pDstSize;
 *     {@link VkDeviceOrHostAddressKHR VkDeviceOrHostAddressKHR} dstData;
 *     VkComponentTypeKHR srcComponentType;
 *     VkComponentTypeKHR dstComponentType;
 *     uint32_t numRows;
 *     uint32_t numColumns;
 *     VkCooperativeVectorMatrixLayoutEXT srcLayout;
 *     size_t srcStride;
 *     VkCooperativeVectorMatrixLayoutEXT dstLayout;
 *     size_t dstStride;
 * }</code></pre>
 */
public class VkConvertCooperativeVectorMatrixInfoNV extends VkConvertCooperativeVectorMatrixInfoEXT {

    protected VkConvertCooperativeVectorMatrixInfoNV(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected VkConvertCooperativeVectorMatrixInfoNV create(long address, @Nullable ByteBuffer container) {
        return new VkConvertCooperativeVectorMatrixInfoNV(address, container);
    }

    /**
     * Creates a {@code VkConvertCooperativeVectorMatrixInfoNV} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public VkConvertCooperativeVectorMatrixInfoNV(ByteBuffer container) {
        super(container);
    }

    /** Sets the specified value to the {@code sType} field. */
    @Override
    public VkConvertCooperativeVectorMatrixInfoNV sType(@NativeType("VkStructureType") int value) { nsType(address(), value); return this; }
    /** Sets the {@link EXTCooperativeVector#VK_STRUCTURE_TYPE_CONVERT_COOPERATIVE_VECTOR_MATRIX_INFO_EXT STRUCTURE_TYPE_CONVERT_COOPERATIVE_VECTOR_MATRIX_INFO_EXT} value to the {@code sType} field. */
    @Override
    public VkConvertCooperativeVectorMatrixInfoNV sType$Default() { return sType(EXTCooperativeVector.VK_STRUCTURE_TYPE_CONVERT_COOPERATIVE_VECTOR_MATRIX_INFO_EXT); }
    /** Sets the specified value to the {@code pNext} field. */
    @Override
    public VkConvertCooperativeVectorMatrixInfoNV pNext(@NativeType("void const *") long value) { npNext(address(), value); return this; }
    /** Sets the specified value to the {@code srcSize} field. */
    @Override
    public VkConvertCooperativeVectorMatrixInfoNV srcSize(@NativeType("size_t") long value) { nsrcSize(address(), value); return this; }
    /** Copies the specified {@link VkDeviceOrHostAddressConstKHR} to the {@code srcData} field. */
    @Override
    public VkConvertCooperativeVectorMatrixInfoNV srcData(VkDeviceOrHostAddressConstKHR value) { nsrcData(address(), value); return this; }
    /** Passes the {@code srcData} field to the specified {@link java.util.function.Consumer Consumer}. */
    @Override
    public VkConvertCooperativeVectorMatrixInfoNV srcData(java.util.function.Consumer<VkDeviceOrHostAddressConstKHR> consumer) { consumer.accept(srcData()); return this; }
    /** Sets the address of the specified {@link PointerBuffer} to the {@code pDstSize} field. */
    @Override
    public VkConvertCooperativeVectorMatrixInfoNV pDstSize(@Nullable @NativeType("size_t *") PointerBuffer value) { npDstSize(address(), value); return this; }
    /** Copies the specified {@link VkDeviceOrHostAddressKHR} to the {@code dstData} field. */
    @Override
    public VkConvertCooperativeVectorMatrixInfoNV dstData(VkDeviceOrHostAddressKHR value) { ndstData(address(), value); return this; }
    /** Passes the {@code dstData} field to the specified {@link java.util.function.Consumer Consumer}. */
    @Override
    public VkConvertCooperativeVectorMatrixInfoNV dstData(java.util.function.Consumer<VkDeviceOrHostAddressKHR> consumer) { consumer.accept(dstData()); return this; }
    /** Sets the specified value to the {@code srcComponentType} field. */
    @Override
    public VkConvertCooperativeVectorMatrixInfoNV srcComponentType(@NativeType("VkComponentTypeKHR") int value) { nsrcComponentType(address(), value); return this; }
    /** Sets the specified value to the {@code dstComponentType} field. */
    @Override
    public VkConvertCooperativeVectorMatrixInfoNV dstComponentType(@NativeType("VkComponentTypeKHR") int value) { ndstComponentType(address(), value); return this; }
    /** Sets the specified value to the {@code numRows} field. */
    @Override
    public VkConvertCooperativeVectorMatrixInfoNV numRows(@NativeType("uint32_t") int value) { nnumRows(address(), value); return this; }
    /** Sets the specified value to the {@code numColumns} field. */
    @Override
    public VkConvertCooperativeVectorMatrixInfoNV numColumns(@NativeType("uint32_t") int value) { nnumColumns(address(), value); return this; }
    /** Sets the specified value to the {@code srcLayout} field. */
    @Override
    public VkConvertCooperativeVectorMatrixInfoNV srcLayout(@NativeType("VkCooperativeVectorMatrixLayoutEXT") int value) { nsrcLayout(address(), value); return this; }
    /** Sets the specified value to the {@code srcStride} field. */
    @Override
    public VkConvertCooperativeVectorMatrixInfoNV srcStride(@NativeType("size_t") long value) { nsrcStride(address(), value); return this; }
    /** Sets the specified value to the {@code dstLayout} field. */
    @Override
    public VkConvertCooperativeVectorMatrixInfoNV dstLayout(@NativeType("VkCooperativeVectorMatrixLayoutEXT") int value) { ndstLayout(address(), value); return this; }
    /** Sets the specified value to the {@code dstStride} field. */
    @Override
    public VkConvertCooperativeVectorMatrixInfoNV dstStride(@NativeType("size_t") long value) { ndstStride(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    @Override
    public VkConvertCooperativeVectorMatrixInfoNV set(
        int sType,
        long pNext,
        long srcSize,
        VkDeviceOrHostAddressConstKHR srcData,
        @Nullable PointerBuffer pDstSize,
        VkDeviceOrHostAddressKHR dstData,
        int srcComponentType,
        int dstComponentType,
        int numRows,
        int numColumns,
        int srcLayout,
        long srcStride,
        int dstLayout,
        long dstStride
    ) {
        sType(sType);
        pNext(pNext);
        srcSize(srcSize);
        srcData(srcData);
        pDstSize(pDstSize);
        dstData(dstData);
        srcComponentType(srcComponentType);
        dstComponentType(dstComponentType);
        numRows(numRows);
        numColumns(numColumns);
        srcLayout(srcLayout);
        srcStride(srcStride);
        dstLayout(dstLayout);
        dstStride(dstStride);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public VkConvertCooperativeVectorMatrixInfoNV set(VkConvertCooperativeVectorMatrixInfoNV src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code VkConvertCooperativeVectorMatrixInfoNV} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static VkConvertCooperativeVectorMatrixInfoNV malloc() {
        return new VkConvertCooperativeVectorMatrixInfoNV(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code VkConvertCooperativeVectorMatrixInfoNV} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static VkConvertCooperativeVectorMatrixInfoNV calloc() {
        return new VkConvertCooperativeVectorMatrixInfoNV(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code VkConvertCooperativeVectorMatrixInfoNV} instance allocated with {@link BufferUtils}. */
    public static VkConvertCooperativeVectorMatrixInfoNV create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new VkConvertCooperativeVectorMatrixInfoNV(memAddress(container), container);
    }

    /** Returns a new {@code VkConvertCooperativeVectorMatrixInfoNV} instance for the specified memory address. */
    public static VkConvertCooperativeVectorMatrixInfoNV create(long address) {
        return new VkConvertCooperativeVectorMatrixInfoNV(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable VkConvertCooperativeVectorMatrixInfoNV createSafe(long address) {
        return address == NULL ? null : new VkConvertCooperativeVectorMatrixInfoNV(address, null);
    }

    /**
     * Returns a new {@link VkConvertCooperativeVectorMatrixInfoNV.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkConvertCooperativeVectorMatrixInfoNV.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link VkConvertCooperativeVectorMatrixInfoNV.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkConvertCooperativeVectorMatrixInfoNV.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkConvertCooperativeVectorMatrixInfoNV.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static VkConvertCooperativeVectorMatrixInfoNV.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link VkConvertCooperativeVectorMatrixInfoNV.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static VkConvertCooperativeVectorMatrixInfoNV.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static VkConvertCooperativeVectorMatrixInfoNV.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code VkConvertCooperativeVectorMatrixInfoNV} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static VkConvertCooperativeVectorMatrixInfoNV malloc(MemoryStack stack) {
        return new VkConvertCooperativeVectorMatrixInfoNV(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code VkConvertCooperativeVectorMatrixInfoNV} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static VkConvertCooperativeVectorMatrixInfoNV calloc(MemoryStack stack) {
        return new VkConvertCooperativeVectorMatrixInfoNV(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link VkConvertCooperativeVectorMatrixInfoNV.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkConvertCooperativeVectorMatrixInfoNV.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkConvertCooperativeVectorMatrixInfoNV.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkConvertCooperativeVectorMatrixInfoNV.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** An array of {@link VkConvertCooperativeVectorMatrixInfoNV} structs. */
    public static class Buffer extends VkConvertCooperativeVectorMatrixInfoEXT.Buffer {

        private static final VkConvertCooperativeVectorMatrixInfoNV ELEMENT_FACTORY = VkConvertCooperativeVectorMatrixInfoNV.create(-1L);

        /**
         * Creates a new {@code VkConvertCooperativeVectorMatrixInfoNV.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link VkConvertCooperativeVectorMatrixInfoNV#SIZEOF}, and its mark will be undefined.</p>
         *
         * <p>The created buffer instance holds a strong reference to the container object.</p>
         */
        public Buffer(ByteBuffer container) {
            super(container);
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
        protected VkConvertCooperativeVectorMatrixInfoNV getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** Sets the specified value to the {@code sType} field. */
        @Override
        public VkConvertCooperativeVectorMatrixInfoNV.Buffer sType(@NativeType("VkStructureType") int value) { VkConvertCooperativeVectorMatrixInfoNV.nsType(address(), value); return this; }
        /** Sets the {@link EXTCooperativeVector#VK_STRUCTURE_TYPE_CONVERT_COOPERATIVE_VECTOR_MATRIX_INFO_EXT STRUCTURE_TYPE_CONVERT_COOPERATIVE_VECTOR_MATRIX_INFO_EXT} value to the {@code sType} field. */
        @Override
        public VkConvertCooperativeVectorMatrixInfoNV.Buffer sType$Default() { return sType(EXTCooperativeVector.VK_STRUCTURE_TYPE_CONVERT_COOPERATIVE_VECTOR_MATRIX_INFO_EXT); }
        /** Sets the specified value to the {@code pNext} field. */
        @Override
        public VkConvertCooperativeVectorMatrixInfoNV.Buffer pNext(@NativeType("void const *") long value) { VkConvertCooperativeVectorMatrixInfoNV.npNext(address(), value); return this; }
        /** Sets the specified value to the {@code srcSize} field. */
        @Override
        public VkConvertCooperativeVectorMatrixInfoNV.Buffer srcSize(@NativeType("size_t") long value) { VkConvertCooperativeVectorMatrixInfoNV.nsrcSize(address(), value); return this; }
        /** Copies the specified {@link VkDeviceOrHostAddressConstKHR} to the {@code srcData} field. */
        @Override
        public VkConvertCooperativeVectorMatrixInfoNV.Buffer srcData(VkDeviceOrHostAddressConstKHR value) { VkConvertCooperativeVectorMatrixInfoNV.nsrcData(address(), value); return this; }
        /** Passes the {@code srcData} field to the specified {@link java.util.function.Consumer Consumer}. */
        @Override
        public VkConvertCooperativeVectorMatrixInfoNV.Buffer srcData(java.util.function.Consumer<VkDeviceOrHostAddressConstKHR> consumer) { consumer.accept(srcData()); return this; }
        /** Sets the address of the specified {@link PointerBuffer} to the {@code pDstSize} field. */
        @Override
        public VkConvertCooperativeVectorMatrixInfoNV.Buffer pDstSize(@Nullable @NativeType("size_t *") PointerBuffer value) { VkConvertCooperativeVectorMatrixInfoNV.npDstSize(address(), value); return this; }
        /** Copies the specified {@link VkDeviceOrHostAddressKHR} to the {@code dstData} field. */
        @Override
        public VkConvertCooperativeVectorMatrixInfoNV.Buffer dstData(VkDeviceOrHostAddressKHR value) { VkConvertCooperativeVectorMatrixInfoNV.ndstData(address(), value); return this; }
        /** Passes the {@code dstData} field to the specified {@link java.util.function.Consumer Consumer}. */
        @Override
        public VkConvertCooperativeVectorMatrixInfoNV.Buffer dstData(java.util.function.Consumer<VkDeviceOrHostAddressKHR> consumer) { consumer.accept(dstData()); return this; }
        /** Sets the specified value to the {@code srcComponentType} field. */
        @Override
        public VkConvertCooperativeVectorMatrixInfoNV.Buffer srcComponentType(@NativeType("VkComponentTypeKHR") int value) { VkConvertCooperativeVectorMatrixInfoNV.nsrcComponentType(address(), value); return this; }
        /** Sets the specified value to the {@code dstComponentType} field. */
        @Override
        public VkConvertCooperativeVectorMatrixInfoNV.Buffer dstComponentType(@NativeType("VkComponentTypeKHR") int value) { VkConvertCooperativeVectorMatrixInfoNV.ndstComponentType(address(), value); return this; }
        /** Sets the specified value to the {@code numRows} field. */
        @Override
        public VkConvertCooperativeVectorMatrixInfoNV.Buffer numRows(@NativeType("uint32_t") int value) { VkConvertCooperativeVectorMatrixInfoNV.nnumRows(address(), value); return this; }
        /** Sets the specified value to the {@code numColumns} field. */
        @Override
        public VkConvertCooperativeVectorMatrixInfoNV.Buffer numColumns(@NativeType("uint32_t") int value) { VkConvertCooperativeVectorMatrixInfoNV.nnumColumns(address(), value); return this; }
        /** Sets the specified value to the {@code srcLayout} field. */
        @Override
        public VkConvertCooperativeVectorMatrixInfoNV.Buffer srcLayout(@NativeType("VkCooperativeVectorMatrixLayoutEXT") int value) { VkConvertCooperativeVectorMatrixInfoNV.nsrcLayout(address(), value); return this; }
        /** Sets the specified value to the {@code srcStride} field. */
        @Override
        public VkConvertCooperativeVectorMatrixInfoNV.Buffer srcStride(@NativeType("size_t") long value) { VkConvertCooperativeVectorMatrixInfoNV.nsrcStride(address(), value); return this; }
        /** Sets the specified value to the {@code dstLayout} field. */
        @Override
        public VkConvertCooperativeVectorMatrixInfoNV.Buffer dstLayout(@NativeType("VkCooperativeVectorMatrixLayoutEXT") int value) { VkConvertCooperativeVectorMatrixInfoNV.ndstLayout(address(), value); return this; }
        /** Sets the specified value to the {@code dstStride} field. */
        @Override
        public VkConvertCooperativeVectorMatrixInfoNV.Buffer dstStride(@NativeType("size_t") long value) { VkConvertCooperativeVectorMatrixInfoNV.ndstStride(address(), value); return this; }

    }

}