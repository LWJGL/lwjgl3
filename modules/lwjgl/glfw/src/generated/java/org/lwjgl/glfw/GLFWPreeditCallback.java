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

/** Callback function: {@link #invoke GLFWpreeditfun} */
@FunctionalInterface
@NativeType("GLFWpreeditfun")
public interface GLFWPreeditCallback extends Callback {

    UpcallBinder<GLFWPreeditCallback> $ = ffmUpcall(GLFWPreeditCallback.class, GLFW.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<GLFWPreeditCallback> binder() { return $; }

    /** Creates a {@code GLFWPreeditCallback} instance from the specified function pointer. */
    static GLFWPreeditCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable GLFWPreeditCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code GLFWPreeditCallback} instance that delegates to the specified callback. */
    static GLFWPreeditCallback create(GLFWPreeditCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* GLFWpreeditfun) (GLFWwindow * window, int preedit_count, unsigned int * preedit_string, int block_count, int * block_sizes, int focused_block, int caret)} */
    void invoke(@FFMPointer @NativeType("GLFWwindow *") long window, int preedit_count, @FFMPointer @NativeType("unsigned int *") long preedit_string, int block_count, @FFMPointer @NativeType("int *") long block_sizes, int focused_block, int caret);

    /** See {@link GLFW#glfwSetPreeditCallback SetPreeditCallback}. */
    default GLFWPreeditCallback set(long window) {
        glfwSetPreeditCallback(window, this);
        return this;
    }

}