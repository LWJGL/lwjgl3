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

/** Callback function: {@link #invoke GLFWpreeditcandidatefun} */
@FunctionalInterface
@NativeType("GLFWpreeditcandidatefun")
public interface GLFWPreeditCandidateCallback extends Callback {

    UpcallBinder<GLFWPreeditCandidateCallback> $ = ffmUpcall(GLFWPreeditCandidateCallback.class, GLFW.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<GLFWPreeditCandidateCallback> binder() { return $; }

    /** Creates a {@code GLFWPreeditCandidateCallback} instance from the specified function pointer. */
    static GLFWPreeditCandidateCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable GLFWPreeditCandidateCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code GLFWPreeditCandidateCallback} instance that delegates to the specified callback. */
    static GLFWPreeditCandidateCallback create(GLFWPreeditCandidateCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* GLFWpreeditcandidatefun) (GLFWwindow * window, int candidates_count, int selected_index, int page_start, int page_size)} */
    void invoke(@FFMPointer @NativeType("GLFWwindow *") long window, int candidates_count, int selected_index, int page_start, int page_size);

    /** See {@link GLFW#glfwSetPreeditCandidateCallback SetPreeditCandidateCallback}. */
    default GLFWPreeditCandidateCallback set(long window) {
        glfwSetPreeditCandidateCallback(window, this);
        return this;
    }

}