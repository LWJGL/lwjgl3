/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package sdl.templates

import org.lwjgl.generator.*
import sdl.*

val SDL_blendmode = "SDLBlendMode".nativeClassSDL("SDL_blendmode") {
    ints(
        "BLENDMODE_NONE".."0x00000000",
        "BLENDMODE_BLEND".."0x00000001",
        "BLENDMODE_BLEND_PREMULTIPLIED".."0x00000010",
        "BLENDMODE_ADD".."0x00000002",
        "BLENDMODE_ADD_PREMULTIPLIED".."0x00000020",
        "BLENDMODE_MOD".."0x00000004",
        "BLENDMODE_MUL".."0x00000008",
        "BLENDMODE_INVALID".."0x7FFFFFFF"
    )

    SDL_BlendOperation.values(
        "BLENDOPERATION_ADD"..0x1,
        "BLENDOPERATION_SUBTRACT",
        "BLENDOPERATION_REV_SUBTRACT",
        "BLENDOPERATION_MINIMUM",
        "BLENDOPERATION_MAXIMUM"
    )

    SDL_BlendFactor.values(
        "BLENDFACTOR_ZERO"..0x1,
        "BLENDFACTOR_ONE",
        "BLENDFACTOR_SRC_COLOR",
        "BLENDFACTOR_ONE_MINUS_SRC_COLOR",
        "BLENDFACTOR_SRC_ALPHA",
        "BLENDFACTOR_ONE_MINUS_SRC_ALPHA",
        "BLENDFACTOR_DST_COLOR",
        "BLENDFACTOR_ONE_MINUS_DST_COLOR",
        "BLENDFACTOR_DST_ALPHA",
        "BLENDFACTOR_ONE_MINUS_DST_ALPHA"
    )

    SDL_BlendMode(
        "ComposeCustomBlendMode",

        SDL_BlendFactor("srcColorFactor"),
        SDL_BlendFactor("dstColorFactor"),
        SDL_BlendOperation("colorOperation"),
        SDL_BlendFactor("srcAlphaFactor"),
        SDL_BlendFactor("dstAlphaFactor"),
        SDL_BlendOperation("alphaOperation")
    )
}