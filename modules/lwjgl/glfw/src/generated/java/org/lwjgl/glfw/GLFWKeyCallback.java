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

/** Callback function: {@link #invoke GLFWkeyfun} */
@FunctionalInterface
@NativeType("GLFWkeyfun")
public interface GLFWKeyCallback extends Callback {

    UpcallBinder<GLFWKeyCallback> $ = ffmUpcall(GLFWKeyCallback.class, GLFW.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<GLFWKeyCallback> binder() { return $; }

    /** Creates a {@code GLFWKeyCallback} instance from the specified function pointer. */
    static GLFWKeyCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable GLFWKeyCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code GLFWKeyCallback} instance that delegates to the specified callback. */
    static GLFWKeyCallback create(GLFWKeyCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* GLFWkeyfun) (GLFWwindow * window, int key, int scancode, int action, int mods)} */
    void invoke(@FFMPointer @NativeType("GLFWwindow *") long window, int key, int scancode, int action, int mods);

    /** See {@link GLFW#glfwSetKeyCallback SetKeyCallback}. */
    default GLFWKeyCallback set(long window) {
        glfwSetKeyCallback(window, this);
        return this;
    }

}