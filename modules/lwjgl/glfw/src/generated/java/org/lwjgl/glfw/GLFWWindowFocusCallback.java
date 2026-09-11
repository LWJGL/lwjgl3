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

/** Callback function: {@link #invoke GLFWwindowfocusfun} */
@FunctionalInterface
@NativeType("GLFWwindowfocusfun")
public interface GLFWWindowFocusCallback extends Callback {

    UpcallBinder<GLFWWindowFocusCallback> $ = ffmUpcall(GLFWWindowFocusCallback.class, GLFW.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<GLFWWindowFocusCallback> binder() { return $; }

    /** Creates a {@code GLFWWindowFocusCallback} instance from the specified function pointer. */
    static GLFWWindowFocusCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable GLFWWindowFocusCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code GLFWWindowFocusCallback} instance that delegates to the specified callback. */
    static GLFWWindowFocusCallback create(GLFWWindowFocusCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* GLFWwindowfocusfun) (GLFWwindow * window, int focused)} */
    void invoke(@FFMPointer @NativeType("GLFWwindow *") long window, @FFMBooleanInt @NativeType("int") boolean focused);

    /** See {@link GLFW#glfwSetWindowFocusCallback SetWindowFocusCallback}. */
    default GLFWWindowFocusCallback set(long window) {
        glfwSetWindowFocusCallback(window, this);
        return this;
    }

}