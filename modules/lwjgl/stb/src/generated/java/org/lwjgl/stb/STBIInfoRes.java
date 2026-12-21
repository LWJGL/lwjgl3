/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.stb;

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
 * struct stbi_info_res {
 *     int type;
 *     int x;
 *     int y;
 *     int comp;
 *     int is_16_bit;
 *     int is_hdr;
 *     int is_iphone_png;
 * }}</pre>
 */
@NativeType("struct stbi_info_res")
public class STBIInfoRes extends Struct<STBIInfoRes> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        X,
        Y,
        COMP,
        IS_16_BIT,
        IS_HDR,
        IS_IPHONE_PNG;

    static {
        var layout = __struct(
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        X = layout.offsetof(1);
        Y = layout.offsetof(2);
        COMP = layout.offsetof(3);
        IS_16_BIT = layout.offsetof(4);
        IS_HDR = layout.offsetof(5);
        IS_IPHONE_PNG = layout.offsetof(6);
    }

    /** Native layout model for by-value calls. */
    public interface FFM {}

    /** The FFM binder for this struct. */
    public static final StructBinder<FFM> $ = ffmStruct(FFM.class, STB.LazyInit.BINDER_CONFIG)
        .m("type", int32_t)
        .m("x", int32_t)
        .m("y", int32_t)
        .m("comp", int32_t)
        .m("is_16_bit", uint32_t)
        .m("is_hdr", uint32_t)
        .m("is_iphone_png", uint32_t)
        .build();

    protected STBIInfoRes(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected STBIInfoRes create(long address, @Nullable ByteBuffer container) {
        return new STBIInfoRes(address, container);
    }

    /**
     * Creates a {@code STBIInfoRes} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public STBIInfoRes(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code type} field. */
    public int type() { return ntype(address()); }
    /** @return the value of the {@code x} field. */
    public int x() { return nx(address()); }
    /** @return the value of the {@code y} field. */
    public int y() { return ny(address()); }
    /** @return the value of the {@code comp} field. */
    public int comp() { return ncomp(address()); }
    /** @return the value of the {@code is_16_bit} field. */
    public @NativeType("int") boolean is_16_bit() { return nis_16_bit(address()) != 0; }
    /** @return the value of the {@code is_hdr} field. */
    public @NativeType("int") boolean is_hdr() { return nis_hdr(address()) != 0; }
    /** @return the value of the {@code is_iphone_png} field. */
    public @NativeType("int") boolean is_iphone_png() { return nis_iphone_png(address()) != 0; }

    // -----------------------------------

    /** Returns a new {@code STBIInfoRes} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static STBIInfoRes malloc() {
        return new STBIInfoRes(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code STBIInfoRes} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static STBIInfoRes calloc() {
        return new STBIInfoRes(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code STBIInfoRes} instance allocated with {@link BufferUtils}. */
    public static STBIInfoRes create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new STBIInfoRes(memAddress(container), container);
    }

    /** Returns a new {@code STBIInfoRes} instance for the specified memory address. */
    public static STBIInfoRes create(long address) {
        return new STBIInfoRes(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable STBIInfoRes createSafe(long address) {
        return address == NULL ? null : new STBIInfoRes(address, null);
    }

    /**
     * Returns a new {@link STBIInfoRes.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static STBIInfoRes.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link STBIInfoRes.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static STBIInfoRes.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link STBIInfoRes.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static STBIInfoRes.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link STBIInfoRes.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static STBIInfoRes.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static STBIInfoRes.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code STBIInfoRes} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static STBIInfoRes malloc(MemoryStack stack) {
        return new STBIInfoRes(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code STBIInfoRes} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static STBIInfoRes calloc(MemoryStack stack) {
        return new STBIInfoRes(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link STBIInfoRes.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static STBIInfoRes.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link STBIInfoRes.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static STBIInfoRes.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type() type}. */
    public static int ntype(long struct) { return memGetInt(struct + STBIInfoRes.TYPE); }
    /** Unsafe version of {@link #x() x}. */
    public static int nx(long struct) { return memGetInt(struct + STBIInfoRes.X); }
    /** Unsafe version of {@link #y() y}. */
    public static int ny(long struct) { return memGetInt(struct + STBIInfoRes.Y); }
    /** Unsafe version of {@link #comp() comp}. */
    public static int ncomp(long struct) { return memGetInt(struct + STBIInfoRes.COMP); }
    /** Unsafe version of {@link #is_16_bit() is_16_bit}. */
    public static int nis_16_bit(long struct) { return memGetInt(struct + STBIInfoRes.IS_16_BIT); }
    /** Unsafe version of {@link #is_hdr() is_hdr}. */
    public static int nis_hdr(long struct) { return memGetInt(struct + STBIInfoRes.IS_HDR); }
    /** Unsafe version of {@link #is_iphone_png() is_iphone_png}. */
    public static int nis_iphone_png(long struct) { return memGetInt(struct + STBIInfoRes.IS_IPHONE_PNG); }

    // -----------------------------------

    /** An array of {@link STBIInfoRes} structs. */
    public static class Buffer extends StructBuffer<STBIInfoRes, Buffer> implements NativeResource {

        private static final STBIInfoRes ELEMENT_FACTORY = STBIInfoRes.create(-1L);

        /**
         * Creates a new {@code STBIInfoRes.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link STBIInfoRes#SIZEOF}, and its mark will be undefined.</p>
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
        protected STBIInfoRes getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        public int type() { return STBIInfoRes.ntype(address()); }
        /** @return the value of the {@code x} field. */
        public int x() { return STBIInfoRes.nx(address()); }
        /** @return the value of the {@code y} field. */
        public int y() { return STBIInfoRes.ny(address()); }
        /** @return the value of the {@code comp} field. */
        public int comp() { return STBIInfoRes.ncomp(address()); }
        /** @return the value of the {@code is_16_bit} field. */
        public @NativeType("int") boolean is_16_bit() { return STBIInfoRes.nis_16_bit(address()) != 0; }
        /** @return the value of the {@code is_hdr} field. */
        public @NativeType("int") boolean is_hdr() { return STBIInfoRes.nis_hdr(address()) != 0; }
        /** @return the value of the {@code is_iphone_png} field. */
        public @NativeType("int") boolean is_iphone_png() { return STBIInfoRes.nis_iphone_png(address()) != 0; }

    }

}