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

public class GLXNVDelayBeforeSwap {

    public static final Binding $ = ffmGenerate(Binding.class, GL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("glX")
    public interface Binding {
        @FFMBooleanInt boolean DelayBeforeSwapNV(MemorySegment __functionAddress, @FFMPointer long display, @FFMPointer long drawable, float seconds);
    }

    protected GLXNVDelayBeforeSwap() {
        throw new UnsupportedOperationException();
    }

    // --- [ glXDelayBeforeSwapNV ] ---

    /** {@code Bool glXDelayBeforeSwapNV(Display * display, GLXDrawable drawable, GLfloat seconds)} */
    public static @NativeType("Bool") boolean glXDelayBeforeSwapNV(@NativeType("Display *") long display, @NativeType("GLXDrawable") long drawable, @NativeType("GLfloat") float seconds) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXDelayBeforeSwapNV;
        return $.DelayBeforeSwapNV(__functionAddress, display, drawable, seconds);
    }

}