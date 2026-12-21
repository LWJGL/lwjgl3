/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package zstd.templates

import org.lwjgl.generator.*
import zstd.*

val Zstd = "Zstd".nativeClass(Module.ZSTD, prefix = "ZSTD", prefixMethod = "ZSTD_", binding = ZSTD_BINDING) {
    ints(
        "VERSION_MAJOR".."1",
        "VERSION_MINOR".."6",
        "VERSION_RELEASE".."0"
    )

    ints("VERSION_NUMBER".."(ZSTD_VERSION_MAJOR *100*100 + ZSTD_VERSION_MINOR *100 + ZSTD_VERSION_RELEASE)")
    strings("VERSION_STRING".."""ZSTD_VERSION_MAJOR + "." + ZSTD_VERSION_MINOR + "." + ZSTD_VERSION_RELEASE""")

    unsigned("versionNumber", void())
    Nonnull..charASCII.const.p("versionString", void())

    ints(
        "CLEVEL_DEFAULT".."3"
    )

    ints("MAGICNUMBER".."0xFD2FB528")
    ints("MAGIC_DICTIONARY".."0xEC30A437")
    ints("MAGIC_SKIPPABLE_START".."0x184D2A50")
    ints("MAGIC_SKIPPABLE_MASK".."0xFFFFFFF0")
    ints("BLOCKSIZELOG_MAX".."17")
    ints("BLOCKSIZE_MAX".."(1<<ZSTD_BLOCKSIZELOG_MAX)")

    longs(
        "CONTENTSIZE_UNKNOWN"..("-1L"),
        "CONTENTSIZE_ERROR"..("-2L")
    )

    ZSTD_FrameType_e.values(
        "frame".."0",
        "skippableFrame"
    )

    ZSTD_strategy.values(
        "fast".."1",
        "dfast",
        "greedy",
        "lazy",
        "lazy2",
        "btlazy2",
        "btopt",
        "btultra",
        "btultra2"
    )

    ZSTD_cParameter.values(
        "c_compressionLevel".."100",
        "c_windowLog",
        "c_hashLog",
        "c_chainLog",
        "c_searchLog",
        "c_minMatch",
        "c_targetLength",
        "c_strategy",
        "c_targetCBlockSize".."130",
        "c_enableLongDistanceMatching".."160",
        "c_ldmHashLog",
        "c_ldmMinMatch",
        "c_ldmBucketSizeLog",
        "c_ldmHashRateLog",
        "c_contentSizeFlag".."200",
        "c_checksumFlag",
        "c_dictIDFlag",
        "c_nbWorkers".."400",
        "c_jobSize",
        "c_overlapLog",
        "c_experimentalParam1".."500",
        "c_experimentalParam2".."10",
        "c_experimentalParam3".."1000",
        "c_experimentalParam4",
        "c_experimentalParam5",
        //"c_experimentalParam6".enum,
        "c_experimentalParam7".."1004",
        "c_experimentalParam8",
        "c_experimentalParam9",
        "c_experimentalParam10",
        "c_experimentalParam11",
        "c_experimentalParam12",
        "c_experimentalParam13",
        "c_experimentalParam14",
        "c_experimentalParam15",
        "c_experimentalParam16",
        "c_experimentalParam17",
        "c_experimentalParam18",
        "c_experimentalParam19",
        "c_experimentalParam20"
    )

    ZSTD_ResetDirective.values(
        "reset_session_only".."1",
        "reset_parameters",
        "reset_session_and_parameters"
    )

    ZSTD_dParameter.values(
        "d_windowLogMax".."100",
        "d_experimentalParam1".."1000",
        "d_experimentalParam2",
        "d_experimentalParam3",
        "d_experimentalParam4",
        "d_experimentalParam5",
        "d_experimentalParam6"
    )

    ZSTD_EndDirective.values(
        "e_continue".."0",
        "e_flush",
        "e_end"
    )

    ZSTD_dictContentType_e.values(
        "dct_auto".."0",
        "dct_rawContent",
        "dct_fullDict"
    )

    ZSTD_dictLoadMethod_e.values(
        "dlm_byCopy".."0",
        "dlm_byRef"
    )

    /***************************************
    *  Simple API
    ***************************************/

    val compress = size_t(
        "compress",

        void.p("dst"),
        AutoSize("dst")..size_t("dstCapacity"),
        void.const.p("src"),
        AutoSize("src")..size_t("srcSize"),
        int("compressionLevel")
    )

    size_t(
        "decompress",

        void.p("dst"),
        AutoSize("dst")..size_t("dstCapacity"),
        void.const.p("src"),
        AutoSize("src")..size_t("compressedSize")
    )

    unsigned_long_long(
        "getFrameContentSize",

        void.const.p("src"),
        AutoSize("src")..size_t("srcSize")
    )

    size_t(
        "findFrameCompressedSize",

        void.const.p("src"),
        AutoSize("src")..size_t("srcSize")
    )

    size_t(
        "getFrameHeader",

        ZSTD_FrameHeader.p("zfhPtr"),
        void.const.p("src"),
        AutoSize("src")..size_t("srcSize")
    )

    customMethod("""
    /** Pure Java version of {@link #ZSTD_compressBound}. */
    public static long ZSTD_COMPRESSBOUND(long srcSize) {
        /* this formula ensures that bound(A) + bound(B) <= bound(A+B) as long as A and B >= 128 KB */
        return srcSize
            + (srcSize >> 8)
            + (srcSize < (128 << 10)
                ? (128 << 10) - srcSize >> 11 /* margin, from 64 to 0 */
                : 0
            );
    }""")

    size_t(
        "compressBound",

        size_t("srcSize")
    )

    unsigned_intb(
        "isError",

        size_t("result")
    )

    ZSTD_ErrorCode(
        "getErrorCode",

        size_t("functionResult")
    )

    Nonnull..charASCII.const.p(
        "getErrorName",

        size_t("result")
    )

    int("minCLevel", void())
    int("maxCLevel", void())
    int("defaultCLevel", void())

    /***************************************
    *  Explicit context
    ***************************************/

    ZSTD_CCtx.p(
        "createCCtx",
        void()
    )

    size_t(
        "freeCCtx",

        nullable..ZSTD_CCtx.p("cctx")
    )

    size_t(
        "compressCCtx",

        ZSTD_CCtx.p("ctx"),
        compress["dst"],
        compress["dstCapacity"],
        compress["src"],
        compress["srcSize"],
        int("compressionLevel")
    )

    ZSTD_DCtx.p(
        "createDCtx",
        void()
    )

    size_t(
        "freeDCtx",

        nullable..ZSTD_DCtx.p("dctx")
    )

    size_t(
        "decompressDCtx",

        ZSTD_DCtx.p("ctx"),
        compress["dst"],
        compress["dstCapacity"],
        compress["src"],
        compress["srcSize"]
    )

    /****************************
    *  Advanced compression API
    *****************************/

    ZSTD_bounds(
        "cParam_getBounds",

        ZSTD_cParameter("cParam")
    )

    size_t(
        "CCtx_setParameter",

        ZSTD_CCtx.p("cctx"),
        ZSTD_cParameter("param"),
        int("value")
    )

    size_t(
        "CCtx_setPledgedSrcSize",

        ZSTD_CCtx.p("cctx"),
        unsigned_long_long("pledgedSrcSize")
    )

    size_t(
        "CCtx_reset",

        ZSTD_CCtx.p("cctx"),
        ZSTD_ResetDirective("reset")
    )

    size_t(
        "compress2",

        ZSTD_CCtx.p("cctx"),
        void.p("dst"),
        AutoSize("dst")..size_t("dstCapacity"),
        void.const.p("src"),
        AutoSize("src")..size_t("srcSize")
    )

    /***************************************
    *  Advanced decompression API
    ***************************************/

    ZSTD_bounds(
        "dParam_getBounds",

        ZSTD_dParameter("dParam")
    )

    size_t(
        "DCtx_setParameter",

        ZSTD_DCtx.p("dctx"),
        ZSTD_dParameter("param"),
        int("value")
    )

    size_t(
        "DCtx_reset",

        ZSTD_DCtx.p("dctx"),
        ZSTD_ResetDirective("reset")
    )

    /****************************
    *  Streaming
    ****************************/

    ZSTD_CStream.p(
        "createCStream",
        void()
    )

    size_t(
        "freeCStream",

        nullable..ZSTD_CStream.p("zcs")
    )

    size_t(
        "compressStream2",

        ZSTD_CCtx.p("cctx"),
        Input..ZSTD_outBuffer.p("output"),
        Input..ZSTD_inBuffer.p("input"),
        ZSTD_EndDirective("endOp")
    )

    size_t(
        "CStreamInSize",
        void()
    )

    size_t(
        "CStreamOutSize",
        void()
    )

    ZSTD_DStream.p(
        "createDStream",
        void()
    )

    size_t(
        "freeDStream",

        nullable..ZSTD_DStream.p("zds")
    )

    size_t(
        "decompressStream",

        ZSTD_DStream.p("zds"),
        Input..ZSTD_outBuffer.p("output"),
        Input..ZSTD_inBuffer.p("input")
    )

    size_t(
        "DStreamInSize",
        void()
    )

    size_t(
        "DStreamOutSize",
        void()
    )

    /**************************
    *  Simple dictionary API
    ***************************/

    size_t(
        "compress_usingDict",

        ZSTD_CCtx.p("ctx"),
        compress["dst"],
        compress["dstCapacity"],
        compress["src"],
        compress["srcSize"],
        nullable..void.const.p("dict"),
        AutoSize("dict")..size_t("dictSize"),
        int("compressionLevel")
    )

    size_t(
        "decompress_usingDict",

        ZSTD_DCtx.p("dctx"),
        compress["dst"],
        compress["dstCapacity"],
        compress["src"],
        compress["srcSize"],
        nullable..void.const.p("dict"),
        AutoSize("dict")..size_t("dictSize")
    )

    /**********************************
     *  Bulk processing dictionary API
     *********************************/

    ZSTD_CDict.p(
        "createCDict",

        void.const.p("dictBuffer"),
        AutoSize("dictBuffer")..size_t("dictSize"),
        int("compressionLevel")
    )

    size_t(
        "freeCDict",

        nullable..ZSTD_CDict.p("CDict")
    )

    size_t(
        "compress_usingCDict",

        ZSTD_CCtx.p("cctx"),
        compress["dst"],
        compress["dstCapacity"],
        compress["src"],
        compress["srcSize"],
        ZSTD_CDict.const.p("cdict")
    )

    ZSTD_DDict.p(
        "createDDict",

        void.const.p("dictBuffer"),
        AutoSize("dictBuffer")..size_t("dictSize")
    )

    ZSTD_DDict.p(
        "createDDict_byReference",

        void.const.p("dictBuffer"),
        AutoSize("dictBuffer")..size_t("dictSize")
    )

    size_t(
        "freeDDict",

        nullable..ZSTD_DDict.p("ddict")
    )

    size_t(
        "decompress_usingDDict",

        ZSTD_DCtx.p("dctx"),
        compress["dst"],
        compress["dstCapacity"],
        compress["src"],
        compress["srcSize"],
        ZSTD_DDict.const.p("ddict")
    )

    unsigned_int(
        "getDictID_fromDict",

        void.const.p("dict"),
        AutoSize("dict")..size_t("dictSize")
    )

    unsigned(
        "getDictID_fromCDict",

        ZSTD_CDict.const.p("cdict")
    )

    unsigned_int(
        "getDictID_fromDDict",

        ZSTD_DDict.const.p("ddict")
    )

    unsigned_int(
        "getDictID_fromFrame",

        void.const.p("src"),
        AutoSize("src")..size_t("srcSize")
    )

    size_t(
        "CCtx_loadDictionary",

        ZSTD_CCtx.p("cctx"),
        nullable..void.const.p("dict"),
        AutoSize("dict")..size_t("dictSize")
    )

    size_t(
        "CCtx_loadDictionary_advanced",

        ZSTD_CCtx.p("cctx"),
        nullable..void.const.p("dict"),
        AutoSize("dict")..size_t("dictSize"),
        ZSTD_dictLoadMethod_e("dictLoadMethod"),
        ZSTD_dictContentType_e("dictContentType")
    )

    size_t(
        "CCtx_refCDict",

        ZSTD_CCtx.p("cctx"),
        nullable..ZSTD_CDict.const.p("cdict")
    )

    size_t(
        "CCtx_refPrefix",

        ZSTD_CCtx.p("cctx"),
        nullable..void.const.p("prefix"),
        AutoSize("prefix")..size_t("prefixSize")
    )

    size_t(
        "DCtx_loadDictionary",

        ZSTD_DCtx.p("dctx"),
        nullable..void.const.p("dict"),
        AutoSize("dict")..size_t("dictSize")
    )

    size_t(
        "DCtx_loadDictionary_advanced",

        ZSTD_DCtx.p("dctx"),
        nullable..void.const.p("dict"),
        AutoSize("dict")..size_t("dictSize"),
        ZSTD_dictLoadMethod_e("dictLoadMethod"),
        ZSTD_dictContentType_e("dictContentType")
    )

    size_t(
        "DCtx_refDDict",

        ZSTD_DCtx.p("dctx"),
        nullable..ZSTD_DDict.const.p("ddict")
    )

    size_t(
        "DCtx_refPrefix",

        ZSTD_DCtx.p("dctx"),
        void.const.p("prefix"),
        AutoSize("prefix")..size_t("prefixSize")
    )

    size_t("sizeof_CCtx", ZSTD_CCtx.const.p("cctx"))
    size_t("sizeof_DCtx", ZSTD_DCtx.const.p("dctx"))
    size_t("sizeof_CStream", ZSTD_CStream.const.p("zcs"))
    size_t("sizeof_DStream", ZSTD_DStream.const.p("zds"))
    size_t("sizeof_CDict", ZSTD_CDict.const.p("cdict"))
    size_t("sizeof_DDict", ZSTD_DDict.const.p("ddict"))
}