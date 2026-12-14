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
 * <pre><code>
 * struct drmStatsT {
 *     unsigned long count;
 *     {@link drmStatsT_data drmStatsT_data} data[15];
 * }</code></pre>
 */
public class drmStatsT extends Struct<drmStatsT> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        COUNT,
        DATA;

    static {
        drmStatsT_data.createSafe(NULL);

        Layout layout = __struct(
            __member(CLONG_SIZE),
            __array(drmStatsT_data.SIZEOF, drmStatsT_data.ALIGNOF, 15)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        COUNT = layout.offsetof(0);
        DATA = layout.offsetof(1);
    }

    protected drmStatsT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drmStatsT create(long address, @Nullable ByteBuffer container) {
        return new drmStatsT(address, container);
    }

    /**
     * Creates a {@code drmStatsT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drmStatsT(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code count} field. */
    @NativeType("unsigned long")
    public long count() { return ncount(address()); }
    /** @return a {@link drmStatsT_data}.Buffer view of the {@code data} field. */
    @NativeType("drmStatsT_data[15]")
    public drmStatsT_data.Buffer data() { return ndata(address()); }
    /** @return a {@link drmStatsT_data} view of the struct at the specified index of the {@code data} field. */
    public drmStatsT_data data(int index) { return ndata(address(), index); }

    /** Sets the specified value to the {@code count} field. */
    public drmStatsT count(@NativeType("unsigned long") long value) { ncount(address(), value); return this; }
    /** Copies the specified {@link drmStatsT_data.Buffer} to the {@code data} field. */
    public drmStatsT data(@NativeType("drmStatsT_data[15]") drmStatsT_data.Buffer value) { ndata(address(), value); return this; }
    /** Copies the specified {@link drmStatsT_data} at the specified index of the {@code data} field. */
    public drmStatsT data(int index, drmStatsT_data value) { ndata(address(), index, value); return this; }
    /** Passes the {@code data} field to the specified {@link java.util.function.Consumer Consumer}. */
    public drmStatsT data(java.util.function.Consumer<drmStatsT_data.Buffer> consumer) { consumer.accept(data()); return this; }
    /** Passes the element at {@code index} of the {@code data} field to the specified {@link java.util.function.Consumer Consumer}. */
    public drmStatsT data(int index, java.util.function.Consumer<drmStatsT_data> consumer) { consumer.accept(data(index)); return this; }

    /** Initializes this struct with the specified values. */
    public drmStatsT set(
        long count,
        drmStatsT_data.Buffer data
    ) {
        count(count);
        data(data);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drmStatsT set(drmStatsT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drmStatsT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drmStatsT malloc() {
        return new drmStatsT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drmStatsT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drmStatsT calloc() {
        return new drmStatsT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drmStatsT} instance allocated with {@link BufferUtils}. */
    public static drmStatsT create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drmStatsT(memAddress(container), container);
    }

    /** Returns a new {@code drmStatsT} instance for the specified memory address. */
    public static drmStatsT create(long address) {
        return new drmStatsT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drmStatsT createSafe(long address) {
        return address == NULL ? null : new drmStatsT(address, null);
    }

    /**
     * Returns a new {@link drmStatsT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmStatsT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drmStatsT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmStatsT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmStatsT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drmStatsT.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drmStatsT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drmStatsT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drmStatsT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drmStatsT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drmStatsT malloc(MemoryStack stack) {
        return new drmStatsT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drmStatsT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drmStatsT calloc(MemoryStack stack) {
        return new drmStatsT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drmStatsT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmStatsT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmStatsT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmStatsT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #count}. */
    public static long ncount(long struct) { return memGetCLong(struct + drmStatsT.COUNT); }
    /** Unsafe version of {@link #data}. */
    public static drmStatsT_data.Buffer ndata(long struct) { return drmStatsT_data.create(struct + drmStatsT.DATA, 15); }
    /** Unsafe version of {@link #data(int) data}. */
    public static drmStatsT_data ndata(long struct, int index) {
        return drmStatsT_data.create(struct + drmStatsT.DATA + check(index, 15) * drmStatsT_data.SIZEOF);
    }

    /** Unsafe version of {@link #count(long) count}. */
    public static void ncount(long struct, long value) { memPutCLong(struct + drmStatsT.COUNT, value); }
    /** Unsafe version of {@link #data(drmStatsT_data.Buffer) data}. */
    public static void ndata(long struct, drmStatsT_data.Buffer value) {
        if (CHECKS) { checkGT(value, 15); }
        memCopy(value.address(), struct + drmStatsT.DATA, value.remaining() * drmStatsT_data.SIZEOF);
    }
    /** Unsafe version of {@link #data(int, drmStatsT_data) data}. */
    public static void ndata(long struct, int index, drmStatsT_data value) {
        memCopy(value.address(), struct + drmStatsT.DATA + check(index, 15) * drmStatsT_data.SIZEOF, drmStatsT_data.SIZEOF);
    }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        long data = struct + drmStatsT.DATA;
        for (int i = 0; i < 15; i++) {
           drmStatsT_data.validate(data);
           data += POINTER_SIZE;
        }
    }

    // -----------------------------------

    /** An array of {@link drmStatsT} structs. */
    public static class Buffer extends StructBuffer<drmStatsT, Buffer> implements NativeResource {

        private static final drmStatsT ELEMENT_FACTORY = drmStatsT.create(-1L);

        /**
         * Creates a new {@code drmStatsT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drmStatsT#SIZEOF}, and its mark will be undefined.</p>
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
        protected drmStatsT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code count} field. */
        @NativeType("unsigned long")
        public long count() { return drmStatsT.ncount(address()); }
        /** @return a {@link drmStatsT_data}.Buffer view of the {@code data} field. */
        @NativeType("drmStatsT_data[15]")
        public drmStatsT_data.Buffer data() { return drmStatsT.ndata(address()); }
        /** @return a {@link drmStatsT_data} view of the struct at the specified index of the {@code data} field. */
        public drmStatsT_data data(int index) { return drmStatsT.ndata(address(), index); }

        /** Sets the specified value to the {@code count} field. */
        public drmStatsT.Buffer count(@NativeType("unsigned long") long value) { drmStatsT.ncount(address(), value); return this; }
        /** Copies the specified {@link drmStatsT_data.Buffer} to the {@code data} field. */
        public drmStatsT.Buffer data(@NativeType("drmStatsT_data[15]") drmStatsT_data.Buffer value) { drmStatsT.ndata(address(), value); return this; }
        /** Copies the specified {@link drmStatsT_data} at the specified index of the {@code data} field. */
        public drmStatsT.Buffer data(int index, drmStatsT_data value) { drmStatsT.ndata(address(), index, value); return this; }
        /** Passes the {@code data} field to the specified {@link java.util.function.Consumer Consumer}. */
        public drmStatsT.Buffer data(java.util.function.Consumer<drmStatsT_data.Buffer> consumer) { consumer.accept(data()); return this; }
        /** Passes the element at {@code index} of the {@code data} field to the specified {@link java.util.function.Consumer Consumer}. */
        public drmStatsT.Buffer data(int index, java.util.function.Consumer<drmStatsT_data> consumer) { consumer.accept(data(index)); return this; }

    }

}