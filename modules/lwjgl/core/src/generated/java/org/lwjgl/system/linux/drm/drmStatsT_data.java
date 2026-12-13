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
 * struct drmStatsT_data {
 *     unsigned long value;
 *     char const * long_format;
 *     char const * long_name;
 *     char const * rate_format;
 *     char const * rate_name;
 *     int isvalue;
 *     char const * mult_names;
 *     int mult;
 *     int verbose;
 * }}</pre>
 */
public class drmStatsT_data extends Struct<drmStatsT_data> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        VALUE,
        LONG_FORMAT,
        LONG_NAME,
        RATE_FORMAT,
        RATE_NAME,
        ISVALUE,
        MULT_NAMES,
        MULT,
        VERBOSE;

    static {
        Layout layout = __struct(
            __member(CLONG_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(4),
            __member(POINTER_SIZE),
            __member(4),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        VALUE = layout.offsetof(0);
        LONG_FORMAT = layout.offsetof(1);
        LONG_NAME = layout.offsetof(2);
        RATE_FORMAT = layout.offsetof(3);
        RATE_NAME = layout.offsetof(4);
        ISVALUE = layout.offsetof(5);
        MULT_NAMES = layout.offsetof(6);
        MULT = layout.offsetof(7);
        VERBOSE = layout.offsetof(8);
    }

    protected drmStatsT_data(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drmStatsT_data create(long address, @Nullable ByteBuffer container) {
        return new drmStatsT_data(address, container);
    }

    /**
     * Creates a {@code drmStatsT_data} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drmStatsT_data(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code value} field. */
    @NativeType("unsigned long")
    public long value() { return nvalue(address()); }
    /** @return a {@link ByteBuffer} view of the data pointed to by the {@code long_format} field. */
    @NativeType("char const *")
    public ByteBuffer long_format(int capacity) { return nlong_format(address(), capacity); }
    /** @return a {@link ByteBuffer} view of the data pointed to by the {@code long_name} field. */
    @NativeType("char const *")
    public ByteBuffer long_name(int capacity) { return nlong_name(address(), capacity); }
    /** @return a {@link ByteBuffer} view of the data pointed to by the {@code rate_format} field. */
    @NativeType("char const *")
    public ByteBuffer rate_format(int capacity) { return nrate_format(address(), capacity); }
    /** @return a {@link ByteBuffer} view of the data pointed to by the {@code rate_name} field. */
    @NativeType("char const *")
    public ByteBuffer rate_name(int capacity) { return nrate_name(address(), capacity); }
    /** @return the value of the {@code isvalue} field. */
    public int isvalue() { return nisvalue(address()); }
    /** @return a {@link ByteBuffer} view of the data pointed to by the {@code mult_names} field. */
    @NativeType("char const *")
    public ByteBuffer mult_names(int capacity) { return nmult_names(address(), capacity); }
    /** @return the value of the {@code mult} field. */
    public int mult() { return nmult(address()); }
    /** @return the value of the {@code verbose} field. */
    public int verbose() { return nverbose(address()); }

    /** Sets the specified value to the {@code value} field. */
    public drmStatsT_data value(@NativeType("unsigned long") long value) { nvalue(address(), value); return this; }
    /** Sets the address of the specified {@link ByteBuffer} to the {@code long_format} field. */
    public drmStatsT_data long_format(@NativeType("char const *") ByteBuffer value) { nlong_format(address(), value); return this; }
    /** Sets the address of the specified {@link ByteBuffer} to the {@code long_name} field. */
    public drmStatsT_data long_name(@NativeType("char const *") ByteBuffer value) { nlong_name(address(), value); return this; }
    /** Sets the address of the specified {@link ByteBuffer} to the {@code rate_format} field. */
    public drmStatsT_data rate_format(@NativeType("char const *") ByteBuffer value) { nrate_format(address(), value); return this; }
    /** Sets the address of the specified {@link ByteBuffer} to the {@code rate_name} field. */
    public drmStatsT_data rate_name(@NativeType("char const *") ByteBuffer value) { nrate_name(address(), value); return this; }
    /** Sets the specified value to the {@code isvalue} field. */
    public drmStatsT_data isvalue(int value) { nisvalue(address(), value); return this; }
    /** Sets the address of the specified {@link ByteBuffer} to the {@code mult_names} field. */
    public drmStatsT_data mult_names(@NativeType("char const *") ByteBuffer value) { nmult_names(address(), value); return this; }
    /** Sets the specified value to the {@code mult} field. */
    public drmStatsT_data mult(int value) { nmult(address(), value); return this; }
    /** Sets the specified value to the {@code verbose} field. */
    public drmStatsT_data verbose(int value) { nverbose(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drmStatsT_data set(
        long value,
        ByteBuffer long_format,
        ByteBuffer long_name,
        ByteBuffer rate_format,
        ByteBuffer rate_name,
        int isvalue,
        ByteBuffer mult_names,
        int mult,
        int verbose
    ) {
        value(value);
        long_format(long_format);
        long_name(long_name);
        rate_format(rate_format);
        rate_name(rate_name);
        isvalue(isvalue);
        mult_names(mult_names);
        mult(mult);
        verbose(verbose);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drmStatsT_data set(drmStatsT_data src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drmStatsT_data} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drmStatsT_data malloc() {
        return new drmStatsT_data(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drmStatsT_data} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drmStatsT_data calloc() {
        return new drmStatsT_data(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drmStatsT_data} instance allocated with {@link BufferUtils}. */
    public static drmStatsT_data create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drmStatsT_data(memAddress(container), container);
    }

    /** Returns a new {@code drmStatsT_data} instance for the specified memory address. */
    public static drmStatsT_data create(long address) {
        return new drmStatsT_data(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drmStatsT_data createSafe(long address) {
        return address == NULL ? null : new drmStatsT_data(address, null);
    }

    /**
     * Returns a new {@link drmStatsT_data.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmStatsT_data.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drmStatsT_data.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmStatsT_data.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmStatsT_data.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drmStatsT_data.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drmStatsT_data.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drmStatsT_data.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drmStatsT_data.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drmStatsT_data} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drmStatsT_data malloc(MemoryStack stack) {
        return new drmStatsT_data(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drmStatsT_data} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drmStatsT_data calloc(MemoryStack stack) {
        return new drmStatsT_data(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drmStatsT_data.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmStatsT_data.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmStatsT_data.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmStatsT_data.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #value}. */
    public static long nvalue(long struct) { return memGetCLong(struct + drmStatsT_data.VALUE); }
    /** Unsafe version of {@link #long_format(int) long_format}. */
    public static ByteBuffer nlong_format(long struct, int capacity) { return memByteBuffer(memGetAddress(struct + drmStatsT_data.LONG_FORMAT), capacity); }
    /** Unsafe version of {@link #long_name(int) long_name}. */
    public static ByteBuffer nlong_name(long struct, int capacity) { return memByteBuffer(memGetAddress(struct + drmStatsT_data.LONG_NAME), capacity); }
    /** Unsafe version of {@link #rate_format(int) rate_format}. */
    public static ByteBuffer nrate_format(long struct, int capacity) { return memByteBuffer(memGetAddress(struct + drmStatsT_data.RATE_FORMAT), capacity); }
    /** Unsafe version of {@link #rate_name(int) rate_name}. */
    public static ByteBuffer nrate_name(long struct, int capacity) { return memByteBuffer(memGetAddress(struct + drmStatsT_data.RATE_NAME), capacity); }
    /** Unsafe version of {@link #isvalue}. */
    public static int nisvalue(long struct) { return memGetInt(struct + drmStatsT_data.ISVALUE); }
    /** Unsafe version of {@link #mult_names(int) mult_names}. */
    public static ByteBuffer nmult_names(long struct, int capacity) { return memByteBuffer(memGetAddress(struct + drmStatsT_data.MULT_NAMES), capacity); }
    /** Unsafe version of {@link #mult}. */
    public static int nmult(long struct) { return memGetInt(struct + drmStatsT_data.MULT); }
    /** Unsafe version of {@link #verbose}. */
    public static int nverbose(long struct) { return memGetInt(struct + drmStatsT_data.VERBOSE); }

    /** Unsafe version of {@link #value(long) value}. */
    public static void nvalue(long struct, long value) { memPutCLong(struct + drmStatsT_data.VALUE, value); }
    /** Unsafe version of {@link #long_format(ByteBuffer) long_format}. */
    public static void nlong_format(long struct, ByteBuffer value) { memPutAddress(struct + drmStatsT_data.LONG_FORMAT, memAddress(value)); }
    /** Unsafe version of {@link #long_name(ByteBuffer) long_name}. */
    public static void nlong_name(long struct, ByteBuffer value) { memPutAddress(struct + drmStatsT_data.LONG_NAME, memAddress(value)); }
    /** Unsafe version of {@link #rate_format(ByteBuffer) rate_format}. */
    public static void nrate_format(long struct, ByteBuffer value) { memPutAddress(struct + drmStatsT_data.RATE_FORMAT, memAddress(value)); }
    /** Unsafe version of {@link #rate_name(ByteBuffer) rate_name}. */
    public static void nrate_name(long struct, ByteBuffer value) { memPutAddress(struct + drmStatsT_data.RATE_NAME, memAddress(value)); }
    /** Unsafe version of {@link #isvalue(int) isvalue}. */
    public static void nisvalue(long struct, int value) { memPutInt(struct + drmStatsT_data.ISVALUE, value); }
    /** Unsafe version of {@link #mult_names(ByteBuffer) mult_names}. */
    public static void nmult_names(long struct, ByteBuffer value) { memPutAddress(struct + drmStatsT_data.MULT_NAMES, memAddress(value)); }
    /** Unsafe version of {@link #mult(int) mult}. */
    public static void nmult(long struct, int value) { memPutInt(struct + drmStatsT_data.MULT, value); }
    /** Unsafe version of {@link #verbose(int) verbose}. */
    public static void nverbose(long struct, int value) { memPutInt(struct + drmStatsT_data.VERBOSE, value); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + drmStatsT_data.LONG_FORMAT));
        check(memGetAddress(struct + drmStatsT_data.LONG_NAME));
        check(memGetAddress(struct + drmStatsT_data.RATE_FORMAT));
        check(memGetAddress(struct + drmStatsT_data.RATE_NAME));
        check(memGetAddress(struct + drmStatsT_data.MULT_NAMES));
    }

    // -----------------------------------

    /** An array of {@link drmStatsT_data} structs. */
    public static class Buffer extends StructBuffer<drmStatsT_data, Buffer> implements NativeResource {

        private static final drmStatsT_data ELEMENT_FACTORY = drmStatsT_data.create(-1L);

        /**
         * Creates a new {@code drmStatsT_data.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drmStatsT_data#SIZEOF}, and its mark will be undefined.</p>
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
        protected drmStatsT_data getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code value} field. */
        @NativeType("unsigned long")
        public long value() { return drmStatsT_data.nvalue(address()); }
        /** @return a {@link ByteBuffer} view of the data pointed to by the {@code long_format} field. */
        @NativeType("char const *")
        public ByteBuffer long_format(int capacity) { return drmStatsT_data.nlong_format(address(), capacity); }
        /** @return a {@link ByteBuffer} view of the data pointed to by the {@code long_name} field. */
        @NativeType("char const *")
        public ByteBuffer long_name(int capacity) { return drmStatsT_data.nlong_name(address(), capacity); }
        /** @return a {@link ByteBuffer} view of the data pointed to by the {@code rate_format} field. */
        @NativeType("char const *")
        public ByteBuffer rate_format(int capacity) { return drmStatsT_data.nrate_format(address(), capacity); }
        /** @return a {@link ByteBuffer} view of the data pointed to by the {@code rate_name} field. */
        @NativeType("char const *")
        public ByteBuffer rate_name(int capacity) { return drmStatsT_data.nrate_name(address(), capacity); }
        /** @return the value of the {@code isvalue} field. */
        public int isvalue() { return drmStatsT_data.nisvalue(address()); }
        /** @return a {@link ByteBuffer} view of the data pointed to by the {@code mult_names} field. */
        @NativeType("char const *")
        public ByteBuffer mult_names(int capacity) { return drmStatsT_data.nmult_names(address(), capacity); }
        /** @return the value of the {@code mult} field. */
        public int mult() { return drmStatsT_data.nmult(address()); }
        /** @return the value of the {@code verbose} field. */
        public int verbose() { return drmStatsT_data.nverbose(address()); }

        /** Sets the specified value to the {@code value} field. */
        public drmStatsT_data.Buffer value(@NativeType("unsigned long") long value) { drmStatsT_data.nvalue(address(), value); return this; }
        /** Sets the address of the specified {@link ByteBuffer} to the {@code long_format} field. */
        public drmStatsT_data.Buffer long_format(@NativeType("char const *") ByteBuffer value) { drmStatsT_data.nlong_format(address(), value); return this; }
        /** Sets the address of the specified {@link ByteBuffer} to the {@code long_name} field. */
        public drmStatsT_data.Buffer long_name(@NativeType("char const *") ByteBuffer value) { drmStatsT_data.nlong_name(address(), value); return this; }
        /** Sets the address of the specified {@link ByteBuffer} to the {@code rate_format} field. */
        public drmStatsT_data.Buffer rate_format(@NativeType("char const *") ByteBuffer value) { drmStatsT_data.nrate_format(address(), value); return this; }
        /** Sets the address of the specified {@link ByteBuffer} to the {@code rate_name} field. */
        public drmStatsT_data.Buffer rate_name(@NativeType("char const *") ByteBuffer value) { drmStatsT_data.nrate_name(address(), value); return this; }
        /** Sets the specified value to the {@code isvalue} field. */
        public drmStatsT_data.Buffer isvalue(int value) { drmStatsT_data.nisvalue(address(), value); return this; }
        /** Sets the address of the specified {@link ByteBuffer} to the {@code mult_names} field. */
        public drmStatsT_data.Buffer mult_names(@NativeType("char const *") ByteBuffer value) { drmStatsT_data.nmult_names(address(), value); return this; }
        /** Sets the specified value to the {@code mult} field. */
        public drmStatsT_data.Buffer mult(int value) { drmStatsT_data.nmult(address(), value); return this; }
        /** Sets the specified value to the {@code verbose} field. */
        public drmStatsT_data.Buffer verbose(int value) { drmStatsT_data.nverbose(address(), value); return this; }

    }

}