/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.opengl;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class GLXSGIXSwapBarrier {

    public static final Binding $ = ffmGenerate(Binding.class, GL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("glX")
    public interface Binding {
        void BindSwapBarrierSGIX(MemorySegment __functionAddress, @FFMPointer long display, @FFMPointer long drawable, int barrier);
        @FFMBooleanInt boolean QueryMaxSwapBarriersSGIX(MemorySegment __functionAddress, @FFMPointer long display, int screen, @FFMPointer long max);
    }

    protected GLXSGIXSwapBarrier() {
        throw new UnsupportedOperationException();
    }

    // --- [ glXBindSwapBarrierSGIX ] ---

    /** {@code void glXBindSwapBarrierSGIX(Display * display, GLXDrawable drawable, int barrier)} */
    public static void glXBindSwapBarrierSGIX(@NativeType("Display *") long display, @NativeType("GLXDrawable") long drawable, int barrier) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXBindSwapBarrierSGIX;
        $.BindSwapBarrierSGIX(__functionAddress, display, drawable, barrier);
    }

    // --- [ glXQueryMaxSwapBarriersSGIX ] ---

    /** {@code Bool glXQueryMaxSwapBarriersSGIX(Display * display, int screen, int * max)} */
    public static int nglXQueryMaxSwapBarriersSGIX(long display, int screen, long max) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXQueryMaxSwapBarriersSGIX;
        return $.QueryMaxSwapBarriersSGIX(__functionAddress, display, screen, max) ? 1 : 0;
    }

    /** {@code Bool glXQueryMaxSwapBarriersSGIX(Display * display, int screen, int * max)} */
    public static @NativeType("Bool") boolean glXQueryMaxSwapBarriersSGIX(@NativeType("Display *") long display, int screen, @NativeType("int *") IntBuffer max) {
        if (CHECKS) {
            check(max, 1);
        }
        return nglXQueryMaxSwapBarriersSGIX(display, screen, memAddress(max)) != 0;
    }

}