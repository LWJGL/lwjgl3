/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package lz4.templates

import org.lwjgl.generator.*
import lz4.*

val LZ4Frame = "LZ4Frame".nativeClass(Module.LZ4, prefix = "LZ4F", prefixMethod = "LZ4F_", binding = LZ4_BINDING_DELEGATE) {
    ints(
        "VERSION".."100"
    )

    ints("HEADER_SIZE_MIN".."7")
    ints("HEADER_SIZE_MAX".."19")
    ints("BLOCK_HEADER_SIZE".."4")
    ints("BLOCK_CHECKSUM_SIZE".."4")
    ints("CONTENT_CHECKSUM_SIZE".."4")
    ints("ENDMARK_SIZE".."4")

    LZ4F_blockSizeID_t.values(
        "default",
        "max64KB".."4",
        "max256KB",
        "max1MB",
        "max4MB"
    )

    LZ4F_blockMode_t.values(
        "blockLinked",
        "blockIndependent"
    )

    LZ4F_contentChecksum_t.values(
        "noContentChecksum",
        "contentChecksumEnabled"
    )

    LZ4F_blockChecksum_t.values(
        "noBlockChecksum",
        "blockChecksumEnabled"
    )

    LZ4F_frameType_t.values(
        "frame",
        "skippableFrame"
    )

    LZ4F_stableSrc_t.values(
        "srcUnstable",
        "srcStable",
        "srcStableUntilFlush"
    )

    unsignedb(
        "isError",

        LZ4F_errorCode_t("code")
    )

    charASCII.const.p(
        "getErrorName",

        LZ4F_errorCode_t("code")
    )

    size_t(
        "compressFrame",

        void.p("dstBuffer"),
        AutoSize("dstBuffer")..size_t("dstCapacity"),
        void.const.p("srcBuffer"),
        AutoSize("srcBuffer")..size_t("srcSize"),
        nullable..LZ4F_preferences_t.const.p("preferencesPtr")
    )

    size_t(
        "compressFrameBound",

        size_t("srcSize"),
        nullable..LZ4F_preferences_t.const.p("preferencesPtr")
    )

    int(
        "compressionLevel_max",

        void()
    )

    unsigned("getVersion", void())

    LZ4F_errorCode_t(
        "createCompressionContext",

        Check(1)..LZ4F_cctx.p.p("cctxPtr"),
        unsigned("version")
    )

    LZ4F_errorCode_t(
        "freeCompressionContext",

        nullable..LZ4F_cctx.p("cctx")
    )

    size_t(
        "compressBegin",

        LZ4F_cctx.p("cctx"),
        void.p("dstBuffer"),
        AutoSize("dstBuffer")..size_t("dstCapacity"),
        nullable..LZ4F_preferences_t.const.p("prefsPtr")
    )

    size_t(
        "compressBound",

        size_t("srcSize"),
        nullable..LZ4F_preferences_t.const.p("prefsPtr")
    )

    size_t(
        "compressUpdate",

        LZ4F_cctx.p("cctx"),
        void.p("dstBuffer"),
        AutoSize("dstBuffer")..size_t("dstCapacity"),
        void.const.p("srcBuffer"),
        AutoSize("srcBuffer")..size_t("srcSize"),
        nullable..LZ4F_compressOptions_t.const.p("cOptPtr")
    )

    size_t(
        "flush",

        LZ4F_cctx.p("cctx"),
        void.p("dstBuffer"),
        AutoSize("dstBuffer")..size_t("dstCapacity"),
        nullable..LZ4F_compressOptions_t.const.p("cOptPtr")
    )

    size_t(
        "compressEnd",

        LZ4F_cctx.p("cctx"),
        void.p("dstBuffer"),
        AutoSize("dstBuffer")..size_t("dstCapacity"),
        nullable..LZ4F_compressOptions_t.const.p("cOptPtr")
    )

    LZ4F_errorCode_t(
        "createDecompressionContext",

        Check(1)..LZ4F_dctx.p.p("dctxPtr"),
        unsigned("version")
    )

    LZ4F_errorCode_t(
        "freeDecompressionContext",

        LZ4F_dctx.p("dctx")
    )

    ints("MAGICNUMBER"..0x184D2204)
    ints("MAGIC_SKIPPABLE_START"..0x184D2A50)
    ints("MIN_SIZE_TO_KNOW_HEADER_LENGTH".."5")

    size_t(
        "headerSize",

        void.const.p("src"),
        AutoSize("src")..size_t("srcSize")
    )

    size_t(
        "getFrameInfo",

        LZ4F_dctx.p("dctx"),
        LZ4F_frameInfo_t.p("frameInfoPtr"),
        void.const.p("srcBuffer"),
        AutoSize("srcBuffer")..Check(1)..size_t.p("srcSizePtr")
    )

    size_t(
        "decompress",

        LZ4F_dctx.p("dctx"),
        void.p("dstBuffer"),
        AutoSize("dstBuffer")..Check(1)..size_t.p("dstSizePtr"),
        void.const.p("srcBuffer"),
        AutoSize("srcBuffer")..Check(1)..size_t.p("srcSizePtr"),
        nullable..LZ4F_decompressOptions_t.const.p("dOptPtr")
    )

    void(
        "resetDecompressionContext",

        LZ4F_dctx.p("dctx")
    )

    // -----------------------------------------------------

    LZ4F_errorCodes.values(
        "OK_NoError",
        "ERROR_GENERIC",
        "ERROR_maxBlockSize_invalid",
        "ERROR_blockMode_invalid",
        "ERROR_parameter_invalid",
        "ERROR_compressionLevel_invalid",
        "ERROR_headerVersion_wrong",
        "ERROR_blockChecksum_invalid",
        "ERROR_reservedFlag_set",
        "ERROR_allocation_failed",
        "ERROR_srcSize_tooLarge",
        "ERROR_dstCapacity_tooSmall",
        "ERROR_frameHeader_incomplete",
        "ERROR_frameType_unknown",
        "ERROR_frameSize_wrong",
        "ERROR_srcPtr_wrong",
        "ERROR_decompressionFailed",
        "ERROR_headerChecksum_invalid",
        "ERROR_contentChecksum_invalid",
        "ERROR_frameDecoding_alreadyStarted",
        "ERROR_compressionState_uninitialized",
        "ERROR_parameter_null",
        "ERROR_io_write",
        "ERROR_io_read",
        "ERROR_maxCode"
    )

    ints("ERROR_dstMaxSize_tooSmall".."LZ4F_ERROR_dstCapacity_tooSmall")

    LZ4F_errorCodes(
        "getErrorCode",

        size_t("functionResult")
    )

    size_t(
        "compressBegin_usingDict",

        LZ4F_cctx.p("cctx"),
        void.p("dstBuffer"),
        AutoSize("dstBuffer")..size_t("dstCapacity"),
        void.const.p("dictBuffer"),
        AutoSize("dictBuffer")..size_t("dictSize"),
        nullable..LZ4F_preferences_t.const.p("prefsPtr")
    )

    size_t(
        "decompress_usingDict",

        LZ4F_dctx.p("dctxPtr"),
        void.p("dstBuffer"),
        AutoSize("dstBuffer")..Check(1)..size_t.p("dstSizePtr"),
        void.const.p("srcBuffer"),
        AutoSize("srcBuffer")..Check(1)..size_t.p("srcSizePtr"),
        void.const.p("dict"),
        AutoSize("dict")..size_t("dictSize"),
        nullable..LZ4F_decompressOptions_t.const.p("decompressOptionsPtr")
    )

    LZ4F_CDict.p(
        "createCDict",

        void.const.p("dictBuffer"),
        AutoSize("dictBuffer")..size_t("dictSize")
    )

    void(
        "freeCDict",

        LZ4F_CDict.p("CDict")
    )

    size_t(
        "compressFrame_usingCDict",

        LZ4F_cctx.p("cctx"),
        void.p("dst"),
        AutoSize("dst")..size_t("dstCapacity"),
        void.const.p("src"),
        AutoSize("src")..size_t("srcSize"),
        nullable..LZ4F_CDict.const.p("cdict"),
        nullable..LZ4F_preferences_t.const.p("preferencesPtr")
    )

    size_t(
        "compressBegin_usingCDict",

        LZ4F_cctx.p("cctx"),
        void.p("dstBuffer"),
        AutoSize("dstBuffer")..size_t("dstCapacity"),
        LZ4F_CDict.const.p("cdict"),
        nullable..LZ4F_preferences_t.const.p("prefsPtr")
    )

    size_t(
        "getBlockSize",

        LZ4F_blockSizeID_t("blockSizeID")
    )

    unsigned("getMaxNbWorkers", void())

    DeprecatedFunction..size_t(
        "uncompressedUpdate",

        LZ4F_cctx.p("cctx"),
        void.p("dstBuffer"),
        AutoSize("dstBuffer")..size_t("dstCapacity"),
        void.const.p("srcBuffer"),
        AutoSize("srcBuffer")..size_t("srcSize"),
        nullable..LZ4F_compressOptions_t.const.p("cOptPtr")
    )

    size_t(
        "resumeFrame",

        LZ4F_dctx.p("dctx"),
        LZ4F_frameInfo_t.const.p("frameInfo"),
        unsigned_long_long("decodedPos"),
        nullable..void.const.p("dict"),
        AutoSize("dict")..size_t("dictSize")
    )

    customMethod("""
    /** {@code LZ4F_CustomMem LZ4F_defaultCMem(void)} */
    public static final LZ4FCustomMem LZ4F_defaultCMem = LZ4FCustomMem.create();
    """)

    LZ4F_cctx.p(
        "createCompressionContext_advanced",

        LZ4F_CustomMem("customMem"),
        unsigned("version")
    )

    LZ4F_dctx.p(
        "createDecompressionContext_advanced",

        LZ4F_CustomMem("customMem"),
        unsigned("version")
    )

    LZ4F_CDict.p(
        "createCDict_advanced",

        LZ4F_CustomMem("customMem"),
        void.const.p("dictBuffer"),
        AutoSize("dictBuffer")..size_t("dictSize")
    )

    size_t("cctx_size", nullable..LZ4F_cctx.const.p("cctx"))
    size_t("dctx_size", nullable..LZ4F_dctx.const.p("dctx"))
}