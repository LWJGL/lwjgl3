/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package opengl.templates

import org.lwjgl.generator.*
import opengl.*

val ARB_point_sprite = "ARBPointSprite".nativeClassGL("ARB_point_sprite", postfix = ARB) {
    ints(
        "POINT_SPRITE_ARB"..0x8861
    )

    ints(
        "COORD_REPLACE_ARB"..0x8862
    )
}