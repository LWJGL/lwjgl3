/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package opengl.templates

import org.lwjgl.generator.*
import opengl.*

val EXT_texture_filter_minmax = "EXTTextureFilterMinmax".nativeClassGL("EXT_texture_filter_minmax", postfix = EXT) {
    ints(
        "TEXTURE_REDUCTION_MODE_EXT"..0x9366
    )

    ints(
        "WEIGHTED_AVERAGE_EXT"..0x9367
    )
}