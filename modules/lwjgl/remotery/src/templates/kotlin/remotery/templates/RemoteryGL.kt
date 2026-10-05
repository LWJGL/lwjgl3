/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package remotery.templates

import org.lwjgl.generator.*
import remotery.*

val RemoteryGL = "RemoteryGL".nativeClass(Module.REMOTERY, prefix = "RMT_", binding = REMOTERY_BINDING_DELEGATE) {
    NativeName("_rmt_BindOpenGL")..void("BindOpenGL")

    NativeName("_rmt_UnbindOpenGL")..void("UnbindOpenGL")

    NativeName("_rmt_BeginOpenGLSample")..void(
        "BeginOpenGLSample",

        rmtPStr("name"),
        Check(1)..nullable..rmtU32.p("hash_cache")
    )

    NativeName("_rmt_EndOpenGLSample")..void("EndOpenGLSample")
}