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

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;

/**
 * <pre>{@code
 * struct mi_profiler_sample_data_t {
 *     size_t user_data_size;
 *     void * user_data[1];
 * }}</pre>
 */
public class mi_profiler_sample_data_t extends Struct<mi_profiler_sample_data_t> {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        USER_DATA_SIZE,
        USER_DATA;

    static {
        var layout = __struct(
            __member(POINTER_SIZE),
            __array(POINTER_SIZE, 1)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        USER_DATA_SIZE = layout.offsetof(0);
        USER_DATA = layout.offsetof(1);
    }

    protected mi_profiler_sample_data_t(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected mi_profiler_sample_data_t create(long address, @Nullable ByteBuffer container) {
        return new mi_profiler_sample_data_t(address, container);
    }

    /**
     * Creates a {@code mi_profiler_sample_data_t} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public mi_profiler_sample_data_t(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code user_data_size} field. */
    public @NativeType("size_t") long user_data_size() { return nuser_data_size(address()); }

    // -----------------------------------

    /** Returns a new {@code mi_profiler_sample_data_t} instance for the specified memory address. */
    public static mi_profiler_sample_data_t create(long address) {
        return new mi_profiler_sample_data_t(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable mi_profiler_sample_data_t createSafe(long address) {
        return address == NULL ? null : new mi_profiler_sample_data_t(address, null);
    }

    /**
     * Create a {@link mi_profiler_sample_data_t.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static mi_profiler_sample_data_t.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static mi_profiler_sample_data_t.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #user_data_size() user_data_size}. */
    public static long nuser_data_size(long struct) { return memGetAddress(struct + mi_profiler_sample_data_t.USER_DATA_SIZE); }
    static PointerBuffer nuser_data(long struct) { return memPointerBuffer(struct + mi_profiler_sample_data_t.USER_DATA, 1); }
    static long nuser_data(long struct, int index) { return memGetAddress(struct + mi_profiler_sample_data_t.USER_DATA + check(index, 1) * POINTER_SIZE); }

    /** Returns the variable-length storage for this sample. */
    public ByteBuffer user_data() {
        return memByteBuffer(address() + USER_DATA, (int)user_data_size());
    }

    // -----------------------------------

    /** An array of {@link mi_profiler_sample_data_t} structs. */
    public static class Buffer extends StructBuffer<mi_profiler_sample_data_t, Buffer> {

        private static final mi_profiler_sample_data_t ELEMENT_FACTORY = mi_profiler_sample_data_t.create(-1L);

        /**
         * Creates a new {@code mi_profiler_sample_data_t.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link mi_profiler_sample_data_t#SIZEOF}, and its mark will be undefined.</p>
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
        protected mi_profiler_sample_data_t getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code user_data_size} field. */
        public @NativeType("size_t") long user_data_size() { return mi_profiler_sample_data_t.nuser_data_size(address()); }

    }

}