/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package opus.templates

import opus.*
import org.lwjgl.generator.*

val OpusCustom = "OpusCustom".nativeClass(Module.OPUS, prefix = "OPUS", prefixMethod = "opus_custom_", binding = OPUS_BINDING_DELEGATE) {
    javaImport("static org.lwjgl.util.opus.Opus.*")
    OpusCustomMode.p(
        "mode_create",

        opus_int32("Fs"),
        int("frame_size"),
        Check(1)..nullable..int.p("error")
    )

    void(
        "mode_destroy",

        OpusCustomMode.p("mode")
    )

    int(
        "encoder_get_size",

        OpusCustomMode.const.p("mode"),
        int("channels")
    )

    int(
        "encoder_init",

        OpusCustomEncoder.p("st"),
        OpusCustomMode.const.p("mode"),
        int("channels")
    )

    OpusCustomEncoder.p(
        "encoder_create",

        OpusCustomMode.const.p("mode"),
        int("channels"),
        Check(1)..nullable..int.p("error")
    )

    void(
        "encoder_destroy",

        OpusCustomEncoder.p("st")
    )

    int(
        "encode_float",

        OpusCustomEncoder.p("st"),
        Check(
            // Reading OpusCustomEncoder internal state here
            "frame_size * memGetInt(st + Pointer.POINTER_SIZE)"
        )..float.const.p("pcm"),
        int("frame_size"),
        unsigned_char.p("compressed"),
        AutoSize("compressed")..int("maxCompressedBytes")
    )

    int(
        "encode",

        OpusCustomEncoder.p("st"),
        Check(
            // Reading OpusCustomEncoder internal state here
            "frame_size * memGetInt(st + Pointer.POINTER_SIZE)"
        )..opus_int16.const.p("pcm"),
        int("frame_size"),
        unsigned_char.p("compressed"),
        AutoSize("compressed")..int("maxCompressedBytes")
    )

    int(
        "encode24",

        OpusCustomEncoder.p("st"),
        Check(
            // Reading OpusCustomEncoder internal state here
            "frame_size * memGetInt(st + Pointer.POINTER_SIZE)"
        )..opus_int32.const.p("pcm"),
        int("frame_size"),
        unsigned_char.p("compressed"),
        AutoSize("compressed")..int("maxCompressedBytes")
    )

    ctl(
        "encoder_ctl",

        OpusCustomEncoder.p("st")
    )

    int(
        "decoder_get_size",

        OpusCustomMode.const.p("mode"),
        int("channels")
    )

    int(
        "decoder_init",

        OpusCustomDecoder.p("st"),
        OpusCustomMode.const.p("mode"),
        int("channels")
    )

    OpusCustomDecoder.p(
        "decoder_create",

        OpusCustomMode.const.p("mode"),
        int("channels"),
        Check(1)..nullable..int.p("error")
    )

    void(
        "decoder_destroy",

        OpusCustomDecoder.p("st")
    )

    int(
        "decode_float",

        OpusCustomDecoder.p("st"),
        nullable..unsigned_char.const.p("data"),
        AutoSize("data")..int("len"),
        Check(
            // Reading OpusCustomDecoder internal state here
            "frame_size * memGetInt(st + (Pointer.POINTER_SIZE + 4))"
        )..float.p("pcm"),
        int("frame_size")
    )

    int(
        "decode",

        OpusCustomDecoder.p("st"),
        nullable..unsigned_char.const.p("data"),
        AutoSize("data")..int("len"),
        Check(
            // Reading OpusCustomDecoder internal state here
            "frame_size * memGetInt(st + (Pointer.POINTER_SIZE + 4))"
        )..opus_int16.p("pcm"),
        int("frame_size")
    )

    int(
        "decode24",

        OpusCustomDecoder.p("st"),
        nullable..unsigned_char.const.p("data"),
        AutoSize("data")..int("len"),
        Check(
            // Reading OpusCustomDecoder internal state here
            "frame_size * memGetInt(st + (Pointer.POINTER_SIZE + 4))"
        )..opus_int32.p("pcm"),
        int("frame_size")
    )

    ctl(
        "decoder_ctl",

        OpusCustomDecoder.p("st")
    )
}