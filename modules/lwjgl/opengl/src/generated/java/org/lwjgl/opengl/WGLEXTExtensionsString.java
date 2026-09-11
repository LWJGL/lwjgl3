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

public class WGLEXTExtensionsString {

    public static final Binding $ = ffmGenerate(Binding.class, GL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("wgl")
    public interface Binding {
        @FFMPointer long GetExtensionsStringEXT(MemorySegment __functionAddress);
    }

    protected WGLEXTExtensionsString() {
        throw new UnsupportedOperationException();
    }

    // --- [ wglGetExtensionsStringEXT ] ---

    /** {@code char const * wglGetExtensionsStringEXT(void)} */
    public static long nwglGetExtensionsStringEXT() {
        var __functionAddress = GL.getCapabilitiesWGL().wglGetExtensionsStringEXT;
        return $.GetExtensionsStringEXT(__functionAddress);
    }

    /** {@code char const * wglGetExtensionsStringEXT(void)} */
    public static @Nullable @NativeType("char const *") String wglGetExtensionsStringEXT() {
        var __result = nwglGetExtensionsStringEXT();
        return memASCIISafe(__result);
    }

}