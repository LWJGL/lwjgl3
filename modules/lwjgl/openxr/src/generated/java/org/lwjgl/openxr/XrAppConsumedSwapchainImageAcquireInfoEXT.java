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
 * struct XrAppConsumedSwapchainImageAcquireInfoEXT {
 *     XrStructureType type;
 *     void const * next;
 * }}</pre>
 */
public class XrAppConsumedSwapchainImageAcquireInfoEXT extends Struct<XrAppConsumedSwapchainImageAcquireInfoEXT> implements NativeResource {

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

    protected XrAppConsumedSwapchainImageAcquireInfoEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrAppConsumedSwapchainImageAcquireInfoEXT create(long address, @Nullable ByteBuffer container) {
        return new XrAppConsumedSwapchainImageAcquireInfoEXT(address, container);
    }

    /**
     * Creates a {@code XrAppConsumedSwapchainImageAcquireInfoEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrAppConsumedSwapchainImageAcquireInfoEXT(ByteBuffer container) {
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
    public XrAppConsumedSwapchainImageAcquireInfoEXT type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link EXTAppConsumedSwapchain#XR_TYPE_APP_CONSUMED_SWAPCHAIN_IMAGE_ACQUIRE_INFO_EXT TYPE_APP_CONSUMED_SWAPCHAIN_IMAGE_ACQUIRE_INFO_EXT} value to the {@code type} field. */
    public XrAppConsumedSwapchainImageAcquireInfoEXT type$Default() { return type(EXTAppConsumedSwapchain.XR_TYPE_APP_CONSUMED_SWAPCHAIN_IMAGE_ACQUIRE_INFO_EXT); }
    /** Sets the specified value to the {@code next} field. */
    public XrAppConsumedSwapchainImageAcquireInfoEXT next(@NativeType("void const *") long value) { nnext(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrAppConsumedSwapchainImageAcquireInfoEXT set(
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
    public XrAppConsumedSwapchainImageAcquireInfoEXT set(XrAppConsumedSwapchainImageAcquireInfoEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrAppConsumedSwapchainImageAcquireInfoEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrAppConsumedSwapchainImageAcquireInfoEXT malloc() {
        return new XrAppConsumedSwapchainImageAcquireInfoEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrAppConsumedSwapchainImageAcquireInfoEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrAppConsumedSwapchainImageAcquireInfoEXT calloc() {
        return new XrAppConsumedSwapchainImageAcquireInfoEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrAppConsumedSwapchainImageAcquireInfoEXT} instance allocated with {@link BufferUtils}. */
    public static XrAppConsumedSwapchainImageAcquireInfoEXT create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrAppConsumedSwapchainImageAcquireInfoEXT(memAddress(container), container);
    }

    /** Returns a new {@code XrAppConsumedSwapchainImageAcquireInfoEXT} instance for the specified memory address. */
    public static XrAppConsumedSwapchainImageAcquireInfoEXT create(long address) {
        return new XrAppConsumedSwapchainImageAcquireInfoEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrAppConsumedSwapchainImageAcquireInfoEXT createSafe(long address) {
        return address == NULL ? null : new XrAppConsumedSwapchainImageAcquireInfoEXT(address, null);
    }

    /**
     * Returns a new {@link XrAppConsumedSwapchainImageAcquireInfoEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrAppConsumedSwapchainImageAcquireInfoEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrAppConsumedSwapchainImageAcquireInfoEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrAppConsumedSwapchainImageAcquireInfoEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrAppConsumedSwapchainImageAcquireInfoEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrAppConsumedSwapchainImageAcquireInfoEXT.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrAppConsumedSwapchainImageAcquireInfoEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrAppConsumedSwapchainImageAcquireInfoEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrAppConsumedSwapchainImageAcquireInfoEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrAppConsumedSwapchainImageAcquireInfoEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrAppConsumedSwapchainImageAcquireInfoEXT malloc(MemoryStack stack) {
        return new XrAppConsumedSwapchainImageAcquireInfoEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrAppConsumedSwapchainImageAcquireInfoEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrAppConsumedSwapchainImageAcquireInfoEXT calloc(MemoryStack stack) {
        return new XrAppConsumedSwapchainImageAcquireInfoEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrAppConsumedSwapchainImageAcquireInfoEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrAppConsumedSwapchainImageAcquireInfoEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrAppConsumedSwapchainImageAcquireInfoEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrAppConsumedSwapchainImageAcquireInfoEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type() type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrAppConsumedSwapchainImageAcquireInfoEXT.TYPE); }
    /** Unsafe version of {@link #next() next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrAppConsumedSwapchainImageAcquireInfoEXT.NEXT); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrAppConsumedSwapchainImageAcquireInfoEXT.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrAppConsumedSwapchainImageAcquireInfoEXT.NEXT, value); }

    // -----------------------------------

    /** An array of {@link XrAppConsumedSwapchainImageAcquireInfoEXT} structs. */
    public static class Buffer extends StructBuffer<XrAppConsumedSwapchainImageAcquireInfoEXT, Buffer> implements NativeResource {

        private static final XrAppConsumedSwapchainImageAcquireInfoEXT ELEMENT_FACTORY = XrAppConsumedSwapchainImageAcquireInfoEXT.create(-1L);

        /**
         * Creates a new {@code XrAppConsumedSwapchainImageAcquireInfoEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrAppConsumedSwapchainImageAcquireInfoEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrAppConsumedSwapchainImageAcquireInfoEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        public @NativeType("XrStructureType") int type() { return XrAppConsumedSwapchainImageAcquireInfoEXT.ntype(address()); }
        /** @return the value of the {@code next} field. */
        public @NativeType("void const *") long next() { return XrAppConsumedSwapchainImageAcquireInfoEXT.nnext(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrAppConsumedSwapchainImageAcquireInfoEXT.Buffer type(@NativeType("XrStructureType") int value) { XrAppConsumedSwapchainImageAcquireInfoEXT.ntype(address(), value); return this; }
        /** Sets the {@link EXTAppConsumedSwapchain#XR_TYPE_APP_CONSUMED_SWAPCHAIN_IMAGE_ACQUIRE_INFO_EXT TYPE_APP_CONSUMED_SWAPCHAIN_IMAGE_ACQUIRE_INFO_EXT} value to the {@code type} field. */
        public XrAppConsumedSwapchainImageAcquireInfoEXT.Buffer type$Default() { return type(EXTAppConsumedSwapchain.XR_TYPE_APP_CONSUMED_SWAPCHAIN_IMAGE_ACQUIRE_INFO_EXT); }
        /** Sets the specified value to the {@code next} field. */
        public XrAppConsumedSwapchainImageAcquireInfoEXT.Buffer next(@NativeType("void const *") long value) { XrAppConsumedSwapchainImageAcquireInfoEXT.nnext(address(), value); return this; }

    }

}