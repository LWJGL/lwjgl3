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
 * struct VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT {
 *     VkStructureType sType;
 *     void * pNext;
 *     VkBool32 vertexAddressBindingUnrestricted;
 * }}</pre>
 */
public class VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT extends Struct<VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        STYPE,
        PNEXT,
        VERTEXADDRESSBINDINGUNRESTRICTED;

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
        VERTEXADDRESSBINDINGUNRESTRICTED = layout.offsetof(2);
    }

    protected VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT create(long address, @Nullable ByteBuffer container) {
        return new VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT(address, container);
    }

    /**
     * Creates a {@code VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code sType} field. */
    public @NativeType("VkStructureType") int sType() { return nsType(address()); }
    /** @return the value of the {@code pNext} field. */
    public @NativeType("void *") long pNext() { return npNext(address()); }
    /** @return the value of the {@code vertexAddressBindingUnrestricted} field. */
    public @NativeType("VkBool32") boolean vertexAddressBindingUnrestricted() { return nvertexAddressBindingUnrestricted(address()) != 0; }

    /** Sets the specified value to the {@code sType} field. */
    public VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT sType(@NativeType("VkStructureType") int value) { nsType(address(), value); return this; }
    /** Sets the {@link EXTVertexAddressBindingUnrestricted#VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_VERTEX_ADDRESS_BINDING_UNRESTRICTED_FEATURES_EXT STRUCTURE_TYPE_PHYSICAL_DEVICE_VERTEX_ADDRESS_BINDING_UNRESTRICTED_FEATURES_EXT} value to the {@code sType} field. */
    public VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT sType$Default() { return sType(EXTVertexAddressBindingUnrestricted.VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_VERTEX_ADDRESS_BINDING_UNRESTRICTED_FEATURES_EXT); }
    /** Sets the specified value to the {@code pNext} field. */
    public VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT pNext(@NativeType("void *") long value) { npNext(address(), value); return this; }
    /** Sets the specified value to the {@code vertexAddressBindingUnrestricted} field. */
    public VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT vertexAddressBindingUnrestricted(@NativeType("VkBool32") boolean value) { nvertexAddressBindingUnrestricted(address(), value ? 1 : 0); return this; }

    /** Initializes this struct with the specified values. */
    public VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT set(
        int sType,
        long pNext,
        boolean vertexAddressBindingUnrestricted
    ) {
        sType(sType);
        pNext(pNext);
        vertexAddressBindingUnrestricted(vertexAddressBindingUnrestricted);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT set(VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT malloc() {
        return new VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT calloc() {
        return new VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT} instance allocated with {@link BufferUtils}. */
    public static VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT(memAddress(container), container);
    }

    /** Returns a new {@code VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT} instance for the specified memory address. */
    public static VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT create(long address) {
        return new VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT createSafe(long address) {
        return address == NULL ? null : new VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT(address, null);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT malloc(MemoryStack stack) {
        return new VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT calloc(MemoryStack stack) {
        return new VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #sType() sType}. */
    public static int nsType(long struct) { return memGetInt(struct + VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT.STYPE); }
    /** Unsafe version of {@link #pNext() pNext}. */
    public static long npNext(long struct) { return memGetAddress(struct + VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT.PNEXT); }
    /** Unsafe version of {@link #vertexAddressBindingUnrestricted() vertexAddressBindingUnrestricted}. */
    public static int nvertexAddressBindingUnrestricted(long struct) { return memGetInt(struct + VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT.VERTEXADDRESSBINDINGUNRESTRICTED); }

    /** Unsafe version of {@link #sType(int) sType}. */
    public static void nsType(long struct, int value) { memPutInt(struct + VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT.STYPE, value); }
    /** Unsafe version of {@link #pNext(long) pNext}. */
    public static void npNext(long struct, long value) { memPutAddress(struct + VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT.PNEXT, value); }
    /** Unsafe version of {@link #vertexAddressBindingUnrestricted(boolean) vertexAddressBindingUnrestricted}. */
    public static void nvertexAddressBindingUnrestricted(long struct, int value) { memPutInt(struct + VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT.VERTEXADDRESSBINDINGUNRESTRICTED, value); }

    // -----------------------------------

    /** An array of {@link VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT} structs. */
    public static class Buffer extends StructBuffer<VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT, Buffer> implements NativeResource {

        private static final VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT ELEMENT_FACTORY = VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT.create(-1L);

        /**
         * Creates a new {@code VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code sType} field. */
        public @NativeType("VkStructureType") int sType() { return VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT.nsType(address()); }
        /** @return the value of the {@code pNext} field. */
        public @NativeType("void *") long pNext() { return VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT.npNext(address()); }
        /** @return the value of the {@code vertexAddressBindingUnrestricted} field. */
        public @NativeType("VkBool32") boolean vertexAddressBindingUnrestricted() { return VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT.nvertexAddressBindingUnrestricted(address()) != 0; }

        /** Sets the specified value to the {@code sType} field. */
        public VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT.Buffer sType(@NativeType("VkStructureType") int value) { VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT.nsType(address(), value); return this; }
        /** Sets the {@link EXTVertexAddressBindingUnrestricted#VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_VERTEX_ADDRESS_BINDING_UNRESTRICTED_FEATURES_EXT STRUCTURE_TYPE_PHYSICAL_DEVICE_VERTEX_ADDRESS_BINDING_UNRESTRICTED_FEATURES_EXT} value to the {@code sType} field. */
        public VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT.Buffer sType$Default() { return sType(EXTVertexAddressBindingUnrestricted.VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_VERTEX_ADDRESS_BINDING_UNRESTRICTED_FEATURES_EXT); }
        /** Sets the specified value to the {@code pNext} field. */
        public VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT.Buffer pNext(@NativeType("void *") long value) { VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT.npNext(address(), value); return this; }
        /** Sets the specified value to the {@code vertexAddressBindingUnrestricted} field. */
        public VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT.Buffer vertexAddressBindingUnrestricted(@NativeType("VkBool32") boolean value) { VkPhysicalDeviceVertexAddressBindingUnrestrictedFeaturesEXT.nvertexAddressBindingUnrestricted(address(), value ? 1 : 0); return this; }

    }

}