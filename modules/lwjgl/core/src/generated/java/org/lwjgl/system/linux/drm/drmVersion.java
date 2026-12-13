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
 * struct drmVersion {
 *     int version_major;
 *     int version_minor;
 *     int version_patchlevel;
 *     int name_len;
 *     char * name;
 *     int date_len;
 *     char * date;
 *     int desc_len;
 *     char * desc;
 * }}</pre>
 */
public class drmVersion extends Struct<drmVersion> implements NativeResource {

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
            __member(4),
            __member(POINTER_SIZE),
            __member(4),
            __member(POINTER_SIZE),
            __member(4),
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

    protected drmVersion(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drmVersion create(long address, @Nullable ByteBuffer container) {
        return new drmVersion(address, container);
    }

    /**
     * Creates a {@code drmVersion} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drmVersion(ByteBuffer container) {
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
    public int name_len() { return nname_len(address()); }
    /** @return a {@link ByteBuffer} view of the data pointed to by the {@code name} field. */
    @NativeType("char *")
    public ByteBuffer name(int capacity) { return nname(address(), capacity); }
    /** @return the value of the {@code date_len} field. */
    public int date_len() { return ndate_len(address()); }
    /** @return a {@link ByteBuffer} view of the data pointed to by the {@code date} field. */
    @NativeType("char *")
    public ByteBuffer date(int capacity) { return ndate(address(), capacity); }
    /** @return the value of the {@code desc_len} field. */
    public int desc_len() { return ndesc_len(address()); }
    /** @return a {@link ByteBuffer} view of the data pointed to by the {@code desc} field. */
    @NativeType("char *")
    public ByteBuffer desc(int capacity) { return ndesc(address(), capacity); }

    /** Sets the specified value to the {@code version_major} field. */
    public drmVersion version_major(int value) { nversion_major(address(), value); return this; }
    /** Sets the specified value to the {@code version_minor} field. */
    public drmVersion version_minor(int value) { nversion_minor(address(), value); return this; }
    /** Sets the specified value to the {@code version_patchlevel} field. */
    public drmVersion version_patchlevel(int value) { nversion_patchlevel(address(), value); return this; }
    /** Sets the specified value to the {@code name_len} field. */
    public drmVersion name_len(int value) { nname_len(address(), value); return this; }
    /** Sets the address of the specified {@link ByteBuffer} to the {@code name} field. */
    public drmVersion name(@NativeType("char *") ByteBuffer value) { nname(address(), value); return this; }
    /** Sets the specified value to the {@code date_len} field. */
    public drmVersion date_len(int value) { ndate_len(address(), value); return this; }
    /** Sets the address of the specified {@link ByteBuffer} to the {@code date} field. */
    public drmVersion date(@NativeType("char *") ByteBuffer value) { ndate(address(), value); return this; }
    /** Sets the specified value to the {@code desc_len} field. */
    public drmVersion desc_len(int value) { ndesc_len(address(), value); return this; }
    /** Sets the address of the specified {@link ByteBuffer} to the {@code desc} field. */
    public drmVersion desc(@NativeType("char *") ByteBuffer value) { ndesc(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drmVersion set(
        int version_major,
        int version_minor,
        int version_patchlevel,
        int name_len,
        ByteBuffer name,
        int date_len,
        ByteBuffer date,
        int desc_len,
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
    public drmVersion set(drmVersion src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drmVersion} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drmVersion malloc() {
        return new drmVersion(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drmVersion} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drmVersion calloc() {
        return new drmVersion(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drmVersion} instance allocated with {@link BufferUtils}. */
    public static drmVersion create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drmVersion(memAddress(container), container);
    }

    /** Returns a new {@code drmVersion} instance for the specified memory address. */
    public static drmVersion create(long address) {
        return new drmVersion(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drmVersion createSafe(long address) {
        return address == NULL ? null : new drmVersion(address, null);
    }

    /**
     * Returns a new {@link drmVersion.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmVersion.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drmVersion.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmVersion.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmVersion.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drmVersion.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drmVersion.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drmVersion.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drmVersion.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drmVersion} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drmVersion malloc(MemoryStack stack) {
        return new drmVersion(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drmVersion} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drmVersion calloc(MemoryStack stack) {
        return new drmVersion(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drmVersion.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmVersion.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmVersion.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmVersion.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #version_major}. */
    public static int nversion_major(long struct) { return memGetInt(struct + drmVersion.VERSION_MAJOR); }
    /** Unsafe version of {@link #version_minor}. */
    public static int nversion_minor(long struct) { return memGetInt(struct + drmVersion.VERSION_MINOR); }
    /** Unsafe version of {@link #version_patchlevel}. */
    public static int nversion_patchlevel(long struct) { return memGetInt(struct + drmVersion.VERSION_PATCHLEVEL); }
    /** Unsafe version of {@link #name_len}. */
    public static int nname_len(long struct) { return memGetInt(struct + drmVersion.NAME_LEN); }
    /** Unsafe version of {@link #name(int) name}. */
    public static ByteBuffer nname(long struct, int capacity) { return memByteBuffer(memGetAddress(struct + drmVersion.NAME), capacity); }
    /** Unsafe version of {@link #date_len}. */
    public static int ndate_len(long struct) { return memGetInt(struct + drmVersion.DATE_LEN); }
    /** Unsafe version of {@link #date(int) date}. */
    public static ByteBuffer ndate(long struct, int capacity) { return memByteBuffer(memGetAddress(struct + drmVersion.DATE), capacity); }
    /** Unsafe version of {@link #desc_len}. */
    public static int ndesc_len(long struct) { return memGetInt(struct + drmVersion.DESC_LEN); }
    /** Unsafe version of {@link #desc(int) desc}. */
    public static ByteBuffer ndesc(long struct, int capacity) { return memByteBuffer(memGetAddress(struct + drmVersion.DESC), capacity); }

    /** Unsafe version of {@link #version_major(int) version_major}. */
    public static void nversion_major(long struct, int value) { memPutInt(struct + drmVersion.VERSION_MAJOR, value); }
    /** Unsafe version of {@link #version_minor(int) version_minor}. */
    public static void nversion_minor(long struct, int value) { memPutInt(struct + drmVersion.VERSION_MINOR, value); }
    /** Unsafe version of {@link #version_patchlevel(int) version_patchlevel}. */
    public static void nversion_patchlevel(long struct, int value) { memPutInt(struct + drmVersion.VERSION_PATCHLEVEL, value); }
    /** Unsafe version of {@link #name_len(int) name_len}. */
    public static void nname_len(long struct, int value) { memPutInt(struct + drmVersion.NAME_LEN, value); }
    /** Unsafe version of {@link #name(ByteBuffer) name}. */
    public static void nname(long struct, ByteBuffer value) { memPutAddress(struct + drmVersion.NAME, memAddress(value)); }
    /** Unsafe version of {@link #date_len(int) date_len}. */
    public static void ndate_len(long struct, int value) { memPutInt(struct + drmVersion.DATE_LEN, value); }
    /** Unsafe version of {@link #date(ByteBuffer) date}. */
    public static void ndate(long struct, ByteBuffer value) { memPutAddress(struct + drmVersion.DATE, memAddress(value)); }
    /** Unsafe version of {@link #desc_len(int) desc_len}. */
    public static void ndesc_len(long struct, int value) { memPutInt(struct + drmVersion.DESC_LEN, value); }
    /** Unsafe version of {@link #desc(ByteBuffer) desc}. */
    public static void ndesc(long struct, ByteBuffer value) { memPutAddress(struct + drmVersion.DESC, memAddress(value)); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + drmVersion.NAME));
        check(memGetAddress(struct + drmVersion.DATE));
        check(memGetAddress(struct + drmVersion.DESC));
    }

    // -----------------------------------

    /** An array of {@link drmVersion} structs. */
    public static class Buffer extends StructBuffer<drmVersion, Buffer> implements NativeResource {

        private static final drmVersion ELEMENT_FACTORY = drmVersion.create(-1L);

        /**
         * Creates a new {@code drmVersion.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drmVersion#SIZEOF}, and its mark will be undefined.</p>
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
        protected drmVersion getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code version_major} field. */
        public int version_major() { return drmVersion.nversion_major(address()); }
        /** @return the value of the {@code version_minor} field. */
        public int version_minor() { return drmVersion.nversion_minor(address()); }
        /** @return the value of the {@code version_patchlevel} field. */
        public int version_patchlevel() { return drmVersion.nversion_patchlevel(address()); }
        /** @return the value of the {@code name_len} field. */
        public int name_len() { return drmVersion.nname_len(address()); }
        /** @return a {@link ByteBuffer} view of the data pointed to by the {@code name} field. */
        @NativeType("char *")
        public ByteBuffer name(int capacity) { return drmVersion.nname(address(), capacity); }
        /** @return the value of the {@code date_len} field. */
        public int date_len() { return drmVersion.ndate_len(address()); }
        /** @return a {@link ByteBuffer} view of the data pointed to by the {@code date} field. */
        @NativeType("char *")
        public ByteBuffer date(int capacity) { return drmVersion.ndate(address(), capacity); }
        /** @return the value of the {@code desc_len} field. */
        public int desc_len() { return drmVersion.ndesc_len(address()); }
        /** @return a {@link ByteBuffer} view of the data pointed to by the {@code desc} field. */
        @NativeType("char *")
        public ByteBuffer desc(int capacity) { return drmVersion.ndesc(address(), capacity); }

        /** Sets the specified value to the {@code version_major} field. */
        public drmVersion.Buffer version_major(int value) { drmVersion.nversion_major(address(), value); return this; }
        /** Sets the specified value to the {@code version_minor} field. */
        public drmVersion.Buffer version_minor(int value) { drmVersion.nversion_minor(address(), value); return this; }
        /** Sets the specified value to the {@code version_patchlevel} field. */
        public drmVersion.Buffer version_patchlevel(int value) { drmVersion.nversion_patchlevel(address(), value); return this; }
        /** Sets the specified value to the {@code name_len} field. */
        public drmVersion.Buffer name_len(int value) { drmVersion.nname_len(address(), value); return this; }
        /** Sets the address of the specified {@link ByteBuffer} to the {@code name} field. */
        public drmVersion.Buffer name(@NativeType("char *") ByteBuffer value) { drmVersion.nname(address(), value); return this; }
        /** Sets the specified value to the {@code date_len} field. */
        public drmVersion.Buffer date_len(int value) { drmVersion.ndate_len(address(), value); return this; }
        /** Sets the address of the specified {@link ByteBuffer} to the {@code date} field. */
        public drmVersion.Buffer date(@NativeType("char *") ByteBuffer value) { drmVersion.ndate(address(), value); return this; }
        /** Sets the specified value to the {@code desc_len} field. */
        public drmVersion.Buffer desc_len(int value) { drmVersion.ndesc_len(address(), value); return this; }
        /** Sets the address of the specified {@link ByteBuffer} to the {@code desc} field. */
        public drmVersion.Buffer desc(@NativeType("char *") ByteBuffer value) { drmVersion.ndesc(address(), value); return this; }

    }

}