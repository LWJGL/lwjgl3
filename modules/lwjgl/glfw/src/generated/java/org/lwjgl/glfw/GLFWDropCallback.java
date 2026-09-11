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

/** Callback function: {@link #invoke GLFWdropfun} */
@FunctionalInterface
@NativeType("GLFWdropfun")
public interface GLFWDropCallback extends Callback {

    UpcallBinder<GLFWDropCallback> $ = ffmUpcall(GLFWDropCallback.class, GLFW.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<GLFWDropCallback> binder() { return $; }

    /** Creates a {@code GLFWDropCallback} instance from the specified function pointer. */
    static GLFWDropCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable GLFWDropCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code GLFWDropCallback} instance that delegates to the specified callback. */
    static GLFWDropCallback create(GLFWDropCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* GLFWdropfun) (GLFWwindow * window, int count, char const ** names)} */
    void invoke(@FFMPointer @NativeType("GLFWwindow *") long window, int count, @FFMPointer @NativeType("char const **") long names);

    /**
     * Decodes the specified {@link GLFWDropCallback} arguments to a String.
     *
     * <p>This method may only be used inside a {@code GLFWDropCallback} invocation.</p>
     *
     * @param names pointer to the array of UTF-8 encoded path names of the dropped files
     * @param index the index to decode
     *
     * @return the name at the specified index as a String
     */
    public static String getName(long names, int index) {
        return memUTF8(memGetAddress(names + Pointer.POINTER_SIZE * index));
    }

    /** See {@link GLFW#glfwSetDropCallback SetDropCallback}. */
    default GLFWDropCallback set(long window) {
        glfwSetDropCallback(window, this);
        return this;
    }

}