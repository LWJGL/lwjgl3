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

/** Callback function: {@link #invoke GLFWmonitorfun} */
@FunctionalInterface
@NativeType("GLFWmonitorfun")
public interface GLFWMonitorCallback extends Callback {

    UpcallBinder<GLFWMonitorCallback> $ = ffmUpcall(GLFWMonitorCallback.class, GLFW.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<GLFWMonitorCallback> binder() { return $; }

    /** Creates a {@code GLFWMonitorCallback} instance from the specified function pointer. */
    static GLFWMonitorCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable GLFWMonitorCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code GLFWMonitorCallback} instance that delegates to the specified callback. */
    static GLFWMonitorCallback create(GLFWMonitorCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* GLFWmonitorfun) (GLFWmonitor * monitor, int event)} */
    void invoke(@FFMPointer @NativeType("GLFWmonitor *") long monitor, int event);

    /** See {@link GLFW#glfwSetMonitorCallback SetMonitorCallback}. */
    default GLFWMonitorCallback set() {
        glfwSetMonitorCallback(this);
        return this;
    }

}