/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package stb.templates

import org.lwjgl.generator.*
import stb.*

val stb_image_write = "STBImageWrite".nativeClass(Module.STB, prefix = "STBI", prefixMethod = "stbi_", binding = STB_BINDING_DELEGATE) {
    val write = intb(
        "write_png",

        charUTF8.const.p("filename"),
        int("w"),
        int("h"),
        int("comp"),
        Check("STB.requiredElements(data, w, h, comp, stride_in_bytes, 1)")..void.const.p("data"),
        ptrdiff_t("stride_in_bytes")
    )

    macro..Address..int.p(
        "write_png_compression_level",
        void()
    )

    macro..Address..int.p(
        "write_force_png_filter",
        void()
    )

    macro..Address..stbi_zlib_compress.p(
        "zlib_compress",
        void()
    )

    intb(
        "write_bmp",

        write["filename"],
        write["w"],
        write["h"],
        write["comp"],
        Check("w * h * comp")..void.const.p("data")
    )

    intb(
        "write_tga",

        write["filename"],
        write["w"],
        write["h"],
        write["comp"],
        Check("w * h * comp")..void.const.p("data")
    )

    macro..Address..int.p(
        "write_tga_with_rle",
        void()
    )

    val write_hdr = intb(
        "write_hdr",

        write["filename"],
        write["w"],
        write["h"],
        write["comp"],
        Check("w * h * comp")..float.const.p("data")
    )

    val write_jpg = intb(
        "write_jpg",

        write["filename"],
        write["w"],
        write["h"],
        write["comp"],
        Check("w * h * comp")..void.const.p("data"),
        int("quality")

    )

    val write_to_func = intb(
        "write_png_to_func",

        stbi_write_func("func"),
        nullable..opaque_p("context"),
        write["w"],
        write["h"],
        write["comp"],
        write["data"],
        write["stride_in_bytes"]
    )

    intb(
        "write_bmp_to_func",

        write_to_func["func"],
        write_to_func["context"],
        write["w"],
        write["h"],
        write["comp"],
        Check("w * h * comp")..void.const.p("data")
    )

    intb(
        "write_tga_to_func",

        write_to_func["func"],
        write_to_func["context"],
        write["w"],
        write["h"],
        write["comp"],
        Check("w * h * comp")..void.const.p("data")
    )

    intb(
        "write_hdr_to_func",

        write_to_func["func"],
        write_to_func["context"],
        write["w"],
        write["h"],
        write["comp"],
        write_hdr["data"]
    )

    int(
        "write_jpg_to_func",

        write_to_func["func"],
        write_to_func["context"],
        write["w"],
        write["h"],
        write["comp"],
        Check("w * h * comp")..void.const.p("data"),
        write_jpg["quality"]
    )

    for (format in listOf("bmp", "tga", "hdr", "jpg")) {
        val data = if (format == "hdr") {
            Check("STB.requiredElements(data, w, h, comp, stride_in_bytes, Float.BYTES)")..float.const.p("data")
        } else {
            write["data"]
        }
        val quality = if (format == "jpg") arrayOf(write_jpg["quality"]) else emptyArray()

        intb(
            "write_${format}_strided",

            write["filename"],
            write["w"],
            write["h"],
            write["comp"],
            data,
            write["stride_in_bytes"],
            *quality
        )

        intb(
            "write_${format}_strided_to_func",

            write_to_func["func"],
            write_to_func["context"],
            write["w"],
            write["h"],
            write["comp"],
            data,
            write["stride_in_bytes"],
            *quality
        )
    }

    void(
        "flip_vertically_on_write",

        intb("flip_boolean")
    )
}