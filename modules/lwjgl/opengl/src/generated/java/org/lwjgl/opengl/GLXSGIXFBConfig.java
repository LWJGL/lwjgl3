/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.opengl;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;
import org.lwjgl.system.linux.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class GLXSGIXFBConfig {

    public static final Binding $ = ffmGenerate(Binding.class, GL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("glX")
    public interface Binding {
        int GetFBConfigAttribSGIX(MemorySegment __functionAddress, @FFMPointer long display, @FFMPointer long config, int attribute, @FFMPointer long value);
        @FFMPointer long ChooseFBConfigSGIX(MemorySegment __functionAddress, @FFMPointer long display, int screen, @FFMNullable @FFMPointer long attrib_list, @FFMPointer long nelements);
        @FFMPointer long CreateGLXPixmapWithConfigSGIX(MemorySegment __functionAddress, @FFMPointer long display, @FFMPointer long config, @FFMCLong @FFMUnsigned long pixmap);
        @FFMPointer long CreateContextWithConfigSGIX(MemorySegment __functionAddress, @FFMPointer long display, @FFMPointer long config, int render_type, @FFMPointer long share_list, @FFMBooleanInt boolean direct);
        @FFMPointer long GetVisualFromFBConfigSGIX(MemorySegment __functionAddress, @FFMPointer long display, @FFMPointer long config);
        @FFMPointer long GetFBConfigFromVisualSGIX(MemorySegment __functionAddress, @FFMPointer long display, @FFMPointer long vis);
    }

    public static final int
        GLX_DRAWABLE_TYPE_SGIX = 0x8010,
        GLX_RENDER_TYPE_SGIX   = 0x8011,
        GLX_X_RENDERABLE_SGIX  = 0x8012;

    public static final int GLX_FBCONFIG_ID_SGIX = 0x8013;

    public static final int GLX_SCREEN_EXT = 0x800C;

    public static final int
        GLX_WINDOW_BIT_SGIX = 0x1,
        GLX_PIXMAP_BIT_SGIX = 0x2;

    public static final int
        GLX_RGBA_BIT_SGIX        = 0x1,
        GLX_COLOR_INDEX_BIT_SGIX = 0x2;

    public static final int
        GLX_RGBA_TYPE_SGIX        = 0x8014,
        GLX_COLOR_INDEX_TYPE_SGIX = 0x8015;

    protected GLXSGIXFBConfig() {
        throw new UnsupportedOperationException();
    }

    // --- [ glXGetFBConfigAttribSGIX ] ---

    /** {@code int glXGetFBConfigAttribSGIX(Display * display, GLXFBConfigSGIX config, int attribute, int * value)} */
    public static int nglXGetFBConfigAttribSGIX(long display, long config, int attribute, long value) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXGetFBConfigAttribSGIX;
        return $.GetFBConfigAttribSGIX(__functionAddress, display, config, attribute, value);
    }

    /** {@code int glXGetFBConfigAttribSGIX(Display * display, GLXFBConfigSGIX config, int attribute, int * value)} */
    public static int glXGetFBConfigAttribSGIX(@NativeType("Display *") long display, @NativeType("GLXFBConfigSGIX") long config, int attribute, @NativeType("int *") IntBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return nglXGetFBConfigAttribSGIX(display, config, attribute, memAddress(value));
    }

    // --- [ glXChooseFBConfigSGIX ] ---

    /** {@code GLXFBConfigSGIX * glXChooseFBConfigSGIX(Display * display, int screen, int const * attrib_list, int * nelements)} */
    public static long nglXChooseFBConfigSGIX(long display, int screen, long attrib_list, long nelements) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXChooseFBConfigSGIX;
        return $.ChooseFBConfigSGIX(__functionAddress, display, screen, attrib_list, nelements);
    }

    /** {@code GLXFBConfigSGIX * glXChooseFBConfigSGIX(Display * display, int screen, int const * attrib_list, int * nelements)} */
    public static @Nullable @NativeType("GLXFBConfigSGIX *") PointerBuffer glXChooseFBConfigSGIX(@NativeType("Display *") long display, int screen, @Nullable @NativeType("int const *") IntBuffer attrib_list) {
        if (CHECKS) {
            checkNTSafe(attrib_list);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var nelements = stack.callocInt(1);
        try {
            var __result = nglXChooseFBConfigSGIX(display, screen, memAddressSafe(attrib_list), memAddress(nelements));
            return memPointerBufferSafe(__result, nelements.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ glXCreateGLXPixmapWithConfigSGIX ] ---

    /** {@code GLXPixmap glXCreateGLXPixmapWithConfigSGIX(Display * display, GLXFBConfig config, Pixmap pixmap)} */
    public static @NativeType("GLXPixmap") long glXCreateGLXPixmapWithConfigSGIX(@NativeType("Display *") long display, @NativeType("GLXFBConfig") long config, @NativeType("Pixmap") long pixmap) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXCreateGLXPixmapWithConfigSGIX;
        return $.CreateGLXPixmapWithConfigSGIX(__functionAddress, display, config, pixmap);
    }

    // --- [ glXCreateContextWithConfigSGIX ] ---

    /** {@code GLXContext glXCreateContextWithConfigSGIX(Display * display, GLXFBConfig config, int render_type, GLXContext share_list, Bool direct)} */
    public static @NativeType("GLXContext") long glXCreateContextWithConfigSGIX(@NativeType("Display *") long display, @NativeType("GLXFBConfig") long config, int render_type, @NativeType("GLXContext") long share_list, @NativeType("Bool") boolean direct) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXCreateContextWithConfigSGIX;
        return $.CreateContextWithConfigSGIX(__functionAddress, display, config, render_type, share_list, direct);
    }

    // --- [ glXGetVisualFromFBConfigSGIX ] ---

    /** {@code XVisualInfo * glXGetVisualFromFBConfigSGIX(Display * display, GLXFBConfig config)} */
    public static long nglXGetVisualFromFBConfigSGIX(long display, long config) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXGetVisualFromFBConfigSGIX;
        return $.GetVisualFromFBConfigSGIX(__functionAddress, display, config);
    }

    /** {@code XVisualInfo * glXGetVisualFromFBConfigSGIX(Display * display, GLXFBConfig config)} */
    public static @Nullable @NativeType("XVisualInfo *") XVisualInfo glXGetVisualFromFBConfigSGIX(@NativeType("Display *") long display, @NativeType("GLXFBConfig") long config) {
        var __result = nglXGetVisualFromFBConfigSGIX(display, config);
        return XVisualInfo.createSafe(__result);
    }

    // --- [ glXGetFBConfigFromVisualSGIX ] ---

    /** {@code GLXFBConfigSGIX glXGetFBConfigFromVisualSGIX(Display * display, XVisualInfo * vis)} */
    public static long nglXGetFBConfigFromVisualSGIX(long display, long vis) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXGetFBConfigFromVisualSGIX;
        if (CHECKS) {
            XVisualInfo.validate(vis);
        }
        return $.GetFBConfigFromVisualSGIX(__functionAddress, display, vis);
    }

    /** {@code GLXFBConfigSGIX glXGetFBConfigFromVisualSGIX(Display * display, XVisualInfo * vis)} */
    public static @NativeType("GLXFBConfigSGIX") long glXGetFBConfigFromVisualSGIX(@NativeType("Display *") long display, @NativeType("XVisualInfo *") XVisualInfo vis) {
        return nglXGetFBConfigFromVisualSGIX(display, vis.address());
    }

}