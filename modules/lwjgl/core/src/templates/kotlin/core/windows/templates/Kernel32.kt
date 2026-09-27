/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package core.windows.templates

import org.lwjgl.generator.*
import core.windows.*
import java.io.PrintWriter

val Kernel32 = "Kernel32".nativeClass(Module.CORE_WINDOWS, nativeSubPath = "windows", binding = object : SimpleBinding(Module.CORE_WINDOWS, "KERNEL32") {
    override fun generateFunctionSetup(writer: PrintWriter, nativeClass: NativeClass) {
        with(writer) {
            println(
                """
    private static final SharedLibrary KERNEL32 = new WindowsLibrary("kernel32.dll", WindowsLibrary.GetModuleHandleBootstrap("kernel32"));"""
            )
            generateBindingInterface(nativeClass)
            println("""
    /** Returns the kernel32 {@link SharedLibrary}. */
    public static SharedLibrary getLibrary() {
        return KERNEL32;
    }""")
        }
    }
}) {
    NativeName("GetModuleHandleW")..HMODULE(
        "GetModuleHandle",

        CaptureCallState.GetLastError.param,
        nullable..LPCTSTR("moduleName")
    )

    NativeName("GetModuleFileNameW")..DWORD(
        "GetModuleFileName",

        CaptureCallState.GetLastError.param,
        nullable..HMODULE("hModule"),
        Return(RESULT)..LPTSTR("lpFilename"),
        AutoSize("lpFilename")..DWORD("nSize")
    )

    NativeName("LoadLibraryW")..HMODULE(
        "LoadLibrary",

        CaptureCallState.GetLastError.param,
        LPCTSTR("name")
    )

    FARPROC(
        "GetProcAddress",

        CaptureCallState.GetLastError.param,
        HMODULE("handle"),
        LPCSTR("name")
    )

    BOOL(
        "FreeLibrary",

        CaptureCallState.GetLastError.param,
        HMODULE("handle")
    )
}