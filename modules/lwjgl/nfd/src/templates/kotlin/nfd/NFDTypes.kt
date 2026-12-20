/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package nfd

import org.lwjgl.generator.*

val NFD_BINDING = simpleBinding(
    Module.NFD,
    libraryExpression = """Configuration.NFD_LIBRARY_NAME.get(Platform.mapLibraryNameBundled((Platform.get() == Platform.FREEBSD || Platform.get() == Platform.LINUX) && Configuration.NFD_LINUX_PORTAL.get(false) ? "lwjgl_nfd_portal" : "lwjgl_nfd"))""",
    bundledWithLWJGL = true,
    setupAllocator = true,
    exportSymbols = true
)

val nfdchar_t = CharType("nfdchar_t", CharMapping.UTF8)

val nfdpathset_t = "nfdpathset_t".opaque

val nfdfiltersize_t = typedef(unsigned_int, "nfdfiltersize_t")
val nfdpathsetsize_t = typedef(unsigned_int, "nfdpathsetsize_t")

val nfdresult_t = "nfdresult_t".enum

val nfdfilteritem_t = struct(Module.NFD, "NFDFilterItem", nativeName = "nfdfilteritem_t") {
    nfdchar_t.const.p("name")
    nfdchar_t.const.p("spec")
}

val nfdpathsetenum_t = struct(Module.NFD, "NFDPathSetEnum", nativeName = "nfdpathsetenum_t", mutable = false) {
    opaque_p("ptr")
    // The portal backend stores two leading pointers, ten ints and two trailing pointers.
    padding("3 * POINTER_SIZE + 10 * 4", "(Platform.get() == Platform.FREEBSD || Platform.get() == Platform.LINUX) && Configuration.NFD_LINUX_PORTAL.get(false)")
}

val nfdwindowhandle_t = struct(Module.NFD, "NFDWindowHandle", nativeName = "nfdwindowhandle_t") {
    size_t("type")
    nullable..opaque_p("handle")
}

private fun Struct.dialogOptions() {
    nfdwindowhandle_t("parentWindow")
    nullable..nfdchar_t.const.p("title")
    nullable..nfdchar_t.const.p("acceptLabel")
    nullable..nfdchar_t.const.p("cancelLabel")
}

val nfdopendialogu8args_t = struct(Module.NFD, "NFDOpenDialogArgs", nativeName = "nfdopendialogu8args_t") {
    nfdfilteritem_t.const.p("filterList")
    AutoSize("filterList", optional = true)..nfdfiltersize_t("filterCount")
    nullable..nfdchar_t.const.p("defaultPath")
    dialogOptions()
}

val nfdsavedialogu8args_t = struct(Module.NFD, "NFDSaveDialogArgs", nativeName = "nfdsavedialogu8args_t") {
    nfdfilteritem_t.const.p("filterList")
    AutoSize("filterList", optional = true)..nfdfiltersize_t("filterCount")
    nullable..nfdchar_t.const.p("defaultPath")
    nullable..nfdchar_t.const.p("defaultName")
    dialogOptions()
}

val nfdpickfolderu8args_t = struct(Module.NFD, "NFDPickFolderArgs", nativeName = "nfdpickfolderu8args_t") {
    nullable..nfdchar_t.const.p("defaultPath")
    dialogOptions()
}