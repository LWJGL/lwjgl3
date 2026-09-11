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

public class GLX13 extends GLX12 {

    public static final Binding $ = ffmGenerate(Binding.class, GL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("glX")
    public interface Binding {
        @FFMPointer long GetFBConfigs(MemorySegment __functionAddress, @FFMPointer long display, int screen, @FFMPointer long nelements);
        @FFMPointer long ChooseFBConfig(MemorySegment __functionAddress, @FFMPointer long display, int screen, @FFMNullable @FFMPointer long attrib_list, @FFMPointer long nelements);
        int GetFBConfigAttrib(MemorySegment __functionAddress, @FFMPointer long display, @FFMPointer long config, int attribute, @FFMPointer long value);
        @FFMPointer long GetVisualFromFBConfig(MemorySegment __functionAddress, @FFMPointer long display, @FFMPointer long config);
        @FFMPointer long CreateWindow(MemorySegment __functionAddress, @FFMPointer long display, @FFMPointer long config, @FFMCLong @FFMUnsigned long win, @FFMNullable @FFMPointer long attrib_list);
        @FFMPointer long CreatePixmap(MemorySegment __functionAddress, @FFMPointer long display, @FFMPointer long config, @FFMCLong @FFMUnsigned long pixmap, @FFMNullable @FFMPointer long attrib_list);
        void DestroyPixmap(MemorySegment __functionAddress, @FFMPointer long display, @FFMPointer long pixmap);
        @FFMPointer long CreatePbuffer(MemorySegment __functionAddress, @FFMPointer long display, @FFMPointer long config, @FFMNullable @FFMPointer long attrib_list);
        void DestroyPbuffer(MemorySegment __functionAddress, @FFMPointer long display, @FFMPointer long pbuf);
        void QueryDrawable(MemorySegment __functionAddress, @FFMPointer long display, @FFMPointer long draw, int attribute, @FFMPointer long value);
        @FFMPointer long CreateNewContext(MemorySegment __functionAddress, @FFMPointer long display, @FFMPointer long config, int render_type, @FFMNullable @FFMPointer long share_list, @FFMBooleanInt boolean direct);
        @FFMBooleanInt boolean MakeContextCurrent(MemorySegment __functionAddress, @FFMPointer long display, @FFMNullable @FFMPointer long draw, @FFMNullable @FFMPointer long read, @FFMNullable @FFMPointer long ctx);
        @FFMPointer long GetCurrentReadDrawable(MemorySegment __functionAddress);
        int QueryContext(MemorySegment __functionAddress, @FFMPointer long display, @FFMPointer long ctx, int attribute, @FFMPointer long value);
        void SelectEvent(MemorySegment __functionAddress, @FFMPointer long display, @FFMPointer long draw, @FFMCLong @FFMUnsigned long event_mask);
        void GetSelectedEvent(MemorySegment __functionAddress, @FFMPointer long display, @FFMPointer long draw, @FFMPointer long event_mask);
    }

    public static final int
        GLX_WINDOW_BIT              = 0x1,
        GLX_PIXMAP_BIT              = 0x2,
        GLX_PBUFFER_BIT             = 0x4,
        GLX_RGBA_BIT                = 0x1,
        GLX_COLOR_INDEX_BIT         = 0x2,
        GLX_PBUFFER_CLOBBER_MASK    = 0x8000000,
        GLX_FRONT_LEFT_BUFFER_BIT   = 0x1,
        GLX_FRONT_RIGHT_BUFFER_BIT  = 0x2,
        GLX_BACK_LEFT_BUFFER_BIT    = 0x4,
        GLX_BACK_RIGHT_BUFFER_BIT   = 0x8,
        GLX_AUX_BUFFERS_BIT         = 0x10,
        GLX_DEPTH_BUFFER_BIT        = 0x20,
        GLX_STENCIL_BUFFER_BIT      = 0x40,
        GLX_ACCUM_BUFFER_BIT        = 0x80,
        GLX_CONFIG_CAVEAT           = 0x20,
        GLX_X_VISUAL_TYPE           = 0x22,
        GLX_TRANSPARENT_TYPE        = 0x23,
        GLX_TRANSPARENT_INDEX_VALUE = 0x24,
        GLX_TRANSPARENT_RED_VALUE   = 0x25,
        GLX_TRANSPARENT_GREEN_VALUE = 0x26,
        GLX_TRANSPARENT_BLUE_VALUE  = 0x27,
        GLX_TRANSPARENT_ALPHA_VALUE = 0x28,
        GLX_DONT_CARE               = 0xFFFFFFFF,
        GLX_NONE                    = 0x8000,
        GLX_SLOW_CONFIG             = 0x8001,
        GLX_TRUE_COLOR              = 0x8002,
        GLX_DIRECT_COLOR            = 0x8003,
        GLX_PSEUDO_COLOR            = 0x8004,
        GLX_STATIC_COLOR            = 0x8005,
        GLX_GRAY_SCALE              = 0x8006,
        GLX_STATIC_GRAY             = 0x8007,
        GLX_TRANSPARENT_RGB         = 0x8008,
        GLX_TRANSPARENT_INDEX       = 0x8009,
        GLX_VISUAL_ID               = 0x800B,
        GLX_SCREEN                  = 0x800C,
        GLX_NON_CONFORMANT_CONFIG   = 0x800D,
        GLX_DRAWABLE_TYPE           = 0x8010,
        GLX_RENDER_TYPE             = 0x8011,
        GLX_X_RENDERABLE            = 0x8012,
        GLX_FBCONFIG_ID             = 0x8013,
        GLX_RGBA_TYPE               = 0x8014,
        GLX_COLOR_INDEX_TYPE        = 0x8015,
        GLX_MAX_PBUFFER_WIDTH       = 0x8016,
        GLX_MAX_PBUFFER_HEIGHT      = 0x8017,
        GLX_MAX_PBUFFER_PIXELS      = 0x8018,
        GLX_PRESERVED_CONTENTS      = 0x801B,
        GLX_LARGEST_PBUFFER         = 0x801C,
        GLX_WIDTH                   = 0x801D,
        GLX_HEIGHT                  = 0x801E,
        GLX_EVENT_MASK              = 0x801F,
        GLX_DAMAGED                 = 0x8020,
        GLX_SAVED                   = 0x8021,
        GLX_WINDOW                  = 0x8022,
        GLX_PBUFFER                 = 0x8023,
        GLX_PBUFFER_HEIGHT          = 0x8040,
        GLX_PBUFFER_WIDTH           = 0x8041;

    protected GLX13() {
        throw new UnsupportedOperationException();
    }

    // --- [ glXGetFBConfigs ] ---

    /** {@code GLXFBConfig * glXGetFBConfigs(Display * display, int screen, int * nelements)} */
    public static long nglXGetFBConfigs(long display, int screen, long nelements) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXGetFBConfigs;
        return $.GetFBConfigs(__functionAddress, display, screen, nelements);
    }

    /** {@code GLXFBConfig * glXGetFBConfigs(Display * display, int screen, int * nelements)} */
    public static @Nullable @NativeType("GLXFBConfig *") PointerBuffer glXGetFBConfigs(@NativeType("Display *") long display, int screen) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var nelements = stack.callocInt(1);
        try {
            var __result = nglXGetFBConfigs(display, screen, memAddress(nelements));
            return memPointerBufferSafe(__result, nelements.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ glXChooseFBConfig ] ---

    /** {@code GLXFBConfig * glXChooseFBConfig(Display * display, int screen, int const * attrib_list, int * nelements)} */
    public static long nglXChooseFBConfig(long display, int screen, long attrib_list, long nelements) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXChooseFBConfig;
        return $.ChooseFBConfig(__functionAddress, display, screen, attrib_list, nelements);
    }

    /** {@code GLXFBConfig * glXChooseFBConfig(Display * display, int screen, int const * attrib_list, int * nelements)} */
    public static @Nullable @NativeType("GLXFBConfig *") PointerBuffer glXChooseFBConfig(@NativeType("Display *") long display, int screen, @Nullable @NativeType("int const *") IntBuffer attrib_list) {
        if (CHECKS) {
            checkNTSafe(attrib_list);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var nelements = stack.callocInt(1);
        try {
            var __result = nglXChooseFBConfig(display, screen, memAddressSafe(attrib_list), memAddress(nelements));
            return memPointerBufferSafe(__result, nelements.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ glXGetFBConfigAttrib ] ---

    /** {@code int glXGetFBConfigAttrib(Display * display, GLXFBConfig config, int attribute, int * value)} */
    public static int nglXGetFBConfigAttrib(long display, long config, int attribute, long value) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXGetFBConfigAttrib;
        return $.GetFBConfigAttrib(__functionAddress, display, config, attribute, value);
    }

    /** {@code int glXGetFBConfigAttrib(Display * display, GLXFBConfig config, int attribute, int * value)} */
    public static int glXGetFBConfigAttrib(@NativeType("Display *") long display, @NativeType("GLXFBConfig") long config, int attribute, @NativeType("int *") IntBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return nglXGetFBConfigAttrib(display, config, attribute, memAddress(value));
    }

    // --- [ glXGetVisualFromFBConfig ] ---

    /** {@code XVisualInfo * glXGetVisualFromFBConfig(Display * display, GLXFBConfig config)} */
    public static long nglXGetVisualFromFBConfig(long display, long config) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXGetVisualFromFBConfig;
        return $.GetVisualFromFBConfig(__functionAddress, display, config);
    }

    /** {@code XVisualInfo * glXGetVisualFromFBConfig(Display * display, GLXFBConfig config)} */
    public static @Nullable @NativeType("XVisualInfo *") XVisualInfo glXGetVisualFromFBConfig(@NativeType("Display *") long display, @NativeType("GLXFBConfig") long config) {
        var __result = nglXGetVisualFromFBConfig(display, config);
        return XVisualInfo.createSafe(__result);
    }

    // --- [ glXCreateWindow ] ---

    /** {@code GLXWindow glXCreateWindow(Display * display, GLXFBConfig config, Window win, int const * attrib_list)} */
    public static long nglXCreateWindow(long display, long config, long win, long attrib_list) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXCreateWindow;
        return $.CreateWindow(__functionAddress, display, config, win, attrib_list);
    }

    /** {@code GLXWindow glXCreateWindow(Display * display, GLXFBConfig config, Window win, int const * attrib_list)} */
    public static @NativeType("GLXWindow") long glXCreateWindow(@NativeType("Display *") long display, @NativeType("GLXFBConfig") long config, @NativeType("Window") long win, @Nullable @NativeType("int const *") IntBuffer attrib_list) {
        if (CHECKS) {
            checkNTSafe(attrib_list);
        }
        return nglXCreateWindow(display, config, win, memAddressSafe(attrib_list));
    }

    // --- [ glXCreatePixmap ] ---

    /** {@code GLXPixmap glXCreatePixmap(Display * display, GLXFBConfig config, Pixmap pixmap, int const * attrib_list)} */
    public static long nglXCreatePixmap(long display, long config, long pixmap, long attrib_list) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXCreatePixmap;
        return $.CreatePixmap(__functionAddress, display, config, pixmap, attrib_list);
    }

    /** {@code GLXPixmap glXCreatePixmap(Display * display, GLXFBConfig config, Pixmap pixmap, int const * attrib_list)} */
    public static @NativeType("GLXPixmap") long glXCreatePixmap(@NativeType("Display *") long display, @NativeType("GLXFBConfig") long config, @NativeType("Pixmap") long pixmap, @Nullable @NativeType("int const *") IntBuffer attrib_list) {
        if (CHECKS) {
            checkNTSafe(attrib_list);
        }
        return nglXCreatePixmap(display, config, pixmap, memAddressSafe(attrib_list));
    }

    // --- [ glXDestroyPixmap ] ---

    /** {@code void glXDestroyPixmap(Display * display, GLXPixmap pixmap)} */
    public static void glXDestroyPixmap(@NativeType("Display *") long display, @NativeType("GLXPixmap") long pixmap) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXDestroyPixmap;
        $.DestroyPixmap(__functionAddress, display, pixmap);
    }

    // --- [ glXCreatePbuffer ] ---

    /** {@code GLXPbuffer glXCreatePbuffer(Display * display, GLXFBConfig config, int const * attrib_list)} */
    public static long nglXCreatePbuffer(long display, long config, long attrib_list) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXCreatePbuffer;
        return $.CreatePbuffer(__functionAddress, display, config, attrib_list);
    }

    /** {@code GLXPbuffer glXCreatePbuffer(Display * display, GLXFBConfig config, int const * attrib_list)} */
    public static @NativeType("GLXPbuffer") long glXCreatePbuffer(@NativeType("Display *") long display, @NativeType("GLXFBConfig") long config, @Nullable @NativeType("int const *") IntBuffer attrib_list) {
        if (CHECKS) {
            checkNTSafe(attrib_list);
        }
        return nglXCreatePbuffer(display, config, memAddressSafe(attrib_list));
    }

    // --- [ glXDestroyPbuffer ] ---

    /** {@code void glXDestroyPbuffer(Display * display, GLXPbuffer pbuf)} */
    public static void glXDestroyPbuffer(@NativeType("Display *") long display, @NativeType("GLXPbuffer") long pbuf) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXDestroyPbuffer;
        $.DestroyPbuffer(__functionAddress, display, pbuf);
    }

    // --- [ glXQueryDrawable ] ---

    /** {@code void glXQueryDrawable(Display * display, GLXDrawable draw, int attribute, unsigned int * value)} */
    public static void nglXQueryDrawable(long display, long draw, int attribute, long value) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXQueryDrawable;
        $.QueryDrawable(__functionAddress, display, draw, attribute, value);
    }

    /** {@code void glXQueryDrawable(Display * display, GLXDrawable draw, int attribute, unsigned int * value)} */
    public static void glXQueryDrawable(@NativeType("Display *") long display, @NativeType("GLXDrawable") long draw, int attribute, @NativeType("unsigned int *") IntBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        nglXQueryDrawable(display, draw, attribute, memAddress(value));
    }

    /** {@code void glXQueryDrawable(Display * display, GLXDrawable draw, int attribute, unsigned int * value)} */
    public static @NativeType("void") int glXQueryDrawable(@NativeType("Display *") long display, @NativeType("GLXDrawable") long draw, int attribute) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var value = stack.callocInt(1);
            nglXQueryDrawable(display, draw, attribute, memAddress(value));
            return value.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ glXCreateNewContext ] ---

    /** {@code GLXContext glXCreateNewContext(Display * display, GLXFBConfig config, int render_type, GLXContext share_list, Bool direct)} */
    public static @NativeType("GLXContext") long glXCreateNewContext(@NativeType("Display *") long display, @NativeType("GLXFBConfig") long config, int render_type, @NativeType("GLXContext") long share_list, @NativeType("Bool") boolean direct) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXCreateNewContext;
        return $.CreateNewContext(__functionAddress, display, config, render_type, share_list, direct);
    }

    // --- [ glXMakeContextCurrent ] ---

    /** {@code Bool glXMakeContextCurrent(Display * display, GLXDrawable draw, GLXDrawable read, GLXContext ctx)} */
    public static @NativeType("Bool") boolean glXMakeContextCurrent(@NativeType("Display *") long display, @NativeType("GLXDrawable") long draw, @NativeType("GLXDrawable") long read, @NativeType("GLXContext") long ctx) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXMakeContextCurrent;
        return $.MakeContextCurrent(__functionAddress, display, draw, read, ctx);
    }

    // --- [ glXGetCurrentReadDrawable ] ---

    /** {@code GLXDrawable glXGetCurrentReadDrawable(void)} */
    public static @NativeType("GLXDrawable") long glXGetCurrentReadDrawable() {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXGetCurrentReadDrawable;
        return $.GetCurrentReadDrawable(__functionAddress);
    }

    // --- [ glXQueryContext ] ---

    /** {@code int glXQueryContext(Display * display, GLXContext ctx, int attribute, int * value)} */
    public static int nglXQueryContext(long display, long ctx, int attribute, long value) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXQueryContext;
        return $.QueryContext(__functionAddress, display, ctx, attribute, value);
    }

    /** {@code int glXQueryContext(Display * display, GLXContext ctx, int attribute, int * value)} */
    public static int glXQueryContext(@NativeType("Display *") long display, @NativeType("GLXContext") long ctx, int attribute, @NativeType("int *") IntBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return nglXQueryContext(display, ctx, attribute, memAddress(value));
    }

    // --- [ glXSelectEvent ] ---

    /** {@code void glXSelectEvent(Display * display, GLXDrawable draw, unsigned long event_mask)} */
    public static void glXSelectEvent(@NativeType("Display *") long display, @NativeType("GLXDrawable") long draw, @NativeType("unsigned long") long event_mask) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXSelectEvent;
        $.SelectEvent(__functionAddress, display, draw, event_mask);
    }

    // --- [ glXGetSelectedEvent ] ---

    /** {@code void glXGetSelectedEvent(Display * display, GLXDrawable draw, unsigned long * event_mask)} */
    public static void nglXGetSelectedEvent(long display, long draw, long event_mask) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXGetSelectedEvent;
        $.GetSelectedEvent(__functionAddress, display, draw, event_mask);
    }

    /** {@code void glXGetSelectedEvent(Display * display, GLXDrawable draw, unsigned long * event_mask)} */
    public static void glXGetSelectedEvent(@NativeType("Display *") long display, @NativeType("GLXDrawable") long draw, @NativeType("unsigned long *") CLongBuffer event_mask) {
        if (CHECKS) {
            check(event_mask, 1);
        }
        nglXGetSelectedEvent(display, draw, memAddress(event_mask));
    }

}