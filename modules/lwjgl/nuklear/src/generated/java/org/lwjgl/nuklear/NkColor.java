/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.nuklear;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.Struct;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/**
 * <pre>{@code
 * struct nk_color {
 *     nk_byte r;
 *     nk_byte g;
 *     nk_byte b;
 *     nk_byte a;
 * }}</pre>
 */
@NativeType("struct nk_color")
public class NkColor extends Struct<NkColor> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        R,
        G,
        B,
        A;

    static {
        var layout = __struct(
            __member(1),
            __member(1),
            __member(1),
            __member(1)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        R = layout.offsetof(0);
        G = layout.offsetof(1);
        B = layout.offsetof(2);
        A = layout.offsetof(3);
    }

    /** Native layout model for by-value calls. */
    public interface FFM {}

    /** The FFM binder for this struct. */
    public static final StructBinder<FFM> $ = ffmStruct(FFM.class, Nuklear.LazyInit.BINDER_CONFIG)
        .m("r", uint8_t)
        .m("g", uint8_t)
        .m("b", uint8_t)
        .m("a", uint8_t)
        .build();

    protected NkColor(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected NkColor create(long address, @Nullable ByteBuffer container) {
        return new NkColor(address, container);
    }

    /**
     * Creates a {@code NkColor} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public NkColor(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code r} field. */
    public @NativeType("nk_byte") byte r() { return nr(address()); }
    /** @return the value of the {@code g} field. */
    public @NativeType("nk_byte") byte g() { return ng(address()); }
    /** @return the value of the {@code b} field. */
    public @NativeType("nk_byte") byte b() { return nb(address()); }
    /** @return the value of the {@code a} field. */
    public @NativeType("nk_byte") byte a() { return na(address()); }

    /** Sets the specified value to the {@code r} field. */
    public NkColor r(@NativeType("nk_byte") byte value) { nr(address(), value); return this; }
    /** Sets the specified value to the {@code g} field. */
    public NkColor g(@NativeType("nk_byte") byte value) { ng(address(), value); return this; }
    /** Sets the specified value to the {@code b} field. */
    public NkColor b(@NativeType("nk_byte") byte value) { nb(address(), value); return this; }
    /** Sets the specified value to the {@code a} field. */
    public NkColor a(@NativeType("nk_byte") byte value) { na(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public NkColor set(
        byte r,
        byte g,
        byte b,
        byte a
    ) {
        r(r);
        g(g);
        b(b);
        a(a);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public NkColor set(NkColor src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code NkColor} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static NkColor malloc() {
        return new NkColor(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code NkColor} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static NkColor calloc() {
        return new NkColor(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code NkColor} instance allocated with {@link BufferUtils}. */
    public static NkColor create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new NkColor(memAddress(container), container);
    }

    /** Returns a new {@code NkColor} instance for the specified memory address. */
    public static NkColor create(long address) {
        return new NkColor(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable NkColor createSafe(long address) {
        return address == NULL ? null : new NkColor(address, null);
    }

    /**
     * Returns a new {@link NkColor.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static NkColor.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link NkColor.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static NkColor.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link NkColor.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static NkColor.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link NkColor.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static NkColor.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static NkColor.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code NkColor} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static NkColor malloc(MemoryStack stack) {
        return new NkColor(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code NkColor} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static NkColor calloc(MemoryStack stack) {
        return new NkColor(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link NkColor.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static NkColor.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link NkColor.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static NkColor.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #r() r}. */
    public static byte nr(long struct) { return memGetByte(struct + NkColor.R); }
    /** Unsafe version of {@link #g() g}. */
    public static byte ng(long struct) { return memGetByte(struct + NkColor.G); }
    /** Unsafe version of {@link #b() b}. */
    public static byte nb(long struct) { return memGetByte(struct + NkColor.B); }
    /** Unsafe version of {@link #a() a}. */
    public static byte na(long struct) { return memGetByte(struct + NkColor.A); }

    /** Unsafe version of {@link #r(byte) r}. */
    public static void nr(long struct, byte value) { memPutByte(struct + NkColor.R, value); }
    /** Unsafe version of {@link #g(byte) g}. */
    public static void ng(long struct, byte value) { memPutByte(struct + NkColor.G, value); }
    /** Unsafe version of {@link #b(byte) b}. */
    public static void nb(long struct, byte value) { memPutByte(struct + NkColor.B, value); }
    /** Unsafe version of {@link #a(byte) a}. */
    public static void na(long struct, byte value) { memPutByte(struct + NkColor.A, value); }

    // -----------------------------------

    /** An array of {@link NkColor} structs. */
    public static class Buffer extends StructBuffer<NkColor, Buffer> implements NativeResource {

        private static final NkColor ELEMENT_FACTORY = NkColor.create(-1L);

        /**
         * Creates a new {@code NkColor.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link NkColor#SIZEOF}, and its mark will be undefined.</p>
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
        protected NkColor getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code r} field. */
        public @NativeType("nk_byte") byte r() { return NkColor.nr(address()); }
        /** @return the value of the {@code g} field. */
        public @NativeType("nk_byte") byte g() { return NkColor.ng(address()); }
        /** @return the value of the {@code b} field. */
        public @NativeType("nk_byte") byte b() { return NkColor.nb(address()); }
        /** @return the value of the {@code a} field. */
        public @NativeType("nk_byte") byte a() { return NkColor.na(address()); }

        /** Sets the specified value to the {@code r} field. */
        public NkColor.Buffer r(@NativeType("nk_byte") byte value) { NkColor.nr(address(), value); return this; }
        /** Sets the specified value to the {@code g} field. */
        public NkColor.Buffer g(@NativeType("nk_byte") byte value) { NkColor.ng(address(), value); return this; }
        /** Sets the specified value to the {@code b} field. */
        public NkColor.Buffer b(@NativeType("nk_byte") byte value) { NkColor.nb(address(), value); return this; }
        /** Sets the specified value to the {@code a} field. */
        public NkColor.Buffer a(@NativeType("nk_byte") byte value) { NkColor.na(address(), value); return this; }

    }

}