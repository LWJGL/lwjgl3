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

public class GLXSGISwapControl {

    public static final Binding $ = ffmGenerate(Binding.class, GL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("glX")
    public interface Binding {
        int SwapIntervalSGI(MemorySegment __functionAddress, int interval);
    }

    protected GLXSGISwapControl() {
        throw new UnsupportedOperationException();
    }

    // --- [ glXSwapIntervalSGI ] ---

    /** {@code GLint glXSwapIntervalSGI(int interval)} */
    public static @NativeType("GLint") int glXSwapIntervalSGI(int interval) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXSwapIntervalSGI;
        return $.SwapIntervalSGI(__functionAddress, interval);
    }

}