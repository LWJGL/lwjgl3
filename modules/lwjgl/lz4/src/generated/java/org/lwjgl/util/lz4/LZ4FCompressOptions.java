/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.lz4;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;

import static org.lwjgl.system.MemoryUtil.*;

/**
 * <pre>{@code
 * struct LZ4F_compressOptions_t {
 *     unsigned stableSrc;
 *     unsigned uncompressed;
 *     unsigned reserved1;
 *     unsigned reserved0;
 * }}</pre>
 */
@NativeType("struct LZ4F_compressOptions_t")
public class LZ4FCompressOptions extends Struct<LZ4FCompressOptions> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        STABLESRC,
        UNCOMPRESSED,
        RESERVED1,
        RESERVED0;

    static {
        var layout = __struct(
            __member(4),
            __member(4),
            __member(4),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        STABLESRC = layout.offsetof(0);
        UNCOMPRESSED = layout.offsetof(1);
        RESERVED1 = layout.offsetof(2);
        RESERVED0 = layout.offsetof(3);
    }

    protected LZ4FCompressOptions(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected LZ4FCompressOptions create(long address, @Nullable ByteBuffer container) {
        return new LZ4FCompressOptions(address, container);
    }

    /**
     * Creates a {@code LZ4FCompressOptions} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public LZ4FCompressOptions(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code stableSrc} field. */
    public @NativeType("unsigned") int stableSrc() { return nstableSrc(address()); }
    /** @return the value of the {@code uncompressed} field. */
    public @NativeType("unsigned") boolean uncompressed() { return nuncompressed(address()) != 0; }
    /** @return the value of the {@code reserved1} field. */
    public @NativeType("unsigned") int reserved1() { return nreserved1(address()); }
    /** @return the value of the {@code reserved0} field. */
    public @NativeType("unsigned") int reserved0() { return nreserved0(address()); }

    /** Sets the specified value to the {@code stableSrc} field. */
    public LZ4FCompressOptions stableSrc(@NativeType("unsigned") int value) { nstableSrc(address(), value); return this; }
    /** Sets the specified value to the {@code uncompressed} field. */
    public LZ4FCompressOptions uncompressed(@NativeType("unsigned") boolean value) { nuncompressed(address(), value ? 1 : 0); return this; }
    /** Sets the specified value to the {@code reserved1} field. */
    public LZ4FCompressOptions reserved1(@NativeType("unsigned") int value) { nreserved1(address(), value); return this; }
    /** Sets the specified value to the {@code reserved0} field. */
    public LZ4FCompressOptions reserved0(@NativeType("unsigned") int value) { nreserved0(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public LZ4FCompressOptions set(
        int stableSrc,
        boolean uncompressed,
        int reserved1,
        int reserved0
    ) {
        stableSrc(stableSrc);
        uncompressed(uncompressed);
        reserved1(reserved1);
        reserved0(reserved0);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public LZ4FCompressOptions set(LZ4FCompressOptions src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code LZ4FCompressOptions} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static LZ4FCompressOptions malloc() {
        return new LZ4FCompressOptions(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code LZ4FCompressOptions} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static LZ4FCompressOptions calloc() {
        return new LZ4FCompressOptions(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code LZ4FCompressOptions} instance allocated with {@link BufferUtils}. */
    public static LZ4FCompressOptions create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new LZ4FCompressOptions(memAddress(container), container);
    }

    /** Returns a new {@code LZ4FCompressOptions} instance for the specified memory address. */
    public static LZ4FCompressOptions create(long address) {
        return new LZ4FCompressOptions(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable LZ4FCompressOptions createSafe(long address) {
        return address == NULL ? null : new LZ4FCompressOptions(address, null);
    }

    /**
     * Returns a new {@link LZ4FCompressOptions.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static LZ4FCompressOptions.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link LZ4FCompressOptions.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static LZ4FCompressOptions.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link LZ4FCompressOptions.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static LZ4FCompressOptions.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link LZ4FCompressOptions.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static LZ4FCompressOptions.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static LZ4FCompressOptions.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code LZ4FCompressOptions} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static LZ4FCompressOptions malloc(MemoryStack stack) {
        return new LZ4FCompressOptions(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code LZ4FCompressOptions} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static LZ4FCompressOptions calloc(MemoryStack stack) {
        return new LZ4FCompressOptions(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link LZ4FCompressOptions.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static LZ4FCompressOptions.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link LZ4FCompressOptions.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static LZ4FCompressOptions.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #stableSrc() stableSrc}. */
    public static int nstableSrc(long struct) { return memGetInt(struct + LZ4FCompressOptions.STABLESRC); }
    /** Unsafe version of {@link #uncompressed() uncompressed}. */
    public static int nuncompressed(long struct) { return memGetInt(struct + LZ4FCompressOptions.UNCOMPRESSED); }
    /** Unsafe version of {@link #reserved1() reserved1}. */
    public static int nreserved1(long struct) { return memGetInt(struct + LZ4FCompressOptions.RESERVED1); }
    /** Unsafe version of {@link #reserved0() reserved0}. */
    public static int nreserved0(long struct) { return memGetInt(struct + LZ4FCompressOptions.RESERVED0); }

    /** Unsafe version of {@link #stableSrc(int) stableSrc}. */
    public static void nstableSrc(long struct, int value) { memPutInt(struct + LZ4FCompressOptions.STABLESRC, value); }
    /** Unsafe version of {@link #uncompressed(boolean) uncompressed}. */
    public static void nuncompressed(long struct, int value) { memPutInt(struct + LZ4FCompressOptions.UNCOMPRESSED, value); }
    /** Unsafe version of {@link #reserved1(int) reserved1}. */
    public static void nreserved1(long struct, int value) { memPutInt(struct + LZ4FCompressOptions.RESERVED1, value); }
    /** Unsafe version of {@link #reserved0(int) reserved0}. */
    public static void nreserved0(long struct, int value) { memPutInt(struct + LZ4FCompressOptions.RESERVED0, value); }

    // -----------------------------------

    /** An array of {@link LZ4FCompressOptions} structs. */
    public static class Buffer extends StructBuffer<LZ4FCompressOptions, Buffer> implements NativeResource {

        private static final LZ4FCompressOptions ELEMENT_FACTORY = LZ4FCompressOptions.create(-1L);

        /**
         * Creates a new {@code LZ4FCompressOptions.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link LZ4FCompressOptions#SIZEOF}, and its mark will be undefined.</p>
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
        protected LZ4FCompressOptions getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code stableSrc} field. */
        public @NativeType("unsigned") int stableSrc() { return LZ4FCompressOptions.nstableSrc(address()); }
        /** @return the value of the {@code uncompressed} field. */
        public @NativeType("unsigned") boolean uncompressed() { return LZ4FCompressOptions.nuncompressed(address()) != 0; }
        /** @return the value of the {@code reserved1} field. */
        public @NativeType("unsigned") int reserved1() { return LZ4FCompressOptions.nreserved1(address()); }
        /** @return the value of the {@code reserved0} field. */
        public @NativeType("unsigned") int reserved0() { return LZ4FCompressOptions.nreserved0(address()); }

        /** Sets the specified value to the {@code stableSrc} field. */
        public LZ4FCompressOptions.Buffer stableSrc(@NativeType("unsigned") int value) { LZ4FCompressOptions.nstableSrc(address(), value); return this; }
        /** Sets the specified value to the {@code uncompressed} field. */
        public LZ4FCompressOptions.Buffer uncompressed(@NativeType("unsigned") boolean value) { LZ4FCompressOptions.nuncompressed(address(), value ? 1 : 0); return this; }
        /** Sets the specified value to the {@code reserved1} field. */
        public LZ4FCompressOptions.Buffer reserved1(@NativeType("unsigned") int value) { LZ4FCompressOptions.nreserved1(address(), value); return this; }
        /** Sets the specified value to the {@code reserved0} field. */
        public LZ4FCompressOptions.Buffer reserved0(@NativeType("unsigned") int value) { LZ4FCompressOptions.nreserved0(address(), value); return this; }

    }

}