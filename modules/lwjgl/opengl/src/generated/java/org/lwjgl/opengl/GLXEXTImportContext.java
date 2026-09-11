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

public class GLXEXTImportContext {

    public static final Binding $ = ffmGenerate(Binding.class, GL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("glX")
    public interface Binding {
        @FFMPointer long GetCurrentDisplayEXT(MemorySegment __functionAddress);
        int QueryContextInfoEXT(MemorySegment __functionAddress, @FFMPointer long display, @FFMPointer long context, int attribute, @FFMPointer long value);
        @FFMCLong @FFMUnsigned long GetContextIDEXT(MemorySegment __functionAddress, @FFMPointer long context);
        @FFMPointer long ImportContextEXT(MemorySegment __functionAddress, @FFMPointer long display, @FFMCLong @FFMUnsigned long contextID);
        void FreeContextEXT(MemorySegment __functionAddress, @FFMPointer long display, @FFMPointer long context);
    }

    public static final int
        GLX_SHARE_CONTEXT_EXT = 0x800A,
        GLX_VISUAL_ID_EXT     = 0x800B,
        GLX_SCREEN_EXT        = 0x800C;

    protected GLXEXTImportContext() {
        throw new UnsupportedOperationException();
    }

    // --- [ glXGetCurrentDisplayEXT ] ---

    /** {@code Display * glXGetCurrentDisplayEXT(void)} */
    public static @NativeType("Display *") long glXGetCurrentDisplayEXT() {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXGetCurrentDisplayEXT;
        return $.GetCurrentDisplayEXT(__functionAddress);
    }

    // --- [ glXQueryContextInfoEXT ] ---

    /** {@code int glXQueryContextInfoEXT(Display * display, GLXContext context, int attribute, int * value)} */
    public static int nglXQueryContextInfoEXT(long display, long context, int attribute, long value) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXQueryContextInfoEXT;
        return $.QueryContextInfoEXT(__functionAddress, display, context, attribute, value);
    }

    /** {@code int glXQueryContextInfoEXT(Display * display, GLXContext context, int attribute, int * value)} */
    public static int glXQueryContextInfoEXT(@NativeType("Display *") long display, @NativeType("GLXContext") long context, int attribute, @NativeType("int *") IntBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return nglXQueryContextInfoEXT(display, context, attribute, memAddress(value));
    }

    // --- [ glXGetContextIDEXT ] ---

    /** {@code GLXContextID glXGetContextIDEXT(GLXContext const context)} */
    public static @NativeType("GLXContextID") long glXGetContextIDEXT(@NativeType("GLXContext const") long context) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXGetContextIDEXT;
        return $.GetContextIDEXT(__functionAddress, context);
    }

    // --- [ glXImportContextEXT ] ---

    /** {@code GLXContext glXImportContextEXT(Display * display, GLXContextID contextID)} */
    public static @NativeType("GLXContext") long glXImportContextEXT(@NativeType("Display *") long display, @NativeType("GLXContextID") long contextID) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXImportContextEXT;
        return $.ImportContextEXT(__functionAddress, display, contextID);
    }

    // --- [ glXFreeContextEXT ] ---

    /** {@code void glXFreeContextEXT(Display * display, GLXContext context)} */
    public static void glXFreeContextEXT(@NativeType("Display *") long display, @NativeType("GLXContext") long context) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXFreeContextEXT;
        $.FreeContextEXT(__functionAddress, display, context);
    }

}