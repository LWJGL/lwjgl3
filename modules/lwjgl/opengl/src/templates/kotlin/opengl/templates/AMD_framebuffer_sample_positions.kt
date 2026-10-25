/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package opengl.templates

import org.lwjgl.generator.*
import opengl.*

val AMD_framebuffer_sample_positions = "AMDFramebufferSamplePositions".nativeClassGL("AMD_framebuffer_sample_positions", postfix = AMD) {
    IntConstant(
        "SUBSAMPLE_DISTANCE_AMD"..0x883F,
        "PIXELS_PER_SAMPLE_PATTERN_X_AMD"..0x91AE,
        "PIXELS_PER_SAMPLE_PATTERN_Y_AMD"..0x91AF,
        "ALL_PIXELS_AMD".."0xFFFFFFFF"
    )

    void(
        "FramebufferSamplePositionsfvAMD",

        GLenum("target"),
        AutoSize(2, "values")..GLuint("numsamples"),
        GLuint("pixelindex"),
        nullable..GLfloat.const.p("values")
    )

    DependsOn("GL_EXT_direct_state_access")..void(
        "NamedFramebufferSamplePositionsfvAMD",

        GLuint("framebuffer"),
        this["FramebufferSamplePositionsfvAMD"]["numsamples"],
        this["FramebufferSamplePositionsfvAMD"]["pixelindex"],
        this["FramebufferSamplePositionsfvAMD"]["values"]
    )

    void(
        "GetFramebufferParameterfvAMD",

        GLenum("target"),
        GLenum("pname"),
        GLuint("numsamples"),
        GLuint("pixelindex"),
        AutoSizeShl("2", "values")..GLsizei("size"),
        GLfloat.p("values")
    )

    DependsOn("GL_EXT_direct_state_access")..void(
        "GetNamedFramebufferParameterfvAMD",

        GLuint("framebuffer"),
        this["GetFramebufferParameterfvAMD"]["pname"],
        this["GetFramebufferParameterfvAMD"]["numsamples"],
        this["GetFramebufferParameterfvAMD"]["pixelindex"],
        this["GetFramebufferParameterfvAMD"]["size"],
        this["GetFramebufferParameterfvAMD"]["values"]
    )
}
