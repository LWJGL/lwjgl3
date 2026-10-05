/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package yoga

import org.lwjgl.generator.*

val YOGA_BINDING = simpleBinding(
    Module.YOGA,
    libraryExpression = """Configuration.YOGA_LIBRARY_NAME.get(Platform.mapLibraryNameBundled("lwjgl_yoga"))""",
    bundledWithLWJGL = true,
    exportSymbols = true
)

val YGNodeRef = "YGNodeRef".handle
val YGNodeConstRef = "YGNodeConstRef".handle

val YGConfigRef = "YGConfigRef".handle
val YGConfigConstRef = "YGConfigConstRef".handle

val YGAlign = "YGAlign".enum
val YGBoxSizing = "YGBoxSizing".enum
val YGDimension = "YGDimension".enum
val YGDirection = "YGDirection".enum
val YGDisplay = "YGDisplay".enum
val YGEdge = "YGEdge".enum
val YGErrata = "YGErrata".enum
val YGExperimentalFeature = "YGExperimentalFeature".enum
val YGFlexDirection = "YGFlexDirection".enum
val YGGutter = "YGGutter".enum
val YGJustify = "YGJustify".enum
val YGLogLevel = "YGLogLevel".enum
val YGMeasureMode = "YGMeasureMode".enum
val YGNodeType = "YGNodeType".enum
val YGOverflow = "YGOverflow".enum
val YGPositionType = "YGPositionType".enum
val YGUnit = "YGUnit".enum
val YGWrap = "YGWrap".enum

val YGSize = struct(Module.YOGA, "YGSize") {
    float("width")
    float("height")
}

val YGValue = struct(Module.YOGA, "YGValue") {
    float("value")
    YGUnit("unit")
}

val YGMeasureFunc = Module.YOGA.callback {
    YGSize(
        "YGMeasureFunc",

        YGNodeConstRef("node"),
        float("width"),
        YGMeasureMode("widthMode"),
        float("height"),
        YGMeasureMode("heightMode"),

        nativeType = "YGMeasureFunc"
    )
}

val YGBaselineFunc = Module.YOGA.callback {
    float(
        "YGBaselineFunc",

        YGNodeConstRef("node"),
        float("width"),
        float("height"),

        nativeType = "YGBaselineFunc"
    )
}

val YGDirtiedFunc = Module.YOGA.callback {
    void(
        "YGDirtiedFunc",

        YGNodeConstRef("node"),

        nativeType = "YGDirtiedFunc"
    )
}

val YGLogger = Module.YOGA.callback {
    int(
        "YGLogger",

        YGConfigConstRef("config"),
        YGNodeConstRef("node"),
        YGLogLevel("level"),
        charUTF8.const.p("format"),
        "va_list".handle("args"),

        nativeType = "YGLogger"
    )
}

val YGCloneNodeFunc = Module.YOGA.callback {
    YGNodeRef(
        "YGCloneNodeFunc",

        YGNodeConstRef("oldNode"),
        YGNodeConstRef("owner"),
        size_t("childIndex"),

        nativeType = "YGCloneNodeFunc"
    )
}