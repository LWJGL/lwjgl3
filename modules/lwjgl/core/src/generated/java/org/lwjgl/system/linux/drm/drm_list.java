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
 * struct drm_list {
 *     int count;
 *     {@link drm_version struct drm_version} * version;
 * }</code></pre>
 */
@NativeType("struct drm_list")
public class drm_list extends Struct<drm_list> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        COUNT,
        VERSION;

    static {
        Layout layout = __struct(
            __member(4),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        COUNT = layout.offsetof(0);
        VERSION = layout.offsetof(1);
    }

    protected drm_list(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drm_list create(long address, @Nullable ByteBuffer container) {
        return new drm_list(address, container);
    }

    /**
     * Creates a {@code drm_list} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drm_list(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code count} field. */
    public int count() { return ncount(address()); }
    /** @return a {@link drm_version} view of the struct pointed to by the {@code version} field. */
    @NativeType("struct drm_version *")
    public drm_version version() { return nversion(address()); }

    /** Sets the specified value to the {@code count} field. */
    public drm_list count(int value) { ncount(address(), value); return this; }
    /** Sets the address of the specified {@link drm_version} to the {@code version} field. */
    public drm_list version(@NativeType("struct drm_version *") drm_version value) { nversion(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drm_list set(
        int count,
        drm_version version
    ) {
        count(count);
        version(version);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drm_list set(drm_list src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drm_list} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drm_list malloc() {
        return new drm_list(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drm_list} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drm_list calloc() {
        return new drm_list(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drm_list} instance allocated with {@link BufferUtils}. */
    public static drm_list create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drm_list(memAddress(container), container);
    }

    /** Returns a new {@code drm_list} instance for the specified memory address. */
    public static drm_list create(long address) {
        return new drm_list(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drm_list createSafe(long address) {
        return address == NULL ? null : new drm_list(address, null);
    }

    /**
     * Returns a new {@link drm_list.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_list.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drm_list.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_list.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_list.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drm_list.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drm_list.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drm_list.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drm_list.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drm_list} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_list malloc(MemoryStack stack) {
        return new drm_list(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drm_list} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_list calloc(MemoryStack stack) {
        return new drm_list(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drm_list.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_list.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_list.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_list.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #count}. */
    public static int ncount(long struct) { return memGetInt(struct + drm_list.COUNT); }
    /** Unsafe version of {@link #version}. */
    public static drm_version nversion(long struct) { return drm_version.create(memGetAddress(struct + drm_list.VERSION)); }

    /** Unsafe version of {@link #count(int) count}. */
    public static void ncount(long struct, int value) { memPutInt(struct + drm_list.COUNT, value); }
    /** Unsafe version of {@link #version(drm_version) version}. */
    public static void nversion(long struct, drm_version value) { memPutAddress(struct + drm_list.VERSION, value.address()); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        long version = memGetAddress(struct + drm_list.VERSION);
        check(version);
        drm_version.validate(version);
    }

    // -----------------------------------

    /** An array of {@link drm_list} structs. */
    public static class Buffer extends StructBuffer<drm_list, Buffer> implements NativeResource {

        private static final drm_list ELEMENT_FACTORY = drm_list.create(-1L);

        /**
         * Creates a new {@code drm_list.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drm_list#SIZEOF}, and its mark will be undefined.</p>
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
        protected drm_list getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code count} field. */
        public int count() { return drm_list.ncount(address()); }
        /** @return a {@link drm_version} view of the struct pointed to by the {@code version} field. */
        @NativeType("struct drm_version *")
        public drm_version version() { return drm_list.nversion(address()); }

        /** Sets the specified value to the {@code count} field. */
        public drm_list.Buffer count(int value) { drm_list.ncount(address(), value); return this; }
        /** Sets the address of the specified {@link drm_version} to the {@code version} field. */
        public drm_list.Buffer version(@NativeType("struct drm_version *") drm_version value) { drm_list.nversion(address(), value); return this; }

    }

}