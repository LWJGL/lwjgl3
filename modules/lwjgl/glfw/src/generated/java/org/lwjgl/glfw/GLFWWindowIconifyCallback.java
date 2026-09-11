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

/** Callback function: {@link #invoke GLFWwindowiconifyfun} */
@FunctionalInterface
@NativeType("GLFWwindowiconifyfun")
public interface GLFWWindowIconifyCallback extends Callback {

    UpcallBinder<GLFWWindowIconifyCallback> $ = ffmUpcall(GLFWWindowIconifyCallback.class, GLFW.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<GLFWWindowIconifyCallback> binder() { return $; }

    /** Creates a {@code GLFWWindowIconifyCallback} instance from the specified function pointer. */
    static GLFWWindowIconifyCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable GLFWWindowIconifyCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code GLFWWindowIconifyCallback} instance that delegates to the specified callback. */
    static GLFWWindowIconifyCallback create(GLFWWindowIconifyCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* GLFWwindowiconifyfun) (GLFWwindow * window, int iconified)} */
    void invoke(@FFMPointer @NativeType("GLFWwindow *") long window, @FFMBooleanInt @NativeType("int") boolean iconified);

    /** See {@link GLFW#glfwSetWindowIconifyCallback SetWindowIconifyCallback}. */
    default GLFWWindowIconifyCallback set(long window) {
        glfwSetWindowIconifyCallback(window, this);
        return this;
    }

}