/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.system.linux.drm;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.MemoryStack.*;

/**
 * <pre>{@code
 * struct drmPlatformBusInfo {
 *     char fullname[512];
 * }}</pre>
 */
public class drmPlatformBusInfo extends Struct<drmPlatformBusInfo> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        FULLNAME;

    static {
        Layout layout = __struct(
            __array(1, 512)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        FULLNAME = layout.offsetof(0);
    }

    protected drmPlatformBusInfo(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drmPlatformBusInfo create(long address, @Nullable ByteBuffer container) {
        return new drmPlatformBusInfo(address, container);
    }

    /**
     * Creates a {@code drmPlatformBusInfo} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drmPlatformBusInfo(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return a {@link ByteBuffer} view of the {@code fullname} field. */
    @NativeType("char[512]")
    public ByteBuffer fullname() { return nfullname(address()); }
    /** @return the value at the specified index of the {@code fullname} field. */
    @NativeType("char")
    public byte fullname(int index) { return nfullname(address(), index); }

    /** Copies the specified {@link ByteBuffer} to the {@code fullname} field. */
    public drmPlatformBusInfo fullname(@NativeType("char[512]") ByteBuffer value) { nfullname(address(), value); return this; }
    /** Sets the specified value at the specified index of the {@code fullname} field. */
    public drmPlatformBusInfo fullname(int index, @NativeType("char") byte value) { nfullname(address(), index, value); return this; }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drmPlatformBusInfo set(drmPlatformBusInfo src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drmPlatformBusInfo} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drmPlatformBusInfo malloc() {
        return new drmPlatformBusInfo(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drmPlatformBusInfo} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drmPlatformBusInfo calloc() {
        return new drmPlatformBusInfo(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drmPlatformBusInfo} instance allocated with {@link BufferUtils}. */
    public static drmPlatformBusInfo create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drmPlatformBusInfo(memAddress(container), container);
    }

    /** Returns a new {@code drmPlatformBusInfo} instance for the specified memory address. */
    public static drmPlatformBusInfo create(long address) {
        return new drmPlatformBusInfo(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drmPlatformBusInfo createSafe(long address) {
        return address == NULL ? null : new drmPlatformBusInfo(address, null);
    }

    /**
     * Returns a new {@link drmPlatformBusInfo.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmPlatformBusInfo.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drmPlatformBusInfo.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmPlatformBusInfo.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmPlatformBusInfo.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drmPlatformBusInfo.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drmPlatformBusInfo.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drmPlatformBusInfo.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drmPlatformBusInfo.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drmPlatformBusInfo} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drmPlatformBusInfo malloc(MemoryStack stack) {
        return new drmPlatformBusInfo(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drmPlatformBusInfo} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drmPlatformBusInfo calloc(MemoryStack stack) {
        return new drmPlatformBusInfo(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drmPlatformBusInfo.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmPlatformBusInfo.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmPlatformBusInfo.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmPlatformBusInfo.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #fullname}. */
    public static ByteBuffer nfullname(long struct) { return memByteBuffer(struct + drmPlatformBusInfo.FULLNAME, 512); }
    /** Unsafe version of {@link #fullname(int) fullname}. */
    public static byte nfullname(long struct, int index) {
        return memGetByte(struct + drmPlatformBusInfo.FULLNAME + check(index, 512) * 1);
    }

    /** Unsafe version of {@link #fullname(ByteBuffer) fullname}. */
    public static void nfullname(long struct, ByteBuffer value) {
        if (CHECKS) { checkGT(value, 512); }
        memCopy(memAddress(value), struct + drmPlatformBusInfo.FULLNAME, value.remaining() * 1);
    }
    /** Unsafe version of {@link #fullname(int, byte) fullname}. */
    public static void nfullname(long struct, int index, byte value) {
        memPutByte(struct + drmPlatformBusInfo.FULLNAME + check(index, 512) * 1, value);
    }

    // -----------------------------------

    /** An array of {@link drmPlatformBusInfo} structs. */
    public static class Buffer extends StructBuffer<drmPlatformBusInfo, Buffer> implements NativeResource {

        private static final drmPlatformBusInfo ELEMENT_FACTORY = drmPlatformBusInfo.create(-1L);

        /**
         * Creates a new {@code drmPlatformBusInfo.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drmPlatformBusInfo#SIZEOF}, and its mark will be undefined.</p>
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
        protected drmPlatformBusInfo getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return a {@link ByteBuffer} view of the {@code fullname} field. */
        @NativeType("char[512]")
        public ByteBuffer fullname() { return drmPlatformBusInfo.nfullname(address()); }
        /** @return the value at the specified index of the {@code fullname} field. */
        @NativeType("char")
        public byte fullname(int index) { return drmPlatformBusInfo.nfullname(address(), index); }

        /** Copies the specified {@link ByteBuffer} to the {@code fullname} field. */
        public drmPlatformBusInfo.Buffer fullname(@NativeType("char[512]") ByteBuffer value) { drmPlatformBusInfo.nfullname(address(), value); return this; }
        /** Sets the specified value at the specified index of the {@code fullname} field. */
        public drmPlatformBusInfo.Buffer fullname(int index, @NativeType("char") byte value) { drmPlatformBusInfo.nfullname(address(), index, value); return this; }

    }

}