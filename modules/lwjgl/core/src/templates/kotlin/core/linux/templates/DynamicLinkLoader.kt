/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package core.linux.templates

import org.lwjgl.generator.*

val dlfcn = "DynamicLinkLoader".nativeClass(Module.CORE_LINUX, nativeSubPath = "linux", binding = lookupBinding(Module.CORE_LINUX, "dlfcn()")) {
    ints(
        "RTLD_LAZY"..0x00001,
        "RTLD_NOW"..0x00002,
        "RTLD_BINDING_MASK"..0x3,
        "RTLD_NOLOAD"..0x00004,
        "RTLD_DEEPBIND"..0x00008
    )

    ints(
        "RTLD_GLOBAL"..0x00100,
        "RTLD_LOCAL".."0",
        "RTLD_NODELETE"..0x01000
    )

    ints(
        "RTLD_DI_LINKMAP".."2"
    )

    opaque_p(
        "dlopen",

        nullable..charUTF8.const.p("filename"),
        int("mode")
    )

    charUTF8.p(
        "dlerror",
        void()
    )

    opaque_p(
        "dlsym",

        nullable..opaque_p("handle"), // RTLD_DEFAULT is NULL
        charASCII.const.p("name")
    )

    int(
        "dlclose",

        opaque_p("handle")
    )

    int(
        "dlinfo",

        opaque_p("handle"),
        int("request"),
        opaque_p("info")
    )

    customMethod("""
    /** glibc defines these functions in libc since 2.34, and in libdl.so.2 before that. */
    private static SymbolLookup dlfcn() {
        var libc = SymbolLookup.libraryLookup("libc.so.6", Arena.global());
        return libc.find("dlopen").isPresent()
            ? libc
            : SymbolLookup.libraryLookup("libdl.so.2", Arena.global());
    }""")
}