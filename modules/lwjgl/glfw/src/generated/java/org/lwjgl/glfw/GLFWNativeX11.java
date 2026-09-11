/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.glfw;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class GLFWNativeX11 {

    public static final Binding $ = ffmGenerate(Binding.class, GLFW.LIBRARY_CONFIG);

    @FFMPrefix("glfw")
    public interface Binding {
        @FFMPointer long GetX11Display();
        @FFMCLong @FFMUnsigned long GetX11Adapter(@FFMPointer long monitor);
        @FFMCLong @FFMUnsigned long GetX11Monitor(@FFMPointer long monitor);
        @FFMCLong @FFMUnsigned long GetX11Window(@FFMPointer long window);
        void SetX11SelectionString(@FFMPointer long string);
        @FFMPointer long GetX11SelectionString();
    }

    protected GLFWNativeX11() {
        throw new UnsupportedOperationException();
    }

    // --- [ glfwGetX11Display ] ---

    /** {@code Display * glfwGetX11Display(void)} */
    public static @NativeType("Display *") long glfwGetX11Display() {
        return $.GetX11Display();
    }

    // --- [ glfwGetX11Adapter ] ---

    /** {@code RRCrtc glfwGetX11Adapter(GLFWmonitor * monitor)} */
    public static @NativeType("RRCrtc") long glfwGetX11Adapter(@NativeType("GLFWmonitor *") long monitor) {
        return $.GetX11Adapter(monitor);
    }

    // --- [ glfwGetX11Monitor ] ---

    /** {@code RROutput glfwGetX11Monitor(GLFWmonitor * monitor)} */
    public static @NativeType("RROutput") long glfwGetX11Monitor(@NativeType("GLFWmonitor *") long monitor) {
        return $.GetX11Monitor(monitor);
    }

    // --- [ glfwGetX11Window ] ---

    /** {@code Window glfwGetX11Window(GLFWwindow * window)} */
    public static @NativeType("Window") long glfwGetX11Window(@NativeType("GLFWwindow *") long window) {
        return $.GetX11Window(window);
    }

    // --- [ glfwSetX11SelectionString ] ---

    /** {@code void glfwSetX11SelectionString(char const * string)} */
    public static void glfwSetX11SelectionString(@NativeType("char const *") ByteBuffer string) {
        if (CHECKS) {
            checkNT1(string);
        }
        $.SetX11SelectionString(memAddress(string));
    }

    /** {@code void glfwSetX11SelectionString(char const * string)} */
    public static void glfwSetX11SelectionString(@NativeType("char const *") CharSequence string) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(string, true);
            var stringEncoded = stack.getPointerAddress();
            $.SetX11SelectionString(stringEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ glfwGetX11SelectionString ] ---

    /** {@code char const * glfwGetX11SelectionString(void)} */
    public static @Nullable @NativeType("char const *") String glfwGetX11SelectionString() {
        var __result = $.GetX11SelectionString();
        return memUTF8Safe(__result);
    }

}