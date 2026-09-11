/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.lz4;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.system.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.util.lz4.LZ4.LZ4_STREAM_MINSIZE;

/**
 * <pre><code>
 * union LZ4_stream_t {
 *     char minStateSize[LZ4_STREAM_MINSIZE];
 *     {@link LZ4StreamInternal struct LZ4_stream_t_internal} internal_donotuse;
 * }</code></pre>
 */
@NativeType("union LZ4_stream_t")
public class LZ4Stream extends Struct<LZ4Stream> {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        MINSTATESIZE,
        INTERNAL_DONOTUSE;

    static {
        LZ4StreamInternal.createSafe(NULL);

        var layout = __union(
            __array(1, LZ4_STREAM_MINSIZE),
            __member(LZ4StreamInternal.SIZEOF, LZ4StreamInternal.ALIGNOF)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        MINSTATESIZE = layout.offsetof(0);
        INTERNAL_DONOTUSE = layout.offsetof(1);
    }

    protected LZ4Stream(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected LZ4Stream create(long address, @Nullable ByteBuffer container) {
        return new LZ4Stream(address, container);
    }

    /**
     * Creates a {@code LZ4Stream} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public LZ4Stream(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return a {@link ByteBuffer} view of the {@code minStateSize} field. */
    public @NativeType("char[LZ4_STREAM_MINSIZE]") ByteBuffer minStateSize() { return nminStateSize(address()); }
    /** @return the value at the specified index of the {@code minStateSize} field. */
    public @NativeType("char") byte minStateSize(int index) { return nminStateSize(address(), index); }
    /** @return a {@link LZ4StreamInternal} view of the {@code internal_donotuse} field. */
    public @NativeType("struct LZ4_stream_t_internal") LZ4StreamInternal internal_donotuse() { return ninternal_donotuse(address()); }

    // -----------------------------------

    /** Returns a new {@code LZ4Stream} instance for the specified memory address. */
    public static LZ4Stream create(long address) {
        return new LZ4Stream(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable LZ4Stream createSafe(long address) {
        return address == NULL ? null : new LZ4Stream(address, null);
    }

    /**
     * Create a {@link LZ4Stream.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static LZ4Stream.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static LZ4Stream.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #minStateSize() minStateSize}. */
    public static ByteBuffer nminStateSize(long struct) { return memByteBuffer(struct + LZ4Stream.MINSTATESIZE, LZ4_STREAM_MINSIZE); }
    /** Unsafe version of {@link #minStateSize(int) minStateSize}. */
    public static byte nminStateSize(long struct, int index) { return memGetByte(struct + LZ4Stream.MINSTATESIZE + check(index, LZ4_STREAM_MINSIZE) * 1); }
    /** Unsafe version of {@link #internal_donotuse() internal_donotuse}. */
    public static LZ4StreamInternal ninternal_donotuse(long struct) { return LZ4StreamInternal.create(struct + LZ4Stream.INTERNAL_DONOTUSE); }

    // -----------------------------------

    /** An array of {@link LZ4Stream} structs. */
    public static class Buffer extends StructBuffer<LZ4Stream, Buffer> {

        private static final LZ4Stream ELEMENT_FACTORY = LZ4Stream.create(-1L);

        /**
         * Creates a new {@code LZ4Stream.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link LZ4Stream#SIZEOF}, and its mark will be undefined.</p>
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
        protected LZ4Stream getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return a {@link ByteBuffer} view of the {@code minStateSize} field. */
        public @NativeType("char[LZ4_STREAM_MINSIZE]") ByteBuffer minStateSize() { return LZ4Stream.nminStateSize(address()); }
        /** @return the value at the specified index of the {@code minStateSize} field. */
        public @NativeType("char") byte minStateSize(int index) { return LZ4Stream.nminStateSize(address(), index); }
        /** @return a {@link LZ4StreamInternal} view of the {@code internal_donotuse} field. */
        public @NativeType("struct LZ4_stream_t_internal") LZ4StreamInternal internal_donotuse() { return LZ4Stream.ninternal_donotuse(address()); }

    }

}