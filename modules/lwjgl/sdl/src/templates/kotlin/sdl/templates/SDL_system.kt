/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package sdl.templates

import org.lwjgl.generator.*
import sdl.*

val SDL_system = "SDLSystem".nativeClassSDL("SDL_system") {
    /*IntConstant(
        "ANDROID_EXTERNAL_STORAGE_READ".."0x01",
        "ANDROID_EXTERNAL_STORAGE_WRITE".."0x02"
    )*/

    EnumConstant(
        "SANDBOX_NONE".enum("0"),
        "SANDBOX_UNKNOWN_CONTAINER".enum,
        "SANDBOX_FLATPAK".enum,
        "SANDBOX_SNAP".enum,
        "SANDBOX_MACOS".enum
    )

    void(
        "SetWindowsMessageHook",

        nullable..SDL_WindowsMessageHook("callback"),
        nullable..opaque_p("userdata")
    )

    int(
        "GetDirect3D9AdapterIndex",

        SDL_DisplayID("displayID")
    )

    bool(
        "GetDXGIOutputInfo",

        SDL_DisplayID("displayID"),
        Check(1)..int.p("adapterIndex"),
        Check(1)..int.p("outputIndex")
    )

    void(
        "SetX11EventHook",

        nullable..SDL_X11EventHook("callback"),
        nullable..opaque_p("userdata")
    )

    bool(
        "SetLinuxThreadPriority",

        Sint64("threadID"),
        int("priority")
    )

    bool(
        "SetLinuxThreadPriorityAndPolicy",

        Sint64("threadID"),
        int("sdlPriority"),
        int("schedPolicy")
    )

    /*bool(
        "SetiOSAnimationCallback",

        SDL_Window.p("window"),
        int("interval"),
        nullable..SDL_iOSAnimationCallback("callback"),
        nullable..opaque_p("callbackParam")
    )

    void(
        "SetiOSEventPump",

        bool("enabled")
    )*/

    /*opaque_p(
        "GetAndroidJNIEnv",

        void()
    )

    opaque_p(
        "GetAndroidActivity",

        void()
    )

    int(
        "GetAndroidSDKVersion",

        void()
    )

    bool(
        "IsChromebook",

        void()
    )

    bool(
        "IsDeXMode",

        void()
    )

    void(
        "SendAndroidBackButton",

        void()
    )

    charUTF8.const.p(
        "GetAndroidInternalStoragePath",

        void()
    )

    Uint32(
        "GetAndroidExternalStorageState",

        void()
    )

    charUTF8.const.p(
        "GetAndroidExternalStoragePath",

        void()
    )

    charUTF8.const.p(
        "GetAndroidCachePath",

        void()
    )

    bool(
        "RequestAndroidPermission",

        charUTF8.const.p("permission"),
        SDL_RequestAndroidPermissionCallback("cb"),
        nullable..opaque_p("userdata")
    )

    bool(
        "ShowAndroidToast",

        charUTF8.const.p("message"),
        int("duration"),
        int("gravity"),
        int("xoffset"),
        int("yoffset")
    )

    bool(
        "SendAndroidMessage",

        Uint32("command"),
        int("param")
    )*/

    bool("IsTablet", void())
    bool("IsTV", void())

    SDL_Sandbox(
        "GetSandbox",

        void()
    )

    /*void("OnApplicationWillTerminate", void())
    void("OnApplicationDidReceiveMemoryWarning", void())
    void("OnApplicationWillEnterBackground", void())
    void("OnApplicationDidEnterBackground", void())
    void("OnApplicationWillEnterForeground", void())
    void("OnApplicationDidEnterForeground", void())
    void("OnApplicationDidChangeStatusBarOrientation", void())*/

    /*bool(
        "GetGDKTaskQueue",

        Check(1)..XTaskQueueHandle.p("outTaskQueue")
    )

    bool(
        "GetGDKDefaultUser",

        Check(1)..XUserHandle.p("outUserHandle")
    )*/
}