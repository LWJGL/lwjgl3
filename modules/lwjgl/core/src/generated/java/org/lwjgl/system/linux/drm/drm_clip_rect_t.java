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

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.MemoryStack.*;

/**
 * <pre>{@code
 * struct drm_clip_rect_t {
 *     unsigned short x1;
 *     unsigned short y1;
 *     unsigned short x2;
 *     unsigned short y2;
 * }}</pre>
 */
public class drm_clip_rect_t extends Struct<drm_clip_rect_t> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        X1,
        Y1,
        X2,
        Y2;

    static {
        Layout layout = __struct(
            __member(2),
            __member(2),
            __member(2),
            __member(2)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        X1 = layout.offsetof(0);
        Y1 = layout.offsetof(1);
        X2 = layout.offsetof(2);
        Y2 = layout.offsetof(3);
    }

    protected drm_clip_rect_t(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drm_clip_rect_t create(long address, @Nullable ByteBuffer container) {
        return new drm_clip_rect_t(address, container);
    }

    /**
     * Creates a {@code drm_clip_rect_t} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drm_clip_rect_t(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code x1} field. */
    @NativeType("unsigned short")
    public short x1() { return nx1(address()); }
    /** @return the value of the {@code y1} field. */
    @NativeType("unsigned short")
    public short y1() { return ny1(address()); }
    /** @return the value of the {@code x2} field. */
    @NativeType("unsigned short")
    public short x2() { return nx2(address()); }
    /** @return the value of the {@code y2} field. */
    @NativeType("unsigned short")
    public short y2() { return ny2(address()); }

    /** Sets the specified value to the {@code x1} field. */
    public drm_clip_rect_t x1(@NativeType("unsigned short") short value) { nx1(address(), value); return this; }
    /** Sets the specified value to the {@code y1} field. */
    public drm_clip_rect_t y1(@NativeType("unsigned short") short value) { ny1(address(), value); return this; }
    /** Sets the specified value to the {@code x2} field. */
    public drm_clip_rect_t x2(@NativeType("unsigned short") short value) { nx2(address(), value); return this; }
    /** Sets the specified value to the {@code y2} field. */
    public drm_clip_rect_t y2(@NativeType("unsigned short") short value) { ny2(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drm_clip_rect_t set(
        short x1,
        short y1,
        short x2,
        short y2
    ) {
        x1(x1);
        y1(y1);
        x2(x2);
        y2(y2);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drm_clip_rect_t set(drm_clip_rect_t src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drm_clip_rect_t} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drm_clip_rect_t malloc() {
        return new drm_clip_rect_t(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drm_clip_rect_t} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drm_clip_rect_t calloc() {
        return new drm_clip_rect_t(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drm_clip_rect_t} instance allocated with {@link BufferUtils}. */
    public static drm_clip_rect_t create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drm_clip_rect_t(memAddress(container), container);
    }

    /** Returns a new {@code drm_clip_rect_t} instance for the specified memory address. */
    public static drm_clip_rect_t create(long address) {
        return new drm_clip_rect_t(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drm_clip_rect_t createSafe(long address) {
        return address == NULL ? null : new drm_clip_rect_t(address, null);
    }

    /**
     * Returns a new {@link drm_clip_rect_t.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_clip_rect_t.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drm_clip_rect_t.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_clip_rect_t.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_clip_rect_t.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drm_clip_rect_t.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drm_clip_rect_t.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drm_clip_rect_t.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drm_clip_rect_t.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drm_clip_rect_t} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_clip_rect_t malloc(MemoryStack stack) {
        return new drm_clip_rect_t(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drm_clip_rect_t} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_clip_rect_t calloc(MemoryStack stack) {
        return new drm_clip_rect_t(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drm_clip_rect_t.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_clip_rect_t.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_clip_rect_t.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_clip_rect_t.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #x1}. */
    public static short nx1(long struct) { return memGetShort(struct + drm_clip_rect_t.X1); }
    /** Unsafe version of {@link #y1}. */
    public static short ny1(long struct) { return memGetShort(struct + drm_clip_rect_t.Y1); }
    /** Unsafe version of {@link #x2}. */
    public static short nx2(long struct) { return memGetShort(struct + drm_clip_rect_t.X2); }
    /** Unsafe version of {@link #y2}. */
    public static short ny2(long struct) { return memGetShort(struct + drm_clip_rect_t.Y2); }

    /** Unsafe version of {@link #x1(short) x1}. */
    public static void nx1(long struct, short value) { memPutShort(struct + drm_clip_rect_t.X1, value); }
    /** Unsafe version of {@link #y1(short) y1}. */
    public static void ny1(long struct, short value) { memPutShort(struct + drm_clip_rect_t.Y1, value); }
    /** Unsafe version of {@link #x2(short) x2}. */
    public static void nx2(long struct, short value) { memPutShort(struct + drm_clip_rect_t.X2, value); }
    /** Unsafe version of {@link #y2(short) y2}. */
    public static void ny2(long struct, short value) { memPutShort(struct + drm_clip_rect_t.Y2, value); }

    // -----------------------------------

    /** An array of {@link drm_clip_rect_t} structs. */
    public static class Buffer extends StructBuffer<drm_clip_rect_t, Buffer> implements NativeResource {

        private static final drm_clip_rect_t ELEMENT_FACTORY = drm_clip_rect_t.create(-1L);

        /**
         * Creates a new {@code drm_clip_rect_t.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drm_clip_rect_t#SIZEOF}, and its mark will be undefined.</p>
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
        protected drm_clip_rect_t getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code x1} field. */
        @NativeType("unsigned short")
        public short x1() { return drm_clip_rect_t.nx1(address()); }
        /** @return the value of the {@code y1} field. */
        @NativeType("unsigned short")
        public short y1() { return drm_clip_rect_t.ny1(address()); }
        /** @return the value of the {@code x2} field. */
        @NativeType("unsigned short")
        public short x2() { return drm_clip_rect_t.nx2(address()); }
        /** @return the value of the {@code y2} field. */
        @NativeType("unsigned short")
        public short y2() { return drm_clip_rect_t.ny2(address()); }

        /** Sets the specified value to the {@code x1} field. */
        public drm_clip_rect_t.Buffer x1(@NativeType("unsigned short") short value) { drm_clip_rect_t.nx1(address(), value); return this; }
        /** Sets the specified value to the {@code y1} field. */
        public drm_clip_rect_t.Buffer y1(@NativeType("unsigned short") short value) { drm_clip_rect_t.ny1(address(), value); return this; }
        /** Sets the specified value to the {@code x2} field. */
        public drm_clip_rect_t.Buffer x2(@NativeType("unsigned short") short value) { drm_clip_rect_t.nx2(address(), value); return this; }
        /** Sets the specified value to the {@code y2} field. */
        public drm_clip_rect_t.Buffer y2(@NativeType("unsigned short") short value) { drm_clip_rect_t.ny2(address(), value); return this; }

    }

}