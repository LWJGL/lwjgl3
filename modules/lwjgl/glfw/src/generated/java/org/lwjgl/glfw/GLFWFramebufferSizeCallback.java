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

/** Callback function: {@link #invoke GLFWframebuffersizefun} */
@FunctionalInterface
@NativeType("GLFWframebuffersizefun")
public interface GLFWFramebufferSizeCallback extends Callback {

    UpcallBinder<GLFWFramebufferSizeCallback> $ = ffmUpcall(GLFWFramebufferSizeCallback.class, GLFW.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<GLFWFramebufferSizeCallback> binder() { return $; }

    /** Creates a {@code GLFWFramebufferSizeCallback} instance from the specified function pointer. */
    static GLFWFramebufferSizeCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable GLFWFramebufferSizeCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code GLFWFramebufferSizeCallback} instance that delegates to the specified callback. */
    static GLFWFramebufferSizeCallback create(GLFWFramebufferSizeCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* GLFWframebuffersizefun) (GLFWwindow * window, int width, int height)} */
    void invoke(@FFMPointer @NativeType("GLFWwindow *") long window, int width, int height);

    /** See {@link GLFW#glfwSetFramebufferSizeCallback SetFramebufferSizeCallback}. */
    default GLFWFramebufferSizeCallback set(long window) {
        glfwSetFramebufferSizeCallback(window, this);
        return this;
    }

}