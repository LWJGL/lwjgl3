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
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class GLX14 extends GLX13 {

    public static final Binding $ = ffmGenerate(Binding.class, GL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("glX")
    public interface Binding {
        @FFMPointer long GetProcAddress(MemorySegment __functionAddress, @FFMPointer long procName);
    }

    public static final int
        GLX_SAMPLE_BUFFERS = 0x186A0,
        GLX_SAMPLES        = 0x186A1;

    protected GLX14() {
        throw new UnsupportedOperationException();
    }

    // --- [ glXGetProcAddress ] ---

    /** {@code void * glXGetProcAddress(GLchar const * procName)} */
    public static long nglXGetProcAddress(long procName) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXGetProcAddress;
        return $.GetProcAddress(__functionAddress, procName);
    }

    /** {@code void * glXGetProcAddress(GLchar const * procName)} */
    public static @NativeType("void *") long glXGetProcAddress(@NativeType("GLchar const *") ByteBuffer procName) {
        if (CHECKS) {
            checkNT1(procName);
        }
        return nglXGetProcAddress(memAddress(procName));
    }

    /** {@code void * glXGetProcAddress(GLchar const * procName)} */
    public static @NativeType("void *") long glXGetProcAddress(@NativeType("GLchar const *") CharSequence procName) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(procName, true);
            var procNameEncoded = stack.getPointerAddress();
            return nglXGetProcAddress(procNameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

}