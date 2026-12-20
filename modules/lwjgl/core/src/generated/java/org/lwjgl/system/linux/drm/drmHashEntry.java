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
 * struct drmHashEntry {
 *     int fd;
 *     void (* f) (int fd, void * key, void * value);
 *     void * tagTable;
 * }}</pre>
 */
public class drmHashEntry extends Struct<drmHashEntry> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        FD,
        F,
        TAGTABLE;

    static {
        java.util.Objects.requireNonNull(fI.DESCRIPTOR);

        Layout layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        FD = layout.offsetof(0);
        F = layout.offsetof(1);
        TAGTABLE = layout.offsetof(2);
    }

    protected drmHashEntry(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drmHashEntry create(long address, @Nullable ByteBuffer container) {
        return new drmHashEntry(address, container);
    }

    /**
     * Creates a {@code drmHashEntry} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drmHashEntry(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code fd} field. */
    public int fd() { return nfd(address()); }
    /** @return the value of the {@code f} field. */
    @NativeType("void (*) (int, void *, void *)")
    public f f() { return nf(address()); }
    /** @return a {@link ByteBuffer} view of the data pointed to by the {@code tagTable} field. */
    @NativeType("void *")
    public ByteBuffer tagTable(int capacity) { return ntagTable(address(), capacity); }

    /** Sets the specified value to the {@code fd} field. */
    public drmHashEntry fd(int value) { nfd(address(), value); return this; }
    /** Sets the specified value to the {@code f} field. */
    public drmHashEntry f(@NativeType("void (*) (int, void *, void *)") fI value) { nf(address(), value); return this; }
    /** Sets the address of the specified {@link ByteBuffer} to the {@code tagTable} field. */
    public drmHashEntry tagTable(@NativeType("void *") ByteBuffer value) { ntagTable(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drmHashEntry set(
        int fd,
        fI f,
        ByteBuffer tagTable
    ) {
        fd(fd);
        f(f);
        tagTable(tagTable);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drmHashEntry set(drmHashEntry src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drmHashEntry} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drmHashEntry malloc() {
        return new drmHashEntry(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drmHashEntry} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drmHashEntry calloc() {
        return new drmHashEntry(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drmHashEntry} instance allocated with {@link BufferUtils}. */
    public static drmHashEntry create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drmHashEntry(memAddress(container), container);
    }

    /** Returns a new {@code drmHashEntry} instance for the specified memory address. */
    public static drmHashEntry create(long address) {
        return new drmHashEntry(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drmHashEntry createSafe(long address) {
        return address == NULL ? null : new drmHashEntry(address, null);
    }

    /**
     * Returns a new {@link drmHashEntry.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmHashEntry.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drmHashEntry.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmHashEntry.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmHashEntry.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drmHashEntry.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drmHashEntry.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drmHashEntry.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drmHashEntry.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drmHashEntry} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drmHashEntry malloc(MemoryStack stack) {
        return new drmHashEntry(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drmHashEntry} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drmHashEntry calloc(MemoryStack stack) {
        return new drmHashEntry(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drmHashEntry.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmHashEntry.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmHashEntry.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmHashEntry.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #fd}. */
    public static int nfd(long struct) { return memGetInt(struct + drmHashEntry.FD); }
    /** Unsafe version of {@link #f}. */
    public static f nf(long struct) { return f.create(memGetAddress(struct + drmHashEntry.F)); }
    /** Unsafe version of {@link #tagTable(int) tagTable}. */
    public static ByteBuffer ntagTable(long struct, int capacity) { return memByteBuffer(memGetAddress(struct + drmHashEntry.TAGTABLE), capacity); }

    /** Unsafe version of {@link #fd(int) fd}. */
    public static void nfd(long struct, int value) { memPutInt(struct + drmHashEntry.FD, value); }
    /** Unsafe version of {@link #f(fI) f}. */
    public static void nf(long struct, fI value) { memPutAddress(struct + drmHashEntry.F, value.address()); }
    /** Unsafe version of {@link #tagTable(ByteBuffer) tagTable}. */
    public static void ntagTable(long struct, ByteBuffer value) { memPutAddress(struct + drmHashEntry.TAGTABLE, memAddress(value)); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + drmHashEntry.F));
        check(memGetAddress(struct + drmHashEntry.TAGTABLE));
    }

    // -----------------------------------

    /** An array of {@link drmHashEntry} structs. */
    public static class Buffer extends StructBuffer<drmHashEntry, Buffer> implements NativeResource {

        private static final drmHashEntry ELEMENT_FACTORY = drmHashEntry.create(-1L);

        /**
         * Creates a new {@code drmHashEntry.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drmHashEntry#SIZEOF}, and its mark will be undefined.</p>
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
        protected drmHashEntry getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code fd} field. */
        public int fd() { return drmHashEntry.nfd(address()); }
        /** @return the value of the {@code f} field. */
        @NativeType("void (*) (int, void *, void *)")
        public f f() { return drmHashEntry.nf(address()); }
        /** @return a {@link ByteBuffer} view of the data pointed to by the {@code tagTable} field. */
        @NativeType("void *")
        public ByteBuffer tagTable(int capacity) { return drmHashEntry.ntagTable(address(), capacity); }

        /** Sets the specified value to the {@code fd} field. */
        public drmHashEntry.Buffer fd(int value) { drmHashEntry.nfd(address(), value); return this; }
        /** Sets the specified value to the {@code f} field. */
        public drmHashEntry.Buffer f(@NativeType("void (*) (int, void *, void *)") fI value) { drmHashEntry.nf(address(), value); return this; }
        /** Sets the address of the specified {@link ByteBuffer} to the {@code tagTable} field. */
        public drmHashEntry.Buffer tagTable(@NativeType("void *") ByteBuffer value) { drmHashEntry.ntagTable(address(), value); return this; }

    }

}