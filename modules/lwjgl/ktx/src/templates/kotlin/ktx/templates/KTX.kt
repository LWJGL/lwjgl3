/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package ktx.templates

import org.lwjgl.generator.*
import ktx.*

val ktx = "KTX".nativeClass(Module.KTX, prefix = "KTX", binding = KTX_BINDING) {
    strings("ANIMDATA_KEY".."KTXanimData")
    strings("ORIENTATION_KEY".."KTXorientation")
    strings("SWIZZLE_KEY".."KTXswizzle")
    strings("MAP_RANGE_KEY".."KTXmapRange")
    strings("WRITER_KEY".."KTXwriter")
    strings("WRITER_SCPARAMS_KEY".."KTXwriterScParams")
    strings("ORIENTATION1_FMT".."S=%c")
    strings("ORIENTATION2_FMT".."S=%c,T=%c")
    strings("ORIENTATION3_FMT".."S=%c,T=%c,R=%c")

    ints("GL_UNPACK_ALIGNMENT".."4")
    ints("FACESLICE_WHOLE_LEVEL"..0xFFFFFFFF.i)

    ints("TRUE".."1")
    ints("FALSE".."0")

    customMethod("""
    public static final byte[] KTX_IDENTIFIER_REF = {
        (byte)0xAB, (byte)0x4B, (byte)0x54, (byte)0x58,
        (byte)0x20, (byte)0x31, (byte)0x31, (byte)0xBB,
        (byte)0x0D, (byte)0x0A, (byte)0x1A, (byte)0x0A
    };
    """)
    ints("ENDIAN_REF".."0x04030201")
    ints("ENDIAN_REF_REV".."0x01020304")
    ints("HEADER_SIZE".."64")

    ktx_error_code_e.values(
        "SUCCESS".."0",
        "FILE_DATA_ERROR",
        "FILE_ISPIPE",
        "FILE_OPEN_FAILED",
        "FILE_OVERFLOW",
        "FILE_READ_ERROR",
        "FILE_SEEK_ERROR",
        "FILE_UNEXPECTED_EOF",
        "FILE_WRITE_ERROR",
        "GL_ERROR",
        "INVALID_OPERATION",
        "INVALID_VALUE",
        "NOT_FOUND",
        "OUT_OF_MEMORY",
        "TRANSCODE_FAILED",
        "UNKNOWN_FILE_FORMAT",
        "UNSUPPORTED_TEXTURE_TYPE",
        "UNSUPPORTED_FEATURE",
        "LIBRARY_NOT_LINKED",
        "DECOMPRESS_LENGTH_ERROR",
        "DECOMPRESS_CHECKSUM_ERROR"
    )

    ktxOrientationX.values(
        "ORIENT_X_LEFT".."'l'",
        "ORIENT_X_RIGHT".."'r'"
    )

    ktxOrientationY.values(
        "ORIENT_Y_UP".."'u'",
        "ORIENT_Y_DOWN".."'d'"
    )

    ktxOrientationZ.values(
        "ORIENT_Z_IN".."'i'",
        "ORIENT_Z_OUT".."'o'"
    )

    class_id.values(
        "ktxTexture1_c".."1",
        "ktxTexture2_c"
    ).noPrefix()

    ktxSupercmpScheme.values(
        "SS_NONE".."0",
        "SS_BASIS_LZ",
        "SS_ZSTD",
        "SS_ZLIB",
        "SS_UASTC_HDR_6x6_INTERMEDIATE",
        "SS_BEGIN_RANGE".."KTX_SS_NONE",
        "SS_END_RANGE".."KTX_SS_UASTC_HDR_6x6_INTERMEDIATE",
        "SS_BEGIN_VENDOR_RANGE".."0x10000",
        "SS_END_VENDOR_RANGE".."0x1ffff",
        "SS_BEGIN_RESERVED".."0x20000"
    )

    ktxTextureCreateStorageEnum.values(
        "TEXTURE_CREATE_NO_STORAGE".."0",
        "TEXTURE_CREATE_ALLOC_STORAGE"
    )

    ktxTextureCreateFlagBits.values(
        "TEXTURE_CREATE_NO_FLAGS".."0x00",
        "TEXTURE_CREATE_LOAD_IMAGE_DATA_BIT".."0x01",
        "TEXTURE_CREATE_RAW_KVDATA_BIT".."0x02",
        "TEXTURE_CREATE_SKIP_KVDATA_BIT".."0x04",
        "TEXTURE_CREATE_CHECK_GLTF_BASISU_BIT".."0x08"
    )

    streamType.values(
        "eStreamTypeFile".."1",
        "eStreamTypeMemory",
        "eStreamTypeCustom"
    ).noPrefix()

    ktx_rgba_astc_mapping_e.values(
        "MAP_RGBA_ASTC_TO_HDR".."0",
        "MAP_RGBA_ASTC_TO_LDR"
    )

    ktx_pack_uastc_flag_bits_e.values(
        "PACK_UASTC_LEVEL_FASTEST".."0",
        "PACK_UASTC_LEVEL_FASTER",
        "PACK_UASTC_LEVEL_DEFAULT",
        "PACK_UASTC_LEVEL_SLOWER",
        "PACK_UASTC_LEVEL_VERYSLOW",
        "PACK_UASTC_MAX_LEVEL".."KTX_PACK_UASTC_LEVEL_VERYSLOW",
        "PACK_UASTC_LEVEL_MASK".."0x7",
        "PACK_UASTC_FAVOR_UASTC_ERROR".."8",
        "PACK_UASTC_FAVOR_BC7_ERROR".."16",
        "PACK_UASTC_ETC1_FASTER_HINTS".."64",
        "PACK_UASTC_ETC1_FASTEST_HINTS".."128",
        "PACK_UASTC__ETC1_DISABLE_FLIP_AND_INDIVIDUAL".."256"
    )

    "ktx_pack_astc_quality_levels_e".enum(
        "PACK_ASTC_QUALITY_LEVEL_FASTEST".."0",
        "PACK_ASTC_QUALITY_LEVEL_FAST".."10",
        "PACK_ASTC_QUALITY_LEVEL_MEDIUM".."60",
        "PACK_ASTC_QUALITY_LEVEL_THOROUGH".."98",
        "PACK_ASTC_QUALITY_LEVEL_EXHAUSTIVE".."100",
        "PACK_ASTC_QUALITY_LEVEL_MAX".."KTX_PACK_ASTC_QUALITY_LEVEL_EXHAUSTIVE"
    )

    ktx_pack_astc_block_dimension_e.values(
        "PACK_ASTC_BLOCK_DIMENSION_4x4".."0",
        "PACK_ASTC_BLOCK_DIMENSION_5x4",
        "PACK_ASTC_BLOCK_DIMENSION_5x5",
        "PACK_ASTC_BLOCK_DIMENSION_6x5",
        "PACK_ASTC_BLOCK_DIMENSION_6x6",
        "PACK_ASTC_BLOCK_DIMENSION_8x5",
        "PACK_ASTC_BLOCK_DIMENSION_8x6",
        "PACK_ASTC_BLOCK_DIMENSION_10x5",
        "PACK_ASTC_BLOCK_DIMENSION_10x6",
        "PACK_ASTC_BLOCK_DIMENSION_8x8",
        "PACK_ASTC_BLOCK_DIMENSION_10x8",
        "PACK_ASTC_BLOCK_DIMENSION_10x10",
        "PACK_ASTC_BLOCK_DIMENSION_12x10",
        "PACK_ASTC_BLOCK_DIMENSION_12x12",
        "PACK_ASTC_BLOCK_DIMENSION_3x3x3",
        "PACK_ASTC_BLOCK_DIMENSION_4x3x3",
        "PACK_ASTC_BLOCK_DIMENSION_4x4x3",
        "PACK_ASTC_BLOCK_DIMENSION_4x4x4",
        "PACK_ASTC_BLOCK_DIMENSION_5x4x4",
        "PACK_ASTC_BLOCK_DIMENSION_5x5x4",
        "PACK_ASTC_BLOCK_DIMENSION_5x5x5",
        "PACK_ASTC_BLOCK_DIMENSION_6x5x5",
        "PACK_ASTC_BLOCK_DIMENSION_6x6x5",
        "PACK_ASTC_BLOCK_DIMENSION_6x6x6",
        "PACK_ASTC_BLOCK_DIMENSION_MAX".."KTX_PACK_ASTC_BLOCK_DIMENSION_6x6x6"
    )

    ktx_pack_astc_encoder_mode_e.values(
        "PACK_ASTC_ENCODER_MODE_DEFAULT".."0",
        "PACK_ASTC_ENCODER_MODE_LDR",
        "PACK_ASTC_ENCODER_MODE_HDR",
        "PACK_ASTC_ENCODER_MODE_MAX".."KTX_PACK_ASTC_ENCODER_MODE_HDR"
    )

    "ktx_basis_codec_e".enum(
        "BASIS_CODEC_NONE".."0",
        "BASIS_CODEC_ETC1S",
        "BASIS_CODEC_UASTC_LDR_4x4",
        "BASIS_CODEC_UASTC_HDR_4x4",
        "BASIS_CODEC_UASTC_HDR_6x6_INTERMEDIATE"
    )

    ktx_transcode_fmt_e.values(
        "TTF_ETC1_RGB".."0",
        "TTF_ETC2_RGBA",
        "TTF_BC1_RGB",
        "TTF_BC3_RGBA",
        "TTF_BC4_R",
        "TTF_BC5_RG",
        "TTF_BC7_RGBA",
        "TTF_PVRTC1_4_RGB".."8",
        "TTF_PVRTC1_4_RGBA",
        "TTF_ASTC_LDR_4x4_RGBA",
        "TTF_PVRTC2_4_RGB".."18",
        "TTF_PVRTC2_4_RGBA",
        "TTF_ETC2_EAC_R11",
        "TTF_ETC2_EAC_RG11",
        "TTF_RGBA32".."13",
        "TTF_RGB565",
        "TTF_BGR565",
        "TTF_RGBA4444",
        "TTF_ETC".."22",
        "TTF_BC1_OR_3",
        "TTF_RGB_HALF",
        "TTF_RGBA_HALF",
        "TTF_RGB_9E5",
        "TTF_ASTC_HDR_4x4_RGBA".."29",
        "TTF_ASTC_HDR_6x6_RGBA",
        "TTF_BC6HU_RGB",
        "TTF_NOSELECTION"..0x7fffffff
    )

    ktx_transcode_flag_bits_e.values(
        "TF_PVRTC_DECODE_TO_NEXT_POW2".."2",
        "TF_TRANSCODE_ALPHA_DATA_TO_OPAQUE_FORMATS".."4",
        "TF_NO_ETC1S_CHROMA_FILTERING".."64",
        "TF_HIGH_QUALITY".."32"
    )

    ktx_error_code_e(
        "LoadOpenGL",

        nullable.."PFNGLGETPROCADDRESS".handle("pfnGLGetProcAddress")
    )

    /*ktx_error_code_e(
        "Texture_CreateFromStdioStream",
        "These four create a ktxTexture1 or ktxTexture2 according to the data header, and return a pointer to the base ktxTexture class.",

        "FILE".opaque.p("stdioStream"),
        ktxTextureCreateFlags("createFlags"),
        ktxTexture.p.p("newTex")
    )*/

    ktx_error_code_e(
        "Texture_CreateFromNamedFile",

        charUTF8.const.p.const("filename"),
        ktxTextureCreateFlags("createFlags"),
        Check(1)..ktxTexture.p.p("newTex")
    )

    ktx_error_code_e(
        "Texture_CreateFromMemory",

        ktx_uint8_t.const.p("bytes"),
        AutoSize("bytes")..ktx_size_t("size"),
        ktxTextureCreateFlags("createFlags"),
        Check(1)..ktxTexture.p.p("newTex")
    )

    ktx_error_code_e(
        "Texture_CreateFromStream",

        ktxStream.p("stream"),
        ktxTextureCreateFlags("createFlags"),
        Check(1)..ktxTexture.p.p("newTex")
    )

    MapPointer("(int)ktxTexture_GetDataSize(This)")..ktx_uint8_t.p(
        "Texture_GetData",

        ktxTexture.p("This")
    )

    ktx_uint32_t(
        "Texture_GetRowPitch",

        ktxTexture.p("This"),
        ktx_uint32_t("level")
    )

    ktx_uint32_t(
        "Texture_GetElementSize",

        ktxTexture.p("This")
    )

    ktx_size_t(
        "Texture_GetDataSize",

        ktxTexture.p("This")
    )

    ktx_error_code_e(
        "Texture_GLUpload",

        ktxTexture.p("This"),
        Check(1)..GLuint.p("pTexture"),
        Check(1)..GLenum.p("pTarget"),
        Check(1)..GLenum.p("pGlerror")
    )

    ktx_error_code_e(
        "Texture_IterateLevelFaces",

        ktxTexture.p("This"),
        PFNKTXITERCB("iterCb"),
        nullable..opaque_p("userdata")
    )

    ktx_error_code_e(
        "Texture1_Create",

        ktxTextureCreateInfo.const.p.const("createInfo"),
        ktxTextureCreateStorageEnum("storageAllocation"),
        Check(1)..ktxTexture1.p.p("newTex")
    )

    /*ktx_error_code_e(
        "Texture1_CreateFromStdioStream",
        "These four create a ktxTexture1 provided the data is in KTX format.",

        "FILE".opaque.p("stdioStream"),
        ktxTextureCreateFlags("createFlags"),
        ktxTexture1.p.p("newTex")
    )*/

    ktx_error_code_e(
        "Texture1_CreateFromNamedFile",

        charUTF8.const.p.const("filename"),
        ktxTextureCreateFlags("createFlags"),
        Check(1)..ktxTexture1.p.p("newTex")
    )

    ktx_error_code_e(
        "Texture1_CreateFromMemory",

        ktx_uint8_t.const.p("bytes"),
        AutoSize("bytes")..ktx_size_t("size"),
        ktxTextureCreateFlags("createFlags"),
        Check(1)..ktxTexture1.p.p("newTex")
    )

    ktx_error_code_e(
        "Texture1_CreateFromStream",

        ktxStream.p("stream"),
        ktxTextureCreateFlags("createFlags"),
        Check(1)..ktxTexture1.p.p("newTex")
    )

    void(
        "Texture1_Destroy",

        ktxTexture1.p("This")
    )

    ktx_error_code_e(
        "Texture1_GetImageOffset",

        ktxTexture1.p("This"),
        ktx_uint32_t("level"),
        ktx_uint32_t("layer"),
        ktx_uint32_t("faceSlice"),
        Check(1)..ktx_size_t.p("pOffset")
    )

    ktx_bool_t(
        "Texture1_IsHDR",

        ktxTexture1.p("This")
    )

    ktx_bool_t(
        "Texture1_NeedsTranscoding",

        ktxTexture1.p("This")
    )

    ktx_bool_t(
        "Texture1_IsTranscodable",

        ktxTexture1.p("This")
    )

    ktx_size_t(
        "Texture1_GetDataSizeUncompressed",

        ktxTexture1.p("This")
    )

    ktx_size_t(
        "Texture1_GetImageSize",

        ktxTexture1.p("This"),
        ktx_uint32_t("level")
    )

    void(
        "Texture1_SetRgbaAstcMapping",

        ktxTexture1.p("This"),
        ktx_rgba_astc_mapping_e("mapping")
    )

    ktx_rgba_astc_mapping_e(
        "Texture1_GetRgbaAstcMapping",

        ktxTexture1.p("This")
    )

    ktx_error_code_e(
        "Texture1_LoadImageData",

        ktxTexture1.p("This"),
        ktx_uint8_t.p("pBuffer"),
        AutoSize("pBuffer")..ktx_size_t("bufSize")
    )

    /*ktx_error_code_e(
        "Texture1_WriteToStdioStream",

        ktxTexture1.p("This"),
        "FILE".opaque.p("dstsstr")
    )*/

    ktx_error_code_e(
        "Texture1_WriteToNamedFile",

        ktxTexture1.p("This"),
        charUTF8.const.p.const("dstname")
    )

    ktx_error_code_e(
        "Texture1_WriteToMemory",

        ktxTexture1.p("This"),
        Check(1)..ktx_uint8_t.p.p("bytes"),
        Check(1)..ktx_size_t.p("size")
    )

    ktx_error_code_e(
        "Texture1_WriteToStream",

        ktxTexture1.p("This"),
        ktxStream.p("dststr")
    )

    /*ktx_error_code_e(
        "Texture1_WriteKTX2ToStdioStream",
        "Write a {@code ktxTexture} object to a stdio stream in KTX format.",

        ktxTexture1.p("This"),
        "FILE".opaque.p("dstsstr")
    )*/

    ktx_error_code_e(
        "Texture1_WriteKTX2ToNamedFile",

        ktxTexture1.p("This"),
        charUTF8.const.p.const("dstname")
    )

    ktx_error_code_e(
        "Texture1_WriteKTX2ToMemory",

        ktxTexture1.p("This"),
        Check(1)..ktx_uint8_t.p.p("bytes"),
        Check(1)..ktx_size_t.p("size")
    )

    ktx_error_code_e(
        "Texture1_WriteKTX2ToStream",

        ktxTexture1.p("This"),
        ktxStream.p("dststr")
    )

    ktx_error_code_e(
        "Texture2_Create",

        ktxTextureCreateInfo.const.p.const("createInfo"),
        ktxTextureCreateStorageEnum("storageAllocation"),
        Check(1)..ktxTexture2.p.p("newTex")
    )

    ktx_error_code_e(
        "Texture2_CreateCopy",

        ktxTexture2.p("orig"),
        Check(1)..ktxTexture2.p.p("newTex")
    )

    /*ktx_error_code_e(
        "Texture2_CreateFromStdioStream",
        "These four create a ktxTexture2 provided the data is in KTX2 format.",

        "FILE".opaque.p("stdioStream"),
        ktxTextureCreateFlags("createFlags"),
        ktxTexture2.p.p("newTex")
    )*/

    ktx_error_code_e(
        "Texture2_CreateFromNamedFile",

        charUTF8.const.p.const("filename"),
        ktxTextureCreateFlags("createFlags"),
        Check(1)..ktxTexture2.p.p("newTex")
    )

    ktx_error_code_e(
        "Texture2_CreateFromMemory",

        ktx_uint8_t.const.p("bytes"),
        AutoSize("bytes")..ktx_size_t("size"),
        ktxTextureCreateFlags("createFlags"),
        Check(1)..ktxTexture2.p.p("newTex")
    )

    ktx_error_code_e(
        "Texture2_CreateFromStream",

        ktxStream.p("stream"),
        ktxTextureCreateFlags("createFlags"),
        Check(1)..ktxTexture2.p.p("newTex")
    )

    void(
        "Texture2_Destroy",

        ktxTexture2.p("This")
    )

    ktx_error_code_e(
        "Texture2_CompressBasis",

        ktxTexture2.p("This"),
        ktx_uint32_t("quality")
    )

    ktx_error_code_e(
        "Texture2_DeflateZstd",

        ktxTexture2.p("This"),
        ktx_uint32_t("level")
    )

    ktx_error_code_e(
        "Texture2_DeflateZLIB",

        ktxTexture2.p("This"),
        ktx_uint32_t("level")
    )

    void(
        "Texture2_GetComponentInfo",

        ktxTexture2.p("This"),
        Check(1)..ktx_uint32_t.p("numComponents"),
        Check(1)..ktx_uint32_t.p("componentByteLength")
    )

    ktx_error_code_e(
        "Texture2_GetImageOffset",

        ktxTexture2.p("This"),
        ktx_uint32_t("level"),
        ktx_uint32_t("layer"),
        ktx_uint32_t("faceSlice"),
        Check(1)..ktx_size_t.p("pOffset")
    )

    ktx_uint32_t(
        "Texture2_GetNumComponents",

        ktxTexture2.p("This")
    )

    khr_df_transfer_e(
        "Texture2_GetTransferFunction_e",

        ktxTexture2.p("This")
    )

    khr_df_transfer_e(
        "Texture2_GetOETF_e",

        ktxTexture2.p("This")
    )

    ktx_uint32_t(
        "Texture2_GetOETF",

        ktxTexture2.p("This")
    )

    khr_df_model_e(
        "Texture2_GetColorModel_e",

        ktxTexture2.p("This")
    )

    ktx_bool_t(
        "Texture2_GetPremultipliedAlpha",

        ktxTexture2.p("This")
    )

    khr_df_primaries_e(
        "Texture2_GetPrimaries_e",

        ktxTexture2.p("This")
    )

    ktx_bool_t(
        "Texture2_IsHDR",

        ktxTexture2.p("This")
    )

    ktx_bool_t(
        "Texture2_NeedsTranscoding",

        ktxTexture2.p("This")
    )

    ktx_bool_t(
        "Texture2_IsTranscodable",

        ktxTexture2.p("This")
    )

    ktx_size_t(
        "Texture2_GetDataSizeUncompressed",

        ktxTexture2.p("This")
    )

    ktx_size_t(
        "Texture2_GetImageSize",

        ktxTexture2.p("This"),
        ktx_uint32_t("level")
    )

//    ktx_error_code_e ktxTexture2_SetTransferFunction(ktxTexture2* This, khr_df_transfer_e tf);
//    ktx_error_code_e ktxTexture2_SetOETF(ktxTexture2* This, khr_df_transfer_e oetf);
//    ktx_error_code_e ktxTexture2_SetPrimaries(ktxTexture2* This, khr_df_primaries_e primaries);
//    ktx_error_code_e ktxTexture2_LoadImageData(ktxTexture2* This, ktx_uint8_t* pBuffer, ktx_size_t bufSize);
//    ktx_error_code_e ktxTexture2_LoadDeflatedImageData(ktxTexture2* This, ktx_uint8_t* pBuffer, ktx_size_t bufSize);

    ktx_error_code_e(
        "Texture2_SetTransferFunction",

        ktxTexture2.p("This"),
        khr_df_transfer_e("tf")
    )

    ktx_error_code_e(
        "Texture2_SetOETF",

        ktxTexture2.p("This"),
        khr_df_transfer_e("oetf")
    )

    ktx_error_code_e(
        "Texture2_SetPrimaries",

        ktxTexture2.p("This"),
        khr_df_primaries_e("primaries")
    )

    ktx_error_code_e(
        "Texture2_LoadImageData",

        ktxTexture2.p("This"),
        ktx_uint8_t.p("pBuffer"),
        AutoSize("pBuffer")..ktx_size_t("bufSize")
    )

    ktx_error_code_e(
        "Texture2_LoadDeflatedImageData",

        ktxTexture2.p("This"),
        ktx_uint8_t.p("pBuffer"),
        AutoSize("pBuffer")..ktx_size_t("bufSize")
    )

    /*ktx_error_code_e(
        "Texture2_WriteToStdioStream",

        ktxTexture2.p("This"),
        "FILE".opaque.p("dstsstr")
    )*/

    ktx_error_code_e(
        "Texture2_WriteToNamedFile",

        ktxTexture2.p("This"),
        charUTF8.const.p.const("dstname")
    )

    ktx_error_code_e(
        "Texture2_WriteToMemory",

        ktxTexture2.p("This"),
        Check(1)..ktx_uint8_t.p.p("bytes"),
        Check(1)..ktx_size_t.p("size")
    )

    ktx_error_code_e(
        "Texture2_WriteToStream",

        ktxTexture2.p("This"),
        ktxStream.p("dststr")
    )

    customMethod("""
    public static final int KTX_ETC1S_DEFAULT_COMPRESSION_LEVEL;
    static {
        long p = KTX.getFunctionAddress("KTX_ETC1S_DEFAULT_COMPRESSION_LEVEL");
        KTX_ETC1S_DEFAULT_COMPRESSION_LEVEL = p == NULL ? 0 : memGetInt(p);
    }""")

    ktx_error_code_e(
        "Texture2_CompressAstcEx",

        ktxTexture2.p("This"),
        ktxAstcParams.p("params")
    )

    ktx_error_code_e(
        "Texture2_DecodeAstc",

        ktxTexture2.p("This")
    )

    ktx_error_code_e(
        "Texture2_CompressAstc",

        ktxTexture2.p("This"),
        ktx_uint32_t("quality")
    )

    ktx_error_code_e(
        "Texture2_CompressBasisEx",

        ktxTexture2.p("This"),
        ktxBasisParams.p("params")
    )

    ktx_error_code_e(
        "Texture2_TranscodeBasis",

        ktxTexture2.p("This"),
        ktx_transcode_fmt_e("fmt"),
        ktx_transcode_flags("transcodeFlags")
    )

    charASCII.const.p(
        "ErrorString",

        ktx_error_code_e("error")
    )

    charASCII.const.p(
        "SupercompressionSchemeString",

        ktxSupercmpScheme("scheme")
    )

    charASCII.const.p(
        "TranscodeFormatString",

        ktx_transcode_fmt_e("format")
    )

    ktx_error_code_e(
        "HashList_Create",

        Check(1)..ktxHashList_p.p("ppHl")
    )

    ktx_error_code_e(
        "HashList_CreateCopy",

        Check(1)..ktxHashList_p.p("ppHl"),
        ktxHashList("orig")
    )

    void(
        "HashList_Construct",

        ktxHashList_p("pHl")
    )

    void(
        "HashList_ConstructCopy",

        ktxHashList_p("pHl"),
        ktxHashList("orig")
    )

    void(
        "HashList_Destroy",

        ktxHashList_p("head")
    )

    void(
        "HashList_Destruct",

        ktxHashList_p("head")
    )

    ktx_error_code_e(
        "HashList_AddKVPair",

        ktxHashList_p("pHead"),
        charUTF8.const.p("key"),
        AutoSize("value")..unsigned_int("valueLen"),
        void.const.p("value")
    )

    ktx_error_code_e(
        "HashList_DeleteEntry",

        ktxHashList_p("pHead"),
        ktxHashListEntry.p("pEntry")
    )

    ktx_error_code_e(
        "HashList_DeleteKVPair",

        ktxHashList_p("pHead"),
        charUTF8.const.p("key")
    )

    ktx_error_code_e(
        "HashList_FindEntry",

        ktxHashList_p("pHead"),
        charUTF8.const.p("key"),
        Check(1)..ktxHashListEntry.p.p("ppEntry")
    )

    ktx_error_code_e(
        "HashList_FindValue",

        ktxHashList_p("pHead"),
        charUTF8.const.p("key"),
        Check(1)..unsigned_int.p("pValueLen"),
        Check(1)..void.p.p("pValue")
    )

    ktxHashListEntry.p(
        "HashList_Next",

        ktxHashListEntry.p("entry")
    )

    ktx_error_code_e(
        "HashList_Sort",

        ktxHashList_p("pHead")
    )

    ktx_error_code_e(
        "HashList_Serialize",

        ktxHashList_p("pHead"),
        Check(1)..unsigned_int.p("kvdLen"),
        Check(1)..unsigned_char.p.p("kvd")
    )

    ktx_error_code_e(
        "HashList_Deserialize",

        ktxHashList_p("pHead"),
        AutoSize("kvd")..unsigned_int("kvdLen"),
        void.p("kvd")
    )

    ktx_error_code_e(
        "HashListEntry_GetKey",

        ktxHashListEntry.p("This"),
        Check(1)..unsigned_int.p("pKeyLen"),
        Check(1)..char.p.p("ppKey")
    )

    ktx_error_code_e(
        "HashListEntry_GetValue",

        ktxHashListEntry.p("This"),
        Check(1)..unsigned_int.p("pValueLen"),
        Check(1)..void.p.p("ppValue")
    )

    /*ktx_error_code_e(
        "PrintInfoForStdioStream",

        "FILE".opaque.p("stdioStream")
    )*/

    ktx_error_code_e(
        "PrintInfoForNamedFile",

        charUTF8.const.p.const("filename")
    )

    ktx_error_code_e(
        "PrintInfoForMemory",

        ktx_uint8_t.const.p("bytes"),
        AutoSize("bytes")..ktx_size_t("size")
    )

    ktx_error_code_e(
        "PrintKTX1InfoTextForStream",

        ktxStream.p("stream")
    )

    ktx_error_code_e(
        "PrintKTX2InfoTextForMemory",

        ktx_uint8_t.const.p("bytes"),
        AutoSize("bytes")..ktx_size_t("size")
    )

    ktx_error_code_e(
        "PrintKTX2InfoTextForNamedFile",

        charUTF8.const.p.const("filename")
    )

    ktx_error_code_e(
        "PrintKTX2InfoTextForStream",

        ktxStream.p("stream")
    )

    ktx_error_code_e(
        "PrintKTX2InfoJSONForMemory",

        ktx_uint8_t.const.p("bytes"),
        AutoSize("bytes")..ktx_size_t("size"),
        ktx_uint32_t("base_indent"),
        ktx_uint32_t("indent_width"),
        bool("minified")
    )

    ktx_error_code_e(
        "PrintKTX2InfoJSONForNamedFile",

        charUTF8.const.p.const("filename"),
        ktx_uint32_t("base_indent"),
        ktx_uint32_t("indent_width"),
        bool("minified")
    )

    ktx_error_code_e(
        "PrintKTX2InfoJSONForStream",

        ktxStream.p("stream"),
        ktx_uint32_t("base_indent"),
        ktx_uint32_t("indent_width"),
        bool("minified")
    )

    private..void(
        "Destroy",

        ktxTexture.p("This"),
        EXPLICIT_FUNCTION_ADDRESS
    )

    private..ktx_error_code_e(
        "GetImageOffset",

        ktxTexture.p("This"),
        ktx_uint32_t("level"),
        ktx_uint32_t("layer"),
        ktx_uint32_t("faceSlice"),
        Check(1)..ktx_size_t.p("pOffset"),
        EXPLICIT_FUNCTION_ADDRESS
    )

    private..ktx_size_t(
        "GetDataSizeUncompressed",

        ktxTexture.p("This"),
        EXPLICIT_FUNCTION_ADDRESS
    )

    private..ktx_size_t(
        "GetImageSize",

        ktxTexture.p("This"),
        ktx_uint32_t("level"),
        EXPLICIT_FUNCTION_ADDRESS
    )

    private..ktx_size_t(
        "GetLevelSize",

        ktxTexture.p("This"),
        ktx_uint32_t("level"),
        EXPLICIT_FUNCTION_ADDRESS
    )

    private..ktx_error_code_e(
        "IterateLevels",

        ktxTexture.p("This"),
        PFNKTXITERCB("iterCb"),
        nullable..opaque_p("userdata"),
        EXPLICIT_FUNCTION_ADDRESS
    )

    private..ktx_error_code_e(
        "IterateLoadLevelFaces",

        ktxTexture.p("This"),
        PFNKTXITERCB("iterCb"),
        nullable..opaque_p("userdata"),
        EXPLICIT_FUNCTION_ADDRESS
    )

    private..ktx_error_code_e(
        "LoadImageData",

        ktxTexture.p("This"),
        ktx_uint8_t.p("pBuffer"),
        AutoSize("pBuffer")..ktx_size_t("bufSize"),
        EXPLICIT_FUNCTION_ADDRESS
    )

    private..ktx_bool_t(
        "NeedsTranscoding",

        ktxTexture.p("This"),
        EXPLICIT_FUNCTION_ADDRESS
    )

    private..ktx_error_code_e(
        "SetImageFromMemory",

        ktxTexture.p("This"),
        ktx_uint32_t("level"),
        ktx_uint32_t("layer"),
        ktx_uint32_t("faceSlice"),
        ktx_uint8_t.const.p("src"),
        AutoSize("src")..ktx_size_t("srcSize"),
        EXPLICIT_FUNCTION_ADDRESS
    )

    private..ktx_error_code_e(
        "WriteToNamedFile",

        ktxTexture.p("This"),
        charUTF8.const.p.const("dstname"),
        EXPLICIT_FUNCTION_ADDRESS
    )

    private..ktx_error_code_e(
        "WriteToMemory",

        ktxTexture.p("This"),
        Check(1)..ktx_uint8_t.p.p("bytes"),
        Check(1)..ktx_size_t.p("size"),
        EXPLICIT_FUNCTION_ADDRESS
    )

    private..ktx_error_code_e(
        "WriteToStream",

        ktxTexture.p("This"),
        _ktxStream.p("dststr"),
        EXPLICIT_FUNCTION_ADDRESS
    )

    customMethod("""
    // --- [ vtbl macros ] ---

    public static void ktxTexture_Destroy(@NativeType("ktxTexture *") ktxTexture This) {
        ktxDestroy(This, This.vtbl().Destroy());
    }

    public static @NativeType("KTX_error_code") int ktxTexture_GetImageOffset(@NativeType("ktxTexture *") ktxTexture This, @NativeType("ktx_uint32_t") int level, @NativeType("ktx_uint32_t") int layer, @NativeType("ktx_uint32_t") int faceSlice, @NativeType("ktx_size_t *") PointerBuffer pOffset) {
        return ktxGetImageOffset(This, level, layer, faceSlice, pOffset, This.vtbl().GetImageOffset());
    }

    public static @NativeType("ktx_size_t") long ktxTexture_GetDataSizeUncompressed(@NativeType("ktxTexture *") ktxTexture This) {
        return ktxGetDataSizeUncompressed(This, This.vtbl().GetDataSizeUncompressed());
    }

    public static @NativeType("ktx_size_t") long ktxTexture_GetImageSize(@NativeType("ktxTexture *") ktxTexture This, @NativeType("ktx_uint32_t") int level) {
        return ktxGetImageSize(This, level, This.vtbl().GetImageSize());
    }

    public static @NativeType("ktx_size_t") long ktxTexture_GetLevelSize(@NativeType("ktxTexture *") ktxTexture This, @NativeType("ktx_uint32_t") int level) {
        return ktxGetLevelSize(This, level, This.vtbl().GetLevelSize());
    }

    public static @NativeType("KTX_error_code") int ktxTexture_IterateLevels(@NativeType("ktxTexture *") ktxTexture This, PFNKTXITERCB iterCb, @NativeType("void *") long userdata) {
        return ktxIterateLevels(This, iterCb, userdata, This.vtbl().IterateLevels());
    }

    public static @NativeType("KTX_error_code") int ktxTexture_IterateLoadLevelFaces(@NativeType("ktxTexture *") ktxTexture This, PFNKTXITERCB iterCb, @NativeType("void *") long userdata) {
        return ktxIterateLoadLevelFaces(This, iterCb, userdata, This.vtbl().IterateLoadLevelFaces());
    }

    public static @NativeType("KTX_error_code") int ktxTexture_LoadImageData(@NativeType("ktxTexture *") ktxTexture This, @NativeType("ktx_uint8_t *") ByteBuffer pBuffer) {
        return ktxLoadImageData(This, pBuffer, This.vtbl().LoadImageData());
    }

    public static @NativeType("ktx_bool_t") boolean ktxTexture_NeedsTranscoding(@NativeType("ktxTexture *") ktxTexture This) {
        return ktxNeedsTranscoding(This, This.vtbl().NeedsTranscoding());
    }

    public static @NativeType("KTX_error_code") int ktxTexture_SetImageFromMemory(@NativeType("ktxTexture *") ktxTexture This, @NativeType("ktx_uint32_t") int level, @NativeType("ktx_uint32_t") int layer, @NativeType("ktx_uint32_t") int faceSlice, @NativeType("ktx_uint8_t const *") ByteBuffer src) {
        return ktxSetImageFromMemory(This, level, layer, faceSlice, src, This.vtbl().SetImageFromMemory());
    }

    public static @NativeType("KTX_error_code") int ktxWriteToNamedFile(@NativeType("ktxTexture *") ktxTexture This, @NativeType("char const * const") ByteBuffer dstname) {
        return ktxWriteToNamedFile(This, dstname, This.vtbl().WriteToNamedFile());
    }

    public static @NativeType("KTX_error_code") int ktxWriteToNamedFile(@NativeType("ktxTexture *") ktxTexture This, @NativeType("char const * const") CharSequence dstname) {
        return ktxWriteToNamedFile(This, dstname, This.vtbl().WriteToNamedFile());
    }

    public static @NativeType("KTX_error_code") int ktxTexture_WriteToMemory(@NativeType("ktxTexture *") ktxTexture This, @NativeType("ktx_uint8_t **") PointerBuffer bytes, @NativeType("ktx_size_t *") PointerBuffer size) {
        return ktxWriteToMemory(This, bytes, size, This.vtbl().WriteToMemory());
    }

    public static @NativeType("KTX_error_code") int ktxTexture_WriteToStream(@NativeType("ktxTexture *") ktxTexture This, @NativeType("ktxStream *") long dststr) {
        return ktxWriteToStream(This, dststr, This.vtbl().WriteToStream());
    }""")

}
