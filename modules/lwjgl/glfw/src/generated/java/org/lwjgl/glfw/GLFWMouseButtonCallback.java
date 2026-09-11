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

/** Callback function: {@link #invoke GLFWmousebuttonfun} */
@FunctionalInterface
@NativeType("GLFWmousebuttonfun")
public interface GLFWMouseButtonCallback extends Callback {

    UpcallBinder<GLFWMouseButtonCallback> $ = ffmUpcall(GLFWMouseButtonCallback.class, GLFW.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<GLFWMouseButtonCallback> binder() { return $; }

    /** Creates a {@code GLFWMouseButtonCallback} instance from the specified function pointer. */
    static GLFWMouseButtonCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable GLFWMouseButtonCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code GLFWMouseButtonCallback} instance that delegates to the specified callback. */
    static GLFWMouseButtonCallback create(GLFWMouseButtonCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* GLFWmousebuttonfun) (GLFWwindow * window, int button, int action, int mods)} */
    void invoke(@FFMPointer @NativeType("GLFWwindow *") long window, int button, int action, int mods);

    /** See {@link GLFW#glfwSetMouseButtonCallback SetMouseButtonCallback}. */
    default GLFWMouseButtonCallback set(long window) {
        glfwSetMouseButtonCallback(window, this);
        return this;
    }

}