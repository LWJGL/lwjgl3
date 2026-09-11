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

public class GLX12 extends GLX11 {

    public static final Binding $ = ffmGenerate(Binding.class, GL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("glX")
    public interface Binding {
        @FFMPointer long GetCurrentDisplay(MemorySegment __functionAddress);
    }

    protected GLX12() {
        throw new UnsupportedOperationException();
    }

    // --- [ glXGetCurrentDisplay ] ---

    /** {@code Display * glXGetCurrentDisplay(void)} */
    public static @NativeType("Display *") long glXGetCurrentDisplay() {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXGetCurrentDisplay;
        return $.GetCurrentDisplay(__functionAddress);
    }

}