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
 * struct drmPlatformDeviceInfo {
 *     char ** compatible;
 * }}</pre>
 */
public class drmPlatformDeviceInfo extends Struct<drmPlatformDeviceInfo> implements NativeResource {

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

    protected drmPlatformDeviceInfo(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drmPlatformDeviceInfo create(long address, @Nullable ByteBuffer container) {
        return new drmPlatformDeviceInfo(address, container);
    }

    /**
     * Creates a {@code drmPlatformDeviceInfo} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drmPlatformDeviceInfo(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return a {@link PointerBuffer} view of the data pointed to by the {@code compatible} field. */
    @NativeType("char **")
    public PointerBuffer compatible(int capacity) { return ncompatible(address(), capacity); }

    /** Sets the address of the specified {@link PointerBuffer} to the {@code compatible} field. */
    public drmPlatformDeviceInfo compatible(@NativeType("char **") PointerBuffer value) { ncompatible(address(), value); return this; }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drmPlatformDeviceInfo set(drmPlatformDeviceInfo src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drmPlatformDeviceInfo} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drmPlatformDeviceInfo malloc() {
        return new drmPlatformDeviceInfo(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drmPlatformDeviceInfo} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drmPlatformDeviceInfo calloc() {
        return new drmPlatformDeviceInfo(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drmPlatformDeviceInfo} instance allocated with {@link BufferUtils}. */
    public static drmPlatformDeviceInfo create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drmPlatformDeviceInfo(memAddress(container), container);
    }

    /** Returns a new {@code drmPlatformDeviceInfo} instance for the specified memory address. */
    public static drmPlatformDeviceInfo create(long address) {
        return new drmPlatformDeviceInfo(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drmPlatformDeviceInfo createSafe(long address) {
        return address == NULL ? null : new drmPlatformDeviceInfo(address, null);
    }

    /**
     * Returns a new {@link drmPlatformDeviceInfo.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmPlatformDeviceInfo.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drmPlatformDeviceInfo.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmPlatformDeviceInfo.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmPlatformDeviceInfo.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drmPlatformDeviceInfo.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drmPlatformDeviceInfo.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drmPlatformDeviceInfo.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drmPlatformDeviceInfo.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drmPlatformDeviceInfo} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drmPlatformDeviceInfo malloc(MemoryStack stack) {
        return new drmPlatformDeviceInfo(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drmPlatformDeviceInfo} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drmPlatformDeviceInfo calloc(MemoryStack stack) {
        return new drmPlatformDeviceInfo(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drmPlatformDeviceInfo.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmPlatformDeviceInfo.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmPlatformDeviceInfo.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmPlatformDeviceInfo.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #compatible(int) compatible}. */
    public static PointerBuffer ncompatible(long struct, int capacity) { return memPointerBuffer(memGetAddress(struct + drmPlatformDeviceInfo.COMPATIBLE), capacity); }

    /** Unsafe version of {@link #compatible(PointerBuffer) compatible}. */
    public static void ncompatible(long struct, PointerBuffer value) { memPutAddress(struct + drmPlatformDeviceInfo.COMPATIBLE, memAddress(value)); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + drmPlatformDeviceInfo.COMPATIBLE));
    }

    // -----------------------------------

    /** An array of {@link drmPlatformDeviceInfo} structs. */
    public static class Buffer extends StructBuffer<drmPlatformDeviceInfo, Buffer> implements NativeResource {

        private static final drmPlatformDeviceInfo ELEMENT_FACTORY = drmPlatformDeviceInfo.create(-1L);

        /**
         * Creates a new {@code drmPlatformDeviceInfo.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drmPlatformDeviceInfo#SIZEOF}, and its mark will be undefined.</p>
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
        protected drmPlatformDeviceInfo getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return a {@link PointerBuffer} view of the data pointed to by the {@code compatible} field. */
        @NativeType("char **")
        public PointerBuffer compatible(int capacity) { return drmPlatformDeviceInfo.ncompatible(address(), capacity); }

        /** Sets the address of the specified {@link PointerBuffer} to the {@code compatible} field. */
        public drmPlatformDeviceInfo.Buffer compatible(@NativeType("char **") PointerBuffer value) { drmPlatformDeviceInfo.ncompatible(address(), value); return this; }

    }

}