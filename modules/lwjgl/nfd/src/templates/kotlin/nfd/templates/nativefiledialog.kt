/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package nfd.templates

import org.lwjgl.generator.*
import nfd.*
import core.linux.*

val nativefiledialog = "NativeFileDialog".nativeClass(Module.NFD, prefix = "NFD", prefixMethod = "NFD_", binding = NFD_BINDING) {

    nfdresult_t.values(
        "ERROR",
        "OKAY",
        "CANCEL"
    )

    enum.values(
        "WINDOW_HANDLE_TYPE_UNSET".."0",
        "WINDOW_HANDLE_TYPE_WINDOWS",
        "WINDOW_HANDLE_TYPE_COCOA",
        "WINDOW_HANDLE_TYPE_X11",
        "WINDOW_HANDLE_TYPE_WAYLAND",
    )

    ints("INTERFACE_VERSION".."2")

    NativeName("NFD_FreePathU8")..void(
        "FreePath",

        RawPointer..nfdchar_t.p("filePath")
    )

    nfdresult_t(
        "Init",

        void()
    )

    void(
        "Quit",

        void()
    )

    nfdresult_t(
        "SetWaylandDisplay",

        nullable..wl_display.p("display")
    ).ifDirective(null) { it.platform == "linux" || it.platform == "freebsd" }

    NativeName("NFD_OpenDialogU8")..nfdresult_t(
        "OpenDialog",

        Check(1)..nfdchar_t.p.p("outPath"),
        nullable..nfdfilteritem_t.const.p("filterList"),
        AutoSize("filterList")..nfdfiltersize_t("filterCount"),
        nullable..nfdchar_t.const.p("defaultPath")
    )

    NativeName("NFD_OpenDialogU8_With_Impl")..nfdresult_t(
        "OpenDialog_With",

        Expression("NFD_INTERFACE_VERSION", skipNormal = true)..size_t("version"),
        Check(1)..nfdchar_t.p.p("outPath"),
        nfdopendialogu8args_t.const.p("args")
    )

    NativeName("NFD_OpenDialogMultipleU8")..nfdresult_t(
        "OpenDialogMultiple",

        Check(1)..nfdpathset_t.const.p.p("outPath"),
        nullable..nfdfilteritem_t.const.p("filterList"),
        AutoSize("filterList")..nfdfiltersize_t("filterCount"),
        nullable..nfdchar_t.const.p("defaultPath")
    )

    NativeName("NFD_OpenDialogMultipleU8_With_Impl")..nfdresult_t(
        "OpenDialogMultiple_With",

        Expression("NFD_INTERFACE_VERSION", skipNormal = true)..size_t("version"),
        Check(1)..nfdpathset_t.const.p.p("outPath"),
        nfdopendialogu8args_t.const.p("args")
    )

    NativeName("NFD_SaveDialogU8")..nfdresult_t(
        "SaveDialog",

        Check(1)..nfdchar_t.p.p("outPath"),
        nullable..nfdfilteritem_t.const.p("filterList"),
        AutoSize("filterList")..nfdfiltersize_t("filterCount"),
        nullable..nfdchar_t.const.p("defaultPath"),
        nullable..nfdchar_t.const.p("defaultName")
    )

    NativeName("NFD_SaveDialogU8_With_Impl")..nfdresult_t(
        "SaveDialog_With",

        Expression("NFD_INTERFACE_VERSION", skipNormal = true)..size_t("version"),
        Check(1)..nfdchar_t.p.p("outPath"),
        nfdsavedialogu8args_t.const.p("args")
    )

    NativeName("NFD_PickFolderU8")..nfdresult_t(
        "PickFolder",

        Check(1)..nfdchar_t.p.p("outPath"),
        nullable..nfdchar_t.const.p("defaultPath")
    )

    NativeName("NFD_PickFolderU8_With_Impl")..nfdresult_t(
        "PickFolder_With",

        Expression("NFD_INTERFACE_VERSION", skipNormal = true)..size_t("version"),
        Check(1)..nfdchar_t.p.p("outPath"),
        nfdpickfolderu8args_t.const.p("args")
    )

    NativeName("NFD_PickFolderMultipleU8")..nfdresult_t(
        "PickFolderMultiple",

        Check(1)..nfdpathset_t.const.p.p("outPaths"),
        nullable..nfdchar_t.const.p("defaultPath")
    )

    NativeName("NFD_PickFolderMultipleU8_With_Impl")..nfdresult_t(
        "PickFolderMultiple_With",

        Expression("NFD_INTERFACE_VERSION", skipNormal = true)..size_t("version"),
        Check(1)..nfdpathset_t.const.p.p("outPaths"),
        nfdpickfolderu8args_t.const.p("args")
    )

    charUTF8.const.p(
        "GetError",

        void()
    )

    void(
        "ClearError",

        void()
    )

    nfdresult_t(
        "PathSet_GetCount",

        nfdpathset_t.const.p("pathSet"),
        Check(1)..nfdpathsetsize_t.p("count")
    )

    NativeName("NFD_PathSet_GetPathU8")..nfdresult_t(
        "PathSet_GetPath",

        nfdpathset_t.const.p("pathSet"),
        nfdpathsetsize_t("index"),
        Check(1)..nfdchar_t.p.p("outPath")
    )


    NativeName("NFD_PathSet_FreePathU8")..void(
        "PathSet_FreePath",

        RawPointer..nfdchar_t.const.p("filePath")
    )

    nfdresult_t(
        "PathSet_GetEnum",

        nfdpathset_t.const.p("pathSet"),
        nfdpathsetenum_t.p("outEnumerator")
    )

    void(
        "PathSet_FreeEnum",

        nfdpathsetenum_t.p("enumerator")
    )

    NativeName("NFD_PathSet_EnumNextU8")..nfdresult_t(
        "PathSet_EnumNext",

        nfdpathsetenum_t.p("enumerator"),
        Check(1)..nfdchar_t.p.p("outPath")
    )

    void(
        "PathSet_Free",

        nfdpathset_t.const.p("pathSet")
    )
}