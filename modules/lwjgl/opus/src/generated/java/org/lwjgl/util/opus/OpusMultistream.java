/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.opus;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;
import static org.lwjgl.util.opus.Opus.*;

public class OpusMultistream {

    public static final Binding $ = ffmGenerate(Binding.class, Opus.LIBRARY_CONFIG);

    @FFMPrefix("opus_multistream_")
    public interface Binding {
        int encoder_get_size(int streams, int coupled_streams);
        int surround_encoder_get_size(int channels, int mapping_family);
        @FFMPointer long encoder_create(int Fs, int channels, int streams, int coupled_streams, @FFMPointer long mapping, int application, @FFMNullable @FFMPointer long error);
        @FFMPointer long surround_encoder_create(int Fs, int channels, int mapping_family, @FFMPointer long streams, @FFMPointer long coupled_streams, @FFMPointer long mapping, int application, @FFMNullable @FFMPointer long error);
        int encoder_init(@FFMPointer long st, int Fs, int channels, int streams, int coupled_streams, @FFMPointer long mapping, int application);
        int surround_encoder_init(@FFMPointer long st, int Fs, int channels, int mapping_family, @FFMPointer long streams, @FFMPointer long coupled_streams, @FFMPointer long mapping, int application);
        int encode(@FFMPointer long st, @FFMPointer long pcm, int frame_size, @FFMPointer long data, int max_data_bytes);
        int encode24(@FFMPointer long st, @FFMPointer long pcm, int frame_size, @FFMPointer long data, int max_data_bytes);
        int encode_float(@FFMPointer long st, @FFMPointer long pcm, int frame_size, @FFMPointer long data, int max_data_bytes);
        void encoder_destroy(@FFMPointer long st);
        int decoder_get_size(int streams, int coupled_streams);
        @FFMPointer long decoder_create(int Fs, int channels, int streams, int coupled_streams, @FFMPointer long mapping, @FFMNullable @FFMPointer long error);
        int decoder_init(@FFMPointer long st, int Fs, int channels, int streams, int coupled_streams, @FFMPointer long mapping);
        int decode(@FFMPointer long st, @FFMNullable @FFMPointer long data, int len, @FFMPointer long pcm, int frame_size, int decode_fec);
        int decode24(@FFMPointer long st, @FFMNullable @FFMPointer long data, int len, @FFMPointer long pcm, int frame_size, int decode_fec);
        int decode_float(@FFMPointer long st, @FFMNullable @FFMPointer long data, int len, @FFMPointer long pcm, int frame_size, int decode_fec);
        void decoder_destroy(@FFMPointer long st);
    }

    public static final EncoderCTL ENCODER_CTL = ffmGenerate(EncoderCTL.class, Opus.LIBRARY_CONFIG);

    @FFMPrefix("opus_multistream_encoder_")
    public interface EncoderCTL extends Opus.CTL {
        @FFMFirstVariadicArg(2)
        int ctl(@FFMPointer long st, int request);
        @FFMFirstVariadicArg(2)
        int ctl(@FFMPointer long st, int request, int value);
        @FFMFirstVariadicArg(2)
        int ctl(@FFMPointer long st, int request, @FFMNullable @FFMPointer long address);
        @FFMFirstVariadicArg(2)
        int ctl(@FFMPointer long st, int request, @FFMNullable @FFMPointer long address, int value);
    }

    public static final DecoderCTL DECODER_CTL = ffmGenerate(DecoderCTL.class, Opus.LIBRARY_CONFIG);

    @FFMPrefix("opus_multistream_decoder_")
    public interface DecoderCTL extends Opus.CTL {
        @FFMFirstVariadicArg(2)
        int ctl(@FFMPointer long st, int request);
        @FFMFirstVariadicArg(2)
        int ctl(@FFMPointer long st, int request, int value);
        @FFMFirstVariadicArg(2)
        int ctl(@FFMPointer long st, int request, @FFMNullable @FFMPointer long address);
        @FFMFirstVariadicArg(2)
        int ctl(@FFMPointer long st, int request, @FFMNullable @FFMPointer long address, int value);
    }

    public static final int
        OPUS_MULTISTREAM_GET_ENCODER_STATE_REQUEST = 5120,
        OPUS_MULTISTREAM_GET_DECODER_STATE_REQUEST = 5122;

    protected OpusMultistream() {
        throw new UnsupportedOperationException();
    }

    // --- [ opus_multistream_encoder_get_size ] ---

    /** {@code opus_int32 opus_multistream_encoder_get_size(int streams, int coupled_streams)} */
    public static @NativeType("opus_int32") int opus_multistream_encoder_get_size(int streams, int coupled_streams) {
        return $.encoder_get_size(streams, coupled_streams);
    }

    // --- [ opus_multistream_surround_encoder_get_size ] ---

    /** {@code opus_int32 opus_multistream_surround_encoder_get_size(int channels, int mapping_family)} */
    public static @NativeType("opus_int32") int opus_multistream_surround_encoder_get_size(int channels, int mapping_family) {
        return $.surround_encoder_get_size(channels, mapping_family);
    }

    // --- [ opus_multistream_encoder_create ] ---

    /** {@code OpusMSEncoder * opus_multistream_encoder_create(opus_int32 Fs, int channels, int streams, int coupled_streams, unsigned char const * mapping, int application, int * error)} */
    public static @NativeType("OpusMSEncoder *") long opus_multistream_encoder_create(@NativeType("opus_int32") int Fs, int streams, int coupled_streams, @NativeType("unsigned char const *") ByteBuffer mapping, int application, @Nullable @NativeType("int *") IntBuffer error) {
        if (CHECKS) {
            checkSafe(error, 1);
        }
        return $.encoder_create(Fs, mapping.remaining(), streams, coupled_streams, memAddress(mapping), application, memAddressSafe(error));
    }

    // --- [ opus_multistream_surround_encoder_create ] ---

    /** {@code OpusMSEncoder * opus_multistream_surround_encoder_create(opus_int32 Fs, int channels, int mapping_family, int * streams, int * coupled_streams, unsigned char * mapping, int application, int * error)} */
    public static @NativeType("OpusMSEncoder *") long opus_multistream_surround_encoder_create(@NativeType("opus_int32") int Fs, int mapping_family, @NativeType("int *") IntBuffer streams, @NativeType("int *") IntBuffer coupled_streams, @NativeType("unsigned char *") ByteBuffer mapping, int application, @Nullable @NativeType("int *") IntBuffer error) {
        if (CHECKS) {
            check(streams, 1);
            check(coupled_streams, 1);
            checkSafe(error, 1);
        }
        return $.surround_encoder_create(Fs, mapping.remaining(), mapping_family, memAddress(streams), memAddress(coupled_streams), memAddress(mapping), application, memAddressSafe(error));
    }

    // --- [ opus_multistream_encoder_init ] ---

    /** {@code int opus_multistream_encoder_init(OpusMSEncoder * st, opus_int32 Fs, int channels, int streams, int coupled_streams, unsigned char const * mapping, int application)} */
    public static int opus_multistream_encoder_init(@NativeType("OpusMSEncoder *") long st, @NativeType("opus_int32") int Fs, int streams, int coupled_streams, @NativeType("unsigned char const *") ByteBuffer mapping, int application) {
        return $.encoder_init(st, Fs, mapping.remaining(), streams, coupled_streams, memAddress(mapping), application);
    }

    // --- [ opus_multistream_surround_encoder_init ] ---

    /** {@code int opus_multistream_surround_encoder_init(OpusMSEncoder * st, opus_int32 Fs, int channels, int mapping_family, int * streams, int * coupled_streams, unsigned char const * mapping, int application)} */
    public static int opus_multistream_surround_encoder_init(@NativeType("OpusMSEncoder *") long st, @NativeType("opus_int32") int Fs, int mapping_family, @NativeType("int *") IntBuffer streams, @NativeType("int *") IntBuffer coupled_streams, @NativeType("unsigned char const *") ByteBuffer mapping, int application) {
        if (CHECKS) {
            check(streams, 1);
            check(coupled_streams, 1);
        }
        return $.surround_encoder_init(st, Fs, mapping.remaining(), mapping_family, memAddress(streams), memAddress(coupled_streams), memAddress(mapping), application);
    }

    // --- [ opus_multistream_encode ] ---

    /** {@code int opus_multistream_encode(OpusMSEncoder * st, opus_int16 const * pcm, int frame_size, unsigned char * data, opus_int32 max_data_bytes)} */
    public static int opus_multistream_encode(@NativeType("OpusMSEncoder *") long st, @NativeType("opus_int16 const *") ShortBuffer pcm, int frame_size, @NativeType("unsigned char *") ByteBuffer data) {
        if (CHECKS) {
            check(pcm, frame_size * memGetInt(st));
        }
        return $.encode(st, memAddress(pcm), frame_size, memAddress(data), data.remaining());
    }

    // --- [ opus_multistream_encode24 ] ---

    /** {@code int opus_multistream_encode24(OpusMSEncoder * st, opus_int32 const * pcm, int frame_size, unsigned char * data, opus_int32 max_data_bytes)} */
    public static int opus_multistream_encode24(@NativeType("OpusMSEncoder *") long st, @NativeType("opus_int32 const *") IntBuffer pcm, int frame_size, @NativeType("unsigned char *") ByteBuffer data) {
        if (CHECKS) {
            check(pcm, frame_size * memGetInt(st));
        }
        return $.encode24(st, memAddress(pcm), frame_size, memAddress(data), data.remaining());
    }

    // --- [ opus_multistream_encode_float ] ---

    /** {@code int opus_multistream_encode_float(OpusMSEncoder * st, float const * pcm, int frame_size, unsigned char * data, opus_int32 max_data_bytes)} */
    public static int opus_multistream_encode_float(@NativeType("OpusMSEncoder *") long st, @NativeType("float const *") FloatBuffer pcm, int frame_size, @NativeType("unsigned char *") ByteBuffer data) {
        if (CHECKS) {
            check(pcm, frame_size * memGetInt(st));
        }
        return $.encode_float(st, memAddress(pcm), frame_size, memAddress(data), data.remaining());
    }

    // --- [ opus_multistream_encoder_destroy ] ---

    /** {@code void opus_multistream_encoder_destroy(OpusMSEncoder * st)} */
    public static void opus_multistream_encoder_destroy(@NativeType("OpusMSEncoder *") long st) {
        $.encoder_destroy(st);
    }

    // --- [ opus_multistream_encoder_ctl ] ---

    /** {@code int opus_multistream_encoder_ctl(OpusMSEncoder * st, int request)} */
    public static int opus_multistream_encoder_ctl(@NativeType("OpusMSEncoder *") long st, int request) {
        return ENCODER_CTL.ctl(st, request);
    }

    // --- [ opus_multistream_encoder_ctl ] ---

    /** {@code int opus_multistream_encoder_ctl(OpusMSEncoder * st, int request, int value)} */
    private static int opus_multistream_encoder_ctl(@NativeType("OpusMSEncoder *") long st, int request, int value) {
        return ENCODER_CTL.ctl(st, request, value);
    }

    // --- [ opus_multistream_encoder_ctl ] ---

    /** {@code int opus_multistream_encoder_ctl(OpusMSEncoder * st, int request, void * address)} */
    private static int opus_multistream_encoder_ctl(@NativeType("OpusMSEncoder *") long st, int request, @NativeType("void *") long address) {
        return ENCODER_CTL.ctl(st, request, address);
    }

    // --- [ opus_multistream_encoder_ctl ] ---

    /** {@code int opus_multistream_encoder_ctl(OpusMSEncoder * st, int request, void * address, int value)} */
    private static int opus_multistream_encoder_ctl(@NativeType("OpusMSEncoder *") long st, int request, @NativeType("void *") long address, int value) {
        return ENCODER_CTL.ctl(st, request, address, value);
    }

    // --- [ opus_multistream_decoder_get_size ] ---

    /** {@code opus_int32 opus_multistream_decoder_get_size(int streams, int coupled_streams)} */
    public static @NativeType("opus_int32") int opus_multistream_decoder_get_size(int streams, int coupled_streams) {
        return $.decoder_get_size(streams, coupled_streams);
    }

    // --- [ opus_multistream_decoder_create ] ---

    /** {@code OpusMSDecoder * opus_multistream_decoder_create(opus_int32 Fs, int channels, int streams, int coupled_streams, unsigned char const * mapping, int * error)} */
    public static @NativeType("OpusMSDecoder *") long opus_multistream_decoder_create(@NativeType("opus_int32") int Fs, int streams, int coupled_streams, @NativeType("unsigned char const *") ByteBuffer mapping, @Nullable @NativeType("int *") IntBuffer error) {
        if (CHECKS) {
            checkSafe(error, 1);
        }
        return $.decoder_create(Fs, mapping.remaining(), streams, coupled_streams, memAddress(mapping), memAddressSafe(error));
    }

    // --- [ opus_multistream_decoder_init ] ---

    /** {@code int opus_multistream_decoder_init(OpusMSDecoder * st, opus_int32 Fs, int channels, int streams, int coupled_streams, unsigned char const * mapping)} */
    public static int opus_multistream_decoder_init(@NativeType("OpusMSDecoder *") long st, @NativeType("opus_int32") int Fs, int streams, int coupled_streams, @NativeType("unsigned char const *") ByteBuffer mapping) {
        return $.decoder_init(st, Fs, mapping.remaining(), streams, coupled_streams, memAddress(mapping));
    }

    // --- [ opus_multistream_decode ] ---

    /** {@code int opus_multistream_decode(OpusMSDecoder * st, unsigned char const * data, opus_int32 len, opus_int16 * pcm, int frame_size, int decode_fec)} */
    public static int opus_multistream_decode(@NativeType("OpusMSDecoder *") long st, @Nullable @NativeType("unsigned char const *") ByteBuffer data, @NativeType("opus_int16 *") ShortBuffer pcm, int frame_size, int decode_fec) {
        if (CHECKS) {
            check(pcm, frame_size * memGetInt(st));
        }
        return $.decode(st, memAddressSafe(data), remainingSafe(data), memAddress(pcm), frame_size, decode_fec);
    }

    // --- [ opus_multistream_decode24 ] ---

    /** {@code int opus_multistream_decode24(OpusMSDecoder * st, unsigned char const * data, opus_int32 len, opus_int32 * pcm, int frame_size, int decode_fec)} */
    public static int opus_multistream_decode24(@NativeType("OpusMSDecoder *") long st, @Nullable @NativeType("unsigned char const *") ByteBuffer data, @NativeType("opus_int32 *") IntBuffer pcm, int frame_size, int decode_fec) {
        if (CHECKS) {
            check(pcm, frame_size * memGetInt(st));
        }
        return $.decode24(st, memAddressSafe(data), remainingSafe(data), memAddress(pcm), frame_size, decode_fec);
    }

    // --- [ opus_multistream_decode_float ] ---

    /** {@code int opus_multistream_decode_float(OpusMSDecoder * st, unsigned char const * data, opus_int32 len, float * pcm, int frame_size, int decode_fec)} */
    public static int opus_multistream_decode_float(@NativeType("OpusMSDecoder *") long st, @Nullable @NativeType("unsigned char const *") ByteBuffer data, @NativeType("float *") FloatBuffer pcm, int frame_size, int decode_fec) {
        if (CHECKS) {
            check(pcm, frame_size * memGetInt(st));
        }
        return $.decode_float(st, memAddressSafe(data), remainingSafe(data), memAddress(pcm), frame_size, decode_fec);
    }

    // --- [ opus_multistream_decoder_ctl ] ---

    /** {@code int opus_multistream_decoder_ctl(OpusMSDecoder * st, int request)} */
    public static int opus_multistream_decoder_ctl(@NativeType("OpusMSDecoder *") long st, int request) {
        return DECODER_CTL.ctl(st, request);
    }

    // --- [ opus_multistream_decoder_ctl ] ---

    /** {@code int opus_multistream_decoder_ctl(OpusMSDecoder * st, int request, int value)} */
    private static int opus_multistream_decoder_ctl(@NativeType("OpusMSDecoder *") long st, int request, int value) {
        return DECODER_CTL.ctl(st, request, value);
    }

    // --- [ opus_multistream_decoder_ctl ] ---

    /** {@code int opus_multistream_decoder_ctl(OpusMSDecoder * st, int request, void * address)} */
    private static int opus_multistream_decoder_ctl(@NativeType("OpusMSDecoder *") long st, int request, @NativeType("void *") long address) {
        return DECODER_CTL.ctl(st, request, address);
    }

    // --- [ opus_multistream_decoder_ctl ] ---

    /** {@code int opus_multistream_decoder_ctl(OpusMSDecoder * st, int request, void * address, int value)} */
    private static int opus_multistream_decoder_ctl(@NativeType("OpusMSDecoder *") long st, int request, @NativeType("void *") long address, int value) {
        return DECODER_CTL.ctl(st, request, address, value);
    }

    // --- [ opus_multistream_decoder_destroy ] ---

    /** {@code void opus_multistream_decoder_destroy(OpusMSDecoder * st)} */
    public static void opus_multistream_decoder_destroy(@NativeType("OpusMSDecoder *") long st) {
        $.decoder_destroy(st);
    }

    public static int opus_multistream_encoder_ctl(@NativeType("OpusMSEncoder *") long st, CTLRequest request) {
        return request.invoke(ENCODER_CTL, st);
    }

    public static int opus_multistream_decoder_ctl(@NativeType("OpusMSDecoder *") long st, CTLRequest request) {
        return request.invoke(DECODER_CTL, st);
    }

}