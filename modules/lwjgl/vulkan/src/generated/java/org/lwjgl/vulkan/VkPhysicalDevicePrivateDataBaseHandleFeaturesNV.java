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
 * struct VkPhysicalDevicePrivateDataBaseHandleFeaturesNV {
 *     VkStructureType sType;
 *     void * pNext;
 *     VkBool32 privateDataBaseHandle;
 * }}</pre>
 */
public class VkPhysicalDevicePrivateDataBaseHandleFeaturesNV extends Struct<VkPhysicalDevicePrivateDataBaseHandleFeaturesNV> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        STYPE,
        PNEXT,
        PRIVATEDATABASEHANDLE;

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
        PRIVATEDATABASEHANDLE = layout.offsetof(2);
    }

    protected VkPhysicalDevicePrivateDataBaseHandleFeaturesNV(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected VkPhysicalDevicePrivateDataBaseHandleFeaturesNV create(long address, @Nullable ByteBuffer container) {
        return new VkPhysicalDevicePrivateDataBaseHandleFeaturesNV(address, container);
    }

    /**
     * Creates a {@code VkPhysicalDevicePrivateDataBaseHandleFeaturesNV} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public VkPhysicalDevicePrivateDataBaseHandleFeaturesNV(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code sType} field. */
    public @NativeType("VkStructureType") int sType() { return nsType(address()); }
    /** @return the value of the {@code pNext} field. */
    public @NativeType("void *") long pNext() { return npNext(address()); }
    /** @return the value of the {@code privateDataBaseHandle} field. */
    public @NativeType("VkBool32") boolean privateDataBaseHandle() { return nprivateDataBaseHandle(address()) != 0; }

    /** Sets the specified value to the {@code sType} field. */
    public VkPhysicalDevicePrivateDataBaseHandleFeaturesNV sType(@NativeType("VkStructureType") int value) { nsType(address(), value); return this; }
    /** Sets the {@link NVPrivateDataBaseHandle#VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_PRIVATE_DATA_BASE_HANDLE_FEATURES_NV STRUCTURE_TYPE_PHYSICAL_DEVICE_PRIVATE_DATA_BASE_HANDLE_FEATURES_NV} value to the {@code sType} field. */
    public VkPhysicalDevicePrivateDataBaseHandleFeaturesNV sType$Default() { return sType(NVPrivateDataBaseHandle.VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_PRIVATE_DATA_BASE_HANDLE_FEATURES_NV); }
    /** Sets the specified value to the {@code pNext} field. */
    public VkPhysicalDevicePrivateDataBaseHandleFeaturesNV pNext(@NativeType("void *") long value) { npNext(address(), value); return this; }
    /** Sets the specified value to the {@code privateDataBaseHandle} field. */
    public VkPhysicalDevicePrivateDataBaseHandleFeaturesNV privateDataBaseHandle(@NativeType("VkBool32") boolean value) { nprivateDataBaseHandle(address(), value ? 1 : 0); return this; }

    /** Initializes this struct with the specified values. */
    public VkPhysicalDevicePrivateDataBaseHandleFeaturesNV set(
        int sType,
        long pNext,
        boolean privateDataBaseHandle
    ) {
        sType(sType);
        pNext(pNext);
        privateDataBaseHandle(privateDataBaseHandle);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public VkPhysicalDevicePrivateDataBaseHandleFeaturesNV set(VkPhysicalDevicePrivateDataBaseHandleFeaturesNV src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code VkPhysicalDevicePrivateDataBaseHandleFeaturesNV} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static VkPhysicalDevicePrivateDataBaseHandleFeaturesNV malloc() {
        return new VkPhysicalDevicePrivateDataBaseHandleFeaturesNV(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code VkPhysicalDevicePrivateDataBaseHandleFeaturesNV} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static VkPhysicalDevicePrivateDataBaseHandleFeaturesNV calloc() {
        return new VkPhysicalDevicePrivateDataBaseHandleFeaturesNV(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code VkPhysicalDevicePrivateDataBaseHandleFeaturesNV} instance allocated with {@link BufferUtils}. */
    public static VkPhysicalDevicePrivateDataBaseHandleFeaturesNV create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new VkPhysicalDevicePrivateDataBaseHandleFeaturesNV(memAddress(container), container);
    }

    /** Returns a new {@code VkPhysicalDevicePrivateDataBaseHandleFeaturesNV} instance for the specified memory address. */
    public static VkPhysicalDevicePrivateDataBaseHandleFeaturesNV create(long address) {
        return new VkPhysicalDevicePrivateDataBaseHandleFeaturesNV(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable VkPhysicalDevicePrivateDataBaseHandleFeaturesNV createSafe(long address) {
        return address == NULL ? null : new VkPhysicalDevicePrivateDataBaseHandleFeaturesNV(address, null);
    }

    /**
     * Returns a new {@link VkPhysicalDevicePrivateDataBaseHandleFeaturesNV.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDevicePrivateDataBaseHandleFeaturesNV.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDevicePrivateDataBaseHandleFeaturesNV.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDevicePrivateDataBaseHandleFeaturesNV.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDevicePrivateDataBaseHandleFeaturesNV.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDevicePrivateDataBaseHandleFeaturesNV.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link VkPhysicalDevicePrivateDataBaseHandleFeaturesNV.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDevicePrivateDataBaseHandleFeaturesNV.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static VkPhysicalDevicePrivateDataBaseHandleFeaturesNV.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code VkPhysicalDevicePrivateDataBaseHandleFeaturesNV} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static VkPhysicalDevicePrivateDataBaseHandleFeaturesNV malloc(MemoryStack stack) {
        return new VkPhysicalDevicePrivateDataBaseHandleFeaturesNV(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code VkPhysicalDevicePrivateDataBaseHandleFeaturesNV} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static VkPhysicalDevicePrivateDataBaseHandleFeaturesNV calloc(MemoryStack stack) {
        return new VkPhysicalDevicePrivateDataBaseHandleFeaturesNV(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link VkPhysicalDevicePrivateDataBaseHandleFeaturesNV.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDevicePrivateDataBaseHandleFeaturesNV.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDevicePrivateDataBaseHandleFeaturesNV.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDevicePrivateDataBaseHandleFeaturesNV.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #sType() sType}. */
    public static int nsType(long struct) { return memGetInt(struct + VkPhysicalDevicePrivateDataBaseHandleFeaturesNV.STYPE); }
    /** Unsafe version of {@link #pNext() pNext}. */
    public static long npNext(long struct) { return memGetAddress(struct + VkPhysicalDevicePrivateDataBaseHandleFeaturesNV.PNEXT); }
    /** Unsafe version of {@link #privateDataBaseHandle() privateDataBaseHandle}. */
    public static int nprivateDataBaseHandle(long struct) { return memGetInt(struct + VkPhysicalDevicePrivateDataBaseHandleFeaturesNV.PRIVATEDATABASEHANDLE); }

    /** Unsafe version of {@link #sType(int) sType}. */
    public static void nsType(long struct, int value) { memPutInt(struct + VkPhysicalDevicePrivateDataBaseHandleFeaturesNV.STYPE, value); }
    /** Unsafe version of {@link #pNext(long) pNext}. */
    public static void npNext(long struct, long value) { memPutAddress(struct + VkPhysicalDevicePrivateDataBaseHandleFeaturesNV.PNEXT, value); }
    /** Unsafe version of {@link #privateDataBaseHandle(boolean) privateDataBaseHandle}. */
    public static void nprivateDataBaseHandle(long struct, int value) { memPutInt(struct + VkPhysicalDevicePrivateDataBaseHandleFeaturesNV.PRIVATEDATABASEHANDLE, value); }

    // -----------------------------------

    /** An array of {@link VkPhysicalDevicePrivateDataBaseHandleFeaturesNV} structs. */
    public static class Buffer extends StructBuffer<VkPhysicalDevicePrivateDataBaseHandleFeaturesNV, Buffer> implements NativeResource {

        private static final VkPhysicalDevicePrivateDataBaseHandleFeaturesNV ELEMENT_FACTORY = VkPhysicalDevicePrivateDataBaseHandleFeaturesNV.create(-1L);

        /**
         * Creates a new {@code VkPhysicalDevicePrivateDataBaseHandleFeaturesNV.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link VkPhysicalDevicePrivateDataBaseHandleFeaturesNV#SIZEOF}, and its mark will be undefined.</p>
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
        protected VkPhysicalDevicePrivateDataBaseHandleFeaturesNV getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code sType} field. */
        public @NativeType("VkStructureType") int sType() { return VkPhysicalDevicePrivateDataBaseHandleFeaturesNV.nsType(address()); }
        /** @return the value of the {@code pNext} field. */
        public @NativeType("void *") long pNext() { return VkPhysicalDevicePrivateDataBaseHandleFeaturesNV.npNext(address()); }
        /** @return the value of the {@code privateDataBaseHandle} field. */
        public @NativeType("VkBool32") boolean privateDataBaseHandle() { return VkPhysicalDevicePrivateDataBaseHandleFeaturesNV.nprivateDataBaseHandle(address()) != 0; }

        /** Sets the specified value to the {@code sType} field. */
        public VkPhysicalDevicePrivateDataBaseHandleFeaturesNV.Buffer sType(@NativeType("VkStructureType") int value) { VkPhysicalDevicePrivateDataBaseHandleFeaturesNV.nsType(address(), value); return this; }
        /** Sets the {@link NVPrivateDataBaseHandle#VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_PRIVATE_DATA_BASE_HANDLE_FEATURES_NV STRUCTURE_TYPE_PHYSICAL_DEVICE_PRIVATE_DATA_BASE_HANDLE_FEATURES_NV} value to the {@code sType} field. */
        public VkPhysicalDevicePrivateDataBaseHandleFeaturesNV.Buffer sType$Default() { return sType(NVPrivateDataBaseHandle.VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_PRIVATE_DATA_BASE_HANDLE_FEATURES_NV); }
        /** Sets the specified value to the {@code pNext} field. */
        public VkPhysicalDevicePrivateDataBaseHandleFeaturesNV.Buffer pNext(@NativeType("void *") long value) { VkPhysicalDevicePrivateDataBaseHandleFeaturesNV.npNext(address(), value); return this; }
        /** Sets the specified value to the {@code privateDataBaseHandle} field. */
        public VkPhysicalDevicePrivateDataBaseHandleFeaturesNV.Buffer privateDataBaseHandle(@NativeType("VkBool32") boolean value) { VkPhysicalDevicePrivateDataBaseHandleFeaturesNV.nprivateDataBaseHandle(address(), value ? 1 : 0); return this; }

    }

}