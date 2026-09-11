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

/** Callback function: {@link #invoke GLFWjoystickfun} */
@FunctionalInterface
@NativeType("GLFWjoystickfun")
public interface GLFWJoystickCallback extends Callback {

    UpcallBinder<GLFWJoystickCallback> $ = ffmUpcall(GLFWJoystickCallback.class, GLFW.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<GLFWJoystickCallback> binder() { return $; }

    /** Creates a {@code GLFWJoystickCallback} instance from the specified function pointer. */
    static GLFWJoystickCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable GLFWJoystickCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code GLFWJoystickCallback} instance that delegates to the specified callback. */
    static GLFWJoystickCallback create(GLFWJoystickCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* GLFWjoystickfun) (int jid, int event)} */
    void invoke(int jid, int event);

    /** See {@link GLFW#glfwSetJoystickCallback SetJoystickCallback}. */
    default GLFWJoystickCallback set() {
        glfwSetJoystickCallback(this);
        return this;
    }

}