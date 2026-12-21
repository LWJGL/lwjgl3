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
 * struct VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE {
 *     VkStructureType sType;
 *     void * pNext;
 *     VkBool32 hdrSmpteSt209450;
 * }}</pre>
 */
public class VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE extends Struct<VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        STYPE,
        PNEXT,
        HDRSMPTEST209450;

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
        HDRSMPTEST209450 = layout.offsetof(2);
    }

    protected VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE create(long address, @Nullable ByteBuffer container) {
        return new VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE(address, container);
    }

    /**
     * Creates a {@code VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code sType} field. */
    public @NativeType("VkStructureType") int sType() { return nsType(address()); }
    /** @return the value of the {@code pNext} field. */
    public @NativeType("void *") long pNext() { return npNext(address()); }
    /** @return the value of the {@code hdrSmpteSt209450} field. */
    public @NativeType("VkBool32") boolean hdrSmpteSt209450() { return nhdrSmpteSt209450(address()) != 0; }

    /** Sets the specified value to the {@code sType} field. */
    public VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE sType(@NativeType("VkStructureType") int value) { nsType(address(), value); return this; }
    /** Sets the {@link GOOGLEHdrSmpteSt209450Metadata#VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_HDR_SMPTE_ST_209450_FEATURES_GOOGLE STRUCTURE_TYPE_PHYSICAL_DEVICE_HDR_SMPTE_ST_209450_FEATURES_GOOGLE} value to the {@code sType} field. */
    public VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE sType$Default() { return sType(GOOGLEHdrSmpteSt209450Metadata.VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_HDR_SMPTE_ST_209450_FEATURES_GOOGLE); }
    /** Sets the specified value to the {@code pNext} field. */
    public VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE pNext(@NativeType("void *") long value) { npNext(address(), value); return this; }
    /** Sets the specified value to the {@code hdrSmpteSt209450} field. */
    public VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE hdrSmpteSt209450(@NativeType("VkBool32") boolean value) { nhdrSmpteSt209450(address(), value ? 1 : 0); return this; }

    /** Initializes this struct with the specified values. */
    public VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE set(
        int sType,
        long pNext,
        boolean hdrSmpteSt209450
    ) {
        sType(sType);
        pNext(pNext);
        hdrSmpteSt209450(hdrSmpteSt209450);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE set(VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE malloc() {
        return new VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE calloc() {
        return new VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE} instance allocated with {@link BufferUtils}. */
    public static VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE(memAddress(container), container);
    }

    /** Returns a new {@code VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE} instance for the specified memory address. */
    public static VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE create(long address) {
        return new VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE createSafe(long address) {
        return address == NULL ? null : new VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE(address, null);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE malloc(MemoryStack stack) {
        return new VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE calloc(MemoryStack stack) {
        return new VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #sType() sType}. */
    public static int nsType(long struct) { return memGetInt(struct + VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE.STYPE); }
    /** Unsafe version of {@link #pNext() pNext}. */
    public static long npNext(long struct) { return memGetAddress(struct + VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE.PNEXT); }
    /** Unsafe version of {@link #hdrSmpteSt209450() hdrSmpteSt209450}. */
    public static int nhdrSmpteSt209450(long struct) { return memGetInt(struct + VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE.HDRSMPTEST209450); }

    /** Unsafe version of {@link #sType(int) sType}. */
    public static void nsType(long struct, int value) { memPutInt(struct + VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE.STYPE, value); }
    /** Unsafe version of {@link #pNext(long) pNext}. */
    public static void npNext(long struct, long value) { memPutAddress(struct + VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE.PNEXT, value); }
    /** Unsafe version of {@link #hdrSmpteSt209450(boolean) hdrSmpteSt209450}. */
    public static void nhdrSmpteSt209450(long struct, int value) { memPutInt(struct + VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE.HDRSMPTEST209450, value); }

    // -----------------------------------

    /** An array of {@link VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE} structs. */
    public static class Buffer extends StructBuffer<VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE, Buffer> implements NativeResource {

        private static final VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE ELEMENT_FACTORY = VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE.create(-1L);

        /**
         * Creates a new {@code VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE#SIZEOF}, and its mark will be undefined.</p>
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
        protected VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code sType} field. */
        public @NativeType("VkStructureType") int sType() { return VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE.nsType(address()); }
        /** @return the value of the {@code pNext} field. */
        public @NativeType("void *") long pNext() { return VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE.npNext(address()); }
        /** @return the value of the {@code hdrSmpteSt209450} field. */
        public @NativeType("VkBool32") boolean hdrSmpteSt209450() { return VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE.nhdrSmpteSt209450(address()) != 0; }

        /** Sets the specified value to the {@code sType} field. */
        public VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE.Buffer sType(@NativeType("VkStructureType") int value) { VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE.nsType(address(), value); return this; }
        /** Sets the {@link GOOGLEHdrSmpteSt209450Metadata#VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_HDR_SMPTE_ST_209450_FEATURES_GOOGLE STRUCTURE_TYPE_PHYSICAL_DEVICE_HDR_SMPTE_ST_209450_FEATURES_GOOGLE} value to the {@code sType} field. */
        public VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE.Buffer sType$Default() { return sType(GOOGLEHdrSmpteSt209450Metadata.VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_HDR_SMPTE_ST_209450_FEATURES_GOOGLE); }
        /** Sets the specified value to the {@code pNext} field. */
        public VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE.Buffer pNext(@NativeType("void *") long value) { VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE.npNext(address(), value); return this; }
        /** Sets the specified value to the {@code hdrSmpteSt209450} field. */
        public VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE.Buffer hdrSmpteSt209450(@NativeType("VkBool32") boolean value) { VkPhysicalDeviceHdrSmpteSt209450FeaturesGOOGLE.nhdrSmpteSt209450(address(), value ? 1 : 0); return this; }

    }

}