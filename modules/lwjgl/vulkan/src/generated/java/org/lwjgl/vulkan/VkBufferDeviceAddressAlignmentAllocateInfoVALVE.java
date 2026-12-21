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
 * struct VkBufferDeviceAddressAlignmentAllocateInfoVALVE {
 *     VkStructureType sType;
 *     void * pNext;
 *     uint32_t alignment;
 * }}</pre>
 */
public class VkBufferDeviceAddressAlignmentAllocateInfoVALVE extends Struct<VkBufferDeviceAddressAlignmentAllocateInfoVALVE> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        STYPE,
        PNEXT,
        ALIGNMENT;

    static {
        var layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        STYPE = layout.offsetof(0);
        PNEXT = layout.offsetof(1);
        ALIGNMENT = layout.offsetof(2);
    }

    protected VkBufferDeviceAddressAlignmentAllocateInfoVALVE(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected VkBufferDeviceAddressAlignmentAllocateInfoVALVE create(long address, @Nullable ByteBuffer container) {
        return new VkBufferDeviceAddressAlignmentAllocateInfoVALVE(address, container);
    }

    /**
     * Creates a {@code VkBufferDeviceAddressAlignmentAllocateInfoVALVE} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public VkBufferDeviceAddressAlignmentAllocateInfoVALVE(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code sType} field. */
    public @NativeType("VkStructureType") int sType() { return nsType(address()); }
    /** @return the value of the {@code pNext} field. */
    public @NativeType("void *") long pNext() { return npNext(address()); }
    /** @return the value of the {@code alignment} field. */
    public @NativeType("uint32_t") int alignment() { return nalignment(address()); }

    /** Sets the specified value to the {@code sType} field. */
    public VkBufferDeviceAddressAlignmentAllocateInfoVALVE sType(@NativeType("VkStructureType") int value) { nsType(address(), value); return this; }
    /** Sets the {@link VALVEBufferDeviceAddressAllocationAlignment#VK_STRUCTURE_TYPE_BUFFER_DEVICE_ADDRESS_ALIGNMENT_ALLOCATE_INFO_VALVE STRUCTURE_TYPE_BUFFER_DEVICE_ADDRESS_ALIGNMENT_ALLOCATE_INFO_VALVE} value to the {@code sType} field. */
    public VkBufferDeviceAddressAlignmentAllocateInfoVALVE sType$Default() { return sType(VALVEBufferDeviceAddressAllocationAlignment.VK_STRUCTURE_TYPE_BUFFER_DEVICE_ADDRESS_ALIGNMENT_ALLOCATE_INFO_VALVE); }
    /** Sets the specified value to the {@code pNext} field. */
    public VkBufferDeviceAddressAlignmentAllocateInfoVALVE pNext(@NativeType("void *") long value) { npNext(address(), value); return this; }
    /** Sets the specified value to the {@code alignment} field. */
    public VkBufferDeviceAddressAlignmentAllocateInfoVALVE alignment(@NativeType("uint32_t") int value) { nalignment(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public VkBufferDeviceAddressAlignmentAllocateInfoVALVE set(
        int sType,
        long pNext,
        int alignment
    ) {
        sType(sType);
        pNext(pNext);
        alignment(alignment);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public VkBufferDeviceAddressAlignmentAllocateInfoVALVE set(VkBufferDeviceAddressAlignmentAllocateInfoVALVE src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code VkBufferDeviceAddressAlignmentAllocateInfoVALVE} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static VkBufferDeviceAddressAlignmentAllocateInfoVALVE malloc() {
        return new VkBufferDeviceAddressAlignmentAllocateInfoVALVE(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code VkBufferDeviceAddressAlignmentAllocateInfoVALVE} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static VkBufferDeviceAddressAlignmentAllocateInfoVALVE calloc() {
        return new VkBufferDeviceAddressAlignmentAllocateInfoVALVE(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code VkBufferDeviceAddressAlignmentAllocateInfoVALVE} instance allocated with {@link BufferUtils}. */
    public static VkBufferDeviceAddressAlignmentAllocateInfoVALVE create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new VkBufferDeviceAddressAlignmentAllocateInfoVALVE(memAddress(container), container);
    }

    /** Returns a new {@code VkBufferDeviceAddressAlignmentAllocateInfoVALVE} instance for the specified memory address. */
    public static VkBufferDeviceAddressAlignmentAllocateInfoVALVE create(long address) {
        return new VkBufferDeviceAddressAlignmentAllocateInfoVALVE(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable VkBufferDeviceAddressAlignmentAllocateInfoVALVE createSafe(long address) {
        return address == NULL ? null : new VkBufferDeviceAddressAlignmentAllocateInfoVALVE(address, null);
    }

    /**
     * Returns a new {@link VkBufferDeviceAddressAlignmentAllocateInfoVALVE.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkBufferDeviceAddressAlignmentAllocateInfoVALVE.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link VkBufferDeviceAddressAlignmentAllocateInfoVALVE.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkBufferDeviceAddressAlignmentAllocateInfoVALVE.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkBufferDeviceAddressAlignmentAllocateInfoVALVE.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static VkBufferDeviceAddressAlignmentAllocateInfoVALVE.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link VkBufferDeviceAddressAlignmentAllocateInfoVALVE.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static VkBufferDeviceAddressAlignmentAllocateInfoVALVE.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static VkBufferDeviceAddressAlignmentAllocateInfoVALVE.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code VkBufferDeviceAddressAlignmentAllocateInfoVALVE} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static VkBufferDeviceAddressAlignmentAllocateInfoVALVE malloc(MemoryStack stack) {
        return new VkBufferDeviceAddressAlignmentAllocateInfoVALVE(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code VkBufferDeviceAddressAlignmentAllocateInfoVALVE} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static VkBufferDeviceAddressAlignmentAllocateInfoVALVE calloc(MemoryStack stack) {
        return new VkBufferDeviceAddressAlignmentAllocateInfoVALVE(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link VkBufferDeviceAddressAlignmentAllocateInfoVALVE.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkBufferDeviceAddressAlignmentAllocateInfoVALVE.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkBufferDeviceAddressAlignmentAllocateInfoVALVE.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkBufferDeviceAddressAlignmentAllocateInfoVALVE.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #sType() sType}. */
    public static int nsType(long struct) { return memGetInt(struct + VkBufferDeviceAddressAlignmentAllocateInfoVALVE.STYPE); }
    /** Unsafe version of {@link #pNext() pNext}. */
    public static long npNext(long struct) { return memGetAddress(struct + VkBufferDeviceAddressAlignmentAllocateInfoVALVE.PNEXT); }
    /** Unsafe version of {@link #alignment() alignment}. */
    public static int nalignment(long struct) { return memGetInt(struct + VkBufferDeviceAddressAlignmentAllocateInfoVALVE.ALIGNMENT); }

    /** Unsafe version of {@link #sType(int) sType}. */
    public static void nsType(long struct, int value) { memPutInt(struct + VkBufferDeviceAddressAlignmentAllocateInfoVALVE.STYPE, value); }
    /** Unsafe version of {@link #pNext(long) pNext}. */
    public static void npNext(long struct, long value) { memPutAddress(struct + VkBufferDeviceAddressAlignmentAllocateInfoVALVE.PNEXT, value); }
    /** Unsafe version of {@link #alignment(int) alignment}. */
    public static void nalignment(long struct, int value) { memPutInt(struct + VkBufferDeviceAddressAlignmentAllocateInfoVALVE.ALIGNMENT, value); }

    // -----------------------------------

    /** An array of {@link VkBufferDeviceAddressAlignmentAllocateInfoVALVE} structs. */
    public static class Buffer extends StructBuffer<VkBufferDeviceAddressAlignmentAllocateInfoVALVE, Buffer> implements NativeResource {

        private static final VkBufferDeviceAddressAlignmentAllocateInfoVALVE ELEMENT_FACTORY = VkBufferDeviceAddressAlignmentAllocateInfoVALVE.create(-1L);

        /**
         * Creates a new {@code VkBufferDeviceAddressAlignmentAllocateInfoVALVE.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link VkBufferDeviceAddressAlignmentAllocateInfoVALVE#SIZEOF}, and its mark will be undefined.</p>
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
        protected VkBufferDeviceAddressAlignmentAllocateInfoVALVE getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code sType} field. */
        public @NativeType("VkStructureType") int sType() { return VkBufferDeviceAddressAlignmentAllocateInfoVALVE.nsType(address()); }
        /** @return the value of the {@code pNext} field. */
        public @NativeType("void *") long pNext() { return VkBufferDeviceAddressAlignmentAllocateInfoVALVE.npNext(address()); }
        /** @return the value of the {@code alignment} field. */
        public @NativeType("uint32_t") int alignment() { return VkBufferDeviceAddressAlignmentAllocateInfoVALVE.nalignment(address()); }

        /** Sets the specified value to the {@code sType} field. */
        public VkBufferDeviceAddressAlignmentAllocateInfoVALVE.Buffer sType(@NativeType("VkStructureType") int value) { VkBufferDeviceAddressAlignmentAllocateInfoVALVE.nsType(address(), value); return this; }
        /** Sets the {@link VALVEBufferDeviceAddressAllocationAlignment#VK_STRUCTURE_TYPE_BUFFER_DEVICE_ADDRESS_ALIGNMENT_ALLOCATE_INFO_VALVE STRUCTURE_TYPE_BUFFER_DEVICE_ADDRESS_ALIGNMENT_ALLOCATE_INFO_VALVE} value to the {@code sType} field. */
        public VkBufferDeviceAddressAlignmentAllocateInfoVALVE.Buffer sType$Default() { return sType(VALVEBufferDeviceAddressAllocationAlignment.VK_STRUCTURE_TYPE_BUFFER_DEVICE_ADDRESS_ALIGNMENT_ALLOCATE_INFO_VALVE); }
        /** Sets the specified value to the {@code pNext} field. */
        public VkBufferDeviceAddressAlignmentAllocateInfoVALVE.Buffer pNext(@NativeType("void *") long value) { VkBufferDeviceAddressAlignmentAllocateInfoVALVE.npNext(address(), value); return this; }
        /** Sets the specified value to the {@code alignment} field. */
        public VkBufferDeviceAddressAlignmentAllocateInfoVALVE.Buffer alignment(@NativeType("uint32_t") int value) { VkBufferDeviceAddressAlignmentAllocateInfoVALVE.nalignment(address(), value); return this; }

    }

}