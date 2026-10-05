/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package nanovg.templates

import org.lwjgl.generator.*
import nanovg.*

val nanovg_gl3 = "NanoVGGL3".dependsOn(Module.OPENGL)?.nativeClass(Module.NANOVG, prefix = "NVG", prefixMethod = "nvgl", binding = NANOVG_BINDING_DELEGATE) {
    NVGcreateFlags.values(
        "ANTIALIAS".."1<<0",
        "STENCIL_STROKES".."1<<1",
        "DEBUG".."1<<2"
    )

    NVGimageFlagsGL.values(
        "IMAGE_NODELETE".."1<<16"
    )

    val ctx = NVGcontext.p("ctx")

    NativeName("nvglCreateImageFromHandleGL3")..int(
        "CreateImageFromHandle",

        ctx,
        GLuint("textureId"),
        int("w"),
        int("h"),
        int("flags")
    )

    NativeName("nvglImageHandleGL3")..GLuint(
        "ImageHandle",

        ctx,
        int("image")
    )

    Code(
        javaInit = statement("$t${t}var stack = MemoryStack.stackGet(); var stackPointer = stack.getPointer();", ApplyTo.ALTERNATIVE),
        javaFinally = statement("$t$t${t}stack.setPointer(stackPointer);", ApplyTo.ALTERNATIVE)
    )..NativeName("nvgCreateGL3")..NVGcontext.p(
        "nvgCreate",

        Expression("NanoVGGLConfig.configGL(stack)", skipNormal = true)..Unsafe..void.p("functions"),
        int("flags"),

        noPrefix = true
    )

    NativeName("nvgDeleteGL3")..void(
        "nvgDelete",

        ctx,

        noPrefix = true
    )

    NativeName("nvgluCreateFramebufferGL3")..NVGLUframebuffer.p(
        "uCreateFramebuffer",

        ctx,
        int("w"),
        int("h"),
        int("imageFlags")
    )

    NativeName("nvgluBindFramebufferGL3")..void(
        "uBindFramebuffer",

        ctx,
        Input..nullable..NVGLUframebuffer.p("fb")
    )

    NativeName("nvgluDeleteFramebufferGL3")..void(
        "uDeleteFramebuffer",

        ctx,
        Input..NVGLUframebuffer.p("fb")
    )
}