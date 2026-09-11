/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.glfw;

import org.jspecify.annotations.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class GLFWNativeEGL {

    public static final Binding $ = ffmGenerate(Binding.class, GLFW.LIBRARY_CONFIG);

    @FFMPrefix("glfw")
    public interface Binding {
        @FFMPointer long GetEGLDisplay();
        @FFMPointer long GetEGLContext(@FFMPointer long window);
        @FFMPointer long GetEGLSurface(@FFMPointer long window);
        @FFMBooleanInt boolean GetEGLConfig(@FFMPointer long window, @FFMPointer long config);
    }

    protected GLFWNativeEGL() {
        throw new UnsupportedOperationException();
    }

    // --- [ glfwGetEGLDisplay ] ---

    /** {@code EGLDisplay glfwGetEGLDisplay(void)} */
    public static @NativeType("EGLDisplay") long glfwGetEGLDisplay() {
        return $.GetEGLDisplay();
    }

    // --- [ glfwGetEGLContext ] ---

    /** {@code EGLContext glfwGetEGLContext(GLFWwindow * window)} */
    public static @NativeType("EGLContext") long glfwGetEGLContext(@NativeType("GLFWwindow *") long window) {
        return $.GetEGLContext(window);
    }

    // --- [ glfwGetEGLSurface ] ---

    /** {@code EGLSurface glfwGetEGLSurface(GLFWwindow * window)} */
    public static @NativeType("EGLSurface") long glfwGetEGLSurface(@NativeType("GLFWwindow *") long window) {
        return $.GetEGLSurface(window);
    }

    // --- [ glfwGetEGLConfig ] ---

    /** {@code int glfwGetEGLConfig(GLFWwindow * window, EGLConfig * config)} */
    public static @NativeType("int") boolean glfwGetEGLConfig(@NativeType("GLFWwindow *") long window, @NativeType("EGLConfig *") PointerBuffer config) {
        if (CHECKS) {
            check(config, 1);
        }
        return $.GetEGLConfig(window, memAddress(config));
    }

    /**
     * Calls {@link #setEGLPath(String)} with the path of the specified {@link SharedLibrary}.
     * 
     * <p>Example usage: {@code GLFWNativeEGL.setEGLPath(EGL.getFunctionProvider());}</p> 
     *
     * @param sharedLibrary a {@code FunctionProvider} instance that will be cast to {@code SharedLibrary}
     */
    public static void setEGLPath(FunctionProvider sharedLibrary) {
        if (!(sharedLibrary instanceof SharedLibrary library)) {
            apiLog("GLFW EGL path override not set: Function provider is not a shared library.");
            return;
        }

        var path = library.getPath();
        if (path == null) {
            apiLog("GLFW EGL path override not set: Could not resolve the shared library path.");
            return;

        }

        setEGLPath(path);
    }

    /**
     * Overrides the EGL shared library that GLFW loads internally.
     *
     * <p>This is useful when there's a mismatch between the shared libraries loaded by LWJGL and GLFW.</p>
     *
     * <p>This method must be called before GLFW initializes EGL. The override is available only in the default GLFW build bundled with LWJGL. Using the
     * override with a custom GLFW build will produce a warning in {@code DEBUG} mode (but not an error).</p>
     *
     * @param path the EGL shared library path, or {@code null} to remove the override.
     */
    public static void setEGLPath(@Nullable String path) {
        if (!override("_glfw_egl_library", path)) {
            apiLog("GLFW EGL path override not set: Could not resolve override symbol.");
        }
    }

    /**
     * Calls {@link #setGLESPath(String)} with the path of the specified {@link SharedLibrary}.
     * 
     * <p>Example usage: {@code GLFWNativeEGL.setGLESPath(GLES.getFunctionProvider());}</p> 
     *
     * @param sharedLibrary a {@code FunctionProvider} instance that will be cast to {@code SharedLibrary}
     */
    public static void setGLESPath(FunctionProvider sharedLibrary) {
        if (!(sharedLibrary instanceof SharedLibrary library)) {
            apiLog("GLFW OpenGL ES path override not set: Function provider is not a shared library.");
            return;
        }

        var path = library.getPath();
        if (path == null) {
            apiLog("GLFW OpenGL ES path override not set: Could not resolve the shared library path.");
            return;
        }

        setGLESPath(path);
    }

    /**
     * Overrides the OpenGL ES shared library that GLFW loads internally.
     *
     * <p>This is useful when there's a mismatch between the shared libraries loaded by LWJGL and GLFW.</p>
     *
     * <p>This method must be called before GLFW initializes OpenGL ES. The override is available only in the default GLFW build bundled with LWJGL. Using the
     * override with a custom GLFW build will produce a warning in {@code DEBUG} mode (but not an error).</p>
     *
     * @param path the OpenGL ES shared library path, or {@code null} to remove the override.
     */
    public static void setGLESPath(@Nullable String path) {
        if (!override("_glfw_opengles_library", path)) {
            apiLog("GLFW OpenGL ES path override not set: Could not resolve override symbol.");
        }
    }

    private static boolean override(String symbol, @Nullable String path) {
        long override = GLFW.getLibrary().getFunctionAddress(symbol);
        if (override == NULL) {
            return false;
        }

        long a = memGetAddress(override);
        if (a != NULL) {
            getAllocator().free(a);
            a = NULL;
        }

        if (path != null) {
            int length = memLengthUTF8(path, true);

            a = getAllocator().malloc(length);
            memUTF8(path, true, memByteBuffer(a, length));
        }

        memPutAddress(override, a);
        return true;
    }

}