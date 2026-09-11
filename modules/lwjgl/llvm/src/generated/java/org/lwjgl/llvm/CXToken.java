/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.llvm;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.Struct;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/**
 * <pre>{@code
 * struct CXToken {
 *     unsigned int_data[4];
 *     void * ptr_data;
 * }}</pre>
 */
public class CXToken extends Struct<CXToken> {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        INT_DATA,
        PTR_DATA;

    static {
        var layout = __struct(
            __array(4, 4),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        INT_DATA = layout.offsetof(0);
        PTR_DATA = layout.offsetof(1);
    }

    /** Native layout model for by-value calls. */
    public interface FFM {}

    /** The FFM binder for this struct. */
    public static final StructBinder<FFM> $ = ffmStruct(FFM.class, LLVMCore.LazyInit.BINDER_CONFIG)
        .m("int_data", uint32_t.array(4))
        .m("ptr_data", opaque.p())
        .build();

    protected CXToken(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected CXToken create(long address, @Nullable ByteBuffer container) {
        return new CXToken(address, container);
    }

    /**
     * Creates a {@code CXToken} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public CXToken(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return a {@link IntBuffer} view of the {@code int_data} field. */
    public @NativeType("unsigned[4]") IntBuffer int_data() { return nint_data(address()); }
    /** @return the value at the specified index of the {@code int_data} field. */
    public @NativeType("unsigned") int int_data(int index) { return nint_data(address(), index); }
    /** @return the value of the {@code ptr_data} field. */
    public @NativeType("void *") long ptr_data() { return nptr_data(address()); }

    // -----------------------------------

    /** Returns a new {@code CXToken} instance for the specified memory address. */
    public static CXToken create(long address) {
        return new CXToken(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable CXToken createSafe(long address) {
        return address == NULL ? null : new CXToken(address, null);
    }

    /**
     * Create a {@link CXToken.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static CXToken.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static CXToken.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #int_data() int_data}. */
    public static IntBuffer nint_data(long struct) { return memIntBuffer(struct + CXToken.INT_DATA, 4); }
    /** Unsafe version of {@link #int_data(int) int_data}. */
    public static int nint_data(long struct, int index) { return memGetInt(struct + CXToken.INT_DATA + check(index, 4) * 4); }
    /** Unsafe version of {@link #ptr_data() ptr_data}. */
    public static long nptr_data(long struct) { return memGetAddress(struct + CXToken.PTR_DATA); }

    // -----------------------------------

    /** An array of {@link CXToken} structs. */
    public static class Buffer extends StructBuffer<CXToken, Buffer> {

        private static final CXToken ELEMENT_FACTORY = CXToken.create(-1L);

        /**
         * Creates a new {@code CXToken.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link CXToken#SIZEOF}, and its mark will be undefined.</p>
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
        protected CXToken getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return a {@link IntBuffer} view of the {@code int_data} field. */
        public @NativeType("unsigned[4]") IntBuffer int_data() { return CXToken.nint_data(address()); }
        /** @return the value at the specified index of the {@code int_data} field. */
        public @NativeType("unsigned") int int_data(int index) { return CXToken.nint_data(address(), index); }
        /** @return the value of the {@code ptr_data} field. */
        public @NativeType("void *") long ptr_data() { return CXToken.nptr_data(address()); }

    }

}