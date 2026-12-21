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
 * struct XrAppConsumedSwapchainImageReleaseInfoEXT {
 *     XrStructureType type;
 *     void const * next;
 * }}</pre>
 */
public class XrAppConsumedSwapchainImageReleaseInfoEXT extends Struct<XrAppConsumedSwapchainImageReleaseInfoEXT> implements NativeResource {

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

    protected XrAppConsumedSwapchainImageReleaseInfoEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrAppConsumedSwapchainImageReleaseInfoEXT create(long address, @Nullable ByteBuffer container) {
        return new XrAppConsumedSwapchainImageReleaseInfoEXT(address, container);
    }

    /**
     * Creates a {@code XrAppConsumedSwapchainImageReleaseInfoEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrAppConsumedSwapchainImageReleaseInfoEXT(ByteBuffer container) {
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
    public XrAppConsumedSwapchainImageReleaseInfoEXT type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link EXTAppConsumedSwapchain#XR_TYPE_APP_CONSUMED_SWAPCHAIN_IMAGE_RELEASE_INFO_EXT TYPE_APP_CONSUMED_SWAPCHAIN_IMAGE_RELEASE_INFO_EXT} value to the {@code type} field. */
    public XrAppConsumedSwapchainImageReleaseInfoEXT type$Default() { return type(EXTAppConsumedSwapchain.XR_TYPE_APP_CONSUMED_SWAPCHAIN_IMAGE_RELEASE_INFO_EXT); }
    /** Sets the specified value to the {@code next} field. */
    public XrAppConsumedSwapchainImageReleaseInfoEXT next(@NativeType("void const *") long value) { nnext(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrAppConsumedSwapchainImageReleaseInfoEXT set(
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
    public XrAppConsumedSwapchainImageReleaseInfoEXT set(XrAppConsumedSwapchainImageReleaseInfoEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrAppConsumedSwapchainImageReleaseInfoEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrAppConsumedSwapchainImageReleaseInfoEXT malloc() {
        return new XrAppConsumedSwapchainImageReleaseInfoEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrAppConsumedSwapchainImageReleaseInfoEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrAppConsumedSwapchainImageReleaseInfoEXT calloc() {
        return new XrAppConsumedSwapchainImageReleaseInfoEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrAppConsumedSwapchainImageReleaseInfoEXT} instance allocated with {@link BufferUtils}. */
    public static XrAppConsumedSwapchainImageReleaseInfoEXT create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrAppConsumedSwapchainImageReleaseInfoEXT(memAddress(container), container);
    }

    /** Returns a new {@code XrAppConsumedSwapchainImageReleaseInfoEXT} instance for the specified memory address. */
    public static XrAppConsumedSwapchainImageReleaseInfoEXT create(long address) {
        return new XrAppConsumedSwapchainImageReleaseInfoEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrAppConsumedSwapchainImageReleaseInfoEXT createSafe(long address) {
        return address == NULL ? null : new XrAppConsumedSwapchainImageReleaseInfoEXT(address, null);
    }

    /**
     * Returns a new {@link XrAppConsumedSwapchainImageReleaseInfoEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrAppConsumedSwapchainImageReleaseInfoEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrAppConsumedSwapchainImageReleaseInfoEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrAppConsumedSwapchainImageReleaseInfoEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrAppConsumedSwapchainImageReleaseInfoEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrAppConsumedSwapchainImageReleaseInfoEXT.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrAppConsumedSwapchainImageReleaseInfoEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrAppConsumedSwapchainImageReleaseInfoEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrAppConsumedSwapchainImageReleaseInfoEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrAppConsumedSwapchainImageReleaseInfoEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrAppConsumedSwapchainImageReleaseInfoEXT malloc(MemoryStack stack) {
        return new XrAppConsumedSwapchainImageReleaseInfoEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrAppConsumedSwapchainImageReleaseInfoEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrAppConsumedSwapchainImageReleaseInfoEXT calloc(MemoryStack stack) {
        return new XrAppConsumedSwapchainImageReleaseInfoEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrAppConsumedSwapchainImageReleaseInfoEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrAppConsumedSwapchainImageReleaseInfoEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrAppConsumedSwapchainImageReleaseInfoEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrAppConsumedSwapchainImageReleaseInfoEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type() type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrAppConsumedSwapchainImageReleaseInfoEXT.TYPE); }
    /** Unsafe version of {@link #next() next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrAppConsumedSwapchainImageReleaseInfoEXT.NEXT); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrAppConsumedSwapchainImageReleaseInfoEXT.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrAppConsumedSwapchainImageReleaseInfoEXT.NEXT, value); }

    // -----------------------------------

    /** An array of {@link XrAppConsumedSwapchainImageReleaseInfoEXT} structs. */
    public static class Buffer extends StructBuffer<XrAppConsumedSwapchainImageReleaseInfoEXT, Buffer> implements NativeResource {

        private static final XrAppConsumedSwapchainImageReleaseInfoEXT ELEMENT_FACTORY = XrAppConsumedSwapchainImageReleaseInfoEXT.create(-1L);

        /**
         * Creates a new {@code XrAppConsumedSwapchainImageReleaseInfoEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrAppConsumedSwapchainImageReleaseInfoEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrAppConsumedSwapchainImageReleaseInfoEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        public @NativeType("XrStructureType") int type() { return XrAppConsumedSwapchainImageReleaseInfoEXT.ntype(address()); }
        /** @return the value of the {@code next} field. */
        public @NativeType("void const *") long next() { return XrAppConsumedSwapchainImageReleaseInfoEXT.nnext(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrAppConsumedSwapchainImageReleaseInfoEXT.Buffer type(@NativeType("XrStructureType") int value) { XrAppConsumedSwapchainImageReleaseInfoEXT.ntype(address(), value); return this; }
        /** Sets the {@link EXTAppConsumedSwapchain#XR_TYPE_APP_CONSUMED_SWAPCHAIN_IMAGE_RELEASE_INFO_EXT TYPE_APP_CONSUMED_SWAPCHAIN_IMAGE_RELEASE_INFO_EXT} value to the {@code type} field. */
        public XrAppConsumedSwapchainImageReleaseInfoEXT.Buffer type$Default() { return type(EXTAppConsumedSwapchain.XR_TYPE_APP_CONSUMED_SWAPCHAIN_IMAGE_RELEASE_INFO_EXT); }
        /** Sets the specified value to the {@code next} field. */
        public XrAppConsumedSwapchainImageReleaseInfoEXT.Buffer next(@NativeType("void const *") long value) { XrAppConsumedSwapchainImageReleaseInfoEXT.nnext(address(), value); return this; }

    }

}