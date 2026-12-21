/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package stb.templates

import org.lwjgl.generator.*
import stb.*

val stb_image_resize = "STBImageResize".nativeClass(Module.STB, prefix = "STBIR", prefixMethod = "stbir_", binding = STB_BINDING_DELEGATE) {
    stbir_pixel_layout.values(
        "1CHANNEL".."1",
        "2CHANNEL",
        "RGB",
        "BGR".."0",
        "4CHANNEL".."5",
        "RGBA".."4",
        "BGRA".."6",
        "ARGB",
        "ABGR",
        "RA",
        "AR",
        "RGBA_PM",
        "BGRA_PM",
        "ARGB_PM",
        "ABGR_PM",
        "RA_PM",
        "AR_PM",
        "RGBA_NO_AW".."11",
        "BGRA_NO_AW",
        "ARGB_NO_AW",
        "ABGR_NO_AW",
        "RA_NO_AW",
        "AR_NO_AW"
    )

    customMethod("""
    private static final int[] stbir_pixel_layout_channels = {
        3, 1, 2, 3, 4,
        4, 4, 4, 4, 2, 2,
        4, 4, 4, 4, 2, 2,
    };""")

    // Simple-complexity API

    Code(javaInit = statement(
        code = "int length = STB.requiredElements(output_pixels, output_w, output_h, stbir_pixel_layout_channels[pixel_type], output_stride_in_bytes, 1);",
        applyTo = ApplyTo.NORMAL
    ))..
    MapPointer("length")..
    unsigned_char.p(
        "resize_uint8_srgb",

        Unsafe..unsigned_char.const.p("input_pixels"),
        int("input_w"),
        int("input_h"),
        stbir_int64("input_stride_in_bytes"),
        Check("length")..nullable..unsigned_char.p("output_pixels"),
        int("output_w"),
        int("output_h"),
        stbir_int64("output_stride_in_bytes"),
        stbir_pixel_layout("pixel_type")
    )

    Code(javaInit = statement(
        code = "int length = STB.requiredElements(output_pixels, output_w, output_h, stbir_pixel_layout_channels[pixel_type], output_stride_in_bytes, 1);",
        applyTo = ApplyTo.NORMAL
    ))..
    MapPointer("length")..
    unsigned_char.p(
        "resize_uint8_linear",

        Unsafe..unsigned_char.const.p("input_pixels"),
        int("input_w"),
        int("input_h"),
        stbir_int64("input_stride_in_bytes"),
        Check("length")..nullable..unsigned_char.p("output_pixels"),
        int("output_w"),
        int("output_h"),
        stbir_int64("output_stride_in_bytes"),
        stbir_pixel_layout("pixel_type")
    )

    Code(javaInit = statement(
        code = "int length = STB.requiredElements(output_pixels, output_w, output_h, stbir_pixel_layout_channels[pixel_type], output_stride_in_bytes, Float.BYTES);",
        applyTo = ApplyTo.NORMAL
    ))..
    MapPointer("length")..
    float.p(
        "resize_float_linear",

        Unsafe..float.const.p("input_pixels"),
        int("input_w"),
        int("input_h"),
        stbir_int64("input_stride_in_bytes"),
        Check("length")..nullable..float.p("output_pixels"),
        int("output_w"),
        int("output_h"),
        stbir_int64("output_stride_in_bytes"),
        stbir_pixel_layout("pixel_type")
    )

    // Medium-complexity API

    stbir_edge.values(
        "EDGE_CLAMP".."0",
        "EDGE_REFLECT",
        "EDGE_WRAP",
        "EDGE_ZERO"
    )

    stbir_filter.values(
        "FILTER_DEFAULT".."0",
        "FILTER_BOX",
        "FILTER_TRIANGLE",
        "FILTER_CUBICBSPLINE",
        "FILTER_CATMULLROM",
        "FILTER_MITCHELL",
        "FILTER_POINT_SAMPLE",
        "FILTER_MITCHELL_QUARTER",
        "FILTER_MITCHELL_SIXTH",
        "FILTER_MITCHELL_NEG_SIXTH",
        "FILTER_MITCHELL_NEG_THIRD",
        "FILTER_LANCZOS4",
        "FILTER_LANCZOS5",
        "FILTER_MURATORI6",
        "FILTER_OTHER"
    )

    stbir_datatype.values(
        "TYPE_UINT8".."0",
        "TYPE_UINT8_SRGB",
        "TYPE_UINT8_SRGB_ALPHA",
        "TYPE_UINT16",
        "TYPE_FLOAT",
        "TYPE_HALF_FLOAT"
    )

    customMethod("""
    private static final int[] stbir_type_size = {
        1, 1, 1, 2, 4, 2
    };""")

    Code(javaInit = statement(
        code = "int length = STB.requiredElements(output_pixels, output_w, output_h, stbir_pixel_layout_channels[pixel_layout] * stbir_type_size[data_type], output_stride_in_bytes, 1);",
        applyTo = ApplyTo.NORMAL
    ))..
    MapPointer("length")..
    void.p(
        "resize",

        Unsafe..void.const.p("input_pixels"),
        int("input_w"),
        int("input_h"),
        stbir_int64("input_stride_in_bytes"),
        Check("length")..nullable..void.p("output_pixels"),
        int("output_w"),
        int("output_h"),
        stbir_int64("output_stride_in_bytes"),
        stbir_pixel_layout("pixel_layout"),
        stbir_datatype("data_type"),
        stbir_edge("edge"),
        stbir_filter("filter")
    )

    // Extended-complexity API

    void(
        "resize_init",

        STBIR_RESIZE.p("resize"),
        Unsafe..void.const.p("input_pixels"),
        int("input_w"),
        int("input_h"),
        stbir_int64("input_stride_in_bytes"),
        Check("output_pixels == null ? 0 : STB.requiredElements(output_pixels, output_w, output_h, stbir_pixel_layout_channels[pixel_layout] * stbir_type_size[data_type], output_stride_in_bytes, 1)")..nullable..void.p("output_pixels"),
        int("output_w"),
        int("output_h"),
        stbir_int64("output_stride_in_bytes"),
        stbir_pixel_layout("pixel_layout"),
        stbir_datatype("data_type")
    )

    void(
        "set_datatypes",

        STBIR_RESIZE.p("resize"),
        stbir_datatype("input_type"),
        stbir_datatype("output_type")
    )

    void(
        "set_pixel_callbacks",

        STBIR_RESIZE.p("resize"),
        nullable..stbir_input_callback("input_cb"),
        nullable..stbir_output_callback("output_cb")

    )

    void(
        "set_user_data",

        STBIR_RESIZE.p("resize"),
        nullable..opaque_p("user_data")
    )

    void(
        "set_buffer_ptrs",

        STBIR_RESIZE.p("resize"),
        Unsafe..void.const.p("input_pixels"),
        stbir_int64("input_stride_in_bytes"),
        Unsafe..nullable..void.p("output_pixels"),
        stbir_int64("output_stride_in_bytes")
    )

    int(
        "set_pixel_layouts",

        STBIR_RESIZE.p("resize"),
        stbir_pixel_layout("input_pixel_layout"),
        stbir_pixel_layout("output_pixel_layout")
    )

    int(
        "set_edgemodes",

        STBIR_RESIZE.p("resize"),
        stbir_edge("horizontal_edge"),
        stbir_edge("vertical_edge")
    )

    int(
        "set_filters",

        STBIR_RESIZE.p("resize"),
        stbir_filter("horizontal_filter"),
        stbir_filter("vertical_filter")
    )

    int(
        "set_filter_callbacks_new",

        STBIR_RESIZE.p("resize"),
        nullable..stbir__kernel_callback_new("horizontal_filter"),
        nullable..stbir__support_callback_new("horizontal_support"),
        nullable..stbir__radius_callback_new("horizontal_radius"),
        nullable..stbir__kernel_callback_new("vertical_filter"),
        nullable..stbir__support_callback_new("vertical_support"),
        nullable..stbir__radius_callback_new("vertical_radius")
    )

    int(
        "set_filter_callbacks",

        STBIR_RESIZE.p("resize"),
        nullable..stbir__kernel_callback("horizontal_filter"),
        nullable..stbir__support_callback("horizontal_support"),
        nullable..stbir__kernel_callback("vertical_filter"),
        nullable..stbir__support_callback("vertical_support")
    )

    int(
        "set_pixel_subrect",

        STBIR_RESIZE.p("resize"),
        int("subx"),
        int("suby"),
        int("subw"),
        int("subh")
    )

    int(
        "set_input_subrect",

        STBIR_RESIZE.p("resize"),
        stbir_real("s0"),
        stbir_real("t0"),
        stbir_real("s1"),
        stbir_real("t1")
    )

    int(
        "set_output_pixel_subrect",

        STBIR_RESIZE.p("resize"),
        int("subx"),
        int("suby"),
        int("subw"),
        int("subh")
    )

    int(
        "set_non_pm_alpha_speed_over_quality",

        STBIR_RESIZE.p("resize"),
        intb("non_pma_alpha_speed_over_quality")
    )


    int(
        "build_samplers",

        STBIR_RESIZE.p("resize")
    )

    void(
        "free_samplers",

        STBIR_RESIZE.p("resize")
    )

    int(
        "resize_extended",

        STBIR_RESIZE.p("resize")
    )

    int(
        "build_samplers_with_splits",

        STBIR_RESIZE.p("resize"),
        int("try_splits")
    )

    int(
        "resize_extended_split",

        STBIR_RESIZE.p("resize"),
        int("split_start"),
        int("split_count")
    )
}