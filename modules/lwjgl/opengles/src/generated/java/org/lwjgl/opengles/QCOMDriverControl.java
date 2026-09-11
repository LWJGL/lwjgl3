/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.opengles;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.system.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;

public class QCOMDriverControl {

    static { GLES.initialize(); }

    protected QCOMDriverControl() {
        throw new UnsupportedOperationException();
    }

    // --- [ glGetDriverControlsQCOM ] ---

    /** {@code void glGetDriverControlsQCOM(GLint * num, GLsizei size, GLuint * driverControls)} */
    public static native void nglGetDriverControlsQCOM(long num, int size, long driverControls);

    /** {@code void glGetDriverControlsQCOM(GLint * num, GLsizei size, GLuint * driverControls)} */
    public static void glGetDriverControlsQCOM(@Nullable @NativeType("GLint *") IntBuffer num, @Nullable @NativeType("GLuint *") IntBuffer driverControls) {
        if (CHECKS) {
            checkSafe(num, 1);
        }
        nglGetDriverControlsQCOM(memAddressSafe(num), remainingSafe(driverControls), memAddressSafe(driverControls));
    }

    // --- [ glGetDriverControlStringQCOM ] ---

    /** {@code void glGetDriverControlStringQCOM(GLuint driverControl, GLsizei bufSize, GLsizei * length, GLchar * driverControlString)} */
    public static native void nglGetDriverControlStringQCOM(int driverControl, int bufSize, long length, long driverControlString);

    /** {@code void glGetDriverControlStringQCOM(GLuint driverControl, GLsizei bufSize, GLsizei * length, GLchar * driverControlString)} */
    public static void glGetDriverControlStringQCOM(@NativeType("GLuint") int driverControl, @Nullable @NativeType("GLsizei *") IntBuffer length, @Nullable @NativeType("GLchar *") ByteBuffer driverControlString) {
        if (CHECKS) {
            checkSafe(length, 1);
        }
        nglGetDriverControlStringQCOM(driverControl, remainingSafe(driverControlString), memAddressSafe(length), memAddressSafe(driverControlString));
    }

    /** {@code void glGetDriverControlStringQCOM(GLuint driverControl, GLsizei bufSize, GLsizei * length, GLchar * driverControlString)} */
    public static @NativeType("void") String glGetDriverControlStringQCOM(@NativeType("GLuint") int driverControl, @NativeType("GLsizei") int bufSize) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var length = stack.ints(0);
            var driverControlString = stack.malloc(bufSize);
            nglGetDriverControlStringQCOM(driverControl, bufSize, memAddress(length), memAddress(driverControlString));
            return memASCII(driverControlString, length.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ glEnableDriverControlQCOM ] ---

    /** {@code void glEnableDriverControlQCOM(GLuint driverControl)} */
    public static native void glEnableDriverControlQCOM(@NativeType("GLuint") int driverControl);

    // --- [ glDisableDriverControlQCOM ] ---

    /** {@code void glDisableDriverControlQCOM(GLuint driverControl)} */
    public static native void glDisableDriverControlQCOM(@NativeType("GLuint") int driverControl);

}