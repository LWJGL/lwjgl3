/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package opengl.templates

import org.lwjgl.generator.*
import opengl.*

val NV_fragment_coverage_to_color = "NVFragmentCoverageToColor".nativeClassGL("NV_fragment_coverage_to_color", postfix = NV) {
    ints(
        "FRAGMENT_COVERAGE_TO_COLOR_NV"..0x92DD
    )

    ints(
        "FRAGMENT_COVERAGE_COLOR_NV"..0x92DE
    )

    void(
        "FragmentCoverageColorNV",

        GLuint("color")
    )
}
