/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.opengl;

import org.jspecify.annotations.*;

import java.lang.foreign.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class GLX11 extends GLX {

    public static final Binding $ = ffmGenerate(Binding.class, GL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("glX")
    public interface Binding {
        @FFMPointer long QueryExtensionsString(MemorySegment __functionAddress, @FFMPointer long display, int screen);
        @FFMPointer long GetClientString(MemorySegment __functionAddress, @FFMPointer long display, int name);
        @FFMPointer long QueryServerString(MemorySegment __functionAddress, @FFMPointer long display, int screen, int name);
    }

    public static final int
        GLX_VENDOR     = 0x1,
        GLX_VERSION    = 0x2,
        GLX_EXTENSIONS = 0x3;

    protected GLX11() {
        throw new UnsupportedOperationException();
    }

    // --- [ glXQueryExtensionsString ] ---

    /** {@code char const * glXQueryExtensionsString(Display * display, int screen)} */
    public static long nglXQueryExtensionsString(long display, int screen) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXQueryExtensionsString;
        return $.QueryExtensionsString(__functionAddress, display, screen);
    }

    /** {@code char const * glXQueryExtensionsString(Display * display, int screen)} */
    public static @Nullable @NativeType("char const *") String glXQueryExtensionsString(@NativeType("Display *") long display, int screen) {
        var __result = nglXQueryExtensionsString(display, screen);
        return memASCIISafe(__result);
    }

    // --- [ glXGetClientString ] ---

    /** {@code char const * glXGetClientString(Display * display, int name)} */
    public static long nglXGetClientString(long display, int name) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXGetClientString;
        return $.GetClientString(__functionAddress, display, name);
    }

    /** {@code char const * glXGetClientString(Display * display, int name)} */
    public static @Nullable @NativeType("char const *") String glXGetClientString(@NativeType("Display *") long display, int name) {
        var __result = nglXGetClientString(display, name);
        return memASCIISafe(__result);
    }

    // --- [ glXQueryServerString ] ---

    /** {@code char const * glXQueryServerString(Display * display, int screen, int name)} */
    public static long nglXQueryServerString(long display, int screen, int name) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXQueryServerString;
        return $.QueryServerString(__functionAddress, display, screen, name);
    }

    /** {@code char const * glXQueryServerString(Display * display, int screen, int name)} */
    public static @Nullable @NativeType("char const *") String glXQueryServerString(@NativeType("Display *") long display, int screen, int name) {
        var __result = nglXQueryServerString(display, screen, name);
        return memASCIISafe(__result);
    }

}