/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.glfw;

import org.jspecify.annotations.*;

import java.io.PrintStream;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke GLFWerrorfun} */
@FunctionalInterface
@NativeType("GLFWerrorfun")
public interface GLFWErrorCallback extends Callback {

    UpcallBinder<GLFWErrorCallback> $ = ffmUpcall(GLFWErrorCallback.class, GLFW.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<GLFWErrorCallback> binder() { return $; }

    /** Creates a {@code GLFWErrorCallback} instance from the specified function pointer. */
    static GLFWErrorCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable GLFWErrorCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code GLFWErrorCallback} instance that delegates to the specified callback. */
    static GLFWErrorCallback create(GLFWErrorCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* GLFWerrorfun) (int error, char * description)} */
    void invoke(int error, @FFMPointer @NativeType("char *") long description);

    /**
     * Converts the specified {@code GLFWErrorCallback} argument to a String.
     *
     * <p>This method may only be used inside a GLFWErrorCallback invocation.</p>
     *
     * @param description pointer to the UTF-8 encoded description string
     *
     * @return the description as a String
     */
    static String getDescription(long description) {
        return memUTF8(description);
    }

    /**
     * Returns a {@code GLFWErrorCallback} instance that prints the error to the {@link APIUtil#DEBUG_STREAM}.
     *
     * @return the GLFWerrorCallback
     */
    static GLFWErrorCallback createPrint() {
        return createPrint(APIUtil.DEBUG_STREAM);
    }

    /**
     * Returns a {@code GLFWErrorCallback} instance that prints the error in the specified {@link PrintStream}.
     *
     * @param stream the PrintStream to use
     *
     * @return the GLFWerrorCallback
     */
    static GLFWErrorCallback createPrint(PrintStream stream) {
        return create((GLFWErrorCallback)(error, description) -> {
            var name = switch (error) {
                case GLFW_NOT_INITIALIZED -> "GLFW_NOT_INITIALIZED";
                case GLFW_NO_CURRENT_CONTEXT -> "GLFW_NO_CURRENT_CONTEXT";
                case GLFW_INVALID_ENUM -> "GLFW_INVALID_ENUM";
                case GLFW_INVALID_VALUE -> "GLFW_INVALID_VALUE";
                case GLFW_OUT_OF_MEMORY -> "GLFW_OUT_OF_MEMORY";
                case GLFW_API_UNAVAILABLE -> "GLFW_API_UNAVAILABLE";
                case GLFW_VERSION_UNAVAILABLE -> "GLFW_VERSION_UNAVAILABLE";
                case GLFW_PLATFORM_ERROR -> "GLFW_PLATFORM_ERROR";
                case GLFW_FORMAT_UNAVAILABLE -> "GLFW_FORMAT_UNAVAILABLE";
                case GLFW_NO_WINDOW_CONTEXT -> "GLFW_NO_WINDOW_CONTEXT";
                case GLFW_CURSOR_UNAVAILABLE -> "GLFW_CURSOR_UNAVAILABLE";
                case GLFW_FEATURE_UNAVAILABLE -> "GLFW_FEATURE_UNAVAILABLE";
                case GLFW_FEATURE_UNIMPLEMENTED -> "GLFW_FEATURE_UNIMPLEMENTED";
                case GLFW_PLATFORM_UNAVAILABLE -> "GLFW_PLATFORM_UNAVAILABLE";
                default -> APIUtil.apiUnknownToken(error);
            };
            var msg = getDescription(description);

            var sb = new StringBuilder(512);
            sb
                .append("[LWJGL] ")
                .append(name)
                .append(" error\n")
                .append("\tDescription : ")
                .append(msg)
                .append("\n")
                .append("\tStacktrace  :\n");

            var stack = Thread.currentThread().getStackTrace();
            for (int i = 4; i < stack.length; i++) {
                sb.append("\t\t");
                sb.append(stack[i]);
                sb.append("\n");
            }

            stream.print(sb);
        });
    }

    /**
     * Returns a {@code GLFWErrorCallback} instance that throws an {@link IllegalStateException} when an error occurs.
     *
     * @return the GLFWerrorCallback
     */
    static GLFWErrorCallback createThrow() {
        return create((GLFWErrorCallback)(error, description) -> {
            throw new IllegalStateException(String.format("GLFW error [0x%X]: %s", error, getDescription(description)));
        });
    }

    /** See {@link GLFW#glfwSetErrorCallback SetErrorCallback}. */
    default GLFWErrorCallback set() {
        glfwSetErrorCallback(this);
        return this;
    }

}