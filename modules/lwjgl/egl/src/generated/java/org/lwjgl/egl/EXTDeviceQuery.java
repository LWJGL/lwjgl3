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

public class EXTDeviceQuery {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMBooleanInt boolean QueryDeviceAttribEXT(MemorySegment __functionAddress, @FFMPointer long device, int attribute, @FFMPointer long value);
        @FFMPointer long QueryDeviceStringEXT(MemorySegment __functionAddress, @FFMPointer long device, int name);
        @FFMBooleanInt boolean QueryDisplayAttribEXT(MemorySegment __functionAddress, @FFMPointer long dpy, int attribute, @FFMPointer long value);
    }

    public static final int
        EGL_BAD_DEVICE_EXT = 0x322B,
        EGL_DEVICE_EXT     = 0x322C;

    public static final long EGL_NO_DEVICE_EXT = 0x0L;

    protected EXTDeviceQuery() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglQueryDeviceAttribEXT ] ---

    /** {@code EGLBoolean eglQueryDeviceAttribEXT(EGLDeviceEXT device, EGLint attribute, EGLAttrib * value)} */
    public static int neglQueryDeviceAttribEXT(long device, int attribute, long value) {
        var __functionAddress = EGL.getCapabilities().eglQueryDeviceAttribEXT;
        return $.QueryDeviceAttribEXT(__functionAddress, device, attribute, value) ? 1 : 0;
    }

    /** {@code EGLBoolean eglQueryDeviceAttribEXT(EGLDeviceEXT device, EGLint attribute, EGLAttrib * value)} */
    public static @NativeType("EGLBoolean") boolean eglQueryDeviceAttribEXT(@NativeType("EGLDeviceEXT") long device, @NativeType("EGLint") int attribute, @NativeType("EGLAttrib *") PointerBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return neglQueryDeviceAttribEXT(device, attribute, memAddress(value)) != 0;
    }

    // --- [ eglQueryDeviceStringEXT ] ---

    /** {@code char * eglQueryDeviceStringEXT(EGLDeviceEXT device, EGLint name)} */
    public static long neglQueryDeviceStringEXT(long device, int name) {
        var __functionAddress = EGL.getCapabilities().eglQueryDeviceStringEXT;
        return $.QueryDeviceStringEXT(__functionAddress, device, name);
    }

    /** {@code char * eglQueryDeviceStringEXT(EGLDeviceEXT device, EGLint name)} */
    public static @Nullable @NativeType("char *") String eglQueryDeviceStringEXT(@NativeType("EGLDeviceEXT") long device, @NativeType("EGLint") int name) {
        var __result = neglQueryDeviceStringEXT(device, name);
        return memASCIISafe(__result);
    }

    // --- [ eglQueryDisplayAttribEXT ] ---

    /** {@code EGLBoolean eglQueryDisplayAttribEXT(EGLDisplay dpy, EGLint attribute, EGLAttrib * value)} */
    public static int neglQueryDisplayAttribEXT(long dpy, int attribute, long value) {
        var __functionAddress = EGL.getCapabilities().eglQueryDisplayAttribEXT;
        return $.QueryDisplayAttribEXT(__functionAddress, dpy, attribute, value) ? 1 : 0;
    }

    /** {@code EGLBoolean eglQueryDisplayAttribEXT(EGLDisplay dpy, EGLint attribute, EGLAttrib * value)} */
    public static @NativeType("EGLBoolean") boolean eglQueryDisplayAttribEXT(@NativeType("EGLDisplay") long dpy, @NativeType("EGLint") int attribute, @NativeType("EGLAttrib *") PointerBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return neglQueryDisplayAttribEXT(dpy, attribute, memAddress(value)) != 0;
    }

}