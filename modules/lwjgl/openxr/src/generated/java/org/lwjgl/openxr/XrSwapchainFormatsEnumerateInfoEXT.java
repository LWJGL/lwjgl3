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

/**
 * <pre>{@code
 * struct XrSwapchainFormatsEnumerateInfoEXT {
 *     XrStructureType type;
 *     void const * next;
 * }}</pre>
 */
public class XrSwapchainFormatsEnumerateInfoEXT extends Struct<XrSwapchainFormatsEnumerateInfoEXT> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT;

    static {
        var layout = __struct(
            __member(4),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        NEXT = layout.offsetof(1);
    }

    protected XrSwapchainFormatsEnumerateInfoEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrSwapchainFormatsEnumerateInfoEXT create(long address, @Nullable ByteBuffer container) {
        return new XrSwapchainFormatsEnumerateInfoEXT(address, container);
    }

    /**
     * Creates a {@code XrSwapchainFormatsEnumerateInfoEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrSwapchainFormatsEnumerateInfoEXT(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code type} field. */
    public @NativeType("XrStructureType") int type() { return ntype(address()); }
    /** @return the value of the {@code next} field. */
    public @NativeType("void const *") long next() { return nnext(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrSwapchainFormatsEnumerateInfoEXT type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link EXTEnumerateSwapchainFormats2#XR_TYPE_SWAPCHAIN_FORMATS_ENUMERATE_INFO_EXT TYPE_SWAPCHAIN_FORMATS_ENUMERATE_INFO_EXT} value to the {@code type} field. */
    public XrSwapchainFormatsEnumerateInfoEXT type$Default() { return type(EXTEnumerateSwapchainFormats2.XR_TYPE_SWAPCHAIN_FORMATS_ENUMERATE_INFO_EXT); }
    /** Sets the specified value to the {@code next} field. */
    public XrSwapchainFormatsEnumerateInfoEXT next(@NativeType("void const *") long value) { nnext(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrSwapchainFormatsEnumerateInfoEXT set(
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
    public XrSwapchainFormatsEnumerateInfoEXT set(XrSwapchainFormatsEnumerateInfoEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrSwapchainFormatsEnumerateInfoEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrSwapchainFormatsEnumerateInfoEXT malloc() {
        return new XrSwapchainFormatsEnumerateInfoEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrSwapchainFormatsEnumerateInfoEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrSwapchainFormatsEnumerateInfoEXT calloc() {
        return new XrSwapchainFormatsEnumerateInfoEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrSwapchainFormatsEnumerateInfoEXT} instance allocated with {@link BufferUtils}. */
    public static XrSwapchainFormatsEnumerateInfoEXT create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrSwapchainFormatsEnumerateInfoEXT(memAddress(container), container);
    }

    /** Returns a new {@code XrSwapchainFormatsEnumerateInfoEXT} instance for the specified memory address. */
    public static XrSwapchainFormatsEnumerateInfoEXT create(long address) {
        return new XrSwapchainFormatsEnumerateInfoEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrSwapchainFormatsEnumerateInfoEXT createSafe(long address) {
        return address == NULL ? null : new XrSwapchainFormatsEnumerateInfoEXT(address, null);
    }

    /**
     * Returns a new {@link XrSwapchainFormatsEnumerateInfoEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSwapchainFormatsEnumerateInfoEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrSwapchainFormatsEnumerateInfoEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSwapchainFormatsEnumerateInfoEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSwapchainFormatsEnumerateInfoEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrSwapchainFormatsEnumerateInfoEXT.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrSwapchainFormatsEnumerateInfoEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrSwapchainFormatsEnumerateInfoEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrSwapchainFormatsEnumerateInfoEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrSwapchainFormatsEnumerateInfoEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSwapchainFormatsEnumerateInfoEXT malloc(MemoryStack stack) {
        return new XrSwapchainFormatsEnumerateInfoEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrSwapchainFormatsEnumerateInfoEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSwapchainFormatsEnumerateInfoEXT calloc(MemoryStack stack) {
        return new XrSwapchainFormatsEnumerateInfoEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrSwapchainFormatsEnumerateInfoEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSwapchainFormatsEnumerateInfoEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSwapchainFormatsEnumerateInfoEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSwapchainFormatsEnumerateInfoEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type() type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrSwapchainFormatsEnumerateInfoEXT.TYPE); }
    /** Unsafe version of {@link #next() next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrSwapchainFormatsEnumerateInfoEXT.NEXT); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrSwapchainFormatsEnumerateInfoEXT.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrSwapchainFormatsEnumerateInfoEXT.NEXT, value); }

    // -----------------------------------

    /** An array of {@link XrSwapchainFormatsEnumerateInfoEXT} structs. */
    public static class Buffer extends StructBuffer<XrSwapchainFormatsEnumerateInfoEXT, Buffer> implements NativeResource {

        private static final XrSwapchainFormatsEnumerateInfoEXT ELEMENT_FACTORY = XrSwapchainFormatsEnumerateInfoEXT.create(-1L);

        /**
         * Creates a new {@code XrSwapchainFormatsEnumerateInfoEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrSwapchainFormatsEnumerateInfoEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrSwapchainFormatsEnumerateInfoEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        public @NativeType("XrStructureType") int type() { return XrSwapchainFormatsEnumerateInfoEXT.ntype(address()); }
        /** @return the value of the {@code next} field. */
        public @NativeType("void const *") long next() { return XrSwapchainFormatsEnumerateInfoEXT.nnext(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrSwapchainFormatsEnumerateInfoEXT.Buffer type(@NativeType("XrStructureType") int value) { XrSwapchainFormatsEnumerateInfoEXT.ntype(address(), value); return this; }
        /** Sets the {@link EXTEnumerateSwapchainFormats2#XR_TYPE_SWAPCHAIN_FORMATS_ENUMERATE_INFO_EXT TYPE_SWAPCHAIN_FORMATS_ENUMERATE_INFO_EXT} value to the {@code type} field. */
        public XrSwapchainFormatsEnumerateInfoEXT.Buffer type$Default() { return type(EXTEnumerateSwapchainFormats2.XR_TYPE_SWAPCHAIN_FORMATS_ENUMERATE_INFO_EXT); }
        /** Sets the specified value to the {@code next} field. */
        public XrSwapchainFormatsEnumerateInfoEXT.Buffer next(@NativeType("void const *") long value) { XrSwapchainFormatsEnumerateInfoEXT.nnext(address(), value); return this; }

    }

}