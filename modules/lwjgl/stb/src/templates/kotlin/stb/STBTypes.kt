/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package stb

import org.lwjgl.generator.*

val STB_BINDING = simpleBinding(
    Module.STB,
    libraryExpression = """Configuration.STB_LIBRARY_NAME.get(Platform.mapLibraryNameBundled("lwjgl_stb"))""",
    bundledWithLWJGL = true,
    setupAllocator = true,
    exportSymbols = true
)

val STB_BINDING_DELEGATE = STB_BINDING.delegate("STB.getLibrary()", "STB.LIBRARY_CONFIG")

private fun CallbackFunction.generateGetData() {
    javaImport("java.nio.*")
    additionalCode = """
    /**
     * Converts the specified {@link $className} arguments to a ByteBuffer.
     *
     * <p>This method may only be used inside a $className invocation.</p>
     *
     * @param data the $className {@code data} argument
     * @param size the $className {@code size} argument
     *
     * @return the data as a ByteBuffer
     */
    public static ByteBuffer getData(long data, int size) {
        return memByteBuffer(data, size);
    }
    """
}

// stb_image.h

val stbi_uc = typedef(unsigned_char, "stbi_uc")
val stbi_us = typedef(unsigned_short, "stbi_us")

val stbi_io_callbacks = struct(Module.STB, "STBIIOCallbacks", nativeName = "stbi_io_callbacks") {
    Module.STB.callback {
        int(
            "STBIReadCallback",

            void.p("user"),
            char.p("data"),
            AutoSize("data")..int("size")
        ) {
            generateGetData()
        }
    }("read")
    Module.STB.callback {
        void(
            "STBISkipCallback",

            void.p("user"),
            int("n")
        ) {}
    }("skip")
    Module.STB.callback {
        int(
            "STBIEOFCallback",

            void.p("user")
        ) {}
    }("eof")
}

val stbi_info_res = struct(Module.STB, "STBIInfoRes", nativeName = "stbi_info_res", mutable = false) {
    int("type")
    int("x")
    int("y")
    int("comp")
    intb("is_16_bit")
    intb("is_hdr")
    intb("is_iphone_png")
}

// stb_image_resize2.h

val  stbir_uint8 = typedef( uint8_t, "stbir_uint8")
val stbir_uint16 = typedef(uint16_t, "stbir_uint16")
val stbir_uint32 = typedef(uint32_t, "stbir_uint32")
val stbir_uint64 = typedef(uint64_t, "stbir_uint64")
val stbir_int64 = typedef(int64_t, "stbir_int64")
val stbir_real = typedef(double, "stbir_real")

val stbir_datatype = "stbir_datatype".enum
val stbir_edge = "stbir_edge".enum
val stbir_filter = "stbir_filter".enum
val stbir_pixel_layout = "stbir_pixel_layout".enum

val stbir_input_callback = Module.STB.callback {
    void.const.p(
        "STBIRInputCallback",

        nullable..void.p("optional_output"),
        void.const.p("input_ptr"),
        int("num_pixels"),
        int("x"),
        int("y"),
        nullable..opaque_p("context"),

        nativeType = "stbir_input_callback *"
    ) {}
}

val stbir_output_callback = Module.STB.callback {
    void(
        "STBIROutputCallback",

        void.const.p("output_ptr"),
        int("num_pixels"),
        int("x"),
        int("y"),
        nullable..opaque_p("context"),

        nativeType = "stbir_output_callback *"
    ) {}
}

val stbir__kernel_callback = Module.STB.callback {
    float(
        "STBIRKernelCallback",

        float("x"),
        float("scale"),
        nullable..opaque_p("user_data"),

        nativeType = "stbir__kernel_callback *"
    ) {}
}

val stbir__support_callback = Module.STB.callback {
    float(
        "STBIRSupportCallback",

        float("scale"),
        nullable..opaque_p("user_data"),

        nativeType = "stbir__support_callback *"
    ) {}
}

val stbir__kernel_callback_new = Module.STB.callback {
    stbir_real(
        "STBIRKernelCallbackNew",

        stbir_real("x"),
        stbir_real("scale"),
        nullable..opaque_p("user_data"),

        nativeType = "stbir__kernel_callback_new *"
    ) {}
}

val stbir__support_callback_new = Module.STB.callback {
    stbir_real(
        "STBIRSupportCallbackNew",

        stbir_real("scale"),
        nullable..opaque_p("user_data"),

        nativeType = "stbir__support_callback_new *"
    ) {}
}

val stbir__radius_callback_new = Module.STB.callback {
    stbir_real(
        "STBIRRadiusCallbackNew",

        stbir_real("scale"),
        stbir_real("inv_scale"),
        intb("is_upsample"),
        nullable..opaque_p("user_data"),

        nativeType = "stbir__radius_callback_new *"
    ) {}
}

val STBIR_RESIZE = struct(Module.STB, "STBIR_RESIZE") {
    nullable..opaque_p("user_data")
    void.const.p("input_pixels")
    int("input_w")
    int("input_h")
    stbir_real("input_s0")
    stbir_real("input_t0")
    stbir_real("input_s1")
    stbir_real("input_t1")
    int("input_s_n0")
    int("input_s_n1")
    int("input_s_d")
    int("input_t_n0")
    int("input_t_n1")
    int("input_t_d")
    nullable..stbir_input_callback("input_cb")
    nullable..void.p("output_pixels")
    int("output_w")
    int("output_h")
    int("output_subx")
    int("output_suby")
    int("output_subw")
    int("output_subh")
    nullable..stbir_output_callback("output_cb")
    stbir_int64("input_stride_in_bytes")
    stbir_int64("output_stride_in_bytes")
    int("splits")
    intb("fast_alpha")
    intb("needs_rebuild")
    intb("called_alloc")
    stbir_pixel_layout("input_pixel_layout_public")
    stbir_pixel_layout("output_pixel_layout_public")
    stbir_datatype("input_data_type")
    stbir_datatype("output_data_type")
    stbir_filter("horizontal_filter")
    stbir_filter("vertical_filter")
    stbir_edge("horizontal_edge")
    stbir_edge("vertical_edge")
    nullable..stbir__kernel_callback("horizontal_filter_kernel")
    nullable..stbir__support_callback("horizontal_filter_support")
    nullable..stbir__kernel_callback("vertical_filter_kernel")
    nullable..stbir__support_callback("vertical_filter_support")
    nullable..stbir__kernel_callback_new("horizontal_filter_kernel_new")
    nullable..stbir__support_callback_new("horizontal_filter_support_new")
    nullable..stbir__radius_callback_new("horizontal_filter_radius")
    nullable..stbir__kernel_callback_new("vertical_filter_kernel_new")
    nullable..stbir__support_callback_new("vertical_filter_support_new")
    nullable..stbir__radius_callback_new("vertical_filter_radius")
    nullable.."stbir__info".opaque.p("samplers")
}

// stb_image_write.h

val stbi_write_func = Module.STB.callback {
    void(
        "STBIWriteCallback",

        void.p("context"),
        void.p("data"),
        AutoSize("data")..int("size"),

        nativeType = "stbi_write_func *"
    ) {
        generateGetData()
    }
}
val stbi_zlib_compress = Module.STB.callback {
    unsigned_char.p(
        "STBIZlibCompress",

        unsigned_char.p("data"),
        AutoSize("data")..int("data_len"),
        AutoSizeResult..Check(1)..int.p("out_len"),
        int("quality")
    ) {}
}

// stb_rect_pack.h

val stbrp_coord = typedef(int, "stbrp_coord")

val stbrp_rect = struct(Module.STB, "STBRPRect", nativeName = "stbrp_rect") {
    int("id")
    stbrp_coord("w")
    stbrp_coord("h")
    stbrp_coord("x")
    stbrp_coord("y")
    intb("was_packed")
}

private val _stbrp_node = struct(Module.STB, "STBRPNode", nativeName = "stbrp_node")
val stbrp_node = struct(Module.STB, "STBRPNode", nativeName = "stbrp_node", mutable = false) {
    stbrp_coord("x")
    stbrp_coord("y")
    nullable.._stbrp_node.p("next")
}

val stbrp_context = struct(Module.STB, "STBRPContext", nativeName = "stbrp_context", mutable = false) {
    int("width")
    int("height")
    int("align")
    int("init_mode")
    int("heuristic")
    int("num_nodes")
    nullable..stbrp_node.p("active_head")
    nullable..stbrp_node.p("free_head")
    stbrp_node("extra")[2]
}

// stb_truetype.h

val stbtt_bakedchar = struct(Module.STB, "STBTTBakedChar", nativeName = "stbtt_bakedchar", mutable = false) {
    unsigned_short("x0")
    unsigned_short("y0")
    unsigned_short("x1")
    unsigned_short("y1")
    float("xoff")
    float("yoff")
    float("xadvance")
}

val stbtt_aligned_quad = struct(Module.STB, "STBTTAlignedQuad", nativeName = "stbtt_aligned_quad", mutable = false) {
    float("x0")
    float("y0")
    float("s0")
    float("t0")
    float("x1")
    float("y1")
    float("s1")
    float("t1")
}

val stbtt_pack_context = struct(Module.STB, "STBTTPackContext", nativeName = "stbtt_pack_context", mutable = false) {
    nullable..opaque_p("user_allocator_context")
    stbrp_context.p("pack_info")
    int("width")
    int("height")
    int("stride_in_bytes")
    int("padding")
    intb("skip_missing")
    unsigned_int("h_oversample")
    unsigned_int("v_oversample")
    unsigned_char.p("pixels")
    Unsafe..stbrp_node.p("nodes")
}

val stbtt_packedchar = struct(Module.STB, "STBTTPackedchar", nativeName = "stbtt_packedchar") {
    unsigned_short("x0")
    unsigned_short("y0")
    unsigned_short("x1")
    unsigned_short("y1")
    float("xoff")
    float("yoff")
    float("xadvance")
    float("xoff2")
    float("yoff2")
}

val stbtt_pack_range = struct(Module.STB, "STBTTPackRange", nativeName = "stbtt_pack_range") {
    float("font_size")
    int("first_unicode_codepoint_in_range")
    nullable..int.const.p("array_of_unicode_codepoints")
    AutoSize("array_of_unicode_codepoints", "chardata_for_range")..int("num_chars")
    Unsafe..stbtt_packedchar.p("chardata_for_range")
    unsigned_char("h_oversample")
    unsigned_char("v_oversample")
}

val stbtt__buf = struct(Module.STB, "STBTTBuf", nativeName = "stbtt__buf", mutable = false) {
    access = Access.INTERNAL

    unsigned_char.p("data").private()
    int("cursor").private()
    int("size").private()
}
val stbtt_fontinfo = struct(Module.STB, "STBTTFontinfo", nativeName = "stbtt_fontinfo", mutable = false) {
    opaque_p("userdata").private()
    unsigned_char.p("data").private()
    int("fontstart").private()
    int("numGlyphs").private()
    int("loca").private()
    int("head").private()
    int("glyf").private()
    int("hhea").private()
    int("hmtx").private()
    int("vhea").private()
    int("vmtx").private()
    int("kern").private()
    int("gpos").private()
    int("svg").private()
    int("index_map").private()
    int("indexToLocFormat").private()
    stbtt__buf("cff").private()
    stbtt__buf("charstrings").private()
    stbtt__buf("gsubrs").private()
    stbtt__buf("subrs").private()
    stbtt__buf("fontdicts").private()
    stbtt__buf("fdselect").private()
}

val stbtt_kerningentry = struct(Module.STB, "STBTTKerningentry", nativeName = "stbtt_kerningentry", mutable = false) {
    int("glyph1")
    int("glyph2")
    int("advance")
}

val stbtt_vertex_type = IntegerType("stbtt_vertex_type", PrimitiveMapping.SHORT)

val stbtt_vertex = struct(Module.STB, "STBTTVertex", nativeName = "stbtt_vertex", mutable = false) {
    stbtt_vertex_type("x")
    stbtt_vertex_type("y")
    stbtt_vertex_type("cx")
    stbtt_vertex_type("cy")
    stbtt_vertex_type("cx1")
    stbtt_vertex_type("cy1")
    unsigned_char("type")
}

val stbtt__bitmap = struct(Module.STB, "STBTTBitmap", nativeName = "stbtt__bitmap") {
    int("w")
    int("h")
    int("stride")
    unsigned_char.p("pixels")
}

// stb_vorbis.c

val stb_vorbis = "stb_vorbis".opaque
val stb_vorbis_int64 = typedef(int64_t, "stb_vorbis_int64")

val stb_vorbis_alloc = struct(Module.STB, "STBVorbisAlloc", nativeName = "stb_vorbis_alloc") {
    char.p("alloc_buffer")
    AutoSize("alloc_buffer")..int("alloc_buffer_length_in_bytes")
}

val stb_vorbis_info = struct(Module.STB, "STBVorbisInfo", nativeName = "stb_vorbis_info", mutable = false) {
    unsigned_int("sample_rate")
    int("channels")
    unsigned_int("setup_memory_required")
    unsigned_int("setup_temp_memory_required")
    unsigned_int("temp_memory_required")
    int("max_frame_size")
}

val stb_vorbis_comment = struct(Module.STB, "STBVorbisComment", nativeName = "stb_vorbis_comment", mutable = false) {
    charASCII.p("vendor")

    AutoSize("comment_list")..int("comment_list_length")
    charASCII.p.p("comment_list")
}