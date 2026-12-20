/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package freetype.templates

import org.lwjgl.generator.*
import freetype.*

val freetype = "FreeType".nativeClass(Module.FREETYPE, prefix = "FT", prefixMethod = "FT_", binding = FREETYPE_BINDING) {
    // freetype.h

    customMethod("""
    public static int FT_ENC_TAG(int a, int b, int c, int d) {
        return ((a & 0xFF) << 24) | ((b & 0xFF) << 16) | ((c & 0xFF) << 8) | (d & 0xFF);
    }
    """)

    FT_Encoding.values(
        "ENCODING_NONE".."FT_ENC_TAG( 0, 0, 0, 0 )",
        "ENCODING_MS_SYMBOL".."FT_ENC_TAG( 's', 'y', 'm', 'b' )",
        "ENCODING_UNICODE".."FT_ENC_TAG( 'u', 'n', 'i', 'c' )",
        "ENCODING_SJIS".."FT_ENC_TAG( 's', 'j', 'i', 's' )",
        "ENCODING_PRC".."FT_ENC_TAG( 'g', 'b', ' ', ' ' )",
        "ENCODING_BIG5".."FT_ENC_TAG( 'b', 'i', 'g', '5' )",
        "ENCODING_WANSUNG".."FT_ENC_TAG( 'w', 'a', 'n', 's' )",
        "ENCODING_JOHAB".."FT_ENC_TAG( 'j', 'o', 'h', 'a' )",
        "ENCODING_GB2312".."FT_ENCODING_PRC",
        "ENCODING_MS_SJIS".."FT_ENCODING_SJIS",
        "ENCODING_MS_GB2312".."FT_ENCODING_PRC",
        "ENCODING_MS_BIG5".."FT_ENCODING_BIG5",
        "ENCODING_MS_WANSUNG".."FT_ENCODING_WANSUNG",
        "ENCODING_MS_JOHAB".."FT_ENCODING_JOHAB",
        "ENCODING_ADOBE_STANDARD".."FT_ENC_TAG( 'A', 'D', 'O', 'B' )",
        "ENCODING_ADOBE_EXPERT".."FT_ENC_TAG( 'A', 'D', 'B', 'E' )",
        "ENCODING_ADOBE_CUSTOM".."FT_ENC_TAG( 'A', 'D', 'B', 'C' )",
        "ENCODING_ADOBE_LATIN_1".."FT_ENC_TAG( 'l', 'a', 't', '1' )",
        "ENCODING_OLD_LATIN_2".."FT_ENC_TAG( 'l', 'a', 't', '2' )",
        "ENCODING_APPLE_ROMAN".."FT_ENC_TAG( 'a', 'r', 'm', 'n' )"
    )

    ints(
        "FACE_FLAG_SCALABLE".."1 <<  0",
        "FACE_FLAG_FIXED_SIZES".."1 <<  1",
        "FACE_FLAG_FIXED_WIDTH".."1 <<  2",
        "FACE_FLAG_SFNT".."1 <<  3",
        "FACE_FLAG_HORIZONTAL".."1 <<  4",
        "FACE_FLAG_VERTICAL".."1 <<  5",
        "FACE_FLAG_KERNING".."1 <<  6",
        "FACE_FLAG_FAST_GLYPHS".."1 <<  7",
        "FACE_FLAG_MULTIPLE_MASTERS".."1 <<  8",
        "FACE_FLAG_GLYPH_NAMES".."1 <<  9",
        "FACE_FLAG_EXTERNAL_STREAM".."1 << 10",
        "FACE_FLAG_HINTER".."1 << 11",
        "FACE_FLAG_CID_KEYED".."1 << 12",
        "FACE_FLAG_TRICKY".."1 << 13",
        "FACE_FLAG_COLOR".."1 << 14",
        "FACE_FLAG_VARIATION".."1 << 15",
        "FACE_FLAG_SVG".."1 << 16",
        "FACE_FLAG_SBIX".."1 << 17",
        "FACE_FLAG_SBIX_OVERLAY".."1 << 18"
    )

    customMethod("""
    public static boolean FT_HAS_HORIZONTAL(FT_Face face) {
        return (face.face_flags() & FT_FACE_FLAG_HORIZONTAL) != 0;
    }

    public static boolean FT_HAS_VERTICAL(FT_Face face) {
        return (face.face_flags() & FT_FACE_FLAG_VERTICAL) != 0;
    }

    public static boolean FT_HAS_KERNING(FT_Face face) {
        return (face.face_flags() & FT_FACE_FLAG_KERNING) != 0;
    }

    public static boolean FT_IS_SCALABLE(FT_Face face) {
        return (face.face_flags() & FT_FACE_FLAG_SCALABLE) != 0;
    }

    public static boolean FT_IS_SFNT(FT_Face face) {
        return (face.face_flags() & FT_FACE_FLAG_SFNT) != 0;
    }

    public static boolean FT_IS_FIXED_WIDTH(FT_Face face) {
        return (face.face_flags() & FT_FACE_FLAG_FIXED_WIDTH) != 0;
    }

    public static boolean FT_HAS_FIXED_SIZES(FT_Face face) {
        return (face.face_flags() & FT_FACE_FLAG_FIXED_SIZES) != 0;
    }

    public static boolean FT_HAS_GLYPH_NAMES(FT_Face face) {
        return (face.face_flags() & FT_FACE_FLAG_GLYPH_NAMES) != 0;
    }

    public static boolean FT_HAS_MULTIPLE_MASTERS(FT_Face face) {
        return (face.face_flags() & FT_FACE_FLAG_MULTIPLE_MASTERS) != 0;
    }

    public static boolean FT_IS_NAMED_INSTANCE(FT_Face face) {
        return (face.face_index() & 0x7FFF0000) != 0;
    }

    public static boolean FT_IS_VARIATION(FT_Face face) {
        return (face.face_flags() & FT_FACE_FLAG_VARIATION) != 0;
    }

    public static boolean FT_IS_CID_KEYED(FT_Face face) {
        return (face.face_flags() & FT_FACE_FLAG_CID_KEYED) != 0;
    }

    public static boolean FT_IS_TRICKY(FT_Face face) {
        return (face.face_flags() & FT_FACE_FLAG_TRICKY) != 0;
    }

    public static boolean FT_HAS_COLOR(FT_Face face) {
        return (face.face_flags() & FT_FACE_FLAG_COLOR) != 0;
    }

    public static boolean FT_HAS_SVG(FT_Face face) {
        return (face.face_flags() & FT_FACE_FLAG_SVG) != 0;
    }

    public static boolean FT_HAS_SBIX(FT_Face face) {
        return (face.face_flags() & FT_FACE_FLAG_SBIX) != 0;
    }

    public static boolean FT_HAS_SBIX_OVERLAY(FT_Face face) {
        return (face.face_flags() & FT_FACE_FLAG_SBIX_OVERLAY) != 0;
    }
    """)

    ints(
        "STYLE_FLAG_ITALIC".."1 <<  0",
        "STYLE_FLAG_BOLD".."1 <<  1"
    )

    FT_Error(
        "Init_FreeType",

        Check(1)..FT_Library.p("alibrary")
    )

    FT_Error(
        "Done_FreeType",

        FT_Library("library")
    )

    ints(
        "OPEN_MEMORY".."0x1",
        "OPEN_STREAM".."0x2",
        "OPEN_PATHNAME".."0x4",
        "OPEN_DRIVER".."0x8",
        "OPEN_PARAMS".."0x10"
    )

    FT_Error(
        "New_Face",

        FT_Library("library"),
        charUTF8.const.p("filepathname"),
        FT_Long("face_index"),
        Check(1)..FT_Face.p("aface")
    )

    FT_Error(
        "New_Memory_Face",

        FT_Library("library"),
        FT_Byte.const.p("file_base"),
        AutoSize("file_base")..FT_Long("file_size"),
        FT_Long("face_index"),
        Check(1)..FT_Face.p("aface")
    )

    FT_Error(
        "Open_Face",

        FT_Library("library"),
        FT_Open_Args.const.p("args"),
        FT_Long("face_index"),
        Check(1)..FT_Face.p("aface")
    )

    FT_Error(
        "Attach_File",

        FT_Face("face"),
        charUTF8.const.p("filepathname")
    )

    FT_Error(
        "Attach_Stream",

        FT_Face("face"),
        FT_Open_Args.const.p("parameters")
    )

    FT_Error(
        "Reference_Face",

        FT_Face("face")
    )

    FT_Error(
        "Done_Face",

        FT_Face("face")
    )

    FT_Error(
        "Select_Size",

        FT_Face("face"),
        FT_Int("strike_index")
    )

    FT_Size_Request_Type.values(
        "SIZE_REQUEST_TYPE_NOMINAL".."0",
        "SIZE_REQUEST_TYPE_REAL_DIM",
        "SIZE_REQUEST_TYPE_BBOX",
        "SIZE_REQUEST_TYPE_CELL",
        "SIZE_REQUEST_TYPE_SCALES",
        "SIZE_REQUEST_TYPE_MAX"
    )

    FT_Error(
        "Request_Size",

        FT_Face("face"),
        FT_Size_Request("req")
    )

    FT_Error(
        "Set_Char_Size",

        FT_Face("face"),
        FT_F26Dot6("char_width"),
        FT_F26Dot6("char_height"),
        FT_UInt("horz_resolution"),
        FT_UInt("vert_resolution")
    )

    FT_Error(
        "Set_Pixel_Sizes",

        FT_Face("face"),
        FT_UInt("pixel_width"),
        FT_UInt("pixel_height")
    )

    FT_Error(
        "Load_Glyph",

        FT_Face("face"),
        FT_UInt("glyph_index"),
        FT_Int32("load_flags")
    )

    FT_Error(
        "Load_Char",

        FT_Face("face"),
        FT_ULong("char_code"),
        FT_Int32("load_flags")
    )

    ints(
        "LOAD_DEFAULT".."0x0",
        "LOAD_NO_SCALE".."1 << 0",
        "LOAD_NO_HINTING".."1 << 1",
        "LOAD_RENDER".."1 << 2",
        "LOAD_NO_BITMAP".."1 << 3",
        "LOAD_VERTICAL_LAYOUT".."1 << 4",
        "LOAD_FORCE_AUTOHINT".."1 << 5",
        "LOAD_CROP_BITMAP".."1 << 6",
        "LOAD_PEDANTIC".."1 << 7",
        "LOAD_IGNORE_GLOBAL_ADVANCE_WIDTH".."1 << 9",
        "LOAD_NO_RECURSE".."1 << 10",
        "LOAD_IGNORE_TRANSFORM".."1 << 11",
        "LOAD_MONOCHROME".."1 << 12",
        "LOAD_LINEAR_DESIGN".."1 << 13",
        "LOAD_SBITS_ONLY".."1 << 14",
        "LOAD_NO_AUTOHINT".."1 << 15",
        "LOAD_COLOR".."1 << 20",
        "LOAD_COMPUTE_METRICS".."1 << 21",
        "LOAD_BITMAP_METRICS_ONLY".."1 << 22",
        "LOAD_NO_SVG".."1 << 24",
        "LOAD_ADVANCE_ONLY".."1 << 8",
        "LOAD_SVG_ONLY".."1 << 23",
    )

    customMethod("""
    private static int FT_LOAD_TARGET_(int x) {
        return (x & 15) << 16;
    }

    public static int FT_LOAD_TARGET_MODE(int x) {
        return (x >> 16) & 15;
    }
    """)

    FT_Render_Mode.values(
        "RENDER_MODE_NORMAL".."0",
        "RENDER_MODE_LIGHT",
        "RENDER_MODE_MONO",
        "RENDER_MODE_LCD",
        "RENDER_MODE_LCD_V",
        "RENDER_MODE_SDF",
        "RENDER_MODE_MAX"
    )

    ints(
        "LOAD_TARGET_NORMAL".."FT_LOAD_TARGET_( FT_RENDER_MODE_NORMAL )",
        "LOAD_TARGET_LIGHT".."FT_LOAD_TARGET_( FT_RENDER_MODE_LIGHT )",
        "LOAD_TARGET_MONO".."FT_LOAD_TARGET_( FT_RENDER_MODE_MONO )",
        "LOAD_TARGET_LCD".."FT_LOAD_TARGET_( FT_RENDER_MODE_LCD )",
        "LOAD_TARGET_LCD_V".."FT_LOAD_TARGET_( FT_RENDER_MODE_LCD_V )",
    )

    void(
        "Set_Transform",

        FT_Face("face"),
        nullable..FT_Matrix.p("matrix"),
        nullable..FT_Vector.p("delta")
    )

    void(
        "Get_Transform",

        FT_Face("face"),
        nullable..FT_Matrix.p("matrix"),
        nullable..FT_Vector.p("delta")
    )

    FT_Error(
        "Render_Glyph",

        FT_GlyphSlot("slot"),
        FT_Render_Mode("render_mode")
    )

    FT_Kerning_Mode.values(
        "KERNING_DEFAULT".."0",
        "KERNING_UNFITTED",
        "KERNING_UNSCALED"
    )

    FT_Error(
        "Get_Kerning",

        FT_Face("face"),
        FT_UInt("left_glyph"),
        FT_UInt("right_glyph"),
        FT_UInt("kern_mode"),
        FT_Vector.p("akerning")
    )

    FT_Error(
        "Get_Track_Kerning",

        FT_Face("face"),
        FT_Fixed("point_size"),
        FT_Int("degree"),
        Check(1)..FT_Fixed.p("akerning")
    )

    FT_Error(
        "Select_Charmap",

        FT_Face("face"),
        FT_Encoding("encoding")
    )

    FT_Error(
        "Set_Charmap",

        FT_Face("face"),
        FT_CharMap("charmap")
    )

    FT_Int(
        "Get_Charmap_Index",

        FT_CharMap("charmap")
    )

    FT_UInt(
        "Get_Char_Index",

        FT_Face("face"),
        FT_ULong("charcode")
    )

    FT_ULong(
        "Get_First_Char",

        FT_Face("face"),
        Check(1)..FT_UInt.p("agindex")
    )

    FT_ULong(
        "Get_Next_Char",

        FT_Face("face"),
        FT_ULong("char_code"),
        Check(1)..FT_UInt.p("agindex")
    )

    FT_Error(
        "Face_Properties",

        FT_Face("face"),
        AutoSize("properties")..FT_UInt("num_properties"),
        FT_Parameter.p("properties")
    )

    FT_UInt(
        "Get_Name_Index",

        FT_Face("face"),
        FT_String.const.p("glyph_name")
    )

    FT_Error(
        "Get_Glyph_Name",

        FT_Face("face"),
        FT_UInt("glyph_index"),
        FT_Pointer("buffer"),
        AutoSize("buffer")..FT_UInt("buffer_max")
    )

    charASCII.const.p(
        "Get_Postscript_Name",

        FT_Face("face")
    )

    ints(
        "SUBGLYPH_FLAG_ARGS_ARE_WORDS".."1",
        "SUBGLYPH_FLAG_ARGS_ARE_XY_VALUES".."2",
        "SUBGLYPH_FLAG_ROUND_XY_TO_GRID".."4",
        "SUBGLYPH_FLAG_SCALE".."8",
        "SUBGLYPH_FLAG_XY_SCALE".."0x40",
        "SUBGLYPH_FLAG_2X2".."0x80",
        "SUBGLYPH_FLAG_USE_MY_METRICS".."0x200"
    )

    FT_Error(
        "Get_SubGlyph_Info",

        FT_GlyphSlot("glyph"),
        FT_UInt("sub_index"),
        Check(1)..FT_Int.p("p_index"),
        Check(1)..FT_UInt.p("p_flags"),
        Check(1)..FT_Int.p("p_arg1"),
        Check(1)..FT_Int.p("p_arg2"),
        FT_Matrix.p("p_transform")
    )

    ints(
        "FSTYPE_INSTALLABLE_EMBEDDING".."0x0000",
        "FSTYPE_RESTRICTED_LICENSE_EMBEDDING".."0x0002",
        "FSTYPE_PREVIEW_AND_PRINT_EMBEDDING".."0x0004",
        "FSTYPE_EDITABLE_EMBEDDING".."0x0008",
        "FSTYPE_NO_SUBSETTING".."0x0100",
        "FSTYPE_BITMAP_EMBEDDING_ONLY".."0x0200"
    )

    FT_UShort(
        "Get_FSType_Flags",

        FT_Face("face")
    )

    FT_UInt(
        "Face_GetCharVariantIndex",

        FT_Face("face"),
        FT_ULong("charcode"),
        FT_ULong("variantSelector")
    )

    FT_Int(
        "Face_GetCharVariantIsDefault",

        FT_Face("face"),
        FT_ULong("charcode"),
        FT_ULong("variantSelector")
    )

    // TODO: NullTerminated support here?
    "FT_UInt32".opaque.p(
        "Face_GetVariantSelectors",

        FT_Face("face")
    )

    // TODO:
    "FT_UInt32".opaque.p(
        "Face_GetVariantsOfChar",

        FT_Face("face"),
        FT_ULong("charcode")
    )

    // TODO:
    "FT_UInt32".opaque.p(
        "Face_GetCharsOfVariant",

        FT_Face("face"),
        FT_ULong("variantSelector")
    )

    FT_Long(
        "MulDiv",

        FT_Long("a"),
        FT_Long("b"),
        FT_Long("c")
    )

    FT_Long(
        "MulFix",

        FT_Long("a"),
        FT_Long("b")
    )

    FT_Long(
        "DivFix",

        FT_Long("a"),
        FT_Long("b")
    )

    FT_Fixed(
        "RoundFix",

        FT_Fixed("a")
    )

    FT_Fixed(
        "CeilFix",

        FT_Fixed("a")
    )

    FT_Fixed(
        "FloorFix",

        FT_Fixed("a")
    )

    void(
        "Vector_Transform",

        FT_Vector.p("vector"),
        FT_Matrix.const.p("matrix")
    )

    ints("FREETYPE_MAJOR".."2").noPrefix()
    ints("FREETYPE_MINOR".."15").noPrefix()
    ints("FREETYPE_PATCH".."0").noPrefix()

    void(
        "Library_Version",

        FT_Library("library"),
        Check(1)..FT_Int.p("amajor"),
        Check(1)..FT_Int.p("aminor"),
        Check(1)..FT_Int.p("apatch")
    )

    FT_Bool(
        "Face_CheckTrueTypePatents",

        FT_Face("face")
    )

    FT_Bool(
        "Face_SetUnpatentedHinting",

        FT_Face("face"),
        FT_Bool("value")
    )

    // ftadvanc.h

    ints("ADVANCE_FLAG_FAST_ONLY".."0x20000000")

    FT_Error(
        "Get_Advance",

        FT_Face("face"),
        FT_UInt("gindex"),
        FT_Int32("load_flags"),
        Check(1)..FT_Fixed.p("padvance")
    )

    FT_Error(
        "Get_Advances",

        FT_Face("face"),
        FT_UInt("start"),
        AutoSize("padvances")..FT_UInt("count"),
        FT_Int32("load_flags"),
        FT_Fixed.p("padvances")
    )

    // ftbbox.h

    FT_Error(
        "Outline_Get_BBox",

        FT_Outline.p("outline"),
        FT_BBox.p("abbox")
    )

    // ftbdf.h

    BDF_PropertyType.values(
        "BDF_PROPERTY_TYPE_NONE".."0",
        "BDF_PROPERTY_TYPE_ATOM",
        "BDF_PROPERTY_TYPE_INTEGER",
        "BDF_PROPERTY_TYPE_CARDINAL"
    ).noPrefix()

    FT_Error(
        "Get_BDF_Charset_ID",

        FT_Face("face"),
        Check(1)..char.const.p.p("acharset_encoding"),
        Check(1)..char.const.p.p("acharset_registry")
    )

    FT_Error(
        "Get_BDF_Property",

        FT_Face("face"),
        charASCII.const.p("prop_name"),
        BDF_PropertyRec.p("aproperty")
    )

    // ftbitmap.h

    void(
        "Bitmap_Init",

        FT_Bitmap.p("abitmap")
    )

    FT_Error(
        "Bitmap_Copy",

        FT_Library("library"),
        FT_Bitmap.const.p("source"),
        FT_Bitmap.p("target")
    )

    FT_Error(
        "Bitmap_Embolden",

        FT_Library("library"),
        FT_Bitmap.p("bitmap"),
        FT_Pos("xStrength"),
        FT_Pos("yStrength")
    )

    FT_Error(
        "Bitmap_Convert",

        FT_Library("library"),
        FT_Bitmap.const.p("source"),
        FT_Bitmap.p("target"),
        FT_Int("alignment")
    )

    FT_Error(
        "Bitmap_Blend",

        FT_Library("library"),
        FT_Bitmap.const.p("source"),
        FT_Vector.const("source_offset"),
        FT_Bitmap.p("target"),
        FT_Vector.p("atarget_offset"),
        FT_Color("color")
    )

    FT_Error(
        "GlyphSlot_Own_Bitmap",

        FT_GlyphSlot("slot")
    )

    FT_Error(
        "Bitmap_Done",

        FT_Library("library"),
        FT_Bitmap.p("bitmap")
    )

    // ftbzip2.h

    FT_Error(
        "Stream_OpenBzip2",

        FT_Stream("stream"),
        FT_Stream("source")
    )

    FT_Error(
        "FTC_Manager_New",

        FT_Library("library"),
        FT_UInt("max_faces"),
        FT_UInt("max_sizes"),
        FT_ULong("max_bytes"),
        FTC_Face_Requester("requester"),
        Unsafe..nullable..FT_Pointer("req_data"),
        Check(1)..FTC_Manager.p("amanager"),

        noPrefix = true
    )

    void(
        "FTC_Manager_Reset",

        FTC_Manager("manager"),

        noPrefix = true
    )

    void(
        "FTC_Manager_Done",

        FTC_Manager("manager"),

        noPrefix = true
    )

    FT_Error(
        "FTC_Manager_LookupFace",

        FTC_Manager("manager"),
        FTC_FaceID("face_id"),
        Check(1)..FT_Face.p("aface"),

        noPrefix = true
    )

    FT_Error(
        "FTC_Manager_LookupSize",

        FTC_Manager("manager"),
        FTC_Scaler("scaler"),
        Check(1)..FT_Size.p("asize"),

        noPrefix = true
    )

    void(
        "FTC_Node_Unref",

        FTC_Node("node"),
        FTC_Manager("manager"),

        noPrefix = true
    )

    void(
        "FTC_Manager_RemoveFaceID",

        FTC_Manager("manager"),
        FTC_FaceID("face_id"),

        noPrefix = true
    )

    FT_Error(
        "FTC_CMapCache_New",

        FTC_Manager("manager"),
        Check(1)..FTC_CMapCache.p("acache"),

        noPrefix = true
    )

    FT_UInt(
        "FTC_CMapCache_Lookup",

        FTC_CMapCache("cache"),
        FTC_FaceID("face_id"),
        FT_Int("cmap_index"),
        FT_UInt32("char_code"),

        noPrefix = true
    )

    customMethod("""
    public static boolean FTC_IMAGE_TYPE_COMPARE(FTC_ImageType d1, FTC_ImageType d2) {
        return d1.face_id() == d2.face_id() && d1.width() == d2.width() && d1.flags() == d2.flags();
    }
    """)

    FT_Error(
        "FTC_ImageCache_New",

        FTC_Manager("manager"),
        Check(1)..FTC_ImageCache.p("acache"),

        noPrefix = true
    )

    FT_Error(
        "FTC_ImageCache_Lookup",

        FTC_ImageCache("cache"),
        FTC_ImageType("type"),
        FT_UInt("gindex"),
        Check(1)..FT_Glyph.p("aglyph"),
        Check(1)..nullable..FTC_Node.p("anode"),

        noPrefix = true
    )

    FT_Error(
        "FTC_ImageCache_LookupScaler",

        FTC_ImageCache("cache"),
        FTC_Scaler("scaler"),
        FT_ULong("load_flags"),
        FT_UInt("gindex"),
        Check(1)..FT_Glyph.p("aglyph"),
        Check(1)..nullable..FTC_Node.p("anode"),

        noPrefix = true
    )

    FT_Error(
        "FTC_SBitCache_New",

        FTC_Manager("manager"),
        Check(1)..FTC_SBitCache.p("acache"),

        noPrefix = true
    )

    FT_Error(
        "FTC_SBitCache_Lookup",

        FTC_SBitCache("cache"),
        FTC_ImageType("type"),
        FT_UInt("gindex"),
        Check(1)..FTC_SBit.p("sbit"),
        Check(1)..nullable..FTC_Node.p("anode"),

        noPrefix = true
    )

    FT_Error(
        "FTC_SBitCache_LookupScaler",

        FTC_SBitCache("cache"),
        FTC_Scaler("scaler"),
        FT_ULong("load_flags"),
        FT_UInt("gindex"),
        Check(1)..FTC_SBit.p("sbit"),
        Check(1)..nullable..FTC_Node.p("anode"),

        noPrefix = true
    )

    // ftcid.h

    FT_Error(
        "Get_CID_Registry_Ordering_Supplement",

        FT_Face("face"),
        Check(1)..char.const.p.p("registry"),
        Check(1)..char.const.p.p("ordering"),
        Check(1)..FT_Int.p("supplement")
    )

    FT_Error(
        "Get_CID_Is_Internally_CID_Keyed",

        FT_Face("face"),
        Check(1)..FT_Bool.p("is_cid")
    )

    FT_Error(
        "Get_CID_From_Glyph_Index",

        FT_Face("face"),
        FT_UInt("glyph_index"),
        Check(1)..FT_UInt.p("cid")
    )

    // ftcolor.h

    ints(
        "PALETTE_FOR_LIGHT_BACKGROUND".."0x01",
        "PALETTE_FOR_DARK_BACKGROUND".."0x02"
    )

    FT_Error(
        "Palette_Data_Get",

        FT_Face("face"),
        FT_Palette_Data.p("apalette")
    )

    FT_Error(
        "Palette_Select",

        FT_Face("face"),
        FT_UShort("palette_index"),
        Check(1)..nullable..FT_Color.p.p("apalette")
    )

    FT_Error(
        "Palette_Set_Foreground_Color",

        FT_Face("face"),
        FT_Color("foreground_color")
    )

    FT_Bool(
        "Get_Color_Glyph_Layer",

        FT_Face("face"),
        FT_UInt("base_glyph"),
        Check(1)..FT_UInt.p("aglyph_index"),
        Check(1)..FT_UInt.p("acolor_index"),
        FT_LayerIterator.p("iterator")
    )

    FT_PaintFormat.values(
        "COLR_PAINTFORMAT_COLR_LAYERS".."1",
        "COLR_PAINTFORMAT_SOLID",
        "COLR_PAINTFORMAT_LINEAR_GRADIENT".."4",
        "COLR_PAINTFORMAT_RADIAL_GRADIENT".."6",
        "COLR_PAINTFORMAT_SWEEP_GRADIENT".."8",
        "COLR_PAINTFORMAT_GLYPH".."10",
        "COLR_PAINTFORMAT_COLR_GLYPH",
        "COLR_PAINTFORMAT_TRANSFORM",
        "COLR_PAINTFORMAT_TRANSLATE".."14",
        "COLR_PAINTFORMAT_SCALE".."16",
        "COLR_PAINTFORMAT_ROTATE".."24",
        "COLR_PAINTFORMAT_SKEW".."28",
        "COLR_PAINTFORMAT_COMPOSITE".."32",
        "COLR_PAINT_FORMAT_MAX",
        "COLR_PAINTFORMAT_UNSUPPORTED".."255"
    )

    FT_PaintExtend.values(
        "COLR_PAINT_EXTEND_PAD".."0",
        "COLR_PAINT_EXTEND_REPEAT",
        "COLR_PAINT_EXTEND_REFLECT"
    )

    FT_Composite_Mode.values(
        "COLR_COMPOSITE_CLEAR".."0",
        "COLR_COMPOSITE_SRC",
        "COLR_COMPOSITE_DEST",
        "COLR_COMPOSITE_SRC_OVER",
        "COLR_COMPOSITE_DEST_OVER",
        "COLR_COMPOSITE_SRC_IN",
        "COLR_COMPOSITE_DEST_IN",
        "COLR_COMPOSITE_SRC_OUT",
        "COLR_COMPOSITE_DEST_OUT",
        "COLR_COMPOSITE_SRC_ATOP",
        "COLR_COMPOSITE_DEST_ATOP",
        "COLR_COMPOSITE_XOR",
        "COLR_COMPOSITE_PLUS",
        "COLR_COMPOSITE_SCREEN",
        "COLR_COMPOSITE_OVERLAY",
        "COLR_COMPOSITE_DARKEN",
        "COLR_COMPOSITE_LIGHTEN",
        "COLR_COMPOSITE_COLOR_DODGE",
        "COLR_COMPOSITE_COLOR_BURN",
        "COLR_COMPOSITE_HARD_LIGHT",
        "COLR_COMPOSITE_SOFT_LIGHT",
        "COLR_COMPOSITE_DIFFERENCE",
        "COLR_COMPOSITE_EXCLUSION",
        "COLR_COMPOSITE_MULTIPLY",
        "COLR_COMPOSITE_HSL_HUE",
        "COLR_COMPOSITE_HSL_SATURATION",
        "COLR_COMPOSITE_HSL_COLOR",
        "COLR_COMPOSITE_HSL_LUMINOSITY",
        "COLR_COMPOSITE_MAX"
    )

    FT_Color_Root_Transform.values(
        "COLOR_INCLUDE_ROOT_TRANSFORM".."0",
        "COLOR_NO_ROOT_TRANSFORM",
        "COLOR_ROOT_TRANSFORM_MAX"
    )

    FT_Bool(
        "Get_Color_Glyph_Paint",

        FT_Face("face"),
        FT_UInt("base_glyph"),
        FT_Color_Root_Transform("root_transform"),
        FT_OpaquePaint.p("paint")
    )

    FT_Bool(
        "Get_Color_Glyph_ClipBox",

        FT_Face("face"),
        FT_UInt("base_glyph"),
        FT_ClipBox.p("clip_box")
    )

    FT_Bool(
        "Get_Paint_Layers",

        FT_Face("face"),
        FT_LayerIterator.p("iterator"),
        FT_OpaquePaint.p("paint")
    )

    FT_Bool(
        "Get_Colorline_Stops",

        FT_Face("face"),
        FT_ColorStop.p("color_stop"),
        FT_ColorStopIterator.p("iterator")
    )

    FT_Bool(
        "Get_Paint",

        FT_Face("face"),
        FT_OpaquePaint("opaque_paint"),
        FT_COLR_Paint.p("paint")
    )

    // ftdriver.h

    ints(
        "HINTING_FREETYPE".."0",
        "HINTING_ADOBE".."1"
    )

    ints("TT_INTERPRETER_VERSION_35".."35").noPrefix()
    ints("TT_INTERPRETER_VERSION_38".."38").noPrefix()
    ints("TT_INTERPRETER_VERSION_40".."40").noPrefix()

    ints(
        "AUTOHINTER_SCRIPT_NONE".."0",
        "AUTOHINTER_SCRIPT_LATIN".."1",
        "AUTOHINTER_SCRIPT_CJK".."2",
        "AUTOHINTER_SCRIPT_INDIC".."3"
    )

    // fterrdef.h

    enum.values(
        "Err_Ok".."0x00",
        "Err_Cannot_Open_Resource".."0x01",
        "Err_Unknown_File_Format".."0x02",
        "Err_Invalid_File_Format".."0x03",
        "Err_Invalid_Version".."0x04",
        "Err_Lower_Module_Version".."0x05",
        "Err_Invalid_Argument".."0x06",
        "Err_Unimplemented_Feature".."0x07",
        "Err_Invalid_Table".."0x08",
        "Err_Invalid_Offset".."0x09",
        "Err_Array_Too_Large".."0x0A",
        "Err_Missing_Module".."0x0B",
        "Err_Missing_Property".."0x0C",
        "Err_Invalid_Glyph_Index".."0x10",
        "Err_Invalid_Character_Code".."0x11",
        "Err_Invalid_Glyph_Format".."0x12",
        "Err_Cannot_Render_Glyph".."0x13",
        "Err_Invalid_Outline".."0x14",
        "Err_Invalid_Composite".."0x15",
        "Err_Too_Many_Hints".."0x16",
        "Err_Invalid_Pixel_Size".."0x17",
        "Err_Invalid_SVG_Document".."0x18",
        "Err_Invalid_Handle".."0x20",
        "Err_Invalid_Library_Handle".."0x21",
        "Err_Invalid_Driver_Handle".."0x22",
        "Err_Invalid_Face_Handle".."0x23",
        "Err_Invalid_Size_Handle".."0x24",
        "Err_Invalid_Slot_Handle".."0x25",
        "Err_Invalid_CharMap_Handle".."0x26",
        "Err_Invalid_Cache_Handle".."0x27",
        "Err_Invalid_Stream_Handle".."0x28",
        "Err_Too_Many_Drivers".."0x30",
        "Err_Too_Many_Extensions".."0x31",
        "Err_Out_Of_Memory".."0x40",
        "Err_Unlisted_Object".."0x41",
        "Err_Cannot_Open_Stream".."0x51",
        "Err_Invalid_Stream_Seek".."0x52",
        "Err_Invalid_Stream_Skip".."0x53",
        "Err_Invalid_Stream_Read".."0x54",
        "Err_Invalid_Stream_Operation".."0x55",
        "Err_Invalid_Frame_Operation".."0x56",
        "Err_Nested_Frame_Access".."0x57",
        "Err_Invalid_Frame_Read".."0x58",
        "Err_Raster_Uninitialized".."0x60",
        "Err_Raster_Corrupted".."0x61",
        "Err_Raster_Overflow".."0x62",
        "Err_Raster_Negative_Height".."0x63",
        "Err_Too_Many_Caches".."0x70",
        "Err_Invalid_Opcode".."0x80",
        "Err_Too_Few_Arguments".."0x81",
        "Err_Stack_Overflow".."0x82",
        "Err_Code_Overflow".."0x83",
        "Err_Bad_Argument".."0x84",
        "Err_Divide_By_Zero".."0x85",
        "Err_Invalid_Reference".."0x86",
        "Err_Debug_OpCode".."0x87",
        "Err_ENDF_In_Exec_Stream".."0x88",
        "Err_Nested_DEFS".."0x89",
        "Err_Invalid_CodeRange".."0x8A",
        "Err_Execution_Too_Long".."0x8B",
        "Err_Too_Many_Function_Defs".."0x8C",
        "Err_Too_Many_Instruction_Defs".."0x8D",
        "Err_Table_Missing".."0x8E",
        "Err_Horiz_Header_Missing".."0x8F",
        "Err_Locations_Missing".."0x90",
        "Err_Name_Table_Missing".."0x91",
        "Err_CMap_Table_Missing".."0x92",
        "Err_Hmtx_Table_Missing".."0x93",
        "Err_Post_Table_Missing".."0x94",
        "Err_Invalid_Horiz_Metrics".."0x95",
        "Err_Invalid_CharMap_Format".."0x96",
        "Err_Invalid_PPem".."0x97",
        "Err_Invalid_Vert_Metrics".."0x98",
        "Err_Could_Not_Find_Context".."0x99",
        "Err_Invalid_Post_Table_Format".."0x9A",
        "Err_Invalid_Post_Table".."0x9B",
        "Err_DEF_In_Glyf_Bytecode".."0x9C",
        "Err_Missing_Bitmap".."0x9D",
        "Err_Missing_SVG_Hooks".."0x9E",
        "Err_Syntax_Error".."0xA0",
        "Err_Stack_Underflow".."0xA1",
        "Err_Ignore".."0xA2",
        "Err_No_Unicode_Glyph_Name".."0xA3",
        "Err_Glyph_Too_Big".."0xA4",
        "Err_Missing_Startfont_Field".."0xB0",
        "Err_Missing_Font_Field".."0xB1",
        "Err_Missing_Size_Field".."0xB2",
        "Err_Missing_Fontboundingbox_Field".."0xB3",
        "Err_Missing_Chars_Field".."0xB4",
        "Err_Missing_Startchar_Field".."0xB5",
        "Err_Missing_Encoding_Field".."0xB6",
        "Err_Missing_Bbx_Field".."0xB7",
        "Err_Bbx_Too_Big".."0xB8",
        "Err_Corrupted_Font_Header".."0xB9",
        "Err_Corrupted_Font_Glyphs".."0xBA",
        "Err_Max".."187"
    )

    // fterrors.h

    charASCII.const.p(
        "Error_String",

        FT_Error("error_code")
    )

    // ftfntfmt.h

    charASCII.const.p(
        "Get_Font_Format",

        FT_Face("face")
    )

    // ftgasp.h

    ints(
        "GASP_NO_TABLE".."-1",
        "GASP_DO_GRIDFIT".."0x01",
        "GASP_DO_GRAY".."0x02",
        "GASP_SYMMETRIC_GRIDFIT".."0x04",
        "GASP_SYMMETRIC_SMOOTHING".."0x08"
    )

    FT_Int(
        "Get_Gasp",

        FT_Face("face"),
        FT_UInt("ppem")
    )

    // ftglyph.h

    FT_Error(
        "New_Glyph",

        FT_Library("library"),
        FT_Glyph_Format("format"),
        Check(1)..FT_Glyph.p("aglyph")
    )

    FT_Error(
        "Get_Glyph",

        FT_GlyphSlot("slot"),
        Check(1)..FT_Glyph.p("aglyph")
    )

    FT_Error(
        "Glyph_Copy",

        FT_Glyph("source"),
        Check(1)..FT_Glyph.p("target")
    )

    FT_Error(
        "Glyph_Transform",

        FT_Glyph("glyph"),
        nullable..FT_Matrix.const.p("matrix"),
        nullable..FT_Vector.const.p("delta")
    )

    FT_Glyph_BBox_Mode.values(
        "GLYPH_BBOX_UNSCALED".."0",
        "GLYPH_BBOX_SUBPIXELS".."0",
        "GLYPH_BBOX_GRIDFIT",
        "GLYPH_BBOX_TRUNCATE",
        "GLYPH_BBOX_PIXELS"
    )

    void(
        "Glyph_Get_CBox",

        FT_Glyph("glyph"),
        FT_UInt("bbox_mode"),
        FT_BBox.p("acbox")
    )

    FT_Error(
        "Glyph_To_Bitmap",

        Check(1)..FT_Glyph.p("the_glyph"),
        FT_Render_Mode("render_mode"),
        nullable..FT_Vector.const.p("origin"),
        FT_Bool("destroy")
    )

    void(
        "Done_Glyph",

        nullable..FT_Glyph("glyph")
    )

    void(
        "Matrix_Multiply",

        FT_Matrix.const.p("a"),
        FT_Matrix.p("b")
    )

    FT_Error(
        "Matrix_Invert",

        FT_Matrix.p("matrix")
    )

    // ftgxval.h

    ints("VALIDATE_feat_INDEX".."0")
    ints("VALIDATE_mort_INDEX".."1")
    ints("VALIDATE_morx_INDEX".."2")
    ints("VALIDATE_bsln_INDEX".."3")
    ints("VALIDATE_just_INDEX".."4")
    ints("VALIDATE_kern_INDEX".."5")
    ints("VALIDATE_opbd_INDEX".."6")
    ints("VALIDATE_trak_INDEX".."7")
    ints("VALIDATE_prop_INDEX".."8")
    ints("VALIDATE_lcar_INDEX".."9")
    ints("VALIDATE_GX_LAST_INDEX".."FT_VALIDATE_lcar_INDEX")
    ints("VALIDATE_GX_LENGTH".."FT_VALIDATE_GX_LAST_INDEX + 1")
    ints("VALIDATE_GX_START".."0x4000")

    ints("VALIDATE_feat".."FT_VALIDATE_GX_START << 0")
    ints("VALIDATE_mort".."FT_VALIDATE_GX_START << 1")
    ints("VALIDATE_morx".."FT_VALIDATE_GX_START << 2")
    ints("VALIDATE_bsln".."FT_VALIDATE_GX_START << 3")
    ints("VALIDATE_just".."FT_VALIDATE_GX_START << 4")
    ints("VALIDATE_kern".."FT_VALIDATE_GX_START << 5")
    ints("VALIDATE_opbd".."FT_VALIDATE_GX_START << 6")
    ints("VALIDATE_trak".."FT_VALIDATE_GX_START << 7")
    ints("VALIDATE_prop".."FT_VALIDATE_GX_START << 8")
    ints("VALIDATE_lcar".."FT_VALIDATE_GX_START << 9")
    ints("FT_VALIDATE_GX".."""
        FT_VALIDATE_feat |
        FT_VALIDATE_mort |
        FT_VALIDATE_morx |
        FT_VALIDATE_bsln |
        FT_VALIDATE_just |
        FT_VALIDATE_kern |
        FT_VALIDATE_opbd |
        FT_VALIDATE_trak |
        FT_VALIDATE_prop |
        FT_VALIDATE_lcar""")

    FT_Error(
        "TrueTypeGX_Validate",

        FT_Face("face"),
        FT_UInt("validation_flags"),
        FT_Bytes.p("tables"),
        AutoSize("tables")..FT_UInt("table_length")
    )

    void(
        "TrueTypeGX_Free",

        FT_Face("face"),
        Unsafe..FT_Bytes("table")
    )

    ints(
        "VALIDATE_MS".."FT_VALIDATE_GX_START << 0",
        "VALIDATE_APPLE".."FT_VALIDATE_GX_START << 1",
        "VALIDATE_CKERN".."FT_VALIDATE_MS | FT_VALIDATE_APPLE"
    )

    FT_Error(
        "ClassicKern_Validate",

        FT_Face("face"),
        FT_UInt("validation_flags"),
        Check(1)..FT_Bytes.p("ckern_table")
    )

    void(
        "ClassicKern_Free",

        FT_Face("face"),
        Unsafe..FT_Bytes("table")
    )

    // ftgzip.h

    FT_Error(
        "Stream_OpenGzip",

        FT_Stream("stream"),
        FT_Stream("source")
    )

    FT_Error(
        "Gzip_Uncompress",

        FT_Memory("memory"),
        FT_Byte.p("output"),
        AutoSize("output")..Check(1)..FT_ULong.p("output_len"),
        FT_Byte.const.p("input"),
        AutoSize("input")..FT_ULong("input_len")
    )

    // ftimage.h

    FT_Pixel_Mode.values(
        "PIXEL_MODE_NONE".."0",
        "PIXEL_MODE_MONO",
        "PIXEL_MODE_GRAY",
        "PIXEL_MODE_GRAY2",
        "PIXEL_MODE_GRAY4",
        "PIXEL_MODE_LCD",
        "PIXEL_MODE_LCD_V",
        "PIXEL_MODE_BGRA",
        "PIXEL_MODE_MAX"
    )

    ints(
        "OUTLINE_CONTOURS_MAX".."0xFFFF",
        "OUTLINE_POINTS_MAX".."0xFFFF"
    )

    ints(
        "OUTLINE_NONE".."0x0",
        "OUTLINE_OWNER".."0x1",
        "OUTLINE_EVEN_ODD_FILL".."0x2",
        "OUTLINE_REVERSE_FILL".."0x4",
        "OUTLINE_IGNORE_DROPOUTS".."0x8",
        "OUTLINE_SMART_DROPOUTS".."0x10",
        "OUTLINE_INCLUDE_STUBS".."0x20",
        "OUTLINE_OVERLAP".."0x40",
        "OUTLINE_HIGH_PRECISION".."0x100",
        "OUTLINE_SINGLE_PASS".."0x200",
    )

    customMethod("""
    public static int FT_CURVE_TAG(int flag) {
        return (flag & 0x01) != 0 ? 0x01 : (flag & 0x03);
    }""")

    ints(
        "CURVE_TAG_ON".."0x01",
        "CURVE_TAG_CONIC".."0x00",
        "CURVE_TAG_CUBIC".."0x02",
        "CURVE_TAG_HAS_SCANMODE".."0x04",
        "CURVE_TAG_TOUCH_X".."0x08",
        "CURVE_TAG_TOUCH_Y".."0x10",
        "CURVE_TAG_TOUCH_BOTH".."FT_CURVE_TAG_TOUCH_X | FT_CURVE_TAG_TOUCH_Y"
    )

    customMethod("""
    public static int FT_IMAGE_TAG(int _x1, int _x2, int _x3, int _x4) {
        return ((_x1 & 0xFF) << 24) | ((_x2 & 0xFF) << 16) | ((_x3 & 0xFF) << 8) | (_x4 & 0xFF);
    }
    """)

    FT_Glyph_Format.values(
        "GLYPH_FORMAT_NONE".."FT_IMAGE_TAG( 0, 0, 0, 0 )",
        "GLYPH_FORMAT_COMPOSITE".."FT_IMAGE_TAG( 'c', 'o', 'm', 'p' )",
        "GLYPH_FORMAT_BITMAP".."FT_IMAGE_TAG( 'b', 'i', 't', 's' )",
        "GLYPH_FORMAT_OUTLINE".."FT_IMAGE_TAG( 'o', 'u', 't', 'l' )",
        "GLYPH_FORMAT_PLOTTER".."FT_IMAGE_TAG( 'p', 'l', 'o', 't' )",
        "GLYPH_FORMAT_SVG".."FT_IMAGE_TAG( 'S', 'V', 'G', ' ' )"
    )

    ints(
        "RASTER_FLAG_DEFAULT".."0x0",
        "RASTER_FLAG_AA".."0x1",
        "RASTER_FLAG_DIRECT".."0x2",
        "RASTER_FLAG_CLIP".."0x4",
        "RASTER_FLAG_SDF".."0x8"
    )

    // ftlcdfil.h

    FT_LcdFilter.values(
        "LCD_FILTER_NONE".."0",
        "LCD_FILTER_DEFAULT",
        "LCD_FILTER_LIGHT",
        "LCD_FILTER_LEGACY1",
        "LCD_FILTER_LEGACY".."16",
        "LCD_FILTER_MAX"
    )

    FT_Error(
        "Library_SetLcdFilter",

        FT_Library("library"),
        FT_LcdFilter("filter")
    )

    FT_Error(
        "Library_SetLcdFilterWeights",

        FT_Library("library"),
        Check(5)..unsigned_char.p("weights")
    )

    ints("LCD_FILTER_FIVE_TAPS".."5")

    FT_Error(
        "Library_SetLcdGeometry",

        FT_Library("library"),
        Check(3)..FT_Vector.p("sub")
    )

    // ftlist.h

    FT_ListNode(
        "List_Find",

        FT_List("list"),
        opaque_p("data")
    )

    void(
        "List_Add",

        FT_List("list"),
        FT_ListNode("node")
    )

    void(
        "List_Insert",

        FT_List("list"),
        FT_ListNode("node")
    )

    void(
        "List_Remove",

        FT_List("list"),
        FT_ListNode("node")
    )

    void(
        "List_Up",

        FT_List("list"),
        FT_ListNode("node")
    )

    FT_Error(
        "List_Iterate",

        FT_List("list"),
        FT_List_Iterator("iterator"),
        nullable..opaque_p("user")
    )

    void(
        "List_Finalize",

        FT_List("list"),
        nullable..FT_List_Destructor("destroy"),
        FT_Memory("memory"),
        nullable..opaque_p("user")
    )

    // ftlzw.h

    FT_Error(
        "Stream_OpenLZW",

        FT_Stream("stream"),
        FT_Stream("source")
    )

    // ftmm.h

    ints("T1_MAX_MM_AXIS".."4").noPrefix()
    ints("T1_MAX_MM_DESIGNS".."16").noPrefix()
    ints("T1_MAX_MM_MAP_POINTS".."20").noPrefix()

    FT_Error(
        "Get_Multi_Master",

        FT_Face("face"),
        FT_Multi_Master.p("amaster")
    )

    FT_Error(
        "Get_MM_Var",

        FT_Face("face"),
        Check(1)..FT_MM_Var.p.p("amaster")
    )

    FT_Error(
        "Done_MM_Var",

        FT_Library("library"),
        Input..FT_MM_Var.p("amaster")
    )

    FT_Error(
        "Set_MM_Design_Coordinates",

        FT_Face("face"),
        AutoSize("coords")..FT_UInt("num_coords"),
        FT_Long.p("coords")
    )

    FT_Error(
        "Set_Var_Design_Coordinates",

        FT_Face("face"),
        AutoSize("coords")..FT_UInt("num_coords"),
        FT_Fixed.p("coords")
    )

    FT_Error(
        "Get_Var_Design_Coordinates",

        FT_Face("face"),
        AutoSize("coords")..FT_UInt("num_coords"),
        FT_Fixed.p("coords")
    )

    FT_Error(
        "Set_MM_Blend_Coordinates",

        FT_Face("face"),
        AutoSize("coords")..FT_UInt("num_coords"),
        FT_Fixed.p("coords")
    )

    FT_Error(
        "Get_MM_Blend_Coordinates",

        FT_Face("face"),
        AutoSize("coords")..FT_UInt("num_coords"),
        FT_Fixed.p("coords")
    )

    FT_Error(
        "Set_Var_Blend_Coordinates",

        FT_Face("face"),
        AutoSize("coords")..FT_UInt("num_coords"),
        FT_Fixed.p("coords")
    )

    FT_Error(
        "Get_Var_Blend_Coordinates",

        FT_Face("face"),
        AutoSize("coords")..FT_UInt("num_coords"),
        FT_Fixed.p("coords")
    )

    FT_Error(
        "Set_MM_WeightVector",

        FT_Face("face"),
        AutoSize("weightvector")..FT_UInt("len"),
        nullable..FT_Fixed.p("weightvector")
    )

    FT_Error(
        "Get_MM_WeightVector",

        FT_Face("face"),
        AutoSize("weightvector")..Check(1)..FT_UInt.p("len"),
        FT_Fixed.p("weightvector")
    )

    ints("VAR_AXIS_FLAG_HIDDEN".."1")

    FT_Error(
        "Get_Var_Axis_Flags",

        Input..FT_MM_Var.p("master"),
        FT_UInt("axis_index"),
        Check(1)..FT_UInt.p("flags")
    )

    FT_Error(
        "Set_Named_Instance",

        FT_Face("face"),
        FT_UInt("instance_index")
    )

    FT_Error(
        "Get_Default_Named_Instance",

        FT_Face("face"),
        Check(1)..FT_UInt.p("instance_index")
    )

    // ftmodapi.h

    ints("MODULE_FONT_DRIVER".."1")
    ints("MODULE_RENDERER".."2")
    ints("MODULE_HINTER".."4")
    ints("MODULE_STYLER".."8")

    ints("MODULE_DRIVER_SCALABLE".."0x100")
    ints("MODULE_DRIVER_NO_OUTLINES".."0x200")
    ints("MODULE_DRIVER_HAS_HINTER".."0x400")
    ints("MODULE_DRIVER_HINTS_LIGHTLY".."0x800")

    FT_Error(
        "Add_Module",

        FT_Library("library"),
        FT_Module_Class.const.p("clazz")
    )

    FT_Module(
        "Get_Module",

        FT_Library("library"),
        charASCII.const.p("module_name")
    )

    FT_Error(
        "Remove_Module",

        FT_Library("library"),
        FT_Module("module")
    )

    FT_Error(
        "Property_Set",

        FT_Library("library"),
        FT_String.const.p("module_name"),
        FT_String.const.p("property_name"),
        Unsafe..void.const.p("value")
    )

    FT_Error(
        "Property_Get",

        FT_Library("library"),
        FT_String.const.p("module_name"),
        FT_String.const.p("property_name"),
        Unsafe..void.p("value")
    )

    void(
        "Set_Default_Properties",

        FT_Library("library")
    )

    FT_Error(
        "Reference_Library",

        FT_Library("library")
    )

    FT_Error(
        "New_Library",

        FT_Memory("memory"),
        Check(1)..FT_Library.p("alibrary")
    )

    FT_Error(
        "Done_Library",

        FT_Library("library")
    )

    ints("DEBUG_HOOK_TRUETYPE".."0")

    void(
        "Set_Debug_Hook",

        FT_Library("library"),
        FT_UInt("hook_index"),
        nullable..FT_DebugHook_Func("debug_hook")
    )

    void(
        "Add_Default_Modules",

        FT_Library("library")
    )

    FT_TrueTypeEngineType.values(
        "TRUETYPE_ENGINE_TYPE_NONE".."0",
        "TRUETYPE_ENGINE_TYPE_UNPATENTED",
        "TRUETYPE_ENGINE_TYPE_PATENTED"
    )

    FT_TrueTypeEngineType(
        "Get_TrueType_Engine_Type",

        FT_Library("library")
    )

    // ftmoderr.h

    enum.values(
        "Mod_Err_Base".."0x00",
        "Mod_Err_Autofit".."0x100",
        "Mod_Err_BDF".."0x200",
        "Mod_Err_Bzip2".."0x300",
        "Mod_Err_Cache".."0x400",
        "Mod_Err_CFF".."0x500",
        "Mod_Err_CID".."0x600",
        "Mod_Err_Gzip".."0x700",
        "Mod_Err_LZW".."0x800",
        "Mod_Err_OTvalid".."0x900",
        "Mod_Err_PCF".."0xA00",
        "Mod_Err_PFR".."0xB00",
        "Mod_Err_PSaux".."0xC00",
        "Mod_Err_PShinter".."0xD00",
        "Mod_Err_PSnames".."0xE00",
        "Mod_Err_Raster".."0xF00",
        "Mod_Err_SFNT".."0x1000",
        "Mod_Err_Smooth".."0x1100",
        "Mod_Err_TrueType".."0x1200",
        "Mod_Err_Type1".."0x1300",
        "Mod_Err_Type42".."0x1400",
        "Mod_Err_Winfonts".."0x1500",
        "Mod_Err_GXvalid".."0x1600",
        "Mod_Err_Sdf".."0x1700",
        "Mod_Err_HVF".."0x1800",
        "Mod_Err_Max".."FT_Mod_Err_HVF + 1"
    )

    // ftotval.h

    ints(
        "VALIDATE_BASE".."0x0100",
        "VALIDATE_GDEF".."0x0200",
        "VALIDATE_GPOS".."0x0400",
        "VALIDATE_GSUB".."0x0800",
        "VALIDATE_JSTF".."0x1000",
        "VALIDATE_MATH".."0x2000",
        "VALIDATE_OT".."""
        FT_VALIDATE_BASE |
        FT_VALIDATE_GDEF |
        FT_VALIDATE_GPOS |
        FT_VALIDATE_GSUB |
        FT_VALIDATE_JSTF |
        FT_VALIDATE_MATH"""
    )

    FT_Error(
        "OpenType_Validate",

        FT_Face("face"),
        FT_UInt("validation_flags"),
        Check(1)..FT_Bytes.p("BASE_table"),
        Check(1)..FT_Bytes.p("GDEF_table"),
        Check(1)..FT_Bytes.p("GPOS_table"),
        Check(1)..FT_Bytes.p("GSUB_table"),
        Check(1)..FT_Bytes.p("JSTF_table")
    )

    void(
        "OpenType_Free",

        FT_Face("face"),
        Unsafe..FT_Bytes("table")
    )

    // ftoutln.h

    FT_Error(
        "Outline_Decompose",

        FT_Outline.p("outline"),
        FT_Outline_Funcs.const.p("func_interface"),
        nullable..opaque_p("user")
    )

    FT_Error(
        "Outline_New",

        FT_Library("library"),
        FT_UInt("numPoints"),
        FT_Int("numContours"),
        FT_Outline.p("anoutline")
    )

    FT_Error(
        "Outline_Done",

        FT_Library("library"),
        FT_Outline.p("outline")
    )

    FT_Error(
        "Outline_Check",

        FT_Outline.p("outline")
    )

    void(
        "Outline_Get_CBox",

        FT_Outline.const.p("outline"),
        FT_BBox.p("acbox")
    )

    void(
        "Outline_Translate",

        FT_Outline.const.p("outline"),
        FT_Pos("xOffset"),
        FT_Pos("yOffset")
    )

    FT_Error(
        "Outline_Copy",

        FT_Outline.const.p("source"),
        FT_Outline.p("target")
    )

    void(
        "Outline_Transform",

        FT_Outline.const.p("outline"),
        FT_Matrix.const.p("matrix")
    )

    FT_Error(
        "Outline_Embolden",

        FT_Outline.p("outline"),
        FT_Pos("strength")
    )

    FT_Error(
        "Outline_EmboldenXY",

        FT_Outline.p("outline"),
        FT_Pos("xstrength"),
        FT_Pos("ystrength")
    )

    void(
        "Outline_Reverse",

        FT_Outline.p("outline")
    )

    FT_Error(
        "Outline_Get_Bitmap",

        FT_Library("library"),
        FT_Outline.p("outline"),
        FT_Bitmap.const.p("abitmap")
    )

    FT_Error(
        "Outline_Render",

        FT_Library("library"),
        FT_Outline.p("outline"),
        FT_Raster_Params.p("params")
    )

    FT_Orientation.values(
        "ORIENTATION_TRUETYPE".."0",
        "ORIENTATION_POSTSCRIPT",
        "ORIENTATION_FILL_RIGHT".."FT_ORIENTATION_TRUETYPE",
        "ORIENTATION_FILL_LEFT".."FT_ORIENTATION_POSTSCRIPT",
        "ORIENTATION_NONE".."2"
    )

    FT_Orientation(
        "Outline_Get_Orientation",

        FT_Outline.p("outline")
    )

    // ftparams.h

    customMethod("""
    public static int FT_MAKE_TAG(int _x1, int _x2, int _x3, int _x4) {
        return ((_x1 & 0xFF) << 24) | ((_x2 & 0xFF) << 16) | ((_x3 & 0xFF) << 8) | (_x4 & 0xFF);
    }
    """)

    ints(
        "PARAM_TAG_IGNORE_TYPOGRAPHIC_FAMILY".."FT_MAKE_TAG( 'i', 'g', 'p', 'f' )",
        "PARAM_TAG_IGNORE_TYPOGRAPHIC_SUBFAMILY".."FT_MAKE_TAG( 'i', 'g', 'p', 's' )",
        "PARAM_TAG_INCREMENTAL".."FT_MAKE_TAG( 'i', 'n', 'c', 'r' )",
        "PARAM_TAG_IGNORE_SBIX".."FT_MAKE_TAG( 'i', 's', 'b', 'x' )",
        "PARAM_TAG_LCD_FILTER_WEIGHTS".."FT_MAKE_TAG( 'l', 'c', 'd', 'f' )",
        "PARAM_TAG_RANDOM_SEED".."FT_MAKE_TAG( 's', 'e', 'e', 'd' )",
        "PARAM_TAG_STEM_DARKENING".."FT_MAKE_TAG( 'd', 'a', 'r', 'k' )",
        "PARAM_TAG_UNPATENTED_HINTING".."FT_MAKE_TAG( 'u', 'n', 'p', 'a' )"
    )

    // ftpfr.h

    FT_Error(
        "Get_PFR_Metrics",

        FT_Face("face"),
        Check(1)..nullable..FT_UInt.p("aoutline_resolution"),
        Check(1)..nullable..FT_UInt.p("ametrics_resolution"),
        Check(1)..nullable..FT_Fixed.p("ametrics_x_scale"),
        Check(1)..nullable..FT_Fixed.p("ametrics_y_scale")
    )

    FT_Error(
        "Get_PFR_Kerning",

        FT_Face("face"),
        FT_UInt("left"),
        FT_UInt("right"),
        FT_Vector.p("avector")
    )

    FT_Error(
        "Get_PFR_Advance",

        FT_Face("face"),
        FT_UInt("gindex"),
        Check(1)..FT_Pos.p("aadvance")
    )

    // ftrender.h

    FT_Renderer(
        "Get_Renderer",

        FT_Library("library"),
        FT_Glyph_Format("format")
    )

    FT_Error(
        "Set_Renderer",

        FT_Library("library"),
        FT_Renderer("renderer"),
        AutoSize("parameters")..FT_UInt("num_params"),
        FT_Parameter.p("parameters")
    )

    // ftsizes.h

    FT_Error(
        "New_Size",

        FT_Face("face"),
        Check(1)..FT_Size.p("size")
    )

    FT_Error(
        "Done_Size",

        FT_Size("size")
    )

    FT_Error(
        "Activate_Size",

        FT_Size("size")
    )

    // ftsnames.h

    FT_UInt(
        "Get_Sfnt_Name_Count",

        FT_Face("face")
    )

    FT_Error(
        "Get_Sfnt_Name",

        FT_Face("face"),
        FT_UInt("idx"),
        FT_SfntName.p("aname")
    )

    FT_Error(
        "Get_Sfnt_LangTag",

        FT_Face("face"),
        FT_UInt("langID"),
        FT_SfntLangTag.p("alangTag")
    )

    // ftstroke.h

    FT_Stroker_LineJoin.values(
        "STROKER_LINEJOIN_ROUND".."0",
        "STROKER_LINEJOIN_BEVEL",
        "STROKER_LINEJOIN_MITER_VARIABLE",
        "STROKER_LINEJOIN_MITER".."FT_STROKER_LINEJOIN_MITER_VARIABLE",
        "STROKER_LINEJOIN_MITER_FIXED".."3"
    )

    FT_Stroker_LineCap.values(
        "STROKER_LINECAP_BUTT".."0",
        "STROKER_LINECAP_ROUND",
        "STROKER_LINECAP_SQUARE"
    )

    FT_StrokerBorder.values(
        "STROKER_BORDER_LEFT".."0",
        "STROKER_BORDER_RIGHT"
    )

    FT_StrokerBorder(
        "Outline_GetInsideBorder",

        FT_Outline.p("outline")
    )

    FT_StrokerBorder(
        "Outline_GetOutsideBorder",

        FT_Outline.p("outline")
    )

    FT_Error(
        "Stroker_New",

        FT_Library("library"),
        Check(1)..FT_Stroker.p("astroker")
    )

    void(
        "Stroker_Set",

        FT_Stroker("stroker"),
        FT_Fixed("radius"),
        FT_Stroker_LineCap("line_cap"),
        FT_Stroker_LineJoin("line_join"),
        FT_Fixed("miter_limit")
    )

    void(
        "Stroker_Rewind",

        FT_Stroker("stroker")
    )

    FT_Error(
        "Stroker_ParseOutline",

        FT_Stroker("stroker"),
        FT_Outline.p("outline"),
        FT_Bool("opened")
    )

    FT_Error(
        "Stroker_BeginSubPath",

        FT_Stroker("stroker"),
        FT_Vector.p("to"),
        FT_Bool("open")
    )

    FT_Error(
        "Stroker_EndSubPath",

        FT_Stroker("stroker")
    )

    FT_Error(
        "Stroker_LineTo",

        FT_Stroker("stroker"),
        FT_Vector.p("to")
    )

    FT_Error(
        "Stroker_ConicTo",

        FT_Stroker("stroker"),
        FT_Vector.p("control"),
        FT_Vector.p("to")
    )

    FT_Error(
        "Stroker_CubicTo",

        FT_Stroker("stroker"),
        FT_Vector.p("control1"),
        FT_Vector.p("control2"),
        FT_Vector.p("to")
    )

    FT_Error(
        "Stroker_GetBorderCounts",

        FT_Stroker("stroker"),
        FT_StrokerBorder("border"),
        Check(1)..FT_UInt.p("anum_points"),
        Check(1)..FT_UInt.p("anum_contours")
    )

    void(
        "Stroker_ExportBorder",

        FT_Stroker("stroker"),
        FT_StrokerBorder("border"),
        FT_Outline.p("outline")
    )

    FT_Error(
        "Stroker_GetCounts",

        FT_Stroker("stroker"),
        Check(1)..FT_UInt.p("anum_points"),
        Check(1)..FT_UInt.p("anum_contours")
    )

    void(
        "Stroker_Export",

        FT_Stroker("stroker"),
        FT_Outline.p("outline")
    )

    void(
        "Stroker_Done",

        FT_Stroker("stroker")
    )

    FT_Error(
        "Glyph_Stroke",

        Check(1)..FT_Glyph.p("pglyph"),
        FT_Stroker("stroker"),
        FT_Bool("destroy")
    )

    FT_Error(
        "Glyph_StrokeBorder",

        Check(1)..FT_Glyph.p("pglyph"),
        FT_Stroker("stroker"),
        FT_Bool("inside"),
        FT_Bool("destroy")
    )

    // ftsynth.h

    void(
        "GlyphSlot_Embolden",

        FT_GlyphSlot("slot")
    )

    void(
        "GlyphSlot_AdjustWeight",

        FT_GlyphSlot("slot"),
        FT_Fixed("xdelta"),
        FT_Fixed("ydelta")
    )

    void(
        "GlyphSlot_Oblique",

        FT_GlyphSlot("slot")
    )

    void(
        "GlyphSlot_Slant",

        FT_GlyphSlot("slot"),
        FT_Fixed("xslant"),
        FT_Fixed("yslant")
    )

    // fttrigon.h

    ints(
        "ANGLE_PI".."180 << 16",
        "ANGLE_2PI".."FT_ANGLE_PI * 2",
        "ANGLE_PI2".."FT_ANGLE_PI / 2",
        "ANGLE_PI4".."FT_ANGLE_PI / 4"
    )

    FT_Fixed(
        "Sin",

        FT_Angle("angle")
    )

    FT_Fixed(
        "Cos",

        FT_Angle("angle")
    )

    FT_Fixed(
        "Tan",

        FT_Angle("angle")
    )

    FT_Angle(
        "Atan2",

        FT_Fixed("x"),
        FT_Fixed("y")
    )

    FT_Angle(
        "Angle_Diff",

        FT_Angle("angle1"),
        FT_Angle("angle2")
    )

    void(
        "Vector_Unit",

        FT_Vector.p("vec"),
        FT_Angle("angle")
    )

    void(
        "Vector_Rotate",

        FT_Vector.p("vec"),
        FT_Angle("angle")
    )

    FT_Fixed(
        "Vector_Length",

        FT_Vector.p("vec")
    )

    void(
        "Vector_Polarize",

        FT_Vector.p("vec"),
        Check(1)..FT_Fixed.p("length"),
        Check(1)..FT_Angle.p("angle")
    )

    void(
        "Vector_From_Polar",

        FT_Vector.p("vec"),
        FT_Fixed("length"),
        FT_Angle("angle")
    )

    // fttypes.h

    customMethod("""
    public static boolean FT_IS_EMPTY(FT_List list) {
        return list.head() == null;
    }""")

    // t1tables.h

    "T1_Blend_Flags".enum(
        "T1_BLEND_UNDERLINE_POSITION".."0",
        "T1_BLEND_UNDERLINE_THICKNESS",
        "T1_BLEND_ITALIC_ANGLE",
        "T1_BLEND_BLUE_VALUES",
        "T1_BLEND_OTHER_BLUES",
        "T1_BLEND_STANDARD_WIDTH",
        "T1_BLEND_STANDARD_HEIGHT",
        "T1_BLEND_STEM_SNAP_WIDTHS",
        "T1_BLEND_STEM_SNAP_HEIGHTS",
        "T1_BLEND_BLUE_SCALE",
        "T1_BLEND_BLUE_SHIFT",
        "T1_BLEND_FAMILY_BLUES",
        "T1_BLEND_FAMILY_OTHER_BLUES",
        "T1_BLEND_FORCE_BOLD",
        "T1_BLEND_MAX"
    ).noPrefix()

    FT_Int(
        "Has_PS_Glyph_Names",

        FT_Face("face")
    )

    FT_Error(
        "Get_PS_Font_Info",

        FT_Face("face"),
        PS_FontInfo("afont_info")
    )

    FT_Error(
        "Get_PS_Font_Private",

        FT_Face("face"),
        PS_Private("afont_private")
    )

    "T1_EncodingType".enum(
        "T1_ENCODING_TYPE_NONE".."0",
        "T1_ENCODING_TYPE_ARRAY",
        "T1_ENCODING_TYPE_STANDARD",
        "T1_ENCODING_TYPE_ISOLATIN1",
        "T1_ENCODING_TYPE_EXPERT"
    ).noPrefix()

    PS_Dict_Keys.values(
        "PS_DICT_FONT_TYPE".."0",
        "PS_DICT_FONT_MATRIX",
        "PS_DICT_FONT_BBOX",
        "PS_DICT_PAINT_TYPE",
        "PS_DICT_FONT_NAME",
        "PS_DICT_UNIQUE_ID",
        "PS_DICT_NUM_CHAR_STRINGS",
        "PS_DICT_CHAR_STRING_KEY",
        "PS_DICT_CHAR_STRING",
        "PS_DICT_ENCODING_TYPE",
        "PS_DICT_ENCODING_ENTRY",
        "PS_DICT_NUM_SUBRS",
        "PS_DICT_SUBR",
        "PS_DICT_STD_HW",
        "PS_DICT_STD_VW",
        "PS_DICT_NUM_BLUE_VALUES",
        "PS_DICT_BLUE_VALUE",
        "PS_DICT_BLUE_FUZZ",
        "PS_DICT_NUM_OTHER_BLUES",
        "PS_DICT_OTHER_BLUE",
        "PS_DICT_NUM_FAMILY_BLUES",
        "PS_DICT_FAMILY_BLUE",
        "PS_DICT_NUM_FAMILY_OTHER_BLUES",
        "PS_DICT_FAMILY_OTHER_BLUE",
        "PS_DICT_BLUE_SCALE",
        "PS_DICT_BLUE_SHIFT",
        "PS_DICT_NUM_STEM_SNAP_H",
        "PS_DICT_STEM_SNAP_H",
        "PS_DICT_NUM_STEM_SNAP_V",
        "PS_DICT_STEM_SNAP_V",
        "PS_DICT_FORCE_BOLD",
        "PS_DICT_RND_STEM_UP",
        "PS_DICT_MIN_FEATURE",
        "PS_DICT_LEN_IV",
        "PS_DICT_PASSWORD",
        "PS_DICT_LANGUAGE_GROUP",
        "PS_DICT_VERSION",
        "PS_DICT_NOTICE",
        "PS_DICT_FULL_NAME",
        "PS_DICT_FAMILY_NAME",
        "PS_DICT_WEIGHT",
        "PS_DICT_IS_FIXED_PITCH",
        "PS_DICT_UNDERLINE_POSITION",
        "PS_DICT_UNDERLINE_THICKNESS",
        "PS_DICT_FS_TYPE",
        "PS_DICT_ITALIC_ANGLE",
        "PS_DICT_MAX".."PS_DICT_ITALIC_ANGLE"
    ).noPrefix()

    FT_Long(
        "Get_PS_Font_Value",

        FT_Face("face"),
        PS_Dict_Keys("key"),
        FT_UInt("idx"),
        nullable..void.p("value"),
        AutoSize("value")..FT_Long("value_len")
    )

    // ttnameid.h

    ints(
        "TT_PLATFORM_APPLE_UNICODE".."0",
        "TT_PLATFORM_MACINTOSH".."1",
        "TT_PLATFORM_ISO".."2",
        "TT_PLATFORM_MICROSOFT".."3",
        "TT_PLATFORM_CUSTOM".."4",
        "TT_PLATFORM_ADOBE".."7"
    ).noPrefix()

    ints(
        "TT_APPLE_ID_DEFAULT".."0",
        "TT_APPLE_ID_UNICODE_1_1".."1",
        "TT_APPLE_ID_ISO_10646".."2",
        "TT_APPLE_ID_UNICODE_2_0".."3",
        "TT_APPLE_ID_UNICODE_32".."4",
        "TT_APPLE_ID_VARIANT_SELECTOR".."5",
        "TT_APPLE_ID_FULL_UNICODE".."6"
    ).noPrefix()

    ints(
        "TT_MAC_ID_ROMAN".."0",
        "TT_MAC_ID_JAPANESE".."1",
        "TT_MAC_ID_TRADITIONAL_CHINESE".."2",
        "TT_MAC_ID_KOREAN".."3",
        "TT_MAC_ID_ARABIC".."4",
        "TT_MAC_ID_HEBREW".."5",
        "TT_MAC_ID_GREEK".."6",
        "TT_MAC_ID_RUSSIAN".."7",
        "TT_MAC_ID_RSYMBOL".."8",
        "TT_MAC_ID_DEVANAGARI".."9",
        "TT_MAC_ID_GURMUKHI".."10",
        "TT_MAC_ID_GUJARATI".."11",
        "TT_MAC_ID_ORIYA".."12",
        "TT_MAC_ID_BENGALI".."13",
        "TT_MAC_ID_TAMIL".."14",
        "TT_MAC_ID_TELUGU".."15",
        "TT_MAC_ID_KANNADA".."16",
        "TT_MAC_ID_MALAYALAM".."17",
        "TT_MAC_ID_SINHALESE".."18",
        "TT_MAC_ID_BURMESE".."19",
        "TT_MAC_ID_KHMER".."20",
        "TT_MAC_ID_THAI".."21",
        "TT_MAC_ID_LAOTIAN".."22",
        "TT_MAC_ID_GEORGIAN".."23",
        "TT_MAC_ID_ARMENIAN".."24",
        "TT_MAC_ID_MALDIVIAN".."25",
        "TT_MAC_ID_SIMPLIFIED_CHINESE".."26",
        "TT_MAC_ID_TIBETAN".."27",
        "TT_MAC_ID_MONGOLIAN".."28",
        "TT_MAC_ID_GEEZ".."29",
        "TT_MAC_ID_SLAVIC".."30",
        "TT_MAC_ID_VIETNAMESE".."31",
        "TT_MAC_ID_SINDHI".."32",
        "TT_MAC_ID_UNINTERP".."33"
    ).noPrefix()

    ints(
        "TT_ISO_ID_7BIT_ASCII".."0",
        "TT_ISO_ID_10646".."1",
        "TT_ISO_ID_8859_1".."2"
    ).noPrefix()

    ints(
        "TT_MS_ID_SYMBOL_CS".."0",
        "TT_MS_ID_UNICODE_CS".."1",
        "TT_MS_ID_SJIS".."2",
        "TT_MS_ID_PRC".."3",
        "TT_MS_ID_BIG_5".."4",
        "TT_MS_ID_WANSUNG".."5",
        "TT_MS_ID_JOHAB".."6",
        "TT_MS_ID_UCS_4".."10"
    ).noPrefix()

    ints(
        "TT_ADOBE_ID_STANDARD".."0",
        "TT_ADOBE_ID_EXPERT".."1",
        "TT_ADOBE_ID_CUSTOM".."2",
        "TT_ADOBE_ID_LATIN_1".."3"
    ).noPrefix()

    ints(
        "TT_MAC_LANGID_ENGLISH".."0",
        "TT_MAC_LANGID_FRENCH".."1",
        "TT_MAC_LANGID_GERMAN".."2",
        "TT_MAC_LANGID_ITALIAN".."3",
        "TT_MAC_LANGID_DUTCH".."4",
        "TT_MAC_LANGID_SWEDISH".."5",
        "TT_MAC_LANGID_SPANISH".."6",
        "TT_MAC_LANGID_DANISH".."7",
        "TT_MAC_LANGID_PORTUGUESE".."8",
        "TT_MAC_LANGID_NORWEGIAN".."9",
        "TT_MAC_LANGID_HEBREW".."10",
        "TT_MAC_LANGID_JAPANESE".."11",
        "TT_MAC_LANGID_ARABIC".."12",
        "TT_MAC_LANGID_FINNISH".."13",
        "TT_MAC_LANGID_GREEK".."14",
        "TT_MAC_LANGID_ICELANDIC".."15",
        "TT_MAC_LANGID_MALTESE".."16",
        "TT_MAC_LANGID_TURKISH".."17",
        "TT_MAC_LANGID_CROATIAN".."18",
        "TT_MAC_LANGID_CHINESE_TRADITIONAL".."19",
        "TT_MAC_LANGID_URDU".."20",
        "TT_MAC_LANGID_HINDI".."21",
        "TT_MAC_LANGID_THAI".."22",
        "TT_MAC_LANGID_KOREAN".."23",
        "TT_MAC_LANGID_LITHUANIAN".."24",
        "TT_MAC_LANGID_POLISH".."25",
        "TT_MAC_LANGID_HUNGARIAN".."26",
        "TT_MAC_LANGID_ESTONIAN".."27",
        "TT_MAC_LANGID_LETTISH".."28",
        "TT_MAC_LANGID_SAAMISK".."29",
        "TT_MAC_LANGID_FAEROESE".."30",
        "TT_MAC_LANGID_FARSI".."31",
        "TT_MAC_LANGID_RUSSIAN".."32",
        "TT_MAC_LANGID_CHINESE_SIMPLIFIED".."33",
        "TT_MAC_LANGID_FLEMISH".."34",
        "TT_MAC_LANGID_IRISH".."35",
        "TT_MAC_LANGID_ALBANIAN".."36",
        "TT_MAC_LANGID_ROMANIAN".."37",
        "TT_MAC_LANGID_CZECH".."38",
        "TT_MAC_LANGID_SLOVAK".."39",
        "TT_MAC_LANGID_SLOVENIAN".."40",
        "TT_MAC_LANGID_YIDDISH".."41",
        "TT_MAC_LANGID_SERBIAN".."42",
        "TT_MAC_LANGID_MACEDONIAN".."43",
        "TT_MAC_LANGID_BULGARIAN".."44",
        "TT_MAC_LANGID_UKRAINIAN".."45",
        "TT_MAC_LANGID_BYELORUSSIAN".."46",
        "TT_MAC_LANGID_UZBEK".."47",
        "TT_MAC_LANGID_KAZAKH".."48",
        "TT_MAC_LANGID_AZERBAIJANI".."49",
        "TT_MAC_LANGID_AZERBAIJANI_CYRILLIC_SCRIPT".."50",
        "TT_MAC_LANGID_AZERBAIJANI_ARABIC_SCRIPT".."51",
        "TT_MAC_LANGID_ARMENIAN".."52",
        "TT_MAC_LANGID_GEORGIAN".."53",
        "TT_MAC_LANGID_MOLDAVIAN".."54",
        "TT_MAC_LANGID_KIRGHIZ".."55",
        "TT_MAC_LANGID_TAJIKI".."56",
        "TT_MAC_LANGID_TURKMEN".."57",
        "TT_MAC_LANGID_MONGOLIAN".."58",
        "TT_MAC_LANGID_MONGOLIAN_MONGOLIAN_SCRIPT".."59",
        "TT_MAC_LANGID_MONGOLIAN_CYRILLIC_SCRIPT".."60",
        "TT_MAC_LANGID_PASHTO".."61",
        "TT_MAC_LANGID_KURDISH".."62",
        "TT_MAC_LANGID_KASHMIRI".."63",
        "TT_MAC_LANGID_SINDHI".."64",
        "TT_MAC_LANGID_TIBETAN".."65",
        "TT_MAC_LANGID_NEPALI".."66",
        "TT_MAC_LANGID_SANSKRIT".."67",
        "TT_MAC_LANGID_MARATHI".."68",
        "TT_MAC_LANGID_BENGALI".."69",
        "TT_MAC_LANGID_ASSAMESE".."70",
        "TT_MAC_LANGID_GUJARATI".."71",
        "TT_MAC_LANGID_PUNJABI".."72",
        "TT_MAC_LANGID_ORIYA".."73",
        "TT_MAC_LANGID_MALAYALAM".."74",
        "TT_MAC_LANGID_KANNADA".."75",
        "TT_MAC_LANGID_TAMIL".."76",
        "TT_MAC_LANGID_TELUGU".."77",
        "TT_MAC_LANGID_SINHALESE".."78",
        "TT_MAC_LANGID_BURMESE".."79",
        "TT_MAC_LANGID_KHMER".."80",
        "TT_MAC_LANGID_LAO".."81",
        "TT_MAC_LANGID_VIETNAMESE".."82",
        "TT_MAC_LANGID_INDONESIAN".."83",
        "TT_MAC_LANGID_TAGALOG".."84",
        "TT_MAC_LANGID_MALAY_ROMAN_SCRIPT".."85",
        "TT_MAC_LANGID_MALAY_ARABIC_SCRIPT".."86",
        "TT_MAC_LANGID_AMHARIC".."87",
        "TT_MAC_LANGID_TIGRINYA".."88",
        "TT_MAC_LANGID_GALLA".."89",
        "TT_MAC_LANGID_SOMALI".."90",
        "TT_MAC_LANGID_SWAHILI".."91",
        "TT_MAC_LANGID_RUANDA".."92",
        "TT_MAC_LANGID_RUNDI".."93",
        "TT_MAC_LANGID_CHEWA".."94",
        "TT_MAC_LANGID_MALAGASY".."95",
        "TT_MAC_LANGID_ESPERANTO".."96",
        "TT_MAC_LANGID_WELSH".."128",
        "TT_MAC_LANGID_BASQUE".."129",
        "TT_MAC_LANGID_CATALAN".."130",
        "TT_MAC_LANGID_LATIN".."131",
        "TT_MAC_LANGID_QUECHUA".."132",
        "TT_MAC_LANGID_GUARANI".."133",
        "TT_MAC_LANGID_AYMARA".."134",
        "TT_MAC_LANGID_TATAR".."135",
        "TT_MAC_LANGID_UIGHUR".."136",
        "TT_MAC_LANGID_DZONGKHA".."137",
        "TT_MAC_LANGID_JAVANESE".."138",
        "TT_MAC_LANGID_SUNDANESE".."139",
        "TT_MAC_LANGID_GALICIAN".."140",
        "TT_MAC_LANGID_AFRIKAANS".."141",
        "TT_MAC_LANGID_BRETON".."142",
        "TT_MAC_LANGID_INUKTITUT".."143",
        "TT_MAC_LANGID_SCOTTISH_GAELIC".."144",
        "TT_MAC_LANGID_MANX_GAELIC".."145",
        "TT_MAC_LANGID_IRISH_GAELIC".."146",
        "TT_MAC_LANGID_TONGAN".."147",
        "TT_MAC_LANGID_GREEK_POLYTONIC".."148",
        "TT_MAC_LANGID_GREELANDIC".."149",
        "TT_MAC_LANGID_AZERBAIJANI_ROMAN_SCRIPT".."150",
    ).noPrefix()

    ints(
        "TT_MS_LANGID_ARABIC_SAUDI_ARABIA".."0x0401",
        "TT_MS_LANGID_ARABIC_IRAQ".."0x0801",
        "TT_MS_LANGID_ARABIC_EGYPT".."0x0C01",
        "TT_MS_LANGID_ARABIC_LIBYA".."0x1001",
        "TT_MS_LANGID_ARABIC_ALGERIA".."0x1401",
        "TT_MS_LANGID_ARABIC_MOROCCO".."0x1801",
        "TT_MS_LANGID_ARABIC_TUNISIA".."0x1C01",
        "TT_MS_LANGID_ARABIC_OMAN".."0x2001",
        "TT_MS_LANGID_ARABIC_YEMEN".."0x2401",
        "TT_MS_LANGID_ARABIC_SYRIA".."0x2801",
        "TT_MS_LANGID_ARABIC_JORDAN".."0x2C01",
        "TT_MS_LANGID_ARABIC_LEBANON".."0x3001",
        "TT_MS_LANGID_ARABIC_KUWAIT".."0x3401",
        "TT_MS_LANGID_ARABIC_UAE".."0x3801",
        "TT_MS_LANGID_ARABIC_BAHRAIN".."0x3C01",
        "TT_MS_LANGID_ARABIC_QATAR".."0x4001",
        "TT_MS_LANGID_BULGARIAN_BULGARIA".."0x0402",
        "TT_MS_LANGID_CATALAN_CATALAN".."0x0403",
        "TT_MS_LANGID_CHINESE_TAIWAN".."0x0404",
        "TT_MS_LANGID_CHINESE_PRC".."0x0804",
        "TT_MS_LANGID_CHINESE_HONG_KONG".."0x0C04",
        "TT_MS_LANGID_CHINESE_SINGAPORE".."0x1004",
        "TT_MS_LANGID_CHINESE_MACAO".."0x1404",
        "TT_MS_LANGID_CZECH_CZECH_REPUBLIC".."0x0405",
        "TT_MS_LANGID_DANISH_DENMARK".."0x0406",
        "TT_MS_LANGID_GERMAN_GERMANY".."0x0407",
        "TT_MS_LANGID_GERMAN_SWITZERLAND".."0x0807",
        "TT_MS_LANGID_GERMAN_AUSTRIA".."0x0C07",
        "TT_MS_LANGID_GERMAN_LUXEMBOURG".."0x1007",
        "TT_MS_LANGID_GERMAN_LIECHTENSTEIN".."0x1407",
        "TT_MS_LANGID_GREEK_GREECE".."0x0408",
        "TT_MS_LANGID_ENGLISH_UNITED_STATES".."0x0409",
        "TT_MS_LANGID_ENGLISH_UNITED_KINGDOM".."0x0809",
        "TT_MS_LANGID_ENGLISH_AUSTRALIA".."0x0C09",
        "TT_MS_LANGID_ENGLISH_CANADA".."0x1009",
        "TT_MS_LANGID_ENGLISH_NEW_ZEALAND".."0x1409",
        "TT_MS_LANGID_ENGLISH_IRELAND".."0x1809",
        "TT_MS_LANGID_ENGLISH_SOUTH_AFRICA".."0x1C09",
        "TT_MS_LANGID_ENGLISH_JAMAICA".."0x2009",
        "TT_MS_LANGID_ENGLISH_CARIBBEAN".."0x2409",
        "TT_MS_LANGID_ENGLISH_BELIZE".."0x2809",
        "TT_MS_LANGID_ENGLISH_TRINIDAD".."0x2C09",
        "TT_MS_LANGID_ENGLISH_ZIMBABWE".."0x3009",
        "TT_MS_LANGID_ENGLISH_PHILIPPINES".."0x3409",
        "TT_MS_LANGID_ENGLISH_INDIA".."0x4009",
        "TT_MS_LANGID_ENGLISH_MALAYSIA".."0x4409",
        "TT_MS_LANGID_ENGLISH_SINGAPORE".."0x4809",
        "TT_MS_LANGID_SPANISH_SPAIN_TRADITIONAL_SORT".."0x040A",
        "TT_MS_LANGID_SPANISH_MEXICO".."0x080A",
        "TT_MS_LANGID_SPANISH_SPAIN_MODERN_SORT".."0x0C0A",
        "TT_MS_LANGID_SPANISH_GUATEMALA".."0x100A",
        "TT_MS_LANGID_SPANISH_COSTA_RICA".."0x140A",
        "TT_MS_LANGID_SPANISH_PANAMA".."0x180A",
        "TT_MS_LANGID_SPANISH_DOMINICAN_REPUBLIC".."0x1C0A",
        "TT_MS_LANGID_SPANISH_VENEZUELA".."0x200A",
        "TT_MS_LANGID_SPANISH_COLOMBIA".."0x240A",
        "TT_MS_LANGID_SPANISH_PERU".."0x280A",
        "TT_MS_LANGID_SPANISH_ARGENTINA".."0x2C0A",
        "TT_MS_LANGID_SPANISH_ECUADOR".."0x300A",
        "TT_MS_LANGID_SPANISH_CHILE".."0x340A",
        "TT_MS_LANGID_SPANISH_URUGUAY".."0x380A",
        "TT_MS_LANGID_SPANISH_PARAGUAY".."0x3C0A",
        "TT_MS_LANGID_SPANISH_BOLIVIA".."0x400A",
        "TT_MS_LANGID_SPANISH_EL_SALVADOR".."0x440A",
        "TT_MS_LANGID_SPANISH_HONDURAS".."0x480A",
        "TT_MS_LANGID_SPANISH_NICARAGUA".."0x4C0A",
        "TT_MS_LANGID_SPANISH_PUERTO_RICO".."0x500A",
        "TT_MS_LANGID_SPANISH_UNITED_STATES".."0x540A",
        "TT_MS_LANGID_FINNISH_FINLAND".."0x040B",
        "TT_MS_LANGID_FRENCH_FRANCE".."0x040C",
        "TT_MS_LANGID_FRENCH_BELGIUM".."0x080C",
        "TT_MS_LANGID_FRENCH_CANADA".."0x0C0C",
        "TT_MS_LANGID_FRENCH_SWITZERLAND".."0x100C",
        "TT_MS_LANGID_FRENCH_LUXEMBOURG".."0x140C",
        "TT_MS_LANGID_FRENCH_MONACO".."0x180C",
        "TT_MS_LANGID_HEBREW_ISRAEL".."0x040D",
        "TT_MS_LANGID_HUNGARIAN_HUNGARY".."0x040E",
        "TT_MS_LANGID_ICELANDIC_ICELAND".."0x040F",
        "TT_MS_LANGID_ITALIAN_ITALY".."0x0410",
        "TT_MS_LANGID_ITALIAN_SWITZERLAND".."0x0810",
        "TT_MS_LANGID_JAPANESE_JAPAN".."0x0411",
        "TT_MS_LANGID_KOREAN_KOREA".."0x0412",
        "TT_MS_LANGID_DUTCH_NETHERLANDS".."0x0413",
        "TT_MS_LANGID_DUTCH_BELGIUM".."0x0813",
        "TT_MS_LANGID_NORWEGIAN_NORWAY_BOKMAL".."0x0414",
        "TT_MS_LANGID_NORWEGIAN_NORWAY_NYNORSK".."0x0814",
        "TT_MS_LANGID_POLISH_POLAND".."0x0415",
        "TT_MS_LANGID_PORTUGUESE_BRAZIL".."0x0416",
        "TT_MS_LANGID_PORTUGUESE_PORTUGAL".."0x0816",
        "TT_MS_LANGID_ROMANSH_SWITZERLAND".."0x0417",
        "TT_MS_LANGID_ROMANIAN_ROMANIA".."0x0418",
        "TT_MS_LANGID_RUSSIAN_RUSSIA".."0x0419",
        "TT_MS_LANGID_CROATIAN_CROATIA".."0x041A",
        "TT_MS_LANGID_SERBIAN_SERBIA_LATIN".."0x081A",
        "TT_MS_LANGID_SERBIAN_SERBIA_CYRILLIC".."0x0C1A",
        "TT_MS_LANGID_CROATIAN_BOSNIA_HERZEGOVINA".."0x101A",
        "TT_MS_LANGID_BOSNIAN_BOSNIA_HERZEGOVINA".."0x141A",
        "TT_MS_LANGID_SERBIAN_BOSNIA_HERZ_LATIN".."0x181A",
        "TT_MS_LANGID_SERBIAN_BOSNIA_HERZ_CYRILLIC".."0x1C1A",
        "TT_MS_LANGID_BOSNIAN_BOSNIA_HERZ_CYRILLIC".."0x201A",
        "TT_MS_LANGID_SLOVAK_SLOVAKIA".."0x041B",
        "TT_MS_LANGID_ALBANIAN_ALBANIA".."0x041C",
        "TT_MS_LANGID_SWEDISH_SWEDEN".."0x041D",
        "TT_MS_LANGID_SWEDISH_FINLAND".."0x081D",
        "TT_MS_LANGID_THAI_THAILAND".."0x041E",
        "TT_MS_LANGID_TURKISH_TURKEY".."0x041F",
        "TT_MS_LANGID_URDU_PAKISTAN".."0x0420",
        "TT_MS_LANGID_INDONESIAN_INDONESIA".."0x0421",
        "TT_MS_LANGID_UKRAINIAN_UKRAINE".."0x0422",
        "TT_MS_LANGID_BELARUSIAN_BELARUS".."0x0423",
        "TT_MS_LANGID_SLOVENIAN_SLOVENIA".."0x0424",
        "TT_MS_LANGID_ESTONIAN_ESTONIA".."0x0425",
        "TT_MS_LANGID_LATVIAN_LATVIA".."0x0426",
        "TT_MS_LANGID_LITHUANIAN_LITHUANIA".."0x0427",
        "TT_MS_LANGID_TAJIK_TAJIKISTAN".."0x0428",
        "TT_MS_LANGID_VIETNAMESE_VIET_NAM".."0x042A",
        "TT_MS_LANGID_ARMENIAN_ARMENIA".."0x042B",
        "TT_MS_LANGID_AZERI_AZERBAIJAN_LATIN".."0x042C",
        "TT_MS_LANGID_AZERI_AZERBAIJAN_CYRILLIC".."0x082C",
        "TT_MS_LANGID_BASQUE_BASQUE".."0x042D",
        "TT_MS_LANGID_UPPER_SORBIAN_GERMANY".."0x042E",
        "TT_MS_LANGID_LOWER_SORBIAN_GERMANY".."0x082E",
        "TT_MS_LANGID_MACEDONIAN_MACEDONIA".."0x042F",
        "TT_MS_LANGID_SETSWANA_SOUTH_AFRICA".."0x0432",
        "TT_MS_LANGID_ISIXHOSA_SOUTH_AFRICA".."0x0434",
        "TT_MS_LANGID_ISIZULU_SOUTH_AFRICA".."0x0435",
        "TT_MS_LANGID_AFRIKAANS_SOUTH_AFRICA".."0x0436",
        "TT_MS_LANGID_GEORGIAN_GEORGIA".."0x0437",
        "TT_MS_LANGID_FAEROESE_FAEROE_ISLANDS".."0x0438",
        "TT_MS_LANGID_HINDI_INDIA".."0x0439",
        "TT_MS_LANGID_MALTESE_MALTA".."0x043A",
        "TT_MS_LANGID_SAMI_NORTHERN_NORWAY".."0x043B",
        "TT_MS_LANGID_SAMI_NORTHERN_SWEDEN".."0x083B",
        "TT_MS_LANGID_SAMI_NORTHERN_FINLAND".."0x0C3B",
        "TT_MS_LANGID_SAMI_LULE_NORWAY".."0x103B",
        "TT_MS_LANGID_SAMI_LULE_SWEDEN".."0x143B",
        "TT_MS_LANGID_SAMI_SOUTHERN_NORWAY".."0x183B",
        "TT_MS_LANGID_SAMI_SOUTHERN_SWEDEN".."0x1C3B",
        "TT_MS_LANGID_SAMI_SKOLT_FINLAND".."0x203B",
        "TT_MS_LANGID_SAMI_INARI_FINLAND".."0x243B",
        "TT_MS_LANGID_IRISH_IRELAND".."0x083C",
        "TT_MS_LANGID_MALAY_MALAYSIA".."0x043E",
        "TT_MS_LANGID_MALAY_BRUNEI_DARUSSALAM".."0x083E",
        "TT_MS_LANGID_KAZAKH_KAZAKHSTAN".."0x043F",
        "TT_MS_LANGID_KYRGYZ_KYRGYZSTAN".."0x0440",
        "TT_MS_LANGID_KISWAHILI_KENYA".."0x0441",
        "TT_MS_LANGID_TURKMEN_TURKMENISTAN".."0x0442",
        "TT_MS_LANGID_UZBEK_UZBEKISTAN_LATIN".."0x0443",
        "TT_MS_LANGID_UZBEK_UZBEKISTAN_CYRILLIC".."0x0843",
        "TT_MS_LANGID_TATAR_RUSSIA".."0x0444",
        "TT_MS_LANGID_BENGALI_INDIA".."0x0445",
        "TT_MS_LANGID_BENGALI_BANGLADESH".."0x0845",
        "TT_MS_LANGID_PUNJABI_INDIA".."0x0446",
        "TT_MS_LANGID_GUJARATI_INDIA".."0x0447",
        "TT_MS_LANGID_ODIA_INDIA".."0x0448",
        "TT_MS_LANGID_TAMIL_INDIA".."0x0449",
        "TT_MS_LANGID_TELUGU_INDIA".."0x044A",
        "TT_MS_LANGID_KANNADA_INDIA".."0x044B",
        "TT_MS_LANGID_MALAYALAM_INDIA".."0x044C",
        "TT_MS_LANGID_ASSAMESE_INDIA".."0x044D",
        "TT_MS_LANGID_MARATHI_INDIA".."0x044E",
        "TT_MS_LANGID_SANSKRIT_INDIA".."0x044F",
        "TT_MS_LANGID_MONGOLIAN_MONGOLIA".."0x0450",
        "TT_MS_LANGID_MONGOLIAN_PRC".."0x0850",
        "TT_MS_LANGID_TIBETAN_PRC".."0x0451",
        "TT_MS_LANGID_WELSH_UNITED_KINGDOM".."0x0452",
        "TT_MS_LANGID_KHMER_CAMBODIA".."0x0453",
        "TT_MS_LANGID_LAO_LAOS".."0x0454",
        "TT_MS_LANGID_GALICIAN_GALICIAN".."0x0456",
        "TT_MS_LANGID_KONKANI_INDIA".."0x0457",
        "TT_MS_LANGID_SYRIAC_SYRIA".."0x045A",
        "TT_MS_LANGID_SINHALA_SRI_LANKA".."0x045B",
        "TT_MS_LANGID_INUKTITUT_CANADA".."0x045D",
        "TT_MS_LANGID_INUKTITUT_CANADA_LATIN".."0x085D",
        "TT_MS_LANGID_AMHARIC_ETHIOPIA".."0x045E",
        "TT_MS_LANGID_TAMAZIGHT_ALGERIA".."0x085F",
        "TT_MS_LANGID_NEPALI_NEPAL".."0x0461",
        "TT_MS_LANGID_FRISIAN_NETHERLANDS".."0x0462",
        "TT_MS_LANGID_PASHTO_AFGHANISTAN".."0x0463",
        "TT_MS_LANGID_FILIPINO_PHILIPPINES".."0x0464",
        "TT_MS_LANGID_DHIVEHI_MALDIVES".."0x0465",
        "TT_MS_LANGID_HAUSA_NIGERIA".."0x0468",
        "TT_MS_LANGID_YORUBA_NIGERIA".."0x046A",
        "TT_MS_LANGID_QUECHUA_BOLIVIA".."0x046B",
        "TT_MS_LANGID_QUECHUA_ECUADOR".."0x086B",
        "TT_MS_LANGID_QUECHUA_PERU".."0x0C6B",
        "TT_MS_LANGID_SESOTHO_SA_LEBOA_SOUTH_AFRICA".."0x046C",
        "TT_MS_LANGID_BASHKIR_RUSSIA".."0x046D",
        "TT_MS_LANGID_LUXEMBOURGISH_LUXEMBOURG".."0x046E",
        "TT_MS_LANGID_GREENLANDIC_GREENLAND".."0x046F",
        "TT_MS_LANGID_IGBO_NIGERIA".."0x0470",
        "TT_MS_LANGID_YI_PRC".."0x0478",
        "TT_MS_LANGID_MAPUDUNGUN_CHILE".."0x047A",
        "TT_MS_LANGID_MOHAWK_MOHAWK".."0x047C",
        "TT_MS_LANGID_BRETON_FRANCE".."0x047E",
        "TT_MS_LANGID_UIGHUR_PRC".."0x0480",
        "TT_MS_LANGID_MAORI_NEW_ZEALAND".."0x0481",
        "TT_MS_LANGID_OCCITAN_FRANCE".."0x0482",
        "TT_MS_LANGID_CORSICAN_FRANCE".."0x0483",
        "TT_MS_LANGID_ALSATIAN_FRANCE".."0x0484",
        "TT_MS_LANGID_YAKUT_RUSSIA".."0x0485",
        "TT_MS_LANGID_KICHE_GUATEMALA".."0x0486",
        "TT_MS_LANGID_KINYARWANDA_RWANDA".."0x0487",
        "TT_MS_LANGID_WOLOF_SENEGAL".."0x0488",
        "TT_MS_LANGID_DARI_AFGHANISTAN".."0x048C"
    ).noPrefix()

    ints(
        "TT_NAME_ID_COPYRIGHT".."0",
        "TT_NAME_ID_FONT_FAMILY".."1",
        "TT_NAME_ID_FONT_SUBFAMILY".."2",
        "TT_NAME_ID_UNIQUE_ID".."3",
        "TT_NAME_ID_FULL_NAME".."4",
        "TT_NAME_ID_VERSION_STRING".."5",
        "TT_NAME_ID_PS_NAME".."6",
        "TT_NAME_ID_TRADEMARK".."7",
        "TT_NAME_ID_MANUFACTURER".."8",
        "TT_NAME_ID_DESIGNER".."9",
        "TT_NAME_ID_DESCRIPTION".."10",
        "TT_NAME_ID_VENDOR_URL".."11",
        "TT_NAME_ID_DESIGNER_URL".."12",
        "TT_NAME_ID_LICENSE".."13",
        "TT_NAME_ID_LICENSE_URL".."14",
        "TT_NAME_ID_TYPOGRAPHIC_FAMILY".."16",
        "TT_NAME_ID_TYPOGRAPHIC_SUBFAMILY".."17",
        "TT_NAME_ID_MAC_FULL_NAME".."18",
        "TT_NAME_ID_SAMPLE_TEXT".."19",
        "TT_NAME_ID_CID_FINDFONT_NAME".."20",
        "TT_NAME_ID_WWS_FAMILY".."21",
        "TT_NAME_ID_WWS_SUBFAMILY".."22",
        "TT_NAME_ID_LIGHT_BACKGROUND".."23",
        "TT_NAME_ID_DARK_BACKGROUND".."24",
        "TT_NAME_ID_VARIATIONS_PREFIX".."25"
    ).noPrefix()

    ints(
        "TT_UCR_BASIC_LATIN".."1 <<  0",
        "TT_UCR_LATIN1_SUPPLEMENT".."1 <<  1",
        "TT_UCR_LATIN_EXTENDED_A".."1 <<  2",
        "TT_UCR_LATIN_EXTENDED_B".."1 <<  3",
        "TT_UCR_IPA_EXTENSIONS".."1 <<  4",
        "TT_UCR_SPACING_MODIFIER".."1 <<  5",
        "TT_UCR_COMBINING_DIACRITICAL_MARKS".."1 <<  6",
        "TT_UCR_GREEK".."1 <<  7",
        "TT_UCR_COPTIC".."1 <<  8",
        "TT_UCR_CYRILLIC".."1 <<  9",
        "TT_UCR_ARMENIAN".."1 << 10",
        "TT_UCR_HEBREW".."1 << 11",
        "TT_UCR_VAI".."1 << 12",
        "TT_UCR_ARABIC".."1 << 13",
        "TT_UCR_NKO".."1 << 14",
        "TT_UCR_DEVANAGARI".."1 << 15",
        "TT_UCR_BENGALI".."1 << 16",
        "TT_UCR_GURMUKHI".."1 << 17",
        "TT_UCR_GUJARATI".."1 << 18",
        "TT_UCR_ORIYA".."1 << 19",
        "TT_UCR_TAMIL".."1 << 20",
        "TT_UCR_TELUGU".."1 << 21",
        "TT_UCR_KANNADA".."1 << 22",
        "TT_UCR_MALAYALAM".."1 << 23",
        "TT_UCR_THAI".."1 << 24",
        "TT_UCR_LAO".."1 << 25",
        "TT_UCR_GEORGIAN".."1 << 26",
        "TT_UCR_BALINESE".."1 << 27",
        "TT_UCR_HANGUL_JAMO".."1 << 28",
        "TT_UCR_LATIN_EXTENDED_ADDITIONAL".."1 << 29",
        "TT_UCR_GREEK_EXTENDED".."1 << 30",
        "TT_UCR_GENERAL_PUNCTUATION".."1 << 31",
        "TT_UCR_SUPERSCRIPTS_SUBSCRIPTS".."1 <<  0",
        "TT_UCR_CURRENCY_SYMBOLS".."1 <<  1",
        "TT_UCR_COMBINING_DIACRITICAL_MARKS_SYMB".."1 <<  2",
        "TT_UCR_LETTERLIKE_SYMBOLS".."1 <<  3",
        "TT_UCR_NUMBER_FORMS".."1 <<  4",
        "TT_UCR_ARROWS".."1 <<  5",
        "TT_UCR_MATHEMATICAL_OPERATORS".."1 <<  6",
        "TT_UCR_MISCELLANEOUS_TECHNICAL".."1 <<  7",
        "TT_UCR_CONTROL_PICTURES".."1 <<  8",
        "TT_UCR_OCR".."1 <<  9",
        "TT_UCR_ENCLOSED_ALPHANUMERICS".."1 << 10",
        "TT_UCR_BOX_DRAWING".."1 << 11",
        "TT_UCR_BLOCK_ELEMENTS".."1 << 12",
        "TT_UCR_GEOMETRIC_SHAPES".."1 << 13",
        "TT_UCR_MISCELLANEOUS_SYMBOLS".."1 << 14",
        "TT_UCR_DINGBATS".."1 << 15",
        "TT_UCR_CJK_SYMBOLS".."1 << 16",
        "TT_UCR_HIRAGANA".."1 << 17",
        "TT_UCR_KATAKANA".."1 << 18",
        "TT_UCR_BOPOMOFO".."1 << 19",
        "TT_UCR_HANGUL_COMPATIBILITY_JAMO".."1 << 20",
        "TT_UCR_CJK_MISC".."1 << 21",
        "TT_UCR_ENCLOSED_CJK_LETTERS_MONTHS".."1 << 22",
        "TT_UCR_CJK_COMPATIBILITY".."1 << 23",
        "TT_UCR_HANGUL".."1 << 24",
        "TT_UCR_SURROGATES".."1 << 25",
        "TT_UCR_PHOENICIAN".."1 << 26",
        "TT_UCR_CJK_UNIFIED_IDEOGRAPHS".."1 << 27",
        "TT_UCR_PRIVATE_USE".."1 << 28",
        "TT_UCR_CJK_COMPATIBILITY_IDEOGRAPHS".."1 << 29",
        "TT_UCR_ALPHABETIC_PRESENTATION_FORMS".."1 << 30",
        "TT_UCR_ARABIC_PRESENTATION_FORMS_A".."1 << 31",
        "TT_UCR_COMBINING_HALF_MARKS".."1 <<  0",
        "TT_UCR_CJK_COMPATIBILITY_FORMS".."1 <<  1",
        "TT_UCR_SMALL_FORM_VARIANTS".."1 <<  2",
        "TT_UCR_ARABIC_PRESENTATION_FORMS_B".."1 <<  3",
        "TT_UCR_HALFWIDTH_FULLWIDTH_FORMS".."1 <<  4",
        "TT_UCR_SPECIALS".."1 <<  5",
        "TT_UCR_TIBETAN".."1 <<  6",
        "TT_UCR_SYRIAC".."1 <<  7",
        "TT_UCR_THAANA".."1 <<  8",
        "TT_UCR_SINHALA".."1 <<  9",
        "TT_UCR_MYANMAR".."1 << 10",
        "TT_UCR_ETHIOPIC".."1 << 11",
        "TT_UCR_CHEROKEE".."1 << 12",
        "TT_UCR_CANADIAN_ABORIGINAL_SYLLABICS".."1 << 13",
        "TT_UCR_OGHAM".."1 << 14",
        "TT_UCR_RUNIC".."1 << 15",
        "TT_UCR_KHMER".."1 << 16",
        "TT_UCR_MONGOLIAN".."1 << 17",
        "TT_UCR_BRAILLE".."1 << 18",
        "TT_UCR_YI".."1 << 19",
        "TT_UCR_PHILIPPINE".."1 << 20",
        "TT_UCR_OLD_ITALIC".."1 << 21",
        "TT_UCR_GOTHIC".."1 << 22",
        "TT_UCR_DESERET".."1 << 23",
        "TT_UCR_MUSICAL_SYMBOLS".."1 << 24",
        "TT_UCR_MATH_ALPHANUMERIC_SYMBOLS".."1 << 25",
        "TT_UCR_PRIVATE_USE_SUPPLEMENTARY".."1 << 26",
        "TT_UCR_VARIATION_SELECTORS".."1 << 27",
        "TT_UCR_TAGS".."1 << 28",
        "TT_UCR_LIMBU".."1 << 29",
        "TT_UCR_TAI_LE".."1 << 30",
        "TT_UCR_NEW_TAI_LUE".."1 << 31",
        "TT_UCR_BUGINESE".."1 <<  0",
        "TT_UCR_GLAGOLITIC".."1 <<  1",
        "TT_UCR_TIFINAGH".."1 <<  2",
        "TT_UCR_YIJING".."1 <<  3",
        "TT_UCR_SYLOTI_NAGRI".."1 <<  4",
        "TT_UCR_LINEAR_B".."1 <<  5",
        "TT_UCR_ANCIENT_GREEK_NUMBERS".."1 <<  6",
        "TT_UCR_UGARITIC".."1 <<  7",
        "TT_UCR_OLD_PERSIAN".."1 <<  8",
        "TT_UCR_SHAVIAN".."1 <<  9",
        "TT_UCR_OSMANYA".."1 << 10",
        "TT_UCR_CYPRIOT_SYLLABARY".."1 << 11",
        "TT_UCR_KHAROSHTHI".."1 << 12",
        "TT_UCR_TAI_XUAN_JING".."1 << 13",
        "TT_UCR_CUNEIFORM".."1 << 14",
        "TT_UCR_COUNTING_ROD_NUMERALS".."1 << 15",
        "TT_UCR_SUNDANESE".."1 << 16",
        "TT_UCR_LEPCHA".."1 << 17",
        "TT_UCR_OL_CHIKI".."1 << 18",
        "TT_UCR_SAURASHTRA".."1 << 19",
        "TT_UCR_KAYAH_LI".."1 << 20",
        "TT_UCR_REJANG".."1 << 21",
        "TT_UCR_CHAM".."1 << 22",
        "TT_UCR_ANCIENT_SYMBOLS".."1 << 23",
        "TT_UCR_PHAISTOS_DISC".."1 << 24",
        "TT_UCR_OLD_ANATOLIAN".."1 << 25",
        "TT_UCR_GAME_TILES".."1 << 26"
    ).noPrefix()

    // tttables.h

    FT_Sfnt_Tag.values(
        "SFNT_HEAD".."0",
        "SFNT_MAXP",
        "SFNT_OS2",
        "SFNT_HHEA",
        "SFNT_VHEA",
        "SFNT_POST",
        "SFNT_PCLT",
        "SFNT_MAX"
    )

    opaque_p(
        "Get_Sfnt_Table",

        FT_Face("face"),
        FT_Sfnt_Tag("tag")
    )

    FT_Error(
        "Load_Sfnt_Table",

        FT_Face("face"),
        FT_ULong("tag"),
        FT_Long("offset"),
        Unsafe..nullable..FT_Byte.p("buffer"),
        Check(1)..nullable..FT_ULong.p("length")
    )

    FT_Error(
        "Sfnt_Table_Info",

        FT_Face("face"),
        FT_UInt("table_index"),
        Unsafe..nullable..FT_ULong.p("tag"),
        Check(1)..nullable..FT_ULong.p("length")
    )

    FT_ULong(
        "Get_CMap_Language_ID",

        FT_CharMap("charmap")
    )

    FT_Long(
        "Get_CMap_Format",

        FT_CharMap("charmap")
    )

    // tttags.h

    ints(
        "TTAG_avar".."FT_MAKE_TAG( 'a', 'v', 'a', 'r' )",
        "TTAG_BASE".."FT_MAKE_TAG( 'B', 'A', 'S', 'E' )",
        "TTAG_bdat".."FT_MAKE_TAG( 'b', 'd', 'a', 't' )",
        "TTAG_BDF".."FT_MAKE_TAG( 'B', 'D', 'F', ' ' )",
        "TTAG_bhed".."FT_MAKE_TAG( 'b', 'h', 'e', 'd' )",
        "TTAG_bloc".."FT_MAKE_TAG( 'b', 'l', 'o', 'c' )",
        "TTAG_bsln".."FT_MAKE_TAG( 'b', 's', 'l', 'n' )",
        "TTAG_CBDT".."FT_MAKE_TAG( 'C', 'B', 'D', 'T' )",
        "TTAG_CBLC".."FT_MAKE_TAG( 'C', 'B', 'L', 'C' )",
        "TTAG_CFF".."FT_MAKE_TAG( 'C', 'F', 'F', ' ' )",
        "TTAG_CFF2".."FT_MAKE_TAG( 'C', 'F', 'F', '2' )",
        "TTAG_CID".."FT_MAKE_TAG( 'C', 'I', 'D', ' ' )",
        "TTAG_cmap".."FT_MAKE_TAG( 'c', 'm', 'a', 'p' )",
        "TTAG_COLR".."FT_MAKE_TAG( 'C', 'O', 'L', 'R' )",
        "TTAG_CPAL".."FT_MAKE_TAG( 'C', 'P', 'A', 'L' )",
        "TTAG_cvar".."FT_MAKE_TAG( 'c', 'v', 'a', 'r' )",
        "TTAG_cvt".."FT_MAKE_TAG( 'c', 'v', 't', ' ' )",
        "TTAG_DMAP".."FT_MAKE_TAG( 'D', 'M', 'A', 'P' )",
        "TTAG_DSIG".."FT_MAKE_TAG( 'D', 'S', 'I', 'G' )",
        "TTAG_EBDT".."FT_MAKE_TAG( 'E', 'B', 'D', 'T' )",
        "TTAG_EBLC".."FT_MAKE_TAG( 'E', 'B', 'L', 'C' )",
        "TTAG_EBSC".."FT_MAKE_TAG( 'E', 'B', 'S', 'C' )",
        "TTAG_feat".."FT_MAKE_TAG( 'f', 'e', 'a', 't' )",
        "TTAG_FOND".."FT_MAKE_TAG( 'F', 'O', 'N', 'D' )",
        "TTAG_fpgm".."FT_MAKE_TAG( 'f', 'p', 'g', 'm' )",
        "TTAG_fvar".."FT_MAKE_TAG( 'f', 'v', 'a', 'r' )",
        "TTAG_gasp".."FT_MAKE_TAG( 'g', 'a', 's', 'p' )",
        "TTAG_GDEF".."FT_MAKE_TAG( 'G', 'D', 'E', 'F' )",
        "TTAG_glyf".."FT_MAKE_TAG( 'g', 'l', 'y', 'f' )",
        "TTAG_GLYF".."FT_MAKE_TAG( 'G', 'L', 'Y', 'F' )",
        "TTAG_GPOS".."FT_MAKE_TAG( 'G', 'P', 'O', 'S' )",
        "TTAG_GSUB".."FT_MAKE_TAG( 'G', 'S', 'U', 'B' )",
        "TTAG_gvar".."FT_MAKE_TAG( 'g', 'v', 'a', 'r' )",
        "TTAG_GVAR".."FT_MAKE_TAG( 'G', 'V', 'A', 'R' )",
        "TTAG_HVAR".."FT_MAKE_TAG( 'H', 'V', 'A', 'R' )",
        "TTAG_hdmx".."FT_MAKE_TAG( 'h', 'd', 'm', 'x' )",
        "TTAG_head".."FT_MAKE_TAG( 'h', 'e', 'a', 'd' )",
        "TTAG_hhea".."FT_MAKE_TAG( 'h', 'h', 'e', 'a' )",
        "TTAG_HHEA".."FT_MAKE_TAG( 'H', 'H', 'E', 'A' )",
        "TTAG_hmtx".."FT_MAKE_TAG( 'h', 'm', 't', 'x' )",
        "TTAG_HMTX".."FT_MAKE_TAG( 'H', 'M', 'T', 'X' )",
        "TTAG_hvgl".."FT_MAKE_TAG( 'h', 'v', 'g', 'l' )",
        "TTAG_hvpm".."FT_MAKE_TAG( 'h', 'v', 'p', 'm' )",
        "TTAG_JSTF".."FT_MAKE_TAG( 'J', 'S', 'T', 'F' )",
        "TTAG_just".."FT_MAKE_TAG( 'j', 'u', 's', 't' )",
        "TTAG_kern".."FT_MAKE_TAG( 'k', 'e', 'r', 'n' )",
        "TTAG_lcar".."FT_MAKE_TAG( 'l', 'c', 'a', 'r' )",
        "TTAG_loca".."FT_MAKE_TAG( 'l', 'o', 'c', 'a' )",
        "TTAG_LOCA".."FT_MAKE_TAG( 'L', 'O', 'C', 'A' )",
        "TTAG_LTSH".."FT_MAKE_TAG( 'L', 'T', 'S', 'H' )",
        "TTAG_LWFN".."FT_MAKE_TAG( 'L', 'W', 'F', 'N' )",
        "TTAG_MATH".."FT_MAKE_TAG( 'M', 'A', 'T', 'H' )",
        "TTAG_maxp".."FT_MAKE_TAG( 'm', 'a', 'x', 'p' )",
        "TTAG_MAXP".."FT_MAKE_TAG( 'M', 'A', 'X', 'P' )",
        "TTAG_META".."FT_MAKE_TAG( 'M', 'E', 'T', 'A' )",
        "TTAG_MMFX".."FT_MAKE_TAG( 'M', 'M', 'F', 'X' )",
        "TTAG_MMSD".."FT_MAKE_TAG( 'M', 'M', 'S', 'D' )",
        "TTAG_mort".."FT_MAKE_TAG( 'm', 'o', 'r', 't' )",
        "TTAG_morx".."FT_MAKE_TAG( 'm', 'o', 'r', 'x' )",
        "TTAG_MVAR".."FT_MAKE_TAG( 'M', 'V', 'A', 'R' )",
        "TTAG_name".."FT_MAKE_TAG( 'n', 'a', 'm', 'e' )",
        "TTAG_opbd".."FT_MAKE_TAG( 'o', 'p', 'b', 'd' )",
        "TTAG_OS2".."FT_MAKE_TAG( 'O', 'S', '/', '2' )",
        "TTAG_OTTO".."FT_MAKE_TAG( 'O', 'T', 'T', 'O' )",
        "TTAG_PCLT".."FT_MAKE_TAG( 'P', 'C', 'L', 'T' )",
        "TTAG_POST".."FT_MAKE_TAG( 'P', 'O', 'S', 'T' )",
        "TTAG_post".."FT_MAKE_TAG( 'p', 'o', 's', 't' )",
        "TTAG_prep".."FT_MAKE_TAG( 'p', 'r', 'e', 'p' )",
        "TTAG_prop".."FT_MAKE_TAG( 'p', 'r', 'o', 'p' )",
        "TTAG_sbix".."FT_MAKE_TAG( 's', 'b', 'i', 'x' )",
        "TTAG_sfnt".."FT_MAKE_TAG( 's', 'f', 'n', 't' )",
        "TTAG_SING".."FT_MAKE_TAG( 'S', 'I', 'N', 'G' )",
        "TTAG_SVG".."FT_MAKE_TAG( 'S', 'V', 'G', ' ' )",
        "TTAG_trak".."FT_MAKE_TAG( 't', 'r', 'a', 'k' )",
        "TTAG_true".."FT_MAKE_TAG( 't', 'r', 'u', 'e' )",
        "TTAG_ttc".."FT_MAKE_TAG( 't', 't', 'c', ' ' )",
        "TTAG_ttcf".."FT_MAKE_TAG( 't', 't', 'c', 'f' )",
        "TTAG_TYP1".."FT_MAKE_TAG( 'T', 'Y', 'P', '1' )",
        "TTAG_typ1".."FT_MAKE_TAG( 't', 'y', 'p', '1' )",
        "TTAG_VDMX".."FT_MAKE_TAG( 'V', 'D', 'M', 'X' )",
        "TTAG_vhea".."FT_MAKE_TAG( 'v', 'h', 'e', 'a' )",
        "TTAG_VHEA".."FT_MAKE_TAG( 'V', 'H', 'E', 'A' )",
        "TTAG_vmtx".."FT_MAKE_TAG( 'v', 'm', 't', 'x' )",
        "TTAG_VMTX".."FT_MAKE_TAG( 'V', 'M', 'T', 'X' )",
        "TTAG_VARC".."FT_MAKE_TAG( 'V', 'A', 'R', 'C' )",
        "TTAG_VVAR".."FT_MAKE_TAG( 'V', 'V', 'A', 'R' )",
        "TTAG_wOFF".."FT_MAKE_TAG( 'w', 'O', 'F', 'F' )",
        "TTAG_wOF2".."FT_MAKE_TAG( 'w', 'O', 'F', '2' )",
        "TTAG_0xA5kbd".."FT_MAKE_TAG( 0xA5, 'k', 'b', 'd' )",
        "TTAG_0xA5lst".."FT_MAKE_TAG( 0xA5, 'l', 's', 't' )"
    ).noPrefix()

    /*customMethod("""
    /**
     * Calls {@link #setHarfBuzzPath(String)} with the path of the specified {@link SharedLibrary}.
     * 
     * <p>Example usage: ${code("FreeType.setHarfBuzzPath(HarfBuzz.getLibrary());")}</p> 
     *
     * @param sharedLibrary a {@code FunctionProvider} instance that will be cast to {@code SharedLibrary}
     */
    public static void setHarfBuzzPath(FunctionProvider sharedLibrary) {
        if (!(sharedLibrary instanceof SharedLibrary library)) {
            apiLog("FreeType path override for HarfBuzz not set: function provider is not a shared library.");
            return;
        }

        var path = library.getPath();
        if (path == null) {
            apiLog("FreeType path override for HarfBuzz not set: Could not resolve the shared library path.");
            return;
        }

        setHarfBuzzPath(path);
    }

    /**
     * Overrides the HarfBuzz shared library that FreeType loads internally.
     *
     * <p>This method must be called before FreeType initializes HarfBuzz. The override is available only in the default FreeType build bundled with LWJGL.
     * Using the override with a custom FreeType build will produce a warning in {@code DEBUG} mode (but not an error).</p>
     *
     * @param path the HarfBuzz shared library path, or {@code null} to remove the override.
     */
    public static void setHarfBuzzPath(@Nullable String path) {
        long override = FreeType.getLibrary().getFunctionAddress("_freetype_harfbuzz_library");
        if (override == NULL) {
            apiLog("FreeType path override for HarfBuzz not set: Could not resolve override symbol.");
            return;
        }

        long a = memGetAddress(override);
        if (a != NULL) {
            nmemFree(a);
        }
        memPutAddress(override, path == null ? NULL : memAddress(Platform.get() == Platform.WINDOWS ? memUTF16(path) : memUTF8(path)));
    }""")*/

}