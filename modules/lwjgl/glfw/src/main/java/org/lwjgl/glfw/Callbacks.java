/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.glfw;

import org.lwjgl.system.*;

import static org.lwjgl.system.MemoryUtil.*;

/** Utility class for GLFW callbacks. */
public final class Callbacks {

    // These extensions may be absent when loading a system GLFW library.
    private static final boolean
        HAS_PREEDIT           = GLFW.getLibrary().getFunctionAddress("glfwSetPreeditCallback") != NULL,
        HAS_IME_STATUS        = GLFW.getLibrary().getFunctionAddress("glfwSetIMEStatusCallback") != NULL,
        HAS_PREEDIT_CANDIDATE = GLFW.getLibrary().getFunctionAddress("glfwSetPreeditCandidateCallback") != NULL;

    private Callbacks() {}

    /**
     * Resets all callbacks for the specified GLFW window to {@code NULL} and {@link Callback#free frees} all previously set callbacks.
     *
     * <p>This method resets only callbacks registered with a GLFW window. Non-window callbacks (registered with
     * {@link GLFW#glfwSetErrorCallback SetErrorCallback}, {@link GLFW#glfwSetMonitorCallback SetMonitorCallback}, etc.) must be reset and freed
     * separately.</p>
     *
     * <p>This method is not official GLFW API. It exists in LWJGL to simplify window callback cleanup.</p>
     *
     * @param window the GLFW window
     */
    public static void glfwFreeCallbacks(@NativeType("GLFWwindow *") long window) {
        for (var prevCB : new long[] {
            GLFW.$.SetWindowPosCallback(window, NULL),
            GLFW.$.SetWindowSizeCallback(window, NULL),
            GLFW.$.SetWindowCloseCallback(window, NULL),
            GLFW.$.SetWindowRefreshCallback(window, NULL),
            GLFW.$.SetWindowFocusCallback(window, NULL),
            GLFW.$.SetWindowIconifyCallback(window, NULL),
            GLFW.$.SetWindowMaximizeCallback(window, NULL),
            GLFW.$.SetFramebufferSizeCallback(window, NULL),
            GLFW.$.SetWindowContentScaleCallback(window, NULL),
            GLFW.$.SetKeyCallback(window, NULL),
            GLFW.$.SetCharCallback(window, NULL),
            GLFW.$.SetCharModsCallback(window, NULL),
            HAS_PREEDIT ? GLFW.$.SetPreeditCallback(window, NULL) : NULL,
            HAS_IME_STATUS ? GLFW.$.SetIMEStatusCallback(window, NULL) : NULL,
            HAS_PREEDIT_CANDIDATE ? GLFW.$.SetPreeditCandidateCallback(window, NULL) : NULL,
            GLFW.$.SetMouseButtonCallback(window, NULL),
            GLFW.$.SetCursorPosCallback(window, NULL),
            GLFW.$.SetCursorEnterCallback(window, NULL),
            GLFW.$.SetScrollCallback(window, NULL),
            GLFW.$.SetDropCallback(window, NULL)
        }) {
            if (prevCB != NULL) {
                Callback.free(prevCB);
            }
        }
    }

}