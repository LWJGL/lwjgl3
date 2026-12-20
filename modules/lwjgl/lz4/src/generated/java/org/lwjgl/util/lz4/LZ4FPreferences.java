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
 * <pre><code>
 * struct LZ4F_preferences_t {
 *     {@link LZ4FFrameInfo LZ4F_frameInfo_t} frameInfo;
 *     int compressionLevel;
 *     unsigned autoFlush;
 *     unsigned favorDecSpeed;
 *     unsigned nbWorkers;
 *     unsigned reserved1;
 *     unsigned reserved0;
 * }</code></pre>
 */
@NativeType("struct LZ4F_preferences_t")
public class LZ4FPreferences extends Struct<LZ4FPreferences> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        FRAMEINFO,
        COMPRESSIONLEVEL,
        AUTOFLUSH,
        FAVORDECSPEED,
        NBWORKERS,
        RESERVED1,
        RESERVED0;

    static {
        LZ4FFrameInfo.createSafe(NULL);

        var layout = __struct(
            __member(LZ4FFrameInfo.SIZEOF, LZ4FFrameInfo.ALIGNOF),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        FRAMEINFO = layout.offsetof(0);
        COMPRESSIONLEVEL = layout.offsetof(1);
        AUTOFLUSH = layout.offsetof(2);
        FAVORDECSPEED = layout.offsetof(3);
        NBWORKERS = layout.offsetof(4);
        RESERVED1 = layout.offsetof(5);
        RESERVED0 = layout.offsetof(6);
    }

    protected LZ4FPreferences(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected LZ4FPreferences create(long address, @Nullable ByteBuffer container) {
        return new LZ4FPreferences(address, container);
    }

    /**
     * Creates a {@code LZ4FPreferences} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public LZ4FPreferences(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return a {@link LZ4FFrameInfo} view of the {@code frameInfo} field. */
    public @NativeType("LZ4F_frameInfo_t") LZ4FFrameInfo frameInfo() { return nframeInfo(address()); }
    /** @return the value of the {@code compressionLevel} field. */
    public int compressionLevel() { return ncompressionLevel(address()); }
    /** @return the value of the {@code autoFlush} field. */
    public @NativeType("unsigned") boolean autoFlush() { return nautoFlush(address()) != 0; }
    /** @return the value of the {@code favorDecSpeed} field. */
    public @NativeType("unsigned") boolean favorDecSpeed() { return nfavorDecSpeed(address()) != 0; }
    /** @return the value of the {@code nbWorkers} field. */
    public @NativeType("unsigned") int nbWorkers() { return nnbWorkers(address()); }
    /** @return the value of the {@code reserved1} field. */
    public @NativeType("unsigned") int reserved1() { return nreserved1(address()); }
    /** @return the value of the {@code reserved0} field. */
    public @NativeType("unsigned") int reserved0() { return nreserved0(address()); }

    /** Copies the specified {@link LZ4FFrameInfo} to the {@code frameInfo} field. */
    public LZ4FPreferences frameInfo(@NativeType("LZ4F_frameInfo_t") LZ4FFrameInfo value) { nframeInfo(address(), value); return this; }
    /** Passes the {@code frameInfo} field to the specified {@link java.util.function.Consumer Consumer}. */
    public LZ4FPreferences frameInfo(java.util.function.Consumer<LZ4FFrameInfo> consumer) { consumer.accept(frameInfo()); return this; }
    /** Sets the specified value to the {@code compressionLevel} field. */
    public LZ4FPreferences compressionLevel(int value) { ncompressionLevel(address(), value); return this; }
    /** Sets the specified value to the {@code autoFlush} field. */
    public LZ4FPreferences autoFlush(@NativeType("unsigned") boolean value) { nautoFlush(address(), value ? 1 : 0); return this; }
    /** Sets the specified value to the {@code favorDecSpeed} field. */
    public LZ4FPreferences favorDecSpeed(@NativeType("unsigned") boolean value) { nfavorDecSpeed(address(), value ? 1 : 0); return this; }
    /** Sets the specified value to the {@code nbWorkers} field. */
    public LZ4FPreferences nbWorkers(@NativeType("unsigned") int value) { nnbWorkers(address(), value); return this; }
    /** Sets the specified value to the {@code reserved1} field. */
    public LZ4FPreferences reserved1(@NativeType("unsigned") int value) { nreserved1(address(), value); return this; }
    /** Sets the specified value to the {@code reserved0} field. */
    public LZ4FPreferences reserved0(@NativeType("unsigned") int value) { nreserved0(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public LZ4FPreferences set(
        LZ4FFrameInfo frameInfo,
        int compressionLevel,
        boolean autoFlush,
        boolean favorDecSpeed,
        int nbWorkers,
        int reserved1,
        int reserved0
    ) {
        frameInfo(frameInfo);
        compressionLevel(compressionLevel);
        autoFlush(autoFlush);
        favorDecSpeed(favorDecSpeed);
        nbWorkers(nbWorkers);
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
    public LZ4FPreferences set(LZ4FPreferences src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code LZ4FPreferences} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static LZ4FPreferences malloc() {
        return new LZ4FPreferences(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code LZ4FPreferences} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static LZ4FPreferences calloc() {
        return new LZ4FPreferences(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code LZ4FPreferences} instance allocated with {@link BufferUtils}. */
    public static LZ4FPreferences create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new LZ4FPreferences(memAddress(container), container);
    }

    /** Returns a new {@code LZ4FPreferences} instance for the specified memory address. */
    public static LZ4FPreferences create(long address) {
        return new LZ4FPreferences(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable LZ4FPreferences createSafe(long address) {
        return address == NULL ? null : new LZ4FPreferences(address, null);
    }

    /**
     * Returns a new {@link LZ4FPreferences.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static LZ4FPreferences.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link LZ4FPreferences.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static LZ4FPreferences.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link LZ4FPreferences.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static LZ4FPreferences.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link LZ4FPreferences.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static LZ4FPreferences.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static LZ4FPreferences.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code LZ4FPreferences} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static LZ4FPreferences malloc(MemoryStack stack) {
        return new LZ4FPreferences(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code LZ4FPreferences} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static LZ4FPreferences calloc(MemoryStack stack) {
        return new LZ4FPreferences(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link LZ4FPreferences.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static LZ4FPreferences.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link LZ4FPreferences.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static LZ4FPreferences.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #frameInfo() frameInfo}. */
    public static LZ4FFrameInfo nframeInfo(long struct) { return LZ4FFrameInfo.create(struct + LZ4FPreferences.FRAMEINFO); }
    /** Unsafe version of {@link #compressionLevel() compressionLevel}. */
    public static int ncompressionLevel(long struct) { return memGetInt(struct + LZ4FPreferences.COMPRESSIONLEVEL); }
    /** Unsafe version of {@link #autoFlush() autoFlush}. */
    public static int nautoFlush(long struct) { return memGetInt(struct + LZ4FPreferences.AUTOFLUSH); }
    /** Unsafe version of {@link #favorDecSpeed() favorDecSpeed}. */
    public static int nfavorDecSpeed(long struct) { return memGetInt(struct + LZ4FPreferences.FAVORDECSPEED); }
    /** Unsafe version of {@link #nbWorkers() nbWorkers}. */
    public static int nnbWorkers(long struct) { return memGetInt(struct + LZ4FPreferences.NBWORKERS); }
    /** Unsafe version of {@link #reserved1() reserved1}. */
    public static int nreserved1(long struct) { return memGetInt(struct + LZ4FPreferences.RESERVED1); }
    /** Unsafe version of {@link #reserved0() reserved0}. */
    public static int nreserved0(long struct) { return memGetInt(struct + LZ4FPreferences.RESERVED0); }

    /** Unsafe version of {@link #frameInfo(LZ4FFrameInfo) frameInfo}. */
    public static void nframeInfo(long struct, LZ4FFrameInfo value) { memCopy(value.address(), struct + LZ4FPreferences.FRAMEINFO, LZ4FFrameInfo.SIZEOF); }
    /** Unsafe version of {@link #compressionLevel(int) compressionLevel}. */
    public static void ncompressionLevel(long struct, int value) { memPutInt(struct + LZ4FPreferences.COMPRESSIONLEVEL, value); }
    /** Unsafe version of {@link #autoFlush(boolean) autoFlush}. */
    public static void nautoFlush(long struct, int value) { memPutInt(struct + LZ4FPreferences.AUTOFLUSH, value); }
    /** Unsafe version of {@link #favorDecSpeed(boolean) favorDecSpeed}. */
    public static void nfavorDecSpeed(long struct, int value) { memPutInt(struct + LZ4FPreferences.FAVORDECSPEED, value); }
    /** Unsafe version of {@link #nbWorkers(int) nbWorkers}. */
    public static void nnbWorkers(long struct, int value) { memPutInt(struct + LZ4FPreferences.NBWORKERS, value); }
    /** Unsafe version of {@link #reserved1(int) reserved1}. */
    public static void nreserved1(long struct, int value) { memPutInt(struct + LZ4FPreferences.RESERVED1, value); }
    /** Unsafe version of {@link #reserved0(int) reserved0}. */
    public static void nreserved0(long struct, int value) { memPutInt(struct + LZ4FPreferences.RESERVED0, value); }

    // -----------------------------------

    /** An array of {@link LZ4FPreferences} structs. */
    public static class Buffer extends StructBuffer<LZ4FPreferences, Buffer> implements NativeResource {

        private static final LZ4FPreferences ELEMENT_FACTORY = LZ4FPreferences.create(-1L);

        /**
         * Creates a new {@code LZ4FPreferences.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link LZ4FPreferences#SIZEOF}, and its mark will be undefined.</p>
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
        protected LZ4FPreferences getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return a {@link LZ4FFrameInfo} view of the {@code frameInfo} field. */
        public @NativeType("LZ4F_frameInfo_t") LZ4FFrameInfo frameInfo() { return LZ4FPreferences.nframeInfo(address()); }
        /** @return the value of the {@code compressionLevel} field. */
        public int compressionLevel() { return LZ4FPreferences.ncompressionLevel(address()); }
        /** @return the value of the {@code autoFlush} field. */
        public @NativeType("unsigned") boolean autoFlush() { return LZ4FPreferences.nautoFlush(address()) != 0; }
        /** @return the value of the {@code favorDecSpeed} field. */
        public @NativeType("unsigned") boolean favorDecSpeed() { return LZ4FPreferences.nfavorDecSpeed(address()) != 0; }
        /** @return the value of the {@code nbWorkers} field. */
        public @NativeType("unsigned") int nbWorkers() { return LZ4FPreferences.nnbWorkers(address()); }
        /** @return the value of the {@code reserved1} field. */
        public @NativeType("unsigned") int reserved1() { return LZ4FPreferences.nreserved1(address()); }
        /** @return the value of the {@code reserved0} field. */
        public @NativeType("unsigned") int reserved0() { return LZ4FPreferences.nreserved0(address()); }

        /** Copies the specified {@link LZ4FFrameInfo} to the {@code frameInfo} field. */
        public LZ4FPreferences.Buffer frameInfo(@NativeType("LZ4F_frameInfo_t") LZ4FFrameInfo value) { LZ4FPreferences.nframeInfo(address(), value); return this; }
        /** Passes the {@code frameInfo} field to the specified {@link java.util.function.Consumer Consumer}. */
        public LZ4FPreferences.Buffer frameInfo(java.util.function.Consumer<LZ4FFrameInfo> consumer) { consumer.accept(frameInfo()); return this; }
        /** Sets the specified value to the {@code compressionLevel} field. */
        public LZ4FPreferences.Buffer compressionLevel(int value) { LZ4FPreferences.ncompressionLevel(address(), value); return this; }
        /** Sets the specified value to the {@code autoFlush} field. */
        public LZ4FPreferences.Buffer autoFlush(@NativeType("unsigned") boolean value) { LZ4FPreferences.nautoFlush(address(), value ? 1 : 0); return this; }
        /** Sets the specified value to the {@code favorDecSpeed} field. */
        public LZ4FPreferences.Buffer favorDecSpeed(@NativeType("unsigned") boolean value) { LZ4FPreferences.nfavorDecSpeed(address(), value ? 1 : 0); return this; }
        /** Sets the specified value to the {@code nbWorkers} field. */
        public LZ4FPreferences.Buffer nbWorkers(@NativeType("unsigned") int value) { LZ4FPreferences.nnbWorkers(address(), value); return this; }
        /** Sets the specified value to the {@code reserved1} field. */
        public LZ4FPreferences.Buffer reserved1(@NativeType("unsigned") int value) { LZ4FPreferences.nreserved1(address(), value); return this; }
        /** Sets the specified value to the {@code reserved0} field. */
        public LZ4FPreferences.Buffer reserved0(@NativeType("unsigned") int value) { LZ4FPreferences.nreserved0(address(), value); return this; }

    }

}