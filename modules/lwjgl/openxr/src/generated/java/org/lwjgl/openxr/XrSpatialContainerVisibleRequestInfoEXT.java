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
 * struct XrSpatialContainerVisibleRequestInfoEXT {
 *     XrStructureType type;
 *     void const * next;
 *     XrBool32 visible;
 * }}</pre>
 */
public class XrSpatialContainerVisibleRequestInfoEXT extends Struct<XrSpatialContainerVisibleRequestInfoEXT> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        VISIBLE;

    static {
        Layout layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        NEXT = layout.offsetof(1);
        VISIBLE = layout.offsetof(2);
    }

    protected XrSpatialContainerVisibleRequestInfoEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrSpatialContainerVisibleRequestInfoEXT create(long address, @Nullable ByteBuffer container) {
        return new XrSpatialContainerVisibleRequestInfoEXT(address, container);
    }

    /**
     * Creates a {@code XrSpatialContainerVisibleRequestInfoEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrSpatialContainerVisibleRequestInfoEXT(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code type} field. */
    @NativeType("XrStructureType")
    public int type() { return ntype(address()); }
    /** @return the value of the {@code next} field. */
    @NativeType("void const *")
    public long next() { return nnext(address()); }
    /** @return the value of the {@code visible} field. */
    @NativeType("XrBool32")
    public boolean visible() { return nvisible(address()) != 0; }

    /** Sets the specified value to the {@code type} field. */
    public XrSpatialContainerVisibleRequestInfoEXT type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link EXTSpatialContainer#XR_TYPE_SPATIAL_CONTAINER_VISIBLE_REQUEST_INFO_EXT TYPE_SPATIAL_CONTAINER_VISIBLE_REQUEST_INFO_EXT} value to the {@code type} field. */
    public XrSpatialContainerVisibleRequestInfoEXT type$Default() { return type(EXTSpatialContainer.XR_TYPE_SPATIAL_CONTAINER_VISIBLE_REQUEST_INFO_EXT); }
    /** Sets the specified value to the {@code next} field. */
    public XrSpatialContainerVisibleRequestInfoEXT next(@NativeType("void const *") long value) { nnext(address(), value); return this; }
    /** Sets the specified value to the {@code visible} field. */
    public XrSpatialContainerVisibleRequestInfoEXT visible(@NativeType("XrBool32") boolean value) { nvisible(address(), value ? 1 : 0); return this; }

    /** Initializes this struct with the specified values. */
    public XrSpatialContainerVisibleRequestInfoEXT set(
        int type,
        long next,
        boolean visible
    ) {
        type(type);
        next(next);
        visible(visible);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrSpatialContainerVisibleRequestInfoEXT set(XrSpatialContainerVisibleRequestInfoEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrSpatialContainerVisibleRequestInfoEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrSpatialContainerVisibleRequestInfoEXT malloc() {
        return new XrSpatialContainerVisibleRequestInfoEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialContainerVisibleRequestInfoEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrSpatialContainerVisibleRequestInfoEXT calloc() {
        return new XrSpatialContainerVisibleRequestInfoEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialContainerVisibleRequestInfoEXT} instance allocated with {@link BufferUtils}. */
    public static XrSpatialContainerVisibleRequestInfoEXT create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrSpatialContainerVisibleRequestInfoEXT(memAddress(container), container);
    }

    /** Returns a new {@code XrSpatialContainerVisibleRequestInfoEXT} instance for the specified memory address. */
    public static XrSpatialContainerVisibleRequestInfoEXT create(long address) {
        return new XrSpatialContainerVisibleRequestInfoEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrSpatialContainerVisibleRequestInfoEXT createSafe(long address) {
        return address == NULL ? null : new XrSpatialContainerVisibleRequestInfoEXT(address, null);
    }

    /**
     * Returns a new {@link XrSpatialContainerVisibleRequestInfoEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerVisibleRequestInfoEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrSpatialContainerVisibleRequestInfoEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerVisibleRequestInfoEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialContainerVisibleRequestInfoEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerVisibleRequestInfoEXT.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrSpatialContainerVisibleRequestInfoEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerVisibleRequestInfoEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrSpatialContainerVisibleRequestInfoEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrSpatialContainerVisibleRequestInfoEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialContainerVisibleRequestInfoEXT malloc(MemoryStack stack) {
        return new XrSpatialContainerVisibleRequestInfoEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrSpatialContainerVisibleRequestInfoEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialContainerVisibleRequestInfoEXT calloc(MemoryStack stack) {
        return new XrSpatialContainerVisibleRequestInfoEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrSpatialContainerVisibleRequestInfoEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerVisibleRequestInfoEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialContainerVisibleRequestInfoEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerVisibleRequestInfoEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrSpatialContainerVisibleRequestInfoEXT.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrSpatialContainerVisibleRequestInfoEXT.NEXT); }
    /** Unsafe version of {@link #visible}. */
    public static int nvisible(long struct) { return memGetInt(struct + XrSpatialContainerVisibleRequestInfoEXT.VISIBLE); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrSpatialContainerVisibleRequestInfoEXT.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrSpatialContainerVisibleRequestInfoEXT.NEXT, value); }
    /** Unsafe version of {@link #visible(boolean) visible}. */
    public static void nvisible(long struct, int value) { memPutInt(struct + XrSpatialContainerVisibleRequestInfoEXT.VISIBLE, value); }

    // -----------------------------------

    /** An array of {@link XrSpatialContainerVisibleRequestInfoEXT} structs. */
    public static class Buffer extends StructBuffer<XrSpatialContainerVisibleRequestInfoEXT, Buffer> implements NativeResource {

        private static final XrSpatialContainerVisibleRequestInfoEXT ELEMENT_FACTORY = XrSpatialContainerVisibleRequestInfoEXT.create(-1L);

        /**
         * Creates a new {@code XrSpatialContainerVisibleRequestInfoEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrSpatialContainerVisibleRequestInfoEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrSpatialContainerVisibleRequestInfoEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrSpatialContainerVisibleRequestInfoEXT.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void const *")
        public long next() { return XrSpatialContainerVisibleRequestInfoEXT.nnext(address()); }
        /** @return the value of the {@code visible} field. */
        @NativeType("XrBool32")
        public boolean visible() { return XrSpatialContainerVisibleRequestInfoEXT.nvisible(address()) != 0; }

        /** Sets the specified value to the {@code type} field. */
        public XrSpatialContainerVisibleRequestInfoEXT.Buffer type(@NativeType("XrStructureType") int value) { XrSpatialContainerVisibleRequestInfoEXT.ntype(address(), value); return this; }
        /** Sets the {@link EXTSpatialContainer#XR_TYPE_SPATIAL_CONTAINER_VISIBLE_REQUEST_INFO_EXT TYPE_SPATIAL_CONTAINER_VISIBLE_REQUEST_INFO_EXT} value to the {@code type} field. */
        public XrSpatialContainerVisibleRequestInfoEXT.Buffer type$Default() { return type(EXTSpatialContainer.XR_TYPE_SPATIAL_CONTAINER_VISIBLE_REQUEST_INFO_EXT); }
        /** Sets the specified value to the {@code next} field. */
        public XrSpatialContainerVisibleRequestInfoEXT.Buffer next(@NativeType("void const *") long value) { XrSpatialContainerVisibleRequestInfoEXT.nnext(address(), value); return this; }
        /** Sets the specified value to the {@code visible} field. */
        public XrSpatialContainerVisibleRequestInfoEXT.Buffer visible(@NativeType("XrBool32") boolean value) { XrSpatialContainerVisibleRequestInfoEXT.nvisible(address(), value ? 1 : 0); return this; }

    }

}