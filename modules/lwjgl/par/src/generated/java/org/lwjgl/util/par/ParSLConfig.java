/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.par;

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
 * struct parsl_config {
 *     float thickness;
 *     uint32_t flags;
 *     int u_mode;
 *     float curves_max_flatness;
 *     float streamlines_seed_spacing;
 *     {@link ParSLViewport parsl_viewport} streamlines_seed_viewport;
 *     float miter_limit;
 * }</code></pre>
 */
@NativeType("struct parsl_config")
public class ParSLConfig extends Struct<ParSLConfig> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        THICKNESS,
        FLAGS,
        U_MODE,
        CURVES_MAX_FLATNESS,
        STREAMLINES_SEED_SPACING,
        STREAMLINES_SEED_VIEWPORT,
        MITER_LIMIT;

    static {
        ParSLViewport.createSafe(NULL);

        var layout = __struct(
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(ParSLViewport.SIZEOF, ParSLViewport.ALIGNOF),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        THICKNESS = layout.offsetof(0);
        FLAGS = layout.offsetof(1);
        U_MODE = layout.offsetof(2);
        CURVES_MAX_FLATNESS = layout.offsetof(3);
        STREAMLINES_SEED_SPACING = layout.offsetof(4);
        STREAMLINES_SEED_VIEWPORT = layout.offsetof(5);
        MITER_LIMIT = layout.offsetof(6);
    }

    /** Native layout model for by-value calls. */
    public interface FFM {}

    /** The FFM binder for this struct. */
    public static final StructBinder<FFM> $ = ffmStruct(FFM.class, ParShapes.LazyInit.BINDER_CONFIG)
        .m("thickness", float32)
        .m("flags", uint32_t)
        .m("u_mode", int32_t)
        .m("curves_max_flatness", float32)
        .m("streamlines_seed_spacing", float32)
        .m("streamlines_seed_viewport", ParSLViewport.$)
        .m("miter_limit", float32)
        .build();

    protected ParSLConfig(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected ParSLConfig create(long address, @Nullable ByteBuffer container) {
        return new ParSLConfig(address, container);
    }

    /**
     * Creates a {@code ParSLConfig} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public ParSLConfig(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code thickness} field. */
    public float thickness() { return nthickness(address()); }
    /** @return the value of the {@code flags} field. */
    public @NativeType("uint32_t") int flags() { return nflags(address()); }
    /** @return the value of the {@code u_mode} field. */
    public int u_mode() { return nu_mode(address()); }
    /** @return the value of the {@code curves_max_flatness} field. */
    public float curves_max_flatness() { return ncurves_max_flatness(address()); }
    /** @return the value of the {@code streamlines_seed_spacing} field. */
    public float streamlines_seed_spacing() { return nstreamlines_seed_spacing(address()); }
    /** @return a {@link ParSLViewport} view of the {@code streamlines_seed_viewport} field. */
    public @NativeType("parsl_viewport") ParSLViewport streamlines_seed_viewport() { return nstreamlines_seed_viewport(address()); }
    /** @return the value of the {@code miter_limit} field. */
    public float miter_limit() { return nmiter_limit(address()); }

    /** Sets the specified value to the {@code thickness} field. */
    public ParSLConfig thickness(float value) { nthickness(address(), value); return this; }
    /** Sets the specified value to the {@code flags} field. */
    public ParSLConfig flags(@NativeType("uint32_t") int value) { nflags(address(), value); return this; }
    /** Sets the specified value to the {@code u_mode} field. */
    public ParSLConfig u_mode(int value) { nu_mode(address(), value); return this; }
    /** Sets the specified value to the {@code curves_max_flatness} field. */
    public ParSLConfig curves_max_flatness(float value) { ncurves_max_flatness(address(), value); return this; }
    /** Sets the specified value to the {@code streamlines_seed_spacing} field. */
    public ParSLConfig streamlines_seed_spacing(float value) { nstreamlines_seed_spacing(address(), value); return this; }
    /** Copies the specified {@link ParSLViewport} to the {@code streamlines_seed_viewport} field. */
    public ParSLConfig streamlines_seed_viewport(@NativeType("parsl_viewport") ParSLViewport value) { nstreamlines_seed_viewport(address(), value); return this; }
    /** Passes the {@code streamlines_seed_viewport} field to the specified {@link java.util.function.Consumer Consumer}. */
    public ParSLConfig streamlines_seed_viewport(java.util.function.Consumer<ParSLViewport> consumer) { consumer.accept(streamlines_seed_viewport()); return this; }
    /** Sets the specified value to the {@code miter_limit} field. */
    public ParSLConfig miter_limit(float value) { nmiter_limit(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public ParSLConfig set(
        float thickness,
        int flags,
        int u_mode,
        float curves_max_flatness,
        float streamlines_seed_spacing,
        ParSLViewport streamlines_seed_viewport,
        float miter_limit
    ) {
        thickness(thickness);
        flags(flags);
        u_mode(u_mode);
        curves_max_flatness(curves_max_flatness);
        streamlines_seed_spacing(streamlines_seed_spacing);
        streamlines_seed_viewport(streamlines_seed_viewport);
        miter_limit(miter_limit);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public ParSLConfig set(ParSLConfig src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code ParSLConfig} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static ParSLConfig malloc() {
        return new ParSLConfig(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code ParSLConfig} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static ParSLConfig calloc() {
        return new ParSLConfig(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code ParSLConfig} instance allocated with {@link BufferUtils}. */
    public static ParSLConfig create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new ParSLConfig(memAddress(container), container);
    }

    /** Returns a new {@code ParSLConfig} instance for the specified memory address. */
    public static ParSLConfig create(long address) {
        return new ParSLConfig(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable ParSLConfig createSafe(long address) {
        return address == NULL ? null : new ParSLConfig(address, null);
    }

    /**
     * Returns a new {@link ParSLConfig.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static ParSLConfig.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link ParSLConfig.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static ParSLConfig.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link ParSLConfig.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static ParSLConfig.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link ParSLConfig.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static ParSLConfig.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static ParSLConfig.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code ParSLConfig} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static ParSLConfig malloc(MemoryStack stack) {
        return new ParSLConfig(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code ParSLConfig} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static ParSLConfig calloc(MemoryStack stack) {
        return new ParSLConfig(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link ParSLConfig.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static ParSLConfig.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link ParSLConfig.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static ParSLConfig.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #thickness() thickness}. */
    public static float nthickness(long struct) { return memGetFloat(struct + ParSLConfig.THICKNESS); }
    /** Unsafe version of {@link #flags() flags}. */
    public static int nflags(long struct) { return memGetInt(struct + ParSLConfig.FLAGS); }
    /** Unsafe version of {@link #u_mode() u_mode}. */
    public static int nu_mode(long struct) { return memGetInt(struct + ParSLConfig.U_MODE); }
    /** Unsafe version of {@link #curves_max_flatness() curves_max_flatness}. */
    public static float ncurves_max_flatness(long struct) { return memGetFloat(struct + ParSLConfig.CURVES_MAX_FLATNESS); }
    /** Unsafe version of {@link #streamlines_seed_spacing() streamlines_seed_spacing}. */
    public static float nstreamlines_seed_spacing(long struct) { return memGetFloat(struct + ParSLConfig.STREAMLINES_SEED_SPACING); }
    /** Unsafe version of {@link #streamlines_seed_viewport() streamlines_seed_viewport}. */
    public static ParSLViewport nstreamlines_seed_viewport(long struct) { return ParSLViewport.create(struct + ParSLConfig.STREAMLINES_SEED_VIEWPORT); }
    /** Unsafe version of {@link #miter_limit() miter_limit}. */
    public static float nmiter_limit(long struct) { return memGetFloat(struct + ParSLConfig.MITER_LIMIT); }

    /** Unsafe version of {@link #thickness(float) thickness}. */
    public static void nthickness(long struct, float value) { memPutFloat(struct + ParSLConfig.THICKNESS, value); }
    /** Unsafe version of {@link #flags(int) flags}. */
    public static void nflags(long struct, int value) { memPutInt(struct + ParSLConfig.FLAGS, value); }
    /** Unsafe version of {@link #u_mode(int) u_mode}. */
    public static void nu_mode(long struct, int value) { memPutInt(struct + ParSLConfig.U_MODE, value); }
    /** Unsafe version of {@link #curves_max_flatness(float) curves_max_flatness}. */
    public static void ncurves_max_flatness(long struct, float value) { memPutFloat(struct + ParSLConfig.CURVES_MAX_FLATNESS, value); }
    /** Unsafe version of {@link #streamlines_seed_spacing(float) streamlines_seed_spacing}. */
    public static void nstreamlines_seed_spacing(long struct, float value) { memPutFloat(struct + ParSLConfig.STREAMLINES_SEED_SPACING, value); }
    /** Unsafe version of {@link #streamlines_seed_viewport(ParSLViewport) streamlines_seed_viewport}. */
    public static void nstreamlines_seed_viewport(long struct, ParSLViewport value) { memCopy(value.address(), struct + ParSLConfig.STREAMLINES_SEED_VIEWPORT, ParSLViewport.SIZEOF); }
    /** Unsafe version of {@link #miter_limit(float) miter_limit}. */
    public static void nmiter_limit(long struct, float value) { memPutFloat(struct + ParSLConfig.MITER_LIMIT, value); }

    // -----------------------------------

    /** An array of {@link ParSLConfig} structs. */
    public static class Buffer extends StructBuffer<ParSLConfig, Buffer> implements NativeResource {

        private static final ParSLConfig ELEMENT_FACTORY = ParSLConfig.create(-1L);

        /**
         * Creates a new {@code ParSLConfig.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link ParSLConfig#SIZEOF}, and its mark will be undefined.</p>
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
        protected ParSLConfig getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code thickness} field. */
        public float thickness() { return ParSLConfig.nthickness(address()); }
        /** @return the value of the {@code flags} field. */
        public @NativeType("uint32_t") int flags() { return ParSLConfig.nflags(address()); }
        /** @return the value of the {@code u_mode} field. */
        public int u_mode() { return ParSLConfig.nu_mode(address()); }
        /** @return the value of the {@code curves_max_flatness} field. */
        public float curves_max_flatness() { return ParSLConfig.ncurves_max_flatness(address()); }
        /** @return the value of the {@code streamlines_seed_spacing} field. */
        public float streamlines_seed_spacing() { return ParSLConfig.nstreamlines_seed_spacing(address()); }
        /** @return a {@link ParSLViewport} view of the {@code streamlines_seed_viewport} field. */
        public @NativeType("parsl_viewport") ParSLViewport streamlines_seed_viewport() { return ParSLConfig.nstreamlines_seed_viewport(address()); }
        /** @return the value of the {@code miter_limit} field. */
        public float miter_limit() { return ParSLConfig.nmiter_limit(address()); }

        /** Sets the specified value to the {@code thickness} field. */
        public ParSLConfig.Buffer thickness(float value) { ParSLConfig.nthickness(address(), value); return this; }
        /** Sets the specified value to the {@code flags} field. */
        public ParSLConfig.Buffer flags(@NativeType("uint32_t") int value) { ParSLConfig.nflags(address(), value); return this; }
        /** Sets the specified value to the {@code u_mode} field. */
        public ParSLConfig.Buffer u_mode(int value) { ParSLConfig.nu_mode(address(), value); return this; }
        /** Sets the specified value to the {@code curves_max_flatness} field. */
        public ParSLConfig.Buffer curves_max_flatness(float value) { ParSLConfig.ncurves_max_flatness(address(), value); return this; }
        /** Sets the specified value to the {@code streamlines_seed_spacing} field. */
        public ParSLConfig.Buffer streamlines_seed_spacing(float value) { ParSLConfig.nstreamlines_seed_spacing(address(), value); return this; }
        /** Copies the specified {@link ParSLViewport} to the {@code streamlines_seed_viewport} field. */
        public ParSLConfig.Buffer streamlines_seed_viewport(@NativeType("parsl_viewport") ParSLViewport value) { ParSLConfig.nstreamlines_seed_viewport(address(), value); return this; }
        /** Passes the {@code streamlines_seed_viewport} field to the specified {@link java.util.function.Consumer Consumer}. */
        public ParSLConfig.Buffer streamlines_seed_viewport(java.util.function.Consumer<ParSLViewport> consumer) { consumer.accept(streamlines_seed_viewport()); return this; }
        /** Sets the specified value to the {@code miter_limit} field. */
        public ParSLConfig.Buffer miter_limit(float value) { ParSLConfig.nmiter_limit(address(), value); return this; }

    }

}