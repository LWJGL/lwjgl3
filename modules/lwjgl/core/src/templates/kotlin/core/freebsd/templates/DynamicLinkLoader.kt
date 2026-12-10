/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package core.freebsd.templates

import org.lwjgl.generator.*

// libc only has weak stubs of these functions, which the runtime linker overrides. A symbol lookup through a library handle finds the stubs, so this
// binding uses adapters, whose addresses the runtime linker resolves to its own functions.
val dlfcn = "DynamicLinkLoader".nativeClass(Module.CORE_FREEBSD, nativeSubPath = "freebsd", binding = NativeBinding(Module.CORE_FREEBSD)) {
    nativeImport("<dlfcn.h>")

    ints(
        "RTLD_LAZY".."1",
        "RTLD_NOW".."2",
        "RTLD_MODEMASK"..0x3,
        "RTLD_GLOBAL"..0x100,
        "RTLD_LOCAL".."0",
        "RTLD_TRACE"..0x200,
        "RTLD_NODELETE"..0x01000,
        "RTLD_NOLOAD"..0x02000,
        "RTLD_DEEPBIND"..0x04000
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

        opaque_p("handle"),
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
}