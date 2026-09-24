/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package sdl.templates

import org.lwjgl.generator.*
import sdl.*

val SDL_pixels = "SDLPixels".nativeClassSDL("SDL_pixels") {
    javaImport("static org.lwjgl.sdl.SDLStdinc.*")

    ints(
        "ALPHA_OPAQUE".."255",
        "ALPHA_TRANSPARENT".."0"
    )

    floats(
        "ALPHA_OPAQUE_FLOAT"..1.0f,
        "ALPHA_TRANSPARENT_FLOAT"..0.0f
    )

    SDL_PixelType.values(
        "PIXELTYPE_UNKNOWN".."0",
        "PIXELTYPE_INDEX1",
        "PIXELTYPE_INDEX4",
        "PIXELTYPE_INDEX8",
        "PIXELTYPE_PACKED8",
        "PIXELTYPE_PACKED16",
        "PIXELTYPE_PACKED32",
        "PIXELTYPE_ARRAYU8",
        "PIXELTYPE_ARRAYU16",
        "PIXELTYPE_ARRAYU32",
        "PIXELTYPE_ARRAYF16",
        "PIXELTYPE_ARRAYF32",
        "PIXELTYPE_INDEX2"
    )

    SDL_BitmapOrder.values(
        "BITMAPORDER_NONE".."0",
        "BITMAPORDER_4321",
        "BITMAPORDER_1234"
    )

    SDL_PackedOrder.values(
        "PACKEDORDER_NONE".."0",
        "PACKEDORDER_XRGB",
        "PACKEDORDER_RGBX",
        "PACKEDORDER_ARGB",
        "PACKEDORDER_RGBA",
        "PACKEDORDER_XBGR",
        "PACKEDORDER_BGRX",
        "PACKEDORDER_ABGR",
        "PACKEDORDER_BGRA"
    )

    SDL_ArrayOrder.values(
        "ARRAYORDER_NONE".."0",
        "ARRAYORDER_RGB",
        "ARRAYORDER_RGBA",
        "ARRAYORDER_ARGB",
        "ARRAYORDER_BGR",
        "ARRAYORDER_BGRA",
        "ARRAYORDER_ABGR"
    )

    SDL_PackedLayout.values(
        "PACKEDLAYOUT_NONE".."0",
        "PACKEDLAYOUT_332",
        "PACKEDLAYOUT_4444",
        "PACKEDLAYOUT_1555",
        "PACKEDLAYOUT_5551",
        "PACKEDLAYOUT_565",
        "PACKEDLAYOUT_8888",
        "PACKEDLAYOUT_2101010",
        "PACKEDLAYOUT_1010102"
    )

    SDL_PixelFormat.values(
        "PIXELFORMAT_UNKNOWN".."0",
        "PIXELFORMAT_INDEX1LSB".."0x11100100",
        "PIXELFORMAT_INDEX1MSB".."0x11200100",
        "PIXELFORMAT_INDEX2LSB".."0x1c100200",
        "PIXELFORMAT_INDEX2MSB".."0x1c200200",
        "PIXELFORMAT_INDEX4LSB".."0x12100400",
        "PIXELFORMAT_INDEX4MSB".."0x12200400",
        "PIXELFORMAT_INDEX8".."0x13000801",
        "PIXELFORMAT_RGB332".."0x14110801",
        "PIXELFORMAT_XRGB4444".."0x15120c02",
        "PIXELFORMAT_XBGR4444".."0x15520c02",
        "PIXELFORMAT_XRGB1555".."0x15130f02",
        "PIXELFORMAT_XBGR1555".."0x15530f02",
        "PIXELFORMAT_ARGB4444".."0x15321002",
        "PIXELFORMAT_RGBA4444".."0x15421002",
        "PIXELFORMAT_ABGR4444".."0x15721002",
        "PIXELFORMAT_BGRA4444".."0x15821002",
        "PIXELFORMAT_ARGB1555".."0x15331002",
        "PIXELFORMAT_RGBA5551".."0x15441002",
        "PIXELFORMAT_ABGR1555".."0x15731002",
        "PIXELFORMAT_BGRA5551".."0x15841002",
        "PIXELFORMAT_RGB565".."0x15151002",
        "PIXELFORMAT_BGR565".."0x15551002",
        "PIXELFORMAT_RGB24".."0x17101803",
        "PIXELFORMAT_BGR24".."0x17401803",
        "PIXELFORMAT_XRGB8888".."0x16161804",
        "PIXELFORMAT_RGBX8888".."0x16261804",
        "PIXELFORMAT_XBGR8888".."0x16561804",
        "PIXELFORMAT_BGRX8888".."0x16661804",
        "PIXELFORMAT_ARGB8888".."0x16362004",
        "PIXELFORMAT_RGBA8888".."0x16462004",
        "PIXELFORMAT_ABGR8888".."0x16762004",
        "PIXELFORMAT_BGRA8888".."0x16862004",
        "PIXELFORMAT_XRGB2101010".."0x16172004",
        "PIXELFORMAT_XBGR2101010".."0x16572004",
        "PIXELFORMAT_ARGB2101010".."0x16372004",
        "PIXELFORMAT_ABGR2101010".."0x16772004",
        "PIXELFORMAT_RGB48".."0x18103006",
        "PIXELFORMAT_BGR48".."0x18403006",
        "PIXELFORMAT_RGBA64".."0x18204008",
        "PIXELFORMAT_ARGB64".."0x18304008",
        "PIXELFORMAT_BGRA64".."0x18504008",
        "PIXELFORMAT_ABGR64".."0x18604008",
        "PIXELFORMAT_RGB48_FLOAT".."0x1a103006",
        "PIXELFORMAT_BGR48_FLOAT".."0x1a403006",
        "PIXELFORMAT_RGBA64_FLOAT".."0x1a204008",
        "PIXELFORMAT_ARGB64_FLOAT".."0x1a304008",
        "PIXELFORMAT_BGRA64_FLOAT".."0x1a504008",
        "PIXELFORMAT_ABGR64_FLOAT".."0x1a604008",
        "PIXELFORMAT_RGB96_FLOAT".."0x1b10600c",
        "PIXELFORMAT_BGR96_FLOAT".."0x1b40600c",
        "PIXELFORMAT_RGBA128_FLOAT".."0x1b208010",
        "PIXELFORMAT_ARGB128_FLOAT".."0x1b308010",
        "PIXELFORMAT_BGRA128_FLOAT".."0x1b508010",
        "PIXELFORMAT_ABGR128_FLOAT".."0x1b608010",
        "PIXELFORMAT_YV12".."0x32315659",
        "PIXELFORMAT_IYUV".."0x56555949",
        "PIXELFORMAT_YUY2".."0x32595559",
        "PIXELFORMAT_UYVY".."0x59565955",
        "PIXELFORMAT_YVYU".."0x55595659",
        "PIXELFORMAT_NV12".."0x3231564e",
        "PIXELFORMAT_NV21".."0x3132564e",
        "PIXELFORMAT_P010".."0x30313050",
        "PIXELFORMAT_EXTERNAL_OES".."0x2053454f",
        "PIXELFORMAT_MJPG".."0x47504a4d",
        "PIXELFORMAT_RGBA32".."ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN ? SDL_PIXELFORMAT_ABGR8888 : SDL_PIXELFORMAT_RGBA8888",
        "PIXELFORMAT_ARGB32".."ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN ? SDL_PIXELFORMAT_BGRA8888 : SDL_PIXELFORMAT_ARGB8888",
        "PIXELFORMAT_BGRA32".."ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN ? SDL_PIXELFORMAT_ARGB8888 : SDL_PIXELFORMAT_BGRA8888",
        "PIXELFORMAT_ABGR32".."ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN ? SDL_PIXELFORMAT_RGBA8888 : SDL_PIXELFORMAT_ABGR8888",
        "PIXELFORMAT_RGBX32".."ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN ? SDL_PIXELFORMAT_XBGR8888 : SDL_PIXELFORMAT_RGBX8888",
        "PIXELFORMAT_XRGB32".."ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN ? SDL_PIXELFORMAT_BGRX8888 : SDL_PIXELFORMAT_XRGB8888",
        "PIXELFORMAT_BGRX32".."ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN ? SDL_PIXELFORMAT_XRGB8888 : SDL_PIXELFORMAT_BGRX8888",
        "PIXELFORMAT_XBGR32".."ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN ? SDL_PIXELFORMAT_RGBX8888 : SDL_PIXELFORMAT_XBGR8888",
    )

    SDL_ColorType.values(
        "COLOR_TYPE_UNKNOWN".."0",
        "COLOR_TYPE_RGB",
        "COLOR_TYPE_YCBCR"
    )

    SDL_ColorRange.values(
        "COLOR_RANGE_UNKNOWN".."0",
        "COLOR_RANGE_LIMITED",
        "COLOR_RANGE_FULL"
    )

    SDL_ColorPrimaries.values(
        "COLOR_PRIMARIES_UNKNOWN".."0",
        "COLOR_PRIMARIES_BT709",
        "COLOR_PRIMARIES_UNSPECIFIED",
        "COLOR_PRIMARIES_BT470M".."4",
        "COLOR_PRIMARIES_BT470BG",
        "COLOR_PRIMARIES_BT601",
        "COLOR_PRIMARIES_SMPTE240",
        "COLOR_PRIMARIES_GENERIC_FILM",
        "COLOR_PRIMARIES_BT2020",
        "COLOR_PRIMARIES_XYZ",
        "COLOR_PRIMARIES_SMPTE431",
        "COLOR_PRIMARIES_SMPTE432",
        "COLOR_PRIMARIES_EBU3213".."22",
        "COLOR_PRIMARIES_CUSTOM".."31"
    )

    SDL_TransferCharacteristics.values(
        "TRANSFER_CHARACTERISTICS_UNKNOWN".."0",
        "TRANSFER_CHARACTERISTICS_BT709",
        "TRANSFER_CHARACTERISTICS_UNSPECIFIED",
        "TRANSFER_CHARACTERISTICS_GAMMA22".."4",
        "TRANSFER_CHARACTERISTICS_GAMMA28",
        "TRANSFER_CHARACTERISTICS_BT601",
        "TRANSFER_CHARACTERISTICS_SMPTE240",
        "TRANSFER_CHARACTERISTICS_LINEAR",
        "TRANSFER_CHARACTERISTICS_LOG100",
        "TRANSFER_CHARACTERISTICS_LOG100_SQRT10",
        "TRANSFER_CHARACTERISTICS_IEC61966",
        "TRANSFER_CHARACTERISTICS_BT1361",
        "TRANSFER_CHARACTERISTICS_SRGB",
        "TRANSFER_CHARACTERISTICS_BT2020_10BIT",
        "TRANSFER_CHARACTERISTICS_BT2020_12BIT",
        "TRANSFER_CHARACTERISTICS_PQ",
        "TRANSFER_CHARACTERISTICS_SMPTE428",
        "TRANSFER_CHARACTERISTICS_HLG",
        "TRANSFER_CHARACTERISTICS_CUSTOM".."31"
    )

    SDL_MatrixCoefficients.values(
        "MATRIX_COEFFICIENTS_IDENTITY".."0",
        "MATRIX_COEFFICIENTS_BT709",
        "MATRIX_COEFFICIENTS_UNSPECIFIED",
        "MATRIX_COEFFICIENTS_FCC".."4",
        "MATRIX_COEFFICIENTS_BT470BG",
        "MATRIX_COEFFICIENTS_BT601",
        "MATRIX_COEFFICIENTS_SMPTE240",
        "MATRIX_COEFFICIENTS_YCGCO",
        "MATRIX_COEFFICIENTS_BT2020_NCL",
        "MATRIX_COEFFICIENTS_BT2020_CL",
        "MATRIX_COEFFICIENTS_SMPTE2085",
        "MATRIX_COEFFICIENTS_CHROMA_DERIVED_NCL",
        "MATRIX_COEFFICIENTS_CHROMA_DERIVED_CL",
        "MATRIX_COEFFICIENTS_ICTCP",
        "MATRIX_COEFFICIENTS_CUSTOM".."31"
    )

    SDL_ChromaLocation.values(
        "CHROMA_LOCATION_NONE".."0",
        "CHROMA_LOCATION_LEFT",
        "CHROMA_LOCATION_CENTER",
        "CHROMA_LOCATION_TOPLEFT"
    )

    SDL_Colorspace.values(
        "COLORSPACE_UNKNOWN".."0",
        "COLORSPACE_SRGB".."0x120005a0",
        "COLORSPACE_SRGB_LINEAR".."0x12000500",
        "COLORSPACE_HDR10".."0x12002600",
        "COLORSPACE_JPEG".."0x220004c6",
        "COLORSPACE_BT601_LIMITED".."0x211018c6",
        "COLORSPACE_BT601_FULL".."0x221018c6",
        "COLORSPACE_BT709_LIMITED".."0x21100421",
        "COLORSPACE_BT709_FULL".."0x22100421",
        "COLORSPACE_BT2020_LIMITED".."0x21102609",
        "COLORSPACE_BT2020_FULL".."0x22102609",
        "COLORSPACE_RGB_DEFAULT".."SDL_COLORSPACE_SRGB",
        "COLORSPACE_YUV_DEFAULT".."SDL_COLORSPACE_BT601_LIMITED"
    )

    charASCII.const.p(
        "GetPixelFormatName",

        SDL_PixelFormat("format")
    )

    bool(
        "GetMasksForPixelFormat",

        SDL_PixelFormat("format"),
        Check(1)..int.p("bpp"),
        Check(1)..Uint32.p("Rmask"),
        Check(1)..Uint32.p("Gmask"),
        Check(1)..Uint32.p("Bmask"),
        Check(1)..Uint32.p("Amask")
    )

    SDL_PixelFormat(
        "GetPixelFormatForMasks",

        int("bpp"),
        Uint32("Rmask"),
        Uint32("Gmask"),
        Uint32("Bmask"),
        Uint32("Amask")
    )

    SDL_PixelFormatDetails.const.p(
        "GetPixelFormatDetails",

        SDL_PixelFormat("format")
    )

    SDL_Palette.p(
        "CreatePalette",

        int("ncolors")
    )

    bool(
        "SetPaletteColors",

        SDL_Palette.p("palette"),
        SDL_Color.const.p("colors"),
        int("firstcolor"),
        AutoSize("colors")..int("ncolors")
    )

    void(
        "DestroyPalette",

        SDL_Palette.p("palette")
    )

    Uint32(
        "MapRGB",

        SDL_PixelFormatDetails.const.p("format"),
        nullable..SDL_Palette.const.p("palette"),
        Uint8("r"),
        Uint8("g"),
        Uint8("b")
    )

    Uint32(
        "MapRGBA",

        SDL_PixelFormatDetails.const.p("format"),
        nullable..SDL_Palette.const.p("palette"),
        Uint8("r"),
        Uint8("g"),
        Uint8("b"),
        Uint8("a")
    )

    void(
        "GetRGB",

        Uint32("pixel"),
        SDL_PixelFormatDetails.const.p("format"),
        nullable..SDL_Palette.const.p("palette"),
        Check(1)..nullable..Uint8.p("r"),
        Check(1)..nullable..Uint8.p("g"),
        Check(1)..nullable..Uint8.p("b")
    )

    void(
        "GetRGBA",

        Uint32("pixel"),
        SDL_PixelFormatDetails.const.p("format"),
        nullable..SDL_Palette.const.p("palette"),
        Check(1)..nullable..Uint8.p("r"),
        Check(1)..nullable..Uint8.p("g"),
        Check(1)..nullable..Uint8.p("b"),
        Check(1)..nullable..Uint8.p("a")
    )

    macro(expression = "SDL_FOURCC(A, B, C, D)")..uint32_t(
        "DEFINE_PIXELFOURCC",

        uint8_t("A"),
        uint8_t("B"),
        uint8_t("C"),
        uint8_t("D")
    )

    macro(expression = "(1 << 28) | (type << 24) | (order << 20) | (layout << 16) | ((bits & 0xFF) << 8) | ((bytes & 0xFF) << 0)")..SDL_PixelFormat(
        "DEFINE_PIXELFORMAT",

        SDL_PixelType("type"),
        SDL_BitmapOrder("order"),
        SDL_PackedLayout("layout"),
        uint32_t("bits"),
        uint32_t("bytes")
    )

    macro(expression = "(format >> 28) & 0x0F")..uint32_t(
        "PIXELFLAG",

        SDL_PixelFormat("format")
    )
    macro(expression = "(format >> 24) & 0x0F")..SDL_PixelType(
        "PIXELTYPE",

        SDL_PixelFormat("format")
    )
    macro(expression = "(format >> 20) & 0x0F")..SDL_BitmapOrder(
        "PIXELORDER",

        SDL_PixelFormat("format")
    )
    macro(expression = "(format >> 16) & 0x0F")..SDL_PackedLayout(
        "PIXELLAYOUT",

        SDL_PixelFormat("format")
    )
    macro(expression = "SDL_ISPIXELFORMAT_FOURCC(format) ? 0 : ((format >> 8) & 0xFF)")..uint32_t(
        "BITSPERPIXEL",

        SDL_PixelFormat("format")
    )
    macro(expression = """SDL_ISPIXELFORMAT_FOURCC(format) ?
            (
                (format == SDL_PIXELFORMAT_YUY2) ||
                (format == SDL_PIXELFORMAT_UYVY) ||
                (format == SDL_PIXELFORMAT_YVYU) ||
                (format == SDL_PIXELFORMAT_P010) ? 2 : 1
            ) : ((format >> 0) & 0xFF)"""
    )..uint32_t(
        "BYTESPERPIXEL",

        SDL_PixelFormat("format")
    )

    macro(expression = """!SDL_ISPIXELFORMAT_FOURCC(format) &&
               (
                   SDL_PIXELTYPE(format) == SDL_PIXELTYPE_INDEX1 ||
                   SDL_PIXELTYPE(format) == SDL_PIXELTYPE_INDEX2 ||
                   SDL_PIXELTYPE(format) == SDL_PIXELTYPE_INDEX4 ||
                   SDL_PIXELTYPE(format) == SDL_PIXELTYPE_INDEX8
               )"""
    )..bool(
        "SDL_ISPIXELFORMAT_INDEXED",
        SDL_PixelFormat("format"),
        noPrefix = true
    )
    macro(expression = """!SDL_ISPIXELFORMAT_FOURCC(format) &&
               (
                   SDL_PIXELTYPE(format) == SDL_PIXELTYPE_PACKED8 ||
                   SDL_PIXELTYPE(format) == SDL_PIXELTYPE_PACKED16 ||
                   SDL_PIXELTYPE(format) == SDL_PIXELTYPE_PACKED32
               )"""
    )..bool(
        "SDL_ISPIXELFORMAT_PACKED",
        SDL_PixelFormat("format"),
        noPrefix = true
    )
    macro(expression = """!SDL_ISPIXELFORMAT_FOURCC(format) &&
               (
                   SDL_PIXELTYPE(format) == SDL_PIXELTYPE_ARRAYU8 ||
                   SDL_PIXELTYPE(format) == SDL_PIXELTYPE_ARRAYU16 ||
                   SDL_PIXELTYPE(format) == SDL_PIXELTYPE_ARRAYU32 ||
                   SDL_PIXELTYPE(format) == SDL_PIXELTYPE_ARRAYF16 ||
                   SDL_PIXELTYPE(format) == SDL_PIXELTYPE_ARRAYF32
               )"""
    )..bool(
        "ISPIXELFORMAT_ARRAY",

        SDL_PixelFormat("format")
    )
    macro(expression = """!SDL_ISPIXELFORMAT_FOURCC(format) &&
               SDL_PIXELTYPE(format) == SDL_PIXELTYPE_PACKED32 &&
               SDL_PIXELLAYOUT(format) == SDL_PACKEDLAYOUT_2101010"""
    )..bool(
        "ISPIXELFORMAT_10BIT",

        SDL_PixelFormat("format")
    )
    macro(expression = """!SDL_ISPIXELFORMAT_FOURCC(format) &&
               (
                   SDL_PIXELTYPE(format) == SDL_PIXELTYPE_ARRAYF16 ||
                   SDL_PIXELTYPE(format) == SDL_PIXELTYPE_ARRAYF32
               )"""
    )..bool(
        "ISPIXELFORMAT_FLOAT",

        SDL_PixelFormat("format")
    )
    macro(expression = """SDL_ISPIXELFORMAT_PACKED(format) &&
               (
                   SDL_PIXELORDER(format) == SDL_PACKEDORDER_ARGB ||
                   SDL_PIXELORDER(format) == SDL_PACKEDORDER_RGBA ||
                   SDL_PIXELORDER(format) == SDL_PACKEDORDER_ABGR ||
                   SDL_PIXELORDER(format) == SDL_PACKEDORDER_BGRA
               ) ||
               SDL_ISPIXELFORMAT_ARRAY(format) &&
                (
                    SDL_PIXELORDER(format) == SDL_ARRAYORDER_ARGB ||
                    SDL_PIXELORDER(format) == SDL_ARRAYORDER_RGBA ||
                    SDL_PIXELORDER(format) == SDL_ARRAYORDER_ABGR ||
                    SDL_PIXELORDER(format) == SDL_ARRAYORDER_BGRA
                )"""
    )..bool(
        "ISPIXELFORMAT_ALPHA",

        SDL_PixelFormat("format")
    )
    macro(expression = "format != 0 && SDL_PIXELFLAG(format) != 1")..bool(
        "ISPIXELFORMAT_FOURCC",

        SDL_PixelFormat("format")
    )

    macro(expression = "(type << 28) | (range << 24) | (chroma << 20) | (primaries << 10) | (transfer << 5) | (matrix << 0)")..SDL_Colorspace(
        "DEFINE_COLORSPACE",

        SDL_ColorType("type"),
        SDL_ColorRange("range"),
        SDL_ColorPrimaries("primaries"),
        SDL_TransferCharacteristics("transfer"),
        SDL_MatrixCoefficients("matrix"),
        SDL_ChromaLocation("chroma")
    )

    macro(expression = "(cspace >> 28) & 0x0F")..SDL_ColorType("COLORSPACETYPE", SDL_Colorspace("cspace"))
    macro(expression = "(cspace >> 24) & 0x0F")..SDL_ColorRange("COLORSPACERANGE", SDL_Colorspace("cspace"))
    macro(expression = "(cspace >> 20) & 0x0F")..SDL_ChromaLocation("COLORSPACECHROMA", SDL_Colorspace("cspace"))
    macro(expression = "(cspace >> 10) & 0x1F")..SDL_ColorPrimaries("COLORSPACEPRIMARIES", SDL_Colorspace("cspace"))
    macro(expression = "(cspace >> 5) & 0x1F")..SDL_TransferCharacteristics("COLORSPACETRANSFER", SDL_Colorspace("cspace"))
    macro(expression = "cspace & 0x1F")..SDL_MatrixCoefficients("COLORSPACEMATRIX", SDL_Colorspace("cspace"))

    macro(expression = "SDL_COLORSPACEMATRIX(cspace) == SDL_MATRIX_COEFFICIENTS_BT601 || SDL_COLORSPACEMATRIX(cspace) == SDL_MATRIX_COEFFICIENTS_BT470BG")..bool(
        "ISCOLORSPACE_MATRIX_BT601",

        SDL_Colorspace("cspace")
    )
    macro(expression = "SDL_COLORSPACEMATRIX(cspace) == SDL_MATRIX_COEFFICIENTS_BT709")..bool(
        "ISCOLORSPACE_MATRIX_BT709",

        SDL_Colorspace("cspace")
    )
    macro(expression = "SDL_COLORSPACEMATRIX(cspace) == SDL_MATRIX_COEFFICIENTS_BT2020_NCL")..bool(
        "ISCOLORSPACE_MATRIX_BT2020_NCL",

        SDL_Colorspace("cspace")
    )
    macro(expression = "SDL_COLORSPACERANGE(cspace) != SDL_COLOR_RANGE_FULL")..bool(
        "ISCOLORSPACE_LIMITED_RANGE",

        SDL_Colorspace("cspace")
    )
    macro(expression = "SDL_COLORSPACERANGE(cspace) == SDL_COLOR_RANGE_FULL")..bool(
        "ISCOLORSPACE_FULL_RANGE",

        SDL_Colorspace("cspace")
    )
}
