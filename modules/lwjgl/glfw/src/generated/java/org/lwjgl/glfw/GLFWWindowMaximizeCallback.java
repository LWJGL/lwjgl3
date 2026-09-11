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

/** Callback function: {@link #invoke GLFWwindowmaximizefun} */
@FunctionalInterface
@NativeType("GLFWwindowmaximizefun")
public interface GLFWWindowMaximizeCallback extends Callback {

    UpcallBinder<GLFWWindowMaximizeCallback> $ = ffmUpcall(GLFWWindowMaximizeCallback.class, GLFW.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<GLFWWindowMaximizeCallback> binder() { return $; }

    /** Creates a {@code GLFWWindowMaximizeCallback} instance from the specified function pointer. */
    static GLFWWindowMaximizeCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable GLFWWindowMaximizeCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code GLFWWindowMaximizeCallback} instance that delegates to the specified callback. */
    static GLFWWindowMaximizeCallback create(GLFWWindowMaximizeCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* GLFWwindowmaximizefun) (GLFWwindow * window, int maximized)} */
    void invoke(@FFMPointer @NativeType("GLFWwindow *") long window, @FFMBooleanInt @NativeType("int") boolean maximized);

    /** See {@link GLFW#glfwSetWindowMaximizeCallback SetWindowMaximizeCallback}. */
    default GLFWWindowMaximizeCallback set(long window) {
        glfwSetWindowMaximizeCallback(window, this);
        return this;
    }

}