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

public class GLXSGIVideoSync {

    public static final Binding $ = ffmGenerate(Binding.class, GL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("glX")
    public interface Binding {
        int GetVideoSyncSGI(MemorySegment __functionAddress, @FFMPointer long count);
        int WaitVideoSyncSGI(MemorySegment __functionAddress, int divisor, int remainder, @FFMPointer long count);
    }

    protected GLXSGIVideoSync() {
        throw new UnsupportedOperationException();
    }

    // --- [ glXGetVideoSyncSGI ] ---

    /** {@code GLint glXGetVideoSyncSGI(unsigned int * count)} */
    public static int nglXGetVideoSyncSGI(long count) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXGetVideoSyncSGI;
        return $.GetVideoSyncSGI(__functionAddress, count);
    }

    /** {@code GLint glXGetVideoSyncSGI(unsigned int * count)} */
    public static @NativeType("GLint") int glXGetVideoSyncSGI(@NativeType("unsigned int *") IntBuffer count) {
        if (CHECKS) {
            check(count, 1);
        }
        return nglXGetVideoSyncSGI(memAddress(count));
    }

    // --- [ glXWaitVideoSyncSGI ] ---

    /** {@code GLint glXWaitVideoSyncSGI(int divisor, int remainder, unsigned int * count)} */
    public static int nglXWaitVideoSyncSGI(int divisor, int remainder, long count) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXWaitVideoSyncSGI;
        return $.WaitVideoSyncSGI(__functionAddress, divisor, remainder, count);
    }

    /** {@code GLint glXWaitVideoSyncSGI(int divisor, int remainder, unsigned int * count)} */
    public static @NativeType("GLint") int glXWaitVideoSyncSGI(int divisor, int remainder, @NativeType("unsigned int *") IntBuffer count) {
        if (CHECKS) {
            check(count, 1);
        }
        return nglXWaitVideoSyncSGI(divisor, remainder, memAddress(count));
    }

}