/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package opus.templates

import opus.*
import org.lwjgl.generator.*

val Opus = "Opus".nativeClass(Module.OPUS, prefix = "OPUS", prefixMethod = "opus_", binding = OPUS_BINDING) {
    ints(
        "OK".."0",
        "BAD_ARG".."-1",
        "BUFFER_TOO_SMALL".."-2",
        "INTERNAL_ERROR".."-3",
        "INVALID_PACKET".."-4",
        "UNIMPLEMENTED".."-5",
        "INVALID_STATE".."-6",
        "ALLOC_FAIL".."-7"
    )

    ints(
        "SET_APPLICATION_REQUEST".."4000",
        "GET_APPLICATION_REQUEST".."4001",
        "SET_BITRATE_REQUEST".."4002",
        "GET_BITRATE_REQUEST".."4003",
        "SET_MAX_BANDWIDTH_REQUEST".."4004",
        "GET_MAX_BANDWIDTH_REQUEST".."4005",
        "SET_VBR_REQUEST".."4006",
        "GET_VBR_REQUEST".."4007",
        "SET_BANDWIDTH_REQUEST".."4008",
        "GET_BANDWIDTH_REQUEST".."4009",
        "SET_COMPLEXITY_REQUEST".."4010",
        "GET_COMPLEXITY_REQUEST".."4011",
        "SET_INBAND_FEC_REQUEST".."4012",
        "GET_INBAND_FEC_REQUEST".."4013",
        "SET_PACKET_LOSS_PERC_REQUEST".."4014",
        "GET_PACKET_LOSS_PERC_REQUEST".."4015",
        "SET_DTX_REQUEST".."4016",
        "GET_DTX_REQUEST".."4017",
        "SET_VBR_CONSTRAINT_REQUEST".."4020",
        "GET_VBR_CONSTRAINT_REQUEST".."4021",
        "SET_FORCE_CHANNELS_REQUEST".."4022",
        "GET_FORCE_CHANNELS_REQUEST".."4023",
        "SET_SIGNAL_REQUEST".."4024",
        "GET_SIGNAL_REQUEST".."4025",
        "GET_LOOKAHEAD_REQUEST".."4027",
        "RESET_STATE".."4028",
        "GET_SAMPLE_RATE_REQUEST".."4029",
        "GET_FINAL_RANGE_REQUEST".."4031",
        "GET_PITCH_REQUEST".."4033",
        "SET_GAIN_REQUEST".."4034",
        "GET_GAIN_REQUEST".."4045", /* Should have been 4035 */
        "SET_LSB_DEPTH_REQUEST".."4036",
        "GET_LSB_DEPTH_REQUEST".."4037",
        "GET_LAST_PACKET_DURATION_REQUEST".."4039",
        "SET_EXPERT_FRAME_DURATION_REQUEST".."4040",
        "GET_EXPERT_FRAME_DURATION_REQUEST".."4041",
        "SET_PREDICTION_DISABLED_REQUEST".."4042",
        "GET_PREDICTION_DISABLED_REQUEST".."4043",
        /* Don't use 4045, it's already taken by OPUS_GET_GAIN_REQUEST */
        "SET_PHASE_INVERSION_DISABLED_REQUEST".."4046",
        "GET_PHASE_INVERSION_DISABLED_REQUEST".."4047",
        "GET_IN_DTX_REQUEST".."4049",
        "SET_DRED_DURATION_REQUEST".."4050",
        "GET_DRED_DURATION_REQUEST".."4051",
        "SET_DNN_BLOB_REQUEST".."4052",
        /*#define OPUS_GET_DNN_BLOB_REQUEST 4053 */
        "SET_OSCE_BWE_REQUEST".."4054",
        "GET_OSCE_BWE_REQUEST".."4055",
        "SET_QEXT_REQUEST".."4056",
        "GET_QEXT_REQUEST".."4057",
        "SET_IGNORE_EXTENSIONS_REQUEST".."4058",
        "GET_IGNORE_EXTENSIONS_REQUEST".."4059"
    )

    ints(
        "AUTO".."-1000",
        "BITRATE_MAX".."-1"
    )

    ints(
        "APPLICATION_VOIP".."2048",
        "APPLICATION_AUDIO".."2049",
        "APPLICATION_RESTRICTED_LOWDELAY".."2051",
        "APPLICATION_RESTRICTED_SILK".."2052",
        "APPLICATION_RESTRICTED_CELT".."2053"
    )

    ints(
        "SIGNAL_VOICE".."3001",
        "SIGNAL_MUSIC".."3002"
    )

    ints(
        "BANDWIDTH_NARROWBAND".."1101",
        "BANDWIDTH_MEDIUMBAND".."1102",
        "BANDWIDTH_WIDEBAND".."1103",
        "BANDWIDTH_SUPERWIDEBAND".."1104",
        "BANDWIDTH_FULLBAND".."1105"
    )

    ints(
        "FRAMESIZE_ARG".."5000",
        "FRAMESIZE_2_5_MS".."5001",
        "FRAMESIZE_5_MS".."5002",
        "FRAMESIZE_10_MS".."5003",
        "FRAMESIZE_20_MS".."5004",
        "FRAMESIZE_40_MS".."5005",
        "FRAMESIZE_60_MS".."5006",
        "FRAMESIZE_80_MS".."5007",
        "FRAMESIZE_100_MS".."5008",
        "FRAMESIZE_120_MS".."5009"
    )

    int(
        "encoder_get_size",

        int("channels")
    )

    OpusEncoder.p(
        "encoder_create",

        opus_int32("Fs"),
        int("channels"),
        int("application"),
        Check(1)..nullable..int.p("error")
    )

    int(
        "encoder_init",

        OpusEncoder.p("st"),
        opus_int32("Fs"),
        int("channels"),
        int("application")
    )

    opus_int32(
        "encode",

        OpusEncoder.p("st"),
        Check(
            // Reading OpusEncoder internal state here
            "frame_size * memGetInt(st + 8)"
        )..opus_int16.const.p("pcm"),
        int("frame_size"),
        unsigned_char.p("data"),
        AutoSize("data")..opus_int32("max_data_bytes")
    )

    opus_int32(
        "encode24",

        OpusEncoder.p("st"),
        Check(
            // Reading OpusEncoder internal state here
            "frame_size * memGetInt(st + 8)"
        )..opus_int32.const.p("pcm"),
        int("frame_size") ,
        unsigned_char.p("data"),
        AutoSize("data")..opus_int32("max_data_bytes")
    )

    opus_int32(
        "encode_float",

        OpusEncoder.p("st"),
        Check(
            // Reading OpusEncoder internal state here
            "frame_size * memGetInt(st + 8)"
        )..float.const.p("pcm"),
        int("frame_size"),
        unsigned_char.p("data"),
        AutoSize("data")..opus_int32("max_data_bytes")
    )

    void(
        "encoder_destroy",

        OpusEncoder.p("st")
    )

    ctl(
        "encoder_ctl",

        OpusEncoder.p("st")
    )

    int(
        "decoder_get_size",

        int("channels")
    )

    OpusDecoder.p(
        "decoder_create",

        opus_int32("Fs"),
        int("channels"),
        Check(1)..nullable..int.p("error")
    )

    int(
        "decoder_init",

        OpusDecoder.p("st"),
        opus_int32("Fs"),
        int("channels")
    )

    int(
        "decode",

        OpusDecoder.p("st"),
        nullable..unsigned_char.const.p("data"),
        AutoSize("data")..opus_int32("len"),
        Check(
            // Reading OpusDecoder internal state here
            "frame_size * memGetInt(st + 8)"
        )..opus_int16.p("pcm"),
        int("frame_size"),
        int("decode_fec")
    )

    int(
        "decode24",

        OpusDecoder.p("st"),
        nullable..unsigned_char.const.p("data"),
        AutoSize("data")..opus_int32("len"),
        Check(
            // Reading OpusDecoder internal state here
            "frame_size * memGetInt(st + 8)"
        )..opus_int32.p("pcm"),
        int("frame_size"),
        int("decode_fec")
    )

    int(
        "decode_float",

        OpusDecoder.p("st"),
        nullable..unsigned_char.const.p("data"),
        AutoSize("data")..opus_int32("len"),
        Check(
            // Reading OpusDecoder internal state here
            "frame_size * memGetInt(st + 8)"
        )..float.p("pcm"),
        int("frame_size"),
        int("decode_fec")
    )

    ctl(
        "decoder_ctl",

        OpusDecoder.p("st")
    )

    void(
        "decoder_destroy",

        OpusDecoder.p("st")
    )

    int(
        "dred_decoder_get_size",

        void()
    )

    OpusDREDDecoder.p(
        "dred_decoder_create",

        Check(1)..nullable..int.p("error")
    )

    int(
        "dred_decoder_init",

        OpusDREDDecoder.p("dec"),
    )

    void(
        "dred_decoder_destroy",

        OpusDREDDecoder.p("dec")
    )

    ctl(
        "dred_decoder_ctl",

        OpusDREDDecoder.p("dred_dec")
    )

    int(
        "dred_get_size",

        void()
    )

    OpusDRED.p(
        "dred_alloc",

        Check(1)..nullable..int.p("error")
    )

    void(
        "dred_free",

        OpusDRED.p("dec")
    )

    int(
        "dred_parse",

        OpusDREDDecoder.p("dred_dec"),
        OpusDRED.p("dred"),
        unsigned_char.const.p("data"),
        AutoSize("data")..opus_int32("len"),
        opus_int32("max_dred_samples"),
        opus_int32("sampling_rate"),
        Check(1)..nullable..int.p("dred_end"),
        intb("defer_processing")
    )

    int(
        "dred_process",

        OpusDREDDecoder.p("dred_dec"),
        OpusDRED.const.p("src"),
        OpusDRED.p("dst"),
    )

    int(
        "decoder_dred_decode",

        OpusDecoder.p("st"),
        OpusDRED.const.p("dred"),
        opus_int32("dred_offset"),
        Check(
            // Reading OpusDecoder internal state here
            "frame_size * memGetInt(st + 8)"
        )..opus_int16.p("pcm"),
        int("frame_size")
    )

    int(
        "decoder_dred_decode24",

        OpusDecoder.p("st"),
        OpusDRED.const.p("dred"),
        opus_int32("dred_offset"),
        Check(
            // Reading OpusDecoder internal state here
            "frame_size * memGetInt(st + 8)"
        )..opus_int32.p("pcm"),
        int("frame_size")
    )

    int(
        "decoder_dred_decode_float",

        OpusDecoder.p("st"),
        OpusDRED.const.p("dred"),
        opus_int32("dred_offset"),
        Check(
            // Reading OpusDecoder internal state here
            "frame_size * memGetInt(st + 8)"
        )..float.p("pcm"),
        int("frame_size")
    )

    int(
        "packet_parse",

        unsigned_char.const.p("data"),
        AutoSize("data")..opus_int32("len"),
        Check(1)..nullable..unsigned_char.p("out_toc"),
        Check(48)..nullable..unsigned_char.const.p.p("frames"),
        Check(48)..opus_int16.p("size"),
        Check(1)..nullable..int.p("payload_offset")
    )

    int(
        "packet_get_bandwidth",

        Check(1)..unsigned_char.const.p("data")
    )

    int(
        "packet_get_samples_per_frame",

        Check(1)..unsigned_char.const.p("data"),
        opus_int32("Fs")
    )

    int(
        "packet_get_nb_channels",

        Unsafe..unsigned_char.const.p("data")
    )

    int(
        "packet_get_nb_frames",

        unsigned_char.const.p("packet"),
        AutoSize("packet")..opus_int32("len")
    )

    int(
        "packet_get_nb_samples",

        unsigned_char.const.p("packet"),
        AutoSize("packet")..opus_int32("len"),
        opus_int32("Fs")
    )

    int(
        "packet_has_lbrr",

        unsigned_char.const.p("packet"),
        AutoSize("packet")..opus_int32("len")
    )

    int(
        "decoder_get_nb_samples",

        OpusDecoder.const.p("dec"),
        unsigned_char.const.p("packet"),
        AutoSize("packet")..opus_int32("len")
    )

    void(
        "pcm_soft_clip",

        Check("frame_size * softclip_mem.remaining()")..float.p("pcm"),
        int("frame_size"),
        AutoSize("softclip_mem")..int("channels"),
        float.p("softclip_mem")
    )

    int(
        "repacketizer_get_size",
        void()
    )

    OpusRepacketizer.p(
        "repacketizer_init",

        OpusRepacketizer.p("rp")
    )

    OpusRepacketizer.p(
        "repacketizer_create",
        void()
    )

    void(
        "repacketizer_destroy",

        OpusRepacketizer.p("rp")
    )

    int(
        "repacketizer_cat",

        OpusRepacketizer.p("rp"),
        unsigned_char.const.p("data"),
        AutoSize("data")..opus_int32("len")
    )

    opus_int32(
        "repacketizer_out_range",

        OpusRepacketizer.p("rp"),
        int("begin"),
        int("end"),
        unsigned_char.const.p("data"),
        AutoSize("data")..opus_int32("maxlen")
    )

    int(
        "repacketizer_get_nb_frames",

        OpusRepacketizer.p("rp")
    )

    opus_int32(
        "repacketizer_out",

        OpusRepacketizer.p("rp"),
        unsigned_char.const.p("data"),
        AutoSize("data")..opus_int32("maxlen")
    )

    int(
        "packet_pad",

        Check("Math.max(len, new_len)")..unsigned_char.const.p("data"),
        opus_int32("len"),
        opus_int32("new_len")
    )

    opus_int32(
        "packet_unpad",

        Check("len")..unsigned_char.const.p("data"),
        opus_int32("len")
    )

    int(
        "multistream_packet_pad",

        Check("Math.max(len, new_len)")..unsigned_char.const.p("data"),
        opus_int32("len"),
        opus_int32("new_len"),
        int("nb_streams")
    )

    opus_int32(
        "multistream_packet_unpad",

        Check("len")..unsigned_char.const.p("data"),
        opus_int32("len"),
        int("nb_streams")
    )

    charASCII.p(
        "strerror",

        int("error")
    )

    charASCII.p(
        "get_version_string",
        void()
    )

    customMethod("""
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
    """)
}