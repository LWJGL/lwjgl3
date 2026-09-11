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
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class Zdict {

    public static final Binding $ = ffmGenerate(Binding.class, Zstd.LIBRARY_CONFIG);

    @FFMPrefix("ZDICT_")
    public interface Binding {
        long trainFromBuffer(@FFMPointer long dictBuffer, long dictBufferCapacity, @FFMPointer long samplesBuffer, @FFMPointer long samplesSizes, @FFMUnsigned int nbSamples);
        int getDictID(@FFMPointer long dictBuffer, long dictSize);
        long getDictHeaderSize(@FFMPointer long dictBuffer, long dictSize);
        @FFMBooleanInt boolean isError(long errorCode);
        @FFMPointer long getErrorName(long errorCode);
        long trainFromBuffer_cover(@FFMPointer long dictBuffer, long dictBufferCapacity, @FFMPointer long samplesBuffer, @FFMPointer long samplesSizes, @FFMUnsigned int nbSamples, @FFMByValue ZDICTCoverParams.FFM parameters);
        long optimizeTrainFromBuffer_cover(@FFMPointer long dictBuffer, long dictBufferCapacity, @FFMPointer long samplesBuffer, @FFMPointer long samplesSizes, @FFMUnsigned int nbSamples, @FFMPointer long parameters);
        long trainFromBuffer_fastCover(@FFMPointer long dictBuffer, long dictBufferCapacity, @FFMPointer long samplesBuffer, @FFMPointer long samplesSizes, @FFMUnsigned int nbSamples, @FFMByValue ZDICTFastCoverParams.FFM parameters);
        long optimizeTrainFromBuffer_fastCover(@FFMPointer long dictBuffer, long dictBufferCapacity, @FFMPointer long samplesBuffer, @FFMPointer long samplesSizes, @FFMUnsigned int nbSamples, @FFMPointer long parameters);
        long finalizeDictionary(@FFMPointer long dictBuffer, long dictBufferCapacity, @FFMPointer long dictContent, long dictContentSize, @FFMPointer long samplesBuffer, @FFMPointer long samplesSizes, @FFMUnsigned int nbSamples, @FFMByValue ZDICTParams.FFM parameters);
    }

    public static final int
        ZDICT_CONTENTSIZE_MIN = 128,
        ZDICT_DICTSIZE_MIN    = 256;

    protected Zdict() {
        throw new UnsupportedOperationException();
    }

    // --- [ ZDICT_trainFromBuffer ] ---

    /** {@code size_t ZDICT_trainFromBuffer(void * dictBuffer, size_t dictBufferCapacity, void const * samplesBuffer, size_t const * samplesSizes, unsigned int nbSamples)} */
    public static @NativeType("size_t") long ZDICT_trainFromBuffer(@NativeType("void *") ByteBuffer dictBuffer, @NativeType("void const *") ByteBuffer samplesBuffer, @NativeType("size_t const *") PointerBuffer samplesSizes) {
        if (CHECKS) {
            if (DEBUG) {
                check(samplesBuffer, getSamplesBufferSize(samplesSizes));
            }
        }
        return $.trainFromBuffer(memAddress(dictBuffer), (long)dictBuffer.remaining(), memAddress(samplesBuffer), memAddress(samplesSizes), samplesSizes.remaining());
    }

    // --- [ ZDICT_getDictID ] ---

    /** {@code unsigned int ZDICT_getDictID(void const * dictBuffer, size_t dictSize)} */
    public static @NativeType("unsigned int") int ZDICT_getDictID(@NativeType("void const *") ByteBuffer dictBuffer) {
        return $.getDictID(memAddress(dictBuffer), (long)dictBuffer.remaining());
    }

    // --- [ ZDICT_getDictHeaderSize ] ---

    /** {@code size_t ZDICT_getDictHeaderSize(void const * dictBuffer, size_t dictSize)} */
    public static @NativeType("size_t") long ZDICT_getDictHeaderSize(@NativeType("void const *") ByteBuffer dictBuffer) {
        return $.getDictHeaderSize(memAddress(dictBuffer), (long)dictBuffer.remaining());
    }

    // --- [ ZDICT_isError ] ---

    /** {@code unsigned int ZDICT_isError(size_t errorCode)} */
    public static @NativeType("unsigned int") boolean ZDICT_isError(@NativeType("size_t") long errorCode) {
        return $.isError(errorCode);
    }

    // --- [ ZDICT_getErrorName ] ---

    /** {@code char const * ZDICT_getErrorName(size_t errorCode)} */
    public static @Nullable @NativeType("char const *") String ZDICT_getErrorName(@NativeType("size_t") long errorCode) {
        var __result = $.getErrorName(errorCode);
        return memASCIISafe(__result);
    }

    // --- [ ZDICT_trainFromBuffer_cover ] ---

    /** {@code size_t ZDICT_trainFromBuffer_cover(void * dictBuffer, size_t dictBufferCapacity, void const * samplesBuffer, size_t const * samplesSizes, unsigned int nbSamples, ZDICT_cover_params_t parameters)} */
    public static long nZDICT_trainFromBuffer_cover(long dictBuffer, long dictBufferCapacity, long samplesBuffer, long samplesSizes, int nbSamples, long parameters) {
        return $.trainFromBuffer_cover(dictBuffer, dictBufferCapacity, samplesBuffer, samplesSizes, nbSamples, ZDICTCoverParams.$.ofAddress(parameters));
    }

    /** {@code size_t ZDICT_trainFromBuffer_cover(void * dictBuffer, size_t dictBufferCapacity, void const * samplesBuffer, size_t const * samplesSizes, unsigned int nbSamples, ZDICT_cover_params_t parameters)} */
    public static @NativeType("size_t") long ZDICT_trainFromBuffer_cover(@NativeType("void *") ByteBuffer dictBuffer, @NativeType("void const *") ByteBuffer samplesBuffer, @NativeType("size_t const *") PointerBuffer samplesSizes, @NativeType("ZDICT_cover_params_t") ZDICTCoverParams parameters) {
        if (CHECKS) {
            if (DEBUG) {
                check(samplesBuffer, getSamplesBufferSize(samplesSizes));
            }
        }
        return nZDICT_trainFromBuffer_cover(memAddress(dictBuffer), dictBuffer.remaining(), memAddress(samplesBuffer), memAddress(samplesSizes), samplesSizes.remaining(), parameters.address());
    }

    // --- [ ZDICT_optimizeTrainFromBuffer_cover ] ---

    /** {@code size_t ZDICT_optimizeTrainFromBuffer_cover(void * dictBuffer, size_t dictBufferCapacity, void const * samplesBuffer, size_t const * samplesSizes, unsigned int nbSamples, ZDICT_cover_params_t * parameters)} */
    public static @NativeType("size_t") long ZDICT_optimizeTrainFromBuffer_cover(@NativeType("void *") ByteBuffer dictBuffer, @NativeType("void const *") ByteBuffer samplesBuffer, @NativeType("size_t const *") PointerBuffer samplesSizes, @NativeType("ZDICT_cover_params_t *") ZDICTCoverParams parameters) {
        if (CHECKS) {
            if (DEBUG) {
                check(samplesBuffer, getSamplesBufferSize(samplesSizes));
            }
        }
        return $.optimizeTrainFromBuffer_cover(memAddress(dictBuffer), (long)dictBuffer.remaining(), memAddress(samplesBuffer), memAddress(samplesSizes), samplesSizes.remaining(), parameters.address());
    }

    // --- [ ZDICT_trainFromBuffer_fastCover ] ---

    /** {@code size_t ZDICT_trainFromBuffer_fastCover(void * dictBuffer, size_t dictBufferCapacity, void const * samplesBuffer, size_t const * samplesSizes, unsigned nbSamples, ZDICT_fastCover_params_t parameters)} */
    public static long nZDICT_trainFromBuffer_fastCover(long dictBuffer, long dictBufferCapacity, long samplesBuffer, long samplesSizes, int nbSamples, long parameters) {
        return $.trainFromBuffer_fastCover(dictBuffer, dictBufferCapacity, samplesBuffer, samplesSizes, nbSamples, ZDICTFastCoverParams.$.ofAddress(parameters));
    }

    /** {@code size_t ZDICT_trainFromBuffer_fastCover(void * dictBuffer, size_t dictBufferCapacity, void const * samplesBuffer, size_t const * samplesSizes, unsigned nbSamples, ZDICT_fastCover_params_t parameters)} */
    public static @NativeType("size_t") long ZDICT_trainFromBuffer_fastCover(@NativeType("void *") ByteBuffer dictBuffer, @NativeType("void const *") ByteBuffer samplesBuffer, @NativeType("size_t const *") PointerBuffer samplesSizes, @NativeType("ZDICT_fastCover_params_t") ZDICTFastCoverParams parameters) {
        if (CHECKS) {
            if (DEBUG) {
                check(samplesBuffer, getSamplesBufferSize(samplesSizes));
            }
        }
        return nZDICT_trainFromBuffer_fastCover(memAddress(dictBuffer), dictBuffer.remaining(), memAddress(samplesBuffer), memAddress(samplesSizes), samplesSizes.remaining(), parameters.address());
    }

    // --- [ ZDICT_optimizeTrainFromBuffer_fastCover ] ---

    /** {@code size_t ZDICT_optimizeTrainFromBuffer_fastCover(void * dictBuffer, size_t dictBufferCapacity, void const * samplesBuffer, size_t const * samplesSizes, unsigned int nbSamples, ZDICT_fastCover_params_t * parameters)} */
    public static @NativeType("size_t") long ZDICT_optimizeTrainFromBuffer_fastCover(@NativeType("void *") ByteBuffer dictBuffer, @NativeType("void const *") ByteBuffer samplesBuffer, @NativeType("size_t const *") PointerBuffer samplesSizes, @NativeType("ZDICT_fastCover_params_t *") ZDICTFastCoverParams parameters) {
        if (CHECKS) {
            if (DEBUG) {
                check(samplesBuffer, getSamplesBufferSize(samplesSizes));
            }
        }
        return $.optimizeTrainFromBuffer_fastCover(memAddress(dictBuffer), (long)dictBuffer.remaining(), memAddress(samplesBuffer), memAddress(samplesSizes), samplesSizes.remaining(), parameters.address());
    }

    // --- [ ZDICT_finalizeDictionary ] ---

    /** {@code size_t ZDICT_finalizeDictionary(void * dictBuffer, size_t dictBufferCapacity, void const * dictContent, size_t dictContentSize, void const * samplesBuffer, size_t const * samplesSizes, unsigned int nbSamples, ZDICT_params_t parameters)} */
    public static long nZDICT_finalizeDictionary(long dictBuffer, long dictBufferCapacity, long dictContent, long dictContentSize, long samplesBuffer, long samplesSizes, int nbSamples, long parameters) {
        return $.finalizeDictionary(dictBuffer, dictBufferCapacity, dictContent, dictContentSize, samplesBuffer, samplesSizes, nbSamples, ZDICTParams.$.ofAddress(parameters));
    }

    /** {@code size_t ZDICT_finalizeDictionary(void * dictBuffer, size_t dictBufferCapacity, void const * dictContent, size_t dictContentSize, void const * samplesBuffer, size_t const * samplesSizes, unsigned int nbSamples, ZDICT_params_t parameters)} */
    public static @NativeType("size_t") long ZDICT_finalizeDictionary(@NativeType("void *") ByteBuffer dictBuffer, @NativeType("void const *") ByteBuffer dictContent, @NativeType("void const *") ByteBuffer samplesBuffer, @NativeType("size_t const *") PointerBuffer samplesSizes, @NativeType("ZDICT_params_t") ZDICTParams parameters) {
        if (CHECKS) {
            if (DEBUG) {
                check(samplesBuffer, getSamplesBufferSize(samplesSizes));
            }
        }
        return nZDICT_finalizeDictionary(memAddress(dictBuffer), dictBuffer.remaining(), memAddress(dictContent), dictContent.remaining(), memAddress(samplesBuffer), memAddress(samplesSizes), samplesSizes.remaining(), parameters.address());
    }

    private static long getSamplesBufferSize(PointerBuffer samplesSizes) {
        long bytes = 0L;
        for (int i = 0; i < samplesSizes.remaining(); i++) {
            bytes += samplesSizes.get(i);
        }
        return bytes;
    }

}