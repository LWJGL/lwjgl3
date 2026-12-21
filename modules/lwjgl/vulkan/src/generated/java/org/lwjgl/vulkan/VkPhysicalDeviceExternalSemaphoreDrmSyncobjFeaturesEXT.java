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
 * struct VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT {
 *     VkStructureType sType;
 *     void * pNext;
 *     VkBool32 externalSemaphoreDrmSyncobj;
 * }}</pre>
 */
public class VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT extends Struct<VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        STYPE,
        PNEXT,
        EXTERNALSEMAPHOREDRMSYNCOBJ;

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
        EXTERNALSEMAPHOREDRMSYNCOBJ = layout.offsetof(2);
    }

    protected VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT create(long address, @Nullable ByteBuffer container) {
        return new VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT(address, container);
    }

    /**
     * Creates a {@code VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code sType} field. */
    public @NativeType("VkStructureType") int sType() { return nsType(address()); }
    /** @return the value of the {@code pNext} field. */
    public @NativeType("void *") long pNext() { return npNext(address()); }
    /** @return the value of the {@code externalSemaphoreDrmSyncobj} field. */
    public @NativeType("VkBool32") boolean externalSemaphoreDrmSyncobj() { return nexternalSemaphoreDrmSyncobj(address()) != 0; }

    /** Sets the specified value to the {@code sType} field. */
    public VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT sType(@NativeType("VkStructureType") int value) { nsType(address(), value); return this; }
    /** Sets the {@link EXTExternalSemaphoreDrmSyncobj#VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_EXTERNAL_SEMAPHORE_DRM_SYNCOBJ_FEATURES_EXT STRUCTURE_TYPE_PHYSICAL_DEVICE_EXTERNAL_SEMAPHORE_DRM_SYNCOBJ_FEATURES_EXT} value to the {@code sType} field. */
    public VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT sType$Default() { return sType(EXTExternalSemaphoreDrmSyncobj.VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_EXTERNAL_SEMAPHORE_DRM_SYNCOBJ_FEATURES_EXT); }
    /** Sets the specified value to the {@code pNext} field. */
    public VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT pNext(@NativeType("void *") long value) { npNext(address(), value); return this; }
    /** Sets the specified value to the {@code externalSemaphoreDrmSyncobj} field. */
    public VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT externalSemaphoreDrmSyncobj(@NativeType("VkBool32") boolean value) { nexternalSemaphoreDrmSyncobj(address(), value ? 1 : 0); return this; }

    /** Initializes this struct with the specified values. */
    public VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT set(
        int sType,
        long pNext,
        boolean externalSemaphoreDrmSyncobj
    ) {
        sType(sType);
        pNext(pNext);
        externalSemaphoreDrmSyncobj(externalSemaphoreDrmSyncobj);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT set(VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT malloc() {
        return new VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT calloc() {
        return new VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT} instance allocated with {@link BufferUtils}. */
    public static VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT(memAddress(container), container);
    }

    /** Returns a new {@code VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT} instance for the specified memory address. */
    public static VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT create(long address) {
        return new VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT createSafe(long address) {
        return address == NULL ? null : new VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT(address, null);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT malloc(MemoryStack stack) {
        return new VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT calloc(MemoryStack stack) {
        return new VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #sType() sType}. */
    public static int nsType(long struct) { return memGetInt(struct + VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT.STYPE); }
    /** Unsafe version of {@link #pNext() pNext}. */
    public static long npNext(long struct) { return memGetAddress(struct + VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT.PNEXT); }
    /** Unsafe version of {@link #externalSemaphoreDrmSyncobj() externalSemaphoreDrmSyncobj}. */
    public static int nexternalSemaphoreDrmSyncobj(long struct) { return memGetInt(struct + VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT.EXTERNALSEMAPHOREDRMSYNCOBJ); }

    /** Unsafe version of {@link #sType(int) sType}. */
    public static void nsType(long struct, int value) { memPutInt(struct + VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT.STYPE, value); }
    /** Unsafe version of {@link #pNext(long) pNext}. */
    public static void npNext(long struct, long value) { memPutAddress(struct + VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT.PNEXT, value); }
    /** Unsafe version of {@link #externalSemaphoreDrmSyncobj(boolean) externalSemaphoreDrmSyncobj}. */
    public static void nexternalSemaphoreDrmSyncobj(long struct, int value) { memPutInt(struct + VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT.EXTERNALSEMAPHOREDRMSYNCOBJ, value); }

    // -----------------------------------

    /** An array of {@link VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT} structs. */
    public static class Buffer extends StructBuffer<VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT, Buffer> implements NativeResource {

        private static final VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT ELEMENT_FACTORY = VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT.create(-1L);

        /**
         * Creates a new {@code VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code sType} field. */
        public @NativeType("VkStructureType") int sType() { return VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT.nsType(address()); }
        /** @return the value of the {@code pNext} field. */
        public @NativeType("void *") long pNext() { return VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT.npNext(address()); }
        /** @return the value of the {@code externalSemaphoreDrmSyncobj} field. */
        public @NativeType("VkBool32") boolean externalSemaphoreDrmSyncobj() { return VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT.nexternalSemaphoreDrmSyncobj(address()) != 0; }

        /** Sets the specified value to the {@code sType} field. */
        public VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT.Buffer sType(@NativeType("VkStructureType") int value) { VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT.nsType(address(), value); return this; }
        /** Sets the {@link EXTExternalSemaphoreDrmSyncobj#VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_EXTERNAL_SEMAPHORE_DRM_SYNCOBJ_FEATURES_EXT STRUCTURE_TYPE_PHYSICAL_DEVICE_EXTERNAL_SEMAPHORE_DRM_SYNCOBJ_FEATURES_EXT} value to the {@code sType} field. */
        public VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT.Buffer sType$Default() { return sType(EXTExternalSemaphoreDrmSyncobj.VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_EXTERNAL_SEMAPHORE_DRM_SYNCOBJ_FEATURES_EXT); }
        /** Sets the specified value to the {@code pNext} field. */
        public VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT.Buffer pNext(@NativeType("void *") long value) { VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT.npNext(address(), value); return this; }
        /** Sets the specified value to the {@code externalSemaphoreDrmSyncobj} field. */
        public VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT.Buffer externalSemaphoreDrmSyncobj(@NativeType("VkBool32") boolean value) { VkPhysicalDeviceExternalSemaphoreDrmSyncobjFeaturesEXT.nexternalSemaphoreDrmSyncobj(address(), value ? 1 : 0); return this; }

    }

}