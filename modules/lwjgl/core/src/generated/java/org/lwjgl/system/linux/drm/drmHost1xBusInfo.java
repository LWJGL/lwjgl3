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
 * struct drmHost1xBusInfo {
 *     char fullname[512];
 * }}</pre>
 */
public class drmHost1xBusInfo extends Struct<drmHost1xBusInfo> implements NativeResource {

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

    protected drmHost1xBusInfo(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drmHost1xBusInfo create(long address, @Nullable ByteBuffer container) {
        return new drmHost1xBusInfo(address, container);
    }

    /**
     * Creates a {@code drmHost1xBusInfo} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drmHost1xBusInfo(ByteBuffer container) {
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
    public drmHost1xBusInfo fullname(@NativeType("char[512]") ByteBuffer value) { nfullname(address(), value); return this; }
    /** Sets the specified value at the specified index of the {@code fullname} field. */
    public drmHost1xBusInfo fullname(int index, @NativeType("char") byte value) { nfullname(address(), index, value); return this; }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drmHost1xBusInfo set(drmHost1xBusInfo src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drmHost1xBusInfo} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drmHost1xBusInfo malloc() {
        return new drmHost1xBusInfo(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drmHost1xBusInfo} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drmHost1xBusInfo calloc() {
        return new drmHost1xBusInfo(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drmHost1xBusInfo} instance allocated with {@link BufferUtils}. */
    public static drmHost1xBusInfo create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drmHost1xBusInfo(memAddress(container), container);
    }

    /** Returns a new {@code drmHost1xBusInfo} instance for the specified memory address. */
    public static drmHost1xBusInfo create(long address) {
        return new drmHost1xBusInfo(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drmHost1xBusInfo createSafe(long address) {
        return address == NULL ? null : new drmHost1xBusInfo(address, null);
    }

    /**
     * Returns a new {@link drmHost1xBusInfo.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmHost1xBusInfo.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drmHost1xBusInfo.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmHost1xBusInfo.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmHost1xBusInfo.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drmHost1xBusInfo.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drmHost1xBusInfo.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drmHost1xBusInfo.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drmHost1xBusInfo.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drmHost1xBusInfo} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drmHost1xBusInfo malloc(MemoryStack stack) {
        return new drmHost1xBusInfo(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drmHost1xBusInfo} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drmHost1xBusInfo calloc(MemoryStack stack) {
        return new drmHost1xBusInfo(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drmHost1xBusInfo.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmHost1xBusInfo.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmHost1xBusInfo.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmHost1xBusInfo.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #fullname}. */
    public static ByteBuffer nfullname(long struct) { return memByteBuffer(struct + drmHost1xBusInfo.FULLNAME, 512); }
    /** Unsafe version of {@link #fullname(int) fullname}. */
    public static byte nfullname(long struct, int index) {
        return memGetByte(struct + drmHost1xBusInfo.FULLNAME + check(index, 512) * 1);
    }

    /** Unsafe version of {@link #fullname(ByteBuffer) fullname}. */
    public static void nfullname(long struct, ByteBuffer value) {
        if (CHECKS) { checkGT(value, 512); }
        memCopy(memAddress(value), struct + drmHost1xBusInfo.FULLNAME, value.remaining() * 1);
    }
    /** Unsafe version of {@link #fullname(int, byte) fullname}. */
    public static void nfullname(long struct, int index, byte value) {
        memPutByte(struct + drmHost1xBusInfo.FULLNAME + check(index, 512) * 1, value);
    }

    // -----------------------------------

    /** An array of {@link drmHost1xBusInfo} structs. */
    public static class Buffer extends StructBuffer<drmHost1xBusInfo, Buffer> implements NativeResource {

        private static final drmHost1xBusInfo ELEMENT_FACTORY = drmHost1xBusInfo.create(-1L);

        /**
         * Creates a new {@code drmHost1xBusInfo.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drmHost1xBusInfo#SIZEOF}, and its mark will be undefined.</p>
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
        protected drmHost1xBusInfo getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return a {@link ByteBuffer} view of the {@code fullname} field. */
        @NativeType("char[512]")
        public ByteBuffer fullname() { return drmHost1xBusInfo.nfullname(address()); }
        /** @return the value at the specified index of the {@code fullname} field. */
        @NativeType("char")
        public byte fullname(int index) { return drmHost1xBusInfo.nfullname(address(), index); }

        /** Copies the specified {@link ByteBuffer} to the {@code fullname} field. */
        public drmHost1xBusInfo.Buffer fullname(@NativeType("char[512]") ByteBuffer value) { drmHost1xBusInfo.nfullname(address(), value); return this; }
        /** Sets the specified value at the specified index of the {@code fullname} field. */
        public drmHost1xBusInfo.Buffer fullname(int index, @NativeType("char") byte value) { drmHost1xBusInfo.nfullname(address(), index, value); return this; }

    }

}