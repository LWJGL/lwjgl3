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

public class GLXSGIMakeCurrentRead {

    public static final Binding $ = ffmGenerate(Binding.class, GL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("glX")
    public interface Binding {
        @FFMBooleanInt boolean MakeCurrentReadSGI(MemorySegment __functionAddress, @FFMPointer long display, @FFMNullable @FFMPointer long draw, @FFMNullable @FFMPointer long read, @FFMNullable @FFMPointer long ctx);
        @FFMPointer long GetCurrentReadDrawableSGI(MemorySegment __functionAddress);
    }

    protected GLXSGIMakeCurrentRead() {
        throw new UnsupportedOperationException();
    }

    // --- [ glXMakeCurrentReadSGI ] ---

    /** {@code Bool glXMakeCurrentReadSGI(Display * display, GLXDrawable draw, GLXDrawable read, GLXContext ctx)} */
    public static @NativeType("Bool") boolean glXMakeCurrentReadSGI(@NativeType("Display *") long display, @NativeType("GLXDrawable") long draw, @NativeType("GLXDrawable") long read, @NativeType("GLXContext") long ctx) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXMakeCurrentReadSGI;
        return $.MakeCurrentReadSGI(__functionAddress, display, draw, read, ctx);
    }

    // --- [ glXGetCurrentReadDrawableSGI ] ---

    /** {@code GLXDrawable glXGetCurrentReadDrawableSGI(void)} */
    public static @NativeType("GLXDrawable") long glXGetCurrentReadDrawableSGI() {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXGetCurrentReadDrawableSGI;
        return $.GetCurrentReadDrawableSGI(__functionAddress);
    }

}