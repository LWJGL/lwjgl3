/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package stb.templates

import org.lwjgl.generator.*
import stb.*

// Prefixed with an underscore to avoid a nameclash with the stb_vorbis type
val _stb_vorbis = "STBVorbis".nativeClass(Module.STB, prefixMethod = "stb_vorbis_", prefixConstant = "VORBIS_", binding = STB_BINDING_DELEGATE) {
    "enum STBVorbisError".enum(
        "_no_error",

        "need_more_data", // not a real error

        "invalid_api_mixing", // can't mix API modes
        "outofmem", // not enough memory
        "feature_not_supported", // uses floor 0
        "too_many_channels", // STB_"MAX_CHANNELS".. is too small
        "file_open_failure", // fopen() failed
        "seek_without_length", // can't seek in unknown-length file

        "unexpected_eof".."10", // file is truncated?
        "seek_invalid", // seek past EOF

        // decoding errors (corrupt/invalid stream) -- you probably
        // don't care about the exact details of these

        // vorbis errors:
        "invalid_setup".."20",
        "invalid_stream",

        // ogg errors:
        "missing_capture_pattern".."30",
        "invalid_stream_structure_version",
        "continued_packet_flag_invalid",
        "incorrect_stream_serial_number",
        "invalid_first_page",
        "bad_packet_type",
        "cant_find_last_page",
        "seek_failed",
        "ogg_skeleton_not_supported",
        "invalid_granule_pos"
    )

    // FUNCTIONS USEABLE WITH ALL INPUT MODES

    val DECODER = stb_vorbis.p("f")

    stb_vorbis_info(
        "get_info",

        DECODER
    )

    stb_vorbis_comment(
        "get_comment",

        DECODER
    )

    int(
        "get_error",

        DECODER
    )

    void(
        "close",

        DECODER
    )

    int(
        "get_sample_offset",

        DECODER
    )

    stb_vorbis_int64(
        "get_sample_offset64",

        DECODER
    )

    int(
        "get_playback_sample_offset",

        DECODER
    )

    stb_vorbis_int64(
        "get_playback_sample_offset64",

        DECODER
    )

    unsigned_int(
        "get_file_offset",

        DECODER
    )

    // PUSHDATA API

    val open_pushdata = stb_vorbis.p(
        "open_pushdata",

        unsigned_char.const.p("datablock"),
        AutoSize("datablock")..int("datablock_length_in_bytes"),
        Check(1)..int.p("datablock_memory_consumed_in_bytes"),
        Check(1)..int.p("error"),
        nullable..stb_vorbis_alloc.const.p("alloc_buffer")
    )

    int(
        "decode_frame_pushdata",

        DECODER,
        unsigned_char.const.p("datablock"),
        AutoSize("datablock")..int("datablock_length_in_bytes"),
        nullable..Check(1)..int.p("channels"),
        Check(1)..float.p.p.p("output"),
        Check(1)..int.p("samples")
    )

    void(
        "flush_pushdata",

        DECODER
    )

    // PULLING INPUT API

    int(
        "decode_filename",

        charASCII.const.p("filename"),
        Check(1)..int.p("channels"),
        Check(1)..int.p("sample_rate"),
        Return("$RESULT * channels.get(0)")..Check(1)..short.p.p("output")
    )

    int(
        "decode_memory",

        unsigned_char.const.p("mem"),
        AutoSize("mem")..int("len"),
        Check(1)..int.p("channels"),
        Check(1)..int.p("sample_rate"),
        Return("$RESULT * channels.get(0)")..Check(1)..short.p.p("output")
    )

    stb_vorbis.p(
        "open_memory",

        unsigned_char.const.p("mem"),
        AutoSize("mem")..int("len"),
        Check(1)..int.p("error"),
        open_pushdata["alloc_buffer"]
    )

    stb_vorbis.p(
        "open_filename",

        charASCII.const.p("filename"),
        Check(1)..int.p("error"),
        open_pushdata["alloc_buffer"]
    )

    intb(
        "seek_frame",

        DECODER,
        unsigned_int("sample_number")
    )

    intb(
        "seek_frame64",

        DECODER,
        stb_vorbis_int64("sample_number")
    )

    intb(
        "seek",

        DECODER,
        unsigned_int("sample_number")
    )

    intb(
        "seek64",

        DECODER,
        stb_vorbis_int64("sample_number")
    )

    intb(
        "seek_start",

        DECODER
    )

    unsigned_int(
        "stream_length_in_samples",

        DECODER
    )

    stb_vorbis_int64(
        "stream_length_in_samples64",

        DECODER
    )

    float(
        "stream_length_in_seconds",

        DECODER
    )

    int(
        "get_frame_float",

        DECODER,
        Check(1)..nullable..int.p("channels"),
        Check(1)..float.p.p.p("output")
    )

    int(
        "get_frame_short",

        DECODER,
        AutoSize("buffer")..int("num_c"),
        short.p.p("buffer"),
        int("num_samples")
    )

    int(
        "get_frame_short_interleaved",

        DECODER,
        int("num_c"),
        short.p("buffer"),
        AutoSize("buffer")..int("num_shorts")
    )

    int(
        "get_samples_float",

        DECODER,
        AutoSize("buffer")..int("channels"),
        float.p.p("buffer"),
        int("num_samples")
    )

    int(
        "get_samples_float_interleaved",

        DECODER,
        int("channels"),
        float.p("buffer"),
        AutoSize("buffer")..int("num_floats")
    )

    int(
        "get_samples_short",

        DECODER,
        AutoSize("buffer")..int("channels"),
        short.p.p("buffer"),
        int("num_samples")
    )

    int(
        "get_samples_short_interleaved",

        DECODER,
        int("channels"),
        short.p("buffer"),
        AutoSize("buffer")..int("num_shorts")
    )
}