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
 * struct drm_version_t {
 *     int version_major;
 *     int version_minor;
 *     int version_patchlevel;
 *     __kernel_size_t name_len;
 *     char * name;
 *     __kernel_size_t date_len;
 *     char * date;
 *     __kernel_size_t desc_len;
 *     char * desc;
 * }}</pre>
 */
public class drm_version_t extends Struct<drm_version_t> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        VERSION_MAJOR,
        VERSION_MINOR,
        VERSION_PATCHLEVEL,
        NAME_LEN,
        NAME,
        DATE_LEN,
        DATE,
        DESC_LEN,
        DESC;

    static {
        Layout layout = __struct(
            __member(4),
            __member(4),
            __member(4),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        VERSION_MAJOR = layout.offsetof(0);
        VERSION_MINOR = layout.offsetof(1);
        VERSION_PATCHLEVEL = layout.offsetof(2);
        NAME_LEN = layout.offsetof(3);
        NAME = layout.offsetof(4);
        DATE_LEN = layout.offsetof(5);
        DATE = layout.offsetof(6);
        DESC_LEN = layout.offsetof(7);
        DESC = layout.offsetof(8);
    }

    protected drm_version_t(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drm_version_t create(long address, @Nullable ByteBuffer container) {
        return new drm_version_t(address, container);
    }

    /**
     * Creates a {@code drm_version_t} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drm_version_t(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code version_major} field. */
    public int version_major() { return nversion_major(address()); }
    /** @return the value of the {@code version_minor} field. */
    public int version_minor() { return nversion_minor(address()); }
    /** @return the value of the {@code version_patchlevel} field. */
    public int version_patchlevel() { return nversion_patchlevel(address()); }
    /** @return the value of the {@code name_len} field. */
    @NativeType("__kernel_size_t")
    public long name_len() { return nname_len(address()); }
    /** @return a {@link ByteBuffer} view of the data pointed to by the {@code name} field. */
    @NativeType("char *")
    public ByteBuffer name(int capacity) { return nname(address(), capacity); }
    /** @return the value of the {@code date_len} field. */
    @NativeType("__kernel_size_t")
    public long date_len() { return ndate_len(address()); }
    /** @return a {@link ByteBuffer} view of the data pointed to by the {@code date} field. */
    @NativeType("char *")
    public ByteBuffer date(int capacity) { return ndate(address(), capacity); }
    /** @return the value of the {@code desc_len} field. */
    @NativeType("__kernel_size_t")
    public long desc_len() { return ndesc_len(address()); }
    /** @return a {@link ByteBuffer} view of the data pointed to by the {@code desc} field. */
    @NativeType("char *")
    public ByteBuffer desc(int capacity) { return ndesc(address(), capacity); }

    /** Sets the specified value to the {@code version_major} field. */
    public drm_version_t version_major(int value) { nversion_major(address(), value); return this; }
    /** Sets the specified value to the {@code version_minor} field. */
    public drm_version_t version_minor(int value) { nversion_minor(address(), value); return this; }
    /** Sets the specified value to the {@code version_patchlevel} field. */
    public drm_version_t version_patchlevel(int value) { nversion_patchlevel(address(), value); return this; }
    /** Sets the specified value to the {@code name_len} field. */
    public drm_version_t name_len(@NativeType("__kernel_size_t") long value) { nname_len(address(), value); return this; }
    /** Sets the address of the specified {@link ByteBuffer} to the {@code name} field. */
    public drm_version_t name(@NativeType("char *") ByteBuffer value) { nname(address(), value); return this; }
    /** Sets the specified value to the {@code date_len} field. */
    public drm_version_t date_len(@NativeType("__kernel_size_t") long value) { ndate_len(address(), value); return this; }
    /** Sets the address of the specified {@link ByteBuffer} to the {@code date} field. */
    public drm_version_t date(@NativeType("char *") ByteBuffer value) { ndate(address(), value); return this; }
    /** Sets the specified value to the {@code desc_len} field. */
    public drm_version_t desc_len(@NativeType("__kernel_size_t") long value) { ndesc_len(address(), value); return this; }
    /** Sets the address of the specified {@link ByteBuffer} to the {@code desc} field. */
    public drm_version_t desc(@NativeType("char *") ByteBuffer value) { ndesc(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drm_version_t set(
        int version_major,
        int version_minor,
        int version_patchlevel,
        long name_len,
        ByteBuffer name,
        long date_len,
        ByteBuffer date,
        long desc_len,
        ByteBuffer desc
    ) {
        version_major(version_major);
        version_minor(version_minor);
        version_patchlevel(version_patchlevel);
        name_len(name_len);
        name(name);
        date_len(date_len);
        date(date);
        desc_len(desc_len);
        desc(desc);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drm_version_t set(drm_version_t src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drm_version_t} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drm_version_t malloc() {
        return new drm_version_t(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drm_version_t} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drm_version_t calloc() {
        return new drm_version_t(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drm_version_t} instance allocated with {@link BufferUtils}. */
    public static drm_version_t create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drm_version_t(memAddress(container), container);
    }

    /** Returns a new {@code drm_version_t} instance for the specified memory address. */
    public static drm_version_t create(long address) {
        return new drm_version_t(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drm_version_t createSafe(long address) {
        return address == NULL ? null : new drm_version_t(address, null);
    }

    /**
     * Returns a new {@link drm_version_t.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_version_t.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drm_version_t.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_version_t.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_version_t.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drm_version_t.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drm_version_t.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drm_version_t.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drm_version_t.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drm_version_t} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_version_t malloc(MemoryStack stack) {
        return new drm_version_t(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drm_version_t} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_version_t calloc(MemoryStack stack) {
        return new drm_version_t(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drm_version_t.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_version_t.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_version_t.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_version_t.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #version_major}. */
    public static int nversion_major(long struct) { return memGetInt(struct + drm_version_t.VERSION_MAJOR); }
    /** Unsafe version of {@link #version_minor}. */
    public static int nversion_minor(long struct) { return memGetInt(struct + drm_version_t.VERSION_MINOR); }
    /** Unsafe version of {@link #version_patchlevel}. */
    public static int nversion_patchlevel(long struct) { return memGetInt(struct + drm_version_t.VERSION_PATCHLEVEL); }
    /** Unsafe version of {@link #name_len}. */
    public static long nname_len(long struct) { return memGetAddress(struct + drm_version_t.NAME_LEN); }
    /** Unsafe version of {@link #name(int) name}. */
    public static ByteBuffer nname(long struct, int capacity) { return memByteBuffer(memGetAddress(struct + drm_version_t.NAME), capacity); }
    /** Unsafe version of {@link #date_len}. */
    public static long ndate_len(long struct) { return memGetAddress(struct + drm_version_t.DATE_LEN); }
    /** Unsafe version of {@link #date(int) date}. */
    public static ByteBuffer ndate(long struct, int capacity) { return memByteBuffer(memGetAddress(struct + drm_version_t.DATE), capacity); }
    /** Unsafe version of {@link #desc_len}. */
    public static long ndesc_len(long struct) { return memGetAddress(struct + drm_version_t.DESC_LEN); }
    /** Unsafe version of {@link #desc(int) desc}. */
    public static ByteBuffer ndesc(long struct, int capacity) { return memByteBuffer(memGetAddress(struct + drm_version_t.DESC), capacity); }

    /** Unsafe version of {@link #version_major(int) version_major}. */
    public static void nversion_major(long struct, int value) { memPutInt(struct + drm_version_t.VERSION_MAJOR, value); }
    /** Unsafe version of {@link #version_minor(int) version_minor}. */
    public static void nversion_minor(long struct, int value) { memPutInt(struct + drm_version_t.VERSION_MINOR, value); }
    /** Unsafe version of {@link #version_patchlevel(int) version_patchlevel}. */
    public static void nversion_patchlevel(long struct, int value) { memPutInt(struct + drm_version_t.VERSION_PATCHLEVEL, value); }
    /** Unsafe version of {@link #name_len(long) name_len}. */
    public static void nname_len(long struct, long value) { memPutAddress(struct + drm_version_t.NAME_LEN, value); }
    /** Unsafe version of {@link #name(ByteBuffer) name}. */
    public static void nname(long struct, ByteBuffer value) { memPutAddress(struct + drm_version_t.NAME, memAddress(value)); }
    /** Unsafe version of {@link #date_len(long) date_len}. */
    public static void ndate_len(long struct, long value) { memPutAddress(struct + drm_version_t.DATE_LEN, value); }
    /** Unsafe version of {@link #date(ByteBuffer) date}. */
    public static void ndate(long struct, ByteBuffer value) { memPutAddress(struct + drm_version_t.DATE, memAddress(value)); }
    /** Unsafe version of {@link #desc_len(long) desc_len}. */
    public static void ndesc_len(long struct, long value) { memPutAddress(struct + drm_version_t.DESC_LEN, value); }
    /** Unsafe version of {@link #desc(ByteBuffer) desc}. */
    public static void ndesc(long struct, ByteBuffer value) { memPutAddress(struct + drm_version_t.DESC, memAddress(value)); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + drm_version_t.NAME));
        check(memGetAddress(struct + drm_version_t.DATE));
        check(memGetAddress(struct + drm_version_t.DESC));
    }

    // -----------------------------------

    /** An array of {@link drm_version_t} structs. */
    public static class Buffer extends StructBuffer<drm_version_t, Buffer> implements NativeResource {

        private static final drm_version_t ELEMENT_FACTORY = drm_version_t.create(-1L);

        /**
         * Creates a new {@code drm_version_t.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drm_version_t#SIZEOF}, and its mark will be undefined.</p>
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
        protected drm_version_t getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code version_major} field. */
        public int version_major() { return drm_version_t.nversion_major(address()); }
        /** @return the value of the {@code version_minor} field. */
        public int version_minor() { return drm_version_t.nversion_minor(address()); }
        /** @return the value of the {@code version_patchlevel} field. */
        public int version_patchlevel() { return drm_version_t.nversion_patchlevel(address()); }
        /** @return the value of the {@code name_len} field. */
        @NativeType("__kernel_size_t")
        public long name_len() { return drm_version_t.nname_len(address()); }
        /** @return a {@link ByteBuffer} view of the data pointed to by the {@code name} field. */
        @NativeType("char *")
        public ByteBuffer name(int capacity) { return drm_version_t.nname(address(), capacity); }
        /** @return the value of the {@code date_len} field. */
        @NativeType("__kernel_size_t")
        public long date_len() { return drm_version_t.ndate_len(address()); }
        /** @return a {@link ByteBuffer} view of the data pointed to by the {@code date} field. */
        @NativeType("char *")
        public ByteBuffer date(int capacity) { return drm_version_t.ndate(address(), capacity); }
        /** @return the value of the {@code desc_len} field. */
        @NativeType("__kernel_size_t")
        public long desc_len() { return drm_version_t.ndesc_len(address()); }
        /** @return a {@link ByteBuffer} view of the data pointed to by the {@code desc} field. */
        @NativeType("char *")
        public ByteBuffer desc(int capacity) { return drm_version_t.ndesc(address(), capacity); }

        /** Sets the specified value to the {@code version_major} field. */
        public drm_version_t.Buffer version_major(int value) { drm_version_t.nversion_major(address(), value); return this; }
        /** Sets the specified value to the {@code version_minor} field. */
        public drm_version_t.Buffer version_minor(int value) { drm_version_t.nversion_minor(address(), value); return this; }
        /** Sets the specified value to the {@code version_patchlevel} field. */
        public drm_version_t.Buffer version_patchlevel(int value) { drm_version_t.nversion_patchlevel(address(), value); return this; }
        /** Sets the specified value to the {@code name_len} field. */
        public drm_version_t.Buffer name_len(@NativeType("__kernel_size_t") long value) { drm_version_t.nname_len(address(), value); return this; }
        /** Sets the address of the specified {@link ByteBuffer} to the {@code name} field. */
        public drm_version_t.Buffer name(@NativeType("char *") ByteBuffer value) { drm_version_t.nname(address(), value); return this; }
        /** Sets the specified value to the {@code date_len} field. */
        public drm_version_t.Buffer date_len(@NativeType("__kernel_size_t") long value) { drm_version_t.ndate_len(address(), value); return this; }
        /** Sets the address of the specified {@link ByteBuffer} to the {@code date} field. */
        public drm_version_t.Buffer date(@NativeType("char *") ByteBuffer value) { drm_version_t.ndate(address(), value); return this; }
        /** Sets the specified value to the {@code desc_len} field. */
        public drm_version_t.Buffer desc_len(@NativeType("__kernel_size_t") long value) { drm_version_t.ndesc_len(address(), value); return this; }
        /** Sets the address of the specified {@link ByteBuffer} to the {@code desc} field. */
        public drm_version_t.Buffer desc(@NativeType("char *") ByteBuffer value) { drm_version_t.ndesc(address(), value); return this; }

    }

}