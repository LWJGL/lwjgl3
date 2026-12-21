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
 * struct VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE {
 *     VkStructureType sType;
 *     void * pNext;
 *     uint32_t maxBufferDeviceAddressAllocationAlignment;
 * }}</pre>
 */
public class VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE extends Struct<VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        STYPE,
        PNEXT,
        MAXBUFFERDEVICEADDRESSALLOCATIONALIGNMENT;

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
        MAXBUFFERDEVICEADDRESSALLOCATIONALIGNMENT = layout.offsetof(2);
    }

    protected VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE create(long address, @Nullable ByteBuffer container) {
        return new VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE(address, container);
    }

    /**
     * Creates a {@code VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code sType} field. */
    public @NativeType("VkStructureType") int sType() { return nsType(address()); }
    /** @return the value of the {@code pNext} field. */
    public @NativeType("void *") long pNext() { return npNext(address()); }
    /** @return the value of the {@code maxBufferDeviceAddressAllocationAlignment} field. */
    public @NativeType("uint32_t") int maxBufferDeviceAddressAllocationAlignment() { return nmaxBufferDeviceAddressAllocationAlignment(address()); }

    /** Sets the specified value to the {@code sType} field. */
    public VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE sType(@NativeType("VkStructureType") int value) { nsType(address(), value); return this; }
    /** Sets the {@link VALVEBufferDeviceAddressAllocationAlignment#VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_BUFFER_DEVICE_ADDRESS_ALLOCATION_ALIGNMENT_PROPERTIES_VALVE STRUCTURE_TYPE_PHYSICAL_DEVICE_BUFFER_DEVICE_ADDRESS_ALLOCATION_ALIGNMENT_PROPERTIES_VALVE} value to the {@code sType} field. */
    public VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE sType$Default() { return sType(VALVEBufferDeviceAddressAllocationAlignment.VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_BUFFER_DEVICE_ADDRESS_ALLOCATION_ALIGNMENT_PROPERTIES_VALVE); }
    /** Sets the specified value to the {@code pNext} field. */
    public VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE pNext(@NativeType("void *") long value) { npNext(address(), value); return this; }
    /** Sets the specified value to the {@code maxBufferDeviceAddressAllocationAlignment} field. */
    public VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE maxBufferDeviceAddressAllocationAlignment(@NativeType("uint32_t") int value) { nmaxBufferDeviceAddressAllocationAlignment(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE set(
        int sType,
        long pNext,
        int maxBufferDeviceAddressAllocationAlignment
    ) {
        sType(sType);
        pNext(pNext);
        maxBufferDeviceAddressAllocationAlignment(maxBufferDeviceAddressAllocationAlignment);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE set(VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE malloc() {
        return new VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE calloc() {
        return new VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE} instance allocated with {@link BufferUtils}. */
    public static VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE(memAddress(container), container);
    }

    /** Returns a new {@code VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE} instance for the specified memory address. */
    public static VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE create(long address) {
        return new VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE createSafe(long address) {
        return address == NULL ? null : new VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE(address, null);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE malloc(MemoryStack stack) {
        return new VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE calloc(MemoryStack stack) {
        return new VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #sType() sType}. */
    public static int nsType(long struct) { return memGetInt(struct + VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE.STYPE); }
    /** Unsafe version of {@link #pNext() pNext}. */
    public static long npNext(long struct) { return memGetAddress(struct + VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE.PNEXT); }
    /** Unsafe version of {@link #maxBufferDeviceAddressAllocationAlignment() maxBufferDeviceAddressAllocationAlignment}. */
    public static int nmaxBufferDeviceAddressAllocationAlignment(long struct) { return memGetInt(struct + VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE.MAXBUFFERDEVICEADDRESSALLOCATIONALIGNMENT); }

    /** Unsafe version of {@link #sType(int) sType}. */
    public static void nsType(long struct, int value) { memPutInt(struct + VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE.STYPE, value); }
    /** Unsafe version of {@link #pNext(long) pNext}. */
    public static void npNext(long struct, long value) { memPutAddress(struct + VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE.PNEXT, value); }
    /** Unsafe version of {@link #maxBufferDeviceAddressAllocationAlignment(int) maxBufferDeviceAddressAllocationAlignment}. */
    public static void nmaxBufferDeviceAddressAllocationAlignment(long struct, int value) { memPutInt(struct + VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE.MAXBUFFERDEVICEADDRESSALLOCATIONALIGNMENT, value); }

    // -----------------------------------

    /** An array of {@link VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE} structs. */
    public static class Buffer extends StructBuffer<VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE, Buffer> implements NativeResource {

        private static final VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE ELEMENT_FACTORY = VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE.create(-1L);

        /**
         * Creates a new {@code VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE#SIZEOF}, and its mark will be undefined.</p>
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
        protected VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code sType} field. */
        public @NativeType("VkStructureType") int sType() { return VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE.nsType(address()); }
        /** @return the value of the {@code pNext} field. */
        public @NativeType("void *") long pNext() { return VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE.npNext(address()); }
        /** @return the value of the {@code maxBufferDeviceAddressAllocationAlignment} field. */
        public @NativeType("uint32_t") int maxBufferDeviceAddressAllocationAlignment() { return VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE.nmaxBufferDeviceAddressAllocationAlignment(address()); }

        /** Sets the specified value to the {@code sType} field. */
        public VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE.Buffer sType(@NativeType("VkStructureType") int value) { VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE.nsType(address(), value); return this; }
        /** Sets the {@link VALVEBufferDeviceAddressAllocationAlignment#VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_BUFFER_DEVICE_ADDRESS_ALLOCATION_ALIGNMENT_PROPERTIES_VALVE STRUCTURE_TYPE_PHYSICAL_DEVICE_BUFFER_DEVICE_ADDRESS_ALLOCATION_ALIGNMENT_PROPERTIES_VALVE} value to the {@code sType} field. */
        public VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE.Buffer sType$Default() { return sType(VALVEBufferDeviceAddressAllocationAlignment.VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_BUFFER_DEVICE_ADDRESS_ALLOCATION_ALIGNMENT_PROPERTIES_VALVE); }
        /** Sets the specified value to the {@code pNext} field. */
        public VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE.Buffer pNext(@NativeType("void *") long value) { VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE.npNext(address(), value); return this; }
        /** Sets the specified value to the {@code maxBufferDeviceAddressAllocationAlignment} field. */
        public VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE.Buffer maxBufferDeviceAddressAllocationAlignment(@NativeType("uint32_t") int value) { VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentPropertiesVALVE.nmaxBufferDeviceAddressAllocationAlignment(address(), value); return this; }

    }

}