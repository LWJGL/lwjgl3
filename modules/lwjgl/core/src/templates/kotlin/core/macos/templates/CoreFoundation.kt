/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package core.macos.templates

import org.lwjgl.generator.*
import core.macos.*

val ALLOCATOR = nullable..Parameter(CFAllocatorRef, "allocator")

val CoreFoundation = "CoreFoundation".nativeClass(Module.CORE_MACOS, nativeSubPath = "macos") {
    nativeImport("<CoreFoundation/CoreFoundation.h>")

    // -----------------------------------------------
    // CFBase.h

    macro..CFAllocatorRef(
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

    IntConstant(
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

    IntConstant(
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