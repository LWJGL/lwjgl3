/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.glfw;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class GLFWNativeWin32 {

    public static final Binding $ = ffmGenerate(Binding.class, GLFW.LIBRARY_CONFIG);

    @FFMPrefix("glfw")
    public interface Binding {
        @FFMPointer long GetWin32Adapter(@FFMPointer long monitor);
        @FFMPointer long GetWin32Monitor(@FFMPointer long monitor);
        @FFMPointer long GetWin32Window(@FFMPointer long window);
        @FFMPointer long AttachWin32Window(@FFMPointer long handle, @FFMNullable @FFMPointer long share);
    }

    protected GLFWNativeWin32() {
        throw new UnsupportedOperationException();
    }

    // --- [ glfwGetWin32Adapter ] ---

    /** {@code char const * glfwGetWin32Adapter(GLFWmonitor * monitor)} */
    public static @Nullable @NativeType("char const *") String glfwGetWin32Adapter(@NativeType("GLFWmonitor *") long monitor) {
        var __result = $.GetWin32Adapter(monitor);
        return memUTF8Safe(__result);
    }

    // --- [ glfwGetWin32Monitor ] ---

    /** {@code char const * glfwGetWin32Monitor(GLFWmonitor * monitor)} */
    public static @Nullable @NativeType("char const *") String glfwGetWin32Monitor(@NativeType("GLFWmonitor *") long monitor) {
        var __result = $.GetWin32Monitor(monitor);
        return memUTF8Safe(__result);
    }

    // --- [ glfwGetWin32Window ] ---

    /** {@code HWND glfwGetWin32Window(GLFWwindow * window)} */
    public static @NativeType("HWND") long glfwGetWin32Window(@NativeType("GLFWwindow *") long window) {
        return $.GetWin32Window(window);
    }

    // --- [ glfwAttachWin32Window ] ---

    /** {@code GLFWwindow * glfwAttachWin32Window(HWND handle, GLFWwindow * share)} */
    public static @NativeType("GLFWwindow *") long glfwAttachWin32Window(@NativeType("HWND") long handle, @NativeType("GLFWwindow *") long share) {
        return $.AttachWin32Window(handle, share);
    }

}