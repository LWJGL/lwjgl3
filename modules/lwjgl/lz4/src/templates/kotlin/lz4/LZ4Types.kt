/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package lz4

import org.lwjgl.generator.*

val LZ4_BINDING = simpleBinding(
    Module.LZ4,
    libraryExpression = """Configuration.LZ4_LIBRARY_NAME.get(Platform.mapLibraryNameBundled("lwjgl_lz4"))""",
    bundledWithLWJGL = true,
    setupAllocator = true,
    exportSymbols = true
)

val LZ4_BINDING_DELEGATE = LZ4_BINDING.delegate("LZ4.getLibrary()", "LZ4.LIBRARY_CONFIG")

val LZ4_i8 = typedef(int8_t, "LZ4_i8")
val LZ4_byte = typedef(uint8_t, "LZ4_byte")
val LZ4_u16 = typedef(uint16_t, "LZ4_u16")
val LZ4_u32 = typedef(uint32_t, "LZ4_u32")

val LZ4_stream_t = "LZ4_stream_t".opaque
val LZ4_streamDecode_t = "LZ4_streamDecode_t".opaque

// lz4frame.h

val LZ4F_errorCode_t = typedef(size_t, "LZ4F_errorCode_t")

val LZ4F_blockSizeID_t = "LZ4F_blockSizeID_t".enum
val LZ4F_blockMode_t = "LZ4F_blockMode_t".enum
val LZ4F_contentChecksum_t = "LZ4F_contentChecksum_t".enum
val LZ4F_frameType_t = "LZ4F_frameType_t".enum
val LZ4F_blockChecksum_t = "LZ4F_blockChecksum_t".enum
val LZ4F_stableSrc_t = "LZ4F_stableSrc_t".enum

val LZ4F_cctx = "LZ4F_cctx".opaque
val LZ4F_dctx = "LZ4F_dctx".opaque

val LZ4F_frameInfo_t = struct(Module.LZ4, "LZ4FFrameInfo", nativeName = "LZ4F_frameInfo_t") {
    LZ4F_blockSizeID_t("blockSizeID")
    LZ4F_blockMode_t("blockMode")
    LZ4F_contentChecksum_t("contentChecksumFlag")
    LZ4F_frameType_t("frameType")
    unsigned_long_long("contentSize")
    unsigned("dictID")
    LZ4F_blockChecksum_t("blockChecksumFlag")
}

val LZ4F_preferences_t = struct(Module.LZ4, "LZ4FPreferences", nativeName = "LZ4F_preferences_t") {
    LZ4F_frameInfo_t("frameInfo")
    int("compressionLevel")
    unsignedb("autoFlush")
    unsignedb("favorDecSpeed")
    unsigned("nbWorkers")
    unsigned("reserved1")
    unsigned("reserved0")
}

val LZ4F_compressOptions_t = struct(Module.LZ4, "LZ4FCompressOptions", nativeName = "LZ4F_compressOptions_t") {
    unsigned("stableSrc")
    unsignedb("uncompressed")
    unsigned("reserved1")
    unsigned("reserved0")
}

val LZ4F_decompressOptions_t = struct(Module.LZ4, "LZ4FDecompressOptions", nativeName = "LZ4F_decompressOptions_t") {
    unsigned("stableDst")
    unsigned("skipChecksums")
    unsigned("reserved1")
    unsigned("reserved0")
}

val LZ4F_AllocFunction = Module.LZ4.callback {
    void.p(
        "LZ4FAllocFunction",

        nullable..opaque_p("opaqueState"),
        size_t("size"),

        nativeType = "LZ4F_AllocFunction"
    )
}

val LZ4F_CallocFunction = Module.LZ4.callback {
    void.p(
        "LZ4FCallocFunction",

        nullable..opaque_p("opaqueState"),
        size_t("size"),

        nativeType = "LZ4F_CallocFunction"
    )
}

val LZ4F_FreeFunction = Module.LZ4.callback {
    void(
        "LZ4FFreeFunction",

        nullable..opaque_p("opaqueState"),
        void.p("address"),

        nativeType = "LZ4F_FreeFunction"
    )
}

val LZ4F_CustomMem = struct(Module.LZ4, "LZ4FCustomMem", nativeName = "LZ4F_CustomMem") {
    nullable..LZ4F_AllocFunction("customAlloc")
    nullable..LZ4F_CallocFunction("customCalloc")
    nullable..LZ4F_FreeFunction("customFree")
    nullable..opaque_p("opaqueState");
}

// lz4frame_static.h

val LZ4F_errorCodes = "LZ4F_errorCodes".enum

val LZ4F_CDict = "LZ4F_CDict".opaque

// lz4hc.h

val LZ4_streamHC_t = "LZ4_streamHC_t".opaque