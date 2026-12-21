/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.system.mimalloc;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;

import static org.lwjgl.system.MemoryUtil.*;

/**
 * <pre><code>
 * struct mi_profiler_t {
 *     void * reserved;
 *     size_t sample_data_size;
 *     size_t initial_sample_rate;
 *     {@link mi_profiler_on_alloc_fun mi_profiler_on_alloc_fun} on_alloc;
 *     {@link mi_profiler_on_free_fun mi_profiler_on_free_fun} on_free;
 *     {@link mi_profiler_on_realloc_inplace_fun mi_profiler_on_realloc_inplace_fun} on_realloc_inplace;
 *     {@link mi_profiler_on_snapshot_fun mi_profiler_on_snapshot_fun} on_snapshot;
 * }</code></pre>
 */
public class mi_profiler_t extends Struct<mi_profiler_t> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        RESERVED,
        SAMPLE_DATA_SIZE,
        INITIAL_SAMPLE_RATE,
        ON_ALLOC,
        ON_FREE,
        ON_REALLOC_INPLACE,
        ON_SNAPSHOT;

    static {
        java.util.Objects.requireNonNull(mi_profiler_on_alloc_fun.$);
        java.util.Objects.requireNonNull(mi_profiler_on_free_fun.$);
        java.util.Objects.requireNonNull(mi_profiler_on_realloc_inplace_fun.$);
        java.util.Objects.requireNonNull(mi_profiler_on_snapshot_fun.$);

        var layout = __struct(
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        RESERVED = layout.offsetof(0);
        SAMPLE_DATA_SIZE = layout.offsetof(1);
        INITIAL_SAMPLE_RATE = layout.offsetof(2);
        ON_ALLOC = layout.offsetof(3);
        ON_FREE = layout.offsetof(4);
        ON_REALLOC_INPLACE = layout.offsetof(5);
        ON_SNAPSHOT = layout.offsetof(6);
    }

    protected mi_profiler_t(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected mi_profiler_t create(long address, @Nullable ByteBuffer container) {
        return new mi_profiler_t(address, container);
    }

    /**
     * Creates a {@code mi_profiler_t} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public mi_profiler_t(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code sample_data_size} field. */
    public @NativeType("size_t") long sample_data_size() { return nsample_data_size(address()); }
    /** @return the value of the {@code initial_sample_rate} field. */
    public @NativeType("size_t") long initial_sample_rate() { return ninitial_sample_rate(address()); }
    /** @return the value of the {@code on_alloc} field. */
    public @Nullable mi_profiler_on_alloc_fun on_alloc() { return non_alloc(address()); }
    /** @return the value of the {@code on_free} field. */
    public @Nullable mi_profiler_on_free_fun on_free() { return non_free(address()); }
    /** @return the value of the {@code on_realloc_inplace} field. */
    public @Nullable mi_profiler_on_realloc_inplace_fun on_realloc_inplace() { return non_realloc_inplace(address()); }
    /** @return the value of the {@code on_snapshot} field. */
    public @Nullable mi_profiler_on_snapshot_fun on_snapshot() { return non_snapshot(address()); }

    /** Sets the specified value to the {@code sample_data_size} field. */
    public mi_profiler_t sample_data_size(@NativeType("size_t") long value) { nsample_data_size(address(), value); return this; }
    /** Sets the specified value to the {@code initial_sample_rate} field. */
    public mi_profiler_t initial_sample_rate(@NativeType("size_t") long value) { ninitial_sample_rate(address(), value); return this; }
    /** Sets the specified value to the {@code on_alloc} field. */
    public mi_profiler_t on_alloc(@Nullable mi_profiler_on_alloc_fun value) { non_alloc(address(), value); return this; }
    /** Sets the specified value to the {@code on_free} field. */
    public mi_profiler_t on_free(@Nullable mi_profiler_on_free_fun value) { non_free(address(), value); return this; }
    /** Sets the specified value to the {@code on_realloc_inplace} field. */
    public mi_profiler_t on_realloc_inplace(@Nullable mi_profiler_on_realloc_inplace_fun value) { non_realloc_inplace(address(), value); return this; }
    /** Sets the specified value to the {@code on_snapshot} field. */
    public mi_profiler_t on_snapshot(@Nullable mi_profiler_on_snapshot_fun value) { non_snapshot(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public mi_profiler_t set(
        long sample_data_size,
        long initial_sample_rate,
        @Nullable mi_profiler_on_alloc_fun on_alloc,
        @Nullable mi_profiler_on_free_fun on_free,
        @Nullable mi_profiler_on_realloc_inplace_fun on_realloc_inplace,
        @Nullable mi_profiler_on_snapshot_fun on_snapshot
    ) {
        sample_data_size(sample_data_size);
        initial_sample_rate(initial_sample_rate);
        on_alloc(on_alloc);
        on_free(on_free);
        on_realloc_inplace(on_realloc_inplace);
        on_snapshot(on_snapshot);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public mi_profiler_t set(mi_profiler_t src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code mi_profiler_t} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static mi_profiler_t malloc() {
        return new mi_profiler_t(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code mi_profiler_t} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static mi_profiler_t calloc() {
        return new mi_profiler_t(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code mi_profiler_t} instance allocated with {@link BufferUtils}. */
    public static mi_profiler_t create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new mi_profiler_t(memAddress(container), container);
    }

    /** Returns a new {@code mi_profiler_t} instance for the specified memory address. */
    public static mi_profiler_t create(long address) {
        return new mi_profiler_t(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable mi_profiler_t createSafe(long address) {
        return address == NULL ? null : new mi_profiler_t(address, null);
    }

    /**
     * Returns a new {@link mi_profiler_t.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static mi_profiler_t.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link mi_profiler_t.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static mi_profiler_t.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link mi_profiler_t.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static mi_profiler_t.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link mi_profiler_t.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static mi_profiler_t.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static mi_profiler_t.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code mi_profiler_t} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static mi_profiler_t malloc(MemoryStack stack) {
        return new mi_profiler_t(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code mi_profiler_t} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static mi_profiler_t calloc(MemoryStack stack) {
        return new mi_profiler_t(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link mi_profiler_t.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static mi_profiler_t.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link mi_profiler_t.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static mi_profiler_t.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    static long nreserved(long struct) { return memGetAddress(struct + mi_profiler_t.RESERVED); }
    /** Unsafe version of {@link #sample_data_size() sample_data_size}. */
    public static long nsample_data_size(long struct) { return memGetAddress(struct + mi_profiler_t.SAMPLE_DATA_SIZE); }
    /** Unsafe version of {@link #initial_sample_rate() initial_sample_rate}. */
    public static long ninitial_sample_rate(long struct) { return memGetAddress(struct + mi_profiler_t.INITIAL_SAMPLE_RATE); }
    /** Unsafe version of {@link #on_alloc() on_alloc}. */
    public static @Nullable mi_profiler_on_alloc_fun non_alloc(long struct) { return mi_profiler_on_alloc_fun.createSafe(memGetAddress(struct + mi_profiler_t.ON_ALLOC)); }
    /** Unsafe version of {@link #on_free() on_free}. */
    public static @Nullable mi_profiler_on_free_fun non_free(long struct) { return mi_profiler_on_free_fun.createSafe(memGetAddress(struct + mi_profiler_t.ON_FREE)); }
    /** Unsafe version of {@link #on_realloc_inplace() on_realloc_inplace}. */
    public static @Nullable mi_profiler_on_realloc_inplace_fun non_realloc_inplace(long struct) { return mi_profiler_on_realloc_inplace_fun.createSafe(memGetAddress(struct + mi_profiler_t.ON_REALLOC_INPLACE)); }
    /** Unsafe version of {@link #on_snapshot() on_snapshot}. */
    public static @Nullable mi_profiler_on_snapshot_fun non_snapshot(long struct) { return mi_profiler_on_snapshot_fun.createSafe(memGetAddress(struct + mi_profiler_t.ON_SNAPSHOT)); }

    static void nreserved(long struct, long value) { memPutAddress(struct + mi_profiler_t.RESERVED, value); }
    /** Unsafe version of {@link #sample_data_size(long) sample_data_size}. */
    public static void nsample_data_size(long struct, long value) { memPutAddress(struct + mi_profiler_t.SAMPLE_DATA_SIZE, value); }
    /** Unsafe version of {@link #initial_sample_rate(long) initial_sample_rate}. */
    public static void ninitial_sample_rate(long struct, long value) { memPutAddress(struct + mi_profiler_t.INITIAL_SAMPLE_RATE, value); }
    /** Unsafe version of {@link #on_alloc(mi_profiler_on_alloc_fun) on_alloc}. */
    public static void non_alloc(long struct, @Nullable mi_profiler_on_alloc_fun value) { memPutAddress(struct + mi_profiler_t.ON_ALLOC, memAddressSafe(value)); }
    /** Unsafe version of {@link #on_free(mi_profiler_on_free_fun) on_free}. */
    public static void non_free(long struct, @Nullable mi_profiler_on_free_fun value) { memPutAddress(struct + mi_profiler_t.ON_FREE, memAddressSafe(value)); }
    /** Unsafe version of {@link #on_realloc_inplace(mi_profiler_on_realloc_inplace_fun) on_realloc_inplace}. */
    public static void non_realloc_inplace(long struct, @Nullable mi_profiler_on_realloc_inplace_fun value) { memPutAddress(struct + mi_profiler_t.ON_REALLOC_INPLACE, memAddressSafe(value)); }
    /** Unsafe version of {@link #on_snapshot(mi_profiler_on_snapshot_fun) on_snapshot}. */
    public static void non_snapshot(long struct, @Nullable mi_profiler_on_snapshot_fun value) { memPutAddress(struct + mi_profiler_t.ON_SNAPSHOT, memAddressSafe(value)); }

    // -----------------------------------

    /** An array of {@link mi_profiler_t} structs. */
    public static class Buffer extends StructBuffer<mi_profiler_t, Buffer> implements NativeResource {

        private static final mi_profiler_t ELEMENT_FACTORY = mi_profiler_t.create(-1L);

        /**
         * Creates a new {@code mi_profiler_t.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link mi_profiler_t#SIZEOF}, and its mark will be undefined.</p>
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
        protected mi_profiler_t getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code sample_data_size} field. */
        public @NativeType("size_t") long sample_data_size() { return mi_profiler_t.nsample_data_size(address()); }
        /** @return the value of the {@code initial_sample_rate} field. */
        public @NativeType("size_t") long initial_sample_rate() { return mi_profiler_t.ninitial_sample_rate(address()); }
        /** @return the value of the {@code on_alloc} field. */
        public @Nullable mi_profiler_on_alloc_fun on_alloc() { return mi_profiler_t.non_alloc(address()); }
        /** @return the value of the {@code on_free} field. */
        public @Nullable mi_profiler_on_free_fun on_free() { return mi_profiler_t.non_free(address()); }
        /** @return the value of the {@code on_realloc_inplace} field. */
        public @Nullable mi_profiler_on_realloc_inplace_fun on_realloc_inplace() { return mi_profiler_t.non_realloc_inplace(address()); }
        /** @return the value of the {@code on_snapshot} field. */
        public @Nullable mi_profiler_on_snapshot_fun on_snapshot() { return mi_profiler_t.non_snapshot(address()); }

        /** Sets the specified value to the {@code sample_data_size} field. */
        public mi_profiler_t.Buffer sample_data_size(@NativeType("size_t") long value) { mi_profiler_t.nsample_data_size(address(), value); return this; }
        /** Sets the specified value to the {@code initial_sample_rate} field. */
        public mi_profiler_t.Buffer initial_sample_rate(@NativeType("size_t") long value) { mi_profiler_t.ninitial_sample_rate(address(), value); return this; }
        /** Sets the specified value to the {@code on_alloc} field. */
        public mi_profiler_t.Buffer on_alloc(@Nullable mi_profiler_on_alloc_fun value) { mi_profiler_t.non_alloc(address(), value); return this; }
        /** Sets the specified value to the {@code on_free} field. */
        public mi_profiler_t.Buffer on_free(@Nullable mi_profiler_on_free_fun value) { mi_profiler_t.non_free(address(), value); return this; }
        /** Sets the specified value to the {@code on_realloc_inplace} field. */
        public mi_profiler_t.Buffer on_realloc_inplace(@Nullable mi_profiler_on_realloc_inplace_fun value) { mi_profiler_t.non_realloc_inplace(address(), value); return this; }
        /** Sets the specified value to the {@code on_snapshot} field. */
        public mi_profiler_t.Buffer on_snapshot(@Nullable mi_profiler_on_snapshot_fun value) { mi_profiler_t.non_snapshot(address(), value); return this; }

    }

}