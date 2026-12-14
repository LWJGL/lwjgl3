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
 * struct drm_set_client_name {
 *     __u64 name_len;
 *     __u64 name;
 * }}</pre>
 */
@NativeType("struct drm_set_client_name")
public class drm_set_client_name extends Struct<drm_set_client_name> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        NAME_LEN,
        NAME;

    static {
        Layout layout = __struct(
            __member(8),
            __member(8)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        NAME_LEN = layout.offsetof(0);
        NAME = layout.offsetof(1);
    }

    protected drm_set_client_name(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drm_set_client_name create(long address, @Nullable ByteBuffer container) {
        return new drm_set_client_name(address, container);
    }

    /**
     * Creates a {@code drm_set_client_name} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drm_set_client_name(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code name_len} field. */
    @NativeType("__u64")
    public long name_len() { return nname_len(address()); }
    /** @return the value of the {@code name} field. */
    @NativeType("__u64")
    public long name() { return nname(address()); }

    /** Sets the specified value to the {@code name_len} field. */
    public drm_set_client_name name_len(@NativeType("__u64") long value) { nname_len(address(), value); return this; }
    /** Sets the specified value to the {@code name} field. */
    public drm_set_client_name name(@NativeType("__u64") long value) { nname(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drm_set_client_name set(
        long name_len,
        long name
    ) {
        name_len(name_len);
        name(name);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drm_set_client_name set(drm_set_client_name src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drm_set_client_name} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drm_set_client_name malloc() {
        return new drm_set_client_name(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drm_set_client_name} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drm_set_client_name calloc() {
        return new drm_set_client_name(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drm_set_client_name} instance allocated with {@link BufferUtils}. */
    public static drm_set_client_name create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drm_set_client_name(memAddress(container), container);
    }

    /** Returns a new {@code drm_set_client_name} instance for the specified memory address. */
    public static drm_set_client_name create(long address) {
        return new drm_set_client_name(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drm_set_client_name createSafe(long address) {
        return address == NULL ? null : new drm_set_client_name(address, null);
    }

    /**
     * Returns a new {@link drm_set_client_name.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_set_client_name.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drm_set_client_name.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_set_client_name.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_set_client_name.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drm_set_client_name.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drm_set_client_name.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drm_set_client_name.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drm_set_client_name.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drm_set_client_name} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_set_client_name malloc(MemoryStack stack) {
        return new drm_set_client_name(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drm_set_client_name} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_set_client_name calloc(MemoryStack stack) {
        return new drm_set_client_name(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drm_set_client_name.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_set_client_name.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_set_client_name.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_set_client_name.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #name_len}. */
    public static long nname_len(long struct) { return memGetLong(struct + drm_set_client_name.NAME_LEN); }
    /** Unsafe version of {@link #name}. */
    public static long nname(long struct) { return memGetLong(struct + drm_set_client_name.NAME); }

    /** Unsafe version of {@link #name_len(long) name_len}. */
    public static void nname_len(long struct, long value) { memPutLong(struct + drm_set_client_name.NAME_LEN, value); }
    /** Unsafe version of {@link #name(long) name}. */
    public static void nname(long struct, long value) { memPutLong(struct + drm_set_client_name.NAME, value); }

    // -----------------------------------

    /** An array of {@link drm_set_client_name} structs. */
    public static class Buffer extends StructBuffer<drm_set_client_name, Buffer> implements NativeResource {

        private static final drm_set_client_name ELEMENT_FACTORY = drm_set_client_name.create(-1L);

        /**
         * Creates a new {@code drm_set_client_name.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drm_set_client_name#SIZEOF}, and its mark will be undefined.</p>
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
        protected drm_set_client_name getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code name_len} field. */
        @NativeType("__u64")
        public long name_len() { return drm_set_client_name.nname_len(address()); }
        /** @return the value of the {@code name} field. */
        @NativeType("__u64")
        public long name() { return drm_set_client_name.nname(address()); }

        /** Sets the specified value to the {@code name_len} field. */
        public drm_set_client_name.Buffer name_len(@NativeType("__u64") long value) { drm_set_client_name.nname_len(address(), value); return this; }
        /** Sets the specified value to the {@code name} field. */
        public drm_set_client_name.Buffer name(@NativeType("__u64") long value) { drm_set_client_name.nname(address(), value); return this; }

    }

}