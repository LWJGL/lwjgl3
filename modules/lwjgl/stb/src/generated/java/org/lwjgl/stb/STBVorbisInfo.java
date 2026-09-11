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
 * struct stb_vorbis_info {
 *     unsigned int sample_rate;
 *     int channels;
 *     unsigned int setup_memory_required;
 *     unsigned int setup_temp_memory_required;
 *     unsigned int temp_memory_required;
 *     int max_frame_size;
 * }}</pre>
 */
@NativeType("struct stb_vorbis_info")
public class STBVorbisInfo extends Struct<STBVorbisInfo> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        SAMPLE_RATE,
        CHANNELS,
        SETUP_MEMORY_REQUIRED,
        SETUP_TEMP_MEMORY_REQUIRED,
        TEMP_MEMORY_REQUIRED,
        MAX_FRAME_SIZE;

    static {
        var layout = __struct(
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        SAMPLE_RATE = layout.offsetof(0);
        CHANNELS = layout.offsetof(1);
        SETUP_MEMORY_REQUIRED = layout.offsetof(2);
        SETUP_TEMP_MEMORY_REQUIRED = layout.offsetof(3);
        TEMP_MEMORY_REQUIRED = layout.offsetof(4);
        MAX_FRAME_SIZE = layout.offsetof(5);
    }

    /** Native layout model for by-value calls. */
    public interface FFM {}

    /** The FFM binder for this struct. */
    public static final StructBinder<FFM> $ = ffmStruct(FFM.class, STB.LazyInit.BINDER_CONFIG)
        .m("sample_rate", uint32_t)
        .m("channels", int32_t)
        .m("setup_memory_required", uint32_t)
        .m("setup_temp_memory_required", uint32_t)
        .m("temp_memory_required", uint32_t)
        .m("max_frame_size", int32_t)
        .build();

    protected STBVorbisInfo(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected STBVorbisInfo create(long address, @Nullable ByteBuffer container) {
        return new STBVorbisInfo(address, container);
    }

    /**
     * Creates a {@code STBVorbisInfo} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public STBVorbisInfo(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code sample_rate} field. */
    public @NativeType("unsigned int") int sample_rate() { return nsample_rate(address()); }
    /** @return the value of the {@code channels} field. */
    public int channels() { return nchannels(address()); }
    /** @return the value of the {@code setup_memory_required} field. */
    public @NativeType("unsigned int") int setup_memory_required() { return nsetup_memory_required(address()); }
    /** @return the value of the {@code setup_temp_memory_required} field. */
    public @NativeType("unsigned int") int setup_temp_memory_required() { return nsetup_temp_memory_required(address()); }
    /** @return the value of the {@code temp_memory_required} field. */
    public @NativeType("unsigned int") int temp_memory_required() { return ntemp_memory_required(address()); }
    /** @return the value of the {@code max_frame_size} field. */
    public int max_frame_size() { return nmax_frame_size(address()); }

    // -----------------------------------

    /** Returns a new {@code STBVorbisInfo} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static STBVorbisInfo malloc() {
        return new STBVorbisInfo(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code STBVorbisInfo} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static STBVorbisInfo calloc() {
        return new STBVorbisInfo(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code STBVorbisInfo} instance allocated with {@link BufferUtils}. */
    public static STBVorbisInfo create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new STBVorbisInfo(memAddress(container), container);
    }

    /** Returns a new {@code STBVorbisInfo} instance for the specified memory address. */
    public static STBVorbisInfo create(long address) {
        return new STBVorbisInfo(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable STBVorbisInfo createSafe(long address) {
        return address == NULL ? null : new STBVorbisInfo(address, null);
    }

    /**
     * Returns a new {@link STBVorbisInfo.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static STBVorbisInfo.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link STBVorbisInfo.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static STBVorbisInfo.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link STBVorbisInfo.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static STBVorbisInfo.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link STBVorbisInfo.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static STBVorbisInfo.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static STBVorbisInfo.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code STBVorbisInfo} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static STBVorbisInfo malloc(MemoryStack stack) {
        return new STBVorbisInfo(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code STBVorbisInfo} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static STBVorbisInfo calloc(MemoryStack stack) {
        return new STBVorbisInfo(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link STBVorbisInfo.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static STBVorbisInfo.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link STBVorbisInfo.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static STBVorbisInfo.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #sample_rate() sample_rate}. */
    public static int nsample_rate(long struct) { return memGetInt(struct + STBVorbisInfo.SAMPLE_RATE); }
    /** Unsafe version of {@link #channels() channels}. */
    public static int nchannels(long struct) { return memGetInt(struct + STBVorbisInfo.CHANNELS); }
    /** Unsafe version of {@link #setup_memory_required() setup_memory_required}. */
    public static int nsetup_memory_required(long struct) { return memGetInt(struct + STBVorbisInfo.SETUP_MEMORY_REQUIRED); }
    /** Unsafe version of {@link #setup_temp_memory_required() setup_temp_memory_required}. */
    public static int nsetup_temp_memory_required(long struct) { return memGetInt(struct + STBVorbisInfo.SETUP_TEMP_MEMORY_REQUIRED); }
    /** Unsafe version of {@link #temp_memory_required() temp_memory_required}. */
    public static int ntemp_memory_required(long struct) { return memGetInt(struct + STBVorbisInfo.TEMP_MEMORY_REQUIRED); }
    /** Unsafe version of {@link #max_frame_size() max_frame_size}. */
    public static int nmax_frame_size(long struct) { return memGetInt(struct + STBVorbisInfo.MAX_FRAME_SIZE); }

    // -----------------------------------

    /** An array of {@link STBVorbisInfo} structs. */
    public static class Buffer extends StructBuffer<STBVorbisInfo, Buffer> implements NativeResource {

        private static final STBVorbisInfo ELEMENT_FACTORY = STBVorbisInfo.create(-1L);

        /**
         * Creates a new {@code STBVorbisInfo.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link STBVorbisInfo#SIZEOF}, and its mark will be undefined.</p>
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
        protected STBVorbisInfo getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code sample_rate} field. */
        public @NativeType("unsigned int") int sample_rate() { return STBVorbisInfo.nsample_rate(address()); }
        /** @return the value of the {@code channels} field. */
        public int channels() { return STBVorbisInfo.nchannels(address()); }
        /** @return the value of the {@code setup_memory_required} field. */
        public @NativeType("unsigned int") int setup_memory_required() { return STBVorbisInfo.nsetup_memory_required(address()); }
        /** @return the value of the {@code setup_temp_memory_required} field. */
        public @NativeType("unsigned int") int setup_temp_memory_required() { return STBVorbisInfo.nsetup_temp_memory_required(address()); }
        /** @return the value of the {@code temp_memory_required} field. */
        public @NativeType("unsigned int") int temp_memory_required() { return STBVorbisInfo.ntemp_memory_required(address()); }
        /** @return the value of the {@code max_frame_size} field. */
        public int max_frame_size() { return STBVorbisInfo.nmax_frame_size(address()); }

    }

}