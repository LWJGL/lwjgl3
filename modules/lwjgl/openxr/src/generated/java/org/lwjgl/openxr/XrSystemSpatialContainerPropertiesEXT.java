/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.MemoryStack.*;

/**
 * <pre>{@code
 * struct XrSystemSpatialContainerPropertiesEXT {
 *     XrStructureType type;
 *     void * next;
 *     uint32_t maxSpatialContainerCount;
 *     XrBool32 supportsBounded;
 *     XrBool32 supportsImmersive;
 * }}</pre>
 */
public class XrSystemSpatialContainerPropertiesEXT extends Struct<XrSystemSpatialContainerPropertiesEXT> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        MAXSPATIALCONTAINERCOUNT,
        SUPPORTSBOUNDED,
        SUPPORTSIMMERSIVE;

    static {
        Layout layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(4),
            __member(4),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        NEXT = layout.offsetof(1);
        MAXSPATIALCONTAINERCOUNT = layout.offsetof(2);
        SUPPORTSBOUNDED = layout.offsetof(3);
        SUPPORTSIMMERSIVE = layout.offsetof(4);
    }

    protected XrSystemSpatialContainerPropertiesEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrSystemSpatialContainerPropertiesEXT create(long address, @Nullable ByteBuffer container) {
        return new XrSystemSpatialContainerPropertiesEXT(address, container);
    }

    /**
     * Creates a {@code XrSystemSpatialContainerPropertiesEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrSystemSpatialContainerPropertiesEXT(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code type} field. */
    @NativeType("XrStructureType")
    public int type() { return ntype(address()); }
    /** @return the value of the {@code next} field. */
    @NativeType("void *")
    public long next() { return nnext(address()); }
    /** @return the value of the {@code maxSpatialContainerCount} field. */
    @NativeType("uint32_t")
    public int maxSpatialContainerCount() { return nmaxSpatialContainerCount(address()); }
    /** @return the value of the {@code supportsBounded} field. */
    @NativeType("XrBool32")
    public boolean supportsBounded() { return nsupportsBounded(address()) != 0; }
    /** @return the value of the {@code supportsImmersive} field. */
    @NativeType("XrBool32")
    public boolean supportsImmersive() { return nsupportsImmersive(address()) != 0; }

    /** Sets the specified value to the {@code type} field. */
    public XrSystemSpatialContainerPropertiesEXT type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link EXTSpatialContainer#XR_TYPE_SYSTEM_SPATIAL_CONTAINER_PROPERTIES_EXT TYPE_SYSTEM_SPATIAL_CONTAINER_PROPERTIES_EXT} value to the {@code type} field. */
    public XrSystemSpatialContainerPropertiesEXT type$Default() { return type(EXTSpatialContainer.XR_TYPE_SYSTEM_SPATIAL_CONTAINER_PROPERTIES_EXT); }
    /** Sets the specified value to the {@code next} field. */
    public XrSystemSpatialContainerPropertiesEXT next(@NativeType("void *") long value) { nnext(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrSystemSpatialContainerPropertiesEXT set(
        int type,
        long next
    ) {
        type(type);
        next(next);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrSystemSpatialContainerPropertiesEXT set(XrSystemSpatialContainerPropertiesEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrSystemSpatialContainerPropertiesEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrSystemSpatialContainerPropertiesEXT malloc() {
        return new XrSystemSpatialContainerPropertiesEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrSystemSpatialContainerPropertiesEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrSystemSpatialContainerPropertiesEXT calloc() {
        return new XrSystemSpatialContainerPropertiesEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrSystemSpatialContainerPropertiesEXT} instance allocated with {@link BufferUtils}. */
    public static XrSystemSpatialContainerPropertiesEXT create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrSystemSpatialContainerPropertiesEXT(memAddress(container), container);
    }

    /** Returns a new {@code XrSystemSpatialContainerPropertiesEXT} instance for the specified memory address. */
    public static XrSystemSpatialContainerPropertiesEXT create(long address) {
        return new XrSystemSpatialContainerPropertiesEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrSystemSpatialContainerPropertiesEXT createSafe(long address) {
        return address == NULL ? null : new XrSystemSpatialContainerPropertiesEXT(address, null);
    }

    /**
     * Returns a new {@link XrSystemSpatialContainerPropertiesEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSystemSpatialContainerPropertiesEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrSystemSpatialContainerPropertiesEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSystemSpatialContainerPropertiesEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSystemSpatialContainerPropertiesEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrSystemSpatialContainerPropertiesEXT.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrSystemSpatialContainerPropertiesEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrSystemSpatialContainerPropertiesEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrSystemSpatialContainerPropertiesEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrSystemSpatialContainerPropertiesEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSystemSpatialContainerPropertiesEXT malloc(MemoryStack stack) {
        return new XrSystemSpatialContainerPropertiesEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrSystemSpatialContainerPropertiesEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSystemSpatialContainerPropertiesEXT calloc(MemoryStack stack) {
        return new XrSystemSpatialContainerPropertiesEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrSystemSpatialContainerPropertiesEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSystemSpatialContainerPropertiesEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSystemSpatialContainerPropertiesEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSystemSpatialContainerPropertiesEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrSystemSpatialContainerPropertiesEXT.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrSystemSpatialContainerPropertiesEXT.NEXT); }
    /** Unsafe version of {@link #maxSpatialContainerCount}. */
    public static int nmaxSpatialContainerCount(long struct) { return memGetInt(struct + XrSystemSpatialContainerPropertiesEXT.MAXSPATIALCONTAINERCOUNT); }
    /** Unsafe version of {@link #supportsBounded}. */
    public static int nsupportsBounded(long struct) { return memGetInt(struct + XrSystemSpatialContainerPropertiesEXT.SUPPORTSBOUNDED); }
    /** Unsafe version of {@link #supportsImmersive}. */
    public static int nsupportsImmersive(long struct) { return memGetInt(struct + XrSystemSpatialContainerPropertiesEXT.SUPPORTSIMMERSIVE); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrSystemSpatialContainerPropertiesEXT.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrSystemSpatialContainerPropertiesEXT.NEXT, value); }

    // -----------------------------------

    /** An array of {@link XrSystemSpatialContainerPropertiesEXT} structs. */
    public static class Buffer extends StructBuffer<XrSystemSpatialContainerPropertiesEXT, Buffer> implements NativeResource {

        private static final XrSystemSpatialContainerPropertiesEXT ELEMENT_FACTORY = XrSystemSpatialContainerPropertiesEXT.create(-1L);

        /**
         * Creates a new {@code XrSystemSpatialContainerPropertiesEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrSystemSpatialContainerPropertiesEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrSystemSpatialContainerPropertiesEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrSystemSpatialContainerPropertiesEXT.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void *")
        public long next() { return XrSystemSpatialContainerPropertiesEXT.nnext(address()); }
        /** @return the value of the {@code maxSpatialContainerCount} field. */
        @NativeType("uint32_t")
        public int maxSpatialContainerCount() { return XrSystemSpatialContainerPropertiesEXT.nmaxSpatialContainerCount(address()); }
        /** @return the value of the {@code supportsBounded} field. */
        @NativeType("XrBool32")
        public boolean supportsBounded() { return XrSystemSpatialContainerPropertiesEXT.nsupportsBounded(address()) != 0; }
        /** @return the value of the {@code supportsImmersive} field. */
        @NativeType("XrBool32")
        public boolean supportsImmersive() { return XrSystemSpatialContainerPropertiesEXT.nsupportsImmersive(address()) != 0; }

        /** Sets the specified value to the {@code type} field. */
        public XrSystemSpatialContainerPropertiesEXT.Buffer type(@NativeType("XrStructureType") int value) { XrSystemSpatialContainerPropertiesEXT.ntype(address(), value); return this; }
        /** Sets the {@link EXTSpatialContainer#XR_TYPE_SYSTEM_SPATIAL_CONTAINER_PROPERTIES_EXT TYPE_SYSTEM_SPATIAL_CONTAINER_PROPERTIES_EXT} value to the {@code type} field. */
        public XrSystemSpatialContainerPropertiesEXT.Buffer type$Default() { return type(EXTSpatialContainer.XR_TYPE_SYSTEM_SPATIAL_CONTAINER_PROPERTIES_EXT); }
        /** Sets the specified value to the {@code next} field. */
        public XrSystemSpatialContainerPropertiesEXT.Buffer next(@NativeType("void *") long value) { XrSystemSpatialContainerPropertiesEXT.nnext(address(), value); return this; }

    }

}