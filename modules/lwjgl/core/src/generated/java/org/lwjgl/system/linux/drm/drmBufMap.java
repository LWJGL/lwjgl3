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
 * struct drmBufMap {
 *     int count;
 *     drmBufPtr list;
 * }}</pre>
 */
public class drmBufMap extends Struct<drmBufMap> implements NativeResource {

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

    protected drmBufMap(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drmBufMap create(long address, @Nullable ByteBuffer container) {
        return new drmBufMap(address, container);
    }

    /**
     * Creates a {@code drmBufMap} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drmBufMap(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code count} field. */
    public int count() { return ncount(address()); }
    /** @return the value of the {@code list} field. */
    @NativeType("drmBufPtr")
    public long list() { return nlist(address()); }

    /** Sets the specified value to the {@code count} field. */
    public drmBufMap count(int value) { ncount(address(), value); return this; }
    /** Sets the specified value to the {@code list} field. */
    public drmBufMap list(@NativeType("drmBufPtr") long value) { nlist(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drmBufMap set(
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
    public drmBufMap set(drmBufMap src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drmBufMap} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drmBufMap malloc() {
        return new drmBufMap(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drmBufMap} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drmBufMap calloc() {
        return new drmBufMap(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drmBufMap} instance allocated with {@link BufferUtils}. */
    public static drmBufMap create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drmBufMap(memAddress(container), container);
    }

    /** Returns a new {@code drmBufMap} instance for the specified memory address. */
    public static drmBufMap create(long address) {
        return new drmBufMap(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drmBufMap createSafe(long address) {
        return address == NULL ? null : new drmBufMap(address, null);
    }

    /**
     * Returns a new {@link drmBufMap.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmBufMap.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drmBufMap.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmBufMap.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmBufMap.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drmBufMap.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drmBufMap.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drmBufMap.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drmBufMap.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drmBufMap} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drmBufMap malloc(MemoryStack stack) {
        return new drmBufMap(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drmBufMap} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drmBufMap calloc(MemoryStack stack) {
        return new drmBufMap(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drmBufMap.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmBufMap.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmBufMap.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmBufMap.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #count}. */
    public static int ncount(long struct) { return memGetInt(struct + drmBufMap.COUNT); }
    /** Unsafe version of {@link #list}. */
    public static long nlist(long struct) { return memGetAddress(struct + drmBufMap.LIST); }

    /** Unsafe version of {@link #count(int) count}. */
    public static void ncount(long struct, int value) { memPutInt(struct + drmBufMap.COUNT, value); }
    /** Unsafe version of {@link #list(long) list}. */
    public static void nlist(long struct, long value) { memPutAddress(struct + drmBufMap.LIST, check(value)); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + drmBufMap.LIST));
    }

    // -----------------------------------

    /** An array of {@link drmBufMap} structs. */
    public static class Buffer extends StructBuffer<drmBufMap, Buffer> implements NativeResource {

        private static final drmBufMap ELEMENT_FACTORY = drmBufMap.create(-1L);

        /**
         * Creates a new {@code drmBufMap.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drmBufMap#SIZEOF}, and its mark will be undefined.</p>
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
        protected drmBufMap getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code count} field. */
        public int count() { return drmBufMap.ncount(address()); }
        /** @return the value of the {@code list} field. */
        @NativeType("drmBufPtr")
        public long list() { return drmBufMap.nlist(address()); }

        /** Sets the specified value to the {@code count} field. */
        public drmBufMap.Buffer count(int value) { drmBufMap.ncount(address(), value); return this; }
        /** Sets the specified value to the {@code list} field. */
        public drmBufMap.Buffer list(@NativeType("drmBufPtr") long value) { drmBufMap.nlist(address(), value); return this; }

    }

}