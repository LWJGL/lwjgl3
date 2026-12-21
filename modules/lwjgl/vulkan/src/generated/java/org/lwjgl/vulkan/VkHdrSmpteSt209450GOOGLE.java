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

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;

/**
 * <pre>{@code
 * struct VkHdrSmpteSt209450GOOGLE {
 *     VkStructureType sType;
 *     void const * pNext;
 *     size_t metadataSize;
 *     void const * pMetadata;
 *     VkHdrSmpteSt209450PowerPreferenceGOOGLE powerPreference;
 * }}</pre>
 */
public class VkHdrSmpteSt209450GOOGLE extends Struct<VkHdrSmpteSt209450GOOGLE> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        STYPE,
        PNEXT,
        METADATASIZE,
        PMETADATA,
        POWERPREFERENCE;

    static {
        var layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        STYPE = layout.offsetof(0);
        PNEXT = layout.offsetof(1);
        METADATASIZE = layout.offsetof(2);
        PMETADATA = layout.offsetof(3);
        POWERPREFERENCE = layout.offsetof(4);
    }

    protected VkHdrSmpteSt209450GOOGLE(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected VkHdrSmpteSt209450GOOGLE create(long address, @Nullable ByteBuffer container) {
        return new VkHdrSmpteSt209450GOOGLE(address, container);
    }

    /**
     * Creates a {@code VkHdrSmpteSt209450GOOGLE} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public VkHdrSmpteSt209450GOOGLE(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code sType} field. */
    public @NativeType("VkStructureType") int sType() { return nsType(address()); }
    /** @return the value of the {@code pNext} field. */
    public @NativeType("void const *") long pNext() { return npNext(address()); }
    /** @return the value of the {@code metadataSize} field. */
    public @NativeType("size_t") long metadataSize() { return nmetadataSize(address()); }
    /** @return a {@link ByteBuffer} view of the data pointed to by the {@code pMetadata} field. */
    public @NativeType("void const *") ByteBuffer pMetadata() { return npMetadata(address()); }
    /** @return the value of the {@code powerPreference} field. */
    public @NativeType("VkHdrSmpteSt209450PowerPreferenceGOOGLE") int powerPreference() { return npowerPreference(address()); }

    /** Sets the specified value to the {@code sType} field. */
    public VkHdrSmpteSt209450GOOGLE sType(@NativeType("VkStructureType") int value) { nsType(address(), value); return this; }
    /** Sets the {@link GOOGLEHdrSmpteSt209450Metadata#VK_STRUCTURE_TYPE_HDR_SMPTE_ST_209450_GOOGLE STRUCTURE_TYPE_HDR_SMPTE_ST_209450_GOOGLE} value to the {@code sType} field. */
    public VkHdrSmpteSt209450GOOGLE sType$Default() { return sType(GOOGLEHdrSmpteSt209450Metadata.VK_STRUCTURE_TYPE_HDR_SMPTE_ST_209450_GOOGLE); }
    /** Sets the specified value to the {@code pNext} field. */
    public VkHdrSmpteSt209450GOOGLE pNext(@NativeType("void const *") long value) { npNext(address(), value); return this; }
    /** Sets the address of the specified {@link ByteBuffer} to the {@code pMetadata} field. */
    public VkHdrSmpteSt209450GOOGLE pMetadata(@NativeType("void const *") ByteBuffer value) { npMetadata(address(), value); return this; }
    /** Sets the specified value to the {@code powerPreference} field. */
    public VkHdrSmpteSt209450GOOGLE powerPreference(@NativeType("VkHdrSmpteSt209450PowerPreferenceGOOGLE") int value) { npowerPreference(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public VkHdrSmpteSt209450GOOGLE set(
        int sType,
        long pNext,
        ByteBuffer pMetadata,
        int powerPreference
    ) {
        sType(sType);
        pNext(pNext);
        pMetadata(pMetadata);
        powerPreference(powerPreference);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public VkHdrSmpteSt209450GOOGLE set(VkHdrSmpteSt209450GOOGLE src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code VkHdrSmpteSt209450GOOGLE} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static VkHdrSmpteSt209450GOOGLE malloc() {
        return new VkHdrSmpteSt209450GOOGLE(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code VkHdrSmpteSt209450GOOGLE} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static VkHdrSmpteSt209450GOOGLE calloc() {
        return new VkHdrSmpteSt209450GOOGLE(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code VkHdrSmpteSt209450GOOGLE} instance allocated with {@link BufferUtils}. */
    public static VkHdrSmpteSt209450GOOGLE create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new VkHdrSmpteSt209450GOOGLE(memAddress(container), container);
    }

    /** Returns a new {@code VkHdrSmpteSt209450GOOGLE} instance for the specified memory address. */
    public static VkHdrSmpteSt209450GOOGLE create(long address) {
        return new VkHdrSmpteSt209450GOOGLE(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable VkHdrSmpteSt209450GOOGLE createSafe(long address) {
        return address == NULL ? null : new VkHdrSmpteSt209450GOOGLE(address, null);
    }

    /**
     * Returns a new {@link VkHdrSmpteSt209450GOOGLE.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkHdrSmpteSt209450GOOGLE.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link VkHdrSmpteSt209450GOOGLE.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static VkHdrSmpteSt209450GOOGLE.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkHdrSmpteSt209450GOOGLE.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static VkHdrSmpteSt209450GOOGLE.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link VkHdrSmpteSt209450GOOGLE.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static VkHdrSmpteSt209450GOOGLE.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static VkHdrSmpteSt209450GOOGLE.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code VkHdrSmpteSt209450GOOGLE} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static VkHdrSmpteSt209450GOOGLE malloc(MemoryStack stack) {
        return new VkHdrSmpteSt209450GOOGLE(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code VkHdrSmpteSt209450GOOGLE} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static VkHdrSmpteSt209450GOOGLE calloc(MemoryStack stack) {
        return new VkHdrSmpteSt209450GOOGLE(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link VkHdrSmpteSt209450GOOGLE.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkHdrSmpteSt209450GOOGLE.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link VkHdrSmpteSt209450GOOGLE.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static VkHdrSmpteSt209450GOOGLE.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #sType() sType}. */
    public static int nsType(long struct) { return memGetInt(struct + VkHdrSmpteSt209450GOOGLE.STYPE); }
    /** Unsafe version of {@link #pNext() pNext}. */
    public static long npNext(long struct) { return memGetAddress(struct + VkHdrSmpteSt209450GOOGLE.PNEXT); }
    /** Unsafe version of {@link #metadataSize() metadataSize}. */
    public static long nmetadataSize(long struct) { return memGetAddress(struct + VkHdrSmpteSt209450GOOGLE.METADATASIZE); }
    /** Unsafe version of {@link #pMetadata() pMetadata}. */
    public static ByteBuffer npMetadata(long struct) { return memByteBuffer(memGetAddress(struct + VkHdrSmpteSt209450GOOGLE.PMETADATA), (int)nmetadataSize(struct)); }
    /** Unsafe version of {@link #powerPreference() powerPreference}. */
    public static int npowerPreference(long struct) { return memGetInt(struct + VkHdrSmpteSt209450GOOGLE.POWERPREFERENCE); }

    /** Unsafe version of {@link #sType(int) sType}. */
    public static void nsType(long struct, int value) { memPutInt(struct + VkHdrSmpteSt209450GOOGLE.STYPE, value); }
    /** Unsafe version of {@link #pNext(long) pNext}. */
    public static void npNext(long struct, long value) { memPutAddress(struct + VkHdrSmpteSt209450GOOGLE.PNEXT, value); }
    /** Sets the specified value to the {@code metadataSize} field of the specified {@code struct}. */
    public static void nmetadataSize(long struct, long value) { memPutAddress(struct + VkHdrSmpteSt209450GOOGLE.METADATASIZE, value); }
    /** Unsafe version of {@link #pMetadata(ByteBuffer) pMetadata}. */
    public static void npMetadata(long struct, ByteBuffer value) {
        memPutAddress(struct + VkHdrSmpteSt209450GOOGLE.PMETADATA, memAddress(value));
        nmetadataSize(struct, value.remaining());
    }
    /** Unsafe version of {@link #powerPreference(int) powerPreference}. */
    public static void npowerPreference(long struct, int value) { memPutInt(struct + VkHdrSmpteSt209450GOOGLE.POWERPREFERENCE, value); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + VkHdrSmpteSt209450GOOGLE.PMETADATA));
    }

    // -----------------------------------

    /** An array of {@link VkHdrSmpteSt209450GOOGLE} structs. */
    public static class Buffer extends StructBuffer<VkHdrSmpteSt209450GOOGLE, Buffer> implements NativeResource {

        private static final VkHdrSmpteSt209450GOOGLE ELEMENT_FACTORY = VkHdrSmpteSt209450GOOGLE.create(-1L);

        /**
         * Creates a new {@code VkHdrSmpteSt209450GOOGLE.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link VkHdrSmpteSt209450GOOGLE#SIZEOF}, and its mark will be undefined.</p>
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
        protected VkHdrSmpteSt209450GOOGLE getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code sType} field. */
        public @NativeType("VkStructureType") int sType() { return VkHdrSmpteSt209450GOOGLE.nsType(address()); }
        /** @return the value of the {@code pNext} field. */
        public @NativeType("void const *") long pNext() { return VkHdrSmpteSt209450GOOGLE.npNext(address()); }
        /** @return the value of the {@code metadataSize} field. */
        public @NativeType("size_t") long metadataSize() { return VkHdrSmpteSt209450GOOGLE.nmetadataSize(address()); }
        /** @return a {@link ByteBuffer} view of the data pointed to by the {@code pMetadata} field. */
        public @NativeType("void const *") ByteBuffer pMetadata() { return VkHdrSmpteSt209450GOOGLE.npMetadata(address()); }
        /** @return the value of the {@code powerPreference} field. */
        public @NativeType("VkHdrSmpteSt209450PowerPreferenceGOOGLE") int powerPreference() { return VkHdrSmpteSt209450GOOGLE.npowerPreference(address()); }

        /** Sets the specified value to the {@code sType} field. */
        public VkHdrSmpteSt209450GOOGLE.Buffer sType(@NativeType("VkStructureType") int value) { VkHdrSmpteSt209450GOOGLE.nsType(address(), value); return this; }
        /** Sets the {@link GOOGLEHdrSmpteSt209450Metadata#VK_STRUCTURE_TYPE_HDR_SMPTE_ST_209450_GOOGLE STRUCTURE_TYPE_HDR_SMPTE_ST_209450_GOOGLE} value to the {@code sType} field. */
        public VkHdrSmpteSt209450GOOGLE.Buffer sType$Default() { return sType(GOOGLEHdrSmpteSt209450Metadata.VK_STRUCTURE_TYPE_HDR_SMPTE_ST_209450_GOOGLE); }
        /** Sets the specified value to the {@code pNext} field. */
        public VkHdrSmpteSt209450GOOGLE.Buffer pNext(@NativeType("void const *") long value) { VkHdrSmpteSt209450GOOGLE.npNext(address(), value); return this; }
        /** Sets the address of the specified {@link ByteBuffer} to the {@code pMetadata} field. */
        public VkHdrSmpteSt209450GOOGLE.Buffer pMetadata(@NativeType("void const *") ByteBuffer value) { VkHdrSmpteSt209450GOOGLE.npMetadata(address(), value); return this; }
        /** Sets the specified value to the {@code powerPreference} field. */
        public VkHdrSmpteSt209450GOOGLE.Buffer powerPreference(@NativeType("VkHdrSmpteSt209450PowerPreferenceGOOGLE") int value) { VkHdrSmpteSt209450GOOGLE.npowerPreference(address(), value); return this; }

    }

}