/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.glfw;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class GLFWNativeWayland {

    public static final Binding $ = ffmGenerate(Binding.class, GLFW.LIBRARY_CONFIG);

    @FFMPrefix("glfw")
    public interface Binding {
        @FFMPointer long GetWaylandDisplay();
        @FFMPointer long GetWaylandMonitor(@FFMPointer long monitor);
        @FFMPointer long GetWaylandWindow(@FFMPointer long window);
    }

    protected GLFWNativeWayland() {
        throw new UnsupportedOperationException();
    }

    // --- [ glfwGetWaylandDisplay ] ---

    /** {@code struct wl_display * glfwGetWaylandDisplay(void)} */
    public static @NativeType("struct wl_display *") long glfwGetWaylandDisplay() {
        return $.GetWaylandDisplay();
    }

    // --- [ glfwGetWaylandMonitor ] ---

    /** {@code struct wl_output * glfwGetWaylandMonitor(GLFWmonitor * monitor)} */
    public static @NativeType("struct wl_output *") long glfwGetWaylandMonitor(@NativeType("GLFWmonitor *") long monitor) {
        return $.GetWaylandMonitor(monitor);
    }

    // --- [ glfwGetWaylandWindow ] ---

    /** {@code struct wl_surface * glfwGetWaylandWindow(GLFWwindow * window)} */
    public static @NativeType("struct wl_surface *") long glfwGetWaylandWindow(@NativeType("GLFWwindow *") long window) {
        return $.GetWaylandWindow(window);
    }

}