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
 * struct XrAppConsumedSwapchainImageStateEXT {
 *     XrStructureType type;
 *     void * next;
 *     XrBool32 ready;
 *     XrBool32 unchanged;
 *     uint32_t imageIndex;
 * }}</pre>
 */
public class XrAppConsumedSwapchainImageStateEXT extends Struct<XrAppConsumedSwapchainImageStateEXT> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        READY,
        UNCHANGED,
        IMAGEINDEX;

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

        TYPE = layout.offsetof(0);
        NEXT = layout.offsetof(1);
        READY = layout.offsetof(2);
        UNCHANGED = layout.offsetof(3);
        IMAGEINDEX = layout.offsetof(4);
    }

    protected XrAppConsumedSwapchainImageStateEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrAppConsumedSwapchainImageStateEXT create(long address, @Nullable ByteBuffer container) {
        return new XrAppConsumedSwapchainImageStateEXT(address, container);
    }

    /**
     * Creates a {@code XrAppConsumedSwapchainImageStateEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrAppConsumedSwapchainImageStateEXT(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code type} field. */
    public @NativeType("XrStructureType") int type() { return ntype(address()); }
    /** @return the value of the {@code next} field. */
    public @NativeType("void *") long next() { return nnext(address()); }
    /** @return the value of the {@code ready} field. */
    public @NativeType("XrBool32") boolean ready() { return nready(address()) != 0; }
    /** @return the value of the {@code unchanged} field. */
    public @NativeType("XrBool32") boolean unchanged() { return nunchanged(address()) != 0; }
    /** @return the value of the {@code imageIndex} field. */
    public @NativeType("uint32_t") int imageIndex() { return nimageIndex(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrAppConsumedSwapchainImageStateEXT type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link EXTAppConsumedSwapchain#XR_TYPE_APP_CONSUMED_SWAPCHAIN_IMAGE_STATE_EXT TYPE_APP_CONSUMED_SWAPCHAIN_IMAGE_STATE_EXT} value to the {@code type} field. */
    public XrAppConsumedSwapchainImageStateEXT type$Default() { return type(EXTAppConsumedSwapchain.XR_TYPE_APP_CONSUMED_SWAPCHAIN_IMAGE_STATE_EXT); }
    /** Sets the specified value to the {@code next} field. */
    public XrAppConsumedSwapchainImageStateEXT next(@NativeType("void *") long value) { nnext(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrAppConsumedSwapchainImageStateEXT set(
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
    public XrAppConsumedSwapchainImageStateEXT set(XrAppConsumedSwapchainImageStateEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrAppConsumedSwapchainImageStateEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrAppConsumedSwapchainImageStateEXT malloc() {
        return new XrAppConsumedSwapchainImageStateEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrAppConsumedSwapchainImageStateEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrAppConsumedSwapchainImageStateEXT calloc() {
        return new XrAppConsumedSwapchainImageStateEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrAppConsumedSwapchainImageStateEXT} instance allocated with {@link BufferUtils}. */
    public static XrAppConsumedSwapchainImageStateEXT create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrAppConsumedSwapchainImageStateEXT(memAddress(container), container);
    }

    /** Returns a new {@code XrAppConsumedSwapchainImageStateEXT} instance for the specified memory address. */
    public static XrAppConsumedSwapchainImageStateEXT create(long address) {
        return new XrAppConsumedSwapchainImageStateEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrAppConsumedSwapchainImageStateEXT createSafe(long address) {
        return address == NULL ? null : new XrAppConsumedSwapchainImageStateEXT(address, null);
    }

    /**
     * Returns a new {@link XrAppConsumedSwapchainImageStateEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrAppConsumedSwapchainImageStateEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrAppConsumedSwapchainImageStateEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrAppConsumedSwapchainImageStateEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrAppConsumedSwapchainImageStateEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrAppConsumedSwapchainImageStateEXT.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrAppConsumedSwapchainImageStateEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrAppConsumedSwapchainImageStateEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrAppConsumedSwapchainImageStateEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrAppConsumedSwapchainImageStateEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrAppConsumedSwapchainImageStateEXT malloc(MemoryStack stack) {
        return new XrAppConsumedSwapchainImageStateEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrAppConsumedSwapchainImageStateEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrAppConsumedSwapchainImageStateEXT calloc(MemoryStack stack) {
        return new XrAppConsumedSwapchainImageStateEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrAppConsumedSwapchainImageStateEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrAppConsumedSwapchainImageStateEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrAppConsumedSwapchainImageStateEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrAppConsumedSwapchainImageStateEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type() type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrAppConsumedSwapchainImageStateEXT.TYPE); }
    /** Unsafe version of {@link #next() next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrAppConsumedSwapchainImageStateEXT.NEXT); }
    /** Unsafe version of {@link #ready() ready}. */
    public static int nready(long struct) { return memGetInt(struct + XrAppConsumedSwapchainImageStateEXT.READY); }
    /** Unsafe version of {@link #unchanged() unchanged}. */
    public static int nunchanged(long struct) { return memGetInt(struct + XrAppConsumedSwapchainImageStateEXT.UNCHANGED); }
    /** Unsafe version of {@link #imageIndex() imageIndex}. */
    public static int nimageIndex(long struct) { return memGetInt(struct + XrAppConsumedSwapchainImageStateEXT.IMAGEINDEX); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrAppConsumedSwapchainImageStateEXT.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrAppConsumedSwapchainImageStateEXT.NEXT, value); }

    // -----------------------------------

    /** An array of {@link XrAppConsumedSwapchainImageStateEXT} structs. */
    public static class Buffer extends StructBuffer<XrAppConsumedSwapchainImageStateEXT, Buffer> implements NativeResource {

        private static final XrAppConsumedSwapchainImageStateEXT ELEMENT_FACTORY = XrAppConsumedSwapchainImageStateEXT.create(-1L);

        /**
         * Creates a new {@code XrAppConsumedSwapchainImageStateEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrAppConsumedSwapchainImageStateEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrAppConsumedSwapchainImageStateEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        public @NativeType("XrStructureType") int type() { return XrAppConsumedSwapchainImageStateEXT.ntype(address()); }
        /** @return the value of the {@code next} field. */
        public @NativeType("void *") long next() { return XrAppConsumedSwapchainImageStateEXT.nnext(address()); }
        /** @return the value of the {@code ready} field. */
        public @NativeType("XrBool32") boolean ready() { return XrAppConsumedSwapchainImageStateEXT.nready(address()) != 0; }
        /** @return the value of the {@code unchanged} field. */
        public @NativeType("XrBool32") boolean unchanged() { return XrAppConsumedSwapchainImageStateEXT.nunchanged(address()) != 0; }
        /** @return the value of the {@code imageIndex} field. */
        public @NativeType("uint32_t") int imageIndex() { return XrAppConsumedSwapchainImageStateEXT.nimageIndex(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrAppConsumedSwapchainImageStateEXT.Buffer type(@NativeType("XrStructureType") int value) { XrAppConsumedSwapchainImageStateEXT.ntype(address(), value); return this; }
        /** Sets the {@link EXTAppConsumedSwapchain#XR_TYPE_APP_CONSUMED_SWAPCHAIN_IMAGE_STATE_EXT TYPE_APP_CONSUMED_SWAPCHAIN_IMAGE_STATE_EXT} value to the {@code type} field. */
        public XrAppConsumedSwapchainImageStateEXT.Buffer type$Default() { return type(EXTAppConsumedSwapchain.XR_TYPE_APP_CONSUMED_SWAPCHAIN_IMAGE_STATE_EXT); }
        /** Sets the specified value to the {@code next} field. */
        public XrAppConsumedSwapchainImageStateEXT.Buffer next(@NativeType("void *") long value) { XrAppConsumedSwapchainImageStateEXT.nnext(address(), value); return this; }

    }

}