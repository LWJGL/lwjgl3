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

/** Callback function: {@link #invoke GLFWcursorposfun} */
@FunctionalInterface
@NativeType("GLFWcursorposfun")
public interface GLFWCursorPosCallback extends Callback {

    UpcallBinder<GLFWCursorPosCallback> $ = ffmUpcall(GLFWCursorPosCallback.class, GLFW.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<GLFWCursorPosCallback> binder() { return $; }

    /** Creates a {@code GLFWCursorPosCallback} instance from the specified function pointer. */
    static GLFWCursorPosCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable GLFWCursorPosCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code GLFWCursorPosCallback} instance that delegates to the specified callback. */
    static GLFWCursorPosCallback create(GLFWCursorPosCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* GLFWcursorposfun) (GLFWwindow * window, double xpos, double ypos)} */
    void invoke(@FFMPointer @NativeType("GLFWwindow *") long window, double xpos, double ypos);

    /** See {@link GLFW#glfwSetCursorPosCallback SetCursorPosCallback}. */
    default GLFWCursorPosCallback set(long window) {
        glfwSetCursorPosCallback(window, this);
        return this;
    }

}