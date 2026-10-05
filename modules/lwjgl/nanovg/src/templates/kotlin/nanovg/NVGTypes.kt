/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package nanovg

import org.lwjgl.generator.*

val NANOVG_BINDING = simpleBinding(
    Module.NANOVG,
    libraryExpression = """Configuration.NANOVG_LIBRARY_NAME.get(Platform.mapLibraryNameBundled("lwjgl_nanovg"))""",
    bundledWithLWJGL = true,
    setupAllocator = true,
    exportSymbols = true
)
val NANOVG_BINDING_DELEGATE = NANOVG_BINDING.delegate("NanoVG.getLibrary()", "NanoVG.LIBRARY_CONFIG")

val NVGcontext = "NVGcontext".opaque

val NVGcreateFlags = "enum NVGcreateFlags".enum
val NVGimageFlagsGL = "enum NVGimageFlagsGL".enum

val NVGcolor = struct(Module.NANOVG, "NVGColor", nativeName = "NVGcolor") {
    union {
        float("rgba")[4]
        struct {
            float("r")
            float("g")
            float("b")
            float("a")
        }
    }
}

val NVGpaint = struct(Module.NANOVG, "NVGPaint", nativeName = "NVGpaint") {
    float("xform")[6]
    float("extent")[2]
    float("radius")
    float("feather")
    NVGcolor("innerColor")
    NVGcolor("outerColor")
    int("image")
}

val charptr = "char".opaque // address, not data

val NVGglyphPosition = struct(Module.NANOVG, "NVGGlyphPosition", nativeName = "NVGglyphPosition", mutable = false) {
    charptr.p("str")
    float("x")
    float("minx")
    float("maxx")
}

val NVGtextRow = struct(Module.NANOVG, "NVGTextRow", nativeName = "NVGtextRow", mutable = false) {
    charptr.p("start")
    charptr.p("end")
    charptr.p("next")
    float("width")
    float("minx")
    float("maxx")
}
