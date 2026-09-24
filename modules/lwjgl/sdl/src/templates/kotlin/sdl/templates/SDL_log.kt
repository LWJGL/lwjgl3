/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package sdl.templates

import org.lwjgl.generator.*
import sdl.*

val SDL_log = "SDLLog".nativeClassSDL("SDL_log") {
    SDL_LogCategory.values(
        "LOG_CATEGORY_APPLICATION".."0",
        "LOG_CATEGORY_ERROR",
        "LOG_CATEGORY_ASSERT",
        "LOG_CATEGORY_SYSTEM",
        "LOG_CATEGORY_AUDIO",
        "LOG_CATEGORY_VIDEO",
        "LOG_CATEGORY_RENDER",
        "LOG_CATEGORY_INPUT",
        "LOG_CATEGORY_TEST",
        "LOG_CATEGORY_GPU",
        "LOG_CATEGORY_RESERVED2",
        "LOG_CATEGORY_RESERVED3",
        "LOG_CATEGORY_RESERVED4",
        "LOG_CATEGORY_RESERVED5",
        "LOG_CATEGORY_RESERVED6",
        "LOG_CATEGORY_RESERVED7",
        "LOG_CATEGORY_RESERVED8",
        "LOG_CATEGORY_RESERVED9",
        "LOG_CATEGORY_RESERVED10",
        "LOG_CATEGORY_CUSTOM"
    )

    SDL_LogPriority.values(
        "LOG_PRIORITY_INVALID".."0",
        "LOG_PRIORITY_TRACE",
        "LOG_PRIORITY_VERBOSE",
        "LOG_PRIORITY_DEBUG",
        "LOG_PRIORITY_INFO",
        "LOG_PRIORITY_WARN",
        "LOG_PRIORITY_ERROR",
        "LOG_PRIORITY_CRITICAL",
        "LOG_PRIORITY_COUNT"
    )

    void("SetLogPriorities", SDL_LogPriority("priority"))

    void(
        "SetLogPriority",

        int("category"),
        SDL_LogPriority("priority")
    )

    SDL_LogPriority("GetLogPriority", int("category"))

    void("ResetLogPriorities", void())

    bool(
        "SetLogPriorityPrefix",

        SDL_LogPriority("priority"),
        nullable..charUTF8.const.p("prefix")
    )

    UnboundVariadic..void("Log", charUTF8.const.p("fmt"))
    UnboundVariadic..void("LogTrace", int("category"), charUTF8.const.p("fmt"))
    UnboundVariadic..void("LogVerbose", int("category"), charUTF8.const.p("fmt"))
    UnboundVariadic..void("LogDebug", int("category"), charUTF8.const.p("fmt"))
    UnboundVariadic..void("LogInfo", int("category"), charUTF8.const.p("fmt"))
    UnboundVariadic..void("LogWarn", int("category"), charUTF8.const.p("fmt"))
    UnboundVariadic..void("LogError", int("category"), charUTF8.const.p("fmt"))
    UnboundVariadic..void("LogCritical", int("category"), charUTF8.const.p("fmt"))

    UnboundVariadic..void(
        "LogMessage",

        int("category"),
        SDL_LogPriority("priority"),
        charUTF8.const.p("fmt")
    )

    "SDL_LogOutputFunction".handle("GetDefaultLogOutputFunction", void())

    void(
        "GetLogOutputFunction",

        Check(1)..nullable..SDL_LogOutputFunction.p("callback"),
        Check(1)..nullable..opaque_p.p("userdata")
    )

    void(
        "SetLogOutputFunction",

        nullable..SDL_LogOutputFunction("callback"),
        nullable..opaque_p("userdata")
    )
}