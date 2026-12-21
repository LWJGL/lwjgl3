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
 * struct VkConvertCooperativeVectorMatrixInfoEXT {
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
public class VkConvertCooperativeVectorMatrixInfoEXT extends Struct<VkConvertCooperativeVectorMatrixInfoEXT> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        STYPE,
        PNEXT,
        SRCSIZE,
        SRCDATA,
        PDSTSIZE,
        DSTDATA,
        SRCCOMPONENTTYPE,
        DSTCOMPONENTTYPE,
        NUMROWS,
        NUMCOLUMNS,
        SRCLAYOUT,
        SRCSTRIDE,
        DSTLAYOUT,
        DSTSTRIDE;

    static {
        VkDeviceOrHostAddressConstKHR.createSafe(NULL);
        VkDeviceOrHostAddressKHR.createSafe(NULL);

        var layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(VkDeviceOrHostAddressConstKHR.SIZEOF, VkDeviceOrHostAddressConstKHR.ALIGNOF),
            __member(POINTER_SIZE),
            __member(VkDeviceOrHostAddressKHR.SIZEOF, VkDeviceOrHostAddressKHR.ALIGNOF),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(POINTER_SIZE),
            __member(4),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        STYPE = layout.offsetof(0);
        PNEXT = layout.offsetof(1);
        SRCSIZE = layout.offsetof(2);
        SRCDATA = layout.offsetof(3);
        PDSTSIZE = layout.offsetof(4);
        DSTDATA = layout.offsetof(5);
        SRCCOMPONENTTYPE = layout.offsetof(6);
        DSTCOMPONENTTYPE = layout.offsetof(7);
        NUMROWS = layout.offsetof(8);
        NUMCOLUMNS = layout.offsetof(9);
        SRCLAYOUT = layout.offsetof(10);
        SRCSTRIDE = layout.offsetof(11);
        DSTLAYOUT = layout.offsetof(12);
        DSTSTRIDE = layout.offsetof(13);
    }

    protected VkConvertCooperativeVectorMatrixInfoEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected VkConvertCooperativeVectorMatrixInfoEXT create(long address, @Nullable ByteBuffer container) {
        return new VkConvertCooperativeVectorMatrixInfoEXT(address, container);
    }

    /**
     * Creates a {@code VkConvertCooperativeVectorMatrixInfoEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public VkConvertCooperativeVectorMatrixInfoEXT(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code sType} field. */
    public @NativeType("VkStructureType") int sType() { return nsType(address()); }
    /** @return the value of the {@code pNext} field. */
    public @NativeType("void const *") long pNext() { return npNext(address()); }
    /** @return the value of the {@code srcSize} field. */
    public @NativeType("size_t") long srcSize() { return nsrcSize(address()); }
    /** @return a {@link VkDeviceOrHostAddressConstKHR} view of the {@code srcData} field. */
    public VkDeviceOrHostAddressConstKHR srcData() { return nsrcData(address()); }
    /** @return a {@link PointerBuffer} view of the data pointed to by the {@code pDstSize} field. */
    public @Nullable @NativeType("size_t *") PointerBuffer pDstSize(int capacity) { return npDstSize(address(), capacity); }
    /** @return a {@link VkDeviceOrHostAddressKHR} view of the {@code dstData} field. */
    public VkDeviceOrHostAddressKHR dstData() { return ndstData(address()); }
    /** @return the value of the {@code srcComponentType} field. */
    public @NativeType("VkComponentTypeKHR") int srcComponentType() { return nsrcComponentType(address()); }
    /** @return the value of the {@code dstComponentType} field. */
    public @NativeType("VkComponentTypeKHR") int dstComponentType() { return ndstComponentType(address()); }
    /** @return the value of the {@code numRows} field. */
    public @NativeType("uint32_t") int numRows() { return nnumRows(address()); }
    /** @return the value of the {@code numColumns} field. */
    public @NativeType("uint32_t") int numColumns() { return nnumColumns(address()); }
    /** @return the value of the {@code srcLayout} field. */
    public @NativeType("VkCooperativeVectorMatrixLayoutEXT") int srcLayout() { return nsrcLayout(address()); }
    /** @return the value of the {@code srcStride} field. */
    public @NativeType("size_t") long srcStride() { return nsrcStride(address()); }
    /** @return the value of the {@code dstLayout} field. */
    public @NativeType("VkCooperativeVectorMatrixLayoutEXT") int dstLayout() { return ndstLayout(address()); }
    /** @return the value of the {@code dstStride} field. */
    public @NativeType("size_t") long dstStride() { return ndstStride(address()); }

    /** Sets the specified value to the {@code sType} field. */
    public VkConvertCooperativeVectorMatrixInfoEXT sType(@NativeType("VkStructureType") int value) { nsType(address(), value); return this; }
    /** Sets the {@link EXTCooperativeVector#VK_STRUCTURE_TYPE_CONVERT_COOPERATIVE_VECTOR_MATRIX_INFO_EXT STRUCTURE_TYPE_CONVERT_COOPERATIVE_VECTOR_MATRIX_INFO_EXT} value to the {@code sType} field. */
    public VkConvertCooperativeVectorMatrixInfoEXT sType$Default() { return sType(EXTCooperativeVector.VK_STRUCTURE_TYPE_CONVERT_COOPERATIVE_VECTOR_MATRIX_INFO_EXT); }
    /** Sets the specified value to the {@code pNext} field. */
    public VkConvertCooperativeVectorMatrixInfoEXT pNext(@NativeType("void const *") long value) { npNext(address(), value); return this; }
    /** Sets the specified value to the {@code srcSize} field. */
    public VkConvertCooperativeVectorMatrixInfoEXT srcSize(@NativeType("size_t") long value) { nsrcSize(address(), value); return this; }
    /** Copies the specified {@link VkDeviceOrHostAddressConstKHR} to the {@code srcData} field. */
    public VkConvertCooperativeVectorMatrixInfoEXT srcData(VkDeviceOrHostAddressConstKHR value) { nsrcData(address(), value); return this; }
    /** Passes the {@code srcData} field to the specified {@link java.util.function.Consumer Consumer}. */
    public VkConvertCooperativeVectorMatrixInfoEXT srcData(java.util.function.Consumer<VkDeviceOrHostAddressConstKHR> consumer) { consumer.accept(srcData()); return this; }
    /** Sets the address of the specified {@link PointerBuffer} to the {@code pDstSize} field. */
    public VkConvertCooperativeVectorMatrixInfoEXT pDstSize(@Nullable @NativeType("size_t *") PointerBuffer value) { npDstSize(address(), value); return this; }
    /** Copies the specified {@link VkDeviceOrHostAddressKHR} to the {@code dstData} field. */
    public VkConvertCooperativeVectorMatrixInfoEXT dstData(VkDeviceOrHostAddressKHR value) { ndstData(address(), value); return this; }
    /** Passes the {@code dstData} field to the specified {@link java.util.function.Consumer Consumer}. */
    public VkConvertCooperativeVectorMatrixInfoEXT dstData(java.util.function.Consumer<VkDeviceOrHostAddressKHR> consumer) { consumer.accept(dstData()); return this; }
    /** Sets the specified value to the {@code srcComponentType} field. */
    public VkConvertCooperativeVectorMatrixInfoEXT srcComponentType(@NativeType("VkComponentTypeKHR") int value) { nsrcComponentType(address(), value); return this; }
    /** Sets the specified value to the {@code dstComponentType} field. */
    public VkConvertCooperativeVectorMatrixInfoEXT dstComponentType(@NativeType("VkComponentTypeKHR") int value) { ndstComponentType(address(), value); return this; }
    /** Sets the specified value to the {@code numRows} field. */
    public VkConvertCooperativeVectorMatrixInfoEXT numRows(@NativeType("uint32_t") int value) { nnumRows(address(), value); return this; }
    /** Sets the specified value to the {@code numColumns} field. */
    public VkConvertCooperativeVectorMatrixInfoEXT numColumns(@NativeType("uint32_t") int value) { nnumColumns(address(), value); return this; }
    /** Sets the specified value to the {@code srcLayout} field. */
    public VkConvertCooperativeVectorMatrixInfoEXT srcLayout(@NativeType("VkCooperativeVectorMatrixLayoutEXT") int value) { nsrcLayout(address(), value); return this; }
    /** Sets the specified value to the {@code srcStride} field. */
    public VkConvertCooperativeVectorMatrixInfoEXT srcStride(@NativeType("size_t") long value) { nsrcStride(address(), value); return this; }
    /** Sets the specified value to the {@code dstLayout} field. */
    public VkConvertCooperativeVectorMatrixInfoEXT dstLayout(@NativeType("VkCooperativeVectorMatrixLayoutEXT") int value) { ndstLayout(address(), value); return this; }
    /** Sets the specified value to the {@code dstStride} field. */
    public VkConvertCooperativeVectorMatrixInfoEXT dstStride(@NativeType("size_t") long value) { ndstStride(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public VkConvertCooperativeVectorMatrixInfoEXT set(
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
    public VkConvertCooperativeVectorMatrixInfoEXT set(VkConvertCooperativeVectorMatrixInfoEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code VkConvertCooperativeVectorMatrixInfoEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static VkConvertCooperativeVectorMatrixInfoEXT malloc() {
        return new VkConvertCooperativeVectorMatrixInfoEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code VkConvertCooperativeVectorMatrixInfoEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static VkConvertCooperativeVectorMatrixInfoEXT calloc() {
        return new VkConvertCooperativeVectorMatrixInfoEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code VkConvertCooperativeVectorMatrixInfoEXT} instance allocated with {@link BufferUtils}. */
    public static VkConvertCooperativeVectorMatrixInfoEXT create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new VkConvertCooperativeVectorMatrixInfoEXT(memAddress(container), container);
    }

    /** Returns a new {@code VkConvertCooperativeVectorMatrixInfoEXT} instance for the specified memory address. */
    public static VkConvertCooperativeVectorMatrixInfoEXT create(long address) {
        return new VkConvertCooperativeVectorMatrixInfoEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable VkConvertCooperativeVectorMatrixInfoEXT createSafe(long address) {
        return address == NULL ? null : new VkConvertCooperativeVectorMatrixInfoEXT(address, null);
    }

    /**
     * Returns a new {@link VkConvertCooperativeVectorMatrixInfoEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkConvertCooperativeVectorMatrixInfoEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link VkConvertCooperativeVectorMatrixInfoEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkConvertCooperativeVectorMatrixInfoEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkConvertCooperativeVectorMatrixInfoEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static VkConvertCooperativeVectorMatrixInfoEXT.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link VkConvertCooperativeVectorMatrixInfoEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static VkConvertCooperativeVectorMatrixInfoEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static VkConvertCooperativeVectorMatrixInfoEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code VkConvertCooperativeVectorMatrixInfoEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static VkConvertCooperativeVectorMatrixInfoEXT malloc(MemoryStack stack) {
        return new VkConvertCooperativeVectorMatrixInfoEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code VkConvertCooperativeVectorMatrixInfoEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static VkConvertCooperativeVectorMatrixInfoEXT calloc(MemoryStack stack) {
        return new VkConvertCooperativeVectorMatrixInfoEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link VkConvertCooperativeVectorMatrixInfoEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkConvertCooperativeVectorMatrixInfoEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkConvertCooperativeVectorMatrixInfoEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkConvertCooperativeVectorMatrixInfoEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #sType() sType}. */
    public static int nsType(long struct) { return memGetInt(struct + VkConvertCooperativeVectorMatrixInfoEXT.STYPE); }
    /** Unsafe version of {@link #pNext() pNext}. */
    public static long npNext(long struct) { return memGetAddress(struct + VkConvertCooperativeVectorMatrixInfoEXT.PNEXT); }
    /** Unsafe version of {@link #srcSize() srcSize}. */
    public static long nsrcSize(long struct) { return memGetAddress(struct + VkConvertCooperativeVectorMatrixInfoEXT.SRCSIZE); }
    /** Unsafe version of {@link #srcData() srcData}. */
    public static VkDeviceOrHostAddressConstKHR nsrcData(long struct) { return VkDeviceOrHostAddressConstKHR.create(struct + VkConvertCooperativeVectorMatrixInfoEXT.SRCDATA); }
    /** Unsafe version of {@link #pDstSize(int) pDstSize}. */
    public static @Nullable PointerBuffer npDstSize(long struct, int capacity) { return memPointerBufferSafe(memGetAddress(struct + VkConvertCooperativeVectorMatrixInfoEXT.PDSTSIZE), capacity); }
    /** Unsafe version of {@link #dstData() dstData}. */
    public static VkDeviceOrHostAddressKHR ndstData(long struct) { return VkDeviceOrHostAddressKHR.create(struct + VkConvertCooperativeVectorMatrixInfoEXT.DSTDATA); }
    /** Unsafe version of {@link #srcComponentType() srcComponentType}. */
    public static int nsrcComponentType(long struct) { return memGetInt(struct + VkConvertCooperativeVectorMatrixInfoEXT.SRCCOMPONENTTYPE); }
    /** Unsafe version of {@link #dstComponentType() dstComponentType}. */
    public static int ndstComponentType(long struct) { return memGetInt(struct + VkConvertCooperativeVectorMatrixInfoEXT.DSTCOMPONENTTYPE); }
    /** Unsafe version of {@link #numRows() numRows}. */
    public static int nnumRows(long struct) { return memGetInt(struct + VkConvertCooperativeVectorMatrixInfoEXT.NUMROWS); }
    /** Unsafe version of {@link #numColumns() numColumns}. */
    public static int nnumColumns(long struct) { return memGetInt(struct + VkConvertCooperativeVectorMatrixInfoEXT.NUMCOLUMNS); }
    /** Unsafe version of {@link #srcLayout() srcLayout}. */
    public static int nsrcLayout(long struct) { return memGetInt(struct + VkConvertCooperativeVectorMatrixInfoEXT.SRCLAYOUT); }
    /** Unsafe version of {@link #srcStride() srcStride}. */
    public static long nsrcStride(long struct) { return memGetAddress(struct + VkConvertCooperativeVectorMatrixInfoEXT.SRCSTRIDE); }
    /** Unsafe version of {@link #dstLayout() dstLayout}. */
    public static int ndstLayout(long struct) { return memGetInt(struct + VkConvertCooperativeVectorMatrixInfoEXT.DSTLAYOUT); }
    /** Unsafe version of {@link #dstStride() dstStride}. */
    public static long ndstStride(long struct) { return memGetAddress(struct + VkConvertCooperativeVectorMatrixInfoEXT.DSTSTRIDE); }

    /** Unsafe version of {@link #sType(int) sType}. */
    public static void nsType(long struct, int value) { memPutInt(struct + VkConvertCooperativeVectorMatrixInfoEXT.STYPE, value); }
    /** Unsafe version of {@link #pNext(long) pNext}. */
    public static void npNext(long struct, long value) { memPutAddress(struct + VkConvertCooperativeVectorMatrixInfoEXT.PNEXT, value); }
    /** Unsafe version of {@link #srcSize(long) srcSize}. */
    public static void nsrcSize(long struct, long value) { memPutAddress(struct + VkConvertCooperativeVectorMatrixInfoEXT.SRCSIZE, value); }
    /** Unsafe version of {@link #srcData(VkDeviceOrHostAddressConstKHR) srcData}. */
    public static void nsrcData(long struct, VkDeviceOrHostAddressConstKHR value) { memCopy(value.address(), struct + VkConvertCooperativeVectorMatrixInfoEXT.SRCDATA, VkDeviceOrHostAddressConstKHR.SIZEOF); }
    /** Unsafe version of {@link #pDstSize(PointerBuffer) pDstSize}. */
    public static void npDstSize(long struct, @Nullable PointerBuffer value) { memPutAddress(struct + VkConvertCooperativeVectorMatrixInfoEXT.PDSTSIZE, memAddressSafe(value)); }
    /** Unsafe version of {@link #dstData(VkDeviceOrHostAddressKHR) dstData}. */
    public static void ndstData(long struct, VkDeviceOrHostAddressKHR value) { memCopy(value.address(), struct + VkConvertCooperativeVectorMatrixInfoEXT.DSTDATA, VkDeviceOrHostAddressKHR.SIZEOF); }
    /** Unsafe version of {@link #srcComponentType(int) srcComponentType}. */
    public static void nsrcComponentType(long struct, int value) { memPutInt(struct + VkConvertCooperativeVectorMatrixInfoEXT.SRCCOMPONENTTYPE, value); }
    /** Unsafe version of {@link #dstComponentType(int) dstComponentType}. */
    public static void ndstComponentType(long struct, int value) { memPutInt(struct + VkConvertCooperativeVectorMatrixInfoEXT.DSTCOMPONENTTYPE, value); }
    /** Unsafe version of {@link #numRows(int) numRows}. */
    public static void nnumRows(long struct, int value) { memPutInt(struct + VkConvertCooperativeVectorMatrixInfoEXT.NUMROWS, value); }
    /** Unsafe version of {@link #numColumns(int) numColumns}. */
    public static void nnumColumns(long struct, int value) { memPutInt(struct + VkConvertCooperativeVectorMatrixInfoEXT.NUMCOLUMNS, value); }
    /** Unsafe version of {@link #srcLayout(int) srcLayout}. */
    public static void nsrcLayout(long struct, int value) { memPutInt(struct + VkConvertCooperativeVectorMatrixInfoEXT.SRCLAYOUT, value); }
    /** Unsafe version of {@link #srcStride(long) srcStride}. */
    public static void nsrcStride(long struct, long value) { memPutAddress(struct + VkConvertCooperativeVectorMatrixInfoEXT.SRCSTRIDE, value); }
    /** Unsafe version of {@link #dstLayout(int) dstLayout}. */
    public static void ndstLayout(long struct, int value) { memPutInt(struct + VkConvertCooperativeVectorMatrixInfoEXT.DSTLAYOUT, value); }
    /** Unsafe version of {@link #dstStride(long) dstStride}. */
    public static void ndstStride(long struct, long value) { memPutAddress(struct + VkConvertCooperativeVectorMatrixInfoEXT.DSTSTRIDE, value); }

    // -----------------------------------

    /** An array of {@link VkConvertCooperativeVectorMatrixInfoEXT} structs. */
    public static class Buffer extends StructBuffer<VkConvertCooperativeVectorMatrixInfoEXT, Buffer> implements NativeResource {

        private static final VkConvertCooperativeVectorMatrixInfoEXT ELEMENT_FACTORY = VkConvertCooperativeVectorMatrixInfoEXT.create(-1L);

        /**
         * Creates a new {@code VkConvertCooperativeVectorMatrixInfoEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link VkConvertCooperativeVectorMatrixInfoEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected VkConvertCooperativeVectorMatrixInfoEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code sType} field. */
        public @NativeType("VkStructureType") int sType() { return VkConvertCooperativeVectorMatrixInfoEXT.nsType(address()); }
        /** @return the value of the {@code pNext} field. */
        public @NativeType("void const *") long pNext() { return VkConvertCooperativeVectorMatrixInfoEXT.npNext(address()); }
        /** @return the value of the {@code srcSize} field. */
        public @NativeType("size_t") long srcSize() { return VkConvertCooperativeVectorMatrixInfoEXT.nsrcSize(address()); }
        /** @return a {@link VkDeviceOrHostAddressConstKHR} view of the {@code srcData} field. */
        public VkDeviceOrHostAddressConstKHR srcData() { return VkConvertCooperativeVectorMatrixInfoEXT.nsrcData(address()); }
        /** @return a {@link PointerBuffer} view of the data pointed to by the {@code pDstSize} field. */
        public @Nullable @NativeType("size_t *") PointerBuffer pDstSize(int capacity) { return VkConvertCooperativeVectorMatrixInfoEXT.npDstSize(address(), capacity); }
        /** @return a {@link VkDeviceOrHostAddressKHR} view of the {@code dstData} field. */
        public VkDeviceOrHostAddressKHR dstData() { return VkConvertCooperativeVectorMatrixInfoEXT.ndstData(address()); }
        /** @return the value of the {@code srcComponentType} field. */
        public @NativeType("VkComponentTypeKHR") int srcComponentType() { return VkConvertCooperativeVectorMatrixInfoEXT.nsrcComponentType(address()); }
        /** @return the value of the {@code dstComponentType} field. */
        public @NativeType("VkComponentTypeKHR") int dstComponentType() { return VkConvertCooperativeVectorMatrixInfoEXT.ndstComponentType(address()); }
        /** @return the value of the {@code numRows} field. */
        public @NativeType("uint32_t") int numRows() { return VkConvertCooperativeVectorMatrixInfoEXT.nnumRows(address()); }
        /** @return the value of the {@code numColumns} field. */
        public @NativeType("uint32_t") int numColumns() { return VkConvertCooperativeVectorMatrixInfoEXT.nnumColumns(address()); }
        /** @return the value of the {@code srcLayout} field. */
        public @NativeType("VkCooperativeVectorMatrixLayoutEXT") int srcLayout() { return VkConvertCooperativeVectorMatrixInfoEXT.nsrcLayout(address()); }
        /** @return the value of the {@code srcStride} field. */
        public @NativeType("size_t") long srcStride() { return VkConvertCooperativeVectorMatrixInfoEXT.nsrcStride(address()); }
        /** @return the value of the {@code dstLayout} field. */
        public @NativeType("VkCooperativeVectorMatrixLayoutEXT") int dstLayout() { return VkConvertCooperativeVectorMatrixInfoEXT.ndstLayout(address()); }
        /** @return the value of the {@code dstStride} field. */
        public @NativeType("size_t") long dstStride() { return VkConvertCooperativeVectorMatrixInfoEXT.ndstStride(address()); }

        /** Sets the specified value to the {@code sType} field. */
        public VkConvertCooperativeVectorMatrixInfoEXT.Buffer sType(@NativeType("VkStructureType") int value) { VkConvertCooperativeVectorMatrixInfoEXT.nsType(address(), value); return this; }
        /** Sets the {@link EXTCooperativeVector#VK_STRUCTURE_TYPE_CONVERT_COOPERATIVE_VECTOR_MATRIX_INFO_EXT STRUCTURE_TYPE_CONVERT_COOPERATIVE_VECTOR_MATRIX_INFO_EXT} value to the {@code sType} field. */
        public VkConvertCooperativeVectorMatrixInfoEXT.Buffer sType$Default() { return sType(EXTCooperativeVector.VK_STRUCTURE_TYPE_CONVERT_COOPERATIVE_VECTOR_MATRIX_INFO_EXT); }
        /** Sets the specified value to the {@code pNext} field. */
        public VkConvertCooperativeVectorMatrixInfoEXT.Buffer pNext(@NativeType("void const *") long value) { VkConvertCooperativeVectorMatrixInfoEXT.npNext(address(), value); return this; }
        /** Sets the specified value to the {@code srcSize} field. */
        public VkConvertCooperativeVectorMatrixInfoEXT.Buffer srcSize(@NativeType("size_t") long value) { VkConvertCooperativeVectorMatrixInfoEXT.nsrcSize(address(), value); return this; }
        /** Copies the specified {@link VkDeviceOrHostAddressConstKHR} to the {@code srcData} field. */
        public VkConvertCooperativeVectorMatrixInfoEXT.Buffer srcData(VkDeviceOrHostAddressConstKHR value) { VkConvertCooperativeVectorMatrixInfoEXT.nsrcData(address(), value); return this; }
        /** Passes the {@code srcData} field to the specified {@link java.util.function.Consumer Consumer}. */
        public VkConvertCooperativeVectorMatrixInfoEXT.Buffer srcData(java.util.function.Consumer<VkDeviceOrHostAddressConstKHR> consumer) { consumer.accept(srcData()); return this; }
        /** Sets the address of the specified {@link PointerBuffer} to the {@code pDstSize} field. */
        public VkConvertCooperativeVectorMatrixInfoEXT.Buffer pDstSize(@Nullable @NativeType("size_t *") PointerBuffer value) { VkConvertCooperativeVectorMatrixInfoEXT.npDstSize(address(), value); return this; }
        /** Copies the specified {@link VkDeviceOrHostAddressKHR} to the {@code dstData} field. */
        public VkConvertCooperativeVectorMatrixInfoEXT.Buffer dstData(VkDeviceOrHostAddressKHR value) { VkConvertCooperativeVectorMatrixInfoEXT.ndstData(address(), value); return this; }
        /** Passes the {@code dstData} field to the specified {@link java.util.function.Consumer Consumer}. */
        public VkConvertCooperativeVectorMatrixInfoEXT.Buffer dstData(java.util.function.Consumer<VkDeviceOrHostAddressKHR> consumer) { consumer.accept(dstData()); return this; }
        /** Sets the specified value to the {@code srcComponentType} field. */
        public VkConvertCooperativeVectorMatrixInfoEXT.Buffer srcComponentType(@NativeType("VkComponentTypeKHR") int value) { VkConvertCooperativeVectorMatrixInfoEXT.nsrcComponentType(address(), value); return this; }
        /** Sets the specified value to the {@code dstComponentType} field. */
        public VkConvertCooperativeVectorMatrixInfoEXT.Buffer dstComponentType(@NativeType("VkComponentTypeKHR") int value) { VkConvertCooperativeVectorMatrixInfoEXT.ndstComponentType(address(), value); return this; }
        /** Sets the specified value to the {@code numRows} field. */
        public VkConvertCooperativeVectorMatrixInfoEXT.Buffer numRows(@NativeType("uint32_t") int value) { VkConvertCooperativeVectorMatrixInfoEXT.nnumRows(address(), value); return this; }
        /** Sets the specified value to the {@code numColumns} field. */
        public VkConvertCooperativeVectorMatrixInfoEXT.Buffer numColumns(@NativeType("uint32_t") int value) { VkConvertCooperativeVectorMatrixInfoEXT.nnumColumns(address(), value); return this; }
        /** Sets the specified value to the {@code srcLayout} field. */
        public VkConvertCooperativeVectorMatrixInfoEXT.Buffer srcLayout(@NativeType("VkCooperativeVectorMatrixLayoutEXT") int value) { VkConvertCooperativeVectorMatrixInfoEXT.nsrcLayout(address(), value); return this; }
        /** Sets the specified value to the {@code srcStride} field. */
        public VkConvertCooperativeVectorMatrixInfoEXT.Buffer srcStride(@NativeType("size_t") long value) { VkConvertCooperativeVectorMatrixInfoEXT.nsrcStride(address(), value); return this; }
        /** Sets the specified value to the {@code dstLayout} field. */
        public VkConvertCooperativeVectorMatrixInfoEXT.Buffer dstLayout(@NativeType("VkCooperativeVectorMatrixLayoutEXT") int value) { VkConvertCooperativeVectorMatrixInfoEXT.ndstLayout(address(), value); return this; }
        /** Sets the specified value to the {@code dstStride} field. */
        public VkConvertCooperativeVectorMatrixInfoEXT.Buffer dstStride(@NativeType("size_t") long value) { VkConvertCooperativeVectorMatrixInfoEXT.ndstStride(address(), value); return this; }

    }

}