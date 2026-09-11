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

/** Callback function: {@link #invoke GLFWwindowcontentscalefun} */
@FunctionalInterface
@NativeType("GLFWwindowcontentscalefun")
public interface GLFWWindowContentScaleCallback extends Callback {

    UpcallBinder<GLFWWindowContentScaleCallback> $ = ffmUpcall(GLFWWindowContentScaleCallback.class, GLFW.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<GLFWWindowContentScaleCallback> binder() { return $; }

    /** Creates a {@code GLFWWindowContentScaleCallback} instance from the specified function pointer. */
    static GLFWWindowContentScaleCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable GLFWWindowContentScaleCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code GLFWWindowContentScaleCallback} instance that delegates to the specified callback. */
    static GLFWWindowContentScaleCallback create(GLFWWindowContentScaleCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* GLFWwindowcontentscalefun) (GLFWwindow * window, float xscale, float yscale)} */
    void invoke(@FFMPointer @NativeType("GLFWwindow *") long window, float xscale, float yscale);

    /** See {@link GLFW#glfwSetWindowContentScaleCallback SetWindowContentScaleCallback}. */
    default GLFWWindowContentScaleCallback set(long window) {
        glfwSetWindowContentScaleCallback(window, this);
        return this;
    }

}