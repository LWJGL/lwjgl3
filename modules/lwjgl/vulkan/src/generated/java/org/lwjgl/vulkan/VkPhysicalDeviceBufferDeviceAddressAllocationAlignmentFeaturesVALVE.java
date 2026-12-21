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
 * struct VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE {
 *     VkStructureType sType;
 *     void * pNext;
 *     VkBool32 bufferDeviceAddressAllocationAlignment;
 * }}</pre>
 */
public class VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE extends Struct<VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        STYPE,
        PNEXT,
        BUFFERDEVICEADDRESSALLOCATIONALIGNMENT;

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
        BUFFERDEVICEADDRESSALLOCATIONALIGNMENT = layout.offsetof(2);
    }

    protected VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE create(long address, @Nullable ByteBuffer container) {
        return new VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE(address, container);
    }

    /**
     * Creates a {@code VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code sType} field. */
    public @NativeType("VkStructureType") int sType() { return nsType(address()); }
    /** @return the value of the {@code pNext} field. */
    public @NativeType("void *") long pNext() { return npNext(address()); }
    /** @return the value of the {@code bufferDeviceAddressAllocationAlignment} field. */
    public @NativeType("VkBool32") boolean bufferDeviceAddressAllocationAlignment() { return nbufferDeviceAddressAllocationAlignment(address()) != 0; }

    /** Sets the specified value to the {@code sType} field. */
    public VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE sType(@NativeType("VkStructureType") int value) { nsType(address(), value); return this; }
    /** Sets the {@link VALVEBufferDeviceAddressAllocationAlignment#VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_BUFFER_DEVICE_ADDRESS_ALLOCATION_ALIGNMENT_FEATURES_VALVE STRUCTURE_TYPE_PHYSICAL_DEVICE_BUFFER_DEVICE_ADDRESS_ALLOCATION_ALIGNMENT_FEATURES_VALVE} value to the {@code sType} field. */
    public VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE sType$Default() { return sType(VALVEBufferDeviceAddressAllocationAlignment.VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_BUFFER_DEVICE_ADDRESS_ALLOCATION_ALIGNMENT_FEATURES_VALVE); }
    /** Sets the specified value to the {@code pNext} field. */
    public VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE pNext(@NativeType("void *") long value) { npNext(address(), value); return this; }
    /** Sets the specified value to the {@code bufferDeviceAddressAllocationAlignment} field. */
    public VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE bufferDeviceAddressAllocationAlignment(@NativeType("VkBool32") boolean value) { nbufferDeviceAddressAllocationAlignment(address(), value ? 1 : 0); return this; }

    /** Initializes this struct with the specified values. */
    public VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE set(
        int sType,
        long pNext,
        boolean bufferDeviceAddressAllocationAlignment
    ) {
        sType(sType);
        pNext(pNext);
        bufferDeviceAddressAllocationAlignment(bufferDeviceAddressAllocationAlignment);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE set(VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE malloc() {
        return new VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE calloc() {
        return new VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE} instance allocated with {@link BufferUtils}. */
    public static VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE(memAddress(container), container);
    }

    /** Returns a new {@code VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE} instance for the specified memory address. */
    public static VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE create(long address) {
        return new VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE createSafe(long address) {
        return address == NULL ? null : new VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE(address, null);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE malloc(MemoryStack stack) {
        return new VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE calloc(MemoryStack stack) {
        return new VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #sType() sType}. */
    public static int nsType(long struct) { return memGetInt(struct + VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE.STYPE); }
    /** Unsafe version of {@link #pNext() pNext}. */
    public static long npNext(long struct) { return memGetAddress(struct + VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE.PNEXT); }
    /** Unsafe version of {@link #bufferDeviceAddressAllocationAlignment() bufferDeviceAddressAllocationAlignment}. */
    public static int nbufferDeviceAddressAllocationAlignment(long struct) { return memGetInt(struct + VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE.BUFFERDEVICEADDRESSALLOCATIONALIGNMENT); }

    /** Unsafe version of {@link #sType(int) sType}. */
    public static void nsType(long struct, int value) { memPutInt(struct + VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE.STYPE, value); }
    /** Unsafe version of {@link #pNext(long) pNext}. */
    public static void npNext(long struct, long value) { memPutAddress(struct + VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE.PNEXT, value); }
    /** Unsafe version of {@link #bufferDeviceAddressAllocationAlignment(boolean) bufferDeviceAddressAllocationAlignment}. */
    public static void nbufferDeviceAddressAllocationAlignment(long struct, int value) { memPutInt(struct + VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE.BUFFERDEVICEADDRESSALLOCATIONALIGNMENT, value); }

    // -----------------------------------

    /** An array of {@link VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE} structs. */
    public static class Buffer extends StructBuffer<VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE, Buffer> implements NativeResource {

        private static final VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE ELEMENT_FACTORY = VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE.create(-1L);

        /**
         * Creates a new {@code VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE#SIZEOF}, and its mark will be undefined.</p>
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
        protected VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code sType} field. */
        public @NativeType("VkStructureType") int sType() { return VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE.nsType(address()); }
        /** @return the value of the {@code pNext} field. */
        public @NativeType("void *") long pNext() { return VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE.npNext(address()); }
        /** @return the value of the {@code bufferDeviceAddressAllocationAlignment} field. */
        public @NativeType("VkBool32") boolean bufferDeviceAddressAllocationAlignment() { return VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE.nbufferDeviceAddressAllocationAlignment(address()) != 0; }

        /** Sets the specified value to the {@code sType} field. */
        public VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE.Buffer sType(@NativeType("VkStructureType") int value) { VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE.nsType(address(), value); return this; }
        /** Sets the {@link VALVEBufferDeviceAddressAllocationAlignment#VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_BUFFER_DEVICE_ADDRESS_ALLOCATION_ALIGNMENT_FEATURES_VALVE STRUCTURE_TYPE_PHYSICAL_DEVICE_BUFFER_DEVICE_ADDRESS_ALLOCATION_ALIGNMENT_FEATURES_VALVE} value to the {@code sType} field. */
        public VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE.Buffer sType$Default() { return sType(VALVEBufferDeviceAddressAllocationAlignment.VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_BUFFER_DEVICE_ADDRESS_ALLOCATION_ALIGNMENT_FEATURES_VALVE); }
        /** Sets the specified value to the {@code pNext} field. */
        public VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE.Buffer pNext(@NativeType("void *") long value) { VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE.npNext(address(), value); return this; }
        /** Sets the specified value to the {@code bufferDeviceAddressAllocationAlignment} field. */
        public VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE.Buffer bufferDeviceAddressAllocationAlignment(@NativeType("VkBool32") boolean value) { VkPhysicalDeviceBufferDeviceAddressAllocationAlignmentFeaturesVALVE.nbufferDeviceAddressAllocationAlignment(address(), value ? 1 : 0); return this; }

    }

}