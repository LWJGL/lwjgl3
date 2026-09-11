/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.glfw;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class GLFWNativeNSGL {

    public static final Binding $ = ffmGenerate(Binding.class, GLFW.LIBRARY_CONFIG);

    @FFMPrefix("glfw")
    public interface Binding {
        @FFMPointer long GetNSGLContext(@FFMPointer long window);
    }

    protected GLFWNativeNSGL() {
        throw new UnsupportedOperationException();
    }

    // --- [ glfwGetNSGLContext ] ---

    /** {@code id glfwGetNSGLContext(GLFWwindow * window)} */
    public static @NativeType("id") long glfwGetNSGLContext(@NativeType("GLFWwindow *") long window) {
        return $.GetNSGLContext(window);
    }

}