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

/** Callback function: {@link #invoke GLFWwindowrefreshfun} */
@FunctionalInterface
@NativeType("GLFWwindowrefreshfun")
public interface GLFWWindowRefreshCallback extends Callback {

    UpcallBinder<GLFWWindowRefreshCallback> $ = ffmUpcall(GLFWWindowRefreshCallback.class, GLFW.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<GLFWWindowRefreshCallback> binder() { return $; }

    /** Creates a {@code GLFWWindowRefreshCallback} instance from the specified function pointer. */
    static GLFWWindowRefreshCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable GLFWWindowRefreshCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code GLFWWindowRefreshCallback} instance that delegates to the specified callback. */
    static GLFWWindowRefreshCallback create(GLFWWindowRefreshCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* GLFWwindowrefreshfun) (GLFWwindow * window)} */
    void invoke(@FFMPointer @NativeType("GLFWwindow *") long window);

    /** See {@link GLFW#glfwSetWindowRefreshCallback SetWindowRefreshCallback}. */
    default GLFWWindowRefreshCallback set(long window) {
        glfwSetWindowRefreshCallback(window, this);
        return this;
    }

}