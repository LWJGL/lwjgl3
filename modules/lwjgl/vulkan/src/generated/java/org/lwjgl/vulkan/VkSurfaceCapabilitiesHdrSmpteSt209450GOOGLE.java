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
 * struct VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE {
 *     VkStructureType sType;
 *     void * pNext;
 *     VkBool32 hdrSmpteSt209450Supported;
 * }}</pre>
 */
public class VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE extends Struct<VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        STYPE,
        PNEXT,
        HDRSMPTEST209450SUPPORTED;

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
        HDRSMPTEST209450SUPPORTED = layout.offsetof(2);
    }

    protected VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE create(long address, @Nullable ByteBuffer container) {
        return new VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE(address, container);
    }

    /**
     * Creates a {@code VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code sType} field. */
    public @NativeType("VkStructureType") int sType() { return nsType(address()); }
    /** @return the value of the {@code pNext} field. */
    public @NativeType("void *") long pNext() { return npNext(address()); }
    /** @return the value of the {@code hdrSmpteSt209450Supported} field. */
    public @NativeType("VkBool32") boolean hdrSmpteSt209450Supported() { return nhdrSmpteSt209450Supported(address()) != 0; }

    /** Sets the specified value to the {@code sType} field. */
    public VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE sType(@NativeType("VkStructureType") int value) { nsType(address(), value); return this; }
    /** Sets the {@link GOOGLEHdrSmpteSt209450Metadata#VK_STRUCTURE_TYPE_SURFACE_CAPABILITIES_HDR_SMPTE_ST_209450_GOOGLE STRUCTURE_TYPE_SURFACE_CAPABILITIES_HDR_SMPTE_ST_209450_GOOGLE} value to the {@code sType} field. */
    public VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE sType$Default() { return sType(GOOGLEHdrSmpteSt209450Metadata.VK_STRUCTURE_TYPE_SURFACE_CAPABILITIES_HDR_SMPTE_ST_209450_GOOGLE); }
    /** Sets the specified value to the {@code pNext} field. */
    public VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE pNext(@NativeType("void *") long value) { npNext(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE set(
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
    public VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE set(VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE malloc() {
        return new VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE calloc() {
        return new VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE} instance allocated with {@link BufferUtils}. */
    public static VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE(memAddress(container), container);
    }

    /** Returns a new {@code VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE} instance for the specified memory address. */
    public static VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE create(long address) {
        return new VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE createSafe(long address) {
        return address == NULL ? null : new VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE(address, null);
    }

    /**
     * Returns a new {@link VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE malloc(MemoryStack stack) {
        return new VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE calloc(MemoryStack stack) {
        return new VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #sType() sType}. */
    public static int nsType(long struct) { return memGetInt(struct + VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE.STYPE); }
    /** Unsafe version of {@link #pNext() pNext}. */
    public static long npNext(long struct) { return memGetAddress(struct + VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE.PNEXT); }
    /** Unsafe version of {@link #hdrSmpteSt209450Supported() hdrSmpteSt209450Supported}. */
    public static int nhdrSmpteSt209450Supported(long struct) { return memGetInt(struct + VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE.HDRSMPTEST209450SUPPORTED); }

    /** Unsafe version of {@link #sType(int) sType}. */
    public static void nsType(long struct, int value) { memPutInt(struct + VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE.STYPE, value); }
    /** Unsafe version of {@link #pNext(long) pNext}. */
    public static void npNext(long struct, long value) { memPutAddress(struct + VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE.PNEXT, value); }

    // -----------------------------------

    /** An array of {@link VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE} structs. */
    public static class Buffer extends StructBuffer<VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE, Buffer> implements NativeResource {

        private static final VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE ELEMENT_FACTORY = VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE.create(-1L);

        /**
         * Creates a new {@code VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE#SIZEOF}, and its mark will be undefined.</p>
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
        protected VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code sType} field. */
        public @NativeType("VkStructureType") int sType() { return VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE.nsType(address()); }
        /** @return the value of the {@code pNext} field. */
        public @NativeType("void *") long pNext() { return VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE.npNext(address()); }
        /** @return the value of the {@code hdrSmpteSt209450Supported} field. */
        public @NativeType("VkBool32") boolean hdrSmpteSt209450Supported() { return VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE.nhdrSmpteSt209450Supported(address()) != 0; }

        /** Sets the specified value to the {@code sType} field. */
        public VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE.Buffer sType(@NativeType("VkStructureType") int value) { VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE.nsType(address(), value); return this; }
        /** Sets the {@link GOOGLEHdrSmpteSt209450Metadata#VK_STRUCTURE_TYPE_SURFACE_CAPABILITIES_HDR_SMPTE_ST_209450_GOOGLE STRUCTURE_TYPE_SURFACE_CAPABILITIES_HDR_SMPTE_ST_209450_GOOGLE} value to the {@code sType} field. */
        public VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE.Buffer sType$Default() { return sType(GOOGLEHdrSmpteSt209450Metadata.VK_STRUCTURE_TYPE_SURFACE_CAPABILITIES_HDR_SMPTE_ST_209450_GOOGLE); }
        /** Sets the specified value to the {@code pNext} field. */
        public VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE.Buffer pNext(@NativeType("void *") long value) { VkSurfaceCapabilitiesHdrSmpteSt209450GOOGLE.npNext(address(), value); return this; }

    }

}