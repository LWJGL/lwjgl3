/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package opus.templates

import opus.*
import org.lwjgl.generator.*

val OpusProjection = "OpusProjection".nativeClass(Module.OPUS, prefix = "OPUS", prefixMethod = "opus_projection_", binding = OPUS_BINDING_DELEGATE) {
    javaImport("static org.lwjgl.util.opus.Opus.*")

    EnumConstant(
        "PROJECTION_GET_DEMIXING_MATRIX_GAIN_REQUEST".enum("6001"),
        "PROJECTION_GET_DEMIXING_MATRIX_SIZE_REQUEST".enum("6003"),
        "PROJECTION_GET_DEMIXING_MATRIX_REQUEST".enum("6005")
    )

    opus_int32(
        "ambisonics_encoder_get_size",

        int("channels"),
        int("mapping_family")
    )

    OpusProjectionEncoder.p(
        "ambisonics_encoder_create",

        opus_int32("Fs"),
        int("channels"),
        int("mapping_family"),
        Check(1)..int.p("streams"),
        Check(1)..int.p("coupled_streams"),
        int("application"),
        Check(1)..nullable..int.p("error")
    )

    int(
        "ambisonics_encoder_init",
        OpusProjectionEncoder.p("st"),
        opus_int32("Fs"),
        int("channels"),
        int("mapping_family"),
        Check(1)..int.p("streams"),
        Check(1)..int.p("coupled_streams"),
        int("application")
    )

    int(
        "encode",

        OpusProjectionEncoder.p("st"),
        Check(
            // Reading OpusProjectionEncoder internal state here
            "frame_size * memGetInt(st + 8 + memGetInt(st) + memGetInt(st + 4))"
        )..opus_int16.const.p("pcm"),
        int("frame_size"),
        unsigned_char.p("data"),
        AutoSize("data")..opus_int32("max_data_bytes")
    )

    int(
        "encode24",

        OpusProjectionEncoder.p("st"),
        Check(
            // Reading OpusProjectionEncoder internal state here
            "frame_size * memGetInt(st + 8 + memGetInt(st) + memGetInt(st + 4))"
        )..opus_int32.const.p("pcm"),
        int("frame_size"),
        unsigned_char.p("data"),
        AutoSize("data")..opus_int32("max_data_bytes")
    )

    int(
        "encode_float",

        OpusProjectionEncoder.p("st"),
        Check(
            // Reading OpusProjectionEncoder internal state here
            "frame_size * memGetInt(st + 8 + memGetInt(st) + memGetInt(st + 4))"
        )..float.const.p("pcm"),
        int("frame_size"),
        unsigned_char.p("data"),
        AutoSize("data")..opus_int32("max_data_bytes")
    )

    ctl(
        "encoder_ctl",

        OpusProjectionEncoder.p("st")
    )

    int(
        "encoder_destroy",

        OpusProjectionEncoder.p("st")
    )

    opus_int32(
        "decoder_get_size",

        int("channels"),
        int("streams"),
        int("coupled_streams")
    )

    OpusProjectionDecoder.p(
        "decoder_create",

        opus_int32("Fs"),
        int("channels"),
        int("streams"),
        int("coupled_streams"),
        unsigned_char.p("demixing_matrix"),
        AutoSize("demixing_matrix")..opus_int32("demixing_matrix_size"),
        Check(1)..nullable..int.p("error")
    )

    int(
        "decoder_init",

        OpusProjectionDecoder.p("st"),
        opus_int32("Fs"),
        int("channels"),
        int("streams"),
        int("coupled_streams"),
        unsigned_char.p("demixing_matrix"),
        AutoSize("demixing_matrix")..opus_int32("demixing_matrix_size")
    )

    int(
        "decode",

        OpusProjectionDecoder.p("st"),
        nullable..unsigned_char.const.p("data"),
        AutoSize("data")..opus_int32("len"),
        Check(
            // Reading OpusProjectionDecoder internal state here
            "frame_size * memGetInt(st + 4 + memGetInt(st))"
        )..opus_int16.p("pcm"),
        int("frame_size"),
        int("decode_fec")
    )

    int(
        "decode24",

        OpusProjectionDecoder.p("st"),
        nullable..unsigned_char.const.p("data"),
        AutoSize("data")..opus_int32("len"),
        Check(
            // Reading OpusProjectionDecoder internal state here
            "frame_size * memGetInt(st + 4 + memGetInt(st))"
        )..opus_int32.p("pcm"),
        int("frame_size"),
        int("decode_fec")
    )

    int(
        "decode_float",

        OpusMSDecoder.p("st"),
        nullable..unsigned_char.const.p("data"),
        AutoSize("data")..opus_int32("len"),
        Check(
            // Reading OpusProjectionDecoder internal state here
            "frame_size * memGetInt(st + 4 + memGetInt(st))"
        )..float.p("pcm"),
        int("frame_size"),
        int("decode_fec")
    )

    ctl(
        "decoder_ctl",

        OpusProjectionDecoder.p("st")
    )

    int(
        "decoder_destroy",

        OpusProjectionDecoder.p("st")
    )

    customMethod("""
    public static CTLRequest OPUS_PROJECTION_GET_DEMIXING_MATRIX_GAIN(IntBuffer value) { return new CTLRequestP(OPUS_PROJECTION_GET_DEMIXING_MATRIX_GAIN_REQUEST, memAddress(value)); }

    public static CTLRequest OPUS_PROJECTION_GET_DEMIXING_MATRIX_SIZE(IntBuffer value) { return new CTLRequestP(OPUS_PROJECTION_GET_DEMIXING_MATRIX_SIZE_REQUEST, memAddress(value)); }

    public static CTLRequest OPUS_PROJECTION_GET_DEMIXING_MATRIX(ByteBuffer matrix) {  return new CTLRequestPI(OPUS_PROJECTION_GET_DEMIXING_MATRIX_REQUEST, memAddress(matrix), matrix.remaining()); }
    """)
}