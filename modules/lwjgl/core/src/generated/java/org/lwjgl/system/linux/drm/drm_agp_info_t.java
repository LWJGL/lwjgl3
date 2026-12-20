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
 * struct drm_agp_info_t {
 *     int agp_version_major;
 *     int agp_version_minor;
 *     unsigned long mode;
 *     unsigned long aperture_base;
 *     unsigned long aperture_size;
 *     unsigned long memory_allowed;
 *     unsigned long memory_used;
 *     unsigned short id_vendor;
 *     unsigned short id_device;
 * }}</pre>
 */
public class drm_agp_info_t extends Struct<drm_agp_info_t> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        AGP_VERSION_MAJOR,
        AGP_VERSION_MINOR,
        MODE,
        APERTURE_BASE,
        APERTURE_SIZE,
        MEMORY_ALLOWED,
        MEMORY_USED,
        ID_VENDOR,
        ID_DEVICE;

    static {
        Layout layout = __struct(
            __member(4),
            __member(4),
            __member(CLONG_SIZE),
            __member(CLONG_SIZE),
            __member(CLONG_SIZE),
            __member(CLONG_SIZE),
            __member(CLONG_SIZE),
            __member(2),
            __member(2)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        AGP_VERSION_MAJOR = layout.offsetof(0);
        AGP_VERSION_MINOR = layout.offsetof(1);
        MODE = layout.offsetof(2);
        APERTURE_BASE = layout.offsetof(3);
        APERTURE_SIZE = layout.offsetof(4);
        MEMORY_ALLOWED = layout.offsetof(5);
        MEMORY_USED = layout.offsetof(6);
        ID_VENDOR = layout.offsetof(7);
        ID_DEVICE = layout.offsetof(8);
    }

    protected drm_agp_info_t(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drm_agp_info_t create(long address, @Nullable ByteBuffer container) {
        return new drm_agp_info_t(address, container);
    }

    /**
     * Creates a {@code drm_agp_info_t} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drm_agp_info_t(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code agp_version_major} field. */
    public int agp_version_major() { return nagp_version_major(address()); }
    /** @return the value of the {@code agp_version_minor} field. */
    public int agp_version_minor() { return nagp_version_minor(address()); }
    /** @return the value of the {@code mode} field. */
    @NativeType("unsigned long")
    public long mode() { return nmode(address()); }
    /** @return the value of the {@code aperture_base} field. */
    @NativeType("unsigned long")
    public long aperture_base() { return naperture_base(address()); }
    /** @return the value of the {@code aperture_size} field. */
    @NativeType("unsigned long")
    public long aperture_size() { return naperture_size(address()); }
    /** @return the value of the {@code memory_allowed} field. */
    @NativeType("unsigned long")
    public long memory_allowed() { return nmemory_allowed(address()); }
    /** @return the value of the {@code memory_used} field. */
    @NativeType("unsigned long")
    public long memory_used() { return nmemory_used(address()); }
    /** @return the value of the {@code id_vendor} field. */
    @NativeType("unsigned short")
    public short id_vendor() { return nid_vendor(address()); }
    /** @return the value of the {@code id_device} field. */
    @NativeType("unsigned short")
    public short id_device() { return nid_device(address()); }

    /** Sets the specified value to the {@code agp_version_major} field. */
    public drm_agp_info_t agp_version_major(int value) { nagp_version_major(address(), value); return this; }
    /** Sets the specified value to the {@code agp_version_minor} field. */
    public drm_agp_info_t agp_version_minor(int value) { nagp_version_minor(address(), value); return this; }
    /** Sets the specified value to the {@code mode} field. */
    public drm_agp_info_t mode(@NativeType("unsigned long") long value) { nmode(address(), value); return this; }
    /** Sets the specified value to the {@code aperture_base} field. */
    public drm_agp_info_t aperture_base(@NativeType("unsigned long") long value) { naperture_base(address(), value); return this; }
    /** Sets the specified value to the {@code aperture_size} field. */
    public drm_agp_info_t aperture_size(@NativeType("unsigned long") long value) { naperture_size(address(), value); return this; }
    /** Sets the specified value to the {@code memory_allowed} field. */
    public drm_agp_info_t memory_allowed(@NativeType("unsigned long") long value) { nmemory_allowed(address(), value); return this; }
    /** Sets the specified value to the {@code memory_used} field. */
    public drm_agp_info_t memory_used(@NativeType("unsigned long") long value) { nmemory_used(address(), value); return this; }
    /** Sets the specified value to the {@code id_vendor} field. */
    public drm_agp_info_t id_vendor(@NativeType("unsigned short") short value) { nid_vendor(address(), value); return this; }
    /** Sets the specified value to the {@code id_device} field. */
    public drm_agp_info_t id_device(@NativeType("unsigned short") short value) { nid_device(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drm_agp_info_t set(
        int agp_version_major,
        int agp_version_minor,
        long mode,
        long aperture_base,
        long aperture_size,
        long memory_allowed,
        long memory_used,
        short id_vendor,
        short id_device
    ) {
        agp_version_major(agp_version_major);
        agp_version_minor(agp_version_minor);
        mode(mode);
        aperture_base(aperture_base);
        aperture_size(aperture_size);
        memory_allowed(memory_allowed);
        memory_used(memory_used);
        id_vendor(id_vendor);
        id_device(id_device);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drm_agp_info_t set(drm_agp_info_t src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drm_agp_info_t} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drm_agp_info_t malloc() {
        return new drm_agp_info_t(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drm_agp_info_t} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drm_agp_info_t calloc() {
        return new drm_agp_info_t(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drm_agp_info_t} instance allocated with {@link BufferUtils}. */
    public static drm_agp_info_t create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drm_agp_info_t(memAddress(container), container);
    }

    /** Returns a new {@code drm_agp_info_t} instance for the specified memory address. */
    public static drm_agp_info_t create(long address) {
        return new drm_agp_info_t(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drm_agp_info_t createSafe(long address) {
        return address == NULL ? null : new drm_agp_info_t(address, null);
    }

    /**
     * Returns a new {@link drm_agp_info_t.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_agp_info_t.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drm_agp_info_t.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_agp_info_t.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_agp_info_t.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drm_agp_info_t.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drm_agp_info_t.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drm_agp_info_t.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drm_agp_info_t.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drm_agp_info_t} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_agp_info_t malloc(MemoryStack stack) {
        return new drm_agp_info_t(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drm_agp_info_t} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_agp_info_t calloc(MemoryStack stack) {
        return new drm_agp_info_t(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drm_agp_info_t.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_agp_info_t.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_agp_info_t.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_agp_info_t.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #agp_version_major}. */
    public static int nagp_version_major(long struct) { return memGetInt(struct + drm_agp_info_t.AGP_VERSION_MAJOR); }
    /** Unsafe version of {@link #agp_version_minor}. */
    public static int nagp_version_minor(long struct) { return memGetInt(struct + drm_agp_info_t.AGP_VERSION_MINOR); }
    /** Unsafe version of {@link #mode}. */
    public static long nmode(long struct) { return memGetCLong(struct + drm_agp_info_t.MODE); }
    /** Unsafe version of {@link #aperture_base}. */
    public static long naperture_base(long struct) { return memGetCLong(struct + drm_agp_info_t.APERTURE_BASE); }
    /** Unsafe version of {@link #aperture_size}. */
    public static long naperture_size(long struct) { return memGetCLong(struct + drm_agp_info_t.APERTURE_SIZE); }
    /** Unsafe version of {@link #memory_allowed}. */
    public static long nmemory_allowed(long struct) { return memGetCLong(struct + drm_agp_info_t.MEMORY_ALLOWED); }
    /** Unsafe version of {@link #memory_used}. */
    public static long nmemory_used(long struct) { return memGetCLong(struct + drm_agp_info_t.MEMORY_USED); }
    /** Unsafe version of {@link #id_vendor}. */
    public static short nid_vendor(long struct) { return memGetShort(struct + drm_agp_info_t.ID_VENDOR); }
    /** Unsafe version of {@link #id_device}. */
    public static short nid_device(long struct) { return memGetShort(struct + drm_agp_info_t.ID_DEVICE); }

    /** Unsafe version of {@link #agp_version_major(int) agp_version_major}. */
    public static void nagp_version_major(long struct, int value) { memPutInt(struct + drm_agp_info_t.AGP_VERSION_MAJOR, value); }
    /** Unsafe version of {@link #agp_version_minor(int) agp_version_minor}. */
    public static void nagp_version_minor(long struct, int value) { memPutInt(struct + drm_agp_info_t.AGP_VERSION_MINOR, value); }
    /** Unsafe version of {@link #mode(long) mode}. */
    public static void nmode(long struct, long value) { memPutCLong(struct + drm_agp_info_t.MODE, value); }
    /** Unsafe version of {@link #aperture_base(long) aperture_base}. */
    public static void naperture_base(long struct, long value) { memPutCLong(struct + drm_agp_info_t.APERTURE_BASE, value); }
    /** Unsafe version of {@link #aperture_size(long) aperture_size}. */
    public static void naperture_size(long struct, long value) { memPutCLong(struct + drm_agp_info_t.APERTURE_SIZE, value); }
    /** Unsafe version of {@link #memory_allowed(long) memory_allowed}. */
    public static void nmemory_allowed(long struct, long value) { memPutCLong(struct + drm_agp_info_t.MEMORY_ALLOWED, value); }
    /** Unsafe version of {@link #memory_used(long) memory_used}. */
    public static void nmemory_used(long struct, long value) { memPutCLong(struct + drm_agp_info_t.MEMORY_USED, value); }
    /** Unsafe version of {@link #id_vendor(short) id_vendor}. */
    public static void nid_vendor(long struct, short value) { memPutShort(struct + drm_agp_info_t.ID_VENDOR, value); }
    /** Unsafe version of {@link #id_device(short) id_device}. */
    public static void nid_device(long struct, short value) { memPutShort(struct + drm_agp_info_t.ID_DEVICE, value); }

    // -----------------------------------

    /** An array of {@link drm_agp_info_t} structs. */
    public static class Buffer extends StructBuffer<drm_agp_info_t, Buffer> implements NativeResource {

        private static final drm_agp_info_t ELEMENT_FACTORY = drm_agp_info_t.create(-1L);

        /**
         * Creates a new {@code drm_agp_info_t.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drm_agp_info_t#SIZEOF}, and its mark will be undefined.</p>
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
        protected drm_agp_info_t getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code agp_version_major} field. */
        public int agp_version_major() { return drm_agp_info_t.nagp_version_major(address()); }
        /** @return the value of the {@code agp_version_minor} field. */
        public int agp_version_minor() { return drm_agp_info_t.nagp_version_minor(address()); }
        /** @return the value of the {@code mode} field. */
        @NativeType("unsigned long")
        public long mode() { return drm_agp_info_t.nmode(address()); }
        /** @return the value of the {@code aperture_base} field. */
        @NativeType("unsigned long")
        public long aperture_base() { return drm_agp_info_t.naperture_base(address()); }
        /** @return the value of the {@code aperture_size} field. */
        @NativeType("unsigned long")
        public long aperture_size() { return drm_agp_info_t.naperture_size(address()); }
        /** @return the value of the {@code memory_allowed} field. */
        @NativeType("unsigned long")
        public long memory_allowed() { return drm_agp_info_t.nmemory_allowed(address()); }
        /** @return the value of the {@code memory_used} field. */
        @NativeType("unsigned long")
        public long memory_used() { return drm_agp_info_t.nmemory_used(address()); }
        /** @return the value of the {@code id_vendor} field. */
        @NativeType("unsigned short")
        public short id_vendor() { return drm_agp_info_t.nid_vendor(address()); }
        /** @return the value of the {@code id_device} field. */
        @NativeType("unsigned short")
        public short id_device() { return drm_agp_info_t.nid_device(address()); }

        /** Sets the specified value to the {@code agp_version_major} field. */
        public drm_agp_info_t.Buffer agp_version_major(int value) { drm_agp_info_t.nagp_version_major(address(), value); return this; }
        /** Sets the specified value to the {@code agp_version_minor} field. */
        public drm_agp_info_t.Buffer agp_version_minor(int value) { drm_agp_info_t.nagp_version_minor(address(), value); return this; }
        /** Sets the specified value to the {@code mode} field. */
        public drm_agp_info_t.Buffer mode(@NativeType("unsigned long") long value) { drm_agp_info_t.nmode(address(), value); return this; }
        /** Sets the specified value to the {@code aperture_base} field. */
        public drm_agp_info_t.Buffer aperture_base(@NativeType("unsigned long") long value) { drm_agp_info_t.naperture_base(address(), value); return this; }
        /** Sets the specified value to the {@code aperture_size} field. */
        public drm_agp_info_t.Buffer aperture_size(@NativeType("unsigned long") long value) { drm_agp_info_t.naperture_size(address(), value); return this; }
        /** Sets the specified value to the {@code memory_allowed} field. */
        public drm_agp_info_t.Buffer memory_allowed(@NativeType("unsigned long") long value) { drm_agp_info_t.nmemory_allowed(address(), value); return this; }
        /** Sets the specified value to the {@code memory_used} field. */
        public drm_agp_info_t.Buffer memory_used(@NativeType("unsigned long") long value) { drm_agp_info_t.nmemory_used(address(), value); return this; }
        /** Sets the specified value to the {@code id_vendor} field. */
        public drm_agp_info_t.Buffer id_vendor(@NativeType("unsigned short") short value) { drm_agp_info_t.nid_vendor(address(), value); return this; }
        /** Sets the specified value to the {@code id_device} field. */
        public drm_agp_info_t.Buffer id_device(@NativeType("unsigned short") short value) { drm_agp_info_t.nid_device(address(), value); return this; }

    }

}