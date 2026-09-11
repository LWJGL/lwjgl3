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

public class GLXNVCopyBuffer {

    public static final Binding $ = ffmGenerate(Binding.class, GL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("glX")
    public interface Binding {
        void CopyBufferSubDataNV(MemorySegment __functionAddress, @FFMPointer long display, @FFMPointer long readCtx, @FFMPointer long writeCtx, @FFMUnsigned int readTarget, @FFMUnsigned int writeTarget, long readOffset, long writeOffset, long size);
        void NamedCopyBufferSubDataNV(MemorySegment __functionAddress, @FFMPointer long display, @FFMPointer long readCtx, @FFMPointer long writeCtx, @FFMUnsigned int readBuffer, @FFMUnsigned int writeBuffer, long readOffset, long writeOffset, long size);
    }

    protected GLXNVCopyBuffer() {
        throw new UnsupportedOperationException();
    }

    // --- [ glXCopyBufferSubDataNV ] ---

    /** {@code void glXCopyBufferSubDataNV(Display * display, GLXContext readCtx, GLXContext writeCtx, GLenum readTarget, GLenum writeTarget, GLintptr readOffset, GLintptr writeOffset, GLsizeiptr size)} */
    public static void glXCopyBufferSubDataNV(@NativeType("Display *") long display, @NativeType("GLXContext") long readCtx, @NativeType("GLXContext") long writeCtx, @NativeType("GLenum") int readTarget, @NativeType("GLenum") int writeTarget, @NativeType("GLintptr") long readOffset, @NativeType("GLintptr") long writeOffset, @NativeType("GLsizeiptr") long size) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXCopyBufferSubDataNV;
        $.CopyBufferSubDataNV(__functionAddress, display, readCtx, writeCtx, readTarget, writeTarget, readOffset, writeOffset, size);
    }

    // --- [ glXNamedCopyBufferSubDataNV ] ---

    /** {@code void glXNamedCopyBufferSubDataNV(Display * display, GLXContext readCtx, GLXContext writeCtx, GLuint readBuffer, GLuint writeBuffer, GLintptr readOffset, GLintptr writeOffset, GLsizeiptr size)} */
    public static void glXNamedCopyBufferSubDataNV(@NativeType("Display *") long display, @NativeType("GLXContext") long readCtx, @NativeType("GLXContext") long writeCtx, @NativeType("GLuint") int readBuffer, @NativeType("GLuint") int writeBuffer, @NativeType("GLintptr") long readOffset, @NativeType("GLintptr") long writeOffset, @NativeType("GLsizeiptr") long size) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXNamedCopyBufferSubDataNV;
        $.NamedCopyBufferSubDataNV(__functionAddress, display, readCtx, writeCtx, readBuffer, writeBuffer, readOffset, writeOffset, size);
    }

}