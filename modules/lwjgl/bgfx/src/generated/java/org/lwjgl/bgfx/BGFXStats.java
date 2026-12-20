/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.bgfx;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.system.*;

import static org.lwjgl.bgfx.BGFX.*;
import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;

/**
 * <pre><code>
 * struct bgfx_stats_t {
 *     int64_t cpuTimeFrame;
 *     int64_t cpuTimeBegin;
 *     int64_t cpuTimeEnd;
 *     int64_t cpuTimerFreq;
 *     int64_t gpuTimeBegin;
 *     int64_t gpuTimeEnd;
 *     int64_t gpuTimerFreq;
 *     int64_t waitRender;
 *     int64_t waitSubmit;
 *     int64_t latencySleep;
 *     int64_t latencyTotal;
 *     int64_t latencySimulation;
 *     int64_t latencyRenderSubmit;
 *     int64_t latencyPresent;
 *     int64_t latencyQueue;
 *     int64_t latencyGpu;
 *     uint32_t numDraw;
 *     uint32_t numCompute;
 *     uint32_t numBlit;
 *     uint32_t numBlitRepack;
 *     uint32_t numDrawCallsPeak;
 *     uint32_t maxGpuLatency;
 *     uint32_t gpuFrameNum;
 *     uint16_t numDynamicIndexBuffers;
 *     uint16_t numDynamicVertexBuffers;
 *     uint16_t numFrameBuffers;
 *     uint16_t numIndexBuffers;
 *     uint16_t numOcclusionQueries;
 *     uint16_t numPrograms;
 *     uint16_t numShaders;
 *     uint16_t numTextures;
 *     uint16_t numUniforms;
 *     uint16_t numVertexBuffers;
 *     uint16_t numVertexLayouts;
 *     int32_t transientVbUsed;
 *     int32_t transientIbUsed;
 *     uint32_t numPrims[BGFX_TOPOLOGY_COUNT];
 *     uint16_t width;
 *     uint16_t height;
 *     uint16_t textWidth;
 *     uint16_t textHeight;
 *     uint16_t numViewStats;
 *     {@link BGFXViewStats bgfx_view_stats_t} * viewStats;
 *     uint8_t numEncoders;
 *     {@link BGFXEncoderStats bgfx_encoder_stats_t} * encoderStats;
 *     int64_t transientTextureMemoryUsed;
 *     int64_t transientTextureMemoryAliased;
 *     int64_t gpuMemoryMax;
 *     int64_t gpuMemoryUsed;
 *     int64_t gpuMemoryUsedByType[BGFX_MEMORY_TYPE_COUNT];
 *     int64_t gpuMemoryReusable;
 * }</code></pre>
 */
@NativeType("struct bgfx_stats_t")
public class BGFXStats extends Struct<BGFXStats> {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        CPUTIMEFRAME,
        CPUTIMEBEGIN,
        CPUTIMEEND,
        CPUTIMERFREQ,
        GPUTIMEBEGIN,
        GPUTIMEEND,
        GPUTIMERFREQ,
        WAITRENDER,
        WAITSUBMIT,
        LATENCYSLEEP,
        LATENCYTOTAL,
        LATENCYSIMULATION,
        LATENCYRENDERSUBMIT,
        LATENCYPRESENT,
        LATENCYQUEUE,
        LATENCYGPU,
        NUMDRAW,
        NUMCOMPUTE,
        NUMBLIT,
        NUMBLITREPACK,
        NUMDRAWCALLSPEAK,
        MAXGPULATENCY,
        GPUFRAMENUM,
        NUMDYNAMICINDEXBUFFERS,
        NUMDYNAMICVERTEXBUFFERS,
        NUMFRAMEBUFFERS,
        NUMINDEXBUFFERS,
        NUMOCCLUSIONQUERIES,
        NUMPROGRAMS,
        NUMSHADERS,
        NUMTEXTURES,
        NUMUNIFORMS,
        NUMVERTEXBUFFERS,
        NUMVERTEXLAYOUTS,
        TRANSIENTVBUSED,
        TRANSIENTIBUSED,
        NUMPRIMS,
        WIDTH,
        HEIGHT,
        TEXTWIDTH,
        TEXTHEIGHT,
        NUMVIEWSTATS,
        VIEWSTATS,
        NUMENCODERS,
        ENCODERSTATS,
        TRANSIENTTEXTUREMEMORYUSED,
        TRANSIENTTEXTUREMEMORYALIASED,
        GPUMEMORYMAX,
        GPUMEMORYUSED,
        GPUMEMORYUSEDBYTYPE,
        GPUMEMORYREUSABLE;

    static {
        var layout = __struct(
            __member(8),
            __member(8),
            __member(8),
            __member(8),
            __member(8),
            __member(8),
            __member(8),
            __member(8),
            __member(8),
            __member(8),
            __member(8),
            __member(8),
            __member(8),
            __member(8),
            __member(8),
            __member(8),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(2),
            __member(2),
            __member(2),
            __member(2),
            __member(2),
            __member(2),
            __member(2),
            __member(2),
            __member(2),
            __member(2),
            __member(2),
            __member(4),
            __member(4),
            __array(4, BGFX_TOPOLOGY_COUNT),
            __member(2),
            __member(2),
            __member(2),
            __member(2),
            __member(2),
            __member(POINTER_SIZE),
            __member(1),
            __member(POINTER_SIZE),
            __member(8),
            __member(8),
            __member(8),
            __member(8),
            __array(8, BGFX_MEMORY_TYPE_COUNT),
            __member(8)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        CPUTIMEFRAME = layout.offsetof(0);
        CPUTIMEBEGIN = layout.offsetof(1);
        CPUTIMEEND = layout.offsetof(2);
        CPUTIMERFREQ = layout.offsetof(3);
        GPUTIMEBEGIN = layout.offsetof(4);
        GPUTIMEEND = layout.offsetof(5);
        GPUTIMERFREQ = layout.offsetof(6);
        WAITRENDER = layout.offsetof(7);
        WAITSUBMIT = layout.offsetof(8);
        LATENCYSLEEP = layout.offsetof(9);
        LATENCYTOTAL = layout.offsetof(10);
        LATENCYSIMULATION = layout.offsetof(11);
        LATENCYRENDERSUBMIT = layout.offsetof(12);
        LATENCYPRESENT = layout.offsetof(13);
        LATENCYQUEUE = layout.offsetof(14);
        LATENCYGPU = layout.offsetof(15);
        NUMDRAW = layout.offsetof(16);
        NUMCOMPUTE = layout.offsetof(17);
        NUMBLIT = layout.offsetof(18);
        NUMBLITREPACK = layout.offsetof(19);
        NUMDRAWCALLSPEAK = layout.offsetof(20);
        MAXGPULATENCY = layout.offsetof(21);
        GPUFRAMENUM = layout.offsetof(22);
        NUMDYNAMICINDEXBUFFERS = layout.offsetof(23);
        NUMDYNAMICVERTEXBUFFERS = layout.offsetof(24);
        NUMFRAMEBUFFERS = layout.offsetof(25);
        NUMINDEXBUFFERS = layout.offsetof(26);
        NUMOCCLUSIONQUERIES = layout.offsetof(27);
        NUMPROGRAMS = layout.offsetof(28);
        NUMSHADERS = layout.offsetof(29);
        NUMTEXTURES = layout.offsetof(30);
        NUMUNIFORMS = layout.offsetof(31);
        NUMVERTEXBUFFERS = layout.offsetof(32);
        NUMVERTEXLAYOUTS = layout.offsetof(33);
        TRANSIENTVBUSED = layout.offsetof(34);
        TRANSIENTIBUSED = layout.offsetof(35);
        NUMPRIMS = layout.offsetof(36);
        WIDTH = layout.offsetof(37);
        HEIGHT = layout.offsetof(38);
        TEXTWIDTH = layout.offsetof(39);
        TEXTHEIGHT = layout.offsetof(40);
        NUMVIEWSTATS = layout.offsetof(41);
        VIEWSTATS = layout.offsetof(42);
        NUMENCODERS = layout.offsetof(43);
        ENCODERSTATS = layout.offsetof(44);
        TRANSIENTTEXTUREMEMORYUSED = layout.offsetof(45);
        TRANSIENTTEXTUREMEMORYALIASED = layout.offsetof(46);
        GPUMEMORYMAX = layout.offsetof(47);
        GPUMEMORYUSED = layout.offsetof(48);
        GPUMEMORYUSEDBYTYPE = layout.offsetof(49);
        GPUMEMORYREUSABLE = layout.offsetof(50);
    }

    protected BGFXStats(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected BGFXStats create(long address, @Nullable ByteBuffer container) {
        return new BGFXStats(address, container);
    }

    /**
     * Creates a {@code BGFXStats} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public BGFXStats(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code cpuTimeFrame} field. */
    public @NativeType("int64_t") long cpuTimeFrame() { return ncpuTimeFrame(address()); }
    /** @return the value of the {@code cpuTimeBegin} field. */
    public @NativeType("int64_t") long cpuTimeBegin() { return ncpuTimeBegin(address()); }
    /** @return the value of the {@code cpuTimeEnd} field. */
    public @NativeType("int64_t") long cpuTimeEnd() { return ncpuTimeEnd(address()); }
    /** @return the value of the {@code cpuTimerFreq} field. */
    public @NativeType("int64_t") long cpuTimerFreq() { return ncpuTimerFreq(address()); }
    /** @return the value of the {@code gpuTimeBegin} field. */
    public @NativeType("int64_t") long gpuTimeBegin() { return ngpuTimeBegin(address()); }
    /** @return the value of the {@code gpuTimeEnd} field. */
    public @NativeType("int64_t") long gpuTimeEnd() { return ngpuTimeEnd(address()); }
    /** @return the value of the {@code gpuTimerFreq} field. */
    public @NativeType("int64_t") long gpuTimerFreq() { return ngpuTimerFreq(address()); }
    /** @return the value of the {@code waitRender} field. */
    public @NativeType("int64_t") long waitRender() { return nwaitRender(address()); }
    /** @return the value of the {@code waitSubmit} field. */
    public @NativeType("int64_t") long waitSubmit() { return nwaitSubmit(address()); }
    /** @return the value of the {@code latencySleep} field. */
    public @NativeType("int64_t") long latencySleep() { return nlatencySleep(address()); }
    /** @return the value of the {@code latencyTotal} field. */
    public @NativeType("int64_t") long latencyTotal() { return nlatencyTotal(address()); }
    /** @return the value of the {@code latencySimulation} field. */
    public @NativeType("int64_t") long latencySimulation() { return nlatencySimulation(address()); }
    /** @return the value of the {@code latencyRenderSubmit} field. */
    public @NativeType("int64_t") long latencyRenderSubmit() { return nlatencyRenderSubmit(address()); }
    /** @return the value of the {@code latencyPresent} field. */
    public @NativeType("int64_t") long latencyPresent() { return nlatencyPresent(address()); }
    /** @return the value of the {@code latencyQueue} field. */
    public @NativeType("int64_t") long latencyQueue() { return nlatencyQueue(address()); }
    /** @return the value of the {@code latencyGpu} field. */
    public @NativeType("int64_t") long latencyGpu() { return nlatencyGpu(address()); }
    /** @return the value of the {@code numDraw} field. */
    public @NativeType("uint32_t") int numDraw() { return nnumDraw(address()); }
    /** @return the value of the {@code numCompute} field. */
    public @NativeType("uint32_t") int numCompute() { return nnumCompute(address()); }
    /** @return the value of the {@code numBlit} field. */
    public @NativeType("uint32_t") int numBlit() { return nnumBlit(address()); }
    /** @return the value of the {@code numBlitRepack} field. */
    public @NativeType("uint32_t") int numBlitRepack() { return nnumBlitRepack(address()); }
    /** @return the value of the {@code numDrawCallsPeak} field. */
    public @NativeType("uint32_t") int numDrawCallsPeak() { return nnumDrawCallsPeak(address()); }
    /** @return the value of the {@code maxGpuLatency} field. */
    public @NativeType("uint32_t") int maxGpuLatency() { return nmaxGpuLatency(address()); }
    /** @return the value of the {@code gpuFrameNum} field. */
    public @NativeType("uint32_t") int gpuFrameNum() { return ngpuFrameNum(address()); }
    /** @return the value of the {@code numDynamicIndexBuffers} field. */
    public @NativeType("uint16_t") short numDynamicIndexBuffers() { return nnumDynamicIndexBuffers(address()); }
    /** @return the value of the {@code numDynamicVertexBuffers} field. */
    public @NativeType("uint16_t") short numDynamicVertexBuffers() { return nnumDynamicVertexBuffers(address()); }
    /** @return the value of the {@code numFrameBuffers} field. */
    public @NativeType("uint16_t") short numFrameBuffers() { return nnumFrameBuffers(address()); }
    /** @return the value of the {@code numIndexBuffers} field. */
    public @NativeType("uint16_t") short numIndexBuffers() { return nnumIndexBuffers(address()); }
    /** @return the value of the {@code numOcclusionQueries} field. */
    public @NativeType("uint16_t") short numOcclusionQueries() { return nnumOcclusionQueries(address()); }
    /** @return the value of the {@code numPrograms} field. */
    public @NativeType("uint16_t") short numPrograms() { return nnumPrograms(address()); }
    /** @return the value of the {@code numShaders} field. */
    public @NativeType("uint16_t") short numShaders() { return nnumShaders(address()); }
    /** @return the value of the {@code numTextures} field. */
    public @NativeType("uint16_t") short numTextures() { return nnumTextures(address()); }
    /** @return the value of the {@code numUniforms} field. */
    public @NativeType("uint16_t") short numUniforms() { return nnumUniforms(address()); }
    /** @return the value of the {@code numVertexBuffers} field. */
    public @NativeType("uint16_t") short numVertexBuffers() { return nnumVertexBuffers(address()); }
    /** @return the value of the {@code numVertexLayouts} field. */
    public @NativeType("uint16_t") short numVertexLayouts() { return nnumVertexLayouts(address()); }
    /** @return the value of the {@code transientVbUsed} field. */
    public @NativeType("int32_t") int transientVbUsed() { return ntransientVbUsed(address()); }
    /** @return the value of the {@code transientIbUsed} field. */
    public @NativeType("int32_t") int transientIbUsed() { return ntransientIbUsed(address()); }
    /** @return a {@link IntBuffer} view of the {@code numPrims} field. */
    public @NativeType("uint32_t[BGFX_TOPOLOGY_COUNT]") IntBuffer numPrims() { return nnumPrims(address()); }
    /** @return the value at the specified index of the {@code numPrims} field. */
    public @NativeType("uint32_t") int numPrims(int index) { return nnumPrims(address(), index); }
    /** @return the value of the {@code width} field. */
    public @NativeType("uint16_t") short width() { return nwidth(address()); }
    /** @return the value of the {@code height} field. */
    public @NativeType("uint16_t") short height() { return nheight(address()); }
    /** @return the value of the {@code textWidth} field. */
    public @NativeType("uint16_t") short textWidth() { return ntextWidth(address()); }
    /** @return the value of the {@code textHeight} field. */
    public @NativeType("uint16_t") short textHeight() { return ntextHeight(address()); }
    /** @return the value of the {@code numViewStats} field. */
    public @NativeType("uint16_t") short numViewStats() { return nnumViewStats(address()); }
    /** @return a {@link BGFXViewStats.Buffer} view of the struct array pointed to by the {@code viewStats} field. */
    public @NativeType("bgfx_view_stats_t *") BGFXViewStats.@Nullable Buffer viewStats() { return nviewStats(address()); }
    /** @return the value of the {@code numEncoders} field. */
    public @NativeType("uint8_t") byte numEncoders() { return nnumEncoders(address()); }
    /** @return a {@link BGFXEncoderStats.Buffer} view of the struct array pointed to by the {@code encoderStats} field. */
    public @NativeType("bgfx_encoder_stats_t *") BGFXEncoderStats.Buffer encoderStats() { return nencoderStats(address()); }
    /** @return the value of the {@code transientTextureMemoryUsed} field. */
    public @NativeType("int64_t") long transientTextureMemoryUsed() { return ntransientTextureMemoryUsed(address()); }
    /** @return the value of the {@code transientTextureMemoryAliased} field. */
    public @NativeType("int64_t") long transientTextureMemoryAliased() { return ntransientTextureMemoryAliased(address()); }
    /** @return the value of the {@code gpuMemoryMax} field. */
    public @NativeType("int64_t") long gpuMemoryMax() { return ngpuMemoryMax(address()); }
    /** @return the value of the {@code gpuMemoryUsed} field. */
    public @NativeType("int64_t") long gpuMemoryUsed() { return ngpuMemoryUsed(address()); }
    /** @return a {@link LongBuffer} view of the {@code gpuMemoryUsedByType} field. */
    public @NativeType("int64_t[BGFX_MEMORY_TYPE_COUNT]") LongBuffer gpuMemoryUsedByType() { return ngpuMemoryUsedByType(address()); }
    /** @return the value at the specified index of the {@code gpuMemoryUsedByType} field. */
    public @NativeType("int64_t") long gpuMemoryUsedByType(int index) { return ngpuMemoryUsedByType(address(), index); }
    /** @return the value of the {@code gpuMemoryReusable} field. */
    public @NativeType("int64_t") long gpuMemoryReusable() { return ngpuMemoryReusable(address()); }

    // -----------------------------------

    /** Returns a new {@code BGFXStats} instance for the specified memory address. */
    public static BGFXStats create(long address) {
        return new BGFXStats(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable BGFXStats createSafe(long address) {
        return address == NULL ? null : new BGFXStats(address, null);
    }

    /**
     * Create a {@link BGFXStats.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static BGFXStats.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static BGFXStats.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #cpuTimeFrame() cpuTimeFrame}. */
    public static long ncpuTimeFrame(long struct) { return memGetLong(struct + BGFXStats.CPUTIMEFRAME); }
    /** Unsafe version of {@link #cpuTimeBegin() cpuTimeBegin}. */
    public static long ncpuTimeBegin(long struct) { return memGetLong(struct + BGFXStats.CPUTIMEBEGIN); }
    /** Unsafe version of {@link #cpuTimeEnd() cpuTimeEnd}. */
    public static long ncpuTimeEnd(long struct) { return memGetLong(struct + BGFXStats.CPUTIMEEND); }
    /** Unsafe version of {@link #cpuTimerFreq() cpuTimerFreq}. */
    public static long ncpuTimerFreq(long struct) { return memGetLong(struct + BGFXStats.CPUTIMERFREQ); }
    /** Unsafe version of {@link #gpuTimeBegin() gpuTimeBegin}. */
    public static long ngpuTimeBegin(long struct) { return memGetLong(struct + BGFXStats.GPUTIMEBEGIN); }
    /** Unsafe version of {@link #gpuTimeEnd() gpuTimeEnd}. */
    public static long ngpuTimeEnd(long struct) { return memGetLong(struct + BGFXStats.GPUTIMEEND); }
    /** Unsafe version of {@link #gpuTimerFreq() gpuTimerFreq}. */
    public static long ngpuTimerFreq(long struct) { return memGetLong(struct + BGFXStats.GPUTIMERFREQ); }
    /** Unsafe version of {@link #waitRender() waitRender}. */
    public static long nwaitRender(long struct) { return memGetLong(struct + BGFXStats.WAITRENDER); }
    /** Unsafe version of {@link #waitSubmit() waitSubmit}. */
    public static long nwaitSubmit(long struct) { return memGetLong(struct + BGFXStats.WAITSUBMIT); }
    /** Unsafe version of {@link #latencySleep() latencySleep}. */
    public static long nlatencySleep(long struct) { return memGetLong(struct + BGFXStats.LATENCYSLEEP); }
    /** Unsafe version of {@link #latencyTotal() latencyTotal}. */
    public static long nlatencyTotal(long struct) { return memGetLong(struct + BGFXStats.LATENCYTOTAL); }
    /** Unsafe version of {@link #latencySimulation() latencySimulation}. */
    public static long nlatencySimulation(long struct) { return memGetLong(struct + BGFXStats.LATENCYSIMULATION); }
    /** Unsafe version of {@link #latencyRenderSubmit() latencyRenderSubmit}. */
    public static long nlatencyRenderSubmit(long struct) { return memGetLong(struct + BGFXStats.LATENCYRENDERSUBMIT); }
    /** Unsafe version of {@link #latencyPresent() latencyPresent}. */
    public static long nlatencyPresent(long struct) { return memGetLong(struct + BGFXStats.LATENCYPRESENT); }
    /** Unsafe version of {@link #latencyQueue() latencyQueue}. */
    public static long nlatencyQueue(long struct) { return memGetLong(struct + BGFXStats.LATENCYQUEUE); }
    /** Unsafe version of {@link #latencyGpu() latencyGpu}. */
    public static long nlatencyGpu(long struct) { return memGetLong(struct + BGFXStats.LATENCYGPU); }
    /** Unsafe version of {@link #numDraw() numDraw}. */
    public static int nnumDraw(long struct) { return memGetInt(struct + BGFXStats.NUMDRAW); }
    /** Unsafe version of {@link #numCompute() numCompute}. */
    public static int nnumCompute(long struct) { return memGetInt(struct + BGFXStats.NUMCOMPUTE); }
    /** Unsafe version of {@link #numBlit() numBlit}. */
    public static int nnumBlit(long struct) { return memGetInt(struct + BGFXStats.NUMBLIT); }
    /** Unsafe version of {@link #numBlitRepack() numBlitRepack}. */
    public static int nnumBlitRepack(long struct) { return memGetInt(struct + BGFXStats.NUMBLITREPACK); }
    /** Unsafe version of {@link #numDrawCallsPeak() numDrawCallsPeak}. */
    public static int nnumDrawCallsPeak(long struct) { return memGetInt(struct + BGFXStats.NUMDRAWCALLSPEAK); }
    /** Unsafe version of {@link #maxGpuLatency() maxGpuLatency}. */
    public static int nmaxGpuLatency(long struct) { return memGetInt(struct + BGFXStats.MAXGPULATENCY); }
    /** Unsafe version of {@link #gpuFrameNum() gpuFrameNum}. */
    public static int ngpuFrameNum(long struct) { return memGetInt(struct + BGFXStats.GPUFRAMENUM); }
    /** Unsafe version of {@link #numDynamicIndexBuffers() numDynamicIndexBuffers}. */
    public static short nnumDynamicIndexBuffers(long struct) { return memGetShort(struct + BGFXStats.NUMDYNAMICINDEXBUFFERS); }
    /** Unsafe version of {@link #numDynamicVertexBuffers() numDynamicVertexBuffers}. */
    public static short nnumDynamicVertexBuffers(long struct) { return memGetShort(struct + BGFXStats.NUMDYNAMICVERTEXBUFFERS); }
    /** Unsafe version of {@link #numFrameBuffers() numFrameBuffers}. */
    public static short nnumFrameBuffers(long struct) { return memGetShort(struct + BGFXStats.NUMFRAMEBUFFERS); }
    /** Unsafe version of {@link #numIndexBuffers() numIndexBuffers}. */
    public static short nnumIndexBuffers(long struct) { return memGetShort(struct + BGFXStats.NUMINDEXBUFFERS); }
    /** Unsafe version of {@link #numOcclusionQueries() numOcclusionQueries}. */
    public static short nnumOcclusionQueries(long struct) { return memGetShort(struct + BGFXStats.NUMOCCLUSIONQUERIES); }
    /** Unsafe version of {@link #numPrograms() numPrograms}. */
    public static short nnumPrograms(long struct) { return memGetShort(struct + BGFXStats.NUMPROGRAMS); }
    /** Unsafe version of {@link #numShaders() numShaders}. */
    public static short nnumShaders(long struct) { return memGetShort(struct + BGFXStats.NUMSHADERS); }
    /** Unsafe version of {@link #numTextures() numTextures}. */
    public static short nnumTextures(long struct) { return memGetShort(struct + BGFXStats.NUMTEXTURES); }
    /** Unsafe version of {@link #numUniforms() numUniforms}. */
    public static short nnumUniforms(long struct) { return memGetShort(struct + BGFXStats.NUMUNIFORMS); }
    /** Unsafe version of {@link #numVertexBuffers() numVertexBuffers}. */
    public static short nnumVertexBuffers(long struct) { return memGetShort(struct + BGFXStats.NUMVERTEXBUFFERS); }
    /** Unsafe version of {@link #numVertexLayouts() numVertexLayouts}. */
    public static short nnumVertexLayouts(long struct) { return memGetShort(struct + BGFXStats.NUMVERTEXLAYOUTS); }
    /** Unsafe version of {@link #transientVbUsed() transientVbUsed}. */
    public static int ntransientVbUsed(long struct) { return memGetInt(struct + BGFXStats.TRANSIENTVBUSED); }
    /** Unsafe version of {@link #transientIbUsed() transientIbUsed}. */
    public static int ntransientIbUsed(long struct) { return memGetInt(struct + BGFXStats.TRANSIENTIBUSED); }
    /** Unsafe version of {@link #numPrims() numPrims}. */
    public static IntBuffer nnumPrims(long struct) { return memIntBuffer(struct + BGFXStats.NUMPRIMS, BGFX_TOPOLOGY_COUNT); }
    /** Unsafe version of {@link #numPrims(int) numPrims}. */
    public static int nnumPrims(long struct, int index) { return memGetInt(struct + BGFXStats.NUMPRIMS + check(index, BGFX_TOPOLOGY_COUNT) * 4); }
    /** Unsafe version of {@link #width() width}. */
    public static short nwidth(long struct) { return memGetShort(struct + BGFXStats.WIDTH); }
    /** Unsafe version of {@link #height() height}. */
    public static short nheight(long struct) { return memGetShort(struct + BGFXStats.HEIGHT); }
    /** Unsafe version of {@link #textWidth() textWidth}. */
    public static short ntextWidth(long struct) { return memGetShort(struct + BGFXStats.TEXTWIDTH); }
    /** Unsafe version of {@link #textHeight() textHeight}. */
    public static short ntextHeight(long struct) { return memGetShort(struct + BGFXStats.TEXTHEIGHT); }
    /** Unsafe version of {@link #numViewStats() numViewStats}. */
    public static short nnumViewStats(long struct) { return memGetShort(struct + BGFXStats.NUMVIEWSTATS); }
    /** Unsafe version of {@link #viewStats() viewStats}. */
    public static BGFXViewStats.@Nullable Buffer nviewStats(long struct) { return BGFXViewStats.createSafe(memGetAddress(struct + BGFXStats.VIEWSTATS), Short.toUnsignedInt(nnumViewStats(struct))); }
    /** Unsafe version of {@link #numEncoders() numEncoders}. */
    public static byte nnumEncoders(long struct) { return memGetByte(struct + BGFXStats.NUMENCODERS); }
    /** Unsafe version of {@link #encoderStats() encoderStats}. */
    public static BGFXEncoderStats.Buffer nencoderStats(long struct) { return BGFXEncoderStats.create(memGetAddress(struct + BGFXStats.ENCODERSTATS), Byte.toUnsignedInt(nnumEncoders(struct))); }
    /** Unsafe version of {@link #transientTextureMemoryUsed() transientTextureMemoryUsed}. */
    public static long ntransientTextureMemoryUsed(long struct) { return memGetLong(struct + BGFXStats.TRANSIENTTEXTUREMEMORYUSED); }
    /** Unsafe version of {@link #transientTextureMemoryAliased() transientTextureMemoryAliased}. */
    public static long ntransientTextureMemoryAliased(long struct) { return memGetLong(struct + BGFXStats.TRANSIENTTEXTUREMEMORYALIASED); }
    /** Unsafe version of {@link #gpuMemoryMax() gpuMemoryMax}. */
    public static long ngpuMemoryMax(long struct) { return memGetLong(struct + BGFXStats.GPUMEMORYMAX); }
    /** Unsafe version of {@link #gpuMemoryUsed() gpuMemoryUsed}. */
    public static long ngpuMemoryUsed(long struct) { return memGetLong(struct + BGFXStats.GPUMEMORYUSED); }
    /** Unsafe version of {@link #gpuMemoryUsedByType() gpuMemoryUsedByType}. */
    public static LongBuffer ngpuMemoryUsedByType(long struct) { return memLongBuffer(struct + BGFXStats.GPUMEMORYUSEDBYTYPE, BGFX_MEMORY_TYPE_COUNT); }
    /** Unsafe version of {@link #gpuMemoryUsedByType(int) gpuMemoryUsedByType}. */
    public static long ngpuMemoryUsedByType(long struct, int index) { return memGetLong(struct + BGFXStats.GPUMEMORYUSEDBYTYPE + check(index, BGFX_MEMORY_TYPE_COUNT) * 8); }
    /** Unsafe version of {@link #gpuMemoryReusable() gpuMemoryReusable}. */
    public static long ngpuMemoryReusable(long struct) { return memGetLong(struct + BGFXStats.GPUMEMORYREUSABLE); }

    // -----------------------------------

    /** An array of {@link BGFXStats} structs. */
    public static class Buffer extends StructBuffer<BGFXStats, Buffer> {

        private static final BGFXStats ELEMENT_FACTORY = BGFXStats.create(-1L);

        /**
         * Creates a new {@code BGFXStats.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link BGFXStats#SIZEOF}, and its mark will be undefined.</p>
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
        protected BGFXStats getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code cpuTimeFrame} field. */
        public @NativeType("int64_t") long cpuTimeFrame() { return BGFXStats.ncpuTimeFrame(address()); }
        /** @return the value of the {@code cpuTimeBegin} field. */
        public @NativeType("int64_t") long cpuTimeBegin() { return BGFXStats.ncpuTimeBegin(address()); }
        /** @return the value of the {@code cpuTimeEnd} field. */
        public @NativeType("int64_t") long cpuTimeEnd() { return BGFXStats.ncpuTimeEnd(address()); }
        /** @return the value of the {@code cpuTimerFreq} field. */
        public @NativeType("int64_t") long cpuTimerFreq() { return BGFXStats.ncpuTimerFreq(address()); }
        /** @return the value of the {@code gpuTimeBegin} field. */
        public @NativeType("int64_t") long gpuTimeBegin() { return BGFXStats.ngpuTimeBegin(address()); }
        /** @return the value of the {@code gpuTimeEnd} field. */
        public @NativeType("int64_t") long gpuTimeEnd() { return BGFXStats.ngpuTimeEnd(address()); }
        /** @return the value of the {@code gpuTimerFreq} field. */
        public @NativeType("int64_t") long gpuTimerFreq() { return BGFXStats.ngpuTimerFreq(address()); }
        /** @return the value of the {@code waitRender} field. */
        public @NativeType("int64_t") long waitRender() { return BGFXStats.nwaitRender(address()); }
        /** @return the value of the {@code waitSubmit} field. */
        public @NativeType("int64_t") long waitSubmit() { return BGFXStats.nwaitSubmit(address()); }
        /** @return the value of the {@code latencySleep} field. */
        public @NativeType("int64_t") long latencySleep() { return BGFXStats.nlatencySleep(address()); }
        /** @return the value of the {@code latencyTotal} field. */
        public @NativeType("int64_t") long latencyTotal() { return BGFXStats.nlatencyTotal(address()); }
        /** @return the value of the {@code latencySimulation} field. */
        public @NativeType("int64_t") long latencySimulation() { return BGFXStats.nlatencySimulation(address()); }
        /** @return the value of the {@code latencyRenderSubmit} field. */
        public @NativeType("int64_t") long latencyRenderSubmit() { return BGFXStats.nlatencyRenderSubmit(address()); }
        /** @return the value of the {@code latencyPresent} field. */
        public @NativeType("int64_t") long latencyPresent() { return BGFXStats.nlatencyPresent(address()); }
        /** @return the value of the {@code latencyQueue} field. */
        public @NativeType("int64_t") long latencyQueue() { return BGFXStats.nlatencyQueue(address()); }
        /** @return the value of the {@code latencyGpu} field. */
        public @NativeType("int64_t") long latencyGpu() { return BGFXStats.nlatencyGpu(address()); }
        /** @return the value of the {@code numDraw} field. */
        public @NativeType("uint32_t") int numDraw() { return BGFXStats.nnumDraw(address()); }
        /** @return the value of the {@code numCompute} field. */
        public @NativeType("uint32_t") int numCompute() { return BGFXStats.nnumCompute(address()); }
        /** @return the value of the {@code numBlit} field. */
        public @NativeType("uint32_t") int numBlit() { return BGFXStats.nnumBlit(address()); }
        /** @return the value of the {@code numBlitRepack} field. */
        public @NativeType("uint32_t") int numBlitRepack() { return BGFXStats.nnumBlitRepack(address()); }
        /** @return the value of the {@code numDrawCallsPeak} field. */
        public @NativeType("uint32_t") int numDrawCallsPeak() { return BGFXStats.nnumDrawCallsPeak(address()); }
        /** @return the value of the {@code maxGpuLatency} field. */
        public @NativeType("uint32_t") int maxGpuLatency() { return BGFXStats.nmaxGpuLatency(address()); }
        /** @return the value of the {@code gpuFrameNum} field. */
        public @NativeType("uint32_t") int gpuFrameNum() { return BGFXStats.ngpuFrameNum(address()); }
        /** @return the value of the {@code numDynamicIndexBuffers} field. */
        public @NativeType("uint16_t") short numDynamicIndexBuffers() { return BGFXStats.nnumDynamicIndexBuffers(address()); }
        /** @return the value of the {@code numDynamicVertexBuffers} field. */
        public @NativeType("uint16_t") short numDynamicVertexBuffers() { return BGFXStats.nnumDynamicVertexBuffers(address()); }
        /** @return the value of the {@code numFrameBuffers} field. */
        public @NativeType("uint16_t") short numFrameBuffers() { return BGFXStats.nnumFrameBuffers(address()); }
        /** @return the value of the {@code numIndexBuffers} field. */
        public @NativeType("uint16_t") short numIndexBuffers() { return BGFXStats.nnumIndexBuffers(address()); }
        /** @return the value of the {@code numOcclusionQueries} field. */
        public @NativeType("uint16_t") short numOcclusionQueries() { return BGFXStats.nnumOcclusionQueries(address()); }
        /** @return the value of the {@code numPrograms} field. */
        public @NativeType("uint16_t") short numPrograms() { return BGFXStats.nnumPrograms(address()); }
        /** @return the value of the {@code numShaders} field. */
        public @NativeType("uint16_t") short numShaders() { return BGFXStats.nnumShaders(address()); }
        /** @return the value of the {@code numTextures} field. */
        public @NativeType("uint16_t") short numTextures() { return BGFXStats.nnumTextures(address()); }
        /** @return the value of the {@code numUniforms} field. */
        public @NativeType("uint16_t") short numUniforms() { return BGFXStats.nnumUniforms(address()); }
        /** @return the value of the {@code numVertexBuffers} field. */
        public @NativeType("uint16_t") short numVertexBuffers() { return BGFXStats.nnumVertexBuffers(address()); }
        /** @return the value of the {@code numVertexLayouts} field. */
        public @NativeType("uint16_t") short numVertexLayouts() { return BGFXStats.nnumVertexLayouts(address()); }
        /** @return the value of the {@code transientVbUsed} field. */
        public @NativeType("int32_t") int transientVbUsed() { return BGFXStats.ntransientVbUsed(address()); }
        /** @return the value of the {@code transientIbUsed} field. */
        public @NativeType("int32_t") int transientIbUsed() { return BGFXStats.ntransientIbUsed(address()); }
        /** @return a {@link IntBuffer} view of the {@code numPrims} field. */
        public @NativeType("uint32_t[BGFX_TOPOLOGY_COUNT]") IntBuffer numPrims() { return BGFXStats.nnumPrims(address()); }
        /** @return the value at the specified index of the {@code numPrims} field. */
        public @NativeType("uint32_t") int numPrims(int index) { return BGFXStats.nnumPrims(address(), index); }
        /** @return the value of the {@code width} field. */
        public @NativeType("uint16_t") short width() { return BGFXStats.nwidth(address()); }
        /** @return the value of the {@code height} field. */
        public @NativeType("uint16_t") short height() { return BGFXStats.nheight(address()); }
        /** @return the value of the {@code textWidth} field. */
        public @NativeType("uint16_t") short textWidth() { return BGFXStats.ntextWidth(address()); }
        /** @return the value of the {@code textHeight} field. */
        public @NativeType("uint16_t") short textHeight() { return BGFXStats.ntextHeight(address()); }
        /** @return the value of the {@code numViewStats} field. */
        public @NativeType("uint16_t") short numViewStats() { return BGFXStats.nnumViewStats(address()); }
        /** @return a {@link BGFXViewStats.Buffer} view of the struct array pointed to by the {@code viewStats} field. */
        public @NativeType("bgfx_view_stats_t *") BGFXViewStats.@Nullable Buffer viewStats() { return BGFXStats.nviewStats(address()); }
        /** @return the value of the {@code numEncoders} field. */
        public @NativeType("uint8_t") byte numEncoders() { return BGFXStats.nnumEncoders(address()); }
        /** @return a {@link BGFXEncoderStats.Buffer} view of the struct array pointed to by the {@code encoderStats} field. */
        public @NativeType("bgfx_encoder_stats_t *") BGFXEncoderStats.Buffer encoderStats() { return BGFXStats.nencoderStats(address()); }
        /** @return the value of the {@code transientTextureMemoryUsed} field. */
        public @NativeType("int64_t") long transientTextureMemoryUsed() { return BGFXStats.ntransientTextureMemoryUsed(address()); }
        /** @return the value of the {@code transientTextureMemoryAliased} field. */
        public @NativeType("int64_t") long transientTextureMemoryAliased() { return BGFXStats.ntransientTextureMemoryAliased(address()); }
        /** @return the value of the {@code gpuMemoryMax} field. */
        public @NativeType("int64_t") long gpuMemoryMax() { return BGFXStats.ngpuMemoryMax(address()); }
        /** @return the value of the {@code gpuMemoryUsed} field. */
        public @NativeType("int64_t") long gpuMemoryUsed() { return BGFXStats.ngpuMemoryUsed(address()); }
        /** @return a {@link LongBuffer} view of the {@code gpuMemoryUsedByType} field. */
        public @NativeType("int64_t[BGFX_MEMORY_TYPE_COUNT]") LongBuffer gpuMemoryUsedByType() { return BGFXStats.ngpuMemoryUsedByType(address()); }
        /** @return the value at the specified index of the {@code gpuMemoryUsedByType} field. */
        public @NativeType("int64_t") long gpuMemoryUsedByType(int index) { return BGFXStats.ngpuMemoryUsedByType(address(), index); }
        /** @return the value of the {@code gpuMemoryReusable} field. */
        public @NativeType("int64_t") long gpuMemoryReusable() { return BGFXStats.ngpuMemoryReusable(address()); }

    }

}