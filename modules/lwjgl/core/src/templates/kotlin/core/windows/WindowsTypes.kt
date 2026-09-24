/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package core.windows

import org.lwjgl.generator.*

// UNICODE is defined WindowsLWJGL.h, so all T* types below are UTF16.

val VOID = "VOID".void

val HANDLE = "HANDLE".handle

val BOOL = PrimitiveType("BOOL", PrimitiveMapping.BOOLEAN4)
val BYTE = IntegerType("BYTE", PrimitiveMapping.BYTE)
val WORD = IntegerType("WORD", PrimitiveMapping.USHORT, unsigned = true)
val SHORT = IntegerType("SHORT", PrimitiveMapping.SHORT)
val USHORT = IntegerType("USHORT", PrimitiveMapping.USHORT, unsigned = true)
val UINT = IntegerType("UINT", PrimitiveMapping.INT, unsigned = true)
val DWORD = IntegerType("DWORD", PrimitiveMapping.INT)
val LONG = IntegerType("LONG", PrimitiveMapping.INT)
val ULONG = IntegerType("ULONG", PrimitiveMapping.INT, unsigned = true)
val LONGLONG = IntegerType("LONGLONG", PrimitiveMapping.LONG)
val FLOAT = PrimitiveType("FLOAT", PrimitiveMapping.FLOAT)
val LDOUBLE = PrimitiveType("LDOUBLE", PrimitiveMapping.DOUBLE)

val ATOM = typedef(WORD, "ATOM")

val PULONG = typedef(ULONG.p, "PULONG")

val UINT_PTR = IntegerType("UINT_PTR", PrimitiveMapping.POINTER, unsigned = true)
val LONG_PTR = IntegerType("LONG_PTR", PrimitiveMapping.POINTER)
val ULONG_PTR = IntegerType("ULONG_PTR", PrimitiveMapping.POINTER, unsigned = true)

val LRESULT = typedef(LONG_PTR, "LRESULT")
val WPARAM = typedef(UINT_PTR, "WPARAM")
val LPARAM = typedef(LONG_PTR, "LPARAM")

val CHAR = CharType("CHAR", CharMapping.ASCII)
val WCHAR = CharType("WCHAR", CharMapping.UTF16)
val TCHAR = CharType("TCHAR", CharMapping.UTF16)

val LPCSTR = typedef(CHAR.const.p, "LPCSTR")
val LPCWSTR = typedef(WCHAR.const.p, "LPCWSTR")
val LPCTSTR = typedef(TCHAR.const.p, "LPCTSTR")
val LPWSTR = typedef(WCHAR.p, "LPWSTR")
val LPTSTR = typedef(TCHAR.p, "LPTSTR")

val FARPROC = "FARPROC".handle
val PROC = "PROC".handle
val PVOID = "PVOID".handle
val LPVOID = "LPVOID".handle

val HINSTANCE = typedef(HANDLE, "HINSTANCE")
val HLOCAL = typedef(HANDLE, "HLOCAL")
val HMODULE = typedef(HANDLE, "HMODULE")
val HWND = typedef(HANDLE, "HWND")
val HMENU = typedef(HANDLE, "HMENU")
val HDC = typedef(HANDLE, "HDC")
val HGLRC = typedef(HANDLE, "HGLRC")
val HBITMAP = typedef(HANDLE, "HBITMAP")
val HPALETTE = typedef(HANDLE, "HPALETTE")
val HICON = typedef(HANDLE, "HICON")
val HCURSOR = typedef(HANDLE, "HCURSOR")
val HBRUSH = typedef(HANDLE, "HBRUSH")
val HTOUCHINPUT = typedef(HANDLE, "HTOUCHINPUT")
val HMONITOR = typedef(HANDLE, "HMONITOR")
val DPI_AWARENESS_CONTEXT = typedef(HANDLE, "DPI_AWARENESS_CONTEXT")

val COLORREF = typedef(DWORD, "COLORREF")

val DPI_AWARENESS = "DPI_AWARENESS".enum

val LARGE_INTEGER = union(Module.CORE_WINDOWS, "LARGE_INTEGER") {
    struct {
        DWORD("LowPart")
        LONG("HighPart")
    }("u")
    LONGLONG("QuadPart")
}

/*val POINTFLOAT = struct(Binding.CORE_WINDOWS, "POINTFLOAT") {
    FLOAT("x")
    FLOAT("y")
}

val GLYPHMETRICSFLOAT = struct(Binding.CORE_WINDOWS, "GLYPHMETRICSFLOAT", mutable = false) {
    FLOAT("gmfBlackBoxX")
    FLOAT("gmfBlackBoxY")
    POINTFLOAT("gmfptGlyphOrigin")
    FLOAT("gmfCellIncX")
    FLOAT("gmfCellIncY")
}
val LPGLYPHMETRICSFLOAT = GLYPHMETRICSFLOAT.p("LPGLYPHMETRICSFLOAT")*/

val POINT = struct(Module.CORE_WINDOWS, "POINT") {
    LONG("x")
    LONG("y")
}
val LPPOINT = typedef(POINT.p, "LPPOINT")

val RECT = struct(Module.CORE_WINDOWS, "RECT") {
    LONG("left")
    LONG("top")
    LONG("right")
    LONG("bottom")
}
val LPRECT = typedef(RECT.p, "LPRECT")

val MSG = struct(Module.CORE_WINDOWS, "MSG") {
    nullable..HWND("hwnd")
    UINT("message")
    WPARAM("wParam")
    LPARAM("lParam")
    DWORD("time")
    POINT("pt")
}
val LPMSG = typedef(MSG.p, "LPMSG")

val SECURITY_ATTRIBUTES = struct(Module.CORE_WINDOWS, "SECURITY_ATTRIBUTES") {
    DWORD("nLength")
    LPVOID("lpSecurityDescriptor")
    BOOL("bInheritHandle")
}