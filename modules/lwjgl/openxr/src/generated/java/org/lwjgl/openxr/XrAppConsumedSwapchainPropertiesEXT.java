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
 * struct XrAppConsumedSwapchainPropertiesEXT {
 *     XrStructureType type;
 *     void * next;
 *     XrSwapchainUsageFlags usageFlags;
 *     int64_t format;
 *     uint32_t sampleCount;
 *     uint32_t width;
 *     uint32_t height;
 *     uint32_t faceCount;
 *     uint32_t arraySize;
 *     uint32_t mipCount;
 * }}</pre>
 */
public class XrAppConsumedSwapchainPropertiesEXT extends Struct<XrAppConsumedSwapchainPropertiesEXT> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        USAGEFLAGS,
        FORMAT,
        SAMPLECOUNT,
        WIDTH,
        HEIGHT,
        FACECOUNT,
        ARRAYSIZE,
        MIPCOUNT;

    static {
        var layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(8),
            __member(8),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        NEXT = layout.offsetof(1);
        USAGEFLAGS = layout.offsetof(2);
        FORMAT = layout.offsetof(3);
        SAMPLECOUNT = layout.offsetof(4);
        WIDTH = layout.offsetof(5);
        HEIGHT = layout.offsetof(6);
        FACECOUNT = layout.offsetof(7);
        ARRAYSIZE = layout.offsetof(8);
        MIPCOUNT = layout.offsetof(9);
    }

    protected XrAppConsumedSwapchainPropertiesEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrAppConsumedSwapchainPropertiesEXT create(long address, @Nullable ByteBuffer container) {
        return new XrAppConsumedSwapchainPropertiesEXT(address, container);
    }

    /**
     * Creates a {@code XrAppConsumedSwapchainPropertiesEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrAppConsumedSwapchainPropertiesEXT(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code type} field. */
    public @NativeType("XrStructureType") int type() { return ntype(address()); }
    /** @return the value of the {@code next} field. */
    public @NativeType("void *") long next() { return nnext(address()); }
    /** @return the value of the {@code usageFlags} field. */
    public @NativeType("XrSwapchainUsageFlags") long usageFlags() { return nusageFlags(address()); }
    /** @return the value of the {@code format} field. */
    public @NativeType("int64_t") long format() { return nformat(address()); }
    /** @return the value of the {@code sampleCount} field. */
    public @NativeType("uint32_t") int sampleCount() { return nsampleCount(address()); }
    /** @return the value of the {@code width} field. */
    public @NativeType("uint32_t") int width() { return nwidth(address()); }
    /** @return the value of the {@code height} field. */
    public @NativeType("uint32_t") int height() { return nheight(address()); }
    /** @return the value of the {@code faceCount} field. */
    public @NativeType("uint32_t") int faceCount() { return nfaceCount(address()); }
    /** @return the value of the {@code arraySize} field. */
    public @NativeType("uint32_t") int arraySize() { return narraySize(address()); }
    /** @return the value of the {@code mipCount} field. */
    public @NativeType("uint32_t") int mipCount() { return nmipCount(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrAppConsumedSwapchainPropertiesEXT type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link EXTAppConsumedSwapchain#XR_TYPE_APP_CONSUMED_SWAPCHAIN_PROPERTIES_EXT TYPE_APP_CONSUMED_SWAPCHAIN_PROPERTIES_EXT} value to the {@code type} field. */
    public XrAppConsumedSwapchainPropertiesEXT type$Default() { return type(EXTAppConsumedSwapchain.XR_TYPE_APP_CONSUMED_SWAPCHAIN_PROPERTIES_EXT); }
    /** Sets the specified value to the {@code next} field. */
    public XrAppConsumedSwapchainPropertiesEXT next(@NativeType("void *") long value) { nnext(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrAppConsumedSwapchainPropertiesEXT set(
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
    public XrAppConsumedSwapchainPropertiesEXT set(XrAppConsumedSwapchainPropertiesEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrAppConsumedSwapchainPropertiesEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrAppConsumedSwapchainPropertiesEXT malloc() {
        return new XrAppConsumedSwapchainPropertiesEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrAppConsumedSwapchainPropertiesEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrAppConsumedSwapchainPropertiesEXT calloc() {
        return new XrAppConsumedSwapchainPropertiesEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrAppConsumedSwapchainPropertiesEXT} instance allocated with {@link BufferUtils}. */
    public static XrAppConsumedSwapchainPropertiesEXT create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrAppConsumedSwapchainPropertiesEXT(memAddress(container), container);
    }

    /** Returns a new {@code XrAppConsumedSwapchainPropertiesEXT} instance for the specified memory address. */
    public static XrAppConsumedSwapchainPropertiesEXT create(long address) {
        return new XrAppConsumedSwapchainPropertiesEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrAppConsumedSwapchainPropertiesEXT createSafe(long address) {
        return address == NULL ? null : new XrAppConsumedSwapchainPropertiesEXT(address, null);
    }

    /**
     * Returns a new {@link XrAppConsumedSwapchainPropertiesEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrAppConsumedSwapchainPropertiesEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrAppConsumedSwapchainPropertiesEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrAppConsumedSwapchainPropertiesEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrAppConsumedSwapchainPropertiesEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrAppConsumedSwapchainPropertiesEXT.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrAppConsumedSwapchainPropertiesEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrAppConsumedSwapchainPropertiesEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrAppConsumedSwapchainPropertiesEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrAppConsumedSwapchainPropertiesEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrAppConsumedSwapchainPropertiesEXT malloc(MemoryStack stack) {
        return new XrAppConsumedSwapchainPropertiesEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrAppConsumedSwapchainPropertiesEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrAppConsumedSwapchainPropertiesEXT calloc(MemoryStack stack) {
        return new XrAppConsumedSwapchainPropertiesEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrAppConsumedSwapchainPropertiesEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrAppConsumedSwapchainPropertiesEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrAppConsumedSwapchainPropertiesEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrAppConsumedSwapchainPropertiesEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type() type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrAppConsumedSwapchainPropertiesEXT.TYPE); }
    /** Unsafe version of {@link #next() next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrAppConsumedSwapchainPropertiesEXT.NEXT); }
    /** Unsafe version of {@link #usageFlags() usageFlags}. */
    public static long nusageFlags(long struct) { return memGetLong(struct + XrAppConsumedSwapchainPropertiesEXT.USAGEFLAGS); }
    /** Unsafe version of {@link #format() format}. */
    public static long nformat(long struct) { return memGetLong(struct + XrAppConsumedSwapchainPropertiesEXT.FORMAT); }
    /** Unsafe version of {@link #sampleCount() sampleCount}. */
    public static int nsampleCount(long struct) { return memGetInt(struct + XrAppConsumedSwapchainPropertiesEXT.SAMPLECOUNT); }
    /** Unsafe version of {@link #width() width}. */
    public static int nwidth(long struct) { return memGetInt(struct + XrAppConsumedSwapchainPropertiesEXT.WIDTH); }
    /** Unsafe version of {@link #height() height}. */
    public static int nheight(long struct) { return memGetInt(struct + XrAppConsumedSwapchainPropertiesEXT.HEIGHT); }
    /** Unsafe version of {@link #faceCount() faceCount}. */
    public static int nfaceCount(long struct) { return memGetInt(struct + XrAppConsumedSwapchainPropertiesEXT.FACECOUNT); }
    /** Unsafe version of {@link #arraySize() arraySize}. */
    public static int narraySize(long struct) { return memGetInt(struct + XrAppConsumedSwapchainPropertiesEXT.ARRAYSIZE); }
    /** Unsafe version of {@link #mipCount() mipCount}. */
    public static int nmipCount(long struct) { return memGetInt(struct + XrAppConsumedSwapchainPropertiesEXT.MIPCOUNT); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrAppConsumedSwapchainPropertiesEXT.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrAppConsumedSwapchainPropertiesEXT.NEXT, value); }

    // -----------------------------------

    /** An array of {@link XrAppConsumedSwapchainPropertiesEXT} structs. */
    public static class Buffer extends StructBuffer<XrAppConsumedSwapchainPropertiesEXT, Buffer> implements NativeResource {

        private static final XrAppConsumedSwapchainPropertiesEXT ELEMENT_FACTORY = XrAppConsumedSwapchainPropertiesEXT.create(-1L);

        /**
         * Creates a new {@code XrAppConsumedSwapchainPropertiesEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrAppConsumedSwapchainPropertiesEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrAppConsumedSwapchainPropertiesEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        public @NativeType("XrStructureType") int type() { return XrAppConsumedSwapchainPropertiesEXT.ntype(address()); }
        /** @return the value of the {@code next} field. */
        public @NativeType("void *") long next() { return XrAppConsumedSwapchainPropertiesEXT.nnext(address()); }
        /** @return the value of the {@code usageFlags} field. */
        public @NativeType("XrSwapchainUsageFlags") long usageFlags() { return XrAppConsumedSwapchainPropertiesEXT.nusageFlags(address()); }
        /** @return the value of the {@code format} field. */
        public @NativeType("int64_t") long format() { return XrAppConsumedSwapchainPropertiesEXT.nformat(address()); }
        /** @return the value of the {@code sampleCount} field. */
        public @NativeType("uint32_t") int sampleCount() { return XrAppConsumedSwapchainPropertiesEXT.nsampleCount(address()); }
        /** @return the value of the {@code width} field. */
        public @NativeType("uint32_t") int width() { return XrAppConsumedSwapchainPropertiesEXT.nwidth(address()); }
        /** @return the value of the {@code height} field. */
        public @NativeType("uint32_t") int height() { return XrAppConsumedSwapchainPropertiesEXT.nheight(address()); }
        /** @return the value of the {@code faceCount} field. */
        public @NativeType("uint32_t") int faceCount() { return XrAppConsumedSwapchainPropertiesEXT.nfaceCount(address()); }
        /** @return the value of the {@code arraySize} field. */
        public @NativeType("uint32_t") int arraySize() { return XrAppConsumedSwapchainPropertiesEXT.narraySize(address()); }
        /** @return the value of the {@code mipCount} field. */
        public @NativeType("uint32_t") int mipCount() { return XrAppConsumedSwapchainPropertiesEXT.nmipCount(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrAppConsumedSwapchainPropertiesEXT.Buffer type(@NativeType("XrStructureType") int value) { XrAppConsumedSwapchainPropertiesEXT.ntype(address(), value); return this; }
        /** Sets the {@link EXTAppConsumedSwapchain#XR_TYPE_APP_CONSUMED_SWAPCHAIN_PROPERTIES_EXT TYPE_APP_CONSUMED_SWAPCHAIN_PROPERTIES_EXT} value to the {@code type} field. */
        public XrAppConsumedSwapchainPropertiesEXT.Buffer type$Default() { return type(EXTAppConsumedSwapchain.XR_TYPE_APP_CONSUMED_SWAPCHAIN_PROPERTIES_EXT); }
        /** Sets the specified value to the {@code next} field. */
        public XrAppConsumedSwapchainPropertiesEXT.Buffer next(@NativeType("void *") long value) { XrAppConsumedSwapchainPropertiesEXT.nnext(address(), value); return this; }

    }

}