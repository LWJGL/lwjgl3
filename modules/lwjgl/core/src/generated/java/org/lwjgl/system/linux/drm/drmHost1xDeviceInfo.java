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
 * struct drmHost1xDeviceInfo {
 *     char ** compatible;
 * }}</pre>
 */
public class drmHost1xDeviceInfo extends Struct<drmHost1xDeviceInfo> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        COMPATIBLE;

    static {
        Layout layout = __struct(
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        COMPATIBLE = layout.offsetof(0);
    }

    protected drmHost1xDeviceInfo(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drmHost1xDeviceInfo create(long address, @Nullable ByteBuffer container) {
        return new drmHost1xDeviceInfo(address, container);
    }

    /**
     * Creates a {@code drmHost1xDeviceInfo} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drmHost1xDeviceInfo(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return a {@link PointerBuffer} view of the data pointed to by the {@code compatible} field. */
    @NativeType("char **")
    public PointerBuffer compatible(int capacity) { return ncompatible(address(), capacity); }

    /** Sets the address of the specified {@link PointerBuffer} to the {@code compatible} field. */
    public drmHost1xDeviceInfo compatible(@NativeType("char **") PointerBuffer value) { ncompatible(address(), value); return this; }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drmHost1xDeviceInfo set(drmHost1xDeviceInfo src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drmHost1xDeviceInfo} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drmHost1xDeviceInfo malloc() {
        return new drmHost1xDeviceInfo(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drmHost1xDeviceInfo} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drmHost1xDeviceInfo calloc() {
        return new drmHost1xDeviceInfo(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drmHost1xDeviceInfo} instance allocated with {@link BufferUtils}. */
    public static drmHost1xDeviceInfo create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drmHost1xDeviceInfo(memAddress(container), container);
    }

    /** Returns a new {@code drmHost1xDeviceInfo} instance for the specified memory address. */
    public static drmHost1xDeviceInfo create(long address) {
        return new drmHost1xDeviceInfo(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drmHost1xDeviceInfo createSafe(long address) {
        return address == NULL ? null : new drmHost1xDeviceInfo(address, null);
    }

    /**
     * Returns a new {@link drmHost1xDeviceInfo.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmHost1xDeviceInfo.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drmHost1xDeviceInfo.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmHost1xDeviceInfo.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmHost1xDeviceInfo.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drmHost1xDeviceInfo.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drmHost1xDeviceInfo.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drmHost1xDeviceInfo.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drmHost1xDeviceInfo.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drmHost1xDeviceInfo} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drmHost1xDeviceInfo malloc(MemoryStack stack) {
        return new drmHost1xDeviceInfo(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drmHost1xDeviceInfo} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drmHost1xDeviceInfo calloc(MemoryStack stack) {
        return new drmHost1xDeviceInfo(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drmHost1xDeviceInfo.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmHost1xDeviceInfo.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmHost1xDeviceInfo.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmHost1xDeviceInfo.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #compatible(int) compatible}. */
    public static PointerBuffer ncompatible(long struct, int capacity) { return memPointerBuffer(memGetAddress(struct + drmHost1xDeviceInfo.COMPATIBLE), capacity); }

    /** Unsafe version of {@link #compatible(PointerBuffer) compatible}. */
    public static void ncompatible(long struct, PointerBuffer value) { memPutAddress(struct + drmHost1xDeviceInfo.COMPATIBLE, memAddress(value)); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + drmHost1xDeviceInfo.COMPATIBLE));
    }

    // -----------------------------------

    /** An array of {@link drmHost1xDeviceInfo} structs. */
    public static class Buffer extends StructBuffer<drmHost1xDeviceInfo, Buffer> implements NativeResource {

        private static final drmHost1xDeviceInfo ELEMENT_FACTORY = drmHost1xDeviceInfo.create(-1L);

        /**
         * Creates a new {@code drmHost1xDeviceInfo.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drmHost1xDeviceInfo#SIZEOF}, and its mark will be undefined.</p>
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
        protected drmHost1xDeviceInfo getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return a {@link PointerBuffer} view of the data pointed to by the {@code compatible} field. */
        @NativeType("char **")
        public PointerBuffer compatible(int capacity) { return drmHost1xDeviceInfo.ncompatible(address(), capacity); }

        /** Sets the address of the specified {@link PointerBuffer} to the {@code compatible} field. */
        public drmHost1xDeviceInfo.Buffer compatible(@NativeType("char **") PointerBuffer value) { drmHost1xDeviceInfo.ncompatible(address(), value); return this; }

    }

}