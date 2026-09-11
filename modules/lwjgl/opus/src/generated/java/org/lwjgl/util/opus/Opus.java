/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.opus;

import org.jspecify.annotations.*;

import java.lang.invoke.*;
import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class Opus {

    static final class LazyInit {
        static final FFMConfig BINDER_CONFIG = ffmConfigBuilder(MethodHandles.lookup()).build();
    }

    private static final SharedLibrary OPUS = Library.loadNative(Opus.class, "org.lwjgl.opus", Configuration.OPUS_LIBRARY_NAME.get(Platform.mapLibraryNameBundled("opus")), true);

    static final FFMConfig LIBRARY_CONFIG = apiGetFFMConfig(OPUS, LazyInit.BINDER_CONFIG);

    public static final Binding $ = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    @FFMPrefix("opus_")
    public interface Binding {
        int encoder_get_size(int channels);
        @FFMPointer long encoder_create(int Fs, int channels, int application, @FFMNullable @FFMPointer long error);
        int encoder_init(@FFMPointer long st, int Fs, int channels, int application);
        int encode(@FFMPointer long st, @FFMPointer long pcm, int frame_size, @FFMPointer long data, int max_data_bytes);
        int encode24(@FFMPointer long st, @FFMPointer long pcm, int frame_size, @FFMPointer long data, int max_data_bytes);
        int encode_float(@FFMPointer long st, @FFMPointer long pcm, int frame_size, @FFMPointer long data, int max_data_bytes);
        void encoder_destroy(@FFMPointer long st);
        int decoder_get_size(int channels);
        @FFMPointer long decoder_create(int Fs, int channels, @FFMNullable @FFMPointer long error);
        int decoder_init(@FFMPointer long st, int Fs, int channels);
        int decode(@FFMPointer long st, @FFMNullable @FFMPointer long data, int len, @FFMPointer long pcm, int frame_size, int decode_fec);
        int decode24(@FFMPointer long st, @FFMNullable @FFMPointer long data, int len, @FFMPointer long pcm, int frame_size, int decode_fec);
        int decode_float(@FFMPointer long st, @FFMNullable @FFMPointer long data, int len, @FFMPointer long pcm, int frame_size, int decode_fec);
        void decoder_destroy(@FFMPointer long st);
        int dred_decoder_get_size();
        @FFMPointer long dred_decoder_create(@FFMNullable @FFMPointer long error);
        int dred_decoder_init(@FFMPointer long dec);
        void dred_decoder_destroy(@FFMPointer long dec);
        int dred_get_size();
        @FFMPointer long dred_alloc(@FFMNullable @FFMPointer long error);
        void dred_free(@FFMPointer long dec);
        int dred_parse(@FFMPointer long dred_dec, @FFMPointer long dred, @FFMPointer long data, int len, int max_dred_samples, int sampling_rate, @FFMNullable @FFMPointer long dred_end, @FFMBooleanInt boolean defer_processing);
        int dred_process(@FFMPointer long dred_dec, @FFMPointer long src, @FFMPointer long dst);
        int decoder_dred_decode(@FFMPointer long st, @FFMPointer long dred, int dred_offset, @FFMPointer long pcm, int frame_size);
        int decoder_dred_decode24(@FFMPointer long st, @FFMPointer long dred, int dred_offset, @FFMPointer long pcm, int frame_size);
        int decoder_dred_decode_float(@FFMPointer long st, @FFMPointer long dred, int dred_offset, @FFMPointer long pcm, int frame_size);
        int packet_parse(@FFMPointer long data, int len, @FFMNullable @FFMPointer long out_toc, @FFMNullable @FFMPointer long frames, @FFMPointer long size, @FFMNullable @FFMPointer long payload_offset);
        int packet_get_bandwidth(@FFMPointer long data);
        int packet_get_samples_per_frame(@FFMPointer long data, int Fs);
        int packet_get_nb_channels(@FFMPointer long data);
        int packet_get_nb_frames(@FFMPointer long packet, int len);
        int packet_get_nb_samples(@FFMPointer long packet, int len, int Fs);
        int packet_has_lbrr(@FFMPointer long packet, int len);
        int decoder_get_nb_samples(@FFMPointer long dec, @FFMPointer long packet, int len);
        void pcm_soft_clip(@FFMPointer long pcm, int frame_size, int channels, @FFMPointer long softclip_mem);
        int repacketizer_get_size();
        @FFMPointer long repacketizer_init(@FFMPointer long rp);
        @FFMPointer long repacketizer_create();
        void repacketizer_destroy(@FFMPointer long rp);
        int repacketizer_cat(@FFMPointer long rp, @FFMPointer long data, int len);
        int repacketizer_out_range(@FFMPointer long rp, int begin, int end, @FFMPointer long data, int maxlen);
        int repacketizer_get_nb_frames(@FFMPointer long rp);
        int repacketizer_out(@FFMPointer long rp, @FFMPointer long data, int maxlen);
        int packet_pad(@FFMPointer long data, int len, int new_len);
        int packet_unpad(@FFMPointer long data, int len);
        int multistream_packet_pad(@FFMPointer long data, int len, int new_len, int nb_streams);
        int multistream_packet_unpad(@FFMPointer long data, int len, int nb_streams);
        @FFMPointer long strerror(int error);
        @FFMPointer long get_version_string();
    }

    public static final EncoderCTL ENCODER_CTL = ffmGenerate(EncoderCTL.class, LIBRARY_CONFIG);

    @FFMPrefix("opus_encoder_")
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

    public static final DecoderCTL DECODER_CTL = ffmGenerate(DecoderCTL.class, LIBRARY_CONFIG);

    @FFMPrefix("opus_decoder_")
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

    public static final DredDecoderCTL DRED_DECODER_CTL = ffmGenerate(DredDecoderCTL.class, LIBRARY_CONFIG);

    @FFMPrefix("opus_dred_decoder_")
    public interface DredDecoderCTL extends Opus.CTL {
        @FFMFirstVariadicArg(2)
        int ctl(@FFMPointer long dred_dec, int request);
        @FFMFirstVariadicArg(2)
        int ctl(@FFMPointer long dred_dec, int request, int value);
        @FFMFirstVariadicArg(2)
        int ctl(@FFMPointer long dred_dec, int request, @FFMNullable @FFMPointer long address);
        @FFMFirstVariadicArg(2)
        int ctl(@FFMPointer long dred_dec, int request, @FFMNullable @FFMPointer long address, int value);
    }

    /** Returns the opus {@link SharedLibrary}. */
    public static SharedLibrary getLibrary() {
        return OPUS;
    }

    public static final int
        OPUS_OK               = 0,
        OPUS_BAD_ARG          = -1,
        OPUS_BUFFER_TOO_SMALL = -2,
        OPUS_INTERNAL_ERROR   = -3,
        OPUS_INVALID_PACKET   = -4,
        OPUS_UNIMPLEMENTED    = -5,
        OPUS_INVALID_STATE    = -6,
        OPUS_ALLOC_FAIL       = -7;

    public static final int
        OPUS_SET_APPLICATION_REQUEST              = 4000,
        OPUS_GET_APPLICATION_REQUEST              = 4001,
        OPUS_SET_BITRATE_REQUEST                  = 4002,
        OPUS_GET_BITRATE_REQUEST                  = 4003,
        OPUS_SET_MAX_BANDWIDTH_REQUEST            = 4004,
        OPUS_GET_MAX_BANDWIDTH_REQUEST            = 4005,
        OPUS_SET_VBR_REQUEST                      = 4006,
        OPUS_GET_VBR_REQUEST                      = 4007,
        OPUS_SET_BANDWIDTH_REQUEST                = 4008,
        OPUS_GET_BANDWIDTH_REQUEST                = 4009,
        OPUS_SET_COMPLEXITY_REQUEST               = 4010,
        OPUS_GET_COMPLEXITY_REQUEST               = 4011,
        OPUS_SET_INBAND_FEC_REQUEST               = 4012,
        OPUS_GET_INBAND_FEC_REQUEST               = 4013,
        OPUS_SET_PACKET_LOSS_PERC_REQUEST         = 4014,
        OPUS_GET_PACKET_LOSS_PERC_REQUEST         = 4015,
        OPUS_SET_DTX_REQUEST                      = 4016,
        OPUS_GET_DTX_REQUEST                      = 4017,
        OPUS_SET_VBR_CONSTRAINT_REQUEST           = 4020,
        OPUS_GET_VBR_CONSTRAINT_REQUEST           = 4021,
        OPUS_SET_FORCE_CHANNELS_REQUEST           = 4022,
        OPUS_GET_FORCE_CHANNELS_REQUEST           = 4023,
        OPUS_SET_SIGNAL_REQUEST                   = 4024,
        OPUS_GET_SIGNAL_REQUEST                   = 4025,
        OPUS_GET_LOOKAHEAD_REQUEST                = 4027,
        OPUS_RESET_STATE                          = 4028,
        OPUS_GET_SAMPLE_RATE_REQUEST              = 4029,
        OPUS_GET_FINAL_RANGE_REQUEST              = 4031,
        OPUS_GET_PITCH_REQUEST                    = 4033,
        OPUS_SET_GAIN_REQUEST                     = 4034,
        OPUS_GET_GAIN_REQUEST                     = 4045,
        OPUS_SET_LSB_DEPTH_REQUEST                = 4036,
        OPUS_GET_LSB_DEPTH_REQUEST                = 4037,
        OPUS_GET_LAST_PACKET_DURATION_REQUEST     = 4039,
        OPUS_SET_EXPERT_FRAME_DURATION_REQUEST    = 4040,
        OPUS_GET_EXPERT_FRAME_DURATION_REQUEST    = 4041,
        OPUS_SET_PREDICTION_DISABLED_REQUEST      = 4042,
        OPUS_GET_PREDICTION_DISABLED_REQUEST      = 4043,
        OPUS_SET_PHASE_INVERSION_DISABLED_REQUEST = 4046,
        OPUS_GET_PHASE_INVERSION_DISABLED_REQUEST = 4047,
        OPUS_GET_IN_DTX_REQUEST                   = 4049,
        OPUS_SET_DRED_DURATION_REQUEST            = 4050,
        OPUS_GET_DRED_DURATION_REQUEST            = 4051,
        OPUS_SET_DNN_BLOB_REQUEST                 = 4052,
        OPUS_SET_OSCE_BWE_REQUEST                 = 4054,
        OPUS_GET_OSCE_BWE_REQUEST                 = 4055,
        OPUS_SET_QEXT_REQUEST                     = 4056,
        OPUS_GET_QEXT_REQUEST                     = 4057,
        OPUS_SET_IGNORE_EXTENSIONS_REQUEST        = 4058,
        OPUS_GET_IGNORE_EXTENSIONS_REQUEST        = 4059;

    public static final int
        OPUS_AUTO        = -1000,
        OPUS_BITRATE_MAX = -1;

    public static final int
        OPUS_APPLICATION_VOIP                = 2048,
        OPUS_APPLICATION_AUDIO               = 2049,
        OPUS_APPLICATION_RESTRICTED_LOWDELAY = 2051,
        OPUS_APPLICATION_RESTRICTED_SILK     = 2052,
        OPUS_APPLICATION_RESTRICTED_CELT     = 2053;

    public static final int
        OPUS_SIGNAL_VOICE = 3001,
        OPUS_SIGNAL_MUSIC = 3002;

    public static final int
        OPUS_BANDWIDTH_NARROWBAND    = 1101,
        OPUS_BANDWIDTH_MEDIUMBAND    = 1102,
        OPUS_BANDWIDTH_WIDEBAND      = 1103,
        OPUS_BANDWIDTH_SUPERWIDEBAND = 1104,
        OPUS_BANDWIDTH_FULLBAND      = 1105;

    public static final int
        OPUS_FRAMESIZE_ARG    = 5000,
        OPUS_FRAMESIZE_2_5_MS = 5001,
        OPUS_FRAMESIZE_5_MS   = 5002,
        OPUS_FRAMESIZE_10_MS  = 5003,
        OPUS_FRAMESIZE_20_MS  = 5004,
        OPUS_FRAMESIZE_40_MS  = 5005,
        OPUS_FRAMESIZE_60_MS  = 5006,
        OPUS_FRAMESIZE_80_MS  = 5007,
        OPUS_FRAMESIZE_100_MS = 5008,
        OPUS_FRAMESIZE_120_MS = 5009;

    protected Opus() {
        throw new UnsupportedOperationException();
    }

    // --- [ opus_encoder_get_size ] ---

    /** {@code int opus_encoder_get_size(int channels)} */
    public static int opus_encoder_get_size(int channels) {
        return $.encoder_get_size(channels);
    }

    // --- [ opus_encoder_create ] ---

    /** {@code OpusEncoder * opus_encoder_create(opus_int32 Fs, int channels, int application, int * error)} */
    public static @NativeType("OpusEncoder *") long opus_encoder_create(@NativeType("opus_int32") int Fs, int channels, int application, @Nullable @NativeType("int *") IntBuffer error) {
        if (CHECKS) {
            checkSafe(error, 1);
        }
        return $.encoder_create(Fs, channels, application, memAddressSafe(error));
    }

    // --- [ opus_encoder_init ] ---

    /** {@code int opus_encoder_init(OpusEncoder * st, opus_int32 Fs, int channels, int application)} */
    public static int opus_encoder_init(@NativeType("OpusEncoder *") long st, @NativeType("opus_int32") int Fs, int channels, int application) {
        return $.encoder_init(st, Fs, channels, application);
    }

    // --- [ opus_encode ] ---

    /** {@code opus_int32 opus_encode(OpusEncoder * st, opus_int16 const * pcm, int frame_size, unsigned char * data, opus_int32 max_data_bytes)} */
    public static @NativeType("opus_int32") int opus_encode(@NativeType("OpusEncoder *") long st, @NativeType("opus_int16 const *") ShortBuffer pcm, int frame_size, @NativeType("unsigned char *") ByteBuffer data) {
        if (CHECKS) {
            check(pcm, frame_size * memGetInt(st + 8));
        }
        return $.encode(st, memAddress(pcm), frame_size, memAddress(data), data.remaining());
    }

    // --- [ opus_encode24 ] ---

    /** {@code opus_int32 opus_encode24(OpusEncoder * st, opus_int32 const * pcm, int frame_size, unsigned char * data, opus_int32 max_data_bytes)} */
    public static @NativeType("opus_int32") int opus_encode24(@NativeType("OpusEncoder *") long st, @NativeType("opus_int32 const *") IntBuffer pcm, int frame_size, @NativeType("unsigned char *") ByteBuffer data) {
        if (CHECKS) {
            check(pcm, frame_size * memGetInt(st + 8));
        }
        return $.encode24(st, memAddress(pcm), frame_size, memAddress(data), data.remaining());
    }

    // --- [ opus_encode_float ] ---

    /** {@code opus_int32 opus_encode_float(OpusEncoder * st, float const * pcm, int frame_size, unsigned char * data, opus_int32 max_data_bytes)} */
    public static @NativeType("opus_int32") int opus_encode_float(@NativeType("OpusEncoder *") long st, @NativeType("float const *") FloatBuffer pcm, int frame_size, @NativeType("unsigned char *") ByteBuffer data) {
        if (CHECKS) {
            check(pcm, frame_size * memGetInt(st + 8));
        }
        return $.encode_float(st, memAddress(pcm), frame_size, memAddress(data), data.remaining());
    }

    // --- [ opus_encoder_destroy ] ---

    /** {@code void opus_encoder_destroy(OpusEncoder * st)} */
    public static void opus_encoder_destroy(@NativeType("OpusEncoder *") long st) {
        $.encoder_destroy(st);
    }

    // --- [ opus_encoder_ctl ] ---

    /** {@code int opus_encoder_ctl(OpusEncoder * st, int request)} */
    public static int opus_encoder_ctl(@NativeType("OpusEncoder *") long st, int request) {
        return ENCODER_CTL.ctl(st, request);
    }

    // --- [ opus_encoder_ctl ] ---

    /** {@code int opus_encoder_ctl(OpusEncoder * st, int request, int value)} */
    private static int opus_encoder_ctl(@NativeType("OpusEncoder *") long st, int request, int value) {
        return ENCODER_CTL.ctl(st, request, value);
    }

    // --- [ opus_encoder_ctl ] ---

    /** {@code int opus_encoder_ctl(OpusEncoder * st, int request, void * address)} */
    private static int opus_encoder_ctl(@NativeType("OpusEncoder *") long st, int request, @NativeType("void *") long address) {
        return ENCODER_CTL.ctl(st, request, address);
    }

    // --- [ opus_encoder_ctl ] ---

    /** {@code int opus_encoder_ctl(OpusEncoder * st, int request, void * address, int value)} */
    private static int opus_encoder_ctl(@NativeType("OpusEncoder *") long st, int request, @NativeType("void *") long address, int value) {
        return ENCODER_CTL.ctl(st, request, address, value);
    }

    // --- [ opus_decoder_get_size ] ---

    /** {@code int opus_decoder_get_size(int channels)} */
    public static int opus_decoder_get_size(int channels) {
        return $.decoder_get_size(channels);
    }

    // --- [ opus_decoder_create ] ---

    /** {@code OpusDecoder * opus_decoder_create(opus_int32 Fs, int channels, int * error)} */
    public static @NativeType("OpusDecoder *") long opus_decoder_create(@NativeType("opus_int32") int Fs, int channels, @Nullable @NativeType("int *") IntBuffer error) {
        if (CHECKS) {
            checkSafe(error, 1);
        }
        return $.decoder_create(Fs, channels, memAddressSafe(error));
    }

    // --- [ opus_decoder_init ] ---

    /** {@code int opus_decoder_init(OpusDecoder * st, opus_int32 Fs, int channels)} */
    public static int opus_decoder_init(@NativeType("OpusDecoder *") long st, @NativeType("opus_int32") int Fs, int channels) {
        return $.decoder_init(st, Fs, channels);
    }

    // --- [ opus_decode ] ---

    /** {@code int opus_decode(OpusDecoder * st, unsigned char const * data, opus_int32 len, opus_int16 * pcm, int frame_size, int decode_fec)} */
    public static int opus_decode(@NativeType("OpusDecoder *") long st, @Nullable @NativeType("unsigned char const *") ByteBuffer data, @NativeType("opus_int16 *") ShortBuffer pcm, int frame_size, int decode_fec) {
        if (CHECKS) {
            check(pcm, frame_size * memGetInt(st + 8));
        }
        return $.decode(st, memAddressSafe(data), remainingSafe(data), memAddress(pcm), frame_size, decode_fec);
    }

    // --- [ opus_decode24 ] ---

    /** {@code int opus_decode24(OpusDecoder * st, unsigned char const * data, opus_int32 len, opus_int32 * pcm, int frame_size, int decode_fec)} */
    public static int opus_decode24(@NativeType("OpusDecoder *") long st, @Nullable @NativeType("unsigned char const *") ByteBuffer data, @NativeType("opus_int32 *") IntBuffer pcm, int frame_size, int decode_fec) {
        if (CHECKS) {
            check(pcm, frame_size * memGetInt(st + 8));
        }
        return $.decode24(st, memAddressSafe(data), remainingSafe(data), memAddress(pcm), frame_size, decode_fec);
    }

    // --- [ opus_decode_float ] ---

    /** {@code int opus_decode_float(OpusDecoder * st, unsigned char const * data, opus_int32 len, float * pcm, int frame_size, int decode_fec)} */
    public static int opus_decode_float(@NativeType("OpusDecoder *") long st, @Nullable @NativeType("unsigned char const *") ByteBuffer data, @NativeType("float *") FloatBuffer pcm, int frame_size, int decode_fec) {
        if (CHECKS) {
            check(pcm, frame_size * memGetInt(st + 8));
        }
        return $.decode_float(st, memAddressSafe(data), remainingSafe(data), memAddress(pcm), frame_size, decode_fec);
    }

    // --- [ opus_decoder_ctl ] ---

    /** {@code int opus_decoder_ctl(OpusDecoder * st, int request)} */
    public static int opus_decoder_ctl(@NativeType("OpusDecoder *") long st, int request) {
        return DECODER_CTL.ctl(st, request);
    }

    // --- [ opus_decoder_ctl ] ---

    /** {@code int opus_decoder_ctl(OpusDecoder * st, int request, int value)} */
    private static int opus_decoder_ctl(@NativeType("OpusDecoder *") long st, int request, int value) {
        return DECODER_CTL.ctl(st, request, value);
    }

    // --- [ opus_decoder_ctl ] ---

    /** {@code int opus_decoder_ctl(OpusDecoder * st, int request, void * address)} */
    private static int opus_decoder_ctl(@NativeType("OpusDecoder *") long st, int request, @NativeType("void *") long address) {
        return DECODER_CTL.ctl(st, request, address);
    }

    // --- [ opus_decoder_ctl ] ---

    /** {@code int opus_decoder_ctl(OpusDecoder * st, int request, void * address, int value)} */
    private static int opus_decoder_ctl(@NativeType("OpusDecoder *") long st, int request, @NativeType("void *") long address, int value) {
        return DECODER_CTL.ctl(st, request, address, value);
    }

    // --- [ opus_decoder_destroy ] ---

    /** {@code void opus_decoder_destroy(OpusDecoder * st)} */
    public static void opus_decoder_destroy(@NativeType("OpusDecoder *") long st) {
        $.decoder_destroy(st);
    }

    // --- [ opus_dred_decoder_get_size ] ---

    /** {@code int opus_dred_decoder_get_size(void)} */
    public static int opus_dred_decoder_get_size() {
        return $.dred_decoder_get_size();
    }

    // --- [ opus_dred_decoder_create ] ---

    /** {@code OpusDREDDecoder * opus_dred_decoder_create(int * error)} */
    public static @NativeType("OpusDREDDecoder *") long opus_dred_decoder_create(@Nullable @NativeType("int *") IntBuffer error) {
        if (CHECKS) {
            checkSafe(error, 1);
        }
        return $.dred_decoder_create(memAddressSafe(error));
    }

    // --- [ opus_dred_decoder_init ] ---

    /** {@code int opus_dred_decoder_init(OpusDREDDecoder * dec)} */
    public static int opus_dred_decoder_init(@NativeType("OpusDREDDecoder *") long dec) {
        return $.dred_decoder_init(dec);
    }

    // --- [ opus_dred_decoder_destroy ] ---

    /** {@code void opus_dred_decoder_destroy(OpusDREDDecoder * dec)} */
    public static void opus_dred_decoder_destroy(@NativeType("OpusDREDDecoder *") long dec) {
        $.dred_decoder_destroy(dec);
    }

    // --- [ opus_dred_decoder_ctl ] ---

    /** {@code int opus_dred_decoder_ctl(OpusDREDDecoder * dred_dec, int request)} */
    public static int opus_dred_decoder_ctl(@NativeType("OpusDREDDecoder *") long dred_dec, int request) {
        return DRED_DECODER_CTL.ctl(dred_dec, request);
    }

    // --- [ opus_dred_decoder_ctl ] ---

    /** {@code int opus_dred_decoder_ctl(OpusDREDDecoder * dred_dec, int request, int value)} */
    private static int opus_dred_decoder_ctl(@NativeType("OpusDREDDecoder *") long dred_dec, int request, int value) {
        return DRED_DECODER_CTL.ctl(dred_dec, request, value);
    }

    // --- [ opus_dred_decoder_ctl ] ---

    /** {@code int opus_dred_decoder_ctl(OpusDREDDecoder * dred_dec, int request, void * address)} */
    private static int opus_dred_decoder_ctl(@NativeType("OpusDREDDecoder *") long dred_dec, int request, @NativeType("void *") long address) {
        return DRED_DECODER_CTL.ctl(dred_dec, request, address);
    }

    // --- [ opus_dred_decoder_ctl ] ---

    /** {@code int opus_dred_decoder_ctl(OpusDREDDecoder * dred_dec, int request, void * address, int value)} */
    private static int opus_dred_decoder_ctl(@NativeType("OpusDREDDecoder *") long dred_dec, int request, @NativeType("void *") long address, int value) {
        return DRED_DECODER_CTL.ctl(dred_dec, request, address, value);
    }

    // --- [ opus_dred_get_size ] ---

    /** {@code int opus_dred_get_size(void)} */
    public static int opus_dred_get_size() {
        return $.dred_get_size();
    }

    // --- [ opus_dred_alloc ] ---

    /** {@code OpusDRED * opus_dred_alloc(int * error)} */
    public static @NativeType("OpusDRED *") long opus_dred_alloc(@Nullable @NativeType("int *") IntBuffer error) {
        if (CHECKS) {
            checkSafe(error, 1);
        }
        return $.dred_alloc(memAddressSafe(error));
    }

    // --- [ opus_dred_free ] ---

    /** {@code void opus_dred_free(OpusDRED * dec)} */
    public static void opus_dred_free(@NativeType("OpusDRED *") long dec) {
        $.dred_free(dec);
    }

    // --- [ opus_dred_parse ] ---

    /** {@code int opus_dred_parse(OpusDREDDecoder * dred_dec, OpusDRED * dred, unsigned char const * data, opus_int32 len, opus_int32 max_dred_samples, opus_int32 sampling_rate, int * dred_end, int defer_processing)} */
    public static int opus_dred_parse(@NativeType("OpusDREDDecoder *") long dred_dec, @NativeType("OpusDRED *") long dred, @NativeType("unsigned char const *") ByteBuffer data, @NativeType("opus_int32") int max_dred_samples, @NativeType("opus_int32") int sampling_rate, @Nullable @NativeType("int *") IntBuffer dred_end, @NativeType("int") boolean defer_processing) {
        if (CHECKS) {
            checkSafe(dred_end, 1);
        }
        return $.dred_parse(dred_dec, dred, memAddress(data), data.remaining(), max_dred_samples, sampling_rate, memAddressSafe(dred_end), defer_processing);
    }

    // --- [ opus_dred_process ] ---

    /** {@code int opus_dred_process(OpusDREDDecoder * dred_dec, OpusDRED const * src, OpusDRED * dst)} */
    public static int opus_dred_process(@NativeType("OpusDREDDecoder *") long dred_dec, @NativeType("OpusDRED const *") long src, @NativeType("OpusDRED *") long dst) {
        return $.dred_process(dred_dec, src, dst);
    }

    // --- [ opus_decoder_dred_decode ] ---

    /** {@code int opus_decoder_dred_decode(OpusDecoder * st, OpusDRED const * dred, opus_int32 dred_offset, opus_int16 * pcm, int frame_size)} */
    public static int opus_decoder_dred_decode(@NativeType("OpusDecoder *") long st, @NativeType("OpusDRED const *") long dred, @NativeType("opus_int32") int dred_offset, @NativeType("opus_int16 *") ShortBuffer pcm, int frame_size) {
        if (CHECKS) {
            check(pcm, frame_size * memGetInt(st + 8));
        }
        return $.decoder_dred_decode(st, dred, dred_offset, memAddress(pcm), frame_size);
    }

    // --- [ opus_decoder_dred_decode24 ] ---

    /** {@code int opus_decoder_dred_decode24(OpusDecoder * st, OpusDRED const * dred, opus_int32 dred_offset, opus_int32 * pcm, int frame_size)} */
    public static int opus_decoder_dred_decode24(@NativeType("OpusDecoder *") long st, @NativeType("OpusDRED const *") long dred, @NativeType("opus_int32") int dred_offset, @NativeType("opus_int32 *") IntBuffer pcm, int frame_size) {
        if (CHECKS) {
            check(pcm, frame_size * memGetInt(st + 8));
        }
        return $.decoder_dred_decode24(st, dred, dred_offset, memAddress(pcm), frame_size);
    }

    // --- [ opus_decoder_dred_decode_float ] ---

    /** {@code int opus_decoder_dred_decode_float(OpusDecoder * st, OpusDRED const * dred, opus_int32 dred_offset, float * pcm, int frame_size)} */
    public static int opus_decoder_dred_decode_float(@NativeType("OpusDecoder *") long st, @NativeType("OpusDRED const *") long dred, @NativeType("opus_int32") int dred_offset, @NativeType("float *") FloatBuffer pcm, int frame_size) {
        if (CHECKS) {
            check(pcm, frame_size * memGetInt(st + 8));
        }
        return $.decoder_dred_decode_float(st, dred, dred_offset, memAddress(pcm), frame_size);
    }

    // --- [ opus_packet_parse ] ---

    /** {@code int opus_packet_parse(unsigned char const * data, opus_int32 len, unsigned char * out_toc, unsigned char const ** frames, opus_int16 * size, int * payload_offset)} */
    public static int opus_packet_parse(@NativeType("unsigned char const *") ByteBuffer data, @Nullable @NativeType("unsigned char *") ByteBuffer out_toc, @Nullable @NativeType("unsigned char const **") PointerBuffer frames, @NativeType("opus_int16 *") ShortBuffer size, @Nullable @NativeType("int *") IntBuffer payload_offset) {
        if (CHECKS) {
            checkSafe(out_toc, 1);
            checkSafe(frames, 48);
            check(size, 48);
            checkSafe(payload_offset, 1);
        }
        return $.packet_parse(memAddress(data), data.remaining(), memAddressSafe(out_toc), memAddressSafe(frames), memAddress(size), memAddressSafe(payload_offset));
    }

    // --- [ opus_packet_get_bandwidth ] ---

    /** {@code int opus_packet_get_bandwidth(unsigned char const * data)} */
    public static int opus_packet_get_bandwidth(@NativeType("unsigned char const *") ByteBuffer data) {
        if (CHECKS) {
            check(data, 1);
        }
        return $.packet_get_bandwidth(memAddress(data));
    }

    // --- [ opus_packet_get_samples_per_frame ] ---

    /** {@code int opus_packet_get_samples_per_frame(unsigned char const * data, opus_int32 Fs)} */
    public static int opus_packet_get_samples_per_frame(@NativeType("unsigned char const *") ByteBuffer data, @NativeType("opus_int32") int Fs) {
        if (CHECKS) {
            check(data, 1);
        }
        return $.packet_get_samples_per_frame(memAddress(data), Fs);
    }

    // --- [ opus_packet_get_nb_channels ] ---

    /** {@code int opus_packet_get_nb_channels(unsigned char const * data)} */
    public static int opus_packet_get_nb_channels(@NativeType("unsigned char const *") ByteBuffer data) {
        return $.packet_get_nb_channels(memAddress(data));
    }

    // --- [ opus_packet_get_nb_frames ] ---

    /** {@code int opus_packet_get_nb_frames(unsigned char const * packet, opus_int32 len)} */
    public static int opus_packet_get_nb_frames(@NativeType("unsigned char const *") ByteBuffer packet) {
        return $.packet_get_nb_frames(memAddress(packet), packet.remaining());
    }

    // --- [ opus_packet_get_nb_samples ] ---

    /** {@code int opus_packet_get_nb_samples(unsigned char const * packet, opus_int32 len, opus_int32 Fs)} */
    public static int opus_packet_get_nb_samples(@NativeType("unsigned char const *") ByteBuffer packet, @NativeType("opus_int32") int Fs) {
        return $.packet_get_nb_samples(memAddress(packet), packet.remaining(), Fs);
    }

    // --- [ opus_packet_has_lbrr ] ---

    /** {@code int opus_packet_has_lbrr(unsigned char const * packet, opus_int32 len)} */
    public static int opus_packet_has_lbrr(@NativeType("unsigned char const *") ByteBuffer packet) {
        return $.packet_has_lbrr(memAddress(packet), packet.remaining());
    }

    // --- [ opus_decoder_get_nb_samples ] ---

    /** {@code int opus_decoder_get_nb_samples(OpusDecoder const * dec, unsigned char const * packet, opus_int32 len)} */
    public static int opus_decoder_get_nb_samples(@NativeType("OpusDecoder const *") long dec, @NativeType("unsigned char const *") ByteBuffer packet) {
        return $.decoder_get_nb_samples(dec, memAddress(packet), packet.remaining());
    }

    // --- [ opus_pcm_soft_clip ] ---

    /** {@code void opus_pcm_soft_clip(float * pcm, int frame_size, int channels, float * softclip_mem)} */
    public static void opus_pcm_soft_clip(@NativeType("float *") FloatBuffer pcm, int frame_size, @NativeType("float *") FloatBuffer softclip_mem) {
        if (CHECKS) {
            check(pcm, frame_size * softclip_mem.remaining());
        }
        $.pcm_soft_clip(memAddress(pcm), frame_size, softclip_mem.remaining(), memAddress(softclip_mem));
    }

    // --- [ opus_repacketizer_get_size ] ---

    /** {@code int opus_repacketizer_get_size(void)} */
    public static int opus_repacketizer_get_size() {
        return $.repacketizer_get_size();
    }

    // --- [ opus_repacketizer_init ] ---

    /** {@code OpusRepacketizer * opus_repacketizer_init(OpusRepacketizer * rp)} */
    public static @NativeType("OpusRepacketizer *") long opus_repacketizer_init(@NativeType("OpusRepacketizer *") long rp) {
        return $.repacketizer_init(rp);
    }

    // --- [ opus_repacketizer_create ] ---

    /** {@code OpusRepacketizer * opus_repacketizer_create(void)} */
    public static @NativeType("OpusRepacketizer *") long opus_repacketizer_create() {
        return $.repacketizer_create();
    }

    // --- [ opus_repacketizer_destroy ] ---

    /** {@code void opus_repacketizer_destroy(OpusRepacketizer * rp)} */
    public static void opus_repacketizer_destroy(@NativeType("OpusRepacketizer *") long rp) {
        $.repacketizer_destroy(rp);
    }

    // --- [ opus_repacketizer_cat ] ---

    /** {@code int opus_repacketizer_cat(OpusRepacketizer * rp, unsigned char const * data, opus_int32 len)} */
    public static int opus_repacketizer_cat(@NativeType("OpusRepacketizer *") long rp, @NativeType("unsigned char const *") ByteBuffer data) {
        return $.repacketizer_cat(rp, memAddress(data), data.remaining());
    }

    // --- [ opus_repacketizer_out_range ] ---

    /** {@code opus_int32 opus_repacketizer_out_range(OpusRepacketizer * rp, int begin, int end, unsigned char const * data, opus_int32 maxlen)} */
    public static @NativeType("opus_int32") int opus_repacketizer_out_range(@NativeType("OpusRepacketizer *") long rp, int begin, int end, @NativeType("unsigned char const *") ByteBuffer data) {
        return $.repacketizer_out_range(rp, begin, end, memAddress(data), data.remaining());
    }

    // --- [ opus_repacketizer_get_nb_frames ] ---

    /** {@code int opus_repacketizer_get_nb_frames(OpusRepacketizer * rp)} */
    public static int opus_repacketizer_get_nb_frames(@NativeType("OpusRepacketizer *") long rp) {
        return $.repacketizer_get_nb_frames(rp);
    }

    // --- [ opus_repacketizer_out ] ---

    /** {@code opus_int32 opus_repacketizer_out(OpusRepacketizer * rp, unsigned char const * data, opus_int32 maxlen)} */
    public static @NativeType("opus_int32") int opus_repacketizer_out(@NativeType("OpusRepacketizer *") long rp, @NativeType("unsigned char const *") ByteBuffer data) {
        return $.repacketizer_out(rp, memAddress(data), data.remaining());
    }

    // --- [ opus_packet_pad ] ---

    /** {@code int opus_packet_pad(unsigned char const * data, opus_int32 len, opus_int32 new_len)} */
    public static int opus_packet_pad(@NativeType("unsigned char const *") ByteBuffer data, @NativeType("opus_int32") int len, @NativeType("opus_int32") int new_len) {
        if (CHECKS) {
            check(data, Math.max(len, new_len));
        }
        return $.packet_pad(memAddress(data), len, new_len);
    }

    // --- [ opus_packet_unpad ] ---

    /** {@code opus_int32 opus_packet_unpad(unsigned char const * data, opus_int32 len)} */
    public static @NativeType("opus_int32") int opus_packet_unpad(@NativeType("unsigned char const *") ByteBuffer data, @NativeType("opus_int32") int len) {
        if (CHECKS) {
            check(data, len);
        }
        return $.packet_unpad(memAddress(data), len);
    }

    // --- [ opus_multistream_packet_pad ] ---

    /** {@code int opus_multistream_packet_pad(unsigned char const * data, opus_int32 len, opus_int32 new_len, int nb_streams)} */
    public static int opus_multistream_packet_pad(@NativeType("unsigned char const *") ByteBuffer data, @NativeType("opus_int32") int len, @NativeType("opus_int32") int new_len, int nb_streams) {
        if (CHECKS) {
            check(data, Math.max(len, new_len));
        }
        return $.multistream_packet_pad(memAddress(data), len, new_len, nb_streams);
    }

    // --- [ opus_multistream_packet_unpad ] ---

    /** {@code opus_int32 opus_multistream_packet_unpad(unsigned char const * data, opus_int32 len, int nb_streams)} */
    public static @NativeType("opus_int32") int opus_multistream_packet_unpad(@NativeType("unsigned char const *") ByteBuffer data, @NativeType("opus_int32") int len, int nb_streams) {
        if (CHECKS) {
            check(data, len);
        }
        return $.multistream_packet_unpad(memAddress(data), len, nb_streams);
    }

    // --- [ opus_strerror ] ---

    /** {@code char * opus_strerror(int error)} */
    public static @Nullable @NativeType("char *") String opus_strerror(int error) {
        var __result = $.strerror(error);
        return memASCIISafe(__result);
    }

    // --- [ opus_get_version_string ] ---

    /** {@code char * opus_get_version_string(void)} */
    public static @Nullable @NativeType("char *") String opus_get_version_string() {
        var __result = $.get_version_string();
        return memASCIISafe(__result);
    }

    public static int opus_encoder_ctl(@NativeType("OpusEncoder *") long st, CTLRequest request) {
        return request.invoke(ENCODER_CTL, st);
    }

    public static int opus_decoder_ctl(@NativeType("OpusDecoder *") long st, CTLRequest request) {
        return request.invoke(DECODER_CTL, st);
    }

    public static int opus_dred_decoder_ctl(@NativeType("OpusDREDDecoder *") long dred_dec, CTLRequest request) {
        return request.invoke(DRED_DECODER_CTL, dred_dec);
    }

    /** Common interface for the typed variadic CTL entry points. */
    public interface CTL {
        int ctl(long st, int request);
        int ctl(long st, int request, int value);
        int ctl(long st, int request, long address);
        int ctl(long st, int request, long address, int value);
    }

    public sealed interface CTLRequest permits CTLRequestV, CTLRequestI, CTLRequestP, CTLRequestPI {
        int request();

        int invoke(CTL binding, long st);
    }

    public record CTLRequestV(int request) implements CTLRequest {
        @Override
        public int invoke(CTL binding, long st) {
            return binding.ctl(st, request);
        }
    }

    public record CTLRequestI(int request, int value) implements CTLRequest {
        @Override
        public int invoke(CTL binding, long st) {
            return binding.ctl(st, request, value);
        }
    }

    public record CTLRequestP(int request, long address) implements CTLRequest {
        @Override
        public int invoke(CTL binding, long st) {
            return binding.ctl(st, request, address);
        }
    }

    public record CTLRequestPI(int request, long address, int value) implements CTLRequest {
        @Override
        public int invoke(CTL binding, long st) {
            return binding.ctl(st, request, address, value);
        }
    }

    public static CTLRequest OPUS_SET_COMPLEXITY(int value) { return new CTLRequestI(OPUS_SET_COMPLEXITY_REQUEST, value); }
    public static CTLRequest OPUS_GET_COMPLEXITY(IntBuffer value) { return new CTLRequestP(OPUS_GET_COMPLEXITY_REQUEST, memAddress(value)); }

    public static CTLRequest OPUS_SET_BITRATE(int value) { return new CTLRequestI(OPUS_SET_BITRATE_REQUEST, value); }
    public static CTLRequest OPUS_GET_BITRATE(IntBuffer value) { return new CTLRequestP(OPUS_GET_BITRATE_REQUEST, memAddress(value)); }

    public static CTLRequest OPUS_SET_VBR(int value) { return new CTLRequestI(OPUS_SET_VBR_REQUEST, value); }
    public static CTLRequest OPUS_GET_VBR(IntBuffer value) { return new CTLRequestP(OPUS_GET_VBR_REQUEST, memAddress(value)); }

    public static CTLRequest OPUS_SET_VBR_CONSTRAINT(int value) { return new CTLRequestI(OPUS_SET_VBR_CONSTRAINT_REQUEST, value); }
    public static CTLRequest OPUS_GET_VBR_CONSTRAINT(IntBuffer value) { return new CTLRequestP(OPUS_GET_VBR_CONSTRAINT_REQUEST, memAddress(value)); }

    public static CTLRequest OPUS_SET_FORCE_CHANNELS(int value) { return new CTLRequestI(OPUS_SET_FORCE_CHANNELS_REQUEST, value); }
    public static CTLRequest OPUS_GET_FORCE_CHANNELS(IntBuffer value) { return new CTLRequestP(OPUS_GET_FORCE_CHANNELS_REQUEST, memAddress(value)); }

    public static CTLRequest OPUS_SET_MAX_BANDWIDTH(int value) { return new CTLRequestI(OPUS_SET_MAX_BANDWIDTH_REQUEST, value); }
    public static CTLRequest OPUS_GET_MAX_BANDWIDTH(IntBuffer value) { return new CTLRequestP(OPUS_GET_MAX_BANDWIDTH_REQUEST, memAddress(value)); }

    public static CTLRequest OPUS_SET_BANDWIDTH(int value) { return new CTLRequestI(OPUS_SET_BANDWIDTH_REQUEST, value); }
    public static CTLRequest OPUS_GET_BANDWIDTH(IntBuffer value) { return new CTLRequestP(OPUS_GET_BANDWIDTH_REQUEST, memAddress(value)); }

    public static CTLRequest OPUS_SET_SIGNAL(int value) { return new CTLRequestI(OPUS_SET_SIGNAL_REQUEST, value); }
    public static CTLRequest OPUS_GET_SIGNAL(IntBuffer value) { return new CTLRequestP(OPUS_GET_SIGNAL_REQUEST, memAddress(value)); }

    public static CTLRequest OPUS_SET_APPLICATION(int value) { return new CTLRequestI(OPUS_SET_APPLICATION_REQUEST, value); }
    public static CTLRequest OPUS_GET_APPLICATION(IntBuffer value) { return new CTLRequestP(OPUS_GET_APPLICATION_REQUEST, memAddress(value)); }

    public static CTLRequest OPUS_GET_LOOKAHEAD(IntBuffer value) { return new CTLRequestP(OPUS_GET_LOOKAHEAD_REQUEST, memAddress(value)); }

    public static CTLRequest OPUS_SET_INBAND_FEC(int value) { return new CTLRequestI(OPUS_SET_INBAND_FEC_REQUEST, value); }
    public static CTLRequest OPUS_GET_INBAND_FEC(IntBuffer value) { return new CTLRequestP(OPUS_GET_INBAND_FEC_REQUEST, memAddress(value)); }

    public static CTLRequest OPUS_SET_PACKET_LOSS_PERC(int value) { return new CTLRequestI(OPUS_SET_PACKET_LOSS_PERC_REQUEST, value); }
    public static CTLRequest OPUS_GET_PACKET_LOSS_PERC(IntBuffer value) { return new CTLRequestP(OPUS_GET_PACKET_LOSS_PERC_REQUEST, memAddress(value)); }

    public static CTLRequest OPUS_SET_DTX(int value) { return new CTLRequestI(OPUS_SET_DTX_REQUEST, value); }
    public static CTLRequest OPUS_GET_DTX(IntBuffer value) { return new CTLRequestP(OPUS_GET_DTX_REQUEST, memAddress(value)); }

    public static CTLRequest OPUS_SET_LSB_DEPTH(int value) { return new CTLRequestI(OPUS_SET_LSB_DEPTH_REQUEST, value); }
    public static CTLRequest OPUS_GET_LSB_DEPTH(IntBuffer value) { return new CTLRequestP(OPUS_GET_LSB_DEPTH_REQUEST, memAddress(value)); }

    public static CTLRequest OPUS_SET_EXPERT_FRAME_DURATION(int value) { return new CTLRequestI(OPUS_SET_EXPERT_FRAME_DURATION_REQUEST, value); }
    public static CTLRequest OPUS_GET_EXPERT_FRAME_DURATION(IntBuffer value) { return new CTLRequestP(OPUS_GET_EXPERT_FRAME_DURATION_REQUEST, memAddress(value)); }

    public static CTLRequest OPUS_SET_PREDICTION_DISABLED(int value) { return new CTLRequestI(OPUS_SET_PREDICTION_DISABLED_REQUEST, value); }
    public static CTLRequest OPUS_GET_PREDICTION_DISABLED(IntBuffer value) { return new CTLRequestP(OPUS_GET_PREDICTION_DISABLED_REQUEST, memAddress(value)); }

    public static CTLRequest OPUS_SET_DRED_DURATION_REQUEST(int value) { return new CTLRequestI(OPUS_SET_DRED_DURATION_REQUEST, value); }
    public static CTLRequest OPUS_GET_DRED_DURATION_REQUEST(IntBuffer value) { return new CTLRequestP(OPUS_GET_DRED_DURATION_REQUEST, memAddress(value)); }

    public static CTLRequest OPUS_SET_DNN_BLOB_REQUEST(ByteBuffer data, int len) { return new CTLRequestPI(OPUS_SET_DNN_BLOB_REQUEST, memAddress(data), len); }

    public static CTLRequest OPUS_SET_QEXT(int value) { return new CTLRequestI(OPUS_SET_QEXT_REQUEST, value); }
    public static CTLRequest OPUS_GET_QEXT(IntBuffer value) { return new CTLRequestP(OPUS_GET_QEXT_REQUEST, memAddress(value)); }

    public static CTLRequest OPUS_GET_FINAL_RANGE(IntBuffer value) { return new CTLRequestP(OPUS_GET_FINAL_RANGE_REQUEST, memAddress(value)); }

    public static CTLRequest OPUS_GET_SAMPLE_RATE(IntBuffer value) { return new CTLRequestP(OPUS_GET_SAMPLE_RATE_REQUEST, memAddress(value)); }

    public static CTLRequest OPUS_SET_PHASE_INVERSION_DISABLED(int value) { return new CTLRequestI(OPUS_SET_PHASE_INVERSION_DISABLED_REQUEST, value); }
    public static CTLRequest OPUS_GET_PHASE_INVERSION_DISABLED(IntBuffer value) { return new CTLRequestP(OPUS_GET_PHASE_INVERSION_DISABLED_REQUEST, memAddress(value)); }

    public static CTLRequest OPUS_GET_IN_DTX(IntBuffer value) { return new CTLRequestP(OPUS_GET_IN_DTX_REQUEST, memAddress(value)); }

    public static CTLRequest OPUS_SET_GAIN(int value) { return new CTLRequestI(OPUS_SET_GAIN_REQUEST, value); }
    public static CTLRequest OPUS_GET_GAIN(IntBuffer value) { return new CTLRequestP(OPUS_GET_GAIN_REQUEST, memAddress(value)); }

    public static CTLRequest OPUS_GET_LAST_PACKET_DURATION(IntBuffer value) { return new CTLRequestP(OPUS_GET_LAST_PACKET_DURATION_REQUEST, memAddress(value)); }

    public static CTLRequest OPUS_GET_PITCH(IntBuffer value) { return new CTLRequestP(OPUS_GET_PITCH_REQUEST, memAddress(value)); }

    public static CTLRequest OPUS_SET_OSCE_BWE(int value) { return new CTLRequestI(OPUS_SET_OSCE_BWE_REQUEST, value); }
    public static CTLRequest OPUS_GET_OSCE_BWE(IntBuffer value) { return new CTLRequestP(OPUS_GET_OSCE_BWE_REQUEST, memAddress(value)); }

    public static CTLRequest OPUS_SET_IGNORE_EXTENSIONS(int value) { return new CTLRequestI(OPUS_SET_IGNORE_EXTENSIONS_REQUEST, value); }
    public static CTLRequest OPUS_GET_IGNORE_EXTENSIONS(IntBuffer value) { return new CTLRequestP(OPUS_GET_IGNORE_EXTENSIONS_REQUEST, memAddress(value)); }

}