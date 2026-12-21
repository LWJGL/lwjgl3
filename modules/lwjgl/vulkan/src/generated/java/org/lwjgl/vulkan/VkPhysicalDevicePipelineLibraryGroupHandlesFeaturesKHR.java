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
 * struct VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR {
 *     VkStructureType sType;
 *     void * pNext;
 *     VkBool32 pipelineLibraryGroupHandles;
 * }}</pre>
 */
public class VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR extends Struct<VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        STYPE,
        PNEXT,
        PIPELINELIBRARYGROUPHANDLES;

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
        PIPELINELIBRARYGROUPHANDLES = layout.offsetof(2);
    }

    protected VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR create(long address, @Nullable ByteBuffer container) {
        return new VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR(address, container);
    }

    /**
     * Creates a {@code VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code sType} field. */
    public @NativeType("VkStructureType") int sType() { return nsType(address()); }
    /** @return the value of the {@code pNext} field. */
    public @NativeType("void *") long pNext() { return npNext(address()); }
    /** @return the value of the {@code pipelineLibraryGroupHandles} field. */
    public @NativeType("VkBool32") boolean pipelineLibraryGroupHandles() { return npipelineLibraryGroupHandles(address()) != 0; }

    /** Sets the specified value to the {@code sType} field. */
    public VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR sType(@NativeType("VkStructureType") int value) { nsType(address(), value); return this; }
    /** Sets the {@link KHRPipelineLibraryGroupHandles#VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_PIPELINE_LIBRARY_GROUP_HANDLES_FEATURES_KHR STRUCTURE_TYPE_PHYSICAL_DEVICE_PIPELINE_LIBRARY_GROUP_HANDLES_FEATURES_KHR} value to the {@code sType} field. */
    public VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR sType$Default() { return sType(KHRPipelineLibraryGroupHandles.VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_PIPELINE_LIBRARY_GROUP_HANDLES_FEATURES_KHR); }
    /** Sets the specified value to the {@code pNext} field. */
    public VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR pNext(@NativeType("void *") long value) { npNext(address(), value); return this; }
    /** Sets the specified value to the {@code pipelineLibraryGroupHandles} field. */
    public VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR pipelineLibraryGroupHandles(@NativeType("VkBool32") boolean value) { npipelineLibraryGroupHandles(address(), value ? 1 : 0); return this; }

    /** Initializes this struct with the specified values. */
    public VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR set(
        int sType,
        long pNext,
        boolean pipelineLibraryGroupHandles
    ) {
        sType(sType);
        pNext(pNext);
        pipelineLibraryGroupHandles(pipelineLibraryGroupHandles);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR set(VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR malloc() {
        return new VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR calloc() {
        return new VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR} instance allocated with {@link BufferUtils}. */
    public static VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR(memAddress(container), container);
    }

    /** Returns a new {@code VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR} instance for the specified memory address. */
    public static VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR create(long address) {
        return new VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR createSafe(long address) {
        return address == NULL ? null : new VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR(address, null);
    }

    /**
     * Returns a new {@link VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR malloc(MemoryStack stack) {
        return new VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR calloc(MemoryStack stack) {
        return new VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #sType() sType}. */
    public static int nsType(long struct) { return memGetInt(struct + VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR.STYPE); }
    /** Unsafe version of {@link #pNext() pNext}. */
    public static long npNext(long struct) { return memGetAddress(struct + VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR.PNEXT); }
    /** Unsafe version of {@link #pipelineLibraryGroupHandles() pipelineLibraryGroupHandles}. */
    public static int npipelineLibraryGroupHandles(long struct) { return memGetInt(struct + VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR.PIPELINELIBRARYGROUPHANDLES); }

    /** Unsafe version of {@link #sType(int) sType}. */
    public static void nsType(long struct, int value) { memPutInt(struct + VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR.STYPE, value); }
    /** Unsafe version of {@link #pNext(long) pNext}. */
    public static void npNext(long struct, long value) { memPutAddress(struct + VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR.PNEXT, value); }
    /** Unsafe version of {@link #pipelineLibraryGroupHandles(boolean) pipelineLibraryGroupHandles}. */
    public static void npipelineLibraryGroupHandles(long struct, int value) { memPutInt(struct + VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR.PIPELINELIBRARYGROUPHANDLES, value); }

    // -----------------------------------

    /** An array of {@link VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR} structs. */
    public static class Buffer extends StructBuffer<VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR, Buffer> implements NativeResource {

        private static final VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR ELEMENT_FACTORY = VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR.create(-1L);

        /**
         * Creates a new {@code VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR#SIZEOF}, and its mark will be undefined.</p>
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
        protected VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code sType} field. */
        public @NativeType("VkStructureType") int sType() { return VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR.nsType(address()); }
        /** @return the value of the {@code pNext} field. */
        public @NativeType("void *") long pNext() { return VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR.npNext(address()); }
        /** @return the value of the {@code pipelineLibraryGroupHandles} field. */
        public @NativeType("VkBool32") boolean pipelineLibraryGroupHandles() { return VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR.npipelineLibraryGroupHandles(address()) != 0; }

        /** Sets the specified value to the {@code sType} field. */
        public VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR.Buffer sType(@NativeType("VkStructureType") int value) { VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR.nsType(address(), value); return this; }
        /** Sets the {@link KHRPipelineLibraryGroupHandles#VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_PIPELINE_LIBRARY_GROUP_HANDLES_FEATURES_KHR STRUCTURE_TYPE_PHYSICAL_DEVICE_PIPELINE_LIBRARY_GROUP_HANDLES_FEATURES_KHR} value to the {@code sType} field. */
        public VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR.Buffer sType$Default() { return sType(KHRPipelineLibraryGroupHandles.VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_PIPELINE_LIBRARY_GROUP_HANDLES_FEATURES_KHR); }
        /** Sets the specified value to the {@code pNext} field. */
        public VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR.Buffer pNext(@NativeType("void *") long value) { VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR.npNext(address(), value); return this; }
        /** Sets the specified value to the {@code pipelineLibraryGroupHandles} field. */
        public VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR.Buffer pipelineLibraryGroupHandles(@NativeType("VkBool32") boolean value) { VkPhysicalDevicePipelineLibraryGroupHandlesFeaturesKHR.npipelineLibraryGroupHandles(address(), value ? 1 : 0); return this; }

    }

}