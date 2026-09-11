/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.opengl;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class WGLNVVertexArrayRange {

    public static final Binding $ = ffmGenerate(Binding.class, GL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("wgl")
    public interface Binding {
        @FFMPointer long AllocateMemoryNV(MemorySegment __functionAddress, int size, float readfreq, float writefreq, float priority);
        void FreeMemoryNV(MemorySegment __functionAddress, @FFMPointer long pointer);
    }

    protected WGLNVVertexArrayRange() {
        throw new UnsupportedOperationException();
    }

    // --- [ wglAllocateMemoryNV ] ---

    /** {@code void * wglAllocateMemoryNV(GLsizei size, GLfloat readfreq, GLfloat writefreq, GLfloat priority)} */
    public static long nwglAllocateMemoryNV(int size, float readfreq, float writefreq, float priority) {
        var __functionAddress = GL.getCapabilitiesWGL().wglAllocateMemoryNV;
        return $.AllocateMemoryNV(__functionAddress, size, readfreq, writefreq, priority);
    }

    /** {@code void * wglAllocateMemoryNV(GLsizei size, GLfloat readfreq, GLfloat writefreq, GLfloat priority)} */
    public static @Nullable @NativeType("void *") ByteBuffer wglAllocateMemoryNV(@NativeType("GLsizei") int size, @NativeType("GLfloat") float readfreq, @NativeType("GLfloat") float writefreq, @NativeType("GLfloat") float priority) {
        var __result = nwglAllocateMemoryNV(size, readfreq, writefreq, priority);
        return memByteBufferSafe(__result, size);
    }

    // --- [ wglFreeMemoryNV ] ---

    /** {@code void wglFreeMemoryNV(void * pointer)} */
    public static void nwglFreeMemoryNV(long pointer) {
        var __functionAddress = GL.getCapabilitiesWGL().wglFreeMemoryNV;
        $.FreeMemoryNV(__functionAddress, pointer);
    }

    /** {@code void wglFreeMemoryNV(void * pointer)} */
    public static void wglFreeMemoryNV(@NativeType("void *") ByteBuffer pointer) {
        nwglFreeMemoryNV(memAddress(pointer));
    }

}