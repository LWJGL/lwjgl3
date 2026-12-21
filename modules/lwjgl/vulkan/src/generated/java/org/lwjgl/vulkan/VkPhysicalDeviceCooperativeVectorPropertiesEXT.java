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
 * struct VkPhysicalDeviceCooperativeVectorPropertiesEXT {
 *     VkStructureType sType;
 *     void * pNext;
 *     VkShaderStageFlags cooperativeVectorSupportedStages;
 *     VkBool32 cooperativeVectorTrainingFloat16Accumulation;
 *     VkBool32 cooperativeVectorTrainingFloat32Accumulation;
 *     uint32_t maxCooperativeVectorComponents;
 * }}</pre>
 */
public class VkPhysicalDeviceCooperativeVectorPropertiesEXT extends Struct<VkPhysicalDeviceCooperativeVectorPropertiesEXT> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        STYPE,
        PNEXT,
        COOPERATIVEVECTORSUPPORTEDSTAGES,
        COOPERATIVEVECTORTRAININGFLOAT16ACCUMULATION,
        COOPERATIVEVECTORTRAININGFLOAT32ACCUMULATION,
        MAXCOOPERATIVEVECTORCOMPONENTS;

    static {
        var layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(4),
            __member(4),
            __member(4),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        STYPE = layout.offsetof(0);
        PNEXT = layout.offsetof(1);
        COOPERATIVEVECTORSUPPORTEDSTAGES = layout.offsetof(2);
        COOPERATIVEVECTORTRAININGFLOAT16ACCUMULATION = layout.offsetof(3);
        COOPERATIVEVECTORTRAININGFLOAT32ACCUMULATION = layout.offsetof(4);
        MAXCOOPERATIVEVECTORCOMPONENTS = layout.offsetof(5);
    }

    protected VkPhysicalDeviceCooperativeVectorPropertiesEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected VkPhysicalDeviceCooperativeVectorPropertiesEXT create(long address, @Nullable ByteBuffer container) {
        return new VkPhysicalDeviceCooperativeVectorPropertiesEXT(address, container);
    }

    /**
     * Creates a {@code VkPhysicalDeviceCooperativeVectorPropertiesEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public VkPhysicalDeviceCooperativeVectorPropertiesEXT(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code sType} field. */
    public @NativeType("VkStructureType") int sType() { return nsType(address()); }
    /** @return the value of the {@code pNext} field. */
    public @NativeType("void *") long pNext() { return npNext(address()); }
    /** @return the value of the {@code cooperativeVectorSupportedStages} field. */
    public @NativeType("VkShaderStageFlags") int cooperativeVectorSupportedStages() { return ncooperativeVectorSupportedStages(address()); }
    /** @return the value of the {@code cooperativeVectorTrainingFloat16Accumulation} field. */
    public @NativeType("VkBool32") boolean cooperativeVectorTrainingFloat16Accumulation() { return ncooperativeVectorTrainingFloat16Accumulation(address()) != 0; }
    /** @return the value of the {@code cooperativeVectorTrainingFloat32Accumulation} field. */
    public @NativeType("VkBool32") boolean cooperativeVectorTrainingFloat32Accumulation() { return ncooperativeVectorTrainingFloat32Accumulation(address()) != 0; }
    /** @return the value of the {@code maxCooperativeVectorComponents} field. */
    public @NativeType("uint32_t") int maxCooperativeVectorComponents() { return nmaxCooperativeVectorComponents(address()); }

    /** Sets the specified value to the {@code sType} field. */
    public VkPhysicalDeviceCooperativeVectorPropertiesEXT sType(@NativeType("VkStructureType") int value) { nsType(address(), value); return this; }
    /** Sets the {@link EXTCooperativeVector#VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_COOPERATIVE_VECTOR_PROPERTIES_EXT STRUCTURE_TYPE_PHYSICAL_DEVICE_COOPERATIVE_VECTOR_PROPERTIES_EXT} value to the {@code sType} field. */
    public VkPhysicalDeviceCooperativeVectorPropertiesEXT sType$Default() { return sType(EXTCooperativeVector.VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_COOPERATIVE_VECTOR_PROPERTIES_EXT); }
    /** Sets the specified value to the {@code pNext} field. */
    public VkPhysicalDeviceCooperativeVectorPropertiesEXT pNext(@NativeType("void *") long value) { npNext(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public VkPhysicalDeviceCooperativeVectorPropertiesEXT set(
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
    public VkPhysicalDeviceCooperativeVectorPropertiesEXT set(VkPhysicalDeviceCooperativeVectorPropertiesEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code VkPhysicalDeviceCooperativeVectorPropertiesEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static VkPhysicalDeviceCooperativeVectorPropertiesEXT malloc() {
        return new VkPhysicalDeviceCooperativeVectorPropertiesEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code VkPhysicalDeviceCooperativeVectorPropertiesEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static VkPhysicalDeviceCooperativeVectorPropertiesEXT calloc() {
        return new VkPhysicalDeviceCooperativeVectorPropertiesEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code VkPhysicalDeviceCooperativeVectorPropertiesEXT} instance allocated with {@link BufferUtils}. */
    public static VkPhysicalDeviceCooperativeVectorPropertiesEXT create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new VkPhysicalDeviceCooperativeVectorPropertiesEXT(memAddress(container), container);
    }

    /** Returns a new {@code VkPhysicalDeviceCooperativeVectorPropertiesEXT} instance for the specified memory address. */
    public static VkPhysicalDeviceCooperativeVectorPropertiesEXT create(long address) {
        return new VkPhysicalDeviceCooperativeVectorPropertiesEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable VkPhysicalDeviceCooperativeVectorPropertiesEXT createSafe(long address) {
        return address == NULL ? null : new VkPhysicalDeviceCooperativeVectorPropertiesEXT(address, null);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceCooperativeVectorPropertiesEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceCooperativeVectorPropertiesEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceCooperativeVectorPropertiesEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceCooperativeVectorPropertiesEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceCooperativeVectorPropertiesEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceCooperativeVectorPropertiesEXT.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link VkPhysicalDeviceCooperativeVectorPropertiesEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceCooperativeVectorPropertiesEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static VkPhysicalDeviceCooperativeVectorPropertiesEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code VkPhysicalDeviceCooperativeVectorPropertiesEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static VkPhysicalDeviceCooperativeVectorPropertiesEXT malloc(MemoryStack stack) {
        return new VkPhysicalDeviceCooperativeVectorPropertiesEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code VkPhysicalDeviceCooperativeVectorPropertiesEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static VkPhysicalDeviceCooperativeVectorPropertiesEXT calloc(MemoryStack stack) {
        return new VkPhysicalDeviceCooperativeVectorPropertiesEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceCooperativeVectorPropertiesEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceCooperativeVectorPropertiesEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceCooperativeVectorPropertiesEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceCooperativeVectorPropertiesEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #sType() sType}. */
    public static int nsType(long struct) { return memGetInt(struct + VkPhysicalDeviceCooperativeVectorPropertiesEXT.STYPE); }
    /** Unsafe version of {@link #pNext() pNext}. */
    public static long npNext(long struct) { return memGetAddress(struct + VkPhysicalDeviceCooperativeVectorPropertiesEXT.PNEXT); }
    /** Unsafe version of {@link #cooperativeVectorSupportedStages() cooperativeVectorSupportedStages}. */
    public static int ncooperativeVectorSupportedStages(long struct) { return memGetInt(struct + VkPhysicalDeviceCooperativeVectorPropertiesEXT.COOPERATIVEVECTORSUPPORTEDSTAGES); }
    /** Unsafe version of {@link #cooperativeVectorTrainingFloat16Accumulation() cooperativeVectorTrainingFloat16Accumulation}. */
    public static int ncooperativeVectorTrainingFloat16Accumulation(long struct) { return memGetInt(struct + VkPhysicalDeviceCooperativeVectorPropertiesEXT.COOPERATIVEVECTORTRAININGFLOAT16ACCUMULATION); }
    /** Unsafe version of {@link #cooperativeVectorTrainingFloat32Accumulation() cooperativeVectorTrainingFloat32Accumulation}. */
    public static int ncooperativeVectorTrainingFloat32Accumulation(long struct) { return memGetInt(struct + VkPhysicalDeviceCooperativeVectorPropertiesEXT.COOPERATIVEVECTORTRAININGFLOAT32ACCUMULATION); }
    /** Unsafe version of {@link #maxCooperativeVectorComponents() maxCooperativeVectorComponents}. */
    public static int nmaxCooperativeVectorComponents(long struct) { return memGetInt(struct + VkPhysicalDeviceCooperativeVectorPropertiesEXT.MAXCOOPERATIVEVECTORCOMPONENTS); }

    /** Unsafe version of {@link #sType(int) sType}. */
    public static void nsType(long struct, int value) { memPutInt(struct + VkPhysicalDeviceCooperativeVectorPropertiesEXT.STYPE, value); }
    /** Unsafe version of {@link #pNext(long) pNext}. */
    public static void npNext(long struct, long value) { memPutAddress(struct + VkPhysicalDeviceCooperativeVectorPropertiesEXT.PNEXT, value); }

    // -----------------------------------

    /** An array of {@link VkPhysicalDeviceCooperativeVectorPropertiesEXT} structs. */
    public static class Buffer extends StructBuffer<VkPhysicalDeviceCooperativeVectorPropertiesEXT, Buffer> implements NativeResource {

        private static final VkPhysicalDeviceCooperativeVectorPropertiesEXT ELEMENT_FACTORY = VkPhysicalDeviceCooperativeVectorPropertiesEXT.create(-1L);

        /**
         * Creates a new {@code VkPhysicalDeviceCooperativeVectorPropertiesEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link VkPhysicalDeviceCooperativeVectorPropertiesEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected VkPhysicalDeviceCooperativeVectorPropertiesEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code sType} field. */
        public @NativeType("VkStructureType") int sType() { return VkPhysicalDeviceCooperativeVectorPropertiesEXT.nsType(address()); }
        /** @return the value of the {@code pNext} field. */
        public @NativeType("void *") long pNext() { return VkPhysicalDeviceCooperativeVectorPropertiesEXT.npNext(address()); }
        /** @return the value of the {@code cooperativeVectorSupportedStages} field. */
        public @NativeType("VkShaderStageFlags") int cooperativeVectorSupportedStages() { return VkPhysicalDeviceCooperativeVectorPropertiesEXT.ncooperativeVectorSupportedStages(address()); }
        /** @return the value of the {@code cooperativeVectorTrainingFloat16Accumulation} field. */
        public @NativeType("VkBool32") boolean cooperativeVectorTrainingFloat16Accumulation() { return VkPhysicalDeviceCooperativeVectorPropertiesEXT.ncooperativeVectorTrainingFloat16Accumulation(address()) != 0; }
        /** @return the value of the {@code cooperativeVectorTrainingFloat32Accumulation} field. */
        public @NativeType("VkBool32") boolean cooperativeVectorTrainingFloat32Accumulation() { return VkPhysicalDeviceCooperativeVectorPropertiesEXT.ncooperativeVectorTrainingFloat32Accumulation(address()) != 0; }
        /** @return the value of the {@code maxCooperativeVectorComponents} field. */
        public @NativeType("uint32_t") int maxCooperativeVectorComponents() { return VkPhysicalDeviceCooperativeVectorPropertiesEXT.nmaxCooperativeVectorComponents(address()); }

        /** Sets the specified value to the {@code sType} field. */
        public VkPhysicalDeviceCooperativeVectorPropertiesEXT.Buffer sType(@NativeType("VkStructureType") int value) { VkPhysicalDeviceCooperativeVectorPropertiesEXT.nsType(address(), value); return this; }
        /** Sets the {@link EXTCooperativeVector#VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_COOPERATIVE_VECTOR_PROPERTIES_EXT STRUCTURE_TYPE_PHYSICAL_DEVICE_COOPERATIVE_VECTOR_PROPERTIES_EXT} value to the {@code sType} field. */
        public VkPhysicalDeviceCooperativeVectorPropertiesEXT.Buffer sType$Default() { return sType(EXTCooperativeVector.VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_COOPERATIVE_VECTOR_PROPERTIES_EXT); }
        /** Sets the specified value to the {@code pNext} field. */
        public VkPhysicalDeviceCooperativeVectorPropertiesEXT.Buffer pNext(@NativeType("void *") long value) { VkPhysicalDeviceCooperativeVectorPropertiesEXT.npNext(address(), value); return this; }

    }

}