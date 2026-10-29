/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package core.macos.templates

import org.lwjgl.generator.*
import core.macos.*

val ALLOCATOR = nullable..Parameter(CFAllocatorRef, "allocator")

// The framework is opened by the path of its binary, because loading a .framework bundle requires CoreFoundation.
val CoreFoundation = "CoreFoundation".nativeClass(
    Module.CORE_MACOS,
    nativeSubPath = "macos",
    binding = lookupBinding(
        Module.CORE_MACOS,
        "SymbolLookup.libraryLookup(\"/System/Library/Frameworks/CoreFoundation.framework/CoreFoundation\", Arena.global())"
    )
) {
    // -----------------------------------------------
    // CFBase.h

    // A variable exported by the framework, not a C constant expression
    macro(runtime = true)..CFAllocatorRef(
        "kCFAllocatorNull",
        void()
    )

    CFTypeRef(
        "CFRetain",

        CFTypeRef("cf")
    )

    void(
        "CFRelease",

        CFTypeRef("cf")
    )

    // -----------------------------------------------
    // CFBundle.h

    CFBundleRef(
        "CFBundleCreate",

        ALLOCATOR,
        CFURLRef("bundleURL")
    )

    CFBundleRef(
        "CFBundleGetBundleWithIdentifier",

        CFStringRef("bundleID")
    )

    opaque_p(
        "CFBundleGetFunctionPointerForName",

        CFBundleRef("bundle"),
        CFStringRef("functionName")
    )

    // -----------------------------------------------
    // CFString.h

    ints(
        "kCFStringEncodingASCII"..0x0600,
        "kCFStringEncodingUTF8"..0x08000100
    )

    CFStringRef(
        "CFStringCreateWithCStringNoCopy",

        ALLOCATOR,
        Unsafe..char.const.p("cStr"),
        CFStringEncoding("encoding"),
        nullable..CFAllocatorRef("contentsDeallocator")
    )

    // -----------------------------------------------
    // CFURL.h

    ints(
        "kCFURLPOSIXPathStyle".."0"
    )

    CFURLRef(
        "CFURLCreateWithFileSystemPath",

        ALLOCATOR,
        CFStringRef("filePath"),
        CFURLPathStyle("pathStyle"),
        core.macos.Boolean("isDirectory")
    )

}