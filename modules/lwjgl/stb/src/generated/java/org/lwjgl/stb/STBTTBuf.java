/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.stb;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.system.*;

import static org.lwjgl.system.MemoryUtil.*;

/**
 * <pre>{@code
 * struct stbtt__buf {
 *     unsigned char * data;
 *     int cursor;
 *     int size;
 * }}</pre>
 */
@NativeType("struct stbtt__buf")
class STBTTBuf extends Struct<STBTTBuf> {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        DATA,
        CURSOR,
        SIZE;

    static {
        var layout = __struct(
            __member(POINTER_SIZE),
            __member(4),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        DATA = layout.offsetof(0);
        CURSOR = layout.offsetof(1);
        SIZE = layout.offsetof(2);
    }

    protected STBTTBuf(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected STBTTBuf create(long address, @Nullable ByteBuffer container) {
        return new STBTTBuf(address, container);
    }

    /**
     * Creates a {@code STBTTBuf} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    STBTTBuf(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    // -----------------------------------

    /** Returns a new {@code STBTTBuf} instance for the specified memory address. */
    public static STBTTBuf create(long address) {
        return new STBTTBuf(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable STBTTBuf createSafe(long address) {
        return address == NULL ? null : new STBTTBuf(address, null);
    }

    /**
     * Create a {@link STBTTBuf.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static STBTTBuf.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static STBTTBuf.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    // -----------------------------------

    static ByteBuffer ndata(long struct, int capacity) { return memByteBuffer(memGetAddress(struct + STBTTBuf.DATA), capacity); }
    static int ncursor(long struct) { return memGetInt(struct + STBTTBuf.CURSOR); }
    static int nsize(long struct) { return memGetInt(struct + STBTTBuf.SIZE); }

    // -----------------------------------

    /** An array of {@link STBTTBuf} structs. */
    public static class Buffer extends StructBuffer<STBTTBuf, Buffer> {

        private static final STBTTBuf ELEMENT_FACTORY = STBTTBuf.create(-1L);

        /**
         * Creates a new {@code STBTTBuf.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link STBTTBuf#SIZEOF}, and its mark will be undefined.</p>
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
        protected STBTTBuf getElementFactory() {
            return ELEMENT_FACTORY;
        }

    }

}