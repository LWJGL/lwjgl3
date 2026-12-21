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
 * struct VkPhysicalDeviceCooperativeVectorFeaturesEXT {
 *     VkStructureType sType;
 *     void * pNext;
 *     VkBool32 cooperativeVector;
 *     VkBool32 cooperativeVectorTraining;
 *     VkBool32 cooperativeVectorRobustBufferAccess;
 * }}</pre>
 */
public class VkPhysicalDeviceCooperativeVectorFeaturesEXT extends Struct<VkPhysicalDeviceCooperativeVectorFeaturesEXT> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        STYPE,
        PNEXT,
        COOPERATIVEVECTOR,
        COOPERATIVEVECTORTRAINING,
        COOPERATIVEVECTORROBUSTBUFFERACCESS;

    static {
        var layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(4),
            __member(4),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        STYPE = layout.offsetof(0);
        PNEXT = layout.offsetof(1);
        COOPERATIVEVECTOR = layout.offsetof(2);
        COOPERATIVEVECTORTRAINING = layout.offsetof(3);
        COOPERATIVEVECTORROBUSTBUFFERACCESS = layout.offsetof(4);
    }

    protected VkPhysicalDeviceCooperativeVectorFeaturesEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected VkPhysicalDeviceCooperativeVectorFeaturesEXT create(long address, @Nullable ByteBuffer container) {
        return new VkPhysicalDeviceCooperativeVectorFeaturesEXT(address, container);
    }

    /**
     * Creates a {@code VkPhysicalDeviceCooperativeVectorFeaturesEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public VkPhysicalDeviceCooperativeVectorFeaturesEXT(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code sType} field. */
    public @NativeType("VkStructureType") int sType() { return nsType(address()); }
    /** @return the value of the {@code pNext} field. */
    public @NativeType("void *") long pNext() { return npNext(address()); }
    /** @return the value of the {@code cooperativeVector} field. */
    public @NativeType("VkBool32") boolean cooperativeVector() { return ncooperativeVector(address()) != 0; }
    /** @return the value of the {@code cooperativeVectorTraining} field. */
    public @NativeType("VkBool32") boolean cooperativeVectorTraining() { return ncooperativeVectorTraining(address()) != 0; }
    /** @return the value of the {@code cooperativeVectorRobustBufferAccess} field. */
    public @NativeType("VkBool32") boolean cooperativeVectorRobustBufferAccess() { return ncooperativeVectorRobustBufferAccess(address()) != 0; }

    /** Sets the specified value to the {@code sType} field. */
    public VkPhysicalDeviceCooperativeVectorFeaturesEXT sType(@NativeType("VkStructureType") int value) { nsType(address(), value); return this; }
    /** Sets the {@link EXTCooperativeVector#VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_COOPERATIVE_VECTOR_FEATURES_EXT STRUCTURE_TYPE_PHYSICAL_DEVICE_COOPERATIVE_VECTOR_FEATURES_EXT} value to the {@code sType} field. */
    public VkPhysicalDeviceCooperativeVectorFeaturesEXT sType$Default() { return sType(EXTCooperativeVector.VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_COOPERATIVE_VECTOR_FEATURES_EXT); }
    /** Sets the specified value to the {@code pNext} field. */
    public VkPhysicalDeviceCooperativeVectorFeaturesEXT pNext(@NativeType("void *") long value) { npNext(address(), value); return this; }
    /** Sets the specified value to the {@code cooperativeVector} field. */
    public VkPhysicalDeviceCooperativeVectorFeaturesEXT cooperativeVector(@NativeType("VkBool32") boolean value) { ncooperativeVector(address(), value ? 1 : 0); return this; }
    /** Sets the specified value to the {@code cooperativeVectorTraining} field. */
    public VkPhysicalDeviceCooperativeVectorFeaturesEXT cooperativeVectorTraining(@NativeType("VkBool32") boolean value) { ncooperativeVectorTraining(address(), value ? 1 : 0); return this; }
    /** Sets the specified value to the {@code cooperativeVectorRobustBufferAccess} field. */
    public VkPhysicalDeviceCooperativeVectorFeaturesEXT cooperativeVectorRobustBufferAccess(@NativeType("VkBool32") boolean value) { ncooperativeVectorRobustBufferAccess(address(), value ? 1 : 0); return this; }

    /** Initializes this struct with the specified values. */
    public VkPhysicalDeviceCooperativeVectorFeaturesEXT set(
        int sType,
        long pNext,
        boolean cooperativeVector,
        boolean cooperativeVectorTraining,
        boolean cooperativeVectorRobustBufferAccess
    ) {
        sType(sType);
        pNext(pNext);
        cooperativeVector(cooperativeVector);
        cooperativeVectorTraining(cooperativeVectorTraining);
        cooperativeVectorRobustBufferAccess(cooperativeVectorRobustBufferAccess);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public VkPhysicalDeviceCooperativeVectorFeaturesEXT set(VkPhysicalDeviceCooperativeVectorFeaturesEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code VkPhysicalDeviceCooperativeVectorFeaturesEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static VkPhysicalDeviceCooperativeVectorFeaturesEXT malloc() {
        return new VkPhysicalDeviceCooperativeVectorFeaturesEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code VkPhysicalDeviceCooperativeVectorFeaturesEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static VkPhysicalDeviceCooperativeVectorFeaturesEXT calloc() {
        return new VkPhysicalDeviceCooperativeVectorFeaturesEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code VkPhysicalDeviceCooperativeVectorFeaturesEXT} instance allocated with {@link BufferUtils}. */
    public static VkPhysicalDeviceCooperativeVectorFeaturesEXT create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new VkPhysicalDeviceCooperativeVectorFeaturesEXT(memAddress(container), container);
    }

    /** Returns a new {@code VkPhysicalDeviceCooperativeVectorFeaturesEXT} instance for the specified memory address. */
    public static VkPhysicalDeviceCooperativeVectorFeaturesEXT create(long address) {
        return new VkPhysicalDeviceCooperativeVectorFeaturesEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable VkPhysicalDeviceCooperativeVectorFeaturesEXT createSafe(long address) {
        return address == NULL ? null : new VkPhysicalDeviceCooperativeVectorFeaturesEXT(address, null);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceCooperativeVectorFeaturesEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceCooperativeVectorFeaturesEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceCooperativeVectorFeaturesEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceCooperativeVectorFeaturesEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceCooperativeVectorFeaturesEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceCooperativeVectorFeaturesEXT.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link VkPhysicalDeviceCooperativeVectorFeaturesEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceCooperativeVectorFeaturesEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static VkPhysicalDeviceCooperativeVectorFeaturesEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code VkPhysicalDeviceCooperativeVectorFeaturesEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static VkPhysicalDeviceCooperativeVectorFeaturesEXT malloc(MemoryStack stack) {
        return new VkPhysicalDeviceCooperativeVectorFeaturesEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code VkPhysicalDeviceCooperativeVectorFeaturesEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static VkPhysicalDeviceCooperativeVectorFeaturesEXT calloc(MemoryStack stack) {
        return new VkPhysicalDeviceCooperativeVectorFeaturesEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceCooperativeVectorFeaturesEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceCooperativeVectorFeaturesEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceCooperativeVectorFeaturesEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceCooperativeVectorFeaturesEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #sType() sType}. */
    public static int nsType(long struct) { return memGetInt(struct + VkPhysicalDeviceCooperativeVectorFeaturesEXT.STYPE); }
    /** Unsafe version of {@link #pNext() pNext}. */
    public static long npNext(long struct) { return memGetAddress(struct + VkPhysicalDeviceCooperativeVectorFeaturesEXT.PNEXT); }
    /** Unsafe version of {@link #cooperativeVector() cooperativeVector}. */
    public static int ncooperativeVector(long struct) { return memGetInt(struct + VkPhysicalDeviceCooperativeVectorFeaturesEXT.COOPERATIVEVECTOR); }
    /** Unsafe version of {@link #cooperativeVectorTraining() cooperativeVectorTraining}. */
    public static int ncooperativeVectorTraining(long struct) { return memGetInt(struct + VkPhysicalDeviceCooperativeVectorFeaturesEXT.COOPERATIVEVECTORTRAINING); }
    /** Unsafe version of {@link #cooperativeVectorRobustBufferAccess() cooperativeVectorRobustBufferAccess}. */
    public static int ncooperativeVectorRobustBufferAccess(long struct) { return memGetInt(struct + VkPhysicalDeviceCooperativeVectorFeaturesEXT.COOPERATIVEVECTORROBUSTBUFFERACCESS); }

    /** Unsafe version of {@link #sType(int) sType}. */
    public static void nsType(long struct, int value) { memPutInt(struct + VkPhysicalDeviceCooperativeVectorFeaturesEXT.STYPE, value); }
    /** Unsafe version of {@link #pNext(long) pNext}. */
    public static void npNext(long struct, long value) { memPutAddress(struct + VkPhysicalDeviceCooperativeVectorFeaturesEXT.PNEXT, value); }
    /** Unsafe version of {@link #cooperativeVector(boolean) cooperativeVector}. */
    public static void ncooperativeVector(long struct, int value) { memPutInt(struct + VkPhysicalDeviceCooperativeVectorFeaturesEXT.COOPERATIVEVECTOR, value); }
    /** Unsafe version of {@link #cooperativeVectorTraining(boolean) cooperativeVectorTraining}. */
    public static void ncooperativeVectorTraining(long struct, int value) { memPutInt(struct + VkPhysicalDeviceCooperativeVectorFeaturesEXT.COOPERATIVEVECTORTRAINING, value); }
    /** Unsafe version of {@link #cooperativeVectorRobustBufferAccess(boolean) cooperativeVectorRobustBufferAccess}. */
    public static void ncooperativeVectorRobustBufferAccess(long struct, int value) { memPutInt(struct + VkPhysicalDeviceCooperativeVectorFeaturesEXT.COOPERATIVEVECTORROBUSTBUFFERACCESS, value); }

    // -----------------------------------

    /** An array of {@link VkPhysicalDeviceCooperativeVectorFeaturesEXT} structs. */
    public static class Buffer extends StructBuffer<VkPhysicalDeviceCooperativeVectorFeaturesEXT, Buffer> implements NativeResource {

        private static final VkPhysicalDeviceCooperativeVectorFeaturesEXT ELEMENT_FACTORY = VkPhysicalDeviceCooperativeVectorFeaturesEXT.create(-1L);

        /**
         * Creates a new {@code VkPhysicalDeviceCooperativeVectorFeaturesEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link VkPhysicalDeviceCooperativeVectorFeaturesEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected VkPhysicalDeviceCooperativeVectorFeaturesEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code sType} field. */
        public @NativeType("VkStructureType") int sType() { return VkPhysicalDeviceCooperativeVectorFeaturesEXT.nsType(address()); }
        /** @return the value of the {@code pNext} field. */
        public @NativeType("void *") long pNext() { return VkPhysicalDeviceCooperativeVectorFeaturesEXT.npNext(address()); }
        /** @return the value of the {@code cooperativeVector} field. */
        public @NativeType("VkBool32") boolean cooperativeVector() { return VkPhysicalDeviceCooperativeVectorFeaturesEXT.ncooperativeVector(address()) != 0; }
        /** @return the value of the {@code cooperativeVectorTraining} field. */
        public @NativeType("VkBool32") boolean cooperativeVectorTraining() { return VkPhysicalDeviceCooperativeVectorFeaturesEXT.ncooperativeVectorTraining(address()) != 0; }
        /** @return the value of the {@code cooperativeVectorRobustBufferAccess} field. */
        public @NativeType("VkBool32") boolean cooperativeVectorRobustBufferAccess() { return VkPhysicalDeviceCooperativeVectorFeaturesEXT.ncooperativeVectorRobustBufferAccess(address()) != 0; }

        /** Sets the specified value to the {@code sType} field. */
        public VkPhysicalDeviceCooperativeVectorFeaturesEXT.Buffer sType(@NativeType("VkStructureType") int value) { VkPhysicalDeviceCooperativeVectorFeaturesEXT.nsType(address(), value); return this; }
        /** Sets the {@link EXTCooperativeVector#VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_COOPERATIVE_VECTOR_FEATURES_EXT STRUCTURE_TYPE_PHYSICAL_DEVICE_COOPERATIVE_VECTOR_FEATURES_EXT} value to the {@code sType} field. */
        public VkPhysicalDeviceCooperativeVectorFeaturesEXT.Buffer sType$Default() { return sType(EXTCooperativeVector.VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_COOPERATIVE_VECTOR_FEATURES_EXT); }
        /** Sets the specified value to the {@code pNext} field. */
        public VkPhysicalDeviceCooperativeVectorFeaturesEXT.Buffer pNext(@NativeType("void *") long value) { VkPhysicalDeviceCooperativeVectorFeaturesEXT.npNext(address(), value); return this; }
        /** Sets the specified value to the {@code cooperativeVector} field. */
        public VkPhysicalDeviceCooperativeVectorFeaturesEXT.Buffer cooperativeVector(@NativeType("VkBool32") boolean value) { VkPhysicalDeviceCooperativeVectorFeaturesEXT.ncooperativeVector(address(), value ? 1 : 0); return this; }
        /** Sets the specified value to the {@code cooperativeVectorTraining} field. */
        public VkPhysicalDeviceCooperativeVectorFeaturesEXT.Buffer cooperativeVectorTraining(@NativeType("VkBool32") boolean value) { VkPhysicalDeviceCooperativeVectorFeaturesEXT.ncooperativeVectorTraining(address(), value ? 1 : 0); return this; }
        /** Sets the specified value to the {@code cooperativeVectorRobustBufferAccess} field. */
        public VkPhysicalDeviceCooperativeVectorFeaturesEXT.Buffer cooperativeVectorRobustBufferAccess(@NativeType("VkBool32") boolean value) { VkPhysicalDeviceCooperativeVectorFeaturesEXT.ncooperativeVectorRobustBufferAccess(address(), value ? 1 : 0); return this; }

    }

}