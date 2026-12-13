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
 * struct drmBufInfo {
 *     int count;
 *     drmBufDescPtr list;
 * }}</pre>
 */
public class drmBufInfo extends Struct<drmBufInfo> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        COUNT,
        LIST;

    static {
        Layout layout = __struct(
            __member(4),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        COUNT = layout.offsetof(0);
        LIST = layout.offsetof(1);
    }

    protected drmBufInfo(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drmBufInfo create(long address, @Nullable ByteBuffer container) {
        return new drmBufInfo(address, container);
    }

    /**
     * Creates a {@code drmBufInfo} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drmBufInfo(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code count} field. */
    public int count() { return ncount(address()); }
    /** @return the value of the {@code list} field. */
    @NativeType("drmBufDescPtr")
    public long list() { return nlist(address()); }

    /** Sets the specified value to the {@code count} field. */
    public drmBufInfo count(int value) { ncount(address(), value); return this; }
    /** Sets the specified value to the {@code list} field. */
    public drmBufInfo list(@NativeType("drmBufDescPtr") long value) { nlist(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drmBufInfo set(
        int count,
        long list
    ) {
        count(count);
        list(list);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drmBufInfo set(drmBufInfo src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drmBufInfo} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drmBufInfo malloc() {
        return new drmBufInfo(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drmBufInfo} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drmBufInfo calloc() {
        return new drmBufInfo(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drmBufInfo} instance allocated with {@link BufferUtils}. */
    public static drmBufInfo create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drmBufInfo(memAddress(container), container);
    }

    /** Returns a new {@code drmBufInfo} instance for the specified memory address. */
    public static drmBufInfo create(long address) {
        return new drmBufInfo(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drmBufInfo createSafe(long address) {
        return address == NULL ? null : new drmBufInfo(address, null);
    }

    /**
     * Returns a new {@link drmBufInfo.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmBufInfo.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drmBufInfo.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmBufInfo.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmBufInfo.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drmBufInfo.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drmBufInfo.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drmBufInfo.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drmBufInfo.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drmBufInfo} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drmBufInfo malloc(MemoryStack stack) {
        return new drmBufInfo(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drmBufInfo} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drmBufInfo calloc(MemoryStack stack) {
        return new drmBufInfo(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drmBufInfo.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmBufInfo.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmBufInfo.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmBufInfo.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #count}. */
    public static int ncount(long struct) { return memGetInt(struct + drmBufInfo.COUNT); }
    /** Unsafe version of {@link #list}. */
    public static long nlist(long struct) { return memGetAddress(struct + drmBufInfo.LIST); }

    /** Unsafe version of {@link #count(int) count}. */
    public static void ncount(long struct, int value) { memPutInt(struct + drmBufInfo.COUNT, value); }
    /** Unsafe version of {@link #list(long) list}. */
    public static void nlist(long struct, long value) { memPutAddress(struct + drmBufInfo.LIST, check(value)); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + drmBufInfo.LIST));
    }

    // -----------------------------------

    /** An array of {@link drmBufInfo} structs. */
    public static class Buffer extends StructBuffer<drmBufInfo, Buffer> implements NativeResource {

        private static final drmBufInfo ELEMENT_FACTORY = drmBufInfo.create(-1L);

        /**
         * Creates a new {@code drmBufInfo.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drmBufInfo#SIZEOF}, and its mark will be undefined.</p>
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
        protected drmBufInfo getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code count} field. */
        public int count() { return drmBufInfo.ncount(address()); }
        /** @return the value of the {@code list} field. */
        @NativeType("drmBufDescPtr")
        public long list() { return drmBufInfo.nlist(address()); }

        /** Sets the specified value to the {@code count} field. */
        public drmBufInfo.Buffer count(int value) { drmBufInfo.ncount(address(), value); return this; }
        /** Sets the specified value to the {@code list} field. */
        public drmBufInfo.Buffer list(@NativeType("drmBufDescPtr") long value) { drmBufInfo.nlist(address(), value); return this; }

    }

}