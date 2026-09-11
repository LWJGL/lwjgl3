/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.glfw;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke GLFWcursorenterfun} */
@FunctionalInterface
@NativeType("GLFWcursorenterfun")
public interface GLFWCursorEnterCallback extends Callback {

    UpcallBinder<GLFWCursorEnterCallback> $ = ffmUpcall(GLFWCursorEnterCallback.class, GLFW.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<GLFWCursorEnterCallback> binder() { return $; }

    /** Creates a {@code GLFWCursorEnterCallback} instance from the specified function pointer. */
    static GLFWCursorEnterCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable GLFWCursorEnterCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code GLFWCursorEnterCallback} instance that delegates to the specified callback. */
    static GLFWCursorEnterCallback create(GLFWCursorEnterCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* GLFWcursorenterfun) (GLFWwindow * window, int entered)} */
    void invoke(@FFMPointer @NativeType("GLFWwindow *") long window, @FFMBooleanInt @NativeType("int") boolean entered);

    /** See {@link GLFW#glfwSetCursorEnterCallback SetCursorEnterCallback}. */
    default GLFWCursorEnterCallback set(long window) {
        glfwSetCursorEnterCallback(window, this);
        return this;
    }

}