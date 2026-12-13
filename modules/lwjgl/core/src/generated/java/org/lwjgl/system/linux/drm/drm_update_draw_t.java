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
 * struct drm_update_draw_t {
 *     drm_drawable_t handle;
 *     unsigned int type;
 *     unsigned int num;
 *     unsigned long long data;
 * }}</pre>
 */
public class drm_update_draw_t extends Struct<drm_update_draw_t> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        HANDLE,
        TYPE,
        NUM,
        DATA;

    static {
        Layout layout = __struct(
            __member(4),
            __member(4),
            __member(4),
            __member(8)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        HANDLE = layout.offsetof(0);
        TYPE = layout.offsetof(1);
        NUM = layout.offsetof(2);
        DATA = layout.offsetof(3);
    }

    protected drm_update_draw_t(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drm_update_draw_t create(long address, @Nullable ByteBuffer container) {
        return new drm_update_draw_t(address, container);
    }

    /**
     * Creates a {@code drm_update_draw_t} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drm_update_draw_t(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code handle} field. */
    @NativeType("drm_drawable_t")
    public int handle() { return nhandle(address()); }
    /** @return the value of the {@code type} field. */
    @NativeType("unsigned int")
    public int type() { return ntype(address()); }
    /** @return the value of the {@code num} field. */
    @NativeType("unsigned int")
    public int num() { return nnum(address()); }
    /** @return the value of the {@code data} field. */
    @NativeType("unsigned long long")
    public long data() { return ndata(address()); }

    /** Sets the specified value to the {@code handle} field. */
    public drm_update_draw_t handle(@NativeType("drm_drawable_t") int value) { nhandle(address(), value); return this; }
    /** Sets the specified value to the {@code type} field. */
    public drm_update_draw_t type(@NativeType("unsigned int") int value) { ntype(address(), value); return this; }
    /** Sets the specified value to the {@code num} field. */
    public drm_update_draw_t num(@NativeType("unsigned int") int value) { nnum(address(), value); return this; }
    /** Sets the specified value to the {@code data} field. */
    public drm_update_draw_t data(@NativeType("unsigned long long") long value) { ndata(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drm_update_draw_t set(
        int handle,
        int type,
        int num,
        long data
    ) {
        handle(handle);
        type(type);
        num(num);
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
    public drm_update_draw_t set(drm_update_draw_t src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drm_update_draw_t} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drm_update_draw_t malloc() {
        return new drm_update_draw_t(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drm_update_draw_t} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drm_update_draw_t calloc() {
        return new drm_update_draw_t(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drm_update_draw_t} instance allocated with {@link BufferUtils}. */
    public static drm_update_draw_t create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drm_update_draw_t(memAddress(container), container);
    }

    /** Returns a new {@code drm_update_draw_t} instance for the specified memory address. */
    public static drm_update_draw_t create(long address) {
        return new drm_update_draw_t(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drm_update_draw_t createSafe(long address) {
        return address == NULL ? null : new drm_update_draw_t(address, null);
    }

    /**
     * Returns a new {@link drm_update_draw_t.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_update_draw_t.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drm_update_draw_t.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_update_draw_t.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_update_draw_t.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drm_update_draw_t.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drm_update_draw_t.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drm_update_draw_t.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drm_update_draw_t.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drm_update_draw_t} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_update_draw_t malloc(MemoryStack stack) {
        return new drm_update_draw_t(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drm_update_draw_t} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_update_draw_t calloc(MemoryStack stack) {
        return new drm_update_draw_t(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drm_update_draw_t.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_update_draw_t.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_update_draw_t.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_update_draw_t.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #handle}. */
    public static int nhandle(long struct) { return memGetInt(struct + drm_update_draw_t.HANDLE); }
    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + drm_update_draw_t.TYPE); }
    /** Unsafe version of {@link #num}. */
    public static int nnum(long struct) { return memGetInt(struct + drm_update_draw_t.NUM); }
    /** Unsafe version of {@link #data}. */
    public static long ndata(long struct) { return memGetLong(struct + drm_update_draw_t.DATA); }

    /** Unsafe version of {@link #handle(int) handle}. */
    public static void nhandle(long struct, int value) { memPutInt(struct + drm_update_draw_t.HANDLE, value); }
    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + drm_update_draw_t.TYPE, value); }
    /** Unsafe version of {@link #num(int) num}. */
    public static void nnum(long struct, int value) { memPutInt(struct + drm_update_draw_t.NUM, value); }
    /** Unsafe version of {@link #data(long) data}. */
    public static void ndata(long struct, long value) { memPutLong(struct + drm_update_draw_t.DATA, value); }

    // -----------------------------------

    /** An array of {@link drm_update_draw_t} structs. */
    public static class Buffer extends StructBuffer<drm_update_draw_t, Buffer> implements NativeResource {

        private static final drm_update_draw_t ELEMENT_FACTORY = drm_update_draw_t.create(-1L);

        /**
         * Creates a new {@code drm_update_draw_t.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drm_update_draw_t#SIZEOF}, and its mark will be undefined.</p>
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
        protected drm_update_draw_t getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code handle} field. */
        @NativeType("drm_drawable_t")
        public int handle() { return drm_update_draw_t.nhandle(address()); }
        /** @return the value of the {@code type} field. */
        @NativeType("unsigned int")
        public int type() { return drm_update_draw_t.ntype(address()); }
        /** @return the value of the {@code num} field. */
        @NativeType("unsigned int")
        public int num() { return drm_update_draw_t.nnum(address()); }
        /** @return the value of the {@code data} field. */
        @NativeType("unsigned long long")
        public long data() { return drm_update_draw_t.ndata(address()); }

        /** Sets the specified value to the {@code handle} field. */
        public drm_update_draw_t.Buffer handle(@NativeType("drm_drawable_t") int value) { drm_update_draw_t.nhandle(address(), value); return this; }
        /** Sets the specified value to the {@code type} field. */
        public drm_update_draw_t.Buffer type(@NativeType("unsigned int") int value) { drm_update_draw_t.ntype(address(), value); return this; }
        /** Sets the specified value to the {@code num} field. */
        public drm_update_draw_t.Buffer num(@NativeType("unsigned int") int value) { drm_update_draw_t.nnum(address(), value); return this; }
        /** Sets the specified value to the {@code data} field. */
        public drm_update_draw_t.Buffer data(@NativeType("unsigned long long") long value) { drm_update_draw_t.ndata(address(), value); return this; }

    }

}