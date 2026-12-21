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
 * struct XrAppConsumedSwapchainCreateInfoEXT {
 *     XrStructureType type;
 *     void const * next;
 *     XrAppConsumedSwapchainKindEXT kind;
 *     XrSwapchainUsageFlags usageFlags;
 *     int64_t format;
 * }}</pre>
 */
public class XrAppConsumedSwapchainCreateInfoEXT extends Struct<XrAppConsumedSwapchainCreateInfoEXT> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        KIND,
        USAGEFLAGS,
        FORMAT;

    static {
        var layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(4),
            __member(8),
            __member(8)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        NEXT = layout.offsetof(1);
        KIND = layout.offsetof(2);
        USAGEFLAGS = layout.offsetof(3);
        FORMAT = layout.offsetof(4);
    }

    protected XrAppConsumedSwapchainCreateInfoEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrAppConsumedSwapchainCreateInfoEXT create(long address, @Nullable ByteBuffer container) {
        return new XrAppConsumedSwapchainCreateInfoEXT(address, container);
    }

    /**
     * Creates a {@code XrAppConsumedSwapchainCreateInfoEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrAppConsumedSwapchainCreateInfoEXT(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code type} field. */
    public @NativeType("XrStructureType") int type() { return ntype(address()); }
    /** @return the value of the {@code next} field. */
    public @NativeType("void const *") long next() { return nnext(address()); }
    /** @return the value of the {@code kind} field. */
    public @NativeType("XrAppConsumedSwapchainKindEXT") int kind() { return nkind(address()); }
    /** @return the value of the {@code usageFlags} field. */
    public @NativeType("XrSwapchainUsageFlags") long usageFlags() { return nusageFlags(address()); }
    /** @return the value of the {@code format} field. */
    public @NativeType("int64_t") long format() { return nformat(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrAppConsumedSwapchainCreateInfoEXT type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link EXTAppConsumedSwapchain#XR_TYPE_APP_CONSUMED_SWAPCHAIN_CREATE_INFO_EXT TYPE_APP_CONSUMED_SWAPCHAIN_CREATE_INFO_EXT} value to the {@code type} field. */
    public XrAppConsumedSwapchainCreateInfoEXT type$Default() { return type(EXTAppConsumedSwapchain.XR_TYPE_APP_CONSUMED_SWAPCHAIN_CREATE_INFO_EXT); }
    /** Sets the specified value to the {@code next} field. */
    public XrAppConsumedSwapchainCreateInfoEXT next(@NativeType("void const *") long value) { nnext(address(), value); return this; }
    /** Sets the specified value to the {@code kind} field. */
    public XrAppConsumedSwapchainCreateInfoEXT kind(@NativeType("XrAppConsumedSwapchainKindEXT") int value) { nkind(address(), value); return this; }
    /** Sets the specified value to the {@code usageFlags} field. */
    public XrAppConsumedSwapchainCreateInfoEXT usageFlags(@NativeType("XrSwapchainUsageFlags") long value) { nusageFlags(address(), value); return this; }
    /** Sets the specified value to the {@code format} field. */
    public XrAppConsumedSwapchainCreateInfoEXT format(@NativeType("int64_t") long value) { nformat(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrAppConsumedSwapchainCreateInfoEXT set(
        int type,
        long next,
        int kind,
        long usageFlags,
        long format
    ) {
        type(type);
        next(next);
        kind(kind);
        usageFlags(usageFlags);
        format(format);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrAppConsumedSwapchainCreateInfoEXT set(XrAppConsumedSwapchainCreateInfoEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrAppConsumedSwapchainCreateInfoEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrAppConsumedSwapchainCreateInfoEXT malloc() {
        return new XrAppConsumedSwapchainCreateInfoEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrAppConsumedSwapchainCreateInfoEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrAppConsumedSwapchainCreateInfoEXT calloc() {
        return new XrAppConsumedSwapchainCreateInfoEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrAppConsumedSwapchainCreateInfoEXT} instance allocated with {@link BufferUtils}. */
    public static XrAppConsumedSwapchainCreateInfoEXT create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrAppConsumedSwapchainCreateInfoEXT(memAddress(container), container);
    }

    /** Returns a new {@code XrAppConsumedSwapchainCreateInfoEXT} instance for the specified memory address. */
    public static XrAppConsumedSwapchainCreateInfoEXT create(long address) {
        return new XrAppConsumedSwapchainCreateInfoEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrAppConsumedSwapchainCreateInfoEXT createSafe(long address) {
        return address == NULL ? null : new XrAppConsumedSwapchainCreateInfoEXT(address, null);
    }

    /**
     * Returns a new {@link XrAppConsumedSwapchainCreateInfoEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrAppConsumedSwapchainCreateInfoEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrAppConsumedSwapchainCreateInfoEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrAppConsumedSwapchainCreateInfoEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrAppConsumedSwapchainCreateInfoEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrAppConsumedSwapchainCreateInfoEXT.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrAppConsumedSwapchainCreateInfoEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrAppConsumedSwapchainCreateInfoEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrAppConsumedSwapchainCreateInfoEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrAppConsumedSwapchainCreateInfoEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrAppConsumedSwapchainCreateInfoEXT malloc(MemoryStack stack) {
        return new XrAppConsumedSwapchainCreateInfoEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrAppConsumedSwapchainCreateInfoEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrAppConsumedSwapchainCreateInfoEXT calloc(MemoryStack stack) {
        return new XrAppConsumedSwapchainCreateInfoEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrAppConsumedSwapchainCreateInfoEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrAppConsumedSwapchainCreateInfoEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrAppConsumedSwapchainCreateInfoEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrAppConsumedSwapchainCreateInfoEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type() type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrAppConsumedSwapchainCreateInfoEXT.TYPE); }
    /** Unsafe version of {@link #next() next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrAppConsumedSwapchainCreateInfoEXT.NEXT); }
    /** Unsafe version of {@link #kind() kind}. */
    public static int nkind(long struct) { return memGetInt(struct + XrAppConsumedSwapchainCreateInfoEXT.KIND); }
    /** Unsafe version of {@link #usageFlags() usageFlags}. */
    public static long nusageFlags(long struct) { return memGetLong(struct + XrAppConsumedSwapchainCreateInfoEXT.USAGEFLAGS); }
    /** Unsafe version of {@link #format() format}. */
    public static long nformat(long struct) { return memGetLong(struct + XrAppConsumedSwapchainCreateInfoEXT.FORMAT); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrAppConsumedSwapchainCreateInfoEXT.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrAppConsumedSwapchainCreateInfoEXT.NEXT, value); }
    /** Unsafe version of {@link #kind(int) kind}. */
    public static void nkind(long struct, int value) { memPutInt(struct + XrAppConsumedSwapchainCreateInfoEXT.KIND, value); }
    /** Unsafe version of {@link #usageFlags(long) usageFlags}. */
    public static void nusageFlags(long struct, long value) { memPutLong(struct + XrAppConsumedSwapchainCreateInfoEXT.USAGEFLAGS, value); }
    /** Unsafe version of {@link #format(long) format}. */
    public static void nformat(long struct, long value) { memPutLong(struct + XrAppConsumedSwapchainCreateInfoEXT.FORMAT, value); }

    // -----------------------------------

    /** An array of {@link XrAppConsumedSwapchainCreateInfoEXT} structs. */
    public static class Buffer extends StructBuffer<XrAppConsumedSwapchainCreateInfoEXT, Buffer> implements NativeResource {

        private static final XrAppConsumedSwapchainCreateInfoEXT ELEMENT_FACTORY = XrAppConsumedSwapchainCreateInfoEXT.create(-1L);

        /**
         * Creates a new {@code XrAppConsumedSwapchainCreateInfoEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrAppConsumedSwapchainCreateInfoEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrAppConsumedSwapchainCreateInfoEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        public @NativeType("XrStructureType") int type() { return XrAppConsumedSwapchainCreateInfoEXT.ntype(address()); }
        /** @return the value of the {@code next} field. */
        public @NativeType("void const *") long next() { return XrAppConsumedSwapchainCreateInfoEXT.nnext(address()); }
        /** @return the value of the {@code kind} field. */
        public @NativeType("XrAppConsumedSwapchainKindEXT") int kind() { return XrAppConsumedSwapchainCreateInfoEXT.nkind(address()); }
        /** @return the value of the {@code usageFlags} field. */
        public @NativeType("XrSwapchainUsageFlags") long usageFlags() { return XrAppConsumedSwapchainCreateInfoEXT.nusageFlags(address()); }
        /** @return the value of the {@code format} field. */
        public @NativeType("int64_t") long format() { return XrAppConsumedSwapchainCreateInfoEXT.nformat(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrAppConsumedSwapchainCreateInfoEXT.Buffer type(@NativeType("XrStructureType") int value) { XrAppConsumedSwapchainCreateInfoEXT.ntype(address(), value); return this; }
        /** Sets the {@link EXTAppConsumedSwapchain#XR_TYPE_APP_CONSUMED_SWAPCHAIN_CREATE_INFO_EXT TYPE_APP_CONSUMED_SWAPCHAIN_CREATE_INFO_EXT} value to the {@code type} field. */
        public XrAppConsumedSwapchainCreateInfoEXT.Buffer type$Default() { return type(EXTAppConsumedSwapchain.XR_TYPE_APP_CONSUMED_SWAPCHAIN_CREATE_INFO_EXT); }
        /** Sets the specified value to the {@code next} field. */
        public XrAppConsumedSwapchainCreateInfoEXT.Buffer next(@NativeType("void const *") long value) { XrAppConsumedSwapchainCreateInfoEXT.nnext(address(), value); return this; }
        /** Sets the specified value to the {@code kind} field. */
        public XrAppConsumedSwapchainCreateInfoEXT.Buffer kind(@NativeType("XrAppConsumedSwapchainKindEXT") int value) { XrAppConsumedSwapchainCreateInfoEXT.nkind(address(), value); return this; }
        /** Sets the specified value to the {@code usageFlags} field. */
        public XrAppConsumedSwapchainCreateInfoEXT.Buffer usageFlags(@NativeType("XrSwapchainUsageFlags") long value) { XrAppConsumedSwapchainCreateInfoEXT.nusageFlags(address(), value); return this; }
        /** Sets the specified value to the {@code format} field. */
        public XrAppConsumedSwapchainCreateInfoEXT.Buffer format(@NativeType("int64_t") long value) { XrAppConsumedSwapchainCreateInfoEXT.nformat(address(), value); return this; }

    }

}