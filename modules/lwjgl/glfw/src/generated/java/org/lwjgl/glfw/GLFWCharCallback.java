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

/** Callback function: {@link #invoke GLFWcharfun} */
@FunctionalInterface
@NativeType("GLFWcharfun")
public interface GLFWCharCallback extends Callback {

    UpcallBinder<GLFWCharCallback> $ = ffmUpcall(GLFWCharCallback.class, GLFW.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<GLFWCharCallback> binder() { return $; }

    /** Creates a {@code GLFWCharCallback} instance from the specified function pointer. */
    static GLFWCharCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable GLFWCharCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code GLFWCharCallback} instance that delegates to the specified callback. */
    static GLFWCharCallback create(GLFWCharCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* GLFWcharfun) (GLFWwindow * window, unsigned int codepoint)} */
    void invoke(@FFMPointer @NativeType("GLFWwindow *") long window, @NativeType("unsigned int") int codepoint);

    /** See {@link GLFW#glfwSetCharCallback SetCharCallback}. */
    default GLFWCharCallback set(long window) {
        glfwSetCharCallback(window, this);
        return this;
    }

}