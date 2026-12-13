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
 * struct drm_buf_map_t {
 *     int count;
 *     void * virtual;
 *     {@link drm_buf_pub struct drm_buf_pub} * list;
 * }</code></pre>
 */
public class drm_buf_map_t extends Struct<drm_buf_map_t> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        COUNT,
        VIRTUAL,
        LIST;

    static {
        Layout layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        COUNT = layout.offsetof(0);
        VIRTUAL = layout.offsetof(1);
        LIST = layout.offsetof(2);
    }

    protected drm_buf_map_t(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drm_buf_map_t create(long address, @Nullable ByteBuffer container) {
        return new drm_buf_map_t(address, container);
    }

    /**
     * Creates a {@code drm_buf_map_t} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drm_buf_map_t(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code count} field. */
    public int count() { return ncount(address()); }
    /** @return a {@link ByteBuffer} view of the data pointed to by the {@code virtual} field. */
    @NativeType("void *")
    public ByteBuffer virtual(int capacity) { return nvirtual(address(), capacity); }
    /** @return a {@link drm_buf_pub} view of the struct pointed to by the {@code list} field. */
    @NativeType("struct drm_buf_pub *")
    public drm_buf_pub list() { return nlist(address()); }

    /** Sets the specified value to the {@code count} field. */
    public drm_buf_map_t count(int value) { ncount(address(), value); return this; }
    /** Sets the address of the specified {@link ByteBuffer} to the {@code virtual} field. */
    public drm_buf_map_t virtual(@NativeType("void *") ByteBuffer value) { nvirtual(address(), value); return this; }
    /** Sets the address of the specified {@link drm_buf_pub} to the {@code list} field. */
    public drm_buf_map_t list(@NativeType("struct drm_buf_pub *") drm_buf_pub value) { nlist(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drm_buf_map_t set(
        int count,
        ByteBuffer virtual,
        drm_buf_pub list
    ) {
        count(count);
        virtual(virtual);
        list(list);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drm_buf_map_t set(drm_buf_map_t src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drm_buf_map_t} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drm_buf_map_t malloc() {
        return new drm_buf_map_t(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drm_buf_map_t} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drm_buf_map_t calloc() {
        return new drm_buf_map_t(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drm_buf_map_t} instance allocated with {@link BufferUtils}. */
    public static drm_buf_map_t create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drm_buf_map_t(memAddress(container), container);
    }

    /** Returns a new {@code drm_buf_map_t} instance for the specified memory address. */
    public static drm_buf_map_t create(long address) {
        return new drm_buf_map_t(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drm_buf_map_t createSafe(long address) {
        return address == NULL ? null : new drm_buf_map_t(address, null);
    }

    /**
     * Returns a new {@link drm_buf_map_t.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_buf_map_t.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drm_buf_map_t.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_buf_map_t.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_buf_map_t.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drm_buf_map_t.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drm_buf_map_t.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drm_buf_map_t.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drm_buf_map_t.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drm_buf_map_t} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_buf_map_t malloc(MemoryStack stack) {
        return new drm_buf_map_t(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drm_buf_map_t} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_buf_map_t calloc(MemoryStack stack) {
        return new drm_buf_map_t(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drm_buf_map_t.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_buf_map_t.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_buf_map_t.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_buf_map_t.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #count}. */
    public static int ncount(long struct) { return memGetInt(struct + drm_buf_map_t.COUNT); }
    /** Unsafe version of {@link #virtual(int) virtual}. */
    public static ByteBuffer nvirtual(long struct, int capacity) { return memByteBuffer(memGetAddress(struct + drm_buf_map_t.VIRTUAL), capacity); }
    /** Unsafe version of {@link #list}. */
    public static drm_buf_pub nlist(long struct) { return drm_buf_pub.create(memGetAddress(struct + drm_buf_map_t.LIST)); }

    /** Unsafe version of {@link #count(int) count}. */
    public static void ncount(long struct, int value) { memPutInt(struct + drm_buf_map_t.COUNT, value); }
    /** Unsafe version of {@link #virtual(ByteBuffer) virtual}. */
    public static void nvirtual(long struct, ByteBuffer value) { memPutAddress(struct + drm_buf_map_t.VIRTUAL, memAddress(value)); }
    /** Unsafe version of {@link #list(drm_buf_pub) list}. */
    public static void nlist(long struct, drm_buf_pub value) { memPutAddress(struct + drm_buf_map_t.LIST, value.address()); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + drm_buf_map_t.VIRTUAL));
        long list = memGetAddress(struct + drm_buf_map_t.LIST);
        check(list);
        drm_buf_pub.validate(list);
    }

    // -----------------------------------

    /** An array of {@link drm_buf_map_t} structs. */
    public static class Buffer extends StructBuffer<drm_buf_map_t, Buffer> implements NativeResource {

        private static final drm_buf_map_t ELEMENT_FACTORY = drm_buf_map_t.create(-1L);

        /**
         * Creates a new {@code drm_buf_map_t.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drm_buf_map_t#SIZEOF}, and its mark will be undefined.</p>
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
        protected drm_buf_map_t getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code count} field. */
        public int count() { return drm_buf_map_t.ncount(address()); }
        /** @return a {@link ByteBuffer} view of the data pointed to by the {@code virtual} field. */
        @NativeType("void *")
        public ByteBuffer virtual(int capacity) { return drm_buf_map_t.nvirtual(address(), capacity); }
        /** @return a {@link drm_buf_pub} view of the struct pointed to by the {@code list} field. */
        @NativeType("struct drm_buf_pub *")
        public drm_buf_pub list() { return drm_buf_map_t.nlist(address()); }

        /** Sets the specified value to the {@code count} field. */
        public drm_buf_map_t.Buffer count(int value) { drm_buf_map_t.ncount(address(), value); return this; }
        /** Sets the address of the specified {@link ByteBuffer} to the {@code virtual} field. */
        public drm_buf_map_t.Buffer virtual(@NativeType("void *") ByteBuffer value) { drm_buf_map_t.nvirtual(address(), value); return this; }
        /** Sets the address of the specified {@link drm_buf_pub} to the {@code list} field. */
        public drm_buf_map_t.Buffer list(@NativeType("struct drm_buf_pub *") drm_buf_pub value) { drm_buf_map_t.nlist(address(), value); return this; }

    }

}