/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.llvm;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.system.*;

import static org.lwjgl.system.MemoryUtil.*;

/**
 * <pre><code>
 * struct CXSourceRangeList {
 *     unsigned count;
 *     {@link CXSourceRange CXSourceRange} * ranges;
 * }</code></pre>
 */
public class CXSourceRangeList extends Struct<CXSourceRangeList> {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        COUNT,
        RANGES;

    static {
        var layout = __struct(
            __member(4),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        COUNT = layout.offsetof(0);
        RANGES = layout.offsetof(1);
    }

    protected CXSourceRangeList(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected CXSourceRangeList create(long address, @Nullable ByteBuffer container) {
        return new CXSourceRangeList(address, container);
    }

    /**
     * Creates a {@code CXSourceRangeList} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public CXSourceRangeList(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code count} field. */
    public @NativeType("unsigned") int count() { return ncount(address()); }
    /** @return a {@link CXSourceRange.Buffer} view of the struct array pointed to by the {@code ranges} field. */
    public @NativeType("CXSourceRange *") CXSourceRange.Buffer ranges() { return nranges(address()); }

    // -----------------------------------

    /** Returns a new {@code CXSourceRangeList} instance for the specified memory address. */
    public static CXSourceRangeList create(long address) {
        return new CXSourceRangeList(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable CXSourceRangeList createSafe(long address) {
        return address == NULL ? null : new CXSourceRangeList(address, null);
    }

    /**
     * Create a {@link CXSourceRangeList.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static CXSourceRangeList.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static CXSourceRangeList.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #count() count}. */
    public static int ncount(long struct) { return memGetInt(struct + CXSourceRangeList.COUNT); }
    /** Unsafe version of {@link #ranges() ranges}. */
    public static CXSourceRange.Buffer nranges(long struct) { return CXSourceRange.create(memGetAddress(struct + CXSourceRangeList.RANGES), ncount(struct)); }

    // -----------------------------------

    /** An array of {@link CXSourceRangeList} structs. */
    public static class Buffer extends StructBuffer<CXSourceRangeList, Buffer> {

        private static final CXSourceRangeList ELEMENT_FACTORY = CXSourceRangeList.create(-1L);

        /**
         * Creates a new {@code CXSourceRangeList.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link CXSourceRangeList#SIZEOF}, and its mark will be undefined.</p>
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
        protected CXSourceRangeList getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code count} field. */
        public @NativeType("unsigned") int count() { return CXSourceRangeList.ncount(address()); }
        /** @return a {@link CXSourceRange.Buffer} view of the struct array pointed to by the {@code ranges} field. */
        public @NativeType("CXSourceRange *") CXSourceRange.Buffer ranges() { return CXSourceRangeList.nranges(address()); }

    }

}