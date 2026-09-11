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

public class OpusProjection {

    public static final Binding $ = ffmGenerate(Binding.class, Opus.LIBRARY_CONFIG);

    @FFMPrefix("opus_projection_")
    public interface Binding {
        int ambisonics_encoder_get_size(int channels, int mapping_family);
        @FFMPointer long ambisonics_encoder_create(int Fs, int channels, int mapping_family, @FFMPointer long streams, @FFMPointer long coupled_streams, int application, @FFMNullable @FFMPointer long error);
        int ambisonics_encoder_init(@FFMPointer long st, int Fs, int channels, int mapping_family, @FFMPointer long streams, @FFMPointer long coupled_streams, int application);
        int encode(@FFMPointer long st, @FFMPointer long pcm, int frame_size, @FFMPointer long data, int max_data_bytes);
        int encode24(@FFMPointer long st, @FFMPointer long pcm, int frame_size, @FFMPointer long data, int max_data_bytes);
        int encode_float(@FFMPointer long st, @FFMPointer long pcm, int frame_size, @FFMPointer long data, int max_data_bytes);
        int encoder_destroy(@FFMPointer long st);
        int decoder_get_size(int channels, int streams, int coupled_streams);
        @FFMPointer long decoder_create(int Fs, int channels, int streams, int coupled_streams, @FFMPointer long demixing_matrix, int demixing_matrix_size, @FFMNullable @FFMPointer long error);
        int decoder_init(@FFMPointer long st, int Fs, int channels, int streams, int coupled_streams, @FFMPointer long demixing_matrix, int demixing_matrix_size);
        int decode(@FFMPointer long st, @FFMNullable @FFMPointer long data, int len, @FFMPointer long pcm, int frame_size, int decode_fec);
        int decode24(@FFMPointer long st, @FFMNullable @FFMPointer long data, int len, @FFMPointer long pcm, int frame_size, int decode_fec);
        int decode_float(@FFMPointer long st, @FFMNullable @FFMPointer long data, int len, @FFMPointer long pcm, int frame_size, int decode_fec);
        int decoder_destroy(@FFMPointer long st);
    }

    public static final EncoderCTL ENCODER_CTL = ffmGenerate(EncoderCTL.class, Opus.LIBRARY_CONFIG);

    @FFMPrefix("opus_projection_encoder_")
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

    @FFMPrefix("opus_projection_decoder_")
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
        OPUS_PROJECTION_GET_DEMIXING_MATRIX_GAIN_REQUEST = 6001,
        OPUS_PROJECTION_GET_DEMIXING_MATRIX_SIZE_REQUEST = 6003,
        OPUS_PROJECTION_GET_DEMIXING_MATRIX_REQUEST      = 6005;

    protected OpusProjection() {
        throw new UnsupportedOperationException();
    }

    // --- [ opus_projection_ambisonics_encoder_get_size ] ---

    /** {@code opus_int32 opus_projection_ambisonics_encoder_get_size(int channels, int mapping_family)} */
    public static @NativeType("opus_int32") int opus_projection_ambisonics_encoder_get_size(int channels, int mapping_family) {
        return $.ambisonics_encoder_get_size(channels, mapping_family);
    }

    // --- [ opus_projection_ambisonics_encoder_create ] ---

    /** {@code OpusProjectionEncoder * opus_projection_ambisonics_encoder_create(opus_int32 Fs, int channels, int mapping_family, int * streams, int * coupled_streams, int application, int * error)} */
    public static @NativeType("OpusProjectionEncoder *") long opus_projection_ambisonics_encoder_create(@NativeType("opus_int32") int Fs, int channels, int mapping_family, @NativeType("int *") IntBuffer streams, @NativeType("int *") IntBuffer coupled_streams, int application, @Nullable @NativeType("int *") IntBuffer error) {
        if (CHECKS) {
            check(streams, 1);
            check(coupled_streams, 1);
            checkSafe(error, 1);
        }
        return $.ambisonics_encoder_create(Fs, channels, mapping_family, memAddress(streams), memAddress(coupled_streams), application, memAddressSafe(error));
    }

    // --- [ opus_projection_ambisonics_encoder_init ] ---

    /** {@code int opus_projection_ambisonics_encoder_init(OpusProjectionEncoder * st, opus_int32 Fs, int channels, int mapping_family, int * streams, int * coupled_streams, int application)} */
    public static int opus_projection_ambisonics_encoder_init(@NativeType("OpusProjectionEncoder *") long st, @NativeType("opus_int32") int Fs, int channels, int mapping_family, @NativeType("int *") IntBuffer streams, @NativeType("int *") IntBuffer coupled_streams, int application) {
        if (CHECKS) {
            check(streams, 1);
            check(coupled_streams, 1);
        }
        return $.ambisonics_encoder_init(st, Fs, channels, mapping_family, memAddress(streams), memAddress(coupled_streams), application);
    }

    // --- [ opus_projection_encode ] ---

    /** {@code int opus_projection_encode(OpusProjectionEncoder * st, opus_int16 const * pcm, int frame_size, unsigned char * data, opus_int32 max_data_bytes)} */
    public static int opus_projection_encode(@NativeType("OpusProjectionEncoder *") long st, @NativeType("opus_int16 const *") ShortBuffer pcm, int frame_size, @NativeType("unsigned char *") ByteBuffer data) {
        if (CHECKS) {
            check(pcm, frame_size * memGetInt(st + 8 + memGetInt(st) + memGetInt(st + 4)));
        }
        return $.encode(st, memAddress(pcm), frame_size, memAddress(data), data.remaining());
    }

    // --- [ opus_projection_encode24 ] ---

    /** {@code int opus_projection_encode24(OpusProjectionEncoder * st, opus_int32 const * pcm, int frame_size, unsigned char * data, opus_int32 max_data_bytes)} */
    public static int opus_projection_encode24(@NativeType("OpusProjectionEncoder *") long st, @NativeType("opus_int32 const *") IntBuffer pcm, int frame_size, @NativeType("unsigned char *") ByteBuffer data) {
        if (CHECKS) {
            check(pcm, frame_size * memGetInt(st + 8 + memGetInt(st) + memGetInt(st + 4)));
        }
        return $.encode24(st, memAddress(pcm), frame_size, memAddress(data), data.remaining());
    }

    // --- [ opus_projection_encode_float ] ---

    /** {@code int opus_projection_encode_float(OpusProjectionEncoder * st, float const * pcm, int frame_size, unsigned char * data, opus_int32 max_data_bytes)} */
    public static int opus_projection_encode_float(@NativeType("OpusProjectionEncoder *") long st, @NativeType("float const *") FloatBuffer pcm, int frame_size, @NativeType("unsigned char *") ByteBuffer data) {
        if (CHECKS) {
            check(pcm, frame_size * memGetInt(st + 8 + memGetInt(st) + memGetInt(st + 4)));
        }
        return $.encode_float(st, memAddress(pcm), frame_size, memAddress(data), data.remaining());
    }

    // --- [ opus_projection_encoder_ctl ] ---

    /** {@code int opus_projection_encoder_ctl(OpusProjectionEncoder * st, int request)} */
    public static int opus_projection_encoder_ctl(@NativeType("OpusProjectionEncoder *") long st, int request) {
        return ENCODER_CTL.ctl(st, request);
    }

    // --- [ opus_projection_encoder_ctl ] ---

    /** {@code int opus_projection_encoder_ctl(OpusProjectionEncoder * st, int request, int value)} */
    private static int opus_projection_encoder_ctl(@NativeType("OpusProjectionEncoder *") long st, int request, int value) {
        return ENCODER_CTL.ctl(st, request, value);
    }

    // --- [ opus_projection_encoder_ctl ] ---

    /** {@code int opus_projection_encoder_ctl(OpusProjectionEncoder * st, int request, void * address)} */
    private static int opus_projection_encoder_ctl(@NativeType("OpusProjectionEncoder *") long st, int request, @NativeType("void *") long address) {
        return ENCODER_CTL.ctl(st, request, address);
    }

    // --- [ opus_projection_encoder_ctl ] ---

    /** {@code int opus_projection_encoder_ctl(OpusProjectionEncoder * st, int request, void * address, int value)} */
    private static int opus_projection_encoder_ctl(@NativeType("OpusProjectionEncoder *") long st, int request, @NativeType("void *") long address, int value) {
        return ENCODER_CTL.ctl(st, request, address, value);
    }

    // --- [ opus_projection_encoder_destroy ] ---

    /** {@code int opus_projection_encoder_destroy(OpusProjectionEncoder * st)} */
    public static int opus_projection_encoder_destroy(@NativeType("OpusProjectionEncoder *") long st) {
        return $.encoder_destroy(st);
    }

    // --- [ opus_projection_decoder_get_size ] ---

    /** {@code opus_int32 opus_projection_decoder_get_size(int channels, int streams, int coupled_streams)} */
    public static @NativeType("opus_int32") int opus_projection_decoder_get_size(int channels, int streams, int coupled_streams) {
        return $.decoder_get_size(channels, streams, coupled_streams);
    }

    // --- [ opus_projection_decoder_create ] ---

    /** {@code OpusProjectionDecoder * opus_projection_decoder_create(opus_int32 Fs, int channels, int streams, int coupled_streams, unsigned char * demixing_matrix, opus_int32 demixing_matrix_size, int * error)} */
    public static @NativeType("OpusProjectionDecoder *") long opus_projection_decoder_create(@NativeType("opus_int32") int Fs, int channels, int streams, int coupled_streams, @NativeType("unsigned char *") ByteBuffer demixing_matrix, @Nullable @NativeType("int *") IntBuffer error) {
        if (CHECKS) {
            checkSafe(error, 1);
        }
        return $.decoder_create(Fs, channels, streams, coupled_streams, memAddress(demixing_matrix), demixing_matrix.remaining(), memAddressSafe(error));
    }

    // --- [ opus_projection_decoder_init ] ---

    /** {@code int opus_projection_decoder_init(OpusProjectionDecoder * st, opus_int32 Fs, int channels, int streams, int coupled_streams, unsigned char * demixing_matrix, opus_int32 demixing_matrix_size)} */
    public static int opus_projection_decoder_init(@NativeType("OpusProjectionDecoder *") long st, @NativeType("opus_int32") int Fs, int channels, int streams, int coupled_streams, @NativeType("unsigned char *") ByteBuffer demixing_matrix) {
        return $.decoder_init(st, Fs, channels, streams, coupled_streams, memAddress(demixing_matrix), demixing_matrix.remaining());
    }

    // --- [ opus_projection_decode ] ---

    /** {@code int opus_projection_decode(OpusProjectionDecoder * st, unsigned char const * data, opus_int32 len, opus_int16 * pcm, int frame_size, int decode_fec)} */
    public static int opus_projection_decode(@NativeType("OpusProjectionDecoder *") long st, @Nullable @NativeType("unsigned char const *") ByteBuffer data, @NativeType("opus_int16 *") ShortBuffer pcm, int frame_size, int decode_fec) {
        if (CHECKS) {
            check(pcm, frame_size * memGetInt(st + 4 + memGetInt(st)));
        }
        return $.decode(st, memAddressSafe(data), remainingSafe(data), memAddress(pcm), frame_size, decode_fec);
    }

    // --- [ opus_projection_decode24 ] ---

    /** {@code int opus_projection_decode24(OpusProjectionDecoder * st, unsigned char const * data, opus_int32 len, opus_int32 * pcm, int frame_size, int decode_fec)} */
    public static int opus_projection_decode24(@NativeType("OpusProjectionDecoder *") long st, @Nullable @NativeType("unsigned char const *") ByteBuffer data, @NativeType("opus_int32 *") IntBuffer pcm, int frame_size, int decode_fec) {
        if (CHECKS) {
            check(pcm, frame_size * memGetInt(st + 4 + memGetInt(st)));
        }
        return $.decode24(st, memAddressSafe(data), remainingSafe(data), memAddress(pcm), frame_size, decode_fec);
    }

    // --- [ opus_projection_decode_float ] ---

    /** {@code int opus_projection_decode_float(OpusMSDecoder * st, unsigned char const * data, opus_int32 len, float * pcm, int frame_size, int decode_fec)} */
    public static int opus_projection_decode_float(@NativeType("OpusMSDecoder *") long st, @Nullable @NativeType("unsigned char const *") ByteBuffer data, @NativeType("float *") FloatBuffer pcm, int frame_size, int decode_fec) {
        if (CHECKS) {
            check(pcm, frame_size * memGetInt(st + 4 + memGetInt(st)));
        }
        return $.decode_float(st, memAddressSafe(data), remainingSafe(data), memAddress(pcm), frame_size, decode_fec);
    }

    // --- [ opus_projection_decoder_ctl ] ---

    /** {@code int opus_projection_decoder_ctl(OpusProjectionDecoder * st, int request)} */
    public static int opus_projection_decoder_ctl(@NativeType("OpusProjectionDecoder *") long st, int request) {
        return DECODER_CTL.ctl(st, request);
    }

    // --- [ opus_projection_decoder_ctl ] ---

    /** {@code int opus_projection_decoder_ctl(OpusProjectionDecoder * st, int request, int value)} */
    private static int opus_projection_decoder_ctl(@NativeType("OpusProjectionDecoder *") long st, int request, int value) {
        return DECODER_CTL.ctl(st, request, value);
    }

    // --- [ opus_projection_decoder_ctl ] ---

    /** {@code int opus_projection_decoder_ctl(OpusProjectionDecoder * st, int request, void * address)} */
    private static int opus_projection_decoder_ctl(@NativeType("OpusProjectionDecoder *") long st, int request, @NativeType("void *") long address) {
        return DECODER_CTL.ctl(st, request, address);
    }

    // --- [ opus_projection_decoder_ctl ] ---

    /** {@code int opus_projection_decoder_ctl(OpusProjectionDecoder * st, int request, void * address, int value)} */
    private static int opus_projection_decoder_ctl(@NativeType("OpusProjectionDecoder *") long st, int request, @NativeType("void *") long address, int value) {
        return DECODER_CTL.ctl(st, request, address, value);
    }

    // --- [ opus_projection_decoder_destroy ] ---

    /** {@code int opus_projection_decoder_destroy(OpusProjectionDecoder * st)} */
    public static int opus_projection_decoder_destroy(@NativeType("OpusProjectionDecoder *") long st) {
        return $.decoder_destroy(st);
    }

    public static int opus_projection_encoder_ctl(@NativeType("OpusProjectionEncoder *") long st, CTLRequest request) {
        return request.invoke(ENCODER_CTL, st);
    }

    public static int opus_projection_decoder_ctl(@NativeType("OpusProjectionDecoder *") long st, CTLRequest request) {
        return request.invoke(DECODER_CTL, st);
    }

    public static CTLRequest OPUS_PROJECTION_GET_DEMIXING_MATRIX_GAIN(IntBuffer value) { return new CTLRequestP(OPUS_PROJECTION_GET_DEMIXING_MATRIX_GAIN_REQUEST, memAddress(value)); }

    public static CTLRequest OPUS_PROJECTION_GET_DEMIXING_MATRIX_SIZE(IntBuffer value) { return new CTLRequestP(OPUS_PROJECTION_GET_DEMIXING_MATRIX_SIZE_REQUEST, memAddress(value)); }

    public static CTLRequest OPUS_PROJECTION_GET_DEMIXING_MATRIX(ByteBuffer matrix) {  return new CTLRequestPI(OPUS_PROJECTION_GET_DEMIXING_MATRIX_REQUEST, memAddress(matrix), matrix.remaining()); }

}