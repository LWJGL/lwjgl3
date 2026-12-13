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
 * struct drm_tex_region_t {
 *     unsigned char next;
 *     unsigned char prev;
 *     unsigned char in_use;
 *     unsigned char padding;
 *     unsigned int age;
 * }}</pre>
 */
public class drm_tex_region_t extends Struct<drm_tex_region_t> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        NEXT,
        PREV,
        IN_USE,
        PADDING,
        AGE;

    static {
        Layout layout = __struct(
            __member(1),
            __member(1),
            __member(1),
            __member(1),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        NEXT = layout.offsetof(0);
        PREV = layout.offsetof(1);
        IN_USE = layout.offsetof(2);
        PADDING = layout.offsetof(3);
        AGE = layout.offsetof(4);
    }

    protected drm_tex_region_t(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drm_tex_region_t create(long address, @Nullable ByteBuffer container) {
        return new drm_tex_region_t(address, container);
    }

    /**
     * Creates a {@code drm_tex_region_t} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drm_tex_region_t(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code next} field. */
    @NativeType("unsigned char")
    public byte next() { return nnext(address()); }
    /** @return the value of the {@code prev} field. */
    @NativeType("unsigned char")
    public byte prev() { return nprev(address()); }
    /** @return the value of the {@code in_use} field. */
    @NativeType("unsigned char")
    public byte in_use() { return nin_use(address()); }
    /** @return the value of the {@code padding} field. */
    @NativeType("unsigned char")
    public byte padding() { return npadding(address()); }
    /** @return the value of the {@code age} field. */
    @NativeType("unsigned int")
    public int age() { return nage(address()); }

    /** Sets the specified value to the {@code next} field. */
    public drm_tex_region_t next(@NativeType("unsigned char") byte value) { nnext(address(), value); return this; }
    /** Sets the specified value to the {@code prev} field. */
    public drm_tex_region_t prev(@NativeType("unsigned char") byte value) { nprev(address(), value); return this; }
    /** Sets the specified value to the {@code in_use} field. */
    public drm_tex_region_t in_use(@NativeType("unsigned char") byte value) { nin_use(address(), value); return this; }
    /** Sets the specified value to the {@code padding} field. */
    public drm_tex_region_t padding(@NativeType("unsigned char") byte value) { npadding(address(), value); return this; }
    /** Sets the specified value to the {@code age} field. */
    public drm_tex_region_t age(@NativeType("unsigned int") int value) { nage(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drm_tex_region_t set(
        byte next,
        byte prev,
        byte in_use,
        byte padding,
        int age
    ) {
        next(next);
        prev(prev);
        in_use(in_use);
        padding(padding);
        age(age);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drm_tex_region_t set(drm_tex_region_t src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drm_tex_region_t} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drm_tex_region_t malloc() {
        return new drm_tex_region_t(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drm_tex_region_t} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drm_tex_region_t calloc() {
        return new drm_tex_region_t(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drm_tex_region_t} instance allocated with {@link BufferUtils}. */
    public static drm_tex_region_t create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drm_tex_region_t(memAddress(container), container);
    }

    /** Returns a new {@code drm_tex_region_t} instance for the specified memory address. */
    public static drm_tex_region_t create(long address) {
        return new drm_tex_region_t(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drm_tex_region_t createSafe(long address) {
        return address == NULL ? null : new drm_tex_region_t(address, null);
    }

    /**
     * Returns a new {@link drm_tex_region_t.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_tex_region_t.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drm_tex_region_t.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_tex_region_t.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_tex_region_t.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drm_tex_region_t.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drm_tex_region_t.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drm_tex_region_t.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drm_tex_region_t.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drm_tex_region_t} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_tex_region_t malloc(MemoryStack stack) {
        return new drm_tex_region_t(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drm_tex_region_t} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_tex_region_t calloc(MemoryStack stack) {
        return new drm_tex_region_t(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drm_tex_region_t.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_tex_region_t.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_tex_region_t.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_tex_region_t.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #next}. */
    public static byte nnext(long struct) { return memGetByte(struct + drm_tex_region_t.NEXT); }
    /** Unsafe version of {@link #prev}. */
    public static byte nprev(long struct) { return memGetByte(struct + drm_tex_region_t.PREV); }
    /** Unsafe version of {@link #in_use}. */
    public static byte nin_use(long struct) { return memGetByte(struct + drm_tex_region_t.IN_USE); }
    /** Unsafe version of {@link #padding}. */
    public static byte npadding(long struct) { return memGetByte(struct + drm_tex_region_t.PADDING); }
    /** Unsafe version of {@link #age}. */
    public static int nage(long struct) { return memGetInt(struct + drm_tex_region_t.AGE); }

    /** Unsafe version of {@link #next(byte) next}. */
    public static void nnext(long struct, byte value) { memPutByte(struct + drm_tex_region_t.NEXT, value); }
    /** Unsafe version of {@link #prev(byte) prev}. */
    public static void nprev(long struct, byte value) { memPutByte(struct + drm_tex_region_t.PREV, value); }
    /** Unsafe version of {@link #in_use(byte) in_use}. */
    public static void nin_use(long struct, byte value) { memPutByte(struct + drm_tex_region_t.IN_USE, value); }
    /** Unsafe version of {@link #padding(byte) padding}. */
    public static void npadding(long struct, byte value) { memPutByte(struct + drm_tex_region_t.PADDING, value); }
    /** Unsafe version of {@link #age(int) age}. */
    public static void nage(long struct, int value) { memPutInt(struct + drm_tex_region_t.AGE, value); }

    // -----------------------------------

    /** An array of {@link drm_tex_region_t} structs. */
    public static class Buffer extends StructBuffer<drm_tex_region_t, Buffer> implements NativeResource {

        private static final drm_tex_region_t ELEMENT_FACTORY = drm_tex_region_t.create(-1L);

        /**
         * Creates a new {@code drm_tex_region_t.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drm_tex_region_t#SIZEOF}, and its mark will be undefined.</p>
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
        protected drm_tex_region_t getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code next} field. */
        @NativeType("unsigned char")
        public byte next() { return drm_tex_region_t.nnext(address()); }
        /** @return the value of the {@code prev} field. */
        @NativeType("unsigned char")
        public byte prev() { return drm_tex_region_t.nprev(address()); }
        /** @return the value of the {@code in_use} field. */
        @NativeType("unsigned char")
        public byte in_use() { return drm_tex_region_t.nin_use(address()); }
        /** @return the value of the {@code padding} field. */
        @NativeType("unsigned char")
        public byte padding() { return drm_tex_region_t.npadding(address()); }
        /** @return the value of the {@code age} field. */
        @NativeType("unsigned int")
        public int age() { return drm_tex_region_t.nage(address()); }

        /** Sets the specified value to the {@code next} field. */
        public drm_tex_region_t.Buffer next(@NativeType("unsigned char") byte value) { drm_tex_region_t.nnext(address(), value); return this; }
        /** Sets the specified value to the {@code prev} field. */
        public drm_tex_region_t.Buffer prev(@NativeType("unsigned char") byte value) { drm_tex_region_t.nprev(address(), value); return this; }
        /** Sets the specified value to the {@code in_use} field. */
        public drm_tex_region_t.Buffer in_use(@NativeType("unsigned char") byte value) { drm_tex_region_t.nin_use(address(), value); return this; }
        /** Sets the specified value to the {@code padding} field. */
        public drm_tex_region_t.Buffer padding(@NativeType("unsigned char") byte value) { drm_tex_region_t.npadding(address(), value); return this; }
        /** Sets the specified value to the {@code age} field. */
        public drm_tex_region_t.Buffer age(@NativeType("unsigned int") int value) { drm_tex_region_t.nage(address(), value); return this; }

    }

}