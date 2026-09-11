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
 * struct ZDICT_fastCover_params_t {
 *     unsigned k;
 *     unsigned d;
 *     unsigned f;
 *     unsigned steps;
 *     unsigned nbThreads;
 *     double splitPoint;
 *     unsigned accel;
 *     unsigned shrinkDict;
 *     unsigned shrinkDictMaxRegression;
 *     {@link ZDICTParams ZDICT_params_t} zParams;
 * }</code></pre>
 */
@NativeType("struct ZDICT_fastCover_params_t")
public class ZDICTFastCoverParams extends Struct<ZDICTFastCoverParams> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        K,
        D,
        F,
        STEPS,
        NBTHREADS,
        SPLITPOINT,
        ACCEL,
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
            __member(4),
            __member(8),
            __member(4),
            __member(4),
            __member(4),
            __member(ZDICTParams.SIZEOF, ZDICTParams.ALIGNOF)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        K = layout.offsetof(0);
        D = layout.offsetof(1);
        F = layout.offsetof(2);
        STEPS = layout.offsetof(3);
        NBTHREADS = layout.offsetof(4);
        SPLITPOINT = layout.offsetof(5);
        ACCEL = layout.offsetof(6);
        SHRINKDICT = layout.offsetof(7);
        SHRINKDICTMAXREGRESSION = layout.offsetof(8);
        ZPARAMS = layout.offsetof(9);
    }

    /** Native layout model for by-value calls. */
    public interface FFM {}

    /** The FFM binder for this struct. */
    public static final StructBinder<FFM> $ = ffmStruct(FFM.class, Zstd.LazyInit.BINDER_CONFIG)
        .m("k", uint32_t)
        .m("d", uint32_t)
        .m("f", uint32_t)
        .m("steps", uint32_t)
        .m("nbThreads", uint32_t)
        .m("splitPoint", float64)
        .m("accel", uint32_t)
        .m("shrinkDict", uint32_t)
        .m("shrinkDictMaxRegression", uint32_t)
        .m("zParams", ZDICTParams.$)
        .build();

    protected ZDICTFastCoverParams(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected ZDICTFastCoverParams create(long address, @Nullable ByteBuffer container) {
        return new ZDICTFastCoverParams(address, container);
    }

    /**
     * Creates a {@code ZDICTFastCoverParams} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public ZDICTFastCoverParams(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code k} field. */
    public @NativeType("unsigned") int k() { return nk(address()); }
    /** @return the value of the {@code d} field. */
    public @NativeType("unsigned") int d() { return nd(address()); }
    /** @return the value of the {@code f} field. */
    public @NativeType("unsigned") int f() { return nf(address()); }
    /** @return the value of the {@code steps} field. */
    public @NativeType("unsigned") int steps() { return nsteps(address()); }
    /** @return the value of the {@code nbThreads} field. */
    public @NativeType("unsigned") int nbThreads() { return nnbThreads(address()); }
    /** @return the value of the {@code splitPoint} field. */
    public double splitPoint() { return nsplitPoint(address()); }
    /** @return the value of the {@code accel} field. */
    public @NativeType("unsigned") int accel() { return naccel(address()); }
    /** @return the value of the {@code shrinkDict} field. */
    public @NativeType("unsigned") int shrinkDict() { return nshrinkDict(address()); }
    /** @return the value of the {@code shrinkDictMaxRegression} field. */
    public @NativeType("unsigned") int shrinkDictMaxRegression() { return nshrinkDictMaxRegression(address()); }
    /** @return a {@link ZDICTParams} view of the {@code zParams} field. */
    public @NativeType("ZDICT_params_t") ZDICTParams zParams() { return nzParams(address()); }

    /** Sets the specified value to the {@code k} field. */
    public ZDICTFastCoverParams k(@NativeType("unsigned") int value) { nk(address(), value); return this; }
    /** Sets the specified value to the {@code d} field. */
    public ZDICTFastCoverParams d(@NativeType("unsigned") int value) { nd(address(), value); return this; }
    /** Sets the specified value to the {@code f} field. */
    public ZDICTFastCoverParams f(@NativeType("unsigned") int value) { nf(address(), value); return this; }
    /** Sets the specified value to the {@code steps} field. */
    public ZDICTFastCoverParams steps(@NativeType("unsigned") int value) { nsteps(address(), value); return this; }
    /** Sets the specified value to the {@code nbThreads} field. */
    public ZDICTFastCoverParams nbThreads(@NativeType("unsigned") int value) { nnbThreads(address(), value); return this; }
    /** Sets the specified value to the {@code splitPoint} field. */
    public ZDICTFastCoverParams splitPoint(double value) { nsplitPoint(address(), value); return this; }
    /** Sets the specified value to the {@code accel} field. */
    public ZDICTFastCoverParams accel(@NativeType("unsigned") int value) { naccel(address(), value); return this; }
    /** Sets the specified value to the {@code shrinkDict} field. */
    public ZDICTFastCoverParams shrinkDict(@NativeType("unsigned") int value) { nshrinkDict(address(), value); return this; }
    /** Sets the specified value to the {@code shrinkDictMaxRegression} field. */
    public ZDICTFastCoverParams shrinkDictMaxRegression(@NativeType("unsigned") int value) { nshrinkDictMaxRegression(address(), value); return this; }
    /** Copies the specified {@link ZDICTParams} to the {@code zParams} field. */
    public ZDICTFastCoverParams zParams(@NativeType("ZDICT_params_t") ZDICTParams value) { nzParams(address(), value); return this; }
    /** Passes the {@code zParams} field to the specified {@link java.util.function.Consumer Consumer}. */
    public ZDICTFastCoverParams zParams(java.util.function.Consumer<ZDICTParams> consumer) { consumer.accept(zParams()); return this; }

    /** Initializes this struct with the specified values. */
    public ZDICTFastCoverParams set(
        int k,
        int d,
        int f,
        int steps,
        int nbThreads,
        double splitPoint,
        int accel,
        int shrinkDict,
        int shrinkDictMaxRegression,
        ZDICTParams zParams
    ) {
        k(k);
        d(d);
        f(f);
        steps(steps);
        nbThreads(nbThreads);
        splitPoint(splitPoint);
        accel(accel);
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
    public ZDICTFastCoverParams set(ZDICTFastCoverParams src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code ZDICTFastCoverParams} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static ZDICTFastCoverParams malloc() {
        return new ZDICTFastCoverParams(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code ZDICTFastCoverParams} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static ZDICTFastCoverParams calloc() {
        return new ZDICTFastCoverParams(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code ZDICTFastCoverParams} instance allocated with {@link BufferUtils}. */
    public static ZDICTFastCoverParams create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new ZDICTFastCoverParams(memAddress(container), container);
    }

    /** Returns a new {@code ZDICTFastCoverParams} instance for the specified memory address. */
    public static ZDICTFastCoverParams create(long address) {
        return new ZDICTFastCoverParams(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable ZDICTFastCoverParams createSafe(long address) {
        return address == NULL ? null : new ZDICTFastCoverParams(address, null);
    }

    /**
     * Returns a new {@link ZDICTFastCoverParams.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static ZDICTFastCoverParams.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link ZDICTFastCoverParams.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static ZDICTFastCoverParams.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link ZDICTFastCoverParams.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static ZDICTFastCoverParams.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link ZDICTFastCoverParams.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static ZDICTFastCoverParams.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static ZDICTFastCoverParams.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code ZDICTFastCoverParams} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static ZDICTFastCoverParams malloc(MemoryStack stack) {
        return new ZDICTFastCoverParams(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code ZDICTFastCoverParams} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static ZDICTFastCoverParams calloc(MemoryStack stack) {
        return new ZDICTFastCoverParams(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link ZDICTFastCoverParams.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static ZDICTFastCoverParams.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link ZDICTFastCoverParams.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static ZDICTFastCoverParams.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #k() k}. */
    public static int nk(long struct) { return memGetInt(struct + ZDICTFastCoverParams.K); }
    /** Unsafe version of {@link #d() d}. */
    public static int nd(long struct) { return memGetInt(struct + ZDICTFastCoverParams.D); }
    /** Unsafe version of {@link #f() f}. */
    public static int nf(long struct) { return memGetInt(struct + ZDICTFastCoverParams.F); }
    /** Unsafe version of {@link #steps() steps}. */
    public static int nsteps(long struct) { return memGetInt(struct + ZDICTFastCoverParams.STEPS); }
    /** Unsafe version of {@link #nbThreads() nbThreads}. */
    public static int nnbThreads(long struct) { return memGetInt(struct + ZDICTFastCoverParams.NBTHREADS); }
    /** Unsafe version of {@link #splitPoint() splitPoint}. */
    public static double nsplitPoint(long struct) { return memGetDouble(struct + ZDICTFastCoverParams.SPLITPOINT); }
    /** Unsafe version of {@link #accel() accel}. */
    public static int naccel(long struct) { return memGetInt(struct + ZDICTFastCoverParams.ACCEL); }
    /** Unsafe version of {@link #shrinkDict() shrinkDict}. */
    public static int nshrinkDict(long struct) { return memGetInt(struct + ZDICTFastCoverParams.SHRINKDICT); }
    /** Unsafe version of {@link #shrinkDictMaxRegression() shrinkDictMaxRegression}. */
    public static int nshrinkDictMaxRegression(long struct) { return memGetInt(struct + ZDICTFastCoverParams.SHRINKDICTMAXREGRESSION); }
    /** Unsafe version of {@link #zParams() zParams}. */
    public static ZDICTParams nzParams(long struct) { return ZDICTParams.create(struct + ZDICTFastCoverParams.ZPARAMS); }

    /** Unsafe version of {@link #k(int) k}. */
    public static void nk(long struct, int value) { memPutInt(struct + ZDICTFastCoverParams.K, value); }
    /** Unsafe version of {@link #d(int) d}. */
    public static void nd(long struct, int value) { memPutInt(struct + ZDICTFastCoverParams.D, value); }
    /** Unsafe version of {@link #f(int) f}. */
    public static void nf(long struct, int value) { memPutInt(struct + ZDICTFastCoverParams.F, value); }
    /** Unsafe version of {@link #steps(int) steps}. */
    public static void nsteps(long struct, int value) { memPutInt(struct + ZDICTFastCoverParams.STEPS, value); }
    /** Unsafe version of {@link #nbThreads(int) nbThreads}. */
    public static void nnbThreads(long struct, int value) { memPutInt(struct + ZDICTFastCoverParams.NBTHREADS, value); }
    /** Unsafe version of {@link #splitPoint(double) splitPoint}. */
    public static void nsplitPoint(long struct, double value) { memPutDouble(struct + ZDICTFastCoverParams.SPLITPOINT, value); }
    /** Unsafe version of {@link #accel(int) accel}. */
    public static void naccel(long struct, int value) { memPutInt(struct + ZDICTFastCoverParams.ACCEL, value); }
    /** Unsafe version of {@link #shrinkDict(int) shrinkDict}. */
    public static void nshrinkDict(long struct, int value) { memPutInt(struct + ZDICTFastCoverParams.SHRINKDICT, value); }
    /** Unsafe version of {@link #shrinkDictMaxRegression(int) shrinkDictMaxRegression}. */
    public static void nshrinkDictMaxRegression(long struct, int value) { memPutInt(struct + ZDICTFastCoverParams.SHRINKDICTMAXREGRESSION, value); }
    /** Unsafe version of {@link #zParams(ZDICTParams) zParams}. */
    public static void nzParams(long struct, ZDICTParams value) { memCopy(value.address(), struct + ZDICTFastCoverParams.ZPARAMS, ZDICTParams.SIZEOF); }

    // -----------------------------------

    /** An array of {@link ZDICTFastCoverParams} structs. */
    public static class Buffer extends StructBuffer<ZDICTFastCoverParams, Buffer> implements NativeResource {

        private static final ZDICTFastCoverParams ELEMENT_FACTORY = ZDICTFastCoverParams.create(-1L);

        /**
         * Creates a new {@code ZDICTFastCoverParams.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link ZDICTFastCoverParams#SIZEOF}, and its mark will be undefined.</p>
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
        protected ZDICTFastCoverParams getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code k} field. */
        public @NativeType("unsigned") int k() { return ZDICTFastCoverParams.nk(address()); }
        /** @return the value of the {@code d} field. */
        public @NativeType("unsigned") int d() { return ZDICTFastCoverParams.nd(address()); }
        /** @return the value of the {@code f} field. */
        public @NativeType("unsigned") int f() { return ZDICTFastCoverParams.nf(address()); }
        /** @return the value of the {@code steps} field. */
        public @NativeType("unsigned") int steps() { return ZDICTFastCoverParams.nsteps(address()); }
        /** @return the value of the {@code nbThreads} field. */
        public @NativeType("unsigned") int nbThreads() { return ZDICTFastCoverParams.nnbThreads(address()); }
        /** @return the value of the {@code splitPoint} field. */
        public double splitPoint() { return ZDICTFastCoverParams.nsplitPoint(address()); }
        /** @return the value of the {@code accel} field. */
        public @NativeType("unsigned") int accel() { return ZDICTFastCoverParams.naccel(address()); }
        /** @return the value of the {@code shrinkDict} field. */
        public @NativeType("unsigned") int shrinkDict() { return ZDICTFastCoverParams.nshrinkDict(address()); }
        /** @return the value of the {@code shrinkDictMaxRegression} field. */
        public @NativeType("unsigned") int shrinkDictMaxRegression() { return ZDICTFastCoverParams.nshrinkDictMaxRegression(address()); }
        /** @return a {@link ZDICTParams} view of the {@code zParams} field. */
        public @NativeType("ZDICT_params_t") ZDICTParams zParams() { return ZDICTFastCoverParams.nzParams(address()); }

        /** Sets the specified value to the {@code k} field. */
        public ZDICTFastCoverParams.Buffer k(@NativeType("unsigned") int value) { ZDICTFastCoverParams.nk(address(), value); return this; }
        /** Sets the specified value to the {@code d} field. */
        public ZDICTFastCoverParams.Buffer d(@NativeType("unsigned") int value) { ZDICTFastCoverParams.nd(address(), value); return this; }
        /** Sets the specified value to the {@code f} field. */
        public ZDICTFastCoverParams.Buffer f(@NativeType("unsigned") int value) { ZDICTFastCoverParams.nf(address(), value); return this; }
        /** Sets the specified value to the {@code steps} field. */
        public ZDICTFastCoverParams.Buffer steps(@NativeType("unsigned") int value) { ZDICTFastCoverParams.nsteps(address(), value); return this; }
        /** Sets the specified value to the {@code nbThreads} field. */
        public ZDICTFastCoverParams.Buffer nbThreads(@NativeType("unsigned") int value) { ZDICTFastCoverParams.nnbThreads(address(), value); return this; }
        /** Sets the specified value to the {@code splitPoint} field. */
        public ZDICTFastCoverParams.Buffer splitPoint(double value) { ZDICTFastCoverParams.nsplitPoint(address(), value); return this; }
        /** Sets the specified value to the {@code accel} field. */
        public ZDICTFastCoverParams.Buffer accel(@NativeType("unsigned") int value) { ZDICTFastCoverParams.naccel(address(), value); return this; }
        /** Sets the specified value to the {@code shrinkDict} field. */
        public ZDICTFastCoverParams.Buffer shrinkDict(@NativeType("unsigned") int value) { ZDICTFastCoverParams.nshrinkDict(address(), value); return this; }
        /** Sets the specified value to the {@code shrinkDictMaxRegression} field. */
        public ZDICTFastCoverParams.Buffer shrinkDictMaxRegression(@NativeType("unsigned") int value) { ZDICTFastCoverParams.nshrinkDictMaxRegression(address(), value); return this; }
        /** Copies the specified {@link ZDICTParams} to the {@code zParams} field. */
        public ZDICTFastCoverParams.Buffer zParams(@NativeType("ZDICT_params_t") ZDICTParams value) { ZDICTFastCoverParams.nzParams(address(), value); return this; }
        /** Passes the {@code zParams} field to the specified {@link java.util.function.Consumer Consumer}. */
        public ZDICTFastCoverParams.Buffer zParams(java.util.function.Consumer<ZDICTParams> consumer) { consumer.accept(zParams()); return this; }

    }

}