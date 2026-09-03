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
 * struct XrSessionCreateInfoSpatialContainersEXT {
 *     XrStructureType type;
 *     void const * next;
 * }}</pre>
 */
public class XrSessionCreateInfoSpatialContainersEXT extends Struct<XrSessionCreateInfoSpatialContainersEXT> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT;

    static {
        Layout layout = __struct(
            __member(4),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        NEXT = layout.offsetof(1);
    }

    protected XrSessionCreateInfoSpatialContainersEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrSessionCreateInfoSpatialContainersEXT create(long address, @Nullable ByteBuffer container) {
        return new XrSessionCreateInfoSpatialContainersEXT(address, container);
    }

    /**
     * Creates a {@code XrSessionCreateInfoSpatialContainersEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrSessionCreateInfoSpatialContainersEXT(ByteBuffer container) {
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

    /** Sets the specified value to the {@code type} field. */
    public XrSessionCreateInfoSpatialContainersEXT type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link EXTSpatialContainer#XR_TYPE_SESSION_CREATE_INFO_SPATIAL_CONTAINERS_EXT TYPE_SESSION_CREATE_INFO_SPATIAL_CONTAINERS_EXT} value to the {@code type} field. */
    public XrSessionCreateInfoSpatialContainersEXT type$Default() { return type(EXTSpatialContainer.XR_TYPE_SESSION_CREATE_INFO_SPATIAL_CONTAINERS_EXT); }
    /** Sets the specified value to the {@code next} field. */
    public XrSessionCreateInfoSpatialContainersEXT next(@NativeType("void const *") long value) { nnext(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrSessionCreateInfoSpatialContainersEXT set(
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
    public XrSessionCreateInfoSpatialContainersEXT set(XrSessionCreateInfoSpatialContainersEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrSessionCreateInfoSpatialContainersEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrSessionCreateInfoSpatialContainersEXT malloc() {
        return new XrSessionCreateInfoSpatialContainersEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrSessionCreateInfoSpatialContainersEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrSessionCreateInfoSpatialContainersEXT calloc() {
        return new XrSessionCreateInfoSpatialContainersEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrSessionCreateInfoSpatialContainersEXT} instance allocated with {@link BufferUtils}. */
    public static XrSessionCreateInfoSpatialContainersEXT create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrSessionCreateInfoSpatialContainersEXT(memAddress(container), container);
    }

    /** Returns a new {@code XrSessionCreateInfoSpatialContainersEXT} instance for the specified memory address. */
    public static XrSessionCreateInfoSpatialContainersEXT create(long address) {
        return new XrSessionCreateInfoSpatialContainersEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrSessionCreateInfoSpatialContainersEXT createSafe(long address) {
        return address == NULL ? null : new XrSessionCreateInfoSpatialContainersEXT(address, null);
    }

    /**
     * Returns a new {@link XrSessionCreateInfoSpatialContainersEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSessionCreateInfoSpatialContainersEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrSessionCreateInfoSpatialContainersEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSessionCreateInfoSpatialContainersEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSessionCreateInfoSpatialContainersEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrSessionCreateInfoSpatialContainersEXT.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrSessionCreateInfoSpatialContainersEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrSessionCreateInfoSpatialContainersEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrSessionCreateInfoSpatialContainersEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrSessionCreateInfoSpatialContainersEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSessionCreateInfoSpatialContainersEXT malloc(MemoryStack stack) {
        return new XrSessionCreateInfoSpatialContainersEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrSessionCreateInfoSpatialContainersEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSessionCreateInfoSpatialContainersEXT calloc(MemoryStack stack) {
        return new XrSessionCreateInfoSpatialContainersEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrSessionCreateInfoSpatialContainersEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSessionCreateInfoSpatialContainersEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSessionCreateInfoSpatialContainersEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSessionCreateInfoSpatialContainersEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrSessionCreateInfoSpatialContainersEXT.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrSessionCreateInfoSpatialContainersEXT.NEXT); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrSessionCreateInfoSpatialContainersEXT.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrSessionCreateInfoSpatialContainersEXT.NEXT, value); }

    // -----------------------------------

    /** An array of {@link XrSessionCreateInfoSpatialContainersEXT} structs. */
    public static class Buffer extends StructBuffer<XrSessionCreateInfoSpatialContainersEXT, Buffer> implements NativeResource {

        private static final XrSessionCreateInfoSpatialContainersEXT ELEMENT_FACTORY = XrSessionCreateInfoSpatialContainersEXT.create(-1L);

        /**
         * Creates a new {@code XrSessionCreateInfoSpatialContainersEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrSessionCreateInfoSpatialContainersEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrSessionCreateInfoSpatialContainersEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrSessionCreateInfoSpatialContainersEXT.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void const *")
        public long next() { return XrSessionCreateInfoSpatialContainersEXT.nnext(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrSessionCreateInfoSpatialContainersEXT.Buffer type(@NativeType("XrStructureType") int value) { XrSessionCreateInfoSpatialContainersEXT.ntype(address(), value); return this; }
        /** Sets the {@link EXTSpatialContainer#XR_TYPE_SESSION_CREATE_INFO_SPATIAL_CONTAINERS_EXT TYPE_SESSION_CREATE_INFO_SPATIAL_CONTAINERS_EXT} value to the {@code type} field. */
        public XrSessionCreateInfoSpatialContainersEXT.Buffer type$Default() { return type(EXTSpatialContainer.XR_TYPE_SESSION_CREATE_INFO_SPATIAL_CONTAINERS_EXT); }
        /** Sets the specified value to the {@code next} field. */
        public XrSessionCreateInfoSpatialContainersEXT.Buffer next(@NativeType("void const *") long value) { XrSessionCreateInfoSpatialContainersEXT.nnext(address(), value); return this; }

    }

}