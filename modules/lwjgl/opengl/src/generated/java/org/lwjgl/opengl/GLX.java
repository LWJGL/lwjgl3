/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.opengl;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;
import org.lwjgl.system.linux.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class GLX {

    public static final Binding $ = ffmGenerate(Binding.class, GL.LIBRARY_CONFIG);

    @FFMPrefix("glX")
    public interface Binding {
        @FFMBooleanInt boolean QueryExtension(@FFMPointer long display, @FFMPointer long error_base, @FFMPointer long event_base);
        @FFMBooleanInt boolean QueryVersion(@FFMPointer long display, @FFMPointer long major, @FFMPointer long minor);
        int GetConfig(@FFMPointer long display, @FFMPointer long visual, int attribute, @FFMPointer long value);
        @FFMPointer long ChooseVisual(@FFMPointer long display, int screen, @FFMNullable @FFMPointer long attrib_list);
        @FFMPointer long CreateContext(@FFMPointer long display, @FFMPointer long visual, @FFMNullable @FFMPointer long share_list, @FFMBooleanInt boolean direct);
        @FFMBooleanInt boolean MakeCurrent(@FFMPointer long display, @FFMNullable @FFMPointer long draw, @FFMNullable @FFMPointer long ctx);
        void CopyContext(@FFMPointer long display, @FFMPointer long source, @FFMPointer long dest, @FFMCLong @FFMUnsigned long mask);
        @FFMBooleanInt boolean IsDirect(@FFMPointer long display, @FFMPointer long ctx);
        void DestroyContext(@FFMPointer long display, @FFMPointer long ctx);
        @FFMPointer long GetCurrentContext();
        @FFMPointer long GetCurrentDrawable();
        void WaitGL();
        void WaitX();
        void SwapBuffers(@FFMPointer long display, @FFMPointer long draw);
        void UseXFont(@FFMCLong @FFMUnsigned long font, int first, int count, int list_base);
        @FFMPointer long CreateGLXPixmap(@FFMPointer long display, @FFMPointer long visual, @FFMCLong @FFMUnsigned long pixmap);
        void DestroyGLXPixmap(@FFMPointer long display, @FFMPointer long pixmap);
    }

    public static final int
        GLXBadContext                = 0,
        GLXBadContextState           = 1,
        GLXBadDrawable               = 2,
        GLXBadPixmap                 = 3,
        GLXBadContextTag             = 4,
        GLXBadCurrentWindow          = 5,
        GLXBadRenderRequest          = 6,
        GLXBadLargeRequest           = 7,
        GLXUnsupportedPrivateRequest = 8,
        GLXBadFBConfig               = 9,
        GLXBadPbuffer                = 10,
        GLXBadCurrentDrawable        = 11,
        GLXBadWindow                 = 12;

    public static final int
        GLX_USE_GL           = 1,
        GLX_BUFFER_SIZE      = 2,
        GLX_LEVEL            = 3,
        GLX_RGBA             = 4,
        GLX_DOUBLEBUFFER     = 5,
        GLX_STEREO           = 6,
        GLX_AUX_BUFFERS      = 7,
        GLX_RED_SIZE         = 8,
        GLX_GREEN_SIZE       = 9,
        GLX_BLUE_SIZE        = 10,
        GLX_ALPHA_SIZE       = 11,
        GLX_DEPTH_SIZE       = 12,
        GLX_STENCIL_SIZE     = 13,
        GLX_ACCUM_RED_SIZE   = 14,
        GLX_ACCUM_GREEN_SIZE = 15,
        GLX_ACCUM_BLUE_SIZE  = 16,
        GLX_ACCUM_ALPHA_SIZE = 17;

    public static final int
        GLX_BAD_SCREEN    = 1,
        GLX_BAD_ATTRIBUTE = 2,
        GLX_NO_EXTENSION  = 3,
        GLX_BAD_VISUAL    = 4,
        GLX_BAD_CONTEXT   = 5,
        GLX_BAD_VALUE     = 6,
        GLX_BAD_ENUM      = 7;

    protected GLX() {
        throw new UnsupportedOperationException();
    }

    // --- [ glXQueryExtension ] ---

    /** {@code Bool glXQueryExtension(Display * display, int * error_base, int * event_base)} */
    public static @NativeType("Bool") boolean glXQueryExtension(@NativeType("Display *") long display, @NativeType("int *") IntBuffer error_base, @NativeType("int *") IntBuffer event_base) {
        if (CHECKS) {
            check(error_base, 1);
            check(event_base, 1);
        }
        return $.QueryExtension(display, memAddress(error_base), memAddress(event_base));
    }

    // --- [ glXQueryVersion ] ---

    /** {@code Bool glXQueryVersion(Display * display, int * major, int * minor)} */
    public static @NativeType("Bool") boolean glXQueryVersion(@NativeType("Display *") long display, @NativeType("int *") IntBuffer major, @NativeType("int *") IntBuffer minor) {
        if (CHECKS) {
            check(major, 1);
            check(minor, 1);
        }
        return $.QueryVersion(display, memAddress(major), memAddress(minor));
    }

    // --- [ glXGetConfig ] ---

    /** {@code int glXGetConfig(Display * display, XVisualInfo * visual, int attribute, int * value)} */
    public static int nglXGetConfig(long display, long visual, int attribute, long value) {
        if (CHECKS) {
            XVisualInfo.validate(visual);
        }
        return $.GetConfig(display, visual, attribute, value);
    }

    /** {@code int glXGetConfig(Display * display, XVisualInfo * visual, int attribute, int * value)} */
    public static int glXGetConfig(@NativeType("Display *") long display, @NativeType("XVisualInfo *") XVisualInfo visual, int attribute, @NativeType("int *") IntBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return nglXGetConfig(display, visual.address(), attribute, memAddress(value));
    }

    // --- [ glXChooseVisual ] ---

    /** {@code XVisualInfo * glXChooseVisual(Display * display, int screen, int * attrib_list)} */
    public static @Nullable @NativeType("XVisualInfo *") XVisualInfo glXChooseVisual(@NativeType("Display *") long display, int screen, @Nullable @NativeType("int *") IntBuffer attrib_list) {
        if (CHECKS) {
            checkNTSafe(attrib_list);
        }
        var __result = $.ChooseVisual(display, screen, memAddressSafe(attrib_list));
        return XVisualInfo.createSafe(__result);
    }

    // --- [ glXCreateContext ] ---

    /** {@code GLXContext glXCreateContext(Display * display, XVisualInfo * visual, GLXContext share_list, Bool direct)} */
    public static long nglXCreateContext(long display, long visual, long share_list, int direct) {
        if (CHECKS) {
            XVisualInfo.validate(visual);
        }
        return $.CreateContext(display, visual, share_list, direct != 0);
    }

    /** {@code GLXContext glXCreateContext(Display * display, XVisualInfo * visual, GLXContext share_list, Bool direct)} */
    public static @NativeType("GLXContext") long glXCreateContext(@NativeType("Display *") long display, @NativeType("XVisualInfo *") XVisualInfo visual, @NativeType("GLXContext") long share_list, @NativeType("Bool") boolean direct) {
        return nglXCreateContext(display, visual.address(), share_list, direct ? 1 : 0);
    }

    // --- [ glXMakeCurrent ] ---

    /** {@code Bool glXMakeCurrent(Display * display, GLXDrawable draw, GLXContext ctx)} */
    public static @NativeType("Bool") boolean glXMakeCurrent(@NativeType("Display *") long display, @NativeType("GLXDrawable") long draw, @NativeType("GLXContext") long ctx) {
        return $.MakeCurrent(display, draw, ctx);
    }

    // --- [ glXCopyContext ] ---

    /** {@code void glXCopyContext(Display * display, GLXContext source, GLXContext dest, unsigned long mask)} */
    public static void glXCopyContext(@NativeType("Display *") long display, @NativeType("GLXContext") long source, @NativeType("GLXContext") long dest, @NativeType("unsigned long") long mask) {
        $.CopyContext(display, source, dest, mask);
    }

    // --- [ glXIsDirect ] ---

    /** {@code Bool glXIsDirect(Display * display, GLXContext ctx)} */
    public static @NativeType("Bool") boolean glXIsDirect(@NativeType("Display *") long display, @NativeType("GLXContext") long ctx) {
        return $.IsDirect(display, ctx);
    }

    // --- [ glXDestroyContext ] ---

    /** {@code void glXDestroyContext(Display * display, GLXContext ctx)} */
    public static void glXDestroyContext(@NativeType("Display *") long display, @NativeType("GLXContext") long ctx) {
        $.DestroyContext(display, ctx);
    }

    // --- [ glXGetCurrentContext ] ---

    /** {@code GLXContext glXGetCurrentContext(void)} */
    public static @NativeType("GLXContext") long glXGetCurrentContext() {
        return $.GetCurrentContext();
    }

    // --- [ glXGetCurrentDrawable ] ---

    /** {@code GLXDrawable glXGetCurrentDrawable(void)} */
    public static @NativeType("GLXDrawable") long glXGetCurrentDrawable() {
        return $.GetCurrentDrawable();
    }

    // --- [ glXWaitGL ] ---

    /** {@code void glXWaitGL(void)} */
    public static void glXWaitGL() {
        $.WaitGL();
    }

    // --- [ glXWaitX ] ---

    /** {@code void glXWaitX(void)} */
    public static void glXWaitX() {
        $.WaitX();
    }

    // --- [ glXSwapBuffers ] ---

    /** {@code void glXSwapBuffers(Display * display, GLXDrawable draw)} */
    public static void glXSwapBuffers(@NativeType("Display *") long display, @NativeType("GLXDrawable") long draw) {
        $.SwapBuffers(display, draw);
    }

    // --- [ glXUseXFont ] ---

    /** {@code void glXUseXFont(Font font, int first, int count, int list_base)} */
    public static void glXUseXFont(@NativeType("Font") long font, int first, int count, int list_base) {
        $.UseXFont(font, first, count, list_base);
    }

    // --- [ glXCreateGLXPixmap ] ---

    /** {@code GLXPixmap glXCreateGLXPixmap(Display * display, XVisualInfo * visual, Pixmap pixmap)} */
    public static long nglXCreateGLXPixmap(long display, long visual, long pixmap) {
        if (CHECKS) {
            XVisualInfo.validate(visual);
        }
        return $.CreateGLXPixmap(display, visual, pixmap);
    }

    /** {@code GLXPixmap glXCreateGLXPixmap(Display * display, XVisualInfo * visual, Pixmap pixmap)} */
    public static @NativeType("GLXPixmap") long glXCreateGLXPixmap(@NativeType("Display *") long display, @NativeType("XVisualInfo *") XVisualInfo visual, @NativeType("Pixmap") long pixmap) {
        return nglXCreateGLXPixmap(display, visual.address(), pixmap);
    }

    // --- [ glXDestroyGLXPixmap ] ---

    /** {@code void glXDestroyGLXPixmap(Display * display, GLXPixmap pixmap)} */
    public static void glXDestroyGLXPixmap(@NativeType("Display *") long display, @NativeType("GLXPixmap") long pixmap) {
        $.DestroyGLXPixmap(display, pixmap);
    }

}