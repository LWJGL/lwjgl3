/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.zstd;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.Struct;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/**
 * <pre><code>
 * struct ZDICT_cover_params_t {
 *     unsigned k;
 *     unsigned d;
 *     unsigned steps;
 *     unsigned nbThreads;
 *     double splitPoint;
 *     unsigned shrinkDict;
 *     unsigned shrinkDictMaxRegression;
 *     {@link ZDICTParams ZDICT_params_t} zParams;
 * }</code></pre>
 */
@NativeType("struct ZDICT_cover_params_t")
public class ZDICTCoverParams extends Struct<ZDICTCoverParams> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        K,
        D,
        STEPS,
        NBTHREADS,
        SPLITPOINT,
        SHRINKDICT,
        SHRINKDICTMAXREGRESSION,
        ZPARAMS;

    static {
        ZDICTParams.createSafe(NULL);

        var layout = __struct(
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(8),
            __member(4),
            __member(4),
            __member(ZDICTParams.SIZEOF, ZDICTParams.ALIGNOF)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        K = layout.offsetof(0);
        D = layout.offsetof(1);
        STEPS = layout.offsetof(2);
        NBTHREADS = layout.offsetof(3);
        SPLITPOINT = layout.offsetof(4);
        SHRINKDICT = layout.offsetof(5);
        SHRINKDICTMAXREGRESSION = layout.offsetof(6);
        ZPARAMS = layout.offsetof(7);
    }

    /** Native layout model for by-value calls. */
    public interface FFM {}

    /** The FFM binder for this struct. */
    public static final StructBinder<FFM> $ = ffmStruct(FFM.class, Zstd.LazyInit.BINDER_CONFIG)
        .m("k", uint32_t)
        .m("d", uint32_t)
        .m("steps", uint32_t)
        .m("nbThreads", uint32_t)
        .m("splitPoint", float64)
        .m("shrinkDict", uint32_t)
        .m("shrinkDictMaxRegression", uint32_t)
        .m("zParams", ZDICTParams.$)
        .build();

    protected ZDICTCoverParams(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected ZDICTCoverParams create(long address, @Nullable ByteBuffer container) {
        return new ZDICTCoverParams(address, container);
    }

    /**
     * Creates a {@code ZDICTCoverParams} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public ZDICTCoverParams(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code k} field. */
    public @NativeType("unsigned") int k() { return nk(address()); }
    /** @return the value of the {@code d} field. */
    public @NativeType("unsigned") int d() { return nd(address()); }
    /** @return the value of the {@code steps} field. */
    public @NativeType("unsigned") int steps() { return nsteps(address()); }
    /** @return the value of the {@code nbThreads} field. */
    public @NativeType("unsigned") int nbThreads() { return nnbThreads(address()); }
    /** @return the value of the {@code splitPoint} field. */
    public double splitPoint() { return nsplitPoint(address()); }
    /** @return the value of the {@code shrinkDict} field. */
    public @NativeType("unsigned") int shrinkDict() { return nshrinkDict(address()); }
    /** @return the value of the {@code shrinkDictMaxRegression} field. */
    public @NativeType("unsigned") int shrinkDictMaxRegression() { return nshrinkDictMaxRegression(address()); }
    /** @return a {@link ZDICTParams} view of the {@code zParams} field. */
    public @NativeType("ZDICT_params_t") ZDICTParams zParams() { return nzParams(address()); }

    /** Sets the specified value to the {@code k} field. */
    public ZDICTCoverParams k(@NativeType("unsigned") int value) { nk(address(), value); return this; }
    /** Sets the specified value to the {@code d} field. */
    public ZDICTCoverParams d(@NativeType("unsigned") int value) { nd(address(), value); return this; }
    /** Sets the specified value to the {@code steps} field. */
    public ZDICTCoverParams steps(@NativeType("unsigned") int value) { nsteps(address(), value); return this; }
    /** Sets the specified value to the {@code nbThreads} field. */
    public ZDICTCoverParams nbThreads(@NativeType("unsigned") int value) { nnbThreads(address(), value); return this; }
    /** Sets the specified value to the {@code splitPoint} field. */
    public ZDICTCoverParams splitPoint(double value) { nsplitPoint(address(), value); return this; }
    /** Sets the specified value to the {@code shrinkDict} field. */
    public ZDICTCoverParams shrinkDict(@NativeType("unsigned") int value) { nshrinkDict(address(), value); return this; }
    /** Sets the specified value to the {@code shrinkDictMaxRegression} field. */
    public ZDICTCoverParams shrinkDictMaxRegression(@NativeType("unsigned") int value) { nshrinkDictMaxRegression(address(), value); return this; }
    /** Copies the specified {@link ZDICTParams} to the {@code zParams} field. */
    public ZDICTCoverParams zParams(@NativeType("ZDICT_params_t") ZDICTParams value) { nzParams(address(), value); return this; }
    /** Passes the {@code zParams} field to the specified {@link java.util.function.Consumer Consumer}. */
    public ZDICTCoverParams zParams(java.util.function.Consumer<ZDICTParams> consumer) { consumer.accept(zParams()); return this; }

    /** Initializes this struct with the specified values. */
    public ZDICTCoverParams set(
        int k,
        int d,
        int steps,
        int nbThreads,
        double splitPoint,
        int shrinkDict,
        int shrinkDictMaxRegression,
        ZDICTParams zParams
    ) {
        k(k);
        d(d);
        steps(steps);
        nbThreads(nbThreads);
        splitPoint(splitPoint);
        shrinkDict(shrinkDict);
        shrinkDictMaxRegression(shrinkDictMaxRegression);
        zParams(zParams);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public ZDICTCoverParams set(ZDICTCoverParams src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code ZDICTCoverParams} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static ZDICTCoverParams malloc() {
        return new ZDICTCoverParams(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code ZDICTCoverParams} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static ZDICTCoverParams calloc() {
        return new ZDICTCoverParams(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code ZDICTCoverParams} instance allocated with {@link BufferUtils}. */
    public static ZDICTCoverParams create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new ZDICTCoverParams(memAddress(container), container);
    }

    /** Returns a new {@code ZDICTCoverParams} instance for the specified memory address. */
    public static ZDICTCoverParams create(long address) {
        return new ZDICTCoverParams(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable ZDICTCoverParams createSafe(long address) {
        return address == NULL ? null : new ZDICTCoverParams(address, null);
    }

    /**
     * Returns a new {@link ZDICTCoverParams.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static ZDICTCoverParams.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link ZDICTCoverParams.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static ZDICTCoverParams.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link ZDICTCoverParams.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static ZDICTCoverParams.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link ZDICTCoverParams.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static ZDICTCoverParams.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static ZDICTCoverParams.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code ZDICTCoverParams} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static ZDICTCoverParams malloc(MemoryStack stack) {
        return new ZDICTCoverParams(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code ZDICTCoverParams} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static ZDICTCoverParams calloc(MemoryStack stack) {
        return new ZDICTCoverParams(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link ZDICTCoverParams.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static ZDICTCoverParams.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link ZDICTCoverParams.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static ZDICTCoverParams.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #k() k}. */
    public static int nk(long struct) { return memGetInt(struct + ZDICTCoverParams.K); }
    /** Unsafe version of {@link #d() d}. */
    public static int nd(long struct) { return memGetInt(struct + ZDICTCoverParams.D); }
    /** Unsafe version of {@link #steps() steps}. */
    public static int nsteps(long struct) { return memGetInt(struct + ZDICTCoverParams.STEPS); }
    /** Unsafe version of {@link #nbThreads() nbThreads}. */
    public static int nnbThreads(long struct) { return memGetInt(struct + ZDICTCoverParams.NBTHREADS); }
    /** Unsafe version of {@link #splitPoint() splitPoint}. */
    public static double nsplitPoint(long struct) { return memGetDouble(struct + ZDICTCoverParams.SPLITPOINT); }
    /** Unsafe version of {@link #shrinkDict() shrinkDict}. */
    public static int nshrinkDict(long struct) { return memGetInt(struct + ZDICTCoverParams.SHRINKDICT); }
    /** Unsafe version of {@link #shrinkDictMaxRegression() shrinkDictMaxRegression}. */
    public static int nshrinkDictMaxRegression(long struct) { return memGetInt(struct + ZDICTCoverParams.SHRINKDICTMAXREGRESSION); }
    /** Unsafe version of {@link #zParams() zParams}. */
    public static ZDICTParams nzParams(long struct) { return ZDICTParams.create(struct + ZDICTCoverParams.ZPARAMS); }

    /** Unsafe version of {@link #k(int) k}. */
    public static void nk(long struct, int value) { memPutInt(struct + ZDICTCoverParams.K, value); }
    /** Unsafe version of {@link #d(int) d}. */
    public static void nd(long struct, int value) { memPutInt(struct + ZDICTCoverParams.D, value); }
    /** Unsafe version of {@link #steps(int) steps}. */
    public static void nsteps(long struct, int value) { memPutInt(struct + ZDICTCoverParams.STEPS, value); }
    /** Unsafe version of {@link #nbThreads(int) nbThreads}. */
    public static void nnbThreads(long struct, int value) { memPutInt(struct + ZDICTCoverParams.NBTHREADS, value); }
    /** Unsafe version of {@link #splitPoint(double) splitPoint}. */
    public static void nsplitPoint(long struct, double value) { memPutDouble(struct + ZDICTCoverParams.SPLITPOINT, value); }
    /** Unsafe version of {@link #shrinkDict(int) shrinkDict}. */
    public static void nshrinkDict(long struct, int value) { memPutInt(struct + ZDICTCoverParams.SHRINKDICT, value); }
    /** Unsafe version of {@link #shrinkDictMaxRegression(int) shrinkDictMaxRegression}. */
    public static void nshrinkDictMaxRegression(long struct, int value) { memPutInt(struct + ZDICTCoverParams.SHRINKDICTMAXREGRESSION, value); }
    /** Unsafe version of {@link #zParams(ZDICTParams) zParams}. */
    public static void nzParams(long struct, ZDICTParams value) { memCopy(value.address(), struct + ZDICTCoverParams.ZPARAMS, ZDICTParams.SIZEOF); }

    // -----------------------------------

    /** An array of {@link ZDICTCoverParams} structs. */
    public static class Buffer extends StructBuffer<ZDICTCoverParams, Buffer> implements NativeResource {

        private static final ZDICTCoverParams ELEMENT_FACTORY = ZDICTCoverParams.create(-1L);

        /**
         * Creates a new {@code ZDICTCoverParams.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link ZDICTCoverParams#SIZEOF}, and its mark will be undefined.</p>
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
        protected ZDICTCoverParams getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code k} field. */
        public @NativeType("unsigned") int k() { return ZDICTCoverParams.nk(address()); }
        /** @return the value of the {@code d} field. */
        public @NativeType("unsigned") int d() { return ZDICTCoverParams.nd(address()); }
        /** @return the value of the {@code steps} field. */
        public @NativeType("unsigned") int steps() { return ZDICTCoverParams.nsteps(address()); }
        /** @return the value of the {@code nbThreads} field. */
        public @NativeType("unsigned") int nbThreads() { return ZDICTCoverParams.nnbThreads(address()); }
        /** @return the value of the {@code splitPoint} field. */
        public double splitPoint() { return ZDICTCoverParams.nsplitPoint(address()); }
        /** @return the value of the {@code shrinkDict} field. */
        public @NativeType("unsigned") int shrinkDict() { return ZDICTCoverParams.nshrinkDict(address()); }
        /** @return the value of the {@code shrinkDictMaxRegression} field. */
        public @NativeType("unsigned") int shrinkDictMaxRegression() { return ZDICTCoverParams.nshrinkDictMaxRegression(address()); }
        /** @return a {@link ZDICTParams} view of the {@code zParams} field. */
        public @NativeType("ZDICT_params_t") ZDICTParams zParams() { return ZDICTCoverParams.nzParams(address()); }

        /** Sets the specified value to the {@code k} field. */
        public ZDICTCoverParams.Buffer k(@NativeType("unsigned") int value) { ZDICTCoverParams.nk(address(), value); return this; }
        /** Sets the specified value to the {@code d} field. */
        public ZDICTCoverParams.Buffer d(@NativeType("unsigned") int value) { ZDICTCoverParams.nd(address(), value); return this; }
        /** Sets the specified value to the {@code steps} field. */
        public ZDICTCoverParams.Buffer steps(@NativeType("unsigned") int value) { ZDICTCoverParams.nsteps(address(), value); return this; }
        /** Sets the specified value to the {@code nbThreads} field. */
        public ZDICTCoverParams.Buffer nbThreads(@NativeType("unsigned") int value) { ZDICTCoverParams.nnbThreads(address(), value); return this; }
        /** Sets the specified value to the {@code splitPoint} field. */
        public ZDICTCoverParams.Buffer splitPoint(double value) { ZDICTCoverParams.nsplitPoint(address(), value); return this; }
        /** Sets the specified value to the {@code shrinkDict} field. */
        public ZDICTCoverParams.Buffer shrinkDict(@NativeType("unsigned") int value) { ZDICTCoverParams.nshrinkDict(address(), value); return this; }
        /** Sets the specified value to the {@code shrinkDictMaxRegression} field. */
        public ZDICTCoverParams.Buffer shrinkDictMaxRegression(@NativeType("unsigned") int value) { ZDICTCoverParams.nshrinkDictMaxRegression(address(), value); return this; }
        /** Copies the specified {@link ZDICTParams} to the {@code zParams} field. */
        public ZDICTCoverParams.Buffer zParams(@NativeType("ZDICT_params_t") ZDICTParams value) { ZDICTCoverParams.nzParams(address(), value); return this; }
        /** Passes the {@code zParams} field to the specified {@link java.util.function.Consumer Consumer}. */
        public ZDICTCoverParams.Buffer zParams(java.util.function.Consumer<ZDICTParams> consumer) { consumer.accept(zParams()); return this; }

    }

}