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

/** Callback function: {@link #invoke GLDEBUGPROC} */
@FunctionalInterface
@NativeType("GLDEBUGPROC")
public interface GLDebugMessageCallback extends Callback {

    UpcallBinder<GLDebugMessageCallback> $ = ffmUpcall(GLDebugMessageCallback.class, GLES.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<GLDebugMessageCallback> binder() { return $; }

    /** Creates a {@code GLDebugMessageCallback} instance from the specified function pointer. */
    static GLDebugMessageCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable GLDebugMessageCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code GLDebugMessageCallback} instance that delegates to the specified callback. */
    static GLDebugMessageCallback create(GLDebugMessageCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* GLDEBUGPROC) (GLenum source, GLenum type, GLuint id, GLenum severity, GLsizei length, GLchar const * message, void const * userParam)} */
    void invoke(@NativeType("GLenum") int source, @NativeType("GLenum") int type, @NativeType("GLuint") int id, @NativeType("GLenum") int severity, @NativeType("GLsizei") int length, @FFMPointer @NativeType("GLchar const *") long message, @FFMPointer @NativeType("void const *") long userParam);

    /**
     * Converts the specified {@link GLDebugMessageCallback} arguments to a String.
     *
     * <p>This method may only be used inside a GLDebugMessageCallback invocation.</p>
     *
     * @param length  the GLDebugMessageCallback {@code length} argument
     * @param message the GLDebugMessageCallback {@code message} argument
     *
     * @return the message as a String
     */
    public static String getMessage(int length, long message) {
        return memUTF8(memByteBuffer(message, length));
    }

}