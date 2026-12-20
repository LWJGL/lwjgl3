/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package bgfx.templates

import bgfx.*
import org.lwjgl.generator.*

val BGFXPlatform = "BGFXPlatform".nativeClass(Module.BGFX, prefix = "BGFX", prefixMethod = "bgfx_", binding = BGFX_BINDING_DELEGATE) {
    bgfx_render_frame_t.values(
        "RENDER_FRAME_NO_CONTEXT",
        "RENDER_FRAME_RENDER",
        "RENDER_FRAME_TIMEOUT",
        "RENDER_FRAME_EXITING",

        "RENDER_FRAME_COUNT"
    )

    bgfx_render_frame_t(
        "render_frame",

        int32_t("_msecs")
    )

    bgfx_internal_data_t.const.p(
        "get_internal_data",
        void()
    )
}
