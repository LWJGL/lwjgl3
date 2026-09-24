/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package opengles.templates

import org.lwjgl.generator.*
import opengles.*

val NV_coverage_sample = "NVCoverageSample".nativeClassGLES("NV_coverage_sample", postfix = NV) {
    ints(
        "COVERAGE_COMPONENT_NV"..0x8ED0
    )

    ints(
        "COVERAGE_COMPONENT4_NV"..0x8ED1
    )

    ints(
        "COVERAGE_ALL_FRAGMENTS_NV"..0x8ED5,
        "COVERAGE_EDGE_FRAGMENTS_NV"..0x8ED6,
        "COVERAGE_AUTOMATIC_NV"..0x8ED7
    )

    ints(
        "COVERAGE_ATTACHMENT_NV"..0x8ED2
    )

    ints(
        "COVERAGE_BUFFER_BIT_NV"..0x8000
    )

    ints(
        "COVERAGE_BUFFERS_NV"..0x8ED3,
        "COVERAGE_SAMPLES_NV"..0x8ED4
    )

    void(
        "CoverageMaskNV",

        GLboolean("mask")
    )

    void(
        "CoverageOperationNV",

        GLenum("operation")
    )
}