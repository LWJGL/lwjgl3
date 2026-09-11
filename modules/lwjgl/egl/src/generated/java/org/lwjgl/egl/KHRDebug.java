/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.egl;

import org.jspecify.annotations.*;

import java.lang.foreign.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class KHRDebug {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        int DebugMessageControlKHR(MemorySegment __functionAddress, @FFMNullable @FFMPointer long callback, @FFMNullable @FFMPointer long attrib_list);
        @FFMBooleanInt boolean QueryDebugKHR(MemorySegment __functionAddress, int attribute, @FFMPointer long value);
        int LabelObjectKHR(MemorySegment __functionAddress, @FFMPointer long display, @FFMUnsigned int objectType, @FFMNullable @FFMPointer long object, @FFMNullable @FFMPointer long label);
    }

    public static final int
        EGL_OBJECT_THREAD_KHR  = 0x33B0,
        EGL_OBJECT_DISPLAY_KHR = 0x33B1,
        EGL_OBJECT_CONTEXT_KHR = 0x33B2,
        EGL_OBJECT_SURFACE_KHR = 0x33B3,
        EGL_OBJECT_IMAGE_KHR   = 0x33B4,
        EGL_OBJECT_SYNC_KHR    = 0x33B5,
        EGL_OBJECT_STREAM_KHR  = 0x33B6;

    public static final int
        EGL_DEBUG_MSG_CRITICAL_KHR = 0x33B9,
        EGL_DEBUG_MSG_ERROR_KHR    = 0x33BA,
        EGL_DEBUG_MSG_WARN_KHR     = 0x33BB,
        EGL_DEBUG_MSG_INFO_KHR     = 0x33BC;

    public static final int EGL_DEBUG_CALLBACK_KHR = 0x33B8;

    protected KHRDebug() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglDebugMessageControlKHR ] ---

    /** {@code EGLint eglDebugMessageControlKHR(EGLDEBUGPROCKHR callback, EGLAttrib const * attrib_list)} */
    public static int neglDebugMessageControlKHR(long callback, long attrib_list) {
        var __functionAddress = EGL.getCapabilities().eglDebugMessageControlKHR;
        return $.DebugMessageControlKHR(__functionAddress, callback, attrib_list);
    }

    /** {@code EGLint eglDebugMessageControlKHR(EGLDEBUGPROCKHR callback, EGLAttrib const * attrib_list)} */
    public static @NativeType("EGLint") int eglDebugMessageControlKHR(@Nullable @NativeType("EGLDEBUGPROCKHR") EGLDebugMessageKHRCallback callback, @Nullable @NativeType("EGLAttrib const *") PointerBuffer attrib_list) {
        if (CHECKS) {
            checkNTSafe(attrib_list, EGL10.EGL_NONE);
        }
        return neglDebugMessageControlKHR(memAddressSafe(callback), memAddressSafe(attrib_list));
    }

    // --- [ eglQueryDebugKHR ] ---

    /** {@code EGLBoolean eglQueryDebugKHR(EGLint attribute, EGLAttrib * value)} */
    public static int neglQueryDebugKHR(int attribute, long value) {
        var __functionAddress = EGL.getCapabilities().eglQueryDebugKHR;
        return $.QueryDebugKHR(__functionAddress, attribute, value) ? 1 : 0;
    }

    /** {@code EGLBoolean eglQueryDebugKHR(EGLint attribute, EGLAttrib * value)} */
    public static @NativeType("EGLBoolean") boolean eglQueryDebugKHR(@NativeType("EGLint") int attribute, @NativeType("EGLAttrib *") PointerBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return neglQueryDebugKHR(attribute, memAddress(value)) != 0;
    }

    // --- [ eglLabelObjectKHR ] ---

    /** {@code EGLint eglLabelObjectKHR(EGLDisplay display, EGLenum objectType, EGLObjectKHR object, EGLLabelKHR label)} */
    public static @NativeType("EGLint") int eglLabelObjectKHR(@NativeType("EGLDisplay") long display, @NativeType("EGLenum") int objectType, @NativeType("EGLObjectKHR") long object, @NativeType("EGLLabelKHR") long label) {
        var __functionAddress = EGL.getCapabilities().eglLabelObjectKHR;
        return $.LabelObjectKHR(__functionAddress, display, objectType, object, label);
    }

}