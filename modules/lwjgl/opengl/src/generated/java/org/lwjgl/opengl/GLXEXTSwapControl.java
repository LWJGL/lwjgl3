/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.opengl;

import java.lang.foreign.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class GLXEXTSwapControl {

    public static final Binding $ = ffmGenerate(Binding.class, GL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("glX")
    public interface Binding {
        void SwapIntervalEXT(MemorySegment __functionAddress, @FFMPointer long display, @FFMPointer long drawable, int interval);
    }

    public static final int
        GLX_SWAP_INTERVAL_EXT     = 0x20F1,
        GLX_MAX_SWAP_INTERVAL_EXT = 0x20F2;

    protected GLXEXTSwapControl() {
        throw new UnsupportedOperationException();
    }

    // --- [ glXSwapIntervalEXT ] ---

    /** {@code void glXSwapIntervalEXT(Display * display, GLXDrawable drawable, int interval)} */
    public static void glXSwapIntervalEXT(@NativeType("Display *") long display, @NativeType("GLXDrawable") long drawable, int interval) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXSwapIntervalEXT;
        $.SwapIntervalEXT(__functionAddress, display, drawable, interval);
    }

}