/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.zstd;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.lang.invoke.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class Zstd {

    static final class LazyInit {
        static final FFMConfig BINDER_CONFIG = ffmConfigBuilder(MethodHandles.lookup()).build();
    }

    private static final SharedLibrary ZSTD = Library.loadNative(Zstd.class, "org.lwjgl.zstd", Configuration.ZSTD_LIBRARY_NAME.get(Platform.mapLibraryNameBundled("lwjgl_zstd")), true);

    static { apiSetupAllocator(ZSTD); }

    static final FFMConfig LIBRARY_CONFIG = apiGetFFMConfig(ZSTD, LazyInit.BINDER_CONFIG);

    public static final Binding $ = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    @FFMPrefix("ZSTD_")
    public interface Binding {
        int versionNumber();
        @FFMPointer long versionString();
        long compress(@FFMPointer long dst, long dstCapacity, @FFMPointer long src, long srcSize, int compressionLevel);
        long decompress(@FFMPointer long dst, long dstCapacity, @FFMPointer long src, long compressedSize);
        long getFrameContentSize(@FFMPointer long src, long srcSize);
        long findFrameCompressedSize(@FFMPointer long src, long srcSize);
        long getFrameHeader(@FFMPointer long zfhPtr, @FFMPointer long src, long srcSize);
        long compressBound(long srcSize);
        @FFMBooleanInt boolean isError(long result);
        int getErrorCode(long functionResult);
        @FFMPointer long getErrorName(long result);
        int minCLevel();
        int maxCLevel();
        int defaultCLevel();
        @FFMPointer long createCCtx();
        long freeCCtx(@FFMNullable @FFMPointer long cctx);
        long compressCCtx(@FFMPointer long ctx, @FFMPointer long dst, long dstCapacity, @FFMPointer long src, long srcSize, int compressionLevel);
        @FFMPointer long createDCtx();
        long freeDCtx(@FFMNullable @FFMPointer long dctx);
        long decompressDCtx(@FFMPointer long ctx, @FFMPointer long dst, long dstCapacity, @FFMPointer long src, long srcSize);
        @FFMByValue ZSTDBounds.FFM cParam_getBounds(SegmentAllocator __allocator, @FFMUnsigned int cParam);
        long CCtx_setParameter(@FFMPointer long cctx, @FFMUnsigned int param, int value);
        long CCtx_setPledgedSrcSize(@FFMPointer long cctx, long pledgedSrcSize);
        long CCtx_reset(@FFMPointer long cctx, @FFMUnsigned int reset);
        long compress2(@FFMPointer long cctx, @FFMPointer long dst, long dstCapacity, @FFMPointer long src, long srcSize);
        @FFMByValue ZSTDBounds.FFM dParam_getBounds(SegmentAllocator __allocator, @FFMUnsigned int dParam);
        long DCtx_setParameter(@FFMPointer long dctx, @FFMUnsigned int param, int value);
        long DCtx_reset(@FFMPointer long dctx, @FFMUnsigned int reset);
        @FFMPointer long createCStream();
        long freeCStream(@FFMNullable @FFMPointer long zcs);
        long compressStream2(@FFMPointer long cctx, @FFMPointer long output, @FFMPointer long input, @FFMUnsigned int endOp);
        long CStreamInSize();
        long CStreamOutSize();
        @FFMPointer long createDStream();
        long freeDStream(@FFMNullable @FFMPointer long zds);
        long decompressStream(@FFMPointer long zds, @FFMPointer long output, @FFMPointer long input);
        long DStreamInSize();
        long DStreamOutSize();
        long compress_usingDict(@FFMPointer long ctx, @FFMPointer long dst, long dstCapacity, @FFMPointer long src, long srcSize, @FFMNullable @FFMPointer long dict, long dictSize, int compressionLevel);
        long decompress_usingDict(@FFMPointer long dctx, @FFMPointer long dst, long dstCapacity, @FFMPointer long src, long srcSize, @FFMNullable @FFMPointer long dict, long dictSize);
        @FFMPointer long createCDict(@FFMPointer long dictBuffer, long dictSize, int compressionLevel);
        long freeCDict(@FFMNullable @FFMPointer long CDict);
        long compress_usingCDict(@FFMPointer long cctx, @FFMPointer long dst, long dstCapacity, @FFMPointer long src, long srcSize, @FFMPointer long cdict);
        @FFMPointer long createDDict(@FFMPointer long dictBuffer, long dictSize);
        @FFMPointer long createDDict_byReference(@FFMPointer long dictBuffer, long dictSize);
        long freeDDict(@FFMNullable @FFMPointer long ddict);
        long decompress_usingDDict(@FFMPointer long dctx, @FFMPointer long dst, long dstCapacity, @FFMPointer long src, long srcSize, @FFMPointer long ddict);
        int getDictID_fromDict(@FFMPointer long dict, long dictSize);
        int getDictID_fromCDict(@FFMPointer long cdict);
        int getDictID_fromDDict(@FFMPointer long ddict);
        int getDictID_fromFrame(@FFMPointer long src, long srcSize);
        long CCtx_loadDictionary(@FFMPointer long cctx, @FFMNullable @FFMPointer long dict, long dictSize);
        long CCtx_loadDictionary_advanced(@FFMPointer long cctx, @FFMNullable @FFMPointer long dict, long dictSize, @FFMUnsigned int dictLoadMethod, @FFMUnsigned int dictContentType);
        long CCtx_refCDict(@FFMPointer long cctx, @FFMNullable @FFMPointer long cdict);
        long CCtx_refPrefix(@FFMPointer long cctx, @FFMNullable @FFMPointer long prefix, long prefixSize);
        long DCtx_loadDictionary(@FFMPointer long dctx, @FFMNullable @FFMPointer long dict, long dictSize);
        long DCtx_loadDictionary_advanced(@FFMPointer long dctx, @FFMNullable @FFMPointer long dict, long dictSize, @FFMUnsigned int dictLoadMethod, @FFMUnsigned int dictContentType);
        long DCtx_refDDict(@FFMPointer long dctx, @FFMNullable @FFMPointer long ddict);
        long DCtx_refPrefix(@FFMPointer long dctx, @FFMPointer long prefix, long prefixSize);
        long sizeof_CCtx(@FFMPointer long cctx);
        long sizeof_DCtx(@FFMPointer long dctx);
        long sizeof_CStream(@FFMPointer long zcs);
        long sizeof_DStream(@FFMPointer long zds);
        long sizeof_CDict(@FFMPointer long cdict);
        long sizeof_DDict(@FFMPointer long ddict);
    }

    /** Returns the zstd {@link SharedLibrary}. */
    public static SharedLibrary getLibrary() {
        return ZSTD;
    }

    public static final int
        ZSTD_VERSION_MAJOR   = 1,
        ZSTD_VERSION_MINOR   = 6,
        ZSTD_VERSION_RELEASE = 0;

    public static final int ZSTD_VERSION_NUMBER = (ZSTD_VERSION_MAJOR *100*100 + ZSTD_VERSION_MINOR *100 + ZSTD_VERSION_RELEASE);

    public static final String ZSTD_VERSION_STRING = ZSTD_VERSION_MAJOR + "." + ZSTD_VERSION_MINOR + "." + ZSTD_VERSION_RELEASE;

    public static final int ZSTD_CLEVEL_DEFAULT = 3;

    public static final int ZSTD_MAGICNUMBER = 0xFD2FB528;

    public static final int ZSTD_MAGIC_DICTIONARY = 0xEC30A437;

    public static final int ZSTD_MAGIC_SKIPPABLE_START = 0x184D2A50;

    public static final int ZSTD_MAGIC_SKIPPABLE_MASK = 0xFFFFFFF0;

    public static final int ZSTD_BLOCKSIZELOG_MAX = 17;

    public static final int ZSTD_BLOCKSIZE_MAX = (1<<ZSTD_BLOCKSIZELOG_MAX);

    public static final long
        ZSTD_CONTENTSIZE_UNKNOWN = -1L,
        ZSTD_CONTENTSIZE_ERROR   = -2L;

    public static final int
        ZSTD_frame          = 0,
        ZSTD_skippableFrame = 1;

    public static final int
        ZSTD_fast     = 1,
        ZSTD_dfast    = 2,
        ZSTD_greedy   = 3,
        ZSTD_lazy     = 4,
        ZSTD_lazy2    = 5,
        ZSTD_btlazy2  = 6,
        ZSTD_btopt    = 7,
        ZSTD_btultra  = 8,
        ZSTD_btultra2 = 9;

    public static final int
        ZSTD_c_compressionLevel           = 100,
        ZSTD_c_windowLog                  = 101,
        ZSTD_c_hashLog                    = 102,
        ZSTD_c_chainLog                   = 103,
        ZSTD_c_searchLog                  = 104,
        ZSTD_c_minMatch                   = 105,
        ZSTD_c_targetLength               = 106,
        ZSTD_c_strategy                   = 107,
        ZSTD_c_targetCBlockSize           = 130,
        ZSTD_c_enableLongDistanceMatching = 160,
        ZSTD_c_ldmHashLog                 = 161,
        ZSTD_c_ldmMinMatch                = 162,
        ZSTD_c_ldmBucketSizeLog           = 163,
        ZSTD_c_ldmHashRateLog             = 164,
        ZSTD_c_contentSizeFlag            = 200,
        ZSTD_c_checksumFlag               = 201,
        ZSTD_c_dictIDFlag                 = 202,
        ZSTD_c_nbWorkers                  = 400,
        ZSTD_c_jobSize                    = 401,
        ZSTD_c_overlapLog                 = 402,
        ZSTD_c_experimentalParam1         = 500,
        ZSTD_c_experimentalParam2         = 10,
        ZSTD_c_experimentalParam3         = 1000,
        ZSTD_c_experimentalParam4         = 1001,
        ZSTD_c_experimentalParam5         = 1002,
        ZSTD_c_experimentalParam7         = 1004,
        ZSTD_c_experimentalParam8         = 1005,
        ZSTD_c_experimentalParam9         = 1006,
        ZSTD_c_experimentalParam10        = 1007,
        ZSTD_c_experimentalParam11        = 1008,
        ZSTD_c_experimentalParam12        = 1009,
        ZSTD_c_experimentalParam13        = 1010,
        ZSTD_c_experimentalParam14        = 1011,
        ZSTD_c_experimentalParam15        = 1012,
        ZSTD_c_experimentalParam16        = 1013,
        ZSTD_c_experimentalParam17        = 1014,
        ZSTD_c_experimentalParam18        = 1015,
        ZSTD_c_experimentalParam19        = 1016,
        ZSTD_c_experimentalParam20        = 1017;

    public static final int
        ZSTD_reset_session_only           = 1,
        ZSTD_reset_parameters             = 2,
        ZSTD_reset_session_and_parameters = 3;

    public static final int
        ZSTD_d_windowLogMax       = 100,
        ZSTD_d_experimentalParam1 = 1000,
        ZSTD_d_experimentalParam2 = 1001,
        ZSTD_d_experimentalParam3 = 1002,
        ZSTD_d_experimentalParam4 = 1003,
        ZSTD_d_experimentalParam5 = 1004,
        ZSTD_d_experimentalParam6 = 1005;

    public static final int
        ZSTD_e_continue = 0,
        ZSTD_e_flush    = 1,
        ZSTD_e_end      = 2;

    public static final int
        ZSTD_dct_auto       = 0,
        ZSTD_dct_rawContent = 1,
        ZSTD_dct_fullDict   = 2;

    public static final int
        ZSTD_dlm_byCopy = 0,
        ZSTD_dlm_byRef  = 1;

    protected Zstd() {
        throw new UnsupportedOperationException();
    }

    // --- [ ZSTD_versionNumber ] ---

    /** {@code unsigned ZSTD_versionNumber(void)} */
    public static @NativeType("unsigned") int ZSTD_versionNumber() {
        return $.versionNumber();
    }

    // --- [ ZSTD_versionString ] ---

    /** {@code char const * ZSTD_versionString(void)} */
    public static @NativeType("char const *") String ZSTD_versionString() {
        var __result = $.versionString();
        return memASCII(__result);
    }

    // --- [ ZSTD_compress ] ---

    /** {@code size_t ZSTD_compress(void * dst, size_t dstCapacity, void const * src, size_t srcSize, int compressionLevel)} */
    public static @NativeType("size_t") long ZSTD_compress(@NativeType("void *") ByteBuffer dst, @NativeType("void const *") ByteBuffer src, int compressionLevel) {
        return $.compress(memAddress(dst), (long)dst.remaining(), memAddress(src), (long)src.remaining(), compressionLevel);
    }

    // --- [ ZSTD_decompress ] ---

    /** {@code size_t ZSTD_decompress(void * dst, size_t dstCapacity, void const * src, size_t compressedSize)} */
    public static @NativeType("size_t") long ZSTD_decompress(@NativeType("void *") ByteBuffer dst, @NativeType("void const *") ByteBuffer src) {
        return $.decompress(memAddress(dst), (long)dst.remaining(), memAddress(src), (long)src.remaining());
    }

    // --- [ ZSTD_getFrameContentSize ] ---

    /** {@code unsigned long long ZSTD_getFrameContentSize(void const * src, size_t srcSize)} */
    public static @NativeType("unsigned long long") long ZSTD_getFrameContentSize(@NativeType("void const *") ByteBuffer src) {
        return $.getFrameContentSize(memAddress(src), (long)src.remaining());
    }

    // --- [ ZSTD_findFrameCompressedSize ] ---

    /** {@code size_t ZSTD_findFrameCompressedSize(void const * src, size_t srcSize)} */
    public static @NativeType("size_t") long ZSTD_findFrameCompressedSize(@NativeType("void const *") ByteBuffer src) {
        return $.findFrameCompressedSize(memAddress(src), (long)src.remaining());
    }

    // --- [ ZSTD_getFrameHeader ] ---

    /** {@code size_t ZSTD_getFrameHeader(ZSTD_FrameHeader * zfhPtr, void const * src, size_t srcSize)} */
    public static @NativeType("size_t") long ZSTD_getFrameHeader(@NativeType("ZSTD_FrameHeader *") ZSTDFrameHeader zfhPtr, @NativeType("void const *") ByteBuffer src) {
        return $.getFrameHeader(zfhPtr.address(), memAddress(src), (long)src.remaining());
    }

    // --- [ ZSTD_compressBound ] ---

    /** {@code size_t ZSTD_compressBound(size_t srcSize)} */
    public static @NativeType("size_t") long ZSTD_compressBound(@NativeType("size_t") long srcSize) {
        return $.compressBound(srcSize);
    }

    // --- [ ZSTD_isError ] ---

    /** {@code unsigned int ZSTD_isError(size_t result)} */
    public static @NativeType("unsigned int") boolean ZSTD_isError(@NativeType("size_t") long result) {
        return $.isError(result);
    }

    // --- [ ZSTD_getErrorCode ] ---

    /** {@code ZSTD_ErrorCode ZSTD_getErrorCode(size_t functionResult)} */
    public static @NativeType("ZSTD_ErrorCode") int ZSTD_getErrorCode(@NativeType("size_t") long functionResult) {
        return $.getErrorCode(functionResult);
    }

    // --- [ ZSTD_getErrorName ] ---

    /** {@code char const * ZSTD_getErrorName(size_t result)} */
    public static @NativeType("char const *") String ZSTD_getErrorName(@NativeType("size_t") long result) {
        var __result = $.getErrorName(result);
        return memASCII(__result);
    }

    // --- [ ZSTD_minCLevel ] ---

    /** {@code int ZSTD_minCLevel(void)} */
    public static int ZSTD_minCLevel() {
        return $.minCLevel();
    }

    // --- [ ZSTD_maxCLevel ] ---

    /** {@code int ZSTD_maxCLevel(void)} */
    public static int ZSTD_maxCLevel() {
        return $.maxCLevel();
    }

    // --- [ ZSTD_defaultCLevel ] ---

    /** {@code int ZSTD_defaultCLevel(void)} */
    public static int ZSTD_defaultCLevel() {
        return $.defaultCLevel();
    }

    // --- [ ZSTD_createCCtx ] ---

    /** {@code ZSTD_CCtx * ZSTD_createCCtx(void)} */
    public static @NativeType("ZSTD_CCtx *") long ZSTD_createCCtx() {
        return $.createCCtx();
    }

    // --- [ ZSTD_freeCCtx ] ---

    /** {@code size_t ZSTD_freeCCtx(ZSTD_CCtx * cctx)} */
    public static @NativeType("size_t") long ZSTD_freeCCtx(@NativeType("ZSTD_CCtx *") long cctx) {
        return $.freeCCtx(cctx);
    }

    // --- [ ZSTD_compressCCtx ] ---

    /** {@code size_t ZSTD_compressCCtx(ZSTD_CCtx * ctx, void * dst, size_t dstCapacity, void const * src, size_t srcSize, int compressionLevel)} */
    public static @NativeType("size_t") long ZSTD_compressCCtx(@NativeType("ZSTD_CCtx *") long ctx, @NativeType("void *") ByteBuffer dst, @NativeType("void const *") ByteBuffer src, int compressionLevel) {
        return $.compressCCtx(ctx, memAddress(dst), (long)dst.remaining(), memAddress(src), (long)src.remaining(), compressionLevel);
    }

    // --- [ ZSTD_createDCtx ] ---

    /** {@code ZSTD_DCtx * ZSTD_createDCtx(void)} */
    public static @NativeType("ZSTD_DCtx *") long ZSTD_createDCtx() {
        return $.createDCtx();
    }

    // --- [ ZSTD_freeDCtx ] ---

    /** {@code size_t ZSTD_freeDCtx(ZSTD_DCtx * dctx)} */
    public static @NativeType("size_t") long ZSTD_freeDCtx(@NativeType("ZSTD_DCtx *") long dctx) {
        return $.freeDCtx(dctx);
    }

    // --- [ ZSTD_decompressDCtx ] ---

    /** {@code size_t ZSTD_decompressDCtx(ZSTD_DCtx * ctx, void * dst, size_t dstCapacity, void const * src, size_t srcSize)} */
    public static @NativeType("size_t") long ZSTD_decompressDCtx(@NativeType("ZSTD_DCtx *") long ctx, @NativeType("void *") ByteBuffer dst, @NativeType("void const *") ByteBuffer src) {
        return $.decompressDCtx(ctx, memAddress(dst), (long)dst.remaining(), memAddress(src), (long)src.remaining());
    }

    // --- [ ZSTD_cParam_getBounds ] ---

    /** {@code ZSTD_bounds ZSTD_cParam_getBounds(ZSTD_cParameter cParam)} */
    public static void nZSTD_cParam_getBounds(int cParam, long __result) {
        $.cParam_getBounds((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), cParam);
    }

    /** {@code ZSTD_bounds ZSTD_cParam_getBounds(ZSTD_cParameter cParam)} */
    public static @NativeType("ZSTD_bounds") ZSTDBounds ZSTD_cParam_getBounds(@NativeType("ZSTD_cParameter") int cParam, @NativeType("ZSTD_bounds") ZSTDBounds __result) {
        nZSTD_cParam_getBounds(cParam, __result.address());
        return __result;
    }

    // --- [ ZSTD_CCtx_setParameter ] ---

    /** {@code size_t ZSTD_CCtx_setParameter(ZSTD_CCtx * cctx, ZSTD_cParameter param, int value)} */
    public static @NativeType("size_t") long ZSTD_CCtx_setParameter(@NativeType("ZSTD_CCtx *") long cctx, @NativeType("ZSTD_cParameter") int param, int value) {
        return $.CCtx_setParameter(cctx, param, value);
    }

    // --- [ ZSTD_CCtx_setPledgedSrcSize ] ---

    /** {@code size_t ZSTD_CCtx_setPledgedSrcSize(ZSTD_CCtx * cctx, unsigned long long pledgedSrcSize)} */
    public static @NativeType("size_t") long ZSTD_CCtx_setPledgedSrcSize(@NativeType("ZSTD_CCtx *") long cctx, @NativeType("unsigned long long") long pledgedSrcSize) {
        return $.CCtx_setPledgedSrcSize(cctx, pledgedSrcSize);
    }

    // --- [ ZSTD_CCtx_reset ] ---

    /** {@code size_t ZSTD_CCtx_reset(ZSTD_CCtx * cctx, ZSTD_ResetDirective reset)} */
    public static @NativeType("size_t") long ZSTD_CCtx_reset(@NativeType("ZSTD_CCtx *") long cctx, @NativeType("ZSTD_ResetDirective") int reset) {
        return $.CCtx_reset(cctx, reset);
    }

    // --- [ ZSTD_compress2 ] ---

    /** {@code size_t ZSTD_compress2(ZSTD_CCtx * cctx, void * dst, size_t dstCapacity, void const * src, size_t srcSize)} */
    public static @NativeType("size_t") long ZSTD_compress2(@NativeType("ZSTD_CCtx *") long cctx, @NativeType("void *") ByteBuffer dst, @NativeType("void const *") ByteBuffer src) {
        return $.compress2(cctx, memAddress(dst), (long)dst.remaining(), memAddress(src), (long)src.remaining());
    }

    // --- [ ZSTD_dParam_getBounds ] ---

    /** {@code ZSTD_bounds ZSTD_dParam_getBounds(ZSTD_dParameter dParam)} */
    public static void nZSTD_dParam_getBounds(int dParam, long __result) {
        $.dParam_getBounds((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), dParam);
    }

    /** {@code ZSTD_bounds ZSTD_dParam_getBounds(ZSTD_dParameter dParam)} */
    public static @NativeType("ZSTD_bounds") ZSTDBounds ZSTD_dParam_getBounds(@NativeType("ZSTD_dParameter") int dParam, @NativeType("ZSTD_bounds") ZSTDBounds __result) {
        nZSTD_dParam_getBounds(dParam, __result.address());
        return __result;
    }

    // --- [ ZSTD_DCtx_setParameter ] ---

    /** {@code size_t ZSTD_DCtx_setParameter(ZSTD_DCtx * dctx, ZSTD_dParameter param, int value)} */
    public static @NativeType("size_t") long ZSTD_DCtx_setParameter(@NativeType("ZSTD_DCtx *") long dctx, @NativeType("ZSTD_dParameter") int param, int value) {
        return $.DCtx_setParameter(dctx, param, value);
    }

    // --- [ ZSTD_DCtx_reset ] ---

    /** {@code size_t ZSTD_DCtx_reset(ZSTD_DCtx * dctx, ZSTD_ResetDirective reset)} */
    public static @NativeType("size_t") long ZSTD_DCtx_reset(@NativeType("ZSTD_DCtx *") long dctx, @NativeType("ZSTD_ResetDirective") int reset) {
        return $.DCtx_reset(dctx, reset);
    }

    // --- [ ZSTD_createCStream ] ---

    /** {@code ZSTD_CStream * ZSTD_createCStream(void)} */
    public static @NativeType("ZSTD_CStream *") long ZSTD_createCStream() {
        return $.createCStream();
    }

    // --- [ ZSTD_freeCStream ] ---

    /** {@code size_t ZSTD_freeCStream(ZSTD_CStream * zcs)} */
    public static @NativeType("size_t") long ZSTD_freeCStream(@NativeType("ZSTD_CStream *") long zcs) {
        return $.freeCStream(zcs);
    }

    // --- [ ZSTD_compressStream2 ] ---

    /** {@code size_t ZSTD_compressStream2(ZSTD_CCtx * cctx, ZSTD_outBuffer * output, ZSTD_inBuffer * input, ZSTD_EndDirective endOp)} */
    public static long nZSTD_compressStream2(long cctx, long output, long input, int endOp) {
        if (CHECKS) {
            ZSTDOutBuffer.validate(output);
            ZSTDInBuffer.validate(input);
        }
        return $.compressStream2(cctx, output, input, endOp);
    }

    /** {@code size_t ZSTD_compressStream2(ZSTD_CCtx * cctx, ZSTD_outBuffer * output, ZSTD_inBuffer * input, ZSTD_EndDirective endOp)} */
    public static @NativeType("size_t") long ZSTD_compressStream2(@NativeType("ZSTD_CCtx *") long cctx, @NativeType("ZSTD_outBuffer *") ZSTDOutBuffer output, @NativeType("ZSTD_inBuffer *") ZSTDInBuffer input, @NativeType("ZSTD_EndDirective") int endOp) {
        return nZSTD_compressStream2(cctx, output.address(), input.address(), endOp);
    }

    // --- [ ZSTD_CStreamInSize ] ---

    /** {@code size_t ZSTD_CStreamInSize(void)} */
    public static @NativeType("size_t") long ZSTD_CStreamInSize() {
        return $.CStreamInSize();
    }

    // --- [ ZSTD_CStreamOutSize ] ---

    /** {@code size_t ZSTD_CStreamOutSize(void)} */
    public static @NativeType("size_t") long ZSTD_CStreamOutSize() {
        return $.CStreamOutSize();
    }

    // --- [ ZSTD_createDStream ] ---

    /** {@code ZSTD_DStream * ZSTD_createDStream(void)} */
    public static @NativeType("ZSTD_DStream *") long ZSTD_createDStream() {
        return $.createDStream();
    }

    // --- [ ZSTD_freeDStream ] ---

    /** {@code size_t ZSTD_freeDStream(ZSTD_DStream * zds)} */
    public static @NativeType("size_t") long ZSTD_freeDStream(@NativeType("ZSTD_DStream *") long zds) {
        return $.freeDStream(zds);
    }

    // --- [ ZSTD_decompressStream ] ---

    /** {@code size_t ZSTD_decompressStream(ZSTD_DStream * zds, ZSTD_outBuffer * output, ZSTD_inBuffer * input)} */
    public static long nZSTD_decompressStream(long zds, long output, long input) {
        if (CHECKS) {
            ZSTDOutBuffer.validate(output);
            ZSTDInBuffer.validate(input);
        }
        return $.decompressStream(zds, output, input);
    }

    /** {@code size_t ZSTD_decompressStream(ZSTD_DStream * zds, ZSTD_outBuffer * output, ZSTD_inBuffer * input)} */
    public static @NativeType("size_t") long ZSTD_decompressStream(@NativeType("ZSTD_DStream *") long zds, @NativeType("ZSTD_outBuffer *") ZSTDOutBuffer output, @NativeType("ZSTD_inBuffer *") ZSTDInBuffer input) {
        return nZSTD_decompressStream(zds, output.address(), input.address());
    }

    // --- [ ZSTD_DStreamInSize ] ---

    /** {@code size_t ZSTD_DStreamInSize(void)} */
    public static @NativeType("size_t") long ZSTD_DStreamInSize() {
        return $.DStreamInSize();
    }

    // --- [ ZSTD_DStreamOutSize ] ---

    /** {@code size_t ZSTD_DStreamOutSize(void)} */
    public static @NativeType("size_t") long ZSTD_DStreamOutSize() {
        return $.DStreamOutSize();
    }

    // --- [ ZSTD_compress_usingDict ] ---

    /** {@code size_t ZSTD_compress_usingDict(ZSTD_CCtx * ctx, void * dst, size_t dstCapacity, void const * src, size_t srcSize, void const * dict, size_t dictSize, int compressionLevel)} */
    public static @NativeType("size_t") long ZSTD_compress_usingDict(@NativeType("ZSTD_CCtx *") long ctx, @NativeType("void *") ByteBuffer dst, @NativeType("void const *") ByteBuffer src, @Nullable @NativeType("void const *") ByteBuffer dict, int compressionLevel) {
        return $.compress_usingDict(ctx, memAddress(dst), (long)dst.remaining(), memAddress(src), (long)src.remaining(), memAddressSafe(dict), (long)remainingSafe(dict), compressionLevel);
    }

    // --- [ ZSTD_decompress_usingDict ] ---

    /** {@code size_t ZSTD_decompress_usingDict(ZSTD_DCtx * dctx, void * dst, size_t dstCapacity, void const * src, size_t srcSize, void const * dict, size_t dictSize)} */
    public static @NativeType("size_t") long ZSTD_decompress_usingDict(@NativeType("ZSTD_DCtx *") long dctx, @NativeType("void *") ByteBuffer dst, @NativeType("void const *") ByteBuffer src, @Nullable @NativeType("void const *") ByteBuffer dict) {
        return $.decompress_usingDict(dctx, memAddress(dst), (long)dst.remaining(), memAddress(src), (long)src.remaining(), memAddressSafe(dict), (long)remainingSafe(dict));
    }

    // --- [ ZSTD_createCDict ] ---

    /** {@code ZSTD_CDict * ZSTD_createCDict(void const * dictBuffer, size_t dictSize, int compressionLevel)} */
    public static @NativeType("ZSTD_CDict *") long ZSTD_createCDict(@NativeType("void const *") ByteBuffer dictBuffer, int compressionLevel) {
        return $.createCDict(memAddress(dictBuffer), (long)dictBuffer.remaining(), compressionLevel);
    }

    // --- [ ZSTD_freeCDict ] ---

    /** {@code size_t ZSTD_freeCDict(ZSTD_CDict * CDict)} */
    public static @NativeType("size_t") long ZSTD_freeCDict(@NativeType("ZSTD_CDict *") long CDict) {
        return $.freeCDict(CDict);
    }

    // --- [ ZSTD_compress_usingCDict ] ---

    /** {@code size_t ZSTD_compress_usingCDict(ZSTD_CCtx * cctx, void * dst, size_t dstCapacity, void const * src, size_t srcSize, ZSTD_CDict const * cdict)} */
    public static @NativeType("size_t") long ZSTD_compress_usingCDict(@NativeType("ZSTD_CCtx *") long cctx, @NativeType("void *") ByteBuffer dst, @NativeType("void const *") ByteBuffer src, @NativeType("ZSTD_CDict const *") long cdict) {
        return $.compress_usingCDict(cctx, memAddress(dst), (long)dst.remaining(), memAddress(src), (long)src.remaining(), cdict);
    }

    // --- [ ZSTD_createDDict ] ---

    /** {@code ZSTD_DDict * ZSTD_createDDict(void const * dictBuffer, size_t dictSize)} */
    public static @NativeType("ZSTD_DDict *") long ZSTD_createDDict(@NativeType("void const *") ByteBuffer dictBuffer) {
        return $.createDDict(memAddress(dictBuffer), (long)dictBuffer.remaining());
    }

    // --- [ ZSTD_createDDict_byReference ] ---

    /** {@code ZSTD_DDict * ZSTD_createDDict_byReference(void const * dictBuffer, size_t dictSize)} */
    public static @NativeType("ZSTD_DDict *") long ZSTD_createDDict_byReference(@NativeType("void const *") ByteBuffer dictBuffer) {
        return $.createDDict_byReference(memAddress(dictBuffer), (long)dictBuffer.remaining());
    }

    // --- [ ZSTD_freeDDict ] ---

    /** {@code size_t ZSTD_freeDDict(ZSTD_DDict * ddict)} */
    public static @NativeType("size_t") long ZSTD_freeDDict(@NativeType("ZSTD_DDict *") long ddict) {
        return $.freeDDict(ddict);
    }

    // --- [ ZSTD_decompress_usingDDict ] ---

    /** {@code size_t ZSTD_decompress_usingDDict(ZSTD_DCtx * dctx, void * dst, size_t dstCapacity, void const * src, size_t srcSize, ZSTD_DDict const * ddict)} */
    public static @NativeType("size_t") long ZSTD_decompress_usingDDict(@NativeType("ZSTD_DCtx *") long dctx, @NativeType("void *") ByteBuffer dst, @NativeType("void const *") ByteBuffer src, @NativeType("ZSTD_DDict const *") long ddict) {
        return $.decompress_usingDDict(dctx, memAddress(dst), (long)dst.remaining(), memAddress(src), (long)src.remaining(), ddict);
    }

    // --- [ ZSTD_getDictID_fromDict ] ---

    /** {@code unsigned int ZSTD_getDictID_fromDict(void const * dict, size_t dictSize)} */
    public static @NativeType("unsigned int") int ZSTD_getDictID_fromDict(@NativeType("void const *") ByteBuffer dict) {
        return $.getDictID_fromDict(memAddress(dict), (long)dict.remaining());
    }

    // --- [ ZSTD_getDictID_fromCDict ] ---

    /** {@code unsigned ZSTD_getDictID_fromCDict(ZSTD_CDict const * cdict)} */
    public static @NativeType("unsigned") int ZSTD_getDictID_fromCDict(@NativeType("ZSTD_CDict const *") long cdict) {
        return $.getDictID_fromCDict(cdict);
    }

    // --- [ ZSTD_getDictID_fromDDict ] ---

    /** {@code unsigned int ZSTD_getDictID_fromDDict(ZSTD_DDict const * ddict)} */
    public static @NativeType("unsigned int") int ZSTD_getDictID_fromDDict(@NativeType("ZSTD_DDict const *") long ddict) {
        return $.getDictID_fromDDict(ddict);
    }

    // --- [ ZSTD_getDictID_fromFrame ] ---

    /** {@code unsigned int ZSTD_getDictID_fromFrame(void const * src, size_t srcSize)} */
    public static @NativeType("unsigned int") int ZSTD_getDictID_fromFrame(@NativeType("void const *") ByteBuffer src) {
        return $.getDictID_fromFrame(memAddress(src), (long)src.remaining());
    }

    // --- [ ZSTD_CCtx_loadDictionary ] ---

    /** {@code size_t ZSTD_CCtx_loadDictionary(ZSTD_CCtx * cctx, void const * dict, size_t dictSize)} */
    public static @NativeType("size_t") long ZSTD_CCtx_loadDictionary(@NativeType("ZSTD_CCtx *") long cctx, @Nullable @NativeType("void const *") ByteBuffer dict) {
        return $.CCtx_loadDictionary(cctx, memAddressSafe(dict), (long)remainingSafe(dict));
    }

    // --- [ ZSTD_CCtx_loadDictionary_advanced ] ---

    /** {@code size_t ZSTD_CCtx_loadDictionary_advanced(ZSTD_CCtx * cctx, void const * dict, size_t dictSize, ZSTD_dictLoadMethod_e dictLoadMethod, ZSTD_dictContentType_e dictContentType)} */
    public static @NativeType("size_t") long ZSTD_CCtx_loadDictionary_advanced(@NativeType("ZSTD_CCtx *") long cctx, @Nullable @NativeType("void const *") ByteBuffer dict, @NativeType("ZSTD_dictLoadMethod_e") int dictLoadMethod, @NativeType("ZSTD_dictContentType_e") int dictContentType) {
        return $.CCtx_loadDictionary_advanced(cctx, memAddressSafe(dict), (long)remainingSafe(dict), dictLoadMethod, dictContentType);
    }

    // --- [ ZSTD_CCtx_refCDict ] ---

    /** {@code size_t ZSTD_CCtx_refCDict(ZSTD_CCtx * cctx, ZSTD_CDict const * cdict)} */
    public static @NativeType("size_t") long ZSTD_CCtx_refCDict(@NativeType("ZSTD_CCtx *") long cctx, @NativeType("ZSTD_CDict const *") long cdict) {
        return $.CCtx_refCDict(cctx, cdict);
    }

    // --- [ ZSTD_CCtx_refPrefix ] ---

    /** {@code size_t ZSTD_CCtx_refPrefix(ZSTD_CCtx * cctx, void const * prefix, size_t prefixSize)} */
    public static @NativeType("size_t") long ZSTD_CCtx_refPrefix(@NativeType("ZSTD_CCtx *") long cctx, @Nullable @NativeType("void const *") ByteBuffer prefix) {
        return $.CCtx_refPrefix(cctx, memAddressSafe(prefix), (long)remainingSafe(prefix));
    }

    // --- [ ZSTD_DCtx_loadDictionary ] ---

    /** {@code size_t ZSTD_DCtx_loadDictionary(ZSTD_DCtx * dctx, void const * dict, size_t dictSize)} */
    public static @NativeType("size_t") long ZSTD_DCtx_loadDictionary(@NativeType("ZSTD_DCtx *") long dctx, @Nullable @NativeType("void const *") ByteBuffer dict) {
        return $.DCtx_loadDictionary(dctx, memAddressSafe(dict), (long)remainingSafe(dict));
    }

    // --- [ ZSTD_DCtx_loadDictionary_advanced ] ---

    /** {@code size_t ZSTD_DCtx_loadDictionary_advanced(ZSTD_DCtx * dctx, void const * dict, size_t dictSize, ZSTD_dictLoadMethod_e dictLoadMethod, ZSTD_dictContentType_e dictContentType)} */
    public static @NativeType("size_t") long ZSTD_DCtx_loadDictionary_advanced(@NativeType("ZSTD_DCtx *") long dctx, @Nullable @NativeType("void const *") ByteBuffer dict, @NativeType("ZSTD_dictLoadMethod_e") int dictLoadMethod, @NativeType("ZSTD_dictContentType_e") int dictContentType) {
        return $.DCtx_loadDictionary_advanced(dctx, memAddressSafe(dict), (long)remainingSafe(dict), dictLoadMethod, dictContentType);
    }

    // --- [ ZSTD_DCtx_refDDict ] ---

    /** {@code size_t ZSTD_DCtx_refDDict(ZSTD_DCtx * dctx, ZSTD_DDict const * ddict)} */
    public static @NativeType("size_t") long ZSTD_DCtx_refDDict(@NativeType("ZSTD_DCtx *") long dctx, @NativeType("ZSTD_DDict const *") long ddict) {
        return $.DCtx_refDDict(dctx, ddict);
    }

    // --- [ ZSTD_DCtx_refPrefix ] ---

    /** {@code size_t ZSTD_DCtx_refPrefix(ZSTD_DCtx * dctx, void const * prefix, size_t prefixSize)} */
    public static @NativeType("size_t") long ZSTD_DCtx_refPrefix(@NativeType("ZSTD_DCtx *") long dctx, @NativeType("void const *") ByteBuffer prefix) {
        return $.DCtx_refPrefix(dctx, memAddress(prefix), (long)prefix.remaining());
    }

    // --- [ ZSTD_sizeof_CCtx ] ---

    /** {@code size_t ZSTD_sizeof_CCtx(ZSTD_CCtx const * cctx)} */
    public static @NativeType("size_t") long ZSTD_sizeof_CCtx(@NativeType("ZSTD_CCtx const *") long cctx) {
        return $.sizeof_CCtx(cctx);
    }

    // --- [ ZSTD_sizeof_DCtx ] ---

    /** {@code size_t ZSTD_sizeof_DCtx(ZSTD_DCtx const * dctx)} */
    public static @NativeType("size_t") long ZSTD_sizeof_DCtx(@NativeType("ZSTD_DCtx const *") long dctx) {
        return $.sizeof_DCtx(dctx);
    }

    // --- [ ZSTD_sizeof_CStream ] ---

    /** {@code size_t ZSTD_sizeof_CStream(ZSTD_CStream const * zcs)} */
    public static @NativeType("size_t") long ZSTD_sizeof_CStream(@NativeType("ZSTD_CStream const *") long zcs) {
        return $.sizeof_CStream(zcs);
    }

    // --- [ ZSTD_sizeof_DStream ] ---

    /** {@code size_t ZSTD_sizeof_DStream(ZSTD_DStream const * zds)} */
    public static @NativeType("size_t") long ZSTD_sizeof_DStream(@NativeType("ZSTD_DStream const *") long zds) {
        return $.sizeof_DStream(zds);
    }

    // --- [ ZSTD_sizeof_CDict ] ---

    /** {@code size_t ZSTD_sizeof_CDict(ZSTD_CDict const * cdict)} */
    public static @NativeType("size_t") long ZSTD_sizeof_CDict(@NativeType("ZSTD_CDict const *") long cdict) {
        return $.sizeof_CDict(cdict);
    }

    // --- [ ZSTD_sizeof_DDict ] ---

    /** {@code size_t ZSTD_sizeof_DDict(ZSTD_DDict const * ddict)} */
    public static @NativeType("size_t") long ZSTD_sizeof_DDict(@NativeType("ZSTD_DDict const *") long ddict) {
        return $.sizeof_DDict(ddict);
    }

    /** Pure Java version of {@link #ZSTD_compressBound}. */
    public static long ZSTD_COMPRESSBOUND(long srcSize) {
        /* this formula ensures that bound(A) + bound(B) <= bound(A+B) as long as A and B >= 128 KB */
        return srcSize
            + (srcSize >> 8)
            + (srcSize < (128 << 10)
                ? (128 << 10) - srcSize >> 11 /* margin, from 64 to 0 */
                : 0
            );
    }

}