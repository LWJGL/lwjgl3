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

public class GLXARBGetProcAddress {

    public static final Binding $ = ffmGenerate(Binding.class, GL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("glX")
    public interface Binding {
        @FFMPointer long GetProcAddressARB(MemorySegment __functionAddress, @FFMPointer long procName);
    }

    protected GLXARBGetProcAddress() {
        throw new UnsupportedOperationException();
    }

    // --- [ glXGetProcAddressARB ] ---

    /** {@code void * glXGetProcAddressARB(GLchar const * procName)} */
    public static long nglXGetProcAddressARB(long procName) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXGetProcAddressARB;
        return $.GetProcAddressARB(__functionAddress, procName);
    }

    /** {@code void * glXGetProcAddressARB(GLchar const * procName)} */
    public static @NativeType("void *") long glXGetProcAddressARB(@NativeType("GLchar const *") ByteBuffer procName) {
        if (CHECKS) {
            checkNT1(procName);
        }
        return nglXGetProcAddressARB(memAddress(procName));
    }

    /** {@code void * glXGetProcAddressARB(GLchar const * procName)} */
    public static @NativeType("void *") long glXGetProcAddressARB(@NativeType("GLchar const *") CharSequence procName) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(procName, true);
            var procNameEncoded = stack.getPointerAddress();
            return nglXGetProcAddressARB(procNameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

}