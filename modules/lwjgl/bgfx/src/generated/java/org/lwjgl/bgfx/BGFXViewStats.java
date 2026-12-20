/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.bgfx;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.system.*;

import static org.lwjgl.system.MemoryUtil.*;

/**
 * <pre>{@code
 * struct bgfx_view_stats_t {
 *     char name[256];
 *     bgfx_view_id_t view;
 *     bgfx_view_stats_type_t type;
 *     int64_t cpuTimeBegin;
 *     int64_t cpuTimeEnd;
 *     int64_t gpuTimeBegin;
 *     int64_t gpuTimeEnd;
 *     uint32_t gpuFrameNum;
 *     uint32_t numCalls;
 * }}</pre>
 */
@NativeType("struct bgfx_view_stats_t")
public class BGFXViewStats extends Struct<BGFXViewStats> {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        NAME,
        VIEW,
        TYPE,
        CPUTIMEBEGIN,
        CPUTIMEEND,
        GPUTIMEBEGIN,
        GPUTIMEEND,
        GPUFRAMENUM,
        NUMCALLS;

    static {
        var layout = __struct(
            __array(1, 256),
            __member(2),
            __member(4),
            __member(8),
            __member(8),
            __member(8),
            __member(8),
            __member(4),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        NAME = layout.offsetof(0);
        VIEW = layout.offsetof(1);
        TYPE = layout.offsetof(2);
        CPUTIMEBEGIN = layout.offsetof(3);
        CPUTIMEEND = layout.offsetof(4);
        GPUTIMEBEGIN = layout.offsetof(5);
        GPUTIMEEND = layout.offsetof(6);
        GPUFRAMENUM = layout.offsetof(7);
        NUMCALLS = layout.offsetof(8);
    }

    protected BGFXViewStats(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected BGFXViewStats create(long address, @Nullable ByteBuffer container) {
        return new BGFXViewStats(address, container);
    }

    /**
     * Creates a {@code BGFXViewStats} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public BGFXViewStats(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return a {@link ByteBuffer} view of the {@code name} field. */
    public @NativeType("char[256]") ByteBuffer name() { return nname(address()); }
    /** @return the null-terminated string stored in the {@code name} field. */
    public @NativeType("char[256]") String nameString() { return nnameString(address()); }
    /** @return the value of the {@code view} field. */
    public @NativeType("bgfx_view_id_t") short view() { return nview(address()); }
    /** @return the value of the {@code type} field. */
    public @NativeType("bgfx_view_stats_type_t") int type() { return ntype(address()); }
    /** @return the value of the {@code cpuTimeBegin} field. */
    public @NativeType("int64_t") long cpuTimeBegin() { return ncpuTimeBegin(address()); }
    /** @return the value of the {@code cpuTimeEnd} field. */
    public @NativeType("int64_t") long cpuTimeEnd() { return ncpuTimeEnd(address()); }
    /** @return the value of the {@code gpuTimeBegin} field. */
    public @NativeType("int64_t") long gpuTimeBegin() { return ngpuTimeBegin(address()); }
    /** @return the value of the {@code gpuTimeEnd} field. */
    public @NativeType("int64_t") long gpuTimeEnd() { return ngpuTimeEnd(address()); }
    /** @return the value of the {@code gpuFrameNum} field. */
    public @NativeType("uint32_t") int gpuFrameNum() { return ngpuFrameNum(address()); }
    /** @return the value of the {@code numCalls} field. */
    public @NativeType("uint32_t") int numCalls() { return nnumCalls(address()); }

    // -----------------------------------

    /** Returns a new {@code BGFXViewStats} instance for the specified memory address. */
    public static BGFXViewStats create(long address) {
        return new BGFXViewStats(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable BGFXViewStats createSafe(long address) {
        return address == NULL ? null : new BGFXViewStats(address, null);
    }

    /**
     * Create a {@link BGFXViewStats.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static BGFXViewStats.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static BGFXViewStats.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #name() name}. */
    public static ByteBuffer nname(long struct) { return memByteBuffer(struct + BGFXViewStats.NAME, 256); }
    /** Unsafe version of {@link #nameString() nameString}. */
    public static String nnameString(long struct) { return memASCII(struct + BGFXViewStats.NAME); }
    /** Unsafe version of {@link #view() view}. */
    public static short nview(long struct) { return memGetShort(struct + BGFXViewStats.VIEW); }
    /** Unsafe version of {@link #type() type}. */
    public static int ntype(long struct) { return memGetInt(struct + BGFXViewStats.TYPE); }
    /** Unsafe version of {@link #cpuTimeBegin() cpuTimeBegin}. */
    public static long ncpuTimeBegin(long struct) { return memGetLong(struct + BGFXViewStats.CPUTIMEBEGIN); }
    /** Unsafe version of {@link #cpuTimeEnd() cpuTimeEnd}. */
    public static long ncpuTimeEnd(long struct) { return memGetLong(struct + BGFXViewStats.CPUTIMEEND); }
    /** Unsafe version of {@link #gpuTimeBegin() gpuTimeBegin}. */
    public static long ngpuTimeBegin(long struct) { return memGetLong(struct + BGFXViewStats.GPUTIMEBEGIN); }
    /** Unsafe version of {@link #gpuTimeEnd() gpuTimeEnd}. */
    public static long ngpuTimeEnd(long struct) { return memGetLong(struct + BGFXViewStats.GPUTIMEEND); }
    /** Unsafe version of {@link #gpuFrameNum() gpuFrameNum}. */
    public static int ngpuFrameNum(long struct) { return memGetInt(struct + BGFXViewStats.GPUFRAMENUM); }
    /** Unsafe version of {@link #numCalls() numCalls}. */
    public static int nnumCalls(long struct) { return memGetInt(struct + BGFXViewStats.NUMCALLS); }

    // -----------------------------------

    /** An array of {@link BGFXViewStats} structs. */
    public static class Buffer extends StructBuffer<BGFXViewStats, Buffer> {

        private static final BGFXViewStats ELEMENT_FACTORY = BGFXViewStats.create(-1L);

        /**
         * Creates a new {@code BGFXViewStats.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link BGFXViewStats#SIZEOF}, and its mark will be undefined.</p>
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
        protected BGFXViewStats getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return a {@link ByteBuffer} view of the {@code name} field. */
        public @NativeType("char[256]") ByteBuffer name() { return BGFXViewStats.nname(address()); }
        /** @return the null-terminated string stored in the {@code name} field. */
        public @NativeType("char[256]") String nameString() { return BGFXViewStats.nnameString(address()); }
        /** @return the value of the {@code view} field. */
        public @NativeType("bgfx_view_id_t") short view() { return BGFXViewStats.nview(address()); }
        /** @return the value of the {@code type} field. */
        public @NativeType("bgfx_view_stats_type_t") int type() { return BGFXViewStats.ntype(address()); }
        /** @return the value of the {@code cpuTimeBegin} field. */
        public @NativeType("int64_t") long cpuTimeBegin() { return BGFXViewStats.ncpuTimeBegin(address()); }
        /** @return the value of the {@code cpuTimeEnd} field. */
        public @NativeType("int64_t") long cpuTimeEnd() { return BGFXViewStats.ncpuTimeEnd(address()); }
        /** @return the value of the {@code gpuTimeBegin} field. */
        public @NativeType("int64_t") long gpuTimeBegin() { return BGFXViewStats.ngpuTimeBegin(address()); }
        /** @return the value of the {@code gpuTimeEnd} field. */
        public @NativeType("int64_t") long gpuTimeEnd() { return BGFXViewStats.ngpuTimeEnd(address()); }
        /** @return the value of the {@code gpuFrameNum} field. */
        public @NativeType("uint32_t") int gpuFrameNum() { return BGFXViewStats.ngpuFrameNum(address()); }
        /** @return the value of the {@code numCalls} field. */
        public @NativeType("uint32_t") int numCalls() { return BGFXViewStats.nnumCalls(address()); }

    }

}