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
 * struct drmFauxBusInfo {
 *     char name[512];
 * }}</pre>
 */
public class drmFauxBusInfo extends Struct<drmFauxBusInfo> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        NAME;

    static {
        Layout layout = __struct(
            __array(1, 512)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        NAME = layout.offsetof(0);
    }

    protected drmFauxBusInfo(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drmFauxBusInfo create(long address, @Nullable ByteBuffer container) {
        return new drmFauxBusInfo(address, container);
    }

    /**
     * Creates a {@code drmFauxBusInfo} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drmFauxBusInfo(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return a {@link ByteBuffer} view of the {@code name} field. */
    @NativeType("char[512]")
    public ByteBuffer name() { return nname(address()); }
    /** @return the value at the specified index of the {@code name} field. */
    @NativeType("char")
    public byte name(int index) { return nname(address(), index); }

    /** Copies the specified {@link ByteBuffer} to the {@code name} field. */
    public drmFauxBusInfo name(@NativeType("char[512]") ByteBuffer value) { nname(address(), value); return this; }
    /** Sets the specified value at the specified index of the {@code name} field. */
    public drmFauxBusInfo name(int index, @NativeType("char") byte value) { nname(address(), index, value); return this; }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drmFauxBusInfo set(drmFauxBusInfo src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drmFauxBusInfo} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drmFauxBusInfo malloc() {
        return new drmFauxBusInfo(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drmFauxBusInfo} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drmFauxBusInfo calloc() {
        return new drmFauxBusInfo(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drmFauxBusInfo} instance allocated with {@link BufferUtils}. */
    public static drmFauxBusInfo create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drmFauxBusInfo(memAddress(container), container);
    }

    /** Returns a new {@code drmFauxBusInfo} instance for the specified memory address. */
    public static drmFauxBusInfo create(long address) {
        return new drmFauxBusInfo(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drmFauxBusInfo createSafe(long address) {
        return address == NULL ? null : new drmFauxBusInfo(address, null);
    }

    /**
     * Returns a new {@link drmFauxBusInfo.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmFauxBusInfo.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drmFauxBusInfo.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmFauxBusInfo.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmFauxBusInfo.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drmFauxBusInfo.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drmFauxBusInfo.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drmFauxBusInfo.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drmFauxBusInfo.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drmFauxBusInfo} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drmFauxBusInfo malloc(MemoryStack stack) {
        return new drmFauxBusInfo(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drmFauxBusInfo} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drmFauxBusInfo calloc(MemoryStack stack) {
        return new drmFauxBusInfo(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drmFauxBusInfo.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmFauxBusInfo.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmFauxBusInfo.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmFauxBusInfo.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #name}. */
    public static ByteBuffer nname(long struct) { return memByteBuffer(struct + drmFauxBusInfo.NAME, 512); }
    /** Unsafe version of {@link #name(int) name}. */
    public static byte nname(long struct, int index) {
        return memGetByte(struct + drmFauxBusInfo.NAME + check(index, 512) * 1);
    }

    /** Unsafe version of {@link #name(ByteBuffer) name}. */
    public static void nname(long struct, ByteBuffer value) {
        if (CHECKS) { checkGT(value, 512); }
        memCopy(memAddress(value), struct + drmFauxBusInfo.NAME, value.remaining() * 1);
    }
    /** Unsafe version of {@link #name(int, byte) name}. */
    public static void nname(long struct, int index, byte value) {
        memPutByte(struct + drmFauxBusInfo.NAME + check(index, 512) * 1, value);
    }

    // -----------------------------------

    /** An array of {@link drmFauxBusInfo} structs. */
    public static class Buffer extends StructBuffer<drmFauxBusInfo, Buffer> implements NativeResource {

        private static final drmFauxBusInfo ELEMENT_FACTORY = drmFauxBusInfo.create(-1L);

        /**
         * Creates a new {@code drmFauxBusInfo.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drmFauxBusInfo#SIZEOF}, and its mark will be undefined.</p>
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
        protected drmFauxBusInfo getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return a {@link ByteBuffer} view of the {@code name} field. */
        @NativeType("char[512]")
        public ByteBuffer name() { return drmFauxBusInfo.nname(address()); }
        /** @return the value at the specified index of the {@code name} field. */
        @NativeType("char")
        public byte name(int index) { return drmFauxBusInfo.nname(address(), index); }

        /** Copies the specified {@link ByteBuffer} to the {@code name} field. */
        public drmFauxBusInfo.Buffer name(@NativeType("char[512]") ByteBuffer value) { drmFauxBusInfo.nname(address(), value); return this; }
        /** Sets the specified value at the specified index of the {@code name} field. */
        public drmFauxBusInfo.Buffer name(int index, @NativeType("char") byte value) { drmFauxBusInfo.nname(address(), index, value); return this; }

    }

}