/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package spng.templates;

import org.lwjgl.generator.*
import spng.*

val spng = "SPNG".nativeClass(Module.SPNG, prefix = "SPNG", prefixMethod = "spng_") {
    // This is pretty ugly, not sure if there is a better way to handle this.
    nativeDirective("""
#define SPNG_STATIC
#define SPNG_USE_MINIZ
#define SPNG_SSE 4

#include "spng.c"""")

    ints(
        "VERSION_MAJOR".."0",
        "VERSION_MINOR".."7",
        "VERSION_PATCH".."4"
    )

    "enum spng_errno".enum(
        "IO_ERROR".."-2",
        "IO_EOF".."-1",
        "OK".."0",
        "EINVAL",
        "EMEM",
        "EOVERFLOW",
        "ESIGNATURE",
        "EWIDTH",
        "EHEIGHT",
        "EUSER_WIDTH",
        "EUSER_HEIGHT",
        "EBIT_DEPTH",
        "ECOLOR_TYPE",
        "ECOMPRESSION_METHOD",
        "EFILTER_METHOD",
        "EINTERLACE_METHOD",
        "EIHDR_SIZE",
        "ENOIHDR",
        "ECHUNK_POS",
        "ECHUNK_SIZE",
        "ECHUNK_CRC",
        "ECHUNK_TYPE",
        "ECHUNK_UNKNOWN_CRITICAL",
        "EDUP_PLTE",
        "EDUP_CHRM",
        "EDUP_GAMA",
        "EDUP_ICCP",
        "EDUP_SBIT",
        "EDUP_SRGB",
        "EDUP_BKGD",
        "EDUP_HIST",
        "EDUP_TRNS",
        "EDUP_PHYS",
        "EDUP_TIME",
        "EDUP_OFFS",
        "EDUP_EXIF",
        "ECHRM",
        "EPLTE_IDX",
        "ETRNS_COLOR_TYPE",
        "ETRNS_NO_PLTE",
        "EGAMA",
        "EICCP_NAME",
        "EICCP_COMPRESSION_METHOD",
        "ESBIT",
        "ESRGB",
        "ETEXT",
        "ETEXT_KEYWORD",
        "EZTXT",
        "EZTXT_COMPRESSION_METHOD",
        "EITXT",
        "EITXT_COMPRESSION_FLAG",
        "EITXT_COMPRESSION_METHOD",
        "EITXT_LANG_TAG",
        "EITXT_TRANSLATED_KEY",
        "EBKGD_NO_PLTE",
        "EBKGD_PLTE_IDX",
        "EHIST_NO_PLTE",
        "EPHYS",
        "ESPLT_NAME",
        "ESPLT_DUP_NAME",
        "ESPLT_DEPTH",
        "ETIME",
        "EOFFS",
        "EEXIF",
        "EIDAT_TOO_SHORT",
        "EIDAT_STREAM",
        "EZLIB",
        "EFILTER",
        "EBUFSIZ",
        "EIO",
        "EOF",
        "EBUF_SET",
        "EBADSTATE",
        "EFMT",
        "EFLAGS",
        "ECHUNKAVAIL",
        "ENCODE_ONLY",
        "EOI",
        "ENOPLTE",
        "ECHUNK_LIMITS",
        "EZLIB_INIT",
        "ECHUNK_STDLEN",
        "EINTERNAL",
        "ECTXTYPE",
        "ENOSRC",
        "ENODST",
        "EOPSTATE",
        "ENOTFINAL"
    )

    "enum spng_text_type".enum(
        "TEXT".."1",
        "ZTXT".."2",
        "ITXT".."3"
    )

    "enum spng_color_type".enum(
        "COLOR_TYPE_GRAYSCALE".."0",
        "COLOR_TYPE_TRUECOLOR".."2",
        "COLOR_TYPE_INDEXED".."3",
        "COLOR_TYPE_GRAYSCALE_ALPHA".."4",
        "COLOR_TYPE_TRUECOLOR_ALPHA".."6"
    )

    "enum spng_filter".enum(
        "FILTER_NONE".."0",
        "FILTER_SUB".."1",
        "FILTER_UP".."2",
        "FILTER_AVERAGE".."3",
        "FILTER_PAETH".."4"
    )

    "enum spng_filter_choice".enum(
        "DISABLE_FILTERING".."0",
        "FILTER_CHOICE_NONE".."8",
        "FILTER_CHOICE_SUB".."16",
        "FILTER_CHOICE_UP".."32",
        "FILTER_CHOICE_AVG".."64",
        "FILTER_CHOICE_PAETH".."128",
        "FILTER_CHOICE_ALL".."(8|16|32|64|128)"
    )

    "enum spng_interlace_method".enum(
        "INTERLACE_NONE".."0",
        "INTERLACE_ADAM7".."1"
    )

    /* Channels are always in byte-order */
    "enum spng_format".enum(
        "FMT_RGBA8".."1",
        "FMT_RGBA16".."2",
        "FMT_RGB8".."4",

        /* Partially implemented, see documentation */
        "FMT_GA8".."16",
        "FMT_GA16".."32",
        "FMT_G8".."64",

        /* No conversion or scaling */
        "FMT_PNG".."256",
        "FMT_RAW".."512"  /* big-endian (everything else is host-endian) */
    )

    "enum spng_ctx_flags".enum(
        "CTX_IGNORE_ADLER32".."1", /* Ignore checksum in DEFLATE streams */
        "CTX_ENCODER".."2" /* Create an encoder context */
    )

    "enum spng_decode_flags".enum(
        "DECODE_USE_TRNS".."1", /* Deprecated */
        "DECODE_USE_GAMA".."2", /* Deprecated */
        "DECODE_USE_SBIT".."8", /* Undocumented */

        "DECODE_TRNS".."1", /* Apply transparency */
        "DECODE_GAMMA".."2", /* Apply gamma correction */
        "DECODE_PROGRESSIVE".."256" /* Initialize for progressive reads */
    )

    "enum spng_crc_action".enum(
        /* Default for critical chunks */
        "CRC_ERROR".."0",

        /* Discard chunk, invalid for critical chunks.
           Since v0.6.2: default for ancillary chunks */
        "CRC_DISCARD".."1",

        /* Ignore and don't calculate checksum.
           Since v0.6.2: also ignores checksums in DEFLATE streams */
        "CRC_USE".."2"
    )

    "enum spng_encode_flags".enum(
        "ENCODE_PROGRESSIVE".."1", /* Initialize for progressive writes */
        "ENCODE_FINALIZE".."2" /* Finalize PNG after encoding image */
    )

    spng_location.values(
        "AFTER_IHDR".."1",
        "AFTER_PLTE".."2",
        "AFTER_IDAT".."8"
    )

    spng_option.values(
        "KEEP_UNKNOWN_CHUNKS".."1",

        "IMG_COMPRESSION_LEVEL",
        "IMG_WINDOW_BITS",
        "IMG_MEM_LEVEL",
        "IMG_COMPRESSION_STRATEGY",

        "TEXT_COMPRESSION_LEVEL",
        "TEXT_WINDOW_BITS",
        "TEXT_MEM_LEVEL",
        "TEXT_COMPRESSION_STRATEGY",

        "FILTER_CHOICE",
        "CHUNK_COUNT_LIMIT",
        "ENCODE_TO_BUFFER",
    )

    spng_ctx.p(
        "ctx_new",

        int("flags")
    )
    spng_ctx.p(
        "ctx_new2",

        spng_alloc.p("alloc"),
        int("flags")
    )
    void(
        "ctx_free",

        spng_ctx.p("ctx")
    )

    int(
        "set_png_buffer",

        spng_ctx.p("ctx"),
        void.const.p("buf"),
        AutoSize("buf")..size_t("size")
    )
    int(
        "set_png_stream",

        spng_ctx.p("ctx"),
        spng_rw_fn("rw_func"),
        nullable..opaque_p("user")
    )

    /*
    int(
        "set_png_file",

        spng_ctx.p("ctx"),
        FILE.p("file")
    )
    */

    void.p(
        "get_png_buffer",

        spng_ctx.p("ctx"),
        AutoSizeResult..Check(1)..size_t.p("len"),
        Check(1)..int.p("error")
    )

    int(
        "set_image_limits",

        spng_ctx.p("ctx"),
        uint32_t("width"),
        uint32_t("height")
    )
    int(
        "get_image_limits",

        spng_ctx.p("ctx"),
        Check(1)..uint32_t.p("width"),
        Check(1)..uint32_t.p("height")
    )

    int(
        "set_chunk_limits",

        spng_ctx.p("ctx"),
        size_t("chunk_size"),
        size_t("cache_size")
    )
    int(
        "get_chunk_limits",

        spng_ctx.p("ctx"),
        Check(1)..size_t.p("chunk_size"),
        Check(1)..size_t.p("cache_size")
    )

    int(
        "set_crc_action",

        spng_ctx.p("ctx"),
        int("critical"),
        int("ancillary")
    )

    int(
        "set_option",

        spng_ctx.p("ctx"),
        spng_option("option"),
        int("value")
    )
    int(
        "get_option",

        spng_ctx.p("ctx"),
        spng_option("option"),
        Check(1)..int.p("value")
    )

    int(
        "decoded_image_size",

        spng_ctx.p("ctx"),
        int("fmt"),
        Check(1)..size_t.p("len")
    )

    /* Decode */
    int(
        "decode_image",

        spng_ctx.p("ctx"),
        void.p("out"),
        AutoSize("out")..size_t("len"),
        int("fmt"),
        int("flags")
    )

    /* Progressive decode */
    int(
        "decode_scanline",

        spng_ctx.p("ctx"),
        void.p("out"),
        AutoSize("out")..size_t("len")
    )
    int(
        "decode_row",

        spng_ctx.p("ctx"),
        void.p("out"),
        AutoSize("out")..size_t("len")
    )
    int(
        "decode_chunks",

        spng_ctx.p("ctx")
    )

    /* Encode/decode */
    int(
        "get_row_info",

        spng_ctx.p("ctx"),
        spng_row_info.p("row_info")
    )

    /* Encode */
    int(
        "encode_image",

        spng_ctx.p("ctx"),
        void.const.p("img"),
        AutoSize("img")..size_t("len"),
        int("fmt"),
        int("flags")
    )

    /* Progressive encode */
    int(
        "encode_scanline",

        spng_ctx.p("ctx"),
        void.const.p("scanline"),
        AutoSize("scanline")..size_t("len")
    )
    int(
        "encode_row",

        spng_ctx.p("ctx"),
        void.const.p("row"),
        AutoSize("row")..size_t("len")
    )
    int(
        "encode_chunks",

        spng_ctx.p("ctx")
    )

    int(
        "get_ihdr",

        spng_ctx.p("ctx"),
        spng_ihdr.p("ihdr")
    )
    int(
        "get_plte",

        spng_ctx.p("ctx"),
        spng_plte.p("plte")
    )
    int(
        "get_trns",

        spng_ctx.p("ctx"),
        spng_trns.p("trns")
    )
    int(
        "get_chrm",

        spng_ctx.p("ctx"),
        spng_chrm.p("chrm")
    )
    int(
        "get_chrm_int",

        spng_ctx.p("ctx"),
        spng_chrm_int.p("chrm_int")
    )
    int(
        "get_gama",

        spng_ctx.p("ctx"),
        Check(1)..double.p("gamma")
    )
    int(
        "get_gama_int",

        spng_ctx.p("ctx"),
        Check(1)..uint32_t.p("gama_int")
    )
    int(
        "get_iccp",

        spng_ctx.p("ctx"),
        spng_iccp.p("iccp")
    )
    int(
        "get_sbit",

        spng_ctx.p("ctx"),
        spng_sbit.p("sbit")
    )
    int(
        "get_srgb",

        spng_ctx.p("ctx"),
        Check(1)..uint8_t.p("rendering_intent")
    )
    int(
        "get_text",

        spng_ctx.p("ctx"),
        spng_text.p("text"),
        Check(1)..uint32_t.p("n_text")
    )
    int(
        "get_bkgd",

        spng_ctx.p("ctx"),
        spng_bkgd.p("bkgd")
    )
    int(
        "get_hist",

        spng_ctx.p("ctx"),
        spng_hist.p("hist")
    )
    int(
        "get_phys",

        spng_ctx.p("ctx"),
        spng_phys.p("phys")
    )
    int(
        "get_splt",

        spng_ctx.p("ctx"),
        spng_splt.p("splt"),
        Check(1)..uint32_t.p("n_splt")
    )
    int(
        "get_time",

        spng_ctx.p("ctx"),
        spng_time.p("time")
    )
    int(
        "get_unknown_chunks",

        spng_ctx.p("ctx"),
        spng_unknown_chunk.p("chunks"),
        Check(1)..uint32_t.p("n_chunks")
    )

    /* Official extensions */
    int(
        "get_offs",

        spng_ctx.p("ctx"),
        spng_offs.p("offs")
    )
    int(
        "get_exif",

        spng_ctx.p("ctx"),
        spng_exif.p("exif")
    )

    int(
        "set_ihdr",

        spng_ctx.p("ctx"),
        spng_ihdr.p("ihdr")
    )
    int(
        "set_plte",

        spng_ctx.p("ctx"),
        spng_plte.p("plte")
    )
    int(
        "set_trns",

        spng_ctx.p("ctx"),
        spng_trns.p("trns")
    )
    int(
        "set_chrm",

        spng_ctx.p("ctx"),
        spng_chrm.p("chrm")
    )
    int(
        "set_chrm_int",

        spng_ctx.p("ctx"),
        spng_chrm_int.p("chrm_int")
    )
    int(
        "set_gama",

        spng_ctx.p("ctx"),
        double("gamma")
    )
    int(
        "set_gama_int",

        spng_ctx.p("ctx"),
        uint32_t("gamma")
    )
    int(
        "set_iccp",

        spng_ctx.p("ctx"),
        spng_iccp.p("iccp")
    )
    int(
        "set_sbit",

        spng_ctx.p("ctx"),
        spng_sbit.p("sbit")
    )
    int(
        "set_srgb",

        spng_ctx.p("ctx"),
        uint8_t("rendering_intent")
    )
    int(
        "set_text",

        spng_ctx.p("ctx"),
        spng_text.p("text"),
        uint32_t("n_text")
    )
    int(
        "set_bkgd",

        spng_ctx.p("ctx"),
        spng_bkgd.p("bkgd")
    )
    int(
        "set_hist",

        spng_ctx.p("ctx"),
        spng_hist.p("hist")
    )
    int(
        "set_phys",

        spng_ctx.p("ctx"),
        spng_phys.p("phys")
    )
    int(
        "set_splt",

        spng_ctx.p("ctx"),
        spng_splt.p("splt"),
        uint32_t("n_splt")
    )
    int(
        "set_time",

        spng_ctx.p("ctx"),
        spng_time.p("time")
    )
    int(
        "set_unknown_chunks",

        spng_ctx.p("ctx"),
        spng_unknown_chunk.p("chunks"),
        AutoSize("chunks")..uint32_t("n_chunks")
    )

    /* Official extensions */
    int(
        "set_offs",

        spng_ctx.p("ctx"),
        spng_offs.p("offs")
    )
    int(
        "set_exif",

        spng_ctx.p("ctx"),
        spng_exif.p("exif")
    )

    charASCII.const.p("strerror", int("err"))
    charASCII.const.p("version_string", void())
}
