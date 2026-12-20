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
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class LZ4Frame {

    public static final Binding $ = ffmGenerate(Binding.class, LZ4.LIBRARY_CONFIG);

    @FFMPrefix("LZ4F_")
    public interface Binding {
        @FFMBooleanInt boolean isError(long code);
        @FFMPointer long getErrorName(long code);
        long compressFrame(@FFMPointer long dstBuffer, long dstCapacity, @FFMPointer long srcBuffer, long srcSize, @FFMNullable @FFMPointer long preferencesPtr);
        long compressFrameBound(long srcSize, @FFMNullable @FFMPointer long preferencesPtr);
        int compressionLevel_max();
        int getVersion();
        long createCompressionContext(@FFMPointer long cctxPtr, @FFMUnsigned int version);
        long freeCompressionContext(@FFMNullable @FFMPointer long cctx);
        long compressBegin(@FFMPointer long cctx, @FFMPointer long dstBuffer, long dstCapacity, @FFMNullable @FFMPointer long prefsPtr);
        long compressBound(long srcSize, @FFMNullable @FFMPointer long prefsPtr);
        long compressUpdate(@FFMPointer long cctx, @FFMPointer long dstBuffer, long dstCapacity, @FFMPointer long srcBuffer, long srcSize, @FFMNullable @FFMPointer long cOptPtr);
        long flush(@FFMPointer long cctx, @FFMPointer long dstBuffer, long dstCapacity, @FFMNullable @FFMPointer long cOptPtr);
        long compressEnd(@FFMPointer long cctx, @FFMPointer long dstBuffer, long dstCapacity, @FFMNullable @FFMPointer long cOptPtr);
        long createDecompressionContext(@FFMPointer long dctxPtr, @FFMUnsigned int version);
        long freeDecompressionContext(@FFMPointer long dctx);
        long headerSize(@FFMPointer long src, long srcSize);
        long getFrameInfo(@FFMPointer long dctx, @FFMPointer long frameInfoPtr, @FFMPointer long srcBuffer, @FFMPointer long srcSizePtr);
        long decompress(@FFMPointer long dctx, @FFMPointer long dstBuffer, @FFMPointer long dstSizePtr, @FFMPointer long srcBuffer, @FFMPointer long srcSizePtr, @FFMNullable @FFMPointer long dOptPtr);
        void resetDecompressionContext(@FFMPointer long dctx);
        int getErrorCode(long functionResult);
        long compressBegin_usingDict(@FFMPointer long cctx, @FFMPointer long dstBuffer, long dstCapacity, @FFMPointer long dictBuffer, long dictSize, @FFMNullable @FFMPointer long prefsPtr);
        long decompress_usingDict(@FFMPointer long dctxPtr, @FFMPointer long dstBuffer, @FFMPointer long dstSizePtr, @FFMPointer long srcBuffer, @FFMPointer long srcSizePtr, @FFMPointer long dict, long dictSize, @FFMNullable @FFMPointer long decompressOptionsPtr);
        @FFMPointer long createCDict(@FFMPointer long dictBuffer, long dictSize);
        void freeCDict(@FFMPointer long CDict);
        long compressFrame_usingCDict(@FFMPointer long cctx, @FFMPointer long dst, long dstCapacity, @FFMPointer long src, long srcSize, @FFMNullable @FFMPointer long cdict, @FFMNullable @FFMPointer long preferencesPtr);
        long compressBegin_usingCDict(@FFMPointer long cctx, @FFMPointer long dstBuffer, long dstCapacity, @FFMPointer long cdict, @FFMNullable @FFMPointer long prefsPtr);
        long getBlockSize(@FFMUnsigned int blockSizeID);
        int getMaxNbWorkers();
        long uncompressedUpdate(@FFMPointer long cctx, @FFMPointer long dstBuffer, long dstCapacity, @FFMPointer long srcBuffer, long srcSize, @FFMNullable @FFMPointer long cOptPtr);
        long resumeFrame(@FFMPointer long dctx, @FFMPointer long frameInfo, long decodedPos, @FFMNullable @FFMPointer long dict, long dictSize);
        @FFMPointer long createCompressionContext_advanced(@FFMByValue LZ4FCustomMem.FFM customMem, @FFMUnsigned int version);
        @FFMPointer long createDecompressionContext_advanced(@FFMByValue LZ4FCustomMem.FFM customMem, @FFMUnsigned int version);
        @FFMPointer long createCDict_advanced(@FFMByValue LZ4FCustomMem.FFM customMem, @FFMPointer long dictBuffer, long dictSize);
        long cctx_size(@FFMNullable @FFMPointer long cctx);
        long dctx_size(@FFMNullable @FFMPointer long dctx);
    }

    public static final int LZ4F_VERSION = 100;

    public static final int LZ4F_HEADER_SIZE_MIN = 7;

    public static final int LZ4F_HEADER_SIZE_MAX = 19;

    public static final int LZ4F_BLOCK_HEADER_SIZE = 4;

    public static final int LZ4F_BLOCK_CHECKSUM_SIZE = 4;

    public static final int LZ4F_CONTENT_CHECKSUM_SIZE = 4;

    public static final int LZ4F_ENDMARK_SIZE = 4;

    public static final int
        LZ4F_default  = 0,
        LZ4F_max64KB  = 4,
        LZ4F_max256KB = 5,
        LZ4F_max1MB   = 6,
        LZ4F_max4MB   = 7;

    public static final int
        LZ4F_blockLinked      = 0,
        LZ4F_blockIndependent = 1;

    public static final int
        LZ4F_noContentChecksum      = 0,
        LZ4F_contentChecksumEnabled = 1;

    public static final int
        LZ4F_noBlockChecksum      = 0,
        LZ4F_blockChecksumEnabled = 1;

    public static final int
        LZ4F_frame          = 0,
        LZ4F_skippableFrame = 1;

    public static final int
        LZ4F_srcUnstable         = 0,
        LZ4F_srcStable           = 1,
        LZ4F_srcStableUntilFlush = 2;

    public static final int LZ4F_MAGICNUMBER = 0x184D2204;

    public static final int LZ4F_MAGIC_SKIPPABLE_START = 0x184D2A50;

    public static final int LZ4F_MIN_SIZE_TO_KNOW_HEADER_LENGTH = 5;

    public static final int
        LZ4F_OK_NoError                           = 0,
        LZ4F_ERROR_GENERIC                        = 1,
        LZ4F_ERROR_maxBlockSize_invalid           = 2,
        LZ4F_ERROR_blockMode_invalid              = 3,
        LZ4F_ERROR_parameter_invalid              = 4,
        LZ4F_ERROR_compressionLevel_invalid       = 5,
        LZ4F_ERROR_headerVersion_wrong            = 6,
        LZ4F_ERROR_blockChecksum_invalid          = 7,
        LZ4F_ERROR_reservedFlag_set               = 8,
        LZ4F_ERROR_allocation_failed              = 9,
        LZ4F_ERROR_srcSize_tooLarge               = 10,
        LZ4F_ERROR_dstCapacity_tooSmall           = 11,
        LZ4F_ERROR_frameHeader_incomplete         = 12,
        LZ4F_ERROR_frameType_unknown              = 13,
        LZ4F_ERROR_frameSize_wrong                = 14,
        LZ4F_ERROR_srcPtr_wrong                   = 15,
        LZ4F_ERROR_decompressionFailed            = 16,
        LZ4F_ERROR_headerChecksum_invalid         = 17,
        LZ4F_ERROR_contentChecksum_invalid        = 18,
        LZ4F_ERROR_frameDecoding_alreadyStarted   = 19,
        LZ4F_ERROR_compressionState_uninitialized = 20,
        LZ4F_ERROR_parameter_null                 = 21,
        LZ4F_ERROR_io_write                       = 22,
        LZ4F_ERROR_io_read                        = 23,
        LZ4F_ERROR_maxCode                        = 24;

    public static final int LZ4F_ERROR_dstMaxSize_tooSmall = LZ4F_ERROR_dstCapacity_tooSmall;

    protected LZ4Frame() {
        throw new UnsupportedOperationException();
    }

    // --- [ LZ4F_isError ] ---

    /** {@code unsigned LZ4F_isError(LZ4F_errorCode_t code)} */
    public static @NativeType("unsigned") boolean LZ4F_isError(@NativeType("LZ4F_errorCode_t") long code) {
        return $.isError(code);
    }

    // --- [ LZ4F_getErrorName ] ---

    /** {@code char const * LZ4F_getErrorName(LZ4F_errorCode_t code)} */
    public static @Nullable @NativeType("char const *") String LZ4F_getErrorName(@NativeType("LZ4F_errorCode_t") long code) {
        var __result = $.getErrorName(code);
        return memASCIISafe(__result);
    }

    // --- [ LZ4F_compressFrame ] ---

    /** {@code size_t LZ4F_compressFrame(void * dstBuffer, size_t dstCapacity, void const * srcBuffer, size_t srcSize, LZ4F_preferences_t const * preferencesPtr)} */
    public static @NativeType("size_t") long LZ4F_compressFrame(@NativeType("void *") ByteBuffer dstBuffer, @NativeType("void const *") ByteBuffer srcBuffer, @Nullable @NativeType("LZ4F_preferences_t const *") LZ4FPreferences preferencesPtr) {
        return $.compressFrame(memAddress(dstBuffer), (long)dstBuffer.remaining(), memAddress(srcBuffer), (long)srcBuffer.remaining(), memAddressSafe(preferencesPtr));
    }

    // --- [ LZ4F_compressFrameBound ] ---

    /** {@code size_t LZ4F_compressFrameBound(size_t srcSize, LZ4F_preferences_t const * preferencesPtr)} */
    public static @NativeType("size_t") long LZ4F_compressFrameBound(@NativeType("size_t") long srcSize, @Nullable @NativeType("LZ4F_preferences_t const *") LZ4FPreferences preferencesPtr) {
        return $.compressFrameBound(srcSize, memAddressSafe(preferencesPtr));
    }

    // --- [ LZ4F_compressionLevel_max ] ---

    /** {@code int LZ4F_compressionLevel_max(void)} */
    public static int LZ4F_compressionLevel_max() {
        return $.compressionLevel_max();
    }

    // --- [ LZ4F_getVersion ] ---

    /** {@code unsigned LZ4F_getVersion(void)} */
    public static @NativeType("unsigned") int LZ4F_getVersion() {
        return $.getVersion();
    }

    // --- [ LZ4F_createCompressionContext ] ---

    /** {@code LZ4F_errorCode_t LZ4F_createCompressionContext(LZ4F_cctx ** cctxPtr, unsigned version)} */
    public static @NativeType("LZ4F_errorCode_t") long LZ4F_createCompressionContext(@NativeType("LZ4F_cctx **") PointerBuffer cctxPtr, @NativeType("unsigned") int version) {
        if (CHECKS) {
            check(cctxPtr, 1);
        }
        return $.createCompressionContext(memAddress(cctxPtr), version);
    }

    // --- [ LZ4F_freeCompressionContext ] ---

    /** {@code LZ4F_errorCode_t LZ4F_freeCompressionContext(LZ4F_cctx * cctx)} */
    public static @NativeType("LZ4F_errorCode_t") long LZ4F_freeCompressionContext(@NativeType("LZ4F_cctx *") long cctx) {
        return $.freeCompressionContext(cctx);
    }

    // --- [ LZ4F_compressBegin ] ---

    /** {@code size_t LZ4F_compressBegin(LZ4F_cctx * cctx, void * dstBuffer, size_t dstCapacity, LZ4F_preferences_t const * prefsPtr)} */
    public static @NativeType("size_t") long LZ4F_compressBegin(@NativeType("LZ4F_cctx *") long cctx, @NativeType("void *") ByteBuffer dstBuffer, @Nullable @NativeType("LZ4F_preferences_t const *") LZ4FPreferences prefsPtr) {
        return $.compressBegin(cctx, memAddress(dstBuffer), (long)dstBuffer.remaining(), memAddressSafe(prefsPtr));
    }

    // --- [ LZ4F_compressBound ] ---

    /** {@code size_t LZ4F_compressBound(size_t srcSize, LZ4F_preferences_t const * prefsPtr)} */
    public static @NativeType("size_t") long LZ4F_compressBound(@NativeType("size_t") long srcSize, @Nullable @NativeType("LZ4F_preferences_t const *") LZ4FPreferences prefsPtr) {
        return $.compressBound(srcSize, memAddressSafe(prefsPtr));
    }

    // --- [ LZ4F_compressUpdate ] ---

    /** {@code size_t LZ4F_compressUpdate(LZ4F_cctx * cctx, void * dstBuffer, size_t dstCapacity, void const * srcBuffer, size_t srcSize, LZ4F_compressOptions_t const * cOptPtr)} */
    public static @NativeType("size_t") long LZ4F_compressUpdate(@NativeType("LZ4F_cctx *") long cctx, @NativeType("void *") ByteBuffer dstBuffer, @NativeType("void const *") ByteBuffer srcBuffer, @Nullable @NativeType("LZ4F_compressOptions_t const *") LZ4FCompressOptions cOptPtr) {
        return $.compressUpdate(cctx, memAddress(dstBuffer), (long)dstBuffer.remaining(), memAddress(srcBuffer), (long)srcBuffer.remaining(), memAddressSafe(cOptPtr));
    }

    // --- [ LZ4F_flush ] ---

    /** {@code size_t LZ4F_flush(LZ4F_cctx * cctx, void * dstBuffer, size_t dstCapacity, LZ4F_compressOptions_t const * cOptPtr)} */
    public static @NativeType("size_t") long LZ4F_flush(@NativeType("LZ4F_cctx *") long cctx, @NativeType("void *") ByteBuffer dstBuffer, @Nullable @NativeType("LZ4F_compressOptions_t const *") LZ4FCompressOptions cOptPtr) {
        return $.flush(cctx, memAddress(dstBuffer), (long)dstBuffer.remaining(), memAddressSafe(cOptPtr));
    }

    // --- [ LZ4F_compressEnd ] ---

    /** {@code size_t LZ4F_compressEnd(LZ4F_cctx * cctx, void * dstBuffer, size_t dstCapacity, LZ4F_compressOptions_t const * cOptPtr)} */
    public static @NativeType("size_t") long LZ4F_compressEnd(@NativeType("LZ4F_cctx *") long cctx, @NativeType("void *") ByteBuffer dstBuffer, @Nullable @NativeType("LZ4F_compressOptions_t const *") LZ4FCompressOptions cOptPtr) {
        return $.compressEnd(cctx, memAddress(dstBuffer), (long)dstBuffer.remaining(), memAddressSafe(cOptPtr));
    }

    // --- [ LZ4F_createDecompressionContext ] ---

    /** {@code LZ4F_errorCode_t LZ4F_createDecompressionContext(LZ4F_dctx ** dctxPtr, unsigned version)} */
    public static @NativeType("LZ4F_errorCode_t") long LZ4F_createDecompressionContext(@NativeType("LZ4F_dctx **") PointerBuffer dctxPtr, @NativeType("unsigned") int version) {
        if (CHECKS) {
            check(dctxPtr, 1);
        }
        return $.createDecompressionContext(memAddress(dctxPtr), version);
    }

    // --- [ LZ4F_freeDecompressionContext ] ---

    /** {@code LZ4F_errorCode_t LZ4F_freeDecompressionContext(LZ4F_dctx * dctx)} */
    public static @NativeType("LZ4F_errorCode_t") long LZ4F_freeDecompressionContext(@NativeType("LZ4F_dctx *") long dctx) {
        return $.freeDecompressionContext(dctx);
    }

    // --- [ LZ4F_headerSize ] ---

    /** {@code size_t LZ4F_headerSize(void const * src, size_t srcSize)} */
    public static @NativeType("size_t") long LZ4F_headerSize(@NativeType("void const *") ByteBuffer src) {
        return $.headerSize(memAddress(src), (long)src.remaining());
    }

    // --- [ LZ4F_getFrameInfo ] ---

    /** {@code size_t LZ4F_getFrameInfo(LZ4F_dctx * dctx, LZ4F_frameInfo_t * frameInfoPtr, void const * srcBuffer, size_t * srcSizePtr)} */
    public static @NativeType("size_t") long LZ4F_getFrameInfo(@NativeType("LZ4F_dctx *") long dctx, @NativeType("LZ4F_frameInfo_t *") LZ4FFrameInfo frameInfoPtr, @NativeType("void const *") ByteBuffer srcBuffer, @NativeType("size_t *") PointerBuffer srcSizePtr) {
        if (CHECKS) {
            check(srcSizePtr, 1);
            check(srcBuffer, srcSizePtr.get(srcSizePtr.position()));
        }
        return $.getFrameInfo(dctx, frameInfoPtr.address(), memAddress(srcBuffer), memAddress(srcSizePtr));
    }

    // --- [ LZ4F_decompress ] ---

    /** {@code size_t LZ4F_decompress(LZ4F_dctx * dctx, void * dstBuffer, size_t * dstSizePtr, void const * srcBuffer, size_t * srcSizePtr, LZ4F_decompressOptions_t const * dOptPtr)} */
    public static @NativeType("size_t") long LZ4F_decompress(@NativeType("LZ4F_dctx *") long dctx, @NativeType("void *") ByteBuffer dstBuffer, @NativeType("size_t *") PointerBuffer dstSizePtr, @NativeType("void const *") ByteBuffer srcBuffer, @NativeType("size_t *") PointerBuffer srcSizePtr, @Nullable @NativeType("LZ4F_decompressOptions_t const *") LZ4FDecompressOptions dOptPtr) {
        if (CHECKS) {
            check(dstSizePtr, 1);
            check(dstBuffer, dstSizePtr.get(dstSizePtr.position()));
            check(srcSizePtr, 1);
            check(srcBuffer, srcSizePtr.get(srcSizePtr.position()));
        }
        return $.decompress(dctx, memAddress(dstBuffer), memAddress(dstSizePtr), memAddress(srcBuffer), memAddress(srcSizePtr), memAddressSafe(dOptPtr));
    }

    // --- [ LZ4F_resetDecompressionContext ] ---

    /** {@code void LZ4F_resetDecompressionContext(LZ4F_dctx * dctx)} */
    public static void LZ4F_resetDecompressionContext(@NativeType("LZ4F_dctx *") long dctx) {
        $.resetDecompressionContext(dctx);
    }

    // --- [ LZ4F_getErrorCode ] ---

    /** {@code LZ4F_errorCodes LZ4F_getErrorCode(size_t functionResult)} */
    public static @NativeType("LZ4F_errorCodes") int LZ4F_getErrorCode(@NativeType("size_t") long functionResult) {
        return $.getErrorCode(functionResult);
    }

    // --- [ LZ4F_compressBegin_usingDict ] ---

    /** {@code size_t LZ4F_compressBegin_usingDict(LZ4F_cctx * cctx, void * dstBuffer, size_t dstCapacity, void const * dictBuffer, size_t dictSize, LZ4F_preferences_t const * prefsPtr)} */
    public static @NativeType("size_t") long LZ4F_compressBegin_usingDict(@NativeType("LZ4F_cctx *") long cctx, @NativeType("void *") ByteBuffer dstBuffer, @NativeType("void const *") ByteBuffer dictBuffer, @Nullable @NativeType("LZ4F_preferences_t const *") LZ4FPreferences prefsPtr) {
        return $.compressBegin_usingDict(cctx, memAddress(dstBuffer), (long)dstBuffer.remaining(), memAddress(dictBuffer), (long)dictBuffer.remaining(), memAddressSafe(prefsPtr));
    }

    // --- [ LZ4F_decompress_usingDict ] ---

    /** {@code size_t LZ4F_decompress_usingDict(LZ4F_dctx * dctxPtr, void * dstBuffer, size_t * dstSizePtr, void const * srcBuffer, size_t * srcSizePtr, void const * dict, size_t dictSize, LZ4F_decompressOptions_t const * decompressOptionsPtr)} */
    public static @NativeType("size_t") long LZ4F_decompress_usingDict(@NativeType("LZ4F_dctx *") long dctxPtr, @NativeType("void *") ByteBuffer dstBuffer, @NativeType("size_t *") PointerBuffer dstSizePtr, @NativeType("void const *") ByteBuffer srcBuffer, @NativeType("size_t *") PointerBuffer srcSizePtr, @NativeType("void const *") ByteBuffer dict, @Nullable @NativeType("LZ4F_decompressOptions_t const *") LZ4FDecompressOptions decompressOptionsPtr) {
        if (CHECKS) {
            check(dstSizePtr, 1);
            check(dstBuffer, dstSizePtr.get(dstSizePtr.position()));
            check(srcSizePtr, 1);
            check(srcBuffer, srcSizePtr.get(srcSizePtr.position()));
        }
        return $.decompress_usingDict(dctxPtr, memAddress(dstBuffer), memAddress(dstSizePtr), memAddress(srcBuffer), memAddress(srcSizePtr), memAddress(dict), (long)dict.remaining(), memAddressSafe(decompressOptionsPtr));
    }

    // --- [ LZ4F_createCDict ] ---

    /** {@code LZ4F_CDict * LZ4F_createCDict(void const * dictBuffer, size_t dictSize)} */
    public static @NativeType("LZ4F_CDict *") long LZ4F_createCDict(@NativeType("void const *") ByteBuffer dictBuffer) {
        return $.createCDict(memAddress(dictBuffer), (long)dictBuffer.remaining());
    }

    // --- [ LZ4F_freeCDict ] ---

    /** {@code void LZ4F_freeCDict(LZ4F_CDict * CDict)} */
    public static void LZ4F_freeCDict(@NativeType("LZ4F_CDict *") long CDict) {
        $.freeCDict(CDict);
    }

    // --- [ LZ4F_compressFrame_usingCDict ] ---

    /** {@code size_t LZ4F_compressFrame_usingCDict(LZ4F_cctx * cctx, void * dst, size_t dstCapacity, void const * src, size_t srcSize, LZ4F_CDict const * cdict, LZ4F_preferences_t const * preferencesPtr)} */
    public static @NativeType("size_t") long LZ4F_compressFrame_usingCDict(@NativeType("LZ4F_cctx *") long cctx, @NativeType("void *") ByteBuffer dst, @NativeType("void const *") ByteBuffer src, @NativeType("LZ4F_CDict const *") long cdict, @Nullable @NativeType("LZ4F_preferences_t const *") LZ4FPreferences preferencesPtr) {
        return $.compressFrame_usingCDict(cctx, memAddress(dst), (long)dst.remaining(), memAddress(src), (long)src.remaining(), cdict, memAddressSafe(preferencesPtr));
    }

    // --- [ LZ4F_compressBegin_usingCDict ] ---

    /** {@code size_t LZ4F_compressBegin_usingCDict(LZ4F_cctx * cctx, void * dstBuffer, size_t dstCapacity, LZ4F_CDict const * cdict, LZ4F_preferences_t const * prefsPtr)} */
    public static @NativeType("size_t") long LZ4F_compressBegin_usingCDict(@NativeType("LZ4F_cctx *") long cctx, @NativeType("void *") ByteBuffer dstBuffer, @NativeType("LZ4F_CDict const *") long cdict, @Nullable @NativeType("LZ4F_preferences_t const *") LZ4FPreferences prefsPtr) {
        return $.compressBegin_usingCDict(cctx, memAddress(dstBuffer), (long)dstBuffer.remaining(), cdict, memAddressSafe(prefsPtr));
    }

    // --- [ LZ4F_getBlockSize ] ---

    /** {@code size_t LZ4F_getBlockSize(LZ4F_blockSizeID_t blockSizeID)} */
    public static @NativeType("size_t") long LZ4F_getBlockSize(@NativeType("LZ4F_blockSizeID_t") int blockSizeID) {
        return $.getBlockSize(blockSizeID);
    }

    // --- [ LZ4F_getMaxNbWorkers ] ---

    /** {@code unsigned LZ4F_getMaxNbWorkers(void)} */
    public static @NativeType("unsigned") int LZ4F_getMaxNbWorkers() {
        return $.getMaxNbWorkers();
    }

    // --- [ LZ4F_uncompressedUpdate ] ---

    /** {@code size_t LZ4F_uncompressedUpdate(LZ4F_cctx * cctx, void * dstBuffer, size_t dstCapacity, void const * srcBuffer, size_t srcSize, LZ4F_compressOptions_t const * cOptPtr)} */
    @Deprecated
    public static @NativeType("size_t") long LZ4F_uncompressedUpdate(@NativeType("LZ4F_cctx *") long cctx, @NativeType("void *") ByteBuffer dstBuffer, @NativeType("void const *") ByteBuffer srcBuffer, @Nullable @NativeType("LZ4F_compressOptions_t const *") LZ4FCompressOptions cOptPtr) {
        return $.uncompressedUpdate(cctx, memAddress(dstBuffer), (long)dstBuffer.remaining(), memAddress(srcBuffer), (long)srcBuffer.remaining(), memAddressSafe(cOptPtr));
    }

    // --- [ LZ4F_resumeFrame ] ---

    /** {@code size_t LZ4F_resumeFrame(LZ4F_dctx * dctx, LZ4F_frameInfo_t const * frameInfo, unsigned long long decodedPos, void const * dict, size_t dictSize)} */
    public static @NativeType("size_t") long LZ4F_resumeFrame(@NativeType("LZ4F_dctx *") long dctx, @NativeType("LZ4F_frameInfo_t const *") LZ4FFrameInfo frameInfo, @NativeType("unsigned long long") long decodedPos, @Nullable @NativeType("void const *") ByteBuffer dict) {
        return $.resumeFrame(dctx, frameInfo.address(), decodedPos, memAddressSafe(dict), (long)remainingSafe(dict));
    }

    // --- [ LZ4F_createCompressionContext_advanced ] ---

    /** {@code LZ4F_cctx * LZ4F_createCompressionContext_advanced(LZ4F_CustomMem customMem, unsigned version)} */
    public static long nLZ4F_createCompressionContext_advanced(long customMem, int version) {
        return $.createCompressionContext_advanced(LZ4FCustomMem.$.ofAddress(customMem), version);
    }

    /** {@code LZ4F_cctx * LZ4F_createCompressionContext_advanced(LZ4F_CustomMem customMem, unsigned version)} */
    public static @NativeType("LZ4F_cctx *") long LZ4F_createCompressionContext_advanced(@NativeType("LZ4F_CustomMem") LZ4FCustomMem customMem, @NativeType("unsigned") int version) {
        return nLZ4F_createCompressionContext_advanced(customMem.address(), version);
    }

    // --- [ LZ4F_createDecompressionContext_advanced ] ---

    /** {@code LZ4F_dctx * LZ4F_createDecompressionContext_advanced(LZ4F_CustomMem customMem, unsigned version)} */
    public static long nLZ4F_createDecompressionContext_advanced(long customMem, int version) {
        return $.createDecompressionContext_advanced(LZ4FCustomMem.$.ofAddress(customMem), version);
    }

    /** {@code LZ4F_dctx * LZ4F_createDecompressionContext_advanced(LZ4F_CustomMem customMem, unsigned version)} */
    public static @NativeType("LZ4F_dctx *") long LZ4F_createDecompressionContext_advanced(@NativeType("LZ4F_CustomMem") LZ4FCustomMem customMem, @NativeType("unsigned") int version) {
        return nLZ4F_createDecompressionContext_advanced(customMem.address(), version);
    }

    // --- [ LZ4F_createCDict_advanced ] ---

    /** {@code LZ4F_CDict * LZ4F_createCDict_advanced(LZ4F_CustomMem customMem, void const * dictBuffer, size_t dictSize)} */
    public static long nLZ4F_createCDict_advanced(long customMem, long dictBuffer, long dictSize) {
        return $.createCDict_advanced(LZ4FCustomMem.$.ofAddress(customMem), dictBuffer, dictSize);
    }

    /** {@code LZ4F_CDict * LZ4F_createCDict_advanced(LZ4F_CustomMem customMem, void const * dictBuffer, size_t dictSize)} */
    public static @NativeType("LZ4F_CDict *") long LZ4F_createCDict_advanced(@NativeType("LZ4F_CustomMem") LZ4FCustomMem customMem, @NativeType("void const *") ByteBuffer dictBuffer) {
        return nLZ4F_createCDict_advanced(customMem.address(), memAddress(dictBuffer), dictBuffer.remaining());
    }

    // --- [ LZ4F_cctx_size ] ---

    /** {@code size_t LZ4F_cctx_size(LZ4F_cctx const * cctx)} */
    public static @NativeType("size_t") long LZ4F_cctx_size(@NativeType("LZ4F_cctx const *") long cctx) {
        return $.cctx_size(cctx);
    }

    // --- [ LZ4F_dctx_size ] ---

    /** {@code size_t LZ4F_dctx_size(LZ4F_dctx const * dctx)} */
    public static @NativeType("size_t") long LZ4F_dctx_size(@NativeType("LZ4F_dctx const *") long dctx) {
        return $.dctx_size(dctx);
    }

    /** {@code LZ4F_CustomMem LZ4F_defaultCMem(void)} */
    public static final LZ4FCustomMem LZ4F_defaultCMem = LZ4FCustomMem.create();

}