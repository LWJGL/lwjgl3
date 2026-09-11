/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.system.mimalloc;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.system.*;

import static org.lwjgl.system.MemoryUtil.*;

/**
 * <pre>{@code
 * struct mi_stat_count_t {
 *     int64_t total;
 *     int64_t peak;
 *     int64_t current;
 * }}</pre>
 */
public class mi_stat_count_t extends Struct<mi_stat_count_t> {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TOTAL,
        PEAK,
        CURRENT;

    static {
        var layout = __struct(
            __member(8),
            __member(8),
            __member(8)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TOTAL = layout.offsetof(0);
        PEAK = layout.offsetof(1);
        CURRENT = layout.offsetof(2);
    }

    protected mi_stat_count_t(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected mi_stat_count_t create(long address, @Nullable ByteBuffer container) {
        return new mi_stat_count_t(address, container);
    }

    /**
     * Creates a {@code mi_stat_count_t} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public mi_stat_count_t(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code total} field. */
    public @NativeType("int64_t") long total() { return ntotal(address()); }
    /** @return the value of the {@code peak} field. */
    public @NativeType("int64_t") long peak() { return npeak(address()); }
    /** @return the value of the {@code current} field. */
    public @NativeType("int64_t") long current() { return ncurrent(address()); }

    // -----------------------------------

    /** Returns a new {@code mi_stat_count_t} instance for the specified memory address. */
    public static mi_stat_count_t create(long address) {
        return new mi_stat_count_t(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable mi_stat_count_t createSafe(long address) {
        return address == NULL ? null : new mi_stat_count_t(address, null);
    }

    /**
     * Create a {@link mi_stat_count_t.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static mi_stat_count_t.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static mi_stat_count_t.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #total() total}. */
    public static long ntotal(long struct) { return memGetLong(struct + mi_stat_count_t.TOTAL); }
    /** Unsafe version of {@link #peak() peak}. */
    public static long npeak(long struct) { return memGetLong(struct + mi_stat_count_t.PEAK); }
    /** Unsafe version of {@link #current() current}. */
    public static long ncurrent(long struct) { return memGetLong(struct + mi_stat_count_t.CURRENT); }

    // -----------------------------------

    /** An array of {@link mi_stat_count_t} structs. */
    public static class Buffer extends StructBuffer<mi_stat_count_t, Buffer> {

        private static final mi_stat_count_t ELEMENT_FACTORY = mi_stat_count_t.create(-1L);

        /**
         * Creates a new {@code mi_stat_count_t.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link mi_stat_count_t#SIZEOF}, and its mark will be undefined.</p>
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
        protected mi_stat_count_t getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code total} field. */
        public @NativeType("int64_t") long total() { return mi_stat_count_t.ntotal(address()); }
        /** @return the value of the {@code peak} field. */
        public @NativeType("int64_t") long peak() { return mi_stat_count_t.npeak(address()); }
        /** @return the value of the {@code current} field. */
        public @NativeType("int64_t") long current() { return mi_stat_count_t.ncurrent(address()); }

    }

}