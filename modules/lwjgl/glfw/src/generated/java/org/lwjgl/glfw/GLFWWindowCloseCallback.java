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

/** Callback function: {@link #invoke GLFWwindowclosefun} */
@FunctionalInterface
@NativeType("GLFWwindowclosefun")
public interface GLFWWindowCloseCallback extends Callback {

    UpcallBinder<GLFWWindowCloseCallback> $ = ffmUpcall(GLFWWindowCloseCallback.class, GLFW.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<GLFWWindowCloseCallback> binder() { return $; }

    /** Creates a {@code GLFWWindowCloseCallback} instance from the specified function pointer. */
    static GLFWWindowCloseCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable GLFWWindowCloseCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code GLFWWindowCloseCallback} instance that delegates to the specified callback. */
    static GLFWWindowCloseCallback create(GLFWWindowCloseCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* GLFWwindowclosefun) (GLFWwindow * window)} */
    void invoke(@FFMPointer @NativeType("GLFWwindow *") long window);

    /** See {@link GLFW#glfwSetWindowCloseCallback SetWindowCloseCallback}. */
    default GLFWWindowCloseCallback set(long window) {
        glfwSetWindowCloseCallback(window, this);
        return this;
    }

}