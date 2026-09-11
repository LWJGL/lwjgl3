/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.opengles;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke GLDEBUGPROCKHR} */
@FunctionalInterface
@NativeType("GLDEBUGPROCKHR")
public interface GLDebugMessageKHRCallback extends Callback {

    UpcallBinder<GLDebugMessageKHRCallback> $ = ffmUpcall(GLDebugMessageKHRCallback.class, GLES.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<GLDebugMessageKHRCallback> binder() { return $; }

    /** Creates a {@code GLDebugMessageKHRCallback} instance from the specified function pointer. */
    static GLDebugMessageKHRCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable GLDebugMessageKHRCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code GLDebugMessageKHRCallback} instance that delegates to the specified callback. */
    static GLDebugMessageKHRCallback create(GLDebugMessageKHRCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* GLDEBUGPROCKHR) (GLenum source, GLenum type, GLuint id, GLenum severity, GLsizei length, GLchar const * message, void const * userParam)} */
    void invoke(@NativeType("GLenum") int source, @NativeType("GLenum") int type, @NativeType("GLuint") int id, @NativeType("GLenum") int severity, @NativeType("GLsizei") int length, @FFMPointer @NativeType("GLchar const *") long message, @FFMPointer @NativeType("void const *") long userParam);

    /**
     * Converts the specified {@link GLDebugMessageKHRCallback} arguments to a String.
     *
     * <p>This method may only be used inside a GLDebugMessageKHRCallback invocation.</p>
     *
     * @param length  the GLDebugMessageKHRCallback {@code length} argument
     * @param message the GLDebugMessageKHRCallback {@code message} argument
     *
     * @return the message as a String
     */
    public static String getMessage(int length, long message) {
        return memUTF8(memByteBuffer(message, length));
    }

}