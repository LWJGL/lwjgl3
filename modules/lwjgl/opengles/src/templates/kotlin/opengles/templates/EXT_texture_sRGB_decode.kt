/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package opengles.templates

import org.lwjgl.generator.*
import opengles.*

val EXT_texture_sRGB_decode = "EXTTextureSRGBDecode".nativeClassGLES("EXT_texture_sRGB_decode", postfix = EXT) {
    ints(
        "TEXTURE_SRGB_DECODE_EXT"..0x8A48
    )

    ints(
        "DECODE_EXT"..0x8A49,
        "SKIP_DECODE_EXT"..0x8A4A
    )
}