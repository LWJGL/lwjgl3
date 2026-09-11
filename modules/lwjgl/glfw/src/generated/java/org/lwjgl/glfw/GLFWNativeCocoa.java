/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.glfw;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class GLFWNativeCocoa {

    public static final Binding $ = ffmGenerate(Binding.class, GLFW.LIBRARY_CONFIG);

    @FFMPrefix("glfw")
    public interface Binding {
        int GetCocoaMonitor(@FFMPointer long monitor);
        @FFMPointer long GetCocoaWindow(@FFMPointer long window);
        @FFMPointer long GetCocoaView(@FFMPointer long window);
    }

    protected GLFWNativeCocoa() {
        throw new UnsupportedOperationException();
    }

    // --- [ glfwGetCocoaMonitor ] ---

    /** {@code CGDirectDisplayID glfwGetCocoaMonitor(GLFWmonitor * monitor)} */
    public static @NativeType("CGDirectDisplayID") int glfwGetCocoaMonitor(@NativeType("GLFWmonitor *") long monitor) {
        return $.GetCocoaMonitor(monitor);
    }

    // --- [ glfwGetCocoaWindow ] ---

    /** {@code id glfwGetCocoaWindow(GLFWwindow * window)} */
    public static @NativeType("id") long glfwGetCocoaWindow(@NativeType("GLFWwindow *") long window) {
        return $.GetCocoaWindow(window);
    }

    // --- [ glfwGetCocoaView ] ---

    /** {@code id glfwGetCocoaView(GLFWwindow * window)} */
    public static @NativeType("id") long glfwGetCocoaView(@NativeType("GLFWwindow *") long window) {
        return $.GetCocoaView(window);
    }

}