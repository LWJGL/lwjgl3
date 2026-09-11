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

/** Callback function: {@link #invoke GLFWcharmodsfun} */
@FunctionalInterface
@NativeType("GLFWcharmodsfun")
public interface GLFWCharModsCallback extends Callback {

    UpcallBinder<GLFWCharModsCallback> $ = ffmUpcall(GLFWCharModsCallback.class, GLFW.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<GLFWCharModsCallback> binder() { return $; }

    /** Creates a {@code GLFWCharModsCallback} instance from the specified function pointer. */
    static GLFWCharModsCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable GLFWCharModsCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code GLFWCharModsCallback} instance that delegates to the specified callback. */
    static GLFWCharModsCallback create(GLFWCharModsCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* GLFWcharmodsfun) (GLFWwindow * window, unsigned int codepoint, int mods)} */
    void invoke(@FFMPointer @NativeType("GLFWwindow *") long window, @NativeType("unsigned int") int codepoint, int mods);

    /** See {@link GLFW#glfwSetCharModsCallback SetCharModsCallback}. */
    default GLFWCharModsCallback set(long window) {
        glfwSetCharModsCallback(window, this);
        return this;
    }

}