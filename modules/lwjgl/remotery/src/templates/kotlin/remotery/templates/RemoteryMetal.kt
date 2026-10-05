/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package remotery.templates

import org.lwjgl.generator.*
import remotery.*

val RemoteryMetal = "RemoteryMetal".nativeClass(Module.REMOTERY, nativeSubPath = "macos", prefix = "RMT_", binding = REMOTERY_BINDING_DELEGATE) {
    NativeName("_rmt_BindMetal")..void(
        "BindMetal",

        id("command_buffer")
    )

    NativeName("_rmt_UnbindMetal")..void("UnbindMetal")

    NativeName("_rmt_BeginMetalSample")..rmtError(
        "BeginMetalSample",

        rmtPStr("name"),
        Check(1)..nullable..rmtU32.p("hash_cache")
    )

    NativeName("_rmt_EndMetalSample")..void("EndMetalSample")
}