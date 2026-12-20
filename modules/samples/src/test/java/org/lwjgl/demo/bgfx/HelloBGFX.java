/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.demo.bgfx;

import org.lwjgl.bgfx.*;
import org.lwjgl.glfw.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import java.lang.invoke.*;
import java.util.*;

import static org.lwjgl.bgfx.BGFX.*;
import static org.lwjgl.glfw.Callbacks.*;
import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/**
 * bgfx demo: 25-C99
 *
 * <p>This demo is a Java port of
 * <a href="https://github.com/bkaradzic/bgfx/tree/master/examples/25-c99">https://github.com/bkaradzic/bgfx/tree/master/examples/25-c99</a>.</p>
 */
public final class HelloBGFX {

    private HelloBGFX() { }

    static void main() {
        var width  = 1280;
        var height = 720;

        GLFWErrorCallback.createThrow().set();
        if (!glfwInit()) {
            throw new RuntimeException("Error initializing GLFW");
        }

        // the client (renderer) API is managed by bgfx
        glfwWindowHint(GLFW_CLIENT_API, GLFW_NO_API);
        if (glfwGetPlatform() == GLFW_PLATFORM_COCOA) {
            glfwWindowHint(GLFW_COCOA_RETINA_FRAMEBUFFER, GLFW_FALSE);
        }

        var window = glfwCreateWindow(width, height, "25-C99", 0, 0);
        if (window == NULL) {
            throw new RuntimeException("Error creating GLFW window");
        }

        glfwSetKeyCallback(window, (windowHnd, key, _, action, _) -> {
            if (action != GLFW_RELEASE) {
                return;
            }

            switch (key) {
                case GLFW_KEY_ESCAPE -> glfwSetWindowShouldClose(windowHnd, true);
            }
        });

        try (var stack = stackPush()) {
            var init = BGFXInit.malloc(stack);
            bgfx_init_ctor(init);
            var swapChain = init.swapChain()
                .width(width)
                .height(height);

            switch (Platform.get()) {
                case FREEBSD, LINUX -> {
                    if (glfwGetPlatform() == GLFW_PLATFORM_WAYLAND) {
                        swapChain
                            .ndt(GLFWNativeWayland.glfwGetWaylandDisplay())
                            .nwh(GLFWNativeWayland.glfwGetWaylandWindow(window));
                        init.platformData().type(BGFX_NATIVE_WINDOW_HANDLE_TYPE_WAYLAND);
                    } else {
                        swapChain
                            .ndt(GLFWNativeX11.glfwGetX11Display())
                            .nwh(GLFWNativeX11.glfwGetX11Window(window));
                    }
                }
                case MACOSX -> swapChain.nwh(GLFWNativeCocoa.glfwGetCocoaWindow(window));
                case WINDOWS -> swapChain.nwh(GLFWNativeWin32.glfwGetWin32Window(window));
            }

            if (!bgfx_init(init)) {
                throw new RuntimeException("Error initializing bgfx renderer");
            }
            try {
                run(window, swapChain);
            } finally {
                bgfx_shutdown();
            }
        } finally {
            glfwFreeCallbacks(window);
            glfwDestroyWindow(window);

            glfwTerminate();
            Objects.requireNonNull(glfwSetErrorCallback(null)).free();
        }
    }

    private static void run(long window, BGFXSwapChain swapChain) {
        var reset = BGFX_RESET_VSYNC;
        bgfx_reset(reset, swapChain);
        glfwSetFramebufferSizeCallback(window, (_, w, h) -> {
            if (w > 0 && h > 0) {
                bgfx_reset(reset, swapChain.width(w).height(h));
            }
        });

        System.out.println("bgfx renderer: " + bgfx_get_renderer_name(bgfx_get_renderer_type()));

        // Enable debug text.
        bgfx_set_debug(BGFX_DEBUG_TEXT, BGFX_INVALID_HANDLE, 0);

        bgfx_set_view_clear(0, BGFX_CLEAR_COLOR | BGFX_CLEAR_DEPTH, 0x303030ff, 1.0f, 0);

        var logo = Logo.createLogo();

        while (!glfwWindowShouldClose(window)) {
            glfwPollEvents();

            // Set view 0 default viewport.
            var width  = swapChain.width();
            var height = swapChain.height();
            bgfx_set_view_rect(0, 0, 0, width, height, 0.0f, 1.0f);

            // This dummy draw call is here to make sure that view 0 is cleared
            // if no other draw calls are submitted to view 0.
            var encoder = bgfx_encoder_begin(true);
            bgfx_encoder_touch(encoder, 0);
            bgfx_encoder_end(encoder);

            // Use debug font to print information about this example.
            bgfx_dbg_text_clear(0, false);
            bgfx_dbg_text_image(
                Math.max(width / 2 / 8, 20) - 20,
                Math.max(height / 2 / 16, 6) - 6,
                40,
                12,
                logo,
                160
            );
            debugText(0, 1, 0x0f, "Color can be changed with ANSI \u001b[9;me\u001b[10;ms\u001b[11;mc\u001b[12;ma\u001b[13;mp\u001b[14;me\u001b[0m code too.");

            debugText(80, 1, 0x0f, "\u001b[;0m    \u001b[;1m    \u001b[; 2m    \u001b[; 3m    \u001b[; 4m    \u001b[; 5m    \u001b[; 6m    \u001b[; 7m    \u001b[0m");
            debugText(80, 2, 0x0f, "\u001b[;8m    \u001b[;9m    \u001b[;10m    \u001b[;11m    \u001b[;12m    \u001b[;13m    \u001b[;14m    \u001b[;15m    \u001b[0m");

            debugText(0, 3, 0x1f, "bgfx/examples/25-c99");
            debugText(0, 4, 0x3f, "Description: Initialization and debug text with C99 API.");

            // Advance to next frame. Rendering thread will be kicked to
            // process submitted rendering primitives.
            bgfx_frame(BGFX_FRAME_NONE);
        }
    }

    /** {@code bgfx_dbg_text_printf} is variadic, so it is bound here, with a single string argument. */
    interface BGFXVarargs {
        BGFXVarargs $ = ffmGenerate(
            BGFXVarargs.class,
            ffmConfigBuilder(MethodHandles.lookup()).withFunctionProvider(BGFX.getLibrary()).build()
        );

        void bgfx_dbg_text_printf(@FFMUnsigned short _x, @FFMUnsigned short _y, @FFMUnsigned byte _attr, String _format, @FFMFirstVariadicArg String arg);
    }

    private static void debugText(int x, int y, int attr, String text) {
        BGFXVarargs.$.bgfx_dbg_text_printf((short)x, (short)y, (byte)attr, "%s", text);
    }

}