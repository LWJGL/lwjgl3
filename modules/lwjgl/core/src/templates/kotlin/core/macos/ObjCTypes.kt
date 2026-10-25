/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package core.macos

import org.lwjgl.generator.*

// An opaque type that represents a method in a class definition.
val Class = "Class".handle
// An opaque type that represents an instance variable.
val Ivar = "Ivar".handle
// An opaque type that represents a method in a class definition.
val Method = "Method".handle
// An opaque type that represents a method selector.
val SEL = "SEL".handle
// A pointer to the function of a method implementation.
val IMP = "IMP".handle

val Protocol = "Protocol".opaque

// An opaque type that represents an Objective-C declared property.
val objc_property_t = "objc_property_t".handle

// Defines a property attribute
val objc_property_attribute_t = struct(Module.CORE_MACOS, "ObjCPropertyAttribute", nativeName = "objc_property_attribute_t") {
    charUTF8.p("name")
    charUTF8.p("value")
}

// Defines a method
val objc_method_description = struct(Module.CORE_MACOS, "ObjCMethodDescription", nativeName = "struct objc_method_description", mutable = false) {
    nullable..SEL("name")
    nullable..charUTF8.p("types")
}

val EnumerationMutationHandler = Module.CORE_MACOS.callback {
    void(
        "EnumerationMutationHandler",

        id("id"),

        nativeType = "EnumerationMutationHandler"
    ) {}
}

val objc_AssociationPolicy = typedef(uintptr_t, "objc_AssociationPolicy")

val objc_hook_getImageName = Module.CORE_MACOS.callback {
    BOOL(
        "ObjCGetImageNameHook",

        Class("cls"),
        Check(1)..charUTF8.const.p.p("outImageName"),

        nativeType = "objc_hook_getImageName"
    ) {}
}

val objc_hook_getClass = Module.CORE_MACOS.callback {
    BOOL(
        "ObjCGetClassHook",

        charUTF8.const.p("name"),
        Check(1)..Class.p("outClass"),

        nativeType = "objc_hook_getClass"
    ) {}
}

val mach_header = "struct mach_header".opaque

val objc_func_loadImage = Module.CORE_MACOS.callback {
    void(
        "ObjCLoadImageFunc",

        mach_header.const.p("header"),

        nativeType = "objc_func_loadImage"
    ) {}
}

val objc_hook_lazyClassNamer = Module.CORE_MACOS.callback {
    charUTF8.const.p(
        "ObjCLazyClassNamer",

        Class("cls"),

        nativeType = "objc_hook_lazyClassNamer"
    ) {}
}