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

/** Callback function: {@link #invoke GLFWwindowsizefun} */
@FunctionalInterface
@NativeType("GLFWwindowsizefun")
public interface GLFWWindowSizeCallback extends Callback {

    UpcallBinder<GLFWWindowSizeCallback> $ = ffmUpcall(GLFWWindowSizeCallback.class, GLFW.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<GLFWWindowSizeCallback> binder() { return $; }

    /** Creates a {@code GLFWWindowSizeCallback} instance from the specified function pointer. */
    static GLFWWindowSizeCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable GLFWWindowSizeCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code GLFWWindowSizeCallback} instance that delegates to the specified callback. */
    static GLFWWindowSizeCallback create(GLFWWindowSizeCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* GLFWwindowsizefun) (GLFWwindow * window, int width, int height)} */
    void invoke(@FFMPointer @NativeType("GLFWwindow *") long window, int width, int height);

    /** See {@link GLFW#glfwSetWindowSizeCallback SetWindowSizeCallback}. */
    default GLFWWindowSizeCallback set(long window) {
        glfwSetWindowSizeCallback(window, this);
        return this;
    }

}