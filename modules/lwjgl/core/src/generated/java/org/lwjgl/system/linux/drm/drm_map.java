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
 * struct drm_map {
 *     unsigned long offset;
 *     unsigned long size;
 *     enum drm_map_type type;
 *     enum drm_map_flags flags;
 *     void * handle;
 *     int mtrr;
 * }}</pre>
 */
@NativeType("struct drm_map")
public class drm_map extends Struct<drm_map> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        OFFSET,
        SIZE,
        TYPE,
        FLAGS,
        HANDLE,
        MTRR;

    static {
        Layout layout = __struct(
            __member(CLONG_SIZE),
            __member(CLONG_SIZE),
            __member(4),
            __member(4),
            __member(POINTER_SIZE),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        OFFSET = layout.offsetof(0);
        SIZE = layout.offsetof(1);
        TYPE = layout.offsetof(2);
        FLAGS = layout.offsetof(3);
        HANDLE = layout.offsetof(4);
        MTRR = layout.offsetof(5);
    }

    protected drm_map(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drm_map create(long address, @Nullable ByteBuffer container) {
        return new drm_map(address, container);
    }

    /**
     * Creates a {@code drm_map} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drm_map(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code offset} field. */
    @NativeType("unsigned long")
    public long offset() { return noffset(address()); }
    /** @return the value of the {@code size} field. */
    @NativeType("unsigned long")
    public long size() { return nsize(address()); }
    /** @return the value of the {@code type} field. */
    @NativeType("enum drm_map_type")
    public int type() { return ntype(address()); }
    /** @return the value of the {@code flags} field. */
    @NativeType("enum drm_map_flags")
    public int flags() { return nflags(address()); }
    /** @return a {@link ByteBuffer} view of the data pointed to by the {@code handle} field. */
    @NativeType("void *")
    public ByteBuffer handle(int capacity) { return nhandle(address(), capacity); }
    /** @return the value of the {@code mtrr} field. */
    public int mtrr() { return nmtrr(address()); }

    /** Sets the specified value to the {@code offset} field. */
    public drm_map offset(@NativeType("unsigned long") long value) { noffset(address(), value); return this; }
    /** Sets the specified value to the {@code size} field. */
    public drm_map size(@NativeType("unsigned long") long value) { nsize(address(), value); return this; }
    /** Sets the specified value to the {@code type} field. */
    public drm_map type(@NativeType("enum drm_map_type") int value) { ntype(address(), value); return this; }
    /** Sets the specified value to the {@code flags} field. */
    public drm_map flags(@NativeType("enum drm_map_flags") int value) { nflags(address(), value); return this; }
    /** Sets the address of the specified {@link ByteBuffer} to the {@code handle} field. */
    public drm_map handle(@NativeType("void *") ByteBuffer value) { nhandle(address(), value); return this; }
    /** Sets the specified value to the {@code mtrr} field. */
    public drm_map mtrr(int value) { nmtrr(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drm_map set(
        long offset,
        long size,
        int type,
        int flags,
        ByteBuffer handle,
        int mtrr
    ) {
        offset(offset);
        size(size);
        type(type);
        flags(flags);
        handle(handle);
        mtrr(mtrr);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drm_map set(drm_map src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drm_map} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drm_map malloc() {
        return new drm_map(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drm_map} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drm_map calloc() {
        return new drm_map(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drm_map} instance allocated with {@link BufferUtils}. */
    public static drm_map create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drm_map(memAddress(container), container);
    }

    /** Returns a new {@code drm_map} instance for the specified memory address. */
    public static drm_map create(long address) {
        return new drm_map(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drm_map createSafe(long address) {
        return address == NULL ? null : new drm_map(address, null);
    }

    /**
     * Returns a new {@link drm_map.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_map.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drm_map.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_map.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_map.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drm_map.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drm_map.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drm_map.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drm_map.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drm_map} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_map malloc(MemoryStack stack) {
        return new drm_map(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drm_map} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_map calloc(MemoryStack stack) {
        return new drm_map(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drm_map.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_map.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_map.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_map.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #offset}. */
    public static long noffset(long struct) { return memGetCLong(struct + drm_map.OFFSET); }
    /** Unsafe version of {@link #size}. */
    public static long nsize(long struct) { return memGetCLong(struct + drm_map.SIZE); }
    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + drm_map.TYPE); }
    /** Unsafe version of {@link #flags}. */
    public static int nflags(long struct) { return memGetInt(struct + drm_map.FLAGS); }
    /** Unsafe version of {@link #handle(int) handle}. */
    public static ByteBuffer nhandle(long struct, int capacity) { return memByteBuffer(memGetAddress(struct + drm_map.HANDLE), capacity); }
    /** Unsafe version of {@link #mtrr}. */
    public static int nmtrr(long struct) { return memGetInt(struct + drm_map.MTRR); }

    /** Unsafe version of {@link #offset(long) offset}. */
    public static void noffset(long struct, long value) { memPutCLong(struct + drm_map.OFFSET, value); }
    /** Unsafe version of {@link #size(long) size}. */
    public static void nsize(long struct, long value) { memPutCLong(struct + drm_map.SIZE, value); }
    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + drm_map.TYPE, value); }
    /** Unsafe version of {@link #flags(int) flags}. */
    public static void nflags(long struct, int value) { memPutInt(struct + drm_map.FLAGS, value); }
    /** Unsafe version of {@link #handle(ByteBuffer) handle}. */
    public static void nhandle(long struct, ByteBuffer value) { memPutAddress(struct + drm_map.HANDLE, memAddress(value)); }
    /** Unsafe version of {@link #mtrr(int) mtrr}. */
    public static void nmtrr(long struct, int value) { memPutInt(struct + drm_map.MTRR, value); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + drm_map.HANDLE));
    }

    // -----------------------------------

    /** An array of {@link drm_map} structs. */
    public static class Buffer extends StructBuffer<drm_map, Buffer> implements NativeResource {

        private static final drm_map ELEMENT_FACTORY = drm_map.create(-1L);

        /**
         * Creates a new {@code drm_map.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drm_map#SIZEOF}, and its mark will be undefined.</p>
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
        protected drm_map getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code offset} field. */
        @NativeType("unsigned long")
        public long offset() { return drm_map.noffset(address()); }
        /** @return the value of the {@code size} field. */
        @NativeType("unsigned long")
        public long size() { return drm_map.nsize(address()); }
        /** @return the value of the {@code type} field. */
        @NativeType("enum drm_map_type")
        public int type() { return drm_map.ntype(address()); }
        /** @return the value of the {@code flags} field. */
        @NativeType("enum drm_map_flags")
        public int flags() { return drm_map.nflags(address()); }
        /** @return a {@link ByteBuffer} view of the data pointed to by the {@code handle} field. */
        @NativeType("void *")
        public ByteBuffer handle(int capacity) { return drm_map.nhandle(address(), capacity); }
        /** @return the value of the {@code mtrr} field. */
        public int mtrr() { return drm_map.nmtrr(address()); }

        /** Sets the specified value to the {@code offset} field. */
        public drm_map.Buffer offset(@NativeType("unsigned long") long value) { drm_map.noffset(address(), value); return this; }
        /** Sets the specified value to the {@code size} field. */
        public drm_map.Buffer size(@NativeType("unsigned long") long value) { drm_map.nsize(address(), value); return this; }
        /** Sets the specified value to the {@code type} field. */
        public drm_map.Buffer type(@NativeType("enum drm_map_type") int value) { drm_map.ntype(address(), value); return this; }
        /** Sets the specified value to the {@code flags} field. */
        public drm_map.Buffer flags(@NativeType("enum drm_map_flags") int value) { drm_map.nflags(address(), value); return this; }
        /** Sets the address of the specified {@link ByteBuffer} to the {@code handle} field. */
        public drm_map.Buffer handle(@NativeType("void *") ByteBuffer value) { drm_map.nhandle(address(), value); return this; }
        /** Sets the specified value to the {@code mtrr} field. */
        public drm_map.Buffer mtrr(int value) { drm_map.nmtrr(address(), value); return this; }

    }

}