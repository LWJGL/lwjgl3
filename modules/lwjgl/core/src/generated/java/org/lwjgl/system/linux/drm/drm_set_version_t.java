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
 * struct drm_set_version_t {
 *     int drm_di_major;
 *     int drm_di_minor;
 *     int drm_dd_major;
 *     int drm_dd_minor;
 * }}</pre>
 */
public class drm_set_version_t extends Struct<drm_set_version_t> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        DRM_DI_MAJOR,
        DRM_DI_MINOR,
        DRM_DD_MAJOR,
        DRM_DD_MINOR;

    static {
        Layout layout = __struct(
            __member(4),
            __member(4),
            __member(4),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        DRM_DI_MAJOR = layout.offsetof(0);
        DRM_DI_MINOR = layout.offsetof(1);
        DRM_DD_MAJOR = layout.offsetof(2);
        DRM_DD_MINOR = layout.offsetof(3);
    }

    protected drm_set_version_t(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drm_set_version_t create(long address, @Nullable ByteBuffer container) {
        return new drm_set_version_t(address, container);
    }

    /**
     * Creates a {@code drm_set_version_t} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drm_set_version_t(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code drm_di_major} field. */
    public int drm_di_major() { return ndrm_di_major(address()); }
    /** @return the value of the {@code drm_di_minor} field. */
    public int drm_di_minor() { return ndrm_di_minor(address()); }
    /** @return the value of the {@code drm_dd_major} field. */
    public int drm_dd_major() { return ndrm_dd_major(address()); }
    /** @return the value of the {@code drm_dd_minor} field. */
    public int drm_dd_minor() { return ndrm_dd_minor(address()); }

    /** Sets the specified value to the {@code drm_di_major} field. */
    public drm_set_version_t drm_di_major(int value) { ndrm_di_major(address(), value); return this; }
    /** Sets the specified value to the {@code drm_di_minor} field. */
    public drm_set_version_t drm_di_minor(int value) { ndrm_di_minor(address(), value); return this; }
    /** Sets the specified value to the {@code drm_dd_major} field. */
    public drm_set_version_t drm_dd_major(int value) { ndrm_dd_major(address(), value); return this; }
    /** Sets the specified value to the {@code drm_dd_minor} field. */
    public drm_set_version_t drm_dd_minor(int value) { ndrm_dd_minor(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drm_set_version_t set(
        int drm_di_major,
        int drm_di_minor,
        int drm_dd_major,
        int drm_dd_minor
    ) {
        drm_di_major(drm_di_major);
        drm_di_minor(drm_di_minor);
        drm_dd_major(drm_dd_major);
        drm_dd_minor(drm_dd_minor);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drm_set_version_t set(drm_set_version_t src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drm_set_version_t} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drm_set_version_t malloc() {
        return new drm_set_version_t(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drm_set_version_t} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drm_set_version_t calloc() {
        return new drm_set_version_t(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drm_set_version_t} instance allocated with {@link BufferUtils}. */
    public static drm_set_version_t create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drm_set_version_t(memAddress(container), container);
    }

    /** Returns a new {@code drm_set_version_t} instance for the specified memory address. */
    public static drm_set_version_t create(long address) {
        return new drm_set_version_t(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drm_set_version_t createSafe(long address) {
        return address == NULL ? null : new drm_set_version_t(address, null);
    }

    /**
     * Returns a new {@link drm_set_version_t.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_set_version_t.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drm_set_version_t.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_set_version_t.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_set_version_t.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drm_set_version_t.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drm_set_version_t.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drm_set_version_t.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drm_set_version_t.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drm_set_version_t} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_set_version_t malloc(MemoryStack stack) {
        return new drm_set_version_t(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drm_set_version_t} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_set_version_t calloc(MemoryStack stack) {
        return new drm_set_version_t(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drm_set_version_t.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_set_version_t.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_set_version_t.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_set_version_t.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #drm_di_major}. */
    public static int ndrm_di_major(long struct) { return memGetInt(struct + drm_set_version_t.DRM_DI_MAJOR); }
    /** Unsafe version of {@link #drm_di_minor}. */
    public static int ndrm_di_minor(long struct) { return memGetInt(struct + drm_set_version_t.DRM_DI_MINOR); }
    /** Unsafe version of {@link #drm_dd_major}. */
    public static int ndrm_dd_major(long struct) { return memGetInt(struct + drm_set_version_t.DRM_DD_MAJOR); }
    /** Unsafe version of {@link #drm_dd_minor}. */
    public static int ndrm_dd_minor(long struct) { return memGetInt(struct + drm_set_version_t.DRM_DD_MINOR); }

    /** Unsafe version of {@link #drm_di_major(int) drm_di_major}. */
    public static void ndrm_di_major(long struct, int value) { memPutInt(struct + drm_set_version_t.DRM_DI_MAJOR, value); }
    /** Unsafe version of {@link #drm_di_minor(int) drm_di_minor}. */
    public static void ndrm_di_minor(long struct, int value) { memPutInt(struct + drm_set_version_t.DRM_DI_MINOR, value); }
    /** Unsafe version of {@link #drm_dd_major(int) drm_dd_major}. */
    public static void ndrm_dd_major(long struct, int value) { memPutInt(struct + drm_set_version_t.DRM_DD_MAJOR, value); }
    /** Unsafe version of {@link #drm_dd_minor(int) drm_dd_minor}. */
    public static void ndrm_dd_minor(long struct, int value) { memPutInt(struct + drm_set_version_t.DRM_DD_MINOR, value); }

    // -----------------------------------

    /** An array of {@link drm_set_version_t} structs. */
    public static class Buffer extends StructBuffer<drm_set_version_t, Buffer> implements NativeResource {

        private static final drm_set_version_t ELEMENT_FACTORY = drm_set_version_t.create(-1L);

        /**
         * Creates a new {@code drm_set_version_t.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drm_set_version_t#SIZEOF}, and its mark will be undefined.</p>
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
        protected drm_set_version_t getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code drm_di_major} field. */
        public int drm_di_major() { return drm_set_version_t.ndrm_di_major(address()); }
        /** @return the value of the {@code drm_di_minor} field. */
        public int drm_di_minor() { return drm_set_version_t.ndrm_di_minor(address()); }
        /** @return the value of the {@code drm_dd_major} field. */
        public int drm_dd_major() { return drm_set_version_t.ndrm_dd_major(address()); }
        /** @return the value of the {@code drm_dd_minor} field. */
        public int drm_dd_minor() { return drm_set_version_t.ndrm_dd_minor(address()); }

        /** Sets the specified value to the {@code drm_di_major} field. */
        public drm_set_version_t.Buffer drm_di_major(int value) { drm_set_version_t.ndrm_di_major(address(), value); return this; }
        /** Sets the specified value to the {@code drm_di_minor} field. */
        public drm_set_version_t.Buffer drm_di_minor(int value) { drm_set_version_t.ndrm_di_minor(address(), value); return this; }
        /** Sets the specified value to the {@code drm_dd_major} field. */
        public drm_set_version_t.Buffer drm_dd_major(int value) { drm_set_version_t.ndrm_dd_major(address(), value); return this; }
        /** Sets the specified value to the {@code drm_dd_minor} field. */
        public drm_set_version_t.Buffer drm_dd_minor(int value) { drm_set_version_t.ndrm_dd_minor(address(), value); return this; }

    }

}