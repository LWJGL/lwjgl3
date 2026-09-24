/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package opengl.templates

import org.lwjgl.generator.*
import opengl.*

val GL46 = "GL46".nativeClassGL("GL46") {
    extends = GL45

    // ARB_indirect_parameters

    ints(
        "PARAMETER_BUFFER"..0x80EE
    )

    ints(
        "PARAMETER_BUFFER_BINDING"..0x80EF
    )

    reuse(GL46C, "MultiDrawArraysIndirectCount")
    reuse(GL46C, "MultiDrawElementsIndirectCount")

    // ARB_pipeline_statistics_query

    ints(
        "VERTICES_SUBMITTED"..0x82EE,
        "PRIMITIVES_SUBMITTED"..0x82EF,
        "VERTEX_SHADER_INVOCATIONS"..0x82F0,
        "TESS_CONTROL_SHADER_PATCHES"..0x82F1,
        "TESS_EVALUATION_SHADER_INVOCATIONS"..0x82F2,
        "GEOMETRY_SHADER_PRIMITIVES_EMITTED"..0x82F3,
        "FRAGMENT_SHADER_INVOCATIONS"..0x82F4,
        "COMPUTE_SHADER_INVOCATIONS"..0x82F5,
        "CLIPPING_INPUT_PRIMITIVES"..0x82F6,
        "CLIPPING_OUTPUT_PRIMITIVES"..0x82F7
    )

    // ARB_polygon_offset_clamp

    ints(
        "POLYGON_OFFSET_CLAMP"..0x8E1B
    )

    reuse(GL46C, "PolygonOffsetClamp")

    // KHR_no_error

    ints(
        "CONTEXT_FLAG_NO_ERROR_BIT"..0x00000008
    )

    // ARB_gl_spirv

    ints(
        "SHADER_BINARY_FORMAT_SPIR_V"..0x9551
    )

    ints(
        "SPIR_V_BINARY"..0x9552
    )

    reuse(GL46C, "SpecializeShader")

    // ARB_spirv_extensions

    ints(
        "SPIR_V_EXTENSIONS"..0x9553
    )

    ints(
        "NUM_SPIR_V_EXTENSIONS"..0x9554
    )

    // ARB_texture_filter_anisotropic

    ints(
        "TEXTURE_MAX_ANISOTROPY"..0x84FE
    )

    ints(
        "MAX_TEXTURE_MAX_ANISOTROPY"..0x84FF
    )

    // ARB_transform_feedback_overflow_query

    ints(
        "TRANSFORM_FEEDBACK_OVERFLOW"..0x82EC,
        "TRANSFORM_FEEDBACK_STREAM_OVERFLOW"..0x82ED
    )
}