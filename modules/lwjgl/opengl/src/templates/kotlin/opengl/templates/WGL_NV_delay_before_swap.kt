/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package opengl.templates

import opengl.*
import core.windows.*

val WGL_NV_delay_before_swap = "WGLNVDelayBeforeSwap".nativeClassWGL("WGL_NV_delay_before_swap", NV) {
    BOOL(
        "DelayBeforeSwapNV",

        HDC("hDC"),
        GLfloat("seconds")
    )
}