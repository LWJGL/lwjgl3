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
 * struct drmRegion {
 *     drm_handle_t handle;
 *     unsigned int offset;
 *     drmSize size;
 *     drmAddress map;
 * }}</pre>
 */
public class drmRegion extends Struct<drmRegion> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        HANDLE,
        OFFSET,
        SIZE,
        MAP;

    static {
        Layout layout = __struct(
            __member(4),
            __member(4),
            __member(4),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        HANDLE = layout.offsetof(0);
        OFFSET = layout.offsetof(1);
        SIZE = layout.offsetof(2);
        MAP = layout.offsetof(3);
    }

    protected drmRegion(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drmRegion create(long address, @Nullable ByteBuffer container) {
        return new drmRegion(address, container);
    }

    /**
     * Creates a {@code drmRegion} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drmRegion(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code handle} field. */
    @NativeType("drm_handle_t")
    public int handle() { return nhandle(address()); }
    /** @return the value of the {@code offset} field. */
    @NativeType("unsigned int")
    public int offset() { return noffset(address()); }
    /** @return the value of the {@code size} field. */
    @NativeType("drmSize")
    public int size() { return nsize(address()); }
    /** @return the value of the {@code map} field. */
    @NativeType("drmAddress")
    public long map() { return nmap(address()); }

    /** Sets the specified value to the {@code handle} field. */
    public drmRegion handle(@NativeType("drm_handle_t") int value) { nhandle(address(), value); return this; }
    /** Sets the specified value to the {@code offset} field. */
    public drmRegion offset(@NativeType("unsigned int") int value) { noffset(address(), value); return this; }
    /** Sets the specified value to the {@code size} field. */
    public drmRegion size(@NativeType("drmSize") int value) { nsize(address(), value); return this; }
    /** Sets the specified value to the {@code map} field. */
    public drmRegion map(@NativeType("drmAddress") long value) { nmap(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drmRegion set(
        int handle,
        int offset,
        int size,
        long map
    ) {
        handle(handle);
        offset(offset);
        size(size);
        map(map);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drmRegion set(drmRegion src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drmRegion} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drmRegion malloc() {
        return new drmRegion(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drmRegion} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drmRegion calloc() {
        return new drmRegion(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drmRegion} instance allocated with {@link BufferUtils}. */
    public static drmRegion create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drmRegion(memAddress(container), container);
    }

    /** Returns a new {@code drmRegion} instance for the specified memory address. */
    public static drmRegion create(long address) {
        return new drmRegion(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drmRegion createSafe(long address) {
        return address == NULL ? null : new drmRegion(address, null);
    }

    /**
     * Returns a new {@link drmRegion.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmRegion.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drmRegion.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmRegion.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmRegion.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drmRegion.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drmRegion.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drmRegion.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drmRegion.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drmRegion} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drmRegion malloc(MemoryStack stack) {
        return new drmRegion(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drmRegion} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drmRegion calloc(MemoryStack stack) {
        return new drmRegion(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drmRegion.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmRegion.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmRegion.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmRegion.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #handle}. */
    public static int nhandle(long struct) { return memGetInt(struct + drmRegion.HANDLE); }
    /** Unsafe version of {@link #offset}. */
    public static int noffset(long struct) { return memGetInt(struct + drmRegion.OFFSET); }
    /** Unsafe version of {@link #size}. */
    public static int nsize(long struct) { return memGetInt(struct + drmRegion.SIZE); }
    /** Unsafe version of {@link #map}. */
    public static long nmap(long struct) { return memGetAddress(struct + drmRegion.MAP); }

    /** Unsafe version of {@link #handle(int) handle}. */
    public static void nhandle(long struct, int value) { memPutInt(struct + drmRegion.HANDLE, value); }
    /** Unsafe version of {@link #offset(int) offset}. */
    public static void noffset(long struct, int value) { memPutInt(struct + drmRegion.OFFSET, value); }
    /** Unsafe version of {@link #size(int) size}. */
    public static void nsize(long struct, int value) { memPutInt(struct + drmRegion.SIZE, value); }
    /** Unsafe version of {@link #map(long) map}. */
    public static void nmap(long struct, long value) { memPutAddress(struct + drmRegion.MAP, check(value)); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + drmRegion.MAP));
    }

    // -----------------------------------

    /** An array of {@link drmRegion} structs. */
    public static class Buffer extends StructBuffer<drmRegion, Buffer> implements NativeResource {

        private static final drmRegion ELEMENT_FACTORY = drmRegion.create(-1L);

        /**
         * Creates a new {@code drmRegion.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drmRegion#SIZEOF}, and its mark will be undefined.</p>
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
        protected drmRegion getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code handle} field. */
        @NativeType("drm_handle_t")
        public int handle() { return drmRegion.nhandle(address()); }
        /** @return the value of the {@code offset} field. */
        @NativeType("unsigned int")
        public int offset() { return drmRegion.noffset(address()); }
        /** @return the value of the {@code size} field. */
        @NativeType("drmSize")
        public int size() { return drmRegion.nsize(address()); }
        /** @return the value of the {@code map} field. */
        @NativeType("drmAddress")
        public long map() { return drmRegion.nmap(address()); }

        /** Sets the specified value to the {@code handle} field. */
        public drmRegion.Buffer handle(@NativeType("drm_handle_t") int value) { drmRegion.nhandle(address(), value); return this; }
        /** Sets the specified value to the {@code offset} field. */
        public drmRegion.Buffer offset(@NativeType("unsigned int") int value) { drmRegion.noffset(address(), value); return this; }
        /** Sets the specified value to the {@code size} field. */
        public drmRegion.Buffer size(@NativeType("drmSize") int value) { drmRegion.nsize(address(), value); return this; }
        /** Sets the specified value to the {@code map} field. */
        public drmRegion.Buffer map(@NativeType("drmAddress") long value) { drmRegion.nmap(address(), value); return this; }

    }

}