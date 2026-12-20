/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.bgfx;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;

/**
 * <pre>{@code
 * struct bgfx_callback_vtbl_t {
 *     void (* fatal) (bgfx_callback_interface_t * _this, char const * _filePath, uint16_t _line, bgfx_fatal_t _code, char const * _str);
 *     void (* trace_vargs) (bgfx_callback_interface_t * _this, char const * _filePath, uint16_t _line, char const * _format, va_list _argList);
 *     void (* profiler_begin) (bgfx_callback_interface_t * _this, char const * _name, uint32_t _abgr, char const * _filePath, uint16_t _line);
 *     void (* profiler_begin_literal) (bgfx_callback_interface_t * _this, char const * _name, uint32_t _abgr, char const * _filePath, uint16_t _line);
 *     void (* profiler_end) (bgfx_callback_interface_t * _this);
 *     uint32_t (* cache_read_size) (bgfx_callback_interface_t * _this, uint64_t _id);
 *     bool (* cache_read) (bgfx_callback_interface_t * _this, uint64_t _id, void * _data, uint32_t _size);
 *     void (* cache_write) (bgfx_callback_interface_t * _this, uint64_t _id, void const * _data, uint32_t _size);
 *     void (* screen_shot) (bgfx_callback_interface_t * _this, char const * _filePath, uint32_t _width, uint32_t _height, uint32_t _pitch, bgfx_texture_format_t _format, void const * _data, uint32_t _size, bool _yflip);
 *     void (* capture_begin) (bgfx_callback_interface_t * _this, uint32_t _width, uint32_t _height, uint32_t _pitch, bgfx_texture_format_t _format, bool _yflip);
 *     void (* capture_end) (bgfx_callback_interface_t * _this);
 *     void (* capture_frame) (bgfx_callback_interface_t * _this, void const * _data, uint32_t _size);
 *     void (* parallel_for) (bgfx_callback_interface_t * _this, uint32_t _num, uint32_t _grain, bgfx_job_fn_t _fn, void * _userData);
 * }}</pre>
 */
@NativeType("struct bgfx_callback_vtbl_t")
public class BGFXCallbackVtbl extends Struct<BGFXCallbackVtbl> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        FATAL,
        TRACE_VARGS,
        PROFILER_BEGIN,
        PROFILER_BEGIN_LITERAL,
        PROFILER_END,
        CACHE_READ_SIZE,
        CACHE_READ,
        CACHE_WRITE,
        SCREEN_SHOT,
        CAPTURE_BEGIN,
        CAPTURE_END,
        CAPTURE_FRAME,
        PARALLEL_FOR;

    static {
        java.util.Objects.requireNonNull(BGFXFatalCallback.$);
        java.util.Objects.requireNonNull(BGFXTraceVarArgsCallback.$);
        java.util.Objects.requireNonNull(BGFXProfilerBegin.$);
        java.util.Objects.requireNonNull(BGFXProfilerBeginLiteral.$);
        java.util.Objects.requireNonNull(BGFXProfilerEnd.$);
        java.util.Objects.requireNonNull(BGFXCacheReadSizeCallback.$);
        java.util.Objects.requireNonNull(BGFXCacheReadCallback.$);
        java.util.Objects.requireNonNull(BGFXCacheWriteCallback.$);
        java.util.Objects.requireNonNull(BGFXScreenShotCallback.$);
        java.util.Objects.requireNonNull(BGFXCaptureBeginCallback.$);
        java.util.Objects.requireNonNull(BGFXCaptureEndCallback.$);
        java.util.Objects.requireNonNull(BGFXCaptureFrameCallback.$);
        java.util.Objects.requireNonNull(BGFXParallelForCallback.$);

        var layout = __struct(
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        FATAL = layout.offsetof(0);
        TRACE_VARGS = layout.offsetof(1);
        PROFILER_BEGIN = layout.offsetof(2);
        PROFILER_BEGIN_LITERAL = layout.offsetof(3);
        PROFILER_END = layout.offsetof(4);
        CACHE_READ_SIZE = layout.offsetof(5);
        CACHE_READ = layout.offsetof(6);
        CACHE_WRITE = layout.offsetof(7);
        SCREEN_SHOT = layout.offsetof(8);
        CAPTURE_BEGIN = layout.offsetof(9);
        CAPTURE_END = layout.offsetof(10);
        CAPTURE_FRAME = layout.offsetof(11);
        PARALLEL_FOR = layout.offsetof(12);
    }

    protected BGFXCallbackVtbl(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected BGFXCallbackVtbl create(long address, @Nullable ByteBuffer container) {
        return new BGFXCallbackVtbl(address, container);
    }

    /**
     * Creates a {@code BGFXCallbackVtbl} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public BGFXCallbackVtbl(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code fatal} field. */
    public @NativeType("void (*) (bgfx_callback_interface_t *, char const *, uint16_t, bgfx_fatal_t, char const *)") BGFXFatalCallback fatal() { return nfatal(address()); }
    /** @return the value of the {@code trace_vargs} field. */
    public @NativeType("void (*) (bgfx_callback_interface_t *, char const *, uint16_t, char const *, va_list)") BGFXTraceVarArgsCallback trace_vargs() { return ntrace_vargs(address()); }
    /** @return the value of the {@code profiler_begin} field. */
    public @Nullable @NativeType("void (*) (bgfx_callback_interface_t *, char const *, uint32_t, char const *, uint16_t)") BGFXProfilerBegin profiler_begin() { return nprofiler_begin(address()); }
    /** @return the value of the {@code profiler_begin_literal} field. */
    public @Nullable @NativeType("void (*) (bgfx_callback_interface_t *, char const *, uint32_t, char const *, uint16_t)") BGFXProfilerBeginLiteral profiler_begin_literal() { return nprofiler_begin_literal(address()); }
    /** @return the value of the {@code profiler_end} field. */
    public @Nullable @NativeType("void (*) (bgfx_callback_interface_t *)") BGFXProfilerEnd profiler_end() { return nprofiler_end(address()); }
    /** @return the value of the {@code cache_read_size} field. */
    public @Nullable @NativeType("uint32_t (*) (bgfx_callback_interface_t *, uint64_t)") BGFXCacheReadSizeCallback cache_read_size() { return ncache_read_size(address()); }
    /** @return the value of the {@code cache_read} field. */
    public @Nullable @NativeType("bool (*) (bgfx_callback_interface_t *, uint64_t, void *, uint32_t)") BGFXCacheReadCallback cache_read() { return ncache_read(address()); }
    /** @return the value of the {@code cache_write} field. */
    public @Nullable @NativeType("void (*) (bgfx_callback_interface_t *, uint64_t, void const *, uint32_t)") BGFXCacheWriteCallback cache_write() { return ncache_write(address()); }
    /** @return the value of the {@code screen_shot} field. */
    public @NativeType("void (*) (bgfx_callback_interface_t *, char const *, uint32_t, uint32_t, uint32_t, bgfx_texture_format_t, void const *, uint32_t, bool)") BGFXScreenShotCallback screen_shot() { return nscreen_shot(address()); }
    /** @return the value of the {@code capture_begin} field. */
    public @Nullable @NativeType("void (*) (bgfx_callback_interface_t *, uint32_t, uint32_t, uint32_t, bgfx_texture_format_t, bool)") BGFXCaptureBeginCallback capture_begin() { return ncapture_begin(address()); }
    /** @return the value of the {@code capture_end} field. */
    public @Nullable @NativeType("void (*) (bgfx_callback_interface_t *)") BGFXCaptureEndCallback capture_end() { return ncapture_end(address()); }
    /** @return the value of the {@code capture_frame} field. */
    public @Nullable @NativeType("void (*) (bgfx_callback_interface_t *, void const *, uint32_t)") BGFXCaptureFrameCallback capture_frame() { return ncapture_frame(address()); }
    /** @return the value of the {@code parallel_for} field. */
    public @Nullable @NativeType("void (*) (bgfx_callback_interface_t *, uint32_t, uint32_t, bgfx_job_fn_t, void *)") BGFXParallelForCallback parallel_for() { return nparallel_for(address()); }

    /** Sets the specified value to the {@code fatal} field. */
    public BGFXCallbackVtbl fatal(@NativeType("void (*) (bgfx_callback_interface_t *, char const *, uint16_t, bgfx_fatal_t, char const *)") BGFXFatalCallback value) { nfatal(address(), value); return this; }
    /** Sets the specified value to the {@code trace_vargs} field. */
    public BGFXCallbackVtbl trace_vargs(@NativeType("void (*) (bgfx_callback_interface_t *, char const *, uint16_t, char const *, va_list)") BGFXTraceVarArgsCallback value) { ntrace_vargs(address(), value); return this; }
    /** Sets the specified value to the {@code profiler_begin} field. */
    public BGFXCallbackVtbl profiler_begin(@Nullable @NativeType("void (*) (bgfx_callback_interface_t *, char const *, uint32_t, char const *, uint16_t)") BGFXProfilerBegin value) { nprofiler_begin(address(), value); return this; }
    /** Sets the specified value to the {@code profiler_begin_literal} field. */
    public BGFXCallbackVtbl profiler_begin_literal(@Nullable @NativeType("void (*) (bgfx_callback_interface_t *, char const *, uint32_t, char const *, uint16_t)") BGFXProfilerBeginLiteral value) { nprofiler_begin_literal(address(), value); return this; }
    /** Sets the specified value to the {@code profiler_end} field. */
    public BGFXCallbackVtbl profiler_end(@Nullable @NativeType("void (*) (bgfx_callback_interface_t *)") BGFXProfilerEnd value) { nprofiler_end(address(), value); return this; }
    /** Sets the specified value to the {@code cache_read_size} field. */
    public BGFXCallbackVtbl cache_read_size(@Nullable @NativeType("uint32_t (*) (bgfx_callback_interface_t *, uint64_t)") BGFXCacheReadSizeCallback value) { ncache_read_size(address(), value); return this; }
    /** Sets the specified value to the {@code cache_read} field. */
    public BGFXCallbackVtbl cache_read(@Nullable @NativeType("bool (*) (bgfx_callback_interface_t *, uint64_t, void *, uint32_t)") BGFXCacheReadCallback value) { ncache_read(address(), value); return this; }
    /** Sets the specified value to the {@code cache_write} field. */
    public BGFXCallbackVtbl cache_write(@Nullable @NativeType("void (*) (bgfx_callback_interface_t *, uint64_t, void const *, uint32_t)") BGFXCacheWriteCallback value) { ncache_write(address(), value); return this; }
    /** Sets the specified value to the {@code screen_shot} field. */
    public BGFXCallbackVtbl screen_shot(@NativeType("void (*) (bgfx_callback_interface_t *, char const *, uint32_t, uint32_t, uint32_t, bgfx_texture_format_t, void const *, uint32_t, bool)") BGFXScreenShotCallback value) { nscreen_shot(address(), value); return this; }
    /** Sets the specified value to the {@code capture_begin} field. */
    public BGFXCallbackVtbl capture_begin(@Nullable @NativeType("void (*) (bgfx_callback_interface_t *, uint32_t, uint32_t, uint32_t, bgfx_texture_format_t, bool)") BGFXCaptureBeginCallback value) { ncapture_begin(address(), value); return this; }
    /** Sets the specified value to the {@code capture_end} field. */
    public BGFXCallbackVtbl capture_end(@Nullable @NativeType("void (*) (bgfx_callback_interface_t *)") BGFXCaptureEndCallback value) { ncapture_end(address(), value); return this; }
    /** Sets the specified value to the {@code capture_frame} field. */
    public BGFXCallbackVtbl capture_frame(@Nullable @NativeType("void (*) (bgfx_callback_interface_t *, void const *, uint32_t)") BGFXCaptureFrameCallback value) { ncapture_frame(address(), value); return this; }
    /** Sets the specified value to the {@code parallel_for} field. */
    public BGFXCallbackVtbl parallel_for(@Nullable @NativeType("void (*) (bgfx_callback_interface_t *, uint32_t, uint32_t, bgfx_job_fn_t, void *)") BGFXParallelForCallback value) { nparallel_for(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public BGFXCallbackVtbl set(
        BGFXFatalCallback fatal,
        BGFXTraceVarArgsCallback trace_vargs,
        @Nullable BGFXProfilerBegin profiler_begin,
        @Nullable BGFXProfilerBeginLiteral profiler_begin_literal,
        @Nullable BGFXProfilerEnd profiler_end,
        @Nullable BGFXCacheReadSizeCallback cache_read_size,
        @Nullable BGFXCacheReadCallback cache_read,
        @Nullable BGFXCacheWriteCallback cache_write,
        BGFXScreenShotCallback screen_shot,
        @Nullable BGFXCaptureBeginCallback capture_begin,
        @Nullable BGFXCaptureEndCallback capture_end,
        @Nullable BGFXCaptureFrameCallback capture_frame,
        @Nullable BGFXParallelForCallback parallel_for
    ) {
        fatal(fatal);
        trace_vargs(trace_vargs);
        profiler_begin(profiler_begin);
        profiler_begin_literal(profiler_begin_literal);
        profiler_end(profiler_end);
        cache_read_size(cache_read_size);
        cache_read(cache_read);
        cache_write(cache_write);
        screen_shot(screen_shot);
        capture_begin(capture_begin);
        capture_end(capture_end);
        capture_frame(capture_frame);
        parallel_for(parallel_for);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public BGFXCallbackVtbl set(BGFXCallbackVtbl src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code BGFXCallbackVtbl} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static BGFXCallbackVtbl malloc() {
        return new BGFXCallbackVtbl(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code BGFXCallbackVtbl} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static BGFXCallbackVtbl calloc() {
        return new BGFXCallbackVtbl(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code BGFXCallbackVtbl} instance allocated with {@link BufferUtils}. */
    public static BGFXCallbackVtbl create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new BGFXCallbackVtbl(memAddress(container), container);
    }

    /** Returns a new {@code BGFXCallbackVtbl} instance for the specified memory address. */
    public static BGFXCallbackVtbl create(long address) {
        return new BGFXCallbackVtbl(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable BGFXCallbackVtbl createSafe(long address) {
        return address == NULL ? null : new BGFXCallbackVtbl(address, null);
    }

    /**
     * Returns a new {@code BGFXCallbackVtbl} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static BGFXCallbackVtbl malloc(MemoryStack stack) {
        return new BGFXCallbackVtbl(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code BGFXCallbackVtbl} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static BGFXCallbackVtbl calloc(MemoryStack stack) {
        return new BGFXCallbackVtbl(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    // -----------------------------------

    /** Unsafe version of {@link #fatal() fatal}. */
    public static BGFXFatalCallback nfatal(long struct) { return BGFXFatalCallback.create(memGetAddress(struct + BGFXCallbackVtbl.FATAL)); }
    /** Unsafe version of {@link #trace_vargs() trace_vargs}. */
    public static BGFXTraceVarArgsCallback ntrace_vargs(long struct) { return BGFXTraceVarArgsCallback.create(memGetAddress(struct + BGFXCallbackVtbl.TRACE_VARGS)); }
    /** Unsafe version of {@link #profiler_begin() profiler_begin}. */
    public static @Nullable BGFXProfilerBegin nprofiler_begin(long struct) { return BGFXProfilerBegin.createSafe(memGetAddress(struct + BGFXCallbackVtbl.PROFILER_BEGIN)); }
    /** Unsafe version of {@link #profiler_begin_literal() profiler_begin_literal}. */
    public static @Nullable BGFXProfilerBeginLiteral nprofiler_begin_literal(long struct) { return BGFXProfilerBeginLiteral.createSafe(memGetAddress(struct + BGFXCallbackVtbl.PROFILER_BEGIN_LITERAL)); }
    /** Unsafe version of {@link #profiler_end() profiler_end}. */
    public static @Nullable BGFXProfilerEnd nprofiler_end(long struct) { return BGFXProfilerEnd.createSafe(memGetAddress(struct + BGFXCallbackVtbl.PROFILER_END)); }
    /** Unsafe version of {@link #cache_read_size() cache_read_size}. */
    public static @Nullable BGFXCacheReadSizeCallback ncache_read_size(long struct) { return BGFXCacheReadSizeCallback.createSafe(memGetAddress(struct + BGFXCallbackVtbl.CACHE_READ_SIZE)); }
    /** Unsafe version of {@link #cache_read() cache_read}. */
    public static @Nullable BGFXCacheReadCallback ncache_read(long struct) { return BGFXCacheReadCallback.createSafe(memGetAddress(struct + BGFXCallbackVtbl.CACHE_READ)); }
    /** Unsafe version of {@link #cache_write() cache_write}. */
    public static @Nullable BGFXCacheWriteCallback ncache_write(long struct) { return BGFXCacheWriteCallback.createSafe(memGetAddress(struct + BGFXCallbackVtbl.CACHE_WRITE)); }
    /** Unsafe version of {@link #screen_shot() screen_shot}. */
    public static BGFXScreenShotCallback nscreen_shot(long struct) { return BGFXScreenShotCallback.create(memGetAddress(struct + BGFXCallbackVtbl.SCREEN_SHOT)); }
    /** Unsafe version of {@link #capture_begin() capture_begin}. */
    public static @Nullable BGFXCaptureBeginCallback ncapture_begin(long struct) { return BGFXCaptureBeginCallback.createSafe(memGetAddress(struct + BGFXCallbackVtbl.CAPTURE_BEGIN)); }
    /** Unsafe version of {@link #capture_end() capture_end}. */
    public static @Nullable BGFXCaptureEndCallback ncapture_end(long struct) { return BGFXCaptureEndCallback.createSafe(memGetAddress(struct + BGFXCallbackVtbl.CAPTURE_END)); }
    /** Unsafe version of {@link #capture_frame() capture_frame}. */
    public static @Nullable BGFXCaptureFrameCallback ncapture_frame(long struct) { return BGFXCaptureFrameCallback.createSafe(memGetAddress(struct + BGFXCallbackVtbl.CAPTURE_FRAME)); }
    /** Unsafe version of {@link #parallel_for() parallel_for}. */
    public static @Nullable BGFXParallelForCallback nparallel_for(long struct) { return BGFXParallelForCallback.createSafe(memGetAddress(struct + BGFXCallbackVtbl.PARALLEL_FOR)); }

    /** Unsafe version of {@link #fatal(BGFXFatalCallback) fatal}. */
    public static void nfatal(long struct, BGFXFatalCallback value) { memPutAddress(struct + BGFXCallbackVtbl.FATAL, value.address()); }
    /** Unsafe version of {@link #trace_vargs(BGFXTraceVarArgsCallback) trace_vargs}. */
    public static void ntrace_vargs(long struct, BGFXTraceVarArgsCallback value) { memPutAddress(struct + BGFXCallbackVtbl.TRACE_VARGS, value.address()); }
    /** Unsafe version of {@link #profiler_begin(BGFXProfilerBegin) profiler_begin}. */
    public static void nprofiler_begin(long struct, @Nullable BGFXProfilerBegin value) { memPutAddress(struct + BGFXCallbackVtbl.PROFILER_BEGIN, memAddressSafe(value)); }
    /** Unsafe version of {@link #profiler_begin_literal(BGFXProfilerBeginLiteral) profiler_begin_literal}. */
    public static void nprofiler_begin_literal(long struct, @Nullable BGFXProfilerBeginLiteral value) { memPutAddress(struct + BGFXCallbackVtbl.PROFILER_BEGIN_LITERAL, memAddressSafe(value)); }
    /** Unsafe version of {@link #profiler_end(BGFXProfilerEnd) profiler_end}. */
    public static void nprofiler_end(long struct, @Nullable BGFXProfilerEnd value) { memPutAddress(struct + BGFXCallbackVtbl.PROFILER_END, memAddressSafe(value)); }
    /** Unsafe version of {@link #cache_read_size(BGFXCacheReadSizeCallback) cache_read_size}. */
    public static void ncache_read_size(long struct, @Nullable BGFXCacheReadSizeCallback value) { memPutAddress(struct + BGFXCallbackVtbl.CACHE_READ_SIZE, memAddressSafe(value)); }
    /** Unsafe version of {@link #cache_read(BGFXCacheReadCallback) cache_read}. */
    public static void ncache_read(long struct, @Nullable BGFXCacheReadCallback value) { memPutAddress(struct + BGFXCallbackVtbl.CACHE_READ, memAddressSafe(value)); }
    /** Unsafe version of {@link #cache_write(BGFXCacheWriteCallback) cache_write}. */
    public static void ncache_write(long struct, @Nullable BGFXCacheWriteCallback value) { memPutAddress(struct + BGFXCallbackVtbl.CACHE_WRITE, memAddressSafe(value)); }
    /** Unsafe version of {@link #screen_shot(BGFXScreenShotCallback) screen_shot}. */
    public static void nscreen_shot(long struct, BGFXScreenShotCallback value) { memPutAddress(struct + BGFXCallbackVtbl.SCREEN_SHOT, value.address()); }
    /** Unsafe version of {@link #capture_begin(BGFXCaptureBeginCallback) capture_begin}. */
    public static void ncapture_begin(long struct, @Nullable BGFXCaptureBeginCallback value) { memPutAddress(struct + BGFXCallbackVtbl.CAPTURE_BEGIN, memAddressSafe(value)); }
    /** Unsafe version of {@link #capture_end(BGFXCaptureEndCallback) capture_end}. */
    public static void ncapture_end(long struct, @Nullable BGFXCaptureEndCallback value) { memPutAddress(struct + BGFXCallbackVtbl.CAPTURE_END, memAddressSafe(value)); }
    /** Unsafe version of {@link #capture_frame(BGFXCaptureFrameCallback) capture_frame}. */
    public static void ncapture_frame(long struct, @Nullable BGFXCaptureFrameCallback value) { memPutAddress(struct + BGFXCallbackVtbl.CAPTURE_FRAME, memAddressSafe(value)); }
    /** Unsafe version of {@link #parallel_for(BGFXParallelForCallback) parallel_for}. */
    public static void nparallel_for(long struct, @Nullable BGFXParallelForCallback value) { memPutAddress(struct + BGFXCallbackVtbl.PARALLEL_FOR, memAddressSafe(value)); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + BGFXCallbackVtbl.FATAL));
        check(memGetAddress(struct + BGFXCallbackVtbl.TRACE_VARGS));
        check(memGetAddress(struct + BGFXCallbackVtbl.SCREEN_SHOT));
    }

}