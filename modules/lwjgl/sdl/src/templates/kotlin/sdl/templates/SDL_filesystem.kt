/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package sdl.templates

import org.lwjgl.generator.*
import sdl.*

val SDL_filesystem = "SDLFileSystem".nativeClassSDL("SDL_filesystem") {
    javaImport("static org.lwjgl.sdl.SDLStdinc.*")

    SDL_Folder.values(
        "FOLDER_HOME".."0",
        "FOLDER_DESKTOP",
        "FOLDER_DOCUMENTS",
        "FOLDER_DOWNLOADS",
        "FOLDER_MUSIC",
        "FOLDER_PICTURES",
        "FOLDER_PUBLICSHARE",
        "FOLDER_SAVEDGAMES",
        "FOLDER_SCREENSHOTS",
        "FOLDER_TEMPLATES",
        "FOLDER_VIDEOS",
        "FOLDER_COUNT"
    )

    SDL_PathType.values(
        "PATHTYPE_NONE".."0",
        "PATHTYPE_FILE",
        "PATHTYPE_DIRECTORY",
        "PATHTYPE_OTHER"
    )

    ints(
        "GLOB_CASEINSENSITIVE".."1 << 0"
    )

    SDL_EnumerationResult.values(
        "ENUM_CONTINUE".."0",
        "ENUM_SUCCESS",
        "ENUM_FAILURE"
    )

    charUTF8.const.p(
        "GetBasePath",

        void()
    )

    SDLFreeResult..charUTF8.p(
        "GetPrefPath",

        charUTF8.const.p("org"),
        charUTF8.const.p("app")
    )

    charUTF8.const.p(
        "GetUserFolder",

        SDL_Folder("folder")
    )

    bool(
        "CreateDirectory",

        charUTF8.const.p("path")
    )

    bool(
        "EnumerateDirectory",

        charUTF8.const.p("path"),
        SDL_EnumerateDirectoryCallback("callback"),
        nullable..opaque_p("userdata")
    )

    bool(
        "RemovePath",

        charUTF8.const.p("path")
    )

    bool(
        "RenamePath",

        charUTF8.const.p("oldpath"),
        charUTF8.const.p("newpath")
    )

    bool(
        "CopyFile",

        charUTF8.const.p("oldpath"),
        charUTF8.const.p("newpath")
    )

    bool(
        "GetPathInfo",

        charUTF8.const.p("path"),
        nullable..SDL_PathInfo.p("info")
    )

    charUTF8.p.p(
        "GlobDirectory",

        charUTF8.const.p("path"),
        nullable..charUTF8.const.p("pattern"),
        SDL_GlobFlags("flags"),
        AutoSizeResult..int.p("count")
    )

    SDLFreeResult..charUTF8.p(
        "GetCurrentDirectory",

        void()
    )
}