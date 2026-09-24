/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package opengl.templates

import org.lwjgl.generator.*
import opengl.*

val EXT_texture_shared_exponent = "EXTTextureSharedExponent".nativeClassGL("EXT_texture_shared_exponent", postfix = EXT) {
    ints(
        "RGB9_E5_EXT"..0x8C3D
    )

    ints(
        "UNSIGNED_INT_5_9_9_9_REV_EXT"..0x8C3E
    )

    ints(
        "TEXTURE_SHARED_SIZE_EXT"..0x8C3F
    )
}