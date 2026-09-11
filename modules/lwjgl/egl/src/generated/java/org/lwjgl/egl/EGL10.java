/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.egl;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class EGL10 {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMBooleanInt boolean ChooseConfig(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMNullable @FFMPointer long attrib_list, @FFMNullable @FFMPointer long configs, int config_size, @FFMPointer long num_config);
        @FFMBooleanInt boolean CopyBuffers(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long surface, @FFMPointer long target);
        @FFMPointer long CreateContext(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMNullable @FFMPointer long config, @FFMNullable @FFMPointer long share_context, @FFMNullable @FFMPointer long attrib_list);
        @FFMPointer long CreatePbufferSurface(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long config, @FFMNullable @FFMPointer long attrib_list);
        @FFMPointer long CreatePixmapSurface(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long config, @FFMPointer long pixmap, @FFMNullable @FFMPointer long attrib_list);
        @FFMPointer long CreateWindowSurface(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long config, @FFMPointer long win, @FFMNullable @FFMPointer long attrib_list);
        @FFMBooleanInt boolean DestroyContext(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long ctx);
        @FFMBooleanInt boolean DestroySurface(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long surface);
        @FFMBooleanInt boolean GetConfigAttrib(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long config, int attribute, @FFMPointer long value);
        @FFMBooleanInt boolean GetConfigs(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMNullable @FFMPointer long configs, int config_size, @FFMPointer long num_config);
        @FFMPointer long GetCurrentDisplay(MemorySegment __functionAddress);
        @FFMPointer long GetCurrentSurface(MemorySegment __functionAddress, int readdraw);
        @FFMPointer long GetDisplay(MemorySegment __functionAddress, @FFMNullable @FFMPointer long display_id);
        int GetError(MemorySegment __functionAddress);
        @FFMPointer long GetProcAddress(MemorySegment __functionAddress, @FFMPointer long procname);
        @FFMBooleanInt boolean Initialize(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMNullable @FFMPointer long major, @FFMNullable @FFMPointer long minor);
        @FFMBooleanInt boolean MakeCurrent(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMNullable @FFMPointer long draw, @FFMNullable @FFMPointer long read, @FFMNullable @FFMPointer long ctx);
        @FFMBooleanInt boolean QueryContext(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long ctx, int attribute, @FFMPointer long value);
        @FFMPointer long QueryString(MemorySegment __functionAddress, @FFMNullable @FFMPointer long dpy, int name);
        @FFMBooleanInt boolean QuerySurface(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long surface, int attribute, @FFMPointer long value);
        @FFMBooleanInt boolean SwapBuffers(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long surface);
        @FFMBooleanInt boolean Terminate(MemorySegment __functionAddress, @FFMPointer long dpy);
        @FFMBooleanInt boolean WaitGL(MemorySegment __functionAddress);
        @FFMBooleanInt boolean WaitNative(MemorySegment __functionAddress, int engine);
    }

    public static final int
        EGL_ALPHA_SIZE              = 0x3021,
        EGL_BAD_ACCESS              = 0x3002,
        EGL_BAD_ALLOC               = 0x3003,
        EGL_BAD_ATTRIBUTE           = 0x3004,
        EGL_BAD_CONFIG              = 0x3005,
        EGL_BAD_CONTEXT             = 0x3006,
        EGL_BAD_CURRENT_SURFACE     = 0x3007,
        EGL_BAD_DISPLAY             = 0x3008,
        EGL_BAD_MATCH               = 0x3009,
        EGL_BAD_NATIVE_PIXMAP       = 0x300A,
        EGL_BAD_NATIVE_WINDOW       = 0x300B,
        EGL_BAD_PARAMETER           = 0x300C,
        EGL_BAD_SURFACE             = 0x300D,
        EGL_BLUE_SIZE               = 0x3022,
        EGL_BUFFER_SIZE             = 0x3020,
        EGL_CONFIG_CAVEAT           = 0x3027,
        EGL_CONFIG_ID               = 0x3028,
        EGL_CORE_NATIVE_ENGINE      = 0x305B,
        EGL_DEPTH_SIZE              = 0x3025,
        EGL_DONT_CARE               = -1,
        EGL_DRAW                    = 0x3059,
        EGL_EXTENSIONS              = 0x3055,
        EGL_FALSE                   = 0,
        EGL_GREEN_SIZE              = 0x3023,
        EGL_HEIGHT                  = 0x3056,
        EGL_LARGEST_PBUFFER         = 0x3058,
        EGL_LEVEL                   = 0x3029,
        EGL_MAX_PBUFFER_HEIGHT      = 0x302A,
        EGL_MAX_PBUFFER_PIXELS      = 0x302B,
        EGL_MAX_PBUFFER_WIDTH       = 0x302C,
        EGL_NATIVE_RENDERABLE       = 0x302D,
        EGL_NATIVE_VISUAL_ID        = 0x302E,
        EGL_NATIVE_VISUAL_TYPE      = 0x302F,
        EGL_NONE                    = 0x3038,
        EGL_NON_CONFORMANT_CONFIG   = 0x3051,
        EGL_NOT_INITIALIZED         = 0x3001,
        EGL_PBUFFER_BIT             = 0x1,
        EGL_PIXMAP_BIT              = 0x2,
        EGL_READ                    = 0x305A,
        EGL_RED_SIZE                = 0x3024,
        EGL_SAMPLES                 = 0x3031,
        EGL_SAMPLE_BUFFERS          = 0x3032,
        EGL_SLOW_CONFIG             = 0x3050,
        EGL_STENCIL_SIZE            = 0x3026,
        EGL_SUCCESS                 = 0x3000,
        EGL_SURFACE_TYPE            = 0x3033,
        EGL_TRANSPARENT_BLUE_VALUE  = 0x3035,
        EGL_TRANSPARENT_GREEN_VALUE = 0x3036,
        EGL_TRANSPARENT_RED_VALUE   = 0x3037,
        EGL_TRANSPARENT_RGB         = 0x3052,
        EGL_TRANSPARENT_TYPE        = 0x3034,
        EGL_TRUE                    = 1,
        EGL_VENDOR                  = 0x3053,
        EGL_VERSION                 = 0x3054,
        EGL_WIDTH                   = 0x3057,
        EGL_WINDOW_BIT              = 0x4;

    public static final long
        EGL_NO_CONTEXT = 0x0L,
        EGL_NO_DISPLAY = 0x0L,
        EGL_NO_SURFACE = 0x0L;

    protected EGL10() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglChooseConfig ] ---

    /** {@code EGLBoolean eglChooseConfig(EGLDisplay dpy, EGLint const * attrib_list, EGLConfig * configs, EGLint config_size, EGLint * num_config)} */
    public static int neglChooseConfig(long dpy, long attrib_list, long configs, int config_size, long num_config) {
        var __functionAddress = EGL.getCapabilities().eglChooseConfig;
        return $.ChooseConfig(__functionAddress, dpy, attrib_list, configs, config_size, num_config) ? 1 : 0;
    }

    /** {@code EGLBoolean eglChooseConfig(EGLDisplay dpy, EGLint const * attrib_list, EGLConfig * configs, EGLint config_size, EGLint * num_config)} */
    public static @NativeType("EGLBoolean") boolean eglChooseConfig(@NativeType("EGLDisplay") long dpy, @Nullable @NativeType("EGLint const *") IntBuffer attrib_list, @Nullable @NativeType("EGLConfig *") PointerBuffer configs, @NativeType("EGLint *") IntBuffer num_config) {
        if (CHECKS) {
            checkNTSafe(attrib_list, EGL10.EGL_NONE);
            check(num_config, 1);
        }
        return neglChooseConfig(dpy, memAddressSafe(attrib_list), memAddressSafe(configs), remainingSafe(configs), memAddress(num_config)) != 0;
    }

    // --- [ eglCopyBuffers ] ---

    /** {@code EGLBoolean eglCopyBuffers(EGLDisplay dpy, EGLSurface surface, EGLNativePixmapType target)} */
    public static @NativeType("EGLBoolean") boolean eglCopyBuffers(@NativeType("EGLDisplay") long dpy, @NativeType("EGLSurface") long surface, @NativeType("EGLNativePixmapType") long target) {
        var __functionAddress = EGL.getCapabilities().eglCopyBuffers;
        return $.CopyBuffers(__functionAddress, dpy, surface, target);
    }

    // --- [ eglCreateContext ] ---

    /** {@code EGLContext eglCreateContext(EGLDisplay dpy, EGLConfig config, EGLContext share_context, EGLint const * attrib_list)} */
    public static long neglCreateContext(long dpy, long config, long share_context, long attrib_list) {
        var __functionAddress = EGL.getCapabilities().eglCreateContext;
        return $.CreateContext(__functionAddress, dpy, config, share_context, attrib_list);
    }

    /** {@code EGLContext eglCreateContext(EGLDisplay dpy, EGLConfig config, EGLContext share_context, EGLint const * attrib_list)} */
    public static @NativeType("EGLContext") long eglCreateContext(@NativeType("EGLDisplay") long dpy, @NativeType("EGLConfig") long config, @NativeType("EGLContext") long share_context, @Nullable @NativeType("EGLint const *") IntBuffer attrib_list) {
        if (CHECKS) {
            checkNTSafe(attrib_list, EGL10.EGL_NONE);
        }
        return neglCreateContext(dpy, config, share_context, memAddressSafe(attrib_list));
    }

    // --- [ eglCreatePbufferSurface ] ---

    /** {@code EGLSurface eglCreatePbufferSurface(EGLDisplay dpy, EGLConfig config, EGLint const * attrib_list)} */
    public static long neglCreatePbufferSurface(long dpy, long config, long attrib_list) {
        var __functionAddress = EGL.getCapabilities().eglCreatePbufferSurface;
        return $.CreatePbufferSurface(__functionAddress, dpy, config, attrib_list);
    }

    /** {@code EGLSurface eglCreatePbufferSurface(EGLDisplay dpy, EGLConfig config, EGLint const * attrib_list)} */
    public static @NativeType("EGLSurface") long eglCreatePbufferSurface(@NativeType("EGLDisplay") long dpy, @NativeType("EGLConfig") long config, @Nullable @NativeType("EGLint const *") IntBuffer attrib_list) {
        if (CHECKS) {
            checkNTSafe(attrib_list, EGL10.EGL_NONE);
        }
        return neglCreatePbufferSurface(dpy, config, memAddressSafe(attrib_list));
    }

    // --- [ eglCreatePixmapSurface ] ---

    /** {@code EGLSurface eglCreatePixmapSurface(EGLDisplay dpy, EGLConfig config, EGLNativePixmapType pixmap, EGLint const * attrib_list)} */
    public static long neglCreatePixmapSurface(long dpy, long config, long pixmap, long attrib_list) {
        var __functionAddress = EGL.getCapabilities().eglCreatePixmapSurface;
        return $.CreatePixmapSurface(__functionAddress, dpy, config, pixmap, attrib_list);
    }

    /** {@code EGLSurface eglCreatePixmapSurface(EGLDisplay dpy, EGLConfig config, EGLNativePixmapType pixmap, EGLint const * attrib_list)} */
    public static @NativeType("EGLSurface") long eglCreatePixmapSurface(@NativeType("EGLDisplay") long dpy, @NativeType("EGLConfig") long config, @NativeType("EGLNativePixmapType") long pixmap, @Nullable @NativeType("EGLint const *") IntBuffer attrib_list) {
        if (CHECKS) {
            checkNTSafe(attrib_list, EGL10.EGL_NONE);
        }
        return neglCreatePixmapSurface(dpy, config, pixmap, memAddressSafe(attrib_list));
    }

    // --- [ eglCreateWindowSurface ] ---

    /** {@code EGLSurface eglCreateWindowSurface(EGLDisplay dpy, EGLConfig config, EGLNativeWindowType win, EGLint const * attrib_list)} */
    public static long neglCreateWindowSurface(long dpy, long config, long win, long attrib_list) {
        var __functionAddress = EGL.getCapabilities().eglCreateWindowSurface;
        return $.CreateWindowSurface(__functionAddress, dpy, config, win, attrib_list);
    }

    /** {@code EGLSurface eglCreateWindowSurface(EGLDisplay dpy, EGLConfig config, EGLNativeWindowType win, EGLint const * attrib_list)} */
    public static @NativeType("EGLSurface") long eglCreateWindowSurface(@NativeType("EGLDisplay") long dpy, @NativeType("EGLConfig") long config, @NativeType("EGLNativeWindowType") long win, @Nullable @NativeType("EGLint const *") IntBuffer attrib_list) {
        if (CHECKS) {
            checkNTSafe(attrib_list, EGL10.EGL_NONE);
        }
        return neglCreateWindowSurface(dpy, config, win, memAddressSafe(attrib_list));
    }

    // --- [ eglDestroyContext ] ---

    /** {@code EGLBoolean eglDestroyContext(EGLDisplay dpy, EGLContext ctx)} */
    public static @NativeType("EGLBoolean") boolean eglDestroyContext(@NativeType("EGLDisplay") long dpy, @NativeType("EGLContext") long ctx) {
        var __functionAddress = EGL.getCapabilities().eglDestroyContext;
        return $.DestroyContext(__functionAddress, dpy, ctx);
    }

    // --- [ eglDestroySurface ] ---

    /** {@code EGLBoolean eglDestroySurface(EGLDisplay dpy, EGLSurface surface)} */
    public static @NativeType("EGLBoolean") boolean eglDestroySurface(@NativeType("EGLDisplay") long dpy, @NativeType("EGLSurface") long surface) {
        var __functionAddress = EGL.getCapabilities().eglDestroySurface;
        return $.DestroySurface(__functionAddress, dpy, surface);
    }

    // --- [ eglGetConfigAttrib ] ---

    /** {@code EGLBoolean eglGetConfigAttrib(EGLDisplay dpy, EGLConfig config, EGLint attribute, EGLint * value)} */
    public static int neglGetConfigAttrib(long dpy, long config, int attribute, long value) {
        var __functionAddress = EGL.getCapabilities().eglGetConfigAttrib;
        return $.GetConfigAttrib(__functionAddress, dpy, config, attribute, value) ? 1 : 0;
    }

    /** {@code EGLBoolean eglGetConfigAttrib(EGLDisplay dpy, EGLConfig config, EGLint attribute, EGLint * value)} */
    public static @NativeType("EGLBoolean") boolean eglGetConfigAttrib(@NativeType("EGLDisplay") long dpy, @NativeType("EGLConfig") long config, @NativeType("EGLint") int attribute, @NativeType("EGLint *") IntBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return neglGetConfigAttrib(dpy, config, attribute, memAddress(value)) != 0;
    }

    // --- [ eglGetConfigs ] ---

    /** {@code EGLBoolean eglGetConfigs(EGLDisplay dpy, EGLConfig * configs, EGLint config_size, EGLint * num_config)} */
    public static int neglGetConfigs(long dpy, long configs, int config_size, long num_config) {
        var __functionAddress = EGL.getCapabilities().eglGetConfigs;
        return $.GetConfigs(__functionAddress, dpy, configs, config_size, num_config) ? 1 : 0;
    }

    /** {@code EGLBoolean eglGetConfigs(EGLDisplay dpy, EGLConfig * configs, EGLint config_size, EGLint * num_config)} */
    public static @NativeType("EGLBoolean") boolean eglGetConfigs(@NativeType("EGLDisplay") long dpy, @Nullable @NativeType("EGLConfig *") PointerBuffer configs, @NativeType("EGLint *") IntBuffer num_config) {
        if (CHECKS) {
            check(num_config, 1);
        }
        return neglGetConfigs(dpy, memAddressSafe(configs), remainingSafe(configs), memAddress(num_config)) != 0;
    }

    // --- [ eglGetCurrentDisplay ] ---

    /** {@code EGLDisplay eglGetCurrentDisplay(void)} */
    public static @NativeType("EGLDisplay") long eglGetCurrentDisplay() {
        var __functionAddress = EGL.getCapabilities().eglGetCurrentDisplay;
        return $.GetCurrentDisplay(__functionAddress);
    }

    // --- [ eglGetCurrentSurface ] ---

    /** {@code EGLSurface eglGetCurrentSurface(EGLint readdraw)} */
    public static @NativeType("EGLSurface") long eglGetCurrentSurface(@NativeType("EGLint") int readdraw) {
        var __functionAddress = EGL.getCapabilities().eglGetCurrentSurface;
        return $.GetCurrentSurface(__functionAddress, readdraw);
    }

    // --- [ eglGetDisplay ] ---

    /** {@code EGLDisplay eglGetDisplay(EGLNativeDisplayType display_id)} */
    public static @NativeType("EGLDisplay") long eglGetDisplay(@NativeType("EGLNativeDisplayType") long display_id) {
        var __functionAddress = EGL.getCapabilities().eglGetDisplay;
        return $.GetDisplay(__functionAddress, display_id);
    }

    // --- [ eglGetError ] ---

    /** {@code EGLint eglGetError(void)} */
    public static @NativeType("EGLint") int eglGetError() {
        var __functionAddress = EGL.getCapabilities().eglGetError;
        return $.GetError(__functionAddress);
    }

    // --- [ eglGetProcAddress ] ---

    /** {@code __eglMustCastToProperFunctionPointerType eglGetProcAddress(char const * procname)} */
    public static long neglGetProcAddress(long procname) {
        var __functionAddress = EGL.getCapabilities().eglGetProcAddress;
        return $.GetProcAddress(__functionAddress, procname);
    }

    /** {@code __eglMustCastToProperFunctionPointerType eglGetProcAddress(char const * procname)} */
    public static @NativeType("__eglMustCastToProperFunctionPointerType") long eglGetProcAddress(@NativeType("char const *") ByteBuffer procname) {
        if (CHECKS) {
            checkNT1(procname);
        }
        return neglGetProcAddress(memAddress(procname));
    }

    /** {@code __eglMustCastToProperFunctionPointerType eglGetProcAddress(char const * procname)} */
    public static @NativeType("__eglMustCastToProperFunctionPointerType") long eglGetProcAddress(@NativeType("char const *") CharSequence procname) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(procname, true);
            var procnameEncoded = stack.getPointerAddress();
            return neglGetProcAddress(procnameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ eglInitialize ] ---

    /** {@code EGLBoolean eglInitialize(EGLDisplay dpy, EGLint * major, EGLint * minor)} */
    public static int neglInitialize(long dpy, long major, long minor) {
        var __functionAddress = EGL.getCapabilities().eglInitialize;
        return $.Initialize(__functionAddress, dpy, major, minor) ? 1 : 0;
    }

    /** {@code EGLBoolean eglInitialize(EGLDisplay dpy, EGLint * major, EGLint * minor)} */
    public static @NativeType("EGLBoolean") boolean eglInitialize(@NativeType("EGLDisplay") long dpy, @Nullable @NativeType("EGLint *") IntBuffer major, @Nullable @NativeType("EGLint *") IntBuffer minor) {
        if (CHECKS) {
            checkSafe(major, 1);
            checkSafe(minor, 1);
        }
        return neglInitialize(dpy, memAddressSafe(major), memAddressSafe(minor)) != 0;
    }

    // --- [ eglMakeCurrent ] ---

    /** {@code EGLBoolean eglMakeCurrent(EGLDisplay dpy, EGLSurface draw, EGLSurface read, EGLContext ctx)} */
    public static @NativeType("EGLBoolean") boolean eglMakeCurrent(@NativeType("EGLDisplay") long dpy, @NativeType("EGLSurface") long draw, @NativeType("EGLSurface") long read, @NativeType("EGLContext") long ctx) {
        var __functionAddress = EGL.getCapabilities().eglMakeCurrent;
        return $.MakeCurrent(__functionAddress, dpy, draw, read, ctx);
    }

    // --- [ eglQueryContext ] ---

    /** {@code EGLBoolean eglQueryContext(EGLDisplay dpy, EGLContext ctx, EGLint attribute, EGLint * value)} */
    public static int neglQueryContext(long dpy, long ctx, int attribute, long value) {
        var __functionAddress = EGL.getCapabilities().eglQueryContext;
        return $.QueryContext(__functionAddress, dpy, ctx, attribute, value) ? 1 : 0;
    }

    /** {@code EGLBoolean eglQueryContext(EGLDisplay dpy, EGLContext ctx, EGLint attribute, EGLint * value)} */
    public static @NativeType("EGLBoolean") boolean eglQueryContext(@NativeType("EGLDisplay") long dpy, @NativeType("EGLContext") long ctx, @NativeType("EGLint") int attribute, @NativeType("EGLint *") IntBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return neglQueryContext(dpy, ctx, attribute, memAddress(value)) != 0;
    }

    // --- [ eglQueryString ] ---

    /** {@code char * eglQueryString(EGLDisplay dpy, EGLint name)} */
    public static long neglQueryString(long dpy, int name) {
        var __functionAddress = EGL.getCapabilities().eglQueryString;
        return $.QueryString(__functionAddress, dpy, name);
    }

    /** {@code char * eglQueryString(EGLDisplay dpy, EGLint name)} */
    public static @Nullable @NativeType("char *") String eglQueryString(@NativeType("EGLDisplay") long dpy, @NativeType("EGLint") int name) {
        var __result = neglQueryString(dpy, name);
        return memASCIISafe(__result);
    }

    // --- [ eglQuerySurface ] ---

    /** {@code EGLBoolean eglQuerySurface(EGLDisplay dpy, EGLSurface surface, EGLint attribute, EGLint * value)} */
    public static int neglQuerySurface(long dpy, long surface, int attribute, long value) {
        var __functionAddress = EGL.getCapabilities().eglQuerySurface;
        return $.QuerySurface(__functionAddress, dpy, surface, attribute, value) ? 1 : 0;
    }

    /** {@code EGLBoolean eglQuerySurface(EGLDisplay dpy, EGLSurface surface, EGLint attribute, EGLint * value)} */
    public static @NativeType("EGLBoolean") boolean eglQuerySurface(@NativeType("EGLDisplay") long dpy, @NativeType("EGLSurface") long surface, @NativeType("EGLint") int attribute, @NativeType("EGLint *") IntBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return neglQuerySurface(dpy, surface, attribute, memAddress(value)) != 0;
    }

    // --- [ eglSwapBuffers ] ---

    /** {@code EGLBoolean eglSwapBuffers(EGLDisplay dpy, EGLSurface surface)} */
    public static @NativeType("EGLBoolean") boolean eglSwapBuffers(@NativeType("EGLDisplay") long dpy, @NativeType("EGLSurface") long surface) {
        var __functionAddress = EGL.getCapabilities().eglSwapBuffers;
        return $.SwapBuffers(__functionAddress, dpy, surface);
    }

    // --- [ eglTerminate ] ---

    /** {@code EGLBoolean eglTerminate(EGLDisplay dpy)} */
    public static @NativeType("EGLBoolean") boolean eglTerminate(@NativeType("EGLDisplay") long dpy) {
        var __functionAddress = EGL.getCapabilities().eglTerminate;
        return $.Terminate(__functionAddress, dpy);
    }

    // --- [ eglWaitGL ] ---

    /** {@code EGLBoolean eglWaitGL(void)} */
    public static @NativeType("EGLBoolean") boolean eglWaitGL() {
        var __functionAddress = EGL.getCapabilities().eglWaitGL;
        return $.WaitGL(__functionAddress);
    }

    // --- [ eglWaitNative ] ---

    /** {@code EGLBoolean eglWaitNative(EGLint engine)} */
    public static @NativeType("EGLBoolean") boolean eglWaitNative(@NativeType("EGLint") int engine) {
        var __functionAddress = EGL.getCapabilities().eglWaitNative;
        return $.WaitNative(__functionAddress, engine);
    }

}