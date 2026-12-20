/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.lz4;

import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class LZ4HC {

    public static final Binding $ = ffmGenerate(Binding.class, LZ4.LIBRARY_CONFIG);

    @FFMPrefix("LZ4_")
    public interface Binding {
        int compress_HC(@FFMPointer long src, @FFMPointer long dst, int srcSize, int dstCapacity, int compressionLevel);
        int sizeofStateHC();
        int compress_HC_extStateHC(@FFMPointer long state, @FFMPointer long src, @FFMPointer long dst, int srcSize, int maxDstSize, int compressionLevel);
        int compress_HC_destSize(@FFMPointer long stateHC, @FFMPointer long src, @FFMPointer long dst, @FFMPointer long srcSizePtr, int targetDstSize, int compressionLevel);
        @FFMPointer long createStreamHC();
        int freeStreamHC(@FFMPointer long streamHCPtr);
        void resetStreamHC_fast(@FFMPointer long LZ4_streamHCPtr, int compressionLevel);
        int loadDictHC(@FFMPointer long streamHCPtr, @FFMPointer long dictionary, int dictSize);
        int compress_HC_continue(@FFMPointer long streamHCPtr, @FFMPointer long src, @FFMPointer long dst, int srcSize, int maxDstSize);
        int compress_HC_continue_destSize(@FFMPointer long streamHCPtr, @FFMPointer long src, @FFMPointer long dst, @FFMPointer long srcSizePtr, int targetDstSize);
        int saveDictHC(@FFMPointer long streamHCPtr, @FFMPointer long safeBuffer, int maxDictSize);
        void attach_HC_dictionary(@FFMPointer long working_stream, @FFMNullable @FFMPointer long dictionary_stream);
        @FFMPointer long initStreamHC(@FFMPointer long buffer, long size);
        void setCompressionLevel(@FFMPointer long LZ4_streamHCPtr, int compressionLevel);
        void favorDecompressionSpeed(@FFMPointer long LZ4_streamHCPtr, @FFMBooleanInt boolean favor);
        int compress_HC_extStateHC_fastReset(@FFMPointer long state, @FFMPointer long src, @FFMPointer long dst, int srcSize, int dstCapacity, int compressionLevel);
    }

    public static final int
        LZ4HC_CLEVEL_MIN     = 2,
        LZ4HC_CLEVEL_DEFAULT = 9,
        LZ4HC_CLEVEL_OPT_MIN = 10,
        LZ4HC_CLEVEL_MAX     = 12;

    public static final int LZ4HC_DICTIONARY_LOGSIZE = 16;

    public static final int LZ4HC_MAXD = (1 << LZ4HC_DICTIONARY_LOGSIZE);

    public static final int LZ4HC_MAXD_MASK = (LZ4HC_MAXD - 1);

    public static final int LZ4HC_HASH_LOG = 15;

    public static final int LZ4HC_HASHTABLESIZE = (1 << LZ4HC_HASH_LOG);

    public static final int LZ4HC_HASH_MASK = (LZ4HC_HASHTABLESIZE - 1);

    public static final int LZ4_STREAMHC_MINSIZE = 262200;

    public static final int LZ4_STREAMHC_EXTSIZE = (LZ4_STREAMHC_MINSIZE + 65584);

    protected LZ4HC() {
        throw new UnsupportedOperationException();
    }

    // --- [ LZ4_compress_HC ] ---

    /** {@code int LZ4_compress_HC(char const * src, char * dst, int srcSize, int dstCapacity, int compressionLevel)} */
    public static int LZ4_compress_HC(@NativeType("char const *") ByteBuffer src, @NativeType("char *") ByteBuffer dst, int compressionLevel) {
        return $.compress_HC(memAddress(src), memAddress(dst), src.remaining(), dst.remaining(), compressionLevel);
    }

    // --- [ LZ4_sizeofStateHC ] ---

    /** {@code int LZ4_sizeofStateHC(void)} */
    public static int LZ4_sizeofStateHC() {
        return $.sizeofStateHC();
    }

    // --- [ LZ4_compress_HC_extStateHC ] ---

    /** {@code int LZ4_compress_HC_extStateHC(void * state, char const * src, char * dst, int srcSize, int maxDstSize, int compressionLevel)} */
    public static int LZ4_compress_HC_extStateHC(@NativeType("void *") ByteBuffer state, @NativeType("char const *") ByteBuffer src, @NativeType("char *") ByteBuffer dst, int compressionLevel) {
        return $.compress_HC_extStateHC(memAddress(state), memAddress(src), memAddress(dst), src.remaining(), dst.remaining(), compressionLevel);
    }

    // --- [ LZ4_compress_HC_destSize ] ---

    /** {@code int LZ4_compress_HC_destSize(void * stateHC, char const * src, char * dst, int * srcSizePtr, int targetDstSize, int compressionLevel)} */
    public static int LZ4_compress_HC_destSize(@NativeType("void *") ByteBuffer stateHC, @NativeType("char const *") ByteBuffer src, @NativeType("char *") ByteBuffer dst, @NativeType("int *") IntBuffer srcSizePtr, int compressionLevel) {
        if (CHECKS) {
            check(srcSizePtr, 1);
            check(src, srcSizePtr.get(srcSizePtr.position()));
        }
        return $.compress_HC_destSize(memAddress(stateHC), memAddress(src), memAddress(dst), memAddress(srcSizePtr), dst.remaining(), compressionLevel);
    }

    // --- [ LZ4_createStreamHC ] ---

    /** {@code LZ4_streamHC_t * LZ4_createStreamHC(void)} */
    public static @NativeType("LZ4_streamHC_t *") long LZ4_createStreamHC() {
        return $.createStreamHC();
    }

    // --- [ LZ4_freeStreamHC ] ---

    /** {@code int LZ4_freeStreamHC(LZ4_streamHC_t * streamHCPtr)} */
    public static int LZ4_freeStreamHC(@NativeType("LZ4_streamHC_t *") long streamHCPtr) {
        return $.freeStreamHC(streamHCPtr);
    }

    // --- [ LZ4_resetStreamHC_fast ] ---

    /** {@code void LZ4_resetStreamHC_fast(LZ4_streamHC_t * LZ4_streamHCPtr, int compressionLevel)} */
    public static void LZ4_resetStreamHC_fast(@NativeType("LZ4_streamHC_t *") long LZ4_streamHCPtr, int compressionLevel) {
        $.resetStreamHC_fast(LZ4_streamHCPtr, compressionLevel);
    }

    // --- [ LZ4_loadDictHC ] ---

    /** {@code int LZ4_loadDictHC(LZ4_streamHC_t * streamHCPtr, char const * dictionary, int dictSize)} */
    public static int LZ4_loadDictHC(@NativeType("LZ4_streamHC_t *") long streamHCPtr, @NativeType("char const *") ByteBuffer dictionary) {
        return $.loadDictHC(streamHCPtr, memAddress(dictionary), dictionary.remaining());
    }

    // --- [ LZ4_compress_HC_continue ] ---

    /** {@code int LZ4_compress_HC_continue(LZ4_streamHC_t * streamHCPtr, char const * src, char * dst, int srcSize, int maxDstSize)} */
    public static int LZ4_compress_HC_continue(@NativeType("LZ4_streamHC_t *") long streamHCPtr, @NativeType("char const *") ByteBuffer src, @NativeType("char *") ByteBuffer dst) {
        return $.compress_HC_continue(streamHCPtr, memAddress(src), memAddress(dst), src.remaining(), dst.remaining());
    }

    // --- [ LZ4_compress_HC_continue_destSize ] ---

    /** {@code int LZ4_compress_HC_continue_destSize(LZ4_streamHC_t * streamHCPtr, char const * src, char * dst, int * srcSizePtr, int targetDstSize)} */
    public static int LZ4_compress_HC_continue_destSize(@NativeType("LZ4_streamHC_t *") long streamHCPtr, @NativeType("char const *") ByteBuffer src, @NativeType("char *") ByteBuffer dst, @NativeType("int *") IntBuffer srcSizePtr) {
        if (CHECKS) {
            check(srcSizePtr, 1);
            check(src, srcSizePtr.get(srcSizePtr.position()));
        }
        return $.compress_HC_continue_destSize(streamHCPtr, memAddress(src), memAddress(dst), memAddress(srcSizePtr), dst.remaining());
    }

    // --- [ LZ4_saveDictHC ] ---

    /** {@code int LZ4_saveDictHC(LZ4_streamHC_t * streamHCPtr, char * safeBuffer, int maxDictSize)} */
    public static int LZ4_saveDictHC(@NativeType("LZ4_streamHC_t *") long streamHCPtr, @NativeType("char *") ByteBuffer safeBuffer) {
        return $.saveDictHC(streamHCPtr, memAddress(safeBuffer), safeBuffer.remaining());
    }

    // --- [ LZ4_attach_HC_dictionary ] ---

    /** {@code void LZ4_attach_HC_dictionary(LZ4_streamHC_t * working_stream, LZ4_streamHC_t const * dictionary_stream)} */
    public static void LZ4_attach_HC_dictionary(@NativeType("LZ4_streamHC_t *") long working_stream, @NativeType("LZ4_streamHC_t const *") long dictionary_stream) {
        $.attach_HC_dictionary(working_stream, dictionary_stream);
    }

    // --- [ LZ4_initStreamHC ] ---

    /** {@code LZ4_streamHC_t * LZ4_initStreamHC(void * buffer, size_t size)} */
    public static @NativeType("LZ4_streamHC_t *") long LZ4_initStreamHC(@NativeType("void *") ByteBuffer buffer) {
        return $.initStreamHC(memAddress(buffer), (long)buffer.remaining());
    }

    // --- [ LZ4_setCompressionLevel ] ---

    /** {@code void LZ4_setCompressionLevel(LZ4_streamHC_t * LZ4_streamHCPtr, int compressionLevel)} */
    public static void LZ4_setCompressionLevel(@NativeType("LZ4_streamHC_t *") long LZ4_streamHCPtr, int compressionLevel) {
        $.setCompressionLevel(LZ4_streamHCPtr, compressionLevel);
    }

    // --- [ LZ4_favorDecompressionSpeed ] ---

    /** {@code void LZ4_favorDecompressionSpeed(LZ4_streamHC_t * LZ4_streamHCPtr, int favor)} */
    public static void LZ4_favorDecompressionSpeed(@NativeType("LZ4_streamHC_t *") long LZ4_streamHCPtr, @NativeType("int") boolean favor) {
        $.favorDecompressionSpeed(LZ4_streamHCPtr, favor);
    }

    // --- [ LZ4_compress_HC_extStateHC_fastReset ] ---

    /** {@code int LZ4_compress_HC_extStateHC_fastReset(void * state, char const * src, char * dst, int srcSize, int dstCapacity, int compressionLevel)} */
    public static int LZ4_compress_HC_extStateHC_fastReset(@NativeType("void *") ByteBuffer state, @NativeType("char const *") ByteBuffer src, @NativeType("char *") ByteBuffer dst, int compressionLevel) {
        return $.compress_HC_extStateHC_fastReset(memAddress(state), memAddress(src), memAddress(dst), src.remaining(), dst.remaining(), compressionLevel);
    }

}