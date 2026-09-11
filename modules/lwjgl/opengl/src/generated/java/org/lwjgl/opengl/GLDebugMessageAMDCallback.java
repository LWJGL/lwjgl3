/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.opengl;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke GLDEBUGPROCAMD} */
@FunctionalInterface
@NativeType("GLDEBUGPROCAMD")
public interface GLDebugMessageAMDCallback extends Callback {

    UpcallBinder<GLDebugMessageAMDCallback> $ = ffmUpcall(GLDebugMessageAMDCallback.class, GL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<GLDebugMessageAMDCallback> binder() { return $; }

    /** Creates a {@code GLDebugMessageAMDCallback} instance from the specified function pointer. */
    static GLDebugMessageAMDCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable GLDebugMessageAMDCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code GLDebugMessageAMDCallback} instance that delegates to the specified callback. */
    static GLDebugMessageAMDCallback create(GLDebugMessageAMDCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* GLDEBUGPROCAMD) (GLuint id, GLenum category, GLenum severity, GLsizei length, GLchar const * message, void * userParam)} */
    void invoke(@NativeType("GLuint") int id, @NativeType("GLenum") int category, @NativeType("GLenum") int severity, @NativeType("GLsizei") int length, @FFMPointer @NativeType("GLchar const *") long message, @FFMPointer @NativeType("void *") long userParam);

    /**
     * Converts the specified {@link GLDebugMessageAMDCallback} arguments to a String.
     *
     * <p>This method may only be used inside a GLDebugMessageAMDCallback invocation.</p>
     *
     * @param length  the GLDebugMessageAMDCallback {@code length} argument
     * @param message the GLDebugMessageAMDCallback {@code message} argument
     *
     * @return the message as a String
     */
    public static String getMessage(int length, long message) {
        return memUTF8(memByteBuffer(message, length));
    }

}