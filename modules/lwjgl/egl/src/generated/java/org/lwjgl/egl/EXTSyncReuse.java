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

public class EXTSyncReuse {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMBooleanInt boolean UnsignalSyncEXT(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long sync, @FFMNullable @FFMPointer long attrib_list);
    }

    protected EXTSyncReuse() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglUnsignalSyncEXT ] ---

    /** {@code EGLBoolean eglUnsignalSyncEXT(EGLDisplay dpy, EGLSync sync, EGLAttrib const * attrib_list)} */
    public static int neglUnsignalSyncEXT(long dpy, long sync, long attrib_list) {
        var __functionAddress = EGL.getCapabilities().eglUnsignalSyncEXT;
        return $.UnsignalSyncEXT(__functionAddress, dpy, sync, attrib_list) ? 1 : 0;
    }

    /** {@code EGLBoolean eglUnsignalSyncEXT(EGLDisplay dpy, EGLSync sync, EGLAttrib const * attrib_list)} */
    public static @NativeType("EGLBoolean") boolean eglUnsignalSyncEXT(@NativeType("EGLDisplay") long dpy, @NativeType("EGLSync") long sync, @Nullable @NativeType("EGLAttrib const *") PointerBuffer attrib_list) {
        if (CHECKS) {
            checkNTSafe(attrib_list, EGL10.EGL_NONE);
        }
        return neglUnsignalSyncEXT(dpy, sync, memAddressSafe(attrib_list)) != 0;
    }

}