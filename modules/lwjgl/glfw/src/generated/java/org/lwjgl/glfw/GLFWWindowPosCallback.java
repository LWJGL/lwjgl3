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

/** Callback function: {@link #invoke GLFWwindowposfun} */
@FunctionalInterface
@NativeType("GLFWwindowposfun")
public interface GLFWWindowPosCallback extends Callback {

    UpcallBinder<GLFWWindowPosCallback> $ = ffmUpcall(GLFWWindowPosCallback.class, GLFW.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<GLFWWindowPosCallback> binder() { return $; }

    /** Creates a {@code GLFWWindowPosCallback} instance from the specified function pointer. */
    static GLFWWindowPosCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable GLFWWindowPosCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code GLFWWindowPosCallback} instance that delegates to the specified callback. */
    static GLFWWindowPosCallback create(GLFWWindowPosCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* GLFWwindowposfun) (GLFWwindow * window, int xpos, int ypos)} */
    void invoke(@FFMPointer @NativeType("GLFWwindow *") long window, int xpos, int ypos);

    /** See {@link GLFW#glfwSetWindowPosCallback SetWindowPosCallback}. */
    default GLFWWindowPosCallback set(long window) {
        glfwSetWindowPosCallback(window, this);
        return this;
    }

}