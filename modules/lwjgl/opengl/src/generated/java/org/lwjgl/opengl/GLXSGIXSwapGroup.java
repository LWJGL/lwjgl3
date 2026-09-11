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

public class GLXSGIXSwapGroup {

    public static final Binding $ = ffmGenerate(Binding.class, GL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("glX")
    public interface Binding {
        void JoinSwapGroupSGIX(MemorySegment __functionAddress, @FFMPointer long display, @FFMPointer long drawable, @FFMNullable @FFMPointer long member);
    }

    protected GLXSGIXSwapGroup() {
        throw new UnsupportedOperationException();
    }

    // --- [ glXJoinSwapGroupSGIX ] ---

    /** {@code void glXJoinSwapGroupSGIX(Display * display, GLXDrawable drawable, GLXDrawable member)} */
    public static void glXJoinSwapGroupSGIX(@NativeType("Display *") long display, @NativeType("GLXDrawable") long drawable, @NativeType("GLXDrawable") long member) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXJoinSwapGroupSGIX;
        $.JoinSwapGroupSGIX(__functionAddress, display, drawable, member);
    }

}